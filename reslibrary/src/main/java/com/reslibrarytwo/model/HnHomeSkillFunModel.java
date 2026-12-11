package com.reslibrarytwo.model;

import android.text.TextUtils;

import com.chad.library.adapter.base.entity.MultiItemEntity;

import java.util.ArrayList;
import java.util.List;

public class HnHomeSkillFunModel extends BaseResponseModel {
    public static final int TYPE_Top=1;
    public static final int TYPE_Bottom=2;
    public static final int TYPE_Banner=3;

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

        public static class ListBean  implements MultiItemEntity{
            /**
             * icon_v2 :
             * icon_v3 :
             * title_name : 速配交友
             * slogan : 遇见更懂你的人
             * text_color : 1
             * target_type : quick_match
             * position : 1
             * target_id : 2
             * page_id : index_top_skill_1
             */

            private String icon_v2;
            private String icon_v3;
            private String title_name;
            private String slogan;
            private String text_color;
            private String target_type;
            private String target_id;
            private String page_id;
            private String skill_detail_bg_color;
            private List<RoomListBean> room_list;

            public ListBean() {
            }

            public ListBean(int type) {
                this.type = type;
            }

            public List<RoomListBean> getRoom_list() {
                if (room_list == null){
                    room_list = new ArrayList<>();
                }
                return room_list;
            }

            public void setRoom_list(List<RoomListBean> room_list) {
                this.room_list = room_list;
            }

            public String getSkill_detail_bg_color() {
                return skill_detail_bg_color;
            }

            public void setSkill_detail_bg_color(String skill_detail_bg_color) {
                this.skill_detail_bg_color = skill_detail_bg_color;
            }

            private int type=TYPE_Top;

            @Override
            public int getItemType() {
                return type;
            }

            public int getType() {
                return type;
            }

            public void setType(int type) {
                this.type = type;
            }

            public String getIcon_v2() {
                return icon_v2;
            }

            public void setIcon_v2(String icon_v2) {
                this.icon_v2 = icon_v2;
            }

            public String getIcon_v3() {
                return icon_v3;
            }

            public void setIcon_v3(String icon_v3) {
                this.icon_v3 = icon_v3;
            }

            public String getTitle_name() {
                return title_name;
            }

            public void setTitle_name(String title_name) {
                this.title_name = title_name;
            }

            public String getSlogan() {
                if (!TextUtils.isEmpty(slogan)){
                    if (slogan.contains("**")){
                        slogan = slogan.replace("**","\n");
                    }
                }
                return slogan;
            }

            public void setSlogan(String slogan) {
                this.slogan = slogan;
            }

            public String getText_color() {
                return text_color;
            }

            public void setText_color(String text_color) {
                this.text_color = text_color;
            }

            public String getTarget_type() {
                return target_type;
            }

            public void setTarget_type(String target_type) {
                this.target_type = target_type;
            }



            public String getTarget_id() {
                return target_id;
            }

            public void setTarget_id(String target_id) {
                this.target_id = target_id;
            }

            public String getPage_id() {
                return page_id;
            }

            public void setPage_id(String page_id) {
                this.page_id = page_id;
            }

            public static class RoomListBean{

                private String room_id;
                private String room_name;
                private String slogan;
                private String room_cover;

                public String getRoom_cover() {
                    return room_cover;
                }

                public void setRoom_cover(String room_cover) {
                    this.room_cover = room_cover;
                }

                public String getRoom_id() {
                    return room_id;
                }

                public void setRoom_id(String room_id) {
                    this.room_id = room_id;
                }

                public String getRoom_name() {
                    return room_name;
                }

                public void setRoom_name(String room_name) {
                    this.room_name = room_name;
                }

                public String getSlogan() {
                    return slogan;
                }

                public void setSlogan(String slogan) {
                    this.slogan = slogan;
                }
            }


        }
    }
}
