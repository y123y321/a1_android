package com.reslibrarytwo.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;

import java.util.List;

/**
 */

public class HnSkillAllCateModel extends BaseResponseModel {


    /**
     * d : {"list":[{"skill_id":"5","skill_name":"和平精英","skill_icon_v2":"","skill_icon_v3":"","skill_slogan":"","skill_index_position":"0","skill_text_color":"0","skill_detail_img":"","skill_detail_bg_color":"","skill_text_detail":"","skill_tags":"","skill_image_required_flg":""},{"skill_id":"6","skill_name":"QQ飞车手游","skill_icon_v2":"","skill_icon_v3":"","skill_slogan":"","skill_index_position":"2","skill_text_color":"0","skill_detail_img":"","skill_detail_bg_color":"","skill_text_detail":"","skill_tags":"","skill_image_required_flg":""},{"skill_id":"15","skill_name":"抢战王者","skill_icon_v2":"","skill_icon_v3":"","skill_slogan":"","skill_index_position":"0","skill_text_color":"0","skill_detail_img":"","skill_detail_bg_color":"","skill_text_detail":"","skill_tags":"","skill_image_required_flg":""},{"skill_id":"3","skill_name":"娱乐","skill_icon_v2":"","skill_icon_v3":"","skill_slogan":"","skill_index_position":"0","skill_text_color":"0","skill_detail_img":"","skill_detail_bg_color":"","skill_text_detail":"","skill_tags":"","skill_image_required_flg":""},{"skill_id":"8","skill_name":"小闹钟","skill_icon_v2":"","skill_icon_v3":"","skill_slogan":"","skill_index_position":"0","skill_text_color":"0","skill_detail_img":"","skill_detail_bg_color":"","skill_text_detail":"","skill_tags":"","skill_image_required_flg":""},{"skill_id":"13","skill_name":"绝地求生","skill_icon_v2":"","skill_icon_v3":"","skill_slogan":"","skill_index_position":"0","skill_text_color":"0","skill_detail_img":"","skill_detail_bg_color":"","skill_text_detail":"","skill_tags":"","skill_image_required_flg":""},{"skill_id":"17","skill_name":"绝地求生","skill_icon_v2":"","skill_icon_v3":"","skill_slogan":"","skill_index_position":"0","skill_text_color":"0","skill_detail_img":"","skill_detail_bg_color":"","skill_text_detail":"","skill_tags":"","skill_image_required_flg":""},{"skill_id":"1","skill_name":"手游","skill_icon_v2":"","skill_icon_v3":"","skill_slogan":"","skill_index_position":"0","skill_text_color":"0","skill_detail_img":"","skill_detail_bg_color":"","skill_text_detail":"","skill_tags":"","skill_image_required_flg":""},{"skill_id":"7","skill_name":"语音聊天","skill_icon_v2":"","skill_icon_v3":"","skill_slogan":"","skill_index_position":"0","skill_text_color":"0","skill_detail_img":"","skill_detail_bg_color":"","skill_text_detail":"","skill_tags":"","skill_image_required_flg":""},{"skill_id":"16","skill_name":"英雄联盟","skill_icon_v2":"","skill_icon_v3":"","skill_slogan":"","skill_index_position":"0","skill_text_color":"0","skill_detail_img":"","skill_detail_bg_color":"","skill_text_detail":"","skill_tags":"","skill_image_required_flg":""},{"skill_id":"10","skill_name":"情感树洞","skill_icon_v2":"","skill_icon_v3":"","skill_slogan":"","skill_index_position":"4","skill_text_color":"0","skill_detail_img":"","skill_detail_bg_color":"","skill_text_detail":"","skill_tags":"","skill_image_required_flg":""},{"skill_id":"14","skill_name":"端游","skill_icon_v2":"","skill_icon_v3":"","skill_slogan":"","skill_index_position":"0","skill_text_color":"0","skill_detail_img":"","skill_detail_bg_color":"","skill_text_detail":"","skill_tags":"","skill_image_required_flg":""},{"skill_id":"18","skill_name":"云顶之弈","skill_icon_v2":"","skill_icon_v3":"","skill_slogan":"","skill_index_position":"0","skill_text_color":"0","skill_detail_img":"","skill_detail_bg_color":"","skill_text_detail":"","skill_tags":"","skill_image_required_flg":""},{"skill_id":"19","skill_name":"使命召唤:战区","skill_icon_v2":"","skill_icon_v3":"","skill_slogan":"","skill_index_position":"0","skill_text_color":"0","skill_detail_img":"","skill_detail_bg_color":"","skill_text_detail":"","skill_tags":"","skill_image_required_flg":""},{"skill_id":"11","skill_name":"图片设计","skill_icon_v2":"","skill_icon_v3":"","skill_slogan":"","skill_index_position":"0","skill_text_color":"0","skill_detail_img":"","skill_detail_bg_color":"","skill_text_detail":"","skill_tags":"","skill_image_required_flg":""},{"skill_id":"20","skill_name":"小游戏","skill_icon_v2":"","skill_icon_v3":"","skill_slogan":"","skill_index_position":"0","skill_text_color":"0","skill_detail_img":"","skill_detail_bg_color":"","skill_text_detail":"","skill_tags":"","skill_image_required_flg":""},{"skill_id":"25","skill_name":"第五人格","skill_icon_v2":"","skill_icon_v3":"","skill_slogan":"","skill_index_position":"0","skill_text_color":"0","skill_detail_img":"","skill_detail_bg_color":"","skill_text_detail":"","skill_tags":"","skill_image_required_flg":""},{"skill_id":"9","skill_name":"声音鉴定","skill_icon_v2":"","skill_icon_v3":"","skill_slogan":"","skill_index_position":"3","skill_text_color":"0","skill_detail_img":"","skill_detail_bg_color":"","skill_text_detail":"","skill_tags":"","skill_image_required_flg":""},{"skill_id":"21","skill_name":"穿越火线","skill_icon_v2":"","skill_icon_v3":"","skill_slogan":"","skill_index_position":"0","skill_text_color":"0","skill_detail_img":"","skill_detail_bg_color":"","skill_text_detail":"","skill_tags":"","skill_image_required_flg":""},{"skill_id":"22","skill_name":"APEX英雄","skill_icon_v2":"","skill_icon_v3":"","skill_slogan":"","skill_index_position":"0","skill_text_color":"0","skill_detail_img":"","skill_detail_bg_color":"","skill_text_detail":"","skill_tags":"","skill_image_required_flg":""},{"skill_id":"23","skill_name":"DOTA2","skill_icon_v2":"","skill_icon_v3":"","skill_slogan":"","skill_index_position":"0","skill_text_color":"0","skill_detail_img":"","skill_detail_bg_color":"","skill_text_detail":"","skill_tags":"","skill_image_required_flg":""},{"skill_id":"24","skill_name":"逃离塔科夫","skill_icon_v2":"","skill_icon_v3":"","skill_slogan":"","skill_index_position":"0","skill_text_color":"0","skill_detail_img":"","skill_detail_bg_color":"","skill_text_detail":"","skill_tags":"","skill_image_required_flg":""}]}
     * r : 1624.2129802704ms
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
        private String title;
        private String question_url;

        public String getTitle() {
            return title;
        }

        public void setTitle(String title) {
            this.title = title;
        }

        public String getQuestion_url() {
            return question_url;
        }

        public void setQuestion_url(String question_url) {
            this.question_url = question_url;
        }

        public List<ListBean> getList() {
            return list;
        }

        public void setList(List<ListBean> list) {
            this.list = list;
        }

        public static class ListBean implements Parcelable {
            /**
             * skill_id : 5
             * skill_name : 和平精英
             * skill_icon_v2 :
             * skill_icon_v3 :
             * skill_slogan :
             * skill_index_position : 0
             * skill_text_color : 0
             * skill_detail_img :
             * skill_detail_bg_color :
             * skill_text_detail :
             * skill_tags :
             * skill_image_required_flg :
             */

            private String skill_id;
            private String skill_name;
            private String skill_icon_v2;
            private String skill_icon_v3;
            private String skill_slogan;
            private String skill_index_position;
            private String skill_text_color;
            private String skill_detail_img;
            private String skill_detail_bg_color;
            private String skill_text_detail;
            private String skill_tags;
            private String skill_image_required_flg;
            private String certification_flg;
            private String skill_diagram;
            private String skill_intro ;

            public String getSkill_intro() {
                return skill_intro;
            }

            public void setSkill_intro(String skill_intro) {
                this.skill_intro = skill_intro;
            }

            public String getSkill_diagram() {
                return skill_diagram;
            }

            public void setSkill_diagram(String skill_diagram) {
                this.skill_diagram = skill_diagram;
            }

            public String getCertification_flg() {
                return certification_flg;
            }

            public void setCertification_flg(String certification_flg) {
                this.certification_flg = certification_flg;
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

            public String getSkill_icon_v2() {
                return skill_icon_v2;
            }

            public void setSkill_icon_v2(String skill_icon_v2) {
                this.skill_icon_v2 = skill_icon_v2;
            }

            public String getSkill_icon_v3() {
                return skill_icon_v3;
            }

            public void setSkill_icon_v3(String skill_icon_v3) {
                this.skill_icon_v3 = skill_icon_v3;
            }

            public String getSkill_slogan() {
                if (!TextUtils.isEmpty(skill_slogan)){
                    if (skill_slogan.contains("**")){
                        skill_slogan = skill_slogan.replace("**","\n");
                    }
                }
                return skill_slogan;
            }

            public void setSkill_slogan(String skill_slogan) {
                this.skill_slogan = skill_slogan;
            }

            public String getSkill_index_position() {
                return skill_index_position;
            }

            public void setSkill_index_position(String skill_index_position) {
                this.skill_index_position = skill_index_position;
            }

            public String getSkill_text_color() {
                return skill_text_color;
            }

            public void setSkill_text_color(String skill_text_color) {
                this.skill_text_color = skill_text_color;
            }

            public String getSkill_detail_img() {
                return skill_detail_img;
            }

            public void setSkill_detail_img(String skill_detail_img) {
                this.skill_detail_img = skill_detail_img;
            }

            public String getSkill_detail_bg_color() {
                return skill_detail_bg_color;
            }

            public void setSkill_detail_bg_color(String skill_detail_bg_color) {
                this.skill_detail_bg_color = skill_detail_bg_color;
            }

            public String getSkill_text_detail() {
                return skill_text_detail;
            }

            public void setSkill_text_detail(String skill_text_detail) {
                this.skill_text_detail = skill_text_detail;
            }

            public String getSkill_tags() {
                return skill_tags;
            }

            public void setSkill_tags(String skill_tags) {
                this.skill_tags = skill_tags;
            }

            public String getSkill_image_required_flg() {
                return skill_image_required_flg;
            }

            public void setSkill_image_required_flg(String skill_image_required_flg) {
                this.skill_image_required_flg = skill_image_required_flg;
            }

            @Override
            public int describeContents() {
                return 0;
            }

            @Override
            public void writeToParcel(Parcel dest, int flags) {
                dest.writeString(this.skill_id);
                dest.writeString(this.skill_name);
                dest.writeString(this.skill_icon_v2);
                dest.writeString(this.skill_icon_v3);
                dest.writeString(this.skill_slogan);
                dest.writeString(this.skill_index_position);
                dest.writeString(this.skill_text_color);
                dest.writeString(this.skill_detail_img);
                dest.writeString(this.skill_detail_bg_color);
                dest.writeString(this.skill_text_detail);
                dest.writeString(this.skill_tags);
                dest.writeString(this.skill_image_required_flg);
                dest.writeString(this.certification_flg);
                dest.writeString(this.skill_diagram);
                dest.writeString(this.skill_intro);
            }

            public ListBean() {
            }

            protected ListBean(Parcel in) {
                this.skill_id = in.readString();
                this.skill_name = in.readString();
                this.skill_icon_v2 = in.readString();
                this.skill_icon_v3 = in.readString();
                this.skill_slogan = in.readString();
                this.skill_index_position = in.readString();
                this.skill_text_color = in.readString();
                this.skill_detail_img = in.readString();
                this.skill_detail_bg_color = in.readString();
                this.skill_text_detail = in.readString();
                this.skill_tags = in.readString();
                this.skill_image_required_flg = in.readString();
                this.certification_flg = in.readString();
                this.skill_diagram = in.readString();
                this.skill_intro = in.readString();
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
