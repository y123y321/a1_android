package com.yuyin.live.ui.login.activity;

import android.annotation.SuppressLint;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentPagerAdapter;
import androidx.viewpager.widget.ViewPager;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;

import com.hn.library.banner.mzbanner.transformer.CubeOutTransformer;
import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseFragment;
import com.hn.library.manager.HnAppManager;
import com.hn.library.utils.HnPrefUtils;
import com.hn.library.fresco.FrescoImageView;
import com.yuyin.live.R;
import com.hn.library.config.HnConstants;

import butterknife.BindView;
import butterknife.OnClick;

/**
 * 类描述：引导页
 * 修改备注：
 * Version:  1.0.0
 */
public class HnGuideActivity extends BaseActivity {

    @BindView(R.id.guide_pager)
    ViewPager mGuidePager;


    @Override
    public int getContentViewId() {
        return R.layout.activity_guide;
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {
        setShowTitleBar(false);
        setSwipeBackEnable(false);
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            Window window = getWindow();
            window.clearFlags(WindowManager.LayoutParams.FLAG_TRANSLUCENT_STATUS
                    | WindowManager.LayoutParams.FLAG_TRANSLUCENT_NAVIGATION);
            window.getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN
                    | View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION
                    | View.SYSTEM_UI_FLAG_LAYOUT_STABLE);
            window.addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS);
            window.setStatusBarColor(Color.TRANSPARENT);
            window.setNavigationBarColor(Color.TRANSPARENT);
        }
    }

    @Override
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        switch (keyCode) {
            case KeyEvent.KEYCODE_BACK:
                return false;//拦截事件
        }
        return super.onKeyDown(keyCode, event);
    }

    @Override
    protected void onResume() {
        super.onResume();
    }

    @Override
    protected void onPause() {
        super.onPause();
    }

    @Override
    public void getInitData() {
        mGuidePager.setAdapter(new FragmentPagerAdapter(getSupportFragmentManager()) {
            @Override
            public Fragment getItem(int i) {
                HnGuideFragment fragment = new HnGuideFragment();
                Bundle bundle = new Bundle();
                bundle.putInt("pos", i);
                fragment.setArguments(bundle);
                return fragment;
            }

            @Override
            public int getCount() {
                return 3;
            }
        });
        mGuidePager.setPageTransformer(true, new CubeOutTransformer());
    }


    @SuppressLint("ValidFragment")
    public static class HnGuideFragment extends BaseFragment {
        @BindView(R.id.mIvBannerImg)
        FrescoImageView mIvBannerImg;
        private int pos;

        @Override
        public int getContentViewId() {
            return R.layout.fragment_guide;
        }

        @Override
        public void initView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
            pos = getArguments().getInt("pos", 2);
            /*switch (pos) {
                case 0:
                    FrescoExtKt.setControllerDefRes(mIvBannerImg, R.drawable.guide_1);
                    break;
                case 1:
                    FrescoExtKt.setControllerDefRes(mIvBannerImg, R.drawable.guide_2);
                    break;
                case 2:
                    FrescoExtKt.setControllerDefRes(mIvBannerImg, R.drawable.guide_3);
                    break;
            }*/
        }

        @Override
        protected void initData() {

        }


        @OnClick(R.id.mIvBannerImg)
        public void onViewClicked() {
            if (pos == 2) {
                HnPrefUtils.setBoolean(HnConstants.Setting.SPLASH_FIRST_USE, false);
                mActivity.openActivity(HnLoginActivity.class);
                HnAppManager.getInstance().finishActivity(HnGuideActivity.class);
            }
        }
    }


}
