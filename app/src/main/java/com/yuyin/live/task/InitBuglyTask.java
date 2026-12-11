package com.yuyin.live.task;

import com.hn.library.config.HnConstants;
import com.hn.library.config.NetConstant;
import com.hn.library.launchstarter.Task;
import com.hn.library.utils.HnPrefUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.utils.HnUtils;
import com.tencent.bugly.crashreport.CrashReport;
import com.yuyin.live.BuildConfig;
import com.yuyin.live.HnApplication;

public class InitBuglyTask extends Task {

    @Override
    public void run() {
        if(HnPrefUtils.getBoolean(HnConstants.Setting.FIRST_AGREE_RULE,false)){
            initBugly();
        }
    }

    public static void initBugly(){
        CrashReport.UserStrategy strategy = new CrashReport.UserStrategy(HnUiUtils.getContext());
        strategy.setAppVersion(HnUtils.getVersionNameNV(HnUiUtils.getContext()));      //App的版本
        strategy.setAppPackageName(HnUiUtils.getContext().getPackageName());  //App的包名
        strategy.setAppChannel(HnUiUtils.getAppMetaData());
        strategy.setAppReportDelay(20000);
        CrashReport.initCrashReport(HnUiUtils.getContext(), NetConstant.TEN_CRASH_APPID, BuildConfig.LOG_DEBUG, strategy);
        CrashReport.setDeviceId(HnUiUtils.getContext(),HnApplication.getDeviceId());
        if (HnApplication.application != null) {
            HnApplication.application.startAnrWatchDog();
        }
    }
}
