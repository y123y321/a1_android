package com.yuyin.live.floatingview;

/**
 * Copyright (C) 2018,  All rights reserved.
 * 项目名称：IMLib
 * 类描述：
 * 创建人：kevinxie
 * 创建时间：2018/2/5 9:45
 * 修改人：
 * 修改时间：2018/2/5 9:45
 * 修改备注：
 * Version:  1.0.0
 */

public interface OnFloatClickListener {
    void onClickCloseFloat(String roomId);

    void onClickFloat(String roomId);

    void onClickOpenMute(boolean open);


}
