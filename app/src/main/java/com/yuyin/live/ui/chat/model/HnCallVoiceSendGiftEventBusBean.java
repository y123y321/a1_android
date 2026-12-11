package com.yuyin.live.ui.chat.model;

import com.reslibrarytwo.bean.HnGiftSendSucceccBean;

/**
 * 私聊通话页面送礼
 */
public class HnCallVoiceSendGiftEventBusBean {

    private HnGiftSendSucceccBean hnGiftSendSucceccBean;

    public HnCallVoiceSendGiftEventBusBean() {
    }

    public HnCallVoiceSendGiftEventBusBean(HnGiftSendSucceccBean hnGiftSendSucceccBean) {
        this.hnGiftSendSucceccBean = hnGiftSendSucceccBean;
    }

    public HnGiftSendSucceccBean getHnGiftSendSucceccBean() {
        return hnGiftSendSucceccBean;
    }

    public void setHnGiftSendSucceccBean(HnGiftSendSucceccBean hnGiftSendSucceccBean) {
        this.hnGiftSendSucceccBean = hnGiftSendSucceccBean;
    }
}
