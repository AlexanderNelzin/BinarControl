package com.g61.binarcontrol

import com.g61.binarcontrol.data.Cancellable
import com.g61.binarcontrol.data.CommandScheduler
import com.g61.binarcontrol.data.timer.RecirculationForegroundServiceController

internal class FakeCommandScheduler : CommandScheduler {
    class ScheduledTask(
        val delayMs: Long,
        val task: () -> Unit,
    ) : Cancellable {
        var cancelled = false
        override fun cancel() {
            cancelled = true
        }
    }

    val tasks = mutableListOf<ScheduledTask>()

    override fun schedule(delayMs: Long, task: () -> Unit): Cancellable =
        ScheduledTask(delayMs, task).also { tasks += it }

    fun activeTasks(delayMs: Long): List<ScheduledTask> =
        tasks.filter { !it.cancelled && it.delayMs == delayMs }

    fun fireLast(delayMs: Long) {
        val task = activeTasks(delayMs).lastOrNull() ?: return
        task.cancelled = true
        task.task()
    }

    fun fireAll(delayMs: Long) {
        activeTasks(delayMs).toList().forEach { task ->
            task.cancelled = true
            task.task()
        }
    }
}

internal class FakeRecirculationForegroundServiceController :
    RecirculationForegroundServiceController {
    val waitingDurations = mutableListOf<Int>()
    val countdownUpdates = mutableListOf<Long>()
    var stopPendingCount = 0
    var stopCount = 0
    var shouldStart = true

    override fun startWaiting(durationMinutes: Int): Boolean {
        waitingDurations += durationMinutes
        return shouldStart
    }

    override fun showCountdown(remainingSeconds: Long) {
        countdownUpdates += remainingSeconds
    }

    override fun showStopPending() {
        stopPendingCount++
    }

    override fun stop() {
        stopCount++
    }
}
