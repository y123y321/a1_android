package com.yuyin.live.ui.mall.dialog;

import android.app.Dialog;
import android.app.DialogFragment;
import android.app.FragmentManager;
import android.graphics.Color;
import android.os.Bundle;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.LinearLayout;

import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.control.HnUserControl;
import com.hn.library.svga.SVGAUtilKt;
import com.hn.library.utils.HnServiceErrorUtil;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.view.edit.HnSkinTextView;
import com.opensource.svgaplayer.SVGADrawable;
import com.opensource.svgaplayer.SVGADynamicEntity;
import com.opensource.svgaplayer.SVGAImageView;
import com.opensource.svgaplayer.SVGAVideoEntity;
import com.reslibrarytwo.model.HnMallListModel;
import com.yuyin.live.R;
import com.yuyin.live.ui.web.HnWebActivity;
import com.yuyin.live.ui.account.activity.HnRechargeCoinActivity;
import com.yuyin.live.ui.bindphone.activity.HnBindPhoneHintActivity;
import com.yuyin.live.ui.user.activity.HnMineSignAndTaskActivity;
import com.yuyin.live.biz.HnMallBiz;

import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import butterknife.Unbinder;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/**
 * 类描述：头饰预览
 * 创建人：刘勇
 * 创建时间：2017/2/22 16:22
 * 修改人：刘勇
 * 修改时间：2017/2/22 16:34
 * 修改备注：
 * Version:  1.0.0
 */

public class HnPersonalityMountDialog extends DialogFragment implements BaseRequestStateListener {

    @BindView(R.id.mSVGAImage)
    SVGAImageView mSVGAImage;
    @BindView(R.id.mTvPriceAndDay)
    HnSkinTextView mTvPriceAndDay;
    @BindView(R.id.mLlBuy)
    LinearLayout mLlBuy;
    private BaseActivity mActivity;
    private String mSvgaUrl;
    private HnMallListModel.DBean.ListBean mBean;
    private boolean mIsBuy = true;

    private HnMallBiz mMallBiz;
    private Unbinder mUnbinder;
    @Override
    public void onDestroyView() {
        super.onDestroyView();
        if(mUnbinder!=null)mUnbinder.unbind();
    }
    public static HnPersonalityMountDialog getInstance(HnMallListModel.DBean.ListBean bean, boolean buy) {
        HnPersonalityMountDialog dialog = new HnPersonalityMountDialog();
        Bundle bundle = new Bundle();
        bundle.putSerializable("bean", bean);
        bundle.putBoolean("buy", buy);
        dialog.setArguments(bundle);
        return dialog;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        mActivity = (BaseActivity) getActivity();
    }

    @Override
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        mMallBiz = new HnMallBiz(mActivity);
        mMallBiz.setListener(this);

        mBean = (HnMallListModel.DBean.ListBean) getArguments().getSerializable("bean");
        mIsBuy = getArguments().getBoolean("buy");
        mSvgaUrl = mBean.getOrnament_source();
        if ("Y".equals(mBean.getExpire_flg())) {
            mIsBuy = true;
        }
        View view = View.inflate(mActivity, R.layout.dialog_personality_mount, null);
        mUnbinder=   ButterKnife.bind(this, view);
        if (!mIsBuy) {
            mTvPriceAndDay.setLeftDrawable(0);
            mTvPriceAndDay.setText(R.string.now_setting);
        } else if (HnMallListModel.BuyTypeScore.equals(mBean.getOrnament_buy_category())) {
            mTvPriceAndDay.setLeftDrawable(0);
            mTvPriceAndDay.setText(mBean.getOrnament_sale_score() + "积分  ("
                    + ("-1".equals(mBean.getOrnament_effective_day()) ? "永久" : (mBean.getOrnament_effective_day() + "天")) + ")");
        } else if (HnMallListModel.BuyTypeCoin.equals(mBean.getOrnament_buy_category())) {
            mTvPriceAndDay.setText(mBean.getOrnament_sale_coin() + "  ("
                    + ("-1".equals(mBean.getOrnament_effective_day()) ? "永久" : (mBean.getOrnament_effective_day() + "天")) + ")");
        }  else if(HnMallListModel.BuyTypeActivity.equals(mBean.getOrnament_buy_category())){
            mTvPriceAndDay.setLeftDrawable(0);
            if(TextUtils.isEmpty(mBean.getActivity_target_info())){
                mTvPriceAndDay.setText("已结束");
                mLlBuy.setBackgroundResource(R.drawable.shape_mall_buyno_bottom);
            }else {
                mTvPriceAndDay.setText("去参与");
                mLlBuy.setBackgroundResource(R.drawable.shape_mall_buy_bottom);
            }
        }else {
            mTvPriceAndDay.setLeftDrawable(0);
            if ("Y".equals(mBean.getExpire_flg())) {
                mTvPriceAndDay.setText(mBean.getOrnament_subtitle() + "  (已失效)");
            } else {
                mTvPriceAndDay.setText(mBean.getOrnament_subtitle() + "  ("
                        + ("-1".equals(mBean.getOrnament_effective_day()) ? "永久" : (mBean.getOrnament_effective_day() + "天")) + ")");
            }
        }
        startAnim();

        Dialog dialog = new Dialog(mActivity, R.style.PXRightDialog);
        dialog.setContentView(view);
        dialog.setCanceledOnTouchOutside(true);
        Window alertWindow = dialog.getWindow();
        alertWindow.setGravity(Gravity.CENTER);
        //初始化组件
        WindowManager.LayoutParams params = alertWindow.getAttributes();
        params.width = (int) (mActivity.getWindowManager().getDefaultDisplay().getWidth() * 0.72);
        alertWindow.setAttributes(params);

        return dialog;
    }

    private void startAnim() {
        if (mSVGAImage == null || TextUtils.isEmpty(mSvgaUrl) || getActivity() == null) return;
        try {
            SVGAUtilKt.loadSVGAFromUrl(mSVGAImage, mSvgaUrl, new Function1<SVGAVideoEntity, Unit>() {
                @Override
                public Unit invoke(SVGAVideoEntity videoItem) {
                    if (getActivity() == null) {
                        return null;
                    }
                    if (!TextUtils.isEmpty(mBean.getOrnament_name())) {
                        if (mBean.getOrnament_name().contains("骑士")) {
                            SVGADynamicEntity dynamicEntity = new SVGADynamicEntity();
                            dynamicEntity.setHidden(true, "psd_1248");
                            SVGADrawable drawable = new SVGADrawable(videoItem, dynamicEntity);
                            mSVGAImage.setImageDrawable(drawable);
                        } else if (mBean.getOrnament_name().contains("男爵")) {
                            SVGADynamicEntity dynamicEntity = new SVGADynamicEntity();
                            dynamicEntity.setHidden(true, "psd_17");
                            SVGADrawable drawable = new SVGADrawable(videoItem, dynamicEntity);
                            mSVGAImage.setImageDrawable(drawable);
                        } else if (mBean.getOrnament_name().contains("子爵")) {
                            SVGADynamicEntity dynamicEntity = new SVGADynamicEntity();
                            dynamicEntity.setHidden(true, "psd_1319");
                            SVGADrawable drawable = new SVGADrawable(videoItem, dynamicEntity);
                            mSVGAImage.setImageDrawable(drawable);
                        } else if (mBean.getOrnament_name().contains("伯爵")) {
                            SVGADynamicEntity dynamicEntity = new SVGADynamicEntity();
                            dynamicEntity.setHidden(true, "psd_1602");
                            SVGADrawable drawable = new SVGADrawable(videoItem, dynamicEntity);
                            mSVGAImage.setImageDrawable(drawable);
                        } else if (mBean.getOrnament_name().contains("侯爵")) {
                            SVGADynamicEntity dynamicEntity = new SVGADynamicEntity();
                            dynamicEntity.setHidden(true, "psd_1857");
                            SVGADrawable drawable = new SVGADrawable(videoItem, dynamicEntity);
                            mSVGAImage.setImageDrawable(drawable);
                        } else if (mBean.getOrnament_name().contains("公爵")) {
                            SVGADynamicEntity dynamicEntity = new SVGADynamicEntity();
                            dynamicEntity.setHidden(true, "psd_2003");
                            SVGADrawable drawable = new SVGADrawable(videoItem, dynamicEntity);
                            mSVGAImage.setImageDrawable(drawable);
                        } else if (mBean.getOrnament_name().contains("君王")) {
                            SVGADynamicEntity dynamicEntity = new SVGADynamicEntity();
                            dynamicEntity.setHidden(true, "psd_2277");
                            SVGADrawable drawable = new SVGADrawable(videoItem, dynamicEntity);
                            mSVGAImage.setImageDrawable(drawable);
                        } else {
                            if (mSVGAImage != null) mSVGAImage.setVideoItem(videoItem);
                        }
                    } else {
                        if (mSVGAImage != null) mSVGAImage.setVideoItem(videoItem);
                    }
                    if (mSVGAImage != null) {
                        mSVGAImage.stepToFrame(0, true);
                    }
                    return null;
                }
            }, () -> null);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    private DialogClickListener listener;

    public HnPersonalityMountDialog setOnDialogCLickListener(DialogClickListener listener) {
        this.listener = listener;
        return this;
    }

    @OnClick({R.id.mLlBuy})
    public void onViewClicked(View view) {
        switch (view.getId()) {
            case R.id.mLlBuy:
                if (mBean == null) return;
                if (mIsBuy) {
                    if(HnUserControl.getInstance().isTouristUser()){
                        HnBindPhoneHintActivity.luncher(getActivity());
                        return;
                    }
                    if (HnMallListModel.BuyTypeScore.equals(mBean.getOrnament_buy_category())) {
                        if (!HnUserControl.getInstance().userScoreEnough(mBean.getOrnament_sale_score())) {
                            HnToastUtils.showToastShort(HnUiUtils.getString(R.string.user_score_not_enough));
                            HnMineSignAndTaskActivity.luncher(getActivity());
                            return;
                        }
                        mMallBiz.buyMall(mBean.getOrnament_id());
                    } else if (HnMallListModel.BuyTypeCoin.equals(mBean.getOrnament_buy_category())) {
                        if (!HnUserControl.getInstance().userCoinEnough(mBean.getOrnament_sale_coin())) {
                            HnToastUtils.showToastShort(HnUiUtils.getString(R.string.user_coin_not_enough));
                            HnRechargeCoinActivity.luncher(getActivity());
                            return;
                        }
                        mMallBiz.buyMall(mBean.getOrnament_id());
                    }else if(HnMallListModel.BuyTypeActivity.equals(mBean.getOrnament_buy_category())){
                        if(!TextUtils.isEmpty(mBean.getActivity_target_info())){
                            HnWebActivity.luncher(mActivity,mBean.getOrnament_subtitle(),mBean.getActivity_target_info(),HnWebActivity.Activity);
                        }
                    }
                } else {
                    mMallBiz.editUserMount(mBean.getOrnament_id());
                }
                break;
        }
    }

    @Override
    public void requesting() {

    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (getActivity() == null || mMallBiz == null) return;
        if (mMallBiz.MallBuy.equals(type)) {
            if (listener != null) {
                listener.sureClick();
            }
            dismissAllowingStateLoss();
        } else if (mMallBiz.MallEditUserMount.equals(type)) {
            if (listener != null) {
                listener.sureClick();
            }
            dismissAllowingStateLoss();
        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (getActivity() == null || mMallBiz == null) return;
        HnToastUtils.showToastShort(msg);
        if (mMallBiz.MallBuy.equals(type)) {
            if (getActivity() == null) return;

            if (HnServiceErrorUtil.USER_COIN_NOT_ENOUGH == code) {
                HnRechargeCoinActivity.luncher(mActivity);
            } else if (HnServiceErrorUtil.USER_SCORE_NOT_ENOUGH == code) {
                HnMineSignAndTaskActivity.luncher(mActivity);
            }
        }
    }

    public interface DialogClickListener {
        void sureClick();
    }

    @Override
    public void show(FragmentManager manager, String tag) {
        try {
            //在每个add事务前增加一个remove事务，防止连续的add
            manager.beginTransaction().remove(this).commitAllowingStateLoss();
            super.show(manager, "personalityMount");
        } catch (Exception e) {
            //同一实例使用不同的tag会异常,这里捕获一下
            e.printStackTrace();
        }

    }
    private void setText(SVGADynamicEntity dynamicEntity,String name,String giftName,String key){
        StringBuilder spannableStringBuilder = new StringBuilder(giftName+" "+name+"来了      ");
        TextPaint textPaint = new TextPaint();
        textPaint.setColor(Color.WHITE);
        textPaint.setTextSize(22);
//        textPaint.setShadowLayer(3, 2, 2, 0xff000000);
        dynamicEntity.setDynamicText(new StaticLayout(
                spannableStringBuilder,
                0,
                spannableStringBuilder.length(),
                textPaint,
                0,
                Layout.Alignment.ALIGN_NORMAL,
                1.0f,
                0.0f,
                false
        ), key);
    }

}
