package com.reslibrarytwo.model;

public class HnBroadCastCurrentModel extends BaseResponseModel {


    /**
     * d : {"row":{"user_id":"429","user_number":"66666666","user_nickname":"别偷我头像","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/29/61356888c8.gif","user_gender":"male","room_id":"109","content":"这是一条全服广播","send_time":"1624350018","remove_time":"1624350618","duration":"600","protection_duration":"15"}}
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
         * row : {"user_id":"429","user_number":"66666666","user_nickname":"别偷我头像","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/29/61356888c8.gif","user_gender":"male","room_id":"109","content":"这是一条全服广播","send_time":"1624350018","remove_time":"1624350618","duration":"600","protection_duration":"15"}
         */

        private HnBroadCastModel row;

        public HnBroadCastModel getRow() {
            return row;
        }

        public void setRow(HnBroadCastModel row) {
            this.row = row;
        }
    }
}
