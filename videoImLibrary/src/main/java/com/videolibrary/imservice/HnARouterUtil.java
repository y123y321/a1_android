package com.videolibrary.imservice;

import android.os.Bundle;

import com.alibaba.android.arouter.launcher.ARouter;
import com.reslibrarytwo.bean.HnCallImMatchBean;
import com.reslibrarytwo.bean.HnImKnighthoodUpgradBean;
import com.reslibrarytwo.event.HnFirstRechargeEvent;

public class HnARouterUtil {

    private static HnARouterUtil mARouter;
    public static HnARouterUtil getInstance(){
        if (mARouter == null) {
            synchronized (HnARouterUtil.class) {
                if (mARouter == null) {
                    mARouter = new HnARouterUtil();
                }
            }
        }
        return mARouter;
    }

    /**
     * 语音拨打
     */
    public void startCallVoiceActivity(HnCallImMatchBean msg){
        Bundle bundle = new Bundle();
        bundle.putBoolean("havePermission", false);
        bundle.putParcelable("bean", msg.getData());
        ARouter.getInstance().build("/main/HnCallVoiceActivity", "app").with(bundle).navigation();
    }

    /**
     * 首冲奖励领取
     */
    public void startFirstRechargeAwardActivity(HnFirstRechargeEvent.DataBean bean){
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("bean", bean.getReward_list());
        ARouter.getInstance().build("/main/HnFirstRechargeAwardActivity", "app").with(bundle).navigation();
    }

    /**
     * 登录界面
     * @param content
     */
    public void startLoginActivity(String content){
        Bundle bundle = new Bundle();
        bundle.putBoolean("isMulLogin", true);
        bundle.putString("msg",content);
        ARouter.getInstance().build("/main/HnLoginActivity", "app").with(bundle).navigation();
    }

    /**
     * 爵位升级
     */
    public void startMineKnighthoodUpgradeActivity(HnImKnighthoodUpgradBean msg){
        Bundle bundle = new Bundle();
        bundle.putParcelable("msg", msg.getData());
        ARouter.getInstance().build("/main/HnMineKnighthoodUpgradeActivity", "app").with(bundle).navigation();
    }

    /**
     * 获得头衔
     * @param url
     */
    public void startGetUserHeadActivity(String url){
        Bundle bundle = new Bundle();
        bundle.putString("headTitle", url);
        ARouter.getInstance().build("/main/HnGetUserHeadActivity", "app").with(bundle).navigation();
    }
}
