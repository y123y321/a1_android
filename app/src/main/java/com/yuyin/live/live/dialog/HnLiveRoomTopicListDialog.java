package com.yuyin.live.live.dialog;

import android.app.Dialog;
import android.graphics.Typeface;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentManager;
import androidx.core.content.ContextCompat;
import androidx.viewpager.widget.ViewPager;
import androidx.appcompat.app.AppCompatDialogFragment;

import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.base.HnViewPagerBaseFragment;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.tab.SlidingTabLayout;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUtils;
import com.reslibrarytwo.bean.HnTabCateBean;
import com.yuyin.live.R;
import com.yuyin.live.ui.tab.HnTabPagerLazyAdapter;
import com.yuyin.live.biz.HnRoomTopicBiz;
import com.yuyin.live.live.bean.topic.HnRoomTopicCategoryModel;
import com.yuyin.live.live.fragment.HnLiveRoomTopicListFragment;

import java.util.ArrayList;
import java.util.List;

/**
 * 话题多选
 **/
public class HnLiveRoomTopicListDialog extends AppCompatDialogFragment {

    private BaseActivity mActivity;
    private static HnLiveRoomTopicListDialog dialog;

    private ViewPager mViewPager;
    private SlidingTabLayout mSlidTab;
    private HnLoadingLayout mLoadingLayout;
    private List<HnViewPagerBaseFragment> mFragments = new ArrayList<>();
    private List<HnTabCateBean> mTitles = new ArrayList<>();

    private HnRoomTopicBiz mTopicBiz;
    private String mRoomId;

    public static HnLiveRoomTopicListDialog newInstance(String mRoomId) {
        dialog = new HnLiveRoomTopicListDialog();
        Bundle bundle = new Bundle();
        bundle.putString("roomId", mRoomId);
        dialog.setArguments(bundle);
        return dialog;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        mActivity = (BaseActivity) getActivity();

    }


    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        if (getArguments() != null){
            mRoomId = getArguments().getString("roomId");
        }
        mTopicBiz = new HnRoomTopicBiz();
        View view = View.inflate(mActivity, R.layout.dialog_live_room_topic_list, null);
        mViewPager = view.findViewById(R.id.mViewPager);
        mSlidTab = view.findViewById(R.id.mSlidTab);
        mLoadingLayout = view.findViewById(R.id.loading);

        mLoadingLayout.setStatus(HnLoadingLayout.Loading);
        mLoadingLayout.setEmptyText("暂无数据~");
        mLoadingLayout.setOnReloadListener(v -> {
            mLoadingLayout.setStatus(HnLoadingLayout.Loading);
            initVp();
        });

        initVp();
        return view;
    }

    private void initVp() {
        if (mActivity == null || getActivity() == null || mTopicBiz == null) return;
        mTopicBiz.getRoomTopicCategory(new BaseRequestStateListener() {
            @Override
            public void requesting() { }
            @Override
            public void requestSuccess(String type, String response, Object obj) {
                if (mActivity == null || getActivity() == null || mActivity.isFinishing() || !isAdded()) return;
                mLoadingLayout.setStatus(HnLoadingLayout.Success);
                HnRoomTopicCategoryModel model = (HnRoomTopicCategoryModel) obj;
                if (model == null || model.getD() == null || model.getD().getList() == null || model.getD().getList().size() <= 0){
                    return;
                }
                mTitles.clear();
                mFragments.clear();
                for (int i = 0;i < model.getD().getList().size();i++){
                    mTitles.add(new HnTabCateBean(mRoomId,model.getD().getList().get(i).getRoom_topic_category_title(), model.getD().getList().get(i).getRoom_topic_category_id()));
                    mFragments.add(HnLiveRoomTopicListFragment.newInstance());
                }
                HnTabPagerLazyAdapter adapter = new HnTabPagerLazyAdapter(getChildFragmentManager(), mFragments, mTitles);
                mViewPager.setOffscreenPageLimit(mFragments.size());
                mViewPager.setAdapter(adapter);
                mSlidTab.setViewPager(mViewPager);
                mViewPager.setCurrentItem(0);
                setCheckTitle(0);
                mViewPager.addOnPageChangeListener(new ViewPager.OnPageChangeListener() {
                    @Override
                    public void onPageScrolled(int i, float v, int i1) { }
                    @Override
                    public void onPageSelected(int i) { setCheckTitle(i); }
                    @Override
                    public void onPageScrollStateChanged(int i) { }
                });
            }

            @Override
            public void requestFail(String type, int code, String msg) {
                if (mActivity == null || mActivity.isFinishing() || !isAdded()) return;
                HnToastUtils.showCenterToast(msg);
                dismissAllowingStateLoss();
            }
        });

    }

    private void setCheckTitle(int position) {
        if (mActivity == null || mSlidTab == null) return;
        try {
            for (int i = 0; i < mTitles.size(); i++) {
                if (i == position) {
                    setTabTextStateTitle(position, true);
                } else {
                    setTabTextStateTitle(i, false);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    protected void setTabTextStateTitle(int position, boolean isCheck) {
        if (mSlidTab == null) return;
        TextView titleView = mSlidTab.getTitleView(position);
        if (titleView != null){
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) titleView.getLayoutParams();
            if (layoutParams == null){
                layoutParams = new RelativeLayout.LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT);
            }
            layoutParams.rightMargin = HnUtils.dip2px(mActivity,16.0f);
            titleView.setLayoutParams(layoutParams);

            if (isCheck){
                titleView.setPadding(
                        HnUtils.dip2px(mActivity,8f),
                        HnUtils.dip2px(mActivity,4f),
                        HnUtils.dip2px(mActivity,8f),
                        HnUtils.dip2px(mActivity,4f)
                );
                titleView.setBackground(ContextCompat.getDrawable(mActivity,R.drawable.bg_live_room_topic_tab_check));
                titleView.setTypeface(Typeface.defaultFromStyle(Typeface.BOLD));
            }else {
                titleView.setPadding(
                        HnUtils.dip2px(mActivity,0),
                        HnUtils.dip2px(mActivity,0),
                        HnUtils.dip2px(mActivity,0),
                        HnUtils.dip2px(mActivity,0)
                );
                titleView.setBackground(null);
                titleView.setTypeface(Typeface.defaultFromStyle(Typeface.NORMAL));
            }
        }
    }

    @Override
    public void onResume() {
        super.onResume();
        if (getDialog() != null){
            if (getDialog().getWindow() != null){
                getDialog().getWindow().setLayout(
                        mActivity.getWindowManager().getDefaultDisplay().getWidth(),
                        (int) (mActivity.getWindowManager().getDefaultDisplay().getHeight() * 0.8)
                );
            }
        }
    }

    @Override
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        return initDialog();
    }

    private Dialog initDialog() {
        Dialog dialog = new Dialog(mActivity, R.style.PXBottomDialog);
        if (getView() != null){
            dialog.setContentView(getView());
        }
        Window window = dialog.getWindow();
        window.setGravity(Gravity.BOTTOM);
        WindowManager.LayoutParams params = window.getAttributes();
        params.width = (mActivity.getWindowManager().getDefaultDisplay().getWidth());
        params.height = (int) ((mActivity.getWindowManager().getDefaultDisplay().getHeight()) * 0.5);
        window.setAttributes(params);
        return dialog;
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

}