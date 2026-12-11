package com.yuramax.module_debug.adapter;


import android.os.Build;
import androidx.annotation.Nullable;

import android.util.SparseBooleanArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.yuramax.module_debug.R;
import com.yuramax.module_debug.bean.LogcatInfo;

import java.util.List;

public class TrackAdapter extends BaseQuickAdapter<LogcatInfo, BaseViewHolder> {

    private static final int MAX_LINE = 4;
    private final SparseBooleanArray mExpandSet = new SparseBooleanArray();

    public TrackAdapter(@Nullable List<LogcatInfo> data) {
        super(R.layout.logcat_item_logcat,data);
    }


    @Override
    protected synchronized void convert(BaseViewHolder helper, LogcatInfo info) {
        TextView mContentView = helper.getView(R.id.tv_log_content);
        TextView mIndexView = helper.getView(R.id.tv_log_index);
        ImageView mExpandView = helper.getView(R.id.iv_log_expand);
        View mLineView = helper.getView(R.id.v_log_line);

        CharSequence text = info.toString();
        mContentView.setText(text);
        final int resourceId;
        switch (info.getLevel()) {
            case "D":
                resourceId = R.color.logcat_level_debug_color;
                break;
            case "I":
                resourceId = R.color.logcat_level_info_color;
                break;
            case "W":
                resourceId = R.color.logcat_level_warn_color;
                break;
            case "E":
                resourceId = R.color.logcat_level_error_color;
                break;
            case "V":
                resourceId = R.color.logcat_level_verbose_color;
                break;
            default:
                resourceId = R.color.logcat_level_other_color;
                break;
        }
        final int textColor;
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            textColor = mContentView.getResources().getColor(resourceId, mContentView.getContext().getTheme());
        } else {
            textColor = mContentView.getResources().getColor(resourceId);
        }
        mContentView.setTextColor(textColor);
        mLineView.setVisibility((helper.getAdapterPosition() == getData().size() - 1) ? View.GONE : View.VISIBLE);

        if (mContentView.getLineCount() - MAX_LINE > 1) {
            if (mExpandSet.get(helper.getAdapterPosition())) {
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.JELLY_BEAN) {
                    if (mContentView.getMaxLines() != Integer.MAX_VALUE) {
                        mContentView.setMaxLines(Integer.MAX_VALUE);
                        mExpandView.setImageResource(R.drawable.logcat_ic_arrows_up);
                    }
                } else {
                    mContentView.setMaxLines(Integer.MAX_VALUE);
                    mExpandView.setImageResource(R.drawable.logcat_ic_arrows_up);
                }
            } else {
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.JELLY_BEAN) {
                    if (mContentView.getMaxLines() != MAX_LINE) {
                        mContentView.setMaxLines(MAX_LINE);
                        mExpandView.setImageResource(R.drawable.logcat_ic_arrows_down);
                    }
                } else {
                    mContentView.setMaxLines(MAX_LINE);
                    mExpandView.setImageResource(R.drawable.logcat_ic_arrows_down);
                }
            }

            mExpandView.setVisibility(View.VISIBLE);
            mIndexView.setVisibility(View.GONE);
        } else {
            mContentView.setMaxLines(Integer.MAX_VALUE);
            mIndexView.setText(String.valueOf(helper.getAdapterPosition() + 1));

            mExpandView.setVisibility(View.GONE);
            mIndexView.setVisibility(View.VISIBLE);
        }
    }

    /**
     * 添加单条数据
     */
    public synchronized void addItem(LogcatInfo item) {
        getData().add(item);
        notifyDataSetChanged();
    }

    /**
     * 清空当前数据
     */
    public synchronized void clearData() {
        mExpandSet.clear();
        getData().clear();
        notifyDataSetChanged();
    }

    public synchronized void onItemClick(int position) {
        boolean expand = mExpandSet.get(position);
        mExpandSet.put(position, !expand);
        notifyDataSetChanged();
    }
}
