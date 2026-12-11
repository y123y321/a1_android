package com.reslibrarytwo.model;

import java.util.List;

/**
 */

public class HnIntegralDetailModel extends BaseResponseModel {

    /**
     * d : {"list":[{"score":"-10","remark":"赠送礼物-积分金话筒 x1","create_time":"1573456262"},{"score":"50","remark":"新手任务-累计送礼1000金币","create_time":"1573456262"}]}
     * r : 15.57183265686ms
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
             * score : -10
             * remark : 赠送礼物-积分金话筒 x1
             * create_time : 1573456262
             */

            private String score;
            private String remark;
            private String create_time;

            public String getScore() {
                return score;
            }

            public void setScore(String score) {
                this.score = score;
            }

            public String getRemark() {
                return remark;
            }

            public void setRemark(String remark) {
                this.remark = remark;
            }

            public String getCreate_time() {
                return create_time;
            }

            public void setCreate_time(String create_time) {
                this.create_time = create_time;
            }
        }
    }
}
