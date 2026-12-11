package com.yuyin.live.ui.community.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;

import com.hn.library.view.roundbutton.RoundButton;
import com.hn.library.view.flowlayout.OnInitSelectedPosition;
import com.reslibrarytwo.model.HnVoiceRecodContentModel;
import com.yuyin.live.R;

import java.util.List;

/**
 */

public class HnVoiceTipAdapter extends BaseAdapter implements OnInitSelectedPosition {

    private Context mContext;
    private List<HnVoiceRecodContentModel.DBean.TopicBean> mDataList;
    private int mCheckPos = -1;

    public HnVoiceTipAdapter(Context context, List<HnVoiceRecodContentModel.DBean.TopicBean> mDataList) {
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
            convertView = LayoutInflater.from(mContext).inflate(R.layout.adapter_voice_tip, null);
            holder.mTvHistory = convertView.findViewById(R.id.mTvHistory);
            convertView.setTag(holder);
        }
        holder = (ViewHolder) convertView.getTag();

        if (position == mCheckPos) {
            holder.mTvHistory.setBtnBackgroundColor(140, 0, 0, 0);
        } else {
            holder.mTvHistory.setBtnBackgroundColor(80, 0, 0, 0);

        }
        holder.mTvHistory.setText("#"+mDataList.get(position).getTopic_name()+"#");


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

    public void setCheckPosition(int pos) {
        mCheckPos = pos;
        notifyDataSetChanged();
    }

}
