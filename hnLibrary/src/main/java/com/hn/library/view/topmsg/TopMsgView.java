package com.hn.library.view.topmsg;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.hn.library.R;
import com.hn.library.control.HnUserControl;
import com.hn.library.fresco.FrescoConfig;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.fresco.FrescoImageView;
import com.hn.library.utils.HnColorfulNicknameUtil;
import com.hn.library.utils.HnLogUtils;
import com.hn.library.utils.HnUtils;

public class TopMsgView implements View.OnTouchListener {

    private final int TIME_DISPLAY = 1600;
    private final int TIME_ANIM = 600;
    private static final int TYPE_SYS = 0;
    private static final int TYPE_ACT = 1;
    private int TYPE = TYPE_ACT;
    private boolean isHaveShow = false;//是否已经有一个显示出来了

    private Activity activity;
    private Context mContext;

    private WindowManager wm;
    private int downY;

    private ViewGroup mRootView;
    private View titleView;
    private LinearLayout linearLayout;
    private FrescoImageView ivHeader;
    private TextView tvName;
    private TextView tvContent;

    public TopMsgView(Activity activity) {
        this.activity = activity;
        mContext = activity.getBaseContext();
        isHaveShow = false;
        initMainBody();
    }

    private Handler mHander = new Handler(Looper.myLooper()) {
        @Override
        public void handleMessage(Message msg) {
            super.handleMessage(msg);
            animDismiss();
        }
    };

    private void animShow(){
        if (linearLayout != null){
            ObjectAnimator animator = ObjectAnimator.ofFloat(linearLayout, "translationY", -linearLayout.getMeasuredHeight(), 0);
            animator.setDuration(TIME_ANIM);
            animator.start();
        }
    }

    private void animDismiss(){
        if (linearLayout == null || linearLayout.getParent() == null) {
            return;
        }
        ObjectAnimator animator = ObjectAnimator.ofFloat(linearLayout, "translationY", linearLayout.getTranslationY(), -linearLayout.getMeasuredHeight());
        animator.setDuration(TIME_ANIM);
        animator.start();
        animator.addListener(new AnimatorListenerAdapter() {
            @Override
            public void onAnimationCancel(Animator animation) {
                super.onAnimationCancel(animation);
            }

            @Override
            public void onAnimationEnd(Animator animation) {
                super.onAnimationEnd(animation);
                //移除HeaderToast(一定要在动画结束的时候移除,不然下次进来的时候由于wm里边已经有控件了，所以会导致卡死)
                if (null != linearLayout && null != linearLayout.getParent()) {
                    if (TYPE == TYPE_ACT){
                        if (mRootView != null){
                            mRootView.removeView(linearLayout);
                        }
                    }else {
                        if (wm != null){
                            wm.removeView(linearLayout);
                        }
                    }
                    isHaveShow = false;
                }
            }

            @Override
            public void onAnimationRepeat(Animator animation) {
                super.onAnimationRepeat(animation);
            }

            @Override
            public void onAnimationStart(Animator animation) {
                super.onAnimationStart(animation);
            }

            @Override
            public void onAnimationPause(Animator animation) {
                super.onAnimationPause(animation);
            }

            @Override
            public void onAnimationResume(Animator animation) {
                super.onAnimationResume(animation);
            }
        });
    }

    public void show(String user_avatar, String user_nickname, String content){
        show(user_avatar, user_nickname, null, content);
    }

    public void show(String user_avatar, String user_nickname, Object user_colorful_nickname,
                     String content) {
        if (isHaveShow){
            updateCurrentMsg(user_avatar, user_nickname, user_colorful_nickname, content);
        }else {
            if (TYPE == TYPE_ACT){
                addViewToCurrentRoot();
            }else {
                addViewToWindowManager();
            }
            updateCurrentMsg(user_avatar, user_nickname, user_colorful_nickname, content);
            animShow();
            mHander.sendEmptyMessageDelayed(20, TIME_DISPLAY);
        }
    }

    public void dismiss(){
        animDismiss();
    }

    private void updateCurrentMsg(String user_avatar, String user_nickname,
                                  Object user_colorful_nickname, String content){
        if (mContext == null) return;
        if (ivHeader != null){
            FrescoExtKt.setControllerDefUrlNoPlace(ivHeader, user_avatar);
        }
        if (tvName != null){
            HnColorfulNicknameUtil.setNickname(tvName, user_nickname, user_colorful_nickname);
        }
        if (tvContent != null){
            tvContent.setText(content);
        }
    }

    private void initMainBody(){
        if (mContext == null) return;
        if (linearLayout == null){
            linearLayout = new LinearLayout(mContext);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT);
            layoutParams.topMargin = HnUtils.dip2px(mContext,30);
            layoutParams.rightMargin = HnUtils.dip2px(mContext,16);
            layoutParams.leftMargin = HnUtils.dip2px(mContext,16);
            linearLayout.setLayoutParams(layoutParams);
            linearLayout.bringToFront();
        }
        if (titleView == null){
            titleView = View.inflate(mContext, R.layout.view_top_msg, null);
            ivHeader = titleView.findViewById(R.id.ivHeader);
            tvName = titleView.findViewById(R.id.tvName);
            tvContent = titleView.findViewById(R.id.tvContent);
        }
        linearLayout.setOnTouchListener(this);
        linearLayout.addView(titleView);
    }

    private void addViewToCurrentRoot() {
        if (linearLayout == null || activity == null) return;
        try {
            if (mRootView == null){
                mRootView = activity.getWindow().getDecorView().findViewById(android.R.id.content);
            }
            mRootView.addView(linearLayout);
            isHaveShow = true;
        }catch (Exception e){
            e.printStackTrace();
        }
    }

    private void addViewToWindowManager() {
        if (linearLayout == null || mContext == null) return;
        wm = (WindowManager) mContext.getSystemService(Context.WINDOW_SERVICE);
        WindowManager.LayoutParams wm_params = new WindowManager.LayoutParams();
        wm_params.flags = WindowManager.LayoutParams.FLAG_NOT_TOUCH_MODAL
                | WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE
                | WindowManager.LayoutParams.FLAG_FULLSCREEN
                | WindowManager.LayoutParams.FLAG_LAYOUT_IN_SCREEN;
        //这里需要注意，因为不同系统版本策略不一，所以需要根据版本判断设置type，否则会引起崩溃。
        if (Build.VERSION.SDK_INT > Build.VERSION_CODES.N_MR1) {//大于android SDK 7.1.1
            wm_params.type = WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY;
        } else {
            wm_params.type = WindowManager.LayoutParams.TYPE_SYSTEM_ALERT;
        }
        wm_params.gravity =  Gravity.TOP;
        wm_params.x = 0;
        wm_params.y = 0;
        wm_params.format = -3;// 会影响Toast中的布局消失的时候父控件和子控件消失的时机不一致，比如设置为-1之后就会不同步
        wm_params.alpha = 1f;
        linearLayout.measure(0, 0);
        wm_params.height = linearLayout.getMeasuredHeight();
        wm.addView(linearLayout, wm_params);
    }

    @Override
    public boolean onTouch(View v, MotionEvent event) {
        switch (event.getAction()) {
            case MotionEvent.ACTION_DOWN:
                downY = (int) event.getRawY();
                break;
            case MotionEvent.ACTION_MOVE:
                int moveY = (int) event.getRawY();
                if (moveY - downY < 0) {//如果是向上滑动
                    linearLayout.setTranslationY(moveY - downY);
                }
                break;
            case MotionEvent.ACTION_UP:
                //达到一定比例后，松开手指将关闭弹窗
                if (Math.abs(linearLayout.getTranslationY()) > linearLayout.getMeasuredHeight() / 1.5) {
                    HnLogUtils.e("TAG", "回弹");
                    animDismiss();
                } else {
                    linearLayout.setTranslationY(0);
                }
                break;
            default:
                break;
        }
        return true;
    }
}
