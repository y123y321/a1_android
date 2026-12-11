package com.reslibrarytwo.model;

import android.os.Parcel;
import android.os.Parcelable;

import java.util.List;

public class HnHeartModel extends BaseResponseModel {

    /**
     * d : {"game_user":[{"user_id":"12","user_nickname":"小助手","user_avatar":"https://lebolive-1255651273.image.myqcloud.com/image/2019/07/17/0f2b68172c.jpg","user_avatar_frame_source":"","user_gender":"female","success_rate":"83.00","music_game_user_success_number":"10","music_game_user_get_number":"12","score":"SS","rank":1},{"user_id":"11","user_nickname":"咸阳的阿阚","user_avatar":"https://lebolive-1255651273.image.myqcloud.com/static/images/head/sex1.png","user_avatar_frame_source":"","user_gender":"unset","success_rate":"50.00","music_game_user_success_number":"6","music_game_user_get_number":"12","score":"A","rank":2},{"user_id":"20","user_nickname":"丽江的小钭","user_avatar":"https://lebolive-1255651273.image.myqcloud.com/static/images/head/sex1.png","user_avatar_frame_source":"","user_gender":"male","success_rate":"63.00","music_game_user_success_number":"5","music_game_user_get_number":"8","score":"A","rank":3},{"user_id":"397","user_nickname":"阿勒泰的小丁","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/static/sex1.png","user_avatar_frame_source":"","user_gender":"male","success_rate":"100.00","music_game_user_success_number":"2","music_game_user_get_number":"2","score":"B","rank":4},{"user_id":"398","user_nickname":"呼和浩特的老东","user_avatar":"b=oidb&k=Wiau0wrKVafiaicjtnYkpUsEA&s=100&t=1586074557","user_avatar_frame_source":"","user_gender":"unset","success_rate":"33.00","music_game_user_success_number":"2","music_game_user_get_number":"6","score":"B","rank":5},{"user_id":"13","user_nickname":"啦啦啦","user_avatar":"https://lebolive-1255651273.image.myqcloud.com/static/images/head/sex1.png","user_avatar_frame_source":"","user_gender":"unset","success_rate":"0.00","music_game_user_success_number":"0","music_game_user_get_number":"0","score":"C","rank":6}],"my_rank":{"user_id":"397","user_nickname":"阿勒泰的小丁","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/static/sex1.png","user_avatar_frame_source":"","user_gender":"male","success_rate":"100.00","music_game_user_success_number":"2","music_game_user_get_number":"2","score":"B","rank":4},"team_id":"","team_user_number":""}
     * r : 29.534101486206ms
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
         * game_user : [{"user_id":"12","user_nickname":"小助手","user_avatar":"https://lebolive-1255651273.image.myqcloud.com/image/2019/07/17/0f2b68172c.jpg","user_avatar_frame_source":"","user_gender":"female","success_rate":"83.00","music_game_user_success_number":"10","music_game_user_get_number":"12","score":"SS","rank":1},{"user_id":"11","user_nickname":"咸阳的阿阚","user_avatar":"https://lebolive-1255651273.image.myqcloud.com/static/images/head/sex1.png","user_avatar_frame_source":"","user_gender":"unset","success_rate":"50.00","music_game_user_success_number":"6","music_game_user_get_number":"12","score":"A","rank":2},{"user_id":"20","user_nickname":"丽江的小钭","user_avatar":"https://lebolive-1255651273.image.myqcloud.com/static/images/head/sex1.png","user_avatar_frame_source":"","user_gender":"male","success_rate":"63.00","music_game_user_success_number":"5","music_game_user_get_number":"8","score":"A","rank":3},{"user_id":"397","user_nickname":"阿勒泰的小丁","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/static/sex1.png","user_avatar_frame_source":"","user_gender":"male","success_rate":"100.00","music_game_user_success_number":"2","music_game_user_get_number":"2","score":"B","rank":4},{"user_id":"398","user_nickname":"呼和浩特的老东","user_avatar":"b=oidb&k=Wiau0wrKVafiaicjtnYkpUsEA&s=100&t=1586074557","user_avatar_frame_source":"","user_gender":"unset","success_rate":"33.00","music_game_user_success_number":"2","music_game_user_get_number":"6","score":"B","rank":5},{"user_id":"13","user_nickname":"啦啦啦","user_avatar":"https://lebolive-1255651273.image.myqcloud.com/static/images/head/sex1.png","user_avatar_frame_source":"","user_gender":"unset","success_rate":"0.00","music_game_user_success_number":"0","music_game_user_get_number":"0","score":"C","rank":6}]
         * my_rank : {"user_id":"397","user_nickname":"阿勒泰的小丁","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/static/sex1.png","user_avatar_frame_source":"","user_gender":"male","success_rate":"100.00","music_game_user_success_number":"2","music_game_user_get_number":"2","score":"B","rank":4}
         * team_id :
         * team_user_number :
         */

        private int team_id;
        private int game_id;

        public int getTeam_id() {
            return team_id;
        }

        public void setTeam_id(int team_id) {
            this.team_id = team_id;
        }

        public int getGame_id() {
            return game_id;
        }

        public void setGame_id(int game_id) {
            this.game_id = game_id;
        }
    }

}
