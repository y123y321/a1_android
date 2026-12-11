package com.reslibrarytwo.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;

import java.util.List;

public class HnRoomOrderSkillModel extends BaseResponseModel {


    /**
     * d : {"list":[{"skill_id":"1","skill_name":"游戏","max_price":"300","min_price":"1"},{"skill_id":"2","skill_name":"王者荣耀","max_price":"300","min_price":"1"},{"skill_id":"3","skill_name":"娱乐","max_price":"300","min_price":"1"},{"skill_id":"4","skill_name":"唱歌","max_price":"300","min_price":"1"},{"skill_id":"5","skill_name":"和平精英","max_price":"300","min_price":"1"},{"skill_id":"6","skill_name":"英雄联盟","max_price":"300","min_price":"1"},{"skill_id":"7","skill_name":"哄睡","max_price":"300","min_price":"1"},{"skill_id":"8","skill_name":"叫醒","max_price":"300","min_price":"1"},{"skill_id":"9","skill_name":"声音鉴定","max_price":"300","min_price":"1"},{"skill_id":"10","skill_name":"心理咨询","max_price":"300","min_price":"1"},{"skill_id":"11","skill_name":"运势评测","max_price":"300","min_price":"1"}]}
     * r : 17.489910125732ms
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

        public static class ListBean implements Parcelable {
            /**
             * skill_id : 1
             * skill_name : 游戏
             * max_price : 300
             * min_price : 1
             */

            private String skill_id;
            private String skill_name;
            private String max_price;
            private String min_price;
            private List<SkillTypeBean> skill_accompany_type;
            private List<SkillUnitBean> skill_unit;

            protected ListBean(Parcel in) {
                skill_id = in.readString();
                skill_name = in.readString();
                max_price = in.readString();
                min_price = in.readString();
            }

            @Override
            public void writeToParcel(Parcel dest, int flags) {
                dest.writeString(skill_id);
                dest.writeString(skill_name);
                dest.writeString(max_price);
                dest.writeString(min_price);
            }

            @Override
            public int describeContents() {
                return 0;
            }

            public static final Creator<ListBean> CREATOR = new Creator<ListBean>() {
                @Override
                public ListBean createFromParcel(Parcel in) {
                    return new ListBean(in);
                }

                @Override
                public ListBean[] newArray(int size) {
                    return new ListBean[size];
                }
            };

            public List<SkillUnitBean> getSkill_unit() {
                return skill_unit;
            }

            public void setSkill_unit(List<SkillUnitBean> skill_unit) {
                this.skill_unit = skill_unit;
            }

            public List<SkillTypeBean> getSkill_accompany_type() {
                return skill_accompany_type;
            }

            public void setSkill_accompany_type(List<SkillTypeBean> skill_accompany_type) {
                this.skill_accompany_type = skill_accompany_type;
            }

            public String getSkill_id() {
                return skill_id;
            }

            public void setSkill_id(String skill_id) {
                this.skill_id = skill_id;
            }

            public String getSkill_name() {
                return skill_name;
            }

            public void setSkill_name(String skill_name) {
                this.skill_name = skill_name;
            }

            public String getMax_price() {
                if(TextUtils.isEmpty(max_price))max_price="0";
                return max_price;
            }

            public void setMax_price(String max_price) {
                this.max_price = max_price;
            }

            public String getMin_price() {
                if(TextUtils.isEmpty(min_price))min_price="0";
                return min_price;
            }

            public void setMin_price(String min_price) {
                this.min_price = min_price;
            }

            public static class SkillTypeBean{
                private String id;
                private String name;

                public String getId() {
                    return id;
                }

                public void setId(String id) {
                    this.id = id;
                }

                public String getName() {
                    return name;
                }

                public void setName(String name) {
                    this.name = name;
                }
            }

            public static class SkillUnitBean{
                private String skill_unit_id;
                private String skill_unit_skill_id;
                private String skill_unit_name;

                public String getSkill_unit_id() {
                    return skill_unit_id;
                }

                public void setSkill_unit_id(String skill_unit_id) {
                    this.skill_unit_id = skill_unit_id;
                }

                public String getSkill_unit_skill_id() {
                    return skill_unit_skill_id;
                }

                public void setSkill_unit_skill_id(String skill_unit_skill_id) {
                    this.skill_unit_skill_id = skill_unit_skill_id;
                }

                public String getSkill_unit_name() {
                    return skill_unit_name;
                }

                public void setSkill_unit_name(String skill_unit_name) {
                    this.skill_unit_name = skill_unit_name;
                }
            }
        }
    }
}
