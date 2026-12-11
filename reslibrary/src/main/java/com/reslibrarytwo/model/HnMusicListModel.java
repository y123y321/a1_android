package com.reslibrarytwo.model;

import android.os.Parcel;
import android.os.Parcelable;

import java.util.List;

public class HnMusicListModel extends BaseResponseModel {


    /**
     * d : {"list":[{"music_question_lyric":"素胚勾勒出青花笔锋浓转淡\n瓶身描绘的牡丹一如你初妆","music_lead_id":0,"music_name":"青花瓷","music_original_singer":"周杰伦","music_question_id":"1","leader_user_nickname":"周杰伦","my_status":["wait_challenge","wait_leader","challenge_success","leader_success","challenge_failed","leader_failed","leader_check","leader_over"]},{"music_question_lyric":"天青色等烟雨 而我在等你\n炊烟袅袅升起 隔江千万里","music_lead_id":0,"music_name":"青花瓷","music_original_singer":"周杰伦","music_question_id":"1","leader_user_nickname":"周杰伦","my_status":["wait_challenge","wait_leader","challenge_success","leader_success","challenge_failed","leader_failed","leader_check","leader_over"]},{"music_question_lyric":"色白花青的锦鲤跃然于碗底\n临摹宋体落款时却惦记着你","music_lead_id":0,"music_name":"青花瓷","music_original_singer":"周杰伦","music_question_id":"1","leader_user_nickname":"周杰伦","my_status":["wait_challenge","wait_leader","challenge_success","leader_success","challenge_failed","leader_failed","leader_check","leader_over"]}]}
     * r : 16.381978988647ms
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

        public static class ListBean implements Parcelable {
            /**
             * music_question_lyric : 素胚勾勒出青花笔锋浓转淡
             瓶身描绘的牡丹一如你初妆
             * music_lead_id : 0
             * music_name : 青花瓷
             * music_original_singer : 周杰伦
             * music_question_id : 1
             * leader_user_nickname : 周杰伦
             * my_status : ["wait_challenge","wait_leader","challenge_success","leader_success","challenge_failed","leader_failed","leader_check","leader_over"]
             */

            private String music_question_lyric;
            private int music_lead_id;
            private String music_name;
            private String music_original_singer;
            private String music_question_id;
            private String leader_user_nickname;
            private String my_status;
            private String music_lead_source;

            public String getMusic_lead_source() {
                return music_lead_source;
            }

            public void setMusic_lead_source(String music_lead_source) {
                this.music_lead_source = music_lead_source;
            }

            public String getMusic_question_lyric() {
                return music_question_lyric;
            }

            public void setMusic_question_lyric(String music_question_lyric) {
                this.music_question_lyric = music_question_lyric;
            }

            public int getMusic_lead_id() {
                return music_lead_id;
            }

            public void setMusic_lead_id(int music_lead_id) {
                this.music_lead_id = music_lead_id;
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

            public String getMusic_question_id() {
                return music_question_id;
            }

            public void setMusic_question_id(String music_question_id) {
                this.music_question_id = music_question_id;
            }

            public String getLeader_user_nickname() {
                return leader_user_nickname;
            }

            public void setLeader_user_nickname(String leader_user_nickname) {
                this.leader_user_nickname = leader_user_nickname;
            }

            public String getMy_status() {
                return my_status;
            }

            public void setMy_status(String my_status) {
                this.my_status = my_status;
            }

            @Override
            public int describeContents() {
                return 0;
            }

            @Override
            public void writeToParcel(Parcel dest, int flags) {
                dest.writeString(this.music_question_lyric);
                dest.writeInt(this.music_lead_id);
                dest.writeString(this.music_name);
                dest.writeString(this.music_original_singer);
                dest.writeString(this.music_question_id);
                dest.writeString(this.leader_user_nickname);
                dest.writeString(this.my_status);
                dest.writeString(this.music_lead_source);
            }

            public ListBean() {
            }

            protected ListBean(Parcel in) {
                this.music_question_lyric = in.readString();
                this.music_lead_id = in.readInt();
                this.music_name = in.readString();
                this.music_original_singer = in.readString();
                this.music_question_id = in.readString();
                this.leader_user_nickname = in.readString();
                this.my_status = in.readString();
                this.music_lead_source = in.readString();
            }

            public static final Creator<ListBean> CREATOR = new Creator<ListBean>() {
                @Override
                public ListBean createFromParcel(Parcel source) {
                    return new ListBean(source);
                }

                @Override
                public ListBean[] newArray(int size) {
                    return new ListBean[size];
                }
            };
        }
    }
}
