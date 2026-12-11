package com.yuyin.live.ui.skill.dialog;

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
import com.hn.library.picker.wheel.OnWheelScrollListener;
import com.hn.library.picker.wheel.WheelView;
import com.hn.library.picker.wheel.adapter.DateWheelTextAdapter;
import com.hn.library.utils.HnDateUtils;
import com.reslibrarytwo.bean.HnOrderTimeSelectBean;
import com.yuyin.live.R;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import butterknife.Unbinder;


/**
 * 修改人：刘勇
 * 修改时间：2017/2/22 16:34
 * 修改备注：
 * Version:  1.0.0
 */

public class HnSkillSureOrderTimeDialog extends AppCompatDialogFragment {

    @BindView(R.id.mWheelDay)
    WheelView mWheelDay;
    @BindView(R.id.mWheelHour)
    WheelView mWheelHour;
    @BindView(R.id.mWheelMin)
    WheelView mWheelMin;
    private BaseActivity mActivity;
    private static HnSkillSureOrderTimeDialog dialog;

    private CalendarDayTextAdapter mDayAdapter;
    private CalendarTextAdapter mHourAdapter, mMinAdapter;
    private List<HnOrderTimeSelectBean> mDayData = new ArrayList<>();
    private List<String> mHourData = new ArrayList<>();
    private List<String> mMinData = new ArrayList<>();


    private String mSelectHour, mSelectMin;
    private HnOrderTimeSelectBean mSelectDay;

    public static HnSkillSureOrderTimeDialog newInstance() {
        dialog = new HnSkillSureOrderTimeDialog();
        Bundle bundle = new Bundle();
        dialog.setArguments(bundle);
        return dialog;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        mActivity = (BaseActivity) getActivity();
    }
    private Unbinder mUnbinder;
    @Override
    public void onDestroyView() {
        super.onDestroyView();
        if(mUnbinder!=null)mUnbinder.unbind();
    }
    @Override
    public Dialog onCreateDialog(Bundle savedInstanceState) {


        View view = View.inflate(mActivity, R.layout.dialog_skill_sure_order_time, null);
        mUnbinder= ButterKnife.bind(this, view);
        mWheelDay.setCyclic(false);
        mWheelHour.setCyclic(false);
        mWheelMin.setCyclic(false);


        initAdapter();

        Dialog dialog = new Dialog(mActivity, R.style.PXBottomDialog);
        dialog.setContentView(view);
        Window window = dialog.getWindow();
        window.setGravity(Gravity.BOTTOM);
        WindowManager.LayoutParams params = window.getAttributes();
        params.width = (mActivity.getWindowManager().getDefaultDisplay().getWidth());
//        params.height = (int) (mActivity.getWindowManager().getDefaultDisplay().getWidth() * 0.8);
        window.setAttributes(params);
        return dialog;
    }

    private void initHourData(String hour) {
        mHourData.clear();

        for (int i = 0; i < 24; i++) {
            try {
                if (Integer.parseInt(hour) < i) {
                    if (i < 10) {
                        mHourData.add("0" + i);
                    } else {
                        mHourData.add(i + "");
                    }
                }
            } catch (Exception e) {
                if (i < 10) {
                    mHourData.add("0" + i);
                } else {
                    mHourData.add(i + "");
                }
            }
        }


    }

    private void initAdapter() {
        long timeMillis = System.currentTimeMillis() / 1000;
        mDayData.clear();
        mDayData.add(new HnOrderTimeSelectBean(HnDateUtils.dateFormat(timeMillis + "", "yyyy-MM-dd"), true, timeMillis));
        mDayData.add(new HnOrderTimeSelectBean(HnDateUtils.dateFormat((timeMillis + 60 * 60 * 24) + "", "yyyy-MM-dd"), false, timeMillis + 60 * 60 * 24));
        mDayAdapter = new CalendarDayTextAdapter(mActivity, mDayData, 0);
        mWheelDay.setVisibleItems(3);
        mWheelDay.setViewAdapter(mDayAdapter);
        mWheelDay.setCurrentItem(0);
        mSelectDay = mDayData.get(0);

        if (mSelectDay.isToday()) {
            initHourData(HnDateUtils.dateFormat(mSelectDay.getTimestamp() + "", "HH"));
        } else {
            initHourData("-1");
        }
        mHourAdapter = new CalendarTextAdapter(mActivity, mHourData, 0);
        mWheelHour.setVisibleItems(3);
        mWheelHour.setViewAdapter(mHourAdapter);
        mWheelHour.setCurrentItem(0);
        mSelectHour = mHourData.get(0);

        mMinData.clear();
        mMinData.add("00");
        mMinData.add("15");
        mMinData.add("30");
        mMinData.add("45");
        mMinAdapter = new CalendarTextAdapter(mActivity, mMinData, 0);
        mWheelMin.setVisibleItems(3);
        mWheelMin.setViewAdapter(mMinAdapter);
        mWheelMin.setCurrentItem(0);
        mSelectMin = mMinData.get(0);

        mWheelDay.addChangingListener(new OnWheelChangedListener() {

            @Override
            public void onChanged(WheelView wheel, int oldValue, int newValue) {
                mSelectDay = mDayData.get(wheel.getCurrentItem());
                setTextViewSize(mSelectDay.isToday() ? "今天" : "明天", mDayAdapter);
                if (mSelectDay.isToday()) {
                    initHourData(HnDateUtils.dateFormat(mSelectDay.getTimestamp() + "", "HH"));
                } else {
                    initHourData("-1");
                }
                mSelectHour = mHourData.get(0);
                mHourAdapter = new CalendarTextAdapter(mActivity, mHourData, 0);
                mWheelHour.setVisibleItems(3);
                mWheelHour.setViewAdapter(mHourAdapter);
                mWheelHour.setCurrentItem(0);
            }
        });
        mWheelDay.addScrollingListener(new OnWheelScrollListener() {
            @Override
            public void onScrollingStarted(WheelView wheel) {
            }

            @Override
            public void onScrollingFinished(WheelView wheel) {
                mSelectDay = mDayData.get(wheel.getCurrentItem());
                setTextViewSize(mSelectDay.isToday() ? "今天" : "明天", mDayAdapter);
            }
        });


        mWheelHour.addChangingListener(new OnWheelChangedListener() {

            @Override
            public void onChanged(WheelView wheel, int oldValue, int newValue) {
                mSelectHour = (String) mHourAdapter.getItemText(wheel.getCurrentItem());
                setTextViewSize(mSelectHour, mHourAdapter);
            }
        });
        mWheelHour.addScrollingListener(new OnWheelScrollListener() {
            @Override
            public void onScrollingStarted(WheelView wheel) {
            }

            @Override
            public void onScrollingFinished(WheelView wheel) {
                mSelectHour = (String) mHourAdapter.getItemText(wheel.getCurrentItem());
                setTextViewSize(mSelectHour, mHourAdapter);
            }
        });


        mWheelMin.addChangingListener(new OnWheelChangedListener() {

            @Override
            public void onChanged(WheelView wheel, int oldValue, int newValue) {
                mSelectMin = (String) mMinAdapter.getItemText(wheel.getCurrentItem());
                setTextViewSize(mSelectMin, mMinAdapter);
            }
        });
        mWheelMin.addScrollingListener(new OnWheelScrollListener() {
            @Override
            public void onScrollingStarted(WheelView wheel) {
            }

            @Override
            public void onScrollingFinished(WheelView wheel) {
                mSelectMin = (String) mMinAdapter.getItemText(wheel.getCurrentItem());
                setTextViewSize(mSelectMin, mMinAdapter);
            }
        });
    }

    public void setTextViewSize(String currentItemText, CalendarTextAdapter adapter) {
        ArrayList<View> arrayList = adapter.getTestViews();
        for (int i = 0; i < arrayList.size(); i++) {
            TextView textvew = (TextView) arrayList.get(i);
            if (currentItemText.equals(textvew.getText().toString())) {
                textvew.setTextColor(Color.BLACK);
            } else {
                textvew.setTextColor(Color.GRAY);
            }
        }
    }

    public void setTextViewSize(String currentItemText, CalendarDayTextAdapter adapter) {
        ArrayList<View> otherList = adapter.getOtherViews();
        for (int i = 0; i < otherList.size(); i++) {
            TextView tempValue = otherList.get(i).findViewById(R.id.tempValue);
            TextView mTvWeek = otherList.get(i).findViewById(R.id.mTvWeek);
            if (currentItemText.equals(tempValue.getText().toString())) {
                tempValue.setTextColor(Color.BLACK);
                mTvWeek.setBackgroundResource(R.drawable.shape_order_select_time_select);
                mTvWeek.setTextColor(0xffCC96FF);
            } else {
                tempValue.setTextColor(Color.GRAY);
                mTvWeek.setBackgroundResource(R.drawable.shape_order_select_time_unselect);
                mTvWeek.setTextColor(0x55CC96FF);
            }
        }

    }





    @OnClick({R.id.mTvCancel, R.id.mTvSure})
    public void onViewClicked(View view) {
        switch (view.getId()) {
            case R.id.mTvCancel:
                break;
            case R.id.mTvSure:
                if (listener != null)
                    listener.sureClick(mSelectDay.getTime(), mSelectHour + ":" + mSelectMin, mSelectDay.getTimestamp());
                break;
        }
        dismissAllowingStateLoss();
    }
    public HnSkillSureOrderTimeDialog setOnServiceTimeSelectListener(OnServiceTimeSelectListener listener) {
        this.listener = listener;
        return dialog;
    }

    private OnServiceTimeSelectListener listener;
    public interface OnServiceTimeSelectListener {
        void sureClick(String day, String time, long timeMillis);
    }


    @Override
    public void show(FragmentManager manager, String tag) {
        try {
            //在每个add事务前增加一个remove事务，防止连续的add
            manager.beginTransaction().remove(this).commitAllowingStateLoss();
            super.show(manager, "serviceTime");
        } catch (Exception e) {
            //同一实例使用不同的tag会异常,这里捕获一下
            e.printStackTrace();
        }

    }


    private class CalendarTextAdapter extends DateWheelTextAdapter {
        List<String> list;

        protected CalendarTextAdapter(Context context, List<String> list, int currentItem) {
            super(context, R.layout.item_order_select_hour, NO_RESOURCE, currentItem, 16, 16);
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

    private class CalendarDayTextAdapter extends DateWheelTextAdapter {
        List<HnOrderTimeSelectBean> list;

        protected CalendarDayTextAdapter(Context context, List<HnOrderTimeSelectBean> list, int currentItem) {
            super(context, R.layout.item_order_select_day, NO_RESOURCE, currentItem, 16, 16);
            this.list = list;
            setItemTextResource(R.id.tempValue);
            setItemTextOtherResource(R.id.mTvWeek);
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
        public CharSequence getItemText(int index) {
            return list.get(index).isToday() ? "今天" : "明天";
        }

        @Override
        protected CharSequence getItemOther(int index) {
            return HnDateUtils.getChinaDayOfWeeks(list.get(index).getTime());
        }
    }
}
