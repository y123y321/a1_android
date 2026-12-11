package com.yuyin.live.room.model;

import com.reslibrarytwo.model.BaseResponseModel;

import java.util.List;

/** Response returned after exchanging fragment collection items. */
public class HnFragmentCollectExchangeModel extends BaseResponseModel {
    private DataBean d;

    public DataBean getD() {
        return d;
    }

    public static class DataBean {
        private int quantity;
        private List<ResultBean> results;
        private List<PoolBean> pools;

        public int getQuantity() {
            return quantity;
        }

        public List<ResultBean> getResults() {
            return results;
        }

        public List<PoolBean> getPools() {
            return pools;
        }
    }

    public static class ResultBean {
        private long exchange_id;
        private String pool_code;
        private RewardBean reward;

        public long getExchangeId() {
            return exchange_id;
        }

        public String getPoolCode() {
            return pool_code;
        }

        public RewardBean getReward() {
            return reward;
        }
    }

    public static class RewardBean {
        private String type;
        private long reward_id;
        private String name;
        private int number;
        private int days;
        private String icon;
        private double value_coin;

        public String getType() {
            return type;
        }

        public long getRewardId() {
            return reward_id;
        }

        public String getName() {
            return name;
        }

        public int getNumber() {
            return number;
        }

        public int getDays() {
            return days;
        }

        public String getIcon() {
            return icon;
        }

        public double getValueCoin() {
            return value_coin;
        }
    }

    public static class PoolBean {
        private String pool_code;
        private String pool_name;
        private int available_exchange_count;
        private int can_exchange;

        public String getPoolCode() {
            return pool_code;
        }

        public String getPoolName() {
            return pool_name;
        }

        public int getAvailableExchangeCount() {
            return available_exchange_count;
        }

        public int getCanExchange() {
            return can_exchange;
        }
    }
}
