package com.hn.library.fresco;

import android.content.res.Resources;
import android.util.DisplayMetrics;
import android.util.TypedValue;

import java.io.IOException;

import pl.droidsonroids.gif.GifAnimationMetaData;
import pl.droidsonroids.gif.GifDrawable;
import pl.droidsonroids.gif.GifDrawableBuilder;
import pl.droidsonroids.gif.GifOptions;
import pl.droidsonroids.gif.InputSource;

public final class SizedGifDrawable {
    private SizedGifDrawable() {
    }

    public static GifDrawable fromFile(String path, int targetWidth, int targetHeight) throws IOException {
        GifAnimationMetaData metadata = new GifAnimationMetaData(path);
        return new GifDrawableBuilder().from(path)
                .sampleSize(sampleSize(metadata, targetWidth, targetHeight)).build();
    }

    public static GifDrawable fromResource(Resources resources, int resourceId,
                                           int targetWidth, int targetHeight) throws IOException {
        GifAnimationMetaData metadata = new GifAnimationMetaData(resources, resourceId);
        GifOptions options = new GifOptions();
        options.setInSampleSize(sampleSize(metadata, targetWidth, targetHeight));
        return new ResourceGifDrawable(resources, resourceId, metadata, options);
    }

    private static int sampleSize(GifAnimationMetaData metadata, int targetWidth, int targetHeight) {
        if (targetWidth <= 0 || targetHeight <= 0) {
            throw new IllegalArgumentException("GIF target dimensions must be positive");
        }
        // Keep both decoded dimensions large enough for the target without upscaling.
        return Math.max(1, Math.min(Character.MAX_VALUE,
                Math.min(metadata.getWidth() / targetWidth, metadata.getHeight() / targetHeight)));
    }

    private static final class ResourceGifDrawable extends GifDrawable {
        private final int intrinsicWidth;
        private final int intrinsicHeight;

        ResourceGifDrawable(Resources resources, int resourceId, GifAnimationMetaData metadata,
                            GifOptions options) throws IOException {
            super(new InputSource.ResourcesSource(resources, resourceId), null, null, true, options);
            // Match GifDrawable(Resources, id), independently of the sampled frame buffer.
            TypedValue value = new TypedValue();
            resources.getValue(resourceId, value, true);
            int resourceDensity = value.density == TypedValue.DENSITY_DEFAULT
                    ? DisplayMetrics.DENSITY_DEFAULT : value.density;
            int targetDensity = resources.getDisplayMetrics().densityDpi;
            float scale = resourceDensity > 0 && resourceDensity != TypedValue.DENSITY_NONE && targetDensity > 0
                    ? (float) targetDensity / resourceDensity : 1f;
            intrinsicWidth = (int) (metadata.getWidth() * scale);
            intrinsicHeight = (int) (metadata.getHeight() * scale);
        }

        @Override
        public int getIntrinsicWidth() {
            return intrinsicWidth;
        }

        @Override
        public int getIntrinsicHeight() {
            return intrinsicHeight;
        }
    }
}
