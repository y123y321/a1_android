package com.yuyin.live.room.game.turntable.model;

import com.reslibrarytwo.bean.HnColorfulNicknameBean;

import android.os.Parcel;
import android.os.Parcelable;

import com.reslibrarytwo.model.BaseResponseModel;

import java.util.ArrayList;
import java.util.List;

public class HnTurntableIntroModel extends BaseResponseModel {


    /**
     * d : {"list":[{"turntable_start_id":1,"turntable_start_number":"10","turntable_start_time":"08-31 18:13:03","turntable_current_global_times":"215","turntable_global_reward_flg":"N","user_nickname":"啦***"},{"turntable_start_id":2,"turntable_start_number":"10","turntable_start_time":"08-31 16:41:54","turntable_current_global_times":"205","turntable_global_reward_flg":"N","user_nickname":"啦***"},{"turntable_start_id":3,"turntable_start_number":"1","turntable_start_time":"08-31 11:12:12","turntable_current_global_times":"195","turntable_global_reward_flg":"N","user_nickname":"啦***"},{"turntable_start_id":4,"turntable_start_number":"1","turntable_start_time":"08-23 18:22:19","turntable_current_global_times":"194","turntable_global_reward_flg":"N","user_nickname":"测***"},{"turntable_start_id":5,"turntable_start_number":"10","turntable_start_time":"08-23 10:01:15","turntable_current_global_times":"193","turntable_global_reward_flg":"N","user_nickname":"啦***"},{"turntable_start_id":6,"turntable_start_number":"30","turntable_start_time":"08-20 16:51:46","turntable_current_global_times":"183","turntable_global_reward_flg":"N","user_nickname":"我***"},{"turntable_start_id":7,"turntable_start_number":"30","turntable_start_time":"08-20 16:51:33","turntable_current_global_times":"153","turntable_global_reward_flg":"N","user_nickname":"我***"},{"turntable_start_id":8,"turntable_start_number":"30","turntable_start_time":"08-20 16:51:27","turntable_current_global_times":"123","turntable_global_reward_flg":"N","user_nickname":"我***"},{"turntable_start_id":9,"turntable_start_number":"30","turntable_start_time":"08-20 16:29:42","turntable_current_global_times":"93","turntable_global_reward_flg":"N","user_nickname":"空***"},{"turntable_start_id":10,"turntable_start_number":"30","turntable_start_time":"08-20 16:12:50","turntable_current_global_times":"63","turntable_global_reward_flg":"N","user_nickname":"不***"}],"globalRewardGiftCoin":"1888"}
     */

    private DBean d;

    public DBean getD() {
        return d;
    }

    public void setD(DBean d) {
        this.d = d;
    }

    public static class DBean {
        /**
         * list : [{"turntable_start_id":1,"turntable_start_number":"10","turntable_start_time":"08-31 18:13:03","turntable_current_global_times":"215","turntable_global_reward_flg":"N","user_nickname":"啦***"},{"turntable_start_id":2,"turntable_start_number":"10","turntable_start_time":"08-31 16:41:54","turntable_current_global_times":"205","turntable_global_reward_flg":"N","user_nickname":"啦***"},{"turntable_start_id":3,"turntable_start_number":"1","turntable_start_time":"08-31 11:12:12","turntable_current_global_times":"195","turntable_global_reward_flg":"N","user_nickname":"啦***"},{"turntable_start_id":4,"turntable_start_number":"1","turntable_start_time":"08-23 18:22:19","turntable_current_global_times":"194","turntable_global_reward_flg":"N","user_nickname":"测***"},{"turntable_start_id":5,"turntable_start_number":"10","turntable_start_time":"08-23 10:01:15","turntable_current_global_times":"193","turntable_global_reward_flg":"N","user_nickname":"啦***"},{"turntable_start_id":6,"turntable_start_number":"30","turntable_start_time":"08-20 16:51:46","turntable_current_global_times":"183","turntable_global_reward_flg":"N","user_nickname":"我***"},{"turntable_start_id":7,"turntable_start_number":"30","turntable_start_time":"08-20 16:51:33","turntable_current_global_times":"153","turntable_global_reward_flg":"N","user_nickname":"我***"},{"turntable_start_id":8,"turntable_start_number":"30","turntable_start_time":"08-20 16:51:27","turntable_current_global_times":"123","turntable_global_reward_flg":"N","user_nickname":"我***"},{"turntable_start_id":9,"turntable_start_number":"30","turntable_start_time":"08-20 16:29:42","turntable_current_global_times":"93","turntable_global_reward_flg":"N","user_nickname":"空***"},{"turntable_start_id":10,"turntable_start_number":"30","turntable_start_time":"08-20 16:12:50","turntable_current_global_times":"63","turntable_global_reward_flg":"N","user_nickname":"不***"}]
         * globalRewardGiftCoin : 1888
         */

        private String globalRewardGiftCoin;
        private String text;
        private ArrayList<ListBean> list;

        public String getText() {
            return text;
        }

        public void setText(String text) {
            this.text = text;
        }

        public String getGlobalRewardGiftCoin() {
            return globalRewardGiftCoin;
        }

        public void setGlobalRewardGiftCoin(String globalRewardGiftCoin) {
            this.globalRewardGiftCoin = globalRewardGiftCoin;
        }

        public ArrayList<ListBean> getList() {
            if (list == null){
                list = new ArrayList<>();
            }
            return list;
        }

        public void setList(ArrayList<ListBean> list) {
            this.list = list;
        }

        public static class ListBean implements Parcelable {
            /**
             * turntable_start_id : 1
             * turntable_start_number : 10
             * turntable_start_time : 08-31 18:13:03
             * turntable_current_global_times : 215
             * turntable_global_reward_flg : N
             * user_nickname : 啦***
             */

            private int turntable_start_id;
            private String turntable_start_number;
            private String turntable_start_time;
            private String turntable_current_global_times;
            private String turntable_global_reward_flg;
            private String user_nickname;
            private HnColorfulNicknameBean user_colorful_nickname;

            protected ListBean(Parcel in) {
                turntable_start_id = in.readInt();
                turntable_start_number = in.readString();
                turntable_start_time = in.readString();
                turntable_current_global_times = in.readString();
                turntable_global_reward_flg = in.readString();
                user_nickname = in.readString();
                user_colorful_nickname = (HnColorfulNicknameBean) in.readSerializable();
            }

            @Override
            public void writeToParcel(Parcel dest, int flags) {
                dest.writeInt(turntable_start_id);
                dest.writeString(turntable_start_number);
                dest.writeString(turntable_start_time);
                dest.writeString(turntable_current_global_times);
                dest.writeString(turntable_global_reward_flg);
                dest.writeString(user_nickname);
                dest.writeSerializable(user_colorful_nickname);
            }

            @Override
            public int describeContents() {
                return 0;
            }

            public static final Creator<ListBean> CREATOR = new Creator<ListBean>() {
                @Override
                public ListBean createFromParcel(Parcel in) {
                    return new ListBean(in);
                }

                @Override
                public ListBean[] newArray(int size) {
                    return new ListBean[size];
                }
            };

            public int getTurntable_start_id() {
                return turntable_start_id;
            }

            public void setTurntable_start_id(int turntable_start_id) {
                this.turntable_start_id = turntable_start_id;
            }

            public String getTurntable_start_number() {
                return turntable_start_number;
            }

            public void setTurntable_start_number(String turntable_start_number) {
                this.turntable_start_number = turntable_start_number;
            }

            public String getTurntable_start_time() {
                return turntable_start_time;
            }

            public void setTurntable_start_time(String turntable_start_time) {
                this.turntable_start_time = turntable_start_time;
            }

            public String getTurntable_current_global_times() {
                return turntable_current_global_times;
            }

            public void setTurntable_current_global_times(String turntable_current_global_times) {
                this.turntable_current_global_times = turntable_current_global_times;
            }

            public String getTurntable_global_reward_flg() {
                return turntable_global_reward_flg;
            }

            public void setTurntable_global_reward_flg(String turntable_global_reward_flg) {
                this.turntable_global_reward_flg = turntable_global_reward_flg;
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
        }
    }
}
