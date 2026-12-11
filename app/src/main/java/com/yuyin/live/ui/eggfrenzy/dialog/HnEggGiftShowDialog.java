package com.yuyin.live.ui.eggfrenzy.dialog;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.Animation;
import android.view.animation.ScaleAnimation;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatDialogFragment;
import androidx.fragment.app.FragmentManager;

import com.hn.library.base.BaseActivity;
import com.hn.library.fresco.FrescoExtKt;
import com.yuyin.live.R;
import com.yuyin.live.ui.eggfrenzy.model.HnEggHammerModel;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import butterknife.Unbinder;

/**
 * 类描述：金蛋礼物展示弹窗
 * Version:  1.0.0
 */
public class HnEggGiftShowDialog extends AppCompatDialogFragment {

    @BindView(R.id.fivGift)
    com.hn.library.fresco.FrescoImageView mFivGift;
    @BindView(R.id.tvGiftNameAndNum)
    TextView mTvGiftNameAndNum;
    @BindView(R.id.tvGiftCoin)
    TextView mTvGiftCoin;
    @BindView(R.id.ivBg)
    ImageView mIvBg;
    @BindView(R.id.rlRootView)
    View mRlRootView;
    @BindView(R.id.ivMoreLog)
    View mIvMoreLog;

    private BaseActivity mActivity;
    private static HnEggGiftShowDialog sDialog;
    private HnEggHammerModel.DBean.GiftBean mGiftBean;
    private List<HnEggHammerModel.DBean.GiftBean> mAllGiftData;
    private boolean mHammerOne = true;
    private Unbinder mUnbinder;

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        if (mUnbinder != null) mUnbinder.unbind();
    }

    public static HnEggGiftShowDialog newInstance(HnEggHammerModel.DBean.GiftBean giftBean, boolean hammerOne) {
        if (sDialog == null) sDialog = new HnEggGiftShowDialog();
        Bundle bundle = new Bundle();
        bundle.putSerializable("giftBean", giftBean);
        bundle.putBoolean("hammerOne", hammerOne);
        sDialog.setArguments(bundle);
        return sDialog;
    }

    public static HnEggGiftShowDialog newInstance(HnEggHammerModel.DBean.GiftBean giftBean, boolean hammerOne, List<HnEggHammerModel.DBean.GiftBean> allGiftData) {
        if (sDialog == null) sDialog = new HnEggGiftShowDialog();
        Bundle bundle = new Bundle();
        bundle.putSerializable("giftBean", giftBean);
        bundle.putBoolean("hammerOne", hammerOne);
        bundle.putSerializable("allGiftData", (java.io.Serializable) allGiftData);
        sDialog.setArguments(bundle);
        return sDialog;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        mActivity = (BaseActivity) getActivity();
    }

    @Override
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        View view = View.inflate(mActivity, R.layout.dialog_egg_gift_show, null);
        mUnbinder = ButterKnife.bind(this, view);

        initData();
        startAnimation();

//        Dialog dialog = new Dialog(mActivity, R.style.PXDialog);
//        dialog.setContentView(view);
//        dialog.setCanceledOnTouchOutside(true);
//
//        Window window = dialog.getWindow();
//        window.setGravity(Gravity.CENTER);
//        WindowManager.LayoutParams params = window.getAttributes();
//        params.width = mActivity.getWindowManager().getDefaultDisplay().getWidth();
//        params.height = mActivity.getWindowManager().getDefaultDisplay().getHeight();
//        window.setAttributes(params);

        Dialog dialog = new Dialog(mActivity, R.style.PXBottomTraDialog);
        dialog.setContentView(view);
        dialog.setCanceledOnTouchOutside(true);
        Window alertWindow = dialog.getWindow();
        alertWindow.setGravity(Gravity.BOTTOM);

        WindowManager.LayoutParams params = alertWindow.getAttributes();
        params.width = mActivity.getWindowManager().getDefaultDisplay().getWidth();
        params.height = (int) (mActivity.getWindowManager().getDefaultDisplay().getWidth() * 1.2);
        alertWindow.setAttributes(params);

        return dialog;
    }

    private void initData() {
        if (getArguments().getSerializable("giftBean") != null) {
            mGiftBean = (HnEggHammerModel.DBean.GiftBean) getArguments().getSerializable("giftBean");
            if (mGiftBean != null) {
                // 设置礼物图片
                FrescoExtKt.setControllerOriginal(mFivGift, mGiftBean.getGift_logo());
                // 设置礼物名称和数量
                mTvGiftNameAndNum.setText(mGiftBean.getGift_name() + " x" + mGiftBean.getGift_number());
                // 设置金币数量
                mTvGiftCoin.setText(mGiftBean.getGift_coin());
            }
        }
        
        // 获取所有礼物数据
        if (getArguments().getSerializable("allGiftData") != null) {
            mAllGiftData = (List<HnEggHammerModel.DBean.GiftBean>) getArguments().getSerializable("allGiftData");
        }
        
        // 根据 hammerOne 参数决定是否显示 ivMoreLog
        mHammerOne = getArguments().getBoolean("hammerOne", true);
        if (mIvMoreLog != null) {
            mIvMoreLog.setVisibility(mHammerOne ? View.GONE : View.VISIBLE);
        }
    }

    private void startAnimation() {
//        // 背景旋转动画
//        android.view.animation.RotateAnimation rotateAnimation = new android.view.animation.RotateAnimation(
//                0f, 360f,
//                Animation.RELATIVE_TO_SELF, 0.5f,
//                Animation.RELATIVE_TO_SELF, 0.5f);
//        rotateAnimation.setDuration(8000);
//        rotateAnimation.setRepeatCount(Animation.INFINITE);
//        rotateAnimation.setInterpolator(new android.view.animation.LinearInterpolator());
//        mIvBg.startAnimation(rotateAnimation);

        // 礼物图片缩放动画
        ScaleAnimation scaleAnimation = new ScaleAnimation(
                0.5f, 1.0f,
                0.5f, 1.0f,
                Animation.RELATIVE_TO_SELF, 0.5f,
                Animation.RELATIVE_TO_SELF, 0.5f);
        scaleAnimation.setDuration(500);
        scaleAnimation.setInterpolator(new android.view.animation.OvershootInterpolator());
        mFivGift.startAnimation(scaleAnimation);
    }

    @Override
    public void show(FragmentManager manager, String tag) {
        try {
            manager.beginTransaction().remove(this).commitAllowingStateLoss();
            super.show(manager, tag);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void dialogDismiss() {
        if (sDialog != null) {
            sDialog.dismissAllowingStateLoss();
            sDialog = null;
        }
    }

    @Override
    public void onDismiss(DialogInterface dialog) {
        super.onDismiss(dialog);
        sDialog = null;
    }

    @OnClick({R.id.rlRootView, R.id.ivMoreLog,R.id.ivClose})
    public void onViewClicked(View view) {
        if (view.getId() == R.id.ivMoreLog) {
            // 点击查看更多记录，打开 HnEggNowLogDialog
            // 优先使用完整的礼物列表，否则使用当前礼物
            List<HnEggHammerModel.DBean.GiftBean> giftList = mAllGiftData != null ? mAllGiftData : new ArrayList<>();
            if (giftList.isEmpty() && mGiftBean != null) {
                giftList.add(mGiftBean);
            }
            HnEggNowLogDialog.newInstance(giftList).show(mActivity.getSupportFragmentManager(), "nowLog");
            // 不关闭当前弹窗
            dialogDismiss();
        } else {
            dialogDismiss();
        }
    }
}