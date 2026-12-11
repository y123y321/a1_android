package com.reslibrarytwo.model;

import java.util.List;

public class HnSkillSayHiModel extends BaseResponseModel {


    /**
     * d : {"male_list":[{"say_hi_id":"1","content":"你好啊","category":"0","voice_duration":"0","status":"0"}],"female_list":[{"say_hi_id":"1","content":"你好啊","category":"0","voice_duration":"0","status":"0"}]}
     */

    private DBean d;

    public DBean getD() {
        return d;
    }

    public void setD(DBean d) {
        this.d = d;
    }

    public static class DBean {
        private List<ListBean> male_list;
        private List<ListBean> female_list;

        private String auto_chat_up_flg;

        public String getAuto_chat_up_flg() {
            return auto_chat_up_flg;
        }

        public void setAuto_chat_up_flg(String auto_chat_up_flg) {
            this.auto_chat_up_flg = auto_chat_up_flg;
        }

        public List<ListBean> getMale_list() {
            return male_list;
        }

        public void setMale_list(List<ListBean> male_list) {
            this.male_list = male_list;
        }

        public List<ListBean> getFemale_list() {
            return female_list;
        }

        public void setFemale_list(List<ListBean> female_list) {
            this.female_list = female_list;
        }

        public static class ListBean {
            /**
             * say_hi_id : 1
             * content : 你好啊
             * category : 0
             * voice_duration : 0
             * status : 0
             */

            private String say_hi_id;
            private String content;
            private String category;
            private String voice_duration;
            private String status;
            private int id = 1;//0：主色背景  其他：白色
            private boolean isPlaying = false;//是否在播放

            public boolean isPlaying() {
                return isPlaying;
            }

            public void setPlaying(boolean playing) {
                isPlaying = playing;
            }

            public int getId() {
                return id;
            }

            public void setId(int id) {
                this.id = id;
            }

            public String getSay_hi_id() {
                return say_hi_id;
            }

            public void setSay_hi_id(String say_hi_id) {
                this.say_hi_id = say_hi_id;
            }

            public String getContent() {
                return content;
            }

            public void setContent(String content) {
                this.content = content;
            }

            public String getCategory() {
                return category;
            }

            public void setCategory(String category) {
                this.category = category;
            }

            public String getVoice_duration() {
                return voice_duration;
            }

            public void setVoice_duration(String voice_duration) {
                this.voice_duration = voice_duration;
            }

            public String getStatus() {
                return status;
            }

            public void setStatus(String status) {
                this.status = status;
            }
        }
    }
}
