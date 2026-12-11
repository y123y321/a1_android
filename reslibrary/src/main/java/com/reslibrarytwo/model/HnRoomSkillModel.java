package com.reslibrarytwo.model;

import java.util.List;

public class HnRoomSkillModel extends BaseResponseModel {


    /**
     * d : {"list":[{"skill_id":"26","skill_name":"虚拟恋人","skill_icon":"https://tiantong-1259630769.image.myqcloud.com/image/20210521/1621568144135078.png"},{"skill_id":"27","skill_name":"倾情语聊","skill_icon":"https://tiantong-1259630769.image.myqcloud.com/image/20210521/1621568218457665.png"},{"skill_id":"28","skill_name":"治愈树洞","skill_icon":"https://tiantong-1259630769.image.myqcloud.com/image/20210521/1621568300597043.png"},{"skill_id":"29","skill_name":"小闹钟","skill_icon":"https://tiantong-1259630769.image.myqcloud.com/image/20210521/1621568310127516.png"},{"skill_id":"30","skill_name":"游戏开黑","skill_icon":"https://tiantong-1259630769.image.myqcloud.com/image/20210521/1621568321792540.png"},{"skill_id":"31","skill_name":"七夕孤寡","skill_icon":"https://tiantong-1259630769.image.myqcloud.com/image/20210810/1628582213694496.png"}]}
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
             * skill_id : 26
             * skill_name : 虚拟恋人
             * skill_icon : https://tiantong-1259630769.image.myqcloud.com/image/20210521/1621568144135078.png
             */

            private String skill_id;
            private String skill_name;
            private String skill_icon;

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

            public String getSkill_icon() {
                return skill_icon;
            }

            public void setSkill_icon(String skill_icon) {
                this.skill_icon = skill_icon;
            }
        }
    }
}
