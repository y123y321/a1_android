package com.reslibrarytwo.model;

import com.reslibrarytwo.bean.HnColorfulNicknameBean;

import android.os.Parcel;
import android.os.Parcelable;

import java.util.List;

public class HnMusicGameFinishModel extends BaseResponseModel {

    /**
     * d : {"game_user":[{"user_id":"12","user_nickname":"小助手","user_avatar":"https://lebolive-1255651273.image.myqcloud.com/image/2019/07/17/0f2b68172c.jpg","user_avatar_frame_source":"","user_gender":"female","success_rate":"83.00","music_game_user_success_number":"10","music_game_user_get_number":"12","score":"SS","rank":1},{"user_id":"11","user_nickname":"咸阳的阿阚","user_avatar":"https://lebolive-1255651273.image.myqcloud.com/static/images/head/sex1.png","user_avatar_frame_source":"","user_gender":"unset","success_rate":"50.00","music_game_user_success_number":"6","music_game_user_get_number":"12","score":"A","rank":2},{"user_id":"20","user_nickname":"丽江的小钭","user_avatar":"https://lebolive-1255651273.image.myqcloud.com/static/images/head/sex1.png","user_avatar_frame_source":"","user_gender":"male","success_rate":"63.00","music_game_user_success_number":"5","music_game_user_get_number":"8","score":"A","rank":3},{"user_id":"397","user_nickname":"阿勒泰的小丁","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/static/sex1.png","user_avatar_frame_source":"","user_gender":"male","success_rate":"100.00","music_game_user_success_number":"2","music_game_user_get_number":"2","score":"B","rank":4},{"user_id":"398","user_nickname":"呼和浩特的老东","user_avatar":"b=oidb&k=Wiau0wrKVafiaicjtnYkpUsEA&s=100&t=1586074557","user_avatar_frame_source":"","user_gender":"unset","success_rate":"33.00","music_game_user_success_number":"2","music_game_user_get_number":"6","score":"B","rank":5},{"user_id":"13","user_nickname":"啦啦啦","user_avatar":"https://lebolive-1255651273.image.myqcloud.com/static/images/head/sex1.png","user_avatar_frame_source":"","user_gender":"unset","success_rate":"0.00","music_game_user_success_number":"0","music_game_user_get_number":"0","score":"C","rank":6}],"my_rank":{"user_id":"397","user_nickname":"阿勒泰的小丁","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/static/sex1.png","user_avatar_frame_source":"","user_gender":"male","success_rate":"100.00","music_game_user_success_number":"2","music_game_user_get_number":"2","score":"B","rank":4},"team_id":"","team_user_number":""}
     * r : 29.534101486206ms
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
         * game_user : [{"user_id":"12","user_nickname":"小助手","user_avatar":"https://lebolive-1255651273.image.myqcloud.com/image/2019/07/17/0f2b68172c.jpg","user_avatar_frame_source":"","user_gender":"female","success_rate":"83.00","music_game_user_success_number":"10","music_game_user_get_number":"12","score":"SS","rank":1},{"user_id":"11","user_nickname":"咸阳的阿阚","user_avatar":"https://lebolive-1255651273.image.myqcloud.com/static/images/head/sex1.png","user_avatar_frame_source":"","user_gender":"unset","success_rate":"50.00","music_game_user_success_number":"6","music_game_user_get_number":"12","score":"A","rank":2},{"user_id":"20","user_nickname":"丽江的小钭","user_avatar":"https://lebolive-1255651273.image.myqcloud.com/static/images/head/sex1.png","user_avatar_frame_source":"","user_gender":"male","success_rate":"63.00","music_game_user_success_number":"5","music_game_user_get_number":"8","score":"A","rank":3},{"user_id":"397","user_nickname":"阿勒泰的小丁","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/static/sex1.png","user_avatar_frame_source":"","user_gender":"male","success_rate":"100.00","music_game_user_success_number":"2","music_game_user_get_number":"2","score":"B","rank":4},{"user_id":"398","user_nickname":"呼和浩特的老东","user_avatar":"b=oidb&k=Wiau0wrKVafiaicjtnYkpUsEA&s=100&t=1586074557","user_avatar_frame_source":"","user_gender":"unset","success_rate":"33.00","music_game_user_success_number":"2","music_game_user_get_number":"6","score":"B","rank":5},{"user_id":"13","user_nickname":"啦啦啦","user_avatar":"https://lebolive-1255651273.image.myqcloud.com/static/images/head/sex1.png","user_avatar_frame_source":"","user_gender":"unset","success_rate":"0.00","music_game_user_success_number":"0","music_game_user_get_number":"0","score":"C","rank":6}]
         * my_rank : {"user_id":"397","user_nickname":"阿勒泰的小丁","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/static/sex1.png","user_avatar_frame_source":"","user_gender":"male","success_rate":"100.00","music_game_user_success_number":"2","music_game_user_get_number":"2","score":"B","rank":4}
         * team_id :
         * team_user_number :
         */

        private MyRankBean my_rank;
        private String team_id;
        private String team_user_number;
        private List<GameUserBean> game_user;
        private ShareBean share;

        public ShareBean getShare() {
            return share;
        }

        public void setShare(ShareBean share) {
            this.share = share;
        }

        public MyRankBean getMy_rank() {
            return my_rank;
        }

        public void setMy_rank(MyRankBean my_rank) {
            this.my_rank = my_rank;
        }

        public String getTeam_id() {
            return team_id;
        }

        public void setTeam_id(String team_id) {
            this.team_id = team_id;
        }

        public String getTeam_user_number() {
            return team_user_number;
        }

        public void setTeam_user_number(String team_user_number) {
            this.team_user_number = team_user_number;
        }

        public List<GameUserBean> getGame_user() {
            return game_user;
        }

        public void setGame_user(List<GameUserBean> game_user) {
            this.game_user = game_user;
        }

        public static class MyRankBean implements Parcelable{
            /**
             * user_id : 397
             * user_nickname : 阿勒泰的小丁
             * user_avatar : https://tiantong-1259630769.image.myqcloud.com/static/sex1.png
             * user_avatar_frame_source :
             * user_gender : male
             * success_rate : 100.00
             * music_game_user_success_number : 2
             * music_game_user_get_number : 2
             * score : B
             * rank : 4
             */

            private String user_id;
            private String user_nickname;
            private HnColorfulNicknameBean user_colorful_nickname;
            private String user_avatar;
            private String user_avatar_frame_source;
            private String user_gender;
            private String success_rate;
            private String music_game_user_success_number;
            private String music_game_user_get_number;
            private String score;
            private int rank;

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

            public String getUser_avatar() {
                return user_avatar;
            }

            public void setUser_avatar(String user_avatar) {
                this.user_avatar = user_avatar;
            }

            public String getUser_avatar_frame_source() {
                return user_avatar_frame_source;
            }

            public void setUser_avatar_frame_source(String user_avatar_frame_source) {
                this.user_avatar_frame_source = user_avatar_frame_source;
            }

            public String getUser_gender() {
                return user_gender;
            }

            public void setUser_gender(String user_gender) {
                this.user_gender = user_gender;
            }

            public String getSuccess_rate() {
                return success_rate;
            }

            public void setSuccess_rate(String success_rate) {
                this.success_rate = success_rate;
            }

            public String getMusic_game_user_success_number() {
                return music_game_user_success_number;
            }

            public void setMusic_game_user_success_number(String music_game_user_success_number) {
                this.music_game_user_success_number = music_game_user_success_number;
            }

            public String getMusic_game_user_get_number() {
                return music_game_user_get_number;
            }

            public void setMusic_game_user_get_number(String music_game_user_get_number) {
                this.music_game_user_get_number = music_game_user_get_number;
            }

            public String getScore() {
                return score;
            }

            public void setScore(String score) {
                this.score = score;
            }

            public int getRank() {
                return rank;
            }

            public void setRank(int rank) {
                this.rank = rank;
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
                dest.writeString(this.user_avatar_frame_source);
                dest.writeString(this.user_gender);
                dest.writeString(this.success_rate);
                dest.writeString(this.music_game_user_success_number);
                dest.writeString(this.music_game_user_get_number);
                dest.writeString(this.score);
                dest.writeInt(this.rank);
            }

            public MyRankBean() {
            }

            protected MyRankBean(Parcel in) {
                this.user_id = in.readString();
                this.user_nickname = in.readString();
                user_colorful_nickname = (HnColorfulNicknameBean) in.readSerializable();
                this.user_avatar = in.readString();
                this.user_avatar_frame_source = in.readString();
                this.user_gender = in.readString();
                this.success_rate = in.readString();
                this.music_game_user_success_number = in.readString();
                this.music_game_user_get_number = in.readString();
                this.score = in.readString();
                this.rank = in.readInt();
            }

            public static final Creator<MyRankBean> CREATOR = new Creator<MyRankBean>() {
                @Override
                public MyRankBean createFromParcel(Parcel source) {
                    return new MyRankBean(source);
                }

                @Override
                public MyRankBean[] newArray(int size) {
                    return new MyRankBean[size];
                }
            };
        }

        public static class GameUserBean {
            /**
             * user_id : 12
             * user_nickname : 小助手
             * user_avatar : https://lebolive-1255651273.image.myqcloud.com/image/2019/07/17/0f2b68172c.jpg
             * user_avatar_frame_source :
             * user_gender : female
             * success_rate : 83.00
             * music_game_user_success_number : 10
             * music_game_user_get_number : 12
             * score : SS
             * rank : 1
             */

            private String user_id;
            private String user_nickname;
            private HnColorfulNicknameBean user_colorful_nickname;
            private String user_avatar;
            private String user_avatar_frame_source;
            private String user_gender;
            private String success_rate;
            private String music_game_user_success_number;
            private String music_game_user_get_number;
            private String score;
            private int rank;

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

            public String getUser_avatar() {
                return user_avatar;
            }

            public void setUser_avatar(String user_avatar) {
                this.user_avatar = user_avatar;
            }

            public String getUser_avatar_frame_source() {
                return user_avatar_frame_source;
            }

            public void setUser_avatar_frame_source(String user_avatar_frame_source) {
                this.user_avatar_frame_source = user_avatar_frame_source;
            }

            public String getUser_gender() {
                return user_gender;
            }

            public void setUser_gender(String user_gender) {
                this.user_gender = user_gender;
            }

            public String getSuccess_rate() {
                return success_rate;
            }

            public void setSuccess_rate(String success_rate) {
                this.success_rate = success_rate;
            }

            public String getMusic_game_user_success_number() {
                return music_game_user_success_number;
            }

            public void setMusic_game_user_success_number(String music_game_user_success_number) {
                this.music_game_user_success_number = music_game_user_success_number;
            }

            public String getMusic_game_user_get_number() {
                return music_game_user_get_number;
            }

            public void setMusic_game_user_get_number(String music_game_user_get_number) {
                this.music_game_user_get_number = music_game_user_get_number;
            }

            public String getScore() {
                return score;
            }

            public void setScore(String score) {
                this.score = score;
            }

            public int getRank() {
                return rank;
            }

            public void setRank(int rank) {
                this.rank = rank;
            }
        }

        public static class ShareBean implements Parcelable {
            private String url;
            private String invite_code;
            private String share_title;
            private String share_image;
            private String share_content;
            private String music_name;
            private String singer_name;
            private List<String> music_question_lyric;

            public String getMusic_name() {
                return music_name;
            }

            public String getShare_image() {
                return share_image;
            }

            public void setShare_image(String share_image) {
                this.share_image = share_image;
            }

            public void setMusic_name(String music_name) {
                this.music_name = music_name;
            }

            public String getSinger_name() {
                return singer_name;
            }

            public void setSinger_name(String singer_name) {
                this.singer_name = singer_name;
            }


            public List<String> getMusic_question_lyric() {
                return music_question_lyric;
            }

            public void setMusic_question_lyric(List<String> music_question_lyric) {
                this.music_question_lyric = music_question_lyric;
            }

            public String getShare_title() {
                return share_title;
            }

            public void setShare_title(String share_title) {
                this.share_title = share_title;
            }

            public String getShare_content() {
                return share_content;
            }

            public void setShare_content(String share_content) {
                this.share_content = share_content;
            }

            public String getUrl() {
                return url;
            }

            public void setUrl(String url) {
                this.url = url;
            }

            public String getInvite_code() {
                return invite_code;
            }

            public void setInvite_code(String invite_code) {
                this.invite_code = invite_code;
            }


            public ShareBean() {
            }


            @Override
            public int describeContents() {
                return 0;
            }

            @Override
            public void writeToParcel(Parcel dest, int flags) {
                dest.writeString(this.url);
                dest.writeString(this.invite_code);
                dest.writeString(this.share_title);
                dest.writeString(this.share_image);
                dest.writeString(this.share_content);
                dest.writeString(this.music_name);
                dest.writeString(this.singer_name);
                dest.writeStringList(this.music_question_lyric);
            }

            protected ShareBean(Parcel in) {
                this.url = in.readString();
                this.invite_code = in.readString();
                this.share_title = in.readString();
                this.share_image = in.readString();
                this.share_content = in.readString();
                this.music_name = in.readString();
                this.singer_name = in.readString();
                this.music_question_lyric = in.createStringArrayList();
            }

            public static final Creator<ShareBean> CREATOR = new Creator<ShareBean>() {
                @Override
                public ShareBean createFromParcel(Parcel source) {
                    return new ShareBean(source);
                }

                @Override
                public ShareBean[] newArray(int size) {
                    return new ShareBean[size];
                }
            };
        }
    }
}
