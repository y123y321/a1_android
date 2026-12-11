package com.yuyin.live.room.entity;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;

import com.hn.library.view.PortraitAnimator;
import com.hn.library.control.HnUserControl;
import com.reslibrarytwo.bean.HnColorfulNicknameBean;
import com.opensource.svgaplayer.SVGAImageView;
import com.yuyin.live.room.model.TtEnterRoomMessageModel;
import com.yuyin.live.room.view.HnSpeakHaloAnimator;

import java.util.ArrayList;
import java.util.List;

/**
 */

public class HnMicSeatVacancy {
    private HnSpeakHaloAnimator mAnimator;
    private TtEnterRoomMessageModel.DBean.RoomSeatBean mUser;

    private boolean isShow = false;//是否显示当前麦位

    public boolean isShow() {
        return isShow;
    }

    public void setShow(boolean show) {
        isShow = show;
    }

    private List<String> emojiEmojiIds = new ArrayList<>();

    public List<String> getEmojiEmojiIds() {
        return emojiEmojiIds;
    }

    public HnMicSeatVacancy() {
        this.mUser = new TtEnterRoomMessageModel.DBean.RoomSeatBean();
    }


    public HnMicSeatVacancy(TtEnterRoomMessageModel.DBean.RoomSeatBean mUser) {
        this.mUser = mUser;
    }

    private void setSeatState(String paramInt) {
        this.mUser.setRoom_seat_voice_flg(paramInt);
    }

    public String getSeatState() {
        return this.mUser.getRoom_seat_voice_flg();
    }


    public String getSeatIndex() {
        return this.mUser.getRoom_seat_number();
    }
    public long getSeatHeartValue() {
        try{
            return Long.parseLong(this.mUser.getRoom_seat_heart_value());
        }catch (Exception e){
            return 0;
        }

    }

    public String getUserId(){
        return this.mUser.getUser_id();
    }

    public void setSeatIndex(String number) {
        this.mUser.setRoom_seat_number(number);
    }

    public TtEnterRoomMessageModel.DBean.RoomSeatBean getSeat() {
        return this.mUser;
    }

    /** 麦位接口偶尔不会重复下发本人彩色昵称，使用用户缓存补齐展示配置。 */
    public HnColorfulNicknameBean getUserColorfulNickname() {
        HnColorfulNicknameBean colorfulNickname = mUser.getUser_colorful_nickname();
        if (colorfulNickname != null) {
            return colorfulNickname;
        }
        if (HnUserControl.getInstance().isMe(mUser.getUser_id())
                && HnUserControl.getInstance().getUserInfo() != null) {
            return HnUserControl.getInstance().getUserInfo().getUser_colorful_nickname();
        }
        return null;
    }

    public void setSeat(TtEnterRoomMessageModel.DBean.RoomSeatBean mUser) {
        this.mUser = mUser;
    }

    public HnSpeakHaloAnimator getAnimator() {
        return this.mAnimator;
    }

    public void initAnimator(Context paramContext, SVGAImageView view) {
        this.mAnimator = new HnSpeakHaloAnimator(paramContext, view);
    }


    public void startAnimation() {
        if (this.mAnimator != null)
            this.mAnimator.startAnimation();
    }

}
