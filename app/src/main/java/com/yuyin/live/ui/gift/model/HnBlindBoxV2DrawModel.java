package com.yuyin.live.ui.gift.model;

import com.reslibrarytwo.model.BaseResponseModel;

import java.util.List;

public class HnBlindBoxV2DrawModel extends BaseResponseModel {

    private DBean d;

    public DBean getD() {
        return d;
    }

    public void setD(DBean d) {
        this.d = d;
    }

    public static class DBean {
        private String pool_type;
        private String round_no;
        private String reward_id;
        private String reward_name;
        private String reward_logo;
        private String reward_num;
        private String reward_value;
        private String guarantee_triggered;
        private String blind_box_v2_config_id;
        private String display_name;
        private String display_icon;
        private String display_url;
        private String rule_url;
        private String rule_image_url;
        private String scene;
        private String sender_user_id;
        private String recipient_user_id;
        private String user_pool_type;
        private String user_public_draw_count;
        private String guarantee_remaining;
        private HnBlindBoxV2Stage guarantee;
        private HnBlindBoxV2Stage next_stage;
        private HnBlindBoxV2Stage.TopReward top_reward;
        private String user_coin;
        private String diamond_log_id;
        private String knapsack_log_id;
        private String draw_log_id;
        private String event_id;
        private String batch_id;
        private String batch_index;
        private String recipient_room_id;
        private String draw_count;
        private String total_draw_count;
        private String total_cost;

        private String total_reward_value;
        private List<DBean> results;


        public String getTotal_reward_value() {
            return total_reward_value;
        }

        public void setTotal_reward_value(String total_reward_value) {
            this.total_reward_value = total_reward_value;
        }

        public String getPool_type() {
            return pool_type;
        }

        public String getRound_no() {
            return round_no;
        }

        public String getReward_id() {
            return reward_id;
        }

        public String getReward_name() {
            return reward_name;
        }

        public String getReward_logo() {
            return reward_logo;
        }

        public String getReward_num() {
            return reward_num;
        }

        public String getReward_value() {
            return reward_value;
        }

        public String getGuarantee_triggered() {
            return guarantee_triggered;
        }

        public String getBlind_box_v2_config_id() {
            return blind_box_v2_config_id;
        }

        public String getDisplay_name() {
            return display_name;
        }

        public String getDisplay_icon() {
            return display_icon;
        }

        public String getDisplay_url() {
            return display_url;
        }

        public String getRule_url() { return rule_url; }
        public String getRule_image_url() { return rule_image_url; }
        public String getScene() { return scene; }
        public String getSender_user_id() { return sender_user_id; }
        public String getRecipient_user_id() { return recipient_user_id; }
        public HnBlindBoxV2Stage getGuarantee() { return guarantee; }
        public HnBlindBoxV2Stage getNext_stage() { return next_stage; }
        public HnBlindBoxV2Stage.TopReward getTop_reward() { return top_reward; }

        public String getUser_pool_type() {
            return user_pool_type;
        }

        public String getUser_public_draw_count() {
            return user_public_draw_count;
        }

        public String getGuarantee_remaining() {
            return guarantee_remaining;
        }

        public String getUser_coin() {
            return user_coin;
        }

        public String getDiamond_log_id() {
            return diamond_log_id;
        }

        public String getKnapsack_log_id() {
            return knapsack_log_id;
        }

        public String getDraw_log_id() {
            return draw_log_id;
        }

        public String getEvent_id() {
            return event_id;
        }

        public String getBatch_id() { return batch_id; }
        public String getBatch_index() { return batch_index; }
        public String getRecipient_room_id() { return recipient_room_id; }
        public String getDraw_count() { return draw_count; }
        public String getTotal_draw_count() { return total_draw_count; }
        public String getTotal_cost() { return total_cost; }
        public List<DBean> getResults() { return results; }

        /** 单次响应直接返回自身，批量响应取最后一盒的结果作为进度快照。 */
        public DBean getLastResult() {
            return results == null || results.isEmpty() ? this : results.get(results.size() - 1);
        }
    }
}
