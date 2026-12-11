package com.reslibrarytwo.model;

import com.reslibrarytwo.bean.HnColorfulNicknameBean;

import android.os.Parcel;
import android.os.Parcelable;

public class HnOrderDetailModel extends BaseResponseModel {


    /**
     * d : {"order_id":"1","order_number":"15855627397237","order_status":"1","user_id":"14","user_nickname":"啦啦啦啦啊啊啊阿里啦","skill_name":"唱歌","skill_single_unit":"半小时","order_single_coin":"40","order_count":"3","order_appointment_time":"1585566300","order_create_time":"1585562739","order_coin":"120","order_dot":"0.6000","order_finish_coin":"0","order_get_dot":"0.0000","finish_count":"0","refund_category":"","refund_coin":"","refund_reason":"","refund_remark":""}
     * r : 48.888921737671ms
     */

    private DBean d;

    public DBean getD() {
        return d;
    }

    public void setD(DBean d) {
        this.d = d;
    }


    public static class DBean  implements Parcelable {
        /**
         * order_id : 1
         * order_number : 15855627397237
         * order_status : 1
         * user_id : 14
         * user_nickname : 啦啦啦啦啊啊啊阿里啦
         * skill_name : 唱歌
         * skill_single_unit : 半小时
         * order_single_coin : 40
         * order_count : 3
         * order_appointment_time : 1585566300
         * order_create_time : 1585562739
         * order_coin : 120
         * order_dot : 0.6000
         * order_finish_coin : 0
         * order_get_dot : 0.0000
         * finish_count : 0
         * refund_category :
         * refund_coin :
         * refund_reason :
         * refund_remark :
         */

        private String order_id;
        private String order_number;
        private String order_status;
        private String user_id;
        private String user_number;
        private String technician_id;
        private String user_nickname;
        private HnColorfulNicknameBean user_colorful_nickname;
        private String user_avatar;
        private String user_gender;
        private String skill_name;
        private String skill_icon;
        private String skill_single_unit;
        private String order_single_coin;
        private String order_count;
        private String order_appointment_time;
        private String order_create_time;
        private String order_coin;
        private String order_dot;
        private String order_finish_coin;
        private String order_get_dot;
        private String finish_count;
        private String refund_category;
        private String refund_coin;
        private String refund_reason;
        private String refund_remark;
        private String refund_status;//'pass(通过)', 'deny(拒绝)', 'wait(等待处理)', 'appeal(申诉中)', 'admin(管理员已操作)'
        private String refund_refuse_reason;
        private String refund_refuse_remark;
        private String refund_update_time;
        private String order_count_down_flg ;//是否有倒计时;
        private int order_count_down_duration;// 倒计时秒;
        private String skill_id;
        private String order_phone;
        private String order_remark;

        private String order_accompany_type ;
        private String order_skill_unit  ;
        private String order_start_time  ;
        private String order_finish_time  ;
        private String order_cancel_desc   ;

        public String getOrder_cancel_desc() {
            return order_cancel_desc;
        }

        public void setOrder_cancel_desc(String order_cancel_desc) {
            this.order_cancel_desc = order_cancel_desc;
        }

        public String getOrder_start_time() {
            return order_start_time;
        }

        public void setOrder_start_time(String order_start_time) {
            this.order_start_time = order_start_time;
        }

        public String getOrder_finish_time() {
            return order_finish_time;
        }

        public void setOrder_finish_time(String order_finish_time) {
            this.order_finish_time = order_finish_time;
        }

        public String getOrder_accompany_type() {
            return order_accompany_type;
        }

        public void setOrder_accompany_type(String order_accompany_type) {
            this.order_accompany_type = order_accompany_type;
        }

        public String getOrder_skill_unit() {
            return order_skill_unit;
        }

        public void setOrder_skill_unit(String order_skill_unit) {
            this.order_skill_unit = order_skill_unit;
        }

        public String getOrder_remark() {
            return order_remark;
        }

        public void setOrder_remark(String order_remark) {
            this.order_remark = order_remark;
        }

        public String getOrder_phone() {
            return order_phone;
        }

        public void setOrder_phone(String order_phone) {
            this.order_phone = order_phone;
        }

        public String getSkill_id() {
            return skill_id;
        }

        public void setSkill_id(String skill_id) {
            this.skill_id = skill_id;
        }

        public String getOrder_count_down_flg() {
            return order_count_down_flg;
        }

        public void setOrder_count_down_flg(String order_count_down_flg) {
            this.order_count_down_flg = order_count_down_flg;
        }

        public int getOrder_count_down_duration() {
            return order_count_down_duration;
        }

        public void setOrder_count_down_duration(int order_count_down_duration) {
            this.order_count_down_duration = order_count_down_duration;
        }

        public String getRefund_update_time() {
            return refund_update_time;
        }

        public void setRefund_update_time(String refund_update_time) {
            this.refund_update_time = refund_update_time;
        }

        public String getRefund_refuse_reason() {
            return refund_refuse_reason;
        }

        public void setRefund_refuse_reason(String refund_refuse_reason) {
            this.refund_refuse_reason = refund_refuse_reason;
        }

        public String getRefund_refuse_remark() {
            return refund_refuse_remark;
        }

        public void setRefund_refuse_remark(String refund_refuse_remark) {
            this.refund_refuse_remark = refund_refuse_remark;
        }

        public String getRefund_status() {
            return refund_status;
        }

        public void setRefund_status(String refund_status) {
            this.refund_status = refund_status;
        }

        public String getUser_number() {
            return user_number;
        }

        public void setUser_number(String user_number) {
            this.user_number = user_number;
        }

        public String getUser_gender() {
            return user_gender;
        }

        public void setUser_gender(String user_gender) {
            this.user_gender = user_gender;
        }

        public String getTechnician_id() {
            return technician_id;
        }

        public void setTechnician_id(String technician_id) {
            this.technician_id = technician_id;
        }

        public String getUser_avatar() {
            return user_avatar;
        }

        public void setUser_avatar(String user_avatar) {
            this.user_avatar = user_avatar;
        }

        public String getSkill_icon() {
            return skill_icon;
        }

        public void setSkill_icon(String skill_icon) {
            this.skill_icon = skill_icon;
        }

        public String getOrder_id() {
            return order_id;
        }

        public void setOrder_id(String order_id) {
            this.order_id = order_id;
        }

        public String getOrder_number() {
            return order_number;
        }

        public void setOrder_number(String order_number) {
            this.order_number = order_number;
        }

        public String getOrder_status() {
            return order_status;
        }

        public void setOrder_status(String order_status) {
            this.order_status = order_status;
        }

        public String getUser_id() {
            return user_id;
        }

        public void setUser_id(String user_id) {
            this.user_id = user_id;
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

        public String getSkill_name() {
            return skill_name;
        }

        public void setSkill_name(String skill_name) {
            this.skill_name = skill_name;
        }

        public String getSkill_single_unit() {
            return skill_single_unit;
        }

        public void setSkill_single_unit(String skill_single_unit) {
            this.skill_single_unit = skill_single_unit;
        }

        public String getOrder_single_coin() {
            return order_single_coin;
        }

        public void setOrder_single_coin(String order_single_coin) {
            this.order_single_coin = order_single_coin;
        }

        public String getOrder_count() {
            return order_count;
        }

        public void setOrder_count(String order_count) {
            this.order_count = order_count;
        }

        public String getOrder_appointment_time() {
            return order_appointment_time;
        }

        public void setOrder_appointment_time(String order_appointment_time) {
            this.order_appointment_time = order_appointment_time;
        }

        public String getOrder_create_time() {
            return order_create_time;
        }

        public void setOrder_create_time(String order_create_time) {
            this.order_create_time = order_create_time;
        }

        public String getOrder_coin() {
            return order_coin;
        }

        public void setOrder_coin(String order_coin) {
            this.order_coin = order_coin;
        }

        public String getOrder_dot() {
            return order_dot;
        }

        public void setOrder_dot(String order_dot) {
            this.order_dot = order_dot;
        }

        public String getOrder_finish_coin() {
            return order_finish_coin;
        }

        public void setOrder_finish_coin(String order_finish_coin) {
            this.order_finish_coin = order_finish_coin;
        }

        public String getOrder_get_dot() {
            return order_get_dot;
        }

        public void setOrder_get_dot(String order_get_dot) {
            this.order_get_dot = order_get_dot;
        }

        public String getFinish_count() {
            return finish_count;
        }

        public void setFinish_count(String finish_count) {
            this.finish_count = finish_count;
        }

        public String getRefund_category() {
            return refund_category;
        }

        public void setRefund_category(String refund_category) {
            this.refund_category = refund_category;
        }

        public String getRefund_coin() {
            return refund_coin;
        }

        public void setRefund_coin(String refund_coin) {
            this.refund_coin = refund_coin;
        }

        public String getRefund_reason() {
            return refund_reason;
        }

        public void setRefund_reason(String refund_reason) {
            this.refund_reason = refund_reason;
        }

        public String getRefund_remark() {
            return refund_remark;
        }

        public void setRefund_remark(String refund_remark) {
            this.refund_remark = refund_remark;
        }

        @Override
        public int describeContents() {
            return 0;
        }

        @Override
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeString(this.order_id);
            dest.writeString(this.order_number);
            dest.writeString(this.order_status);
            dest.writeString(this.user_id);
            dest.writeString(this.user_number);
            dest.writeString(this.technician_id);
            dest.writeString(this.user_nickname);
            dest.writeSerializable(user_colorful_nickname);
            dest.writeString(this.user_avatar);
            dest.writeString(this.user_gender);
            dest.writeString(this.skill_name);
            dest.writeString(this.skill_icon);
            dest.writeString(this.skill_single_unit);
            dest.writeString(this.order_single_coin);
            dest.writeString(this.order_count);
            dest.writeString(this.order_appointment_time);
            dest.writeString(this.order_create_time);
            dest.writeString(this.order_coin);
            dest.writeString(this.order_dot);
            dest.writeString(this.order_finish_coin);
            dest.writeString(this.order_get_dot);
            dest.writeString(this.finish_count);
            dest.writeString(this.refund_category);
            dest.writeString(this.refund_coin);
            dest.writeString(this.refund_reason);
            dest.writeString(this.refund_remark);
            dest.writeString(this.refund_status);
            dest.writeString(this.refund_refuse_reason);
            dest.writeString(this.refund_refuse_remark);
            dest.writeString(this.refund_update_time);
            dest.writeString(this.order_count_down_flg);
            dest.writeInt(this.order_count_down_duration);
            dest.writeString(this.skill_id);
            dest.writeString(this.order_phone);
            dest.writeString(this.order_remark);
            dest.writeString(this.order_accompany_type);
            dest.writeString(this.order_skill_unit);
            dest.writeString(this.order_start_time);
            dest.writeString(this.order_finish_time);
            dest.writeString(this.order_cancel_desc);
        }

        public DBean() {
        }

        protected DBean(Parcel in) {
            this.order_id = in.readString();
            this.order_number = in.readString();
            this.order_status = in.readString();
            this.user_id = in.readString();
            this.user_number = in.readString();
            this.technician_id = in.readString();
            this.user_nickname = in.readString();
            user_colorful_nickname = (HnColorfulNicknameBean) in.readSerializable();
            this.user_avatar = in.readString();
            this.user_gender = in.readString();
            this.skill_name = in.readString();
            this.skill_icon = in.readString();
            this.skill_single_unit = in.readString();
            this.order_single_coin = in.readString();
            this.order_count = in.readString();
            this.order_appointment_time = in.readString();
            this.order_create_time = in.readString();
            this.order_coin = in.readString();
            this.order_dot = in.readString();
            this.order_finish_coin = in.readString();
            this.order_get_dot = in.readString();
            this.finish_count = in.readString();
            this.refund_category = in.readString();
            this.refund_coin = in.readString();
            this.refund_reason = in.readString();
            this.refund_remark = in.readString();
            this.refund_status = in.readString();
            this.refund_refuse_reason = in.readString();
            this.refund_refuse_remark = in.readString();
            this.refund_update_time = in.readString();
            this.order_count_down_flg = in.readString();
            this.order_count_down_duration = in.readInt();
            this.skill_id = in.readString();
            this.order_phone = in.readString();
            this.order_remark = in.readString();
            this.order_accompany_type = in.readString();
            this.order_skill_unit = in.readString();
            this.order_start_time = in.readString();
            this.order_finish_time = in.readString();
            this.order_cancel_desc = in.readString();

        }

        public static final Creator<DBean> CREATOR = new Creator<DBean>() {
            @Override
            public DBean createFromParcel(Parcel source) {
                return new DBean(source);
            }

            @Override
            public DBean[] newArray(int size) {
                return new DBean[size];
            }
        };
    }
}
