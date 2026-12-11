package com.yuyin.live.room.adapter;

import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.LinearInterpolator;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hn.library.fresco.FrescoConfig;
import com.hn.library.fresco.FrescoExtKt;
import com.yuyin.live.R;
import com.yuyin.live.room.model.TtEnterRoomMessageModel;

import java.util.ArrayList;
import java.util.List;

/**
 * 礼物面板所有麦上的用户
 */

public class HnRoomMicGiftAdapter extends BaseQuickAdapter<TtEnterRoomMessageModel.DBean.RoomSeatBean, BaseViewHolder> {
    private boolean mSelectAllMic = false;

    public HnRoomMicGiftAdapter(@Nullable List<TtEnterRoomMessageModel.DBean.RoomSeatBean> data) {
        super(R.layout.adapter_room_mic_gift, data);
    }

    @Override
    protected void convert(BaseViewHolder helper, TtEnterRoomMessageModel.DBean.RoomSeatBean item) {
        helper.setText(R.id.mTvMicNum, getData().indexOf(item) + 1 + "");
        if ("0".equals(item.getRoom_seat_number())) {
            helper.setText(R.id.mTvMicNum, "主");
        } else {
            helper.setText(R.id.mTvMicNum, item.getRoom_seat_number() + "");
        }
        FrescoExtKt.setControllerDefUrlNoPlace(helper.getView(R.id.mIvImg),item.getUser_avatar());
//        FrescoExtKt.setControllerDefUrl(helper.getView(R.id.mIvImg),item.getUser_avatar());
        if (mSelectAllMic) {
            helper.setVisible(R.id.mViewSelect, true);
            Animation animation = AnimationUtils.loadAnimation(getContext(), R.anim.anim_rotate_from_self);
            animation.setInterpolator(new LinearInterpolator());
            animation.setDuration(4000);
            animation.setRepeatCount(-1);
            helper.getView(R.id.mViewSelect).startAnimation(animation);
            helper.getView(R.id.mTvMicNum).setSelected(true);
        } else if (item.isCheck()) {
            helper.setVisible(R.id.mViewSelect, true);
            Animation animation = AnimationUtils.loadAnimation(getContext(), R.anim.anim_rotate_from_self);
            animation.setInterpolator(new LinearInterpolator());
            animation.setDuration(4000);
            animation.setRepeatCount(-1);
            helper.getView(R.id.mViewSelect).startAnimation(animation);
            helper.getView(R.id.mTvMicNum).setSelected(true);
        } else {
            helper.setVisible(R.id.mViewSelect, false);
            helper.getView(R.id.mTvMicNum).setSelected(false);
            helper.getView(R.id.mViewSelect).clearAnimation();
        }
    }

    public void updateDate(List<TtEnterRoomMessageModel.DBean.RoomSeatBean> dataSeats, boolean isAll){
        mSelectAllMic = isAll;
        setList(dataSeats);
    }

    public void selectAllMic(boolean isAll) {
        mSelectAllMic = isAll;
        notifyDataSetChanged();
    }

    public int getChoseMicNum() {
        int mChoseMicNum = 0;
        for (TtEnterRoomMessageModel.DBean.RoomSeatBean bean : getData()) {
            if (bean.isCheck()) {
                mChoseMicNum++;
            }
        }
        return mChoseMicNum;
    }

//    public void reset() {
//
//        for (int o = 0; o < getData().size(); o++) {
//            getData().get(o).setCheck(false);
//            notifyItemChanged(o);
//        }
//
//    }

    public void reset() {
        List<TtEnterRoomMessageModel.DBean.RoomSeatBean> datas = new ArrayList<>();
        List<TtEnterRoomMessageModel.DBean.RoomSeatBean> data = getData();
        for (TtEnterRoomMessageModel.DBean.RoomSeatBean bean : data) {
            bean.setCheck(false);
        }
        datas.addAll(data);
        updateDate(datas,false); // 重新加载数据
    }


}
