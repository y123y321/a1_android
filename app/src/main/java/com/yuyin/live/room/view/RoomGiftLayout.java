
package com.yuyin.live.room.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.PointF;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.RelativeLayout;

import com.bumptech.glide.Glide;
import com.hn.library.config.HnConstants;
import com.hn.library.config.NetConstant;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.fresco.FrescoImageView;
import com.hn.library.utils.HnDimenUtil;
import com.hn.library.utils.HnLogUtils;
import com.hn.library.utils.HnPrefUtils;
import com.yuyin.live.R;


public class RoomGiftLayout extends RelativeLayout {

//    private Interpolator mLineInter = new LinearInterpolator();//线性
//    private Interpolator mAccInter = new AccelerateInterpolator();//加速
    private Interpolator mAcclerInter = new AccelerateDecelerateInterpolator();//先加速后减速

    private int mHeight;
    private int mWidth;
    private LayoutParams lp;

    private int dHeight;
    private int dWidth;

    private boolean isLiveRoom = false;
    public void setLiveRoom(boolean liveRoom) {
        isLiveRoom = liveRoom;
    }
    private int topHeight = 0;
    public void setTopHeight(int topHeight) {
        this.topHeight = topHeight;
    }

    public RoomGiftLayout(Context context) {
        super(context);
        init();
    }

    public RoomGiftLayout(Context context, AttributeSet attrs) {
        super(context, attrs);
        init();
    }

    public RoomGiftLayout(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init();
    }

    @TargetApi(Build.VERSION_CODES.LOLLIPOP)
    public RoomGiftLayout(Context context, AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);
        init();
    }

    private void init() {
        //初始化显示的图片

        //获取图的宽高 用于后面的计算
        //注意 我这里3张图片的大小都是一样的,所以我只取了一个
        dHeight = HnDimenUtil.dp2px(getContext(), 52);
        dWidth = HnDimenUtil.dp2px(getContext(), 52);

        //底部 并且 水平居中
        lp = new LayoutParams(dWidth, dHeight);
        lp.addRule(CENTER_HORIZONTAL, TRUE);//这里的TRUE 要注意 不是true
        lp.addRule(ALIGN_PARENT_BOTTOM, TRUE);

    }


    @Override
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        mWidth = getMeasuredWidth();
        mHeight = getMeasuredHeight();
    }

    /**
     * 增加点赞并显示
     */
    public synchronized void addHeart(String url, int x, int y, boolean isAddHeight) {
        addHeart(url, x, y, -1, -1, isAddHeight);
    }

    public synchronized void addHeart(String url, int x, int y, int sendX, int sendY, boolean isAddHeight) {
        FrescoImageView imageView = new FrescoImageView(getContext());
        imageView.setLayoutParams(lp);
        FrescoExtKt.setControllerRoomGiftOriginal(imageView,url);
        addView(imageView);
        Animator set = getAnimator(imageView, x, y, sendX, sendY, isAddHeight);
        set.addListener(new AnimEndListener(imageView));
        set.start();

    }


    private Animator getAnimator(View target, int x, int y, int sendX, int sendY, boolean isAddHeight) {
        ValueAnimator bezierValueAnimator = getBezierValueAnimator(target, x, y, sendX, sendY, isAddHeight);

        AnimatorSet set = new AnimatorSet();
        set.playTogether(getEnterAnimator(target), bezierValueAnimator);
        set.setInterpolator(mAcclerInter);
        set.setTarget(target);

        AnimatorSet finalSet = new AnimatorSet();
        finalSet.playSequentially(set, getExitAnimator(target));
        finalSet.setInterpolator(mAcclerInter);
        finalSet.setTarget(target);

        return finalSet;
    }

    private AnimatorSet getEnterAnimator(final View target) {
        ObjectAnimator alpha = ObjectAnimator.ofFloat(target, View.ALPHA, 0.6f, 1f);
        ObjectAnimator scaleX = ObjectAnimator.ofFloat(target, View.SCALE_X, 0.6f, 1f);
        ObjectAnimator scaleY = ObjectAnimator.ofFloat(target, View.SCALE_Y, 0.6f, 1f);
//        ObjectAnimator rotation = ObjectAnimator.ofFloat(target, View.ROTATION, 0f, new Random().nextInt() % 30);
        AnimatorSet enter = new AnimatorSet();
        enter.setDuration(500);
        enter.setInterpolator(new DecelerateInterpolator());
        enter.playTogether(alpha, scaleX, scaleY);
        enter.setTarget(target);
        return enter;
    }

    private AnimatorSet getExitAnimator(final View target) {

        ObjectAnimator scaleXBig = ObjectAnimator.ofFloat(target, View.SCALE_X, 1f, 1.2f);
        ObjectAnimator scaleYBig = ObjectAnimator.ofFloat(target, View.SCALE_Y, 1f, 1.2f);

        AnimatorSet enterBig = new AnimatorSet();
        enterBig.playTogether(scaleXBig, scaleYBig);
        enterBig.setDuration(800);
        enterBig.setInterpolator(new DecelerateInterpolator());


        ObjectAnimator alpha = ObjectAnimator.ofFloat(target, View.ALPHA, 1f, 0.2f);
        ObjectAnimator scaleX = ObjectAnimator.ofFloat(target, View.SCALE_X, 1.2f, 0.2f);
        ObjectAnimator scaleY = ObjectAnimator.ofFloat(target, View.SCALE_Y, 1.2f, 0.2f);
        AnimatorSet enterSmall = new AnimatorSet();
        enterSmall.playTogether(alpha, scaleX, scaleY);
        enterSmall.setDuration(800);
        enterSmall.setInterpolator(new DecelerateInterpolator());

        AnimatorSet enter = new AnimatorSet();
//        enter.setDuration(500);
        enter.setInterpolator(new DecelerateInterpolator());
        enter.playSequentially(enterBig, enterSmall);
//        enter.playTogether(alpha, rotation, scaleX, scaleY);
        enter.setTarget(target);


        return enter;
    }

    private ValueAnimator getBezierValueAnimator(View target, int x, int y, int sendX, int sendY, boolean isAddHeight) {

        //初始化一个贝塞尔计算器- - 传入
        BezEvaluator evaluator = new BezEvaluator();

        //这里最好画个图 理解一下 传入了起点 和 终点
        ValueAnimator animator;
        if (!isAddHeight) {
            if (sendX > 0 && sendY > 0) {
                //在麦上 ，三阶曲线
                animator = ValueAnimator.ofObject(evaluator,
                        new PointF(sendX, sendY ),
                        new PointF(x, y ));

                animator.addUpdateListener(new BezierListenr(target));
                animator.setTarget(target);
                animator.setDuration(1800);
            } else {
                //普通用户，二阶曲线
                animator = ValueAnimator.ofObject(evaluator,
                        new PointF((mWidth - dWidth) / 2, mHeight - HnDimenUtil.dp2px(getContext(), 108)),
                        new PointF(x, y ));
                animator.addUpdateListener(new BezierListenr(target));
                animator.setTarget(target);
                animator.setDuration(2800);
            }
        } else if (sendX > 0 && sendY > 0) {
            //在麦上 ，三阶曲线
//            if (isLiveRoom){
//                animator = ValueAnimator.ofObject(evaluator,
//                        new PointF(sendX, (sendY - (topHeight <= 0 ? HnPrefUtils.getInt(HnConstants.Setting.ROOM_HEAD_HEIGHT, HnDimenUtil.dp2px(getContext(), 138)) : topHeight))),
//                        new PointF(x, (y - (topHeight <= 0 ? HnPrefUtils.getInt(HnConstants.Setting.ROOM_HEAD_HEIGHT, HnDimenUtil.dp2px(getContext(), 138)) : topHeight))));
//            }else {
                animator = ValueAnimator.ofObject(evaluator,
                        new PointF(sendX, sendY),//- HnPrefUtils.getInt(HnConstants.Setting.ROOM_HEAD_HEIGHT, HnDimenUtil.dp2px(getContext(), 138)
                        new PointF(x, y));// HnPrefUtils.getInt(HnConstants.Setting.ROOM_HEAD_HEIGHT, HnDimenUtil.dp2px(getContext(), 138)
//            }

            animator.addUpdateListener(new BezierListenr(target));
            animator.setTarget(target);
            animator.setDuration(1800);
        } else {
            //普通用户，二阶曲线
//            if (isLiveRoom){
//                animator = ValueAnimator.ofObject(evaluator,
//                        new PointF((mWidth - dWidth) / 2, mHeight - HnDimenUtil.dp2px(getContext(), 108)),
//                        new PointF(x, Math.abs(y - (topHeight <= 0 ? HnPrefUtils.getInt(HnConstants.Setting.ROOM_HEAD_HEIGHT, HnDimenUtil.dp2px(getContext(), 138)) : topHeight))));
//            }else {
                animator = ValueAnimator.ofObject(evaluator,
                        new PointF((mWidth - dWidth) / 2, mHeight - HnDimenUtil.dp2px(getContext(), 108)),
                        new PointF(x, y ));//- HnPrefUtils.getInt(HnConstants.Setting.ROOM_HEAD_HEIGHT, HnDimenUtil.dp2px(getContext(), 138)))
//            }
            animator.addUpdateListener(new BezierListenr(target));
            animator.setTarget(target);
            animator.setDuration(2800);
        }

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
        private View target;

        public AnimEndListener(View target) {
            this.target = target;
        }

        @Override
        public void onAnimationEnd(Animator animation) {
            super.onAnimationEnd(animation);
            //因为不停的add 导致子view数量只增不减,所以在view动画结束后remove掉
            ((FrescoImageView) target).setController(null);
            removeView((target));
            if (mListener != null && getChildCount() == 0) {
                mListener.onAnimationEnd();
            }


        }

        @Override
        public void onAnimationStart(Animator animation) {
            super.onAnimationStart(animation);
            if (mListener != null) {
                mListener.onAnimationStart();
            }
        }

        @Override
        public void onAnimationCancel(Animator animation) {
            super.onAnimationCancel(animation);
            if (mListener != null && getChildCount() == 0) {
                mListener.onAnimationEnd();
            }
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

           /* point.x = oneMiunsT * oneMiunsT * startValue.x + 2 * time * oneMiunsT * endValue.x + time * time * endValue.x;
            point.y = oneMiunsT * oneMiunsT * startValue.y + 2 * time * oneMiunsT * endValue.y + time * time * endValue.y;*/
            point.x = startValue.x * oneMiunsT * oneMiunsT * oneMiunsT + 3 * endValue.x * time * oneMiunsT * oneMiunsT +
                    3 * endValue.x * time * time * oneMiunsT + endValue.x * time * time * time;
            point.y = startValue.y * oneMiunsT * oneMiunsT * oneMiunsT + 3 * endValue.y * time * oneMiunsT * oneMiunsT +
                    3 * endValue.y * time * time * oneMiunsT + endValue.y * time * time * time;


            return point;
        }


    /*float x, y;
    float oneMiunsT = 1 - t;
    //三阶贝塞尔曲线
        if (endValue.mOperation == PathPoint.THIRD_CURVE) {
        x = startValue.mX*oneMiunsT*oneMiunsT*oneMiunsT+3*endValue.mContorl0X*t*oneMiunsT*oneMiunsT+3*endValue.mContorl1X*t*t*oneMiunsT+endValue.mX*t*t*t;
        y = startValue.mY*oneMiunsT*oneMiunsT*oneMiunsT+3*endValue.mContorl0Y*t*oneMiunsT*oneMiunsT+3*endValue.mContorl1Y*t*t*oneMiunsT+endValue.mY*t*t*t;
        //二阶贝塞尔曲线
    }else if(endValue.mOperation == PathPoint.SECOND_CURVE){
        x = oneMiunsT*oneMiunsT*startValue.mX+2*t*oneMiunsT*endValue.mContorl0X+t*t*endValue.mX;
        y = oneMiunsT*oneMiunsT*startValue.mY+2*t*oneMiunsT*endValue.mContorl0Y+t*t*endValue.mY;
        //直线
    }else if (endValue.mOperation == PathPoint.LINE) {
        //x起始点+t*起始点和终点的距离
        x = startValue.mX + t * (endValue.mX - startValue.mX);
        y = startValue.mY + t * (endValue.mY - startValue.mY);
    } else {
        x = endValue.mX;
        y = endValue.mY;
    }*/
    }

    public interface OnAnimationListener {
        void onAnimationEnd();

        void onAnimationStart();
    }

    private OnAnimationListener mListener;

    public void setOnAnimationListener(OnAnimationListener listener) {
        this.mListener = listener;
    }

    public void removeOnAnimationListener() {
        mListener = null;
    }
}
