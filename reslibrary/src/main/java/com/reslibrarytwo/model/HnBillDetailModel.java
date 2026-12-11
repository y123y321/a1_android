package com.reslibrarytwo.model;

import com.chad.library.adapter.base.entity.MultiItemEntity;

import java.util.List;

public class HnBillDetailModel extends BaseResponseModel {

    /**
     * d : {"list":[{"title":"送礼房间：可了了了了3...(ID 88888)","target_type":"room","target_param":"6"},{"title":"送礼用户：双鸭山的阿韦(ID 66752257)","target_type":"profile","target_param":"244"},{"title":"送礼时间 2020-05-20 11:36:19","target_type":"","target_param":""}]}
     * r : 24.907112121582ms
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

        public static class ListBean   {
            /**
             * title : 送礼房间：可了了了了3...(ID 88888)
             * target_type : room
             * target_param : 6
             */
            private String title;
            private String target_type;
            private String target_param;
            private String order_status;

            public String getOrder_status() {
                return order_status;
            }

            public void setOrder_status(String order_status) {
                this.order_status = order_status;
            }


            public String getTitle() {
                return title;
            }

            public void setTitle(String title) {
                this.title = title;
            }

            public String getTarget_type() {
                return target_type;
            }

            public void setTarget_type(String target_type) {
                this.target_type = target_type;
            }

            public String getTarget_param() {
                return target_param;
            }

            public void setTarget_param(String target_param) {
                this.target_param = target_param;
            }
        }
    }
}
