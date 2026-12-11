package com.opensource.svgaplayer

import android.graphics.Bitmap
import android.net.Uri
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import com.facebook.animated.gif.GifImage
import com.facebook.imageformat.DefaultImageFormats
import com.facebook.imageformat.ImageFormatChecker
import com.facebook.imagepipeline.common.ImageDecodeOptions
import com.facebook.imagepipeline.common.ResizeOptions
import com.facebook.imagepipeline.request.ImageRequest
import com.facebook.imagepipeline.request.ImageRequestBuilder
import com.facebook.soloader.nativeloader.NativeLoader
import com.facebook.soloader.nativeloader.SystemDelegate
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Assert.fail
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import java.io.File
import java.nio.ByteBuffer

@RunWith(AndroidJUnit4::class)
class FrescoGifDecodeRegressionTest {
    private val arguments = InstrumentationRegistry.getArguments()
    private val targetSize: Int get() = arguments.getString("targetSize")?.toInt() ?: 60

    @Before
    fun initializeNativeDecoder() {
        if (!NativeLoader.isInitialized()) NativeLoader.init(SystemDelegate())
    }

    @Test
    fun gifWithJpegNameDecodesWhenRequestOnlySuppliesResizeOptions() {
        val bytes = fixtureBytes()
        assertEquals(DefaultImageFormats.GIF, ImageFormatChecker.getImageFormat(bytes.inputStream()))
        val request = requestBuilder().build()
        assertEquals(targetSize, requireNotNull(request.resizeOptions).width)
        assertEquals(targetSize, requireNotNull(request.resizeOptions).height)

        val image = decode(bytes, request)
        try {
            assertEquals(arguments.getString("sourceWidth")?.toInt() ?: 126, image.width)
            assertEquals(arguments.getString("sourceHeight")?.toInt() ?: 126, image.height)
            assertTrue(image.frameCount > 1)
            val frame = image.getFrame(0)
            val bitmap = Bitmap.createBitmap(frame.width, frame.height, Bitmap.Config.ARGB_8888)
            try {
                frame.renderFrame(frame.width, frame.height, bitmap)
                val pixels = IntArray(bitmap.width * bitmap.height)
                bitmap.getPixels(pixels, 0, bitmap.width, 0, 0, bitmap.width, bitmap.height)
                assertTrue("The decoded GIF frame must contain visible pixels", pixels.any { it ushr 24 != 0 })
            } finally {
                bitmap.recycle()
                frame.dispose()
            }
        } finally {
            image.dispose()
        }
    }

    @Test
    fun fresco24RejectsGifWhenTargetSizeIsUsedAsMaximumDimension() {
        val request = requestBuilder()
            .setImageDecodeOptions(ImageDecodeOptions.newBuilder().setMaxDimensionPx(targetSize).build())
            .build()
        try {
            decode(fixtureBytes(), request).dispose()
            fail("Fresco 2.4.0 must reproduce the GIF maximum-dimension rejection")
        } catch (error: IllegalStateException) {
            assertTrue("Unexpected decoder error: ${error.message}", error.message.orEmpty().contains("Invalid dimensions"))
        }
    }

    private fun requestBuilder(): ImageRequestBuilder = ImageRequestBuilder
        .newBuilderWithSource(Uri.parse("asset:///refresh_fixture.jpg"))
        .setResizeOptions(ResizeOptions(targetSize, targetSize))

    private fun fixtureBytes(): ByteArray {
        val context = InstrumentationRegistry.getInstrumentation().context
        // Optional private test input supports device diagnosis without storing user media in Git.
        val privateFile = arguments.getString("testGifFile")
        return if (privateFile != null) {
            File(context.filesDir, privateFile).readBytes()
        } else {
            context.assets.open("refresh_fixture.jpg").use { it.readBytes() }
        }
    }

    private fun decode(bytes: ByteArray, request: ImageRequest): GifImage {
        val buffer = ByteBuffer.allocateDirect(bytes.size)
        buffer.put(bytes)
        buffer.rewind()
        return GifImage.createFromByteBuffer(buffer, request.imageDecodeOptions)
    }
}
