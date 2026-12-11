package com.reslibrarytwo.model;

import java.util.List;

/**
 */

public class HnDotEaringLogModel extends BaseResponseModel {

    /**
     * d : {"list":[{"dot":"0.45","category_name":"聊天室收礼","create_time":"1561983430"}]}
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
             * dot : 0.45
             * category_name : 聊天室收礼
             * create_time : 1561983430
             */

            private String dot;
            private String cash;
            private String category_id;//'1(提现)', '2(聊天室收礼)', '3(私聊收礼)', '4(动态收礼)', '5(兑换金币)', '6(提现退回)'
            private String category_name;
            private String remark;
            private String create_time;
            private String show_detail_flg;
            private String log_id;
            private boolean expand=false;
            private List<HnBillDetailModel.DBean.ListBean> mDetail;

            public String getShow_detail_flg() {
                return show_detail_flg;
            }

            public void setShow_detail_flg(String show_detail_flg) {
                this.show_detail_flg = show_detail_flg;
            }

            public String getLog_id() {
                return log_id;
            }

            public void setLog_id(String log_id) {
                this.log_id = log_id;
            }

            public boolean isExpand() {
                return expand;
            }

            public void setExpand(boolean expand) {
                this.expand = expand;
            }

            public List<HnBillDetailModel.DBean.ListBean> getmDetail() {
                return mDetail;
            }

            public void setmDetail(List<HnBillDetailModel.DBean.ListBean> mDetail) {
                this.mDetail = mDetail;
            }

            public String getCash() {
                return cash;
            }

            public void setCash(String cash) {
                this.cash = cash;
            }

            public String getRemark() {
                return remark;
            }

            public void setRemark(String remark) {
                this.remark = remark;
            }

            public String getCategory_id() {
                return category_id;
            }

            public void setCategory_id(String category_id) {
                this.category_id = category_id;
            }

            public String getDot() {
                return dot;
            }

            public void setDot(String dot) {
                this.dot = dot;
            }

            public String getCategory_name() {
                return category_name;
            }

            public void setCategory_name(String category_name) {
                this.category_name = category_name;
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
