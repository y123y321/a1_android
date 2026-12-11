package com.yuyin.live.room.adapter;

import android.text.TextUtils;
import android.widget.RelativeLayout;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hn.library.fresco.FrescoExtKt;
import com.reslibrarytwo.model.HnRoomSetMessageModel;
import com.yuyin.live.R;

import java.util.List;

public class HnRoomBackgroundAdapter extends BaseQuickAdapter<HnRoomSetMessageModel.DBean.RoomBackgroundListBean, BaseViewHolder> {
    private int mSelectPos = -1;

    public HnRoomBackgroundAdapter(@Nullable List<HnRoomSetMessageModel.DBean.RoomBackgroundListBean> data) {
        super(R.layout.adapter_set_room_message_bg, data);
    }

    @Override
    protected void convert(@NonNull BaseViewHolder holder, HnRoomSetMessageModel.DBean.RoomBackgroundListBean item) {
        if ("-1".equals(item.getRoom_background_id())) {
            holder.setVisible(R.id.mTvName, false);
            if (TextUtils.isEmpty(item.getRoom_background_url())||!item.getRoom_background_url().startsWith("http")) {
                FrescoExtKt.setControllerDefRes(holder.getView(R.id.mIvImg), R.drawable.icon_room_upload_bg);
                holder.setBackgroundResource(R.id.mRlClick, R.drawable.shape_white_6);

            } else {
                FrescoExtKt.setControllerDefUrl(holder.getView(R.id.mIvImg), item.getRoom_background_url());
                if (mSelectPos == holder.getLayoutPosition()) {
                    holder.setBackgroundResource(R.id.mRlClick, R.drawable.shape_green_6);
                } else {
                    holder.setBackgroundResource(R.id.mRlClick, R.drawable.shape_white_6);
                }
            }

        } else {
            FrescoExtKt.setControllerDefUrl(holder.getView(R.id.mIvImg), item.getRoom_background_url());
            holder.setText(R.id.mTvName, item.getRoom_background_name());
            holder.setVisible(R.id.mTvName, true);
            if (mSelectPos == holder.getLayoutPosition()) {
                holder.setBackgroundResource(R.id.mRlClick, R.drawable.shape_green_6);
            } else {
                holder.setBackgroundResource(R.id.mRlClick, R.drawable.shape_white_6);
            }
        }


    }

    public void setSelectPos(int pos) {
        mSelectPos = pos;
        notifyDataSetChanged();
    }

    public int getSelectPos() {
        return mSelectPos;
    }

    public boolean haveSelect() {

        return mSelectPos >= 0&&!TextUtils.isEmpty(getData().get(mSelectPos).getRoom_background_url());
    }
}
