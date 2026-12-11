package com.yuyin.live.live.bean.topic;

import java.util.List;

public class HnRoomTopicCategoryModel {


    /**
     * d : {"list":[{"room_topic_category_id":"5","room_topic_category_title":"脑筋急转弯"},{"room_topic_category_id":"4","room_topic_category_title":"挑战绕口令"},{"room_topic_category_id":"3","room_topic_category_title":"歌词接龙"},{"room_topic_category_id":"2","room_topic_category_title":"话题辩论"},{"room_topic_category_id":"1","room_topic_category_title":"真心话大冒险"}]}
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
             * room_topic_category_id : 5
             * room_topic_category_title : 脑筋急转弯
             */

            private String room_topic_category_id;
            private String room_topic_category_title;

            public String getRoom_topic_category_id() {
                return room_topic_category_id;
            }

            public void setRoom_topic_category_id(String room_topic_category_id) {
                this.room_topic_category_id = room_topic_category_id;
            }

            public String getRoom_topic_category_title() {
                return room_topic_category_title;
            }

            public void setRoom_topic_category_title(String room_topic_category_title) {
                this.room_topic_category_title = room_topic_category_title;
            }
        }
    }
}
