package com.reslibrarytwo.model;

/**
 * 更新用户留声机
 */
public class HnUpdatePhonographModel extends BaseResponseModel {

    /***
     *
     *   "c": 10004,
     *   "m": "您已经提交过啦，请耐心等待审核通过~",
     *   "n": "/v2/user/user/updatePhonograph",
     *   "d": {},
     *   "t": "1639390239"
     */
    private HnUpdatePhonographModel.DBean d;

    public HnUpdatePhonographModel.DBean getD() {
        return d;
    }

    public void setD(HnUpdatePhonographModel.DBean d) {
        this.d = d;
    }

    public static class DBean {

    }
}
