package com.reslibrarytwo.model;

public class HnMessageUnredModel extends BaseResponseModel {

    /**
     * d : {"system_message_unread":0,"system_notify_unread":0,"dynamic_message_unread":0,"follow_unread":0,"posts_unread":0,"system_message_last_content":"您的技能信息修改审核通过","system_message_last_time":0,"system_notify_last_content":"","system_notify_last_time":0,"dynamic_message_last_content":"新关注消息","dynamic_message_last_time":1586940902}
     * r : 18.850803375244ms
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
         * system_message_unread : 0
         * system_notify_unread : 0
         * dynamic_message_unread : 0
         * follow_unread : 0
         * posts_unread : 0
         * system_message_last_content : 您的技能信息修改审核通过
         * system_message_last_time : 0
         * system_notify_last_content :
         * system_notify_last_time : 0
         * dynamic_message_last_content : 新关注消息
         * dynamic_message_last_time : 1586940902
         */

        private int system_message_unread;
        private int system_notify_unread;
        private int dynamic_message_unread;
        private int follow_unread;
        private int posts_unread;
        private String system_message_last_content;
        private int system_message_last_time;
        private String system_notify_last_content;
        private int system_notify_last_time;
        private String dynamic_message_last_content;
        private int dynamic_message_last_time;
        private int stranger_msg_unread_num;

        private int order_demand_unread;
        private String order_demand_last_content;
        private long order_demand_last_time;

        public int getOrder_demand_unread() {
            return order_demand_unread;
        }

        public void setOrder_demand_unread(int order_demand_unread) {
            this.order_demand_unread = order_demand_unread;
        }

        public int getStranger_msg_unread_num() {
            return stranger_msg_unread_num;
        }

        public void setStranger_msg_unread_num(int stranger_msg_unread_num) {
            this.stranger_msg_unread_num = stranger_msg_unread_num;
        }

        public String getOrder_demand_last_content() {
            return order_demand_last_content;
        }

        public void setOrder_demand_last_content(String order_demand_last_content) {
            this.order_demand_last_content = order_demand_last_content;
        }

        public long getOrder_demand_last_time() {
            return order_demand_last_time;
        }

        public void setOrder_demand_last_time(long order_demand_last_time) {
            this.order_demand_last_time = order_demand_last_time;
        }

        public int getSystem_message_unread() {
            return system_message_unread;
        }

        public void setSystem_message_unread(int system_message_unread) {
            this.system_message_unread = system_message_unread;
        }

        public int getSystem_notify_unread() {
            return system_notify_unread;
        }

        public void setSystem_notify_unread(int system_notify_unread) {
            this.system_notify_unread = system_notify_unread;
        }

        public int getDynamic_message_unread() {
            return dynamic_message_unread;
        }

        public void setDynamic_message_unread(int dynamic_message_unread) {
            this.dynamic_message_unread = dynamic_message_unread;
        }

        public int getFollow_unread() {
            return follow_unread;
        }

        public void setFollow_unread(int follow_unread) {
            this.follow_unread = follow_unread;
        }

        public int getPosts_unread() {
            return posts_unread;
        }

        public void setPosts_unread(int posts_unread) {
            this.posts_unread = posts_unread;
        }

        public String getSystem_message_last_content() {
            return system_message_last_content;
        }

        public void setSystem_message_last_content(String system_message_last_content) {
            this.system_message_last_content = system_message_last_content;
        }

        public int getSystem_message_last_time() {
            return system_message_last_time;
        }

        public void setSystem_message_last_time(int system_message_last_time) {
            this.system_message_last_time = system_message_last_time;
        }

        public String getSystem_notify_last_content() {
            return system_notify_last_content;
        }

        public void setSystem_notify_last_content(String system_notify_last_content) {
            this.system_notify_last_content = system_notify_last_content;
        }

        public int getSystem_notify_last_time() {
            return system_notify_last_time;
        }

        public void setSystem_notify_last_time(int system_notify_last_time) {
            this.system_notify_last_time = system_notify_last_time;
        }

        public String getDynamic_message_last_content() {
            return dynamic_message_last_content;
        }

        public void setDynamic_message_last_content(String dynamic_message_last_content) {
            this.dynamic_message_last_content = dynamic_message_last_content;
        }

        public int getDynamic_message_last_time() {
            return dynamic_message_last_time;
        }

        public void setDynamic_message_last_time(int dynamic_message_last_time) {
            this.dynamic_message_last_time = dynamic_message_last_time;
        }
    }
}
