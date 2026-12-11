package com.yuyin.live.ui.gift.model;

import com.reslibrarytwo.model.BaseResponseModel;

public class HnBlindBoxV2DetailModel extends BaseResponseModel {

    private DBean d;

    public DBean getD() {
        return d;
    }

    public void setD(DBean d) {
        this.d = d;
    }

    public static class DBean {
        private String draw_cost;
        private String rule_url;
        private String rule_image_url;
        private String pool_type;
        private String newbie_remaining;
        private String public_round_no;
        private String public_remaining;
        private String user_public_draw_count;
        private String guarantee_remaining;
        private HnBlindBoxV2Stage guarantee;
        private HnBlindBoxV2Stage next_stage;
        private HnBlindBoxV2Stage.TopReward top_reward;
        private String total_public_cost;
        private String total_public_reward_value;

        public String getDraw_cost() {
            return draw_cost;
        }

        public String getRule_url() { return rule_url; }
        public String getRule_image_url() { return rule_image_url; }
        public HnBlindBoxV2Stage getGuarantee() { return guarantee; }
        public HnBlindBoxV2Stage getNext_stage() { return next_stage; }
        public HnBlindBoxV2Stage.TopReward getTop_reward() { return top_reward; }

        public String getPool_type() {
            return pool_type;
        }

        public String getNewbie_remaining() {
            return newbie_remaining;
        }

        public String getPublic_round_no() {
            return public_round_no;
        }

        public String getPublic_remaining() {
            return public_remaining;
        }

        public String getUser_public_draw_count() {
            return user_public_draw_count;
        }

        public String getGuarantee_remaining() {
            return guarantee_remaining;
        }

        public String getTotal_public_cost() {
            return total_public_cost;
        }

        public String getTotal_public_reward_value() {
            return total_public_reward_value;
        }
    }
}
