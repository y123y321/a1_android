package com.yuyin.live.ui.community.activity;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import android.view.WindowManager;
import android.widget.ImageView;

import com.hn.library.manager.HnAppManager;
import com.hn.library.statusbar.StatusBarCompat;
import com.hn.library.view.imagewatchor.GlideSimpleLoader;
import com.hn.library.view.imagewatchor.ImageWatcher;
import com.yuyin.live.R;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;


/**
 * Copyright (C) 2016,  All rights reserved.
 * 项目名称：
 * 创建时间：2016/8/8 16:23
 * 修改人：Kevin
 * 修改时间：2016/8/8 16:23
 * 修改备注：
 * Version:  1.0.0
 */
public class HnCommunityLookMaxImageActivity extends AppCompatActivity {

    private ImageWatcher vImageWatcher;
    private List<String> mData = new ArrayList<>();
    private int imagePosition = 0;


    public static void luncher(Activity activity, List<String> mData, int position) {
        if (mData == null || mData.size() <= 0) return;
        activity.startActivity(new Intent(activity, HnCommunityLookMaxImageActivity.class)
                .putExtra("data", (Serializable) mData).putExtra("imagePosition", position));

    }

    public static void luncher(Context context, List<String> mData, int position) {
        if (mData == null || mData.size() <= 0) return;
        context.startActivity(new Intent(context, HnCommunityLookMaxImageActivity.class)
                .putExtra("data", (Serializable) mData).putExtra("imagePosition", position));

    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.bbs_activity_community_look_max_image);

        HnAppManager.getInstance().addActivity(this);
        StatusBarCompat.translucentStatusBar(this, true);
        vImageWatcher = (ImageWatcher) findViewById(R.id.v_image_watcher);
        // 如果不是透明状态栏，你需要给ImageWatcher标记 一个偏移值，以修正点击ImageView查看的启动动画的Y轴起点的不正确
//        vImageWatcher.setTranslucentStatus(!isTranslucentStatus ? Utils.calcStatusBarHeight(this) : 0);
        // 配置error图标 如果不介意使用lib自带的图标，并不一定要调用这个API
        vImageWatcher.setErrorImageRes(R.drawable.icon_def_place_one);
        // 长按图片的回调，你可以显示一个框继续提供一些复制，发送等功能
        vImageWatcher.setLoader(new GlideSimpleLoader());
//        vImageWatcher.setIndexProvider(new CustomDotIndexProvider());
        vImageWatcher.setOnStateChangedListener(new ImageWatcher.OnStateChangedListener() {
            @Override
            public void onStateChangeUpdate(ImageWatcher imageWatcher, ImageView clicked, int position, String uri, float animatedValue, int actionTag) {

            }

            @Override
            public void onStateChanged(ImageWatcher imageWatcher, int position, String uri, int actionTag) {
                if (actionTag == ImageWatcher.STATE_EXIT_HIDING) {
                    finish();
                }
            }

        });

        if (mData != null) mData.clear();
        mData.addAll((Collection<? extends String>) getIntent().getSerializableExtra("data"));
        imagePosition = getIntent().getIntExtra("imagePosition", 0);
        if (imagePosition >= mData.size()) imagePosition = 0;
        vImageWatcher.show(mData, imagePosition);
        if(mData.size()<=1){
            getWindow().addFlags(WindowManager.LayoutParams.FLAG_SECURE);
        }
    }


    @Override
    protected void onDestroy() {
        super.onDestroy();
        HnAppManager.getInstance().finishActivity(this);
    }
}