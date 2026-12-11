package com.reslibrarytwo.model;

/**
 */

public class HnHomeHaveRedpacketModel extends BaseResponseModel {

    /**
     * d : {"rand_reward_id":"1","rand_reward_name":"测试奖励","rand_reward_title":"快来抢海量金币、绝版装饰","rand_reward_cover":"https://tiantong-1259630769.image.myqcloud.com/image/20191225/1577244414126792.jpg","room_ids":"4"}
     * r : 19.787788391113ms
     */

    private DBean d;

    public DBean getD() {
        return d;
    }

    public void setD(DBean d) {
        this.d = d;
    }


    public static class DBean {
        /**
         * rand_reward_id : 1
         * rand_reward_name : 测试奖励
         * rand_reward_title : 快来抢海量金币、绝版装饰
         * rand_reward_cover : https://tiantong-1259630769.image.myqcloud.com/image/20191225/1577244414126792.jpg
         * room_ids : 4
         */

        private String rand_reward_id;
        private String rand_reward_name;
        private String rand_reward_title;
        private String rand_reward_cover;
        private String room_ids;

        public String getRand_reward_id() {
            return rand_reward_id;
        }

        public void setRand_reward_id(String rand_reward_id) {
            this.rand_reward_id = rand_reward_id;
        }

        public String getRand_reward_name() {
            return rand_reward_name;
        }

        public void setRand_reward_name(String rand_reward_name) {
            this.rand_reward_name = rand_reward_name;
        }

        public String getRand_reward_title() {
            return rand_reward_title;
        }

        public void setRand_reward_title(String rand_reward_title) {
            this.rand_reward_title = rand_reward_title;
        }

        public String getRand_reward_cover() {
            return rand_reward_cover;
        }

        public void setRand_reward_cover(String rand_reward_cover) {
            this.rand_reward_cover = rand_reward_cover;
        }

        public String getRoom_ids() {
            return room_ids;
        }

        public void setRoom_ids(String room_ids) {
            this.room_ids = room_ids;
        }
    }
}
