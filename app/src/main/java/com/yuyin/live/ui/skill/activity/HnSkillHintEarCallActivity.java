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
import android.os.Vibrator;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.google.gson.Gson;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.config.HnConstants;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.fresco.FrescoImageView;
import com.hn.library.manager.HnAppManager;
import com.hn.library.statusbar.StatusBarCompat;
import com.hn.library.utils.HnDimenUtil;
import com.hn.library.utils.HnSystemUtils;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.ViewColor;
import com.hn.library.view.ExpandView;
import com.reslibrarytwo.event.EventBusBean;
import com.yuyin.live.R;
import com.yuyin.live.biz.HnSkillBiz;
import com.hn.library.ext.ExtKt;
import com.hn.library.ext.RxJavaExtKt;
import com.hn.library.ext.StringExtKt;
import com.reslibrarytwo.model.HnSkillOrderCenterModel;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.concurrent.TimeUnit;

import io.reactivex.disposables.Disposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/**
 * 抢单的消息
 */

public class HnSkillHintEarCallActivity extends AppCompatActivity implements View.OnClickListener, BaseRequestStateListener {
    private TextView mTvSkillName, mTvDot, mTvNum, mTvAgree, tvOrderAccompanyType, tvExpect;
    private ImageView  ivExpand;
    private FrescoImageView ivUserHeader;
    private ExpandView evExpect;
    private View view;
    private RelativeLayout mLlBg;
    private HnSkillBiz mSkillBiz;
    private HnSkillOrderCenterModel.DBean.ListBean model;
    public static boolean isShowActivity = false;
    public static String mOrderId = "";
    private Vibrator mVibrator;
    private Disposable disposable;
    private Gson mGson;

    public static void luncher(Activity activity, HnSkillOrderCenterModel.DBean.ListBean model) {
        if (model == null || System.currentTimeMillis() / 1000 > model.getCountdown()) return;
        activity.startActivity(
                new Intent(activity, HnSkillHintEarCallActivity.class)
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
        setContentView(R.layout.activity_skill_hint_ear_call);
        HnAppManager.getInstance().addActivity(this);
        StatusBarCompat.translucentStatusBar(this, true);
        View mViewTop = findViewById(R.id.mViewTop);
        addLinearStatusBar(mViewTop);

        mSkillBiz = new HnSkillBiz(this);
        mSkillBiz.setListener(this);
        HnSkillOrderCenterModel.DBean.ListBean model = getIntent().getParcelableExtra("model");
        if (model == null || TextUtils.isEmpty(model.getId())) {
            finish();
            return;
        }

        mTvSkillName = findViewById(R.id.mTvSkillName);
        mLlBg = findViewById(R.id.mLlBg);
        mTvDot = findViewById(R.id.mTvDot);
        mTvNum = findViewById(R.id.mTvNum);
        mTvAgree = findViewById(R.id.mTvAgree);
        ivUserHeader = findViewById(R.id.ivUserHeader);
        TextView mTvDotName = findViewById(R.id.mTvDotName);
        tvOrderAccompanyType = findViewById(R.id.tvOrderAccompanyType);
        evExpect = findViewById(R.id.evExpect);
        ivExpand = findViewById(R.id.ivExpand);
//        mTvDotName.setText(HnAppConfigUtil.getCoinName());
        mTvDotName.setText("");
        ExtKt.onClick(findViewById(R.id.llSkillHintRoot), 1000, linearLayout -> {
            HnToastUtils.showToastShort("请前往派单中心抢单");
            startAnim();
            return null;
        });
        mTvAgree.setOnClickListener(this);
        ivExpand.setOnClickListener(this);
        updateMsg(model);
        initVibrator();
        evExpect.setExpand(true);
        evExpect.collapse();
        ivExpand.setSelected(true);
    }

    private void changeExpandStatus() {
        if (evExpect.isExpand()) {
            //显示展开
            evExpect.collapse();
            ivExpand.setSelected(true);
        } else {
            //显示收起
            evExpect.expandWithBg();
            ivExpand.setSelected(false);
        }
    }

    private void updateMsg(HnSkillOrderCenterModel.DBean.ListBean bean) {
        if (bean == null) {
            model = null;
            finish();
            return;
        }
        if (view == null) {
            view = getLayoutInflater().inflate(R.layout.layout_skill_hint_ear_call_expand, null);
            tvExpect = view.findViewById(R.id.tvExpect);
            evExpect.setContentView(view);
        }
        model = bean;
        startCountDown(bean.getCountdown());
        mTvSkillName.setText(bean.getSkill_name() + "");
        mTvDot.setText(bean.getOrder_coin() + "");
        mTvNum.setText(bean.getSkill_unit() + "");
        tvOrderAccompanyType.setText(bean.getAccompany_type() + "");
        FrescoExtKt.setControllerDefUrlNoPlace( ivUserHeader, bean.getUser_avatar());
        if (TextUtils.isEmpty(bean.getWish_desc())) {
            tvExpect.setText("其它期望：无");
        } else {
            tvExpect.setText("其它期望：" + bean.getWish_desc() + "");
        }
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
        if (HnConstants.RoomImMsg.User_Release_Order.equals(event.getType())) {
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
            mOrderId = "";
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
                mSkillBiz.acceptReleaseOrder(model.getRelease_order_id(), 0);
                break;
            case R.id.ivExpand:
                changeExpandStatus();
                break;
        }
    }

    @Override
    public void requesting() {

    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (isFinishing() || mSkillBiz == null) return;
        if (mSkillBiz.SkillAcceptOrder.equals(type)) {
            HnToastUtils.showToastShort("抢单成功");
            startAnim(true);
        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (isFinishing() || mSkillBiz == null) return;
        if (mSkillBiz.SkillAcceptOrder.equals(type)) {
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
                HnOrderMessageNewActivity.Companion.actionStart(HnSkillHintEarCallActivity.this);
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