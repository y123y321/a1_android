package com.yuyin.live.ui.userhome.adapter;

import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.module.LoadMoreModule;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hn.library.control.HnAppConfigUtil;
import com.hn.library.fresco.FrescoConfig;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.view.edit.HnSkinTextView;
import com.reslibrarytwo.model.HnHomeCateRoomModel;
import com.yuyin.live.R;
import com.yuyin.live.room.TtRoomConstans;
import com.yuyin.live.widget.SwipeMenuLayout;

import java.util.List;

/**
 */

public class HnUserHomeRoomAdapter extends BaseQuickAdapter<HnHomeCateRoomModel.DBean.ListBean, BaseViewHolder> implements LoadMoreModule {

    private boolean isCollect;

    public HnUserHomeRoomAdapter(boolean isCollect, @Nullable List<HnHomeCateRoomModel.DBean.ListBean> data) {
        super(R.layout.adapter_user_home_room, data);
        this.isCollect = isCollect;
        addChildClickViewIds(R.id.mTvDelete,R.id.mRlClick);
        addChildLongClickViewIds(R.id.mRlClick);
    }

    @Override
    protected void convert(BaseViewHolder helper, HnHomeCateRoomModel.DBean.ListBean item) {
        if (!isCollect)
            ((SwipeMenuLayout) helper.getView(R.id.mSwipeLayout)).setSwipeEnable(false);

        if (TtRoomConstans.userIsOwner(item.getUser_role_flg())) {
            ((SwipeMenuLayout) helper.getView(R.id.mSwipeLayout)).setSwipeEnable(false);
        }
        FrescoExtKt.setControllerDefUrl(helper.getView(R.id.mIvHead), item.getRoom_cover(),FrescoExtKt.Width_Size_Max);
        helper.setText(R.id.mTvRoomName, item.getRoom_name());
        helper.getView(R.id.mTvRoomName).setSelected(true);
        helper.setText(R.id.mTvRoomId, "房间号:" + item.getRoom_number());

        if (TtRoomConstans.isGoodRoomNumber(item.getRoom_number_pretty_flg(), "")) {
            ((HnSkinTextView) helper.getView(R.id.mTvRoomId)).setLeftDrawable(R.drawable.icon_goodnumber_type);
        } else {
            ((HnSkinTextView) helper.getView(R.id.mTvRoomId)).setLeftDrawable(0);
        }

        if (TtRoomConstans.userIsOwner(item.getUser_role_flg())) {
            helper.setImageResource(R.id.mIvAdmin, R.drawable.icon_room_house);
            helper.setGone(R.id.mIvAdmin, false);
        } else if (TtRoomConstans.userIsAdmin(item.getUser_role_flg())) {
            helper.setImageResource(R.id.mIvAdmin, R.drawable.icon_room_admin);
            helper.setGone(R.id.mIvAdmin, false);
        } else {
            helper.setGone(R.id.mIvAdmin, true);
        }

        if (!"Y".equals(item.getRoom_open_flg())) {
            helper.setImageResource(R.id.mIvState, R.drawable.icon_userhome_room_unselect);
            helper.setGone(R.id.mIvLock, true);
        } else if ("Y".equals(item.getRoom_auth_flg())) {
            helper.setImageResource(R.id.mIvState, R.drawable.icon_userhome_room_select);
            helper.setGone(R.id.mIvLock, false);
        } else {
            helper.setImageResource(R.id.mIvState, R.drawable.icon_userhome_room_select);
            helper.setGone(R.id.mIvLock, true);
        }



        LinearLayout llItemType = helper.getView(R.id.llUserHomeRoomType);
        if (TtRoomConstans.ROOM_LIVE.equals(item.getRoom_category())){
            llItemType.setVisibility(View.VISIBLE);
            llItemType.setBackground(ContextCompat.getDrawable(getContext(),R.drawable.shape_gradient_live_room_tab));
            FrescoExtKt.setControllerDefRes(helper.getView(R.id.mIvGIF),R.drawable.gif_icon_room_cate,FrescoExtKt.Width_Size_Min);
            helper.setText(R.id.tvRoomTypeName,"直播间");
        }else if (TextUtils.isEmpty(item.getRoom_category())){
            llItemType.setVisibility(View.GONE);
        }else {
            llItemType.setVisibility(View.VISIBLE);
            llItemType.setBackground(ContextCompat.getDrawable(getContext(),R.drawable.shape_gradient_normal_room_tab));
            FrescoExtKt.setControllerDefRes(helper.getView(R.id.mIvGIF),R.drawable.gif_icon_room_cate,FrescoExtKt.Width_Size_Min);
            helper.setText(R.id.tvRoomTypeName,helper.itemView.getContext().getString(R.string.party_room_type, HnAppConfigUtil.getAppName()));
        }
    }
}
