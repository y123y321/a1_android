package com.yuyin.live.ui.search.adapter;

import android.app.Activity;
import android.graphics.Color;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.module.LoadMoreModule;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hn.library.control.HnAppConfigUtil;
import com.hn.library.config.HnUrl;
import com.hn.library.config.NetConstant;
import com.hn.library.control.HnUserControl;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.okgocallback.HnHashMap;
import com.hn.library.okgocallback.JsonCallback;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.view.edit.HnSkinTextView;
import com.lzy.okgo.OkGo;
import com.reslibrarytwo.model.BaseResponseModel;
import com.reslibrarytwo.model.HnHomeCateRoomModel;
import com.reslibrarytwo.model.HnSearchResultRoomModel;
import com.yuyin.live.R;
import com.yuyin.live.room.TtRoomConstans;
import com.yuyin.live.room.activity.HnRoomEnterActivity;
import com.yuyin.live.widget.SwipeMenuLayout;

import java.util.List;

/**
 */

public class HnSearchResultRoomAdapter extends BaseQuickAdapter<HnSearchResultRoomModel.DBean.ListBean, BaseViewHolder> implements LoadMoreModule {
    private String keyword = "";

    public void setKeyword(String keyword) {
        this.keyword = keyword;
    }

    public HnSearchResultRoomAdapter(@Nullable List<HnSearchResultRoomModel.DBean.ListBean> data) {
        super(R.layout.adapter_user_home_room_result, data);
    }

    @Override
    protected void convert(BaseViewHolder helper, HnSearchResultRoomModel.DBean.ListBean item) {
        FrescoExtKt.setControllerDefUrl(helper.getView(R.id.mIvHead), item.getRoom_cover(), FrescoExtKt.Width_Size_Max);
        helper.setText(R.id.mTvRoomId, "ID: " + item.getRoom_number());
        if (!TextUtils.isEmpty(item.getRoom_name())) {
            int bstart = item.getRoom_name().indexOf(keyword);
            int bend = bstart + keyword.length();
            if (bstart > -1 && bend > -1) {
                SpannableString spannableString = new SpannableString(item.getRoom_name());
                spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#FF6B64")), bstart, bend, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
                helper.setText(R.id.mTvRoomName, spannableString);
            } else {
                helper.setText(R.id.mTvRoomName, item.getRoom_name());
            }
        }

        if (!TextUtils.isEmpty(item.getCategory_bg())) {
            if(!TtRoomConstans.ROOM_LIVE.equals(item.getRoom_category())){
                helper.setGone(R.id.ivTagType, false);
                FrescoExtKt.setControllerDefUrl(helper.getView(R.id.ivTagType), item.getCategory_bg(), FrescoExtKt.Width_Size_Min);
            }

        } else {
            helper.setGone(R.id.ivTagType, true);
        }

        if ("Y".equals(item.getCollectFlg())) {
            helper.setText(R.id.mTvRoomCollect, "已收藏");
            helper.setBackgroundResource(R.id.mTvRoomCollect, R.drawable.shape_search_collect);

        } else {
            helper.setText(R.id.mTvRoomCollect, "收藏");
            helper.setBackgroundResource(R.id.mTvRoomCollect, R.drawable.shape_search_uncollect);
        }



        if (TtRoomConstans.isGoodRoomNumber(item.getRoom_number_pretty_flg(), "")) {
            ((HnSkinTextView) helper.getView(R.id.mTvRoomId)).setLeftDrawable(R.drawable.icon_goodnumber_type);
        } else {
            ((HnSkinTextView) helper.getView(R.id.mTvRoomId)).setLeftDrawable(0);
        }
        helper.setGone(R.id.mIvAdmin, true);
        if (!"Y".equals(item.getRoom_open_flg())) {

        } else if ("Y".equals(item.getRoom_auth_flg())) {
            helper.setGone(R.id.mRlSuo, false);
        } else {
            helper.setGone(R.id.mRlSuo, true);
        }

        LinearLayout llItemType = helper.getView(R.id.llUserHomeRoomType);
        if (TtRoomConstans.ROOM_LIVE.equals(item.getRoom_category())) {
            llItemType.setVisibility(View.VISIBLE);
            llItemType.setBackground(ContextCompat.getDrawable(getContext(), R.drawable.shape_gradient_live_room_tab));
            FrescoExtKt.setControllerDefRes(helper.getView(R.id.mIvGIF), R.drawable.gif_icon_room_cate, FrescoExtKt.Width_Size_Min);
            helper.setText(R.id.tvRoomTypeName, "直播间");
        } else if (TextUtils.isEmpty(item.getRoom_category())) {
            llItemType.setVisibility(View.GONE);
        } else {
            llItemType.setVisibility(View.VISIBLE);
            llItemType.setBackground(ContextCompat.getDrawable(getContext(), R.drawable.shape_gradient_normal_room_tab));
            FrescoExtKt.setControllerDefRes(helper.getView(R.id.mIvGIF), R.drawable.gif_icon_room_cate, FrescoExtKt.Width_Size_Min);
            helper.setText(R.id.tvRoomTypeName, helper.itemView.getContext().getString(R.string.party_room_type, HnAppConfigUtil.getAppName()));
        }

        helper.getView(R.id.mRlClick).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                if (TtRoomConstans.ROOM_LIVE.equals(item.getRoom_category())) {
                    HnRoomEnterActivity.luncher(getContext(), item.getRoom_id(), false, item.getRoom_user_id(), "");
                } else {
                    if ("Y".equals(item.getRoom_open_flg())) {
                        HnRoomEnterActivity.luncher((Activity) getContext(), item.getRoom_id(),
                                "Y".equals(item.getRoom_auth_flg()) ? true : false,
                                item.getRoom_user_id(), null);
                    } else {
                        HnToastUtils.showToastShort(HnUiUtils.getString(R.string.room_is_close));

                    }
                }

            }
        });

        helper.getView(R.id.mTvRoomCollect).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                setCollectRoom(item.getCollectFlg(),item.getRoom_id(),helper.getView(R.id.mTvRoomCollect),item);
            }
        });

    }

    public void setCollectRoom(final String state, final String roomId, TextView view,HnSearchResultRoomModel.DBean.ListBean item) {
        HnHashMap map = new HnHashMap();
        map.put("room_id", roomId);
        map.put("remove_flg", state);//是否是删除 Y 删除 N 添加   允许值: 'Y', 'N'
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.LIVE_ROOM_SETCOLLECT))
                .params(map)
                .isMultipart(true)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if("Y".equals(state)){
                            item.setCollectFlg("N");
                            view.setText( " 收藏 ");
                            view.setBackgroundResource(R.drawable.shape_search_attion);
                        }else {
                            item.setCollectFlg("Y");
                            view.setText( "已收藏");
                            view.setBackgroundResource(R.drawable.shape_search_unattion);
                            HnToastUtils.showBottomToast("收藏成功！");
                        }
                    }
                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        HnToastUtils.showCenterToast(msg);
                    }
                });


    }
}
