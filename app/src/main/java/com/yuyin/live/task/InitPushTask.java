package com.yuyin.live.task;

import com.hn.library.config.HnConstants;
import com.hn.library.launchstarter.Task;
import com.hn.library.utils.HnPrefUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.writelog.HnWriteLogSDCard;
import com.yuyin.live.HnApplication;
import com.yuyin.live.ui.login.activity.HnLocalPhoneUtil;

public class InitPushTask extends Task {
    @Override
    public void run() {
        if(HnPrefUtils.getBoolean(HnConstants.Setting.FIRST_AGREE_RULE,false)){
            initPushAndOnePass();
        }
    }

    public static void initPushAndOnePass(){
        //push_close
//        HeytapPushManager.init(HnUiUtils.getContext(), true);
        HnLocalPhoneUtil.getInstance().initQuickLogin(HnUiUtils.getContext());
        HnWriteLogSDCard.init(HnApplication.getContext());
    }
}
