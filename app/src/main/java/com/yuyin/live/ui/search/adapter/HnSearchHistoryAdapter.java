package com.yuyin.live.ui.search.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;

import com.hn.library.view.roundbutton.RoundButton;
import com.hn.library.view.flowlayout.OnInitSelectedPosition;
import com.yuyin.live.R;

import java.util.List;

/**
 */

public class HnSearchHistoryAdapter extends BaseAdapter implements OnInitSelectedPosition {

    private Context mContext;
    private List<String> mDataList;

    public HnSearchHistoryAdapter(Context context, List<String> mDataList) {
        this.mContext = context;
        this.mDataList = mDataList;
    }

    @Override
    public int getCount() {
        return mDataList.size();
    }

    @Override
    public Object getItem(int position) {
        return mDataList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        ViewHolder holder;
        if (convertView == null) {
            holder = new ViewHolder();
            convertView = LayoutInflater.from(mContext).inflate(R.layout.adapter_search_history, null);
            holder.mTvHistory = convertView.findViewById(R.id.mTvHistory);
            convertView.setTag(holder);
        }
        holder = (ViewHolder) convertView.getTag();
        holder.mTvHistory.setText(mDataList.get(position));

        return convertView;
    }

    static class ViewHolder {
        RoundButton mTvHistory;
    }


    @Override
    public boolean isSelectedPosition(int position) {
        if (position % 2 == 0) {
            return true;
        }
        return false;
    }


}
