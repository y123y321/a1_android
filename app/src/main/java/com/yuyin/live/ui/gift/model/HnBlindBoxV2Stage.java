package com.yuyin.live.ui.gift.model;

/** 当前阶段和下一阶段共用的保底进度结构。 */
public class HnBlindBoxV2Stage {
    private String stage_no;
    private String stage_name;
    private String current_count;
    private String trigger_count;
    private String remaining_count;
    private String min_reward_value;
    private String max_reward_value;
    private TopReward top_reward;

    public String getStage_no() { return stage_no; }
    public String getStage_name() { return stage_name; }
    public String getCurrent_count() { return current_count; }
    public String getTrigger_count() { return trigger_count; }
    public String getRemaining_count() { return remaining_count; }
    public String getMin_reward_value() { return min_reward_value; }
    public String getMax_reward_value() { return max_reward_value; }
    public TopReward getTop_reward() { return top_reward; }

    public static class TopReward {
        private String reward_id;
        private String reward_name;
        private String reward_logo;
        private String reward_value;
        private String reward_num;
        private String total_value;
        private String pool_type;
        private String stage_no;

        public String getReward_id() { return reward_id; }
        public String getReward_name() { return reward_name; }
        public String getReward_logo() { return reward_logo; }
        public String getReward_value() { return reward_value; }
        public String getReward_num() { return reward_num; }
        public String getTotal_value() { return total_value; }
        public String getPool_type() { return pool_type; }
        public String getStage_no() { return stage_no; }
    }
}
