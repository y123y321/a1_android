package com.hn.library.config;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;

import com.hn.library.HnBaseApplication;
import com.hn.library.control.HnAppConfigUtil;
import com.hn.library.utils.EncryptUtils;
import com.hn.library.utils.HnPrefUtils;
import com.hn.library.utils.HnUiUtils;
import com.kiwi.sdk.Kiwi;
//import com.kiwi.sdk.Kiwi;

/**
 * Copyright (C) 2016,  All rights reserved.
 * 项目名称：
 * 类描述：网络请求常量
 * 创建人：Kevin
 * 创建时间：2016/4/26 10:53
 * 修改人：Kevin
 * 修改时间：2016/4/26 10:53
 * 修改备注：
 * Version: 1.0.0
 */
public class NetConstant {


    public static Uri setImageUriMid(String url) {
//        if (TextUtils.isEmpty(url)) return Uri.parse("111111");//为null时防止返回null
//
//        String cdnPath = HnAppConfigUtil.getTencentConfig(IMAGE_CDN_PATH);
//        String kiwiUrl = SERVER_IS_TEST ? cdnPath : kiwiUrl("files", cdnPath);
//
//        if (url.startsWith(cdnPath)) {
//            if (!SERVER_IS_TEST) {
//                url = url.replace(cdnPath, kiwiUrl);
//            }
//            return Uri.parse(url + "?imageMogr2/thumbnail/!60p");
//        } else if (url.startsWith(IMAGE_CDN_COS_PATH)) {
//            url = url.replace(IMAGE_CDN_COS_PATH, kiwiUrl);
//            return Uri.parse(url + "?imageMogr2/thumbnail/!60p");
//        } else {
//            return Uri.parse(url);
//        }
        return Uri.parse(url + "?imageMogr2/thumbnail/!60p");
    }

    public static Uri setImageUriMin(String url) {
//        if (TextUtils.isEmpty(url) || !url.toLowerCase().startsWith("http")) {
//            return Uri.parse("111111");
//        }
//        String cdnPath = HnAppConfigUtil.getTencentConfig(IMAGE_CDN_PATH);
//        String kiwiUrl = SERVER_IS_TEST ? cdnPath : kiwiUrl("files", cdnPath);
//
//        if (url.startsWith(cdnPath)) {
//            if (!SERVER_IS_TEST) {
//                url = url.replace(cdnPath, kiwiUrl);
//            }
//            return Uri.parse(url + "?imageMogr2/thumbnail/!40p");
//        } else if (url.startsWith(IMAGE_CDN_COS_PATH)) {
//            url = url.replace(IMAGE_CDN_COS_PATH, kiwiUrl);
//            return Uri.parse(url + "?imageMogr2/thumbnail/!40p");
//        } else {
//            return Uri.parse(url);
//        }
        return Uri.parse(setImageUrl(url) + "?imageMogr2/thumbnail/!40p");
    }

    public static Uri setImageUriMostMin(String url) {
//        if (TextUtils.isEmpty(url) || !url.toLowerCase().startsWith("http")) {
//            return Uri.parse("111111");
//        }
//        String cdnPath = HnAppConfigUtil.getTencentConfig(IMAGE_CDN_PATH);
//        String kiwiUrl = SERVER_IS_TEST ? cdnPath : kiwiUrl("files", cdnPath);
//
//        if (url.startsWith(cdnPath)) {
//            if (!SERVER_IS_TEST) {
//                url = url.replace(cdnPath, kiwiUrl);
//            }
//            return Uri.parse(url + "?imageMogr2/thumbnail/!20p");
//        } else if (url.startsWith(IMAGE_CDN_COS_PATH)) {
//            url = url.replace(IMAGE_CDN_COS_PATH, kiwiUrl);
//            return Uri.parse(url + "?imageMogr2/thumbnail/!20p");
//        } else {
//            return Uri.parse(url);
//        }
        return Uri.parse(url + "?imageMogr2/thumbnail/!20p");
    }

    public static Uri setImageUriBig(String url) {
//        if (TextUtils.isEmpty(url)) return Uri.parse("111111");//为null时防止返回null
//        String cdnPath = HnAppConfigUtil.getTencentConfig(IMAGE_CDN_PATH);
//        String kiwiUrl = SERVER_IS_TEST ? cdnPath : kiwiUrl("files", cdnPath);
//
//        if (url.startsWith(cdnPath)) {
//            if (!SERVER_IS_TEST) {
//                url = url.replace(cdnPath, kiwiUrl);
//            }
//            return Uri.parse(url + "?imageMogr2/thumbnail/!80p");
//        } else if (url.startsWith(IMAGE_CDN_COS_PATH)) {
//            url = url.replace(IMAGE_CDN_COS_PATH, kiwiUrl);
//            return Uri.parse(url + "?imageMogr2/thumbnail/!80p");
//        } else {
//            return Uri.parse(url);
//        }
        return Uri.parse(url + "?imageMogr2/thumbnail/!80p");
    }

    public static Uri setImageUriMax(String url) {
//        if (TextUtils.isEmpty(url)) return Uri.parse("111111");//为null时防止返回null
//        String cdnPath = HnAppConfigUtil.getTencentConfig(IMAGE_CDN_PATH);
//        String kiwiUrl = SERVER_IS_TEST ? cdnPath : kiwiUrl("files", cdnPath);
//
//        if (url.startsWith(cdnPath)) {
//            if (!SERVER_IS_TEST) {
//                url = url.replace(cdnPath, kiwiUrl);
//            }
//            return Uri.parse(url);
//        } else if (url.startsWith(IMAGE_CDN_COS_PATH)) {
//            url = url.replace(IMAGE_CDN_COS_PATH, kiwiUrl);
//            return Uri.parse(url);
//        }
        return Uri.parse(setImageUrl(url));

    }

    public static String setImageUrl(String url) {
        if (TextUtils.isEmpty(url)) return "http://1111";
        if (!url.startsWith("http")) {
            return "http" + url;
        }
        String cdnPath = HnAppConfigUtil.getTencentConfig(IMAGE_CDN_PATH);
//        String kiwiUrl = SERVER_IS_TEST ? cdnPath : kiwiUrl("files", cdnPath);

        if (url.startsWith(IMAGE_CDN_COS_PATH)) {
            url = url.replace(IMAGE_CDN_COS_PATH, cdnPath);
        }
        return url;
    }

    private static Config config = ConfigProvider.Companion.getConfig();


    public static final String KIWI_APPKEY = config.getKiwiConfig() == null ? "" : config.getKiwiConfig().getAppKey();

    public static boolean isKiwiEnable() {
        return config.getKiwiConfig() != null;
    }

    /**
     * 测试服标识
     */
    public static boolean SERVER_IS_TEST = config.getTest();
    public static String REPORT_URL = config.getShowUrl() + "/#/reportExample";
    public static String FILE_UPLOAD_API_TEN = config.getStaticUrl() + "/qcloud.php?action=createSignature";// 腾讯上传接口签名获取

    public static void setup() {
        KiwiConfig kiwiConfig = config.getKiwiConfig();
        if (kiwiConfig == null) return;
        try {
            String apiUrl = kiwiUrl(kiwiConfig.getApiName(), config.getApiUrl());
            String h5Url = kiwiUrl(kiwiConfig.getH5Name(), config.getH5Url());
            String showUrl = kiwiUrl(kiwiConfig.getShowName(), config.getShowUrl());
            String staticUrl = kiwiUrl(kiwiConfig.getStaticName(), config.getStaticUrl());
            String gameUrl =  kiwiUrl(kiwiConfig.getStaticName(), config.getGameUrl());
            config.setApiUrl(apiUrl);
            config.setH5Url(h5Url);
            config.setShowUrl(showUrl);
            config.setStaticUrl(staticUrl);
            config.setGameUrl(gameUrl);

            REPORT_URL = showUrl + "/#/reportExample";
            FILE_UPLOAD_API_TEN = staticUrl + "/qcloud.php?action=createSignature";

            HnUrl.LIVE_HOST_AUTH = h5Url + "/user/applyForAnchor/";
            HnUrl.REGISTER_AGREEMENT = h5Url + "/agreement/" + HnBaseApplication.APP_NAME + "/register_rule.html";
            HnUrl.BIG_RECHARGE_AGREEMENT = h5Url + "/agreement/" + HnBaseApplication.APP_NAME + "/large_top-up_rule.html";
            HnUrl.THIRD_PARTY_SDK_COLLECT_AGREEMENT = h5Url + "/agreement/" + HnBaseApplication.APP_NAME + "/sdk_collect_info.html";
            HnUrl.USER_INFO_LIST_COLLECT_AGREEMENT = h5Url + "/agreement/" + HnBaseApplication.APP_NAME + "/app_collect_info.html";
            HnUrl.PRIVACY_AGREEMENT = h5Url + "/agreement/" + HnBaseApplication.APP_NAME + "/privacy_rule.html";
            HnUrl.LIVE_AGREEMENT = h5Url + "/agreement/" + HnBaseApplication.APP_NAME + "/live_rule.html";
            HnUrl.USER_APP_POSTS = h5Url + "/agreement/" + HnBaseApplication.APP_NAME + "/posts_rule.html";
            HnUrl.TEENAGERS_RULE = h5Url + "/agreement/" + HnBaseApplication.APP_NAME + "/teenagers_rule.html";
            HnUrl.RULE_HELP = h5Url + "/question/" + HnBaseApplication.APP_NAME + ".html?uid=";
            HnUrl.RULE_RECHARGE = h5Url + "/agreement/" + HnBaseApplication.APP_NAME + "/recharge_rule.html";
            HnUrl.RULE_EXCHANGE = h5Url + "/agreement/" + HnBaseApplication.APP_NAME + "/coin_rule.html";
            HnUrl.RULE_REDPACKET = h5Url + "/agreement/" + HnBaseApplication.APP_NAME + "/red_envelope.html";
            HnUrl.RULE_WITHDRAW = h5Url + "/agreement/" + HnBaseApplication.APP_NAME + "/withdraw_rule.html";
            HnUrl.RULE_REALNAME = h5Url + "/agreement/" + HnBaseApplication.APP_NAME + "/user_certification_rule.html";
            HnUrl.RULE_MUSIC_LEADER = h5Url + "/agreement/" + HnBaseApplication.APP_NAME + "/music_leader_rule.html";
            HnUrl.TECHNICIAN_CHECK_REMARK = h5Url + "/kv/technician_check_remark";
            HnUrl.JOIN_ORG_HINT_URL = h5Url + "/index/joinorghint/";
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static String kiwiUrl(String name, String defaultUrl) {
        StringBuffer ip = new StringBuffer();
        StringBuffer port = new StringBuffer();
        int ret = Kiwi.ServerToLocal(name, ip, port);
        if (ret == 0) {
            return "http://" + ip.toString() + ":" + port.toString();
        }

        return defaultUrl;
    }

    /**
     * 服务器地址
     *
     * @param url
     * @return
     */
    public static String setHttpUrl(String url) {
        if (!TextUtils.isEmpty(url)) {
            url = url.trim();
        }
        long time = (System.currentTimeMillis() / 1000)+HnPrefUtils.getLong(NetConstant.TIMEOFFSET,0);
        String radomString = EncryptUtils.getRadomString().toLowerCase();
        String defenseSign = time+"-"+radomString+"-"+ EncryptUtils.getDefenseHash("/v2"+url,String.valueOf(time),radomString, HnPrefUtils.getString(AES_KEY_API,""));
        return config.getApiUrl() + "/v2" + url+"?defenseSign="+defenseSign;
    }

    /**
     * 协议地址
     *
     * @return
     */
    public static String getWebHttpUrl() {
        return config.getH5Url();
    }

    public static String getShowHttpUrl() {
        return config.getShowUrl();
    }

    public static String getBaseHttpUrl() {
        return config.getApiUrl();
    }


    /**
     * 腾讯云IM APPID
     *
     * @return
     */
    public static int getTencentImAppid() {
        return config.getImAppId();
    }


    /**
     * 腾讯云 对象存储
     * <p>
     * SecretId:   AKIDc6LK3as1vb2C7mIdmiSwc3GL9i02oJYW
     * SecretKey:  qmUv51h7GBrISPmvoRiyyjT7WhdKzvfC
     * 存储桶：yeying-1327353314
     * 所属地域：ap-hongkong
     */
    public final static String TENCENT_SECREID = config.getOssConfig().getAccessKeyId();
    public final static String TENCENT_SECRETKEY = config.getOssConfig().getAccessKeySecret();
    public final static String IMAGE_CDN_COS_PATH = "https://" + config.getOssConfig().getBucket() + "-" + config.getOssConfig().getAppId() + ".cos.accelerate.myqcloud.com";
    public final static String IMAGE_CDN_PATH = config.getOssConfig().getCdn();
    public final static String TENCENT_APPID = config.getOssConfig().getAppId();
    public final static String TENCENT_REGION = config.getOssConfig().getRegion();
    public final static String TENCENT_BUCKET = config.getOssConfig().getBucket();
    public final static String essKey = config.getOssConfig().getCdn()+"/image/20250806/20251245145278451527.png";

    public final static String TEN_CRASH_APPID = config.getBuglyAppId();


    /**
     * 即构
     */
    public final static long ZEGO_APPID = config.getZegoId();
    public final static String ZEGO_APPSIGN = config.getZegoSign();


    /**
     * 网易本机号码登录
     */
    public final static String BUSINESS_ID = "3611e04b086d45ff817533df2c88fc04";


    /**
     * 登录分享
     */
    public final static String UMENG_APPID = "5b84bedaa40fa33cf100006f";//友盟
    public final static String QQ_APPKEY = "";
    public final static String QQ_APPSCRET = "";
    public final static String WX_APPKEY = config.getWxAppKey();
    public final static String WX_APPSCRET = config.getWxAppSecret();
//    public final static String SNIA_APPKEY = "";
//    public final static String SNIA_APPSCRET = "";
//    public final static String SNIA_APPURL = "http://sns.whalecloud.com/sina2/opencallback";


    /**
     * 密码  iv偏移量   加密
     */
    public static final String AES_KEY = "jLPxjtrryxNMF3fP";
    public static final String AES_IV = "aI0noh23QBCVYk0T";
    public static final String MD5_KEY = "uLBXpSzmX%2kUjS3+dI";

    /**
     * 密码加密 AES_IV_PWD加密向量，AES_KEY_PWD加密密钥
     */
    public static final String AES_KEY_PWD = "12e2a553b9f5c3bb";
    public static final String AES_IV_PWD = "a9144c9a0f920867";



//    public static final String AES_KEY_GAME = "GFcxJterLxBvF1Tq";

    /**
     * 存储用户信息
     */
    public static class User {
        public final static String UID = "UID";// 用户uid
        public final static String USER_INFO = "USER_INFO";// 用户信息
        public final static String TOKEN = "TOKEN";// 用户token
        public static final String USER_IMSIG = "userSig";//IM登录签名
        public static final String CACHED_ACCOUNT_LIST = "CACHED_ACCOUNT_LIST";//本地缓存账号列表

    }
    public static final String AES_KEY_API = "AES_KEY_API";
    public static final String TIMEOFFSET = "TIMEOFFSET";
//    public static String getOnlineServerUrl() {
//        String url = "";
//        try {
//            String public_app_channel = "";
//            if (HnAppConfigUtil.getmOpenInstallBean() != null && !TextUtils.isEmpty(HnAppConfigUtil.getmOpenInstallBean().getInvite_code())) {
//                public_app_channel = HnAppConfigUtil.getmOpenInstallBean().getInvite_code();
//            } else if (HnAppConfigUtil.getmOpenInstallBean() != null && !TextUtils.isEmpty(HnAppConfigUtil.getmOpenInstallBean().getChannelCode())) {
//                public_app_channel = HnAppConfigUtil.getmOpenInstallBean().getChannelCode();
//            } else if (!TextUtils.isEmpty(HnUiUtils.getAppMetaData())) {
//                public_app_channel = HnUiUtils.getAppMetaData();
//            }
//            url = getBaseHttpUrl() + "/v2/app/basic/customerService?public_device_id=" + HnBaseApplication.getUniqueid() + "&public_app_channel=" + public_app_channel;
//        } catch (Exception e) {
//        }
//        return url;
//    }
}
