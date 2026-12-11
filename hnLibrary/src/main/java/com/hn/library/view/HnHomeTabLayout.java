package com.hn.library.view;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.LottieDrawable;
import com.hn.library.R;
import com.hn.library.utils.HnDimenUtil;

public class HnHomeTabLayout extends RelativeLayout {

    private LayoutInflater mInflater;
    private TextView mTvTabName;
    private ImageView mIvMsgNum, mIvTab;

    public HnHomeTabLayout(Context context) {
        super(context);
        mInflater = LayoutInflater.from(context);
        initView();
    }

    public HnHomeTabLayout(Context context, AttributeSet attrs) {
        super(context, attrs);
        mInflater = LayoutInflater.from(context);
        initView();
    }

    public HnHomeTabLayout(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        mInflater = LayoutInflater.from(context);
        initView();
    }

    public void initView() {
        View view = mInflater.inflate(R.layout.layout_home_bottom_tab, this, false);
        mTvTabName = view.findViewById(R.id.mTvTabName);
        mIvMsgNum = view.findViewById(R.id.mIvMsgNum);
        mIvTab = view.findViewById(R.id.mIvTab);
//        lottieView = view.findViewById(R.id.lottieView);
//        lottieView.setImageAssetsFolder("images/");
//        lottieView.setScaleType(ImageView.ScaleType.CENTER_CROP);
//        lottieView.setRepeatMode(LottieDrawable.RESTART);
//        lottieView.setRepeatCount(0);
//        lottieView.setSpeed(1.8f);
        this.addView(view);

    }

    public void setTabName(int name) {
        if (mTvTabName != null) mTvTabName.setText(name);
    }

    public void showHaveMsg(boolean show) {
        if (mIvMsgNum != null) {
            mIvMsgNum.setVisibility(show ? VISIBLE : GONE);
        }
    }

    public void changeIcon(boolean i) {
        if (mIvTab != null) {
            if (i) {
                RelativeLayout.LayoutParams l = new RelativeLayout.LayoutParams(HnDimenUtil.dp2px(getContext(), 36), HnDimenUtil.dp2px(getContext(), 36));
                l.addRule(RelativeLayout.CENTER_HORIZONTAL);
                l.topMargin = HnDimenUtil.dp2px(getContext(), 1);
                mIvTab.setLayoutParams(l);
            } else {
                int padding = HnDimenUtil.dp2px(getContext(), 1);
                mIvTab.setPadding(padding, padding, padding, padding);
            }
        }
    }

    //未选中
    public void selectTab(boolean select, int res) {
        if (mTvTabName != null) {
            mTvTabName.setSelected(select);
        }
//        if (lottieView != null){
//            lottieView.setVisibility(View.INVISIBLE);
//            lottieView.pauseAnimation();
//        }
        if (mIvTab != null) {
            mIvTab.setVisibility(View.VISIBLE);
            mIvTab.setImageResource(res);
        }
    }

    //选中
    public void selectTabSelect(boolean select, int pic_res, String anim_res) {
        if (mTvTabName != null) {
            mTvTabName.setSelected(select);
        }
        if (mIvTab != null) {
            mIvTab.setVisibility(View.INVISIBLE);
        }
//        if (lottieView != null){
//            lottieView.setVisibility(View.VISIBLE);
//            lottieView.setAnimation("menu/" + anim_res);
//            lottieView.addAnimatorListener(new Animator.AnimatorListener() {
//                @Override
//                public void onAnimationStart(Animator animation) { }
//                @Override
//                public void onAnimationEnd(Animator animation) {
//                    if(mIvTab != null){
//                        mIvTab.setVisibility(View.VISIBLE);
//                        mIvTab.setImageResource(pic_res);
//                    }
//                    if (lottieView != null){
//                        lottieView.setVisibility(View.INVISIBLE);
//                    }
//                }
//                @Override
//                public void onAnimationCancel(Animator animation) { }
//                @Override
//                public void onAnimationRepeat(Animator animation) { }
//            });
//            lottieView.playAnimation();
//        }
    }
}
