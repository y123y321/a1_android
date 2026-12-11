package com.yuyin.live.live.bean;

import com.reslibrarytwo.bean.HnColorfulNicknameBean;

import android.os.Parcel;
import android.os.Parcelable;

import java.util.List;

/**
 * 结束直播推荐的房间
 */
public class HnEndLiveCommondModel implements Parcelable {


    /**
     * type : end_live
     * msg : 结束直播
     * data : {"room_id":"127","recommend_room_list":[{"user_id":"367","room_id":"128","title":"心灵导师","cover":"https://tiantong-1259630769.image.myqcloud.com/image/2020/11/07/7092b7921f.jpg","live_room_category_id":"2","user_nickname":"367","category_show":"音乐"}]}
     */

    private String type;
    private String msg;
    private Dataean data;

    protected HnEndLiveCommondModel(Parcel in) {
        type = in.readString();
        msg = in.readString();
    }

    public static final Creator<HnEndLiveCommondModel> CREATOR = new Creator<HnEndLiveCommondModel>() {
        @Override
        public HnEndLiveCommondModel createFromParcel(Parcel in) {
            return new HnEndLiveCommondModel(in);
        }

        @Override
        public HnEndLiveCommondModel[] newArray(int size) {
            return new HnEndLiveCommondModel[size];
        }
    };

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public Dataean getData() {
        return data;
    }

    public void setData(Dataean data) {
        this.data = data;
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(type);
        dest.writeString(msg);
    }

    public static class Dataean implements Parcelable {
        /**
         * room_id : 127
         * recommend_room_list : [{"user_id":"367","room_id":"128","title":"心灵导师","cover":"https://tiantong-1259630769.image.myqcloud.com/image/2020/11/07/7092b7921f.jpg","live_room_category_id":"2","user_nickname":"367","category_show":"音乐"}]
         */

        private String room_id;
        private List<RecommendRoomListBean> recommend_room_list;

        protected Dataean(Parcel in) {
            room_id = in.readString();
        }

        public static final Creator<Dataean> CREATOR = new Creator<Dataean>() {
            @Override
            public Dataean createFromParcel(Parcel in) {
                return new Dataean(in);
            }

            @Override
            public Dataean[] newArray(int size) {
                return new Dataean[size];
            }
        };

        public String getRoom_id() {
            return room_id;
        }

        public void setRoom_id(String room_id) {
            this.room_id = room_id;
        }

        public List<RecommendRoomListBean> getRecommend_room_list() {
            return recommend_room_list;
        }

        public void setRecommend_room_list(List<RecommendRoomListBean> recommend_room_list) {
            this.recommend_room_list = recommend_room_list;
        }

        @Override
        public int describeContents() {
            return 0;
        }

        @Override
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeString(room_id);
        }

        public static class RecommendRoomListBean implements Parcelable {
            /**
             * user_id : 367
             * room_id : 128
             * title : 心灵导师
             * cover : https://tiantong-1259630769.image.myqcloud.com/image/2020/11/07/7092b7921f.jpg
             * live_room_category_id : 2
             * user_nickname : 367
             * category_show : 音乐
             */

            private String user_id;
            private String room_id;
            private String title;
            private String cover;
            private String live_room_category_id;
            private String user_nickname;
            private HnColorfulNicknameBean user_colorful_nickname;
            private String category_show;

            protected RecommendRoomListBean(Parcel in) {
                user_id = in.readString();
                room_id = in.readString();
                title = in.readString();
                cover = in.readString();
                live_room_category_id = in.readString();
                user_nickname = in.readString();
                user_colorful_nickname = (HnColorfulNicknameBean) in.readSerializable();
                category_show = in.readString();
            }

            public static final Creator<RecommendRoomListBean> CREATOR = new Creator<RecommendRoomListBean>() {
                @Override
                public RecommendRoomListBean createFromParcel(Parcel in) {
                    return new RecommendRoomListBean(in);
                }

                @Override
                public RecommendRoomListBean[] newArray(int size) {
                    return new RecommendRoomListBean[size];
                }
            };

            public String getUser_id() {
                return user_id;
            }

            public void setUser_id(String user_id) {
                this.user_id = user_id;
            }

            public String getRoom_id() {
                return room_id;
            }

            public void setRoom_id(String room_id) {
                this.room_id = room_id;
            }

            public String getTitle() {
                return title;
            }

            public void setTitle(String title) {
                this.title = title;
            }

            public String getCover() {
                return cover;
            }

            public void setCover(String cover) {
                this.cover = cover;
            }

            public String getLive_room_category_id() {
                return live_room_category_id;
            }

            public void setLive_room_category_id(String live_room_category_id) {
                this.live_room_category_id = live_room_category_id;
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

            public String getCategory_show() {
                return category_show;
            }

            public void setCategory_show(String category_show) {
                this.category_show = category_show;
            }

            @Override
            public int describeContents() {
                return 0;
            }

            @Override
            public void writeToParcel(Parcel dest, int flags) {
                dest.writeString(user_id);
                dest.writeString(room_id);
                dest.writeString(title);
                dest.writeString(cover);
                dest.writeString(live_room_category_id);
                dest.writeString(user_nickname);
                dest.writeSerializable(user_colorful_nickname);
                dest.writeString(category_show);
            }
        }
    }
}
