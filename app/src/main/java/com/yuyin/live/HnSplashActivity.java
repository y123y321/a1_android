package com.yuyin.live;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.res.AssetManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.Environment;
import android.text.TextUtils;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.widget.LinearLayout;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.bumptech.glide.Glide;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.target.SimpleTarget;
import com.bumptech.glide.request.target.Target;
import com.bumptech.glide.request.transition.Transition;
import com.coorchice.library.SuperTextView;
import com.fm.openinstall.OpenInstall;
import com.fm.openinstall.listener.AppWakeUpAdapter;
import com.fm.openinstall.model.AppData;
import com.hn.library.config.HnConstants;
import com.hn.library.config.HnUrl;
import com.hn.library.config.NetConstant;
import com.hn.library.control.HnAppConfigUtil;
import com.hn.library.control.HnUserControl;
import com.hn.library.okgocallback.JsonCallback;
import com.hn.library.statusbar.HnStatusBarCompat;
import com.hn.library.statusbar.StatusBarCompat;
import com.hn.library.utils.HnPrefUtils;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUtils;
import com.hn.library.view.image.HnImageView;
//import com.kiwi.sdk.Kiwi;
import com.kiwi.sdk.Kiwi;
import com.luck.picture.lib.utils.BitmapUtils;
import com.lzy.okgo.OkGo;
import com.orhanobut.hawk.Hawk;
import com.pili.pldroid.player.AVOptions;
import com.pili.pldroid.player.widget.PLVideoTextureView;
import com.pili.pldroid.player.widget.PLVideoView;
import com.reslibrarytwo.model.HnAdvertisingModel;
import com.reslibrarytwo.model.HnLoginModel;
import com.reslibrarytwo.model.HnOpenInstallModel;
import com.umeng.analytics.MobclickAgent;
import com.umeng.commonsdk.UMConfigure;
import com.umeng.socialize.PlatformConfig;
import com.yuyin.live.downservice.HnAdverIntentService;
import com.yuyin.live.task.InitBuglyTask;
import com.yuyin.live.task.InitMiitTask;
import com.yuyin.live.task.InitPushTask;
import com.yuyin.live.task.InitUMTask;
import com.yuyin.live.ui.login.activity.HnFirstEditMessageActivity;
import com.yuyin.live.ui.login.activity.HnLoginActivity;
import com.yuyin.live.ui.login.dialog.HnPrivateRuleDialog;
import com.yuyin.live.ui.login.dialog.HnWarmPromptDialog;
import com.yuyin.live.utils.CommonUtil;
import com.yuyin.live.utils.VivoNotifyUtils;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.util.Base64;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;

import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;

/**
 * 类描述：启动页
 * 修改备注：
 * Version:  1.0.0
 */
public class HnSplashActivity extends AppCompatActivity {
    private HnImageView mIvImg;
    private PLVideoTextureView mVideoView;
    private SuperTextView mTvCountDown;
    private LinearLayout mLlSkip;
    private CountDownTimer mCountDownTimer;
    private View mViewClick;

    private HnAdvertisingModel.DBean mAdBean;
    private Disposable initKiwi;
    private FetchTimestampTask fetchTimestampTask;

    //    private com.dun.clinkapi.Api api = null;//定义 api对象
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        StatusBarCompat.translucentStatusBar(this, true);
        HnStatusBarCompat.changeToLightStatusBar(this);
        mIvImg = findViewById(R.id.mIvImg);
        mLlSkip = findViewById(R.id.mLlSkip);
        mVideoView = findViewById(R.id.mVideoView);
        mTvCountDown = findViewById(R.id.mTvCountDown);
        mViewClick = findViewById(R.id.mViewClick);
        if ((getIntent().getFlags() & Intent.FLAG_ACTIVITY_BROUGHT_TO_FRONT) != 0) {
            finish();
            return;
        }
        //获取唤醒参数
        initPalyer();

//        if (fetchTimestampTask != null && fetchTimestampTask.getStatus() == AsyncTask.Status.RUNNING) {
//            fetchTimestampTask.cancel(true);
//        }
//        fetchTimestampTask = new FetchTimestampTask();
//        fetchTimestampTask.execute();

//        CommonUtil.toGetImageInfo(imageToBase64());
//        initImpl();
        if (NetConstant.isKiwiEnable()) {
            initKiwi = Observable.just(NetConstant.KIWI_APPKEY)
                    .subscribeOn(Schedulers.io())
                    .observeOn(AndroidSchedulers.mainThread())
                    .map(Kiwi::Init)
                    .doOnError(throwable -> {
                        initImpl();
                    })
                    .subscribe(code -> {
                        if (code == 0) {
                            NetConstant.setup();
                        }
                        initImpl();
                    });
//            initImpl();
        } else {
            initImpl();
        }
    }



        private class FetchTimestampTask extends AsyncTask<Void, Void, String> {

            @Override
            protected String doInBackground(Void... voids) {
                try {
                    URL url = new URL("https://www.baidu.com");
                    HttpURLConnection connection = (HttpURLConnection) url.openConnection();
                    connection.setRequestMethod("HEAD");
                    connection.connect();

                    long timestamp = connection.getDate();
                    if (timestamp != -1) {
                        return String.valueOf(timestamp / 1000); // 转换为10位时间戳
                    } else {
                        return String.valueOf((System.currentTimeMillis() / 1000));
                    }
                } catch (IOException e) {
                    e.printStackTrace();
                    return String.valueOf((System.currentTimeMillis() / 1000));
                }
            }

            @Override
            protected void onPostExecute(String result) {
                int offset = Integer.valueOf(result) - (int) (System.currentTimeMillis() / 1000);
                if(-10<offset&&offset<10){
                    offset=0;
                }
                HnPrefUtils.setLong(NetConstant.TIMEOFFSET,offset);

                new DownloadImageTask().execute(NetConstant.essKey);
            }
        }


    private class DownloadImageTask extends AsyncTask<String, Void, String> {
        @Override
        protected String doInBackground(String... urls) {
            try {
                URL url = new URL(urls[0]);
                InputStream inputStream = url.openStream();
                ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
                byte[] buffer = new byte[1024];
                int bytesRead;
                while ((bytesRead = inputStream.read(buffer)) != -1) {
                    outputStream.write(buffer, 0, bytesRead);
                }
                inputStream.close();
                outputStream.close();
                byte[] imageBytes = outputStream.toByteArray();
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                    return Base64.getEncoder().encodeToString(imageBytes);
                }
            } catch (IOException e) {
                e.printStackTrace();
                toGetImageInfo(imageToBase64());
            }
            return null;
        }

        @Override
        protected void onPostExecute(String result) {
            if (result != null) {
                toGetImageInfo(result);
            } else {
                toGetImageInfo(imageToBase64());
            }
        }
    }

    public String imageToBase64() {
        try {
            AssetManager assetManager = getAssets();
            InputStream inputStream = assetManager.open("ess.png");
            ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
            byte[] buffer = new byte[1024];
            int bytesRead;
            while ((bytesRead = inputStream.read(buffer)) != -1) {
                outputStream.write(buffer, 0, bytesRead);
            }
            inputStream.close();
            outputStream.close();
            byte[] imageBytes = outputStream.toByteArray();
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                return Base64.getEncoder().encodeToString(imageBytes);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }


    public  void toGetImageInfo(String resourcet) {
        try {
            String base64 = resourcet.replace("+", "").replace("/", "").replace("=", "");
            String name = BitmapUtils.getFirst16Chars(base64);
            int key1 = Integer.parseInt(name.substring(0, 2));
            int key2 = Integer.parseInt(name.substring(2, 4));
            int key3 = Integer.parseInt(name.substring(4, 7));
            int key4 = Integer.parseInt(name.substring(7, 10));
            int key5 = Integer.parseInt(name.substring(10, 13));
            int key6 = Integer.parseInt(name.substring(13, 16));
            String key = base64.substring(key1, key1 + 2)
                    + base64.substring(key2, key2 + 2)
                    + base64.substring(key3, key3 + 3)
                    + base64.substring(key4, key4 + 3)
                    + base64.substring(key5, key5 + 3)
                    + base64.substring(key6, key6 + 3);
            HnPrefUtils.setString(NetConstant.AES_KEY_API, key);
            initImpl();
        } catch (Exception e) {
            e.printStackTrace();
            initImpl();
        }
    }


    private void initImpl() {
        if (HnPrefUtils.getBoolean(HnConstants.Setting.FIRST_AGREE_RULE, false)) {
            init();
        } else {
            showPrivateRuleDialog();
        }
    }

    private void init() {
        if (Hawk.contains(HnConstants.Setting.ADVERTISING_CLICK_INFO)) {
            Hawk.delete(HnConstants.Setting.ADVERTISING_CLICK_INFO);
        }
        mLlSkip.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mLlSkip.setEnabled(false);
                mViewClick.setEnabled(false);
                if (mCountDownTimer != null) {
                    mCountDownTimer.cancel();
                    mCountDownTimer = null;
                }
                getUserMessage(mAdBean == null ? false : ("Y".equals(mAdBean.getNew_device_flg())));
            }
        });
        mViewClick.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (isFinishing()) return;
                if (mAdBean == null || TextUtils.isEmpty(mAdBean.getStart_ad_target_info())) return;
                mLlSkip.setEnabled(false);
                mViewClick.setEnabled(false);
                if (mCountDownTimer != null) {
                    mCountDownTimer.cancel();
                    mCountDownTimer = null;
                }
                Hawk.put(HnConstants.Setting.ADVERTISING_CLICK_INFO, mAdBean);
                getUserMessage(mAdBean == null ? false : ("Y".equals(mAdBean.getNew_device_flg())));
            }
        });


//        OpenInstall.getWakeUp(getIntent(), wakeUpAdapter);
        HnAppConfigUtil.getConfig();
        HnAppConfigUtil.getUploadConfig();

        checkPermission();
//        LruCacheUtil.INSTANCE.init(this);
    }

    /**
     * 协议弹窗
     */
    private void showPrivateRuleDialog() {
        HnPrivateRuleDialog.newInstance().setOnClickDialogListener(new HnPrivateRuleDialog.OnClickDialogListener() {
            @Override
            public void sureClick() {
                HnPrefUtils.setBoolean(HnConstants.Setting.FIRST_AGREE_RULE, true);
                UMConfigure.submitPolicyGrantResult(getApplicationContext(), true);
                // Start game shield after first-run consent. Its verification page
                // is managed by the SDK independently of the remote API client.
                if (NetGuardInitializer.isEnabled()) {
                    NetGuardInitializer.initializeAsync(null);
                }
                ((HnApplication) getApplication()).initImAndOpenInstall();
                ((HnApplication) getApplication()).initOkGo();

                InitMiitTask.initSmSdk();
                InitUMTask.initUM();
                VivoNotifyUtils.reportClick(HnSplashActivity.this, VivoNotifyUtils.EVENT_ACTIVATION); //上报vivo事件
                InitBuglyTask.initBugly();
                InitPushTask.initPushAndOnePass();

                init();
            }

            @Override
            public void cancelClick() {
 /*               CommDialog.newInstance(HnSplashActivity.this).setClickListen(new CommDialog.TwoSelDialog() {
                    @Override
                    public void leftClick() {
                        finish();
                    }

                    @Override
                    public void rightClick() {
                        showPrivateRuleDialog();
                    }
                }).setContent(HnUiUtils.getString(R.string.private_rule_not_agree))
                        .setLeftText(HnUiUtils.getString(R.string.agree_not_again))
                        .setCanceledOnOutside(false)
                        .setRightText(HnUiUtils.getString(R.string.look_rule)).showDialog();*/

                HnWarmPromptDialog.newInstance().setOnClickDialogListener(new HnWarmPromptDialog.OnClickDialogListener() {
                    @Override
                    public void sureClick() {
                        showPrivateRuleDialog();
                    }

                    @Override
                    public void cancelClick() {
                        finish();
                    }
                }).show(getSupportFragmentManager(), "");
            }
        }).show(getSupportFragmentManager(), "");
    }

    @Override
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        // 此处要调用，否则App在后台运行时，会无法截获
//        OpenInstall.getWakeUp(intent, wakeUpAdapter);
    }

    AppWakeUpAdapter wakeUpAdapter = new AppWakeUpAdapter() {
        @Override
        public void onWakeUp(AppData appData) {
            try {
                //获取渠道数据
                String channelCode = appData.getChannel();
                //获取绑定数据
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

    /**
     *
     */
    private void goToMainAct(boolean havaPermission) {
        if (Environment.getExternalStorageState().equals(Environment.MEDIA_MOUNTED)) {
            havaPermission = true;
        }
        if (!HnUtils.checkConnectionOk(this)) {//无网络
            if (TextUtils.isEmpty(HnPrefUtils.getString(HnConstants.Setting.ADVERTISING_ID, ""))
                    || TextUtils.isEmpty(HnPrefUtils.getString(HnConstants.Setting.ADVERTISING_PATH, ""))) {
                toLoginActivity(false);
            } else {
                playAdvertising(HnPrefUtils.getInt(HnConstants.Setting.ADVERTISING_TIME, 5),
                        HnPrefUtils.getString(HnConstants.Setting.ADVERTISING_PATH, ""),
                        HnPrefUtils.getString(HnConstants.Setting.ADVERTISING_TYPE, ""));
            }
        } else {//有网络
            getAdvertisingMsg(havaPermission);
        }
    }

    private void playAdvertising(int time, String pathUrl, String type) {
        if (isFinishing()) return;
//        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.M) {
//            if (NetConstant.SERVER_IS_TEST){
//                HnToastUtils.showBottomToast("6.0以下不播放广告");
//            }
//            getUserMessage(mAdBean==null?false:("Y".equals(mAdBean.getNew_device_flg())));
//            return;
//        }
        if (time <= 1) time = 5;
        try {
            if ("video".equals(type)) {
                mVideoView.setVisibility(View.VISIBLE);
                startPlay(pathUrl);
            } else {
                mIvImg.setVisibility(View.VISIBLE);
                Glide.with(this)
                        .load(pathUrl)
                        .into(mIvImg);
            }
        } catch (Exception e) {
        }
        startCountDown(time);
    }

    private void getUserMessage(boolean isNewUser) {
        if (isFinishing()) return;
        String keyId = HnPrefUtils.getString(NetConstant.User.KEY_ID, "");
        String uid = HnPrefUtils.getString(NetConstant.User.UID, "");
        if (!TextUtils.isEmpty(keyId) && !TextUtils.isEmpty(uid)) {
            HnUserControl.getInstance().getProfile(new HnUserControl.OnUserInfoListener() {
                @Override
                public void onSuccess(String uid, HnLoginModel model, String response) {
                    if (isFinishing()) return;
                    loginTcIm(isNewUser);
                }

                @Override
                public void onError(int errCode, String msg) {
                    if (isFinishing()) return;
                    toLoginActivity(isNewUser);
                }
            });
        } else {
            toLoginActivity(isNewUser);
        }
    }

    /**
     * 登录腾讯云IM
     */
    private void loginTcIm(boolean isNewUser) {
        if (HnUserControl.getInstance().getUserInfo() == null || HnUserControl.getInstance().getUserInfo().getTim() == null || TextUtils.isEmpty(HnUserControl.getInstance().getUserInfo().getTim().getSign())) {
            toLoginActivity(isNewUser);
            return;
        }
        MobclickAgent.onProfileSignIn(HnUserControl.getInstance().getUserInfo().getUser_id());
        if (0 == HnUserControl.getInstance().getUserSex()) {
            HnFirstEditMessageActivity.luncher(this, false);
        } else {
            openActivity(HnMainActivity.class);
        }
        mLlSkip.setEnabled(true);
        mViewClick.setEnabled(true);
        overridePendingTransition(R.anim.anim_no, R.anim.anim_no);
        finish();

    }

    /**
     * 进入登录或引导页
     */
    private void toLoginActivity(boolean isNerUser) {
        //如果用户是第一次使用
 /*   boolean isFirstUse = HnPrefUtils.getBoolean(HnConstants.Setting.SPLASH_FIRST_USE, true);
      if (isFirstUse) {
            //引导界面
            openActivity(HnGuideActivity.class);
        } else {
        //进入登录界面
      }
*/

        openActivity(HnLoginActivity.class);

        mLlSkip.setEnabled(true);
        mViewClick.setEnabled(true);
        overridePendingTransition(R.anim.anim_no, R.anim.anim_no);
        finish();
    }


    /**
     * 根据传入的类(class)打开指定的activity
     *
     * @param pClass
     */
    public void openActivity(Class<?> pClass) {
        Intent itent = new Intent();
        itent.setClass(this, pClass);
        startActivity(itent);
    }

    @SuppressLint("CheckResult")
    private void checkPermission() {
        goToMainAct(false);

    /*    if(HnBaseApplication.APP_CNANNEL_VIVO.equals(HnUiUtils.getAppMetaData())){
            goToMainAct(false);
            return;
        }

        if (HnPrefUtils.getBoolean(HnConstants.Setting.Have_Agree_Get_IMEI, false)) {
            goToMainAct(false);
            return;
        }

        if (!Hawk.contains(HnConstants.Setting.Have_Agree_Get_IMEI_Time) ||
                HnDateUtils.getDiffDay(Hawk.get(HnConstants.Setting.Have_Agree_Get_IMEI_Time),
                        HnDateUtils.dateFormat(System.currentTimeMillis() / 1000 + "", "yyyy-MM-dd HH:mm:ss")) > 2) {
            Hawk.put(HnConstants.Setting.Have_Agree_Get_IMEI_Time, HnDateUtils.dateFormat(System.currentTimeMillis() / 1000 + "", "yyyy-MM-dd HH:mm:ss"));
            new RxPermissions(this).request(Permission.READ_PHONE_STATE) //,Permission.READ_EXTERNAL_STORAGE,Permission.WRITE_EXTERNAL_STORAGE
                    .subscribe(new Consumer<Boolean>() {
                        @Override
                        public void accept(@NonNull Boolean granted) throws Exception {
                            if (isFinishing()) return;
                            if (granted) {
                                HnPrefUtils.setBoolean(HnConstants.Setting.Have_Agree_Get_IMEI, true);
                            } else {
                                HnPrefUtils.removeValue(HnConstants.Setting.Have_Agree_Get_IMEI);
                            }
                            goToMainAct(false);
                        }
                    });
        } else {
            goToMainAct(false);
        }*/

    }

    @Override
    protected void onPause() {
        super.onPause();
        stopPlay();
    }

    @Override
    protected void onStop() {
        super.onStop();
        stopPlay();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (initKiwi != null) {
            initKiwi.dispose();
        }
        if (fetchTimestampTask != null && fetchTimestampTask.getStatus() == AsyncTask.Status.RUNNING) {
            fetchTimestampTask.cancel(true);
        }
        stopPlay();
        if (mVideoView != null) {
            mVideoView = null;
        }
        if (mCountDownTimer != null) {
            mCountDownTimer.cancel();
            mCountDownTimer = null;
        }
        if (mAdBean != null) {
            mAdBean = null;
        }
    }

    @Override
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        if ((keyCode == KeyEvent.KEYCODE_BACK)) {
            return false;
        } else {
            return super.onKeyDown(keyCode, event);
        }
    }


    /**
     * 初始化播放器
     */
    private void initPalyer() {
        //设置显示模式
        mVideoView.setDisplayAspectRatio(PLVideoView.ASPECT_RATIO_PAVED_PARENT);
        AVOptions options = new AVOptions();
        options.setInteger(AVOptions.KEY_LIVE_STREAMING, 0);
        options.setInteger(AVOptions.KEY_PREPARE_TIMEOUT, 10 * 1000);
        options.setInteger(AVOptions.KEY_MEDIACODEC, AVOptions.MEDIA_CODEC_SW_DECODE);//采用软解码
        options.setInteger(AVOptions.KEY_MAX_CACHE_BUFFER_DURATION, 4000);
        // 快开模式，启用后会加快该播放器实例再次打开相同协议的视频流的速度
        options.setInteger(AVOptions.KEY_FAST_OPEN, 1);
        options.setInteger(AVOptions.KEY_PREFER_FORMAT, 2);
        mVideoView.setAVOptions(options);
        mVideoView.setLooping(false);
    }

    private void startPlay(String mPlayUrl) {
        if (!TextUtils.isEmpty(mPlayUrl) && mVideoView != null) {
            mVideoView.setVideoPath(mPlayUrl);
            mVideoView.start();
        }
    }

    protected void stopPlay() {
        try {
            if (mVideoView != null) {
                mVideoView.pause();
                mVideoView.stopPlayback();
            }
        } catch (Exception e) {
        } catch (Error er) {
        }
    }


    private void startCountDown(int time) {
        if (mCountDownTimer != null) {
            mCountDownTimer.cancel();
            mCountDownTimer = null;
        }
        mLlSkip.setVisibility(View.VISIBLE);
        mCountDownTimer = new CountDownTimer(time * 1000, 1000) {
            public void onTick(long millisUntilFinished) {
                if (mTvCountDown != null) {
                    mTvCountDown.setText((millisUntilFinished / 1000 + 1) + " 跳过");
                }
            }

            public void onFinish() {
                getUserMessage(mAdBean == null ? false : ("Y".equals(mAdBean.getNew_device_flg())));
            }
        };
        mCountDownTimer.start();
    }

    private void getAdvertisingMsg(final boolean havaPermission) {

        OkGo.<HnAdvertisingModel>post(NetConstant.setHttpUrl(HnUrl.USER_APP_STARTAD))
                .retryCount(0)
                .execute(new JsonCallback<HnAdvertisingModel>() {
                    @Override
                    public void onRequestSuccess(HnAdvertisingModel model, String response) {
                        mAdBean = model.getD();
                        if (havaPermission && model.getD() != null
                                && !TextUtils.isEmpty(model.getD().getStart_ad_id())
                                && !"0".equals(model.getD().getStart_ad_id())
                                && !TextUtils.isEmpty(model.getD().getStart_ad_source())) {

                            if (!"video".equals(model.getD().getStart_ad_source_category())) {
                                playAdvertising(mAdBean.getDuration(), mAdBean.getStart_ad_source(), mAdBean.getStart_ad_source_category());
                            } else if (TextUtils.isEmpty(HnPrefUtils.getString(HnConstants.Setting.ADVERTISING_ID, ""))
                                    || TextUtils.isEmpty(HnPrefUtils.getString(HnConstants.Setting.ADVERTISING_PATH, ""))) {
                                getUserMessage(mAdBean == null ? false : ("Y".equals(mAdBean.getNew_device_flg())));
                            } else {
                                playAdvertising(HnPrefUtils.getInt(HnConstants.Setting.ADVERTISING_TIME, 5),
                                        HnPrefUtils.getString(HnConstants.Setting.ADVERTISING_PATH, ""),
                                        HnPrefUtils.getString(HnConstants.Setting.ADVERTISING_TYPE, ""));
                            }
                            if (!model.getD().getStart_ad_id().equals(HnPrefUtils.getString(HnConstants.Setting.ADVERTISING_ID, ""))) {
                                HnPrefUtils.setString(HnConstants.Setting.ADVERTISING_ID, model.getD().getStart_ad_id());
                                HnPrefUtils.setString(HnConstants.Setting.ADVERTISING_TYPE, model.getD().getStart_ad_source_category());
                                HnPrefUtils.setInt(HnConstants.Setting.ADVERTISING_TIME, model.getD().getDuration());
                                HnPrefUtils.setString(HnConstants.Setting.ADVERTISING_PATH, model.getD().getStart_ad_source());

                                Intent intent = new Intent(HnSplashActivity.this, HnAdverIntentService.class);
                                intent.putExtra("url", model.getD().getStart_ad_source());
                                intent.putExtra("id", model.getD().getStart_ad_id());
                                try {
                                    startService(intent);
                                }catch (Exception e){
                                }
                            }
                        } else if (model.getD() != null
                                && !TextUtils.isEmpty(model.getD().getStart_ad_id())
                                && !"0".equals(model.getD().getStart_ad_id())
                                && !TextUtils.isEmpty(model.getD().getStart_ad_source())) {
                            playAdvertising(mAdBean.getDuration(), mAdBean.getStart_ad_source(), mAdBean.getStart_ad_source_category());
                            if (!model.getD().getStart_ad_id().equals(HnPrefUtils.getString(HnConstants.Setting.ADVERTISING_ID, ""))) {
                                HnPrefUtils.setString(HnConstants.Setting.ADVERTISING_ID, model.getD().getStart_ad_id());
                                HnPrefUtils.setString(HnConstants.Setting.ADVERTISING_TYPE, model.getD().getStart_ad_source_category());
                                HnPrefUtils.setInt(HnConstants.Setting.ADVERTISING_TIME, model.getD().getDuration());
                                HnPrefUtils.setString(HnConstants.Setting.ADVERTISING_PATH, model.getD().getStart_ad_source());
                            }
                        } else {
                            HnConstants.clearAdvertisiData();
                            getUserMessage(mAdBean == null ? false : ("Y".equals(mAdBean.getNew_device_flg())));
                        }
                    }

                    @Override
                    public void onRequestFailure(int code, String msg) {
                        HnConstants.clearAdvertisiData();
                        getUserMessage(false);
                    }
                });
    }
}
