package com.reslibrarytwo.model;

import java.util.List;

public class HnMallPersonalityListModel extends BaseResponseModel {


    /**
     * d : {"list":[{"title_name":"爵位获得","subtitle_name":"","category":"nobility_list","item":[{"nobility_name_subtitle":"骑士爵位获得","ornament_id":"4","ornament_name":"狐狸","ornament_static_img":"https://tiantong-1259630769.image.myqcloud.com/image/20191104/1572835534313350.png","ornament_source":"https://tiantong-1259630769.image.myqcloud.com/file/20191101/1572603745154446.png","ornament_effective_day":"-1","ornament_sale_coin":"599","ornament_9patch":"","ornament_category":"avatar_frame","ornament_sale_score":"0","ornament_buy_category":"nobility","bobble_gif_list":{}}]},{"title_name":"商城头饰","subtitle_name":"","category":"coin_list","item":[{"ornament_id":"10","ornament_name":"魔法","ornament_static_img":"https://tiantong-1259630769.image.myqcloud.com/image/20191104/1572835605635184.png","ornament_source":"https://tiantong-1259630769.image.myqcloud.com/file/20191101/1572603842844801.png","ornament_effective_day":"7","ornament_sale_coin":"299","ornament_9patch":"","ornament_category":"avatar_frame","ornament_sale_score":"0","ornament_buy_category":"coin","bobble_gif_list":{}}]},{"title_name":"官方活动","subtitle_name":"进行中","item":[{"activity_ornament_subtitle":"魅力之厅","activity_target_info":"https://h5.dev.tiantongkeji.cn/activity/roomBattle/4/0/63","ornament_id":"3","ornament_name":"兔子","ornament_static_img":"https://tiantong-1259630769.image.myqcloud.com/image/20191104/1572835525734650.png","ornament_source":"https://tiantong-1259630769.image.myqcloud.com/file/20191101/1572603737216682.png","ornament_effective_day":"-1","ornament_sale_coin":"599","ornament_9patch":"","ornament_category":"avatar_frame","ornament_sale_score":"0","ornament_buy_category":"activity","bobble_gif_list":{}}]},{"title_name":"","subtitle_name":"已结束","item":[{"activity_ornament_subtitle":"魅力之厅","activity_target_info":"https://h5.dev.tiantongkeji.cn/activity/roomBattle/4/0/63","ornament_id":"3","ornament_name":"兔子","ornament_static_img":"https://tiantong-1259630769.image.myqcloud.com/image/20191104/1572835525734650.png","ornament_source":"https://tiantong-1259630769.image.myqcloud.com/file/20191101/1572603737216682.png","ornament_effective_day":"-1","ornament_sale_coin":"599","ornament_9patch":"","ornament_category":"avatar_frame","ornament_sale_score":"0","ornament_buy_category":"activity","bobble_gif_list":{}}]}]}
     * r : 23.181915283203ms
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
             * title_name : 爵位获得
             * subtitle_name :
             * category : nobility_list
             * item : [{"nobility_name_subtitle":"骑士爵位获得","ornament_id":"4","ornament_name":"狐狸","ornament_static_img":"https://tiantong-1259630769.image.myqcloud.com/image/20191104/1572835534313350.png","ornament_source":"https://tiantong-1259630769.image.myqcloud.com/file/20191101/1572603745154446.png","ornament_effective_day":"-1","ornament_sale_coin":"599","ornament_9patch":"","ornament_category":"avatar_frame","ornament_sale_score":"0","ornament_buy_category":"nobility","bobble_gif_list":{}}]
             */

            private String title_name;
            private String subtitle_name;
            private String category;
            private List<HnMallListModel.DBean.ListBean> item;

            public String getTitle_name() {
                return title_name;
            }

            public void setTitle_name(String title_name) {
                this.title_name = title_name;
            }

            public String getSubtitle_name() {
                return subtitle_name;
            }

            public void setSubtitle_name(String subtitle_name) {
                this.subtitle_name = subtitle_name;
            }

            public String getCategory() {
                return category;
            }

            public void setCategory(String category) {
                this.category = category;
            }

            public List<HnMallListModel.DBean.ListBean> getItem() {
                return item;
            }

            public void setItem(List<HnMallListModel.DBean.ListBean> item) {
                this.item = item;
            }

        }
    }
}
