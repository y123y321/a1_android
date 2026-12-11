package com.yuyin.live.model;

import com.reslibrarytwo.model.BaseResponseModel;

import java.util.List;

public class HnMyActivityCenterModel extends BaseResponseModel {


    /**
     * d : {"list":[{"activity_id":"20","activity_name":"玩柚PK大会","activity_icon":"https://tiantong-1259630769.image.myqcloud.com/image/20210124/1611477300688579.png","activity_target_category_id":"1","activity_target_info":"https://show.dev.tiantongkeji.cn/#/pkActivity/432","activity_share_url":"","share_flg":"N","activity_category":"pkActivity","activity_in_list_img":"https://tiantong-1259630769.image.myqcloud.com/image/20210125/1611538286505640.jpg","activity_start_time":"1611312784","activity_end_time":"1613559187"},{"activity_id":"21","activity_name":"恭贺新禧过大年","activity_icon":"https://tiantong-1259630769.image.myqcloud.com/image/20210112/1610452496589473.png","activity_target_category_id":"1","activity_target_info":"https://show.dev.tiantongkeji.cn/#/collectBlessingCard/432","activity_share_url":"","share_flg":"N","activity_category":"collectBlessingCard","activity_in_list_img":"https://tiantong-1259630769.image.myqcloud.com/image/20210118/1610952450921125.jpg","activity_start_time":"1611160380","activity_end_time":"1611907473"},{"activity_id":"19","activity_name":"牛气冲天","activity_icon":"https://tiantong-1259630769.image.myqcloud.com/image/20210126/1611644584273422.png","activity_target_category_id":"1","activity_target_info":"https://show.dev.tiantongkeji.cn/#/liveActivity/432","activity_share_url":"","share_flg":"N","activity_category":"liveActivity","activity_in_list_img":"https://tiantong-1259630769.image.myqcloud.com/image/20210126/1611643648665155.png","activity_start_time":"1611159683","activity_end_time":"1611912083"}]}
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
             * activity_id : 20
             * activity_name : 玩柚PK大会
             * activity_icon : https://tiantong-1259630769.image.myqcloud.com/image/20210124/1611477300688579.png
             * activity_target_category_id : 1
             * activity_target_info : https://show.dev.tiantongkeji.cn/#/pkActivity/432
             * activity_share_url :
             * share_flg : N
             * activity_category : pkActivity
             * activity_in_list_img : https://tiantong-1259630769.image.myqcloud.com/image/20210125/1611538286505640.jpg
             * activity_start_time : 1611312784
             * activity_end_time : 1613559187
             */

            private String activity_id;
            private String activity_name;
            private String activity_icon;
            private String activity_target_category_id;
            private String activity_target_info;
            private String activity_share_url;
            private String share_flg;
            private String activity_category;
            private String activity_in_list_img;
            private String activity_start_time;
            private String activity_end_time;
            private String activity_end_flg;//Y=已结束，N=未结束

            public String getActivity_end_flg() {
                return activity_end_flg;
            }

            public void setActivity_end_flg(String activity_end_flg) {
                this.activity_end_flg = activity_end_flg;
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

            public String getActivity_share_url() {
                return activity_share_url;
            }

            public void setActivity_share_url(String activity_share_url) {
                this.activity_share_url = activity_share_url;
            }

            public String getShare_flg() {
                return share_flg;
            }

            public void setShare_flg(String share_flg) {
                this.share_flg = share_flg;
            }

            public String getActivity_category() {
                return activity_category;
            }

            public void setActivity_category(String activity_category) {
                this.activity_category = activity_category;
            }

            public String getActivity_in_list_img() {
                return activity_in_list_img;
            }

            public void setActivity_in_list_img(String activity_in_list_img) {
                this.activity_in_list_img = activity_in_list_img;
            }

            public String getActivity_start_time() {
                return activity_start_time;
            }

            public void setActivity_start_time(String activity_start_time) {
                this.activity_start_time = activity_start_time;
            }

            public String getActivity_end_time() {
                return activity_end_time;
            }

            public void setActivity_end_time(String activity_end_time) {
                this.activity_end_time = activity_end_time;
            }
        }
    }
}
