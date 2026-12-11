package com.reslibrarytwo.event;

import com.reslibrarytwo.bean.HnColorfulNicknameBean;

import android.os.Parcel;
import android.os.Parcelable;

import java.util.List;

public class HnRoomTopicEndEventBusBean implements Parcelable {

    /**
     * type : change_room_topic_status
     * msg : 变更房间话题状态
     * data : {"fuser":{"user_id":"429","user_number":"66759937","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/static/sex1.png","user_avatar_frame":"0","user_charm_level":"11","user_rich_level":"14","user_nickname":"429","user_is_member":"N","user_gender":"male","user_birth":"1997-05-15","user_show_new":"N","user_mount":"0","user_cp_flg":"","user_mount_name":"","user_mount_source":"","user_bubble":"0","user_bubble_source":"","user_frame_source":"","user_sound_wave_source":"","user_entrance_effects_source":"","user_title_source":"","user_nobility_source":"","user_nobility_level":"1"},"user":{"user_id":"429","user_number":"66759937","user_nickname":"429","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/static/sex1.png"},"topic":[],"room_topic_status":"N","wait_chat_count":0}
     */

    private String jsonStr;


    private String type;
    private String msg;
    private DataBean data;

    protected HnRoomTopicEndEventBusBean(Parcel in) {
        jsonStr = in.readString();
        type = in.readString();
        msg = in.readString();
        data = in.readParcelable(DataBean.class.getClassLoader());
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(jsonStr);
        dest.writeString(type);
        dest.writeString(msg);
        dest.writeParcelable(data, flags);
    }

    @Override
    public int describeContents() {
        return 0;
    }

    public static final Creator<HnRoomTopicEndEventBusBean> CREATOR = new Creator<HnRoomTopicEndEventBusBean>() {
        @Override
        public HnRoomTopicEndEventBusBean createFromParcel(Parcel in) {
            return new HnRoomTopicEndEventBusBean(in);
        }

        @Override
        public HnRoomTopicEndEventBusBean[] newArray(int size) {
            return new HnRoomTopicEndEventBusBean[size];
        }
    };

    public String getJsonStr() {
        return jsonStr;
    }

    public void setJsonStr(String jsonStr) {
        this.jsonStr = jsonStr;
    }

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

    public DataBean getData() {
        return data;
    }

    public void setData(DataBean data) {
        this.data = data;
    }

    public static class DataBean implements Parcelable {
        /**
         * fuser : {"user_id":"429","user_number":"66759937","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/static/sex1.png","user_avatar_frame":"0","user_charm_level":"11","user_rich_level":"14","user_nickname":"429","user_is_member":"N","user_gender":"male","user_birth":"1997-05-15","user_show_new":"N","user_mount":"0","user_cp_flg":"","user_mount_name":"","user_mount_source":"","user_bubble":"0","user_bubble_source":"","user_frame_source":"","user_sound_wave_source":"","user_entrance_effects_source":"","user_title_source":"","user_nobility_source":"","user_nobility_level":"1"}
         * user : {"user_id":"429","user_number":"66759937","user_nickname":"429","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/static/sex1.png"}
         * topic : []
         * room_topic_status : N
         * wait_chat_count : 0
         */

        private FuserBean fuser;
        private UserBean user;
        private String room_topic_status;
        private int wait_chat_count;
        private SelectedTopicBean selected_topic;
        private List<TopicBean> topic;

        public DataBean() {
        }

        protected DataBean(Parcel in) {
            fuser = in.readParcelable(FuserBean.class.getClassLoader());
            user = in.readParcelable(UserBean.class.getClassLoader());
            room_topic_status = in.readString();
            wait_chat_count = in.readInt();
            selected_topic = in.readParcelable(SelectedTopicBean.class.getClassLoader());
            topic = in.createTypedArrayList(TopicBean.CREATOR);
        }

        @Override
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeParcelable(fuser, flags);
            dest.writeParcelable(user, flags);
            dest.writeString(room_topic_status);
            dest.writeInt(wait_chat_count);
            dest.writeParcelable(selected_topic, flags);
            dest.writeTypedList(topic);
        }

        @Override
        public int describeContents() {
            return 0;
        }

        public static final Creator<DataBean> CREATOR = new Creator<DataBean>() {
            @Override
            public DataBean createFromParcel(Parcel in) {
                return new DataBean(in);
            }

            @Override
            public DataBean[] newArray(int size) {
                return new DataBean[size];
            }
        };

        public SelectedTopicBean getSelected_topic() {
            return selected_topic;
        }

        public void setSelected_topic(SelectedTopicBean selected_topic) {
            this.selected_topic = selected_topic;
        }

        public FuserBean getFuser() {
            return fuser;
        }

        public void setFuser(FuserBean fuser) {
            this.fuser = fuser;
        }

        public UserBean getUser() {
            return user;
        }

        public void setUser(UserBean user) {
            this.user = user;
        }

        public String getRoom_topic_status() {
            return room_topic_status;
        }

        public void setRoom_topic_status(String room_topic_status) {
            this.room_topic_status = room_topic_status;
        }

        public int getWait_chat_count() {
            return wait_chat_count;
        }

        public void setWait_chat_count(int wait_chat_count) {
            this.wait_chat_count = wait_chat_count;
        }

        public List<TopicBean> getTopic() {
            return topic;
        }

        public void setTopic(List<TopicBean> topic) {
            this.topic = topic;
        }

        public static class FuserBean implements Parcelable {
            /**
             * user_id : 429
             * user_number : 66759937
             * user_avatar : https://tiantong-1259630769.image.myqcloud.com/static/sex1.png
             * user_avatar_frame : 0
             * user_charm_level : 11
             * user_rich_level : 14
             * user_nickname : 429
             * user_is_member : N
             * user_gender : male
             * user_birth : 1997-05-15
             * user_show_new : N
             * user_mount : 0
             * user_cp_flg :
             * user_mount_name :
             * user_mount_source :
             * user_bubble : 0
             * user_bubble_source :
             * user_frame_source :
             * user_sound_wave_source :
             * user_entrance_effects_source :
             * user_title_source :
             * user_nobility_source :
             * user_nobility_level : 1
             */

            private String user_id;
            private String user_number;
            private String user_avatar;
            private String user_avatar_frame;
            private String user_charm_level;
            private String user_rich_level;
            private String user_nickname;
            private HnColorfulNicknameBean user_colorful_nickname;
            private String user_is_member;
            private String user_gender;
            private String user_birth;
            private String user_show_new;
            private String user_mount;
            private String user_cp_flg;
            private String user_mount_name;
            private String user_mount_source;
            private String user_bubble;
            private String user_bubble_source;
            private String user_frame_source;
            private String user_sound_wave_source;
            private String user_entrance_effects_source;
            private String user_title_source;
            private String user_nobility_source;
            private String user_nobility_level;

            protected FuserBean(Parcel in) {
                user_id = in.readString();
                user_number = in.readString();
                user_avatar = in.readString();
                user_avatar_frame = in.readString();
                user_charm_level = in.readString();
                user_rich_level = in.readString();
                user_nickname = in.readString();
                user_colorful_nickname = (HnColorfulNicknameBean) in.readSerializable();
                user_is_member = in.readString();
                user_gender = in.readString();
                user_birth = in.readString();
                user_show_new = in.readString();
                user_mount = in.readString();
                user_cp_flg = in.readString();
                user_mount_name = in.readString();
                user_mount_source = in.readString();
                user_bubble = in.readString();
                user_bubble_source = in.readString();
                user_frame_source = in.readString();
                user_sound_wave_source = in.readString();
                user_entrance_effects_source = in.readString();
                user_title_source = in.readString();
                user_nobility_source = in.readString();
                user_nobility_level = in.readString();
            }

            @Override
            public void writeToParcel(Parcel dest, int flags) {
                dest.writeString(user_id);
                dest.writeString(user_number);
                dest.writeString(user_avatar);
                dest.writeString(user_avatar_frame);
                dest.writeString(user_charm_level);
                dest.writeString(user_rich_level);
                dest.writeString(user_nickname);
                dest.writeSerializable(user_colorful_nickname);
                dest.writeString(user_is_member);
                dest.writeString(user_gender);
                dest.writeString(user_birth);
                dest.writeString(user_show_new);
                dest.writeString(user_mount);
                dest.writeString(user_cp_flg);
                dest.writeString(user_mount_name);
                dest.writeString(user_mount_source);
                dest.writeString(user_bubble);
                dest.writeString(user_bubble_source);
                dest.writeString(user_frame_source);
                dest.writeString(user_sound_wave_source);
                dest.writeString(user_entrance_effects_source);
                dest.writeString(user_title_source);
                dest.writeString(user_nobility_source);
                dest.writeString(user_nobility_level);
            }

            @Override
            public int describeContents() {
                return 0;
            }

            public static final Creator<FuserBean> CREATOR = new Creator<FuserBean>() {
                @Override
                public FuserBean createFromParcel(Parcel in) {
                    return new FuserBean(in);
                }

                @Override
                public FuserBean[] newArray(int size) {
                    return new FuserBean[size];
                }
            };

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

            public String getUser_avatar() {
                return user_avatar;
            }

            public void setUser_avatar(String user_avatar) {
                this.user_avatar = user_avatar;
            }

            public String getUser_avatar_frame() {
                return user_avatar_frame;
            }

            public void setUser_avatar_frame(String user_avatar_frame) {
                this.user_avatar_frame = user_avatar_frame;
            }

            public String getUser_charm_level() {
                return user_charm_level;
            }

            public void setUser_charm_level(String user_charm_level) {
                this.user_charm_level = user_charm_level;
            }

            public String getUser_rich_level() {
                return user_rich_level;
            }

            public void setUser_rich_level(String user_rich_level) {
                this.user_rich_level = user_rich_level;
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

            public String getUser_is_member() {
                return user_is_member;
            }

            public void setUser_is_member(String user_is_member) {
                this.user_is_member = user_is_member;
            }

            public String getUser_gender() {
                return user_gender;
            }

            public void setUser_gender(String user_gender) {
                this.user_gender = user_gender;
            }

            public String getUser_birth() {
                return user_birth;
            }

            public void setUser_birth(String user_birth) {
                this.user_birth = user_birth;
            }

            public String getUser_show_new() {
                return user_show_new;
            }

            public void setUser_show_new(String user_show_new) {
                this.user_show_new = user_show_new;
            }

            public String getUser_mount() {
                return user_mount;
            }

            public void setUser_mount(String user_mount) {
                this.user_mount = user_mount;
            }

            public String getUser_cp_flg() {
                return user_cp_flg;
            }

            public void setUser_cp_flg(String user_cp_flg) {
                this.user_cp_flg = user_cp_flg;
            }

            public String getUser_mount_name() {
                return user_mount_name;
            }

            public void setUser_mount_name(String user_mount_name) {
                this.user_mount_name = user_mount_name;
            }

            public String getUser_mount_source() {
                return user_mount_source;
            }

            public void setUser_mount_source(String user_mount_source) {
                this.user_mount_source = user_mount_source;
            }

            public String getUser_bubble() {
                return user_bubble;
            }

            public void setUser_bubble(String user_bubble) {
                this.user_bubble = user_bubble;
            }

            public String getUser_bubble_source() {
                return user_bubble_source;
            }

            public void setUser_bubble_source(String user_bubble_source) {
                this.user_bubble_source = user_bubble_source;
            }

            public String getUser_frame_source() {
                return user_frame_source;
            }

            public void setUser_frame_source(String user_frame_source) {
                this.user_frame_source = user_frame_source;
            }

            public String getUser_sound_wave_source() {
                return user_sound_wave_source;
            }

            public void setUser_sound_wave_source(String user_sound_wave_source) {
                this.user_sound_wave_source = user_sound_wave_source;
            }

            public String getUser_entrance_effects_source() {
                return user_entrance_effects_source;
            }

            public void setUser_entrance_effects_source(String user_entrance_effects_source) {
                this.user_entrance_effects_source = user_entrance_effects_source;
            }

            public String getUser_title_source() {
                return user_title_source;
            }

            public void setUser_title_source(String user_title_source) {
                this.user_title_source = user_title_source;
            }

            public String getUser_nobility_source() {
                return user_nobility_source;
            }

            public void setUser_nobility_source(String user_nobility_source) {
                this.user_nobility_source = user_nobility_source;
            }

            public String getUser_nobility_level() {
                return user_nobility_level;
            }

            public void setUser_nobility_level(String user_nobility_level) {
                this.user_nobility_level = user_nobility_level;
            }
        }

        public static class UserBean implements Parcelable {
            /**
             * user_id : 429
             * user_number : 66759937
             * user_nickname : 429
             * user_avatar : https://tiantong-1259630769.image.myqcloud.com/static/sex1.png
             */

            private String user_id;
            private String user_number;
            private String user_nickname;
            private HnColorfulNicknameBean user_colorful_nickname;
            private String user_avatar;

            public UserBean() {
            }

            public UserBean(String user_id, String user_number, String user_nickname, String user_avatar) {
                this.user_id = user_id;
                this.user_number = user_number;
                this.user_nickname = user_nickname;
                this.user_avatar = user_avatar;
            }

            protected UserBean(Parcel in) {
                user_id = in.readString();
                user_number = in.readString();
                user_nickname = in.readString();
                user_colorful_nickname = (HnColorfulNicknameBean) in.readSerializable();
                user_avatar = in.readString();
            }

            public static final Creator<UserBean> CREATOR = new Creator<UserBean>() {
                @Override
                public UserBean createFromParcel(Parcel in) {
                    return new UserBean(in);
                }

                @Override
                public UserBean[] newArray(int size) {
                    return new UserBean[size];
                }
            };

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

            @Override
            public int describeContents() {
                return 0;
            }

            @Override
            public void writeToParcel(Parcel dest, int flags) {
                dest.writeString(user_id);
                dest.writeString(user_number);
                dest.writeString(user_nickname);
                dest.writeSerializable(user_colorful_nickname);
                dest.writeString(user_avatar);
            }
        }

        public static class SelectedTopicBean implements Parcelable{
            /**
             * room_topic_id : 5
             * room_topic_category_id : 1
             * room_topic_content : 曾经什么歌曲让你单曲循环？
             */

            private String room_topic_id;
            private String room_topic_category_id;
            private String room_topic_content;

            protected SelectedTopicBean(Parcel in) {
                room_topic_id = in.readString();
                room_topic_category_id = in.readString();
                room_topic_content = in.readString();
            }

            @Override
            public void writeToParcel(Parcel dest, int flags) {
                dest.writeString(room_topic_id);
                dest.writeString(room_topic_category_id);
                dest.writeString(room_topic_content);
            }

            @Override
            public int describeContents() {
                return 0;
            }

            public static final Creator<SelectedTopicBean> CREATOR = new Creator<SelectedTopicBean>() {
                @Override
                public SelectedTopicBean createFromParcel(Parcel in) {
                    return new SelectedTopicBean(in);
                }

                @Override
                public SelectedTopicBean[] newArray(int size) {
                    return new SelectedTopicBean[size];
                }
            };

            public String getRoom_topic_id() {
                return room_topic_id;
            }

            public void setRoom_topic_id(String room_topic_id) {
                this.room_topic_id = room_topic_id;
            }

            public String getRoom_topic_category_id() {
                return room_topic_category_id;
            }

            public void setRoom_topic_category_id(String room_topic_category_id) {
                this.room_topic_category_id = room_topic_category_id;
            }

            public String getRoom_topic_content() {
                return room_topic_content;
            }

            public void setRoom_topic_content(String room_topic_content) {
                this.room_topic_content = room_topic_content;
            }
        }

        public static class TopicBean implements Parcelable {
            /**
             * room_topic_id : 4
             * room_topic_category_id : 1
             * room_topic_content : 对玩柚房表白并发到动态
             * room_topic_category_title : 真心话大冒险
             */

            private String room_topic_id;
            private String room_topic_category_id;
            private String room_topic_content;
            private String room_topic_category_title;

            public TopicBean() {
            }

            public TopicBean(String room_topic_id, String room_topic_category_id, String room_topic_content, String room_topic_category_title) {
                this.room_topic_id = room_topic_id;
                this.room_topic_category_id = room_topic_category_id;
                this.room_topic_content = room_topic_content;
                this.room_topic_category_title = room_topic_category_title;
            }

            protected TopicBean(Parcel in) {
                room_topic_id = in.readString();
                room_topic_category_id = in.readString();
                room_topic_content = in.readString();
                room_topic_category_title = in.readString();
            }

            @Override
            public void writeToParcel(Parcel dest, int flags) {
                dest.writeString(room_topic_id);
                dest.writeString(room_topic_category_id);
                dest.writeString(room_topic_content);
                dest.writeString(room_topic_category_title);
            }

            @Override
            public int describeContents() {
                return 0;
            }

            public static final Creator<TopicBean> CREATOR = new Creator<TopicBean>() {
                @Override
                public TopicBean createFromParcel(Parcel in) {
                    return new TopicBean(in);
                }

                @Override
                public TopicBean[] newArray(int size) {
                    return new TopicBean[size];
                }
            };

            public String getRoom_topic_id() {
                return room_topic_id;
            }

            public void setRoom_topic_id(String room_topic_id) {
                this.room_topic_id = room_topic_id;
            }

            public String getRoom_topic_category_id() {
                return room_topic_category_id;
            }

            public void setRoom_topic_category_id(String room_topic_category_id) {
                this.room_topic_category_id = room_topic_category_id;
            }

            public String getRoom_topic_content() {
                return room_topic_content;
            }

            public void setRoom_topic_content(String room_topic_content) {
                this.room_topic_content = room_topic_content;
            }

            public String getRoom_topic_category_title() {
                return room_topic_category_title;
            }

            public void setRoom_topic_category_title(String room_topic_category_title) {
                this.room_topic_category_title = room_topic_category_title;
            }
        }
    }
}
