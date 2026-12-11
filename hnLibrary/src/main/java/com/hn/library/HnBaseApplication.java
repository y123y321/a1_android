package com.hn.library;

import android.Manifest;
import android.content.Context;
import android.content.pm.PackageManager;
import android.provider.Settings;
import androidx.multidex.MultiDexApplication;
import androidx.core.app.ActivityCompat;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.Log;

import com.hn.library.config.HnConstants;
import com.hn.library.config.NetConstant;
import com.hn.library.utils.HnPrefUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.utils.HnUtils;
import com.lzy.okgo.OkGo;
import com.lzy.okgo.cache.CacheEntity;
import com.lzy.okgo.cache.CacheMode;
import com.lzy.okgo.cookie.CookieJarImpl;
import com.lzy.okgo.cookie.store.SPCookieStore;
import com.lzy.okgo.https.HttpsUtils;
import com.lzy.okgo.interceptor.HttpLoggingInterceptor;
import com.lzy.okserver.OkDownload;
//import com.tencent.msdk.dns.DnsConfig;
//import com.tencent.msdk.dns.MSDKDnsResolver;

import java.net.InetAddress;
import java.net.Proxy;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;

import okhttp3.Dns;
import okhttp3.OkHttpClient;


/**
 * 项目名称：
 * 类描述： 自定义全局 application 主要进全局引用,行存储全局变量,全局配置/设置,初始化等相关工作
 * 创建时间：2016/8/8 16:23
 * 修改人：Kevin
 * 修改时间：2016/8/8 16:23
 * 修改备注：
 * Version:  1.0.0
 */
public class HnBaseApplication extends MultiDexApplication {

    private static Context mContext;
    public static final String APP_NAME = "wanyouchat";
    public static final String APP_CNANNEL = "BPOURMINE";

    public static long APP_VERSION_CODE = 185;
    public static String APP_VERSION_NAME = "V3.4.4";



    /**
     * 获取全局的Context
     *
     * @return
     */
    public static Context getContext() {
        return mContext;
    }

    @Override
    public void onCreate() {
        super.onCreate();
        mContext = getApplicationContext();
        HnPrefUtils.init(this);
        APP_VERSION_CODE = HnUtils.getVersionCode(this);
        APP_VERSION_NAME = HnUtils.getVersionName(this);
    }

    public void initOkGo() {
//        params.put("public_app_channel", HnUiUtils.getAppMetaData("MTA_CHANNEL"));
        //----------------------------------------------------------------------------------------//


//        DnsConfig dnsConfigBuilder = new DnsConfig.Builder()
//                .dnsId("58258")
//                .dnsKey("T0TToSkk")
//                .desHttp()
//                // (Optional) Log granularity, if debug mode is enabled, pass in "Log.VERBOSE".
//                .logLevel(Log.VERBOSE)
//                .build();
//
//        MSDKDnsResolver.getInstance().init(this, dnsConfigBuilder);

        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        //log相关
        if (BuildConfig.DEBUG) {
            HttpLoggingInterceptor loggingInterceptor = new HttpLoggingInterceptor("AppLog");
            loggingInterceptor.setPrintLevel(HttpLoggingInterceptor.Level.BODY);        //log打印级别，决定了log显示的详细程度
            loggingInterceptor.setColorLevel(Level.INFO);                               //log颜色级别，决定了log在控制台显示的颜色
            builder.addInterceptor(loggingInterceptor);                                 //添加OkGo默认debug日志
        }
//        builder.dns(new Dns() {
//            @Override
//            public List<InetAddress> lookup(String hostname) {
//                Log.e("lookup", "lookup: " + hostname);
//                String ips = MSDKDnsResolver.getInstance().getAddrByName(hostname);
//                Log.e("lookup", "lookup ips: " + ips);
//                String[] ipArr = ips.split(";");
//                if (0 == ipArr.length) {
//                    return Collections.emptyList();
//                }
//                List<InetAddress> inetAddressList = new ArrayList<>(ipArr.length);
//                for (String ip : ipArr) {
//                    if ("0".equals(ip)) {
//                        continue;
//                    }
//                    try {
//                        InetAddress inetAddress = InetAddress.getByName(ip);
//                        inetAddressList.add(inetAddress);
//                    } catch (UnknownHostException ignored) {
//                    }
//                }
//                return inetAddressList;
//            }
//        });

        //超时时间设置，默认60秒
        builder.readTimeout(9 * 1000, TimeUnit.MILLISECONDS);      //全局的读取超时时间
        builder.writeTimeout(9 * 1000, TimeUnit.MILLISECONDS);     //全局的写入超时时间
        builder.connectTimeout(9 * 1000, TimeUnit.MILLISECONDS);   //全局的连接超时时间
//        builder.retryOnConnectionFailure(true);
        //自动管理cookie（或者叫session的保持），以下几种任选其一就行
        builder.cookieJar(new CookieJarImpl(new SPCookieStore(this)));            //使用sp保持cookie，如果cookie不过期，则一直有效
        HttpsUtils.SSLParams sslParams1 = HttpsUtils.getSslSocketFactory();
        builder.sslSocketFactory(sslParams1.sSLSocketFactory, sslParams1.trustManager);
//        if(NetConstant.SERVER_IS_TEST) {
//            builder.proxy(Proxy.NO_PROXY);//不适用任何代理
//        }

        // 其他统一的配置
        // 详细说明看GitHub文档：https://github.com/jeasonlzy/
        OkGo.getInstance().init(this)                           //必须调用初始化
                .setOkHttpClient(builder.build())               //建议设置OkHttpClient，不设置会使用默认的
                .setCacheMode(CacheMode.NO_CACHE)               //全局统一缓存模式，默认不使用缓存，可以不传
                .setCacheTime(CacheEntity.CACHE_NEVER_EXPIRE)   //全局统一缓存时间，默认永不过期，可以不传
                .setRetryCount(0);                            //全局统一超时重连次数，默认为三次，那么最差的情况会请求4次(一次原始请求，三次重连请求)，不需要可以设置为0


        OkDownload.getInstance().setFolder(HnUiUtils.getContext().getExternalFilesDir(null) + "/download/");
        OkDownload.getInstance().getThreadPool().setCorePoolSize(3);
    }


    /**
     * 获取手机唯一标识
     *
     * @return
     */
    public static String getUniqueid() {
        String uniqueid = null;
        try {
            uniqueid = HnPrefUtils.getString("uniqueid", "");
            if (TextUtils.isEmpty(uniqueid)) {
                uniqueid = Settings.Secure.getString(HnBaseApplication.getContext().getContentResolver(), Settings.Secure.ANDROID_ID);
                HnPrefUtils.setString("uniqueid", uniqueid);
            }

            if ("0000000000000000".equals(uniqueid)) {
                if (!TextUtils.isEmpty(HnPrefUtils.getString(HnConstants.Setting.OAID, "")) && !HnPrefUtils.getString(HnConstants.Setting.OAID, "").startsWith("00000000")) {
                    uniqueid = HnPrefUtils.getString(HnConstants.Setting.OAID, "");
                }
            }


            return uniqueid;
        } catch (Exception e) {
            return Settings.Secure.getString(HnBaseApplication.getContext().getContentResolver(), Settings.Secure.ANDROID_ID);
        }
    }

    public static String getDeviceId() {
        if (!TextUtils.isEmpty(HnPrefUtils.getString("imei", null))) {
            return HnPrefUtils.getString("imei", null);
        } else if (HnPrefUtils.getBoolean(HnConstants.Setting.Have_Agree_Get_IMEI,false)) {
            if (ActivityCompat.checkSelfPermission(HnBaseApplication.getContext(), Manifest.permission.READ_PHONE_STATE) == PackageManager.PERMISSION_GRANTED) {
                TelephonyManager mTelephonyMgr = (TelephonyManager) HnBaseApplication.getContext().getSystemService(Context.TELEPHONY_SERVICE);
                String imei = mTelephonyMgr.getDeviceId(); //获取IMEI号
                HnPrefUtils.setString("imei", imei);
                return imei;
            } else {
                return "";
            }
        } else {
            return "";
        }
    }



}
