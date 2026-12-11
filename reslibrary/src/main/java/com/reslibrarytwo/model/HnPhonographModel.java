package com.reslibrarytwo.model;

import com.reslibrarytwo.bean.HnColorfulNicknameBean;

/**
 * 获取留声机数据
 */
public class HnPhonographModel extends BaseResponseModel {

    /***
     *{
     *"c": 0,
     *"m": "请求成功",
     *"d": {
     *"user_id": "401",
     *"user_number": "66754370",
     *"user_nickname": "四零一",
     *"user_avatar": "https://tiantong-1259630769.image.myqcloud.com/image/2021/04/28/1619602875152.png",
     *"user_gender": "male",
     *"phonograph_text": "5",
     *"phonograph_voice_url": "",
     *"phonograph_duration": "0"
     *},
     *"t": "1639389953",
     *"r": "235.0709438324ms"
     *}
     */
    private DBean d;

    public DBean getD() {
        return d;
    }

    public void setD(DBean d) {
        this.d = d;
    }

    public static class DBean {
       private  String user_id;
       private  String user_number;
       private  String user_nickname;
       private HnColorfulNicknameBean user_colorful_nickname;
       private  String user_avatar;
       private  String user_gender;
       private  String phonograph_text;
       private  String phonograph_voice_url;
       private  String phonograph_duration;

        public String getUser_id() {
            return user_id;
        }

        public void setUser_id(String user_id) {
            this.user_id = user_id;
        }

        public String getUser_number() {
            return user_number;
        }

        public void setUser_number(String user_number) {
            this.user_number = user_number;
        }

        public String getUser_nickname() {
            return user_nickname;
        }

        public void setUser_nickname(String user_nickname) {
            this.user_nickname = user_nickname;
        }

        public HnColorfulNicknameBean getUser_colorful_nickname() {
            return user_colorful_nickname;
        }

        public void setUser_colorful_nickname(HnColorfulNicknameBean user_colorful_nickname) {
            this.user_colorful_nickname = user_colorful_nickname;
        }

        public String getUser_avatar() {
            return user_avatar;
        }

        public void setUser_avatar(String user_avatar) {
            this.user_avatar = user_avatar;
        }

        public String getUser_gender() {
            return user_gender;
        }

        public void setUser_gender(String user_gender) {
            this.user_gender = user_gender;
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
    }
}
