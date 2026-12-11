package com.rance.chatui.util;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.style.ClickableSpan;
import android.util.Log;
import android.view.View;

/**
 * Copyright (C) 2018,  All rights reserved.
 * 项目名称：IMLib
 * 类描述：
 * 创建人：kevinxie
 * 创建时间：2018/2/6 10:26
 * 修改人：
 * 修改时间：2018/2/6 10:26
 * 修改备注：
 * Version:  1.0.0
 */

public class PhoneSpan extends ClickableSpan {

    private String mPhoneNum;

    public PhoneSpan(String phoneNum) {
        mPhoneNum = phoneNum;
    }

    @Override
    public void onClick(View widget) {
        Intent intent = new Intent(Intent.ACTION_DIAL, Uri.parse("tel:" + mPhoneNum));
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
        Context context = widget.getContext();
        try {
            context.startActivity(intent);
        } catch (ActivityNotFoundException e) {
            Log.w("PhoneSpan", "phoneNumber was not found for intent, " + intent.toString());
        }
    }
}
