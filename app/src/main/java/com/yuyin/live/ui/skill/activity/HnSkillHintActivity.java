package com.yuyin.live.ui.skill.activity;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Intent;
import android.graphics.PointF;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.Vibrator;

import androidx.appcompat.app.AppCompatActivity;

import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.config.HnSkillConstans;
import com.hn.library.control.HnAppConfigUtil;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.fresco.FrescoImageView;
import com.hn.library.manager.HnAppManager;
import com.hn.library.statusbar.StatusBarCompat;
import com.hn.library.utils.HnDimenUtil;
import com.hn.library.utils.HnSystemUtils;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUtils;
import com.hn.library.utils.ViewColor;
import com.rance.chatui.enity.IMMessageImpl;
import com.reslibrarytwo.bean.HnChatFriendMsgBean;
import com.reslibrarytwo.event.EventBusBean;
import com.yuyin.live.R;
import com.yuyin.live.ui.chat.activity.HnChatActivity;
import com.yuyin.live.biz.HnSkillBiz;
import com.hn.library.ext.ExtKt;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/**
 */

public class HnSkillHintActivity extends AppCompatActivity implements View.OnClickListener, BaseRequestStateListener {
    private TextView mTvSkillName, mTvDot, mTvNum, mTvAgree, tvOrderAccompanyType;
    private FrescoImageView ivUserHeader;
    private RelativeLayout mLlBg;
    private HnSkillBiz mSkillBiz;
    private IMMessageImpl info;
    private CountDownTimer mCountDownTimer;
    private String mMsgId;
    public static boolean isShowActivity = false;
    public static String mOrderId = "";
    private Vibrator mVibrator;

    public static void luncher(Activity activity, IMMessageImpl info, String msgId) {
        if (info == null || info.getOrder() == null)
            return;
        if (((System.currentTimeMillis() / 1000) - info.getTime() + 10) > info.getOrder().getOrder_count_down_duration())
            return;
        activity.startActivity(new Intent(activity, HnSkillHintActivity.class)
                .putExtra("info", info).putExtra("msgId", msgId));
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
        setContentView(R.layout.activity_skill_hint);
        HnAppManager.getInstance().addActivity(this);
        StatusBarCompat.translucentStatusBar(this, true);
        View mViewTop = findViewById(R.id.mViewTop);
        addLinearStatusBar(mViewTop);

        mSkillBiz = new HnSkillBiz(this);
        mSkillBiz.setListener(this);
        info = (IMMessageImpl) getIntent().getSerializableExtra("info");
        mMsgId = getIntent().getStringExtra("msgId");

        if (info == null || info.getOrder() == null || TextUtils.isEmpty(info.getOrder().getOrder_id())) {
            finish();
            return;
        }

        if (info.getOrder() != null) {
            mOrderId = info.getOrder().getOrder_id();
        }
        mTvSkillName = findViewById(R.id.mTvSkillName);
        mLlBg = findViewById(R.id.mLlBg);
        mTvDot = findViewById(R.id.mTvDot);
        mTvNum = findViewById(R.id.mTvNum);
        mTvAgree = findViewById(R.id.mTvAgree);
        ivUserHeader = findViewById(R.id.ivUserHeader);
        TextView mTvDotName = findViewById(R.id.mTvDotName);
        tvOrderAccompanyType = findViewById(R.id.tvOrderAccompanyType);
        mTvDotName.setText(HnAppConfigUtil.getCoinName());
        ExtKt.onClick(findViewById(R.id.llSkillHintRoot), 500, linearLayout -> {
            HnToastUtils.showToastShort("请前往接单记录接单");
            startAnim();
            return null;
        });

        mTvAgree.setOnClickListener(this);

        mTvSkillName.setText(info.getOrder().getSkill_name());
        mTvDot.setText( HnUtils.setTwoPoint(info.getOrder().getOrder_single_coin()));
        mTvNum.setText(info.getOrder().getOrder_skill_unit());
        tvOrderAccompanyType.setText(info.getOrder().getOrder_accompany_type());
        startCountDown(info.getOrder().getOrder_count_down_duration());
        if (info.getFromUser() != null) {
            FrescoExtKt.setControllerDefUrlNoPlace(ivUserHeader, info.getFromUser().getUser_avatar());
        }
        try {
            mVibrator = (Vibrator) this.getSystemService(this.VIBRATOR_SERVICE);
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
        if (HnSkillConstans.EventBus_ChatHintDialogShow.equals(event.getType())) {
            startAnim();
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        isShowActivity = false;
        mOrderId = "";
        EventBus.getDefault().unregister(this);
        stopCountDown();
        HnAppManager.getInstance().finishActivity(this);
    }

    @Override
    protected void onResume() {
        super.onResume();
        isShowActivity = true;
    }

    @Override
    protected void onPause() {
        super.onPause();
        isShowActivity = false;
        if (mVibrator != null) mVibrator.cancel();
    }

    @Override
    protected void onStop() {
        super.onStop();
        isShowActivity = false;
    }

    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.mTvRefuse:
                if (info == null) return;
//                mSkillBiz.getOrderRefuse(info.getOrder().getOrder_id());
                break;
            case R.id.mTvAgree:
                if (info == null) return;
                mSkillBiz.getOrderAccept(info.getOrder().getOrder_id());
                break;
            case R.id.mIvClose:
                HnToastUtils.showToastShort("请前往接单记录接单");
                startAnim();
                break;
        }
    }

    @Override
    public void requesting() {

    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (isFinishing() || mSkillBiz == null) return;
        if (mSkillBiz.OrderAccept.equals(type)) {
            HnToastUtils.showToastShort("接单成功");
            changeMsgState(false, true);
            startAnim(true);
        } else if (mSkillBiz.OrderRefuse.equals(type)) {
            changeMsgState(false, false);
            HnToastUtils.showToastShort("拒绝成功");
            startAnim();
        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (isFinishing() || mSkillBiz == null) return;
        if (mSkillBiz.OrderAccept.equals(type)) {
            HnToastUtils.showToastShort("接单失败，请前往接单记录接单");
            startAnim();
        } else if (mSkillBiz.OrderRefuse.equals(type)) {
            HnToastUtils.showToastShort("拒绝订单失败，请前往接单记录拒绝该订单");
            startAnim();
        }
    }

    private void startCountDown(long time) {
        stopCountDown();
        mCountDownTimer = new CountDownTimer(time * 1000, 1000) {
            public void onTick(long millisUntilFinished) {
            }

            public void onFinish() {
                if (isFinishing()) return;
                HnToastUtils.showToastShort("接单超时，该订单已自动取消");
                startAnim();
            }
        };
        mCountDownTimer.start();
    }

    private void stopCountDown() {
        if (mCountDownTimer != null) {
            mCountDownTimer.cancel();
            mCountDownTimer = null;
        }
    }

    private void changeMsgState(boolean isAgain, boolean accept) {
//        msg.setCustomInt(accept ? HnSkillConstans.CHAT_OrderAcceptOrder : HnSkillConstans.CHAT_OrderRefuseOrder);
        EventBus.getDefault().post(new EventBusBean(0, HnSkillConstans.EventBus_ChatChangeState, mMsgId));
    }


    private void startAnim() {
        startAnim(false);
    }

    private void startAnim(boolean isAccpet) {
        Animator set = getAnimator(mLlBg);
        set.addListener(new AnimEndListener(isAccpet));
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
        private boolean isAccpet;

        public AnimEndListener(boolean isAccpet) {
            this.isAccpet = isAccpet;
        }

        @Override
        public void onAnimationEnd(Animator animation) {
            super.onAnimationEnd(animation);
            //因为不停的add 导致子view数量只增不减,所以在view动画结束后remove掉
            if (isAccpet) {
                if (info != null && info.getFromUser() != null) {
                    HnChatActivity.luncher(HnSkillHintActivity.this,
                            new HnChatFriendMsgBean(info.getFromUser().getUser_id(),
                                    info.getFromUser().getUser_avatar(),
                                    info.getFromUser().getUser_nickname()), false);
                }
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