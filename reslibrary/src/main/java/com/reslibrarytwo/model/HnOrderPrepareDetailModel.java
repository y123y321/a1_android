package com.reslibrarytwo.model;

import com.reslibrarytwo.bean.HnColorfulNicknameBean;

import java.util.List;

public class HnOrderPrepareDetailModel extends BaseResponseModel {


    /**
     * d : {"user_id":"14","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2020/03/12/1583983235804.png","user_nickname":"啦啦啦啦啊啊啊阿里啦","user_gender":"female","user_number":"22222","technicianList":[{"technician_id":"3","user_id":"14","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2020/03/12/1583983235804.png","user_nickname":"啦啦啦啦啊啊啊阿里啦","skill_icon":"http://yingyanlive-1256015004.image.myqcloud.com/image/20180418/1524019933186572.png","skill_name":"唱歌","technician_title":"","technician_voice_intro":"http://tiantong-1259630769.cos.ap-guangzhou.myqcloud.com/voice/2020/03/09/1583722480156.amr","technician_voice_duration":"7","technician_coin":"0","technician_score":"10.00","technician_order_number":"0"}],"technician_open_hour":"","technician_open_week":"","technician_coin":"0","discountList":[{"discount_name":"新人优惠10元","discount_expire_time":"1589600150","discount_coin_min":"0","discount_coin":"10","discount_sill_ids":"0"}]}
     * r : 19.912958145142ms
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
         * user_id : 14
         * user_avatar : https://tiantong-1259630769.image.myqcloud.com/image/2020/03/12/1583983235804.png
         * user_nickname : 啦啦啦啦啊啊啊阿里啦
         * user_gender : female
         * user_number : 22222
         * technicianList : [{"technician_id":"3","user_id":"14","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2020/03/12/1583983235804.png","user_nickname":"啦啦啦啦啊啊啊阿里啦","skill_icon":"http://yingyanlive-1256015004.image.myqcloud.com/image/20180418/1524019933186572.png","skill_name":"唱歌","technician_title":"","technician_voice_intro":"http://tiantong-1259630769.cos.ap-guangzhou.myqcloud.com/voice/2020/03/09/1583722480156.amr","technician_voice_duration":"7","technician_coin":"0","technician_score":"10.00","technician_order_number":"0"}]
         * technician_open_hour :
         * technician_open_week :
         * technician_coin : 0
         * discountList : [{"discount_name":"新人优惠10元","discount_expire_time":"1589600150","discount_coin_min":"0","discount_coin":"10","discount_sill_ids":"0"}]
         */

        private String user_id;
        private String user_avatar;
        private String user_nickname;
        private HnColorfulNicknameBean user_colorful_nickname;
        private String user_gender;
        private String user_number;
        private String technician_coin;
        private String skill_single_unit;
        private String skill_name;
        private String accept_minute;
        private String user_phone;
        private String duration_desc;
        private List<AccompanyTypeBean> accompany_type;
        private List<SkillUnitBean> skill_unit;
        private List<SkillPriceBean> skill_price;

        public String getDuration_desc() {
            return duration_desc;
        }

        public void setDuration_desc(String duration_desc) {
            this.duration_desc = duration_desc;
        }

        public List<AccompanyTypeBean> getAccompany_type() {
            return accompany_type;
        }

        public void setAccompany_type(List<AccompanyTypeBean> accompany_type) {
            this.accompany_type = accompany_type;
        }

        public List<SkillUnitBean> getSkill_unit() {
            return skill_unit;
        }

        public void setSkill_unit(List<SkillUnitBean> skill_unit) {
            this.skill_unit = skill_unit;
        }

        public List<SkillPriceBean> getSkill_price() {
            return skill_price;
        }

        public void setSkill_price(List<SkillPriceBean> skill_price) {
            this.skill_price = skill_price;
        }

        public String getUser_phone() {
            return user_phone;
        }

        public void setUser_phone(String user_phone) {
            this.user_phone = user_phone;
        }

        public String getAccept_minute() {
            return accept_minute;
        }

        public void setAccept_minute(String accept_minute) {
            this.accept_minute = accept_minute;
        }

        public String getSkill_name() {
            return skill_name;
        }

        public void setSkill_name(String skill_name) {
            this.skill_name = skill_name;
        }

        public String getSkill_single_unit() {
            return skill_single_unit;
        }

        public void setSkill_single_unit(String skill_single_unit) {
            this.skill_single_unit = skill_single_unit;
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

        public String getUser_gender() {
            return user_gender;
        }

        public void setUser_gender(String user_gender) {
            this.user_gender = user_gender;
        }

        public String getUser_number() {
            return user_number;
        }

        public void setUser_number(String user_number) {
            this.user_number = user_number;
        }

        public String getTechnician_coin() {
            return technician_coin;
        }

        public void setTechnician_coin(String technician_coin) {
            this.technician_coin = technician_coin;
        }

        public static class AccompanyTypeBean{
            private String id;
            private String name;
            private List<HnOrderPrepareDetailModel.DBean.SkillUnitBean> skill_unit;
            private boolean select;

            public List<HnOrderPrepareDetailModel.DBean.SkillUnitBean> getSkill_unit() {
                return skill_unit;
            }

            public void setSkill_unit(List<HnOrderPrepareDetailModel.DBean.SkillUnitBean> skill_unit) {
                this.skill_unit = skill_unit;
            }

            public boolean isSelect() {
                return select;
            }

            public void setSelect(boolean select) {
                this.select = select;
            }

            public String getName() {
                return name;
            }

            public void setName(String name) {
                this.name = name;
            }

            public String getId() {
                return id;
            }

            public void setId(String id) {
                this.id = id;
            }
        }
        public static class SkillUnitBean{
            private String skill_unit_id;
            private String skill_unit_name;
            private boolean select;

            public boolean isSelect() {
                return select;
            }

            public void setSelect(boolean select) {
                this.select = select;
            }

            public String getSkill_unit_id() {
                return skill_unit_id;
            }

            public void setSkill_unit_id(String skill_unit_id) {
                this.skill_unit_id = skill_unit_id;
            }

            public String getSkill_unit_name() {
                return skill_unit_name;
            }

            public void setSkill_unit_name(String skill_unit_name) {
                this.skill_unit_name = skill_unit_name;
            }
        }
        public static class SkillPriceBean{
            private String skill_price_id;
            private String accompany_type;
            private String skill_unit_id;
            private String skill_price;

            public String getSkill_price_id() {
                return skill_price_id;
            }

            public void setSkill_price_id(String skill_price_id) {
                this.skill_price_id = skill_price_id;
            }

            public String getAccompany_type() {
                return accompany_type;
            }

            public void setAccompany_type(String accompany_type) {
                this.accompany_type = accompany_type;
            }

            public String getSkill_unit_id() {
                return skill_unit_id;
            }

            public void setSkill_unit_id(String skill_unit_id) {
                this.skill_unit_id = skill_unit_id;
            }

            public String getSkill_price() {
                return skill_price;
            }

            public void setSkill_price(String skill_price) {
                this.skill_price = skill_price;
            }
        }
    }
}
