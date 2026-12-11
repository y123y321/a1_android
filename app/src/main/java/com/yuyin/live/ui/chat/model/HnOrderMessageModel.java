package com.yuyin.live.ui.chat.model;

import android.text.TextUtils;

import com.reslibrarytwo.model.BaseResponseModel;

import java.util.List;

import io.reactivex.disposables.Disposable;

public class HnOrderMessageModel extends BaseResponseModel {

    /**
     * d : {"list":[{"id":"2","user_id":"0","skill_id":"12","skill_name":"1","gender":"male","min_price":"1","max_price":"1","remark":"1","state":"underway","create_time":"1591344830","room_id":"33","qualified_user":",306,00307,307,"}]}
     * r : 801.38611793518ms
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
            return list;
        }

        public void setList(List<ListBean> list) {
            this.list = list;
        }

        public static class ListBean {
            /**
             * id : 2
             * user_id : 0
             * skill_id : 12
             * skill_name : 1
             * gender : male
             * min_price : 1
             * max_price : 1
             * remark : 1
             * state : underway
             * create_time : 1591344830
             * room_id : 33
             * qualified_user : ,306,00307,307,
             */

            private String id;
            private String user_id;
            private String skill_id;
            private String skill_name;
            private String skill_icon;
            private String gender;
            private String min_price;
            private String max_price;
            private String remark;
            private String state;
            private String create_time;
            private String room_id;
            private String room_name;
            private Disposable mDisposable;

            public Disposable getmDisposable() {
                return mDisposable;
            }

            public void setmDisposable(Disposable mDisposable) {
                this.mDisposable = mDisposable;
            }

            public String getRoom_name() {
                return room_name;
            }
            public  String getRoomNameMaxLength() {
                if ( !TextUtils.isEmpty(room_name)) {
                    if (room_name.length() > 11) {
                        return room_name.substring(0, 10) + "...";
                    }
                    return room_name;
                } else {
                    return "";
                }
            }

            public void setRoom_name(String room_name) {
                this.room_name = room_name;
            }

            public String getSkill_icon() {
                return skill_icon;
            }


            public void setSkill_icon(String skill_icon) {
                this.skill_icon = skill_icon;
            }

            public String getId() {
                return id;
            }

            public void setId(String id) {
                this.id = id;
            }

            public String getUser_id() {
                return user_id;
            }

            public void setUser_id(String user_id) {
                this.user_id = user_id;
            }

            public String getSkill_id() {
                return skill_id;
            }

            public void setSkill_id(String skill_id) {
                this.skill_id = skill_id;
            }

            public String getSkill_name() {
                return skill_name;
            }

            public void setSkill_name(String skill_name) {
                this.skill_name = skill_name;
            }

            public String getGender() {
                return gender;
            }

            public void setGender(String gender) {
                this.gender = gender;
            }

            public String getMin_price() {
                return min_price;
            }

            public void setMin_price(String min_price) {
                this.min_price = min_price;
            }

            public String getMax_price() {
                return max_price;
            }

            public void setMax_price(String max_price) {
                this.max_price = max_price;
            }

            public String getRemark() {
                return remark;
            }

            public void setRemark(String remark) {
                this.remark = remark;
            }

            public String getState() {
                return state;
            }

            public void setState(String state) {
                this.state = state;
            }

            public String getCreate_time() {
                return create_time;
            }

            public void setCreate_time(String create_time) {
                this.create_time = create_time;
            }

            public String getRoom_id() {
                return room_id;
            }

            public void setRoom_id(String room_id) {
                this.room_id = room_id;
            }

        }
    }
}
