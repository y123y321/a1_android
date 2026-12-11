package com.yuyin.live.room.model.pk;

import com.reslibrarytwo.model.BaseResponseModel;

import java.util.List;

public class HnRoomPkModel extends BaseResponseModel {


    /**
     * d : {"list":[{"room_id":"195","room_number":"22058544","room_name":"鹤岗的卡咪龟的房间","room_cover":"https://tiantong-1259630769.image.myqcloud.com/static/sex1.png","mark":"空闲","in_invite_flg":"N"}],"rule":"https://www.baidu.com"}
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
         * list : [{"room_id":"195","room_number":"22058544","room_name":"鹤岗的卡咪龟的房间","room_cover":"https://tiantong-1259630769.image.myqcloud.com/static/sex1.png","mark":"空闲","in_invite_flg":"N"}]
         * rule : https://www.baidu.com
         */

        private String rule;
        private String rule_image;
        private List<ListBean> list;

        public String getRule_image() {
            return rule_image;
        }

        public void setRule_image(String rule_image) {
            this.rule_image = rule_image;
        }

        public String getRule() {
            return rule;
        }

        public void setRule(String rule) {
            this.rule = rule;
        }

        public List<ListBean> getList() {
            return list;
        }

        public void setList(List<ListBean> list) {
            this.list = list;
        }

        public static class ListBean {
            /**
             * room_id : 195
             * room_number : 22058544
             * room_name : 鹤岗的卡咪龟的房间
             * room_cover : https://tiantong-1259630769.image.myqcloud.com/static/sex1.png
             * mark : 空闲
             * in_invite_flg : N
             */

            private String room_id;
            private String room_number;
            private String room_name;
            private String room_cover;
            private String mark;
            private String in_invite_flg;

            public String getRoom_id() {
                return room_id;
            }

            public void setRoom_id(String room_id) {
                this.room_id = room_id;
            }

            public String getRoom_number() {
                return room_number;
            }

            public void setRoom_number(String room_number) {
                this.room_number = room_number;
            }

            public String getRoom_name() {
                return room_name;
            }

            public void setRoom_name(String room_name) {
                this.room_name = room_name;
            }

            public String getRoom_cover() {
                return room_cover;
            }

            public void setRoom_cover(String room_cover) {
                this.room_cover = room_cover;
            }

            public String getMark() {
                return mark;
            }

            public void setMark(String mark) {
                this.mark = mark;
            }

            public String getIn_invite_flg() {
                return in_invite_flg;
            }

            public void setIn_invite_flg(String in_invite_flg) {
                this.in_invite_flg = in_invite_flg;
            }
        }
    }
}
