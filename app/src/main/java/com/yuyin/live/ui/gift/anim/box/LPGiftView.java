package com.yuyin.live.ui.gift.anim.box;

import static com.hn.library.utils.HnUtils.getPackageName;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.style.ImageSpan;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.OvershootInterpolator;
import android.view.animation.ScaleAnimation;
import android.view.animation.TranslateAnimation;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.core.content.ContextCompat;

import com.bumptech.glide.Glide;
import com.hn.library.config.HnConstants;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.fresco.FrescoImageView;
import com.hn.library.utils.HnPrefUtils;
import com.yuyin.live.R;


public class LPGiftView extends RelativeLayout {
    /**
     * 礼物飞进的动画
     */
    private static TranslateAnimation mGiftLayoutInAnim;
    /**
     * icon缩放的动画
     */
    private static ScaleAnimation mIconScaleAnim;
    /**
     * 用户名飞进的动画
     */
    private static TranslateAnimation mUserNameIn;
    /**
     * 礼物名飞进的动画
     */
    private static TranslateAnimation mGiftNameIn;

    private AnimMessage mAnimMessage;

    private ImageView xCommbo2;
    private FrescoImageView ivgift;

    public LPGiftView(Context context, AnimMessage message) {
        super(context);
        mAnimMessage = message;
        init();
    }

    public LPGiftView(Context context, AttributeSet attrs) {
        super(context, attrs);
        init();
    }

    public LPGiftView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init();
    }
    private  void init(){

        mGiftLayoutInAnim = (TranslateAnimation) AnimationUtils.loadAnimation(getContext(), R.anim.lp_gift_in);
        mIconScaleAnim = (ScaleAnimation) AnimationUtils.loadAnimation(getContext(), R.anim.lp_icon_scale);
        mUserNameIn = (TranslateAnimation) AnimationUtils.loadAnimation(getContext(), R.anim.lp_username_in);
        mGiftNameIn = (TranslateAnimation) AnimationUtils.loadAnimation(getContext(), R.anim.lp_giftname_in);
        LayoutInflater.from(getContext()).inflate(R.layout.lp_item_gift_animal, this);
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        setLayoutParams(lp);

        final TextView giftNumView = (TextView) findViewById(R.id.giftNum);
        final TextView sendUser = (TextView) findViewById(R.id.send_user);
        final TextView giftName = (TextView) findViewById(R.id.gift_name);
        final TextView toUserName = (TextView) findViewById(R.id.toUserName);
        xCommbo2 = (ImageView) findViewById(R.id.xCommbo2);
        final RelativeLayout giftTextContainerLayout = (RelativeLayout) findViewById(R.id.parent);
        FrescoImageView userIcon = (FrescoImageView) findViewById(R.id.user_icon); //赠送者头像
        ivgift = (FrescoImageView) findViewById(R.id.ivgift);
        toUserName.setText(mAnimMessage.getToUserName());
        giftName.setText(String.format(getContext().getResources().getString(R.string.gift_tip),mAnimMessage.getGiftName()));
        sendUser.setText(mAnimMessage.getUserName());
        FrescoExtKt.setControllerDefUrlNoPlace(userIcon, mAnimMessage.getHeadUrl());
        FrescoExtKt.setControllerDefUrlNoPlace(ivgift, mAnimMessage.getGiftLogo());
        userIcon.startAnimation(mIconScaleAnim);
        giftNumView.setTag(1);/*给数量控件设置标记*/
        mAnimMessage.setUpdateTime(System.currentTimeMillis()+ HnPrefUtils.getLong(HnConstants.CALIBRATIONTIME,0)*1000);/*设置时间标记*/
        setTag(mAnimMessage);/*设置view标识*/

        mGiftLayoutInAnim.setAnimationListener(new Animation.AnimationListener() {/*显示动画的监听*/
            @Override
            public void onAnimationStart(Animation animation) {
            }

            @Override
            public void onAnimationEnd(Animation animation) {
                giftNumView.setVisibility(View.VISIBLE);
                giftNumView.setText(getSpannableString(""+giftNumView.getTag()) );
                startComboAnim(giftNumView);
            }

            @Override
            public void onAnimationRepeat(Animation animation) {
            }
        });

        giftTextContainerLayout.startAnimation(mGiftLayoutInAnim);//开始执行显示礼物的动画

    }
    /**
     * 连击动画
     *
     * @param giftNumView
     * @param
     */
    public  void startComboAnim(final View giftNumView) {
        ObjectAnimator anim1 = ObjectAnimator.ofFloat(giftNumView, "scaleX", 1.8f, 1.0f);
        ObjectAnimator anim2 = ObjectAnimator.ofFloat(giftNumView, "scaleY", 1.8f, 1.0f);
        AnimatorSet animSet = new AnimatorSet();
        animSet.setDuration(300);
        animSet.setInterpolator(new OvershootInterpolator());
        animSet.playTogether(anim1, anim2);
        animSet.start();
        animSet.addListener(new Animator.AnimatorListener() {
            @Override
            public void onAnimationStart(Animator animation) {

            }

            @Override
            public void onAnimationEnd(Animator animation) {
                long nowTime = System.currentTimeMillis()+ HnPrefUtils.getLong(HnConstants.CALIBRATIONTIME,0)*1000;
                ((AnimMessage) getTag()).setUpdateTime(nowTime);//设置时间标记
                if((Integer)giftNumView.getTag()>1){
                    xCommbo2.setVisibility(View.VISIBLE);
                }else {
                    xCommbo2.setVisibility(View.GONE);
                }
                giftNumView.setTag( (Integer)giftNumView.getTag()+1);
                if ((Integer) giftNumView.getTag() <= ((AnimMessage) getTag()).getGiftNum()) {
                    ((TextView) giftNumView).setText(getSpannableString("" + giftNumView.getTag()));
                    startComboAnim(giftNumView);
                } else {
                    ((AnimMessage)getTag()).setComboAnimationOver(true);
                }
            }

            @Override
            public void onAnimationCancel(Animator animation) {

            }

            @Override
            public void onAnimationRepeat(Animator animation) {

            }
        });
    }


    private SpannableString getSpannableString(String number){
        SpannableString spannableString = new SpannableString(number);
        for (int i = 0; i < number.length(); i++) {
            int digit = Character.getNumericValue(number.charAt(i));
            Drawable drawable = ContextCompat.getDrawable(getContext(), getResources().getIdentifier("commbo_" + digit, "drawable", getPackageName()));
            drawable.setBounds(0, 0, 42, 60);
            ImageSpan imageSpan = new ImageSpan(drawable, ImageSpan.ALIGN_BOTTOM);
            spannableString.setSpan(imageSpan, i, i + 1, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
        }
        return spannableString;
    }
}
