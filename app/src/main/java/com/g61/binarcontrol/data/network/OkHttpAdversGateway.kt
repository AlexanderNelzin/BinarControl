package com.g61.binarcontrol.data.network

import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.Response
import okhttp3.WebSocket
import okhttp3.WebSocketListener

class OkHttpAdversGateway(
    private val client: OkHttpClient = OkHttpClient(),
    private val restBaseUrl: String = DEFAULT_REST_BASE_URL,
    private val webSocketUrl: String = DEFAULT_WEBSOCKET_URL,
) : AdversGateway {
    @Volatile
    private var webSocket: WebSocket? = null

    @Volatile
    private var eventListener: ((AdversGatewayEvent) -> Unit)? = null

    override fun validateSession(
        deviceId: String,
        sessionToken: String,
        callback: (SessionValidationResult) -> Unit,
    ) {
        if (deviceId.isBlank() || !deviceId.all(Char::isDigit)) {
            callback(SessionValidationResult(0, false, "Проверьте Id модема"))
            return
        }

        if (sessionToken.isBlank()) {
            refreshSession(deviceId) { refreshResult ->
                val refreshedToken = refreshResult.sessionToken
                if (refreshedToken == null) {
                    callback(
                        SessionValidationResult(
                            httpCode = refreshResult.httpCode,
                            isValid = false,
                            message = refreshResult.message,
                        ),
                    )
                } else {
                    requestHeaterInfo(
                        deviceId = deviceId,
                        sessionToken = refreshedToken,
                        refreshedSessionToken = refreshedToken,
                        allowRefresh = false,
                        callback = callback,
                    )
                }
            }
            return
        }

        requestHeaterInfo(deviceId, sessionToken, callback = callback)
    }

    private fun requestHeaterInfo(
        deviceId: String,
        sessionToken: String,
        refreshedSessionToken: String? = null,
        allowRefresh: Boolean = true,
        callback: (SessionValidationResult) -> Unit,
    ) {
        val request = buildRequest {
            url("${restBaseUrl.trimEnd('/')}/api/heaters/info/")
            header("Content-Type", "application/json")
            header("Pairing", sessionToken)
            get()
        } ?: run {
            callback(
                SessionValidationResult(
                    0,
                    false,
                    "Некорректный адрес сервера",
                    refreshedSessionToken,
                ),
            )
            return
        }

        client.newCall(request).enqueue(object : okhttp3.Callback {
            override fun onFailure(call: okhttp3.Call, e: java.io.IOException) {
                callback(
                    SessionValidationResult(
                        0,
                        false,
                        "Не удалось связаться с сервером",
                        refreshedSessionToken,
                    ),
                )
            }

            override fun onResponse(call: okhttp3.Call, response: Response) {
                response.use {
                    val code = it.code
                    if (code == 401 && allowRefresh) {
                        refreshSession(deviceId) { refreshResult ->
                            val newToken = refreshResult.sessionToken
                            if (newToken == null) {
                                callback(
                                    SessionValidationResult(
                                        httpCode = refreshResult.httpCode,
                                        isValid = false,
                                        message = refreshResult.message,
                                    ),
                                )
                            } else {
                                requestHeaterInfo(
                                    deviceId = deviceId,
                                    sessionToken = newToken,
                                    refreshedSessionToken = newToken,
                                    allowRefresh = false,
                                    callback = callback,
                                )
                            }
                        }
                    } else {
                        callback(
                            SessionValidationResult(
                                httpCode = code,
                                isValid = code == 200,
                                message = when (code) {
                                    200 -> if (refreshedSessionToken == null) {
                                        "REST-проверка успешна"
                                    } else {
                                        "Session-токен обновлён, REST-проверка успешна"
                                    }

                                    401 -> "Токен отклонён сервером (HTTP 401)"
                                    409 -> "Устройство не найдено сервером (HTTP 409)"
                                    else -> "Сервер вернул HTTP $code"
                                },
                                refreshedSessionToken = refreshedSessionToken,
                            ),
                        )
                    }
                }
            }
        })
    }

    private fun refreshSession(
        deviceId: String,
        callback: (RefreshSessionResult) -> Unit,
    ) {
        val request = buildRequest {
            url("${restBaseUrl.trimEnd('/')}/api/auth/modem_session/")
            header("Content-Type", "application/json")
            header("Id", deviceId)
            method("HEAD", null)
        } ?: run {
            callback(RefreshSessionResult(0, null, "Некорректный адрес сервера"))
            return
        }

        client.newCall(request).enqueue(object : okhttp3.Callback {
            override fun onFailure(call: okhttp3.Call, e: java.io.IOException) {
                callback(
                    RefreshSessionResult(
                        0,
                        null,
                        "Не удалось обновить session-токен",
                    ),
                )
            }

            override fun onResponse(call: okhttp3.Call, response: Response) {
                response.use {
                    val code = it.code
                    val token = it.header("Token")
                        ?.trim()
                        ?.removeSurrounding("\"")
                        ?.takeIf(String::isNotBlank)
                    val message = when {
                        code == 409 -> "Устройство не найдено сервером (HTTP 409)"
                        !it.isSuccessful -> "Не удалось обновить session-токен (HTTP $code)"
                        token == null -> "Сервер не вернул новый session-токен"
                        else -> "Session-токен получен"
                    }
                    callback(
                        RefreshSessionResult(
                            httpCode = code,
                    sessionToken = token?.takeIf { it.isNotBlank() && code == 200 },
                            message = message,
                        ),
                    )
                }
            }
        })
    }

    private fun buildRequest(
        configure: Request.Builder.() -> Unit,
    ): Request? = runCatching {
        Request.Builder().apply(configure).build()
    }.getOrNull()

    override fun connect(
        deviceId: String,
        listener: (AdversGatewayEvent) -> Unit,
    ) {
        if (deviceId.isBlank() || !deviceId.all(Char::isDigit)) {
            listener(AdversGatewayEvent.Failure("Проверьте Id модема"))
            return
        }

        disconnect()
        eventListener = listener
        val request = runCatching { Request.Builder().url(webSocketUrl).build() }
            .getOrElse {
                listener(AdversGatewayEvent.Failure("Некорректный адрес WebSocket"))
                return
            }

        client.newWebSocket(
            request,
            object : WebSocketListener() {
                override fun onOpen(webSocket: WebSocket, response: Response) {
                    this@OkHttpAdversGateway.webSocket = webSocket
                    val sent = webSocket.send("""{"Id":"$deviceId"}""")
                    if (sent) {
                        listener(AdversGatewayEvent.Connected)
                    } else {
                        listener(AdversGatewayEvent.Failure("Не удалось отправить Id по WebSocket"))
                    }
                }

                override fun onMessage(webSocket: WebSocket, text: String) {
                    val parsed = AdversWsMessageParser.parse(text)
                    if (parsed != null) {
                        listener(AdversGatewayEvent.Message(parsed))
                    }
                }

                override fun onClosed(webSocket: WebSocket, code: Int, reason: String) {
                    this@OkHttpAdversGateway.webSocket = null
                    listener(AdversGatewayEvent.Disconnected)
                }

                override fun onFailure(webSocket: WebSocket, t: Throwable, response: Response?) {
                    this@OkHttpAdversGateway.webSocket = null
                    listener(
                        AdversGatewayEvent.Failure(
                            message = "WebSocket-соединение потеряно",
                            httpCode = response?.code,
                        ),
                    )
                }
            },
        )
    }

    override fun requestCurrentState(deviceId: String): Boolean {
        if (deviceId.isBlank() || !deviceId.all(Char::isDigit)) return false
        val socket = webSocket ?: return false
        return socket.send("""{"Id":"$deviceId"}""")
    }

    override fun send(command: HeaterCommand): Boolean {
        val socket = webSocket ?: return false
        return socket.send("""{"Response":{"Command":"${command.wireValue}"}}""")
    }

    override fun requestSettings(
        deviceId: String,
        sessionToken: String,
        callback: (SettingsFetchResult) -> Unit,
    ) {
        if (deviceId.isBlank() || !deviceId.all(Char::isDigit)) {
            callback(SettingsFetchResult(0, false, "Проверьте Id модема"))
            return
        }
        if (sessionToken.isBlank()) {
            callback(SettingsFetchResult(0, false, "Нет session-токена для запроса настроек"))
            return
        }
        requestSettingsInternal(
            deviceId = deviceId,
            sessionToken = sessionToken,
            refreshedSessionToken = null,
            allowRefresh = true,
            callback = callback,
        )
    }

    private fun requestSettingsInternal(
        deviceId: String,
        sessionToken: String,
        refreshedSessionToken: String?,
        allowRefresh: Boolean,
        callback: (SettingsFetchResult) -> Unit,
    ) {
        val request = buildRequest {
            url("${restBaseUrl.trimEnd('/')}/api/settings/")
            header("Content-Type", "application/json")
            header("Pairing", sessionToken)
            get()
        } ?: run {
            callback(
                SettingsFetchResult(
                    httpCode = 0,
                    isSuccess = false,
                    message = "Некорректный адрес сервера",
                    refreshedSessionToken = refreshedSessionToken,
                ),
            )
            return
        }

        client.newCall(request).enqueue(object : okhttp3.Callback {
            override fun onFailure(call: okhttp3.Call, e: java.io.IOException) {
                callback(
                    SettingsFetchResult(
                        httpCode = 0,
                        isSuccess = false,
                        message = "Не удалось получить настройки котла",
                        refreshedSessionToken = refreshedSessionToken,
                    ),
                )
            }

            override fun onResponse(call: okhttp3.Call, response: Response) {
                response.use {
                    val code = it.code
                    if (code == 401 && allowRefresh) {
                        refreshSession(deviceId) { refreshResult ->
                            val newToken = refreshResult.sessionToken
                            if (newToken == null) {
                                callback(
                                    SettingsFetchResult(
                                        httpCode = refreshResult.httpCode,
                                        isSuccess = false,
                                        message = refreshResult.message,
                                    ),
                                )
                            } else {
                                requestSettingsInternal(
                                    deviceId = deviceId,
                                    sessionToken = newToken,
                                    refreshedSessionToken = newToken,
                                    allowRefresh = false,
                                    callback = callback,
                                )
                            }
                        }
                        return
                    }
                    if (code == 200) {
                        val body = runCatching { it.body.string() }.getOrDefault("")
                        val settings = BoilerSettingsParser.parse(body)
                        callback(
                            SettingsFetchResult(
                                httpCode = code,
                                isSuccess = settings != null,
                                message = if (settings != null) {
                                    "Настройки котла получены"
                                } else {
                                    "Ответ сервера не содержит известных параметров котла"
                                },
                                settings = settings,
                                refreshedSessionToken = refreshedSessionToken,
                            ),
                        )
                    } else {
                        callback(
                            SettingsFetchResult(
                                httpCode = code,
                                isSuccess = false,
                                message = when (code) {
                                    401 -> "Токен отклонён сервером (HTTP 401)"
                                    409 -> "Устройство не найдено сервером (HTTP 409)"
                                    else -> "Сервер вернул HTTP $code при запросе настроек"
                                },
                                refreshedSessionToken = refreshedSessionToken,
                            ),
                        )
                    }
                }
            }
        })
    }

    override fun disconnect() {
        val oldSocket = webSocket
        webSocket = null
        eventListener = null
        oldSocket?.close(1000, "client disconnect")
    }

    private data class RefreshSessionResult(
        val httpCode: Int,
        val sessionToken: String?,
        val message: String,
    )

    private companion object {
        const val DEFAULT_REST_BASE_URL = "https://rds2.advers.ru"
        const val DEFAULT_WEBSOCKET_URL = "wss://rds2.advers.ru/socket/heaters/state/"
    }
}
