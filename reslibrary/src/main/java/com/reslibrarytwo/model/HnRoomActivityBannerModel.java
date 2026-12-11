package com.reslibrarytwo.model;

import java.util.List;

/**
 */

public class HnRoomActivityBannerModel extends BaseResponseModel {


    /**
     * d : {"list":[{"activity_id":"1","activity_name":"集锦鼠，金币头饰领不停","activity_icon":"https://cskj-1257854899.image.myqcloud.com/image/20191220/1576834379996075.png","activity_target_category_id":"1","activity_target_info":"https://h5.dev.tiantongkeji.cn/activity/saveGoods/1/17"}]}
     * r : 16.122817993164ms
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
             * activity_id : 1
             * activity_name : 集锦鼠，金币头饰领不停
             * activity_icon : https://cskj-1257854899.image.myqcloud.com/image/20191220/1576834379996075.png
             * activity_target_category_id : 1
             * activity_target_info : https://h5.dev.tiantongkeji.cn/activity/saveGoods/1/17
             */

            private String activity_id;
            private String activity_name;
            private String activity_icon;
            private String activity_target_category_id;
            private String activity_target_info;
            private String share_flg;

            public String getShare_flg() {
                return share_flg;
            }

            public void setShare_flg(String share_flg) {
                this.share_flg = share_flg;
            }

            public String getActivity_id() {
                return activity_id;
            }

            public void setActivity_id(String activity_id) {
                this.activity_id = activity_id;
            }

            public String getActivity_name() {
                return activity_name;
            }

            public void setActivity_name(String activity_name) {
                this.activity_name = activity_name;
            }

            public String getActivity_icon() {
                return activity_icon;
            }

            public void setActivity_icon(String activity_icon) {
                this.activity_icon = activity_icon;
            }

            public String getActivity_target_category_id() {
                return activity_target_category_id;
            }

            public void setActivity_target_category_id(String activity_target_category_id) {
                this.activity_target_category_id = activity_target_category_id;
            }

            public String getActivity_target_info() {
                return activity_target_info;
            }

            public void setActivity_target_info(String activity_target_info) {
                this.activity_target_info = activity_target_info;
            }
        }
    }
}
