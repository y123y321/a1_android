package com.yuyin.live.ui.heartbeat.activity;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.PointF;
import android.os.Bundle;
import android.os.Vibrator;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.KeyEvent;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.google.gson.Gson;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.config.HnConstants;
import com.hn.library.dialog.CommDialog;
import com.hn.library.manager.HnAppManager;
import com.hn.library.statusbar.StatusBarCompat;
import com.hn.library.utils.HnDimenUtil;
import com.hn.library.utils.HnPrefUtils;
import com.hn.library.utils.HnSystemUtils;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnColorfulNicknameUtil;
import com.hn.library.utils.ViewColor;
import com.orhanobut.hawk.Hawk;
import com.reslibrarytwo.event.EventBusBean;
import com.reslibrarytwo.model.HnHeartbeatConfigModel;
import com.reslibrarytwo.model.HnSkillOrderCenterModel;
import com.yuyin.live.R;
import com.yuyin.live.biz.HnHeartBeatCallBiz;
import com.hn.library.ext.ExtKt;
import com.hn.library.ext.RxJavaExtKt;
import com.hn.library.ext.StringExtKt;
import com.yuyin.live.ui.heartbeat.activity.HnHeartbeatCallVoiceActivity;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.concurrent.TimeUnit;

import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/**
 * 心动信号抢单弹窗
 */

public class HnHearBeatHintEarCallActivity extends AppCompatActivity implements View.OnClickListener, BaseRequestStateListener {
    private TextView tvOrderAccompanyType, mTvUserName;
    private RelativeLayout mLlBg;

    private HnHeartBeatCallBiz mBiz;

    private HnSkillOrderCenterModel.DBean.ListBean model;
    private HnHeartbeatConfigModel config = null;


    public static boolean isShowActivity = false;
    private Vibrator mVibrator;
    private Disposable disposable;
    private Gson mGson;

    //默认自动退出弹窗
    private long mDefFinishTime = 10L;
    private TextView mTvAgree;

    public static void luncher(Activity activity, HnSkillOrderCenterModel.DBean.ListBean model) {
        if (model == null || System.currentTimeMillis() / 1000 > model.getCountdown()) return;
        activity.startActivity(new Intent(activity, HnHearBeatHintEarCallActivity.class)
                .putExtra("model", model)
        );
    }

    @Override
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }
        isShowActivity = true;
        setContentView(R.layout.activity_hear_beat_hint_ear_call);
        HnAppManager.getInstance().addActivity(this);
        StatusBarCompat.translucentStatusBar(this, true);
        View mViewTop = findViewById(R.id.mViewTop);
        addLinearStatusBar(mViewTop);

        mBiz = new HnHeartBeatCallBiz(this);
        mBiz.setListener(this);

        HnSkillOrderCenterModel.DBean.ListBean model = getIntent().getParcelableExtra("model");
        if (model == null || TextUtils.isEmpty(model.getRelease_order_id())) {
            finish();
            return;
        }

        mLlBg = findViewById(R.id.mLlBg);
        mTvAgree = findViewById(R.id.mTvAgree);
        mTvUserName = findViewById(R.id.mTvUserName);
        tvOrderAccompanyType = findViewById(R.id.tvOrderAccompanyType);

        ExtKt.onClick(findViewById(R.id.llSkillHintRoot), 1000, linearLayout -> {
//            HnToastUtils.showToastShort("请前往派单中心抢单");
            startAnim();
            return null;
        });

        mTvAgree.setOnClickListener(this);
        updateMsg(model);
        initVibrator();

        startCallCountDown();
    }

    private Disposable mCallCountDown = null;

    private void startCallCountDown() {
        if (mCallCountDown != null) {
            mCallCountDown.dispose();
        }
        mCallCountDown = Observable.interval(1, TimeUnit.SECONDS)
                .subscribeOn(Schedulers.io())
                .observeOn(AndroidSchedulers.mainThread())
                .subscribe(new Consumer<Long>() {
                    @Override
                    public void accept(Long aLong) throws Exception {
                        --mDefFinishTime;
                        if (mDefFinishTime <= 0) {
                            finish();
                        } else {
                            mTvAgree.setText(String.format("抢单%ds", mDefFinishTime));
                        }
                    }
                });
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (mCallCountDown != null) {
            mCallCountDown.dispose();
            mCallCountDown = null;
        }
//        HnToastUtils.showToastShort("请前往派单中心抢单");
    }

    private void updateMsg(HnSkillOrderCenterModel.DBean.ListBean bean) {
        if (bean == null) {
            model = null;
            finish();
            return;
        }
        model = bean;

        String nickname = bean.getUser_nickname() == null ? "" : bean.getUser_nickname();
        String text = nickname + "下了一单心动的信号，赶紧抢单吧～";
        SpannableStringBuilder builder = new SpannableStringBuilder(text);
        ForegroundColorSpan redSpan = new ForegroundColorSpan(Color.parseColor("#FFFD6F9C"));
        builder.setSpan(redSpan, 0, nickname.length(), Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
        mTvUserName.setText(HnColorfulNicknameUtil.applyNickname(
                builder, 0, nickname.length(), bean.getUser_colorful_nickname()));

        tvOrderAccompanyType.setText(String.format("（此订单为%s）", bean.getSkill_name()));
        startCountDown(bean.getCountdown());
    }

    private void initVibrator() {
        try {
            if (mVibrator == null) {
                mVibrator = (Vibrator) this.getSystemService(this.VIBRATOR_SERVICE);
            }
            mVibrator.vibrate(300);
        } catch (Exception e) {

        }
    }

    public int addLinearStatusBar(View mStatusBarView) {
        if (mStatusBarView == null) return 0;
        int screenWidth = getResources().getDisplayMetrics().widthPixels;
        int statusBarHeight = ViewColor.getStatusBarHeight(this);
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(screenWidth, statusBarHeight);
        mStatusBarView.setLayoutParams(params);
        mStatusBarView.requestLayout();
        return statusBarHeight;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void newSkillOrder(EventBusBean event) {
        if (HnConstants.RoomImMsg.Match_Technician_Voice_Calls.equals(event.getType())) {
            if (mGson == null) {
                mGson = new Gson();
            }
            try {
                HnSkillOrderCenterModel.DBean.ListBean model = mGson.fromJson(new JSONObject(event.getObj().toString()).getJSONObject("data").toString(), HnSkillOrderCenterModel.DBean.ListBean.class);
                if (model != null) {
                    updateMsg(model);
                    initVibrator();
                }
            } catch (JSONException ignored) {
            }
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        isShowActivity = true;
    }

    @Override
    protected void onPause() {
        super.onPause();
        if (isFinishing()) {
            EventBus.getDefault().unregister(this);
            stopCountDown();
            HnAppManager.getInstance().finishActivity(this);
        }
        isShowActivity = false;
        if (mVibrator != null) {
            mVibrator.cancel();
        }
    }

    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.mTvAgree:
                if (model == null) return;
                if (HnPrefUtils.getBoolean(HnConstants.Setting.IS_IN_CALL_VOICE, false)) {
                    HnToastUtils.showCenterToast("当前正在通话中，结束通话再来吧");
                    return;
                }

                if (Hawk.contains(HnConstants.Setting.ROOM_FLOAT_SERVICE_BEAN)) {
                    CommDialog.newInstance(this).setClickListen(new CommDialog.TwoSelDialog() {
                        @Override
                        public void leftClick() {

                        }

                        @Override
                        public void rightClick() {
                            //退出房间
                            EventBus.getDefault().post(new EventBusBean(0, HnConstants.RoomImMsg.LEAVE_ROOM, null));
                            mBiz.acceptOrder(model.getRelease_order_id());
                        }
                    }).setCanceledOnOutside(false)
                            .setContent("是否离开房间")
                            .setLeftText("否")
                            .setRightText("是")
                            .showDialog();
                    return;
                }
                mBiz.acceptOrder(model.getRelease_order_id());
                break;
        }
    }

    @Override
    public void requesting() {
    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (isFinishing() || mBiz == null) return;
        if (mBiz.HEARTBEAT_ACCEPT_ORDER.equals(type)) {
            HnToastUtils.showToastShort("抢单成功");
            if (obj instanceof HnHeartbeatConfigModel)
                config = (HnHeartbeatConfigModel) obj;
            startAnim(true);
        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (isFinishing() || mBiz == null) return;
        if (mBiz.HEARTBEAT_ACCEPT_ORDER.equals(type)) {
            if (msg != null) {
                StringExtKt.toast(msg);
            }
            startAnim();
        }
    }

    private void startCountDown(long time) {
        stopCountDown();
        long total_time = time - (System.currentTimeMillis() / 1000);
        if (total_time > 0) {
            disposable = RxJavaExtKt.startCountDown(0, total_time, new Function1<Long, Unit>() {
                @Override
                public Unit invoke(Long aLong) {

                    return null;
                }
            }, new Function0<Unit>() {
                @Override
                public Unit invoke() {
                    if (isFinishing()) {
                        return null;
                    }
                    HnToastUtils.showToastShort("抢单超时，该订单已失效");
                    startAnim();
                    return null;
                }
            }, TimeUnit.SECONDS);
        } else {
            if (!isFinishing()) {
                finish();
            }
        }
    }

    private void stopCountDown() {
        if (disposable != null) {
            disposable.dispose();
        }
    }

    private void startAnim() {
        startAnim(false);
    }

    private void startAnim(boolean isAccpet) {
        Animator set = getAnimator(mLlBg);
        set.addListener(new AnimEndListener());
        set.start();
    }

    private Animator getAnimator(View target) {
        ValueAnimator bezierValueAnimator = getBezierValueAnimator(target);
        AnimatorSet set = new AnimatorSet();
        set.playTogether(getExitAnimator(target), bezierValueAnimator);
        set.setInterpolator(new AccelerateDecelerateInterpolator());
        set.setTarget(target);
        return set;
    }

    private AnimatorSet getExitAnimator(final View target) {
        ObjectAnimator alpha = ObjectAnimator.ofFloat(target, View.ALPHA, 1f, 0.1f);
        ObjectAnimator scaleX = ObjectAnimator.ofFloat(target, View.SCALE_X, 1f, 0.1f);
        ObjectAnimator scaleY = ObjectAnimator.ofFloat(target, View.SCALE_Y, 1f, 0.1f);
        AnimatorSet enterSmall = new AnimatorSet();
        enterSmall.playTogether(alpha, scaleX, scaleY);
        enterSmall.setDuration(500);
        enterSmall.setInterpolator(new DecelerateInterpolator());
        enterSmall.setTarget(target);
        return enterSmall;
    }


    private ValueAnimator getBezierValueAnimator(View target) {
        //这里最好画个图 理解一下 传入了起点 和 终点
        ValueAnimator animator = ValueAnimator.ofObject(new BezEvaluator(),
                new PointF(mLlBg.getX(), mLlBg.getY()),
                new PointF(mLlBg.getX(),
                        HnSystemUtils.getScreenH(this) - HnDimenUtil.dp2px(this, 80)));
        animator.addUpdateListener(new BezierListenr(target));
        animator.setTarget(target);
        animator.setDuration(800);

        return animator;
    }

    private class BezierListenr implements ValueAnimator.AnimatorUpdateListener {

        private View target;

        public BezierListenr(View target) {
            this.target = target;
        }

        @Override
        public void onAnimationUpdate(ValueAnimator animation) {
            //这里获取到贝塞尔曲线计算出来的的x y值 赋值给view 这样就能让爱心随着曲线走啦
            PointF pointF = (PointF) animation.getAnimatedValue();
            target.setX(pointF.x);
            target.setY(pointF.y);
//            // 这里顺便做一个alpha动画
//            target.setAlpha(1 - animation.getAnimatedFraction());
        }

    }

    private class AnimEndListener extends AnimatorListenerAdapter {

        @Override
        public void onAnimationEnd(Animator animation) {
            super.onAnimationEnd(animation);
            //因为不停的add 导致子view数量只增不减,所以在view动画结束后remove掉

            //todo:抢单成功跳转通话连接动效，连接成功后进入通话流程
            if (config != null) {
                HnHeartbeatCallVoiceActivity.launch(HnHearBeatHintEarCallActivity.this, config.getD(), model);
            }
            finish();
        }

        @Override
        public void onAnimationStart(Animator animation) {
            super.onAnimationStart(animation);

        }

        @Override
        public void onAnimationCancel(Animator animation) {
            super.onAnimationCancel(animation);

            finish();
        }

    }

    class BezEvaluator implements TypeEvaluator<PointF> {
        public BezEvaluator() {
        }

        @Override
        public PointF evaluate(float time, PointF startValue,
                               PointF endValue) {
            PointF point = new PointF();//结果
            float oneMiunsT = 1 - time;
            //三阶贝塞尔曲线
            point.x = startValue.x * oneMiunsT * oneMiunsT * oneMiunsT + 3 * endValue.x * time * oneMiunsT * oneMiunsT +
                    3 * endValue.x * time * time * oneMiunsT + endValue.x * time * time * time;
            point.y = startValue.y * oneMiunsT * oneMiunsT * oneMiunsT + 3 * endValue.y * time * oneMiunsT * oneMiunsT +
                    3 * endValue.y * time * time * oneMiunsT + endValue.y * time * time * time;
            return point;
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
}
