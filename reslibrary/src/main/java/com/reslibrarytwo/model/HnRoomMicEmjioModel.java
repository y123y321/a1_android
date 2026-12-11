package com.reslibrarytwo.model;

import java.util.List;

/**
 */

public class HnRoomMicEmjioModel extends BaseResponseModel {

    /**
     * d : {"list":[{"seat_emoticon_id":"1","seat_emoticon_name":"大哭","seat_emoticon_icon":"https://tiantong-1259630769.image.myqcloud.com/image/20190802/1564717521584412.png","seat_emoticon_gif":"https://tiantong-1259630769.image.myqcloud.com/image/20190802/1564717525646765.gif"}]}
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
             * seat_emoticon_id : 1
             * seat_emoticon_name : 大哭
             * seat_emoticon_icon : https://tiantong-1259630769.image.myqcloud.com/image/20190802/1564717521584412.png
             * seat_emoticon_gif : https://tiantong-1259630769.image.myqcloud.com/image/20190802/1564717525646765.gif
             */

            private String seat_emoticon_id;
            private String seat_emoticon_name;
            private String seat_emoticon_icon;
            private String seat_emoticon_gif;
            private String nobility_name;
            private String nobility_flg="N";
            private String nobility_show_flg;

            public String getNobility_name() {
                return nobility_name;
            }

            public void setNobility_name(String nobility_name) {
                this.nobility_name = nobility_name;
            }

            public String getNobility_flg() {
                return nobility_flg;
            }

            public void setNobility_flg(String nobility_flg) {
                this.nobility_flg = nobility_flg;
            }

            public String getNobility_show_flg() {
                return nobility_show_flg;
            }

            public void setNobility_show_flg(String nobility_show_flg) {
                this.nobility_show_flg = nobility_show_flg;
            }

            public String getSeat_emoticon_id() {
                return seat_emoticon_id;
            }

            public void setSeat_emoticon_id(String seat_emoticon_id) {
                this.seat_emoticon_id = seat_emoticon_id;
            }

            public String getSeat_emoticon_name() {
                return seat_emoticon_name;
            }

            public void setSeat_emoticon_name(String seat_emoticon_name) {
                this.seat_emoticon_name = seat_emoticon_name;
            }

            public String getSeat_emoticon_icon() {
                return seat_emoticon_icon;
            }

            public void setSeat_emoticon_icon(String seat_emoticon_icon) {
                this.seat_emoticon_icon = seat_emoticon_icon;
            }

            public String getSeat_emoticon_gif() {
                return seat_emoticon_gif;
            }

            public void setSeat_emoticon_gif(String seat_emoticon_gif) {
                this.seat_emoticon_gif = seat_emoticon_gif;
            }
        }
    }
}
