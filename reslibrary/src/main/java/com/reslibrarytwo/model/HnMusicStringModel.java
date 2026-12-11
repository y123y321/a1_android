package com.reslibrarytwo.model;

import com.reslibrarytwo.bean.TtRoomWaitNumBean;

/**
 */

public class HnMusicStringModel extends BaseResponseModel {
    //music_team 音乐组队房，music_game 游戏房
    public static final String TYPE_Music_Team="music_team";
    public static final String TYPE_Music_Game="music_game";
    public static final String TYPE_Live_Room="live_room";//直播间

    private DBean d;

    public DBean getD() {
        return d;
    }

    public void setD(DBean d) {
        this.d = d;
    }

    public static class DBean {
        private String room_type;
        private String room_id;

        public String getRoom_type() {
            return room_type;
        }

        public void setRoom_type(String room_type) {
            this.room_type = room_type;
        }

        public String getRoom_id() {
            return room_id;
        }

        public void setRoom_id(String room_id) {
            this.room_id = room_id;
        }
    }
}
