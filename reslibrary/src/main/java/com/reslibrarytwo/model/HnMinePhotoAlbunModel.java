package com.reslibrarytwo.model;

import java.util.List;

/**
 */

public class HnMinePhotoAlbunModel extends BaseResponseModel {

    /**
     * d : {"list":[{"user_image_id":"1","user_image_url":"http://b.hiphotos.baidu.com/image/pic/item/908fa0ec08fa513db777cf78376d55fbb3fbd9b3.jpg","user_image_check_flg":"C","user_image_check_remark":""}]}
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
        private String user_intro;
        private String user_voice_intro;
        private String user_voice_intro_duration;

        public String getUser_voice_intro_duration() {
            return user_voice_intro_duration;
        }

        public void setUser_voice_intro_duration(String user_voice_intro_duration) {
            this.user_voice_intro_duration = user_voice_intro_duration;
        }

        public String getUser_voice_intro() {
            return user_voice_intro;
        }

        public void setUser_voice_intro(String user_voice_intro) {
            this.user_voice_intro = user_voice_intro;
        }

        public String getUser_intro() {
            return user_intro;
        }

        public void setUser_intro(String user_intro) {
            this.user_intro = user_intro;
        }

        public List<ListBean> getList() {
            return list;
        }

        public void setList(List<ListBean> list) {
            this.list = list;
        }

        public static class ListBean {
            public ListBean() {

            }

            public ListBean(String user_image_id) {
                this.user_image_id = user_image_id;
            }

            public ListBean(String user_image_id, String user_image_url, String user_image_check_flg, boolean select) {
                this.user_image_id = user_image_id;
                this.user_image_url = user_image_url;
                this.user_image_check_flg = user_image_check_flg;
                this.select = select;
            }

            /**
             * user_image_id : 1
             * user_image_url : http://b.hiphotos.baidu.com/image/pic/item/908fa0ec08fa513db777cf78376d55fbb3fbd9b3.jpg
             * user_image_check_flg : C
             * user_image_check_remark :
             */

            private String user_image_id;
            private String user_image_url;
            private String user_image_check_flg;
            private String user_image_check_remark;
            private boolean select = false;

            public boolean isSelect() {
                return select;
            }

            public void setSelect(boolean select) {
                this.select = select;
            }

            public String getUser_image_id() {
                return user_image_id;
            }

            public void setUser_image_id(String user_image_id) {
                this.user_image_id = user_image_id;
            }

            public String getUser_image_url() {
                return user_image_url;
            }

            public void setUser_image_url(String user_image_url) {
                this.user_image_url = user_image_url;
            }

            public String getUser_image_check_flg() {
                return user_image_check_flg;
            }

            public void setUser_image_check_flg(String user_image_check_flg) {
                this.user_image_check_flg = user_image_check_flg;
            }

            public String getUser_image_check_remark() {
                return user_image_check_remark;
            }

            public void setUser_image_check_remark(String user_image_check_remark) {
                this.user_image_check_remark = user_image_check_remark;
            }
        }
    }
}
