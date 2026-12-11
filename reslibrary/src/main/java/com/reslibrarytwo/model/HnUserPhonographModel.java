package com.reslibrarytwo.model;

/**
 * 用户留声机
 */
public class HnUserPhonographModel extends BaseResponseModel {

    /***
     * "d": {
     *     "phonograph_text": "",
     *     "phonograph_voice_url": "",
     *     "phonograph_duration": 0,
     *     "phonograph_status": "none"
     *   }
     */
    private HnUserPhonographModel.DBean d;

    public HnUserPhonographModel.DBean getD() {
        return d;
    }

    public void setD(HnUserPhonographModel.DBean d) {
        this.d = d;
    }

    public static class DBean {
        private String phonograph_text; //留声机文字标签
        private String phonograph_voice_url; //语音链接
        private String phonograph_duration; //语音时长

        //状态：none=未上传，wait=等待审核，pass=审核通过，no_pass=审核不通过
        private String phonograph_status;

        private String sample_user_number;
        private String sample_user_nickname;
        private String sample_user_avatar;
        private String sample_user_voice_url;
        private String sample_user_text;

        public String getSample_user_number() {
            return sample_user_number;
        }

        public void setSample_user_number(String sample_user_number) {
            this.sample_user_number = sample_user_number;
        }

        public String getSample_user_nickname() {
            return sample_user_nickname;
        }

        public void setSample_user_nickname(String sample_user_nickname) {
            this.sample_user_nickname = sample_user_nickname;
        }

        public String getSample_user_avatar() {
            return sample_user_avatar;
        }

        public void setSample_user_avatar(String sample_user_avatar) {
            this.sample_user_avatar = sample_user_avatar;
        }

        public String getSample_user_voice_url() {
            return sample_user_voice_url;
        }

        public void setSample_user_voice_url(String sample_user_voice_url) {
            this.sample_user_voice_url = sample_user_voice_url;
        }

        public String getSample_user_text() {
            return sample_user_text;
        }

        public void setSample_user_text(String sample_user_text) {
            this.sample_user_text = sample_user_text;
        }

        public String getPhonograph_text() {
            return phonograph_text;
        }

        public void setPhonograph_text(String phonograph_text) {
            this.phonograph_text = phonograph_text;
        }

        public String getPhonograph_voice_url() {
            return phonograph_voice_url;
        }

        public void setPhonograph_voice_url(String phonograph_voice_url) {
            this.phonograph_voice_url = phonograph_voice_url;
        }

        public String getPhonograph_duration() {
            return phonograph_duration;
        }

        public void setPhonograph_duration(String phonograph_duration) {
            this.phonograph_duration = phonograph_duration;
        }

        public String getPhonograph_status() {
            return phonograph_status;
        }

        public void setPhonograph_status(String phonograph_status) {
            this.phonograph_status = phonograph_status;
        }

    }
}
