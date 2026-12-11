package com.yuyin.live.room.model;

import android.text.TextUtils;

import com.reslibrarytwo.bean.TtRoomWaitNumBean;
import com.reslibrarytwo.model.BaseResponseModel;
import com.yuyin.live.room.entity.HnRoomImMsgEntity;

import java.util.List;

/**
 * 房间在线用户
 */

public class TtRoomSendMessageModel extends BaseResponseModel{


    /**
     * d : {"room_owner_info":{"user_id":"13","user_number":"1311111","user_nickname":"绥化的阿施","user_avatar":"","user_avatar_frame":"0","user_birth":"","user_gender":"unset","user_rich_level":"1","user_charm_level":"1","user_on_room_flg":"Y"},"list":[{"user_id":"12","user_number":"1311131","user_nickname":"阿拉尔的小曹","user_avatar":"","user_avatar_frame":"0","user_birth":"","user_gender":"unset","user_rich_level":"1","user_charm_level":"1","room_admin_flg":"N","room_user_chat_forbidden_flg":"N"}]}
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
         * room_owner_info : {"user_id":"13","user_number":"1311111","user_nickname":"绥化的阿施","user_avatar":"","user_avatar_frame":"0","user_birth":"","user_gender":"unset","user_rich_level":"1","user_charm_level":"1","user_on_room_flg":"Y"}
         * list : [{"user_id":"12","user_number":"1311131","user_nickname":"阿拉尔的小曹","user_avatar":"","user_avatar_frame":"0","user_birth":"","user_gender":"unset","user_rich_level":"1","user_charm_level":"1","room_admin_flg":"N","room_user_chat_forbidden_flg":"N"}]
         */
        private String live_model;
        private String save_seat_number;
        private String seat_voice_flg;
        private String auth_can_enter_seat;
        private TtRoomWaitNumBean new_wait_count;
        private HnRoomImMsgEntity msg_push_data;

        public String getAuth_can_enter_seat() {
            return auth_can_enter_seat;
        }

        public void setAuth_can_enter_seat(String auth_can_enter_seat) {
            this.auth_can_enter_seat = auth_can_enter_seat;
        }

        public TtRoomWaitNumBean getNew_wait_count() {
            if(new_wait_count==null)new_wait_count=new TtRoomWaitNumBean();
            return new_wait_count;
        }

        public void setNew_wait_count(TtRoomWaitNumBean new_wait_count) {
            this.new_wait_count = new_wait_count;
        }

        public String getSeat_voice_flg() {
            return seat_voice_flg;
        }

        public void setSeat_voice_flg(String seat_voice_flg) {
            this.seat_voice_flg = seat_voice_flg;
        }



        public String getLive_model() {
            return live_model;
        }

        public void setLive_model(String live_model) {
            this.live_model = live_model;
        }

        public String getSave_seat_number() {
            return save_seat_number;
        }

        public void setSave_seat_number(String save_seat_number) {
            this.save_seat_number = save_seat_number;
        }


        public HnRoomImMsgEntity getMsg_push_data() {
            return msg_push_data;
        }

        public void setMsg_push_data(HnRoomImMsgEntity msg_push_data) {
            this.msg_push_data = msg_push_data;
        }
    }
}
