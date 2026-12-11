package com.opensource.svgaplayer

import java.util.concurrent.PriorityBlockingQueue
import java.util.concurrent.ThreadPoolExecutor
import java.util.concurrent.TimeUnit
import java.util.concurrent.atomic.AtomicBoolean
import java.util.concurrent.atomic.AtomicInteger
import java.util.concurrent.atomic.AtomicLong

internal interface CancelableExecution {
    fun cancel()
}

/** Bounded priority executor that never silently discards queued work. */
internal class PriorityTaskExecutor(
    threadName: String,
    threadCount: Int,
    private val capacity: Int
) {
    private val sequence = AtomicLong()
    private val threadIndex = AtomicInteger()
    private val lock = Any()
    private val queue = PriorityBlockingQueue<Runnable>()
    private val executor = ThreadPoolExecutor(
        threadCount.coerceAtLeast(1), threadCount.coerceAtLeast(1), 30L,
        TimeUnit.SECONDS, queue,
        { runnable -> Thread(runnable, "$threadName-${threadIndex.getAndIncrement()}") }
    )

    fun execute(priority: Int, action: () -> Unit, rejected: () -> Unit): CancelableExecution {
        lateinit var task: PrioritizedTask
        task = PrioritizedTask(priority, sequence.getAndIncrement(), action, rejected) {
            synchronized(lock) {
                queue.remove(task)
            }
        }
        synchronized(lock) {
            if (queue.size >= capacity.coerceAtLeast(1)) {
                val worst = queue.filterIsInstance<PrioritizedTask>()
                    .maxWithOrNull(compareBy<PrioritizedTask> { it.priority }.thenBy { it.sequence })
                if (worst == null || worst.priority <= task.priority) {
                    task.reject()
                    return task
                }
                if (queue.remove(worst)) worst.reject()
            }
            try {
                executor.execute(task)
            } catch (error: Throwable) {
                task.reject()
            }
        }
        return task
    }

    fun shutdown() {
        executor.shutdownNow()
        queue.filterIsInstance<PrioritizedTask>().forEach { it.reject() }
        queue.clear()
    }

    fun stats(): String = "active=${executor.activeCount},queued=${queue.size},capacity=$capacity"

    private class PrioritizedTask(
        val priority: Int,
        val sequence: Long,
        private val action: () -> Unit,
        private val rejected: () -> Unit,
        private val removeFromQueue: () -> Unit
    ) : Runnable, Comparable<PrioritizedTask>, CancelableExecution {
        private val terminal = AtomicBoolean(false)

        override fun compareTo(other: PrioritizedTask): Int {
            val priorityCompare = priority.compareTo(other.priority)
            return if (priorityCompare != 0) priorityCompare else sequence.compareTo(other.sequence)
        }

        override fun run() {
            if (!terminal.compareAndSet(false, true)) return
            action()
        }

        override fun cancel() {
            if (terminal.compareAndSet(false, true)) removeFromQueue()
        }

        fun reject() {
            if (terminal.compareAndSet(false, true)) rejected()
        }
    }
}
