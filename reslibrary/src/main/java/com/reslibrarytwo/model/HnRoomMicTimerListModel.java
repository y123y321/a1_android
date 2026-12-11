package com.reslibrarytwo.model;

import java.util.List;

/**
 */

public class HnRoomMicTimerListModel extends BaseResponseModel {

    /**
     * d : {"count_down_list":[{"duration":30,"title":"30秒"}]}
     */

    private DBean d;

    public DBean getD() {
        return d;
    }

    public void setD(DBean d) {
        this.d = d;
    }

    public static class DBean {
        private List<CountDownListBean> count_down_list;

        public List<CountDownListBean> getCount_down_list() {
            return count_down_list;
        }

        public void setCount_down_list(List<CountDownListBean> count_down_list) {
            this.count_down_list = count_down_list;
        }

        public static class CountDownListBean {
            /**
             * duration : 30
             * title : 30秒
             */

            private int duration;
            private String title;

            public int getDuration() {
                return duration;
            }

            public void setDuration(int duration) {
                this.duration = duration;
            }

            public String getTitle() {
                return title;
            }

            public void setTitle(String title) {
                this.title = title;
            }
        }
    }
}
