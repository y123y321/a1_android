package com.reslibrarytwo.model;

import java.util.List;

public class HnSkillFilterModel extends BaseResponseModel {


    /**
     * d : {"price":[{"min":6,"max":10},{"min":11,"max":15},{"min":16,"max":30},{"min":30,"max":0}]}
     * r : 14.579057693481ms
     */

    private DBean d;

    public DBean getD() {
        return d;
    }

    public void setD(DBean d) {
        this.d = d;
    }

    public static class DBean {
        private List<PriceBean> price;

        public List<PriceBean> getPrice() {
            return price;
        }

        public void setPrice(List<PriceBean> price) {
            this.price = price;
        }

        public static class PriceBean {
            public PriceBean(int min, int max) {
                this.min = min;
                this.max = max;
            }
            public PriceBean() {
            }
            /**
             * min : 6
             * max : 10
             */

            private int min;
            private int max;
            private boolean isCheck;

            public boolean isCheck() {
                return isCheck;
            }

            public void setCheck(boolean check) {
                isCheck = check;
            }

            public int getMin() {
                return min;
            }

            public void setMin(int min) {
                this.min = min;
            }

            public int getMax() {
                return max;
            }

            public void setMax(int max) {
                this.max = max;
            }
        }
    }
}
