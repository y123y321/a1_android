package com.reslibrarytwo.model;

import java.util.List;

/**
 */

public class HnMallIntegralModel extends BaseResponseModel {


    /**
     * d : {"avatar_frame":[{"ornament_id":"60","ornament_name":"花嫁","ornament_static_img":"https://tiantong-1259630769.image.myqcloud.com/image/20191104/1572835499402386.png","ornament_source":"https://tiantong-1259630769.image.myqcloud.com/file/20191101/1572603715169064.png","ornament_effective_day":"7","ornament_sale_coin":"299","ornament_9patch":"","ornament_category":"avatar_frame","ornament_sale_score":"1000","bobble_gif_list":{}}],"bubble":[{"ornament_id":"62","ornament_name":"原谅帽","ornament_static_img":"https://tiantong-1259630769.image.myqcloud.com/image/20191104/1572865600609060.png","ornament_source":"https://tiantong-1259630769.image.myqcloud.com/file/20191108/1573196104111156@2x.png","ornament_effective_day":"30","ornament_sale_coin":"999","ornament_9patch":"https://tiantong-1259630769.image.myqcloud.com/file/20191104/1572865608186074.png","ornament_category":"bubble","ornament_sale_score":"1000","bobble_gif_list":{"left_top":"https://tiantong-1259630769.image.myqcloud.com/image/20191104/1572865626367516.png","right_top":"","left_bottom":"","right_bottom":"","left_bottom_2":"","right_bottom_2":""}}],"mount":[{"ornament_id":"61","ornament_name":"跑车","ornament_static_img":"https://tiantong-1259630769.image.myqcloud.com/static/mount/car20191021161317.png","ornament_source":"https://tiantong-1259630769.file.myqcloud.com/static/mount/car.svga","ornament_effective_day":"-1","ornament_sale_coin":"0","ornament_9patch":"","ornament_category":"mount","ornament_sale_score":"10000","bobble_gif_list":{}}]}
     * r : 16.534090042114ms
     */

    private DBean d;

    public DBean getD() {
        return d;
    }

    public void setD(DBean d) {
        this.d = d;
    }




    public static class DBean {
        private List<HnMallListModel.DBean.ListBean> avatar_frame;
        private List<HnMallListModel.DBean.ListBean> bubble;
        private List<HnMallListModel.DBean.ListBean> mount;
        private List<HnMallListModel.DBean.ListBean> sound_wave;
        private List<HnMallListModel.DBean.ListBean> entrance_effects;

        public List<HnMallListModel.DBean.ListBean> getAvatar_frame() {
            return avatar_frame;
        }

        public void setAvatar_frame(List<HnMallListModel.DBean.ListBean> avatar_frame) {
            this.avatar_frame = avatar_frame;
        }

        public List<HnMallListModel.DBean.ListBean> getBubble() {
            return bubble;
        }

        public void setBubble(List<HnMallListModel.DBean.ListBean> bubble) {
            this.bubble = bubble;
        }

        public List<HnMallListModel.DBean.ListBean> getMount() {
            return mount;
        }

        public void setMount(List<HnMallListModel.DBean.ListBean> mount) {
            this.mount = mount;
        }

        public List<HnMallListModel.DBean.ListBean> getSound_wave() {
            return sound_wave;
        }

        public void setSound_wave(List<HnMallListModel.DBean.ListBean> sound_wave) {
            this.sound_wave = sound_wave;
        }

        public List<HnMallListModel.DBean.ListBean> getEntrance_effects() {
            return entrance_effects;
        }

        public void setEntrance_effects(List<HnMallListModel.DBean.ListBean> entrance_effects) {
            this.entrance_effects = entrance_effects;
        }
    }
}
