package com.reslibrarytwo.model;

import com.reslibrarytwo.bean.HnColorfulNicknameBean;

import android.text.TextUtils;

import java.util.List;

public class HnGuildDetailModel extends BaseResponseModel {


    /**
     * d : {"organization_id":"4","organization_user_id":"429","organization_name":"青青草原","organization_cover":"","organization_manifesto":"","organization_create_time":"1575433062","organization_level":"1","organization_level_icon":"https://tiantong-1259630769.image.myqcloud.com/image/20220112/1641956712339636.png","organization_user_list":[{"user_id":"71","user_number":"66767212","user_nickname":"Yy.小丸子酱","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/20210602/1622603686652979.jpeg","user_gender":"female","is_leader":"N"},{"user_id":"401","user_number":"66754370","user_nickname":"四零一","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/28/1619602875152.png","user_gender":"male","is_leader":"N"},{"user_id":"837","user_number":"66764954","user_nickname":"小鱼不睡觉","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/08/20/1629431572896.png","user_gender":"male","is_leader":"N"},{"user_id":"1168","user_number":"66763886","user_nickname":"嘉义的小滑","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/10/26/1635213117298.png","user_gender":"male","is_leader":"N"},{"user_id":"429","user_number":"66666666","user_nickname":"别偷我头像111","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/29/61356888c8.gif","user_gender":"male","is_leader":"Y"},{"user_id":"432","user_number":"66766971","user_nickname":"432浮球阀法发","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/23/1619149741205.png","user_gender":"female","is_leader":"N"},{"user_id":"1166","user_number":"66765857","user_nickname":"大桃子","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/20210527/1622097673132548.png","user_gender":"male","is_leader":"N"},{"user_id":"1158","user_number":"66751181","user_nickname":"我是大聪明","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/11/23/1637657248748.png","user_gender":"male","is_leader":"N"},{"user_id":"448","user_number":"66755527","user_nickname":"这是个新的","user_avatar":"https://tiantong-1259630769.cos.ap-guangzhou.myqcloud.com/image/2021/1/19/1611054374898.png","user_gender":"male","is_leader":"N"},{"user_id":"497","user_number":"66757471","user_nickname":"四九七","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/static/sex1.png","user_gender":"male","is_leader":"N"},{"user_id":"503","user_number":"66755158","user_nickname":"503","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/static/sex1.png","user_gender":"male","is_leader":"N"}],"organization_room_list":[{"room_id":"34","room_number":"22055167","room_name":"🙃 Happy","room_cover":"https://tiantong-1259630769.image.myqcloud.com/image/20210301/1614573052134515.jpeg","room_cover_gif":"","room_auth_flg":"Y","room_open_flg":"Y"},{"room_id":"33","room_number":"99999","room_name":"官方123","room_cover":"https://tiantong-1259630769.image.myqcloud.com/image/20210301/1614573092432385.jpeg","room_cover_gif":"","room_auth_flg":"N","room_open_flg":"Y"}],"apply_for_status":"joined"}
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
         * organization_id : 4
         * organization_user_id : 429
         * organization_name : 青青草原
         * organization_cover :
         * organization_manifesto :
         * organization_create_time : 1575433062
         * organization_level : 1
         * organization_level_icon : https://tiantong-1259630769.image.myqcloud.com/image/20220112/1641956712339636.png
         * organization_user_list : [{"user_id":"71","user_number":"66767212","user_nickname":"Yy.小丸子酱","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/20210602/1622603686652979.jpeg","user_gender":"female","is_leader":"N"},{"user_id":"401","user_number":"66754370","user_nickname":"四零一","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/28/1619602875152.png","user_gender":"male","is_leader":"N"},{"user_id":"837","user_number":"66764954","user_nickname":"小鱼不睡觉","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/08/20/1629431572896.png","user_gender":"male","is_leader":"N"},{"user_id":"1168","user_number":"66763886","user_nickname":"嘉义的小滑","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/10/26/1635213117298.png","user_gender":"male","is_leader":"N"},{"user_id":"429","user_number":"66666666","user_nickname":"别偷我头像111","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/29/61356888c8.gif","user_gender":"male","is_leader":"Y"},{"user_id":"432","user_number":"66766971","user_nickname":"432浮球阀法发","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/23/1619149741205.png","user_gender":"female","is_leader":"N"},{"user_id":"1166","user_number":"66765857","user_nickname":"大桃子","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/20210527/1622097673132548.png","user_gender":"male","is_leader":"N"},{"user_id":"1158","user_number":"66751181","user_nickname":"我是大聪明","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/11/23/1637657248748.png","user_gender":"male","is_leader":"N"},{"user_id":"448","user_number":"66755527","user_nickname":"这是个新的","user_avatar":"https://tiantong-1259630769.cos.ap-guangzhou.myqcloud.com/image/2021/1/19/1611054374898.png","user_gender":"male","is_leader":"N"},{"user_id":"497","user_number":"66757471","user_nickname":"四九七","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/static/sex1.png","user_gender":"male","is_leader":"N"},{"user_id":"503","user_number":"66755158","user_nickname":"503","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/static/sex1.png","user_gender":"male","is_leader":"N"}]
         * organization_room_list : [{"room_id":"34","room_number":"22055167","room_name":"🙃 Happy","room_cover":"https://tiantong-1259630769.image.myqcloud.com/image/20210301/1614573052134515.jpeg","room_cover_gif":"","room_auth_flg":"Y","room_open_flg":"Y"},{"room_id":"33","room_number":"99999","room_name":"官方123","room_cover":"https://tiantong-1259630769.image.myqcloud.com/image/20210301/1614573092432385.jpeg","room_cover_gif":"","room_auth_flg":"N","room_open_flg":"Y"}]
         * apply_for_status : joined
         */

        private String organization_id;
        private String organization_user_id;
        private String organization_name;
        private String organization_cover;
        private String organization_manifesto;
        private String organization_create_time;
        private String organization_level;
        private String organization_level_icon;
        private String organization_user_role;
        private String apply_for_status;
        private List<OrganizationUserListBean> organization_user_list;
        private List<OrganizationRoomListBean> organization_room_list;
        private int exit_pay_coin;//退出公会需要的钻石
        private String exit_desc;//退出说明(exit_pay_coin>0时才有该字段，再申请退出公会时需要弹窗展示)
        private String exit_day_desc;
        ///当前登录用户是否有管理员设置权限，Y-有；N-无
        private String is_show_admin_role;
        ///当前用户是否管理员或公会会长，以此依据展示公会成员的管理按钮，Y-有；N-无
        private String is_admin;

        public String getExit_day_desc() {
            return exit_day_desc;
        }

        public void setExit_day_desc(String exit_day_desc) {
            this.exit_day_desc = exit_day_desc;
        }

        public String getOrganization_user_role() {
            return organization_user_role;
        }

        public void setOrganization_user_role(String organization_user_role) {
            this.organization_user_role = organization_user_role;
        }

        public int getExit_pay_coin() {
            return exit_pay_coin;
        }
        public boolean  isAdmin() {
            return "1".equals(organization_user_role);
        }

        public void setExit_pay_coin(int exit_pay_coin) {
            this.exit_pay_coin = exit_pay_coin;
        }

        public String getExit_desc() {
            return exit_desc;
        }

        public void setExit_desc(String exit_desc) {
            this.exit_desc = exit_desc;
        }

        public String getOrganization_id() {
            return organization_id;
        }

        public void setOrganization_id(String organization_id) {
            this.organization_id = organization_id;
        }

        public String getOrganization_user_id() {
            return organization_user_id;
        }

        public void setOrganization_user_id(String organization_user_id) {
            this.organization_user_id = organization_user_id;
        }

        public String getOrganization_name() {
            if (TextUtils.isEmpty(organization_name)) {
                organization_name = "";
            }
            return organization_name;
        }

        public void setOrganization_name(String organization_name) {
            this.organization_name = organization_name;
        }

        public String getOrganization_cover() {
            if (TextUtils.isEmpty(organization_cover)) {
                organization_cover = "";
            }
            return organization_cover;
        }

        public void setOrganization_cover(String organization_cover) {
            this.organization_cover = organization_cover;
        }

        public String getOrganization_manifesto() {
            if (TextUtils.isEmpty(organization_manifesto)) {
                organization_manifesto = "";
            }
            return organization_manifesto;
        }

        public void setOrganization_manifesto(String organization_manifesto) {
            this.organization_manifesto = organization_manifesto;
        }

        public String getOrganization_create_time() {
            return organization_create_time;
        }

        public void setOrganization_create_time(String organization_create_time) {
            this.organization_create_time = organization_create_time;
        }

        public String getOrganization_level() {
            return organization_level;
        }

        public void setOrganization_level(String organization_level) {
            this.organization_level = organization_level;
        }

        public String getOrganization_level_icon() {
            return organization_level_icon;
        }

        public void setOrganization_level_icon(String organization_level_icon) {
            this.organization_level_icon = organization_level_icon;
        }

        public String getApply_for_status() {
            return apply_for_status;
        }

        public void setApply_for_status(String apply_for_status) {
            this.apply_for_status = apply_for_status;
        }

        public List<OrganizationUserListBean> getOrganization_user_list() {
            return organization_user_list;
        }

        public void setOrganization_user_list(List<OrganizationUserListBean> organization_user_list) {
            this.organization_user_list = organization_user_list;
        }

        public List<OrganizationRoomListBean> getOrganization_room_list() {
            return organization_room_list;
        }

        public void setOrganization_room_list(List<OrganizationRoomListBean> organization_room_list) {
            this.organization_room_list = organization_room_list;
        }

        public String getIs_show_admin_role() {
            return is_show_admin_role;
        }

        public void setIs_show_admin_role(String is_show_admin_role) {
            this.is_show_admin_role = is_show_admin_role;
        }

        public String getIs_admin() {
            return is_admin;
        }

        public void setIs_admin(String is_admin) {
            this.is_admin = is_admin;
        }

        public static class OrganizationUserListBean {
            /**
             * user_id : 71
             * user_number : 66767212
             * user_nickname : Yy.小丸子酱
             * user_avatar : https://tiantong-1259630769.image.myqcloud.com/image/20210602/1622603686652979.jpeg
             * user_gender : female
             * is_leader : N
             */

            private String user_id;
            private String user_number;
            private String user_nickname;
            private HnColorfulNicknameBean user_colorful_nickname;
            private String user_avatar;
            private String user_gender;
            private String is_leader;
            private String user_role;
            private String enable_admin;
            ///是否有发红包的权限
            private String organization_red_envelope_flag;
            ///是否红包设置权限，Y-有；N-无
            private String is_show_red_envelope_role;

            public String getEnable_admin() {
                return enable_admin;
            }

            public void setEnable_admin(String enable_admin) {
                this.enable_admin = enable_admin;
            }

            public String getUser_role() {
                return user_role;
            }

            public void setUser_role(String user_role) {
                this.user_role = user_role;
            }

            public String getUser_id() {
                return user_id;
            }
            public boolean isAdmin() {
                return "100".equals(user_role);
            }
            public void setAdminState(boolean set) {
                user_role=String.valueOf(set?100:0);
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

            public String getUser_avatar() {
                return user_avatar;
            }

            public void setUser_avatar(String user_avatar) {
                this.user_avatar = user_avatar;
            }

            public String getUser_gender() {
                return user_gender;
            }

            public void setUser_gender(String user_gender) {
                this.user_gender = user_gender;
            }

            public String getIs_leader() {
                return is_leader;
            }

            public void setIs_leader(String is_leader) {
                this.is_leader = is_leader;
            }

            public String getOrganization_red_envelope_flag() {
                return organization_red_envelope_flag;
            }

            public void setOrganization_red_envelope_flag(String organization_red_envelope_flag) {
                this.organization_red_envelope_flag = organization_red_envelope_flag;
            }

            public boolean isRedEnvelopeRight() {
                return "Y".equalsIgnoreCase(organization_red_envelope_flag);
            }

            public String getIs_show_red_envelope_role() {
                return is_show_red_envelope_role;
            }

            public void setIs_show_red_envelope_role(String is_show_red_envelope_role) {
                this.is_show_red_envelope_role = is_show_red_envelope_role;
            }
        }

        public static class OrganizationRoomListBean {
            /**
             * room_id : 34
             * room_number : 22055167
             * room_name : 🙃 Happy
             * room_cover : https://tiantong-1259630769.image.myqcloud.com/image/20210301/1614573052134515.jpeg
             * room_cover_gif :
             * room_auth_flg : Y
             * room_open_flg : Y
             */

            private String room_id;
            private String room_number;
            private String room_name;
            private String room_cover;
            private String room_cover_gif;
            private String room_auth_flg;
            private String room_open_flg;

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

            public String getRoom_cover_gif() {
                return room_cover_gif;
            }

            public void setRoom_cover_gif(String room_cover_gif) {
                this.room_cover_gif = room_cover_gif;
            }

            public String getRoom_auth_flg() {
                return room_auth_flg;
            }

            public void setRoom_auth_flg(String room_auth_flg) {
                this.room_auth_flg = room_auth_flg;
            }

            public String getRoom_open_flg() {
                return room_open_flg;
            }

            public void setRoom_open_flg(String room_open_flg) {
                this.room_open_flg = room_open_flg;
            }
        }
    }
}
