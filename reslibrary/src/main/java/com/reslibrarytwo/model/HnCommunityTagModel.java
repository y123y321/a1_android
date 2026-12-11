package com.reslibrarytwo.model;

import java.util.List;

public class HnCommunityTagModel extends BaseResponseModel {

    /**
     * d : {"list":[{"short_posts_tag_id":"6","short_posts_tag_text":"穿搭小心机","short_posts_tag_bg":"https://tiantong-1259630769.image.myqcloud.com/image/20200729/1596018648185268.jpg"},{"short_posts_tag_id":"5","short_posts_tag_text":"高考加油！！","short_posts_tag_bg":"https://tiantong-1259630769.image.myqcloud.com/image/20200729/1596018648185268.jpg"},{"short_posts_tag_id":"3","short_posts_tag_text":"端午情节","short_posts_tag_bg":"https://tiantong-1259630769.image.myqcloud.com/image/20200729/1596018648185268.jpg"},{"short_posts_tag_id":"2","short_posts_tag_text":"冰凉一夏","short_posts_tag_bg":"https://tiantong-1259630769.image.myqcloud.com/image/20200729/1596018648185268.jpg"},{"short_posts_tag_id":"1","short_posts_tag_text":"周年活动","short_posts_tag_bg":"https://tiantong-1259630769.image.myqcloud.com/image/20200729/1596018648185268.jpg"}]}
     * r : 18.616914749146ms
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

        public static class ListBean {
            /**
             * short_posts_tag_id : 6
             * short_posts_tag_text : 穿搭小心机
             * short_posts_tag_bg : https://tiantong-1259630769.image.myqcloud.com/image/20200729/1596018648185268.jpg
             */

            private String short_posts_tag_id;
            private String short_posts_tag_text;
            private String short_posts_tag_bg;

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

            public String getShort_posts_tag_bg() {
                return short_posts_tag_bg;
            }

            public void setShort_posts_tag_bg(String short_posts_tag_bg) {
                this.short_posts_tag_bg = short_posts_tag_bg;
            }
        }
    }
}
