package com.rance.chatui.adapter.holder;

/**
 * Copyright (C) 2018,  All rights reserved.
 * 项目名称：IMLib
 * 类描述：
 * 创建人：kevinxie
 * 创建时间：2018/2/5 10:26
 * 修改人：
 * 修改时间：2018/2/5 10:26
 * 修改备注：
 * Version:  1.0.0
 */

public interface OnOrderClickListener {
    void onOrderClickListener(int position,int click ,String orderId,boolean toDetail);//-1=left  1=right   0=查看详情
}
