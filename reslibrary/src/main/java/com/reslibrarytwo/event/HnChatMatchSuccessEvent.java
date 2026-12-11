package com.reslibrarytwo.event;

import com.reslibrarytwo.bean.HnColorfulNicknameBean;

import android.text.TextUtils;

public class HnChatMatchSuccessEvent  {


    /**
     * type : quick_match_success
     * msg : 速配匹配成功
     * data : {"quick_match_id":"19","user_id":"429","user_number":"66759937","user_nickname":"429","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/static/sex1.png","success_user_id":"431","success_user_number":"66751681","success_user_nickname":"431","success_user_avatar":"https://thirdwx.qlogo.cn/mmopen/vi_32/9zUXicadSbHuUWGlAMbeicnbhtMJFTbH0vXoUu5SIIy0Opmp9GyicbUadMTCNHHHyWaRmXpmS0K0mnTF5v66YyApQ/132"}
     */

    private String type;
    private String msg;
    private DataBean data;

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public DataBean getData() {
        return data;
    }

    public void setData(DataBean data) {
        this.data = data;
    }

    public static class DataBean {
        /**
         * quick_match_id : 19
         * user_id : 429
         * user_number : 66759937
         * user_nickname : 429
         * user_avatar : https://tiantong-1259630769.image.myqcloud.com/static/sex1.png
         * success_user_id : 431
         * success_user_number : 66751681
         * success_user_nickname : 431
         * success_user_avatar : https://thirdwx.qlogo.cn/mmopen/vi_32/9zUXicadSbHuUWGlAMbeicnbhtMJFTbH0vXoUu5SIIy0Opmp9GyicbUadMTCNHHHyWaRmXpmS0K0mnTF5v66YyApQ/132
         */

        private String quick_match_id;
        private String user_id;
        private String user_number;
        private String user_nickname;
        private HnColorfulNicknameBean user_colorful_nickname;
        private String user_avatar;
        private String success_user_id;
        private String success_user_number;
        private String success_user_nickname;
        private String success_user_avatar;
        public boolean haveUser(){
            if(TextUtils.isEmpty(success_user_id)||"0".equals(success_user_id)||"-1".equals(success_user_id)){
                return false;
            }
            return true;
        }
        public String getQuick_match_id() {
            return quick_match_id;
        }

        public void setQuick_match_id(String quick_match_id) {
            this.quick_match_id = quick_match_id;
        }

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

        public String getSuccess_user_id() {
            return success_user_id;
        }

        public void setSuccess_user_id(String success_user_id) {
            this.success_user_id = success_user_id;
        }

        public String getSuccess_user_number() {
            return success_user_number;
        }

        public void setSuccess_user_number(String success_user_number) {
            this.success_user_number = success_user_number;
        }

        public String getSuccess_user_nickname() {
            return success_user_nickname;
        }

        public void setSuccess_user_nickname(String success_user_nickname) {
            this.success_user_nickname = success_user_nickname;
        }

        public String getSuccess_user_avatar() {
            return success_user_avatar;
        }

        public void setSuccess_user_avatar(String success_user_avatar) {
            this.success_user_avatar = success_user_avatar;
        }
    }
}
