package com.yuyin.live.live.dialog;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.Context;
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
 * 直播房间设置时间选择
 **/
public class HnLiveRoomSetDatePickDialog extends AppCompatDialogFragment {


    private BaseActivity mActivity;
    private static HnLiveRoomSetDatePickDialog dialog;

    private WheelView wvDate;
    private WheelView wvHour;
    private WheelView wvMinute;
    private TextView tvSure;
    private TextView tvLiveTime;

    private ArrayList<String> mDateList = new ArrayList<>();
    private ArrayList<String> mHourList = new ArrayList<>();
    private ArrayList<String> mMinuteList = new ArrayList<>();
    private CalendarTextAdapter mDateAdapter;
    private CalendarTextAdapter mHourAdapter;
    private CalendarTextAdapter mMinuteAdapter;

    private final int MAX_DATE_SIZE = 14;
    private final int MIN_DATE_SIZE = 1;

    private String mSelectDate  = "";
    private String mSelectHour  = "";
    private String mSelectMinute  = "";

    public static HnLiveRoomSetDatePickDialog newInstance() {
        dialog = new HnLiveRoomSetDatePickDialog();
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
        View view = View.inflate(mActivity, R.layout.dialog_live_room_date_pick, null);
        initView(view);
        initData();
        initWv();
        initListener();
        mSelectDate = mDateList.get(0);
        mSelectHour = mHourList.get(0);
        mSelectMinute = mMinuteList.get(0);
        return initDialog(view);
    }

    private void initView(View view) {
        wvDate = view.findViewById(R.id.wvDate);
        wvHour = view.findViewById(R.id.wvHour);
        wvMinute = view.findViewById(R.id.wvMinute);
        tvSure = view.findViewById(R.id.tvSure);
        tvLiveTime = view.findViewById(R.id.tvLiveTime);
    }

    private void initData() {
        for (int i = 0;i < 60;i++){
            initDate(i);
            initHour(i);
            initMinute(i);
        }
    }

    private void initDate(int i) {
        if (i > MAX_DATE_SIZE){
            return;
        }
        int month = getMonth(0);
        if (month > 12){
            month = month - 12;
        }
        int day = getDay(i);
        if (day > 31){
            day = day - 31;
            month = month + 1;
            if (month > 12){
                month = month - 12;
            }
        }
        String date = month + "月" + day + "日";
        if (i == 0){
            mDateList.add("现在");
        }else {
            mDateList.add(date);
        }
    }

    private void initHour(int i) {
        if (i > 24){
            return;
        }
        int hour = getHour(i);
        if (hour > 24){
            hour = hour - 24;
        }
        if (hour < 10){
            mHourList.add("0" + hour);
        }else {
            mHourList.add(hour + "");
        }
    }

    private void initMinute(int i) {
        int minute = getMinute(i);
        if (minute > 60){
            minute = minute - 60;
        }
        if (minute < 10){
            mMinuteList.add("0" + minute);
        }else {
            mMinuteList.add(minute + "");
        }

    }



    private void initWv() {
        mDateAdapter = new CalendarTextAdapter(mActivity,mDateList);
        wvDate.setVisibleItems(3);
        wvDate.setViewAdapter(mDateAdapter);
        wvDate.setCurrentItem(0);

        mHourAdapter = new CalendarTextAdapter(mActivity,mHourList);
        wvHour.setVisibleItems(3);
        wvHour.setViewAdapter(mHourAdapter);
        wvHour.setCurrentItem(0);

        mMinuteAdapter = new CalendarTextAdapter(mActivity,mMinuteList);
        wvMinute.setVisibleItems(3);
        wvMinute.setViewAdapter(mMinuteAdapter);
        wvMinute.setCurrentItem(0);

        mDateAdapter.setTextSize(14);
        mHourAdapter.setTextSize(14);
        mMinuteAdapter.setTextSize(14);

        initWvListener();
    }

    private void initWvListener() {
        wvDate.addChangingListener(new OnWheelChangedListener() {
            @Override
            public void onChanged(WheelView wheel, int oldValue, int newValue) {
                mSelectDate = mDateList.get(newValue);
                updateSelectTime();
            }
        });
        wvHour.addChangingListener(new OnWheelChangedListener() {
            @Override
            public void onChanged(WheelView wheel, int oldValue, int newValue) {
                mSelectHour = mHourList.get(newValue);
                updateSelectTime();
            }
        });
        wvMinute.addChangingListener(new OnWheelChangedListener() {
            @Override
            public void onChanged(WheelView wheel, int oldValue, int newValue) {
                mSelectMinute = mMinuteList.get(newValue);
                updateSelectTime();
            }
        });
    }

    @SuppressLint("SetTextI18n")
    private void updateSelectTime(){
        tvLiveTime.setText(mSelectDate + " " + mSelectHour + ":" + mSelectMinute);
    }

    private void initListener() {
        tvSure.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dismissAllowingStateLoss();
                if (listener != null){
                    listener.onSureClick(tvLiveTime.getText().toString());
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

    public HnLiveRoomSetDatePickDialog setOnItemClickListener(HnLiveRoomSetDatePickDialog.OnItemClickListener listener) {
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

    private int getMonth(int add) {
        Calendar c = Calendar.getInstance();
        return c.get(Calendar.MONTH) + 1 + add;
    }

    private int getDay(int add) {
        Calendar c = Calendar.getInstance();
        return c.get(Calendar.DATE) + add;
    }

    private int getHour(int add){
        Calendar c = Calendar.getInstance();
        return c.get(Calendar.HOUR_OF_DAY) + add;
    }

    private int getMinute(int add){
        Calendar c = Calendar.getInstance();
        return c.get(Calendar.MINUTE) + add;
    }
}