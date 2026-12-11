package com.reslibrarytwo.model;

import java.util.List;

public class HnCommunityTagsModel extends BaseResponseModel {


    /**
     * d : {"list":[{"short_posts_tag_id":"6","short_posts_tag_text":"新人报道","short_posts_tag_bg_image":"https://tiantong-1259630769.image.myqcloud.com/image/20200811/1597133854835709.png","short_posts_tag_image":"https://tiantong-1259630769.image.myqcloud.com/image/20200810/1597046337115430.png","short_posts_num":"13"}]}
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

        private String healstar_title ;
        private String healstar_content ;

        public String getHealstar_title() {
            return healstar_title;
        }

        public void setHealstar_title(String healstar_title) {
            this.healstar_title = healstar_title;
        }

        public String getHealstar_content() {
            return healstar_content;
        }

        public void setHealstar_content(String healstar_content) {
            this.healstar_content = healstar_content;
        }

        public List<ListBean> getList() {
            return list;
        }

        public void setList(List<ListBean> list) {
            this.list = list;
        }

        public static class ListBean {
            /**
             * short_posts_tag_id : 6
             * short_posts_tag_text : 新人报道
             * short_posts_tag_bg_image : https://tiantong-1259630769.image.myqcloud.com/image/20200811/1597133854835709.png
             * short_posts_tag_image : https://tiantong-1259630769.image.myqcloud.com/image/20200810/1597046337115430.png
             * short_posts_num : 13
             */

            private String short_posts_tag_id;
            private String short_posts_tag_text;
            private String short_posts_tag_bg_image;
            private String short_posts_tag_image;
            private String short_posts_num;

            public String getShort_posts_tag_id() {
                return short_posts_tag_id;
            }

            public void setShort_posts_tag_id(String short_posts_tag_id) {
                this.short_posts_tag_id = short_posts_tag_id;
            }

            public String getShort_posts_tag_text() {
                return short_posts_tag_text;
            }

            public void setShort_posts_tag_text(String short_posts_tag_text) {
                this.short_posts_tag_text = short_posts_tag_text;
            }

            public String getShort_posts_tag_bg_image() {
                return short_posts_tag_bg_image;
            }

            public void setShort_posts_tag_bg_image(String short_posts_tag_bg_image) {
                this.short_posts_tag_bg_image = short_posts_tag_bg_image;
            }

            public String getShort_posts_tag_image() {
                return short_posts_tag_image;
            }

            public void setShort_posts_tag_image(String short_posts_tag_image) {
                this.short_posts_tag_image = short_posts_tag_image;
            }

            public String getShort_posts_num() {
                return short_posts_num;
            }

            public void setShort_posts_num(String short_posts_num) {
                this.short_posts_num = short_posts_num;
            }
        }
    }
}
