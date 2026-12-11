package com.yuyin.live.ui.skill.dialog.nowcall;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatDialogFragment;
import androidx.fragment.app.FragmentManager;

import com.hn.library.base.BaseActivity;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.picker.wheel.OnWheelChangedListener;
import com.hn.library.picker.wheel.OnWheelScrollListener;
import com.hn.library.picker.wheel.WheelView;
import com.hn.library.picker.wheel.adapter.DateWheelTextAdapter;
import com.reslibrarytwo.model.HnSkillReadyReleaseOrderModel;
import com.reslibrarytwo.model.HnSkillUserListModel;
import com.yuyin.live.R;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import butterknife.Unbinder;


/**
 * 下单选择优惠券
 * Version:  1.0.0
 */

public class HnSkillNowCallChooseSkillDialog extends AppCompatDialogFragment{

    private BaseActivity mActivity;
    private static HnSkillNowCallChooseSkillDialog dialog;

    private List<HnSkillUserListModel.DBean.ListBean> mData = new ArrayList<>();
    private CalendarTextAdapter mAdapter;
    @BindView(R.id.mWheel)
    WheelView mWheel;
    @BindView(R.id.loading)
    HnLoadingLayout mLoadLayout;
    private Unbinder mUnbinder;
    @Override
    public void onDestroyView() {
        super.onDestroyView();
        if(mUnbinder!=null)mUnbinder.unbind();
    }
    private int mSelectPos = 0;

    private List<HnSkillReadyReleaseOrderModel.DBean.SkillBean> skillBean;

    public static HnSkillNowCallChooseSkillDialog newInstance(List<HnSkillReadyReleaseOrderModel.DBean.SkillBean> skillBean, int mSelectSkillPos) {
        dialog = new HnSkillNowCallChooseSkillDialog();
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("skillBean", (ArrayList<? extends Parcelable>) skillBean);
        bundle.putInt("mSelectSkillPos",mSelectSkillPos);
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
        if (getArguments() != null){
            skillBean = getArguments().getParcelableArrayList("skillBean");
            mSelectPos = getArguments().getInt("mSelectSkillPos",0);
        }
        View view = View.inflate(mActivity, R.layout.dialog_skill_new_call_choose_skill, null);
        mUnbinder=  ButterKnife.bind(this, view);
        mWheel.setCyclic(false);
        mActivity.setLoadViewState(HnLoadingLayout.Success, mLoadLayout);
        mWheel.addChangingListener(new OnWheelChangedListener() {
            @Override
            public void onChanged(WheelView wheel, int oldValue, int newValue) {
                mSelectPos = wheel.getCurrentItem();
                setTextViewSize(mAdapter.getItem(wheel.getCurrentItem()).getSkill_name());
            }
        });
        mWheel.addScrollingListener(new OnWheelScrollListener() {
            @Override
            public void onScrollingStarted(WheelView wheel) {
            }

            @Override
            public void onScrollingFinished(WheelView wheel) {
                mSelectPos = wheel.getCurrentItem();
                setTextViewSize(mAdapter.getItem(wheel.getCurrentItem()).getSkill_name());
            }
        });
        if (skillBean != null){
            mAdapter = new CalendarTextAdapter(mActivity, skillBean, mSelectPos);
            mWheel.setVisibleItems(3);
            mWheel.setViewAdapter(mAdapter);
        }
        mWheel.setCurrentItem(mSelectPos);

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


    private void setTextViewSize(String currentItemText) {
        if (mAdapter == null) return;
        ArrayList<View> arrayList = mAdapter.getTestViews();
        if (arrayList == null) return;
        for (int i = 0; i < arrayList.size(); i++) {
            TextView textvew = (TextView) arrayList.get(i);
            if (currentItemText.equals(textvew.getText().toString())) {
                textvew.setTextColor(Color.BLACK);
            } else {
                textvew.setTextColor(Color.GRAY);
            }
        }
    }

    public HnSkillNowCallChooseSkillDialog setOnItemClickListener(OnItemClickListener listener) {
        this.listener = listener;
        return dialog;
    }

    private OnItemClickListener listener;

    @OnClick({R.id.mTvSure})
    public void onViewClicked(View view) {
        switch (view.getId()) {
            case R.id.mTvSure:
                if (listener != null) {
                    listener.sureClick(mSelectPos);
                }
                break;
        }
        dismissAllowingStateLoss();
    }


    public interface OnItemClickListener {
        void sureClick(int position);
    }

    @Override
    public void show(FragmentManager manager, String tag) {
        try {
            //在每个add事务前增加一个remove事务，防止连续的add
            manager.beginTransaction().remove(this).commitAllowingStateLoss();
            super.show(manager, "orderNewCallSkill");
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


    private static class CalendarTextAdapter extends DateWheelTextAdapter {
        List<HnSkillReadyReleaseOrderModel.DBean.SkillBean> list;

        protected CalendarTextAdapter(Context context, List<HnSkillReadyReleaseOrderModel.DBean.SkillBean> list, int currentItem) {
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
        public HnSkillReadyReleaseOrderModel.DBean.SkillBean getItem(int index) {
            return list.get(index);
        }

        @Override
        public CharSequence getItemText(int index) {
            return list.get(index).getSkill_name() + "";
        }
    }
}
