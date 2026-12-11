package com.hn.library.dialog;

public class TxBaseDialogBuilder {
    public int mWidth = 0, mHeight = 0;
    public boolean mOutCancel = true;
    public boolean mCanCancel = true;
    public boolean mKeyIntercept = false;
    public int mStyleId = 0;
    public int mGravity;

    public TxBaseDialogBuilder setGravity(int gravity) {
        this.mGravity = gravity;
        return this;
    }

    public TxBaseDialogBuilder setWidth(int mWidth) {
        this.mWidth = mWidth;
        return this;
    }

    public TxBaseDialogBuilder setHeight(int mHeight) {
        this.mHeight = mHeight;
        return this;
    }

    public TxBaseDialogBuilder setOutCancel(boolean mOutCancel) {
        this.mOutCancel = mOutCancel;
        return this;
    }
    public TxBaseDialogBuilder setCanCancel(boolean mCanCancel) {
        this.mCanCancel = mCanCancel;
        return this;
    }
    public TxBaseDialogBuilder setKeyIntercept(boolean mKeyIntercept) {
        this.mKeyIntercept = mKeyIntercept;
        return this;
    }

    public TxBaseDialogBuilder setStyleId(int mStyleId) {
        this.mStyleId = mStyleId;
        return this;
    }

}
