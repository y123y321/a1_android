package com.opensource.svgaplayer

import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.widget.ImageView
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import com.opensource.svgaplayer.proto.MovieEntity
import com.opensource.svgaplayer.proto.MovieParams
import okio.ByteString
import org.json.JSONArray
import org.json.JSONObject
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import java.io.ByteArrayOutputStream
import java.io.File

@RunWith(AndroidJUnit4::class)
class SVGATargetDecodeTest {
    @Test
    fun lastNonEmptyFrameSkipsTrailingTransparentPadding() {
        val animation = JSONObject()
            .put("movie", JSONObject()
                .put("viewBox", JSONObject().put("width", 1).put("height", 1))
                .put("fps", 40)
                .put("frames", 3))
            .put("images", JSONObject())
            .put("sprites", JSONArray().put(JSONObject()
                .put("imageKey", "frame")
                .put("frames", JSONArray()
                    .put(JSONObject().put("alpha", 1))
                    .put(JSONObject().put("alpha", 0))
                    .put(JSONObject().put("alpha", 0)))))
        val entity = SVGAVideoEntity(
            animation,
            InstrumentationRegistry.getInstrumentation().targetContext.cacheDir
        )
        try {
            assertEquals(0, entity.lastNonEmptyFrame())
        } finally {
            entity.clear()
        }
    }

    @Test
    fun binaryImageDecodingUsesTargetDimensions() {
        val bitmap = createSourceBitmap()
        val bytes = ByteArrayOutputStream().use { output ->
            bitmap.compress(Bitmap.CompressFormat.PNG, 100, output)
            output.toByteArray()
        }
        bitmap.recycle()
        val movie = MovieEntity.Builder()
            .params(MovieParams(512f, 256f, 20, 1))
            .images(mapOf("image" to ByteString.of(*bytes)))
            .build()
        val cacheDir = InstrumentationRegistry.getInstrumentation().targetContext.cacheDir
        val original = SVGAVideoEntity(movie, cacheDir)
        val sampled = SVGAVideoEntity(movie, cacheDir, 128, 64)
        try {
            assertSampledImage(original, sampled)
        } finally {
            original.clear()
            sampled.clear()
        }
    }

    @Test
    fun fileImagesReduceAllocationAndKeepDrawingGeometry() {
        verifyFileDecode(false)
    }

    @Test
    fun sampledImagesKeepClipGeometry() {
        verifyFileDecode(true)
    }

    private fun verifyFileDecode(clipped: Boolean) {
        val context = InstrumentationRegistry.getInstrumentation().targetContext
        val directory = File(context.cacheDir, "svga-target-test-${System.nanoTime()}")
        assertTrue(directory.mkdirs())
        val imageFile = File(directory, "frame.png")
        val bitmap = createSourceBitmap()
        imageFile.outputStream().use { bitmap.compress(Bitmap.CompressFormat.PNG, 100, it) }
        bitmap.recycle()
        val animation = createAnimation(clipped)
        val original = SVGAVideoEntity(animation, directory)
        val sampled = SVGAVideoEntity(animation, directory, 128, 64)
        var originalFrame: Bitmap? = null
        var sampledFrame: Bitmap? = null
        try {
            assertSampledImage(original, sampled)
            originalFrame = render(original)
            sampledFrame = render(sampled)
            // Inspect both sides and the far edge so a smaller sprite at the origin cannot pass.
            val points = listOf(8 to 8, 55 to 50, 72 to 10, 118 to 54)
            for ((x, y) in points) {
                assertEquals("pixel ($x, $y)", originalFrame.getPixel(x, y), sampledFrame.getPixel(x, y))
            }
            assertEquals(Color.RED, sampledFrame.getPixel(8, 8))
            assertEquals(if (clipped) Color.TRANSPARENT else Color.GREEN, sampledFrame.getPixel(118, 54))
        } finally {
            originalFrame?.recycle()
            sampledFrame?.recycle()
            original.clear()
            sampled.clear()
            imageFile.delete()
            directory.delete()
        }
    }

    private fun assertSampledImage(original: SVGAVideoEntity, sampled: SVGAVideoEntity) {
        val fullBitmap = requireNotNull(original.imageMap["image"])
        val smallBitmap = requireNotNull(sampled.imageMap["image"])
        assertEquals(512, fullBitmap.width)
        assertEquals(256, fullBitmap.height)
        assertEquals(128, smallBitmap.width)
        assertEquals(64, smallBitmap.height)
        assertTrue(smallBitmap.allocationByteCount <= fullBitmap.allocationByteCount / 16)
        assertEquals(original.videoSize.width, sampled.videoSize.width, 0.0)
        assertEquals(original.videoSize.height, sampled.videoSize.height, 0.0)
    }

    private fun createSourceBitmap(): Bitmap = Bitmap.createBitmap(512, 256, Bitmap.Config.ARGB_8888).apply {
        val canvas = Canvas(this)
        canvas.drawColor(Color.RED)
        canvas.drawRect(256f, 0f, 512f, 256f, Paint().apply { color = Color.GREEN })
    }

    private fun createAnimation(clipped: Boolean): JSONObject {
        val frame = JSONObject()
            .put("alpha", 1)
            .put("layout", JSONObject().put("x", 0).put("y", 0).put("width", 512).put("height", 256))
            .put("transform", JSONObject().put("a", 1).put("d", 1))
        if (clipped) frame.put("clipPath", "M0 0 L384 0 L384 256 L0 256 Z")
        return JSONObject()
            .put("movie", JSONObject()
                .put("viewBox", JSONObject().put("width", 512).put("height", 256))
                .put("fps", 20)
                .put("frames", 1))
            .put("images", JSONObject().put("image", "frame.png"))
            .put("sprites", JSONArray().put(JSONObject()
                .put("imageKey", "image")
                .put("frames", JSONArray().put(frame))))
    }

    private fun render(entity: SVGAVideoEntity): Bitmap {
        val result = Bitmap.createBitmap(128, 64, Bitmap.Config.ARGB_8888)
        SVGADrawable(entity).apply {
            cleared = false
            scaleType = ImageView.ScaleType.FIT_XY
            draw(Canvas(result))
        }
        return result
    }
}
