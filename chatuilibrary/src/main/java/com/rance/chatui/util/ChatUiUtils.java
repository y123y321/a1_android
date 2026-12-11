package com.rance.chatui.util;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.NinePatch;
import android.graphics.Rect;
import android.graphics.drawable.NinePatchDrawable;
import android.text.TextUtils;
import android.view.View;

import com.hn.library.fresco.FrescoConfig;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.glide.GlideUtil;
import com.hn.library.utils.HnKeyboardUtil;
import com.hn.library.fresco.FrescoImageView;
import com.rance.chatui.widget.EmotionInputDetector;
import com.reslibrarytwo.bean.HnUserBubbleGifListBean;

import java.text.SimpleDateFormat;

import static com.hn.library.fresco.FrescoExtKt.Width_Size_Max;

/**
 * 作者：Rance on 2016/12/20 16:41
 * 邮箱：rance935@163.com
 */
public class ChatUiUtils {
    /**
     * dp转px
     *
     * @param context
     * @param dp
     * @return
     */
    public static int dp2px(Context context, float dp) {
        float density = context.getResources().getDisplayMetrics().density;
        return (int) (dp * density + 0.5F);
    }

    /**
     * 返回当前时间的格式为 yyyyMMddHHmmss
     *
     * @return
     */
    public static String getCurrentTime() {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMddHHmmss");
        return sdf.format(System.currentTimeMillis());
    }

    //毫秒转秒
    public static String long2String(long time) {
        //毫秒转秒
        int sec = (int) time / 1000;
        int min = sec / 60;    //分钟
        sec = sec % 60;        //秒
        if (min < 10) {    //分钟补0
            if (sec < 10) {    //秒补0
                return "0" + min + ":0" + sec;
            } else {
                return "0" + min + ":" + sec;
            }
        } else {
            if (sec < 10) {    //秒补0
                return min + ":0" + sec;
            } else {
                return min + ":" + sec;
            }
        }
    }

    /**
     * 毫秒转化时分秒毫秒
     *
     * @param ms
     * @return
     */
    public static String formatTime(Long ms) {
        ms = ms * 1000;
        Integer ss = 1000;
        Integer mi = ss * 60;
        Integer hh = mi * 60;
        Integer dd = hh * 24;

        Long day = ms / dd;
        Long hour = (ms - day * dd) / hh;
        Long minute = (ms - day * dd - hour * hh) / mi;
        Long second = (ms - day * dd - hour * hh - minute * mi) / ss;

        StringBuffer sb = new StringBuffer();
        if (day > 0) {
            sb.append(day + "d");
        }
        if (hour > 0) {
            sb.append(hour + "h");
        }
        if (minute > 0) {
            sb.append(minute + "′");
        }
        if (second > 0) {
            sb.append(second + "″");
        }
        return sb.toString();
    }


    public static void saveKeyboardHeight(Activity context) {
        new HnKeyboardUtil(context).setOnKeyboardChangeListener(new HnKeyboardUtil.KeyboardChangeListener() {
            @Override
            public void onKeyboardShow(int keyboardHight) {
                if (keyboardHight >500) {
//                    keyboardHight = 600;
                    EmotionInputDetector.setSoftInputHeight( keyboardHight);
                }
            }

            @Override
            public void onKeyboardHide() {

            }
        });
    }

    /**
     * 创建不会受原始位图固有尺寸影响的可拉伸气泡背景。
     */
    public static NinePatchDrawable createBubbleDrawable(Bitmap resource) {
        byte[] sourceChunk = resource.getNinePatchChunk();
        byte[] chunk = NinePatch.isNinePatchChunk(sourceChunk)
                ? sourceChunk
                : GlideUtil.createNinePic(resource.getWidth(), resource.getHeight());
        return new NinePatchDrawable(resource, chunk, new Rect(), null) {
            @Override
            public int getIntrinsicWidth() {
                return -1;
            }

            @Override
            public int getIntrinsicHeight() {
                return -1;
            }

            @Override
            public int getMinimumWidth() {
                return 0;
            }

            @Override
            public int getMinimumHeight() {
                return 0;
            }
        };
    }


    public static void setBubbleGif(HnUserBubbleGifListBean bean,
                                    FrescoImageView mIvLeftTop, FrescoImageView mIvLeftBottom,
                                    FrescoImageView mIvRightTop, FrescoImageView mIvRightBottom,
                                    FrescoImageView mIvBigLeftBottom, FrescoImageView mIvBigRightBottom) {
        if (mIvLeftTop == null || mIvRightBottom == null) return;
        if (bean == null) {
            mIvLeftTop.setVisibility(View.GONE);
            mIvLeftBottom.setVisibility(View.GONE);
            mIvRightTop.setVisibility(View.GONE);
            mIvRightBottom.setVisibility(View.GONE);
            mIvBigLeftBottom.setVisibility(View.GONE);
            mIvBigRightBottom.setVisibility(View.GONE);
            return;
        }


        if (!TextUtils.isEmpty(bean.getLeft_top())) {
            mIvLeftTop.setVisibility(View.VISIBLE);
            FrescoExtKt.setControllerDefUrlNoPlace(mIvLeftTop, bean.getLeft_top(), Width_Size_Max);
        } else {
            mIvLeftTop.setVisibility(View.GONE);
        }

        if (!TextUtils.isEmpty(bean.getLeft_bottom())) {
            mIvLeftBottom.setVisibility(View.VISIBLE);
            FrescoExtKt.setControllerDefUrlNoPlace(mIvLeftBottom, bean.getLeft_bottom(), Width_Size_Max);
        } else {
            mIvLeftBottom.setVisibility(View.GONE);
        }

        if (!TextUtils.isEmpty(bean.getRight_top())) {
            mIvRightTop.setVisibility(View.VISIBLE);
            FrescoExtKt.setControllerDefUrlNoPlace(mIvRightTop, bean.getRight_top(), Width_Size_Max);
        } else {
            mIvRightTop.setVisibility(View.GONE);
        }

        if (!TextUtils.isEmpty(bean.getRight_bottom())) {
            mIvRightBottom.setVisibility(View.VISIBLE);
            FrescoExtKt.setControllerDefUrlNoPlace(mIvRightBottom, bean.getRight_bottom(), Width_Size_Max);
        } else {
            mIvRightBottom.setVisibility(View.GONE);
        }


        if (!TextUtils.isEmpty(bean.getLeft_bottom_2())) {
            mIvBigLeftBottom.setVisibility(View.VISIBLE);
            FrescoExtKt.setControllerDefUrlNoPlace(mIvBigLeftBottom, bean.getLeft_bottom_2(), Width_Size_Max);
        } else {
            mIvBigLeftBottom.setVisibility(View.GONE);
        }
        if (!TextUtils.isEmpty(bean.getRight_bottom_2())) {
            mIvBigRightBottom.setVisibility(View.VISIBLE);
            FrescoExtKt.setControllerDefUrlNoPlace(mIvBigRightBottom, bean.getRight_bottom_2(), Width_Size_Max);
        } else {
            mIvBigRightBottom.setVisibility(View.GONE);
        }
    }

    public static String getChatTime(String time) {
        try{
            long seconds=Long.parseLong(time);
            if (seconds == 0) return "00:00";
            long hour = seconds / 60 / 60;
            long minute = (seconds - hour * 60 * 60) / 60;
            long sec = (seconds - hour * 60 * 60) - minute * 60;
            if (hour == 0) {
                return ((minute < 10) ? ("0" + minute) : minute) + ":" + ((sec < 10) ? ("0" + sec) : sec);
            } else {
                return ((hour < 10) ? ("0" + hour) : hour) + ":" + ((minute < 10) ? ("0" + minute) : minute) + ":" + ((sec < 10) ? ("0" + sec) : sec);
            }
        }catch (Exception e){
            return "00:00";
        }

    }
}
