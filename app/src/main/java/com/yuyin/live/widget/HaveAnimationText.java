package com.yuyin.live.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;

import android.content.Context;
import android.util.AttributeSet;
import android.view.animation.LinearInterpolator;

import androidx.annotation.Nullable;

/**
 * 带动画逐个显示的TextView
 */
public class HaveAnimationText extends androidx.appcompat.widget.AppCompatEditText {

    private StringBuffer stringBuffer = new StringBuffer();

    private String[] arr;

    private int textCount;

    private int currentIndex = -1;

    /**
     * 每个字出现的时间
     */
    private int duration = 200;

    private ValueAnimator textAnimation;

    private TextAnimationListener textAnimationListener;


    public HaveAnimationText setTextAnimationListener(TextAnimationListener textAnimationListener) {
        this.textAnimationListener = textAnimationListener;
        return this;
    }

    public HaveAnimationText(Context context) {
        this(context, null);
    }

    public HaveAnimationText(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
    }

    /**
     * 文字逐个显示动画  通过插值的方式改变数据源
     */
    private void initAnimation() {

        textAnimation = ValueAnimator.ofInt(0, textCount - 1);

        textAnimation.setDuration(textCount * duration);
//        textAnimation.setInterpolator(new AccelerateInterpolator());
        textAnimation.setInterpolator(new LinearInterpolator());
        textAnimation.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            @Override
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                int index = (int) valueAnimator.getAnimatedValue();

                if (currentIndex != index) {
                    stringBuffer.append(arr[index]);
                    currentIndex = index;

                    if (currentIndex == (textCount - 1)) {
                        if (textAnimationListener != null) {
                            textAnimationListener.animationFinish();
                        }
                    }

                    setText(stringBuffer.toString());
                }
            }
        });
    }

    /**
     * 设置逐渐显示的字符串
     *
     * @param textString
     * @return
     */
    public HaveAnimationText setTextString(String textString) {
        if (!textString.isEmpty()) {
            //总字数
            textCount = textString.length();
            //存放单个字的数组
            arr = new String[textCount];
            for (int i = 0; i < textCount; i++) {
                arr[i] = textString.substring(i, i + 1);
            }
            initAnimation();
        }
        return this;
    }

    public HaveAnimationText startFadeInAnimation() {
        if (textAnimation != null) {
            stringBuffer.setLength(0);
            currentIndex = -1;
            textAnimation.start();
        }
        return this;
    }

    public HaveAnimationText stopFadeInAnimation() {
        if (textAnimation != null) {
            textAnimation.end();
        }
        return this;
    }

    public interface TextAnimationListener {
        void animationFinish();
    }
}
