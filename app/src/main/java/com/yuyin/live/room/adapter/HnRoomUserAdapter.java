package com.yuyin.live.room.adapter;

import com.hn.library.utils.HnColorfulNicknameUtil;

import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;

import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.module.LoadMoreModule;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hn.library.config.HnConstants;
import com.hn.library.control.HnUserControl;
import com.hn.library.fresco.FrescoConfig;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.utils.HnUtils;
import com.hn.library.view.edit.HnSkinTextView;
import com.hn.library.utils.HnLevelUtil;
import com.yuyin.live.R;
import com.yuyin.live.room.TtRoomConstans;
import com.yuyin.live.room.model.HnRoomOnlineUserModel;
import com.yuyin.live.room.model.TtRoomOnlineUserModel;

import java.util.List;

/**
 */

public class HnRoomUserAdapter extends BaseQuickAdapter<HnRoomOnlineUserModel.DBean.ListBean, BaseViewHolder> implements LoadMoreModule {
    private String mUserRole = TtRoomConstans.ROOM_ROLE_NORMAL;

    public HnRoomUserAdapter(@Nullable List<HnRoomOnlineUserModel.DBean.ListBean> data) {
        super(R.layout.adapter_room_user, data);
        addChildClickViewIds(R.id.mIvHead,R.id.tvFollow,R.id.mRlClick);
    }

    @Override
    protected void convert(BaseViewHolder helper, HnRoomOnlineUserModel.DBean.ListBean item) {
        helper.setGone(R.id.ivCp,!item.isCp());

        FrescoExtKt.setControllerDefUrl( helper.getView(R.id.mIvHead),item.getUser_avatar());
//        FrescoExtKt.setControllerDefStatic( helper.getView(R.id.mIvHead),item.getUser_avatar());

        helper.setText(R.id.mTvName, HnColorfulNicknameUtil.buildNickname(item.getUser_nickname(), item.getUser_colorful_nickname()));
        if (HnConstants.BOY.equals(item.getUser_gender())) {//男
            ((HnSkinTextView) helper.getView(R.id.mTvName)).setRightDrawable(R.drawable.icon_boy_single);
        } else {
            ((HnSkinTextView) helper.getView(R.id.mTvName)).setRightDrawable(R.drawable.icon_gril_single);
        }

        if(item.getSudGameProgress()==null || item.getSudGameProgress().isEmpty()){
            helper.setGone(R.id.mTvIsGame, true);
        }else {
            helper.setGone(R.id.mTvIsGame, false);
            helper.setText(R.id.mTvIsGame, item.getSudGameProgress());
        }


        HnSkinTextView mTvName = helper.getView(R.id.mTvName);
        if ("Y".equals(item.getIs_last_month_super_user())) {
            mTvName.setTextColor(ContextCompat.getColor(getContext(), R.color.super_rich_in_room));
        } else {
            mTvName.setTextColor(ContextCompat.getColor(getContext(), R.color.comm_text_color_white));
        }

        HnLevelUtil.setUserLevel(helper.getView(R.id.mIvCharmLv), item.getUser_charm_level(),
                helper.getView(R.id.mIvRichLv), item.getUser_rich_level(),
                helper.getView(R.id.mIvMedal),item.getUser_nobility_source(),
                helper.getView(R.id.mIvHeadTitle),item.getUser_title_source()
        );
        if (HnUserControl.getInstance().isGoodUserNumber(item.getUser_number(), "")) {
            helper.setGone(R.id.mIvGoodNumber, false);
        } else {
            helper.setGone(R.id.mIvGoodNumber, true);
        }
        if (TtRoomConstans.userIsSuperAdmin(item.getUser_role_flg())) {
            helper.setImageResource(R.id.mIvAdmin, R.drawable.icon_room_service);
            helper.setGone(R.id.mIvAdmin, false);
        } else if (TtRoomConstans.userIsOwner(item.getUser_role_flg())) {
            helper.setImageResource(R.id.mIvAdmin, R.drawable.icon_room_house);
            helper.setGone(R.id.mIvAdmin, false);
        } else if (TtRoomConstans.userIsAdmin(item.getUser_role_flg())) {
            helper.setImageResource(R.id.mIvAdmin, R.drawable.icon_room_admin);
            helper.setGone(R.id.mIvAdmin, false);
        } else {
            helper.setGone(R.id.mIvAdmin, true);
        }
        if (TtRoomConstans.userIsSuperAdmin(mUserRole)) {
            helper.setGone(R.id.mIvRight, false);
        } else if (TtRoomConstans.userIsOwner(mUserRole) && !TtRoomConstans.userIsSuperAdmin(item.getUser_role_flg())) {
            helper.setGone(R.id.mIvRight, false);
        } else if (TtRoomConstans.userIsAdmin(mUserRole)
                && !TtRoomConstans.userIsOwner(item.getUser_role_flg())
                && !TtRoomConstans.userIsSuperAdmin(item.getUser_role_flg())) {
            helper.setGone(R.id.mIvRight, false);
        } else {
            helper.setGone(R.id.mIvRight, true);
        }

        if (HnUserControl.getInstance().isMe(item.getUser_id())){
            helper.setGone(R.id.rlOnlineUserEnd,true);
        }else {
            helper.setGone(R.id.rlOnlineUserEnd,false);
        }

        TextView tvFollow = helper.getView(R.id.tvFollow);
        if (HnUserControl.getInstance().isMe(item.getUser_id())||-1==item.getFollow_flg()){
            tvFollow.setVisibility(View.GONE);
        }else {
            tvFollow.setVisibility(View.VISIBLE);
            if (1 == item.getFollow_flg()){
                tvFollow.setText(R.string.followed);
                tvFollow.setTextColor(ContextCompat.getColor(getContext(),R.color.room_online_follow));
                tvFollow.setBackground(ContextCompat.getDrawable(getContext(),R.drawable.live_btn_start_bg_half));
                tvFollow.setPadding(HnUtils.dip2px(getContext(),14),HnUtils.dip2px(getContext(),4)
                        ,HnUtils.dip2px(getContext(),14),HnUtils.dip2px(getContext(),4));
            }else {
                tvFollow.setText(R.string.follow);
                tvFollow.setTextColor(ContextCompat.getColor(getContext(),R.color.comm_text_color_white));
                tvFollow.setBackground(ContextCompat.getDrawable(getContext(),R.drawable.live_btn_start_bg));
                tvFollow.setPadding(HnUtils.dip2px(getContext(),20),HnUtils.dip2px(getContext(),4),
                        HnUtils.dip2px(getContext(),20),HnUtils.dip2px(getContext(),4));
            }
        }
    }

    public void setAdminAndOwenr(String mUserRole) {
        this.mUserRole = mUserRole;
//        notifyDataSetChanged();
    }
}
