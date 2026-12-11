package com.hn.library.fresco

import android.content.Intent
import android.graphics.drawable.Animatable
import android.graphics.Bitmap
import android.graphics.Color
import android.net.Uri
import android.view.View
import android.widget.FrameLayout
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import com.bumptech.glide.load.resource.gif.GifDrawable
import com.facebook.drawee.controller.BaseControllerListener
import com.facebook.imagepipeline.image.ImageInfo
import com.facebook.imagepipeline.common.ImageDecodeOptions
import com.facebook.imagepipeline.common.ResizeOptions
import com.facebook.imagepipeline.request.ImageRequestBuilder
import com.hn.library.R
import com.hn.library.view.HeadWearTestActivity
import org.junit.Assert.*
import org.junit.Test
import org.junit.runner.RunWith
import java.io.File
import java.util.concurrent.CountDownLatch
import java.util.concurrent.TimeUnit
import java.util.concurrent.atomic.AtomicReference

@RunWith(AndroidJUnit4::class)
class RoomImageControllerTest {
    private val instrumentation = InstrumentationRegistry.getInstrumentation()

    @Test fun gifWithJpgSuffixUsesGlideAndReleasesOnDetach() = withImage(false)

    @Test fun staticRequestKeepsOnlyFirstFrame() = withImage(true)

    @Test fun directGiftGifWithJpgSuffixPlaysAndReleases() = withImage(false, direct = true)

    @Test fun directGiftStillImageDisplaysAndReleases() = withImage(false, direct = true, still = true)

    private fun withImage(staticFrame: Boolean, direct: Boolean = false, still: Boolean = false) {
        val activity = instrumentation.startActivitySync(
            Intent(instrumentation.context, HeadWearTestActivity::class.java)
                .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        ) as HeadWearTestActivity
        val file = File.createTempFile("room-controller-", ".jpg", activity.cacheDir)
        if (still) {
            val bitmap = Bitmap.createBitmap(96, 96, Bitmap.Config.ARGB_8888)
            bitmap.eraseColor(Color.RED)
            file.outputStream().use { bitmap.compress(Bitmap.CompressFormat.PNG, 100, it) }
            bitmap.recycle()
        } else {
            activity.resources.openRawResource(R.drawable.icon_def_refresh).use { input ->
                file.outputStream().use { input.copyTo(it) }
            }
        }
        val ready = CountDownLatch(1)
        val failed = AtomicReference<Throwable>()
        lateinit var view: FrescoImageView
        val listener = object : BaseControllerListener<ImageInfo>() {
            override fun onFinalImageSet(id: String?, info: ImageInfo?, animation: Animatable?) {
                ready.countDown()
            }
            override fun onFailure(id: String?, error: Throwable?) {
                failed.set(error)
                ready.countDown()
            }
        }
        try {
            instrumentation.runOnMainSync {
                view = FrescoImageView(activity)
                activity.container.addView(view, FrameLayout.LayoutParams(48, 48))
                val request = ImageRequestBuilder.newBuilderWithSource(Uri.fromFile(file))
                    .setResizeOptions(ResizeOptions(48, 48))
                    .setImageDecodeOptions(ImageDecodeOptions.newBuilder()
                        .setForceStaticImage(staticFrame).build())
                    .build()
                view.controller = if (direct) {
                    RoomImageController(view, Uri.fromFile(file), 48, 48, false, true, listener)
                } else {
                    RoomImageController.create(view, request, true, listener)
                }
                if (direct) assertTrue(view.controller is RoomImageController)
            }
            assertTrue("Image never completed", ready.await(10, TimeUnit.SECONDS))
            assertNull(failed.get())
            instrumentation.runOnMainSync {
                val controller = view.controller!!
                if (staticFrame || still) {
                    if (staticFrame) assertFalse(controller is RoomImageController)
                    assertNull(controller.animatable)
                } else {
                    assertTrue(controller.animatable is GifDrawable)
                    val animation = controller.animatable as GifDrawable
                    assertTrue(animation.isRunning)
                    controller.onViewportVisibilityHint(false)
                    assertFalse(animation.isRunning)
                    controller.onViewportVisibilityHint(true)
                    assertTrue(animation.isRunning)
                    activity.container.visibility = View.INVISIBLE
                    assertFalse(animation.isRunning)
                    activity.container.visibility = View.VISIBLE
                }
                view.controller = null
                if (controller is RoomImageController) assertNull(controller.animatable)
            }
        } finally {
            instrumentation.runOnMainSync { activity.finish() }
            file.delete()
        }
    }
}
