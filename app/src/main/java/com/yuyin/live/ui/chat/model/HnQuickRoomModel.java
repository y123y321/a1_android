package com.yuyin.live.ui.chat.model;

import android.text.TextUtils;

import com.rance.chatui.enity.IMMessageImpl;
import com.reslibrarytwo.model.BaseResponseModel;

import java.util.List;

/**
 */

public class HnQuickRoomModel extends BaseResponseModel {



    private DBean d;

    public DBean getD() {
        return d;
    }

    public void setD(DBean d) {
        this.d = d;
    }


    public static class DBean {
        private String  room_id;

        private String  room_user_id;


        public String getRoom_id() {
            return room_id;
        }

        public void setRoom_id(String room_id) {
            this.room_id = room_id;
        }

        public String getRoom_user_id() {
            return room_user_id;
        }

        public void setRoom_user_id(String room_user_id) {
            this.room_user_id = room_user_id;
        }
    }
}
