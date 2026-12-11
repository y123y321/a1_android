package com.yuyin.live.room.view.giftMarquee;

import android.content.Context;
import android.content.res.TypedArray;
import androidx.annotation.AnimRes;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.TextView;
import android.widget.ViewFlipper;


import com.hn.library.control.HnAppConfigUtil;
import com.hn.library.fresco.FrescoExtKt;
import com.yuyin.live.R;

import java.util.ArrayList;
import java.util.List;

/**
 */
public class MarqueeView extends ViewFlipper {

    private int interval = 3000;
    private boolean hasSetAnimDuration = false;
    private int animDuration = 1000;

    private int direction = DIRECTION_BOTTOM_TO_TOP;
    private static final int DIRECTION_BOTTOM_TO_TOP = 0;
    private static final int DIRECTION_TOP_TO_BOTTOM = 1;
    private static final int DIRECTION_RIGHT_TO_LEFT = 2;
    private static final int DIRECTION_LEFT_TO_RIGHT = 3;


    @AnimRes
    private int inAnimResId = R.anim.anim_bottom_in;
    @AnimRes
    private int outAnimResId = R.anim.anim_top_out;

    private List<HnGiftMarqueeBean> messages = new ArrayList<>();
    private OnItemClickListener onItemClickListener;

    public MarqueeView(Context context) {
        this(context, null);
    }

    public MarqueeView(Context context, AttributeSet attrs) {
        super(context, attrs);
        init(context, attrs, 0);
    }

    private void init(Context context, AttributeSet attrs, int defStyleAttr) {
        TypedArray typedArray = context.obtainStyledAttributes(attrs, R.styleable.MarqueeViewStyle, defStyleAttr, 0);

        interval = typedArray.getInteger(R.styleable.MarqueeViewStyle_mvInterval, interval);
        hasSetAnimDuration = typedArray.hasValue(R.styleable.MarqueeViewStyle_mvAnimDuration);
        animDuration = typedArray.getInteger(R.styleable.MarqueeViewStyle_mvAnimDuration, animDuration);


        if (typedArray.hasValue(R.styleable.MarqueeViewStyle_mvDirection)) {
            direction = typedArray.getInt(R.styleable.MarqueeViewStyle_mvDirection, direction);
            switch (direction) {
                case DIRECTION_BOTTOM_TO_TOP:
                    inAnimResId = R.anim.anim_bottom_in;
                    outAnimResId = R.anim.anim_top_out;
                    break;
                case DIRECTION_TOP_TO_BOTTOM:
                    inAnimResId = R.anim.anim_top_in;
                    outAnimResId = R.anim.anim_bottom_out;
                    break;
                case DIRECTION_RIGHT_TO_LEFT:
                    inAnimResId = R.anim.anim_right_in;
                    outAnimResId = R.anim.anim_left_out;
                    break;
                case DIRECTION_LEFT_TO_RIGHT:
                    inAnimResId = R.anim.anim_left_in;
                    outAnimResId = R.anim.anim_right_out;
                    break;
            }
        } else {
            inAnimResId = R.anim.anim_bottom_in;
            outAnimResId = R.anim.anim_top_out;
        }

        typedArray.recycle();
        setFlipInterval(interval);
    }

    /**
     * 根据字符串列表，启动翻页公告
     *
     * @param messages 字符串列表
     */
    public void startWithList(List<HnGiftMarqueeBean> messages) {
        startWithList(messages, inAnimResId, outAnimResId);
    }


    public void addWithData(HnGiftMarqueeBean bean) {
        if (messages != null) messages.add(bean);
    }

    public void startWith() {
        if (!isFlipping())
            postStart(inAnimResId, outAnimResId);
    }

    /**
     * 根据字符串列表，启动翻页公告
     *
     * @param messages     字符串列表
     * @param inAnimResId  进入动画的resID
     * @param outAnimResID 离开动画的resID
     */
    public void startWithList(List<HnGiftMarqueeBean> messages, @AnimRes int inAnimResId, @AnimRes int outAnimResID) {
        if (messages == null || messages.size() < 1) return;
        setMessages(messages);
        postStart(inAnimResId, outAnimResID);
    }

    private void postStart(final @AnimRes int inAnimResId, final @AnimRes int outAnimResID) {
        post(new Runnable() {
            @Override
            public void run() {
                start(inAnimResId, outAnimResID);
            }
        });
    }


    private boolean isAnimStart = false;

    private void start(final @AnimRes int inAnimResId, final @AnimRes int outAnimResID) {
        removeAllViews();
        clearAnimation();
        // 检测数据源
        if (messages == null || messages.isEmpty()) {
            return;
        }
        addView(createTextView(messages.get(0)));

        if (messages.size() > 1) {
            setInAndOutAnimation(inAnimResId, outAnimResID);
            startFlipping();
        }

        if (getInAnimation() != null) {
            getInAnimation().setAnimationListener(new Animation.AnimationListener() {
                @Override
                public void onAnimationStart(Animation animation) {
                    if (isAnimStart) {
                        animation.cancel();
                    }
                    isAnimStart = true;
                }

                @Override
                public void onAnimationEnd(Animation animation) {
                    if (messages.size() > 1) {
                        messages.remove(0);
                        View view = createTextView(messages.get(0));
                        if (view.getParent() == null) {
                            addView(view);
                        }
                    } else {
                        stopFlipping();
                        if (messages.size() == 1)
                            messages.remove(0);
                    }
                    isAnimStart = false;
                }

                @Override
                public void onAnimationRepeat(Animation animation) {
                }
            });
        }
    }

    private View createTextView(HnGiftMarqueeBean marqueeItem) {
        View view = getChildAt((getDisplayedChild() + 1) % 3);
        if (view == null) {
            view = LayoutInflater.from(getContext()).inflate(R.layout.layout_room_gift_marquee, null);
        }
        if (view.getLayoutParams() != null)
            view.getLayoutParams().width = LayoutParams.WRAP_CONTENT;
        ((TextView) view.findViewById(R.id.mTvSendName)).setText(marqueeItem.getSendName());
        ((TextView) view.findViewById(R.id.mTvIncomeName)).setText(marqueeItem.getIncomeName());
        ((TextView) view.findViewById(R.id.mTvGiftName)).setText(marqueeItem.getGiftName());
        ((TextView) view.findViewById(R.id.mTvGiftNum)).setText("(" + marqueeItem.getGiftCoin() +
                HnAppConfigUtil.getmConfihBean().getCoin_name() + ") x" + marqueeItem.getGiftNum());
        FrescoExtKt.setControllerOriginal(view.findViewById(R.id.mIvGift), marqueeItem.getGiftLogo());
        view.setTag(marqueeItem.hashCode());
        return view;
    }

    public int getPosition() {
        return (int) getCurrentView().getTag();
    }

    public List<HnGiftMarqueeBean> getMessages() {
        return messages;
    }

    public void setMessages(List<HnGiftMarqueeBean> messages) {
        this.messages = messages;
    }

    public void setOnItemClickListener(OnItemClickListener onItemClickListener) {
        this.onItemClickListener = onItemClickListener;
    }

    public interface OnItemClickListener {
        void onItemClick(int position, TextView textView);
    }

    /**
     * 设置进入动画和离开动画
     *
     * @param inAnimResId  进入动画的resID
     * @param outAnimResID 离开动画的resID
     */
    private void setInAndOutAnimation(@AnimRes int inAnimResId, @AnimRes int outAnimResID) {
        Animation inAnim = AnimationUtils.loadAnimation(getContext(), inAnimResId);
        if (hasSetAnimDuration) inAnim.setDuration(animDuration);
        setInAnimation(inAnim);

        Animation outAnim = AnimationUtils.loadAnimation(getContext(), outAnimResID);
        if (hasSetAnimDuration) outAnim.setDuration(animDuration);
        setOutAnimation(outAnim);
    }

}
