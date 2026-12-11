package com.yuyin.live.floatingview;

import android.app.Activity;
import android.view.ViewGroup;
import android.widget.FrameLayout;

import com.reslibrarytwo.bean.HnRoomFloatBean;
import com.yuyin.live.room.model.TtEnterRoomMessageModel;

/**
 */

public interface IFloatingView {

    FloatingView remove();

    FloatingView add(String roomId);

    FloatingView attach(Activity activity);

    FloatingView attach(FrameLayout container);

    FloatingView detach(Activity activity);

    FloatingView detach(FrameLayout container);

    EnFloatingView getView();

    FloatingView setData(HnRoomFloatBean bean);

    FloatingView layoutParams(ViewGroup.LayoutParams params);

    FloatingView listener(MagnetViewListener magnetViewListener);

}
