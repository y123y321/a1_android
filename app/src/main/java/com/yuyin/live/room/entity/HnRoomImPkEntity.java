package com.yuyin.live.room.entity;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;

import com.hn.library.utils.HnUtils;

import java.util.List;

public class HnRoomImPkEntity  {


    /**
     * type : room_pk_invite
     * msg : 房间PK邀请
     * data : {"room_id":"195","pk_room_id":"14","pk_room_name":"克拉玛依的铁甲蛹的房间","pk_room_cover":"https://lebolive-1255651273.image.myqcloud.com/static/images/head/sex1.png","pk_room_seat":[{"room_seat_number":"0","room_seat_voice_flg":"Y","room_seat_open_flg":"Y","user_id":"0","user_nickname":"","user_avatar":"","user_gender":"unset","user_avatar_frame":"0","user_frame_source":"","user_sound_wave_source":"","room_seat_count_down_duration":"0","room_seat_heart_value":"0","room_seat_heart_stat_start":"1607504853","room_seat_like_number":"0","room_seat_heart_change_time":"0"},{"room_seat_number":"1","room_seat_voice_flg":"Y","room_seat_open_flg":"Y","user_id":"0","user_nickname":"","user_avatar":"","user_gender":"unset","user_avatar_frame":"0","user_frame_source":"","user_sound_wave_source":"","room_seat_count_down_duration":"0","room_seat_heart_value":"0","room_seat_heart_stat_start":"1607504853","room_seat_like_number":"0","room_seat_heart_change_time":"0"},{"room_seat_number":"2","room_seat_voice_flg":"Y","room_seat_open_flg":"Y","user_id":"0","user_nickname":"","user_avatar":"","user_gender":"unset","user_avatar_frame":"0","user_frame_source":"","user_sound_wave_source":"","room_seat_count_down_duration":"0","room_seat_heart_value":"0","room_seat_heart_stat_start":"1607504853","room_seat_like_number":"0","room_seat_heart_change_time":"0"},{"room_seat_number":"3","room_seat_voice_flg":"Y","room_seat_open_flg":"Y","user_id":"0","user_nickname":"","user_avatar":"","user_gender":"unset","user_avatar_frame":"0","user_frame_source":"","user_sound_wave_source":"","room_seat_count_down_duration":"0","room_seat_heart_value":"0","room_seat_heart_stat_start":"1607504853","room_seat_like_number":"0","room_seat_heart_change_time":"0"},{"room_seat_number":"4","room_seat_voice_flg":"Y","room_seat_open_flg":"Y","user_id":"0","user_nickname":"","user_avatar":"","user_gender":"unset","user_avatar_frame":"0","user_frame_source":"","user_sound_wave_source":"","room_seat_count_down_duration":"0","room_seat_heart_value":"0","room_seat_heart_stat_start":"1607504853","room_seat_like_number":"0","room_seat_heart_change_time":"0"},{"room_seat_number":"5","room_seat_voice_flg":"Y","room_seat_open_flg":"Y","user_id":"0","user_nickname":"","user_avatar":"","user_gender":"unset","user_avatar_frame":"0","user_frame_source":"","user_sound_wave_source":"","room_seat_count_down_duration":"0","room_seat_heart_value":"0","room_seat_heart_stat_start":"1607504853","room_seat_like_number":"0","room_seat_heart_change_time":"0"},{"room_seat_number":"6","room_seat_voice_flg":"Y","room_seat_open_flg":"Y","user_id":"0","user_nickname":"","user_avatar":"","user_gender":"unset","user_avatar_frame":"0","user_frame_source":"","user_sound_wave_source":"","room_seat_count_down_duration":"0","room_seat_heart_value":"0","room_seat_heart_stat_start":"1607504853","room_seat_like_number":"0","room_seat_heart_change_time":"0"},{"room_seat_number":"7","room_seat_voice_flg":"Y","room_seat_open_flg":"Y","user_id":"0","user_nickname":"","user_avatar":"","user_gender":"unset","user_avatar_frame":"0","user_frame_source":"","user_sound_wave_source":"","room_seat_count_down_duration":"0","room_seat_heart_value":"0","room_seat_heart_stat_start":"1607504853","room_seat_like_number":"0","room_seat_heart_change_time":"0"},{"room_seat_number":"8","room_seat_voice_flg":"Y","room_seat_open_flg":"Y","user_id":"0","user_nickname":"","user_avatar":"","user_gender":"unset","user_avatar_frame":"0","user_frame_source":"","user_sound_wave_source":"","room_seat_count_down_duration":"0","room_seat_heart_value":"0","room_seat_heart_stat_start":"1607504853","room_seat_like_number":"0","room_seat_heart_change_time":"0"}],"pk_duration":600,"room_pk_id":"5","room_pk_step":0,"success_room_id":"","my_value":"","pk_value":"","pk_room_follow_flg":"Y"}
     */

    private String type;
    private String msg;
    private DataBean data;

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
         * room_id : 195
         * pk_room_id : 14
         * pk_room_name : 克拉玛依的铁甲蛹的房间
         * pk_room_cover : https://lebolive-1255651273.image.myqcloud.com/static/images/head/sex1.png
         * pk_room_seat : [{"room_seat_number":"0","room_seat_voice_flg":"Y","room_seat_open_flg":"Y","user_id":"0","user_nickname":"","user_avatar":"","user_gender":"unset","user_avatar_frame":"0","user_frame_source":"","user_sound_wave_source":"","room_seat_count_down_duration":"0","room_seat_heart_value":"0","room_seat_heart_stat_start":"1607504853","room_seat_like_number":"0","room_seat_heart_change_time":"0"},{"room_seat_number":"1","room_seat_voice_flg":"Y","room_seat_open_flg":"Y","user_id":"0","user_nickname":"","user_avatar":"","user_gender":"unset","user_avatar_frame":"0","user_frame_source":"","user_sound_wave_source":"","room_seat_count_down_duration":"0","room_seat_heart_value":"0","room_seat_heart_stat_start":"1607504853","room_seat_like_number":"0","room_seat_heart_change_time":"0"},{"room_seat_number":"2","room_seat_voice_flg":"Y","room_seat_open_flg":"Y","user_id":"0","user_nickname":"","user_avatar":"","user_gender":"unset","user_avatar_frame":"0","user_frame_source":"","user_sound_wave_source":"","room_seat_count_down_duration":"0","room_seat_heart_value":"0","room_seat_heart_stat_start":"1607504853","room_seat_like_number":"0","room_seat_heart_change_time":"0"},{"room_seat_number":"3","room_seat_voice_flg":"Y","room_seat_open_flg":"Y","user_id":"0","user_nickname":"","user_avatar":"","user_gender":"unset","user_avatar_frame":"0","user_frame_source":"","user_sound_wave_source":"","room_seat_count_down_duration":"0","room_seat_heart_value":"0","room_seat_heart_stat_start":"1607504853","room_seat_like_number":"0","room_seat_heart_change_time":"0"},{"room_seat_number":"4","room_seat_voice_flg":"Y","room_seat_open_flg":"Y","user_id":"0","user_nickname":"","user_avatar":"","user_gender":"unset","user_avatar_frame":"0","user_frame_source":"","user_sound_wave_source":"","room_seat_count_down_duration":"0","room_seat_heart_value":"0","room_seat_heart_stat_start":"1607504853","room_seat_like_number":"0","room_seat_heart_change_time":"0"},{"room_seat_number":"5","room_seat_voice_flg":"Y","room_seat_open_flg":"Y","user_id":"0","user_nickname":"","user_avatar":"","user_gender":"unset","user_avatar_frame":"0","user_frame_source":"","user_sound_wave_source":"","room_seat_count_down_duration":"0","room_seat_heart_value":"0","room_seat_heart_stat_start":"1607504853","room_seat_like_number":"0","room_seat_heart_change_time":"0"},{"room_seat_number":"6","room_seat_voice_flg":"Y","room_seat_open_flg":"Y","user_id":"0","user_nickname":"","user_avatar":"","user_gender":"unset","user_avatar_frame":"0","user_frame_source":"","user_sound_wave_source":"","room_seat_count_down_duration":"0","room_seat_heart_value":"0","room_seat_heart_stat_start":"1607504853","room_seat_like_number":"0","room_seat_heart_change_time":"0"},{"room_seat_number":"7","room_seat_voice_flg":"Y","room_seat_open_flg":"Y","user_id":"0","user_nickname":"","user_avatar":"","user_gender":"unset","user_avatar_frame":"0","user_frame_source":"","user_sound_wave_source":"","room_seat_count_down_duration":"0","room_seat_heart_value":"0","room_seat_heart_stat_start":"1607504853","room_seat_like_number":"0","room_seat_heart_change_time":"0"},{"room_seat_number":"8","room_seat_voice_flg":"Y","room_seat_open_flg":"Y","user_id":"0","user_nickname":"","user_avatar":"","user_gender":"unset","user_avatar_frame":"0","user_frame_source":"","user_sound_wave_source":"","room_seat_count_down_duration":"0","room_seat_heart_value":"0","room_seat_heart_stat_start":"1607504853","room_seat_like_number":"0","room_seat_heart_change_time":"0"}]
         * pk_duration : 600
         * room_pk_id : 5
         * room_pk_step : 0
         * success_room_id :
         * my_value :
         * pk_value :
         * pk_room_follow_flg : Y
         */

        private String room_id;
        private String pk_room_id;
        private String pk_room_name;
        private String pk_room_cover;
        private long pk_duration;
        private String room_pk_id;
        private int room_pk_step;
        private String success_room_id;
        private String my_value;
        private String pk_value;
        private String pk_room_follow_flg;
        private String pk_voice_flg;
        private List<RoomThreeAvatar> room_three_avatar;
        private List<RoomThreeAvatar> pk_room_three_avatar;
        private List<RoomThreeAvatar> send_gift_avatar;
        private String pk_live_status;

        protected DataBean(Parcel in) {
            room_id = in.readString();
            pk_room_id = in.readString();
            pk_room_name = in.readString();
            pk_room_cover = in.readString();
            pk_duration = in.readLong();
            room_pk_id = in.readString();
            room_pk_step = in.readInt();
            success_room_id = in.readString();
            my_value = in.readString();
            pk_value = in.readString();
            pk_room_follow_flg = in.readString();
            pk_voice_flg = in.readString();
            room_three_avatar = in.createTypedArrayList(RoomThreeAvatar.CREATOR);
            pk_room_three_avatar = in.createTypedArrayList(RoomThreeAvatar.CREATOR);
            send_gift_avatar = in.createTypedArrayList(RoomThreeAvatar.CREATOR);
            pk_live_status = in.readString();
        }

        @Override
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeString(room_id);
            dest.writeString(pk_room_id);
            dest.writeString(pk_room_name);
            dest.writeString(pk_room_cover);
            dest.writeLong(pk_duration);
            dest.writeString(room_pk_id);
            dest.writeInt(room_pk_step);
            dest.writeString(success_room_id);
            dest.writeString(my_value);
            dest.writeString(pk_value);
            dest.writeString(pk_room_follow_flg);
            dest.writeString(pk_voice_flg);
            dest.writeTypedList(room_three_avatar);
            dest.writeTypedList(pk_room_three_avatar);
            dest.writeTypedList(send_gift_avatar);
            dest.writeString(pk_live_status);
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

        public String getPk_live_status() {
            return pk_live_status;
        }

        public void setPk_live_status(String pk_live_status) {
            this.pk_live_status = pk_live_status;
        }

        public List<RoomThreeAvatar> getSend_gift_avatar() {
            return send_gift_avatar;
        }

        public void setSend_gift_avatar(List<RoomThreeAvatar> send_gift_avatar) {
            this.send_gift_avatar = send_gift_avatar;
        }

        public List<RoomThreeAvatar> getRoom_three_avatar() {
            return room_three_avatar;
        }

        public void setRoom_three_avatar(List<RoomThreeAvatar> room_three_avatar) {
            this.room_three_avatar = room_three_avatar;
        }

        public List<RoomThreeAvatar> getPk_room_three_avatar() {
            return pk_room_three_avatar;
        }

        public void setPk_room_three_avatar(List<RoomThreeAvatar> pk_room_three_avatar) {
            this.pk_room_three_avatar = pk_room_three_avatar;
        }

        public String getPk_voice_flg() {
            return pk_voice_flg;
        }

        public void setPk_voice_flg(String pk_voice_flg) {
            this.pk_voice_flg = pk_voice_flg;
        }

        public String getRoom_id() {
            return room_id;
        }

        public void setRoom_id(String room_id) {
            this.room_id = room_id;
        }

        public String getPk_room_id() {
            return pk_room_id;
        }

        public void setPk_room_id(String pk_room_id) {
            this.pk_room_id = pk_room_id;
        }

        public String getPk_room_name() {
            return pk_room_name;
        }

        public void setPk_room_name(String pk_room_name) {
            this.pk_room_name = pk_room_name;
        }

        public String getPk_room_cover() {
            return pk_room_cover;
        }

        public void setPk_room_cover(String pk_room_cover) {
            this.pk_room_cover = pk_room_cover;
        }

        public long getPk_duration() {
            return pk_duration;
        }

        public void setPk_duration(long pk_duration) {
            this.pk_duration = pk_duration;
        }

        public String getRoom_pk_id() {
            return room_pk_id;
        }

        public void setRoom_pk_id(String room_pk_id) {
            this.room_pk_id = room_pk_id;
        }

        public int getRoom_pk_step() {
            return room_pk_step;
        }

        public void setRoom_pk_step(int room_pk_step) {
            this.room_pk_step = room_pk_step;
        }

        public String getSuccess_room_id() {
            return success_room_id;
        }

        public void setSuccess_room_id(String success_room_id) {
            this.success_room_id = success_room_id;
        }

        public String getMy_value() {
            if(TextUtils.isEmpty(my_value))my_value="0";
            return my_value;
        }

        public void setMy_value(String my_value) {
            this.my_value = my_value;
        }

        public String getPk_value() {
            if(TextUtils.isEmpty(pk_value))pk_value="0";
            return pk_value;
        }

        public void setPk_value(String pk_value) {
            this.pk_value = pk_value;
        }

        public String getPk_room_follow_flg() {
            return pk_room_follow_flg;
        }

        public void setPk_room_follow_flg(String pk_room_follow_flg) {
            this.pk_room_follow_flg = pk_room_follow_flg;
        }

        public DataBean() {
        }

        public static class RoomThreeAvatar implements Parcelable {

            private String user_pk_value;
            private String user_avatar;
            private String user_id;

            public RoomThreeAvatar() {
            }

            protected RoomThreeAvatar(Parcel in) {
                user_pk_value = in.readString();
                user_avatar = in.readString();
                user_id = in.readString();
            }

            @Override
            public void writeToParcel(Parcel dest, int flags) {
                dest.writeString(user_pk_value);
                dest.writeString(user_avatar);
                dest.writeString(user_id);
            }

            @Override
            public int describeContents() {
                return 0;
            }

            public static final Creator<RoomThreeAvatar> CREATOR = new Creator<RoomThreeAvatar>() {
                @Override
                public RoomThreeAvatar createFromParcel(Parcel in) {
                    return new RoomThreeAvatar(in);
                }

                @Override
                public RoomThreeAvatar[] newArray(int size) {
                    return new RoomThreeAvatar[size];
                }
            };

            public String getUser_id() {
                return user_id;
            }

            public void setUser_id(String user_id) {
                this.user_id = user_id;
            }

            public String getUser_pk_value() {
                if (user_pk_value == null) {
                    return "0";
                } else{
                    return HnUtils.setTwoPointsEn(user_pk_value);
                }
            }

            public void setUser_pk_value(String user_pk_value) {
                this.user_pk_value = user_pk_value;
            }

            public String getUser_avatar() {
                return user_avatar;
            }

            public void setUser_avatar(String user_avatar) {
                this.user_avatar = user_avatar;
            }

            @Override
            public String toString() {
                return "RoomThreeAvatar{" +
                        "user_pk_value='" + user_pk_value + '\'' +
                        ", user_avatar='" + user_avatar + '\'' +
                        ", user_id='" + user_id + '\'' +
                        '}';
            }
        }
    }
}
