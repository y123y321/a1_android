package com.luck.picture.lib.interfaces;

import com.luck.picture.lib.entity.LocalMedia;

import java.util.ArrayList;

/**
 * @author：luck
 * @date：2020-01-14 17:08
 * @describe：onResult Callback Listener
 */
public interface OnResultCallbackSingleListener {
    /**
     * return LocalMedia result
     *
     * @param result
     */
    void onResult(LocalMedia result);

    /**
     * Cancel
     */
    void onCancel();
}
