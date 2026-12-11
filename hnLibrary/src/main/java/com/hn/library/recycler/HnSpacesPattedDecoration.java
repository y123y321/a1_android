package com.hn.library.recycler;

import android.graphics.Rect;
import android.view.View;

import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.hn.library.utils.HnDimenUtil;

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

public class HnSpacesPattedDecoration extends RecyclerView.ItemDecoration {

    public HnSpacesPattedDecoration() {
    }

    @Override
    public void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
        //不是第一个的格子都设一个左边和底部的间距
        int mScreenWidth = HnDimenUtil.getScreenWidth(view.getContext());
        int bgWidth = HnDimenUtil.dp2px(view.getContext(), 260);
        int marginHorizontal = (mScreenWidth - bgWidth) / 2;

        //由于每行都只有2个，所以第一个都是2的倍数，把左边距设为0
        if (parent.getLayoutManager() instanceof GridLayoutManager) {
            outRect.bottom = 0;
            outRect.top = 0;
            if (parent.getChildLayoutPosition(view) == 0) {
                outRect.left = marginHorizontal + HnDimenUtil.dp2px(view.getContext(), 16);
                outRect.right = 0;
            } else if (parent.getChildLayoutPosition(view) == 1) {
                outRect.left = 0;
                outRect.right = marginHorizontal + HnDimenUtil.dp2px(view.getContext(), 16);
            } else if (parent.getChildLayoutPosition(view) == 2) {
                outRect.left = 0;
                outRect.right = bgWidth / 2 - marginHorizontal - HnDimenUtil.dp2px(view.getContext(), 8);
            } else if (parent.getChildLayoutPosition(view) == 3) {
                outRect.left = bgWidth / 2 - marginHorizontal - HnDimenUtil.dp2px(view.getContext(), 8);
                outRect.right = 0;
            } else if (parent.getChildLayoutPosition(view) == 4) {
                outRect.left = marginHorizontal + HnDimenUtil.dp2px(view.getContext(), 16);
                outRect.right = 0;
            } else {
                outRect.left = 0;
                outRect.right = marginHorizontal + HnDimenUtil.dp2px(view.getContext(), 16);
            }
        }
    }


}