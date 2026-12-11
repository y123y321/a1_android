package com.hn.library.view.edit;

import android.content.Context;
import androidx.annotation.DrawableRes;
import androidx.core.content.ContextCompat;

import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.TextView;

import com.hn.library.R;

/**
 * Copyright (C) 2017,  All rights reserved.
 * 项目名称：uLive_v1.0
 * 类描述： 可以设置左侧图标的文字
 * 创建人：Kevin
 * 创建时间：2017/9/29 13:30
 * 修改人：Kevin
 * 修改时间：2017/9/29 13:30
 * 修改备注：
 * Version:  1.0.0
 */
public class HnSkinTextView extends TextView {
    public HnSkinTextView(Context context) {
        super(context);
    }

    public HnSkinTextView(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    public HnSkinTextView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
    }

    public void setLeftDrawable(@DrawableRes int leftRes) {
        setCompoundDrawablesWithIntrinsicBounds(leftRes, 0, 0, 0);
    }

    public void setRightDrawable(@DrawableRes int rightRes) {
        setCompoundDrawablesWithIntrinsicBounds(0, 0, rightRes, 0);
    }

    public void setLeftAndRightDrawable(@DrawableRes int leftRes,@DrawableRes int rightRes) {
        setCompoundDrawablesWithIntrinsicBounds(leftRes, 0, rightRes, 0);
    }

    public void setTopDrawable(@DrawableRes int topRes) {
        setCompoundDrawablesWithIntrinsicBounds(0, topRes, 0, 0);
    }

    public void setBottomDrawable(@DrawableRes int bottomRes) {
        setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, bottomRes);
    }

    public void changeState(@DrawableRes int bottomRes, int color) {
        setCompoundDrawablesWithIntrinsicBounds(0, bottomRes, 0, 0);
        setTextColor(color);
    }


    /**
     * 设置官方标识符图标
     *
     * @param user_group_flg 后台返回的官方标识符
     */
    public void setOfficialFlag(String user_group_flg) {
        //（N=普通用户、S=超管、R=机器人）
        if ("S".equalsIgnoreCase(user_group_flg)) {
            //Returns drawables for the left, top, right, and bottom borders.
            Drawable[] compoundDrawables = getCompoundDrawables();
            setCompoundDrawablesWithIntrinsicBounds(compoundDrawables[0], compoundDrawables[1], ContextCompat.getDrawable(getContext(), R.drawable.icon_room_service), compoundDrawables[3]);
        } else {
            setRightDrawable(0);
        }
    }
}

