package com.reslibrarytwo.model;

import com.reslibrarytwo.bean.HnColorfulNicknameBean;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;

import java.util.List;

public class HnLiveRoomHotRankModel extends BaseResponseModel {


    /**
     * d : {"list":[{"id":"1","room_id":"141","room_number":"22052992","room_name":"32的房间","room_cover":"https://tiantong-1259630769.image.myqcloud.com/static/sex1.png","room_online_count":"0","room_hot_value":"3000","user_id":432,"user_number":"66766971","user_nickname":"432","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/23/1619149741205.png","user_hot_value":"3000"},{"id":"2","room_id":"151","room_number":"22053078","room_name":"429的直播间","room_cover":"https://tiantong-1259630769.image.myqcloud.com/static/sex1.png","room_online_count":"0","room_hot_value":"2000","user_id":433,"user_number":"66766971","user_nickname":"432","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/23/1619149741205.png","user_hot_value":"2000"},{"id":"3","room_id":"109","room_number":"22053408","room_name":"丽水的鱼蛋粉的房间","room_cover":"https://tiantong-1259630769.image.myqcloud.com/image/20210301/1614574720704336.jpeg","room_online_count":"0","room_hot_value":"1100","user_id":434,"user_number":"66766971","user_nickname":"432","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/23/1619149741205.png","user_hot_value":"600"},{"id":"4","room_id":"126","room_number":"22047170","room_name":"名称2222\\","room_cover":"https://lebolive-1255651273.image.myqcloud.com/static/images/head/sex2.png","room_online_count":"0","room_hot_value":"900","user_id":435,"user_number":"66750389","user_nickname":"278","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/20210408/1617865841831982.jpg","user_hot_value":"500"},{"id":"5","room_id":"96","room_number":"22047129","room_name":"阿勒泰的小丁的房间","room_cover":"https://tiantong-1259630769.image.myqcloud.com/static/room3.png","room_online_count":"0","room_hot_value":"800","user_id":436,"user_number":"66750389","user_nickname":"278","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/20210408/1617865841831982.jpg","user_hot_value":"500"}],"room_rank":"3","rule":[{"title":"1.怎样增加热度","content":"①赠送小心心可以增加热度\n\r\n②公屏发言可以增加热度\n\r\n③赠送金币礼物可以增加热度\n\r\n④赠送粉团礼物可以增加热度\n\r\n⑤赠送积分礼物可以增加热度"},{"title":"2.热度排名奖励","content":"每半小时清空一次热度值，当前排名按照当前半小时的热度值排名\n\r\n前二名直播间封面显示TOP1 TOP2 奖励 以及获得半小时置顶时间"},{"title":"3.奖励如何发放","content":"排名结束后，奖励自动发放"}]}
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
         * list : [{"id":"1","room_id":"141","room_number":"22052992","room_name":"32的房间","room_cover":"https://tiantong-1259630769.image.myqcloud.com/static/sex1.png","room_online_count":"0","room_hot_value":"3000","user_id":432,"user_number":"66766971","user_nickname":"432","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/23/1619149741205.png","user_hot_value":"3000"},{"id":"2","room_id":"151","room_number":"22053078","room_name":"429的直播间","room_cover":"https://tiantong-1259630769.image.myqcloud.com/static/sex1.png","room_online_count":"0","room_hot_value":"2000","user_id":433,"user_number":"66766971","user_nickname":"432","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/23/1619149741205.png","user_hot_value":"2000"},{"id":"3","room_id":"109","room_number":"22053408","room_name":"丽水的鱼蛋粉的房间","room_cover":"https://tiantong-1259630769.image.myqcloud.com/image/20210301/1614574720704336.jpeg","room_online_count":"0","room_hot_value":"1100","user_id":434,"user_number":"66766971","user_nickname":"432","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/23/1619149741205.png","user_hot_value":"600"},{"id":"4","room_id":"126","room_number":"22047170","room_name":"名称2222\\","room_cover":"https://lebolive-1255651273.image.myqcloud.com/static/images/head/sex2.png","room_online_count":"0","room_hot_value":"900","user_id":435,"user_number":"66750389","user_nickname":"278","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/20210408/1617865841831982.jpg","user_hot_value":"500"},{"id":"5","room_id":"96","room_number":"22047129","room_name":"阿勒泰的小丁的房间","room_cover":"https://tiantong-1259630769.image.myqcloud.com/static/room3.png","room_online_count":"0","room_hot_value":"800","user_id":436,"user_number":"66750389","user_nickname":"278","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/20210408/1617865841831982.jpg","user_hot_value":"500"}]
         * room_rank : 3
         * rule : [{"title":"1.怎样增加热度","content":"①赠送小心心可以增加热度\n\r\n②公屏发言可以增加热度\n\r\n③赠送金币礼物可以增加热度\n\r\n④赠送粉团礼物可以增加热度\n\r\n⑤赠送积分礼物可以增加热度"},{"title":"2.热度排名奖励","content":"每半小时清空一次热度值，当前排名按照当前半小时的热度值排名\n\r\n前二名直播间封面显示TOP1 TOP2 奖励 以及获得半小时置顶时间"},{"title":"3.奖励如何发放","content":"排名结束后，奖励自动发放"}]
         */

        private String room_rank;
        private String range;
        private List<ListBean> list;
        private List<RuleBean> rule;

        public String getRange() {
            return range;
        }

        public void setRange(String range) {
            this.range = range;
        }

        public String getRoom_rank() {
            return room_rank;
        }

        public void setRoom_rank(String room_rank) {
            this.room_rank = room_rank;
        }

        public List<ListBean> getList() {
            return list;
        }

        public void setList(List<ListBean> list) {
            this.list = list;
        }

        public List<RuleBean> getRule() {
            return rule;
        }

        public void setRule(List<RuleBean> rule) {
            this.rule = rule;
        }

        public static class ListBean {
            /**
             * id : 1
             * room_id : 141
             * room_number : 22052992
             * room_name : 32的房间
             * room_cover : https://tiantong-1259630769.image.myqcloud.com/static/sex1.png
             * room_online_count : 0
             * room_hot_value : 3000
             * user_id : 432
             * user_number : 66766971
             * user_nickname : 432
             * user_avatar : https://tiantong-1259630769.image.myqcloud.com/image/2021/04/23/1619149741205.png
             * user_hot_value : 3000
             */

            private String id;
            private String room_id;
            private String room_number;
            private String room_name;
            private String room_cover;
            private String room_online_count;
            private String room_hot_value;
            private int user_id;
            private String user_number;
            private String user_nickname;
            private HnColorfulNicknameBean user_colorful_nickname;
            private String user_avatar;
            private String user_hot_value;
            private int change_number;
            private String room_user_id;
            private String room_user_nickname;
            private String room_user_avatar;

            public  String getUserNameMaxLength() {
                if (!TextUtils.isEmpty(user_nickname)) {
                    if (user_nickname.length() > 7) {
                        return user_nickname.substring(0, 6) + "...";
                    }
                    return user_nickname;
                } else {
                    return "";
                }
            }

            public  String getRoomNameMaxLength() {
                if (!TextUtils.isEmpty(room_user_nickname)) {
                    if (room_user_nickname.length() > 10) {
                        return room_user_nickname.substring(0, 9) + "...";
                    }
                    return room_user_nickname;
                } else {
                    return "";
                }
            }


            public String getRoom_user_id() {
                return room_user_id;
            }

            public void setRoom_user_id(String room_user_id) {
                this.room_user_id = room_user_id;
            }

            public String getRoom_user_nickname() {
                return room_user_nickname;
            }

            public void setRoom_user_nickname(String room_user_nickname) {
                this.room_user_nickname = room_user_nickname;
            }

            public String getRoom_user_avatar() {
                return room_user_avatar;
            }

            public void setRoom_user_avatar(String room_user_avatar) {
                this.room_user_avatar = room_user_avatar;
            }

            public int getChange_number() {
                return change_number;
            }

            public void setChange_number(int change_number) {
                this.change_number = change_number;
            }

            public String getId() {
                return id;
            }

            public void setId(String id) {
                this.id = id;
            }

            public String getRoom_id() {
                return room_id;
            }

            public void setRoom_id(String room_id) {
                this.room_id = room_id;
            }

            public String getRoom_number() {
                return room_number;
            }

            public void setRoom_number(String room_number) {
                this.room_number = room_number;
            }

            public String getRoom_name() {
                return room_name;
            }

            public void setRoom_name(String room_name) {
                this.room_name = room_name;
            }

            public String getRoom_cover() {
                return room_cover;
            }

            public void setRoom_cover(String room_cover) {
                this.room_cover = room_cover;
            }

            public String getRoom_online_count() {
                return room_online_count;
            }

            public void setRoom_online_count(String room_online_count) {
                this.room_online_count = room_online_count;
            }

            public String getRoom_hot_value() {
                return room_hot_value;
            }

            public void setRoom_hot_value(String room_hot_value) {
                this.room_hot_value = room_hot_value;
            }

            public int getUser_id() {
                return user_id;
            }

            public void setUser_id(int user_id) {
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

            public String getUser_hot_value() {
                return user_hot_value;
            }

            public void setUser_hot_value(String user_hot_value) {
                this.user_hot_value = user_hot_value;
            }
        }

        public static class RuleBean implements Parcelable {
            /**
             * title : 1.怎样增加热度
             * content : ①赠送小心心可以增加热度

             ②公屏发言可以增加热度

             ③赠送金币礼物可以增加热度

             ④赠送粉团礼物可以增加热度

             ⑤赠送积分礼物可以增加热度
             */

            private String title;
            private String content;

            protected RuleBean(Parcel in) {
                title = in.readString();
                content = in.readString();
            }

            public static final Creator<RuleBean> CREATOR = new Creator<RuleBean>() {
                @Override
                public RuleBean createFromParcel(Parcel in) {
                    return new RuleBean(in);
                }

                @Override
                public RuleBean[] newArray(int size) {
                    return new RuleBean[size];
                }
            };

            public String getTitle() {
                return title;
            }

            public void setTitle(String title) {
                this.title = title;
            }

            public String getContent() {
                return content;
            }

            public void setContent(String content) {
                this.content = content;
            }

            @Override
            public int describeContents() {
                return 0;
            }

            @Override
            public void writeToParcel(Parcel dest, int flags) {
                dest.writeString(title);
                dest.writeString(content);
            }
        }
    }
}
