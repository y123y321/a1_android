package com.opensource.svgaplayer.utils

import android.content.Context
import android.view.View
import android.view.ViewGroup
import android.widget.FrameLayout
import android.widget.ImageView
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import kotlin.math.roundToInt

@RunWith(AndroidJUnit4::class)
class AnimationTargetSizeTest {
    private val instrumentation = InstrumentationRegistry.getInstrumentation()
    private val context: Context get() = instrumentation.targetContext

    @Test
    fun fixedLayoutUsesPixelDimensionsWithoutPadding() = onMain {
        val density = context.resources.displayMetrics.density
        fun dp(value: Int) = (value * density).roundToInt()
        val target = View(context).apply {
            layoutParams = ViewGroup.LayoutParams(dp(80), dp(60))
            setPadding(dp(3), dp(4), dp(5), dp(6))
        }
        val sizes = collect(target)

        assertEquals(listOf(Size(dp(80) - dp(3) - dp(5), dp(60) - dp(4) - dp(6))), sizes)
    }

    @Test
    fun matchParentExcludesParentPaddingMarginsAndTargetPadding() = onMain {
        val parent = FrameLayout(context).apply {
            layoutParams = ViewGroup.LayoutParams(500, 300)
            setPadding(10, 20, 30, 40)
        }
        val target = View(context).apply {
            setPadding(2, 3, 4, 5)
        }
        parent.addView(target, FrameLayout.LayoutParams(-1, -1).apply {
            setMargins(7, 11, 13, 17)
        })

        assertEquals(listOf(Size(434, 204)), collect(target))
    }

    @Test
    fun zeroDpWaitsForLayoutAndDeliversOnlyOnce() = onMain {
        val target = View(context).apply {
            layoutParams = ViewGroup.LayoutParams(0, 0)
            setPadding(2, 3, 4, 5)
        }
        val sizes = collect(target)
        target.viewTreeObserver.dispatchOnPreDraw()
        assertTrue(sizes.isEmpty())

        layout(target, 180, 90)
        target.viewTreeObserver.dispatchOnPreDraw()
        assertEquals(listOf(Size(174, 82)), sizes)

        layout(target, 200, 120)
        target.viewTreeObserver.dispatchOnPreDraw()
        assertEquals(1, sizes.size)
    }

    @Test
    fun emptyWrapContentUsesAvailableParentBoundsAfterLayout() = onMain {
        val parent = FrameLayout(context).apply {
            setPadding(10, 20, 30, 40)
        }
        val target = ImageView(context)
        parent.addView(target, FrameLayout.LayoutParams(-2, -2).apply {
            setMargins(7, 11, 13, 17)
        })
        val sizes = collect(target)
        assertTrue(sizes.isEmpty())

        layout(parent, 500, 300)
        assertEquals(0, target.width)
        assertEquals(0, target.height)
        target.viewTreeObserver.dispatchOnPreDraw()

        assertEquals(listOf(Size(440, 212)), sizes)
    }

    @Test
    fun cancellationRemovesAllPendingRequestsAndAllowsReuse() = onMain {
        val target = View(context).apply {
            layoutParams = ViewGroup.LayoutParams(0, 0)
        }
        val first = collect(target)
        val second = collect(target)
        AnimationTargetSize.cancel(target)
        layout(target, 180, 90)
        target.viewTreeObserver.dispatchOnPreDraw()

        assertTrue(first.isEmpty())
        assertTrue(second.isEmpty())
        assertEquals(listOf(Size(180, 90)), collect(target))
    }

    @Test
    fun cancellationDuringDeliveryStopsRemainingCallbacksInTheSameDispatch() = onMain {
        val target = View(context).apply {
            layoutParams = ViewGroup.LayoutParams(0, 0)
        }
        val first = mutableListOf<Size>()
        AnimationTargetSize.withSize(target) { width, height ->
            first.add(Size(width, height))
            AnimationTargetSize.cancel(target)
        }
        val second = collect(target)
        layout(target, 180, 90)
        target.viewTreeObserver.dispatchOnPreDraw()
        target.viewTreeObserver.dispatchOnPreDraw()

        assertEquals(listOf(Size(180, 90)), first)
        assertTrue(second.isEmpty())
    }

    @Test
    fun multipleRequestsForOneTargetAllReceiveTheMeasuredSizeOnce() = onMain {
        val target = View(context).apply {
            layoutParams = ViewGroup.LayoutParams(0, 0)
        }
        val first = collect(target)
        val second = collect(target)
        layout(target, 120, 70)
        target.viewTreeObserver.dispatchOnPreDraw()
        target.viewTreeObserver.dispatchOnPreDraw()

        assertEquals(listOf(Size(120, 70)), first)
        assertEquals(first, second)
    }

    @Test
    fun distinctTargetsKeepIndependentSizes() = onMain {
        val small = View(context).apply {
            layoutParams = ViewGroup.LayoutParams(0, 0)
        }
        val large = View(context).apply {
            layoutParams = ViewGroup.LayoutParams(0, 0)
        }
        val smallSizes = collect(small)
        val largeSizes = collect(large)
        layout(large, 720, 1280)
        large.viewTreeObserver.dispatchOnPreDraw()
        assertTrue(smallSizes.isEmpty())
        layout(small, 96, 96)
        small.viewTreeObserver.dispatchOnPreDraw()

        assertEquals(listOf(Size(96, 96)), smallSizes)
        assertEquals(listOf(Size(720, 1280)), largeSizes)
    }

    private fun collect(target: View): MutableList<Size> = mutableListOf<Size>().apply {
        AnimationTargetSize.withSize(target) { width, height -> add(Size(width, height)) }
    }

    private fun layout(view: View, width: Int, height: Int) {
        view.measure(
            View.MeasureSpec.makeMeasureSpec(width, View.MeasureSpec.EXACTLY),
            View.MeasureSpec.makeMeasureSpec(height, View.MeasureSpec.EXACTLY)
        )
        view.layout(0, 0, width, height)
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

    private data class Size(val width: Int, val height: Int)
}
