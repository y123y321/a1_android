package com.reslibrarytwo.model;

import com.reslibrarytwo.bean.HnColorfulNicknameBean;

import java.util.List;

/**
 */

public class HnRoomPubMsgModle extends BaseResponseModel {

    /**
     * d : {"list":[{"user_id":"63","user_avatar":"http://thirdwx.qlogo.cn/mmopen/vi_32/XN5JWV1ScFoSgrVLRTicVFaM233UtlRNtSRMsfER9S6RUO3x5I3N2QpbjJqUQGfribp14qpjxEyMoTxkMrjqPovQ/132","user_nickname":"hhhhh","content":"格鲁特","user_role_flg":"normal"},{"user_id":"63","user_avatar":"http://thirdwx.qlogo.cn/mmopen/vi_32/XN5JWV1ScFoSgrVLRTicVFaM233UtlRNtSRMsfER9S6RUO3x5I3N2QpbjJqUQGfribp14qpjxEyMoTxkMrjqPovQ/132","user_nickname":"hhhhh","content":"啦咯啦咯了起来","user_role_flg":"normal"}]}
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
        private LastGiftBean last_gift;

        public LastGiftBean getLast_gift() {
            return last_gift;
        }

        public void setLast_gift(LastGiftBean last_gift) {
            this.last_gift = last_gift;
        }

        public List<ListBean> getList() {
            return list;
        }

        public void setList(List<ListBean> list) {
            this.list = list;
        }

        public static class ListBean {
            /**
             * user_id : 63
             * user_avatar : http://thirdwx.qlogo.cn/mmopen/vi_32/XN5JWV1ScFoSgrVLRTicVFaM233UtlRNtSRMsfER9S6RUO3x5I3N2QpbjJqUQGfribp14qpjxEyMoTxkMrjqPovQ/132
             * user_nickname : hhhhh
             * content : 格鲁特
             * user_role_flg : normal
             */

            private String user_id;
            private String user_number;

            private String user_avatar;
            private String user_nickname;
            private HnColorfulNicknameBean user_colorful_nickname;
            private String content;
            private String user_gender;
            private String user_role_flg;
            private String user_show_new = "N";
            private String user_radio_guard_top_flg;
            private String user_rich_level;
            private String user_charm_level;
            private String user_nobility_source;

            public String getUser_nobility_source() {
                return user_nobility_source;
            }

            public void setUser_nobility_source(String user_nobility_source) {
                this.user_nobility_source = user_nobility_source;
            }

            public String getUser_number() {
                return user_number;
            }

            public void setUser_number(String user_number) {
                this.user_number = user_number;
            }

            public String getUser_radio_guard_top_flg() {
                return user_radio_guard_top_flg;
            }

            public void setUser_radio_guard_top_flg(String user_radio_guard_top_flg) {
                this.user_radio_guard_top_flg = user_radio_guard_top_flg;
            }

            public String getUser_show_new() {

                return user_show_new;
            }

            public boolean getUserShowNew() {
                if ("Y".equals(user_show_new))
                    return true;
                return false;
            }

            public void setUser_show_new(String user_show_new) {
                this.user_show_new = user_show_new;
            }

            public String getUser_gender() {
                return user_gender;
            }

            public String getUser_rich_level() {
                return user_rich_level;
            }

            public void setUser_rich_level(String user_rich_level) {
                this.user_rich_level = user_rich_level;
            }

            public String getUser_charm_level() {
                return user_charm_level;
            }

            public void setUser_charm_level(String user_charm_level) {
                this.user_charm_level = user_charm_level;
            }

            public void setUser_gender(String user_gender) {
                this.user_gender = user_gender;
            }

            public String getUser_id() {
                return user_id;
            }

            public void setUser_id(String user_id) {
                this.user_id = user_id;
            }

            public String getUser_avatar() {
                return user_avatar;
            }

            public void setUser_avatar(String user_avatar) {
                this.user_avatar = user_avatar;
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

            public String getContent() {
                return content;
            }

            public void setContent(String content) {
                this.content = content;
            }

            public String getUser_role_flg() {
                return user_role_flg;
            }

            public void setUser_role_flg(String user_role_flg) {
                this.user_role_flg = user_role_flg;
            }
        }

        public static class LastGiftBean{
            private String send_user_id;
            private String send_user_nickname;
            private String get_user_id;
            private String get_user_nickname;
            private String gift_logo;
            private String gift_name;
            private String gift_coin;
            private String gift_number;

            public String getSend_user_id() {
                return send_user_id;
            }

            public void setSend_user_id(String send_user_id) {
                this.send_user_id = send_user_id;
            }

            public String getSend_user_nickname() {
                return send_user_nickname;
            }

            public void setSend_user_nickname(String send_user_nickname) {
                this.send_user_nickname = send_user_nickname;
            }

            public String getGet_user_id() {
                return get_user_id;
            }

            public void setGet_user_id(String get_user_id) {
                this.get_user_id = get_user_id;
            }

            public String getGet_user_nickname() {
                return get_user_nickname;
            }

            public void setGet_user_nickname(String get_user_nickname) {
                this.get_user_nickname = get_user_nickname;
            }

            public String getGift_logo() {
                return gift_logo;
            }

            public void setGift_logo(String gift_logo) {
                this.gift_logo = gift_logo;
            }

            public String getGift_name() {
                return gift_name;
            }

            public void setGift_name(String gift_name) {
                this.gift_name = gift_name;
            }

            public String getGift_coin() {
                return gift_coin;
            }

            public void setGift_coin(String gift_coin) {
                this.gift_coin = gift_coin;
            }

            public String getGift_number() {
                return gift_number;
            }

            public void setGift_number(String gift_number) {
                this.gift_number = gift_number;
            }
        }
    }
}
