package com.reslibrarytwo.model;

import java.util.List;

public class HnHomeSkillFunNewModel extends BaseResponseModel {


    /**
     * d : {"list_1":[{"icon_v2":"https://tiantong-1259630769.image.myqcloud.com/image/20210408/1617863467492504.png","icon_v3":"https://tiantong-1259630769.image.myqcloud.com/image/20210408/1617863472997767.png","title_name":"速配交友","slogan":"遇见更懂你的人","text_color":"1","target_type":"quick_match","page_id":"home_match","position":0,"room_list":[]},{"icon_v2":"https://tiantong-1259630769.image.myqcloud.com/image/20210408/1617889951280429.png","icon_v3":"https://tiantong-1259630769.image.myqcloud.com/image/20210408/1617889997689145.png","title_name":"多人玩柚","slogan":"连麦滴滴","text_color":"0","target_type":"party_room","page_id":"home_recommended_rooms","position":0,"room_list":[]}],"list_2":[{"icon_v2":"https://tiantong-1259630769.image.myqcloud.com/image/20210407/1617800736407973.png","icon_v3":"https://tiantong-1259630769.image.myqcloud.com/image/20210407/1617800740144841.png","title_name":"虚拟恋人","slogan":"不量贩温柔**只为你一人存在","text_color":"0","skill_detail_bg_color":"#B199F8","target_type":"skill_item","target_id":"26","page_id":"index_top_skill_1","position":1},{"icon_v2":"https://tiantong-1259630769.image.myqcloud.com/image/20210409/1617939210636891.png","icon_v3":"https://tiantong-1259630769.image.myqcloud.com/image/20210409/1617939225836198.png","title_name":"倾情语聊","slogan":"用声音**连接你我","text_color":"1","skill_detail_bg_color":"#F8F0C1","target_type":"skill_item","target_id":"27","page_id":"index_top_skill_2","position":2},{"icon_v2":"https://tiantong-1259630769.image.myqcloud.com/image/20210408/1617880068166243.png","icon_v3":"https://tiantong-1259630769.image.myqcloud.com/image/20210408/1617880073448063.png","title_name":"治愈树洞","slogan":"总有人**一直愿意等你","text_color":"0","skill_detail_bg_color":"#80C2BD","target_type":"skill_item","target_id":"28","page_id":"index_top_skill_3","position":3},{"icon_v2":"https://tiantong-1259630769.image.myqcloud.com/image/20210408/1617853443780935.png","icon_v3":"https://tiantong-1259630769.image.myqcloud.com/image/20210408/1617853448506750.png","title_name":"小闹钟","slogan":"梦境中陪伴巡游**醒后感受温柔","text_color":"0","skill_detail_bg_color":"#F1A3CC","target_type":"skill_item","target_id":"29","page_id":"index_top_skill_4","position":4}]}
     */

    private DBean d;

    public DBean getD() {
        return d;
    }

    public void setD(DBean d) {
        this.d = d;
    }

    public static class DBean {
        private List<HnHomeSkillFunModel.DBean.ListBean> list_1;
        private List<HnHomeSkillFunModel.DBean.ListBean> list_2;

        public List<HnHomeSkillFunModel.DBean.ListBean> getList_1() {
            return list_1;
        }

        public void setList_1(List<HnHomeSkillFunModel.DBean.ListBean> list_1) {
            this.list_1 = list_1;
        }

        public List<HnHomeSkillFunModel.DBean.ListBean> getList_2() {
            return list_2;
        }

        public void setList_2(List<HnHomeSkillFunModel.DBean.ListBean> list_2) {
            this.list_2 = list_2;
        }

    }
}
