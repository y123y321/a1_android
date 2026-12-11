package com.reslibrarytwo.bean;

import com.reslibrarytwo.model.HnSkillOrderCenterModel;

/**
 */

public class HnImMessageBean {


    /**
     * type : system
     * msg :
     * data : {"title":"1111","content":"1","type":"recharge","create_time":"1531969870","extra":{"user_coin":"100"}}
     */

    private String type;
    private String msg;
    private long time;
    private DataBean data;

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public long getTime() {
        return time;
    }

    public void setTime(long time) {
        this.time = time;
    }

    public DataBean getData() {
        return data;
    }

    public void setData(DataBean data) {
        this.data = data;
    }

    public static class DataBean {
        /**
         * title : 1111
         * content : 1
         * type : recharge
         * create_time : 1531969870
         * extra : {"user_coin":"100"}
         */

        private String title;
        private String switch_mall;
        private String switch_gift;
        private String content;
        private String scalar;
        private String type;
        private String create_time;
        private String target_url;
        private ExtraBean extra;

        //公告消息
        private String user_id;
        private String user_avatar;
        private String user_nickname;
        private HnColorfulNicknameBean user_colorful_nickname;
        private String update_time;

        private String from_user_id;
        private String to_user_id;
        private long MsgSeq;

        //红包
        private String rand_reward_id;
        private String rand_reward_name;
        private String rand_reward_title;
        private String rand_reward_cover;
        private String room_ids;
        private String msg_show;

        private int end_duration;
        private int start_duration;

        private String id;
        private String state;

        private String ornament_id;
        private String ornament_source;
        private String ornament_static_img;

        public String getSwitch_mall() {
            return switch_mall;
        }

        public void setSwitch_mall(String switch_mall) {
            this.switch_mall = switch_mall;
        }

        public String getSwitch_gift() {
            return switch_gift;
        }

        public void setSwitch_gift(String switch_gift) {
            this.switch_gift = switch_gift;
        }

        private HnSkillOrderCenterModel.DBean.ListBean order_center;

        public HnSkillOrderCenterModel.DBean.ListBean getOrder_center() {
            return order_center;
        }

        public void setOrder_center(HnSkillOrderCenterModel.DBean.ListBean order_center) {
            this.order_center = order_center;
        }

        public String getOrnament_source() {
            return ornament_source;
        }

        public void setOrnament_source(String ornament_source) {
            this.ornament_source = ornament_source;
        }

        public String getOrnament_id() {
            return ornament_id;
        }

        public void setOrnament_id(String ornament_id) {
            this.ornament_id = ornament_id;
        }

        public String getOrnament_static_img() {
            return ornament_static_img;
        }

        public void setOrnament_static_img(String ornament_static_img) {
            this.ornament_static_img = ornament_static_img;
        }

        public String getState() {
            return state;
        }

        public void setState(String state) {
            this.state = state;
        }

        public String getId() {
            return id;
        }

        public void setId(String id) {
            this.id = id;
        }

        public String getMsg_show() {
            return msg_show;
        }

        public void setMsg_show(String msg_show) {
            this.msg_show = msg_show;
        }

        public int getEnd_duration() {
            return end_duration;
        }

        public void setEnd_duration(int end_duration) {
            this.end_duration = end_duration;
        }

        public int getStart_duration() {
            return start_duration;
        }

        public void setStart_duration(int start_duration) {
            this.start_duration = start_duration;
        }

        public String getRand_reward_id() {
            return rand_reward_id;
        }

        public void setRand_reward_id(String rand_reward_id) {
            this.rand_reward_id = rand_reward_id;
        }

        public String getRand_reward_name() {
            return rand_reward_name;
        }

        public void setRand_reward_name(String rand_reward_name) {
            this.rand_reward_name = rand_reward_name;
        }

        public String getRand_reward_title() {
            return rand_reward_title;
        }

        public void setRand_reward_title(String rand_reward_title) {
            this.rand_reward_title = rand_reward_title;
        }

        public String getRand_reward_cover() {
            return rand_reward_cover;
        }

        public void setRand_reward_cover(String rand_reward_cover) {
            this.rand_reward_cover = rand_reward_cover;
        }

        public String getRoom_ids() {
            return room_ids;
        }

        public void setRoom_ids(String room_ids) {
            this.room_ids = room_ids;
        }

        public String getFrom_user_id() {
            return from_user_id;
        }

        public void setFrom_user_id(String from_user_id) {
            this.from_user_id = from_user_id;
        }

        public String getTo_user_id() {
            return to_user_id;
        }

        public void setTo_user_id(String to_user_id) {
            this.to_user_id = to_user_id;
        }

        public long getMsgSeq() {
            return MsgSeq;
        }

        public void setMsgSeq(long msgSeq) {
            MsgSeq = msgSeq;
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

        public String getUpdate_time() {
            return update_time;
        }

        public void setUpdate_time(String update_time) {
            this.update_time = update_time;
        }

        public String getTarget_url() {
            return target_url;
        }

        public void setTarget_url(String target_url) {
            this.target_url = target_url;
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

        public String getScalar() {
            return scalar;
        }

        public void setScalar(String scalar) {
            this.scalar = scalar;
        }

        public String getType() {
            return type;
        }

        public void setType(String type) {
            this.type = type;
        }

        public String getCreate_time() {
            return create_time;
        }

        public void setCreate_time(String create_time) {
            this.create_time = create_time;
        }

        public ExtraBean getExtra() {
            return extra;
        }

        public void setExtra(ExtraBean extra) {
            this.extra = extra;
        }

        public static class ExtraBean {
            /**
             * user_coin : 100
             */
            private String technician_order_id ;
            private String user_coin;
            private String user_technician_coin;

            public String getTechnician_order_id() {
                return technician_order_id;
            }

            public void setTechnician_order_id(String technician_order_id) {
                this.technician_order_id = technician_order_id;
            }

            public String getUser_technician_coin() {
                return user_technician_coin;
            }

            public void setUser_technician_coin(String user_technician_coin) {
                this.user_technician_coin = user_technician_coin;
            }

            public String getUser_coin() {
                return user_coin;
            }

            public void setUser_coin(String user_coin) {
                this.user_coin = user_coin;
            }
        }
    }
}
