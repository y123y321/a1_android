package com.yuyin.live.room.activity;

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
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.hn.library.config.HnConstants;
import com.hn.library.manager.HnAppManager;
import com.hn.library.statusbar.StatusBarCompat;
import com.hn.library.utils.HnDimenUtil;
import com.hn.library.utils.HnSystemUtils;
import com.hn.library.utils.ViewColor;
import com.hn.library.view.group.ShadowLayout;
import com.orhanobut.hawk.Hawk;
import com.yuyin.live.R;


/**
 */
public class HnRoomInviteDialogActivity extends AppCompatActivity implements View.OnClickListener {
    public static final String INVITE_TYPE_LIVE_ROOM = "live_room";

    private TextView mTvTime, mTvName,mTvAgree;
    private ShadowLayout mLlBg;
    private CountDownTimer mCountDownTimer;
    public static boolean isShowActivity = false;

    private String mTeamId = "";
    private String mUserName = "";
    private String mMsg = "";
    private String mRoomId = "";
    private String mUserNickName = "";
    private String mUserId = "";
    private String mType = "";

    public static void luncher(Activity activity, String teamId, String userName) {
        if (Hawk.get(HnConstants.Setting.IS_ON_LIVE,false)){
            return;
        }
        activity.startActivity(new Intent(activity, HnRoomInviteDialogActivity.class)
                .putExtra("teamId", teamId).putExtra("userName", userName));
    }

    public static void luncher(Activity activity,String type,String msg,String roomId,String userId,String userNickName){
        if (Hawk.get(HnConstants.Setting.IS_ON_LIVE,false)){
            return;
        }
        activity.startActivity(new Intent(activity, HnRoomInviteDialogActivity.class)
                .putExtra("msg", msg)
                .putExtra("roomId", roomId)
                .putExtra("userNickName",userNickName)
                .putExtra("userId", userId)
                .putExtra(INVITE_TYPE_LIVE_ROOM,type));
    }

    private void initData(Intent intent){
        mTeamId = intent.getStringExtra("teamId");
        mUserName = intent.getStringExtra("userName");
        mMsg = intent.getStringExtra("msg");
        mRoomId = intent.getStringExtra("roomId");
        mUserNickName = intent.getStringExtra("userNickName");
        mUserId = intent.getStringExtra("userId");
        mType = intent.getStringExtra(INVITE_TYPE_LIVE_ROOM);
    }

    @Override
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);

        initData(intent);
        initView();
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        isShowActivity = true;
        setContentView(R.layout.activity_song_invite_dialog);
        HnAppManager.getInstance().addActivity(this);
        StatusBarCompat.translucentStatusBar(this, true);
        View mViewTop = findViewById(R.id.mViewTop);
        addLinearStatusBar(mViewTop);
        mLlBg = findViewById(R.id.mLlBg);

        mTvTime = findViewById(R.id.mTvTime);
        mTvName = findViewById(R.id.mTvName);
        mTvAgree = findViewById(R.id.mTvAgree);
        findViewById(R.id.mTvRefuse).setOnClickListener(this);
        mTvAgree.setOnClickListener(this);

        initData(getIntent());
        initView();

        startCountDown(10);

    }

    private void initView(){
        if (TextUtils.isEmpty(mType)){
            mTvName.setText("【" + mUserName + "】邀请你加入抢唱房组队");
            mTvAgree.setText("同意");
        }else {
            mTvName.setText(mMsg);
            mTvAgree.setText("进入");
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


    @Override
    protected void onDestroy() {
        super.onDestroy();
        isShowActivity = false;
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
                startAnim();
                break;
            case R.id.mTvAgree:
                if (TextUtils.isEmpty(mType)){
                    if (TextUtils.isEmpty(mRoomId)) return;
                }else {
                    if (TextUtils.isEmpty(mRoomId)) return;
                    HnRoomEnterActivity.luncher(this, mRoomId, false, "",mUserId);
                }
                break;

        }
    }


    private void startCountDown(long time) {
        stopCountDown();
        mCountDownTimer = new CountDownTimer(time * 1000, 1000) {
            public void onTick(long millisUntilFinished) {
                if (mTvTime != null) {
                    mTvTime.setText((millisUntilFinished / 1000)+1 + "s后过期");
                }
            }

            public void onFinish() {
                if (isFinishing()) return;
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

        public AnimEndListener(boolean isAccpet) {
        }

        @Override
        public void onAnimationEnd(Animator animation) {
            super.onAnimationEnd(animation);
            //因为不停的add 导致子view数量只增不减,所以在view动画结束后remove掉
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