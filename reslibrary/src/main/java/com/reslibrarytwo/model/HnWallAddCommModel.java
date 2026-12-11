package com.reslibrarytwo.model;

public class HnWallAddCommModel extends BaseResponseModel {

    /**
     * d : {"love_wall_reply_id":"4","user_id":"63","user_nickname":"hhhhh","user_avatar":"http://thirdwx.qlogo.cn/mmopen/vi_32/XN5JWV1ScFoSgrVLRTicVFaM233UtlRNtSRMsfER9S6RUO3x5I3N2QpbjJqUQGfribp14qpjxEyMoTxkMrjqPovQ/132","user_rich_level":"54","user_charm_level":"56","love_wal_reply_content":"你好呀啊啊","at_user_id":"","at_user_nickname":"","love_wall_reply_create_time":"1590203469","user_nobility_source":"https://tiantong-1259630769.image.myqcloud.com/image/20200514/1589448844501888.png","user_frame_source":"https://tiantong-1259630769.image.myqcloud.com/file/20200520/1589942845391940.png","last_user_id":"0","last_user_nickname":""}
     * r : 277.6038646698ms
     */

    private HnConfessionWallCommentModel.DBean.ListBean d;
    private String r;

    public HnConfessionWallCommentModel.DBean.ListBean getD() {
        return d;
    }

    public void setD(HnConfessionWallCommentModel.DBean.ListBean d) {
        this.d = d;
    }

    public String getR() {
        return r;
    }

    public void setR(String r) {
        this.r = r;
    }

}
