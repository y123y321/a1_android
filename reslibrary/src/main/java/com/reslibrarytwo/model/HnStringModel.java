package com.reslibrarytwo.model;

import com.reslibrarytwo.bean.HnColorfulNicknameBean;

import com.reslibrarytwo.bean.TtRoomWaitNumBean;

/**
 */

public class HnStringModel extends BaseResponseModel {

    private DBean d;

    public DBean getD() {
        return d;
    }

    public void setD(DBean d) {
        this.d = d;
    }

    public static class DBean {

        private String exists_flg;//设备

        private String userId;
        private int invite_count_down = 60;
        private boolean isAll = false;
        private String user_coin;
        private String user_score;

        private int room_total_radio_guard;
        private String set_flg;

        private String account;
        private String real_name;
        private String account_phone;

        private String technician_open_flg;
        private int pos=0;
        private String love_wall_like_number;
        private String love_wall_comment_number;
        private TtRoomWaitNumBean new_wait_count;

        private String music_lead_id;

        private String user_nickname;
        private HnColorfulNicknameBean user_colorful_nickname;
        private String status;//组对房状态

        //新增字段
        private String category;
        private int game_id;
        private int team_id;
        private String msg;

        private String invite_flg;
        private String is_hang_up;

        private String room_id;

        private String room_step;
        private int duration;

        public String getRoom_step() {
            return room_step;
        }

        public void setRoom_step(String room_step) {
            this.room_step = room_step;
        }



        public int getDuration() {
            return duration;
        }

        public void setDuration(int duration) {
            this.duration = duration;
        }

        public String getRoom_id() {
            return room_id;
        }

        public void setRoom_id(String room_id) {
            this.room_id = room_id;
        }

        public String getIs_hang_up() {
            return is_hang_up;
        }

        public void setIs_hang_up(String is_hang_up) {
            this.is_hang_up = is_hang_up;
        }

        public String getInvite_flg() {
            return invite_flg;
        }

        public void setInvite_flg(String invite_flg) {
            this.invite_flg = invite_flg;
        }

        public String getMsg() {
            return msg;
        }

        public void setMsg(String msg) {
            this.msg = msg;
        }

        public String getCategory() {
            return category;
        }

        public void setCategory(String category) {
            this.category = category;
        }

        public int getGame_id() {
            return game_id;
        }

        public void setGame_id(int game_id) {
            this.game_id = game_id;
        }

        public int getTeam_id() {
            return team_id;
        }

        public void setTeam_id(int team_id) {
            this.team_id = team_id;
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

        public String getStatus() {
            return status;
        }

        public void setStatus(String status) {
            this.status = status;
        }

        public String getUserId() {
            return userId;
        }

        public void setUserId(String userId) {
            this.userId = userId;
        }

        public String getMusic_lead_id() {
            return music_lead_id;
        }

        public void setMusic_lead_id(String music_lead_id) {
            this.music_lead_id = music_lead_id;
        }

        public String getExists_flg() {
            return exists_flg;
        }

        public void setExists_flg(String exists_flg) {
            this.exists_flg = exists_flg;
        }

        public TtRoomWaitNumBean getNew_wait_count() {
            if(new_wait_count==null)new_wait_count=new TtRoomWaitNumBean();
            return new_wait_count;
        }

        public void setNew_wait_count(TtRoomWaitNumBean new_wait_count) {
            this.new_wait_count = new_wait_count;
        }

        public String getLove_wall_comment_number() {
            return love_wall_comment_number;
        }

        public void setLove_wall_comment_number(String love_wall_comment_number) {
            this.love_wall_comment_number = love_wall_comment_number;
        }

        public String getLove_wall_like_number() {
            return love_wall_like_number;
        }

        public void setLove_wall_like_number(String love_wall_like_number) {
            this.love_wall_like_number = love_wall_like_number;
        }

        public int getPos() {
            return pos;
        }

        public void setPos(int pos) {
            this.pos = pos;
        }

        public String getTechnician_open_flg() {
            return technician_open_flg;
        }

        public void setTechnician_open_flg(String technician_open_flg) {
            this.technician_open_flg = technician_open_flg;
        }

        public String getAccount() {
            return account;
        }
        public void setAccount(String account) {
            this.account = account;
        }

        public String getReal_name() {
            return real_name;
        }

        public void setReal_name(String real_name) {
            this.real_name = real_name;
        }

        public String getAccount_phone() {
            return account_phone;
        }

        public void setAccount_phone(String account_phone) {
            this.account_phone = account_phone;
        }

        public String getUser_score() {
            return user_score;
        }

        public void setUser_score(String user_score) {
            this.user_score = user_score;
        }

        public String getSet_flg() {
            return set_flg;
        }

        public void setSet_flg(String set_flg) {
            this.set_flg = set_flg;
        }

        public int getRoom_total_radio_guard() {
            return room_total_radio_guard;
        }

        public void setRoom_total_radio_guard(int room_total_radio_guard) {
            this.room_total_radio_guard = room_total_radio_guard;
        }

        public String getUser_coin() {
            return user_coin;
        }

        public void setUser_coin(String user_coin) {
            this.user_coin = user_coin;
        }

        public boolean isAll() {
            return isAll;
        }

        public void setAll(boolean all) {
            isAll = all;
        }

        public int getInvite_count_down() {
            return invite_count_down;
        }

        public void setInvite_count_down(int invite_count_down) {
            this.invite_count_down = invite_count_down;
        }
    }
}
