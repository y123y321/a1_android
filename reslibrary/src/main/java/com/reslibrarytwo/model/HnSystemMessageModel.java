package com.reslibrarytwo.model;

import android.text.TextUtils;

import com.chad.library.adapter.base.entity.MultiItemEntity;

import java.util.List;

/**
 */

public class HnSystemMessageModel extends BaseResponseModel {
    public static final int Cover=1;
    public static final int NoCover=2;

    /**
     * d : {"list":[{"title":"这是系统消息","content":"这是系统消息这是系统消息","target_url":"","type":"general","update_time":"1561522225"}]}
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

        public static class ListBean implements MultiItemEntity {
            /**
             * title : 这是系统消息
             * content : 这是系统消息这是系统消息
             * target_url :
             * type : general
             * update_time : 1561522225
             */


            private String title;
            private String content;
            private String target_url;

            private String cover;
            private String type;
            private String update_time;
            private String status;
            private String system_message_id;
            private String target_id;
            private String user_system_message_extra;

            public String getUser_system_message_extra() {
                return user_system_message_extra;
            }

            public void setUser_system_message_extra(String user_system_message_extra) {
                this.user_system_message_extra = user_system_message_extra;
            }


            private List<HnSystemMessageItemBean> itemBeans;

            public List<HnSystemMessageItemBean> getItemBeans() {
                return itemBeans;
            }

            public void setItemBeans(List<HnSystemMessageItemBean> itemBeans) {
                this.itemBeans = itemBeans;
            }

            public String getCover() {
                return cover;
            }

            public void setCover(String cover) {
                this.cover = cover;
            }

            public String getSystem_message_id() {
                return system_message_id;
            }

            public void setSystem_message_id(String system_message_id) {
                this.system_message_id = system_message_id;
            }

            public String getTarget_id() {
                return target_id;
            }

            public void setTarget_id(String target_id) {
                this.target_id = target_id;
            }

            public String getStatus() {
                return status;
            }

            public void setStatus(String status) {
                this.status = status;
            }

            public String getTitle() {
                return title;
            }

            public void setTitle(String title) {
                this.title = title;
            }

            public String getContent() {
                return content;
            }

            public void setContent(String content) {
                this.content = content;
            }

            public String getTarget_url() {
                return target_url;
            }

            public void setTarget_url(String target_url) {
                this.target_url = target_url;
            }

            public String getType() {
                return type;
            }

            public void setType(String type) {
                this.type = type;
            }

            public String getUpdate_time() {
                return update_time;
            }

            public void setUpdate_time(String update_time) {
                this.update_time = update_time;
            }

            public static class TextWithColorBean{
                //,隔开有复数个
                private String text_flg;
                private String text_color;
                private String text_url;


                public String getText_flg() {
                    return text_flg;
                }

                public void setText_flg(String text_flg) {
                    this.text_flg = text_flg;
                }

                public String getText_color() {
                    return text_color;
                }

                public void setText_color(String text_color) {
                    this.text_color = text_color;
                }

                public String getText_url() {
                    return text_url;
                }

                public void setText_url(String text_url) {
                    this.text_url = text_url;
                }
            }


            @Override
            public int getItemType() {
                if(!"list".equals(type)||TextUtils.isEmpty(content)){
                    return NoCover;
                }
                return Cover;
            }
        }
    }
}
