package com.yuyin.live.room.adapter;

import android.graphics.Rect;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.module.LoadMoreModule;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hn.library.base.adapter.OnItemClickListener;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.fresco.FrescoImageView;
import com.hn.library.recycler.HnLinearLayoutManager;
import com.hn.library.utils.HnUtils;
import com.reslibrarytwo.model.HnRoomPartyRandomModel;
import com.yuyin.live.R;
import com.yuyin.live.ui.home.adapter.HnHomeLiveRoomHeadAdapter;

import java.util.List;

/**
 * 首页房间适配器
 */

public class HnRoomDrawerRoomAdapter extends BaseQuickAdapter<HnRoomPartyRandomModel.DBean.ListBean, BaseViewHolder> implements LoadMoreModule {

    public HnRoomDrawerRoomAdapter(@Nullable List<HnRoomPartyRandomModel.DBean.ListBean> data) {
        super(R.layout.adapter_room_drawer, data);
    }

    @Override
    protected void convert(BaseViewHolder helper, HnRoomPartyRandomModel.DBean.ListBean item) {
        FrescoImageView mIvImg = helper.getView(R.id.mIvImg);
        FrescoExtKt.setControllerDefStatic(mIvImg, item.getRoom_cover(), FrescoExtKt.Width_Size_Max);

        helper.setGone(R.id.mRlSuo, !"Y".equals(item.getRoom_auth_flg()));


        TextView mTvName = helper.getView(R.id.mTvName);
        mTvName.setText(item.getRoom_name());
//        helper.setText(R.id.mTvType,TtRoomConstans.getRoomTipName(item.getRoom_category()));
        try {
            helper.setGone(R.id.ivTagType, false);
            if (!TextUtils.isEmpty(item.getParty_tag_bg())) {
                FrescoExtKt.setControllerDefUrl(helper.getView(R.id.ivTagType), item.getParty_tag_bg(), FrescoExtKt.Width_Size_Min);
            } else {
                FrescoExtKt.setControllerDefRes(helper.getView(R.id.ivTagType), R.drawable.icon_home_room_type_def, FrescoExtKt.Width_Size_Min);
            }
        } catch (Exception e) {
            helper.setGone(R.id.ivTagType, true);
        }


        RecyclerView rvHead = helper.getView(R.id.rvRoomHead);//头像
        if (item.getRoom_seat_list().size() <= 0) {
            rvHead.setVisibility(View.GONE);
        } else {
            rvHead.setVisibility(View.VISIBLE);
            HnHomeLiveRoomHeadAdapter adapter = new HnHomeLiveRoomHeadAdapter(item.getRoom_seat_list());
            rvHead.setLayoutManager(new HnLinearLayoutManager(getContext(), LinearLayoutManager.HORIZONTAL, false));
            if (rvHead.getItemDecorationCount() == 0) {
                rvHead.addItemDecoration(new RecyclerView.ItemDecoration() {
                    @Override
                    public void getItemOffsets(@NonNull Rect outRect, @NonNull View view, @NonNull RecyclerView parent, @NonNull RecyclerView.State state) {
                        int currentPosition = parent.getChildAdapterPosition(view);
                        if (currentPosition > 0) {
                            outRect.left = HnUtils.dip2px(getContext(), -4);
                        } else {
                            outRect.left = 0;
                        }
                    }
                });
            }

            adapter.setOnItemClickListener(new OnItemClickListener() {
                @Override
                public void onItemClick(int position) {
                    if (onRvClickListener != null) {
                        onRvClickListener.onClick(helper.getAdapterPosition());
                    }
                }
            });
            rvHead.setAdapter(adapter);
        }


        if (!TextUtils.isEmpty(item.getRoom_cover_gif()) && item.getRoom_cover_gif().toLowerCase().startsWith("http")) {
            FrescoExtKt.setControllerDefUrl(helper.getView(R.id.mIvImageGif), item.getRoom_cover_gif(), FrescoExtKt.Width_Size_Min);
            helper.setGone(R.id.mIvImageGif, false);
        } else {
            helper.setGone(R.id.mIvImageGif, true);
        }
    }

    private OnRvClickListener onRvClickListener;

    public void setOnRvClickListener(OnRvClickListener onRvClickListener) {
        this.onRvClickListener = onRvClickListener;
    }

    public interface OnRvClickListener {
        void onClick(int position);
    }

    private int getRandomInt() {
        return (int) (Math.random() * 3);
    }
}
