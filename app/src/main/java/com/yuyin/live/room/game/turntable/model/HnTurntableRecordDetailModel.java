package com.yuyin.live.room.game.turntable.model;

import com.reslibrarytwo.bean.HnColorfulNicknameBean;

import android.text.TextUtils;

import com.reslibrarytwo.model.BaseResponseModel;

import java.util.List;

public class HnTurntableRecordDetailModel extends BaseResponseModel {


    /**
     * d : {"list":[{"user_nickname":"啦啦啦啦能见你你","user_turntable_extra_name":"永恒玫瑰","user_turntable_extra_number":"1","show_value":"啦*** 获得 永恒玫瑰 *1"},{"user_nickname":"啦啦啦啦能见你你","user_turntable_extra_name":"永恒玫瑰","user_turntable_extra_number":"1","show_value":"啦*** 获得 永恒玫瑰 *1"},{"user_nickname":"啦啦啦啦能见你你","user_turntable_extra_name":"礼物碎片","user_turntable_extra_number":"10","show_value":"啦*** 获得 礼物碎片 *10"},{"user_nickname":"啦啦啦啦能见你你","user_turntable_extra_name":"礼物碎片","user_turntable_extra_number":"10","show_value":"啦*** 获得 礼物碎片 *10"},{"user_nickname":"啦啦啦啦能见你你","user_turntable_extra_name":"梦幻水晶球","user_turntable_extra_number":"1","show_value":"啦*** 获得 梦幻水晶球 *1"},{"user_nickname":"啦啦啦啦能见你你","user_turntable_extra_name":"梦幻水晶球","user_turntable_extra_number":"1","show_value":"啦*** 获得 梦幻水晶球 *1"},{"user_nickname":"啦啦啦啦能见你你","user_turntable_extra_name":"礼物碎片","user_turntable_extra_number":"5","show_value":"啦*** 获得 礼物碎片 *5"},{"user_nickname":"啦啦啦啦能见你你","user_turntable_extra_name":"礼物碎片","user_turntable_extra_number":"5","show_value":"啦*** 获得 礼物碎片 *5"},{"user_nickname":"啦啦啦啦能见你你","user_turntable_extra_name":"礼物碎片","user_turntable_extra_number":"5","show_value":"啦*** 获得 礼物碎片 *5"},{"user_nickname":"啦啦啦啦能见你你","user_turntable_extra_name":"礼物碎片","user_turntable_extra_number":"5","show_value":"啦*** 获得 礼物碎片 *5"}]}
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

        public List<ListBean> getList() {
            return list;
        }

        public void setList(List<ListBean> list) {
            this.list = list;
        }

        public static class ListBean {
            /**
             * user_nickname : 啦啦啦啦能见你你
             * user_turntable_extra_name : 永恒玫瑰
             * user_turntable_extra_number : 1
             * show_value : 啦*** 获得 永恒玫瑰 *1
             */

            private String user_nickname;
            private HnColorfulNicknameBean user_colorful_nickname;
            private String user_turntable_extra_name;
            private String user_turntable_extra_number;
            private String show_value;

            public String getUser_nickname() {
                if (TextUtils.isEmpty(user_nickname)){
                    return "";
                }
                if (user_nickname.length() > 3){
                    String substring = user_nickname.substring(0, 3);
                    return substring + "..";
                }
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

            public String getUser_turntable_extra_name() {
                return user_turntable_extra_name;
            }

            public void setUser_turntable_extra_name(String user_turntable_extra_name) {
                this.user_turntable_extra_name = user_turntable_extra_name;
            }

            public String getUser_turntable_extra_number() {
                return user_turntable_extra_number;
            }

            public void setUser_turntable_extra_number(String user_turntable_extra_number) {
                this.user_turntable_extra_number = user_turntable_extra_number;
            }

            public String getShow_value() {
                return show_value;
            }

            public void setShow_value(String show_value) {
                this.show_value = show_value;
            }
        }
    }
}
