package com.tt.pushlibrary;

import com.hn.library.config.NetConstant;

public class PushConstants {
    public static final long PUSH_BUZID_HW = NetConstant.SERVER_IS_TEST?10521:10506;
    public static final long PUSH_BUZID_OPPO =NetConstant.SERVER_IS_TEST?10520:10510;
    public static final long PUSH_BUZID_VIVO =NetConstant.SERVER_IS_TEST?10519:10509;
    public static final long PUSH_BUZID_XIAOMI =NetConstant.SERVER_IS_TEST?10516:10507;
    public static final long PUSH_BUZID_MEIZU =NetConstant.SERVER_IS_TEST?10518:10508;

    public static final String PUSH_ALIAS = "push_alias";//当前设置的推送别名
    public static final String PUSH_REGISTID_OR_TOKEN = "push_registid_or_token";//推送的registId或者token
    public static final String PUSH_PLATFORM = "push_platform ";//设置

    //小米
    public static final String XIAOMI_APP_ID = "2882303761518102836";
    public static final String XIAOMI_APP_KEY = "5931810298836";
    //此TAG在adb logcat中检索自己所需要的信息， 只需在命令行终端输入 adb logcat | grep
    public static final String XIAOMI_TAG = BuildConfig.APPLICATION_ID;

    //oppp
    public static final String OPPO_APP_ID = "30163019";
    public static final String OPPO_APP_KEY = "0f59653e34234616ac254bc711dd67f0";
    public static final String OPPO_APP_SECRET = "6ebada09db7146e0ad1447b0b20722bd";

    //meizu
    public static final String MEIZU_APP_ID = "124676";
    public static final String MEIZU_APP_KEY = "bc79e30e56b14890afbce4fb9303183a";

    public static final String HUAWEI_APP_ID = "";

    public static class PushPlatform {
        public static final String PLATFORM_XIAOMI = "xiaomi";
        public static final String PLATFORM_HUAWEI = "huawei";
        public static final String PLATFORM_VIVO = "vivo";
        public static final String PLATFORM_OPPO = "oppo";
        public static final String PLATFORM_FLYME = "meizu";
        public static final String PLATFORM_JPSUH = "jpush";
    }

    public static class HandlerWhat {
        public static final int WHAT_THROUGH_MESSAGE = 0x010;
        public static final int WHAT_NOTIFI_MESSAGE_CLICK = 0x011;
        public static final int WHAT_NOTIFI_MESSAGE_ARRIVE = 0x012;
        public static final int WHAT_PUSH_REGISTER = 0x013;
        public static final int WHAT_PUSH_UNALIAS = 0x014;
        public static final int WHAT_PUSH_ALIAS = 0x015;
        public static final int WHAT_PUSH_UNTOPIC = 0x016;
        public static final int WHAT_PUSH_TOPIC = 0x017;
        public static final int WHAT_PUSH_UNACCOUNT = 0x018;
        public static final int WHAT_PUSH_ACCOUNT = 0x019;
        public static final int WHAT_PUSH_ACCEPT_TIME = 0x020;
        public static final int WHAT_PUSH_OTHER = 0x021;

    }
}
