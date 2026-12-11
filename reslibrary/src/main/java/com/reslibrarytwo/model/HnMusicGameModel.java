package com.reslibrarytwo.model;

import com.reslibrarytwo.bean.HnColorfulNicknameBean;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;

import java.util.ArrayList;
import java.util.List;

public class HnMusicGameModel extends BaseResponseModel {

    /**
     * d : {"music_game_question":{"music_question_id":"23","music_question_lyric":"甜蜜蜜你笑得甜蜜蜜,好像花儿开在春风里 开在春风里,在哪里在哪里见过你,你的笑容这样熟悉","music_name":"甜蜜蜜","music_original_singer":"邓丽君","tt_singer":"阿勒泰的小丁","music_lead_user_id":"397","music_question_lyric1":["甜蜜蜜你笑得甜蜜蜜","好像花儿开在春风里 开在春风里"],"music_question_lyric2":["在哪里在哪里见过你","你的笑容这样熟悉"]},"music_question_list":[{"music_question_id":"23","music_question_lyric":"甜蜜蜜你笑得甜蜜蜜,好像花儿开在春风里 开在春风里,在哪里在哪里见过你,你的笑容这样熟悉","music_name":"甜蜜蜜","music_original_singer":"邓丽君","tt_singer":"阿勒泰的小丁","music_lead_user_id":"397","music_question_lyric1":["甜蜜蜜你笑得甜蜜蜜","好像花儿开在春风里 开在春风里"],"music_question_lyric2":["在哪里在哪里见过你","你的笑容这样熟悉"]},{"music_question_id":"46","music_question_lyric":"我怕来不及,我要抱着你,直到感觉你的皱纹,有了岁月的痕迹","music_name":"至少还有你","music_original_singer":"林忆莲","tt_singer":"","music_lead_user_id":"0","music_question_lyric1":["甜蜜蜜你笑得甜蜜蜜","好像花儿开在春风里 开在春风里"],"music_question_lyric2":["在哪里在哪里见过你","你的笑容这样熟悉"]},{"music_question_id":"63","music_question_lyric":"给我一个理由忘记,那么爱我的你,给我一个理由放弃,当时做的决定","music_name":"给我一个理由忘记","music_original_singer":"A-Lin","tt_singer":"","music_lead_user_id":"0","music_question_lyric1":["甜蜜蜜你笑得甜蜜蜜","好像花儿开在春风里 开在春风里"],"music_question_lyric2":["在哪里在哪里见过你","你的笑容这样熟悉"]},{"music_question_id":"77","music_question_lyric":"等不到天黑烟火不会太完美,回忆烧成灰还是等不到结尾,她曾说的无所谓,我怕一天一天被摧毁","music_name":"她说","music_original_singer":"林俊杰","tt_singer":"","music_lead_user_id":"0","music_question_lyric1":["甜蜜蜜你笑得甜蜜蜜","好像花儿开在春风里 开在春风里"],"music_question_lyric2":["在哪里在哪里见过你","你的笑容这样熟悉"]},{"music_question_id":"84","music_question_lyric":"我遇见谁会有怎样的对白,我等的人他在多远的未来,我听见风来自地铁和人海,我排著队拿著爱的号码牌","music_name":"遇见","music_original_singer":"常安","tt_singer":"","music_lead_user_id":"0","music_question_lyric1":["甜蜜蜜你笑得甜蜜蜜","好像花儿开在春风里 开在春风里"],"music_question_lyric2":["在哪里在哪里见过你","你的笑容这样熟悉"]},{"music_question_id":"87","music_question_lyric":"画一个姑娘陪着我,再画个花边的被窝,画上灶炉与柴火,我们一起生来一起活","music_name":"画","music_original_singer":"赵雷","tt_singer":"","music_lead_user_id":"0","music_question_lyric1":["甜蜜蜜你笑得甜蜜蜜","好像花儿开在春风里 开在春风里"],"music_question_lyric2":["在哪里在哪里见过你","你的笑容这样熟悉"]},{"music_question_id":"88","music_question_lyric":"你的心有一道墙 但我发现一扇窗,偶尔透出一丝暖暖的微光,就算你有一道墙,我的爱会攀上窗台盛放 打开窗你会看到悲伤融化","music_name":"心墙","music_original_singer":"林采欣","tt_singer":"","music_lead_user_id":"0","music_question_lyric1":["甜蜜蜜你笑得甜蜜蜜","好像花儿开在春风里 开在春风里"],"music_question_lyric2":["在哪里在哪里见过你","你的笑容这样熟悉"]},{"music_question_id":"92","music_question_lyric":"我能想到最浪漫的事,就是和你一起慢慢变老,一路上收藏点点滴滴的欢笑,留到以后坐着摇椅慢慢聊","music_name":"最浪漫的事","music_original_singer":"卓依婷","tt_singer":"","music_lead_user_id":"0","music_question_lyric1":["甜蜜蜜你笑得甜蜜蜜","好像花儿开在春风里 开在春风里"],"music_question_lyric2":["在哪里在哪里见过你","你的笑容这样熟悉"]},{"music_question_id":"101","music_question_lyric":"夜太美尽管再危险,总有人黑着眼眶熬着夜,爱太美尽管再危险,愿赔上了一切超支千年的泪","music_name":"王妃","music_original_singer":"萧敬腾","tt_singer":"","music_lead_user_id":"0","music_question_lyric1":["甜蜜蜜你笑得甜蜜蜜","好像花儿开在春风里 开在春风里"],"music_question_lyric2":["在哪里在哪里见过你","你的笑容这样熟悉"]},{"music_question_id":"103","music_question_lyric":"和你吻吻吻吻吻 你吻得太逼真,让我把虚情假意 当作最真心的亲吻,怪自己来不及区分,你对我是酷爱是敷衍","music_name":"吻得太逼真","music_original_singer":"张敬轩","tt_singer":"","music_lead_user_id":"0","music_question_lyric1":["甜蜜蜜你笑得甜蜜蜜","好像花儿开在春风里 开在春风里"],"music_question_lyric2":["在哪里在哪里见过你","你的笑容这样熟悉"]},{"music_question_id":"133","music_question_lyric":"马德里不思议,突然地想念你,彩绘玻璃前的身影,只有孤单变浓郁","music_name":"马德里不思议","music_original_singer":"蔡依林","tt_singer":"","music_lead_user_id":"0","music_question_lyric1":["甜蜜蜜你笑得甜蜜蜜","好像花儿开在春风里 开在春风里"],"music_question_lyric2":["在哪里在哪里见过你","你的笑容这样熟悉"]},{"music_question_id":"136","music_question_lyric":"再靠近一点点就让你牵手,再勇敢一点点我就跟你走,你还等什么时间已经不多,再下去只好只做朋友","music_name":"恋人未满","music_original_singer":"S.H.E","tt_singer":"","music_lead_user_id":"0","music_question_lyric1":["甜蜜蜜你笑得甜蜜蜜","好像花儿开在春风里 开在春风里"],"music_question_lyric2":["在哪里在哪里见过你","你的笑容这样熟悉"]}],"game_user":[{"user_id":"397","user_nickname":"阿勒泰的小丁","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/static/sex1.png","user_online_flg":"N","user_avatar_frame_source":"","music_game_user_status":"normal","energy_value":2,"seat_number":0}],"music_game_info":{"music_game_grab_sing_status":"no_grab","countdown":-1599111060,"music_game_grab_sing_user_id":""}}
     * r : 231.09889030457ms
     */

    private DBean d;

    public DBean getD() {
        return d;
    }

    public void setD(DBean d) {
        this.d = d;
    }


    public static class DBean implements Parcelable {
        /**
         * music_game_question : {"music_question_id":"23","music_question_lyric":"甜蜜蜜你笑得甜蜜蜜,好像花儿开在春风里 开在春风里,在哪里在哪里见过你,你的笑容这样熟悉","music_name":"甜蜜蜜","music_original_singer":"邓丽君","tt_singer":"阿勒泰的小丁","music_lead_user_id":"397","music_question_lyric1":["甜蜜蜜你笑得甜蜜蜜","好像花儿开在春风里 开在春风里"],"music_question_lyric2":["在哪里在哪里见过你","你的笑容这样熟悉"]}
         * music_question_list : [{"music_question_id":"23","music_question_lyric":"甜蜜蜜你笑得甜蜜蜜,好像花儿开在春风里 开在春风里,在哪里在哪里见过你,你的笑容这样熟悉","music_name":"甜蜜蜜","music_original_singer":"邓丽君","tt_singer":"阿勒泰的小丁","music_lead_user_id":"397","music_question_lyric1":["甜蜜蜜你笑得甜蜜蜜","好像花儿开在春风里 开在春风里"],"music_question_lyric2":["在哪里在哪里见过你","你的笑容这样熟悉"]},{"music_question_id":"46","music_question_lyric":"我怕来不及,我要抱着你,直到感觉你的皱纹,有了岁月的痕迹","music_name":"至少还有你","music_original_singer":"林忆莲","tt_singer":"","music_lead_user_id":"0","music_question_lyric1":["甜蜜蜜你笑得甜蜜蜜","好像花儿开在春风里 开在春风里"],"music_question_lyric2":["在哪里在哪里见过你","你的笑容这样熟悉"]},{"music_question_id":"63","music_question_lyric":"给我一个理由忘记,那么爱我的你,给我一个理由放弃,当时做的决定","music_name":"给我一个理由忘记","music_original_singer":"A-Lin","tt_singer":"","music_lead_user_id":"0","music_question_lyric1":["甜蜜蜜你笑得甜蜜蜜","好像花儿开在春风里 开在春风里"],"music_question_lyric2":["在哪里在哪里见过你","你的笑容这样熟悉"]},{"music_question_id":"77","music_question_lyric":"等不到天黑烟火不会太完美,回忆烧成灰还是等不到结尾,她曾说的无所谓,我怕一天一天被摧毁","music_name":"她说","music_original_singer":"林俊杰","tt_singer":"","music_lead_user_id":"0","music_question_lyric1":["甜蜜蜜你笑得甜蜜蜜","好像花儿开在春风里 开在春风里"],"music_question_lyric2":["在哪里在哪里见过你","你的笑容这样熟悉"]},{"music_question_id":"84","music_question_lyric":"我遇见谁会有怎样的对白,我等的人他在多远的未来,我听见风来自地铁和人海,我排著队拿著爱的号码牌","music_name":"遇见","music_original_singer":"常安","tt_singer":"","music_lead_user_id":"0","music_question_lyric1":["甜蜜蜜你笑得甜蜜蜜","好像花儿开在春风里 开在春风里"],"music_question_lyric2":["在哪里在哪里见过你","你的笑容这样熟悉"]},{"music_question_id":"87","music_question_lyric":"画一个姑娘陪着我,再画个花边的被窝,画上灶炉与柴火,我们一起生来一起活","music_name":"画","music_original_singer":"赵雷","tt_singer":"","music_lead_user_id":"0","music_question_lyric1":["甜蜜蜜你笑得甜蜜蜜","好像花儿开在春风里 开在春风里"],"music_question_lyric2":["在哪里在哪里见过你","你的笑容这样熟悉"]},{"music_question_id":"88","music_question_lyric":"你的心有一道墙 但我发现一扇窗,偶尔透出一丝暖暖的微光,就算你有一道墙,我的爱会攀上窗台盛放 打开窗你会看到悲伤融化","music_name":"心墙","music_original_singer":"林采欣","tt_singer":"","music_lead_user_id":"0","music_question_lyric1":["甜蜜蜜你笑得甜蜜蜜","好像花儿开在春风里 开在春风里"],"music_question_lyric2":["在哪里在哪里见过你","你的笑容这样熟悉"]},{"music_question_id":"92","music_question_lyric":"我能想到最浪漫的事,就是和你一起慢慢变老,一路上收藏点点滴滴的欢笑,留到以后坐着摇椅慢慢聊","music_name":"最浪漫的事","music_original_singer":"卓依婷","tt_singer":"","music_lead_user_id":"0","music_question_lyric1":["甜蜜蜜你笑得甜蜜蜜","好像花儿开在春风里 开在春风里"],"music_question_lyric2":["在哪里在哪里见过你","你的笑容这样熟悉"]},{"music_question_id":"101","music_question_lyric":"夜太美尽管再危险,总有人黑着眼眶熬着夜,爱太美尽管再危险,愿赔上了一切超支千年的泪","music_name":"王妃","music_original_singer":"萧敬腾","tt_singer":"","music_lead_user_id":"0","music_question_lyric1":["甜蜜蜜你笑得甜蜜蜜","好像花儿开在春风里 开在春风里"],"music_question_lyric2":["在哪里在哪里见过你","你的笑容这样熟悉"]},{"music_question_id":"103","music_question_lyric":"和你吻吻吻吻吻 你吻得太逼真,让我把虚情假意 当作最真心的亲吻,怪自己来不及区分,你对我是酷爱是敷衍","music_name":"吻得太逼真","music_original_singer":"张敬轩","tt_singer":"","music_lead_user_id":"0","music_question_lyric1":["甜蜜蜜你笑得甜蜜蜜","好像花儿开在春风里 开在春风里"],"music_question_lyric2":["在哪里在哪里见过你","你的笑容这样熟悉"]},{"music_question_id":"133","music_question_lyric":"马德里不思议,突然地想念你,彩绘玻璃前的身影,只有孤单变浓郁","music_name":"马德里不思议","music_original_singer":"蔡依林","tt_singer":"","music_lead_user_id":"0","music_question_lyric1":["甜蜜蜜你笑得甜蜜蜜","好像花儿开在春风里 开在春风里"],"music_question_lyric2":["在哪里在哪里见过你","你的笑容这样熟悉"]},{"music_question_id":"136","music_question_lyric":"再靠近一点点就让你牵手,再勇敢一点点我就跟你走,你还等什么时间已经不多,再下去只好只做朋友","music_name":"恋人未满","music_original_singer":"S.H.E","tt_singer":"","music_lead_user_id":"0","music_question_lyric1":["甜蜜蜜你笑得甜蜜蜜","好像花儿开在春风里 开在春风里"],"music_question_lyric2":["在哪里在哪里见过你","你的笑容这样熟悉"]}]
         * game_user : [{"user_id":"397","user_nickname":"阿勒泰的小丁","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/static/sex1.png","user_online_flg":"N","user_avatar_frame_source":"","music_game_user_status":"normal","energy_value":2,"seat_number":0}]
         * music_game_info : {"music_game_grab_sing_status":"no_grab","countdown":-1599111060,"music_game_grab_sing_user_id":""}
         */

        private MusicGameQuestionBean music_game_question;
        private MusicGameInfoBean music_game_info;
        private List<MusicGameQuestionBean> music_question_list;
        private List<GameUserBean> game_user;

        private String music_game_room_number ;
        private String inviteUserId;
        private String  bulletin;;
        private String room_user_type;//onlookers围观用户，game游戏用户
        private int grab_countdown;
        private int energy_value;

        private List<ListBean> fast_chat;

        public List<ListBean> getFast_chat() {
            return fast_chat;
        }

        public void setFast_chat(List<ListBean> fast_chat) {
            this.fast_chat = fast_chat;
        }

        public String getBulletin() {
            return bulletin;
        }

        public void setBulletin(String bulletin) {
            this.bulletin = bulletin;
        }

        public int getEnergy_value() {
            return energy_value;
        }

        public void setEnergy_value(int energy_value) {
            this.energy_value = energy_value;
        }

        public String getMusic_game_room_number() {
            return music_game_room_number;
        }

        public void setMusic_game_room_number(String music_game_room_number) {
            this.music_game_room_number = music_game_room_number;
        }

        public int getGrab_countdown() {
            return grab_countdown;
        }

        public void setGrab_countdown(int grab_countdown) {
            this.grab_countdown = grab_countdown;
        }

        public String getRoom_user_type() {
            return room_user_type;
        }

        public void setRoom_user_type(String room_user_type) {
            this.room_user_type = room_user_type;
        }

        public String getInviteUserId() {
            return inviteUserId;
        }

        public void setInviteUserId(String inviteUserId) {
            this.inviteUserId = inviteUserId;
        }

        public MusicGameQuestionBean getMusic_game_question() {
            return music_game_question;
        }

        public void setMusic_game_question(MusicGameQuestionBean music_game_question) {
            this.music_game_question = music_game_question;
        }

        public MusicGameInfoBean getMusic_game_info() {
            return music_game_info;
        }

        public void setMusic_game_info(MusicGameInfoBean music_game_info) {
            this.music_game_info = music_game_info;
        }

        public List<MusicGameQuestionBean> getMusic_question_list() {
            return music_question_list;
        }

        public void setMusic_question_list(List<MusicGameQuestionBean> music_question_list) {
            this.music_question_list = music_question_list;
        }

        public List<GameUserBean> getGame_user() {
            return game_user;
        }

        public void setGame_user(List<GameUserBean> game_user) {
            this.game_user = game_user;
        }

        public static class ListBean  implements Parcelable {
            /**
             * say_hi_content : 你好小哥哥/小姐姐，通用的。
             */

            private String fast_chat_content;

            protected ListBean(Parcel in) {
                fast_chat_content = in.readString();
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

            public String getSay_hi_content() {
                return fast_chat_content;
            }

            public void setSay_hi_content(String say_hi_content) {
                this.fast_chat_content = say_hi_content;
            }

            @Override
            public int describeContents() {
                return 0;
            }

            @Override
            public void writeToParcel(Parcel dest, int flags) {
                dest.writeString(fast_chat_content);
            }
        }

        public static class MusicGameQuestionBean implements Parcelable{
            /**
             * music_question_id : 23
             * music_question_lyric : 甜蜜蜜你笑得甜蜜蜜,好像花儿开在春风里 开在春风里,在哪里在哪里见过你,你的笑容这样熟悉
             * music_name : 甜蜜蜜
             * music_original_singer : 邓丽君
             * tt_singer : 阿勒泰的小丁
             * music_lead_user_id : 397
             * music_question_lyric1 : ["甜蜜蜜你笑得甜蜜蜜","好像花儿开在春风里 开在春风里"]
             * music_question_lyric2 : ["在哪里在哪里见过你","你的笑容这样熟悉"]
             */

            private String music_question_id;
            private String music_question_lyric;
            private String music_name;
            private String music_original_singer;
            private String tt_singer;
            private String tt_singer_avatar;
            private String music_question_lead_source;
            private String music_lead_user_id;
            private String music_question_lead_singer_user_id;
            private List<String> music_question_lyric1;
            private List<String> music_question_lyric2;

            public String getMusic_question_lead_singer_user_id() {
                return music_question_lead_singer_user_id;
            }

            public void setMusic_question_lead_singer_user_id(String music_question_lead_singer_user_id) {
                this.music_question_lead_singer_user_id = music_question_lead_singer_user_id;
            }

            public String getMusic_question_lead_source() {
                return music_question_lead_source;
            }

            public void setMusic_question_lead_source(String music_question_lead_source) {
                this.music_question_lead_source = music_question_lead_source;
            }

            public String getTt_singer_avatar() {
                return tt_singer_avatar;
            }

            public void setTt_singer_avatar(String tt_singer_avatar) {
                this.tt_singer_avatar = tt_singer_avatar;
            }

            public String getMusic_question_id() {
                return music_question_id;
            }
            public boolean haveMusic_question_id() {
                if(TextUtils.isEmpty(music_question_id)||"0".equals(music_question_id))return false;
                return true;
            }

            public void setMusic_question_id(String music_question_id) {
                this.music_question_id = music_question_id;
            }

            public String getMusic_question_lyric() {
                return music_question_lyric;
            }

            public void setMusic_question_lyric(String music_question_lyric) {
                this.music_question_lyric = music_question_lyric;
            }

            public String getMusic_name() {
                return music_name;
            }

            public void setMusic_name(String music_name) {
                this.music_name = music_name;
            }

            public String getMusic_original_singer() {
                return music_original_singer;
            }

            public void setMusic_original_singer(String music_original_singer) {
                this.music_original_singer = music_original_singer;
            }

            public String getTt_singer() {
                return tt_singer;
            }

            public void setTt_singer(String tt_singer) {
                this.tt_singer = tt_singer;
            }

            public String getMusic_lead_user_id() {
                return music_lead_user_id;
            }

            public void setMusic_lead_user_id(String music_lead_user_id) {
                this.music_lead_user_id = music_lead_user_id;
            }

            public List<String> getMusic_question_lyric1() {
                return music_question_lyric1;
            }

            public void setMusic_question_lyric1(List<String> music_question_lyric1) {
                this.music_question_lyric1 = music_question_lyric1;
            }

            public List<String> getMusic_question_lyric2() {
                return music_question_lyric2;
            }

            public void setMusic_question_lyric2(List<String> music_question_lyric2) {
                this.music_question_lyric2 = music_question_lyric2;
            }

            @Override
            public int describeContents() {
                return 0;
            }

            @Override
            public void writeToParcel(Parcel dest, int flags) {
                dest.writeString(this.music_question_id);
                dest.writeString(this.music_question_lyric);
                dest.writeString(this.music_name);
                dest.writeString(this.music_original_singer);
                dest.writeString(this.tt_singer);
                dest.writeString(this.tt_singer_avatar);
                dest.writeString(this.music_question_lead_source);
                dest.writeString(this.music_lead_user_id);
                dest.writeString(this.music_question_lead_singer_user_id);
                dest.writeStringList(this.music_question_lyric1);
                dest.writeStringList(this.music_question_lyric2);
            }

            public MusicGameQuestionBean() {
            }

            protected MusicGameQuestionBean(Parcel in) {
                this.music_question_id = in.readString();
                this.music_question_lyric = in.readString();
                this.music_name = in.readString();
                this.music_original_singer = in.readString();
                this.tt_singer = in.readString();
                this.tt_singer_avatar = in.readString();
                this.music_question_lead_source = in.readString();
                this.music_lead_user_id = in.readString();
                this.music_question_lead_singer_user_id = in.readString();
                this.music_question_lyric1 = in.createStringArrayList();
                this.music_question_lyric2 = in.createStringArrayList();
            }

            public static final Creator<MusicGameQuestionBean> CREATOR = new Creator<MusicGameQuestionBean>() {
                @Override
                public MusicGameQuestionBean createFromParcel(Parcel source) {
                    return new MusicGameQuestionBean(source);
                }

                @Override
                public MusicGameQuestionBean[] newArray(int size) {
                    return new MusicGameQuestionBean[size];
                }
            };
        }

        public static class MusicGameInfoBean implements Parcelable{
            /**
             * music_game_grab_sing_status : no_grab
             * countdown : -1599111060
             * music_game_grab_sing_user_id :
             */

            private String music_game_grab_sing_status;
            private int music_game_grab_sing_user_seat_number;
            private int countdown;
            private String music_game_grab_sing_user_id;

            public int getMusic_game_grab_sing_user_seat_number() {
                return music_game_grab_sing_user_seat_number;
            }

            public void setMusic_game_grab_sing_user_seat_number(int music_game_grab_sing_user_seat_number) {
                this.music_game_grab_sing_user_seat_number = music_game_grab_sing_user_seat_number;
            }

            public String getMusic_game_grab_sing_status() {
                return music_game_grab_sing_status;
            }

            public void setMusic_game_grab_sing_status(String music_game_grab_sing_status) {
                this.music_game_grab_sing_status = music_game_grab_sing_status;
            }

            public int getCountdown() {
                return countdown;
            }

            public void setCountdown(int countdown) {
                this.countdown = countdown;
            }

            public String getMusic_game_grab_sing_user_id() {
                return music_game_grab_sing_user_id;
            }

            public void setMusic_game_grab_sing_user_id(String music_game_grab_sing_user_id) {
                this.music_game_grab_sing_user_id = music_game_grab_sing_user_id;
            }

            @Override
            public int describeContents() {
                return 0;
            }

            @Override
            public void writeToParcel(Parcel dest, int flags) {
                dest.writeString(this.music_game_grab_sing_status);
                dest.writeInt(this.music_game_grab_sing_user_seat_number);
                dest.writeInt(this.countdown);
                dest.writeString(this.music_game_grab_sing_user_id);
            }

            public MusicGameInfoBean() {
            }

            protected MusicGameInfoBean(Parcel in) {
                this.music_game_grab_sing_status = in.readString();
                this.music_game_grab_sing_user_seat_number = in.readInt();
                this.countdown = in.readInt();
                this.music_game_grab_sing_user_id = in.readString();
            }

            public static final Creator<MusicGameInfoBean> CREATOR = new Creator<MusicGameInfoBean>() {
                @Override
                public MusicGameInfoBean createFromParcel(Parcel source) {
                    return new MusicGameInfoBean(source);
                }

                @Override
                public MusicGameInfoBean[] newArray(int size) {
                    return new MusicGameInfoBean[size];
                }
            };
        }


        public static class GameUserBean implements Parcelable{
            /**
             * user_id : 397
             * user_nickname : 阿勒泰的小丁
             * user_avatar : https://tiantong-1259630769.image.myqcloud.com/static/sex1.png
             * user_online_flg : N
             * user_avatar_frame_source :
             * music_game_user_status : normal
             * energy_value : 2
             * seat_number : 0
             */

            private String user_id;
            private String user_nickname;
            private HnColorfulNicknameBean user_colorful_nickname;
            private String user_avatar;
            private String user_online_flg;
            private String user_avatar_frame_source;
            private String music_game_user_status;
            private List<String> magicalUrls = new ArrayList<>();
            private String mine_seat_voice_flg = "N";//是否开了声音 自己操作
            private int energy_value;
            private int seat_number;
            private String user_sound_wave;
            private String user_gender;
            private int rank;

            public int getRank() {
                return rank;
            }

            public void setRank(int rank) {
                this.rank = rank;
            }

            public String getUser_gender() {
                return user_gender;
            }

            public void setUser_gender(String user_gender) {
                this.user_gender = user_gender;
            }

            public String getMine_seat_voice_flg() {
                return mine_seat_voice_flg;
            }

            public void setMine_seat_voice_flg(String mine_seat_voice_flg) {
                this.mine_seat_voice_flg = mine_seat_voice_flg;
            }

            public String getUser_sound_wave() {
                return user_sound_wave;
            }

            public void setUser_sound_wave(String user_sound_wave) {
                this.user_sound_wave = user_sound_wave;
            }

            public List<String> getMagicalUrls() {
                return magicalUrls;
            }
            public String getUser_id() {
                return user_id;
            }
            /**
             * 是否有用户
             *
             * @return
             */
            public boolean haveUser() {
                if (TextUtils.isEmpty(getUser_id()) || "0".equals(getUser_id())) {
                    return false;
                } else {
                    return true;
                }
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

            public String getUser_avatar() {
                return user_avatar;
            }

            public void setUser_avatar(String user_avatar) {
                this.user_avatar = user_avatar;
            }

            public String getUser_online_flg() {
                return user_online_flg;
            }

            public void setUser_online_flg(String user_online_flg) {
                this.user_online_flg = user_online_flg;
            }

            public String getUser_avatar_frame_source() {
                return user_avatar_frame_source;
            }

            public void setUser_avatar_frame_source(String user_avatar_frame_source) {
                this.user_avatar_frame_source = user_avatar_frame_source;
            }

            public String getMusic_game_user_status() {
                return music_game_user_status;
            }

            public void setMusic_game_user_status(String music_game_user_status) {
                this.music_game_user_status = music_game_user_status;
            }

            public int getEnergy_value() {
                return energy_value;
            }

            public void setEnergy_value(int energy_value) {
                this.energy_value = energy_value;
            }

            public int getSeat_number() {
                return seat_number;
            }

            public void setSeat_number(int seat_number) {
                this.seat_number = seat_number;
            }


            @Override
            public int describeContents() {
                return 0;
            }

            @Override
            public void writeToParcel(Parcel dest, int flags) {
                dest.writeString(this.user_id);
                dest.writeString(this.user_nickname);
                dest.writeSerializable(user_colorful_nickname);
                dest.writeString(this.user_avatar);
                dest.writeString(this.user_online_flg);
                dest.writeString(this.user_avatar_frame_source);
                dest.writeString(this.music_game_user_status);
                dest.writeStringList(this.magicalUrls);
                dest.writeString(this.mine_seat_voice_flg);
                dest.writeInt(this.energy_value);
                dest.writeInt(this.seat_number);
                dest.writeString(this.user_sound_wave);
                dest.writeString(this.user_gender);
                dest.writeInt(this.rank);
            }

            public GameUserBean() {
            }

            public GameUserBean(String user_id, String user_avatar, int seat_number) {
                this.user_id = user_id;
                this.user_avatar = user_avatar;
                this.seat_number = seat_number;
            }

            protected GameUserBean(Parcel in) {
                this.user_id = in.readString();
                this.user_nickname = in.readString();
                user_colorful_nickname = (HnColorfulNicknameBean) in.readSerializable();
                this.user_avatar = in.readString();
                this.user_online_flg = in.readString();
                this.user_avatar_frame_source = in.readString();
                this.music_game_user_status = in.readString();
                this.magicalUrls = in.createStringArrayList();
                this.mine_seat_voice_flg = in.readString();
                this.energy_value = in.readInt();
                this.seat_number = in.readInt();
                this.user_sound_wave = in.readString();
                this.user_gender = in.readString();
                this.rank = in.readInt();
            }

            public static final Creator<GameUserBean> CREATOR = new Creator<GameUserBean>() {
                @Override
                public GameUserBean createFromParcel(Parcel source) {
                    return new GameUserBean(source);
                }

                @Override
                public GameUserBean[] newArray(int size) {
                    return new GameUserBean[size];
                }
            };
        }

        @Override
        public int describeContents() {
            return 0;
        }

        @Override
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeParcelable(this.music_game_question, flags);
            dest.writeParcelable(this.music_game_info, flags);
            dest.writeList(this.music_question_list);
            dest.writeList(this.game_user);
            dest.writeString(this.music_game_room_number );
            dest.writeString(this.inviteUserId);
            dest.writeString(this.bulletin);
            dest.writeString(this.room_user_type);
            dest.writeInt(this.grab_countdown);
            dest.writeInt(this.energy_value);
            dest.writeList(this.fast_chat);
        }

        public DBean() {
        }

        protected DBean(Parcel in) {
            this.music_game_question = in.readParcelable(MusicGameQuestionBean.class.getClassLoader());
            this.music_game_info = in.readParcelable(MusicGameInfoBean.class.getClassLoader());
            this.music_question_list = new ArrayList<MusicGameQuestionBean>();
            in.readList(this.music_question_list, MusicGameQuestionBean.class.getClassLoader());
            this.game_user = new ArrayList<GameUserBean>();
            in.readList(this.game_user, GameUserBean.class.getClassLoader());
            this.music_game_room_number  = in.readString();
            this.inviteUserId = in.readString();
            this.bulletin = in.readString();
            this.room_user_type = in.readString();
            this.grab_countdown = in.readInt();
            this.energy_value = in.readInt();
            this.fast_chat = new ArrayList<ListBean>();
            in.readList(this.fast_chat, ListBean.class.getClassLoader());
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
