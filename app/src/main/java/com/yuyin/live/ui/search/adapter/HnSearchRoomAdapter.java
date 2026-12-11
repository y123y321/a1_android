package com.yuyin.live.ui.search.adapter;

import android.app.Activity;
import android.graphics.Color;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.LinearLayout;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.module.LoadMoreModule;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hn.library.control.HnAppConfigUtil;
import com.hn.library.fresco.FrescoConfig;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.view.edit.HnSkinTextView;
import com.reslibrarytwo.model.HnHomeCateRoomModel;
import com.yuyin.live.R;
import com.yuyin.live.room.TtRoomConstans;
import com.yuyin.live.room.activity.HnRoomEnterActivity;
import com.yuyin.live.widget.SwipeMenuLayout;

import java.util.List;

/**
 */

public class HnSearchRoomAdapter extends BaseQuickAdapter<HnHomeCateRoomModel.DBean.ListBean, BaseViewHolder> implements LoadMoreModule {
    private String keyword = "";
    public void setKeyword(String keyword) {
        this.keyword = keyword;
    }
    public HnSearchRoomAdapter(@Nullable List<HnHomeCateRoomModel.DBean.ListBean> data) {
        super(R.layout.adapter_user_home_room, data);
    }

    @Override
    protected void convert(BaseViewHolder helper, HnHomeCateRoomModel.DBean.ListBean item) {
        FrescoExtKt.setControllerDefUrl(helper.getView(R.id.mIvHead), item.getRoom_cover(),FrescoExtKt.Width_Size_Max);
        helper.setText(R.id.mTvRoomId, "ID: " + item.getRoom_number());
        if (!TextUtils.isEmpty(item.getRoom_name())) {
            int bstart = item.getRoom_name().indexOf(keyword);
            int bend = bstart + keyword.length();
            if(bstart>-1&&bend>-1){
                SpannableString spannableString = new SpannableString(item.getRoom_name());
                spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#FF6B64")),bstart, bend, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
                helper.setText(R.id.mTvRoomName, spannableString);
            }else {
                helper.setText(R.id.mTvRoomName, item.getRoom_name());
            }
        }

        if (TtRoomConstans.isGoodRoomNumber(item.getRoom_number_pretty_flg(), "")) {
            ((HnSkinTextView) helper.getView(R.id.mTvRoomId)).setLeftDrawable(R.drawable.icon_goodnumber_type);
        } else {
            ((HnSkinTextView) helper.getView(R.id.mTvRoomId)).setLeftDrawable(0);
        }
        helper.setGone(R.id.mIvAdmin, true);
        ((SwipeMenuLayout) helper.getView(R.id.mSwipeLayout)).setSwipeEnable(false);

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

        helper.getView(R.id.mRlClick).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                if(TtRoomConstans.ROOM_LIVE.equals(item.getRoom_category())){
                    HnRoomEnterActivity.luncher(getContext(), item.getRoom_id(), false, item.getRoom_user_id(),"");
                }else {
                    if ("Y".equals(item.getRoom_open_flg())) {
                        HnRoomEnterActivity.luncher((Activity) getContext(), item.getRoom_id(),
                                "Y".equals(item.getRoom_auth_flg()) ? true : false,
                                item.getRoom_user_id(),null);
                    } else {
                        HnToastUtils.showToastShort(HnUiUtils.getString(R.string.room_is_close));

                    }
                }

            }
        });
    }
}
