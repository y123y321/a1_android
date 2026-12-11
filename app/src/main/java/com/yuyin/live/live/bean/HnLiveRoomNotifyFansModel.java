package com.yuyin.live.live.bean;

import com.reslibrarytwo.model.BaseResponseModel;

/**
 * 直播间通知粉丝
 */
public class HnLiveRoomNotifyFansModel extends BaseResponseModel {


    /**
     * d : {"msg":"频繁通知，暂时不可通知","seconds":6918}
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
         * msg : 频繁通知，暂时不可通知
         * seconds : 6918
         */

        private String msg;
        private int seconds;

        public String getMsg() {
            return msg;
        }

        public void setMsg(String msg) {
            this.msg = msg;
        }

        public int getSeconds() {
            return seconds;
        }

        public void setSeconds(int seconds) {
            this.seconds = seconds;
        }
    }
}
