package com.example.redpacketlibrary.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;

import com.example.redpacketlibrary.R;
import com.example.redpacketlibrary.bean.CountDownTimeModel;
import com.hn.library.picker.wheel.adapter.CountDownWheelTextAdapter;
import com.hn.library.picker.wheel.adapter.DateWheelTextAdapter;
import com.hn.library.view.edit.HnSkinTextView;
import com.wx.wheelview.adapter.BaseWheelAdapter;

import java.util.List;

public class CountDownTimeAdapter extends BaseWheelAdapter<CountDownTimeModel> {

    private Context mContext;
    //标记
    public int selPos=-1;
    public CountDownTimeAdapter(Context context) {
        mContext = context;
    }

    //标记选中的item
    public void setSelectItem(int selPos){
        this.selPos=selPos;
    }

    public CountDownTimeModel getSelectItem(){
        return (CountDownTimeModel)getItem(selPos);
    }

    @Override
    protected View bindView(int position, View convertView, ViewGroup parent) {
        ViewHolder viewHolder;
        if (convertView == null) {
            viewHolder = new ViewHolder();
            convertView = LayoutInflater.from(mContext).inflate(R.layout.adapter_countdown_time_item, null);
            viewHolder.layoutView = (RelativeLayout) convertView.findViewById(R.id.mRl);
            viewHolder.textView = (HnSkinTextView) convertView.findViewById(R.id.mTvTimeItem);
            convertView.setTag(viewHolder);
        } else {
            viewHolder = (ViewHolder) convertView.getTag();
        }
        viewHolder.textView.setText(mList.get(position).getDisplayTime());
        //设置选中item的背景，drawable中创建 R.drawable.gc_item
        if(selPos==position){
            viewHolder.layoutView.setBackgroundResource(R.drawable.countdown_item);
        }else {
            viewHolder.layoutView.setBackgroundResource(0);
        }
        return convertView;
    }

    static class ViewHolder {
        HnSkinTextView textView;
        RelativeLayout layoutView;
    }

}