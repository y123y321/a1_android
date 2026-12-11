package com.hn.library.view.swipecards;

import androidx.recyclerview.widget.RecyclerView;

/**
 * mail: linchen@sogou-inc.com
 */

public interface OnSwipeCardListener<T> {


    void onSwiping(RecyclerView.ViewHolder viewHolder, float dx, float dy, int direction);


    void onSwipedOut(RecyclerView.ViewHolder viewHolder, T t, int direction);


    void onSwipedClear();

}
