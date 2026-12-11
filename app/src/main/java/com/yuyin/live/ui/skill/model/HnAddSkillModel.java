package com.yuyin.live.ui.skill.model;

import com.reslibrarytwo.model.BaseResponseModel;

public class HnAddSkillModel extends BaseResponseModel {


    /**
     * d : {"title":"","question_url":""}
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
         * title :
         * question_url :
         */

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
    }
}
