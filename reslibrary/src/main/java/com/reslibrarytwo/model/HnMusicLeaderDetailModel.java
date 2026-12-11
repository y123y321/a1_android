package com.reslibrarytwo.model;

public class HnMusicLeaderDetailModel extends BaseResponseModel {

    /**
     * d : {"leader_user_nickname":"阿勒泰的小丁","music_question_id":"23","music_name":"甜蜜蜜","music_original_singer":"邓丽君","music_question_lyric":"甜蜜蜜你笑得甜蜜蜜\n好像花儿开在春风里 开在春风里","music_lead_id":"20","music_lead_source":"https://tiantong-1259630769.file.myqcloud.com/voice/2020/08/26/czh_voice_620106867.amr","music_lead_pk_flg":"N","music_lead_use_flg":"Y","music_question_lead_id":"20","music_question_lead_source":"https://tiantong-1259630769.file.myqcloud.com/voice/2020/08/26/czh_voice_620106867.amr","my_status":"leader_success"}
     * r : 19.798994064331ms
     */

    private HnMusicListModel.DBean.ListBean d;

    public HnMusicListModel.DBean.ListBean getD() {
        return d;
    }

    public void setD(HnMusicListModel.DBean.ListBean d) {
        this.d = d;
    }


}
