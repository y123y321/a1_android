
package com.yuyin.live.widget.startAnim;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.RelativeLayout;

import com.yuyin.live.R;

import java.util.Random;


public class HnStartAnimLayout extends RelativeLayout {

    private Interpolator line = new LinearInterpolator();//线性
    private Interpolator acc = new AccelerateInterpolator();//加速
    private Interpolator[] interpolators;

    private LayoutParams lp;
    private Random random = new Random();

    private int dHeight;
    private int dWidth;
    private Drawable red;

    public HnStartAnimLayout(Context context) {
        super(context);
        init();
    }

    public HnStartAnimLayout(Context context, AttributeSet attrs) {
        super(context, attrs);
        init();
    }

    public HnStartAnimLayout(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init();
    }

    @TargetApi(Build.VERSION_CODES.LOLLIPOP)
    public HnStartAnimLayout(Context context, AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);
        init();
    }

    private void init() {

        //初始化显示的图片
        red = getResources().getDrawable(R.drawable.icon_start_anim);


        //获取图的宽高 用于后面的计算
        //注意 我这里3张图片的大小都是一样的,所以我只取了一个
        dHeight = red.getIntrinsicHeight();
        dWidth = red.getIntrinsicWidth();

        //底部 并且 水平居中
        lp = new LayoutParams(dWidth, dHeight);
//        lp.addRule(CENTER_HORIZONTAL, TRUE);//这里的TRUE 要注意 不是true
//        lp.addRule(ALIGN_PARENT_BOTTOM, TRUE);

        // 初始化插补器
        interpolators = new Interpolator[2];
        interpolators[0] = line;
        interpolators[1] = acc;


    }


    @Override
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
    }


    /**
     * 增加点赞并显示
     */
    public void addHeart(HnStartAnimEntity entity) {
        ImageView imageView = new ImageView(getContext());
        //随机选一个
        imageView.setImageDrawable(red);
        imageView.setLayoutParams(lp);
        addView(imageView);
        Animator set = getAnimator(imageView, entity);
        set.addListener(new AnimEndListener(imageView));
        set.start();

    }

    private Animator getAnimator(View target, HnStartAnimEntity entity) {
        AnimatorSet set = getEnterAnimator(target);

        ValueAnimator bezierValueAnimator = getBezierValueAnimator(target, entity);

        AnimatorSet finalSet = new AnimatorSet();
        finalSet.playTogether(set, bezierValueAnimator);
        finalSet.setInterpolator(interpolators[random.nextInt(interpolators.length)]);
        finalSet.setTarget(target);
        return finalSet;
    }

    private AnimatorSet getEnterAnimator(final View target) {
        ObjectAnimator alpha = ObjectAnimator.ofFloat(target, View.ALPHA, 0.5f, 1f);
        ObjectAnimator scaleX = ObjectAnimator.ofFloat(target, View.SCALE_X, 0.5f, 1f);
        ObjectAnimator scaleY = ObjectAnimator.ofFloat(target, View.SCALE_Y, 0.5f, 1f);
        AnimatorSet enter = new AnimatorSet();
        enter.setDuration(100);
        enter.setInterpolator(new DecelerateInterpolator());
        enter.playTogether(alpha, scaleX, scaleY);
        enter.setTarget(target);
        return enter;
    }

    private ValueAnimator getBezierValueAnimator(View target, HnStartAnimEntity entity) {

        //初始化一个贝塞尔计算器- - 传入
        BezEvaluator evaluator = new BezEvaluator();

        //这里最好画个图 理解一下 传入了起点 和 终点
        ValueAnimator animator = ValueAnimator.ofObject(evaluator,
                new PointF(entity.getStartX(), entity.getStartY()),
                new PointF(entity.getEndX(), entity.getEndY()));
        animator.addUpdateListener(new BezierListenr(target));
        animator.setTarget(target);
        animator.setDuration(6000);
        return animator;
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
            // 这里顺便做一个alpha动画
            target.setAlpha(1 - animation.getAnimatedFraction());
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
            removeView((target));
        }
    }
}
