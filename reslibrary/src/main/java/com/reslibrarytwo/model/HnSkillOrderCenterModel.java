package com.reslibrarytwo.model;

import com.reslibrarytwo.bean.HnColorfulNicknameBean;

import android.os.Parcel;
import android.os.Parcelable;
import android.widget.TextView;

import com.reslibrarytwo.model.BaseResponseModel;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;


/**
 * 新版派单中心
 */
public class HnSkillOrderCenterModel extends BaseResponseModel {


    /**
     * d : {"list":[{"id":"43","release_order_id":"43","user_id":"432","user_number":"66766971","user_nickname":"432","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/23/1619149741205.png","user_gender":"female","skill_name":"虚拟恋人","accompany_type":"文字+语音条","skill_unit":"1小时","order_coin":"6银石","wish_desc":"唱歌好听","status":"已过期","accept_status":"unacceptable","room_id":"","countdown":0},{"id":"42","release_order_id":"42","user_id":"432","user_number":"66766971","user_nickname":"432","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/23/1619149741205.png","user_gender":"female","skill_name":"虚拟恋人","accompany_type":"文字+语音条","skill_unit":"1小时","order_coin":"6银石","wish_desc":"唱歌好听","status":"已过期","accept_status":"unacceptable","room_id":"","countdown":1},{"id":"41","release_order_id":"41","user_id":"432","user_number":"66766971","user_nickname":"432","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/23/1619149741205.png","user_gender":"female","skill_name":"虚拟恋人","accompany_type":"文字+语音条","skill_unit":"1小时","order_coin":"6银石","wish_desc":"唱歌好听","status":"已过期","accept_status":"unacceptable","room_id":"","countdown":2},{"id":"40","release_order_id":"40","user_id":"432","user_number":"66766971","user_nickname":"432","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/23/1619149741205.png","user_gender":"female","skill_name":"虚拟恋人","accompany_type":"文字+语音条","skill_unit":"1小时","order_coin":"6银石","wish_desc":"唱歌好听","status":"用户确认中","accept_status":"accepted","room_id":"","countdown":3},{"id":"39","release_order_id":"39","user_id":"432","user_number":"66766971","user_nickname":"432","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/23/1619149741205.png","user_gender":"female","skill_name":"虚拟恋人","accompany_type":"文字+语音条","skill_unit":"1小时","order_coin":"6银石","wish_desc":"唱歌好听","status":"已过期","accept_status":"unacceptable","room_id":"","countdown":4},{"id":"37","release_order_id":"37","user_id":"432","user_number":"66766971","user_nickname":"432","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/23/1619149741205.png","user_gender":"female","skill_name":"虚拟恋人","accompany_type":"文字+语音条","skill_unit":"1小时","order_coin":"6银石","wish_desc":"唱歌好听","status":"已过期","accept_status":"unacceptable","room_id":"","countdown":5},{"id":"36","release_order_id":"36","user_id":"432","user_number":"66766971","user_nickname":"432","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/23/1619149741205.png","user_gender":"female","skill_name":"虚拟恋人","accompany_type":"文字+语音条","skill_unit":"1小时","order_coin":"6银石","wish_desc":"唱歌好听","status":"已过期","accept_status":"unacceptable","room_id":"","countdown":6},{"id":"35","release_order_id":"35","user_id":"432","user_number":"66766971","user_nickname":"432","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/23/1619149741205.png","user_gender":"female","skill_name":"虚拟恋人","accompany_type":"文字+语音条","skill_unit":"1小时","order_coin":"6银石","wish_desc":"唱歌好听","status":"已过期","accept_status":"unacceptable","room_id":"","countdown":7},{"id":"34","release_order_id":"34","user_id":"432","user_number":"66766971","user_nickname":"432","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/23/1619149741205.png","user_gender":"female","skill_name":"虚拟恋人","accompany_type":"文字+语音条","skill_unit":"1小时","order_coin":"6银石","wish_desc":"唱歌好听","status":"已过期","accept_status":"unacceptable","room_id":"","countdown":8},{"id":"33","release_order_id":"33","user_id":"432","user_number":"66766971","user_nickname":"432","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/23/1619149741205.png","user_gender":"female","skill_name":"虚拟恋人","accompany_type":"文字+语音条","skill_unit":"1小时","order_coin":"6银石","wish_desc":"唱歌好听","status":"已过期","accept_status":"unacceptable","room_id":"","countdown":9},{"id":"32","release_order_id":"32","user_id":"432","user_number":"66766971","user_nickname":"432","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/23/1619149741205.png","user_gender":"female","skill_name":"虚拟恋人","accompany_type":"文字+语音条","skill_unit":"1小时","order_coin":"6银石","wish_desc":"唱歌好听","status":"已过期","accept_status":"unacceptable","room_id":"","countdown":10},{"id":"31","release_order_id":"31","user_id":"432","user_number":"66766971","user_nickname":"432","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/23/1619149741205.png","user_gender":"female","skill_name":"虚拟恋人","accompany_type":"文字+语音条","skill_unit":"1小时","order_coin":"6银石","wish_desc":"唱歌好听","status":"已过期","accept_status":"unacceptable","room_id":"","countdown":11},{"id":"30","release_order_id":"30","user_id":"432","user_number":"66766971","user_nickname":"432","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/23/1619149741205.png","user_gender":"female","skill_name":"虚拟恋人","accompany_type":"文字+语音条","skill_unit":"1小时","order_coin":"6银石","wish_desc":"唱歌好听","status":"已过期","accept_status":"unacceptable","room_id":"","countdown":12},{"id":"29","release_order_id":"29","user_id":"432","user_number":"66766971","user_nickname":"432","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/23/1619149741205.png","user_gender":"female","skill_name":"虚拟恋人","accompany_type":"文字+语音条","skill_unit":"1小时","order_coin":"6银石","wish_desc":"唱歌好听","status":"已过期","accept_status":"unacceptable","room_id":"","countdown":13},{"id":"28","release_order_id":"28","user_id":"432","user_number":"66766971","user_nickname":"432","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/23/1619149741205.png","user_gender":"female","skill_name":"虚拟恋人","accompany_type":"文字+语音条","skill_unit":"1小时","order_coin":"6银石","wish_desc":"唱歌好听","status":"已过期","accept_status":"unacceptable","room_id":"","countdown":14},{"id":"22","release_order_id":"22","user_id":"432","user_number":"66766971","user_nickname":"432","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/23/1619149741205.png","user_gender":"female","skill_name":"虚拟恋人","accompany_type":"-","skill_unit":"86","order_coin":"6银石","wish_desc":"唱歌好听","status":"已过期","accept_status":"unacceptable","room_id":"","countdown":15},{"id":"21","release_order_id":"21","user_id":"432","user_number":"66766971","user_nickname":"432","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/23/1619149741205.png","user_gender":"female","skill_name":"虚拟恋人","accompany_type":"-","skill_unit":"86","order_coin":"6银石","wish_desc":"唱歌好听","status":"已过期","accept_status":"unacceptable","room_id":"","countdown":16},{"id":"20","release_order_id":"158","user_id":"","user_number":"","user_nickname":"","user_avatar":"","user_gender":"","skill_name":"虚拟恋人","accompany_type":"-","skill_unit":"-","order_coin":"10-50银石","wish_desc":"","status":"已结束","accept_status":"","room_id":"284","countdown":17},{"id":"19","release_order_id":"19","user_id":"432","user_number":"66766971","user_nickname":"432","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/23/1619149741205.png","user_gender":"female","skill_name":"虚拟恋人","accompany_type":"-","skill_unit":"86","order_coin":"6银石","wish_desc":"唱歌好听","status":"已过期","accept_status":"unacceptable","room_id":"","countdown":18},{"id":"18","release_order_id":"18","user_id":"432","user_number":"66766971","user_nickname":"432","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/23/1619149741205.png","user_gender":"female","skill_name":"虚拟恋人","accompany_type":"-","skill_unit":"86","order_coin":"6银石","wish_desc":"唱歌好听","status":"已过期","accept_status":"unacceptable","room_id":"","countdown":19}]}
     */

    private DBean d;

    public DBean getD() {
        return d;
    }

    public void setD(DBean d) {
        this.d = d;
    }

    public static class DBean {
        private List<ListBean> list;

        public List<ListBean> getList() {
            if (list == null) {
                list = new ArrayList<>();
            }
            return list;
        }

        public void setList(List<ListBean> list) {
            this.list = list;
        }

        public static class ListBean implements Parcelable {
            /**
             * id : 43
             * release_order_id : 43
             * user_id : 432
             * user_number : 66766971
             * user_nickname : 432
             * user_avatar : https://tiantong-1259630769.image.myqcloud.com/image/2021/04/23/1619149741205.png
             * user_gender : female
             * skill_name : 虚拟恋人
             * accompany_type : 文字+语音条
             * skill_unit : 1小时
             * order_coin : 6银石
             * wish_desc : 唱歌好听
             * status : 已过期
             * accept_status : unacceptable
             * room_id :
             * countdown : 0
             */

            //老版本派单推送特有
            private String id;
            private String wish_desc;
            private String room_id;

            //共有
            private String release_order_id;
            private String user_id;
            private String user_number;
            private String user_nickname;
            private HnColorfulNicknameBean user_colorful_nickname;
            private String user_avatar;
            private String user_gender;
            private String skill_name;
            private String accompany_type;
            private String skill_unit;
            private String order_coin;
            private String status;
            private String accept_status;
            private long countdown;
            private String order_category;//派单中心订单类型（user=用户一键派单、room=房间派单、heartbeat_order=心动信号订单）

            //心动信号派单推送特有
            private String order_center_id;
            private String order_type;//normal=普通连麦，senior=挚爱连麦
            //通话状态
            private int callVoiceStatus;

            public int getCallVoiceStatus() {
                return callVoiceStatus;
            }

            public void setCallVoiceStatus(int callVoiceStatus) {
                this.callVoiceStatus = callVoiceStatus;
            }

            public String getOrder_type() {
                return order_type;
            }

            public void setOrder_type(String order_type) {
                this.order_type = order_type;
            }

            public String getOrder_center_id() {
                return order_center_id;
            }

            public void setOrder_center_id(String order_center_id) {
                this.order_center_id = order_center_id;
            }

            public String getOrder_category() {
                return order_category;
            }

            public void setOrder_category(String order_category) {
                this.order_category = order_category;
            }

            public String getId() {
                return id;
            }

            public void setId(String id) {
                this.id = id;
            }

            public String getRelease_order_id() {
                return release_order_id;
            }

            public void setRelease_order_id(String release_order_id) {
                this.release_order_id = release_order_id;
            }

            public String getUser_id() {
                return user_id;
            }

            public void setUser_id(String user_id) {
                this.user_id = user_id;
            }

            public String getUser_number() {
                return user_number;
            }

            public void setUser_number(String user_number) {
                this.user_number = user_number;
            }

            public String getUser_nickname() {
                return user_nickname;
            }

            public void setUser_nickname(String user_nickname) {
                this.user_nickname = user_nickname;
            }

            public HnColorfulNicknameBean getUser_colorful_nickname() {
                return user_colorful_nickname;
            }

            public void setUser_colorful_nickname(HnColorfulNicknameBean user_colorful_nickname) {
                this.user_colorful_nickname = user_colorful_nickname;
            }

            public String getUser_avatar() {
                return user_avatar;
            }

            public void setUser_avatar(String user_avatar) {
                this.user_avatar = user_avatar;
            }

            public String getUser_gender() {
                return user_gender;
            }

            public void setUser_gender(String user_gender) {
                this.user_gender = user_gender;
            }

            public String getSkill_name() {
                return skill_name;
            }

            public void setSkill_name(String skill_name) {
                this.skill_name = skill_name;
            }

            public String getAccompany_type() {
                return accompany_type;
            }

            public void setAccompany_type(String accompany_type) {
                this.accompany_type = accompany_type;
            }

            public String getSkill_unit() {
                return skill_unit;
            }

            public void setSkill_unit(String skill_unit) {
                this.skill_unit = skill_unit;
            }

            public String getOrder_coin() {
                return order_coin;
            }

            public void setOrder_coin(String order_coin) {
                this.order_coin = order_coin;
            }

            public String getWish_desc() {
                return wish_desc;
            }

            public void setWish_desc(String wish_desc) {
                this.wish_desc = wish_desc;
            }

            public String getStatus() {
                return status;
            }

            public void setStatus(String status) {
                this.status = status;
            }

            public String getAccept_status() {
                return accept_status;
            }

            public void setAccept_status(String accept_status) {
                this.accept_status = accept_status;
            }

            public String getRoom_id() {
                return room_id;
            }

            public void setRoom_id(String room_id) {
                this.room_id = room_id;
            }

            public long getCountdown() {
                return countdown;
            }

            public void setCountdown(long countdown) {
                this.countdown = countdown;
            }

            @Override
            public int describeContents() {
                return 0;
            }

            @Override
            public void writeToParcel(Parcel dest, int flags) {
                dest.writeString(this.id);
                dest.writeString(this.wish_desc);
                dest.writeString(this.room_id);
                dest.writeString(this.release_order_id);
                dest.writeString(this.user_id);
                dest.writeString(this.user_number);
                dest.writeString(this.user_nickname);
                dest.writeSerializable(user_colorful_nickname);
                dest.writeString(this.user_avatar);
                dest.writeString(this.user_gender);
                dest.writeString(this.skill_name);
                dest.writeString(this.accompany_type);
                dest.writeString(this.skill_unit);
                dest.writeString(this.order_coin);
                dest.writeString(this.status);
                dest.writeString(this.accept_status);
                dest.writeLong(this.countdown);
                dest.writeString(this.order_category);
                dest.writeString(this.order_center_id);
                dest.writeString(this.order_type);
                dest.writeInt(this.callVoiceStatus);
            }

            public ListBean() {
            }

            protected ListBean(Parcel in) {
                this.id = in.readString();
                this.wish_desc = in.readString();
                this.room_id = in.readString();
                this.release_order_id = in.readString();
                this.user_id = in.readString();
                this.user_number = in.readString();
                this.user_nickname = in.readString();
                user_colorful_nickname = (HnColorfulNicknameBean) in.readSerializable();
                this.user_avatar = in.readString();
                this.user_gender = in.readString();
                this.skill_name = in.readString();
                this.accompany_type = in.readString();
                this.skill_unit = in.readString();
                this.order_coin = in.readString();
                this.status = in.readString();
                this.accept_status = in.readString();
                this.countdown = in.readLong();
                this.order_category = in.readString();
                this.order_center_id = in.readString();
                this.order_type = in.readString();
                this.callVoiceStatus = in.readInt();
            }

            public static final Parcelable.Creator<ListBean> CREATOR = new Parcelable.Creator<ListBean>() {
                @Override
                public ListBean createFromParcel(Parcel source) {
                    return new ListBean(source);
                }

                @Override
                public ListBean[] newArray(int size) {
                    return new ListBean[size];
                }
            };
        }
    }
}
