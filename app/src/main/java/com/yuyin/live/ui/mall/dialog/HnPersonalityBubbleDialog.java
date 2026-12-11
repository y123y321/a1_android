package com.yuyin.live.ui.mall.dialog;

import android.app.Dialog;
import android.app.DialogFragment;
import android.app.FragmentManager;
import android.graphics.Bitmap;
import android.graphics.NinePatch;
import android.graphics.Rect;
import android.graphics.drawable.NinePatchDrawable;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.LinearLayout;

import com.bumptech.glide.Glide;
import com.bumptech.glide.request.target.SimpleTarget;
import com.bumptech.glide.request.transition.Transition;
import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.base.adapter.BaseViewHolder;
import com.hn.library.base.adapter.CommRecyclerAdapter;
import com.hn.library.control.HnUserControl;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.glide.GlideUtil;
import com.hn.library.recycler.HnLinearLayoutManager;
import com.hn.library.utils.HnServiceErrorUtil;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.view.edit.HnSkinTextView;
import com.rance.chatui.util.ChatUiUtils;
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

/**
 * 类描述：头饰预览
 * 创建人：刘勇
 * 创建时间：2017/2/22 16:22
 * 修改人：刘勇
 * 修改时间：2017/2/22 16:34
 * 修改备注：
 * Version:  1.0.0
 */

public class HnPersonalityBubbleDialog extends DialogFragment implements BaseRequestStateListener {

    @BindView(R.id.mTvPriceAndDay)
    HnSkinTextView mTvPriceAndDay;
    @BindView(R.id.mRecycler)
    RecyclerView mRecycler;
    @BindView(R.id.mLlBuy)
    LinearLayout mLlBuy;


    private BaseActivity mActivity;
    private HnMallListModel.DBean.ListBean mBean;
    private boolean mIsBuy = true;

    private HnMallBiz mMallBiz;

    public static HnPersonalityBubbleDialog getInstance(HnMallListModel.DBean.ListBean bean, boolean buy) {
        HnPersonalityBubbleDialog dialog = new HnPersonalityBubbleDialog();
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
    private Unbinder mUnbinder;
    @Override
    public void onDestroyView() {
        super.onDestroyView();
        if(mUnbinder!=null)mUnbinder.unbind();
    }
    @Override
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        mMallBiz = new HnMallBiz(mActivity);
        mMallBiz.setListener(this);

        mBean = (HnMallListModel.DBean.ListBean) getArguments().getSerializable("bean");
        mIsBuy = getArguments().getBoolean("buy");
        if ("Y".equals(mBean.getExpire_flg())) {
            mIsBuy = true;
        }

        View view = View.inflate(mActivity, R.layout.dialog_personality_bubble, null);
        mUnbinder= ButterKnife.bind(this, view);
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
        } else if(HnMallListModel.BuyTypeActivity.equals(mBean.getOrnament_buy_category())){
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
        initAdapter();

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

    private void initAdapter() {
        mRecycler.setLayoutManager(new HnLinearLayoutManager(mActivity, LinearLayoutManager.VERTICAL, false));
        mRecycler.setAdapter(new CommRecyclerAdapter() {
            @Override
            protected void onBindView(BaseViewHolder holder, int position) {
                FrescoExtKt.setControllerDefUrl(holder.getView(R.id.mIvImg), HnUserControl.getInstance().getUserAvatar());
                if (position == 0) {
                    holder.setTextViewText(R.id.tv_msg_content, "你好");
                } else {
                    holder.setTextViewText(R.id.tv_msg_content, "很高兴认识你");
                }

                Glide.with(getActivity())
                        .asBitmap()
                        .load(mBean.getOrnament_9patch())//签到整体 背景
                        .into(new SimpleTarget<Bitmap>() {
                            @Override
                            public void onResourceReady(@NonNull Bitmap resource, @Nullable Transition<? super Bitmap> transition) {
                                if (NinePatch.isNinePatchChunk(resource.getNinePatchChunk())) {
                                    NinePatchDrawable drawable = new NinePatchDrawable(resource, resource.getNinePatchChunk(), new Rect(), null);
                                    holder.getView(R.id.tv_msg_content).setBackground(drawable);    //设置背景
                                }else {
                                    NinePatchDrawable drawable = new NinePatchDrawable(resource, GlideUtil.createNinePic(resource.getWidth(),resource.getHeight()), new Rect(), null);
                                    holder.getView(R.id.tv_msg_content).setBackground(drawable);    //设置背景
                                }
                            }        //设置宽高
                        });

                ChatUiUtils.setBubbleGif(mBean.getBobble_gif_list(), holder.getView(R.id.mIvLeftTop),
                        holder.getView(R.id.mIvLeftBottom),
                        holder.getView(R.id.mIvRightTop),
                        holder.getView(R.id.mIvRightBottom),
                        holder.getView(R.id.mIvBigLeftBottom),
                        holder.getView(R.id.mIvBigRightBottom));
            }

            @Override
            protected int getLayoutID(int position) {
                return R.layout.adapter_bubble_perview;
            }

            @Override
            public int getItemCount() {
                return 2;
            }
        });
    }


    private DialogClickListener listener;

    public HnPersonalityBubbleDialog setOnDialogCLickListener(DialogClickListener listener) {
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
                            HnWebActivity.luncher(mActivity,mBean.getOrnament_subtitle(),mBean.getActivity_target_info(), HnWebActivity.Activity);
                        }
                    }
                } else {
                    mMallBiz.editUserBubble(mBean.getOrnament_id());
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
        } else if (mMallBiz.MallEditUserBubble.equals(type)) {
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
            super.show(manager, "personalityBubble");
        } catch (Exception e) {
            //同一实例使用不同的tag会异常,这里捕获一下
            e.printStackTrace();
        }

    }


}

