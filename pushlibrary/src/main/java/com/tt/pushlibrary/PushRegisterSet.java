package com.tt.pushlibrary;

import android.app.Application;
import android.content.Context;
import android.text.TextUtils;

import com.coorchice.library.utils.LogUtils;
import com.heytap.msp.push.HeytapPushManager;
import com.hn.library.config.NetConstant;
import com.hn.library.utils.HnLogUtils;
import com.hn.library.utils.HnPrefUtils;
import com.hn.library.utils.HnUiUtils;
import com.huawei.hms.aaid.HmsInstanceId;
import com.huawei.hms.push.HmsMessaging;
import com.meizu.cloud.pushsdk.PushManager;
import com.meizu.cloud.pushsdk.util.MzSystemUtils;
import com.tt.pushlibrary.huawei.HuaweiPushRegister;
import com.tt.pushlibrary.oppo.OppoPushCallback;
import com.tt.pushlibrary.util.PhoneUtils;
import com.tt.pushlibrary.util.RomUtil;
import com.tt.pushlibrary.vivo.VivoPushOperation;
import com.vivo.push.IPushActionListener;
import com.vivo.push.PushClient;
import com.vivo.push.util.NotifyAdapterUtil;
import com.vivo.push.util.VivoPushException;
import com.xiaomi.channel.commonutils.logger.LoggerInterface;
import com.xiaomi.mipush.sdk.Logger;
import com.xiaomi.mipush.sdk.MiPushClient;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

//import cn.jpush.android.api.JPushInterface;

/**
 * 推送相关注册和操作
 * 小米: 所有设置只支持单一设置 不支持一次设置多个
 * 华为: 没有设置功能
 * 魅族:      其他是单一设置 tags 标签名称，多个逗号隔离，每个标签不能超过 20 个字符，限 100 个
 * oppo:  设置都支持多个，但方法都已经标签过时了
 * vivo: 所有设置只支持单一设置 不支持一次设置多个
 */
public class PushRegisterSet {
    private final static String TAG = PushRegisterSet.class.getSimpleName();

    /**
     * oppo 设置操作相关的回调
     */
    private static OppoPushCallback oppoPushCallback;

    private static void initOppoPushCallback(Context context) {
        if (null == oppoPushCallback) {
            oppoPushCallback = new OppoPushCallback(context.getApplicationContext());
        }
    }

    /**
     * application 初始化注册
     *
     * @param application
     */
    public static void applicationInit(Application application) {
        if (!PhoneUtils.isChinaCountry(application)) {
            return;
        }
        HmsMessaging.getInstance(application).setAutoInitEnabled(true);
        HeytapPushManager.init(application, true);
        String platform = getSupportPushPlatform(application);
        switch (platform) {
            case PushConstants.PushPlatform.PLATFORM_HUAWEI:
                huaweiRegisterInit(application);
            case PushConstants.PushPlatform.PLATFORM_XIAOMI:
            case PushConstants.PushPlatform.PLATFORM_OPPO:
                //不需要Application初始化
            case PushConstants.PushPlatform.PLATFORM_VIVO:
                //不需要Application初始化
            case PushConstants.PushPlatform.PLATFORM_FLYME:
                //不需要Application初始化
            case PushConstants.PushPlatform.PLATFORM_JPSUH:
            default:
                //极光 不需要Application初始化

                break;
        }
        registerInitPush(application);
    }

    /**
     * activity初始化注册
     *
     * @param activity
     */
    public static void registerInitPush(Application activity) {
        if (!PhoneUtils.isChinaCountry(activity)) {
            return;
        }
        switch (getSupportPushPlatform(activity)) {
            case PushConstants.PushPlatform.PLATFORM_XIAOMI:
                xiaomiRegisterInit(activity);
                break;
            case PushConstants.PushPlatform.PLATFORM_HUAWEI:
//        HMSAgent.connect(activity, new ConnectHandler() {
//            @Override
//            public void onConnect(int rst) {
//                LogUtils.i(TAG, "HMS connect end:" + rst);
//                getHuaweiPushToken();
//            }
//        });
                HuaweiPushRegister.getHuaweiPushToken(activity);
                break;
            case PushConstants.PushPlatform.PLATFORM_OPPO:
                oppoRegisterInit(activity);
                break;
            case PushConstants.PushPlatform.PLATFORM_VIVO:
                vivoRegisterInit(activity);
                break;
            case PushConstants.PushPlatform.PLATFORM_FLYME:
                meizuRegisterInit(activity);
                break;
            case PushConstants.PushPlatform.PLATFORM_JPSUH:
            default:
                //极光
                jpushRegisterInit(activity);
                break;

        }
    }

    /**
     * 小米注册
     *
     * @param context
     */
    public static void xiaomiRegisterInit(Context context) {
        MiPushClient.registerPush(context, PushConstants.XIAOMI_APP_ID, PushConstants.XIAOMI_APP_KEY);
        LoggerInterface newLogger = new LoggerInterface() {

            @Override
            public void setTag(String tag) {
                // ignore
            }

            @Override
            public void log(String content, Throwable t) {
//                LogUtils.d(TAG, content, t);
            }

            @Override
            public void log(String content) {
            }
        };
        //SDCard/Android/data/app pkgname/files/MiPushLog
        Logger.setLogger(context, newLogger);
        if (!BuildConfig.DEBUG) {
            //关闭日志功能
            Logger.disablePushFileLog(context);
        }
    }

    /**
     * 华为注册
     * SDK连接HMS
     *
     * @param application
     */
    private static void huaweiRegisterInit(Application application) {
        HmsInstanceId inst = HmsInstanceId.getInstance(application);
    }


    /**
     * vivo 注册
     *
     * @param context
     */
    private static void vivoRegisterInit(final Context context) {
        try {
            PushClient.getInstance(context.getApplicationContext()).initialize();
        } catch (VivoPushException e) {
            e.printStackTrace();
        }
        PushClient.getInstance(context.getApplicationContext()).turnOnPush(new IPushActionListener() {
            @Override
            public void onStateChanged(int state) {
                String regId = getRegId(context);
                if (!TextUtils.isEmpty(regId)) {
                    ServiceManager.registSuccessIdOrToken(regId, PushConstants.PushPlatform.PLATFORM_VIVO, true);
                }
            }
        });


    }

    /**
     * oppo 注册
     *
     * @param context
     */
    private static void oppoRegisterInit(Context context) {
        initOppoPushCallback(context);
        try {
            HeytapPushManager.init(context.getApplicationContext(), true);
            HeytapPushManager.register(context.getApplicationContext(), PushConstants.OPPO_APP_KEY, PushConstants.OPPO_APP_SECRET, oppoPushCallback);//setPushCallback接口也可设置callback
            HeytapPushManager.requestNotificationPermission();
        } catch (Exception e) {
            e.printStackTrace();
        }
        getRegId(context);
    }

    /**
     * 魅族注册
     *
     * @param context
     */
    private static void meizuRegisterInit(Context context) {

        PushManager.register(context, PushConstants.MEIZU_APP_ID, PushConstants.MEIZU_APP_KEY);
        getRegId(context);
    }

    /**
     * 极光推送注册
     *
     * @param context
     */
    private static void jpushRegisterInit(Context context) {
//        JPushInterface.setDebugMode(false);
//        JPushInterface.init(context);
    }


    /**
     * 设置别名
     *
     * @param context
     * @param alias
     */
    public static void setAlias(Context context, String alias) {
        if (!PhoneUtils.isChinaCountry(context)) {
            return;
        }

        //极光
        if (NetConstant.SERVER_IS_TEST) {
            alias = "dev" + alias;
        } else {
            alias = "product" + alias;
        }
        HnPrefUtils.setString(PushConstants.PUSH_ALIAS, alias);
        switch (getSupportPushPlatform(context)) {
            case PushConstants.PushPlatform.PLATFORM_XIAOMI:
                MiPushClient.setAlias(context, alias, null);
                break;
            case PushConstants.PushPlatform.PLATFORM_HUAWEI:
                //不支持
                break;
            case PushConstants.PushPlatform.PLATFORM_OPPO:
//                initOppoPushCallback(context);
//                List<String> list = new ArrayList<>();
//                list.add(alias);
//                HeytapPushManager.setAliases(list);
                //不支持
                break;
            case PushConstants.PushPlatform.PLATFORM_VIVO:
                //unBindAlias 一天内最多调用 100 次，两次调用的间隔需大于 2s
                try {
                    new VivoPushOperation().bindAlias(context, alias);
                } catch (Exception e) {

                }
                break;
            case PushConstants.PushPlatform.PLATFORM_FLYME:
                try {
                    PushManager.subScribeAlias(context, PushConstants.MEIZU_APP_ID, PushConstants.MEIZU_APP_KEY, PushManager.getPushId(context), alias);
                } catch (Exception e) {
                    HnLogUtils.e("");
                }
                break;
            case PushConstants.PushPlatform.PLATFORM_JPSUH:
            default:

//                JPushInterface.setAlias(context, (int) System.currentTimeMillis(), alias);
                break;
        }
    }

    /**
     * 撤销别名
     *
     * @param context
     * @param alias
     */
    public static void deleteAlias(Context context, String alias) {
        if (!PhoneUtils.isChinaCountry(context)) {
            return;
        }
        if (TextUtils.isEmpty(alias) || TextUtils.isEmpty(HnPrefUtils.getString(PushConstants.PUSH_ALIAS, ""))) {
            return;
        }
        try {
            switch (getSupportPushPlatform(context)) {
                case PushConstants.PushPlatform.PLATFORM_XIAOMI:
                    MiPushClient.unsetAlias(context, alias, null);
                    break;
                case PushConstants.PushPlatform.PLATFORM_HUAWEI:
                    //不支持
                    break;
                case PushConstants.PushPlatform.PLATFORM_OPPO:
                    //                initOppoPushCallback(context);
//                HeytapPushManager.unsetAlias(alias);
                    //不支持
                    break;
                case PushConstants.PushPlatform.PLATFORM_VIVO:
                    //bindAlias 一天内最多调用 100 次，两次调用的间隔需大于 2s
                    new VivoPushOperation().unBindAlias(context, alias);
                    break;
                case PushConstants.PushPlatform.PLATFORM_FLYME:
                    PushManager.unSubScribeAlias(context, PushConstants.MEIZU_APP_ID, PushConstants.MEIZU_APP_KEY,PushManager.getPushId(context), alias);
                    break;
                case PushConstants.PushPlatform.PLATFORM_JPSUH:
                default:
                    //极光
//                    JPushInterface.deleteAlias(context, (int) System.currentTimeMillis());
                    break;
            }
        } catch (Exception e) {
        } catch (Error e) {
        }
    }


    /**
     * 设置标签
     *
     * @param context topic和topics必有一个为空 优先用topic
     * @return 是否支持设置，true 支持
     */
    public static boolean setTopic(Context context) {
        if (!PhoneUtils.isChinaCountry(context)) {
            return false;
        }
        boolean isSupport = false;
        String topic = NetConstant.SERVER_IS_TEST ? "dev" : "product";
        switch (getSupportPushPlatform(context)) {
            case PushConstants.PushPlatform.PLATFORM_XIAOMI:
                MiPushClient.subscribe(context, topic, null);
                isSupport = true;
                break;
            case PushConstants.PushPlatform.PLATFORM_HUAWEI:
                // 以前支持现在已经作废
//            HMSAgent.Push.setTopic(getTopicMap(topic, topics), new SetTopicHandler() {
//                @Override
//                public void onResult(int rst) {
//                    HnLogUtils.i(TAG, "setTopic: end" + rst);
//                    PushDataBean pushData = new PushDataBean(PushConstants.HandlerWhat.WHAT_PUSH_TOPIC);
//                    pushData.setTopic(topic);
//                    pushData.setResultCode(rst);
//                    ServiceManager.sendPushDataToService(context, pushData, PushConstants.PushPlatform.PLATFORM_HUAWEI);
//                }
//            });
                isSupport = false;
                break;
            case PushConstants.PushPlatform.PLATFORM_OPPO:
                //                initOppoPushCallback(context);
//                HeytapPushManager.setTags(getTopicKeys(topic/*, topics*/));
                isSupport = false;
                break;
            case PushConstants.PushPlatform.PLATFORM_VIVO:
                //delTopic 一天内最多调用 500 次，两次调用的间隔需大于 2s
                new VivoPushOperation().setTopic(context, topic);
                isSupport = true;
                break;
            case PushConstants.PushPlatform.PLATFORM_FLYME:
                PushManager.subScribeTags(context, PushConstants.MEIZU_APP_ID,
                        PushConstants.MEIZU_APP_KEY,PushManager.getPushId(context), topic);
                isSupport = true;
                break;
            case PushConstants.PushPlatform.PLATFORM_JPSUH:
            default:
                //极光
                Set<String> set = new HashSet<>();
                if (NetConstant.SERVER_IS_TEST) {
                    set.add("dev");
                } else {
                    set.add("product");
                }
//                JPushInterface.setTags(context, (int) System.currentTimeMillis(), set);

                isSupport = true;
                break;
        }
        return isSupport;
    }

    /**
     * 撤销标签
     *
     * @param context topic和topics必有一个为空 优先用topic
     * @return true 支持取消设置
     */
    public static boolean deleteTopic(final Context context) {
        if (!PhoneUtils.isChinaCountry(context)) {
            return false;
        }
        try {
            String topic = NetConstant.SERVER_IS_TEST ? "dev" : "product";
            boolean isSupport = false;
            switch (getSupportPushPlatform(context)) {
                case PushConstants.PushPlatform.PLATFORM_XIAOMI:
                    MiPushClient.unsubscribe(context, topic, null);
                    isSupport = true;
                    break;
                case PushConstants.PushPlatform.PLATFORM_HUAWEI:
                    // 以前支持现在已经作废
//            HMSAgent.Push.deleteTopic(getTopicKeys(topic, topics), new DeleteTopicHandler() {
//                @Override
//                public void onResult(int rst) {
//                    HnLogUtils.i(TAG, "deleteToken: end" + rst);
//                    PushDataBean pushData = new PushDataBean(PushConstants.HandlerWhat.WHAT_PUSH_UNTOPIC);
//                    pushData.setTopic(topic);
//                    pushData.setResultCode(rst);
//                    ServiceManager.sendPushDataToService(context, pushData, PushConstants.PushPlatform.PLATFORM_HUAWEI);
//                }
//            });
                    isSupport = false;
                    break;
                case PushConstants.PushPlatform.PLATFORM_OPPO:
                    //                initOppoPushCallback(context);
//                HeytapPushManager.unsetTags(getTopicKeys(topic/*, topics*/));
                    isSupport = false;
                    break;
                case PushConstants.PushPlatform.PLATFORM_VIVO:
                    //与setTopic 一天内最多调用 500 次，两次调用的间隔需大于 2s
                    new VivoPushOperation().delTopic(context, topic);
                    isSupport = true;
                    break;
                case PushConstants.PushPlatform.PLATFORM_FLYME:
                    PushManager.unSubScribeTags(context, PushConstants.MEIZU_APP_ID,
                            PushConstants.MEIZU_APP_KEY, PushManager.getPushId(context), topic);
                    isSupport = true;
                    break;
                case PushConstants.PushPlatform.PLATFORM_JPSUH:
                default:
//                    JPushInterface.cleanTags(context, (int) System.currentTimeMillis());
                    isSupport = true;
                    break;
            }
            return isSupport;
        } catch (Exception e) {
            return false;
        } catch (Error e) {
            return false;
        }
    }

    /**
     * 获取删除的topic key集合
     *
     * @param topic topic和topics必有一个为空 优先用topic
     * @return
     */
    private static List<String> getTopicKeys(String topic) {
        List<String> keys = new ArrayList<>();
        if (!TextUtils.isEmpty(topic)) {
            keys.add(topic);
        }
        return keys;
    }

    /**
     * 设置账号
     *
     * @param context
     * @param account
     */
    public static void setUserAccount(Context context, String account) {
        if (!PhoneUtils.isChinaCountry(context)) {
            return;
        }
        switch (getSupportPushPlatform(context)) {
            case PushConstants.PushPlatform.PLATFORM_XIAOMI:
                MiPushClient.setUserAccount(context, account, null);
                break;
            case PushConstants.PushPlatform.PLATFORM_HUAWEI:
                //不支持
                break;
            case PushConstants.PushPlatform.PLATFORM_OPPO:
                //                initOppoPushCallback(context);
//                HeytapPushManager.setUserAccount(account);
                //不支持
                break;
            case PushConstants.PushPlatform.PLATFORM_VIVO:
                //不支持
                break;
            case PushConstants.PushPlatform.PLATFORM_FLYME:
                //不支持
                break;
            case PushConstants.PushPlatform.PLATFORM_JPSUH:
            default:
                //极光 不支持
                break;
        }
    }

    /**
     * 设置接收时间
     *
     * @param context
     * @param startHour
     * @param startMin
     * @param endHour
     * @param endMin
     */
    public static void setAcceptTime(Context context, int startHour, int startMin, int endHour, int endMin) {
        if (!PhoneUtils.isChinaCountry(context)) {
            return;
        }
        switch (getSupportPushPlatform(context)) {
            case PushConstants.PushPlatform.PLATFORM_XIAOMI:
                MiPushClient.setAcceptTime(context, startHour, startMin, endHour, endMin, null);
                break;
            case PushConstants.PushPlatform.PLATFORM_HUAWEI:
                //不支持
                break;
            case PushConstants.PushPlatform.PLATFORM_OPPO:
                initOppoPushCallback(context);
                List<Integer> weekDays = new ArrayList<>();
                weekDays.add(0);//周日为0,周一为1,以此类推
                weekDays.add(1);
                weekDays.add(2);
                weekDays.add(3);
                weekDays.add(4);
                weekDays.add(5);
                weekDays.add(6);
                HeytapPushManager.setPushTime(weekDays, startHour, startMin, endHour, endMin);
                break;
            case PushConstants.PushPlatform.PLATFORM_VIVO:
                //不支持
                break;
            case PushConstants.PushPlatform.PLATFORM_FLYME:
                //不支持
                break;
            case PushConstants.PushPlatform.PLATFORM_JPSUH:
                //极光
                Set<Integer> days = new HashSet<Integer>();
                days.add(1);//周日为0,周一为1,以此类推
                days.add(2);
                days.add(3);
                days.add(4);
                days.add(5);
//                JPushInterface.setPushTime(context, days, startHour, endHour);
                break;
            default:
                break;
        }
    }

    /**
     * 清空推送通知根据id
     *
     * @param context
     * @param platform
     * @param notifyId
     */
    public static void clearPushNotification(Context context, String platform, int notifyId) {
        switch (platform) {
            case PushConstants.PushPlatform.PLATFORM_XIAOMI:
                MiPushClient.clearNotification(context, notifyId);
                break;
            case PushConstants.PushPlatform.PLATFORM_HUAWEI:
                //不支持
                break;
            case PushConstants.PushPlatform.PLATFORM_OPPO:
                //不支持
                break;
            case PushConstants.PushPlatform.PLATFORM_VIVO:
                NotifyAdapterUtil.setNotifyId(notifyId);
                NotifyAdapterUtil.cancelNotify(context);
                break;
            case PushConstants.PushPlatform.PLATFORM_FLYME:
               PushManager.clearNotification(context, notifyId);
                break;
            case PushConstants.PushPlatform.PLATFORM_JPSUH:
//                JPushInterface.clearNotificationById(context, notifyId);
                break;
            default:
                break;
        }
    }

    /**
     * 清空所有推送通知
     *
     * @param context
     * @param platform
     */
    public static void clearAllPushNotification(Context context, String platform) {
        switch (platform) {
            case PushConstants.PushPlatform.PLATFORM_XIAOMI:
                MiPushClient.clearNotification(context);
                break;
            case PushConstants.PushPlatform.PLATFORM_HUAWEI:
                //不支持
                break;
            case PushConstants.PushPlatform.PLATFORM_OPPO:
                //不支持
                break;
            case PushConstants.PushPlatform.PLATFORM_VIVO:
                NotifyAdapterUtil.cancelNotify(context);
                break;
            case PushConstants.PushPlatform.PLATFORM_FLYME:
               PushManager.clearNotification(context);
                break;
            case PushConstants.PushPlatform.PLATFORM_JPSUH:
//                JPushInterface.clearAllNotifications(context);
                break;
            default:
                break;
        }
    }

    /**
     * 撤销账号
     *
     * @param context
     * @param account
     */
    public static void unsetUserAccount(Context context, String account) {
        if (!PhoneUtils.isChinaCountry(context)) {
            return;
        }
        switch (getSupportPushPlatform(context)) {
            case PushConstants.PushPlatform.PLATFORM_XIAOMI:
                MiPushClient.unsetUserAccount(context, account, null);
                break;
            case PushConstants.PushPlatform.PLATFORM_HUAWEI:
                //不支持
                break;
            case PushConstants.PushPlatform.PLATFORM_OPPO:
                //                initOppoPushCallback(context);
//                List<String> list = new ArrayList<>();
//                list.add(account);
//                HeytapPushManager.unsetUserAccounts(list);
                //不支持
                break;
            case PushConstants.PushPlatform.PLATFORM_VIVO:
                //不支持
                break;
            case PushConstants.PushPlatform.PLATFORM_FLYME:
                //不支持
                break;
            case PushConstants.PushPlatform.PLATFORM_JPSUH:
                //极光 不支持
                break;
            default:
                break;
        }
    }

    /**
     * 获取 regId
     *
     * @return
     */
    public static String getRegId(Context context) {
        if (!PhoneUtils.isChinaCountry(context)) {
            return "";
        }
        String regId = "";
        switch (getSupportPushPlatform(context)) {
            case PushConstants.PushPlatform.PLATFORM_XIAOMI:
                regId = MiPushClient.getRegId(context);
                break;
            case PushConstants.PushPlatform.PLATFORM_HUAWEI:

                break;
            case PushConstants.PushPlatform.PLATFORM_OPPO:
                regId = HeytapPushManager.getRegisterID();
                break;
            case PushConstants.PushPlatform.PLATFORM_VIVO:
                regId = PushClient.getInstance(context.getApplicationContext()).getRegId();
                break;
            case PushConstants.PushPlatform.PLATFORM_FLYME:
                regId = PushManager.getPushId(context);
                break;
            case PushConstants.PushPlatform.PLATFORM_JPSUH:
                //极光
//                regId = JPushInterface.getRegistrationID(context.getApplicationContext());
                break;
            default:
                break;
        }
        return regId;
    }


    /**
     * 获取当前设备支持的推送类型
     *
     * @param context
     * @return push platform
     */
    public static String getSupportPushPlatform(Context context) {
        if (RomUtil.isMiui() && MiPushClient.shouldUseMIUIPush(context)) {
            return PushConstants.PushPlatform.PLATFORM_XIAOMI;
        } else if (RomUtil.isEmui()) {
            return PushConstants.PushPlatform.PLATFORM_HUAWEI;
        } else if (PushClient.getInstance(HnUiUtils.getContext()).isSupport()) {
            return PushConstants.PushPlatform.PLATFORM_VIVO;
        } else if (RomUtil.isOppo() && HeytapPushManager.isSupportPush(HnUiUtils.getContext())) {
            return PushConstants.PushPlatform.PLATFORM_OPPO;
        } else if (MzSystemUtils.isMeizu(HnUiUtils.getContext())) {
            return PushConstants.PushPlatform.PLATFORM_FLYME;
        } else {
            return PushConstants.PushPlatform.PLATFORM_JPSUH;
        }
    }
}
