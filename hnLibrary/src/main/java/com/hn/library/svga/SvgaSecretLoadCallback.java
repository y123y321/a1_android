package com.hn.library.svga;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.opensource.svgaplayer.SVGAVideoEntity;

public interface SvgaSecretLoadCallback {
    void onSuccess(@NonNull SVGAVideoEntity entity, @Nullable String temporaryFile);

    void onFailure(@NonNull SvgaTerminalReason reason);

    void onCanceled();
}
