package com.yuyin.live.widget.fastmatch;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.animation.Animation;
import android.widget.ImageView;
import android.widget.RelativeLayout;

import com.hn.library.utils.HnUtils;
import com.yuyin.live.R;
import com.yuyin.live.floatingview.utils.SystemUtils;

import java.util.LinkedList;
import java.util.Random;

public class TtFastMatchViewBak extends RelativeLayout {

    private static final String TAG = "速配";

    //自己的宽高
    private int mSelfWidth = 0;
    private int mSelfHeight = 0;
    //星星
    private int starCount = 4;//数量
    private int starMaxWidth = 40;//最大宽度
    private int starMinWidth = 20;//最小宽度
    private int starMaxHeight = 40;//最大高度
    private int starMinHeight = 20;//最小高度
    private int starMaxY = 500;//Y轴最大值
    private int starMaxX = 500;//X轴最大值
    //人头
    private int headCount = 5;//人头数
    private int mHeaderRes[] = {R.drawable.touxiang_1, R.drawable.touxiang_2, R.drawable.touxiang_3, R.drawable.touxiang_4, R.drawable.touxiang_5,
            R.drawable.touxiang_6, R.drawable.touxiang_7, R.drawable.touxiang_8, R.drawable.touxiang_9, R.drawable.touxiang_10, R.drawable.touxiang_11,
            R.drawable.touxiang_12, R.drawable.touxiang_13, R.drawable.touxiang_14, R.drawable.touxiang_15, R.drawable.touxiang_16, R.drawable.touxiang_17,
            R.drawable.touxiang_18, R.drawable.touxiang_19, R.drawable.touxiang_20};
    private Random mRandom;

    private LinkedList<View> starList;
    private LinkedList<View> headerList;

    public TtFastMatchViewBak(Context context) {
        super(context);
        init();
    }

    public TtFastMatchViewBak(Context context, AttributeSet attrs) {
        super(context, attrs);
        init();
    }

    public TtFastMatchViewBak(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init();
    }

    private void init(){
        mRandom = new Random();
        starMaxX = SystemUtils.getScreenWidth(getContext());
        starList = new LinkedList<>();
        headerList = new LinkedList<>();
        //1.随机星星缩放
//        addRandomStar();
        addFixedStar();
        addRandomHead();
    }

    @Override
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        mSelfHeight = getMeasuredHeight();
        mSelfWidth = getMeasuredWidth();
        Log.e(TAG,"onMeasure：mSelfWidth="+mSelfWidth+",mSelfHeight="+mSelfHeight);
    }

    //随机添加星星
    private void addRandomStar() {
//        for (int i = 0;i < starCount;i++){
            ImageView starImageView = new ImageView(getContext());
            starImageView.setVisibility(View.VISIBLE);
            starImageView.setImageResource(R.drawable.icon_star);
            //获取随机宽高
            int width = getRandomRange(starMinWidth,starMaxWidth);
            int height = getRandomRange(starMinHeight,starMaxHeight);
            LayoutParams params = new LayoutParams(
                    (int) HnUtils.dp2px(getResources(),width),
                    (int) HnUtils.dp2px(getResources(),height)
            );
            params.topMargin = getRandomRange(0,starMaxY);
            params.leftMargin = getRandomRange(0,starMaxX);
            starImageView.setLayoutParams(params);
            addView(starImageView);
            if (starList != null){
                starList.add(starImageView);
            }
//        }
    }

    private void buildStarImageView(int starWidth,int starHeight,int top,int left,boolean isLeft){
        ImageView starImageView = new ImageView(getContext());
        starImageView.setVisibility(View.VISIBLE);
        starImageView.setImageResource(R.drawable.icon_star);
        LayoutParams params = new LayoutParams(
                (int) HnUtils.dp2px(getResources(),starWidth),
                (int) HnUtils.dp2px(getResources(),starHeight)
        );
        params.topMargin = HnUtils.dip2px(getContext(),top);
        if (isLeft){
            params.addRule(RelativeLayout.ALIGN_PARENT_START, RelativeLayout.TRUE);
            params.leftMargin = HnUtils.dip2px(getContext(),left);
            Log.e(TAG,"buildStarImageView：leftMargin=" + HnUtils.dip2px(getContext(),left));
        }else {
            params.addRule(RelativeLayout.ALIGN_PARENT_END, RelativeLayout.TRUE);
            params.rightMargin = HnUtils.dip2px(getContext(),left);
            Log.e(TAG,"buildStarImageView：rightMargin=" + HnUtils.dip2px(getContext(),left));
        }
        starImageView.setLayoutParams(params);
        addView(starImageView);
        if (starList != null){
            starList.add(starImageView);
        }
    }

    private void addFixedStar() {
        for (int i = 0;i < starCount;i++){
            switch (i){
                case 0:
                    buildStarImageView(30,30,130,22,true);
                    break;
                case 1:
                    buildStarImageView(32,32,186,104,true);
                    break;
                case 2:
                    buildStarImageView(30,30,82,96,false);
                    break;
                case 3:
                    buildStarImageView(30,30,250,24,false);
                    break;
//                default:
//                    buildStarImageView(
//                            getRandomRange(starMinWidth,starMaxWidth),
//                            getRandomRange(starMinHeight,starMaxHeight),
//                            getRandomRange(0,starMaxY),
//                            getRandomRange(0,starMaxX)
//                    );
//                    break;
            }
        }
    }

    private int getRandomRange(int start,int end){
        if (mRandom == null){
            mRandom = new Random();
        }
        int res = mRandom.nextInt(end - start) + start;
        if (res < start){
            res = start;
        }else if (res > end){
            res = end;
        }
        return res;
    }

    public void startAnim(){
        if (starList != null){
            for (int i = 0;i < starList.size();i++){
                View view = starList.get(i);
                view.clearAnimation();
                startScaleAnim(view,0f,1f,0f);
            }
        }
        if (headerList != null){
            for (int i = 0;i < headerList.size();i++){
                View view = headerList.get(i);
                view.clearAnimation();
                startHeaderAnimStep1(view);
            }
        }
    }

    public void clearAnim(){
        if (starList != null){
            for (int i = 0;i < starList.size();i++){
                starList.get(i).clearAnimation();
            }
        }
    }

    private void addRandomHead() {
        for (int i = 0;i < headCount;i++){
            switch (i){
                case 0:
                    buildHeaderImageView(34,true);
                    break;
                case 1:
                    buildHeaderImageView(80,true);
                    break;
                case 2:
                    buildHeaderImageView(148,false);
                    break;
                case 3:
                    buildHeaderImageView(39,false);
                    break;
                case 4:
                    buildHeaderImageView(110,false);
                    break;
            }
        }
    }

    //他们的起始Y值是相同的
    private void buildHeaderImageView(int left,boolean isLeft) {
        ImageView headImageView = new ImageView(getContext());
        headImageView.setVisibility(View.VISIBLE);
        headImageView.setImageResource(mHeaderRes[getRandomRange(0,mHeaderRes.length-1)]);
        LayoutParams params = new LayoutParams(
                (int) HnUtils.dp2px(getResources(),40),
                (int) HnUtils.dp2px(getResources(),40)
        );
        params.topMargin = HnUtils.dip2px(getContext(),270);
        if (isLeft){
            params.addRule(RelativeLayout.ALIGN_PARENT_START, RelativeLayout.TRUE);
            params.leftMargin = HnUtils.dip2px(getContext(),left);
            Log.e(TAG,"buildHeaderImageView：leftMargin=" + HnUtils.dip2px(getContext(),left));
        }else {
            params.addRule(RelativeLayout.ALIGN_PARENT_END, RelativeLayout.TRUE);
            params.rightMargin = HnUtils.dip2px(getContext(),left);
            Log.e(TAG,"buildHeaderImageView：rightMargin=" + HnUtils.dip2px(getContext(),left));
        }
        headImageView.setLayoutParams(params);
        addView(headImageView);
        if (headerList != null){
            headerList.add(headImageView);
        }
    }

    private synchronized void startScaleAnim(View view, float from, float to, float reserve){
        ObjectAnimator alphaAnimator = ObjectAnimator.ofFloat(view,"alpha", 1f,0.3f,1f);
        ObjectAnimator scaleXAnimator = ObjectAnimator.ofFloat(view,"scaleX",from, to,reserve);//
        ObjectAnimator scaleYAnimator = ObjectAnimator.ofFloat(view,"scaleY",from,to,reserve);
        alphaAnimator.setRepeatCount(Animation.INFINITE);
        scaleXAnimator.setRepeatCount(Animation.INFINITE);
        scaleYAnimator.setRepeatCount(Animation.INFINITE);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(getRandomRange(1000, 2500));
        animatorSet.playTogether(alphaAnimator, scaleXAnimator, scaleYAnimator);//同时执行
//        animatorSet.playSequentially(alphaAnimator,scaleXAnimator,scaleYAnimator);//依次执行动画
        animatorSet.start();
    }

    private void startHeaderAnimStep1(View view){
        view.setVisibility(View.VISIBLE);
        ObjectAnimator translateYAnimator = ObjectAnimator.ofFloat(view,"translationY",0,-getRandomRange(view.getTop() / 2,view.getTop()));
        translateYAnimator.setDuration(1500);

        ObjectAnimator alphaAnimator = ObjectAnimator.ofFloat(view,"alpha", 0,1f);
        alphaAnimator.setDuration(1500);

        ObjectAnimator scaleXAnimator = ObjectAnimator.ofFloat(view,"scaleX",1f,0,0);
        ObjectAnimator scaleYAnimator = ObjectAnimator.ofFloat(view,"scaleY",1f,0,0);
        scaleXAnimator.setDuration(1000);
        scaleYAnimator.setDuration(1000);

        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(scaleXAnimator)
                .with(scaleYAnimator)
                .after(translateYAnimator)
                .after(alphaAnimator);
        animatorSet.addListener(new Animator.AnimatorListener() {
            @Override
            public void onAnimationStart(Animator animation) {

            }

            @Override
            public void onAnimationEnd(Animator animation) {
                view.clearAnimation();
                view.setVisibility(View.GONE);
                resetViewAnim(view);
                startHeaderAnimStep1(view);
            }

            @Override
            public void onAnimationCancel(Animator animation) {

            }

            @Override
            public void onAnimationRepeat(Animator animation) {

            }
        });
        animatorSet.start();
    }

    private void resetViewAnim(View view) {
        ObjectAnimator scaleXAnimator = ObjectAnimator.ofFloat(view,"scaleX",1f);
        ObjectAnimator scaleYAnimator = ObjectAnimator.ofFloat(view,"scaleY",1f);
        scaleXAnimator.setDuration(100);
        scaleYAnimator.setDuration(100);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(scaleXAnimator,scaleYAnimator);
        animatorSet.start();
    }
}