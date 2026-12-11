package com.yuyin.live.task;

import android.text.TextUtils;

import com.hn.library.config.HnConstants;
import com.hn.library.config.NetConstant;
import com.hn.library.launchstarter.Task;
import com.hn.library.utils.HnLogUtils;
import com.hn.library.utils.HnPrefUtils;
import com.hn.library.utils.HnUiUtils;
import com.umeng.analytics.MobclickAgent;
import com.umeng.commonsdk.UMConfigure;
import com.umeng.commonsdk.listener.OnGetOaidListener;
import com.umeng.socialize.PlatformConfig;
import com.yuyin.live.BuildConfig;

public class InitUMTask extends Task {

    @Override
    public void run() {
        if(HnPrefUtils.getBoolean(HnConstants.Setting.FIRST_AGREE_RULE,false)){
            initUM();
        }
    }

    public static void initUM(){
        UMConfigure.setLogEnabled(HnLogUtils.LOG_DEBUG);
        UMConfigure.init(HnUiUtils.getContext(), NetConstant.UMENG_APPID, HnUiUtils.getAppMetaData(), UMConfigure.DEVICE_TYPE_PHONE, null);
        MobclickAgent.setPageCollectionMode(MobclickAgent.PageMode.MANUAL);
        PlatformConfig.setWeixin(NetConstant.WX_APPKEY, NetConstant.WX_APPSCRET);
        PlatformConfig.setWXFileProvider(BuildConfig.APPLICATION_ID + ".fileprovider");
        PlatformConfig.setQQZone(NetConstant.QQ_APPKEY, NetConstant.QQ_APPSCRET);
        PlatformConfig.setQQFileProvider(BuildConfig.APPLICATION_ID + ".fileprovider");
//        PlatformConfig.setSinaWeibo(NetConstant.SNIA_APPKEY, NetConstant.SNIA_APPSCRET, NetConstant.SNIA_APPURL);
        UMConfigure.getOaid(HnUiUtils.getContext(), new OnGetOaidListener() {
            @Override
            public void onGetOaid(String s) {
                if (!TextUtils.isEmpty(s)){
                    HnPrefUtils.setString(HnConstants.Setting.OAID,s);
                }
            }
        });

//        Tencent.createInstance(NetConstant.QQ_APPKEY,HnUiUtils.getContext(), "com.yeyinglove.cheng.fileprovider");//  把这个加上  测试下第三方登录分享
    }
}
