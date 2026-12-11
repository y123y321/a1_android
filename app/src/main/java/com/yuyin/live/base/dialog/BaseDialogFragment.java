package com.yuyin.live.base.dialog;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;

import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;

import com.hn.library.dialog.HnLoadingDialog;
import com.hn.library.utils.HnSystemUtils;
import com.hn.library.utils.HnUtils;
import com.yuyin.live.R;

public class BaseDialogFragment extends DialogFragment {

    private int mMargin;
    private float mDimAbout;
    private boolean mShowBottomEnable;
    private int mWidth, mHeight;
    private boolean mOutCancel;
    private int mStyleId;
    public AppCompatActivity mActivity;
    private View mRootView;
    private int resId = 0;
    private OnBaseDialogDismiss onBaseDialogDismiss;
    protected HnLoadingDialog mLoadingDialog;

    //使用有参数的构造函数必须提供无参构造函数避免Activity状态恢复的时候出现could not find Fragment constructor
    public BaseDialogFragment() {
        if (getArguments() != null) {
            this.mMargin = getArguments().getInt("mMargin");
            this.mDimAbout = getArguments().getFloat("mDimAbout");
            this.mShowBottomEnable = getArguments().getBoolean("mShowBottomEnable");
            this.mWidth = getArguments().getInt("mWidth");
            this.mHeight = getArguments().getInt("mHeight");
            this.mOutCancel = getArguments().getBoolean("mOutCancel");
            this.mStyleId = getArguments().getInt("mStyleId");
            this.resId = getArguments().getInt("resId");
        }
    }

    public BaseDialogFragment(DialogBuilder builder) {
        this.mMargin = builder.mMargin;
        this.mDimAbout = builder.mDimAbout;
        this.mShowBottomEnable = builder.mShowBottomEnable;
        this.mWidth = builder.mWidth;
        this.mHeight = builder.mHeight;
        this.mOutCancel = builder.mOutCancel;
        this.mStyleId = builder.mStyleId;
        this.resId = builder.resId;
        this.onBaseDialogDismiss = builder.onBaseDialogDismiss;
        if (builder.bundle == null) {
            builder.bundle = new Bundle();
        }
        Bundle bundle = builder.bundle;
        bundle.putInt("mMargin", builder.mMargin);
        bundle.putFloat("mDimAbout", builder.mDimAbout);
        bundle.putBoolean("mShowBottomEnable", builder.mShowBottomEnable);
        bundle.putInt("mWidth", builder.mWidth);
        bundle.putInt("mHeight", builder.mHeight);
        bundle.putBoolean("mOutCancel", builder.mOutCancel);
        bundle.putInt("mStyleId", builder.mStyleId);
        bundle.putInt("resId", builder.resId);
        setArguments(bundle);
    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle bundle) {
        super.onSaveInstanceState(bundle);
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        mActivity = (AppCompatActivity) getActivity();
    }

    @NonNull
    @Override
    public Dialog onCreateDialog(@Nullable Bundle savedInstanceState) {
        try {
            if (resId != 0) {
                mRootView = View.inflate(mActivity, resId, null);
                initView(mRootView);
            } else {
                dismissAllowingStateLoss();
            }
        } catch (Exception e) {
            dismissAllowingStateLoss();
        }
        return initDialog();
    }

    protected void initView(View rootView) {
    }

    //初始化dialog
    private Dialog initDialog() {
        Dialog dialog;

        if (mStyleId == 0) {
            if (mShowBottomEnable) {
                dialog = new Dialog(mActivity, getBottomDialogTheme());
            } else {
                dialog = new Dialog(mActivity, getCenterDialogTheme());
            }
        } else {
            dialog = new Dialog(mActivity, mStyleId);
        }

        if (mRootView == null) {
            dismissAllowingStateLoss();
            return dialog;
        }

        dialog.setContentView(mRootView);
        dialog.setCanceledOnTouchOutside(mOutCancel);
        Window alertWindow = dialog.getWindow();
        if (alertWindow != null) {
            if (mShowBottomEnable) {
                alertWindow.setGravity(Gravity.BOTTOM);
            } else {
                alertWindow.setGravity(Gravity.CENTER);
            }
            WindowManager.LayoutParams params = alertWindow.getAttributes();
            params.dimAmount = mDimAbout;
            if (mWidth <= 0) {
                params.width = (int) (HnSystemUtils.getScreenWidth(mActivity) - 2 * HnUtils.dp2px(getResources(), mMargin));
            } else {
                params.width = (int) HnUtils.dp2px(getResources(), mWidth);
            }
            if (mHeight <= 0) {
                params.height = WindowManager.LayoutParams.WRAP_CONTENT;
            } else {
                params.height = (int) HnUtils.dp2px(getResources(), mHeight);
            }

            alertWindow.setAttributes(params);
        }
        return dialog;
    }

    public void setMargin(int mMargin) {
        this.mMargin = mMargin;
    }

    public void setDimAmout(@FloatRange(from = 0, to = 1) float mDimAmout) {
        this.mDimAbout = mDimAmout;
    }

    public void setShowBottomEnable(boolean mShowBottomEnable) {
        this.mShowBottomEnable = mShowBottomEnable;
    }

    public void setWidth(int mWidth) {
        this.mWidth = mWidth;
    }

    public void setHeight(int mHeight) {
        this.mHeight = mHeight;
    }

    public void setOutCancel(boolean mOutCancel) {
        this.mOutCancel = mOutCancel;
    }

    public void setStyleId(int mStyleId) {
        this.mStyleId = mStyleId;
    }

    @Override
    public void show(FragmentManager manager, String tag) {
        try {
            //在每个add事务前增加一个remove事务，防止连续的add
            manager.beginTransaction().remove(this).commitAllowingStateLoss();
            super.show(manager, getClass().getSimpleName());
        } catch (Exception e) {
            //同一实例使用不同的tag会异常,这里捕获一下
            e.printStackTrace();
        }
    }

    public void show(FragmentManager manager) {
        if (manager != null) {
            show(manager, "");
        }
    }

    @Override
    public void onDismiss(DialogInterface dialog) {
        super.onDismiss(dialog);
        done();
        if (onBaseDialogDismiss != null) {
            onBaseDialogDismiss.onDismiss();
        }
    }

    public void showDoing(String TAG, DialogInterface.OnCancelListener listener) {
        if (mActivity == null || mActivity.isFinishing()) {
            return;
        }
        if (mLoadingDialog == null) {
            mLoadingDialog = HnUtils.progressLoading(mActivity, TAG, listener);
        } else {
            if (mLoadingDialog.isShowing()) {
                mLoadingDialog.cancel();
            }
            mLoadingDialog.setTag(TAG);
            mLoadingDialog.setOnCancelListener(listener);
        }
        mLoadingDialog.setCancelable(true);
        mLoadingDialog.show();
    }

    public void showDoingAlchemical(String TAG, DialogInterface.OnCancelListener listener) {
        if (mActivity == null || mActivity.isFinishing()) {
            return;
        }
        if (mLoadingDialog == null) {
            mLoadingDialog = HnUtils.alchemicalProgressLoading(mActivity, TAG, listener);
//            mLoadingDialog = HnUtils.progressLoading(mActivity, TAG, listener);
        } else {
            if (mLoadingDialog.isShowing()) {
                mLoadingDialog.cancel();
            }
            mLoadingDialog.setTag(TAG);
            mLoadingDialog.setOnCancelListener(listener);
        }
        mLoadingDialog.setCancelable(true);
        mLoadingDialog.show();
    }

    public void showDoingNugget(String TAG, DialogInterface.OnCancelListener listener) {
        if (mActivity == null || mActivity.isFinishing()) {
            return;
        }
        if (mLoadingDialog == null) {
            mLoadingDialog = HnUtils.progressLoading(mActivity, TAG, listener);
//            mLoadingDialog = HnUtils.nuggetProgressLoading(mActivity, TAG, listener);
        } else {
            if (mLoadingDialog.isShowing()) {
                mLoadingDialog.cancel();
            }
            mLoadingDialog.setTag(TAG);
            mLoadingDialog.setOnCancelListener(listener);
        }
        mLoadingDialog.setCancelable(false);
        mLoadingDialog.show();
    }

    public void done() {
        try {
            if (mLoadingDialog != null && mLoadingDialog.isShowing()) {
                Context context = ((ContextWrapper) mLoadingDialog.getContext()).getBaseContext();
                if (context instanceof Activity) {
                    if (!((Activity) context).isFinishing() && !((Activity) context).isDestroyed()) {
                        mLoadingDialog.dismiss();
                    }
                } else {
                    mLoadingDialog.dismiss();
                }
            } else {
                mLoadingDialog = null;
            }
        } catch (Exception e) {
        }
    }
    public int getBottomDialogTheme(){
        return R.style.PXBottomDialog;
    }
    public int getCenterDialogTheme(){
        return R.style.PXCenterDialog;
    }

}
