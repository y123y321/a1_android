package com.reslibrarytwo.model;

import android.os.Parcel;
import android.os.Parcelable;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class HnSkillTypeConfigModel extends BaseResponseModel {


    /**
     * d : {"list":[{"accompany_type":"文字+语音条","accompany_duration":[{"skill_price":"5","skill_unit_name":"1小时","selected":"Y","skill_unit_id":"86"},{"skill_price":"30","skill_unit_name":"一周","selected":"Y","skill_unit_id":"94"}],"min_price":"5","selected":"Y","id":"0"},{"accompany_type":"连麦","accompany_duration":[{"skill_price":"5","skill_unit_name":"1小时","selected":"Y","skill_unit_id":"86"},{"skill_price":"30","skill_unit_name":"一周","selected":"Y","skill_unit_id":"94"}],"min_price":"15","selected":"Y","id":"1"}]}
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

        public List<ListBean> getList() {
            return list;
        }

        public void setList(List<ListBean> list) {
            this.list = list;
        }

        public static class ListBean {
            /**
             * accompany_type : 文字+语音条
             * accompany_duration : [{"skill_price":"5","skill_unit_name":"1小时","selected":"Y","skill_unit_id":"86"},{"skill_price":"30","skill_unit_name":"一周","selected":"Y","skill_unit_id":"94"}]
             * min_price : 5
             * selected : Y
             * id : 0
             */

            private String accompany_type;
            private String min_price;
            private String selected;
            private String id;
            private ArrayList<AccompanyDurationBean> accompany_duration;

            public String getAccompany_type() {
                return accompany_type;
            }

            public void setAccompany_type(String accompany_type) {
                this.accompany_type = accompany_type;
            }

            public String getMin_price() {
                return min_price;
            }

            public void setMin_price(String min_price) {
                this.min_price = min_price;
            }

            public String getSelected() {
                return selected;
            }

            public void setSelected(String selected) {
                this.selected = selected;
            }

            public String getId() {
                return id;
            }

            public void setId(String id) {
                this.id = id;
            }

            public ArrayList<AccompanyDurationBean> getAccompany_duration() {
                return accompany_duration;
            }

            public void setAccompany_duration(ArrayList<AccompanyDurationBean> accompany_duration) {
                this.accompany_duration = accompany_duration;
            }

            public static class AccompanyDurationBean implements Serializable {
                /**
                 * skill_price : 5
                 * skill_unit_name : 1小时
                 * selected : Y
                 * skill_unit_id : 86
                 */

                private String skill_price;
                private String skill_unit_name;
                private String selected;
                private String skill_unit_id;


                public String getSkill_price() {
                    return skill_price;
                }

                public void setSkill_price(String skill_price) {
                    this.skill_price = skill_price;
                }

                public String getSkill_unit_name() {
                    return skill_unit_name;
                }

                public void setSkill_unit_name(String skill_unit_name) {
                    this.skill_unit_name = skill_unit_name;
                }

                public String getSelected() {
                    return selected;
                }

                public void setSelected(String selected) {
                    this.selected = selected;
                }

                public String getSkill_unit_id() {
                    return skill_unit_id;
                }

                public void setSkill_unit_id(String skill_unit_id) {
                    this.skill_unit_id = skill_unit_id;
                }
            }
        }
    }
}
