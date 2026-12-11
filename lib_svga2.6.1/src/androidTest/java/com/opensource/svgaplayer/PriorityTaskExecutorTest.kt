package com.opensource.svgaplayer

import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import java.util.concurrent.CountDownLatch
import java.util.concurrent.TimeUnit
import java.util.concurrent.atomic.AtomicInteger

@RunWith(AndroidJUnit4::class)
class PriorityTaskExecutorTest {

    @Test
    fun cancelQueuedTaskImmediatelyReleasesCapacity() {
        val executor = PriorityTaskExecutor("svga-cancel-test", 1, 1)
        val runningStarted = CountDownLatch(1)
        val releaseRunning = CountDownLatch(1)
        val canceledTaskRan = CountDownLatch(1)
        val nextTaskRan = CountDownLatch(1)
        val rejected = AtomicInteger()

        try {
            executor.execute(0, {
                runningStarted.countDown()
                releaseRunning.await(5, TimeUnit.SECONDS)
            }, { rejected.incrementAndGet() })
            assertTrue(runningStarted.await(2, TimeUnit.SECONDS))

            val canceled = executor.execute(4, {
                canceledTaskRan.countDown()
            }, { rejected.incrementAndGet() })
            assertTrue(executor.stats().contains("queued=1"))

            canceled.cancel()
            assertTrue(executor.stats().contains("queued=0"))

            executor.execute(4, {
                nextTaskRan.countDown()
            }, { rejected.incrementAndGet() })
            releaseRunning.countDown()

            assertTrue(nextTaskRan.await(2, TimeUnit.SECONDS))
            assertFalse(canceledTaskRan.await(200, TimeUnit.MILLISECONDS))
            assertEquals(0, rejected.get())
        } finally {
            releaseRunning.countDown()
            executor.shutdown()
        }
    }
}
