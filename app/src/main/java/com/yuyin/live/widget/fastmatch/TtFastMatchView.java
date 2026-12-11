package com.yuyin.live.widget.fastmatch;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.widget.ImageView;
import android.widget.RelativeLayout;

import com.hn.library.utils.HnUtils;
import com.yuyin.live.R;
import com.yuyin.live.floatingview.utils.SystemUtils;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Random;

public class TtFastMatchView extends RelativeLayout {

    private static final String TAG = "速配";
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
    private List<Integer> mHeaderList;
    private Random mRandom;

    private LinkedList<View> starList;
    private LinkedList<TtFastMatchHeaderView> headerList;
    private LinkedList<AnimatorSet> starAnimList;//星星
    private LinkedHashMap<Integer,AnimatorSet> step1AnimMap;
    private LinkedHashMap<Integer,AnimatorSet> step1AnimResetMap;

    public TtFastMatchView(Context context) {
        super(context);
        init();
    }

    public TtFastMatchView(Context context, AttributeSet attrs) {
        super(context, attrs);
        init();
    }

    public TtFastMatchView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init();
    }

    private void init(){
        mRandom = new Random();
        starMaxX = SystemUtils.getScreenWidth(getContext());
        starList = new LinkedList<>();
        headerList = new LinkedList<>();
        mHeaderList = new ArrayList<>();
        starAnimList = new LinkedList<>();
        step1AnimMap = new LinkedHashMap<>();
        step1AnimResetMap = new LinkedHashMap<>();
        addHeaderData();
        addFixedStar();
        addRandomHead();
    }

    private void buildStarImageView(int starWidth,int starHeight,int top,int left,boolean isLeft){
        ImageView starImageView = new ImageView(getContext());
        starImageView.setVisibility(View.VISIBLE);
        starImageView.setImageResource(R.drawable.icon_star);
        RelativeLayout.LayoutParams params = new RelativeLayout.LayoutParams(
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
            }
        }
    }

    private int getRandomRange(int start,int end){
        if (mRandom == null){
            mRandom = new Random();
        }
        int res = 0;
        try {
            int range = end - start;
            if (range < 0){
                range = -range;
            }
//            res = mRandom.nextInt(Math.abs(end - start)) + start;
            res = mRandom.nextInt(range) + start;
            if (res < start){
                res = start;
            }else if (res > end){
                res = end;
            }
        }catch (Exception e){

        }
        return res;
    }

    public void startAnim(){
        if (starAnimList != null){
            starAnimList.clear();
        }
        if (step1AnimMap != null){
            step1AnimMap.clear();
        }
        if(step1AnimResetMap != null){
            step1AnimResetMap.clear();
        }
        if (starList != null){
            for (int i = 0;i < starList.size();i++){
                View view = starList.get(i);
                view.clearAnimation();
                startScaleAnim(view);
            }
        }
        if (headerList != null){
            for (int i = 0;i < headerList.size();i++){
                TtFastMatchHeaderView view = headerList.get(i);
                view.clearAnimation();
                view.reset();
                int delayTime = 0;
                switch (i){
                    case 0:
                        delayTime = 800;
                        break;
                    case 1:
                        delayTime = 400;
                        break;
                    case 2:
                        delayTime = 0;
                        break;
                    case 3:
                        delayTime = 200;
                        break;
                    case 4:
                        delayTime = 1600;
                        break;
                }
                int finalI = i;
                view.postDelayed(new Runnable() {
                    @Override
                    public void run() {
                        startHeaderAnimStep1(view, finalI);
                    }
                },delayTime);
            }
        }
    }

    public void stopAllAnim(){
        if (starAnimList != null){
            for (int i = 0;i < starAnimList.size();i++){
                starAnimList.get(i).cancel();
                starAnimList.get(i).end();
            }
        }
        if (step1AnimMap != null){
            for(Map.Entry<Integer, AnimatorSet> entry : step1AnimMap.entrySet()) {
                entry.getValue().cancel();
                entry.getValue().end();
            }
        }
        if (step1AnimResetMap != null){
            for(Map.Entry<Integer, AnimatorSet> entry : step1AnimResetMap.entrySet()) {
                entry.getValue().cancel();
                entry.getValue().end();
            }
        }
        if (headerList != null){
            for (int i = 0;i < headerList.size();i++){
                headerList.get(i).stopAllChildAnim();
            }
        }
    }

    private void addRandomHead() {
        for (int i = 0;i < headCount;i++){
            switch (i){
                case 0:
                    buildHeaderImageView(16,true,i);
                    break;
                case 1:
                    buildHeaderImageView(80,true, i);
                    break;
                case 2:
                    buildHeaderImageView(148,false, i);
                    break;
                case 3:
                    buildHeaderImageView(39,false, i);
                    break;
                case 4:
                    buildHeaderImageView(110,false, i);
                    break;
            }
        }
    }

    //他们的起始Y值是相同的
    private void buildHeaderImageView(int left, boolean isLeft, int i) {
        TtFastMatchHeaderView headImageView = new TtFastMatchHeaderView(getContext());
        headImageView.setVisibility(View.INVISIBLE);
        if (mHeaderList != null){
            if (mHeaderList.size() <= 0){
                addHeaderData();
            }
            if (i < mHeaderList.size()){
                headImageView.setRandomHeaderImageRes(mHeaderList.get(i),i);
            }
        }

        RelativeLayout.LayoutParams params = new RelativeLayout.LayoutParams(
                (int) HnUtils.dp2px(getResources(),60),
                (int) HnUtils.dp2px(getResources(),60)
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

    private synchronized void startScaleAnim(View view){
        ObjectAnimator alphaAnimator = ObjectAnimator.ofFloat(view,"alpha", 1f,0.3f,1f);
        ObjectAnimator scaleXAnimator = ObjectAnimator.ofFloat(view,"scaleX", 0f, 1f, 0f);
        ObjectAnimator scaleYAnimator = ObjectAnimator.ofFloat(view,"scaleY", 0f,1f, 0f);
        alphaAnimator.setRepeatCount(Animation.INFINITE);
        scaleXAnimator.setRepeatCount(Animation.INFINITE);
        scaleYAnimator.setRepeatCount(Animation.INFINITE);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(getRandomRange(1000, 2500));
        animatorSet.playTogether(alphaAnimator, scaleXAnimator, scaleYAnimator);
        animatorSet.start();
        if (starAnimList != null){
            starAnimList.add(animatorSet);
        }
    }

    /**
     */
    private void startHeaderAnimStep1(TtFastMatchHeaderView view, int pos){
        view.setVisibility(View.VISIBLE);
        ObjectAnimator translateYAnimator = ObjectAnimator.ofFloat(view,"translationY",0,-getRandomRange(view.getTop() / 2,view.getTop()));
        translateYAnimator.setDuration(1500);
        ObjectAnimator alphaAnimator = ObjectAnimator.ofFloat(view,"alpha", 0f,1f);
        alphaAnimator.setDuration(1500);

        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(translateYAnimator,alphaAnimator);
        animatorSet.addListener(new Animator.AnimatorListener() {
            @Override
            public void onAnimationStart(Animator animation) { }
            @Override
            public void onAnimationEnd(Animator animation) {
                if (view == null) return;
                view.clearAnimation();
                view.startHeaderAnim(new OnFastMatchAnimEnd() {
                    @Override
                    public void onEnd() {
                        if (view != null){
                            resetViewAnim(view, new OnFastMatchAnimEnd() {
                                @Override
                                public void onEnd() {
                                    view.setChildVisible(true);
                                    int flg = view.getFlg() + headCount;
                                    if (flg >= mHeaderList.size()){
                                        if (flg == mHeaderList.size()){
                                            Collections.shuffle(mHeaderList);
                                        }
                                        flg = flg - mHeaderList.size();
                                    }
                                    view.setRandomHeaderImageRes(mHeaderList.get(flg),flg);
                                    startHeaderAnimStep1(view, pos);
                                }
                            },pos);
                        }
                    }
                },pos);
            }
            @Override
            public void onAnimationCancel(Animator animation) { }
            @Override
            public void onAnimationRepeat(Animator animation) { }
        });
        animatorSet.start();
        if (step1AnimMap != null){
            step1AnimMap.put(pos,animatorSet);
        }
    }

    private void resetViewAnim(View view, OnFastMatchAnimEnd listener,int pos) {
        ObjectAnimator translateYAnimator = ObjectAnimator.ofFloat(view,"translationY",-getRandomRange(view.getTop() / 2,view.getTop()),0);
        translateYAnimator.setDuration(50);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(translateYAnimator);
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
        if (step1AnimResetMap != null){
            step1AnimResetMap.put(pos,animatorSet);
        }
    }

    private void addHeaderData() {
        if (mHeaderList != null){
            mHeaderList.clear();
            mHeaderList.add(R.drawable.touxiang_1);
            mHeaderList.add(R.drawable.touxiang_2);
            mHeaderList.add(R.drawable.touxiang_3);
            mHeaderList.add(R.drawable.touxiang_4);
            mHeaderList.add(R.drawable.touxiang_5);
            mHeaderList.add(R.drawable.touxiang_6);
            mHeaderList.add(R.drawable.touxiang_7);
            mHeaderList.add(R.drawable.touxiang_8);
            mHeaderList.add(R.drawable.touxiang_9);
            mHeaderList.add(R.drawable.touxiang_10);
            mHeaderList.add(R.drawable.touxiang_11);
            mHeaderList.add(R.drawable.touxiang_12);
            mHeaderList.add(R.drawable.touxiang_13);
            mHeaderList.add(R.drawable.touxiang_14);
            mHeaderList.add(R.drawable.touxiang_15);
            mHeaderList.add(R.drawable.touxiang_16);
            mHeaderList.add(R.drawable.touxiang_17);
            mHeaderList.add(R.drawable.touxiang_18);
            mHeaderList.add(R.drawable.touxiang_19);
            mHeaderList.add(R.drawable.touxiang_20);
            Collections.shuffle(mHeaderList);
        }
    }
}