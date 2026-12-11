package com.reslibrarytwo.model;

import com.reslibrarytwo.bean.HnCallVoiceBean;

public class HnCallUserModel extends BaseResponseModel {

    /**
     * d : {"call_id":"2","sender_match_user":{"user_id":"18","user_name":"18","user_avatar":"https://lebolive-1255651273.image.myqcloud.com/image/2019/05/21/1558404577974.png","user_gender":"female"},"recipient_match_user":{"user_id":"14","user_name":"14","user_avatar":"https://c-ssl.duitang.com/uploads/item/201912/19/20191219191743_hvyyu.gif","user_gender":"female"},"remind":"为了维护良好的绿色交友平台，严禁挑逗、性暗示"}
     * r : 1477.8089523315ms
     */

    private HnCallVoiceBean d;

    public HnCallVoiceBean getD() {
        return d;
    }

    public void setD(HnCallVoiceBean d) {
        this.d = d;
    }

}
