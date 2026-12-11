package com.yuyin.live.room.adapter;

import com.hn.library.utils.HnColorfulNicknameUtil;

import android.text.TextUtils;

import androidx.annotation.Nullable;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hn.library.config.HnConstants;
import com.hn.library.fresco.FrescoConfig;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.view.edit.HnSkinTextView;
import com.hn.library.view.roundbutton.RoundButton;
import com.hn.library.utils.HnLevelUtil;
import com.yuyin.live.R;
import com.yuyin.live.room.TtRoomConstans;
import com.yuyin.live.room.model.TtRoomOnlineUserModel;

import java.util.List;

/**
 */

public class HnRoomUserNoSeatAdapter extends BaseQuickAdapter<TtRoomOnlineUserModel.DBean.OnlineUserBean, BaseViewHolder> {

    public HnRoomUserNoSeatAdapter(@Nullable List<TtRoomOnlineUserModel.DBean.OnlineUserBean> data) {
        super(R.layout.adapter_room_user_no_seat, data);
        addChildClickViewIds(R.id.mIvHead,R.id.mRlClick);
    }

    @Override
    protected void convert(BaseViewHolder helper, TtRoomOnlineUserModel.DBean.OnlineUserBean item) {
       FrescoExtKt.setControllerDefUrl( helper.getView(R.id.mIvHead),item.getUser_avatar());

        helper.setText(R.id.mTvName, HnColorfulNicknameUtil.buildNickname(item.getUser_nickname(), item.getUser_colorful_nickname()));
        HnSkinTextView mTvName = helper.getView(R.id.mTvName);
        if (HnConstants.BOY.equals(item.getUser_gender())) {//男
            mTvName.setRightDrawable(R.drawable.icon_boy_single);
        } else {
            mTvName.setRightDrawable(R.drawable.icon_gril_single);
        }

        HnLevelUtil.setRichLevel(helper.getView(R.id.mIvRichLv), item.getUser_rich_level());
        HnLevelUtil.setCharmLevel(helper.getView(R.id.mIvCharmLv), item.getUser_charm_level());


        RoundButton mTvAdmin = helper.getView(R.id.mTvAdmin);
        if (TtRoomConstans.userIsSuperAdmin(item.getUser_role_flg())) {
            helper.setText(R.id.mTvAdmin, "官方");
            helper.setGone(R.id.mTvAdmin, false);
            mTvAdmin.setBtnBackgroundColor(0xffFF6666);

        } else if (TtRoomConstans.userIsOwner(item.getUser_role_flg())) {
            helper.setText(R.id.mTvAdmin, "房主");
            helper.setGone(R.id.mTvAdmin, false);
            mTvAdmin.setBtnBackgroundColor(0xffff6666);
        } else if (TtRoomConstans.userIsAdmin(item.getUser_role_flg())) {
            helper.setText(R.id.mTvAdmin, "管理");
            helper.setGone(R.id.mTvAdmin, false);
            mTvAdmin.setBtnBackgroundColor(0xffffa115);
        } else {
            helper.setGone(R.id.mTvAdmin, true);
        }

    }

}
