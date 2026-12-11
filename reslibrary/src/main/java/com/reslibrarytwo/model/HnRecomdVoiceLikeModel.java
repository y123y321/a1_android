package com.reslibrarytwo.model;

/**
 */

public class HnRecomdVoiceLikeModel extends BaseResponseModel {

    /**
     * d : {"say_hi_content":"打招呼内容","meg_type":"say_hi"}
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
         * say_hi_content : 打招呼内容
         * meg_type : say_hi
         */

        private String say_hi_content;
        private String msg_type;
        private HnHomeVoiceRecommendModel.DBean.ListBean item;

        public HnHomeVoiceRecommendModel.DBean.ListBean getItem() {
            return item;
        }

        public void setItem(HnHomeVoiceRecommendModel.DBean.ListBean item) {
            this.item = item;
        }

        public String getSay_hi_content() {
            return say_hi_content;
        }

        public void setSay_hi_content(String say_hi_content) {
            this.say_hi_content = say_hi_content;
        }

        public String getMsg_type() {
            return msg_type;
        }

        public void setMsg_type(String msg_type) {
            this.msg_type = msg_type;
        }
    }
}
