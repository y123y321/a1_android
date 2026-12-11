package com.hn.library.userguide.newbieguide.listener;

/**
 * <p>
 * 引导页改变的监听
 */

public interface OnPageChangedListener {
    /**
     * @param page 当前引导页的position，第一页为0
     */
    void onPageChanged(int page);
}
