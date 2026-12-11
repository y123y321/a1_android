package com.hn.library.base;

import android.graphics.Typeface;
import android.os.Bundle;

import androidx.annotation.DrawableRes;
import androidx.annotation.LayoutRes;
import androidx.annotation.StringRes;
import androidx.core.content.ContextCompat;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.Toolbar;

import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;

import com.hn.library.R;
import com.hn.library.swipebacklayout.SwipeBackActivity;
import com.hn.library.utils.HnDimenUtil;


/**
 * Copyright (C) 2016,  All rights reserved.
 * 项目名称：
 * 类描述： 基类Activity 主要封装公共标题栏，和容器布局
 * 创建人：Kevin
 * 创建时间：2016/8/8 16:23
 * 修改人：Kevin
 * 修改时间：2016/8/8 16:23
 * 修改备注：
 * Version:  1.0.0
 */
public class BaseLayoutActivity extends /*AppCompatActivity*/ SwipeBackActivity {

    protected AppCompatImageButton mBack;
    protected AppCompatTextView mTitle;
    protected AppCompatTextView mSubtitle;
    protected FrameLayout mContentLayout;
    protected RelativeLayout mRlParent;
    protected Toolbar mToolbar;
    protected View mToolLine;
    private boolean isTitleBarShow;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        super.setContentView(R.layout.activity_base_layout);
        mToolbar = findViewById(R.id.toolbar);
        mRlParent = findViewById(R.id.mRlParent);
        mBack = findViewById(R.id.toolbar_back);
        mTitle = findViewById(R.id.toolbar_title);
        mContentLayout = findViewById(R.id.layout_content);
        mSubtitle = findViewById(R.id.toolbar_subtitle);
        mToolLine = findViewById(R.id.mToolLine);

        //默认显示标题栏
        setShowTitleBar(true);
        //默认不显示返回按钮
        setShowBack(false);
        //默认不显示子标题
        setShowSubTitle(false);
    }


    public void setToolbarColor(int color) {
        if (mToolbar != null) {
            mToolbar.setBackgroundColor(ContextCompat.getColor(this, color));
        }
    }

    public void setContentLayoutColor(int color) {
        if (mContentLayout != null) {
            mContentLayout.setBackgroundColor(ContextCompat.getColor(this, color));
        }
    }

    public void setToolLineVisibility(boolean isvisibility) {
        if (mToolLine != null) {
            mToolLine.setVisibility(isvisibility ? View.VISIBLE : View.GONE);
        }
    }

    public void setSubLeftDrawable(@DrawableRes int leftRes) {
        if (mSubtitle != null) mSubtitle.setCompoundDrawablesWithIntrinsicBounds(leftRes, 0, 0, 0);
    }

    public void setSubtitleSelect(boolean select) {
        if (mSubtitle != null) mSubtitle.setSelected(select);
    }

    /**
     * 设置标题栏显示或者隐藏
     *
     * @param isShow true则显示,false为不显示
     */
    public boolean setShowTitleBar(boolean isShow) {
        if (mToolbar != null) {
            mToolbar.setVisibility(isShow ? View.VISIBLE : View.GONE);
        }
        setToolLineVisibility(isShow);
        isTitleBarShow = isShow;
        return isTitleBarShow;
    }

    /**
     * 是否显示返回按钮
     *
     * @param isShow true则显示,false为不显示
     */
    public void setShowBack(boolean isShow) {
        if (!isTitleBarShow)
            return;
        if (mToolbar != null) {
            mBack.setVisibility(isShow ? View.VISIBLE : View.GONE);
            mBack.setOnClickListener(isShow ? new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    onBackPressed();
                }
            } : null);

            if (mTitle != null) {
                if (isShow) {
                    mTitle.setPadding(0, 0, 0, 0);
                } else {
                    mTitle.setPadding(HnDimenUtil.dp2px(this, 16), 0, 0, 0);
                }
            }
        }

    }

    /**
     * 是否显示返回按钮
     */
    public void setShowBack() {
        if (mTitle == null)
            return;
        if (!isTitleBarShow)
            return;
        if (mToolbar != null) {
            mBack.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    onBackPressed();
                }
            });
            mBack.setVisibility(View.VISIBLE);
            mTitle.setPadding(0, 0, 0, 0);
        }

    }

    /**
     * 是否显示子标题
     *
     * @param isShow true则显示,false为不显示
     */
    public void setShowSubTitle(boolean isShow) {
        if (!isTitleBarShow)
            return;
        if (mSubtitle != null) {
            mSubtitle.setVisibility(isShow ? View.VISIBLE : View.GONE);
        }
    }

    public View getSubView() {
        return mSubtitle;
    }

    /**
     * 设置标题内容
     *
     * @param titleId
     */
    public void setTitle(@StringRes int titleId) {
        if (mTitle == null)
            return;
        if (!isTitleBarShow)
            return;
        mTitle.setText(titleId);
    }

    /**
     * 设置标题内容
     *
     * @param title
     */
    public void setTitle(CharSequence title) {
        if (mTitle == null)
            return;
        if (!isTitleBarShow)
            return;
        mTitle.setText(title);
    }

    /**
     * 设置标题文字是否粗体
     *
     * @param isBold
     */
    public void setTitleStyle(boolean isBold) {
        if (mTitle == null)
            return;
        if (!isTitleBarShow)
            return;
        mTitle.setTypeface(isBold ? Typeface.defaultFromStyle(Typeface.BOLD) : Typeface.defaultFromStyle(Typeface.NORMAL));
    }

    /**
     * 设置标题文字大小
     *
     * @param size
     */
    public void setTitleSize(float size) {
        if (mTitle == null)
            return;
        if (!isTitleBarShow)
            return;
        mTitle.setTextSize(size);
    }

    @Override
    public void setContentView(@LayoutRes int layoutResID) {
        mContentLayout.removeAllViews();
        View.inflate(this, layoutResID, mContentLayout);
        onContentChanged();
    }

    @Override
    public void setContentView(View view) {
        mContentLayout.removeAllViews();
        mContentLayout.addView(view);
        onContentChanged();
    }

    @Override
    public void setContentView(View view, LayoutParams params) {
        mContentLayout.removeAllViews();
        mContentLayout.addView(view, params);
        onContentChanged();
    }

}  