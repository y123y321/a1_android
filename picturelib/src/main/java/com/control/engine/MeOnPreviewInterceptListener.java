package com.control.engine;

import android.content.Context;

import androidx.fragment.app.FragmentActivity;

import com.control.customperview.CustomPreviewFragment;
import com.luck.picture.lib.basic.FragmentInjectManager;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.interfaces.OnPreviewInterceptListener;

import java.util.ArrayList;

/**
 * 自定义预览
 */

public class MeOnPreviewInterceptListener implements OnPreviewInterceptListener {

    @Override
    public void onPreview(Context context, int position, int totalNum, int page, long currentBucketId, String currentAlbumName, boolean isShowCamera, ArrayList<LocalMedia> data, boolean isBottomPreview) {
        CustomPreviewFragment previewFragment = CustomPreviewFragment.newInstance();
        previewFragment.setInternalPreviewData(isBottomPreview, currentAlbumName, isShowCamera,
                position, totalNum, page, currentBucketId, data);
        FragmentInjectManager.injectFragment((FragmentActivity) context, CustomPreviewFragment.TAG, previewFragment);
    }
}
