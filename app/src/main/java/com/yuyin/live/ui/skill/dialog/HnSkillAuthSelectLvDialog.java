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
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.picker.wheel.OnWheelChangedListener;
import com.hn.library.picker.wheel.OnWheelScrollListener;
import com.hn.library.picker.wheel.WheelView;
import com.hn.library.picker.wheel.adapter.DateWheelTextAdapter;
import com.hn.library.utils.HnUiUtils;
import com.yuyin.live.R;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import butterknife.Unbinder;


/**
 * 下单选择优惠券
 * Version:  1.0.0
 */

public class HnSkillAuthSelectLvDialog extends AppCompatDialogFragment  {

    private BaseActivity mActivity;
    private static HnSkillAuthSelectLvDialog dialog;
    private List<String> mData = new ArrayList<>();
    @BindView(R.id.mWheelDay)
    WheelView mWheelDay;
    @BindView(R.id.loading)
    HnLoadingLayout mLoadLayout;
    private Unbinder mUnbinder;
    private String mSelectLv;

    private CalendarTextAdapter mAdapter;
    @Override
    public void onDestroyView() {
        super.onDestroyView();
        if (mUnbinder != null) mUnbinder.unbind();
    }


    public static HnSkillAuthSelectLvDialog newInstance(String lv) {
        dialog = new HnSkillAuthSelectLvDialog();
        Bundle bundle = new Bundle();
        bundle.putString("lv", lv);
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
        String[] lvs = getArguments().getString("lv").split(",");
        if(lvs.length>0){
            mData.addAll(Arrays.asList(lvs));
        }
        lvs=null;

        View view = View.inflate(mActivity, R.layout.dialog_skill_auth_select_lv, null);
        mUnbinder = ButterKnife.bind(this, view);
        mLoadLayout.setEmptyText(HnUiUtils.getString(R.string.now_no_data));
        initListener();
        mWheelDay.setCyclic(false);

        mAdapter = new CalendarTextAdapter(mActivity, mData, 0);
        mWheelDay.setVisibleItems(3);
        mWheelDay.setViewAdapter(mAdapter);
        mWheelDay.setCurrentItem(0);
        mSelectLv = mData.get(0);
        mWheelDay.addChangingListener(new OnWheelChangedListener() {

            @Override
            public void onChanged(WheelView wheel, int oldValue, int newValue) {
                mSelectLv = (String) mAdapter.getItemText(wheel.getCurrentItem());
                setTextViewSize(mSelectLv, mAdapter);
            }
        });
        mWheelDay.addScrollingListener(new OnWheelScrollListener() {
            @Override
            public void onScrollingStarted(WheelView wheel) {
            }

            @Override
            public void onScrollingFinished(WheelView wheel) {
                mSelectLv = (String) mAdapter.getItemText(wheel.getCurrentItem());
                setTextViewSize(mSelectLv, mAdapter);
            }
        });
        showEmptyView();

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

    private void initListener() {
        mActivity.setLoadViewState(HnLoadingLayout.Loading, mLoadLayout);
        mLoadLayout.setOnReloadListener(new HnLoadingLayout.OnReloadListener() {
            @Override
            public void onReload(View v) {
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


    public HnSkillAuthSelectLvDialog setOnItemClickListener(OnItemClickListener listener) {
        this.listener = listener;
        return dialog;
    }

    private OnItemClickListener listener;

    @OnClick({R.id.mTvCancel, R.id.mTvSure})
    public void onViewClicked(View view) {
        switch (view.getId()) {
            case R.id.mTvCancel:
                break;
            case R.id.mTvSure:
                if (listener != null) {
                    listener.sureClick(mSelectLv);
                }
                break;
        }
        dismissAllowingStateLoss();
    }



    public interface OnItemClickListener {
        void sureClick(String skillId);
    }


    @Override
    public void show(FragmentManager manager, String tag) {
        try {
            //在每个add事务前增加一个remove事务，防止连续的add
            manager.beginTransaction().remove(this).commitAllowingStateLoss();
            super.show(manager, "skillSelectLv");
        } catch (Exception e) {
            //同一实例使用不同的tag会异常,这里捕获一下
            e.printStackTrace();
        }

    }

    /**
     * 没有直播列表数据时调用
     */
    public synchronized void showEmptyView() {
        if (mActivity == null) return;
        mActivity.setLoadViewState(HnLoadingLayout.Success, mLoadLayout);
        if (mData == null || mData.size() < 1) {
            mActivity.setLoadViewState(HnLoadingLayout.Empty, mLoadLayout);
        }
        mActivity.setNetwork(mLoadLayout);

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

}
