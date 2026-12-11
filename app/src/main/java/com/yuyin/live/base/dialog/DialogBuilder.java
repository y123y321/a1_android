package com.yuyin.live.base.dialog;

import android.os.Bundle;

public class DialogBuilder {
    public int mMargin = 0;
    public float mDimAbout = 0.5f;
    public boolean mShowBottomEnable = true;
    public int mWidth = 0, mHeight = 0;
    public boolean mOutCancel = true;
    public int mStyleId = 0;
    public int resId;
    public OnBaseDialogDismiss onBaseDialogDismiss;
    public Bundle bundle;

    public DialogBuilder setOnBaseDialogDismiss(OnBaseDialogDismiss onBaseDialogDismiss) {
        this.onBaseDialogDismiss = onBaseDialogDismiss;
        return this;
    }

    public DialogBuilder setMargin(int mMargin) {
        this.mMargin = mMargin;
        return this;
    }

    public DialogBuilder setDimAbout(float mDimAbout) {
        this.mDimAbout = mDimAbout;
        return this;
    }

    public DialogBuilder setShowBottomEnable(boolean mShowBottomEnable) {
        this.mShowBottomEnable = mShowBottomEnable;
        return this;
    }

    public DialogBuilder setWidth(int mWidth) {
        this.mWidth = mWidth;
        return this;
    }

    public DialogBuilder setHeight(int mHeight) {
        this.mHeight = mHeight;
        return this;
    }

    public DialogBuilder setOutCancel(boolean mOutCancel) {
        this.mOutCancel = mOutCancel;
        return this;
    }

    public DialogBuilder setStyleId(int mStyleId) {
        this.mStyleId = mStyleId;
        return this;
    }

    public DialogBuilder setResId(int resId) {
        this.resId = resId;
        return this;
    }
    public void setBundle(Bundle bundle) {
        this.bundle = bundle;
    }

}
