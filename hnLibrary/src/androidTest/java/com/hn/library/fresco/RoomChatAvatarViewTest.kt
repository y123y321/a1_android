package com.hn.library.fresco

import android.content.Context
import android.content.Intent
import android.graphics.drawable.Animatable
import android.view.MotionEvent
import android.view.View
import android.widget.FrameLayout
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import com.facebook.drawee.controller.BaseControllerListener
import com.facebook.drawee.interfaces.DraweeController
import com.facebook.drawee.interfaces.DraweeHierarchy
import com.facebook.imagepipeline.image.ImageInfo
import com.facebook.imagepipeline.request.ImageRequest
import com.hn.library.view.HeadWearTestActivity
import org.junit.Assert.*
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class RoomChatAvatarViewTest {
    private val instrumentation = InstrumentationRegistry.getInstrumentation()
    private val url = "https://example.invalid/avatar.jpg"

    @Test fun visibleGifWithJpgSuffixPlaysAndUsesTargetSize() = withAvatar { _, avatar ->
        avatar.bindAvatar(url)
        val request = avatar.requests.last()
        assertFalse(request.image.imageDecodeOptions.forceStaticImage)
        assertFalse(request.image.isMemoryCacheEnabled)
        assertEquals(80, request.image.resizeOptions!!.width)
        val animation = request.completeAnimated()
        assertTrue(animation.isRunning)
    }

    @Test fun clippingStopsAnimationAndReleasesControllerThenRestores() = withAvatar { _, avatar ->
        avatar.bindAvatar(url)
        val active = avatar.requests.last()
        val animation = active.completeAnimated()
        avatar.translationX = 10000f
        avatar.viewTreeObserver.dispatchOnPreDraw()
        assertFalse(animation.isRunning)
        assertNotSame(active.controller, avatar.controller)
        assertTrue(avatar.requests.last().image.imageDecodeOptions.forceStaticImage)
        assertTrue(avatar.requests.last().image.isMemoryCacheEnabled)
        avatar.translationX = 0f
        avatar.viewTreeObserver.dispatchOnPreDraw()
        assertFalse(avatar.requests.last().image.imageDecodeOptions.forceStaticImage)
        assertTrue(avatar.requests.last().completeAnimated().isRunning)
    }

    @Test fun parentVisibilityReleasesAnimation() = withAvatar { activity, avatar ->
        avatar.bindAvatar(url)
        val animation = avatar.requests.last().completeAnimated()
        activity.container.visibility = View.INVISIBLE
        assertFalse(animation.isRunning)
        assertTrue(avatar.requests.last().image.imageDecodeOptions.forceStaticImage)
        activity.container.visibility = View.VISIBLE
        avatar.viewTreeObserver.dispatchOnPreDraw()
        assertFalse(avatar.requests.last().image.imageDecodeOptions.forceStaticImage)
    }

    @Test fun detachReattachSameUrlRestoresWithoutBind() = withAvatar { activity, avatar ->
        avatar.bindAvatar(url)
        val animation = avatar.requests.last().completeAnimated()
        activity.container.removeView(avatar)
        assertFalse(animation.isRunning)
        assertTrue(avatar.requests.last().image.imageDecodeOptions.forceStaticImage)
        activity.container.addView(avatar)
        avatar.viewTreeObserver.dispatchOnPreDraw()
        assertFalse(avatar.requests.last().image.imageDecodeOptions.forceStaticImage)
    }

    @Test fun lateResultCannotStartAfterRebindOrClear() = withAvatar { _, avatar ->
        avatar.bindAvatar(url)
        val old = avatar.requests.last()
        avatar.bindAvatar("https://example.invalid/other.gif")
        assertFalse(old.completeAnimated().isRunning)
        val current = avatar.requests.last()
        avatar.clearAvatar()
        assertFalse(current.completeAnimated().isRunning)
        assertNull(avatar.controller)
        val count = avatar.requests.size
        avatar.viewTreeObserver.dispatchOnPreDraw()
        assertEquals(count, avatar.requests.size)
    }

    @Test fun confirmedStaticAvatarDoesNotReloadOnScroll() = withAvatar { _, avatar ->
        avatar.bindAvatar(url)
        val initial = avatar.requests.last()
        initial.listener.onFinalImageSet("static", null, null)
        val count = avatar.requests.size
        avatar.translationX = 10000f
        avatar.viewTreeObserver.dispatchOnPreDraw()
        avatar.translationX = 0f
        avatar.viewTreeObserver.dispatchOnPreDraw()
        avatar.bindAvatar(url)
        assertEquals(count, avatar.requests.size)
        assertSame(initial.controller, avatar.controller)
    }

    @Test fun invisibleBindingRequestsOnlyFirstFrameAndFailureCanRetry() = withAvatar { _, avatar ->
        avatar.visibility = View.INVISIBLE
        avatar.bindAvatar(url)
        assertTrue(avatar.requests.last().image.imageDecodeOptions.forceStaticImage)
        val count = avatar.requests.size
        avatar.requests.last().listener.onFailure("failed", IllegalStateException("fixture"))
        avatar.bindAvatar(url)
        assertEquals(count + 1, avatar.requests.size)
    }

    private fun withAvatar(action: (HeadWearTestActivity, TestAvatar) -> Unit) {
        val activity = instrumentation.startActivitySync(
            Intent(instrumentation.context, HeadWearTestActivity::class.java)
                .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        ) as HeadWearTestActivity
        lateinit var avatar: TestAvatar
        try {
            onMain {
                avatar = TestAvatar(activity)
                activity.container.addView(avatar, FrameLayout.LayoutParams(80, 80))
            }
            instrumentation.waitForIdleSync()
            onMain { action(activity, avatar) }
        } finally {
            instrumentation.runOnMainSync { activity.finish() }
            instrumentation.waitForIdleSync()
        }
    }

    private fun onMain(action: () -> Unit) {
        var failure: Throwable? = null
        instrumentation.runOnMainSync {
            try { action() } catch (error: Throwable) { failure = error }
        }
        failure?.let { throw it }
    }

    private class TestAvatar(context: Context) : RoomChatAvatarView(context) {
        val requests = mutableListOf<Request>()
        override fun submitAvatarRequest(request: ImageRequest, listener: BaseControllerListener<ImageInfo>) {
            val fake = FakeController()
            controller = fake
            requests.add(Request(request, listener, fake))
        }
    }

    private data class Request(val image: ImageRequest,
                               val listener: BaseControllerListener<ImageInfo>,
                               val controller: FakeController) {
        fun completeAnimated(): FakeAnimation {
            val animation = FakeAnimation()
            controller.animation = animation
            listener.onFinalImageSet("gif", null, animation)
            return animation
        }
    }

    private class FakeAnimation : Animatable {
        private var running = false
        override fun isRunning() = running
        override fun start() { running = true }
        override fun stop() { running = false }
    }

    private class FakeController : DraweeController {
        private var currentHierarchy: DraweeHierarchy? = null
        var animation: Animatable? = null
        override fun getHierarchy() = currentHierarchy
        override fun setHierarchy(value: DraweeHierarchy?) { currentHierarchy = value }
        override fun onAttach() {}
        override fun onDetach() {}
        override fun onViewportVisibilityHint(visible: Boolean) {}
        override fun onTouchEvent(event: MotionEvent) = false
        override fun getAnimatable() = animation
        override fun setContentDescription(value: String?) {}
        override fun getContentDescription(): String? = null
        override fun isSameImageRequest(other: DraweeController?) = other === this
    }
}
