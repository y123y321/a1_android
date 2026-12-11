package com.yuyin.live.ui.chat.adapter;

import android.content.Intent;

import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;

import android.graphics.Color;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import android.view.View;

import com.chad.library.adapter.base.BaseMultiItemQuickAdapter;
import com.chad.library.adapter.base.module.LoadMoreModule;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.coorchice.library.SuperTextView;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.generic.RoundingParams;
import com.facebook.imagepipeline.common.ResizeOptions;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.hn.library.HnBaseApplication;
import com.hn.library.base.BaseActivity;
import com.hn.library.config.NetConstant;
import com.hn.library.recycler.HnLinearLayoutManager;
import com.hn.library.utils.HnDateUtils;
import com.hn.library.utils.HnDimenUtil;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.fresco.FrescoImageView;
import com.hn.library.recycler.HnMeaRecyclerView;
import com.hn.library.view.spantext.QMUISpanTouchFixTextView;
import com.hn.library.view.spantext.QMUITouchableSpan;
import com.reslibrarytwo.model.HnBannerModel;
import com.reslibrarytwo.model.HnSystemMessageItemBean;
import com.reslibrarytwo.model.HnSystemMessageModel;
import com.yuyin.live.R;
import com.yuyin.live.ui.web.HnWebActivity;
import com.yuyin.live.ui.account.activity.HnRechargeCoinActivity;
import com.yuyin.live.ui.invite.activity.HnInviteActivity;
import com.yuyin.live.ui.setting.activity.HnEditSayHelloActivity;
import com.yuyin.live.ui.user.activity.HnMineSignAndTaskActivity;
import com.yuyin.live.ui.userhome.activity.HnUserHomeActivity;
import com.yuyin.live.room.activity.HnRoomEnterActivity;

import java.util.ArrayList;
import java.util.List;

/**
 *
 */

public class HnSystemMessageAdapter extends BaseMultiItemQuickAdapter<HnSystemMessageModel.DBean.ListBean, BaseViewHolder> implements LoadMoreModule {

    private static final String TYPE_TECHNICIAN = "technician";//技能类型
    private static final String TYPE_TECHNICIAN_SAY_HI = "technician_say_hi";//打招呼类型

    private Gson mGson;
    private BaseActivity activity;

    public HnSystemMessageAdapter(@Nullable List<HnSystemMessageModel.DBean.ListBean> data, BaseActivity activity) {
        super(data);
        addItemType(HnSystemMessageModel.NoCover, R.layout.adapter_system_message);
        addItemType(HnSystemMessageModel.Cover, R.layout.adapter_system_message_cover);
        addChildClickViewIds(R.id.mTvRight, R.id.mTvLeft);
        this.activity = activity;
    }

    @Override
    protected void convert(BaseViewHolder helper, HnSystemMessageModel.DBean.ListBean item) {
        switch (helper.getItemViewType()) {
            case HnSystemMessageModel.NoCover:
                helper.setText(R.id.mTvTitle, item.getTitle());
                if (TYPE_TECHNICIAN.equals(item.getType()) || TYPE_TECHNICIAN_SAY_HI.equals(item.getType())) {
                    if (TextUtils.isEmpty(item.getUser_system_message_extra())) {
                        helper.setText(R.id.mTvContent, item.getContent());
                    } else {
                        try {
                            if (mGson == null) {
                                mGson = new Gson();
                            }
                            List<HnSystemMessageModel.DBean.ListBean.TextWithColorBean> list = mGson.fromJson(
                                    item.getUser_system_message_extra(),
                                    new TypeToken<ArrayList<HnSystemMessageModel.DBean.ListBean.TextWithColorBean>>() {
                                    }.getType());
                            if (list != null && list.size() > 0) {
                                ((QMUISpanTouchFixTextView) helper.getView(R.id.mTvContent)).setMovementMethodDefault();
                                ((QMUISpanTouchFixTextView) helper.getView(R.id.mTvContent)).setNeedForceEventToParent(false);
                                if (list.size() == 1) {
                                    helper.setText(R.id.mTvContent, generateSp(item.getContent(), list.get(0).getText_flg(), list.get(0).getText_color(), list.get(0).getText_url()));
                                } else {
                                    helper.setText(R.id.mTvContent, generateSpLoop(item.getContent(), list));
                                }
                            }
                        } catch (Exception e) {
                            helper.setText(R.id.mTvContent, item.getContent());
                        }
                    }
                } else {
                    helper.setText(R.id.mTvContent, item.getContent());
                }
                helper.setText(R.id.mTvTime, HnDateUtils.dateFormat(item.getUpdate_time(), "yyyy-MM-dd HH:mm"));
                if ("organization_invite".equals(item.getType())) {
                    helper.setGone(R.id.mLlSociety, false);
                    helper.setGone(R.id.mLine, false);
                    //'C(未操作)', 'Y(同意)', 'N(拒绝)', 'O(已过期)'
                    switch (item.getStatus()) {
                        case "C":
                            helper.setGone(R.id.mTvLeft, false);
                            helper.setGone(R.id.mTvRight, false);
                            helper.setText(R.id.mTvLeft, "拒绝");
                            helper.setText(R.id.mTvRight, "同意");
                            ((SuperTextView) helper.getView(R.id.mTvRight)).setSolid(ContextCompat.getColor(getContext(), R.color.comm_text_color_main));

                            ((SuperTextView) helper.getView(R.id.mTvLeft)).setStrokeColor(ContextCompat.getColor(getContext(), R.color.comm_text_color_main));
                            break;
                        case "Y":
                            helper.setGone(R.id.mTvLeft, true);
                            helper.setGone(R.id.mTvRight, false);
                            helper.setText(R.id.mTvRight, "已同意");
                            ((SuperTextView) helper.getView(R.id.mTvRight)).setSolid(ContextCompat.getColor(getContext(), R.color.comm_text_color_main));
                            ((SuperTextView) helper.getView(R.id.mTvLeft)).setStrokeColor(ContextCompat.getColor(getContext(), R.color.main_color_theme_tra_50));
                            break;
                        case "N":
                            helper.setGone(R.id.mTvLeft, true);
                            helper.setGone(R.id.mTvRight, false);
                            helper.setText(R.id.mTvRight, "已拒绝");
                            ((SuperTextView) helper.getView(R.id.mTvRight)).setSolid(ContextCompat.getColor(getContext(), R.color.main_color_theme_tra_50));
                            ((SuperTextView) helper.getView(R.id.mTvLeft)).setStrokeColor(ContextCompat.getColor(getContext(), R.color.main_color_theme));
                            break;
                        case "O":
                            helper.setGone(R.id.mTvLeft, true);
                            helper.setGone(R.id.mTvRight, false);
                            helper.setText(R.id.mTvRight, "已过期");
                            ((SuperTextView) helper.getView(R.id.mTvRight)).setSolid(ContextCompat.getColor(getContext(), R.color.main_color_theme_tra_50));
                            break;
                    }
                } else {
                    helper.setGone(R.id.mLlSociety, true);
                    helper.setGone(R.id.mLine, true);
                }
                break;
            case HnSystemMessageModel.Cover:
                HnMeaRecyclerView mRecycler = helper.getView(R.id.mRecycler);
                helper.setText(R.id.mTvTime, HnDateUtils.dateFormat(item.getUpdate_time(), "yyyy-MM-dd HH:mm"));
                mRecycler.setLayoutManager(new HnLinearLayoutManager(getContext(), LinearLayoutManager.VERTICAL, false));
                mRecycler.setHasFixedSize(true);
                if (item.getItemBeans() == null) {
                    if (mGson == null) mGson = new Gson();
                    item.setItemBeans(mGson.fromJson(item.getContent(), new TypeToken<List<HnSystemMessageItemBean>>() {
                    }.getType()));
                }
                mRecycler.setAdapter(new ItemAdapter(item.getItemBeans()));
                break;

        }


    }

    class ItemAdapter extends BaseMultiItemQuickAdapter<HnSystemMessageItemBean, BaseViewHolder> {
        public ItemAdapter(@Nullable List<HnSystemMessageItemBean> data) {
            super(data);
            addItemType(0, R.layout.adapter_system_message_item_image);
            addItemType(1, R.layout.adapter_system_message_item_text);
        }

        @Override
        protected void convert(BaseViewHolder helper, HnSystemMessageItemBean item) {
            switch (helper.getItemViewType()) {
                case 0:
                    FrescoImageView mIvImg = helper.getView(R.id.mIvImg);
                    if (getData().indexOf(item) == 0) {
                        RoundingParams roundingParams = RoundingParams.fromCornersRadii(HnDimenUtil.dp2px(getContext(), 12), HnDimenUtil.dp2px(getContext(), 12), 0f, 0f);
                        mIvImg.getHierarchy().setRoundingParams(roundingParams);
                    } else if (getData().indexOf(item) == getData().size() - 1) {
                        RoundingParams roundingParams = RoundingParams.fromCornersRadii(0f, 0f, HnDimenUtil.dp2px(getContext(), 12), HnDimenUtil.dp2px(getContext(), 12));
                        mIvImg.getHierarchy().setRoundingParams(roundingParams);
                    } else {
                        RoundingParams roundingParams = RoundingParams.fromCornersRadii(0f, 0f, 0f, 0f);
                        mIvImg.getHierarchy().setRoundingParams(roundingParams);
                    }
                    com.hn.library.fresco.FrescoExtKt.setSizedController(mIvImg, Fresco.newDraweeControllerBuilder()
                            .setImageRequest(ImageRequestBuilder.newBuilderWithSource(NetConstant.setImageUriMid(item.getShow_info()))
                                    .setProgressiveRenderingEnabled(true)
                                    .setResizeOptions(new ResizeOptions(HnDimenUtil.dp2px(HnBaseApplication.getContext(), 480),
                                            HnDimenUtil.dp2px(HnBaseApplication.getContext(), 480)))
                                    .build())
                            .setAutoPlayAnimations(true)
                            .setOldController(mIvImg.getController()));
                    mIvImg.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                            click(item.getTarget_type(), item.getShow_target_info());
                        }
                    });
                    break;
                case 1:
                    helper.setText(R.id.mTvContent, item.getShow_info());
                    helper.setGone(R.id.mline, getData().indexOf(item) == 0);
                    helper.getView(R.id.mTvContent).setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                            click(item.getTarget_type(), item.getShow_target_info());
                        }
                    });
                    break;
            }
        }
    }

    private void click(String type, String info) {
        if (HnBannerModel.InviteFriend.equals(type)) {
            HnInviteActivity.actionStart(getContext());
        } else if (HnBannerModel.Recharge.equals(type)) {
            getContext().startActivity(new Intent(getContext(), HnRechargeCoinActivity.class));
        } else if (HnBannerModel.TodaySignIn.equals(type)) {
            getContext().startActivity(new Intent(getContext(), HnMineSignAndTaskActivity.class));
        } else if (HnBannerModel.Room.equals(type)
                && !TextUtils.isEmpty(info)) {
            HnRoomEnterActivity.luncher(getContext(), info, false, "0", null);
        } else if (HnBannerModel.UserProfile.equals(type)
                && !TextUtils.isEmpty(info)) {
            HnUserHomeActivity.luncher(getContext(), info);
        } else if (!TextUtils.isEmpty(info)) {
            HnWebActivity.luncher(getContext(), HnUiUtils.getString(R.string.app_name), info,
                    HnWebActivity.Banner);
        }
    }

    private SpannableString generateSp(String text, String colorText, String color, String url) {
        SpannableString sp = new SpannableString(text);
        try {
            sp.setSpan(new QMUITouchableSpan(Color.parseColor(color),
                    Color.parseColor(color),
                    0x00000000, 0x00000000) {
                @Override
                public void onSpanClick(View widget) {
                    if (TextUtils.isEmpty(url)) {
                        return;
                    }
                    if (TYPE_TECHNICIAN_SAY_HI.equals(url)) {
                        if (activity != null) {
                            HnEditSayHelloActivity.Companion.actionStart(activity);
                        }
                    } else {
                        HnWebActivity.luncher(getContext(), "", url, HnBannerModel.Certificatio);
                    }
                }
            }, text.indexOf(colorText), text.indexOf(colorText) + colorText.length(), Spanned.SPAN_INCLUSIVE_EXCLUSIVE);
        } catch (Exception e) {
        }
        return sp;
    }

    private SpannableString generateSpLoop(String content, List<HnSystemMessageModel.DBean.ListBean.TextWithColorBean> list) {
        SpannableString sp = new SpannableString(content);
        try {
            if (list != null && list.size() > 0) {
                for (int i = 0; i < list.size(); i++) {
                    String url = list.get(i).getText_url();
                    sp.setSpan(new QMUITouchableSpan(Color.parseColor(list.get(i).getText_color()), Color.parseColor(list.get(i).getText_color()),
                            0x00000000, 0x00000000) {
                        @Override
                        public void onSpanClick(View widget) {
                            if (TextUtils.isEmpty(url)) {
                                return;
                            }
                            if (TYPE_TECHNICIAN_SAY_HI.equals(url)) {
                                if (activity != null) {
                                    HnEditSayHelloActivity.Companion.actionStart(activity);
                                }
                            } else {
                                HnWebActivity.luncher(getContext(), "", url, HnBannerModel.Certificatio);
                            }
                        }
                    }, content.indexOf(list.get(i).getText_flg()), content.indexOf(list.get(i).getText_flg()) + list.get(i).getText_flg().length(), Spanned.SPAN_INCLUSIVE_EXCLUSIVE);
                }
            }
        } catch (Exception e) {
        }
        return sp;
    }
}
