package com.opensource.svgaplayer.utils

import android.content.Intent
import android.view.View
import android.view.ViewTreeObserver
import android.widget.FrameLayout
import android.widget.ImageView
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import java.util.concurrent.CountDownLatch
import java.util.concurrent.TimeUnit

@RunWith(AndroidJUnit4::class)
class AnimationTargetLifecycleTest {
    private val instrumentation = InstrumentationRegistry.getInstrumentation()

    @Test
    fun detachBeforeFirstLayoutResumesPendingRequestOnReattach() = withActivity { activity ->
        val delivered = CountDownLatch(1)
        val sizes = mutableListOf<Pair<Int, Int>>()
        lateinit var target: ImageView
        onMain {
            target = ImageView(activity)
            activity.container.addView(target, FrameLayout.LayoutParams(0, 0))
            assertTrue(target.isAttachedToWindow)
            assertEquals(0, target.width)
            AnimationTargetSize.withSize(target) { width, height ->
                sizes.add(width to height)
                delivered.countDown()
            }
            assertTrue(sizes.isEmpty())

            activity.container.removeView(target)
            assertFalse(target.isAttachedToWindow)
            activity.container.addView(target, FrameLayout.LayoutParams(180, 90))
            assertTrue(target.isAttachedToWindow)
        }
        assertTrue("Size callback was not restored after reattachment", delivered.await(5, TimeUnit.SECONDS))

        val nextDraw = CountDownLatch(1)
        onMain {
            assertEquals(listOf(180 to 90), sizes)
            signalNextDraw(target, nextDraw)
            target.requestLayout()
            target.invalidate()
        }
        assertTrue("Reattached view did not draw", nextDraw.await(5, TimeUnit.SECONDS))
        onMain { assertEquals(listOf(180 to 90), sizes) }
    }

    @Test
    fun cancellationWhileDetachedPreventsDeliveryAfterReattach() = withActivity { activity ->
        val reattachedDraw = CountDownLatch(1)
        val sizes = mutableListOf<Pair<Int, Int>>()
        onMain {
            val target = ImageView(activity)
            activity.container.addView(target, FrameLayout.LayoutParams(0, 0))
            assertTrue(target.isAttachedToWindow)
            AnimationTargetSize.withSize(target) { width, height -> sizes.add(width to height) }

            activity.container.removeView(target)
            assertFalse(target.isAttachedToWindow)
            AnimationTargetSize.cancel(target)
            activity.container.addView(target, FrameLayout.LayoutParams(180, 90))
            assertTrue(target.isAttachedToWindow)
            signalNextDraw(target, reattachedDraw)
        }
        assertTrue("Reattached view did not draw", reattachedDraw.await(5, TimeUnit.SECONDS))
        onMain { assertTrue("A cancelled request was delivered after reattachment", sizes.isEmpty()) }
    }

    private fun signalNextDraw(target: View, latch: CountDownLatch) {
        target.viewTreeObserver.addOnPreDrawListener(object : ViewTreeObserver.OnPreDrawListener {
            override fun onPreDraw(): Boolean {
                target.viewTreeObserver.removeOnPreDrawListener(this)
                latch.countDown()
                return true
            }
        })
    }

    private fun withActivity(action: (TargetSizeTestActivity) -> Unit) {
        val intent = Intent(instrumentation.context, TargetSizeTestActivity::class.java)
            .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        val activity = instrumentation.startActivitySync(intent) as TargetSizeTestActivity
        try {
            instrumentation.waitForIdleSync()
            action(activity)
        } finally {
            instrumentation.runOnMainSync { activity.finish() }
            instrumentation.waitForIdleSync()
        }
    }

    private fun onMain(action: () -> Unit) {
        var failure: Throwable? = null
        instrumentation.runOnMainSync {
            try {
                action()
            } catch (error: Throwable) {
                failure = error
            }
        }
        failure?.let { throw it }
    }
}
