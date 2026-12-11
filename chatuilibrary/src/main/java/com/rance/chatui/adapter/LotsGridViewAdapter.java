package com.rance.chatui.adapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.BaseAdapter;

import com.facebook.drawee.drawable.ScalingUtils;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.fresco.FrescoImageView;
import com.rance.chatui.R;
import com.rance.chatui.util.ChatUiUtils;

public class LotsGridViewAdapter extends BaseAdapter {

    public static class LotsItem {
        private int icon;
        private String type;
        private String subType;

        public LotsItem(int icon, String type, String subType) {
            this.icon = icon;
            this.type = type;
            this.subType = subType;
        }

        public int getIcon() {
            return icon;
        }

        public String getType() {
            return type;
        }

        public String getSubType() {
            return subType;
        }
    }

    public static final LotsItem[] items = {
//            new LotsItem(R.drawable.draw_lots_type_1, "draw_lots", "1"),
//            new LotsItem(R.drawable.draw_lots_type_2, "draw_lots", "2"),
//            new LotsItem(R.drawable.draw_lots_type_3, "draw_lots", "3"),
//            new LotsItem(R.drawable.draw_lots_type_4, "draw_lots", "4"),
//            new LotsItem(R.drawable.draw_lots_type_5, "draw_lots", "5"),
            new LotsItem(R.drawable.shaizi6_static, "dice", "1"),
            new LotsItem(R.drawable.finger3_static, "rock_paper_scissors", "1"),
    };

    private int itemWidth;

    public LotsGridViewAdapter(int itemWidth) {
        this.itemWidth = itemWidth;
    }

    @Override
    public int getCount() {
        return items.length;
    }

    @Override
    public Object getItem(int i) {
        return items[i];
    }

    @Override
    public long getItemId(int i) {
        return i;
    }

    @Override
    public View getView(int i, View view, ViewGroup viewGroup) {
        Context context = viewGroup.getContext();
        FrescoImageView iv_emotion = new FrescoImageView(context);
        // 设置内边距
        int spacing = ChatUiUtils.dp2px(context, 5);
        iv_emotion.setPadding(0, spacing, 0, spacing);
        AbsListView.LayoutParams params = new AbsListView.LayoutParams(itemWidth, itemWidth + spacing * 2);
        iv_emotion.setLayoutParams(params);
        iv_emotion.getHierarchy().setActualImageScaleType(ScalingUtils.ScaleType.FIT_CENTER);
        FrescoExtKt.setControllerDefRes(iv_emotion, items[i].icon);
        return iv_emotion;
    }
}
