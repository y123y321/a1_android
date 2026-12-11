package com.yuyin.live.room.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.core.content.ContextCompat;
import androidx.viewpager.widget.ViewPager;

import com.hn.library.base.BaseFragment;
import com.hn.library.utils.HnDimenUtil;
import com.hn.library.utils.ViewColor;
import com.reslibrarytwo.bean.HnTabCateBean;
import com.yuyin.live.R;
import com.yuyin.live.ui.tab.HnTabPagerAdapter;
import com.hn.library.ext.ExtKt;
import com.yuyin.live.room.model.TtEnterRoomMessageModel;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

public class HnRoomUserParentFragment extends BaseFragment {

    @BindView(R.id.tvUserNormal)
    TextView tvUserNormal;
    @BindView(R.id.tvUserVip)
    TextView tvUserVip;
    @BindView(R.id.mViewPager)
    ViewPager mViewPager;
    @BindView(R.id.llTop)
    LinearLayout llTop;

    private List<BaseFragment> mFragments = new ArrayList<>();
    private List<HnTabCateBean> mTitles = new ArrayList<>();

    private String mRoomId;
    private TtEnterRoomMessageModel.DBean mRoomBean;

    public static HnRoomUserParentFragment newInstance(String roomId, TtEnterRoomMessageModel.DBean bean) {
        Bundle bundle = new Bundle();
        HnRoomUserParentFragment fragment = new HnRoomUserParentFragment();
        bundle.putString("roomId", roomId);
        bundle.putParcelable("bean", bean);
        fragment.setArguments(bundle);
        return fragment;
    }

    @Override
    public int getContentViewId() {
        return R.layout.fragment_room_user_parent;
    }

    @Override
    public void initView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        mRoomId = getArguments().getString("roomId");
        mRoomBean = getArguments().getParcelable("bean");
        HnTabCateBean bean1 = new HnTabCateBean(mRoomId, "normal", mRoomId);
        bean1.setObj(mRoomBean);
        mTitles.add(bean1);
        HnTabCateBean bean2 = new HnTabCateBean(mRoomId, "vip", mRoomId);
        bean2.setObj(mRoomBean);
        mTitles.add(bean2);
        mFragments.add(HnRoomUserFragment.newInstance(mRoomId, mRoomBean));
        mFragments.add(HnRoomUserFragment.newInstance(mRoomId, mRoomBean));
        initVp();
        initListener();
        if (mActivity != null) {
            int statusBarHeight = ViewColor.getStatusBarHeight(mActivity) + HnDimenUtil.dp2px(mActivity, 44.0f);
            resetMarginTop(statusBarHeight);
        }
    }

    private void initListener() {
        if (tvUserNormal != null) {
            ExtKt.onClick(tvUserNormal, 1000, new Function1<TextView, Unit>() {
                @Override
                public Unit invoke(TextView textView) {
                    if (mViewPager != null) {
                        mViewPager.setCurrentItem(0);
                    }
                    return null;
                }
            });
        }
        if (tvUserVip != null) {
            ExtKt.onClick(tvUserVip, 1000, new Function1<TextView, Unit>() {
                @Override
                public Unit invoke(TextView textView) {
                    if (mViewPager != null) {
                        mViewPager.setCurrentItem(1);
                    }
                    return null;
                }
            });
        }
    }

    private void initVp() {
        if (mViewPager == null) {
            return;
        }
        mViewPager.setOffscreenPageLimit(mFragments.size());
        mViewPager.setAdapter(new HnTabPagerAdapter(getChildFragmentManager(), mFragments, mTitles));
        mViewPager.setCurrentItem(0);
        checkTab(0);
        mViewPager.addOnPageChangeListener(new ViewPager.OnPageChangeListener() {
            @Override
            public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
            }

            @Override
            public void onPageSelected(int position) {
                checkTab(position);
            }

            @Override
            public void onPageScrollStateChanged(int state) {
            }
        });
    }

    private void checkTab(int i) {
        if (tvUserNormal == null || tvUserVip == null || mActivity == null) {
            return;
        }
        if (i == 0) {
            tvUserNormal.setBackground(ContextCompat.getDrawable(mActivity, R.drawable.icon_room_user_tab_select));
            tvUserVip.setBackground(ContextCompat.getDrawable(mActivity, R.drawable.icon_room_user_tab_unselect));
        } else {
            tvUserNormal.setBackground(ContextCompat.getDrawable(mActivity, R.drawable.icon_room_user_tab_unselect));
            tvUserVip.setBackground(ContextCompat.getDrawable(mActivity, R.drawable.icon_room_user_tab_select));
        }
    }

    public void resetMarginTop(int height) {
        if (llTop == null) return;
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) llTop.getLayoutParams();
        layoutParams.topMargin = height;
        llTop.setLayoutParams(layoutParams);
    }

    public void setIdAdmin(boolean idAdmin) {
        try {
            if (mFragments.isEmpty()) {
                return;
            }
            ((HnRoomUserFragment) mFragments.get(0)).setIdAdmin(idAdmin);
            ((HnRoomUserFragment) mFragments.get(1)).setIdAdmin(idAdmin);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    protected void initData() {

    }
}
