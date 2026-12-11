package com.yuyin.live.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.CycleInterpolator;
import android.view.animation.TranslateAnimation;

import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;

import com.hn.library.R;
import com.hn.library.userguide.newbieguide.util.ScreenUtils;
import com.hn.library.utils.HnLogUtils;
import com.hn.library.utils.HnUtils;

public class HnTouchWithAnimRecyclerView extends RecyclerView {
    int itemX = 0;
    int itemY = 0;
    int touchDownX = 0;
    int touchDownY = 0;
    int moveX = 0;
    int moveY = 0;
    int dx = 0;
    int dy = 0;
    Context mContext;
    public HnTouchWithAnimRecyclerView(Context context) {
        this(context,null);
    }

    public HnTouchWithAnimRecyclerView(Context context, @Nullable AttributeSet attrs) {
        this(context, attrs,0);
    }

    public HnTouchWithAnimRecyclerView(Context context, @Nullable AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        mContext = context;
    }

    @Override
    public boolean onTouchEvent(MotionEvent e) {
        if (getChildCount() == 0) {
            return super.onTouchEvent(e);
        }
        View view = getChildAt(getChildCount() - 1);

        View nextView = null;

        if(getChildAt(getChildCount() - 2)!=null){
            nextView = getChildAt(getChildCount() - 2);
        }

        switch (e.getAction()){
            case MotionEvent.ACTION_DOWN:
                touchDownX = (int) e.getX();
                touchDownY = (int) e.getY();

                itemX = (int) view.getX();
                itemY = (int) view.getY();

                break;

            case MotionEvent.ACTION_MOVE:
                moveX = (int) e.getX();
                moveY = (int) e.getY();

                dx = moveX-touchDownX;
                dy = moveY-touchDownY;

                view.setX(itemX+dx);
                view.setY(itemY+dy);

                if(nextView!=null){
                    ViewGroup.LayoutParams params = view.getLayoutParams();
                    int width = params.width/6;
                    HnLogUtils.e("HnTouchWithAnimRecyclerView", "width :"+width+'\n'+"params.width :"+params.width);
                    float fraction = calcuFraction(Math.abs(dx),Math.abs(dy),width);
                    NextItemBig(nextView,fraction);
                }
                break;

            case MotionEvent.ACTION_UP:
                ViewGroup.LayoutParams params = view.getLayoutParams();
                int width = params.width/6;
                int height = params.height/6;
                HnLogUtils.e("HnTouchWithAnimRecyclerView", "width :"+width+'\n'+"height :"+height);
                if(isOut(width,height)){
                    HnLogUtils.e("HnTouchWithAnimRecyclerView", "移出");
                    OutAnimation();
                }else {
                    HnLogUtils.e("HnTouchWithAnimRecyclerView", "添加");
                    view.setX(itemX);
                    view.setY(itemY);
                    BackAnimation(view);
                }

                break;
        }

        return super.onTouchEvent(e);
    }

    private void OutAnimation() {

    }

    private void BackAnimation(View view){
        int centerX = ScreenUtils.getScreenWidth(mContext)/2;
        int centerY = ScreenUtils.getScreenHeight(mContext)/2;

        int curX = (int) (view.getX()+HnUtils.dip2px(mContext,100));
        int curY = (int) (view.getY()+HnUtils.dip2px(mContext,100));

        shakeAnimation(1,centerX,centerY,curX,curY);
    }

    public void shakeAnimation(int counts,int centerX,int centerY,int curX,int curY) {
        Animation translateAnimation = new TranslateAnimation((centerX - curX) / 2, 0, (centerY - curY) / 2, 0);
        translateAnimation.setInterpolator(new CycleInterpolator(counts));
        translateAnimation.setDuration(200);
        startAnimation(translateAnimation);
    }

    private void NextItemBig(View view,float fraction) {
        view.setScaleX(fraction);
        view.setScaleY(fraction);
    }

    float calcuFraction(int dx,int dy,int width){
        int distance = (int) Math.sqrt(dx*dx+dy*dy);
        float fraction = 1+0.25f *(distance/width);
        if(fraction>=1.25f){
            return 1.25f;
        }else if(fraction<=1){
            return 1;
        }
        else {
            return fraction;
        }
    }

    public boolean isOut(int width,int height){
        if(Math.abs(dx)> HnUtils.dip2px(mContext,width)||Math.abs(dy)>HnUtils.dip2px(mContext,height)){
            return true;
        }else {
            return false;
        }
    }
}