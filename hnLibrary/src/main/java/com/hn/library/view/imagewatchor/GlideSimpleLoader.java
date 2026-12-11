package com.hn.library.view.imagewatchor;

import android.content.Context;
import android.graphics.drawable.Drawable;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.bumptech.glide.Glide;
import com.bumptech.glide.request.RequestOptions;
import com.bumptech.glide.request.target.SimpleTarget;
import com.bumptech.glide.request.transition.Transition;
import com.hn.library.R;
import com.hn.library.config.NetConstant;

public class GlideSimpleLoader implements ImageWatcher.Loader {
    @Override
    public void load(Context context, String url, int targetWidth, int targetHeight, final ImageWatcher.LoadCallback lc) {
        Glide.with(context).load(NetConstant.setImageUriMax(url))
                .placeholder(R.drawable.icon_def_place_one)
                .error(R.drawable.icon_def_place_one)
                .apply(new RequestOptions().override(targetWidth, targetHeight))
                .into(new SimpleTarget<Drawable>() {
                    @Override
                    public void onLoadFailed(@Nullable Drawable errorDrawable) {
                        lc.onLoadFailed(errorDrawable);
                    }

                    @Override
                    public void onLoadStarted(Drawable placeholder) {
                        lc.onLoadStarted(placeholder);
                    }

                    @Override
                    public void onResourceReady(@NonNull Drawable resource, @Nullable Transition<? super Drawable> transition) {
                        lc.onResourceReady(resource);
                    }
                });
    }
}