package com.yuyin.live.ui.other;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.fm.openinstall.OpenInstall;
import com.fm.openinstall.listener.AppWakeUpAdapter;
import com.fm.openinstall.model.AppData;
import com.google.gson.Gson;
import com.hn.library.config.HnConstants;
import com.hn.library.control.HnAppConfigUtil;
import com.hn.library.manager.HnAppManager;
import com.hn.library.utils.HnLogUtils;
import com.hn.library.utils.HnPrefUtils;
import com.reslibrarytwo.event.EventBusBean;
import com.reslibrarytwo.model.HnOpenInstallModel;
import com.yuyin.live.HnMainActivity;
import com.yuyin.live.HnSplashActivity;
import com.yuyin.live.R;

import org.greenrobot.eventbus.EventBus;
import org.json.JSONArray;
import org.json.JSONObject;

import java.util.List;

/**
 *
 */
@Route(path = "/main/HnNotifyPushActivity", group = "app")
public class HnNotifyPushActivity extends AppCompatActivity {
    private static final String SCHEME_WANYOU = "wanyou";
    private static final String HOST_HOME = "home";
    private static final String HOST_LAUNCH = "launch";

    private Gson mGson;
    private String extContent;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
//        OpenInstall.getWakeUp(getIntent(), appInstallAdapter);
        if (isLaunchSchema(getIntent())) {
            openLaunchPage();
            return;
        }
        if (isHomeSchema(getIntent())) {
            openHome();
            return;
        }

        try {
            Bundle bundle = getIntent().getExtras();
            if (bundle != null) {
                extContent = (String) bundle.get("ext");
                //push_close

//                if (TextUtils.isEmpty(extContent)) {
//                    if (PushConstants.PushPlatform.PLATFORM_XIAOMI.equals(PushRegisterSet.getSupportPushPlatform(this))) {
//                        MiPushMessage miPushMessage = (MiPushMessage) bundle.getSerializable(PushMessageHelper.KEY_MESSAGE);
//                        if (miPushMessage != null) {
//                            Map extra = miPushMessage.getExtra();
//                            extContent = (String) extra.get("ext");
//                        }
//
//                    } else if (PushConstants.PushPlatform.PLATFORM_OPPO.equals(PushRegisterSet.getSupportPushPlatform(this))) {
//                        PushNotifyBean bean = new PushNotifyBean();
//                        bean.setTarget(bundle.getString("target"));
//                        bean.setTarget_id(bundle.getString("target_id"));
//                        bean.setTitle(bundle.getString("title"));
//                        if (mGson == null) mGson = new Gson();
//                        extContent = mGson.toJson(bean);
//                    }
//                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        //{"target":"room","target_id":"0","title":"\u6d4b\u8bd5\u63a8\u9001\u6807\u9898"}
        if (HnAppManager.getInstance().getActivitySize() <= 0) {
            HnPrefUtils.setString(HnConstants.Setting.NOTIFY_PUSH_CONTENT, extContent);
            launchAPK();
        } else {
            if (!TextUtils.isEmpty(extContent)) {
                EventBus.getDefault().post(new EventBusBean(0, HnConstants.Setting.NOTIFY_PUSH_CONTENT, extContent));
            }
            finish();
        }

    }

    @Override
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        if (isLaunchSchema(intent)) {
            openLaunchPage();
        } else if (isHomeSchema(intent)) {
            openHome();
        }
//        OpenInstall.getWakeUp(intent, appInstallAdapter);
    }

    private boolean isLaunchSchema(Intent intent) {
        if (intent == null || intent.getData() == null) return false;
        Uri data = intent.getData();
        return getString(R.string.wanyou_launch_scheme).equalsIgnoreCase(data.getScheme())
                && HOST_LAUNCH.equalsIgnoreCase(data.getHost());
    }

    private boolean isHomeSchema(Intent intent) {
        if (intent == null || intent.getData() == null) return false;
        Uri data = intent.getData();
        return SCHEME_WANYOU.equalsIgnoreCase(data.getScheme())
                && HOST_HOME.equalsIgnoreCase(data.getHost());
    }

    private void openHome() {
        if (HnAppManager.getInstance().getActivity(HnMainActivity.class) != null) {
            Intent intent = new Intent(this, HnMainActivity.class);
            intent.putExtra(HnMainActivity.EXTRA_OPEN_HOME, true);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
            startActivity(intent);
            finish();
        } else if (HnAppManager.getInstance().getActivitySize() <= 0) {
            launchAPK();
        } else {
            finish();
        }
    }

    private void openLaunchPage() {
        Intent intent = new Intent(this, HnSplashActivity.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
        startActivity(intent);
        finish();
    }

    public boolean isAppAlive() {
        ActivityManager activityManager = (ActivityManager) getSystemService(Context.ACTIVITY_SERVICE);
        List<ActivityManager.RunningAppProcessInfo> processInfos
                = activityManager.getRunningAppProcesses();
        for (int i = 0; i < processInfos.size(); i++) {
            if (processInfos.get(i).processName.equals(getPackageName())) {
                return true;
            }
        }
        return false;
    }

    public void launchAPK() {
        PackageManager packageManager = getPackageManager();
        Intent it = packageManager.getLaunchIntentForPackage(getPackageName());
        startActivity(it);

        finish();
    }


    public boolean isBackground() {
        ActivityManager activityManager = (ActivityManager) getSystemService(Context.ACTIVITY_SERVICE);
        List<ActivityManager.RunningAppProcessInfo> appProcesses = activityManager.getRunningAppProcesses();
        for (ActivityManager.RunningAppProcessInfo appProcess : appProcesses) {
            if (appProcess.processName.equals(getPackageName())) {
                if (appProcess.importance == ActivityManager.RunningAppProcessInfo.IMPORTANCE_BACKGROUND) {
                    return true;
                } else {
                    return false;
                }
            }
        }
        return false;
    }

    AppWakeUpAdapter appInstallAdapter = new AppWakeUpAdapter() {
        @Override
        public void onWakeUp(AppData appData) {
            try {
                HnLogUtils.e("OpenInstall--Notify--" + appData.getData());
                //获取渠道数据
                String channelCode = appData.getChannel();
                //获取个性化安装数据
                String bindData = appData.getData();
                if (!TextUtils.isEmpty(bindData)) {
                    HnOpenInstallModel model = new HnOpenInstallModel();
                    if (!TextUtils.isEmpty(channelCode)) {
                        model.setChannelCode(channelCode);
                    }
                    JSONObject jsonObject = new JSONObject(bindData);
                    String type = jsonObject.optString("type");
                    String extra = jsonObject.optString("extra");
                    model.setType(type);
                    model.setExtra(extra);

                    String invite_code;
                    try {
                        JSONArray array = jsonObject.getJSONArray("invite_code");
                        invite_code = (String) array.get(0);
                    } catch (Exception e) {
                        invite_code = jsonObject.optString("invite_code");
                    }
                    model.setInvite_code(invite_code);

                    HnAppConfigUtil.setmOpenInstallBean(model);
                } else if (!TextUtils.isEmpty(channelCode)) {
                    HnOpenInstallModel model = new HnOpenInstallModel();
                    model.setChannelCode(channelCode);
                    HnAppConfigUtil.setmOpenInstallBean(model);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    };

    public static void aaa(Activity activity) {

        Intent intent = new Intent(activity, HnNotifyPushActivity.class);
        intent.setData(Uri.parse("notifypush://com.tiantong.push/notify_push"));
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
        String intentUrl = intent.toUri(Intent.URI_INTENT_SCHEME);
        HnLogUtils.i("intentUri = " + intentUrl);
        //intent://com.tiantong.push/notify_push#Intent;scheme=notifypush;launchFlags=0x10000000;component=com.yeyinglove.cheng/com.yuyin.live.ui.other.HnNotifyPushActivity;end
        //com.yuyin.live.ui.other.HnNotifyPushActivity
    }
}
