package com.reslibrarytwo.model;

import java.util.List;

/**
 * 首页直播房分类
 */
public class HnLiveRoomCategoryModel extends BaseResponseModel {


    /**
     * d : {"list":[{"id":"-1","name":"热门"},{"id":"0","name":"萌新"},{"id":"1","name":"聊天"},{"id":"2","name":"音乐"},{"id":"3","name":"情感"},{"id":"4","name":"111"}]}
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
             * id : -1
             * name : 热门
             */

            private String category_id;
            private String category_name;

            public String getCategory_id() {
                return category_id;
            }

            public void setCategory_id(String category_id) {
                this.category_id = category_id;
            }

            public String getCategory_name() {
                return category_name;
            }

            public void setCategory_name(String category_name) {
                this.category_name = category_name;
            }
        }
    }
}
