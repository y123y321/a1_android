package com.hn.library.recycler;

import android.graphics.Rect;
import androidx.recyclerview.widget.RecyclerView;
import android.view.View;

/**
 * Copyright (C) 2016,  All rights reserved.
 * 项目名称：
 * 类描述：RecyclerView_GridView设置item间距
 * 创建人：刘勇
 * 创建时间：2017/2/22 16:22
 * 修改人：刘勇
 * 修改时间：2017/2/22 16:34
 * 修改备注：
 * Version:  1.0.0
 */

public class HnSpacesLinearDecoration extends RecyclerView.ItemDecoration {
    private int space;

    public HnSpacesLinearDecoration(int space) {
        this.space = space;
    }

    @Override
    public void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
        outRect.bottom = 2 * space;
    }


}