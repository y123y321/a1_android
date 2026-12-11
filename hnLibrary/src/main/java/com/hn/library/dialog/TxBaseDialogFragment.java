package com.hn.library.dialog;

import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Environment;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatDialogFragment;
import androidx.fragment.app.FragmentManager;


import com.hn.library.base.BaseActivity;

import java.util.concurrent.TimeUnit;

import butterknife.ButterKnife;
import butterknife.Unbinder;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;

public abstract class TxBaseDialogFragment extends AppCompatDialogFragment implements DialogInterface.OnKeyListener {
    private Unbinder mUnBinder;
    protected int PARAMS_WrapContent = -1;
    protected int PARAMS_MatchParent = 0;
    protected int PARAMS_WidthHalf = -2;
    protected int PARAMS_HeightHalf = -3;
    protected boolean mKeyIntercept = false;
    protected TxBaseDialogCallBack mCallBack;
    @NonNull
    @Override
    public Dialog onCreateDialog(@Nullable Bundle savedInstanceState) {
        TxBaseDialogBuilder dialogBuilder = getDialogBuilder();
        View view = View.inflate(getActivity(), getContentView(), null);
        Dialog dialog = new Dialog(getActivity(), dialogBuilder.mStyleId);
        dialog.setContentView(view);
        dialog.setCanceledOnTouchOutside(dialogBuilder.mOutCancel);
        dialog.setCancelable(dialogBuilder.mCanCancel);
        mUnBinder = ButterKnife.bind(this, view);
        initView(view);
        Window window = dialog.getWindow();
        window.setGravity(dialogBuilder.mGravity);
        WindowManager.LayoutParams params = window.getAttributes();
        if (PARAMS_WrapContent == dialogBuilder.mWidth) {

        } else if (PARAMS_MatchParent == dialogBuilder.mWidth) {
            params.width = (getActivity().getWindowManager().getDefaultDisplay().getWidth());
        } else if(PARAMS_WidthHalf==dialogBuilder.mWidth){
            params.width = (getActivity().getWindowManager().getDefaultDisplay().getWidth())/2;
        }else if(PARAMS_HeightHalf==dialogBuilder.mWidth){
            params.width = (getActivity().getWindowManager().getDefaultDisplay().getHeight())/2;
        }else if(dialogBuilder.mWidth>100){
            params.width = dialogBuilder.mWidth;
        }else {
            params.width = (getActivity().getWindowManager().getDefaultDisplay().getWidth() * dialogBuilder.mWidth / 100);
        }

        if (PARAMS_WrapContent == dialogBuilder.mHeight) {

        } else if (PARAMS_MatchParent == dialogBuilder.mHeight) {
            params.height = (getActivity().getWindowManager().getDefaultDisplay().getHeight());
        } else if(PARAMS_WidthHalf==dialogBuilder.mHeight){
            params.height = (getActivity().getWindowManager().getDefaultDisplay().getWidth())/2;
        }else if(PARAMS_HeightHalf==dialogBuilder.mHeight){
            params.height = (getActivity().getWindowManager().getDefaultDisplay().getHeight())/2;
        }else if(dialogBuilder.mHeight>100){
            params.height = dialogBuilder.mHeight;
        }else {
            params.height = (getActivity().getWindowManager().getDefaultDisplay().getHeight() * dialogBuilder.mHeight / 100);
        }
        window.setAttributes(params);
        mKeyIntercept = dialogBuilder.mKeyIntercept;
        if (dialogBuilder.mKeyIntercept) {
            dialog.setOnKeyListener(this);
        }
        initData();
        return dialog;
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        if (mUnBinder != null) mUnBinder.unbind();
    }

    public abstract int getContentView();

    public abstract TxBaseDialogBuilder getDialogBuilder();

    public abstract void initView(View view);

    public abstract void initData();

    @Override
    public void show(FragmentManager manager, String tag) {
        try {
            if (this.getDialog() != null && this.getDialog().isShowing()) {

            } else {
                //在每个add事务前增加一个remove事务，防止连续的add
                manager.beginTransaction().remove(this).commitAllowingStateLoss();
                super.show(manager, this.getClass().getSimpleName());
            }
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

    public boolean isShowing() {
        if (getActivity() == null || isDetached() || getDialog() == null || !getDialog().isShowing())
            return false;
        return true;
    }

    @Override
    public void onDismiss(@NonNull DialogInterface dialog) {
        super.onDismiss(dialog);
    }

    /**
     * 根据传入的类(class)打开指定的activity
     *
     * @param pClass
     */
    public void openActivity(Class<?> pClass) {
        Intent intent = new Intent();
        intent.setClass(getActivity(), pClass);
        startActivity(intent);
    }

    @Override
    public boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        if (i == KeyEvent.KEYCODE_BACK && mKeyIntercept) {
            return true;
        }
        return false;
    }

    public void dismissDialog() {
        if (isShowing())
            dismissAllowingStateLoss();
    }

    protected boolean externalAvailable() {
        return Environment.MEDIA_MOUNTED.equals(Environment.getExternalStorageState());
    }



    //##################   TipDialog  ######################################################

    /**
     * 弱弹窗
     *
     * @param content
     * @param type
     */
    public synchronized void setTipDialog(String content, int type) {
        if (!isShowing()) return;
        setTipDialog(content, type, null);
    }

    public synchronized void setTipDialog(String content, int type, BaseActivity.OnTipDismissListener tipDismissListener) {
        if (!isShowing()) return;
        HnTipDialog mTipDialog = new HnTipDialog.Builder(getActivity())
                .setIconType(type)
                .setTipWord(content)
                .create();

        showAndDismissTipDialog(mTipDialog, tipDismissListener);
    }

    /**
     * 若弹窗显示与消失
     */
    private synchronized void showAndDismissTipDialog(final HnTipDialog mTipDialog, final BaseActivity.OnTipDismissListener tipDismissListener) {
        if (mTipDialog != null) mTipDialog.show();
        Observable.timer(1200, TimeUnit.MILLISECONDS).subscribe(new Observer<Long>() {
            @Override
            public void onSubscribe(Disposable d) {
            }

            @Override
            public void onNext(Long value) {
                if(!isShowing())return;
                if (mTipDialog != null&&mTipDialog.isShowing()) {
                    mTipDialog.dismiss();
                }
                if (tipDismissListener != null) tipDismissListener.onTipDisMiss();
            }

            @Override
            public void onError(Throwable e) {
            }

            @Override
            public void onComplete() {
            }
        });


    }
    public   TxBaseDialogFragment setCallBack(TxBaseDialogCallBack callBack){
        mCallBack=callBack;
        return this;
    }
}
