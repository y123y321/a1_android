package com.hn.library.banner.convenientbanner.listener;

import androidx.recyclerview.widget.RecyclerView;

/**
 */

public interface OnPageChangeListener {
    void onScrollStateChanged(RecyclerView recyclerView, int newState);
    void onScrolled(RecyclerView recyclerView, int dx, int dy);
    void onPageSelected(int index);
}
