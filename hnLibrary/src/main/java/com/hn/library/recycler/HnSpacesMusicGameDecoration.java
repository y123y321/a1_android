package com.hn.library.recycler;

import android.graphics.Rect;
import androidx.recyclerview.widget.GridLayoutManager;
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

public class HnSpacesMusicGameDecoration extends RecyclerView.ItemDecoration {
    private int space;

    public HnSpacesMusicGameDecoration(int space) {
        this.space = space;
    }


    @Override
    public void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
        //不是第一个的格子都设一个左边和底部的间距

        //由于每行都只有2个，所以第一个都是2的倍数，把左边距设为0
        if (parent.getLayoutManager() instanceof GridLayoutManager) {
            if (parent.getChildLayoutPosition(view)<3) {
                outRect.bottom = space;
            } else  {
                outRect.top = space;
            }
        }
    }


}