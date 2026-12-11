package com.reslibrarytwo.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;

import java.io.Serializable;
import java.util.List;

public class HnMySkillDetailModel extends BaseResponseModel {


    /**
     * d : {"technician_update_status":"Y","technician_coin":"30","technician_voice_intro":"http://tiantong-1259630769.cos.ap-guangzhou.myqcloud.com/voice/2020/03/12/1583983200189.amr","technician_voice_duration":"6","technician_intro":"可口可乐了看看","technician_user_top_flg":"N","technician_screenshot":"https://tiantong-1259630769.image.myqcloud.com/image/2020/03/12/1583983173651.png","skill_name":"王者荣耀","skill_single_unit":"半小时","skill_price_list":[{"skill_price":"10"},{"skill_price":"20"},{"skill_price":"30"},{"skill_price":"35"}]}
     * r : 17.289876937866ms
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
         * technician_update_status : Y
         * technician_coin : 30
         * technician_voice_intro : http://tiantong-1259630769.cos.ap-guangzhou.myqcloud.com/voice/2020/03/12/1583983200189.amr
         * technician_voice_duration : 6
         * technician_intro : 可口可乐了看看
         * technician_user_top_flg : N
         * technician_screenshot : https://tiantong-1259630769.image.myqcloud.com/image/2020/03/12/1583983173651.png
         * skill_name : 王者荣耀
         * skill_single_unit : 半小时
         * skill_price_list : [{"skill_price":"10"},{"skill_price":"20"},{"skill_price":"30"},{"skill_price":"35"}]
         */

        private String technician_update_status;
        private String technician_coin;
        private String technician_voice_intro;
        private String technician_voice_duration;
        private String technician_intro;
        private String technician_user_top_flg;
        private String technician_screenshot;
        private String technician_cover;
        private String skill_name;
        private String technician_title;
        private String skill_subtitle;
        private String skill_single_unit;
        private String technician_service_info;
        private List<SkillPriceListBean> skill_price_list;
        private List<SkillTagsBean> skill_tags;

        public List<SkillTagsBean> getSkill_tags() {
            return skill_tags;
        }

        public void setSkill_tags(List<SkillTagsBean> skill_tags) {
            this.skill_tags = skill_tags;
        }

        public String getTechnician_service_info() {
            return technician_service_info;
        }

        public void setTechnician_service_info(String technician_service_info) {
            this.technician_service_info = technician_service_info;
        }

        public String getTechnician_title() {
            return technician_title;
        }

        public void setTechnician_title(String technician_title) {
            this.technician_title = technician_title;
        }

        public String getSkill_subtitle() {
            return skill_subtitle;
        }

        public void setSkill_subtitle(String skill_subtitle) {
            this.skill_subtitle = skill_subtitle;
        }

        public String getTechnician_cover() {
            return technician_cover;
        }

        public void setTechnician_cover(String technician_cover) {
            this.technician_cover = technician_cover;
        }

        public String getTechnician_update_status() {
            return technician_update_status;
        }

        public void setTechnician_update_status(String technician_update_status) {
            this.technician_update_status = technician_update_status;
        }

        public String getTechnician_coin() {
            return technician_coin;
        }

        public void setTechnician_coin(String technician_coin) {
            this.technician_coin = technician_coin;
        }

        public String getTechnician_voice_intro() {
            return technician_voice_intro;
        }

        public void setTechnician_voice_intro(String technician_voice_intro) {
            this.technician_voice_intro = technician_voice_intro;
        }

        public String getTechnician_voice_duration() {
            return technician_voice_duration;
        }

        public void setTechnician_voice_duration(String technician_voice_duration) {
            this.technician_voice_duration = technician_voice_duration;
        }

        public String getTechnician_intro() {
            if (TextUtils.isEmpty(technician_intro)){
                return "";
            }
            return technician_intro;
        }

        public void setTechnician_intro(String technician_intro) {
            this.technician_intro = technician_intro;
        }

        public String getTechnician_user_top_flg() {
            return technician_user_top_flg;
        }

        public void setTechnician_user_top_flg(String technician_user_top_flg) {
            this.technician_user_top_flg = technician_user_top_flg;
        }

        public String getTechnician_screenshot() {
            return technician_screenshot;
        }

        public void setTechnician_screenshot(String technician_screenshot) {
            this.technician_screenshot = technician_screenshot;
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

        public List<SkillPriceListBean> getSkill_price_list() {
            return skill_price_list;
        }

        public void setSkill_price_list(List<SkillPriceListBean> skill_price_list) {
            this.skill_price_list = skill_price_list;
        }

        public static class SkillPriceListBean implements Parcelable {
            /**
             * skill_price : 10
             */

            private String skill_price;

            protected SkillPriceListBean(Parcel in) {
                skill_price = in.readString();
            }

            @Override
            public void writeToParcel(Parcel dest, int flags) {
                dest.writeString(skill_price);
            }

            @Override
            public int describeContents() {
                return 0;
            }

            public static final Creator<SkillPriceListBean> CREATOR = new Creator<SkillPriceListBean>() {
                @Override
                public SkillPriceListBean createFromParcel(Parcel in) {
                    return new SkillPriceListBean(in);
                }

                @Override
                public SkillPriceListBean[] newArray(int size) {
                    return new SkillPriceListBean[size];
                }
            };

            public String getSkill_price() {
                return skill_price;
            }

            public void setSkill_price(String skill_price) {
                this.skill_price = skill_price;
            }
        }

        public static class SkillTagsBean {
            private String text;
            private String select;

            public String getSelect() {
                return select;
            }

            public void setSelect(String select) {
                this.select = select;
            }

            public String getText() {
                return text;
            }

            public void setText(String text) {
                this.text = text;
            }
        }
    }
}
