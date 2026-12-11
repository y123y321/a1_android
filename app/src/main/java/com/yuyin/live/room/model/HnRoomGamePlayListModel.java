package com.yuyin.live.room.model;

import com.reslibrarytwo.bean.HnColorfulNicknameBean;

import java.util.List;

public class HnRoomGamePlayListModel {

    /**
     * type : room_game_method_update
     * msg : 房间游戏玩法更新
     * data : {"fuser":{"user_id":"491","user_number":"66761226","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2020/12/10/1607595553590.png","user_avatar_frame":"0","user_charm_level":"2","user_rich_level":"38","user_nickname":"491","user_is_member":"N","user_gender":"male","user_birth":"1997-05-15","user_show_new":"N","user_mount":"0","user_cp_flg":"","user_mount_name":"","user_mount_source":"","user_bubble":"0","user_bubble_source":"","user_frame_source":"","user_sound_wave_source":"","user_entrance_effects_source":"","user_title_source":"","user_nobility_source":"https://tiantong-1259630769.image.myqcloud.com/image/20200816/1597544302810869.png","user_nobility_level":"3"},"list":[{"room_game_id":"25","room_game_config_id":"4","room_game_name":"逛三园","room_game_detail":"从第一个人开始说，今天我们逛3园（果园、菜园、动物园），按照顺序往下接，不能和别人重复，不能说不符合园子里的东西。说错的人接受惩罚，老板说错刷礼物"},{"room_game_id":"21","room_game_config_id":"0","room_game_name":"厕所厕所厕所厕所厕所","room_game_detail":"明个嘻嘻嘻哈哈哈哈哈哈哈哈哈哈哈哈哈哈哈哈哈哈哈哈哈哈哈哈嗝来了吗嗯，嗯⊙∀⊙！嗯⊙∀⊙！嗯⊙∀⊙！嗯⊙∀⊙！嗯⊙∀⊙！嗯就是啊我是不会不会有影响你刚开始我以为你们在一起吗在干嘛⊙∀⊙？干嘛⊙∀⊙？干嘛⊙∀⊙？干嘛⊙∀⊙？干嘛⊙∀⊙？干嘛⊙∀⊙？干嘛⊙∀⊙？干嘛⊙∀⊙？干嘛⊙∀⊙？干嘛⊙∀⊙？干嘛⊙"},{"room_game_id":"20","room_game_config_id":"3","room_game_name":"共享大脑","room_game_detail":"主持人发起一个词，每人说一个字，组成一句合理的话"},{"room_game_id":"19","room_game_config_id":"2","room_game_name":"逢7必过","room_game_detail":"主持人在0-99的数字里面随机说一个数字，麦序往下接数字。当数字带7或者是7的倍数时候，需要说过。说错者接受惩罚。"}]}
     */

    private String type;
    private String msg;
    private DataBean data;

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public DataBean getData() {
        return data;
    }

    public void setData(DataBean data) {
        this.data = data;
    }

    public static class DataBean {
        /**
         * fuser : {"user_id":"491","user_number":"66761226","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2020/12/10/1607595553590.png","user_avatar_frame":"0","user_charm_level":"2","user_rich_level":"38","user_nickname":"491","user_is_member":"N","user_gender":"male","user_birth":"1997-05-15","user_show_new":"N","user_mount":"0","user_cp_flg":"","user_mount_name":"","user_mount_source":"","user_bubble":"0","user_bubble_source":"","user_frame_source":"","user_sound_wave_source":"","user_entrance_effects_source":"","user_title_source":"","user_nobility_source":"https://tiantong-1259630769.image.myqcloud.com/image/20200816/1597544302810869.png","user_nobility_level":"3"}
         * list : [{"room_game_id":"25","room_game_config_id":"4","room_game_name":"逛三园","room_game_detail":"从第一个人开始说，今天我们逛3园（果园、菜园、动物园），按照顺序往下接，不能和别人重复，不能说不符合园子里的东西。说错的人接受惩罚，老板说错刷礼物"},{"room_game_id":"21","room_game_config_id":"0","room_game_name":"厕所厕所厕所厕所厕所","room_game_detail":"明个嘻嘻嘻哈哈哈哈哈哈哈哈哈哈哈哈哈哈哈哈哈哈哈哈哈哈哈哈嗝来了吗嗯，嗯⊙∀⊙！嗯⊙∀⊙！嗯⊙∀⊙！嗯⊙∀⊙！嗯⊙∀⊙！嗯就是啊我是不会不会有影响你刚开始我以为你们在一起吗在干嘛⊙∀⊙？干嘛⊙∀⊙？干嘛⊙∀⊙？干嘛⊙∀⊙？干嘛⊙∀⊙？干嘛⊙∀⊙？干嘛⊙∀⊙？干嘛⊙∀⊙？干嘛⊙∀⊙？干嘛⊙∀⊙？干嘛⊙"},{"room_game_id":"20","room_game_config_id":"3","room_game_name":"共享大脑","room_game_detail":"主持人发起一个词，每人说一个字，组成一句合理的话"},{"room_game_id":"19","room_game_config_id":"2","room_game_name":"逢7必过","room_game_detail":"主持人在0-99的数字里面随机说一个数字，麦序往下接数字。当数字带7或者是7的倍数时候，需要说过。说错者接受惩罚。"}]
         */

        private FuserBean fuser;
        private List<HnRoomGameMethodModel.DBean.ListBean> list;

        public FuserBean getFuser() {
            return fuser;
        }

        public void setFuser(FuserBean fuser) {
            this.fuser = fuser;
        }

        public List<HnRoomGameMethodModel.DBean.ListBean> getList() {
            return list;
        }

        public void setList(List<HnRoomGameMethodModel.DBean.ListBean> list) {
            this.list = list;
        }

        public static class FuserBean {
            /**
             * user_id : 491
             * user_number : 66761226
             * user_avatar : https://tiantong-1259630769.image.myqcloud.com/image/2020/12/10/1607595553590.png
             * user_avatar_frame : 0
             * user_charm_level : 2
             * user_rich_level : 38
             * user_nickname : 491
             * user_is_member : N
             * user_gender : male
             * user_birth : 1997-05-15
             * user_show_new : N
             * user_mount : 0
             * user_cp_flg :
             * user_mount_name :
             * user_mount_source :
             * user_bubble : 0
             * user_bubble_source :
             * user_frame_source :
             * user_sound_wave_source :
             * user_entrance_effects_source :
             * user_title_source :
             * user_nobility_source : https://tiantong-1259630769.image.myqcloud.com/image/20200816/1597544302810869.png
             * user_nobility_level : 3
             */

            private String user_id;
            private String user_number;
            private String user_avatar;
            private String user_avatar_frame;
            private String user_charm_level;
            private String user_rich_level;
            private String user_nickname;
            private HnColorfulNicknameBean user_colorful_nickname;
            private String user_is_member;
            private String user_gender;
            private String user_birth;
            private String user_show_new;
            private String user_mount;
            private String user_cp_flg;
            private String user_mount_name;
            private String user_mount_source;
            private String user_bubble;
            private String user_bubble_source;
            private String user_frame_source;
            private String user_sound_wave_source;
            private String user_entrance_effects_source;
            private String user_title_source;
            private String user_nobility_source;
            private String user_nobility_level;

            public String getUser_id() {
                return user_id;
            }

            public void setUser_id(String user_id) {
                this.user_id = user_id;
            }

            public String getUser_number() {
                return user_number;
            }

            public void setUser_number(String user_number) {
                this.user_number = user_number;
            }

            public String getUser_avatar() {
                return user_avatar;
            }

            public void setUser_avatar(String user_avatar) {
                this.user_avatar = user_avatar;
            }

            public String getUser_avatar_frame() {
                return user_avatar_frame;
            }

            public void setUser_avatar_frame(String user_avatar_frame) {
                this.user_avatar_frame = user_avatar_frame;
            }

            public String getUser_charm_level() {
                return user_charm_level;
            }

            public void setUser_charm_level(String user_charm_level) {
                this.user_charm_level = user_charm_level;
            }

            public String getUser_rich_level() {
                return user_rich_level;
            }

            public void setUser_rich_level(String user_rich_level) {
                this.user_rich_level = user_rich_level;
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

            public String getUser_is_member() {
                return user_is_member;
            }

            public void setUser_is_member(String user_is_member) {
                this.user_is_member = user_is_member;
            }

            public String getUser_gender() {
                return user_gender;
            }

            public void setUser_gender(String user_gender) {
                this.user_gender = user_gender;
            }

            public String getUser_birth() {
                return user_birth;
            }

            public void setUser_birth(String user_birth) {
                this.user_birth = user_birth;
            }

            public String getUser_show_new() {
                return user_show_new;
            }

            public void setUser_show_new(String user_show_new) {
                this.user_show_new = user_show_new;
            }

            public String getUser_mount() {
                return user_mount;
            }

            public void setUser_mount(String user_mount) {
                this.user_mount = user_mount;
            }

            public String getUser_cp_flg() {
                return user_cp_flg;
            }

            public void setUser_cp_flg(String user_cp_flg) {
                this.user_cp_flg = user_cp_flg;
            }

            public String getUser_mount_name() {
                return user_mount_name;
            }

            public void setUser_mount_name(String user_mount_name) {
                this.user_mount_name = user_mount_name;
            }

            public String getUser_mount_source() {
                return user_mount_source;
            }

            public void setUser_mount_source(String user_mount_source) {
                this.user_mount_source = user_mount_source;
            }

            public String getUser_bubble() {
                return user_bubble;
            }

            public void setUser_bubble(String user_bubble) {
                this.user_bubble = user_bubble;
            }

            public String getUser_bubble_source() {
                return user_bubble_source;
            }

            public void setUser_bubble_source(String user_bubble_source) {
                this.user_bubble_source = user_bubble_source;
            }

            public String getUser_frame_source() {
                return user_frame_source;
            }

            public void setUser_frame_source(String user_frame_source) {
                this.user_frame_source = user_frame_source;
            }

            public String getUser_sound_wave_source() {
                return user_sound_wave_source;
            }

            public void setUser_sound_wave_source(String user_sound_wave_source) {
                this.user_sound_wave_source = user_sound_wave_source;
            }

            public String getUser_entrance_effects_source() {
                return user_entrance_effects_source;
            }

            public void setUser_entrance_effects_source(String user_entrance_effects_source) {
                this.user_entrance_effects_source = user_entrance_effects_source;
            }

            public String getUser_title_source() {
                return user_title_source;
            }

            public void setUser_title_source(String user_title_source) {
                this.user_title_source = user_title_source;
            }

            public String getUser_nobility_source() {
                return user_nobility_source;
            }

            public void setUser_nobility_source(String user_nobility_source) {
                this.user_nobility_source = user_nobility_source;
            }

            public String getUser_nobility_level() {
                return user_nobility_level;
            }

            public void setUser_nobility_level(String user_nobility_level) {
                this.user_nobility_level = user_nobility_level;
            }
        }

    }
}
