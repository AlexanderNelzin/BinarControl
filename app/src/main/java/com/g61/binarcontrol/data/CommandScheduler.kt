package com.g61.binarcontrol.data

import java.util.concurrent.Executors
import java.util.concurrent.TimeUnit

fun interface Cancellable {
    fun cancel()
}

fun interface CommandScheduler {
    fun schedule(delayMs: Long, task: () -> Unit): Cancellable
}

object AndroidCommandScheduler : CommandScheduler {
    private val executor = Executors.newSingleThreadScheduledExecutor { runnable ->
        Thread(runnable, "binar-command-timeout").apply { isDaemon = true }
    }

    override fun schedule(delayMs: Long, task: () -> Unit): Cancellable {
        val future = executor.schedule({ task() }, delayMs, TimeUnit.MILLISECONDS)
        return Cancellable { future.cancel(false) }
    }
}
