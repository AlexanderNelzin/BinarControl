package com.g61.binarcontrol.data.network

import mockwebserver3.MockResponse
import mockwebserver3.MockWebServer
import okhttp3.Response
import okhttp3.WebSocket
import okhttp3.WebSocketListener
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import java.util.concurrent.CountDownLatch
import java.util.concurrent.LinkedBlockingQueue
import java.util.concurrent.TimeUnit
import java.util.concurrent.atomic.AtomicReference

class OkHttpAdversGatewayTest {
    @Test(timeout = 10_000)
    fun validatesSessionWithExpectedPathAndPairingHeader() {
        val server = MockWebServer()
        server.start()
        try {
            server.enqueue(
                MockResponse.Builder()
                    .code(200)
                    .body("""{"product":"Binar"}""")
                    .build(),
            )
            val callbackLatch = CountDownLatch(1)
            val result = AtomicReference<SessionValidationResult>()
            val gateway = OkHttpAdversGateway(
                restBaseUrl = server.url("/").toString().trimEnd('/'),
            )

            gateway.validateSession("12345", "test-session-token") {
                result.set(it)
                callbackLatch.countDown()
            }

            assertTrue(callbackLatch.await(5, TimeUnit.SECONDS))
            val request = server.takeRequest()
            assertEquals("GET", request.method)
            assertEquals("/api/heaters/info/", request.url.encodedPath)
            assertEquals("application/json", request.headers["Content-Type"])
            assertEquals("test-session-token", request.headers["Pairing"])
            assertEquals(200, result.get().httpCode)
            assertTrue(result.get().isValid)
        } finally {
            server.close()
        }
    }

    @Test(timeout = 10_000)
    fun connectsByIdAndSendsAllowListedWebSocketCommand() {
        val server = MockWebServer()
        val serverFrames = LinkedBlockingQueue<String>()
        val clientEvents = LinkedBlockingQueue<AdversGatewayEvent>()
        val serverOpen = CountDownLatch(1)
        val serverSocket = AtomicReference<WebSocket>()
        server.start()
        try {
            server.enqueue(
                MockResponse.Builder()
                    .webSocketUpgrade(
                        object : WebSocketListener() {
                            override fun onOpen(webSocket: WebSocket, response: Response) {
                                serverSocket.set(webSocket)
                                serverOpen.countDown()
                            }

                            override fun onMessage(webSocket: WebSocket, text: String) {
                                serverFrames.offer(text)
                            }
                        },
                    )
                    .build(),
            )
            val webSocketUrl = server.url("/socket/heaters/state/")
                .toString()
                .replaceFirst("http://", "ws://")
            val gateway = OkHttpAdversGateway(webSocketUrl = webSocketUrl)

            gateway.connect("12345", clientEvents::offer)

            val handshake = server.takeRequest()
            assertEquals("/socket/heaters/state/", handshake.url.encodedPath)
            assertTrue(serverOpen.await(5, TimeUnit.SECONDS))
            assertEquals("""{"Id":"12345"}""", serverFrames.poll(5, TimeUnit.SECONDS))
            assertEquals(AdversGatewayEvent.Connected, clientEvents.poll(5, TimeUnit.SECONDS))

            assertTrue(gateway.requestCurrentState("12345"))
            assertEquals("""{"Id":"12345"}""", serverFrames.poll(5, TimeUnit.SECONDS))
            assertTrue(gateway.send(HeaterCommand.START_HEATER))
            assertEquals(
                """{"Response":{"Command":"start_heater"}}""",
                serverFrames.poll(5, TimeUnit.SECONDS),
            )

            assertTrue(serverSocket.get().send(
                """{"Data":{"Code":200,"Message":"OK"},"Response":{"Stage":"work","State":{"Temp_in":-6,"Voltage":122}}}""",
            ))
            val event = clientEvents.poll(5, TimeUnit.SECONDS) as AdversGatewayEvent.Message
            assertEquals("work", event.value.stage)
            assertEquals(-6, event.value.temperatureC)
            assertEquals(122, event.value.voltageDecivolts)
        } finally {
            server.close()
        }
    }

    @Test(timeout = 10_000)
    fun blankSessionToken_isFetchedByIdBeforeHeaterInfoRequest() {
        val server = MockWebServer()
        server.start()
        try {
            server.enqueue(
                MockResponse.Builder()
                    .code(200)
                    .addHeader("Token", "fresh-session-token")
                    .build(),
            )
            server.enqueue(
                MockResponse.Builder()
                    .code(200)
                    .body("""{"product":"Binar"}""")
                    .build(),
            )
            val callbackLatch = CountDownLatch(1)
            val result = AtomicReference<SessionValidationResult>()
            val gateway = OkHttpAdversGateway(
                restBaseUrl = server.url("/").toString().trimEnd('/'),
            )

            gateway.validateSession("12345", "") {
                result.set(it)
                callbackLatch.countDown()
            }

            assertTrue(callbackLatch.await(5, TimeUnit.SECONDS))
            val refreshRequest = server.takeRequest()
            assertEquals("HEAD", refreshRequest.method)
            assertEquals("/api/auth/modem_session/", refreshRequest.url.encodedPath)
            assertEquals("application/json", refreshRequest.headers["Content-Type"])
            assertEquals("12345", refreshRequest.headers["Id"])
            assertNull(refreshRequest.headers["Pairing"])

            val infoRequest = server.takeRequest()
            assertEquals("GET", infoRequest.method)
            assertEquals("/api/heaters/info/", infoRequest.url.encodedPath)
            assertEquals("fresh-session-token", infoRequest.headers["Pairing"])

            assertEquals(200, result.get().httpCode)
            assertTrue(result.get().isValid)
            assertEquals("fresh-session-token", result.get().refreshedSessionToken)
        } finally {
            server.close()
        }
    }

    @Test(timeout = 10_000)
    fun expiredSessionToken_refreshesOnceByIdAndRetriesHeaterInfo() {
        val server = MockWebServer()
        server.start()
        try {
            server.enqueue(MockResponse.Builder().code(401).build())
            server.enqueue(
                MockResponse.Builder()
                    .code(200)
                    .addHeader("Token", "fresh-session-token")
                    .build(),
            )
            server.enqueue(
                MockResponse.Builder()
                    .code(200)
                    .body("""{"product":"Binar"}""")
                    .build(),
            )
            val callbackLatch = CountDownLatch(1)
            val result = AtomicReference<SessionValidationResult>()
            val gateway = OkHttpAdversGateway(
                restBaseUrl = server.url("/").toString().trimEnd('/'),
            )

            gateway.validateSession("12345", "expired-session-token") {
                result.set(it)
                callbackLatch.countDown()
            }

            assertTrue(callbackLatch.await(5, TimeUnit.SECONDS))
            val initialRequest = server.takeRequest()
            assertEquals("GET", initialRequest.method)
            assertEquals("/api/heaters/info/", initialRequest.url.encodedPath)
            assertEquals("expired-session-token", initialRequest.headers["Pairing"])

            val refreshRequest = server.takeRequest()
            assertEquals("HEAD", refreshRequest.method)
            assertEquals("/api/auth/modem_session/", refreshRequest.url.encodedPath)
            assertEquals("12345", refreshRequest.headers["Id"])
            assertNull(refreshRequest.headers["Pairing"])

            val retryRequest = server.takeRequest()
            assertEquals("GET", retryRequest.method)
            assertEquals("/api/heaters/info/", retryRequest.url.encodedPath)
            assertEquals("fresh-session-token", retryRequest.headers["Pairing"])

            assertEquals(200, result.get().httpCode)
            assertTrue(result.get().isValid)
            assertEquals("fresh-session-token", result.get().refreshedSessionToken)
            assertEquals(3, server.requestCount)
        } finally {
            server.close()
        }
    }

    @Test(timeout = 10_000)
    fun expiredSessionToken_doesNotRetryAgainWhenSecondHeaterInfoIsUnauthorized() {
        val server = MockWebServer()
        server.start()
        try {
            server.enqueue(MockResponse.Builder().code(401).build())
            server.enqueue(
                MockResponse.Builder()
                    .code(200)
                    .addHeader("Token", "fresh-session-token")
                    .build(),
            )
            server.enqueue(MockResponse.Builder().code(401).build())
            val callbackLatch = CountDownLatch(1)
            val result = AtomicReference<SessionValidationResult>()
            val gateway = OkHttpAdversGateway(
                restBaseUrl = server.url("/").toString().trimEnd('/'),
            )

            gateway.validateSession("12345", "expired-session-token") {
                result.set(it)
                callbackLatch.countDown()
            }

            assertTrue(callbackLatch.await(5, TimeUnit.SECONDS))
            assertFalse(result.get().isValid)
            assertEquals(401, result.get().httpCode)
            assertEquals(3, server.requestCount)
        } finally {
            server.close()
        }
    }

    @Test(timeout = 10_000)
    fun requestSettings_usesSettingsPathPairingHeaderAndParsesKnownFields() {
        val server = MockWebServer()
        server.start()
        try {
            server.enqueue(
                MockResponse.Builder()
                    .code(200)
                    .body(
                        """{"work_time":40,"preheater_temp":80,"warmup_mode":"manual","warmup_temp":73,"warmup_circulation_wait":5,"circulation_engine":1,"furnace_on":0,"furnace_temp":86,"air_mode":"power","air_circulation_wait":3,"external_start":1,"engine_start":0,"unknown":"ignored"}""",
                    )
                    .build(),
            )
            val latch = CountDownLatch(1)
            val result = AtomicReference<SettingsFetchResult>()
            val gateway = OkHttpAdversGateway(
                restBaseUrl = server.url("/").toString().trimEnd('/'),
            )

            gateway.requestSettings("12345", "test-session-token") {
                result.set(it)
                latch.countDown()
            }

            assertTrue(latch.await(5, TimeUnit.SECONDS))
            val request = server.takeRequest()
            assertEquals("GET", request.method)
            assertEquals("/api/settings/", request.url.encodedPath)
            assertEquals("application/json", request.headers["Content-Type"])
            assertEquals("test-session-token", request.headers["Pairing"])
            val value = result.get()
            assertTrue(value.isSuccess)
            val settings = value.settings
            assertTrue(settings != null)
            assertEquals(40, settings?.workTimeMinutes)
            assertFalse(settings?.workTimeUnlimited == true)
            assertEquals(80, settings?.preheaterTemperatureC)
            assertEquals("manual", settings?.warmupMode)
            assertEquals(73, settings?.warmupTemperatureC)
            assertEquals(86, settings?.furnaceTemperatureC)
            assertEquals("power", settings?.airMode)
        } finally {
            server.close()
        }
    }

    @Test(timeout = 10_000)
    fun requestSettings_refreshesExpiredTokenOnceAndRetries() {
        val server = MockWebServer()
        server.start()
        try {
            server.enqueue(MockResponse.Builder().code(401).build())
            server.enqueue(
                MockResponse.Builder()
                    .code(200)
                    .addHeader("Token", "fresh-session-token")
                    .build(),
            )
            server.enqueue(
                MockResponse.Builder()
                    .code(200)
                    .body("""{"work_time":null,"preheater_temp":75,"warmup_mode":null}""")
                    .build(),
            )
            val latch = CountDownLatch(1)
            val result = AtomicReference<SettingsFetchResult>()
            val gateway = OkHttpAdversGateway(
                restBaseUrl = server.url("/").toString().trimEnd('/'),
            )

            gateway.requestSettings("12345", "expired-session-token") {
                result.set(it)
                latch.countDown()
            }

            assertTrue(latch.await(5, TimeUnit.SECONDS))
            val initialRequest = server.takeRequest()
            assertEquals("/api/settings/", initialRequest.url.encodedPath)
            assertEquals("expired-session-token", initialRequest.headers["Pairing"])
            val refreshRequest = server.takeRequest()
            assertEquals("HEAD", refreshRequest.method)
            assertEquals("/api/auth/modem_session/", refreshRequest.url.encodedPath)
            assertEquals("12345", refreshRequest.headers["Id"])
            val retryRequest = server.takeRequest()
            assertEquals("/api/settings/", retryRequest.url.encodedPath)
            assertEquals("fresh-session-token", retryRequest.headers["Pairing"])

            val value = result.get()
            assertTrue(value.isSuccess)
            assertEquals("fresh-session-token", value.refreshedSessionToken)
            assertTrue(value.settings?.workTimeUnlimited == true)
            assertEquals("off", value.settings?.warmupMode)
            assertEquals(3, server.requestCount)
        } finally {
            server.close()
        }
    }

    @Test(timeout = 10_000)
    fun requestSettings_reportsMalformedOrUnknownBodyWithoutThrowing() {
        val server = MockWebServer()
        server.start()
        try {
            server.enqueue(
                MockResponse.Builder()
                    .code(200)
                    .body("""{"unexpected":"value"}""")
                    .build(),
            )
            val latch = CountDownLatch(1)
            val result = AtomicReference<SettingsFetchResult>()
            val gateway = OkHttpAdversGateway(
                restBaseUrl = server.url("/").toString().trimEnd('/'),
            )

            gateway.requestSettings("12345", "test-session-token") {
                result.set(it)
                latch.countDown()
            }

            assertTrue(latch.await(5, TimeUnit.SECONDS))
            assertFalse(result.get().isSuccess)
            assertEquals(200, result.get().httpCode)
            assertNull(result.get().settings)
            assertFalse(result.get().message.contains("value"))
        } finally {
            server.close()
        }
    }

    @Test(timeout = 10_000)
    fun rejectsInvalidDeviceIdWithoutMakingHttpRequest() {
        val server = MockWebServer()
        server.start()
        try {
            val gateway = OkHttpAdversGateway(
                restBaseUrl = server.url("/").toString().trimEnd('/'),
            )
            val results = mutableListOf<SessionValidationResult>()

            gateway.validateSession("not-an-id", "token", results::add)

            assertEquals(1, results.size)
            assertFalse(results[0].isValid)
            assertEquals(0, server.requestCount)
        } finally {
            server.close()
        }
    }
}
