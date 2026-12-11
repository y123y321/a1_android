package com.yuyin.live.room.dialog;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import androidx.fragment.app.FragmentManager;
import androidx.appcompat.app.AppCompatDialogFragment;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;

import com.hn.library.base.BaseActivity;
import com.hn.library.picker.wheel.OnWheelChangedListener;
import com.hn.library.picker.wheel.WheelView;
import com.hn.library.picker.wheel.adapter.DateWheelTextAdapter;
import com.yuyin.live.R;

import java.util.ArrayList;
import java.util.Calendar;

/**
 * 玩柚房间设置冠名
 **/
public class HnRoomDatePickDialog extends AppCompatDialogFragment {


    private BaseActivity mActivity;
    private static HnRoomDatePickDialog dialog;

    private WheelView wvHour;
    private WheelView wvMinute;
    private TextView tvSure;
    private TextView tvLiveTime;

    private ArrayList<String> mHourList = new ArrayList<>();
    private ArrayList<String> mMinuteList = new ArrayList<>();
    private CalendarTextAdapter mHourAdapter;
    private CalendarTextAdapter mMinuteAdapter;

    private final int MAX_DATE_SIZE = 14;
    private final int MIN_DATE_SIZE = 1;

    private String mSelectHour  = "";
    private String mSelectMinute  = "";

    private String textHour = "小时";
    private String textDay = "天数";
    private String textPermanent = "永久";

    private String effective_time = "";//最终提交的时间

    public static HnRoomDatePickDialog newInstance() {
        dialog = new HnRoomDatePickDialog();
        Bundle bundle = new Bundle();
        dialog.setArguments(bundle);
        return dialog;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        mActivity = (BaseActivity) getActivity();
    }

    @Override
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        View view = View.inflate(mActivity, R.layout.dialog_room_date_pick, null);
        initView(view);
        initData();
        initWv();
        initListener();
        mSelectHour = mHourList.get(0);
        mSelectMinute = mMinuteList.get(0);
        mSelectHour = "小时";
        mSelectMinute = "1";
        updateSelectTime();
        return initDialog(view);
    }

    private void initView(View view) {
        wvHour = view.findViewById(R.id.wvHour);
        wvMinute = view.findViewById(R.id.wvMinute);
        tvSure = view.findViewById(R.id.tvSure);
        tvLiveTime = view.findViewById(R.id.tvLiveTime);
    }

    private void initData() {
        initHour();
        initMinute();
    }

    private void initHour() {
        mHourList.add(textHour);
        mHourList.add(textDay);
    }

    private void initMinute() {
        for (int i = 1;i < 13;i++){
            mMinuteList.add("" + i);
            if (i == 12){
                mMinuteList.add(textPermanent);
            }
        }
    }



    private void initWv() {

        mHourAdapter = new CalendarTextAdapter(mActivity,mHourList);
        wvHour.setVisibleItems(3);
        wvHour.setViewAdapter(mHourAdapter);
        wvHour.setCurrentItem(0);

        mMinuteAdapter = new CalendarTextAdapter(mActivity,mMinuteList);
        wvMinute.setVisibleItems(3);
        wvMinute.setViewAdapter(mMinuteAdapter);
        wvMinute.setCurrentItem(0);

        mHourAdapter.setTextSize(14);
        mMinuteAdapter.setTextSize(14);

        initWvListener();
    }

    private void initWvListener() {
        wvHour.addChangingListener(new OnWheelChangedListener() {
            @Override
            public void onChanged(WheelView wheel, int oldValue, int newValue) {
                mSelectHour = mHourList.get(newValue);
                updateSelectTime();
                String currentText = (String) mHourAdapter.getItemText(wheel.getCurrentItem());
                setSelectColor(currentText,mHourAdapter);
            }
        });
        wvMinute.addChangingListener(new OnWheelChangedListener() {
            @Override
            public void onChanged(WheelView wheel, int oldValue, int newValue) {
                mSelectMinute = mMinuteList.get(newValue);
                updateSelectTime();
                String currentText = (String) mMinuteAdapter.getItemText(wheel.getCurrentItem());
                setSelectColor(currentText,mMinuteAdapter);
            }
        });
    }

    private void setSelectColor(String currentItemText, CalendarTextAdapter adapter) {
        ArrayList<View> arrayList = adapter.getTestViews();
        int size = arrayList.size();
        String currentText;
        for (int i = 0; i < size; i++) {
            TextView textvew = (TextView) arrayList.get(i);
            currentText = textvew.getText().toString();
            if (currentItemText.equals(currentText)) {
                textvew.setTextColor(Color.BLACK);
            } else {
                textvew.setTextColor(Color.GRAY);
            }
        }
    }

    @SuppressLint("SetTextI18n")
    private void updateSelectTime(){
        if (textPermanent.equals(mSelectMinute)){
            //永久
            tvLiveTime.setText(textPermanent);
            effective_time = "-1";
            return;
        }
        if (textHour.equals(mSelectHour)){
            //小时，把mSelectMinute转成小时
            int hour = Integer.parseInt(mSelectMinute) + getHour();
            int day = getDay();
            if (hour >= 24){
                day++;
                hour = hour - 24;
            }
            int month = getMonth();
            switch (month){
                case 1:
                case 3:
                case 5:
                case 7:
                case 8:
                case 10:
                case 12:
                    //31天
                    if (day >= 31){
                        month++;
                        day = day - 31;
                        if (day == 0) day = 1;
                    }
                    break;
                case 2:
                    //28天
                    if (day >= 28){
                        month++;
                        day = day - 28;
                        if (day == 0) day = 1;
                    }
                    break;
                case 4:
                case 6:
                case 9:
                case 11:
                    if (day >= 30){
                        month++;
                        day = day - 30;
                        if (day == 0) day = 1;
                    }
                    break;
            }
            int year = getYear();
            if (month >= 12){
                year++;
                month = month - 12;
                if (month == 0) month = 1;
            }
            String m = "";
            if (month < 10){
                m = "0" + month;
            }else {
                m = "" + month;
            }
            String d = "";
            if (day < 10){
                d = "0" + day;
            }else {
                d = "" + day;
            }
            String h = "";
            if (hour < 10){
                h = "0" + hour;
            }else {
                h = "" + hour;
            }
            tvLiveTime.setText(year+"/"+m+"/"+d+" "+h+":"+getMinute());
            effective_time = mSelectMinute;
            return;
        }
        if (textDay.equals(mSelectHour)){
            //天数，把mSelectMinute转成天数
            int day = Integer.parseInt(mSelectMinute) + getDay();
            int month = getMonth();
            switch (month){
                case 1:
                case 3:
                case 5:
                case 7:
                case 8:
                case 10:
                case 12:
                    //31天
                    if (day >= 31){
                        month++;
                        day = day - 31;
                        if (day == 0) day = 1;
                    }
                    break;
                case 2:
                    //28天
                    if (day >= 28){
                        month++;
                        day = day - 28;
                        if (day == 0) day = 1;
                    }
                    break;
                case 4:
                case 6:
                case 9:
                case 11:
                    if (day >= 30){
                        month++;
                        day = day - 30;
                        if (day == 0) day = 1;
                    }
                    break;
            }
            int year = getYear();
            if (month >= 12){
                year++;
                month = month - 12;
                if (month == 0) month = 1;
            }

            String m = "";
            if (month < 10){
                m = "0" + month;
            }else {
                m = "" + month;
            }
            String d = "";
            if (day < 10){
                d = "0" + day;
            }else {
                d = "" + day;
            }
            String h = "";
            int hour = getHour();
            if (hour < 10){
                h = "0" + hour;
            }else {
                h = "" + hour;
            }

            tvLiveTime.setText(year+"/"+m+"/"+d+" "+h+":"+getMinute());
            effective_time = Integer.parseInt(mSelectMinute) * 24 + "";
        }
    }

    private void initListener() {
        tvSure.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dismissAllowingStateLoss();
                if (listener != null){
                    listener.onSureClick(effective_time);
                }
            }
        });
    }

    private Dialog initDialog(View view) {
        Dialog dialog = new Dialog(mActivity, R.style.PXBottomDialog);
        dialog.setContentView(view);
        Window window = dialog.getWindow();
        window.setGravity(Gravity.BOTTOM);
        WindowManager.LayoutParams params = window.getAttributes();
        params.width = (mActivity.getWindowManager().getDefaultDisplay().getWidth());
        window.setAttributes(params);
        return dialog;
    }

    private OnItemClickListener listener;

    public HnRoomDatePickDialog setOnItemClickListener(HnRoomDatePickDialog.OnItemClickListener listener) {
        this.listener = listener;
        return dialog;
    }

    public interface OnItemClickListener {
        void onSureClick(String text);
    }

    @Override
    public void show(FragmentManager manager, String tag) {
        try {
            //在每个add事务前增加一个remove事务，防止连续的add
            manager.beginTransaction().remove(this).commitAllowingStateLoss();
            super.show(manager, tag);
        } catch (Exception e) {
            //同一实例使用不同的tag会异常,这里捕获一下
            e.printStackTrace();
        }

    }

    private static class CalendarTextAdapter extends DateWheelTextAdapter {
        ArrayList<String> list;

        protected CalendarTextAdapter(Context context, ArrayList<String> list) {
            super(context, R.layout.item_date_pick);
            this.list = list;
            setItemTextResource(R.id.tempValue);
        }

        @Override
        public View getItem(int index, View cachedView, ViewGroup parent) {
            View view = super.getItem(index, cachedView, parent);
            return view;
        }

        @Override
        public int getItemsCount() {
            return list.size();
        }
        @Override
        public CharSequence getItemOther(int index) {
            return null;
        }
        @Override
        public CharSequence getItemText(int index) {
            return list.get(index) + "";
        }
    }

    private int getYear() {
        Calendar c = Calendar.getInstance();
        return c.get(Calendar.YEAR);
    }

    private int getMonth() {
        Calendar c = Calendar.getInstance();
        return c.get(Calendar.MONTH) + 1;
    }

    private int getDay() {
        Calendar c = Calendar.getInstance();
        return c.get(Calendar.DATE);
    }

    private int getHour(){
        Calendar c = Calendar.getInstance();
        return c.get(Calendar.HOUR_OF_DAY);
    }

    private String getMinute(){
        Calendar c = Calendar.getInstance();
        int m = c.get(Calendar.MINUTE);
        String minute;
        if (m < 10){
            minute = "0" + m;
        }else {
            minute = m + "";
        }
        return minute;
    }

    private class MyModel {

    }

}