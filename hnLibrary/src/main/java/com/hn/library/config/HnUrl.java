package com.hn.library.config;

import com.hn.library.HnBaseApplication;
import com.hn.library.control.HnUserControl;

/**
 * 项目名称：优播
 * 类描述：项目接口
 * 修改时间：2017/3/6 16:16
 * 修改备注：
 * Version:  1.0.0
 */

public class HnUrl extends NetConstant {
    /**
     * b版本
     */
    public static final String APP_SERVICE_V1 = "/v1";
    public static final String APP_SERVICE_V2 = "/v2";
    //#########################################################  协议  #############################################
    /**
     * 认证主播
     */
    public static String LIVE_HOST_AUTH = NetConstant.getWebHttpUrl() + "/user/applyForAnchor/";
    /**
     * 注册协议
     */
    public static String REGISTER_AGREEMENT = NetConstant.getWebHttpUrl() + "/agreement/" + HnBaseApplication.APP_NAME + "/register_rule.html";
    /**
     * 大额协议
     */
    public static String BIG_RECHARGE_AGREEMENT = NetConstant.getWebHttpUrl() + "/agreement/" + HnBaseApplication.APP_NAME + "/large_top-up_rule.html";
    /**
     * 第三方SDK收集使用信息说明
     */
    public static String THIRD_PARTY_SDK_COLLECT_AGREEMENT = NetConstant.getWebHttpUrl() + "/agreement/" + HnBaseApplication.APP_NAME + "/sdk_collect_info.html";
    /**
     * App收集个人信息清单
     */
    public static String USER_INFO_LIST_COLLECT_AGREEMENT = NetConstant.getWebHttpUrl() + "/agreement/" + HnBaseApplication.APP_NAME + "/app_collect_info.html";
    /**
     * 天翼账号协议
     */
    public static final String TELECOM_PHONE_RULE = "https://e.189.cn/sdk/agreement/content.do?type=main&appKey=&hidetop=true";
    /**
     * 隐私协议
     */
    public static String PRIVACY_AGREEMENT = NetConstant.getWebHttpUrl() + "/agreement/" + HnBaseApplication.APP_NAME + "/privacy_rule.html";
    /**
     * 开播协议
     */
    public static String LIVE_AGREEMENT = NetConstant.getWebHttpUrl() + "/agreement/" + HnBaseApplication.APP_NAME + "/live_rule.html";

    /**
     * 动态规则
     */
    public static String USER_APP_POSTS = NetConstant.getWebHttpUrl() + "/agreement/" + HnBaseApplication.APP_NAME + "/posts_rule.html";
    /**
     * 未成年人保护计划
     */
    public static String TEENAGERS_RULE = NetConstant.getWebHttpUrl() + "/agreement/" + HnBaseApplication.APP_NAME + "/teenagers_rule.html";
    /**
     * 帮助
     */
    public static String RULE_HELP = NetConstant.getWebHttpUrl() + "/question/" + HnBaseApplication.APP_NAME + ".html?uid=";

    /**
     * 充值
     */
    public static String RULE_RECHARGE = NetConstant.getWebHttpUrl() + "/agreement/" + HnBaseApplication.APP_NAME + "/recharge_rule.html";
    /**
     * 兑换
     */
    public static String RULE_EXCHANGE = NetConstant.getWebHttpUrl() + "/agreement/" + HnBaseApplication.APP_NAME + "/coin_rule.html";
    /**
     * 红包
     */
    public static String RULE_REDPACKET = NetConstant.getWebHttpUrl() + "/agreement/" + HnBaseApplication.APP_NAME + "/red_envelope.html";
    /**
     * 提现
     */
    public static String RULE_WITHDRAW = NetConstant.getWebHttpUrl() + "/agreement/" + HnBaseApplication.APP_NAME + "/withdraw_rule.html";
    /**
     * 实名认证
     */
    public static String RULE_REALNAME = NetConstant.getWebHttpUrl() + "/agreement/" + HnBaseApplication.APP_NAME + "/user_certification_rule.html";
    /**
     * 上传领唱
     * https://h5.tiantongkeji.cn/agreement/:app_flg/music_leader_rule.html
     */
    public static String RULE_MUSIC_LEADER = NetConstant.getWebHttpUrl() + "/agreement/" + HnBaseApplication.APP_NAME + "/music_leader_rule.html";
    /**
     *
     */
    public static String TECHNICIAN_CHECK_REMARK = NetConstant.getWebHttpUrl() + "/kv/technician_check_remark";
    public static String JOIN_ORG_HINT_URL = NetConstant.getWebHttpUrl() + "/index/joinorghint/";
    //#########################################################  绑定手机  #############################################
    /**
     * 更换手机
     */
    public final static String ACCOUNT_VERIFYCODE_CHANGEPHONE = "/account/verifycode/changePhone";
    /**
     * 绑定手机
     */
    public final static String ACCOUNT_VERIFYCODE_BINDPHONE = "/account/verifycode/bindPhone";
    /**
     * 检测原有手机号
     */
    public final static String USER_BIND_JUDGECHANGEPHONE = "/user/bind/judgeChangePhone";
    /**
     * 更换手机号
     */
    public final static String USER_BIND_CHANGEPHONE = "/user/bind/changePhone";
    /**
     * 绑定手机号
     */
    public final static String USER_BIND_PHONE = "/user/bind/phone";
    public final static String USER_BIND_PHONE_LOCAL = "/user/profile/bindPhoneByToken";

    /**
     * 登录跳转
     */
    public static final String USER_PROFILE_INDEXTARGET = "/user/profile/indexTarget";


    //#########################################################  用户信息  #############################################
    /**
     * 设置推送token
     */
    public final static String USER_PROFILE_SAVEPUSHTOKEN = "/user/profile/savePushToken";
    /**
     * 用户登录
     */
    public final static String LOGIN = "/account/login/index";
    public final static String LOGIN_LOCAL = "/account/login/phone";

    /**
     *
     * QQ登录
     */
    public final static String LOGIN_QQ = "/account/qqoauth/index";
    /**
     * 微信登录
     */
    public final static String LOGIN_WX = "/account/wxoauth/index";

    /**
     * 微博登录
     */
    public final static String LOGIN_SINA = "/account/wboauth/index";

    /**
     * 第三方登录新接口
     */
    public final static String LOGIN_THIRD_PARTY = "/account/login/thirdPartyLogin";

    /**
     * 第三方账号注册下发注册验证码
     */
    public final static String THIRD_PARTY_VERIFY_CODE_REGISTER = "/account/verifycode/register";


    /**
     * 游客
     */
    public final static String LOGIN_TOURIST = "/account/register/index";
    /**
     * 退出登录
     */
    public final static String LOGOUT = "/account/logout/index";

    /**
     * 注册验证码
     */
    public final static String VERIFY_CODE_REGISTER = "/account/verifycode/register";
    /**
     * 是否有逛一逛注册信息
     */
    public final static String ACCOUNT_REGISTER_CHECKEXIST = "/account/register/checkExist";


    /**
     * 用户信息
     */
    public static final String PROFILE = "/user/profile/index";

    /**
     * 用户信息保存
     */
    public static final String SAVE_USER_INFO = "/user/profile/update";
    /**
     * 用户列表
     * 'index(首页)', 'hot(人气)', 'new(新声)', 'not_room_admin(非房间管理员)', 'not_room_black(非房间拉黑人员)', 'follow(关注列表)', 'fans(粉丝列表)', 'black(黑名单)'
     */
    public static final String USER_USER_LIST = "/user/user/list";
    /**
     * 关注    、取消关注
     */
    public static final String USER_USER_SET_FOLLOW = "/user/user/setFollow";
    /**
     * 举报用户
     */
    public static final String USER_USER_ADDREPORT = "/user/user/addReport";
    /**
     * 获取自己的相册
     */
    public static final String USER_PROFILE_IMAGES = "/user/profile/images";
    /**
     * 添加自己的相册
     */
    public static final String USER_PROFILE_ADDIMAGE = "/user/profile/addImage";
    /**
     * 删除自己的相册
     */
    public static final String USER_PROFILE_DELETEIMAGE = "/user/profile/deleteImage";
    /**
     * 用户头像审核详情
     */
    public static final String USER_PROFILE_AVATARCERTIFICATION = "/user/profile/avatarCertification";

    /**
     * 搜索
     */
    public static final String APP_BASIC_SEARCH = "/app/basic/search";


    //#########################################################  用户信息  #############################################


    /**
     * 发送通知消息
     */
    public static final String USER_MESSAGE_NOTIFICATIONSEND = "/user/message/notificationSend";


    //#########################################################  动态  #############################################
    /**
     * 动态发布权限
     */
    public static final String USER_SHORTPOSTS_CHECKRULE = "/user/shortposts/checkRule";
    /**
     * 动态列表
     */
    public static final String USER_SHORTPOSTS_INDEX = "/user/shortposts/index";
    /**
     * 动态点赞
     */
    public static final String USER_SHORTPOSTS_LIKE = "/user/shortposts/like";
    /**
     * 动态评论列表
     */
    public static final String USER_SHORTPOSTS_COMMENTLIST = "/user/shortposts/commentList";
    /**
     * 动态详情
     */
    public static final String USER_SHORTPOSTS_DETAIL = "/user/shortposts/detail";
    /**
     * 动态收藏
     */
    public static final String USER_SHORTPOSTS_COLLECT = "/user/shortposts/collect";
    /**
     * 动态评论
     */
    public static final String USER_SHORTPOSTS_ADDCOMMENT = "/user/shortposts/addComment";
    /**
     * 动态打赏礼物
     */
    public static final String USER_SHORTPOSTS_SEND_GIFT = "/user/shortposts/sendGift";

    /**
     * 动态举报
     */
    public static final String USER_SHORTPOSTS_REPORT = "/user/shortposts/report";
    /**
     * 点赞评论
     */
    public static final String USER_SHORTPOSTS_LIKECOMMENT = "/user/shortposts/likeComment";
    /**
     * 评论回复列表
     */
    public static final String USER_SHORTPOSTS_REPLYLIST = "/user/shortposts/replyList";
    /**
     * 动态点赞列表
     */
    public static final String USER_SHORTPOSTS_LIKELIST = "/user/shortposts/likeList";
    /**
     * 动态打赏列表
     */
    public static final String USER_SHORTPOSTS_GIFTLIST = "/user/shortposts/giftList";
    public static final String USER_SHORTPOSTS_GIFTLIST_NEW = "/user/shortposts/giftlist_260";

    /**
     * 动态发布
     */
    public static final String USER_SHORTPOSTS_ADD = "/user/shortposts/add";
    /**
     * 我的评论列表
     */
    public static final String USER_SHORTPOSTS_MYCOMMENT = "/user/shortposts/myComment";
    /**
     * 我的动态删除
     */
    public static final String USER_SHORTPOSTS_DELETE = "/user/shortposts/delete";

    /**
     * 动态评论删除
     */
    public static final String USER_SHORTPOSTS_DELETECOMMENT = "/user/shortposts/deleteComment";
    /**
     * 动态评论回复删除
     */
    public static final String USER_SHORTPOSTS_DELETEREPLY = "/user/shortposts/deleteReply";
    /**
     * 动态评论回复删除
     */
    public static final String USER_SHORTPOSTS_MESSAGE = "/user/shortposts/message";

    /**
     * 动态弹窗获取是否关注收藏
     */
    public static final String USER_SHORTPOSTS_SIMPLEDETAIL = "/user/shortposts/simpleDetail";
    /**
     * 动态标签
     */
    public static final String USER_SHORTPOSTS_GETTAG = "/user/shortposts/gettag";

    /**
     * 心情配置
     */
    public static final String USER_SHORTPOSTS_MOODCONFIG = "/user/shortposts/moodConfig";

    /**
     * 删除历史标签
     */
    public static final String USER_SHORTPOSTS_DELETETAG = "/user/shortposts/deleteTag";
    /**
     * 创建标签
     */
    public static final String USER_SHORTPOSTS_ADDTAG = "/user/shortposts/addtag";
    /**
     * 标签详情
     */
    public static final String USER_SHORTPOSTS_TAG_DETAIL = "/user/shortposts/gettagdetail";
    /**
     * 标签推荐
     */
    public static final String USER_SHORTPOSTS_POSTTAG = "/user/shortposts/getpoststag";
    //#####################################################         公共  ################################################################
    /**
     * Banner
     */
    public static final String APP_BASIC_CAROUSEL = "/app/basic/carousel";
    /**
     * 用户公会房间列表
     */
    public static final String USER_ORGANIZATION_USER_ROOM_LIST = "/user/Organization/userRoomList";

    /**
     * 用户配置
     */
    public static final String USER_APP_CONFIG = "/app/basic/config";
    /**
     * 广告
     */
    public static final String USER_APP_STARTAD = "/app/basic/startAd";

    /**
     * 设备激活
     */
    public final static String USER_APP_ACTIVEDEVICE = "/app/basic/activeDevice";
    public final static String NOTIFY_VIVO_CONVERSION = "/notify/vivo/conversion";

    /**
     * H5分享
     */
    public final static String USER_APP_SHAREINFO = "/app/basic/shareInfo";
    //##################################################  房间  ###################################################################
    /**
     * 房间分类
     */
    public static final String LIVE_ROOM_PARTYCATEGORYLIST = "/live/room/partyCategoryList";
    /**
     * 房间列表
     */
    public static final String LIVE_ROOM_INDEX = "/live/room/index";
//    public static final String LIVE_ROOM_INDEX = "/live/room/indexNew";
    /**
     * 头部推荐房间
     */
    public static final String LIVE_ROOM_TOP_RECOMMENDLIST = "/live/room/topRecommendList";
    /**
     * 房间设置
     */
    public static final String LIVE_ROOM_SETTING = "/live/room/setting";
    /**
     * 修改房间设置
     */
    public static final String LIVE_ROOM_UPDATESETTING = "/live/room/updateSetting";
    /**
     * 进入房间
     */
    public static final String LIVE_ROOM_ENTER = "/live/room/enter";
    /**
     * 获取进房推送信息
     */
    public static final String LIVE_ROOM_ENTER_INFO = "/live/room/sendJoinPush";
    /**
     * 最新房间信息
     */
    public static final String LIVE_ROOM_DETAIL = "/live/room/detail";
    /**
     * 房主或管理员 上主持位
     */
    public static final String LIVE_ROOM_ENTER_HOSTSEAT = "/live/room/enterHostSeat";
    /**
     * 上麦
     */
    public static final String LIVE_ROOM_ENTER_SEAT = "/live/room/enterSeat";
    /**
     * 下麦
     */
    public static final String LIVE_ROOM_LEAVESEAT = "/live/room/leaveSeat";
    /**
     * 在麦上更改座位
     */
    public static final String LIVE_ROOM_CHANGESEAT = "/live/room/changeSeat";
    /**
     * 房间设置公告
     */
    public static final String LIVE_ROOM_SETNOTICE = "/live/room/setNotice";
    /**
     * 房间用户详情
     */
    public static final String LIVE_ROOM_USER = "/live/room/user";
    /**
     * 管理员设置
     */
    public static final String LIVE_ROOM_SETADMIN = "/live/room/setAdmin";
    /**
     * 拉黑设置
     */
    public static final String LIVE_ROOM_SETBLACK = "/live/room/setBlack";
    /**
     * 抱下麦序
     */
    public static final String LIVE_ROOM_SETLEAVESEAT = "/live/room/setLeaveSeat";
    /**
     * 抱上麦序
     */
    public static final String LIVE_ROOM_INVITESEAT = "/live/room/inviteSeat";
    /**
     * 举报房间
     */
    public static final String LIVE_ROOM_ADDREPORT = "/live/room/addReport";
    /**
     * 离开房间
     */
    public static final String LIVE_ROOM_LEAVEROOM = "/live/room/leave";
    /**
     * 设置欢迎语
     */
    public static final String LIVE_ROOM_SETWELCOME = "/live/room/setWelcome";
    public static final String LIVE_ROOM_SETFORBIDDEN = "/live/room/setForbidden";
    /**
     * 房间信息
     */
    public static final String LIVE_ROOM_INFO = "/live/room/info";
    /**
     * 房间用户列表
     */
    public static final String LIVE_ROOM_USERS = "/live/room/users";
    /**
     * 设置禁言
     */
    public static final String LIVE_ROOM_SETCHAT_FORBIDDEN = "/live/room/setChatForbidden";
    /**
     * 设置禁言
     */
    public static final String LIVE_ROOM_SETKICK = "/live/room/setKick";
    /**
     * 房间心跳
     */
    public static final String LIVE_ROOM_HEARTBEAT = "/live/room/heartbeat";
    /**
     * 上麦等待列表
     */
    public static final String LIVE_ROOM_SEATWAITLIST = "/live/room/seatWaitList";
    /**
     * 取消申请上麦
     */
    public static final String LIVE_ROOM_CANCELWAITSEAT = "/live/room/cancelWaitSeat";
    /**
     * 清空等待麦位
     */
    public static final String LIVE_ROOM_CLEANWAITSEAT = "/live/room/clearSeatWaitList";
    /**
     * 设置麦序声音
     */
    public static final String LIVE_ROOM_SETVOICEFLG = "/live/room/setVoiceFlg";
    /**
     * 设置房间推送
     */
    public static final String LIVE_ROOM_SETCOLLECT = "/live/room/setCollect";
    /**
     * 房间发送聊天
     */
    public static final String LIVE_ROOM_SENDCHAT = "/live/room/sendChat";
    /**
     * 礼物列表
     */
    public static final String LIVE_GIFT_INDEX = "/live/gift/index";
    public static final String LIVE_BLIND_BOX_V2_DETAIL = "/live/blindboxv2/detail";
    public static final String LIVE_BLIND_BOX_V2_DRAW = "/live/blindboxv2/draw";
    public static final String LIVE_BLIND_BOX_V2_RECORDS = "/live/blindboxv2/records";
    public static final String LIVE_BLIND_BOX_V2_RULES = "/live/blindboxv2/rules";
    public static final String LIVE_GIFT_TREASURE_LIST= "/live/gift/treasureList";
    public static final String LIVE_GIFT_DRAW_INDEX = "/live/gift/DrawFlgYList";
    /**
     * 背包礼物列表
     */
    public static final String LIVE_KNAPSACK_GIFT = "/user/knapsack/gift";
    /**
     * 赠送礼物
     */
    public static final String LIVE_GIFT_SEND = "/live/gift/send";
    public static final String LIVE_GIFT_SEND_TREASURE = "/live/treasure/send";
    public static final String LIVE_GIFT_SEND_TREASURE_MINE = "/live/treasure/open";
    /**
     * 赠送绘制礼物
     */
    public static final String LIVE_GIFT_SENDSPECIAL = "/live/gift/sendSpecial";
    /**
     * 赠送背包礼物
     */
    public static final String USER_KNAPSACK_SEND_GIFT = "/user/knapsack/sendGift";
    /**
     * 魅力排行榜
     */
    public static final String LIVE_RANK_CHARM = "/live/rank/getCoin";
//    public static final String LIVE_RANK_CHARM = "/live/rank/charm";
    /**
     * 财富排行榜
     */
    public static final String LIVE_RANK_RICH = "/live/rank/rich";
    //守护
    public static final String LIVE_RANK_GUARD = "/live/rank/guardRankingList";
    //喜爱/真爱/挚爱榜
    public static final String LIVE_RANK_LOVE = "/live/rank/loveRankingList2";
    //幸运榜
    public static final String LIVE_RANK_LUCK = "/live/rank/luckRankingList";
    /**
     * 玩柚排行榜
     */
    public static final String LIVE_RANK_PARTYRANKINGLIST = "/live/rank/PartyRankingList";
    /**
     * pk周榜
     */
    public static final String RANK_PK_WEEK = "/room/pk/getPkWeekRanking";
    /**
     * 直播排行榜
     */
    public static final String LIVE_RANK_LIVERANKINGLIST = "/live/rank/LiveRankingList";
    /**
     * 个人守护帮
     */
    public static final String LIVE_RANK_USERCOIN = "/live/rank/userCoin";
    /**
     * 麦上表情
     */
    public static final String LIVE_ROOM_SEATEMOTICON = "/live/room/seatEmoticon";
    /**
     * 发送麦上表情
     */
    public static final String LIVE_ROOM_SENDSEATEMOTICON = "/live/room/sendSeatEmoticon";
    /**
     * 获取最近房间聊天记录
     */
    public static final String LIVE_ROOM_GETLASTROOMCHAT = "/live/room/getLastRoomChat";
    /**
     * 获取声网token
     */
    public static final String LIVE_ROOM_GET_AGORATOKEN = "/live/room/getAgoraToken";
    public static final String LIVE_ROOM_GET_ZEGOTOKEN = "/live/room/getZegoToken";
    /**
     * 设置房间麦序是否锁麦
     */
    public static final String LIVE_ROOM_SETSEATOPEN = "/live/room/setSeatOpen";
    /**
     * 房间流水
     */
    public static final String LIVE_ROOM_WATERINFO = "/live/room/waterInfo";
    /**
     * 房间流水
     */
    public static final String LIVE_ROOM_WATERHOUR = "/live/room/waterHour";

    /**
     * 房间捕牛流水
     */
    public static final String LIVE_ROOM_CATTLE_WATERHOUR = "/live/room/cattleWater";
    /**
     * 查询房间流水
     */
    public static final String LIVE_ROOM_WATERLIST = "/live/room/waterList";
    /**
     * 房间收礼列表
     */
    public static final String LIVE_ROOM_GIFTLIST = "/live/room/giftList";
    /**
     * 重置甜心值
     */
    public static final String LIVE_ROOM_RESETHEARTVALUE = "/live/room/resetHeartValue";
    /**
     * 麦位收益
     */
    public static final String LIVE_ROOM_RESETHEARTVALUESTAT = "/live/room/seatHeartValueStat";
    /**
     * 麦序倒计时
     */
    public static final String LIVE_ROOM_COUNTDOWN = "/live/room/countDown";
    /**
     * 麦序倒计时配置
     */
    public static final String LIVE_ROOM_COUNTDOWN_CONFIG = "/live/room/countDownConfig";
    /**
     * 领取免费礼物
     */
    public static final String LIVE_ROOM_GETHEARTGIFT = "/live/room/getHeartGift";

    /**
     * 热度榜
     */
    public static final String LIVE_RANK_ROOMHOT = "/live/rank/roomHot";
    /**
     * PK中房间
     */
    public static final String ROOM_PK_ING = "/room/pk/getPkIngRoom";
    /**
     * 上一小时热度棒
     */
    public static final String LIVE_RANK_LAST_HOUR_ROOMHOT = "/live/rank/lastHourRoomHotRank";

    //#################################################################################################################
    /**
     * 语聊顶部头像
     */
    public static final String APP_BASEIC_USERINDEXHEAD = "/app/basic/userIndexHead";
    //#################################################################################################################
    /**
     * 反馈
     */
    public static final String USER_BASIC_FEEDBACK = "/app/basic/feedback";
    /**
     * 用户信息详情
     */
    public static final String USER_USER_INDEX = "/user/user/index";

    /**
     * 用户信息编辑
     */
    public static final String USER_PROFILE_EDITINFO = "/user/profile/editInfo";
    /**
     * 用户信息编辑修改
     */
    public static final String USER_PROFILE_SELECT = "/user/profile/select";
    /**
     * 设置黑名单
     */
    public static final String USER_USER_SETBLACK = "/user/user/setBlack";
    /**
     * 设置备注
     */
    public static final String USER_USER_SETUSERREMARK = "/user/user/setUserRemark";
    /**
     * 语音配置文字
     */
    public static final String USER_PROFILE_VOICEWORD = "/user/profile/voiceWord";
    /**
     * 提交实名认证
     */
    public static final String USER_PROFILE_ADDCENTIFICATION = "/user/profile/addCertification";
    /**
     * 支付宝实名认证信息
     */
    public static final String USER_PROFILE_ALIUSERCERTIFICATIONINIT = "/user/profile/aliUserCertificationInit";
    /**
     * 支付宝实名认证结果
     */
    public static final String USER_PROFILE_ALIUSERCERTIFICATIONRESULT = "/user/profile/aliUserCertificationResult";
    /**
     * 实名认证信息
     */
    public static final String USER_PROFILE_CENTIFICATION = "/user/profile/certification";
    /**
     * 手续费计算
     */
    public static final String USER_WITHDRAW_CALCULATE_SERVICECHARGE = "/user/withdraw/calculateServiceCharge";
    /**
     * 提现验证码
     */
    public static final String ACCOUNT_VERIFYCODE_WITHDRAW = "/account/verifycode/withdraw";
    /**
     * 提现
     */
    public static final String USER_WITHDRAW_ADD = "/user/withdraw/add";
    /**
     * 提现账号
     */
    public static final String USER_WITHDRAW_ACCOUNT = "/user/withdraw/account";
    /**
     * 提现记录
     */
    public static final String USER_WITHDRAW_LOG = "/user/withdraw/log";
    /**
     * 佣金流水
     */
    public static final String USER_PROFILE_DOTLOG = "/user/profile/dotLog";
    public static final String USER_PROFILE_USERFROZENDOTLOG = "/user/profile/userFrozenDotLog";
    public static final String USER_PROFILE_DOTLOG_DETAIL = "/user/profile/dotLogDetail";
    public static final String USER_PROFILE_USERFROZENDOTLOG_DETAIL = "/user/profile/userFrozenDotDetail";
    public static final String USER_PROFILE_BONUSLOG = "/user/profile/bonusLog";
    /**
     * 推广佣金流水
     */
    public static final String USER_PROFILE_CASHLOG = "/user/profile/cashLog";
    /**
     * 兑换套餐
     */
    public static final String USER_EXCHANGE_INDEX = "/user/exchange/index";

    /**
     * 分发金币
     */
    public static final String USER_SEND_DOT = "/user/exchange/send";
    public static final String USER_EXCHANGE_CHECK_ANCHOR = "/user/exchange/checkAnchor";
    /**
     * 兑换
     */
    public static final String USER_EXCHANGE_ADD = "/user/exchange/add";
    /**
     * 兑换记录
     */
    public static final String USER_EXCHANGE_LOG = "/user/exchange/log";
    /**
     * 充值列表
     */
    public static final String USER_RECHARGE_INDEX = "/user/recharge/index";
    /**
     * 首充活动信息
     */
    public static final String FIRST_RECHARGE_ACTIVITY = "/payment/recharge/firstRechargeActivity";
    /**
     * 充值限额操作
     */
    public static final String USER_RECHARGE_ORDEREVENT = "/user/recharge/orderEvent";
    /**
     * 账单流水
     */
    public static final String USER_PROFILE_COIN_LOG = "/user/profile/coinLog";
    /**
     * 金币流水详情
     */
    public static final String USER_PROFILE_COIN_LOG_DETAIL = "/user/profile/coinLogDetail";
    /**
     * 陪玩币流水
     */
    public static final String USER_PROFILE_TECHNICIANCOIN_LOG = "/user/profile/technicianCoinLog";
    public static final String USER_PROFILE_TECHNICIANCOIN_LOG_DETAIL = "/user/profile/technicianCoinLogDetail";
    /**
     * 支付宝下单
     */
    public static final String USER_RECHARGE_ZFB = "/user/recharge/zfb";
    /**
     * 微信下单
     */
    public static final String USER_RECHARGE_WX = "/user/recharge/wx";
    /**
     * 邀请信息
     */
    public static final String USER_PROFILE_INVITE_INFO = "/user/profile/inviteInfo";
    /**
     * 邀请详情
     */
    public static final String USER_PROFILE_INVITE_DETAIL = "/user/profile/inviteDetail";
    /**
     * 用户权益列表
     */
    public static final String USER_PROFILE_ACCREDITS = "/user/profile/accredits";
    /**
     * 财富等级
     */
    public static final String USER_PROFILE_RICHLEVEL = "/user/profile/richLevel";
    /**
     * 魅力等级
     */
    public static final String USER_PROFILE_CHARMLEVEL = "/user/profile/charmLevel";
    /**
     * 关于我们
     */
    public static final String APP_BASIC_ABOUTUS = "/app/basic/aboutUs";
    //########################################################  消息 #########################################################
    /**
     * 系统消息
     */
    public static final String USER_MESSAGE_SYSTEM = "/user/message/system";
    /**
     * 消息未读数
     */
    public static final String USER_MESSAGE_INDEX = "/user/message/index";
    /**
     * 系统公告
     */
    public static final String USER_MESSAGE_SYSTEMNOTIFY = "/user/message/systemNotification";
    /**
     * 消息列表
     */
    public static final String USER_MESSAGE_LIST = "/user/message/list";
    /**
     * 消息列表删除
     */
    public static final String USER_MESSAGE_REMOVEDIALOG = "/user/message/removeDialog";
    /**
     * 关注消息
     */
    public static final String USER_MESSAGE_NOTIFICATION = "/user/message/notification";
    /**
     * 接受公会邀请
     */
    public static final String USER_MESSAGE_ACCEPTORGANIZATION = "/user/message/acceptOrganization";
    /**
     * 拒绝公会邀请
     */
    public static final String USER_MESSAGE_REJECTORGANIZATION = "/user/message/rejectOrganization";
    public static final String USER_MESSAGE_CHATLIST = "/user/message/chatList";
    //#################################################################################################################


    //#####################################################   金蛋  ############################################################

    /**
     * 金蛋信息
     */
    public static final String LIVE_EGG_INFO = "/live/egg/info";
    /**
     * 购买金蛋锤子
     */
    public static final String LIVE_EGG_BUYHAMMER = "/live/egg/buyHammer";
    /**
     * 金蛋修改设置
     */
    public static final String LIVE_EGG_UPDATASETTING = "/live/egg/updateSetting";
    /**
     * 我的中奖纪录
     */
    public static final String LIVE_EGG_MYHISTORY = "/live/egg/myHistory";
    /**
     * 金蛋排行
     */
    public static final String LIVE_EGG_RANK = "/live/rank/egg";
    /**
     * 金蛋排行头部
     */
    public static final String LIVE_EGG_REWARDLOG = "/live/egg/rewardLog";
    /**
     * 金蛋
     */
    public static final String LIVE_EGG_BREAK = "/live/egg/break";


    //#####################################################   声音  ############################################################
    /**
     * 录制声音内容
     */
    public static final String USER_VOICE_ADDINFO = "/user/voice/addInfo";
    /**
     * 发布录制声音内容
     */
    public static final String USER_VOICE_ADD = "/user/voice/add";
    /**
     * 首页声音推荐
     */
    public static final String USER_VOICE_INDEX = "/user/voice/index";
    /**
     * 喜欢
     */
    public static final String USER_VOICE_LIKE = "/user/voice/like";
    /**
     * 不 喜欢
     */
    public static final String USER_VOICE_DISLIKE = "/user/voice/dislike";
    /**
     * 打招呼
     */
    public static final String USER_MESSAGE_SAYHI = "/user/message/sayHi";
    public static final String USER_MESSAGE_SAYHILIST = "/user/message/sayHiList";

    //#################################################################  相亲房 #######################################################################
    /**
     * 进入心动选择
     */
    public static final String LIVE_ROOM_ENTERFRIENDSELECT = "/live/room/enterFriendSelect";
    /**
     * 重新开始
     */
    public static final String LIVE_ROOM_RESTARTFRIENDMODEL = "/live/room/restartFriendModel";
    /**
     * 公布心动
     */
    public static final String LIVE_ROOM_FRIENDCHANFGETOFINISH = "/live/room/friendChangeToFinish";
    /**
     * 选择心动对象
     */
    public static final String LIVE_ROOM_SELECTLIKEUSER = "/live/room/selectLikeUser";
    /**
     * 相亲玩法
     */
    public static final String APP_BASIC_FRIENDROOMRULE = "/app/basic/friendRoomRule";
    /**
     * 房间活动banner
     */
    public static final String USER_ACTIVITY_LIST = "/user/activity/list";
    //################################################################     团战房     ###################################

    /**
     * 团战玩法
     */
    public static final String APP_BASIC_TEAMBATTLESROOMRULE = "/app/basic/teamBattlesRoomRule";
    /**
     * 开始PK
     */
    public static final String LIVE_ROOM_STARTTEAMBATTLESSTAT = "/live/room/startTeamBattlesStat";
    /**
     * 重新开始
     */
    public static final String LIVE_ROOM_RESTARTTEAMBATTLES = "/live/room/restartTeamBattles";


    //################################################################     电台房     ###################################
    /**
     * 我的守护信息
     */
    public static final String ROOM_RADIO_MYGUARD = "/room/radio/myGuard";
    /**
     * 电台守护价格配置
     */
    public static final String ROOM_RADIO_GUARDCONFIG = "/room/radio/guardConfig";
    /**
     * 购买电台守护
     */
    public static final String ROOM_RADIO_BUYRADIOGUARD = "/room/radio/buyRadioGuard";
    /**
     * 守护榜
     */
    public static final String LIVE_ROOM_RADIOGUARD = "/live/rank/radioGuard";
    //################################################################     app好友     ###################################
    /**
     * 好友私信列表
     */
    public static final String LIVE_ROOM_INVITEUSERLIST = "/live/room/inviteUserList";
    /**
     * 发送房间邀请
     */
    public static final String LIVE_ROOM_SEND_ROOMINVITE = "/live/room/sendRoomInvite";

    //################################################################     装饰商城     ###################################
    /**
     * 装扮列表
     */
    public static final String ORNAMENT_ORNAMENT_LIST = "/ornament/ornament/list";
    public static final String ORNAMENT_ORNAMENT_LISTV2 = "/ornament/ornament/listV2";
    /**
     * 购买装扮
     */
    public static final String ORNAMENT_ORNAMENT_BUY = "/ornament/ornament/buy";
    /**
     * 靓号库
     */
    public static final String ORNAMENT_SPECIALNUMBER_INDEX = "/ornament/specialnumber/index";
    /**
     * 购买用户靓号
     */
    public static final String ORNAMENT_SPECIALNUMBER_BUYUSERNUMBER = "/ornament/specialnumber/buyUserNumber";
    /**
     * 购买房间靓号
     */
    public static final String ORNAMENT_SPECIALNUMBER_BUYROOMNUMBER = "/ornament/specialnumber/buyRoomNumber";

    /**
     * 我的装饰
     */
    public static final String ORNAMENT_ORNAMENT_OWNER = "/ornament/ornament/owner";

    /**
     * 我的装饰列表
     */
    public static final String ORNAMENT_ORNAMENT_OWNERLIST = "/ornament/ornament/ownerList";

    /**
     * 关系加速卡关系列表
     */
    public static final String ORNAMENT_ORNAMENT_INTIMACY_ACCELERATION_LIST = "/ornament/ornament/intimacyAccelerationList";

    /**
     * 使用关系加速卡
     */
    public static final String ORNAMENT_ORNAMENT_USE_INTIMACY_ACCELERATION = "/ornament/ornament/useIntimacyAcceleration";

    /**
     * 使用房间热度值卡
     */
    public static final String ORNAMENT_ORNAMENT_USE_ROOM_HOT_BOOST = "/ornament/ornament/useRoomHotBoost";

    /**
     * 积分商城
     */
    public static final String ORNAMENT_ORNAMENT_SCORESHOP = "/ornament/ornament/scoreShop";


    //################################################################     青少年模式     ###################################
    /**
     * 修改青少年模式
     * 是否开启青少年模式
     * 允许值: 'Y(开启)', 'N(关闭)'
     */
    public static final String USER_PROFILE_UPDATETEENAGERSFLG = "/user/profile/updateTeenagersFlg";

    //################################################################     签到    任务 ###################################
    /**
     * 签到详情
     */
    public static final String USER_TASK_SIGNINDETAIL = "/user/task/signinDetail";
    /**
     * 签到
     */
    public static final String USER_TASK_SIGNINADD = "/user/task/signinAdd";
    /**
     * 任务中心
     */
    public static final String USER_TASK_INDEX = "/user/task/index";
    /**
     * 领取任务奖励
     */
    public static final String USER_TASK_GETREWARD = "/user/task/getReward";
    /**
     * 分享成功
     */
    public static final String USER_PROFILE_SHARE_SUCCESS = "/user/profile/shareSuccess";
    /**
     * 积分明细
     */
    public static final String USER_PROFILE_SCORELOG = "/user/profile/scoreLog";
    /**
     * 兑换星星
     */
    public static final String ORNAMENT_SCORE_EXCHANGE_STARS = "/ornament/ornament/scoreExchangeStars";


    //################################################################     公聊大厅    ###################################
    /**
     * 头条
     */
    public static final String LIVE_PUBLICCHAT_INDEX = "/live/publicchat/index";
    /**
     * 历史记录
     */
    public static final String LIVE_PUBLICCHAT_HISTORY = "/live/publicchat/history";

    /**
     * 首页顶部 快速进入推荐房间
     */
    public static final String LIVE_QUICK_ROOM = "/live/room/randomRoom";

    /**
     * 头条预计排序
     */
    public static final String LIVE_PUBLICCHAT_GETTOPINDEX = "/live/publicchat/getTopIndex";
    /**
     * 发送消息
     */
    public static final String LIVE_PUBLICCHAT_SEND = "/live/publicchat/send";

    //################################################################     注销    ###################################
    /**
     * 获取旗下的所有app
     */
    public static final String USER_PROFILE_WEITTENOFFINFO = "/user/profile/writtenOffInfo";
    /**
     * 注销账号
     */
    public static final String USER_PROFILE_WEITTENOFF = "/user/profile/writtenOff";
    //################################################################     红包    ###################################
    /**
     * 当前是否有红包雨
     */
    public static final String ROOM_RANDREWARD_INDEX = "/room/randreward/index";
    /**
     * 领取随机奖励红包
     */
    public static final String ROOM_RANDREWARD_GETREWARD = "/room/randreward/getReward";

//################################################      陪玩  #########################################################
    /**
     * 达人在线
     */
    public static final String TECHNICIAN_USER_ONLINE = "/technician/user/online";
    /**
     * 技能分类
     */
    public static final String TECHNICIAN_SKILL_INDEX = "/technician/skill/index";
    /**
     * 全部技能分类
     */
    public static final String TECHNICIAN_SKILL_LIST = "/technician/skill/list";

    /**
     * 陪玩用户技能列表
     */
    public static final String TECHNICIAN_USER_LIST = "/technician/user/list";
    public static final String TECHNICIAN_USER_LIST_RANK = "/technician/user/listV2";
    public static final String TECHNICIAN_USER_LIST_V2 = "/technician/user/listV3";
    /**
     * 用户技能列表
     */
    public static final String TECHNICIAN_USER_INDEX = "/technician/user/index";
    /**
     * 技能详情
     */
    public static final String TECHNICIAN_USER_DETAIL = "/technician/user/detail";
    /**
     * 技能评价
     */
    public static final String TECHNICIAN_USER_EVALUATE = "/technician/user/evaluate";
    /**
     * 添加技能
     */
    public static final String TECHNICIAN_USER_ADDTECHNICIAN = "/technician/user/addTechnician";
    /**
     * 筛选过滤条件
     */
    public static final String TECHNICIAN_USER_FILTERCONDITION = "/technician/user/filterCondition";
    /**
     * 准备下单
     */
    public static final String TECHNICIAN_ORDER_PREPARE = "/technician/order/prepare";
    /**
     * 下单
     */
    public static final String TECHNICIAN_ORDER_ADD = "/technician/order/add";
    /**
     * 添加评论
     */
    public static final String TECHNICIAN_ORDER_ADDCOMMMENT = "/technician/order/addComment";
    /**
     * 下单记录
     */
    public static final String TECHNICIAN_ORDER_PAYLIST = "/technician/order/payList";
    /**
     * 接单记录
     */
    public static final String TECHNICIAN_ORDER_GETLIST = "/technician/order/getList";
    /**
     * 订单详情
     */
    public static final String TECHNICIAN_ORDER_DETAIL = "/technician/order/detail";
    /**
     * 拒绝接单
     */
    public static final String TECHNICIAN_ORDER_REFUSE = "/technician/order/refuse";
    /**
     * 接单
     */
    public static final String TECHNICIAN_ORDER_ACCEPT = "/technician/order/accept";
    /**
     * 立即服务
     */
    public static final String TECHNICIAN_ORDER_SENDSTART = "/technician/order/sendStart";
    /**
     * 取消服务
     */
    public static final String TECHNICIAN_ORDER_CANCEL = "/technician/order/cancel";
    /**
     * 用户同意提前开始服务
     */
    public static final String TECHNICIAN_ORDER_ACCEPTSTART = "/technician/order/acceptStart";
    /**
     * 用户拒绝提前开始服务
     */
    public static final String TECHNICIAN_ORDER_REFUNDSTART = "/technician/order/refuseStart";
    /**
     * 陪玩提交结果
     */
    public static final String TECHNICIAN_ORDER_ACCOUNTING = "/technician/order/accounting";
    /**
     * 用户确认结果
     */
    public static final String TECHNICIAN_ORDER_CONFIRMFINISH = "/technician/order/confirmFinish";
    public static final String TECHNICIAN_ORDER_FINISH = "/technician/order/finish";
    /**
     * 用户结算驳回
     */
    public static final String TECHNICIAN_ORDER_REJECTACCOUNTING = "/technician/order/rejectAccounting";
    /**
     * 评价标签
     */
    public static final String TECHNICIAN_ORDER_EVALUATETITLE = "/technician/order/evaluateTitle";
    /**
     * 已评价内容
     */
    public static final String TECHNICIAN_ORDER_VIEWORDERCOMMENT = "/technician/order/viewOrderComment";
    /**
     * 退款、申诉、 拒绝退款原因
     */
    public static final String TECHNICIAN_ORDER_CONFIGREASON = "/technician/order/configReason";
    /**
     * 申请退款
     */
    public static final String TECHNICIAN_ORDER_REFUND = "/technician/order/refund";
    /**
     * 陪玩接受退款
     */
    public static final String TECHNICIAN_ORDER_ACCEPTREFUND = "/technician/order/acceptRefund";
    /**
     * 拒绝退款
     */
    public static final String TECHNICIAN_ORDER_REFUSEREFUND = "/technician/order/refuseRefund";
    /**
     * 用户申诉
     */
    public static final String TECHNICIAN_ORDER_APPEAL = "/technician/order/appeal";
    /**
     * 用户取消退款
     */
    public static final String TECHNICIAN_ORDER_CANCELREFUND = "/technician/order/cancelRefund";
    /**
     * 每月排行榜
     */
    public static final String TECHNICIAN_USER_MONTHGETRANK = "/technician/user/monthGetRank";
    /**
     * 我的技能管理
     */
    public static final String TECHNICIAN_USER_MYTECHNICIANLIST = "/technician/user/myTechnicianList";
    /**
     * 修改陪玩开关
     */
    public static final String TECHNICIAN_USER_CHANGEOPENTECHNICIAN = "/technician/user/changeOpenTechnician";
    /**
     * 陪玩技能详情
     */
    public static final String TECHNICIAN_USER_MYTECHNICIAN = "/technician/user/myTechnician";
    /**
     * 修改技能价格
     */
    public static final String TECHNICIAN_USER_PRICETECHNICIAN = "/technician/user/priceTechnician";
    /**
     * 修改技能
     */
    public static final String TECHNICIAN_USER_UPDATETECHNICIAN = "/technician/user/updateTechnician";
    /**
     * 陪玩收入流水
     */
    public static final String TECHNICIAN_USER_DOTWATER = "/technician/user/dotWater";
    /**
     * 设置主技能
     */
    public static final String TECHNICIAN_USER_SETTOP = "/technician/user/setTop";
    /**
     * s搜索
     */
    public static final String TECHNICIAN_USER_SEARCH = "/technician/user/search";
    /**
     * 聊天信息
     */
    public static final String TECHNICIAN_USER_CHATINFO = "/technician/user/chatInfo";
    /**
     * 我的接单信息
     */
    public static final String TECHNICIAN_USER_MYINFO = "/technician/user/myInfo";
    /**
     * 派单记录
     */
    public static final String USER_MESSAGE_ORDERDEMANDLIST = "/user/message/OrderDemandList";
    /**
     * 派单
     */
    public static final String LIVE_ROOM_ADDORDERDEMAND = "/live/room/addOrderDemand";
    /**
     * 技能列表
     */
    public static final String TECHNICIAN_SKILL_ALL_CHILDLIST = "/technician/skill/allChildList";
    /**
     * 修改派单消息设置
     */
    public static final String USER_PROFILE_CHANGEDEMANDSET = "/user/profile/changeDemandSet";
    /**
     * 修改派单状态
     */
    public static final String LIVE_ROOM_CHANGEORDERDEMANDSTATE = "/live/room/changeorderDemandState";

    //###################################################################################################################
    /**
     * 爵位
     */
    public static final String USER_PROFILE_NOBILITY = "/user/profile/nobility";
    //####################################################     表白墙            ###############################################################
    /**
     * 列表
     */
    public static final String USER_LOVE_WALL_LIST = "/user/lovewall/list";
    /**
     * 评论
     */
    public static final String USER_LOVE_WALL_REPLYDETAILS = "/user/lovewall/replyDetails";
    /**
     * 点赞
     */
    public static final String USER_LOVE_WALL_LIKE = "/user/lovewall/like";
    /**
     * 评论列表
     */
    public static final String USER_LOVE_WALL_REPLY_LIST = "/user/lovewall/replyList";
    /**
     * 评论
     */
    public static final String USER_LOVE_WALL_ADDREPLY = "/user/lovewall/addReply";
    /**
     * 删除评论
     */
    public static final String USER_LOVE_WALL_DELETEREPLY = "/user/lovewall/deleteReply";
    /**
     * 详情
     */
    public static final String USER_LOVE_WALL_DETAIL = "/user/lovewall/detail";
    /**
     * 举报
     */
    public static final String USER_LOVE_WALL_REPORT = "/user/lovewall/report";
    /**
     * 排行榜
     */
    public static final String USER_LOVE_WALL_RANK = "/user/lovewall/rank";
    //############################################################################################################

    /**
     * 发送红包
     */
    public static final String LIVE_ROOM_SEND_REDPACKET = "/live/redenvelopet/sendRedEnvelopeT";
    public static final String LIVE_SEND_REDPACKET = "/live/redenvelopet/sendChat";
    /**
     * 領取
     */
    public static final String LIVE_ROOM_TAKE_REDPACKET = "/live/redenvelopet/takeRedEnvelope";
    /**
     * 详情
     */
    public static final String LIVE_ROOM_REDPACKET_DETAIL = "/live/redenvelopet/RedEnvelopeDetail";

    /**
     * 首页
     */
    public static final String APP_BASIC_HOME = "/app/basic/home";
    /**
     * 在綫
     */
    public static final String USER_USER_ONLINE = "/user/user/online";
    /**
     * 在玩
     */
    public static final String USER_USER_ATPLAY = "/user/user/atPlay";

    //#####################################################################################################################
    /**
     * 在玩
     */
    public static final String USER_MUSIC_DETAILLIST = "/user/music/detailList";
    /**
     * 歌曲搜索
     */
    public static final String USER_MUSIC_INDEX = "/user/music/index";
    /**
     * 歌曲推荐
     */
    public static final String USER_MUSIC_RECOMMEND = "/user/music/recommend";
    /**
     * 添加到挑战
     */
    public static final String USER_MUSIC_GET = "/user/music/get";
    /**
     * 上传领唱
     */
    public static final String USER_MUSIC_UPLOAD = "/user/music/upload";
    /**
     * 领唱详情
     */
    public static final String USER_MUSIC_LEADERDETAIL = "/user/music/leaderDetail";
    /**
     * 删除挑战
     */
    public static final String USER_MUSIC_DELETEMYCHALLENGE = "/user/music/delMyChallenge";
    /**
     * 排行榜
     */
    public static final String LIVE_RANK_MUSIC = "/live/rank/music";
    /**
     * 正在组队房
     */
    public static final String USER_MUSICGAME_TEAMROOMLIST = "/user/Musicgame/teamRoomList";
    /**
     * 正在游戏房
     */
    public static final String USER_MUSICGAME_GAMEROOMLIST = "/user/Musicgame/GameRoomList";
    /**
     * 进入组对房
     */
    public static final String USER_MUSICGAME_ENTERTEAMROOM = "/user/Musicgame/enterTeamRoom";
    /**
     * 创建组对房
     */
    public static final String USER_MUSICGAME_CREATETEAMROOM = "/user/Musicgame/createTeamRoom";
    /**
     * 组队房邀请好友列表
     */
    public static final String USER_MUSICGAME_GET_INVITE_USERLIST = "/user/Musicgame/getInviteUserList";
    /**
     * 邀请好友
     */
    public static final String USER_MUSICGAME_INVITEUSER = "/user/Musicgame/InviteUser";
    /**
     * 退出组队房间
     */
    public static final String USER_MUSICGAME_EXITTEAMROOM = "/user/Musicgame/exitTeamRoom";
    /**
     * 组队房房主踢人
     */
    public static final String USER_MUSICGAME_REMOVETEAMUSER = "/user/Musicgame/removeTeamUser";
    /**
     * 组队房准备
     */
    public static final String USER_MUSICGAME_READY = "/user/Musicgame/ready";
    /**
     * 组队房坐下并准备
     */
    public static final String USER_MUSICGAME_TEAMENTER_SEAT = "/user/musicgame/teamEnterSeat";
    /**
     * 开始匹配
     */
    public static final String USER_MUSICGAME_MATCH = "/user/Musicgame/match";

    /**
     * 开始游戏
     */
    public static final String USER_MUSICGAME_START = "/user/musicgame/startGame";

    /**
     * 快速匹配
     */
    //    public static final String USER_MUSICGAME_FASTMATCH="/user/Musicgame/fastMatch";
    public static final String USER_MUSICGAME_FASTMATCH = "/user/musicgame/fastEnterTeam";

    /**
     * 取消匹配
     */
    public static final String USER_MUSICGAME_CANCELMATCH = "/user/Musicgame/cancelMatch";
    /**
     * 发送音乐房间聊天通知
     */
    public static final String USER_MUSICGAME_SEND_CHAT = "/user/Musicgame/sendChat";
    /**
     * 邀请码获取用户信息
     */
    public static final String USER_USER_INVITE_CODEUSER = "/user/user/inviteCodeUser";
    /**
     * 游戏房战绩排名
     */
    public static final String USER_MUSICGAME_MUSIC_GAME_RANKING = "/user/Musicgame/musicGameRanking";
    /**
     * 游戏房围观列表
     */
    public static final String USER_MUSICGAME_ONLOOKERSLIST = "/user/Musicgame/onlookersList";
    /**
     * 组队房围观列表
     */
    public static final String USER_MUSICGAME_TEAMONLOOKS = "/user/musicgame/teamOnlookers";

    /**
     * 进入游戏房间
     */
    public static final String USER_MUSICGAME_ENTERGAMEROOM = "/user/Musicgame/enterGameRoom";
    /**
     * 退出游戏房
     */
    public static final String USER_MUSICGAME_EXITGAMEROOM = "/user/Musicgame/exitGameRoom";
    /**
     * 组队房下麦
     */
    public static final String USER_MUSICGAME_TEAMLEAVESEAT = "/user/musicgame/teamLeaveSeat";
    /**
     * 抢唱
     */
    public static final String USER_MUSICGAME_GRABSING = "/user/Musicgame/grabSing";
    /**
     * 歌曲识别
     */
    public static final String USER_MUSICGAME_AIIDENTIFY = "/user/Musicgame/AIIdentify";
    /**
     * 心跳
     */
    public static final String USER_MUSICGAME_HEARTBEAT = "/user/Musicgame/heartbeat";
    /**
     * 游戏房心跳
     */
    public static final String USER_MUSICGAME_GAME_HEARTBEAT = "/user/profile/pageHeartBeat";
    /**
     * 获取用户音乐房间信息
     */
    public static final String USER_MUSICGAME_USERMUSICROOMINFO = "/user/Musicgame/userMusicRoomInfo";
    /**
     * 房间用户资料卡
     */
    public static final String USER_MUSICGAME_GAMEUSERINFO = "/user/Musicgame/gameUserInfo";
    /**
     * 抢唱 -> 查看游戏用户资料卡
     */
    public static final String USER_MUSICGAME_GAMEUSERINFO_SEAT = "/user/Musicgame/gameUserInfo";
    /**
     * 组队房房主锁麦
     */
    public static final String USER_MUSICGAME_LOCKSOUND = "/user/Musicgame/lockSound";
    /**
     * 获取游戏用户状态
     */
    public static final String USER_MUSICGAME_GETGAMEUSERSTATUS = "/user/Musicgame/getGameUserStatus";
    /**
     * 退出房间
     */
    public static final String USER_PROFILE_LEAVEROOM = "/user/profile/leaveRoom";
    /**
     * 设置房间冠名
     */
    public static final String PARTY_ROOM_CAMPTION = "/live/room/settingNaming";
    /**
     * 获取用户列表-房间冠名
     */
    public static final String PARTY_ROOMM_USER_LIST_AND_CAMPTION = "/live/room/getRoomNamingList";


    // ******************************************  个人直播 *******************************************//
    /**
     * 首页在玩列表
     */
    public static final String HOME_AT_PLAY_LIST = "/user/user/atPlayList";
    /**
     * 获取房间设置
     */
    public static final String LIVE_ROOM_SET = "/live/room/setting";
    /**
     * 开始直播
     */
    public static final String LIVE_ROOM_START = "/room/live/start";
    /**
     * 结束直播
     */
    public static final String LIVE_ROOM_END = "/room/live/end";
    /**
     * 设置房间背景
     */
    public static final String LIVE_ROOM_SETTING_BG = "/room/live/settingRoomBackground";
    /**
     * 通知粉丝
     */
    public static final String LIVE_ROOM_NOTIFY_FANS = "/room/live/notifyFans";


    /**
     * 首页关注
     */
    public static final String HOME_FOLLOW = "/user/user/follow";


    //#####################################################################
    /**
     * 拨打
     */
    public static final String CALL_USER_USER_CALLINDEX = "/user/call/index";
    /**
     * 接听
     */
    public static final String CALL_USER_USER_CALLANSWER = "/user/call/callAnswer";
    /**
     * 取消
     */
    public static final String CALL_USER_USER_MATCHINGNOANSWER = "/user/call/CallHangUp";
    /**
     * 无应答取消
     */
    public static final String CALL_USER_USER_CALLAUTOMATIC = "/user/call/Automatic";
    /**
     * 拒绝
     */
    public static final String CALL_USER_USER_MATCHINGDECLINE = "/user/call/CallDecline";
    /**
     * 挂断
     */
    public static final String CALL_USER_USER_HANGUP = "/user/call/AnswerHangUp";
    /**
     * 开始语音
     */
    public static final String CALL_USER_USER_STARTVOICECALL = "/user/call/startCall";
    /**
     * 语音心跳
     */
    public static final String CALL_USER_USER_MONITORVOICE = "/user/call/pageHeartBeat";
    /**
     * 接听前心跳
     */
    public static final String CALL_USER_USER_PAGEHEARTBEATCALL = "/user/call/pageHeartBeatCall";

    /**
     * 是否已经开始
     */
    public static final String CALL_USER_USER_MONITORCALLNORMAL = "/user/call/monitorCallNormal";
    /**
     * 判断当前私聊通话是否挂断
     */
    public static final String CALL_USER_IS_END = "/user/user/privateCall";

    /**
     * 首页直播房分类
     */
    public static final String LIVE_ROOM_CATEGORY = "/room/live/getLiveRoomCategory";
    /**
     * 直播房列表
     */
    public static final String LIVE_ROOM_LIST = "/room/live/liveRoomlist";


    /**
     * 表情包分类
     */
    public static final String LIVE_ROOM_GETEXPRESSIONCATEGORY = "/live/room/getExpressionCategory";
    /**
     * 表情包
     */
    public static final String LIVE_ROOM_GETEXPRESSION = "/live/room/getExpression";
    /**
     * 音效
     */
    public static final String LIVE_ROOM_GETSOUNDEFFECT = "/live/room/getSoundEffect";

    /**
     * 首页推荐热聊中
     */
    public static final String HOME_RECOMMEND_HOT_CHAT = "/user/user/hotChatUser";

    /**
     * 获取礼物头条最豪榜/最新榜
     */
    public static final String MOST_RICH_LIST = "/live/publicchat/getGiftTopMsgRanking";

    /**
     * 关注房间所有用户
     */
    public static final String ROOM_FOLLOW_ALL = "/user/user/setFollowRoomAllUser";
    /**
     * 给房主发送邀请上麦通知
     */
    public static final String INVITE_ONE_MINUTE_LATER = "/live/room/sendInviteOnSeat";


    //#####################################################################

    /**
     * 获取房间游戏
     */
    public static final String ROOM_GAME_LIST = "/live/room/getRoomGame";
    /**
     * 添加/保存房间游戏
     */
    public static final String ROOM_GAME_SAVE = "/live/room/saveRoomGame";
    /**
     * 删除房间游戏
     */
    public static final String ROOM_GAME_DELETE = "/live/room/deleteRoomGame";
    /**
     * 获取房间游戏玩法
     */
    public static final String ROOM_GAME_Method_LIST = "/live/room/getRoomGameMethod";
    /**
     * 保存房间游戏玩法
     */
    public static final String ROOM_GAME_Method_SAVE = "/live/room/saveRoomGameMethod";
    /**
     * 发送我要玩
     */
    public static final String ROOM_GAME_I_WANT_TO_PLAY = "/live/room/sendIWantToPlay";

    /**
     * 每日推荐进房
     */
    public static final String ROOM_RECOMMOND_DAILY = "/live/room/recommendEnterRoom";
    /**
     * 发送拒绝上麦给房主
     */
    public static final String ROOM_SendReject = "/live/room/sendRejectUpperSeat";

    /**
     * 获取房间话题分类
     */
    public static final String ROOM_TOPIC_CATEGORY = "/live/room/getRoomTopicCategory";
    /**
     * 获取房间话题列表
     */
    public static final String ROOM_TOPIC_LIST = "/live/room/getRoomTopicList";
    /**
     * 勾选房间话题
     */
    public static final String ROOM_TOPIC_SELECT = "/live/room/selectRoomTopic";
    /**
     * 切换下一个房间话题
     */
    public static final String ROOM_TOPIC_NEXT = "/live/room/switchNextRoomTopic";
    /**
     * 关闭房间话题
     */
    public static final String ROOM_TOPIC_CLOSE = "/live/room/closeRoomTopic";


    /**
     * 随机获取pk房间列表
     */
    public static final String ROOM_PK_RANDOM_LIST = "/room/pk/randList";
    /**
     * 发起邀请PK
     */
    public static final String ROOM_SEND_PK_INVITE = "/room/pk/sendInvite";

    /**
     * 搜索PK房间
     */
    public static final String ROOM_SEARCH_PK_ROOM = "/room/pk/search";

    /**
     * 邀请列表
     */
    public static final String ROOM_INVITE_LIST = "/room/pk/inviteList";

    /**
     * 展示历史pk过的房间列表
     */
    public static final String ROOM_INVITE_LIST_HISTORY = "/room/pk/history";
    /**
     * 接受邀请
     */
    public static final String ROOM_PK_GTEINVITE = "/room/pk/getInvite";
    /**
     * 拒绝PK邀请
     */
    public static final String ROOM_PK_REFUSEINVITE = "/room/pk/refuseInvite";
    /**
     * 申请跳过环节
     */
    public static final String ROOM_PK_SKIPSTEP = "/room/pk/skipStep";
    /**
     * 房间PK信息
     */
    public static final String ROOM_PK_INFO = "/room/pk/info";
    /**
     * 申请、同意提前结束PK
     */
    public static final String ROOM_PK_CUTSHORT = "/room/pk/cutShort";
    /**
     * PK时修改对方房间声音
     */
    public static final String ROOM_PK_CHANGEPKVOICE = "/room/pk/changePkVoice";
    /**
     * 拒绝提前结束PK
     */
    public static final String ROOM_PK_REFSUER_CUT_SHORT = "/room/pk/refuseCutShort";
    /**
     * 拒绝跳过环节
     */
    public static final String ROOM_PK_REFSUER_SKIPSTEP = "/room/pk/refuseSkipStep";
    /**
     * 首冲奖励领取
     */
    public static final String USER_PROFILE_SAVEFIRSTRECHARGEREWARD = "/user/profile/saveFirstRechargeReward";
    /**
     * 首页推荐合一接口
     */
    public static final String HOME_USER_RECOMEND_INDEX = "/user/user/indexV290";
    /**
     * 获取热度值最高房间
     */
    public static final String HOME_LIVE_ROOM_GETHOTVALUEROOMID = "/live/Room/getMostHotValueRoomId";


    /**
     * 我的-活动中心
     */
    public static final String HOME_ACTIVITY_CENTER = "/app/basic/activityCenter";
    /**
     * 打招呼
     */
    public static final String USER_USER_SENDSAYHI = "/user/user/sendSayHi";

    /**
     * 封禁账号
     */
    public static final String FORBID_ACCOUNT = "/user/user/forbidAccount";
    /**
     * 更新用户位置信息
     */
    public static final String USER_USER_UPDATEUSERLOCATION = "/user/user/updateUserLocation";
    /**
     * 速配
     */
    public static final String USER_USER_QUICKMATCH = "/user/user/quickMatch";
    /**
     * 确认推送
     */
    public static final String USER_USER_CONFIRMQUICKMATCH = "/user/user/confirmQuickMatch";
    /**
     * 获取消息页面房间
     */
    public static final String LIVE_ROOM_GETMSGPAGEROOM = "/live/room/getMsgPageRoom";
    /**
     * 首页技能显示
     */
    public static final String V3_TECHNICIAN_SKILL_HOME = "/technician/skill/home";
    /**
     * 获取陪陪等级配置
     */
    public static final String V3_TECHNICIAN_USER_GETTECHNICIANLEVEL = "/technician/user/getTechnicianLevel";

    /**
     * 全部技能
     */
    public static final String V3_TECHNICIAN_SKILL_LIST = "/technician/skill/all";
    /**
     * 获取技能价格配置
     */
    public static final String V3_TECHNICIAN_USER_LEVEL_PRICE = "/technician/user/getSkillPriceConfig";
    /**
     * 下单
     */
    public static final String V3_TECHNICIAN_ORDER_COMMITORDER = "/technician/order/commitOrder";
    /**
     * 设置聊天置顶
     */
    public static final String V3_MESSAGE_TOP = "/user/message/setTop";
    /**
     * 变更5分钟响应状态
     */
    public static final String V3_TECHNICIAN_CHANGE_FIVE_RESPONSE = "/technician/user/changeFiveResponse";
    /**
     * 陪陪任务列表
     */
    public static final String V3_TECHNICIAN_TASK_LIST = "/technician/user/getTechnicianTask";
    /**
     * 领取陪玩任务奖励
     */
    public static final String V3_TECHNICIAN_RECEIVE_TASK = "/technician/user/receiveTaskReward";
    /**
     *
     */
    public static final String V3_TECHNICIAN_LEVEL_DATA = "/technician/user/getLevelPrivilege";
    /**
     * 付款
     */
    public static final String V3_TECHNICIAN_ORDER_PAYORDER = "/technician/order/payOrder";
    /**
     * 取消订单
     */
    public static final String V3_TECHNICIAN_ORDER_CANCELWAITOAYORDER = "/technician/order/cancelWaitPayOrder";
    /**
     * 获取热门标签
     */
    public static final String V3_HOME_HOT_TAG = "/user/shortposts/getTagV3";
    /**
     * 在线的关注列表
     */
    public static final String V3_ATTENTION_FOLLOW_LIST = "/user/user/getMyFollowOnlineUser";
    /**
     * 用户访问统计
     */
    public static final String V3_USER_VISIT_CENSUS = "/user/user/userVisitStat";

    /**
     * 首页- 技能头部
     */
    public static final String V3_TECHNICIAN_CONSUMER_TOP = "/technician/user/consumerTop";
    /**
     * 首页- 陪玩视角
     */
    public static final String V3_TECHNICIAN_USER_USER = "/technician/user/users";
    /**
     * 陪玩打招呼
     */
    public static final String V3_TECHNICIAN_SAY_HI = "/technician/user/sayHi";
    /**
     * 打招呼配置列表
     */
    public static final String V3_TECHNICIAN_SAY_HI_LIST = "/technician/user/sayHiList";
    /**
     * 打招呼 新增、删除
     */
    public static final String V3_TECHNICIAN_SAY_HI_OPERATE = "/technician/user/sayHiOperate";
    /**
     * 超管取消推荐动态
     */
    public static final String V3_COMMUNITY_CANCEL_RECOMMEND = "/user/shortposts/cancelRecommend";
    /**
     * 陪玩收益榜单
     */
    public static final String V3_TECHNICIAN_USER_DOT_RANKING = "/technician/user/technicianDotRanking";
    /**
     * 变更首页显示类型
     */
    public static final String V3_TECHNICIAN_USER_CHANGEHOMEPAGESHOW = "/technician/user/changeHomePageShow";

    /**
     * 获取技能陪伴方式配置
     */
    public static final String V3_TECHNICIAN_TYPE_CONFIG = "/technician/user/getAccompanyTypeConfig";
    /**
     * 变更技能陪伴方式
     */
    public static final String V3_TECHNICIAN_TYPE_CONFIG_CHANGE = "/technician/user/changeAccompanyType";

    /**
     * 直播房收益统计
     */
    public static final String LIVE_ROOM_INCOME = "/room/live/roomStat";

    //*********************************** 粉丝团 ****************************
    /**
     * 用户加入的粉丝团
     */
    public static final String FANS_GROUP_USER_JOIN = "/user/fansgroup/index";
    /**
     * 粉丝团信息
     */
    public static final String FANS_GROUP_INFO = "/user/fansgroup/info";
    /**
     * 设置粉丝团名称
     */
    public static final String FANS_GROUP_SET_NAME = "/user/fansgroup/setName";
    /**
     * 设置粉丝团隐身
     */
    public static final String FANS_GROUP_SET_HIDE = "/user/fansgroup/setFansGroupHide";
    /**
     * 加入粉丝团
     */
    public static final String FANS_GROUP_JOIN = "/user/fansgroup/join";
    /**
     * 粉丝亲密度排行榜
     */
    public static final String FANS_GROUP_RANK = "/user/fansgroup/rank";
    /**
     * 粉丝团签到
     */
    public static final String FANS_GROUP_SIGN = "/user/fansgroup/addSignIn";
    /**
     * 房间内聊天记录
     */
    public static final String ROOM_CHAT_RECORD = "/live/room/getRoomChat";
    /**
     * 主播榜单
     */
    public static final String LIVE_ROOM_ANCHOR_RANK = "/room/live/anchorRanking";
    /**
     * 直播房热度榜
     */
    public static final String LIVE_ROOM_HOT_RANK = "/room/live/liveRoomHotRanking";
    /**
     * 获取玩柚推荐房间
     */
    public static final String ROOM_PARTY_RECOMMEND = "/live/room/getPartyRecommendRoom";
    /**
     * 发送挂播提醒
     */
    public static final String ROOM_SEND_SUSPEND_NOTIFY = "/room/live/sendHangUpNotify";
    /**
     * 发送挂播提醒
     */
    public static final String ROOM_PARTY_CATEGORY_LIST = "/live/room/partyCategoryList";


    /**
     * 设置密码/修改密码/重置密码
     */
    public static final String ACCOUNT_SETTING_PASSWORD = "/user/profile/settingPassword";
    /**
     * 发送设置密码手机验证码
     */
    public static final String ACCOUNT_SEND_VERIFY_PASSWORD = "/account/verifycode/settingPassword";
    /**
     * 账号密码登录
     */
    public static final String ACCOUNT_LOGIN = "/account/Login/accountLogin";
    /**
     * 修改密码并登录，不存在则自动注册
     */
    public static final String LOGIN_RESET_PWD = "/account/login/phoneCodePwd";

    /**
     * 手机号密码登录，不存在则自动注册
     */
    public static final String ACCOUNT_LOGIN_NEW = "/account/login/phonePwd";

    //******************************* 派单 *******************************
    /**
     * 准备派单
     */
    public static final String SKILL_READY_RELEASE_ORDER = "/technician/order/readyReleaseOrder";
    /**
     * 获取下单价格
     */
    public static final String SKILL_GET_ORDER_PRICE = "/technician/order/getOrderPrice";
    /**
     * 支付派单
     */
    public static final String SKILL_PAY_RELEASE_ORDER = "/technician/order/payReleaseOrder";
    /**
     * 接受派单-抢单
     */
    public static final String SKILL_ACCEPT_RELEASE_ORDER = "/technician/order/acceptReleaseOrder";
    /**
     * 取消派单
     */
    public static final String SKILL_CANCEL_RELEASE_ORDER = "/technician/order/cancelReleaseOrder";
    /**
     * 确认选择接单的陪玩
     */
    public static final String SKILL_CONFIRM_ACCEPT_ORDER_USER = "/technician/order/confirmAcceptOrderUser";

    /**
     * 派单中心
     */
    public static final String SKILL_RELEASE_ORDER_CENTER = "/technician/order/releaseOrderCenter";
//全服关播
    /**
     * 获取全服广播配置
     */
    public static final String BroadCast_CONFIG = "/live/publicchat/getAllPlatformBroadcastConfig";
    /**
     * 发送全服广播
     */
    public static final String BROADCAST_SEND = "/live/publicchat/sendAllPlatformBroadcast";
    /**
     * 全服广播列表
     */
    public static final String BROADCAST_LIST = "/live/publicchat/allPlatformBroadcastList";
    /**
     * 获取当前展示的广播
     */
    public static final String BROADCAST_CURRENT = "/live/publicchat/getCurrentShowBroadcast";

    /**
     * 疼讯云实名核身鉴权
     */
    public static final String REAL_NAME_TENCENT_INFO = "/user/profile/txUserCertification";
    /**
     * 疼讯云实名核身结果信息
     */
    public static final String REAL_NAME_TENCENT_INFO_RESULT = "/user/profile/txUserCertificationResult";
    /**
     * 上传日志
     */
    public static final String APP_BASIC_JOURNALREPORT = "/app/basic/uploadUserLog";

    // ************************************ 炼金实验室 ************************************
    /**
     * 获取炼金合成或升级礼物列表
     */
    public static final String ROOM_GAME_ALCHEMICAL_LIST = "/live/alchemy/getAlchemy";
    /**
     * 升级礼物
     */
    public static final String ROOM_GAME_ALCHEMICAL_UPGRADE = "/live/alchemy/alchemyUpgradeGift";
    /**
     * 获取炼金记录
     */
    public static final String ROOM_GAME_ALCHEMICAL_RECORD = "/live/alchemy/getAlchemyRecord";
    /**
     * 获取炼金记录
     */
    public static final String ROOM_GAME_ALCHEMICAL_COMPOSE = "/live/alchemy/alchemySynthesisGift";

    /**
     * 碎片集换批量合成
     */
    public static final String FRAGMENT_COLLECT_EXCHANGE = "/games/fragmentcollect/exchange";

    // ************************************ 迷金之旅 ************************************
    /**
     * 矿池基本信息
     */
    public static final String ROOM_GAME_NUGGET_INFO = "/live/mining/info";
    /**
     * 幸运挖矿
     */
    public static final String ROOM_GAME_NUGGET_TOOL_LUCKY = "/live/mining/miningLucky";
    /**
     * 梦幻挖矿
     */
    public static final String ROOM_GAME_NUGGET_TOOL_DREAM = "/live/mining/miningDream";
    /**
     * 购买铲子
     */
    public static final String ROOM_GAME_NUGGET_TOOL_BUY = "/live/mining/buyShovel";
    /**
     * 更新矿池通知设置
     */
    public static final String ROOM_GAME_NUGGET_SETTING = "/live/mining/updateSetting";
    /**
     * 平台中奖记录
     */
    public static final String ROOM_GAME_NUGGET_REWARD_LOG = "/live/mining/rewardLog";
    /**
     * 矿池规则配置
     */
    public static final String ROOM_GAME_NUGGET_RULE_CONFIG = "/live/mining/ruleConfig";
    /**
     * 我的中奖信息
     */
    public static final String ROOM_GAME_NUGGET_My_HISTORY = "/live/mining/myHistory";

    /**
     * 礼物墙
     */
    public static final String USER_HOME_GIFT_WALL = "/user/user/userGetGiftLog";

    /**
     * 查询转盘地址
     */
    public static final String ACTIVITY_TURNTABLE_URL = "/user/activity/turntable";

    // ************************************ 幸运大转盘 ************************************
    /**
     * 转盘信息
     */
    public static final String TURNTABLE_INFO = "/live/turntable/index";
    /**
     * 购买转盘券
     */
    public static final String TURNTABLE_BUY = "/live/turntable/buyCoupon";
    /**
     * 开启转盘
     */
    public static final String TURNTABLE_START = "/live/turntable/start";
    /**
     * 活力值介绍
     */
    public static final String TURNTABLE_ENERGY_INTRO = "/live/turntable/ajaxShowGlobalReward";
    /**
     * 兑换商店
     */
    public static final String TURNTABLE_EXCHANGE_LIST = "/live/turntable/exchangeList";

    /**
     * 兑换礼物
     */
    public static final String TURNTABLE_EXCHANGE_GIFT = "/user/exchange/giftPatch";
    /**
     * 兑换装饰
     */
    public static final String TURNTABLE_EXCHANGE_ORNAMENT = "/user/exchange/ornamentPatch";
    /**
     * 获奖记录轮播
     */
    public static final String TURNTABLE_REWARD_DETAIL = "/live/turntable/rewardDetail";
    /**
     * 我的获奖记录
     */
    public static final String TURNTABLE_REWARD_RECORD = "/live/turntable/ajaxRewardList";
    /**
     * 设置转盘通知状态
     */
    public static final String TURNTABLE_SETTING = "/live/turntable/settingNotify";


    /**
     * 我的老板榜单
     */
    public static final String SKILL_ORDER_MY_BOSS_LIST = "/technician/user/myBossRanking";

    /**
     * 获取用户粉丝团等级
     */
    public static final String FANSGROUP_USER_LEVEL = "/user/fansgroup/getUserFansGroupLevel";

    //********************************* 亲密关系 *********************************
    /**
     * 获取用户亲密关系类型列表
     */
    public static final String RELATION_SHIP_TYPE = "/user/user/intimacyCategoryList";
    /**
     * 申请建立亲密关系
     */
    public static final String RELATION_SHIP_APPLY_BUILD = "/user/user/applyForBuildRelation";
    /**
     * 获取用户亲密关系列表
     */
    public static final String RELATION_SHIP_LIST = "/user/user/userIntimacyList";
    /**
     * 解散亲密关系
     */
    public static final String RELATION_SHIP_SPLIT = "/user/user/splitRelation";
    /**
     * 接受建立亲密关系
     */
    public static final String RELATION_SHIP_ACCEPT = "/user/user/acceptBuildRelation";
    /**
     * 拒绝建立亲密关系
     */
    public static final String RELATION_SHIP_REFUSE = "/user/user/refuseBuildRelation";
    /**
     * 更新关系排序
     */
    public static final String RELATION_SHIP_SORT = "/user/user/updateRelationSort";
    /**
     * 更新关系宣言
     */
    public static final String RELATION_SHIP_UPDATE_TEXT = "/user/user/updateRelationDeclaration";
    /**
     * 随机推荐玩柚房间
     */
    public static final String ROOM_PARTY_RANDOM_ROOM = "/live/room/getRandomPartyRoom";
    /**
     * 获取活动弹窗
     */
    public static final String ACTIVITY_ROOM = "/app/basic/activityPopup";
    /**
     * 新版首页
     */
    public static final String HOME_SKILL_NEW = "/technician/skill/homeV2";
    /**
     * 新版首页
     */
    public static final String USER_MESSAGE_LIST_STRANGER = "/user/message/strangerList";

    /**
     * 清除全部陌生人消息未读数
     */
    public static final String USER_MESSAGE_ONE_KEY_READ_STRANGER = "/user/message/clearAllUnreadStranger";

    /**
     * 获取websocket 地址
     */
    public static final String USER_PROFILE_WEBSOCKETURL = "/user/profile/getWebSocketConnection";

    /**
     * 玩柚牌照列表
     */
    public static final String MALL_PARTY_LICENSE = "/ornament/specialnumber/partyLicenseList";
    /**
     * 购买玩柚牌照
     */
    public static final String MALL_PARTY_LICENSE_BUY = "/ornament/specialnumber/buyPartyLicense";

    /**
     * 搜素房间
     */
    public static final String SEARCH_RESULT_ROOM = "/live/room/searchRoom";
    /**
     * 搜素用户
     */
    public static final String SEARCH_RESULT_USER = "/user/user/searchUser";

    /**
     * 用户留声机
     */
    public static final String USER_PHONOGRAPH = "/user/user/userPhonograph";
    /**
     * 更新留声机
     */
    public static final String UPDATE_PHONOGRAPH = "/user/user/updatePhonograph";
    /**
     * 删除留声机
     */
    public static final String DELETE_PHONOGRAPH = "/user/user/delPhonograph";

    /**
     * 获取留声机数据
     */
    public static final String GET_PHONOGRAPH_DATA = "/user/user/phonograph";

    /**
     * 检测歌曲文件MD5值
     */
    public static final String MUSIC_MD5_CHECK = "/user/music/checkMusicFileMD5";
    /**
     * 上传歌曲
     */
    public static final String MUSIC_SAVE_INFO = "/user/music/uploadMusic";

    /**
     * 用户歌单
     */
    public static final String MUSIC_LIST_USER = "/user/music/userMusicList";
    /**
     * 一起听
     */
    public static final String MUSIC_LIST_COMMON = "/user/music/musicList";

    //音乐相关
    public static final String MUSIC_ADD_OR_DELETE = "/user/music/addOrDelMusic";
    public static final String MUSIC_REPORT = "/user/music/reportMusic";

    //清除未读数
    public static final String CLEAR_STRANGER_UNREAD_NUM = "/user/message/cleanUnreadNum";
    public static final String CLEAR_STRANGER_UNREAD_NUM_ALL = "/user/message/cleanAllUnreadNum";

    //实名认证
    public static final String ALI_CERTIFYCATION_INIT = "/user/profile/aliCloudUserCertificationInit";
    public static final String ALI_CERTIFYCATION_RESULT = "/user/profile/aliCloudUserCertificationResult";

    //删除用户的语音签名
    public static final String DELETE_USER_VOICE_SIGN = "/user/profile/rmVoiceIntro";
    //未登录的客服地址
    public static final String SERVICE_URL_WITHOUT_LOGIN = "/app/basic/customerService";
    //实名认证
    public static final String REAL_NAME_DIRECT_INIT = "/user/profile/financialRiskCertificationInit";
    public static final String REAL_NAME_DIRECT_RESULT = "/user/profile/financialRiskCertificationResult";
    //萌新集市
    public static final String NEW_MARKET_INFO = "/technician/user/newMarketInfo";
    public static final String NEW_MARKET_INFO_UPDATE = "/technician/user/updateNewMarketInfo";
    public static final String NEW_MARKET_USER_LIST = "/technician/user/newMarketUserList";

    //超豪榜单
    public static final String SUPER_RICH_RANK_LIST = "/user/user/superUserRanking";

    //房间在线用户
    public static final String ROOM_ONLINE_USER_NORMAL = "/live/room/roomUserList";
    public static final String ROOM_ONLINE_USER_VIP = "/live/room/roomVipUserList";

    //超豪配置
    public static final String SUPER_RICH_CONFIG = "/app/basic/monthSuperUserConfig";


    public static final String RELATION_SPLIT_AGREE = "/user/user/agreeSplitRelation";
    public static final String RELATION_SPLIT_REFRUSE = "/user/user/disagreeSplitRelation";

    /**
     * 公会
     */
    public static final String GUILD_DETAIL = "/user/organization/organizationDetail";
    public static final String GUILD_APPLY_JOIN = "/user/organization/applyForJoinOrganization";
    public static final String GUILD_LOG_JOIN = "/user/organization/applyForJoinLog";
    public static final String GUILD_LOG_EXIT = "/user/organization/exitOrganizationLog";
    public static final String GUILD_AGREE = "/user/organization/agreeJoinOrganization";
    public static final String GUILD_REFRUSE = "/user/organization/disagreeJoinOrganization";
    public static final String GUILD_EXIT = "/user/organization/exitOrganization";
    public static final String GUILD_REMOVE = "/user/organization/removeOrganizationUser";
    public static final String GUILD_ADMIN_SET = "/user/organization/organizationRole";
    public static final String GUILD_UPDATE = "/user/organization/updateOrganization";
    public static final String GUILD_REWARD = "/user/organization/organizationRoomStatInfo";
    public static final String GUILD_RANK = "/user/organization/OrganizationRanking";
    public static final String GUILD_RIGHTS = "/user/organization/organizationLevelConfig";

    public static final String HOME_LIVE = "/live/room/homePageLiveRoom";
    public static final String HOME_PARTY = "/live/room/homePagePartyRoom";
    public static final String SKILL_HOME_V3 = "/technician/skill/homeV3";
    public static final String SKILL_HOME_PAGE = "/technician/user/homePageTechnician";

    // ************************************ 心动的信号 ************************************
    /**
     * 心动信号卡片
     */
    public static final String HEARTBEAT_CARD = "/user/heartbeatorder/heartbeatCard";
    /**
     * 心动信号配置
     */
    public static final String HEARTBEAT_CONFIG = "/user/heartbeatorder/config";
    /**
     * 支付并匹配达人
     */
    public static final String HEARTBEAT_MATCH_TECHNICIAN = "/user/heartbeatorder/matchTechnician";

    /**
     * 取消订单
     */
    public static final String HEARTBEAT_CANCEL_ORDER = "/user/heartbeatorder/cancelOrder";
    /**
     * 继续匹配
     */
    public static final String HEARTBEAT_CONTINUE_MATCH = "/user/heartbeatorder/continueMatch";
    /**
     * 挂断通话
     */
    public static final String HEARTBEAT_HANGEUP = "/user/heartbeatorder/hangUp";
    /**
     * 接受订单
     */
    public static final String HEARTBEAT_ACCEPT_ORDER = "/user/heartbeatorder/acceptOrder";
    /**
     * 换一位达人
     */
    public static final String HEARTBEAT_CHANGE_TECHNICIAN = "/user/heartbeatorder/changeTechnician";
    /**
     * 续费订单时长
     */
    public static final String HEARTBEAT_RENEWAL_VOICE_CALL = "/user/heartbeatorder/renewalVoiceCall";
    /**
     * 再来一单
     */
    public static final String HEARTBEAT_AGAIN_ORDER = "/user/heartbeatorder/againOrder";
    /**
     * 心跳
     */
    public static final String HEARTBEAT_VOICE_CALL_HEARTBEAT = "/user/heartbeatorder/voiceCallHeartbeat";


    // ************************************ 丛林之心 ************************************
    /**
     * 开启福袋
     */
    public static final String OPEN_LUCKY_BAG = "/room/live/openLuckyBag";
    /**
     * 福袋记录
     */
    public static final String OPEN_LUCKY_BAG_LOG = "/room/live/openLuckyBagLog";
    /**
     * 福袋配置
     */
    public static final String OPEN_LUCKY_BAG_CONFIG = "/room/live/luckyBagConfig";

    // ************************************ 个人信息收集清单 ************************************
    /**
     * 收集信息类目
     */
    public static final String COLLECT_INFO_CATEGORY = "/app/basic/collectInfoCategory";
    /**
     * 个人信息收集清单
     */
    public static final String COLLECT_INFO_LISTING = "/app/basic/collectInfoListing";
    /**
     * 大R召回奖励接口（新增的）：
     */
    public static final String RECALL_REWARD = "/index/recallReward";
    /**
     * 运营警告通知
     */
    public static final String LIVE_ROOM_WARNINFORM = "/live/room/warnInform";
    /**
     * 开启玩柚，进入心动表白
     */
    public static final String LIVE_PATTED_START = "/live/patted_room/enterEachOtherExpress";
    /**
     * 开启玩柚，进入心动表白
     */
    public static final String LIVE_PATTED_ADD_TIME = "/live/patted_room/addExpressCountDown";
    /**
     * 获取胜出用户信息及绑定亲密关系可用列表
     */
    public static final String LIVE_PATTED_GET_GX_INFO = "/live/patted_room/getRoomIntimateRelationships";
    /**
     * 关系绑定
     */
    public static final String LIVE_PATTED_SET_GX = "/live/patted_room/relationshipBinding";
    /**
     * 倒计时结束
     */
    public static final String LIVE_PATTED_SET_FINISH_TIME = "/live/patted_room/pattedExpressToFinish";

    /**
     * 红包配送列表
     */
    public static final String LIVE_RED_ENVELOPE_DELIVERY = "/live/redenvelopet/redEnvelopeDelivery";

    /**
     * 未领取红包总数量
     */
    public static final String LIVE_RED_ENVELOPE_NUM = "/live/redenvelopet/redEnvelopeNum";

    /**
     * 设置发红包的权限
     */
    public static final String SET_RED_ENVELOPE = "/user/organization/redEnvelope";


    //房间游戏详情
    public static final String ROOM_GAMES_DETAIL = "/games/common/getGameInfo";

}
