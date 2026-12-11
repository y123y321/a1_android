package com.yuyin.live.room.model;

import java.util.List;

/**
 * Fragment collection drop notification sent after a gift transaction.
 * This is an IM payload and is intentionally separate from room system notices.
 */
public class HnFragmentCollectDropMessage {
    private String type;
    private String msg;
    private long time;
    private DataBean data;

    public String getType() {
        return type;
    }

    public String getMsg() {
        return msg;
    }

    public long getTime() {
        return time;
    }

    public DataBean getData() {
        return data;
    }

    public static class DataBean {
        private int activity_id;
        private String activity_code;
        private long event_id;
        private long room_id;
        private long user_id;
        private int drop_count;
        private List<DropBean> drops;
        private List<FragmentBean> fragments;
        private List<PoolBean> pools;

        public int getActivityId() {
            return activity_id;
        }

        public String getActivityCode() {
            return activity_code;
        }

        public long getEventId() {
            return event_id;
        }

        public long getRoomId() {
            return room_id;
        }

        public long getUserId() {
            return user_id;
        }

        public int getDropCount() {
            return drop_count;
        }

        public List<DropBean> getDrops() {
            return drops;
        }

        public List<FragmentBean> getFragments() {
            return fragments;
        }

        public List<PoolBean> getPools() {
            return pools;
        }
    }

    public static class DropBean {
        private long fragment_id;
        private String fragment_code;
        private String fragment_name;
        private String fragment_icon;
        private String fragment_type;
        private String trigger_type;
        private int quantity;

        public long getFragmentId() {
            return fragment_id;
        }

        public String getFragmentCode() {
            return fragment_code;
        }

        public String getFragmentName() {
            return fragment_name;
        }

        public String getFragmentIcon() {
            return fragment_icon;
        }

        public String getFragmentType() {
            return fragment_type;
        }

        public String getTriggerType() {
            return trigger_type;
        }

        public int getQuantity() {
            return quantity;
        }
    }

    public static class FragmentBean {
        private long id;
        private String code;
        private String name;
        private String icon_url;
        private String fragment_type;
        private int quantity;

        public long getId() {
            return id;
        }

        public String getCode() {
            return code;
        }

        public String getName() {
            return name;
        }

        public String getIconUrl() {
            return icon_url;
        }

        public String getFragmentType() {
            return fragment_type;
        }

        public int getQuantity() {
            return quantity;
        }
    }

    public static class PoolBean {
        private long id;
        private String pool_code;
        private String pool_name;
        private String pool_icon;
        private int required_sets;
        private List<RequirementBean> requirements;
        private int can_exchange;
        private Integer available_exchange_count;
        private List<RewardBean> rewards;

        public long getId() {
            return id;
        }

        public String getPoolCode() {
            return pool_code;
        }

        public String getPoolName() {
            return pool_name;
        }

        public String getPoolIcon() {
            return pool_icon;
        }

        public int getRequiredSets() {
            return required_sets;
        }

        public List<RequirementBean> getRequirements() {
            return requirements;
        }

        public int getCanExchange() {
            return can_exchange;
        }

        public void setCanExchange(int canExchange) {
            this.can_exchange = canExchange;
        }

        public Integer getAvailableExchangeCount() {
            return available_exchange_count;
        }

        public void setAvailableExchangeCount(Integer availableExchangeCount) {
            this.available_exchange_count = availableExchangeCount;
        }

        public List<RewardBean> getRewards() {
            return rewards;
        }
    }

    public static class RequirementBean {
        private long prop_id;
        private String code;
        private String name;
        private String icon_url;
        private int required_number;
        private int quantity;

        public long getPropId() {
            return prop_id;
        }

        public String getCode() {
            return code;
        }

        public String getName() {
            return name;
        }

        public String getIconUrl() {
            return icon_url;
        }

        public int getRequiredNumber() {
            return required_number;
        }

        public int getQuantity() {
            return quantity;
        }
    }

    public static class RewardBean {
        private String reward_type;
        private long reward_id;
        private long gift_id;
        private long ornament_id;
        private String prop_code;
        private String reward_name;
        private int reward_number;
        private int reward_days;
        private String reward_icon;
        private int probability_bp;
        private double value_coin;

        public String getRewardType() {
            return reward_type;
        }

        public long getRewardId() {
            return reward_id;
        }

        public long getGiftId() {
            return gift_id;
        }

        public long getOrnamentId() {
            return ornament_id;
        }

        public String getPropCode() {
            return prop_code;
        }

        public String getRewardName() {
            return reward_name;
        }

        public int getRewardNumber() {
            return reward_number;
        }

        public int getRewardDays() {
            return reward_days;
        }

        public String getRewardIcon() {
            return reward_icon;
        }

        public int getProbabilityBp() {
            return probability_bp;
        }

        public double getValueCoin() {
            return value_coin;
        }
    }
}
