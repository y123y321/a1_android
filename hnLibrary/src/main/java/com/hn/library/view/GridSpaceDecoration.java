package com.hn.library.view;

import android.graphics.Canvas;
import android.graphics.Rect;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import android.view.View;

/**
 * author : weijun
 * e-mail : 1301892339@qq.com
 * time   : 2020/09/23
 * desc   :
 * version: 1.0
 */
public final class GridSpaceDecoration extends RecyclerView.ItemDecoration {

    private final float mSpace;

    public GridSpaceDecoration(float space) {
        mSpace = space;
    }

    @Override
    public void onDraw(@NonNull Canvas canvas, @NonNull RecyclerView recyclerView, @NonNull RecyclerView.State state) {}

    @Override
    public void getItemOffsets(@NonNull Rect rect, @NonNull View view, RecyclerView recyclerView, @NonNull RecyclerView.State state) {
        rect.left = (int) mSpace;
        rect.right = (int) mSpace;
    }

    @Override
    public void onDrawOver(@NonNull Canvas canvas, @NonNull RecyclerView recyclerView, @NonNull RecyclerView.State state) {}
}
