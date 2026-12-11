package com.reslibrarytwo.model;

import android.os.Parcel;
import android.os.Parcelable;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 */

public class HnTaskDetailModel extends BaseResponseModel {
    public static final String Task_Daily_Room_Buy_Gift = "task_daily_room_buy_gift";//房间里赠送1个钻石礼物
    public static final String Task_Daily_Room_Send_Chat = "task_daily_room_send_chat";//房间里公屏发言互动1次
    public static final String Task_Daily_Online_Minute = "task_daily_online_minute";//今日在线时长超过30分钟
    public static final String Task_Daily_Get_Score_Gift = "task_daily_get_score_gift";//收到一个积分礼物
    public static final String Task_Daily_Recharge_Times = "task_daily_recharge_times";//充值1次
    public static final String Task_Daily_Chat_User_Number = "task_daily_chat_user_number";//今日于3个用户私聊、打招呼
    public static final String Task_Daily_Share_Times = "task_daily_share_times";//分享app到微信/qq/微博

    public static final String Task_Daily_Finish_Daily_Task = "task_daily_finish_daily_task";

    public static final String Task_Once_Set_Voice = "task_once_set_voice";//设置声音签名
    public static final String Task_Once_Set_Image = "task_once_set_image";//相册上传4张照片
    public static final String Task_Once_Bind_Phone = "task_once_bind_phone";//绑定手机号
    public static final String Task_Once_Collect_Room = "task_once_collect_room";//收藏一个房间task_daily_recharge_times
    public static final String Task_Once_Certification = "task_once_certification";//完成实名认证
    public static final String Task_Once_Has_Pass_Posts = "task_once_has_pass_posts";//发布一条优质动态
    public static final String Task_Once_Finish_Once_Task = "task_once_finish_once_task";//完成全部新手任务

    public static final String Task_Daily_Pay_Order = "task_daily_pay_order";//成功下单一次
    public static final String Task_Daily_Recharge_1000_Coin = "task_daily_recharge_1000_coin";//充值1000钻石
    public static final String Task_Daily_Recharge_10000_Coin = "task_daily_recharge_10000_coin";//充值10000钻石
    public static final String Task_Daily_Recharge_100000_Coin = "task_daily_recharge_100000_coin";//充值100000钻石


    /**
     * d : {"user_score":"210","daily_task_list":[{"task_name":"房间里赠送1个钻石礼物","task_flg":"task_daily_room_buy_gift","task_finish_times":"1","task_reward_score":"10","task_type":"daily","reward_flg":"N","task_done_num":"0"},{"task_name":"房间里公屏发言互动1次","task_flg":"task_daily_room_send_chat","task_finish_times":"1","task_reward_score":"10","task_type":"daily","reward_flg":"N","task_done_num":"0"},{"task_name":"今日在线时长超过30分钟","task_flg":"task_daily_online_minute","task_finish_times":"30","task_reward_score":"10","task_type":"daily","reward_flg":"N","task_done_num":"0"},{"task_name":"收到1个积分礼物","task_flg":"task_daily_get_score_gift","task_finish_times":"1","task_reward_score":"10","task_type":"daily","reward_flg":"N","task_done_num":"0"},{"task_name":"充值1次","task_flg":"task_daily_recharge_times","task_finish_times":"1","task_reward_score":"10","task_type":"daily","reward_flg":"N","task_done_num":"0"},{"task_name":"今日与3个用户私聊、打招呼","task_flg":"task_daily_chat_user_number","task_finish_times":"3","task_reward_score":"10","task_type":"daily","reward_flg":"N","task_done_num":"0"},{"task_name":"分享APP到微信/QQ/微博","task_flg":"task_daily_share_times","task_finish_times":"1","task_reward_score":"10","task_type":"daily","reward_flg":"N","task_done_num":"0"},{"task_name":"完成全部日常任务","task_flg":"task_daily_finish_daily_task","task_finish_times":"1","task_reward_score":"10","task_type":"daily","reward_flg":"N","task_done_num":"0"}],"daily_task_finished_count":0,"daily_task_total_count":8,"once_task_list":[{"task_name":"设置声音签名","task_flg":"task_once_set_voice","task_finish_times":"1","task_reward_score":"10","reward_flg":"C","task_done_num":"1"},{"task_name":"相册上传4张照片","task_flg":"task_once_set_image","task_finish_times":"4","task_reward_score":"10","reward_flg":"N","task_done_num":"3"},{"task_name":"绑定手机号","task_flg":"task_once_bind_phone","task_finish_times":"1","task_reward_score":"10","reward_flg":"C","task_done_num":"1"},{"task_name":"收藏1个房间","task_flg":"task_once_collect_room","task_finish_times":"1","task_reward_score":"10","reward_flg":"C","task_done_num":"1"},{"task_name":"完成实名认证","task_flg":"task_once_certification","task_finish_times":"1","task_reward_score":"10","reward_flg":"N","task_done_num":"0"},{"task_name":"发布1条优质动态","task_flg":"task_once_has_pass_posts","task_finish_times":"1","task_reward_score":"10","reward_flg":"C","task_done_num":"1"},{"task_name":"完成全部新手任务","task_flg":"task_once_finish_once_task","task_finish_times":"1","task_reward_score":"10","reward_flg":"N","task_done_num":"0"}],"once_task_finished_count":4,"once_task_total_count":7,"user_signin_serial_total":0,"today_is_signin":"N","signin_config":[{"user_signin_serial_total":1,"user_signin_score":1,"user_signin_special_flg":"N"},{"user_signin_serial_total":2,"user_signin_score":2,"user_signin_special_flg":"N"},{"user_signin_serial_total":3,"user_signin_score":3,"user_signin_special_flg":"N"},{"user_signin_serial_total":4,"user_signin_score":4,"user_signin_special_flg":"N"},{"user_signin_serial_total":5,"user_signin_score":5,"user_signin_special_flg":"N"},{"user_signin_serial_total":6,"user_signin_score":6,"user_signin_special_flg":"N"},{"user_signin_serial_total":7,"user_signin_score":7,"user_signin_special_flg":"Y"}],"today_score":1}
     * r : 127.61998176575ms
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
         * user_score : 210
         * daily_task_list : [{"task_name":"房间里赠送1个钻石礼物","task_flg":"task_daily_room_buy_gift","task_finish_times":"1","task_reward_score":"10","task_type":"daily","reward_flg":"N","task_done_num":"0"},{"task_name":"房间里公屏发言互动1次","task_flg":"task_daily_room_send_chat","task_finish_times":"1","task_reward_score":"10","task_type":"daily","reward_flg":"N","task_done_num":"0"},{"task_name":"今日在线时长超过30分钟","task_flg":"task_daily_online_minute","task_finish_times":"30","task_reward_score":"10","task_type":"daily","reward_flg":"N","task_done_num":"0"},{"task_name":"收到1个积分礼物","task_flg":"task_daily_get_score_gift","task_finish_times":"1","task_reward_score":"10","task_type":"daily","reward_flg":"N","task_done_num":"0"},{"task_name":"充值1次","task_flg":"task_daily_recharge_times","task_finish_times":"1","task_reward_score":"10","task_type":"daily","reward_flg":"N","task_done_num":"0"},{"task_name":"今日与3个用户私聊、打招呼","task_flg":"task_daily_chat_user_number","task_finish_times":"3","task_reward_score":"10","task_type":"daily","reward_flg":"N","task_done_num":"0"},{"task_name":"分享APP到微信/QQ/微博","task_flg":"task_daily_share_times","task_finish_times":"1","task_reward_score":"10","task_type":"daily","reward_flg":"N","task_done_num":"0"},{"task_name":"完成全部日常任务","task_flg":"task_daily_finish_daily_task","task_finish_times":"1","task_reward_score":"10","task_type":"daily","reward_flg":"N","task_done_num":"0"}]
         * daily_task_finished_count : 0
         * daily_task_total_count : 8
         * once_task_list : [{"task_name":"设置声音签名","task_flg":"task_once_set_voice","task_finish_times":"1","task_reward_score":"10","reward_flg":"C","task_done_num":"1"},{"task_name":"相册上传4张照片","task_flg":"task_once_set_image","task_finish_times":"4","task_reward_score":"10","reward_flg":"N","task_done_num":"3"},{"task_name":"绑定手机号","task_flg":"task_once_bind_phone","task_finish_times":"1","task_reward_score":"10","reward_flg":"C","task_done_num":"1"},{"task_name":"收藏1个房间","task_flg":"task_once_collect_room","task_finish_times":"1","task_reward_score":"10","reward_flg":"C","task_done_num":"1"},{"task_name":"完成实名认证","task_flg":"task_once_certification","task_finish_times":"1","task_reward_score":"10","reward_flg":"N","task_done_num":"0"},{"task_name":"发布1条优质动态","task_flg":"task_once_has_pass_posts","task_finish_times":"1","task_reward_score":"10","reward_flg":"C","task_done_num":"1"},{"task_name":"完成全部新手任务","task_flg":"task_once_finish_once_task","task_finish_times":"1","task_reward_score":"10","reward_flg":"N","task_done_num":"0"}]
         * once_task_finished_count : 4
         * once_task_total_count : 7
         * user_signin_serial_total : 0
         * today_is_signin : N
         * signin_config : [{"user_signin_serial_total":1,"user_signin_score":1,"user_signin_special_flg":"N"},{"user_signin_serial_total":2,"user_signin_score":2,"user_signin_special_flg":"N"},{"user_signin_serial_total":3,"user_signin_score":3,"user_signin_special_flg":"N"},{"user_signin_serial_total":4,"user_signin_score":4,"user_signin_special_flg":"N"},{"user_signin_serial_total":5,"user_signin_score":5,"user_signin_special_flg":"N"},{"user_signin_serial_total":6,"user_signin_score":6,"user_signin_special_flg":"N"},{"user_signin_serial_total":7,"user_signin_score":7,"user_signin_special_flg":"Y"}]
         * today_score : 1
         */

        //积分换星星配置
        private ArrayList<ExchangeConfig> exchange_star;
        //积分兑换星星规则
        private String exchange_rule;


        private String user_score;
        private int daily_task_finished_count;
        private int daily_task_total_count;
        private int once_task_finished_count;
        private int once_task_total_count;
        private int user_signin_serial_total;
        private String today_is_signin;
        private int today_score;
        private List<TaskListBean> daily_task_list;
        private List<TaskListBean> once_task_list;
        private List<HnSignDetailModel.DBean.SigninConfigBean> signin_config;
        private HnInviteInfoModel.DBean.ShareBean share;


        public ArrayList<ExchangeConfig> getExchange_star() {
            return exchange_star;
        }

        public void setExchange_star(ArrayList<ExchangeConfig> exchange_star) {
            this.exchange_star = exchange_star;
        }

        public String getExchange_rule() {
            return exchange_rule;
        }

        public void setExchange_rule(String exchange_rule) {
            this.exchange_rule = exchange_rule;
        }

        public HnInviteInfoModel.DBean.ShareBean getShare() {
            return share;
        }

        public void setShare(HnInviteInfoModel.DBean.ShareBean share) {
            this.share = share;
        }

        public String getUser_score() {
            return user_score;
        }

        public void setUser_score(String user_score) {
            this.user_score = user_score;
        }

        public int getDaily_task_finished_count() {
            return daily_task_finished_count;
        }

        public void setDaily_task_finished_count(int daily_task_finished_count) {
            this.daily_task_finished_count = daily_task_finished_count;
        }

        public int getDaily_task_total_count() {
            return daily_task_total_count;
        }

        public void setDaily_task_total_count(int daily_task_total_count) {
            this.daily_task_total_count = daily_task_total_count;
        }

        public int getOnce_task_finished_count() {
            return once_task_finished_count;
        }

        public void setOnce_task_finished_count(int once_task_finished_count) {
            this.once_task_finished_count = once_task_finished_count;
        }

        public int getOnce_task_total_count() {
            return once_task_total_count;
        }

        public void setOnce_task_total_count(int once_task_total_count) {
            this.once_task_total_count = once_task_total_count;
        }

        public int getUser_signin_serial_total() {
            return user_signin_serial_total;
        }

        public void setUser_signin_serial_total(int user_signin_serial_total) {
            this.user_signin_serial_total = user_signin_serial_total;
        }

        public String getToday_is_signin() {
            return today_is_signin;
        }

        public void setToday_is_signin(String today_is_signin) {
            this.today_is_signin = today_is_signin;
        }

        public int getToday_score() {
            return today_score;
        }

        public void setToday_score(int today_score) {
            this.today_score = today_score;
        }

        public List<TaskListBean> getDaily_task_list() {
            return daily_task_list;
        }

        public void setDaily_task_list(List<TaskListBean> daily_task_list) {
            this.daily_task_list = daily_task_list;
        }

        public List<TaskListBean> getOnce_task_list() {
            return once_task_list;
        }

        public void setOnce_task_list(List<TaskListBean> once_task_list) {
            this.once_task_list = once_task_list;
        }

        public List<HnSignDetailModel.DBean.SigninConfigBean> getSignin_config() {
            return signin_config;
        }

        public void setSignin_config(List<HnSignDetailModel.DBean.SigninConfigBean> signin_config) {
            this.signin_config = signin_config;
        }


        public static class ExchangeConfig implements Parcelable {

            private int star;
            private long score;

            public int getStar() {
                return star;
            }

            public void setStar(int star) {
                this.star = star;
            }

            public long getScore() {
                return score;
            }

            public void setScore(long score) {
                this.score = score;
            }

            @Override
            public int describeContents() {
                return 0;
            }

            @Override
            public void writeToParcel(Parcel dest, int flags) {
                dest.writeInt(this.star);
                dest.writeLong(this.score);
            }

            public ExchangeConfig() {
            }

            protected ExchangeConfig(Parcel in) {
                this.star = in.readInt();
                this.score = in.readLong();
            }

            public static final Creator<ExchangeConfig> CREATOR = new Creator<ExchangeConfig>() {
                @Override
                public ExchangeConfig createFromParcel(Parcel source) {
                    return new ExchangeConfig(source);
                }

                @Override
                public ExchangeConfig[] newArray(int size) {
                    return new ExchangeConfig[size];
                }
            };
        }


        public static class TaskListBean implements Serializable {
            /**
             * task_name : 设置声音签名
             * task_flg : task_once_set_voice
             * task_finish_times : 1
             * task_reward_score : 10
             * reward_flg : C
             * task_done_num : 1
             */

            private String task_id;
            private String task_name;
            private String task_flg;
            private String task_finish_times;
            private String task_reward_score;
            private String reward_flg;
            private String task_done_num;

            public String getTask_id() {
                return task_id;
            }

            public void setTask_id(String task_id) {
                this.task_id = task_id;
            }

            public String getTask_name() {
                return task_name;
            }

            public void setTask_name(String task_name) {
                this.task_name = task_name;
            }

            public String getTask_flg() {
                return task_flg;
            }

            public void setTask_flg(String task_flg) {
                this.task_flg = task_flg;
            }

            public String getTask_finish_times() {
                return task_finish_times;
            }

            public void setTask_finish_times(String task_finish_times) {
                this.task_finish_times = task_finish_times;
            }

            public String getTask_reward_score() {
                return task_reward_score;
            }

            public void setTask_reward_score(String task_reward_score) {
                this.task_reward_score = task_reward_score;
            }

            public String getReward_flg() {
                return reward_flg;
            }

            public void setReward_flg(String reward_flg) {
                this.reward_flg = reward_flg;
            }

            public String getTask_done_num() {
                return task_done_num;
            }

            public void setTask_done_num(String task_done_num) {
                this.task_done_num = task_done_num;
            }
        }


    }
}
