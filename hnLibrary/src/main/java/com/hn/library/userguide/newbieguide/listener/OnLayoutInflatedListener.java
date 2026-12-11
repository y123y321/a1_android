package com.hn.library.userguide.newbieguide.listener;

import android.view.View;

import com.hn.library.userguide.newbieguide.core.Controller;


/**
 * <p>
 * 用于引导层布局初始化
 */

public interface OnLayoutInflatedListener {

    /**
     * @param view       {@link com.hn.library.userguide.newbieguide.model.GuidePage#setLayoutRes(int, int...)}方法传入的layoutRes填充后的view
     * @param controller {@link Controller}
     */
    void onLayoutInflated(View view, Controller controller);
}
