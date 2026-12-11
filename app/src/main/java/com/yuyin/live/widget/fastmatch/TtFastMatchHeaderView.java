package com.yuyin.live.widget.fastmatch;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;

import androidx.annotation.DrawableRes;

import com.hn.library.utils.HnUtils;
import com.yuyin.live.R;

import java.util.LinkedHashMap;
import java.util.Map;

public class TtFastMatchHeaderView extends RelativeLayout {

    private static final int ANIM_TIME = 1500;
    private ImageView headerView;
    private ImageView borderView;

    private int flg = 0;//用于记录当前随机图片的位置

    private LinkedHashMap<Integer,AnimatorSet> headerAnimMap;
    private LinkedHashMap<Integer,AnimatorSet> resetAnimMap;

    public TtFastMatchHeaderView(Context context) {
        super(context);
        init();
    }

    public TtFastMatchHeaderView(Context context, AttributeSet attrs) {
        super(context, attrs);
        init();
    }

    public TtFastMatchHeaderView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init();
    }

    private void init(){
        headerAnimMap = new LinkedHashMap<>();
        resetAnimMap = new LinkedHashMap<>();
        initBorderView();
        initHeaderView();
    }

    private void initBorderView() {
        borderView = new ImageView(getContext());
        RelativeLayout.LayoutParams params = new RelativeLayout.LayoutParams(
                (int) HnUtils.dp2px(getResources(),40),
                (int) HnUtils.dp2px(getResources(),40)
        );
        params.addRule(RelativeLayout.CENTER_IN_PARENT, RelativeLayout.TRUE);
        borderView.setLayoutParams(params);
        borderView.setImageResource(R.drawable.icon_fast_match_border);
        addView(borderView);
    }

    private void initHeaderView() {
        headerView = new ImageView(getContext());
        RelativeLayout.LayoutParams params = new RelativeLayout.LayoutParams(
                (int) HnUtils.dp2px(getResources(),40),
                (int) HnUtils.dp2px(getResources(),40)
        );
        params.addRule(RelativeLayout.CENTER_IN_PARENT, RelativeLayout.TRUE);
        headerView.setLayoutParams(params);
        addView(headerView);
    }

    public void startHeaderAnim(OnFastMatchAnimEnd listener,int pos){
        if (headerView != null && borderView != null){
            setChildVisible(true);
            ObjectAnimator scaleXAnimator = ObjectAnimator.ofFloat(headerView,"scaleX",1f,0f,0f);
            ObjectAnimator scaleYAnimator = ObjectAnimator.ofFloat(headerView,"scaleY",1f,0f,0f);
            scaleXAnimator.setDuration(ANIM_TIME);
            scaleYAnimator.setDuration(ANIM_TIME);

            ObjectAnimator alphaAnimatorBorder = ObjectAnimator.ofFloat(borderView,"alpha", 1f,0f);
            ObjectAnimator scaleXAnimatorBorder = ObjectAnimator.ofFloat(borderView,"scaleX",1f,1.4f);
            ObjectAnimator scaleYAnimatorBorder = ObjectAnimator.ofFloat(borderView,"scaleY",1f,1.4f);
            alphaAnimatorBorder.setDuration(ANIM_TIME);
            scaleXAnimatorBorder.setDuration(ANIM_TIME);
            scaleYAnimatorBorder.setDuration(ANIM_TIME);

            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(scaleXAnimator,scaleYAnimator,alphaAnimatorBorder,scaleXAnimatorBorder,scaleYAnimatorBorder);
            animatorSet.addListener(new Animator.AnimatorListener() {
                @Override
                public void onAnimationStart(Animator animation) { }
                @Override
                public void onAnimationEnd(Animator animation) {
                    setChildVisible(false);
                    if (headerView != null){
                        resetViewAnim(headerView, () -> {
                            if (listener != null){
                                listener.onEnd();
                            }
                        },pos);
                    }
                }
                @Override
                public void onAnimationCancel(Animator animation) { }
                @Override
                public void onAnimationRepeat(Animator animation) { }
            });
            animatorSet.start();
            if (headerAnimMap != null){
                headerAnimMap.put(pos,animatorSet);
            }
        }
    }

    private void resetViewAnim(View view, OnFastMatchAnimEnd listener,int pos) {
        ObjectAnimator scaleXAnimator = ObjectAnimator.ofFloat(view,"scaleX",1f);
        ObjectAnimator scaleYAnimator = ObjectAnimator.ofFloat(view,"scaleY",1f);
        scaleXAnimator.setDuration(50);
        scaleYAnimator.setDuration(50);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(scaleXAnimator,scaleYAnimator);
        animatorSet.addListener(new Animator.AnimatorListener() {
            @Override
            public void onAnimationStart(Animator animation) { }
            @Override
            public void onAnimationEnd(Animator animation) {
                if (listener != null){
                    listener.onEnd();
                }
            }
            @Override
            public void onAnimationCancel(Animator animation) { }
            @Override
            public void onAnimationRepeat(Animator animation) { }
        });
        animatorSet.start();
        if (resetAnimMap != null){
            resetAnimMap.put(pos,animatorSet);
        }
    }

    public void setChildVisible(boolean visible){
        if (headerView != null && borderView != null){
            headerView.setVisibility(visible ? VISIBLE : GONE);
            borderView.setVisibility(visible ? VISIBLE : GONE);
        }
    }

    public void setRandomHeaderImageRes(@DrawableRes int resId, Integer id){
        if (headerView != null){
            flg = id;
            headerView.setImageResource(resId);
        }
    }

    public int getFlg() {
        return flg;
    }

    public void reset(){
        if (headerAnimMap != null){
            headerAnimMap.clear();
        }
        if (resetAnimMap != null){
            resetAnimMap.clear();
        }
    }

    public void stopAllChildAnim(){
        if (headerAnimMap != null){
            for (Map.Entry<Integer,AnimatorSet> entry : headerAnimMap.entrySet()){
                entry.getValue().cancel();
                entry.getValue().end();
            }
        }
        if (resetAnimMap != null){
            for (Map.Entry<Integer,AnimatorSet> entry : resetAnimMap.entrySet()){
                entry.getValue().cancel();
                entry.getValue().end();
            }
        }
    }
}
