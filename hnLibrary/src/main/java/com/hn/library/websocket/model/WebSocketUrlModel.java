package com.hn.library.websocket.model;

import com.reslibrarytwo.model.BaseResponseModel;

public class WebSocketUrlModel extends BaseResponseModel {


    /**
     * d : {"url":"ws://ws.dev.tiantongkeji.cn:8282?token=d5d554b9c2dd2fcc3fb18782c6d8f9c4&uid=1161"}
     * r : 580.38902282715ms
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
         * url : ws://ws.dev.tiantongkeji.cn:8282?token=d5d554b9c2dd2fcc3fb18782c6d8f9c4&uid=1161
         */

        private String url;

        public String getUrl() {
            return url;
        }

        public void setUrl(String url) {
            this.url = url;
        }
    }
}
