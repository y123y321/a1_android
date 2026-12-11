package com.example.redpacketlibrary.bean;

import com.reslibrarytwo.bean.HnColorfulNicknameBean;

import com.reslibrarytwo.model.BaseResponseModel;

import java.util.List;

public class LyRedpacketDetailModel extends BaseResponseModel {

    /**
     * d : {"t_id":"14","user_id":"307","device_id":"7f10434abd4a8bc0","user_certification_number":"421011111111111111","content":"1","money":"6","room_id":"33","get_type":"room","list_count":"0","create_time":"1592306695","expires_time":"1592393095","orver_time":"1592306705","surplus_money":"0","start_time":"1592306695","state":"over","list":[{"list_id":"39","t_id":"14","user_id":"307","device_id":"0","user_certification_number":"0","money":"6","create_time":"1592306695","luck_user_flg":"N"}]}
     * r : 1015.9721374512ms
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
         * t_id : 14
         * user_id : 307
         * device_id : 7f10434abd4a8bc0
         * user_certification_number : 421011111111111111
         * content : 1
         * money : 6
         * room_id : 33
         * get_type : room
         * list_count : 0
         * create_time : 1592306695
         * expires_time : 1592393095
         * orver_time : 1592306705
         * surplus_money : 0
         * start_time : 1592306695
         * state : over
         * list : [{"list_id":"39","t_id":"14","user_id":"307","device_id":"0","user_certification_number":"0","money":"6","create_time":"1592306695","luck_user_flg":"N"}]
         */

        private String t_id;
        private String user_id;
        private String user_avatar;
        private String user_nickname;
        private HnColorfulNicknameBean user_colorful_nickname;
        private String device_id;
        private String user_certification_number;
        private String content;
        private String money;
        private String room_id;
        private String get_type;
        private String list_count;
        private long create_time=0;
        private String expires_time;
        private long over_time=0;
        private String surplus_money;
        private long start_time;
        private String state;
        private String my_get_money;
        private List<ListBean> list;

        public String getMy_get_money() {
            return my_get_money;
        }

        public void setMy_get_money(String my_get_money) {
            this.my_get_money = my_get_money;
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

        public String getT_id() {
            return t_id;
        }

        public void setT_id(String t_id) {
            this.t_id = t_id;
        }

        public String getUser_id() {
            return user_id;
        }

        public void setUser_id(String user_id) {
            this.user_id = user_id;
        }

        public String getDevice_id() {
            return device_id;
        }

        public void setDevice_id(String device_id) {
            this.device_id = device_id;
        }

        public String getUser_certification_number() {
            return user_certification_number;
        }

        public void setUser_certification_number(String user_certification_number) {
            this.user_certification_number = user_certification_number;
        }

        public String getContent() {
            return content;
        }

        public void setContent(String content) {
            this.content = content;
        }

        public String getMoney() {
            return money;
        }

        public void setMoney(String money) {
            this.money = money;
        }

        public String getRoom_id() {
            return room_id;
        }

        public void setRoom_id(String room_id) {
            this.room_id = room_id;
        }

        public String getGet_type() {
            return get_type;
        }

        public void setGet_type(String get_type) {
            this.get_type = get_type;
        }

        public String getList_count() {
            return list_count;
        }

        public void setList_count(String list_count) {
            this.list_count = list_count;
        }

        public long getCreate_time() {
            return create_time;
        }

        public void setCreate_time(long create_time) {
            this.create_time = create_time;
        }

        public String getExpires_time() {
            return expires_time;
        }

        public void setExpires_time(String expires_time) {
            this.expires_time = expires_time;
        }

        public long getOver_time() {
            return over_time;
        }

        public void setOver_time(long over_time) {
            this.over_time = over_time;
        }

        public String getSurplus_money() {
            return surplus_money;
        }

        public void setSurplus_money(String surplus_money) {
            this.surplus_money = surplus_money;
        }

        public long getStart_time() {
            return start_time;
        }

        public void setStart_time(long start_time) {
            this.start_time = start_time;
        }

        public String getState() {
            return state;
        }

        public void setState(String state) {
            this.state = state;
        }

        public List<ListBean> getList() {
            return list;
        }

        public void setList(List<ListBean> list) {
            this.list = list;
        }

        public static class ListBean {
            /**
             * list_id : 39
             * t_id : 14
             * user_id : 307
             * device_id : 0
             * user_certification_number : 0
             * money : 6
             * create_time : 1592306695
             * luck_user_flg : N
             */

            private String list_id;
            private String t_id;
            private String user_id;
            private String user_avatar;
            private String user_nickname;
            private HnColorfulNicknameBean user_colorful_nickname;
            private String device_id;
            private String user_certification_number;
            private String money;
            private String create_time;
            private String luck_user_flg;

            public String getUser_avatar() {
                return user_avatar;
            }

            public void setUser_avatar(String user_avatar) {
                this.user_avatar = user_avatar;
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

            public String getList_id() {
                return list_id;
            }

            public void setList_id(String list_id) {
                this.list_id = list_id;
            }

            public String getT_id() {
                return t_id;
            }

            public void setT_id(String t_id) {
                this.t_id = t_id;
            }

            public String getUser_id() {
                return user_id;
            }

            public void setUser_id(String user_id) {
                this.user_id = user_id;
            }

            public String getDevice_id() {
                return device_id;
            }

            public void setDevice_id(String device_id) {
                this.device_id = device_id;
            }

            public String getUser_certification_number() {
                return user_certification_number;
            }

            public void setUser_certification_number(String user_certification_number) {
                this.user_certification_number = user_certification_number;
            }

            public String getMoney() {
                return money;
            }

            public void setMoney(String money) {
                this.money = money;
            }

            public String getCreate_time() {
                return create_time;
            }

            public void setCreate_time(String create_time) {
                this.create_time = create_time;
            }

            public String getLuck_user_flg() {
                return luck_user_flg;
            }

            public void setLuck_user_flg(String luck_user_flg) {
                this.luck_user_flg = luck_user_flg;
            }
        }
    }
}
