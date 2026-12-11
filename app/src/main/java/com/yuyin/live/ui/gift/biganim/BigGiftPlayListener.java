package com.yuyin.live.ui.gift.biganim;

/**
 * Copyright (C) 2017,  All rights reserved.
 * 项目名称：HiFrameAnimation-master
 * 类描述：大礼物播放监听
 * 创建人：mj
 * 创建时间：2017/10/19 16:52
 * 修改人：Administrator
 * 修改时间：2017/10/19 16:52
 * 修改备注：
 * Version:  1.0.0
 */
public interface BigGiftPlayListener {

    void  onPlayBegin();

    void  onPlayFInish();

    default void onPlayFinish(long generation) {
        onPlayFInish();
    }


}
