package com.yuyin.live.room.game.turntable.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;

import com.reslibrarytwo.model.BaseResponseModel;

import java.util.ArrayList;
import java.util.List;

public class HnTurntableResultModel extends BaseResponseModel {


    /**
     * d : {"user_turntable_coupon_number":468,"reward":[{"user_turntable_id":"2212084","user_turntable_log_id":"170","user_turntable_extra_id":"457","user_turntable_extra_category":"gift","user_turntable_user_id":"0","user_turntable_create_time":"1630548117","user_turntable_update_time":"0","user_turntable_category":"S","user_turntable_open_flg":"Y","user_turntable_extra_name":"果冻西瓜","user_turntable_extra_number":6,"user_turntable_sort":"2","user_turntable_extra_icon":"https://tiantong-1259630769.image.myqcloud.com/image/20201020/1603165101363462.png","detail_word":"价值200钻石"},{"user_turntable_id":"2216229","user_turntable_log_id":"170","user_turntable_extra_id":"458","user_turntable_extra_category":"gift","user_turntable_user_id":"0","user_turntable_create_time":"1630548117","user_turntable_update_time":"0","user_turntable_category":"S","user_turntable_open_flg":"Y","user_turntable_extra_name":"梦幻水晶球","user_turntable_extra_number":"1","user_turntable_sort":"4","user_turntable_extra_icon":"https://tiantong-1259630769.image.myqcloud.com/image/20201020/1603165138224424.png","detail_word":"价值500钻石"},{"user_turntable_id":"2220410","user_turntable_log_id":"170","user_turntable_extra_id":"-1","user_turntable_extra_category":"gift_patch","user_turntable_user_id":"0","user_turntable_create_time":"1630548117","user_turntable_update_time":"0","user_turntable_category":"S","user_turntable_open_flg":"Y","user_turntable_extra_name":"礼物碎片","user_turntable_extra_number":250,"user_turntable_sort":"7","user_turntable_extra_icon":"https://tiantong-1259630769.image.myqcloud.com/static/turntable/gift_patch3.png","detail_word":""},{"user_turntable_id":"2221322","user_turntable_log_id":"170","user_turntable_extra_id":"460","user_turntable_extra_category":"gift","user_turntable_user_id":"0","user_turntable_create_time":"1630548117","user_turntable_update_time":"0","user_turntable_category":"S","user_turntable_open_flg":"Y","user_turntable_extra_name":"永恒玫瑰","user_turntable_extra_number":2,"user_turntable_sort":"8","user_turntable_extra_icon":"https://tiantong-1259630769.image.myqcloud.com/image/20201020/1603165364902325.png","detail_word":"价值100钻石"}],"angleList":[{"user_turntable_id":"2220410","angle":236},{"user_turntable_id":"2213385","angle":237},{"user_turntable_id":"2213659","angle":238},{"user_turntable_id":"2218399","angle":239},{"user_turntable_id":"2216922","angle":240},{"user_turntable_id":"2215474","angle":241},{"user_turntable_id":"2213232","angle":242},{"user_turntable_id":"2217782","angle":243},{"user_turntable_id":"2214653","angle":244},{"user_turntable_id":"2218243","angle":245},{"user_turntable_id":"2216229","angle":246},{"user_turntable_id":"2218334","angle":247},{"user_turntable_id":"2216513","angle":248},{"user_turntable_id":"2213416","angle":249},{"user_turntable_id":"2216783","angle":250},{"user_turntable_id":"2218967","angle":251},{"user_turntable_id":"2216826","angle":252},{"user_turntable_id":"2212084","angle":253},{"user_turntable_id":"2221322","angle":254},{"user_turntable_id":"2212419","angle":255},{"user_turntable_id":"2219984","angle":256},{"user_turntable_id":"2220884","angle":257},{"user_turntable_id":"2213800","angle":258},{"user_turntable_id":"2214691","angle":259},{"user_turntable_id":"2212107","angle":260},{"user_turntable_id":"2219992","angle":261},{"user_turntable_id":"2216610","angle":262},{"user_turntable_id":"2212308","angle":263},{"user_turntable_id":"2211539","angle":264},{"user_turntable_id":"2211523","angle":265}],"user_gift_patch":"256","user_ornament_patch":"1","newGlobalTimes":246,"globalRewardGift":{"gift_id":0,"gift_icon":"","gift_name":"","gift_coin":""}}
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
         * user_turntable_coupon_number : 468
         * reward : [{"user_turntable_id":"2212084","user_turntable_log_id":"170","user_turntable_extra_id":"457","user_turntable_extra_category":"gift","user_turntable_user_id":"0","user_turntable_create_time":"1630548117","user_turntable_update_time":"0","user_turntable_category":"S","user_turntable_open_flg":"Y","user_turntable_extra_name":"果冻西瓜","user_turntable_extra_number":6,"user_turntable_sort":"2","user_turntable_extra_icon":"https://tiantong-1259630769.image.myqcloud.com/image/20201020/1603165101363462.png","detail_word":"价值200钻石"},{"user_turntable_id":"2216229","user_turntable_log_id":"170","user_turntable_extra_id":"458","user_turntable_extra_category":"gift","user_turntable_user_id":"0","user_turntable_create_time":"1630548117","user_turntable_update_time":"0","user_turntable_category":"S","user_turntable_open_flg":"Y","user_turntable_extra_name":"梦幻水晶球","user_turntable_extra_number":"1","user_turntable_sort":"4","user_turntable_extra_icon":"https://tiantong-1259630769.image.myqcloud.com/image/20201020/1603165138224424.png","detail_word":"价值500钻石"},{"user_turntable_id":"2220410","user_turntable_log_id":"170","user_turntable_extra_id":"-1","user_turntable_extra_category":"gift_patch","user_turntable_user_id":"0","user_turntable_create_time":"1630548117","user_turntable_update_time":"0","user_turntable_category":"S","user_turntable_open_flg":"Y","user_turntable_extra_name":"礼物碎片","user_turntable_extra_number":250,"user_turntable_sort":"7","user_turntable_extra_icon":"https://tiantong-1259630769.image.myqcloud.com/static/turntable/gift_patch3.png","detail_word":""},{"user_turntable_id":"2221322","user_turntable_log_id":"170","user_turntable_extra_id":"460","user_turntable_extra_category":"gift","user_turntable_user_id":"0","user_turntable_create_time":"1630548117","user_turntable_update_time":"0","user_turntable_category":"S","user_turntable_open_flg":"Y","user_turntable_extra_name":"永恒玫瑰","user_turntable_extra_number":2,"user_turntable_sort":"8","user_turntable_extra_icon":"https://tiantong-1259630769.image.myqcloud.com/image/20201020/1603165364902325.png","detail_word":"价值100钻石"}]
         * angleList : [{"user_turntable_id":"2220410","angle":236},{"user_turntable_id":"2213385","angle":237},{"user_turntable_id":"2213659","angle":238},{"user_turntable_id":"2218399","angle":239},{"user_turntable_id":"2216922","angle":240},{"user_turntable_id":"2215474","angle":241},{"user_turntable_id":"2213232","angle":242},{"user_turntable_id":"2217782","angle":243},{"user_turntable_id":"2214653","angle":244},{"user_turntable_id":"2218243","angle":245},{"user_turntable_id":"2216229","angle":246},{"user_turntable_id":"2218334","angle":247},{"user_turntable_id":"2216513","angle":248},{"user_turntable_id":"2213416","angle":249},{"user_turntable_id":"2216783","angle":250},{"user_turntable_id":"2218967","angle":251},{"user_turntable_id":"2216826","angle":252},{"user_turntable_id":"2212084","angle":253},{"user_turntable_id":"2221322","angle":254},{"user_turntable_id":"2212419","angle":255},{"user_turntable_id":"2219984","angle":256},{"user_turntable_id":"2220884","angle":257},{"user_turntable_id":"2213800","angle":258},{"user_turntable_id":"2214691","angle":259},{"user_turntable_id":"2212107","angle":260},{"user_turntable_id":"2219992","angle":261},{"user_turntable_id":"2216610","angle":262},{"user_turntable_id":"2212308","angle":263},{"user_turntable_id":"2211539","angle":264},{"user_turntable_id":"2211523","angle":265}]
         * user_gift_patch : 256
         * user_ornament_patch : 1
         * newGlobalTimes : 246
         * globalRewardGift : {"gift_id":0,"gift_icon":"","gift_name":"","gift_coin":""}
         */

        private String user_turntable_coupon_number;
        private String user_gift_patch;
        private String user_ornament_patch;
        private String newGlobalTimes;
        private GlobalRewardGiftBean globalRewardGift;
        private ArrayList<RewardBean> reward;
        private List<AngleListBean> angleList;

        public String getUser_turntable_coupon_number() {
            if (TextUtils.isEmpty(user_turntable_coupon_number)){
                user_turntable_coupon_number = "0";
            }
            return user_turntable_coupon_number;
        }

        public void setUser_turntable_coupon_number(String user_turntable_coupon_number) {
            this.user_turntable_coupon_number = user_turntable_coupon_number;
        }

        public String getUser_gift_patch() {
            return user_gift_patch;
        }

        public void setUser_gift_patch(String user_gift_patch) {
            this.user_gift_patch = user_gift_patch;
        }

        public String getUser_ornament_patch() {
            return user_ornament_patch;
        }

        public void setUser_ornament_patch(String user_ornament_patch) {
            this.user_ornament_patch = user_ornament_patch;
        }

        public String getNewGlobalTimes() {
            if (TextUtils.isEmpty(newGlobalTimes)){
                newGlobalTimes = "0";
            }
            return newGlobalTimes;
        }

        public void setNewGlobalTimes(String newGlobalTimes) {
            this.newGlobalTimes = newGlobalTimes;
        }

        public GlobalRewardGiftBean getGlobalRewardGift() {
            return globalRewardGift;
        }

        public void setGlobalRewardGift(GlobalRewardGiftBean globalRewardGift) {
            this.globalRewardGift = globalRewardGift;
        }

        public ArrayList<RewardBean> getReward() {
            return reward;
        }

        public void setReward(ArrayList<RewardBean> reward) {
            this.reward = reward;
        }

        public List<AngleListBean> getAngleList() {
            return angleList;
        }

        public void setAngleList(List<AngleListBean> angleList) {
            this.angleList = angleList;
        }

        public static class GlobalRewardGiftBean {
            /**
             * gift_id : 0
             * gift_icon :
             * gift_name :
             * gift_coin :
             */

            private int gift_id;
            private String gift_icon;
            private String gift_name;
            private String gift_coin;

            public int getGift_id() {
                return gift_id;
            }

            public void setGift_id(int gift_id) {
                this.gift_id = gift_id;
            }

            public String getGift_icon() {
                return gift_icon;
            }

            public void setGift_icon(String gift_icon) {
                this.gift_icon = gift_icon;
            }

            public String getGift_name() {
                return gift_name;
            }

            public void setGift_name(String gift_name) {
                this.gift_name = gift_name;
            }

            public String getGift_coin() {
                return gift_coin;
            }

            public void setGift_coin(String gift_coin) {
                this.gift_coin = gift_coin;
            }
        }

        public static class RewardBean implements Parcelable {
            /**
             * user_turntable_id : 2212084
             * user_turntable_log_id : 170
             * user_turntable_extra_id : 457
             * user_turntable_extra_category : gift
             * user_turntable_user_id : 0
             * user_turntable_create_time : 1630548117
             * user_turntable_update_time : 0
             * user_turntable_category : S
             * user_turntable_open_flg : Y
             * user_turntable_extra_name : 果冻西瓜
             * user_turntable_extra_number : 6
             * user_turntable_sort : 2
             * user_turntable_extra_icon : https://tiantong-1259630769.image.myqcloud.com/image/20201020/1603165101363462.png
             * detail_word : 价值200钻石
             */

            private String user_turntable_id;
            private String user_turntable_log_id;
            private String user_turntable_extra_id;
            private String user_turntable_extra_category;
            private String user_turntable_user_id;
            private String user_turntable_create_time;
            private String user_turntable_update_time;
            private String user_turntable_category;
            private String user_turntable_open_flg;
            private String user_turntable_extra_name;
            private int user_turntable_extra_number;
            private int index;
            private String user_turntable_sort;
            private String user_turntable_extra_icon;
            private String detail_word;

            protected RewardBean(Parcel in) {
                user_turntable_id = in.readString();
                user_turntable_log_id = in.readString();
                user_turntable_extra_id = in.readString();
                user_turntable_extra_category = in.readString();
                user_turntable_user_id = in.readString();
                user_turntable_create_time = in.readString();
                user_turntable_update_time = in.readString();
                user_turntable_category = in.readString();
                user_turntable_open_flg = in.readString();
                user_turntable_extra_name = in.readString();
                user_turntable_extra_number = in.readInt();
                index = in.readInt();
                user_turntable_sort = in.readString();
                user_turntable_extra_icon = in.readString();
                detail_word = in.readString();
            }

            @Override
            public void writeToParcel(Parcel dest, int flags) {
                dest.writeString(user_turntable_id);
                dest.writeString(user_turntable_log_id);
                dest.writeString(user_turntable_extra_id);
                dest.writeString(user_turntable_extra_category);
                dest.writeString(user_turntable_user_id);
                dest.writeString(user_turntable_create_time);
                dest.writeString(user_turntable_update_time);
                dest.writeString(user_turntable_category);
                dest.writeString(user_turntable_open_flg);
                dest.writeString(user_turntable_extra_name);
                dest.writeInt(user_turntable_extra_number);
                dest.writeInt(index);
                dest.writeString(user_turntable_sort);
                dest.writeString(user_turntable_extra_icon);
                dest.writeString(detail_word);
            }

            @Override
            public int describeContents() {
                return 0;
            }

            public static final Creator<RewardBean> CREATOR = new Creator<RewardBean>() {
                @Override
                public RewardBean createFromParcel(Parcel in) {
                    return new RewardBean(in);
                }

                @Override
                public RewardBean[] newArray(int size) {
                    return new RewardBean[size];
                }
            };

            public int getIndex() {
                return index;
            }

            public void setIndex(int index) {
                this.index = index;
            }

            public String getUser_turntable_id() {
                return user_turntable_id;
            }

            public void setUser_turntable_id(String user_turntable_id) {
                this.user_turntable_id = user_turntable_id;
            }

            public String getUser_turntable_log_id() {
                return user_turntable_log_id;
            }

            public void setUser_turntable_log_id(String user_turntable_log_id) {
                this.user_turntable_log_id = user_turntable_log_id;
            }

            public String getUser_turntable_extra_id() {
                if (TextUtils.isEmpty(user_turntable_extra_id)){
                    user_turntable_extra_id = "0";
                }
                return user_turntable_extra_id;
            }

            public void setUser_turntable_extra_id(String user_turntable_extra_id) {
                this.user_turntable_extra_id = user_turntable_extra_id;
            }

            public String getUser_turntable_extra_category() {
                return user_turntable_extra_category;
            }

            public void setUser_turntable_extra_category(String user_turntable_extra_category) {
                this.user_turntable_extra_category = user_turntable_extra_category;
            }

            public String getUser_turntable_user_id() {
                return user_turntable_user_id;
            }

            public void setUser_turntable_user_id(String user_turntable_user_id) {
                this.user_turntable_user_id = user_turntable_user_id;
            }

            public String getUser_turntable_create_time() {
                return user_turntable_create_time;
            }

            public void setUser_turntable_create_time(String user_turntable_create_time) {
                this.user_turntable_create_time = user_turntable_create_time;
            }

            public String getUser_turntable_update_time() {
                return user_turntable_update_time;
            }

            public void setUser_turntable_update_time(String user_turntable_update_time) {
                this.user_turntable_update_time = user_turntable_update_time;
            }

            public String getUser_turntable_category() {
                return user_turntable_category;
            }

            public void setUser_turntable_category(String user_turntable_category) {
                this.user_turntable_category = user_turntable_category;
            }

            public String getUser_turntable_open_flg() {
                return user_turntable_open_flg;
            }

            public void setUser_turntable_open_flg(String user_turntable_open_flg) {
                this.user_turntable_open_flg = user_turntable_open_flg;
            }

            public String getUser_turntable_extra_name() {
                return user_turntable_extra_name;
            }

            public void setUser_turntable_extra_name(String user_turntable_extra_name) {
                this.user_turntable_extra_name = user_turntable_extra_name;
            }

            public int getUser_turntable_extra_number() {
                return user_turntable_extra_number;
            }

            public void setUser_turntable_extra_number(int user_turntable_extra_number) {
                this.user_turntable_extra_number = user_turntable_extra_number;
            }

            public String getUser_turntable_sort() {
                return user_turntable_sort;
            }

            public void setUser_turntable_sort(String user_turntable_sort) {
                this.user_turntable_sort = user_turntable_sort;
            }

            public String getUser_turntable_extra_icon() {
                return user_turntable_extra_icon;
            }

            public void setUser_turntable_extra_icon(String user_turntable_extra_icon) {
                this.user_turntable_extra_icon = user_turntable_extra_icon;
            }

            public String getDetail_word() {
                return detail_word;
            }

            public void setDetail_word(String detail_word) {
                this.detail_word = detail_word;
            }

            @Override
            public String toString() {
                return "RewardBean{" +
                        "user_turntable_id='" + user_turntable_id + '\'' +
                        ", user_turntable_log_id='" + user_turntable_log_id + '\'' +
                        ", user_turntable_extra_id='" + user_turntable_extra_id + '\'' +
                        ", user_turntable_extra_category='" + user_turntable_extra_category + '\'' +
                        ", user_turntable_user_id='" + user_turntable_user_id + '\'' +
                        ", user_turntable_create_time='" + user_turntable_create_time + '\'' +
                        ", user_turntable_update_time='" + user_turntable_update_time + '\'' +
                        ", user_turntable_category='" + user_turntable_category + '\'' +
                        ", user_turntable_open_flg='" + user_turntable_open_flg + '\'' +
                        ", user_turntable_extra_name='" + user_turntable_extra_name + '\'' +
                        ", user_turntable_extra_number=" + user_turntable_extra_number +
                        ", index=" + index +
                        ", user_turntable_sort='" + user_turntable_sort + '\'' +
                        ", user_turntable_extra_icon='" + user_turntable_extra_icon + '\'' +
                        ", detail_word='" + detail_word + '\'' +
                        '}';
            }
        }

        public static class AngleListBean {
            /**
             * user_turntable_id : 2220410
             * angle : 236
             */

            private String user_turntable_id;
            private int angle;

            public String getUser_turntable_id() {
                return user_turntable_id;
            }

            public void setUser_turntable_id(String user_turntable_id) {
                this.user_turntable_id = user_turntable_id;
            }

            public int getAngle() {
                return angle;
            }

            public void setAngle(int angle) {
                this.angle = angle;
            }
        }
    }
}
