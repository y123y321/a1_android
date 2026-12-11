package com.yuyin.live.ui.web;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;

import com.hn.library.config.HnConstants;
import com.hn.library.config.HnUrl;
import com.hn.library.config.NetConstant;
import com.hn.library.control.HnUserControl;
import com.hn.library.manager.HnAppManager;
import com.hn.library.okgocallback.HnHashMap;
import com.hn.library.okgocallback.JsonCallback;
import com.hn.library.statusbar.StatusBarCompat;
import com.hn.library.utils.HnPrefUtils;
import com.hn.library.utils.HnServiceErrorUtil;
import com.hn.library.utils.HnToastUtils;
import com.lzy.okgo.OkGo;
import com.reslibrarytwo.event.EventBusBean;
import com.reslibrarytwo.model.BaseResponseModel;
import com.reslibrarytwo.model.HnBannerModel;
import com.reslibrarytwo.model.HnShareUrlModel;
import com.umeng.commonsdk.UMConfigure;
import com.umeng.socialize.ShareAction;
import com.umeng.socialize.UMShareAPI;
import com.yuyin.live.HnMainActivity;
import com.yuyin.live.ui.account.activity.HnInviteEarningsActivity;
import com.yuyin.live.ui.account.activity.HnMyDotActivity;
import com.yuyin.live.ui.account.activity.HnRechargeCoinActivity;
import com.yuyin.live.ui.account.activity.HnWithDrawActivity;
import com.yuyin.live.ui.bindphone.activity.HnBindPhoneHintActivity;
import com.yuyin.live.ui.community.activity.HnCommunityActivity;
import com.yuyin.live.ui.community.activity.HnCommunityPublishActivity;
import com.yuyin.live.ui.community.activity.HnVoicePublishActivty;
import com.yuyin.live.ui.guild.activity.HnGuildActivity;
import com.yuyin.live.ui.guild.activity.HnGuildSearchActivity;
import com.yuyin.live.ui.invite.activity.HnInviteActivity;
import com.yuyin.live.ui.setting.activity.HnRealNameActivity;
import com.yuyin.live.ui.setting.activity.HnRealNameStateActivity;
import com.yuyin.live.ui.user.activity.HnFeedbackActivity;
import com.yuyin.live.ui.user.activity.HnMineSignAndTaskActivity;
import com.yuyin.live.ui.userhome.activity.HnUserHomeActivity;
import com.yuyin.live.biz.HnAccountBiz;

import com.yuyin.live.ui.user.dialog.HnShareDialog;
import com.yuyin.live.ui.mall.activity.HnMyDressUpActivity;
import com.yuyin.live.room.activity.HnRoomEnterActivity;
import com.yuyin.live.task.InitUMTask;

import org.greenrobot.eventbus.EventBus;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

public class TxWebSkipActivity extends AppCompatActivity {

    private String mBannerId;
    private UMShareAPI mShareAPI = null;
    private ShareAction mShareAction;


    public static void luncher(Activity activity, String type, String info) {
        activity.startActivity(new Intent(activity, TxWebSkipActivity.class).putExtra("type", type).putExtra("info", info));
    }

    public static void luncher(Activity activity, String type, String info, String bannerId) {
        activity.startActivity(new Intent(activity, TxWebSkipActivity.class).putExtra("type", type).putExtra("info", info).putExtra("bannerId", bannerId));
    }

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        HnAppManager.getInstance().addActivity(this);
        StatusBarCompat.translucentStatusBar(this, true);
        String type = getIntent().getStringExtra("type");
        String id = getIntent().getStringExtra("info");
        mBannerId = getIntent().getStringExtra("bannerId");

        if (HnBannerModel.FeedBack.equals(type)) {
            openActivity(HnFeedbackActivity.class);
        } else if (HnBannerModel.UserDress.equals(type)) {
            openActivity(HnMyDressUpActivity.class);
        } else if (HnBannerModel.InviteFriend.equals(type)) {
            HnInviteActivity.actionStart(this);
        } else if (HnBannerModel.Recharge.equals(type)) {

            HnRechargeCoinActivity.luncher(this);
            finish();
        } else if (HnBannerModel.TodaySignIn.equals(type)) {
            HnMineSignAndTaskActivity.luncher(this);
        } else if (HnBannerModel.Room.equals(type)
                && !TextUtils.isEmpty(id)) {
            HnRoomEnterActivity.luncher(this, id, false, "0", null);

        } else if (HnBannerModel.UserProfile.equals(type) && !TextUtils.isEmpty(id)) {
            HnUserHomeActivity.luncher(this, id);
        } else if (HnBannerModel.Banner_Org.equals(type) && !TextUtils.isEmpty(id)) {
            HnGuildActivity.Companion.start(this,id);

        } else if (HnBannerModel.SendPosts.equals(type)) {
            getCommunityPublishPermission(false, id);
        } else if (HnBannerModel.Certificatio.equals(type)) {
            if (HnUserControl.getInstance().getUserInfo() == null) return;
            if ("Y".equals(HnUserControl.getInstance().getUserInfo().getUser_certification_flg()) ||
                    "R".equals(HnUserControl.getInstance().getUserInfo().getUser_certification_flg()) ||
                    "C".equals(HnUserControl.getInstance().getUserInfo().getUser_certification_flg())) {
                openActivity(HnRealNameStateActivity.class);
            } else {
                openActivity(HnRealNameActivity.class);
            }
        } else if (HnBannerModel.DynamicSquare.equals(type)) {
            openActivity(HnCommunityActivity.class);
        } else if (HnBannerModel.Party.equals(type)) {
            openActivity(HnMainActivity.class);
            EventBus.getDefault().post(new EventBusBean(0, HnConstants.EventBus.Home_Change_Tab, "1"));
        } else if (HnBannerModel.Live_Room.equals(type)) {
            openActivity(HnMainActivity.class);
            EventBus.getDefault().post(new EventBusBean(0, HnConstants.EventBus.Home_Change_Tab, "2"));
        } else if (HnBannerModel.Rob_Sing.equals(type)) {

        } else if (HnBannerModel.News.equals(type)) {
            openActivity(HnMainActivity.class);
            EventBus.getDefault().post(new EventBusBean(3, HnConstants.EventBus.Home_Change_Tab, "3"));
        } else if (HnBannerModel.Go_To_The_Wallet.equals(type)) {
            openActivity(HnMyDotActivity.class);
        } else if (HnBannerModel.Promotion_Income.equals(type)) {
            openActivity(HnInviteEarningsActivity.class);
        } else if (HnBannerModel.Go_To_Knock_Money.equals(type)) {
            HnWithDrawActivity.luncher(this, HnUserControl.getInstance().getUserDot(), HnAccountBiz.ACCOUNT_DOT);
        } else if (HnBannerModel.Invite_Dialog.equals(type)) {
            if (!UMConfigure.getInitStatus()) {
                InitUMTask.initUM();
            }

            getShareUrl(type);
        } else if (HnBannerModel.REalName.equals(type)) {
            HnRealNameActivity.luncher(this, false);
        }

        if (!HnBannerModel.Invite_Dialog.equals(type) && !HnBannerModel.SendPosts.equals(type)) {
            finish();
        }
    }

    private void getShareUrl(String type) {
        mShareAPI = UMShareAPI.get(this);
        mShareAction = new ShareAction(this);

        HnHashMap map = new HnHashMap();
        if (!TextUtils.isEmpty(type)) {
            map.put("category", type);
        }
        if (!TextUtils.isEmpty(mBannerId)) {
            map.put("info_id", mBannerId);
        }
        OkGo.<HnShareUrlModel>post(NetConstant.setHttpUrl(HnUrl.USER_APP_SHAREINFO))
                .params(map)
                .isMultipart(true)
                .execute(new JsonCallback<HnShareUrlModel>() {
                    @Override
                    public void onRequestSuccess(HnShareUrlModel model, String response) {
                        if (isFinishing()) return;
                        if (model.getD() == null || TextUtils.isEmpty(model.getD().getShare_url()))
                            return;
                        HnShareDialog.newInstance(mShareAction, model.getD().getShare_title(), model.getD().getShare_detail(),
                                model.getD().getShare_icon(), model.getD().getShare_url(),
                                HnShareDialog.ShareTypeDownload)
                                .setDismissListener(new HnShareDialog.OnDismissListener() {
                                    @Override
                                    public void onDismiss() {
                                        finish();
                                    }
                                })
                                .show(getSupportFragmentManager(), "share");
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (isFinishing()) return;
                        HnToastUtils.showToastShort(msg);
                        finish();
                    }
                });
    }

    public synchronized void getCommunityPublishPermission(boolean isVoice, String tagName) {
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.USER_SHORTPOSTS_CHECKRULE))
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (isFinishing()) return;
                        if (isVoice) {
                            openActivity(HnVoicePublishActivty.class);
                        } else {
                            startActivity(new Intent(TxWebSkipActivity.this, HnCommunityPublishActivity.class)
                                    .putExtra("tagName", tagName));
                        }
                        finish();
                    }

                    @Override
                    public void onRequestFailure(final int code, String msg) {
                        if (isFinishing()) return;
                        if (HnServiceErrorUtil.NOT_BIND_PHONE == code) {
                            HnBindPhoneHintActivity.luncher(TxWebSkipActivity.this);
                        } else {
                            openActivity(HnCommunityActivity.class);
                        }
                        finish();
                    }
                });

    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (HnPrefUtils.getBoolean(HnConstants.Setting.FIRST_AGREE_RULE, false)) {
            UMShareAPI.get(this).onActivityResult(requestCode, resultCode, data);
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        HnAppManager.getInstance().finishActivity(this);
    }

    /**
     * 根据传入的类(class)打开指定的activity
     *
     * @param pClass
     */
    private void openActivity(Class<?> pClass) {
        Intent itent = new Intent();
        itent.setClass(this, pClass);
        startActivity(itent);
    }
}
