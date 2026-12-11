package com.yuyin.live.ui.skill.dialog;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import androidx.fragment.app.FragmentManager;
import androidx.appcompat.app.AppCompatDialogFragment;

import android.text.TextUtils;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;

import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.picker.wheel.OnWheelChangedListener;
import com.hn.library.picker.wheel.OnWheelScrollListener;
import com.hn.library.picker.wheel.WheelView;
import com.hn.library.picker.wheel.adapter.DateWheelTextAdapter;
import com.reslibrarytwo.model.HnSkillUserListModel;
import com.yuyin.live.R;
import com.yuyin.live.biz.HnSkillBiz;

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

public class HnSkillSureOrderSkillDialog extends AppCompatDialogFragment implements BaseRequestStateListener {

    private BaseActivity mActivity;
    private static HnSkillSureOrderSkillDialog dialog;
    private String  mUserId;
    private List<HnSkillUserListModel.DBean.ListBean> mData = new ArrayList<>();
    private CalendarTextAdapter mAdapter;
    private HnSkillUserListModel.DBean.ListBean mSelectBean;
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
    private HnSkillBiz mSkillBiz;
    private String fromSkillId;

    public static HnSkillSureOrderSkillDialog newInstance( String userId) {
        dialog = new HnSkillSureOrderSkillDialog();
        Bundle bundle = new Bundle();
        bundle.putString("userId", userId);
        dialog.setArguments(bundle);
        return dialog;
    }

    public static HnSkillSureOrderSkillDialog newInstance( String userId,String fromSkillId) {
        dialog = new HnSkillSureOrderSkillDialog();
        Bundle bundle = new Bundle();
        bundle.putString("userId", userId);
        bundle.putString("fromSkillId", fromSkillId);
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
            mUserId = getArguments().getString("userId");
            fromSkillId = getArguments().getString("fromSkillId");
        }
        mSkillBiz = new HnSkillBiz(mActivity);
        mSkillBiz.setListener(this);
        View view = View.inflate(mActivity, R.layout.dialog_skill_sure_order_select_skill, null);
        mUnbinder=  ButterKnife.bind(this, view);
        mWheel.setCyclic(false);
        initListener();



        mWheel.addChangingListener(new OnWheelChangedListener() {

            @Override
            public void onChanged(WheelView wheel, int oldValue, int newValue) {
                mSelectBean = mAdapter.getItem(wheel.getCurrentItem());
                setTextViewSize(mSelectBean, mAdapter);
            }
        });
        mWheel.addScrollingListener(new OnWheelScrollListener() {
            @Override
            public void onScrollingStarted(WheelView wheel) {
            }

            @Override
            public void onScrollingFinished(WheelView wheel) {
                mSelectBean = mAdapter.getItem(wheel.getCurrentItem());
                setTextViewSize(mSelectBean, mAdapter);
            }
        });

        getData();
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


    public void setTextViewSize(HnSkillUserListModel.DBean.ListBean currentItemText,CalendarTextAdapter adapter) {
        ArrayList<View> arrayList = adapter.getTestViews();
        for (int i = 0; i < arrayList.size(); i++) {
            TextView textvew = (TextView) arrayList.get(i);
            if (currentItemText.getSkill_name().equals(textvew.getText().toString())) {
                textvew.setTextColor(Color.BLACK);
            } else {
                textvew.setTextColor(Color.GRAY);
            }
        }
    }


    private void initListener() {
        mActivity.setLoadViewState(HnLoadingLayout.Loading, mLoadLayout);
        mLoadLayout.setOnReloadListener(new HnLoadingLayout.OnReloadListener() {
            @Override
            public void onReload(View v) {
                getData();
            }
        });
    }

    private void getData() {
        mSkillBiz.getUserSkill(mUserId);
    }

    public HnSkillSureOrderSkillDialog setOnItemClickListener(OnItemClickListener listener) {
        this.listener = listener;
        return dialog;
    }

    private OnItemClickListener listener;

    @Override
    public void requesting() {

    }

    @OnClick({R.id.mTvSure})
    public void onViewClicked(View view) {
        switch (view.getId()) {
            case R.id.mTvSure:
                if(mSelectBean==null)return;
                if (listener != null) {
                    listener.sureClick(mSelectBean.getTechnician_id());
                }
                break;
        }
        dismissAllowingStateLoss();
    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (mActivity == null || mSkillBiz == null || mWheel == null) return;
        if (mSkillBiz.SkillUserSkill.equals(type)) {
            HnSkillUserListModel model = (HnSkillUserListModel) obj;
            mData.clear();
            if ( model.getD() != null && model.getD().getList() != null) {
                mData.addAll(model.getD().getList());
                mAdapter = new CalendarTextAdapter(mActivity, mData, 0);
                mWheel.setVisibleItems(3);
                mWheel.setViewAdapter(mAdapter);
                if (TextUtils.isEmpty(fromSkillId)){
                    mWheel.setCurrentItem(0);
                }else {
                    try {
                        boolean hasCurrentItem = false;//data 里面是否有fromSkillId
                        for (int i = 0;i < mData.size();i++){
                            if (fromSkillId.equals(mData.get(i).getTechnician_id())){
                                hasCurrentItem = true;
                                mWheel.setCurrentItem(i);
                                break;
                            }
                        }
                        if (!hasCurrentItem){
                            mWheel.setCurrentItem(0);
                        }
                    }catch (Exception e){
                        mWheel.setCurrentItem(0);
                    }
                }
                if (!mData.isEmpty()){
                    mSelectBean = mData.get(0);
                }
            }
            showEmptyView();
        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (mActivity == null || mSkillBiz == null) return;
        if (mSkillBiz.SkillUserSkill.equals(type)) {
            showEmptyView();
        }
    }


    public interface OnItemClickListener {
        void sureClick(String skillId);
    }


    @Override
    public void show(FragmentManager manager, String tag) {
        try {
            //在每个add事务前增加一个remove事务，防止连续的add
            manager.beginTransaction().remove(this).commitAllowingStateLoss();
            super.show(manager, "orderSkill");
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
        List<HnSkillUserListModel.DBean.ListBean> list;

        protected CalendarTextAdapter(Context context, List<HnSkillUserListModel.DBean.ListBean> list, int currentItem) {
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
        public HnSkillUserListModel.DBean.ListBean getItem(int index) {
            return list.get(index);
        }

        @Override
        public CharSequence getItemText(int index) {
            return list.get(index).getSkill_name() + "";
        }
    }
}
