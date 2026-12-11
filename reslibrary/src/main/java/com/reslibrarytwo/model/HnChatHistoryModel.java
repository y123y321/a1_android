package com.reslibrarytwo.model;

import java.util.List;

public class HnChatHistoryModel extends BaseResponseModel {


    /**
     * d : {"list":[{"user_chat_id":"3906","user_chat_user_id":"14","user_chat_receive_user_id":"63","user_chat_type":"order","user_chat_extra":"","user_chat_create_time":"1587351811","user_chat_forbid_flg":"N"}]}
     * r : 43.555021286011ms
     */

    private DBean d;

    public DBean getD() {
        return d;
    }

    public void setD(DBean d) {
        this.d = d;
    }


    public static class DBean {
        private List<ListBean> list;
        private String is_stranger;

        public String getIs_stranger() {
            return is_stranger;
        }

        public void setIs_stranger(String is_stranger) {
            this.is_stranger = is_stranger;
        }

        public List<ListBean> getList() {
            return list;
        }

        public void setList(List<ListBean> list) {
            this.list = list;
        }

        public static class ListBean {
            /**
             * user_chat_id : 3906
             * user_chat_user_id : 14
             * user_chat_receive_user_id : 63
             * user_chat_type : order
             * user_chat_extra :
             * user_chat_create_time : 1587351811
             * user_chat_forbid_flg : N
             */

            private String user_chat_id;
            private String user_chat_user_id;
            private String user_chat_receive_user_id;
            private String user_chat_type;
            private String user_chat_extra;
            private String user_chat_create_time;
            private String user_chat_forbid_flg;

            public String getUser_chat_id() {
                return user_chat_id;
            }

            public void setUser_chat_id(String user_chat_id) {
                this.user_chat_id = user_chat_id;
            }

            public String getUser_chat_user_id() {
                return user_chat_user_id;
            }

            public void setUser_chat_user_id(String user_chat_user_id) {
                this.user_chat_user_id = user_chat_user_id;
            }

            public String getUser_chat_receive_user_id() {
                return user_chat_receive_user_id;
            }

            public void setUser_chat_receive_user_id(String user_chat_receive_user_id) {
                this.user_chat_receive_user_id = user_chat_receive_user_id;
            }

            public String getUser_chat_type() {
                return user_chat_type;
            }

            public void setUser_chat_type(String user_chat_type) {
                this.user_chat_type = user_chat_type;
            }

            public String getUser_chat_extra() {
                return user_chat_extra;
            }

            public void setUser_chat_extra(String user_chat_extra) {
                this.user_chat_extra = user_chat_extra;
            }

            public String getUser_chat_create_time() {
                return user_chat_create_time;
            }

            public void setUser_chat_create_time(String user_chat_create_time) {
                this.user_chat_create_time = user_chat_create_time;
            }

            public String getUser_chat_forbid_flg() {
                return user_chat_forbid_flg;
            }

            public void setUser_chat_forbid_flg(String user_chat_forbid_flg) {
                this.user_chat_forbid_flg = user_chat_forbid_flg;
            }
        }
    }
}
