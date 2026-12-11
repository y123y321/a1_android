package com.hn.library.config;

import com.hn.library.utils.HnPrefUtils;
import com.orhanobut.hawk.Hawk;
import com.reslibrarytwo.model.HnLoginModel;
import com.tencent.bugly.crashreport.CrashReport;

import java.util.ArrayList;
import java.util.List;

/**
 * Version:  1.0.0
 */
public class HnConstants {

    public static final String KEY_DEVICE_ID = "shumei_device_id";

    public static final String CALIBRATIONTIME = "calibrationtime";  //服务器时间差值

    public static final String TREASURE_FLOAT_CREEN_TIME = "treasure_float_creen_time";  //宝箱悬浮窗时间



    /**
     * 正在聊天的用户id
     */
    public static final String NOW_PRIVITE_CHAT_ID = "NOW_PRIVITE_CHAT_ID";

    /**
     * 清理缓存
     */
    public static synchronized void clearCacheData() {
        Hawk.delete(NetConstant.User.USER_INFO);
        HnPrefUtils.setUserSession("", "", "", "");
        HnPrefUtils.setLong(HnConstants.Setting.ADOLESCENT_MODEL_NOTOPEN, 0);
    }

    public static synchronized void setUserData(HnLoginModel model) {
        HnLoginModel.DBean user = model.getD();
        String id = user.getUser_id();
        String keyId = user.getKey_id();
        String token = user.getAccess_token();
        if (token == null) token = "";
        if (keyId == null || !keyId.matches("[a-f0-9]{32}")) return;

        CrashReport.setUserId(id);
        List<CachedAccount> list = Hawk.get(NetConstant.User.CACHED_ACCOUNT_LIST);
        CachedAccount account = new CachedAccount(id, keyId, user.getUser_nickname(),
                user.getUser_phone(), user.getUser_avatar());
        if (list == null) {
            list = new ArrayList<>();
            list.add(account);
        } else {
            //如果已存在就刷新，不能重复添加
            int index = -1;
            for (int i = 0; i < list.size(); i++) {
                if (list.get(i).getId().equals(account.getId())) {
                    index = i;
                    break;
                }
            }
            if (index == -1) {
                list.add(account);
            } else {
                list.set(index, account);
            }
        }
        Hawk.put(NetConstant.User.CACHED_ACCOUNT_LIST, list);

        HnLoginModel.DBean.TimBean tim = user.getTim();
        String sign = tim == null ? "" : tim.getSign();
        HnPrefUtils.setUserSession(id, sign, token, keyId);
        Hawk.put(NetConstant.User.USER_INFO, model);
    }

    public static synchronized boolean refreshUserData(HnLoginModel model, String expectedSession) {
        HnLoginModel.DBean user = model.getD();
        if (user == null || expectedSession.isEmpty()
                || !expectedSession.equals(HnPrefUtils.getString(NetConstant.User.KEY_ID, ""))
                || !HnPrefUtils.getString(NetConstant.User.UID, "").equals(user.getUser_id())) {
            return false;
        }
        CrashReport.setUserId(user.getUser_id());
        HnLoginModel.DBean.TimBean tim = user.getTim();
        if (tim != null) HnPrefUtils.setString(NetConstant.User.USER_IMSIG, tim.getSign());
        Hawk.put(NetConstant.User.USER_INFO, model);
        return true;
    }

    //    'male(男)', 'female(女)', 'unset(未设置)'
    public static final String BOY = "male";
    public static final String GIRL = "female";
    public static final String ALLSEX = "all";
    public static final String UNSET = "unset";

    public static final String FIVE_RESPONSE = "five_response";
    public static final String ONLINE = "online";

    /**
     * 清理广告缓存
     */
    public static void clearAdvertisiData() {
        HnPrefUtils.setInt(Setting.ADVERTISING_TIME, 5);
        HnPrefUtils.setString(Setting.ADVERTISING_TYPE, "");
        HnPrefUtils.setString(Setting.ADVERTISING_ID, "");
        HnPrefUtils.setString(Setting.ADVERTISING_PATH, "");
    }

    /**
     * 用户设置
     */
    public static final class Setting {
        public static final String Web_Activity_Show = "Web_Activity_Show";
        public static final String APP_In_Background="app_in_background";
        public static final String OAID="oaid";
        public static final String Have_Agree_Get_IMEI="Have_Agree_Get_IMEI";
        public static final String Have_Agree_Get_IMEI_Time="Have_Agree_Get_IMEI_Time";
        public static final int RECHARGE_WEB_WAIT = 0x111;

        public static final String FIRST_AGREE_RULE="first_agree_urle";

        //派单消息id
        public static final int ORDER_NOTIFY_ID=999990001;
        public static final int MSG_NOTIFY_ID=999990002;

        //私信通知点击
        public static final String CHAT_MESSAGE_ACTION="chatMessageAction";
        public static final String CHAT_MESSAGE_BEAN="chatMessageBean";
        //启动广告设置
        public static final String ADVERTISING_TIME = "advertisingTime";//时间
        public static final String ADVERTISING_TYPE = "advertisingType";//类型
        public static final String ADVERTISING_ID = "advertisingId";//id
        public static final String ADVERTISING_PATH = "advertisingPath";//文件地址
        public static final String ADVERTISING_CLICK_INFO="advertisingClickInfo";//点击时广告的内容

        //判断用户是否是第一次使用
        public static final String SPLASH_FIRST_USE = "SPLASH_FIRST_USE";
        //配置信息
        public static final String USER_CONFIG_MSG = "USER_CONFIG_MSG";

        //设备激活
        public static final String ACTIVITY_DEVICE = "ACTIVITY_DEVICE";

        //社区规则提示
        public static final String COMMUNITY_HINT_CLOSE = "COMMUNITY_HINT_CLOSE";

        //青少年模式未开启弹窗
        public static final String ADOLESCENT_MODEL_NOTOPEN = "ADOLESCENT_MODEL_NOTOPEN_DIALOG";
        //首冲
        public static final String FIRST_RECHARGE_ACTIVITY = "FIRST_RECHARGE_ACTIVITY";
        //我的钱包-首冲
        public static final String FIRST_RECHARGE_MYWALLETCACTIVITY = "FIRST_RECHARGE_ACTIVITY2";
        //签到弹窗
        public static final String SIGN_DIALOG = "SIGN_DIALOG";
        //每日推荐弹窗
        public static final String ROOM_RECOMMEND_DAILY_DIALOG = "ROOM_RECOMMEND_DAILY_DIALOG";
        /**
         * 充值模式  原生和H5
         */
        public static final String RECHARGE_APP = "app";
        public static final String RECHARGE_WEB = "web";
        public static final String RECHARGE_MINIPROGRAM = "wx_miniprogram";
        public static final String RECHARGE_WEB_OUTER = "web_outer";
        public static final String RECHARGE_FORM = "form";

        /**
         * 房间设置
         */
        //是否开启房间动画
        public static final String ROOM_ANIM_OPEN = "ROOM_ANIM_OPEN";
        //是否开启房间飘萍
        public static final String ROOM_NOTIFY_OPEN = "ROOM_NOTIFY_OPEN";
        //是否开启房间声音
        public static final String ROOM_SOUND_OPEN = "ROOM_SOUND_OPEN";
        //房间顶部高度
        public static final String ROOM_HEAD_HEIGHT = "ROOM_HEAD_HEIGHT";
        //房间悬浮
        public static final String ROOM_FLOAT_MUSIC_PLAY = "ROOM_FLOAT_MUSIC_PLAY";
        public static final String ROOM_FLOAT_SERVICE_BEAN = "ROOM_FLOAT_SERVICE_BEAN";

        public static final String ROOM_NOW_BEAN = "ROOM_NOW_BEAN";
        //当前房间存储是否开闭麦
        public static final String ROOM_SAVE_NOW_MIC_OPEN = "ROOM_SAVE_NOW_MIC_OPEN";

        //游客首次进入推荐房间
        public static final String TOURIST_FIRST_RECOMMEND_ROOM = "tourist_first_recommend_room";

        //房间弹出公告id
        public static final String ROOM_SHOW_NOTICE_ROOM_ID = "room_show_notice_room_id";

        public static final String POLICY = "policy";//隐私协议弹窗

        public static final String IS_TEST_SERER = "is_test_server";//暗门切换测试服标志

        public static final String IS_ON_LIVE = "is_on_live";//是否在直播

        public static final String IS_IN_CALL_VOICE = "is_in_call_voice";
        public static final String CALL_FLOAT_SERVICE_BEAN = "CALL_FLOAT_SERVICE_BEAN";
        //是否正在心动信号通话
        public static final String IS_IN_HEART_BEAT_CALL_VOICE = "is_in_heart_beat_call_voice";

        public static final String LIVE_ROOM_FIRST_LIVE = "LIVE_ROOM_FIRST_LIVE";//直播房第一次开播

        public static final String NOTIFY_PUSH_CONTENT="notify_push_content";//推送消息内容

        //验证码倒计时当前时间戳
        public static final String TIME_COUNT_STAMP = "TIME_COUNT_STAMP";
        public static final String LOGIN_LAST_PHONE = "LOGIN_LAST_PHONE";//上一次的手机号
        public static final String LOGIN_POLICY_STATUS = "LOGIN_POLICY_STATUS";
        public static final String CACHE_LIVE_ROOM_START = "CACHE_LIVE_ROOM_START";//个播房缓存


        public static final String ONE_PASS_HINT = "ONE_PASS_HINT";
        public static final String Home_Party_Cate = "Home_Party_Cate";
        public static final String Home_Live_Cate = "Home_Live_Cate";
        public static final String Home_Skill_Cate = "Home_Skill_Cate";

        public static final String Gift_Num_Select_Save = "Gift_Num_Select_Save";
    }

    public static final class GuideSetting {
        //房间引导
        public static final String Guide_Room_Pk = "Guide_Room_Pk";
        public static final String Guide_Room = "Guide_Room";
        public static final String Guide_Home = "Guide_Home_New";

        public static final String Guide_Music = "Guide_Music_Game";
        public static final String GUIDE_Home_Recommend = "GUIDE_Home_Recommend";

        /**
         * 直播间首次开播引导页坐标保存
         */
        public static final String Guide_Live_Room_Location = "guide_live_room_location";

        //首页技能
        public static final String Guide_Home_Main = "Guide_Home_Main";
        //首页玩柚
        public static final String Guide_Home_Party = "Guide_Home_Party";
        //首页直播
        public static final String Guide_Home_Live = "Guide_Home_Live";
        //普通玩柚房
        public static final String Guide_Room_Normal = "Guide_Room_Normal";
        //派单厅
        public static final String Guide_Room_Order = "Guide_Room_Order";
        //陪玩卡片
        public static final String Guide_Skill_Card = "Guide_Skill_Card";
    }


    /**
     * 发送eventbus
     */
    public static final class EventBus {
        public static final String Login_Third = "Login_Third";
        //关闭服务监听
        public static final String Stop_Service = "stop_websocket_service";
        //开启服务监听
        public static final String Start_Service = "start_websocket_service";

        // 登陆失效
        public static final String LoginFailure = "LoginFailure";

        //选择发送信息视频
        public static final String ChooseVideoSendMessage = "ChooseVideoSendMessage";


        //全局网络变化提醒
        public static String Network_Change_Hint = "Network_Change_Hint";
        //手机亮屏 解锁监听
        public static String ScreenON_And_UserPresent = "ScreenON_And_UserPresent";

        //阅后即焚销毁成功
        public static String ReadMsg_Destory_Success = "ReadMsg_Destory_Success";


        public static String Home_Change_Tab = "Home_Change_Tab";


        //##############################################  动态 ############################################################
        //动态详情点赞
        public static String Community_Detail_Click_Zan = "Community_Detail_Click_Zan";
        //动态详情收藏
        public static String Community_Detail_Collect = "Community_Detail_Collect";
        //动态评论点赞
        public static String Community_Comment_Click_Zan = "Community_Comment_Click_Zan";
        //动态评论回复
        public static String Community_Comment_Reply = "Community_Comment_Reply";
        //动态评论
        public static String Community_Comment = "Community_Comment";
        //动态发布选择视频
        public static String Community_Publish_ChooseVideo = "Community_Publish_ChooseVideo";
        //动态评论删除
        public static String Community_Comment_Delete_Success = "Community_Comment_Delete_Success";
        //动态回复评论删除
        public static String Community_CommentReply_Delete_Success = "Community_CommentReply_Delete_Success";
        //动态发布
        public static String Community_Punlish_Success = "Community_Punlish_Success";

        //##############################################    消息############################################################

        /**
         * 私聊消息
         */
        public static final String Send_Pri_Msg = "privateMsg";
        /**
         * 公聊消息
         */
        public static final String Send_Pub_Msg = "public_chat";
        /**
         * 头条消息更新
         */
        public static final String Public_Top_Msg_Change = "public_top_msg_change";

        /**
         * 私聊消息删除
         */
        public static final String Message_Forbid = "message_forbid";
        /**
         * 消息未读清除
         */
        public static final String Msg_Clear_UnRead = "Msg_Clear_UnRead";

        /**
         * 充值成功
         */
        public static final String BuyRechargeSuccess = "recharge";
        /**
         * 系统消息
         */
        public static final String Msg_System = "system";
        /**
         * 系统公告消息
         */
        @Deprecated
        public static final String Msg_Sys_Notification_Msg = "system_notification_msg";
        /**
         * 玩柚公告
         */
        public static final String APP_SYSTEM_NOTIFY = "app_system_notify";
        /**
         * 公告消息
         */
        public static final String Msg_Notification_Msg = "notification_msg";
        /**
         * 动态消息
         */
        public static final String Msg_Community_Msg = "posts_message";

        /**
         * 青少年模式
         */
        public static final String Teenagers_Model = "Teenagers_Model";
        /**
         * 宝箱切换
         */
        public static final String Treasure_Switch = "treasure_swtich";

        /**
         * 我的爵位等级升级
         */
        public static final String My_Nobility_Level_Up = "my_nobility_level_up";
        public static final String My_Nobility_Hide = "my_nobility_hide";
        /**
         * 爵位等级升级
         */
        public static final String Nobility_Level_Up = "nobility_level_up";

        /**
         * 获得头衔
         */
        public static final String Get_User_Title = "get_user_title";
        /**
         * 领唱状态改变
         */
        public static final String Song_Lead_State = "song_lead_state";
        /**
         * 首充奖励提示
         */
        public static final String Get_First_Recharge_Reward = "get_first_recharge_reward";

        public static final String To_Start_One_Px = "To_Start_One_Px";
        public static final String To_Stop_One_Px = "To_Stop_One_Px";

        //##############################################   房间    ############################################################


    }

    public static final class OverAllImMsg {
        /**
         * 用户被挤下线
         */
        public static final String User_Kill_Online = "user_kill_online";


        /**
         * 视频取消
         */
        public static final String User_Call_Matching_Cancel = "matching_answer";
        /**
         * 视频拒绝
         */
        public static final String User_Call_Matching_Decline= "matching_decline";
        /**
         * 视频接听
         */
        public static final String User_Call_Call_Answer= "call_answer";
        /**
         * 视频挂断
         */
        public static final String User_Call_Kill= "call_kill";
        /**
         * 视频异常挂断
         */
        public static final String User_Call_Abnormal_Kill= "video_abnormal_kill";

        /**
         * 开始计时
         */
        public static final String User_Call_Start_Timing= "start_timing";
        /**
         * 拨打推送
         */
        public static final String User_Call_Voice_Matching= "user_voice_matching";
        /**
         * 速配匹配成功
         */
        public static final String Quick_Match_Success= "quick_match_success";

        /**
         * 本地日志上传
         */
        public static final String Local_Log_Upload = "local_log_upload";
    }

    //心动信号推送类型
    public static final class HeartBeat {
        //接受订单通知
        public static final String TECHNICIAN_ACCEPT_VOICE_CALLS = "technician_accept_voice_calls";
        //挂断通话通知
        public static final String HANG_UP_TECHNICIAN_VOICE_CALLS = "hang_up_technician_voice_calls";
        //换一位达人通知
        public static final String CHANGE_TECHNICIAN_VOICE_CALLS = "change_technician_voice_calls";
        //续费订单通知
        public static final String RENEWAL_TECHNICIAN_ORDER = "renewal_technician_order";
        //普通订单
        public static final String NORMAL_ORDER = "normal";
        //明星订单
        public static final String SUPER_ORDER = "senior";
    }

    public static final class RoomImMsg {
        /**
         * 碎片集换限时加成预告，不属于房间系统通知。
         */
        public static final String FRAGMENT_COLLECT_BOOST = "fragment_collect_boost";
        public static final String FRAGMENT_COLLECT_DROP = "fragment_collect_drop";

        /**
         * 更新添加房间列表
         */
        public static final String Doughnut_Index_Top = "doughnut_index_top";
        /**
         * 上麦
         */
        public static final String Add_Room_Seat = "add_room_seat";
        /**
         * 下麦
         */
        public static final String Leave_Room_Seat = "leave_room_seat";
        /**
         * 更改麦序
         */
        public static final String Change_Room_Seat = "change_room_seat";

        /**
         * 房间公告修改
         */
        public static final String Update_Notice = "update_notice";
        /**
         * 禁言被解除
         */
        public static final String Cancel_Prohibit_Talk = "cancel_prohibit_talk";
        /**
         * 被禁言
         */
        public static final String Prohibit_Talk = "prohibit_talk";
        /**
         * 被踢出房间
         */
        public static final String Kick_Room = "kick";
        /**
         * 进入房间
         */
        public static final String Join_Room = "join";
        /**
         * 离开房间
         */
        public static final String Leave_Room = "leave";
        /**
         * 修改房间信息
         */
        public static final String Update_Room = "update_room";
        /**
         * 送礼
         */
        public static final String Send_Gift = "send_gift";
        public static final String Open_Treasure = "open_treasure";
        /**
         * 送宝箱
         */
        public static final String Send_Treasure_User = "send_treasure_user";

        /**
         * 新版送宝箱的飘屏
         */
        public static final String Send_Treasure_User_Banner = "send_treasure_user_banner";

        /**
         * 新版送宝箱的聊天栏
         */
        public static final String Send_Treasure_User_IM = "send_treasure_user_im";

        /**
         * 全局送礼显示
         */
        public static final String Send_Super_Gift = "send_super_gift";
        /**
         * 新增上麦申请排队
         */
        public static final String Enter_Seat_Wait = "enter_seat_wait";
        /**
         * 删除上麦申请
         */
        public static final String Leave_Seat_Wait = "leave_seat_wait";
        /**
         * 房间等待座位清空
         */
        public static final String Clear_Seat_Wait = "clear_seat_wait";
        /**
         * 麦序声音变化
         */
        public static final String Room_Seat_Voice_Flg = "room_seat_voice_flg";
        /**
         * 麦序锁麦变化
         */
        public static final String Room_Seat_Open_Flg = "send_room_seat_open_flg";
        /**
         * 公屏消息
         */
        public static final String Room_Public_Msg = "send_room_chat";
        /**
         * 表情
         */
        public static final String Send_Room_Chat_Expression = "send_room_chat_expression";
        /**
         * 取消管理员
         */
        public static final String Cancel_Admin = "cancel_admin";
        /**
         * 添加管理员
         */
        public static final String Add_Admin = "add_admin";
        /**
         * 金蛋出大礼物
         */
        public static final String Break_Egg_Gift = "break_egg_gift";
        /**
         * 金蛋出稀有礼物
         */
        public static final String Break_Special_Egg_Gift = "break_special_egg_gift";

        /**
         * 收藏房间
         */
        public static final String Add_Collect_Room = "add_collect_room";
        /**
         * 收藏、取消收藏房间
         */
        public static final String Collect_Room_State = "Collect_Room_State";
        /**
         * 自由麦邀请用户上麦
         */
        public static final String Invite_Room_Seat = "invite_room_seat";

        /**
         * 麦上用户改变信息
         */
        public static final String Seat_User_Change_Info = "seat_user_change_info";
        /**
         * 发送麦上表情
         */
        public static final String Send_Room_Seat_Emoticon = "send_room_seat_emoticon";

        /**
         * 设置头饰成功  判断是否在麦上
         */
        public static final String Change_HeadWear_Success = "Change_HeadWear_Success";
        /**
         * 光波
         */
        public static final String Change_SpeakHalo_Success = "Change_SpeakHalo_Success";

        /**
         * 用户已经不再当前房间  退出房间
         */
        public static final String User_Not_InThisRoom = "User_Not_InThisRoom";

        /**
         * 第一次修改房间信息 保存进入房间成功后 关闭设置界面
         */
        public static final String Close_SetRoomMessageActivity = "Close_SetRoomMessageActivity";

        //sh刷新偏移
        public static final String TYPE_REFRESH_OFFSET = "TYPE_REFRESH_OFFSET";
        /**
         * 新增等待列表
         */
        public static final String Add_RoomWaitMicSeat_Num = "Add_RoomWaitMicSeat_Num";
        public static final String Add_RoomWaitBossMicSeat_Num = "Add_RoomWaitBossMicSeat_Num";
        /**
         * 离开等待列表
         */
        public static final String Leave_RoomWaitMicSeat_Num = "Leave_RoomWaitMicSeat_Num";
        public static final String Leave_RoomWaitBossMicSeat_Num = "Leave_RoomWaitBossMicSeat_Num";

        /**
         * 礼物弹窗 - 全麦列表刷新
         */
        public static final String Room_Seat_SendALL_Update = "add_room_seat";

        /**
         * 重置甜心值
         */
        public static final String Reset_Heart_Value = "reset_heart_value";
        /**
         * 麦序倒计时
         */
        public static final String Seat_Count_Down = "seat_count_down";
        /**
         * 房间下一步
         */
        public static final String Blind_Next_Room_Step = "next_room_step";
        /**
         * 送礼批量更新麦位IM消息
         */
        public static final String Batch_Change_Room_Seat = "batch_change_room_seat";
        /**
         * 拍拍房约会成功消息（倒计时结束）：patted_express_finish，消息中包含房间id和胜出用户信息（结束后只展示胜出的3、4麦位
         */
        public static final String Patted_Express_Finish = "patted_express_finish";
        /**
         * 主持人选择关系中：
         */
        public static final String Host_Selection_Relationship = "host_selection_relationship";
        /**
         * 增加倒计时消息通知:
         */
        public static final String Add_Patted_Express_Count_Down = "add_patted_express_count_down";
        /**
         * 绑定关系通知：bind_info为空时，表示无关系设置
         */
        public static final String Patted_Binding_Info = "patted_binding_info";
        /**
         * 选择心动用户
         */
        public static final String Blind_Select_Like_User = "select_like_user";
        /**
         * 公布心动
         */
        public static final String Blind_Friend_Finish = "friend_finish";
        /**
         * 团战结束
         */
        public static final String Team_Battles_Finish = "team_battles_finish";
        /**
         * 批量下麦
         */
        public static final String Batch_Leave_Room_Seat = "batch_leave_room_seat";
        /**
         * 购买电台守护
         */
        public static final String Buy_Radio_Guard = "buy_radio_guard";

        /**
         * 随机奖励红包开始
         */
        public static final String Rand_Reward_Start = "rand_reward_start";
        /**
         * 随机奖励红包预告
         */
        public static final String Rand_Reward_Show = "rand_reward_show";
        /**
         * 随机奖励红包结束
         */
        public static final String Rand_Reward_End = "rand_reward_end";
        /**
         * 抢随机奖励红包
         */
        public static final String Rand_Reward_Click = "rand_reward_click";

        /**
         * 房间心跳判断重新连接登录IM
         */
        public static final String Room_Heart_Reconnect_IM = "room_heart_reconnect_im";
        /**
         * 系统通知
         */
        public static final String Room_System_Notice = "room_system";

        /**
         * 派单消息
         */
        public static final String Room_Order_Demand = "room_order_demand";
        public static final String User_Order_Demand = "order_demand";
        public static final String User_Release_Order = "user_release_order";//3.0.3 用户派单推
        public static final String Match_Technician_Voice_Calls = "match_technician_voice_calls";//1.2.0用户派单心动信号
        public static final String User_ACCEPT_Release_Order = "accept_release_order";//3.0.3 用户抢单推送
        public static final String LEAVE_ROOM = "leave_room";//离开房间

        /**
         * 红包
         */
        public static final String Red_Envelope_Coming = "red_envelope_coming";
        public static final String Red_Envelope_Change = "red_envelope_change";

        /**
         * 销毁房间
         */
        public static final String Finish_Room = "finish_Room";
        /**
         * 拉起通话
         */
        public static final String Finish_Call = "finish_call";
        /**
         * 房间热度改变
         */
        public static final String Room_Hot_Change =   "room_hot_change";
        /**
         * 房间热度结算
         */
        public static final String Room_Hot_Result =   "room_hot_result";
        /**
         * 冠名通知
         */
        public static final String Party_Room_Camption = "room_naming";

        //************************* 直播 ************************
        /**
         * 开始直播
         */
        public static final String Live_Room_Start = "start_live";
        /**
         * 结束直播
         */
        public static final String Live_Room_End = "end_live";
        /**
         * 直播间修改房间背景通知
         */
        public static final String Live_Room_Update_Bg = "update_room_background";
        /**
         * 直播房主播离开
         */
        public static final String Live_Room_Host_Leave = "live_host_leave";
        /**
         * 直播房主播重新进入
         */
        public static final String Live_Room_Host_Reconnect = "live_host_enter";
        /**
         * 关注主播通知
         */
        public static final String Live_Room_Follow_Host = "follow_anchor";
        /**
         * 直播间主播触发通知粉丝接口
         */
        public static final String Live_Room_Notify_Fans = "notify_fans";
        /**
         * 给房主发送邀请上麦通知
         */
        public static final String Live_Room_Invite_On_Seat = "invite_on_seat";

        /**
         * 游戏中奖
         */
        public static final String Send_Game_Reward = "send_game_reward";

        /**
         * 大转盘中奖通知
         */
        public static final String Room_Turntable_Reward = "turntable_reward";

        /**
         * 主持更新玩法列表
         */
        public static final String Room_Game_Method_Update = "room_game_method_update";
        //******************************* 话题 ********************************
        /**
         * 勾选房间话题
         */
        public static final String Room_Select_Room_Topic = "select_room_topic";
        /**
         * 切换下一个房间话题
         */
        public static final String Room_Switch_Next_Room_Topic = "switch_next_room_topic";
        /**
         * 开启/关闭房间话题通知
         */
        public static final String Room_Change_Room_Topic_Status = "change_room_topic_status";
        /**
         * 房主收到拒绝上麦通知
         */
        public static final String Live_Room_Reject_Upper_Seat = "reject_upper_seat";
        /**
         * PK邀请推送
         */
        public static final String Room_PK_Invite = "room_pk_invite";
        /**
         * PK步骤变化
         */
        public static final String Room_PK_Step = "room_pk_step";
        /**
         * 对方申请跳过
         */
        public static final String Room_PK_Apply_Skip = "room_pk_apply_skip";
        /**
         * PK值变化
         */
        public static final String Room_PK_Value_Change = "room_pk_value_change";
        /**
         * 拒绝PK
         */
        public static final String Room_PK_Invite_Refuse = "room_pk_invite_refuse";
        /**
         * 对方申请直接结束
         */
        public static final String Room_PK_Cut_Short = "room_pk_cut_short";
        /**
         * PK时修改对方房间声音
         */
        public static final String Room_PK_Change_Voice = "room_pk_voice_change";
        /**
         * 对方拒绝直接结束
         */
        public static final String Room_PK_Refuse_Cut_Short = "room_pk_refuse_cut_short";
        /**
         * 对方拒绝跳过步骤
         */
        public static final String Room_PK_Refuse_Skip = "room_pk_refuse_skip";

        /**
         * 获得PK场次奖励通知
         */
        public static final String ROOM_SEND_PK_REWARD_NOTIFY = "send_pk_reward_notify";
        /**
         * 直播房PK开播状态通知
         */
        public static final String LIVE_ROOM_PK_LIVE_STATUS = "send_pk_live_status";

        //*************************** 粉丝团 *************************
        /**
         * 加入粉丝团通知
         */
        public static final String FANS_GROUP_JOIN = "join_fans_group_notify";
        /**
         * 粉丝团升级通知
         */
        public static final String FANS_GROUP_LEVEL_UP = "fans_group_upgrade_notify";
        /**
         * 首次进房通知
         */
        public static final String USER_FIRST_ENTER_ROOM = "first_enter_room_notify";
        // 全服广播
        /**
         * 全服广播推送
         */
        public static final String ALL_PLATFORM_BROADCAST = "all_platform_broadcast";
        /**
         * 直播房热度变更副本
         */
        public static final String LIVE_ROOM_HOT_CHANGE = "live_room_hot_change";
        /**
         * 挂播提醒
         */
        public static final String ROOM_HANG_UP_NOTIFY = "hang_up_notify";
        /**
         * 幸运矿池稀有礼物
         */
        public static final String ROOM_GAME_NUGGET_LUCK = "mining_lucky_special_gift";
        /**
         * 梦幻矿池稀有礼物
         */
        public static final String ROOM_GAME_NUGGET_DREAM = "mining_dream_special_gift";
        /**
         * 荒漠捕牛
         */
        public static final String ROOM_GAME_LASSO_CATTLE = "lasso_cattle_grand_prize";
        /**
         * 炼金实验室升级
         */
        public static final String ROOM_GAME_ALCHEMICAL_UPGRADE = "alchemy_upgrade_special_gift";
        /**
         * 炼金实验室合成
         */
        public static final String ROOM_GAME_ALCHEMICAL_COMPOSE = "alchemy_synthesis_special_gift";
        /**
         * 房间系统通知推送
         */
        public static final String ROOM_SYSTEM_NOTIFY = "room_system_notify";
        /**
         * 回归奖励
         */
        public static final String TURN_BACK_REWARD = "go_home_reward";

        /**
         * app通知推送
         */
        public static final String APP_NOTIFYCATION = "app_notification";
        /**
         * 超豪前三用户上线通知
         */
        public static final String LAST_MONTH_SUPER_USER_ONLINE = "last_month_super_user_online";
        /**
         * 清除公屏
         */
        public static final String ROOM_CLEAR_PUBLIC = "room_clear_public";
        /**
         * 违规提醒
         */
        public static final String ROOM_VIOLATION_PROMPT = "violation_prompt";
        /**
         * 房间封禁
         */
        public static final String ROOM_FORBIDDEN = "room_forbidden";

    }

    public static final class GiftImMsg{

        /**
         * 礼物头条变更通知
         */
        public static final String GIFT_TOP_MSG_CHANGE = "gift_top_msg_change";
    }

    public static final class SysDevInfo{
        /**
         * 当前环境，如果有的话
         */
        public static final String SYS_DEV_INFO = "sys_dev_info";
    }

    public static final class GameInfo{
        /**
         * 矿池变更
         */
        public static final String MINING_CHANGE = "mining_change";
    }

    public static final class IntegerNum {
        //语音通话通知栏id
        public static final int Notification_Voice_id=-1001;
        //视频通话通知栏id
        public static final int Notification_Video_id=-1002;
        //Im服务前台通知
        public static final int Notification_IM_Service=-1003;
        //初始化服务前台通知
        public static final int Notification_Init_Service=-1004;
        //修改昵称
        public static final int EDIT_USER_NAME=10001;
        //修改签名
        public static final int EDIT_USER_SIGN=10002;
        //修改声音签名
        public static final int EDIT_USER_VOICE_SIGN=10003;
        //充值结果
        public static final int RECHARGE_FLAG=10004;
        //选择图片
        public static final int CHAT_SELECT_PHOTO=10005;
        //选择视频
        public static final int CHAT_SELECT_VIDEO=10006;

        //拨打等待30s提示
        public static final int CALL_USER_WAIT_HINT=10007;
        //拨打等待60挂断
        public static final int CALL_USER_WAIT_CANCEL=10008;
        //语音动画开启
        public static final int CALL_VOICE_SPEAKER_START=10009;
        //语音动画停止
        public static final int CALL_VOICE_SPEAKER_STOP=10010;
        //聊天监测是否开始
        public static final int CALL_Check_Is_Start=10011;
        //开启定位服务
        public static final int HOME_OPEN_LOCATION_SERVER=10012;
        //热聊大厅@回调
        public static final int PUBLIC_CHAT_ALTER=10013;
        //私信正在输入隐藏
        public static final int PRIVATE_CHAT_INPUT_HINT=10014;
        //悬浮窗权限
        public static final int Permission_Type_OVERLAY=10015;
        //悬浮窗权限
        public static final int Permission_Type_ALERT_WINDOW=10016;
        //H5充值等待时长
        public static final int RECHARGE_WEB_WAIT=10017;
        //IM通知消息
        public static final int IM_Notify_Channel_Id=10018;
        //家族@回调
        public static final int GROUP_CHAT_ALTER=10019;
        //选择相机
        public static final int CHAT_SELECT_Camera=10020;
        //转盘结束
        public static final int Turn_Finish=10021;
    }

    public static final class BannerType {
        public static final String BannerIndex = "index";//首页banner
        public static final String BannerSkill = "skill";//认证技能

        public static final String BannerParty = "party";//认证技能
        public static final String BannerLive = "live";//认证技能
        public static final String BannerMine = "mine";//认证技能
        public static final String BannerPosts = "posts";//认证技能
    }
}
