package com.yuyin.live.live.bean.topic;

import java.util.List;

public class HnRoomTopicModel {


    /**
     * d : {"list":[{"room_topic_id":"5","room_topic_content":"曾经什么歌曲让你单曲循环？","selected":"Y"},{"room_topic_id":"4","room_topic_content":"对玩柚房表白并发到动态","selected":"N"},{"room_topic_id":"3","room_topic_content":"用四个字形容你现在的生活","selected":"N"},{"room_topic_id":"2","room_topic_content":"打开窗户对外大喊:\"我先谈恋爱\"！","selected":"N"},{"room_topic_id":"1","room_topic_content":"你和你第一个喜欢的人有什么故事？","selected":"N"}]}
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
             * room_topic_id : 5
             * room_topic_content : 曾经什么歌曲让你单曲循环？
             * selected : Y
             */

            private String room_topic_id;
            private String room_topic_content;
            private String selected;
            private int bgRes=-1;

            public int getBgRes() {
                return bgRes;
            }

            public void setBgRes(int bgRes) {
                this.bgRes = bgRes;
            }

            public String getRoom_topic_id() {
                return room_topic_id;
            }

            public void setRoom_topic_id(String room_topic_id) {
                this.room_topic_id = room_topic_id;
            }

            public String getRoom_topic_content() {
                return room_topic_content;
            }

            public void setRoom_topic_content(String room_topic_content) {
                this.room_topic_content = room_topic_content;
            }

            public String getSelected() {
                return selected;
            }

            public void setSelected(String selected) {
                this.selected = selected;
            }
        }
    }
}
