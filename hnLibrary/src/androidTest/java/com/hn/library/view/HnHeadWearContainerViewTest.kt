package com.hn.library.view

import android.content.Context
import android.view.View
import android.widget.FrameLayout
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import com.facebook.common.util.UriUtil
import com.facebook.drawee.backends.pipeline.Fresco
import com.hn.library.R
import com.opensource.svgaplayer.SVGADrawable
import com.opensource.svgaplayer.SVGAImageView
import com.opensource.svgaplayer.SVGAParser
import com.opensource.svgaplayer.SVGAVideoEntity
import com.opensource.svgaplayer.utils.AnimationTargetSize
import org.json.JSONObject
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertSame
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class HnHeadWearContainerViewTest {
    private val instrumentation = InstrumentationRegistry.getInstrumentation()
    private val firstUrl = "https://example.invalid/first.svga"
    private val secondUrl = "https://example.invalid/second.svga"

    @Test
    fun loadedFrameSurvivesTemporaryReattachmentWithoutReloading() = withHeadWear { activity, view ->
        view.loadSVGAUrl(firstUrl)
        val loaded = video(activity)
        view.requests.single().callback.onComplete(loaded)
        assertTrue(view.svga.drawable is SVGADrawable)

        activity.container.removeView(view)
        assertFalse(view.isAttachedToWindow)
        assertSame(loaded, view.currentVideo())
        activity.container.addView(view)
        assertTrue(view.isAttachedToWindow)
        assertEquals(listOf(firstUrl), view.requests.map { it.url })
        assertSame(loaded, view.currentVideo())
        assertEquals(View.VISIBLE, view.svga.visibility)
    }

    @Test
    fun resultReceivedWhileDetachedIsKeptForReattachment() = withHeadWear { activity, view ->
        view.loadSVGAUrl(firstUrl)
        val detachedRequest = view.requests.single()
        activity.container.removeView(view)
        val loaded = video(activity)
        detachedRequest.callback.onComplete(loaded)
        assertSame(loaded, view.currentVideo())
        assertTrue(view.svga.drawable is SVGADrawable)

        activity.container.addView(view)
        assertEquals(1, view.requests.size)
        assertSame(loaded, view.currentVideo())
        assertEquals(View.VISIBLE, view.svga.visibility)
    }

    @Test
    fun pauseAndResumeKeepsDecodedFrame() = withHeadWear { activity, view ->
        view.loadSVGAUrl(firstUrl)
        val loaded = video(activity)
        view.requests.single().callback.onComplete(loaded)
        view.pauseAnim()
        assertSame(loaded, view.currentVideo())
        assertTrue(view.svga.drawable is SVGADrawable)

        view.resumeAnim()
        assertSame(loaded, view.currentVideo())
        assertTrue(view.svga.drawable is SVGADrawable)
    }

    @Test
    fun inFlightRequestCanCompleteAfterReattachment() = withHeadWear { activity, view ->
        view.loadSVGAUrl(firstUrl)
        val detachedRequest = view.requests.single()
        activity.container.removeView(view)
        activity.container.addView(view)
        assertEquals(1, view.requests.size)

        val restored = video(activity)
        detachedRequest.callback.onComplete(restored)
        assertSame(restored, view.currentVideo())
    }

    @Test
    fun oldFrameResultCannotReplaceNewSelection() = withHeadWear { activity, view ->
        view.loadSVGAUrl(firstUrl)
        val oldRequest = view.requests.single()
        view.loadSVGAUrl(secondUrl)
        val selected = video(activity)
        view.requests.last().callback.onComplete(selected)

        oldRequest.callback.onComplete(video(activity))
        assertSame(selected, view.currentVideo())
    }

    @Test
    fun clearingThenLoadingSameUrlRejectsEarlierRequest() = withHeadWear { activity, view ->
        view.loadSVGAUrl(firstUrl)
        val clearedRequest = view.requests.single()
        view.clearFrescoUrl()
        clearedRequest.callback.onComplete(video(activity))
        assertNull(view.svga.drawable)

        view.loadSVGAUrl(firstUrl)
        assertEquals(2, view.requests.size)
        val selected = video(activity)
        view.requests.last().callback.onComplete(selected)
        clearedRequest.callback.onComplete(video(activity))
        assertSame(selected, view.currentVideo())
    }

    @Test
    fun switchingToLocalResourceInvalidatesPendingSvga() = withHeadWear { activity, view ->
        view.loadSVGAUrl(firstUrl)
        val oldRequest = view.requests.single()
        view.loadFrescoRes(0)
        oldRequest.callback.onComplete(video(activity))

        assertNull(view.svga.drawable)
        assertEquals(View.GONE, view.svga.visibility)
        assertEquals(View.VISIBLE, view.ivHeadWear.visibility)
        activity.container.removeView(view)
        activity.container.addView(view)
        assertEquals(1, view.requests.size)
    }

    @Test
    fun stopAndClearInvalidatesPendingResultAndAllowsSameUrlReload() = withHeadWear { activity, view ->
        view.loadSVGAUrl(firstUrl)
        val oldRequest = view.requests.single()
        view.stopAndClearAnim()
        oldRequest.callback.onComplete(video(activity))
        assertNull(view.svga.drawable)

        activity.container.removeView(view)
        activity.container.addView(view)
        assertEquals(1, view.requests.size)
        view.loadSVGAUrl(firstUrl)
        assertEquals(2, view.requests.size)
        val selected = video(activity)
        view.requests.last().callback.onComplete(selected)
        assertSame(selected, view.currentVideo())
    }

    @Test
    fun emptyFrameSelectionInvalidatesPendingResult() = withHeadWear { activity, view ->
        view.loadSVGAUrl(firstUrl)
        val oldRequest = view.requests.single()
        view.loadUrl("", "")
        oldRequest.callback.onComplete(video(activity))
        assertNull(view.svga.drawable)
        assertEquals(View.INVISIBLE, view.visibility)

        activity.container.removeView(view)
        activity.container.addView(view)
        assertEquals(1, view.requests.size)
    }

    @Test
    fun failedRequestCanRetrySameUrl() = withHeadWear { activity, view ->
        view.loadSVGAUrl(firstUrl)
        view.requests.single().callback.onError()
        view.loadSVGAUrl(firstUrl)
        assertEquals(2, view.requests.size)

        val retried = video(activity)
        view.requests.last().callback.onComplete(retried)
        assertSame(retried, view.currentVideo())
    }

    @Test
    fun failedSvgaFallsBackToStaticFrame() = withHeadWear { _, view ->
        view.loadUrl("https://example.invalid/frame.gif", firstUrl)
        view.requests.single().callback.onError()

        assertEquals(View.VISIBLE, view.visibility)
        assertEquals(View.GONE, view.svga.visibility)
        assertEquals(View.VISIBLE, view.findViewById<View>(R.id.mIvWear).visibility)
    }

    @Test
    fun recoverableFailureWithStaticFallbackRetriesSvgaOnForeground() = withHeadWear { activity, view ->
        view.loadUrl("https://example.invalid/frame.gif", firstUrl)
        view.requests.single().callback.onError()
        assertEquals(1, view.requests.size)

        HnHeadWearContainerView.resumeViewsOnRoomForeground(activity.container)
        view.resumeAnim()
        assertEquals(2, view.requests.size)

        val recovered = video(activity)
        view.requests.last().callback.onComplete(recovered)
        assertSame(recovered, view.currentVideo())
        assertEquals(View.VISIBLE, view.svga.visibility)
    }

    @Test
    fun failedSvgaWithoutFallbackHidesEmptyAnimationView() = withHeadWear { _, view ->
        view.loadSVGAUrl(firstUrl)
        view.requests.single().callback.onError()

        assertEquals(View.GONE, view.svga.visibility)
        assertEquals(View.GONE, view.findViewById<View>(R.id.mIvWear).visibility)
    }

    @Test
    fun staticFrameRebindsWhenViewBecomesVisibleAfterForegroundResume() = withHeadWear { activity, view ->
        val frameUrl = "https://example.invalid/frame.png"
        view.loadFrescoUrl(frameUrl)
        view.ivHeadWear.controller = null
        view.visibility = View.INVISIBLE

        HnHeadWearContainerView.resumeViewsOnRoomForeground(activity.container)
        assertNull(view.ivHeadWear.controller)

        view.visibility = View.VISIBLE
        assertTrue(view.ivHeadWear.controller != null)
    }

    @Test
    fun repeatedActiveUrlDoesNotDecodeAgain() = withHeadWear { activity, view ->
        view.loadSVGAUrl(firstUrl)
        view.loadSVGAUrl(firstUrl)
        assertEquals(1, view.requests.size)
        view.requests.single().callback.onComplete(video(activity))
        view.loadSVGAUrl(firstUrl)
        assertEquals(1, view.requests.size)
    }

    @Test
    fun staleFailureCannotResetNewerRequestForSameUrl() = withHeadWear { activity, view ->
        view.loadSVGAUrl(firstUrl)
        val oldRequest = view.requests.single()
        view.clearFrescoUrl()
        view.loadSVGAUrl(firstUrl)
        oldRequest.callback.onError()
        view.loadSVGAUrl(firstUrl)
        assertEquals(2, view.requests.size)

        val selected = video(activity)
        view.requests.last().callback.onComplete(selected)
        assertSame(selected, view.currentVideo())
    }

    @Test
    fun clearFrescoUrlClearsImageControllerAndUrlTag() = withHeadWear { _, view ->
        seedLocalImage(view)
        view.clearFrescoUrl()
        assertNull(view.ivHeadWear.controller)
        assertNull(view.ivHeadWear.getTag(R.id.tag_room_seat_item))
    }

    @Test
    fun clearFrescoCacheUrlClearsImageControllerAndUrlTag() = withHeadWear { _, view ->
        seedLocalImage(view)
        view.clearFrescoCacheUrl()
        assertNull(view.ivHeadWear.controller)
        assertNull(view.ivHeadWear.getTag(R.id.tag_room_seat_item))
    }

    @Test
    fun clearingCancelsPendingSizeCallbacksForBothImageViews() = withHeadWear { _, view ->
        view.svga.layoutParams = FrameLayout.LayoutParams(0, 0)
        view.ivHeadWear.layoutParams = FrameLayout.LayoutParams(0, 0)
        var callbacks = 0
        AnimationTargetSize.withSize(view.svga) { _, _ -> callbacks++ }
        AnimationTargetSize.withSize(view.ivHeadWear) { _, _ -> callbacks++ }
        assertEquals(0, callbacks)

        view.clearFrescoUrl()
        view.svga.layoutParams = FrameLayout.LayoutParams(120, 120)
        view.ivHeadWear.layoutParams = FrameLayout.LayoutParams(120, 120)
        view.viewTreeObserver.dispatchOnPreDraw()
        assertEquals(0, callbacks)
    }

    private fun seedLocalImage(view: TestHeadWearView) {
        val uri = UriUtil.getUriForResourceId(android.R.drawable.ic_menu_help)
        view.ivHeadWear.controller = Fresco.newDraweeControllerBuilder().setUri(uri).build()
        view.ivHeadWear.setTag(R.id.tag_room_seat_item, "https://example.invalid/frame.gif")
    }

    private fun video(context: Context) = SVGAVideoEntity(
        JSONObject("""{"movie":{"viewBox":{"width":16,"height":16},"fps":20,"frames":1},"images":{},"sprites":[]}"""),
        context.cacheDir
    )

    private fun withHeadWear(action: (HeadWearTestActivity, TestHeadWearView) -> Unit) {
        val activity = launchTestActivity()
        var failure: Throwable? = null
        try {
            instrumentation.runOnMainSync {
                try {
                    val view = TestHeadWearView(activity)
                    activity.container.addView(view, FrameLayout.LayoutParams(120, 120))
                    assertTrue(view.isAttachedToWindow)
                    action(activity, view)
                } catch (error: Throwable) {
                    failure = error
                }
            }
        } finally {
            instrumentation.runOnMainSync { activity.finish() }
        }
        failure?.let { throw it }
    }

    private fun launchTestActivity(): HeadWearTestActivity {
        HeadWearTestActivity.current.get()?.let { return it }
        instrumentation.uiAutomation.executeShellCommand(
            "am start -W -n ${instrumentation.targetContext.packageName}/com.hn.library.view.HeadWearTestActivity"
        ).use { descriptor ->
            descriptor.fileDescriptor?.let { java.io.FileInputStream(it).use { stream -> stream.readBytes() } }
        }
        repeat(100) {
            HeadWearTestActivity.current.get()?.let { return it }
            Thread.sleep(50)
        }
        throw AssertionError("HeadWearTestActivity did not launch")
    }

    private class TestHeadWearView(context: Context) : HnHeadWearContainerView(context) {
        val requests = mutableListOf<Request>()
        val svga: SVGAImageView
            get() = findViewById(R.id.mSVGAWear)

        override fun decodeSvga(url: String, callback: SVGAParser.ParseCompletion) {
            requests.add(Request(url, callback))
        }

        fun currentVideo(): SVGAVideoEntity? = (svga.drawable as? SVGADrawable)?.videoItem
    }

    private data class Request(val url: String, val callback: SVGAParser.ParseCompletion)
}
