package com.hn.library.recycler;

import android.content.Context;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.util.AttributeSet;
import android.view.View;

/**
 */

public class HnLinearLayoutManager extends LinearLayoutManager {
    public HnLinearLayoutManager(Context context) {
        super(context);
    }

    public HnLinearLayoutManager(Context context, int orientation, boolean reverseLayout) {
        super(context, orientation, reverseLayout);
    }

    public HnLinearLayoutManager(Context context, AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);
    }

    @Override
    public void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
        try {
            super.onLayoutChildren(recycler, state);
        } catch (Exception | Error e) {
            e.printStackTrace();
        }
    }

    @Override
    public void detachView(@NonNull View child) {
        try {
            super.detachView(child);
        } catch (Exception | Error e) {
            e.printStackTrace();
        }
    }

    @Override
    public void detachViewAt(int index) {
        try {
            super.detachViewAt(index);
        } catch (Exception | Error e) {
            e.printStackTrace();
        }
    }

    @Override
    public int scrollVerticallyBy(int dy, RecyclerView.Recycler recycler, RecyclerView.State state) {
        try {
            return super.scrollVerticallyBy(dy, recycler, state);
        } catch (Exception | Error e) {
            e.printStackTrace();
        }
        return 0;
    }
}
