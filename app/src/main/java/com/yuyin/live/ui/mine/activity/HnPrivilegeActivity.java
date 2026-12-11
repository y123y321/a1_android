package com.yuyin.live.ui.mine.activity;

import android.graphics.Typeface;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.core.content.ContextCompat;
import androidx.viewpager.widget.ViewPager;

import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.base.HnViewPagerBaseFragment;
import com.hn.library.tab.SlidingTabLayout;
import com.hn.library.utils.HnToastUtils;
import com.reslibrarytwo.bean.HnTabCateBean;
import com.reslibrarytwo.model.HnSuperRichRankModel;
import com.yuyin.live.R;
import com.yuyin.live.ui.level.activity.HnSuperRichRankActivity;
import com.yuyin.live.ui.user.activity.HnMineKnighthoodActivity;
import com.yuyin.live.ui.tab.HnTabPagerLazyAdapter;
import com.yuyin.live.biz.HnSuperRichBiz;
import com.hn.library.ext.ExtKt;
import com.yuyin.live.live.view.HnPileLiveView;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;

public class HnPrivilegeActivity extends BaseActivity implements BaseRequestStateListener {

    @BindView(R.id.ivBack)
    ImageView ivBack;
    @BindView(R.id.mSlidTab)
    SlidingTabLayout mSlidTab;
    @BindView(R.id.mViewPager)
    ViewPager mViewPager;
    @BindView(R.id.mRecyclerRank)
    HnPileLiveView mRecyclerRank;

    private List<HnViewPagerBaseFragment> mFragments = new ArrayList<>();
    private List<HnTabCateBean> mTitles = new ArrayList<>();

    private HnSuperRichBiz mBiz;

    @Override
    public int getContentViewId() {
        return R.layout.activity_hn_privilege;
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {
        setColorStatue(R.color.transparent, false);
        setImmersionStatue();
        setShowTitleBar(false);

        mBiz = new HnSuperRichBiz();
        mBiz.setListener(this);
        if (ivBack != null) {
            ExtKt.onClick(ivBack, 1000, imageView -> {
                finish();
                return null;
            });
        }

//        mTitles.add(new HnTabCateBean("", "超壕"));
        mTitles.add(new HnTabCateBean("", "鎏金勋纪"));

//        mFragments.add(new HnMostRichFragment());
        mFragments.add(new HnMineKnighthoodActivity());

        mViewPager.addOnPageChangeListener(new ViewPager.OnPageChangeListener() {
            @Override
            public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
            }

            @Override
            public void onPageSelected(int position) {
                setCheckTitle(position);
            }

            @Override
            public void onPageScrollStateChanged(int state) {
            }
        });

        HnTabPagerLazyAdapter adapter = new HnTabPagerLazyAdapter(getSupportFragmentManager(), mFragments, mTitles);
        mViewPager.setOffscreenPageLimit(mFragments.size());
        mViewPager.setAdapter(adapter);
        mSlidTab.setViewPager(mViewPager);
        mViewPager.setCurrentItem(0);
        setCheckTitle(0);

        initRank(new ArrayList<>());
    }

    private void setCheckTitle(int position) {
        if (mSlidTab == null) return;
        try {
            for (int i = 0; i < mTitles.size(); i++) {
                if (i == position) {
                    setTabTextStateTitle(position, true, mSlidTab);
                } else {
                    setTabTextStateTitle(i, false, mSlidTab);
                }
            }
        } catch (Exception e) {
        }
    }

    protected void setTabTextStateTitle(int position, boolean isCheck, SlidingTabLayout mSlidTab) {
        if (mSlidTab == null) return;
        TextView titleView = mSlidTab.getTitleView(position);
        if (titleView != null) {
            titleView.setTextColor(ContextCompat.getColor(this, isCheck ? R.color.comm_text_color_white : R.color.comm_text_color_white_t50));
            titleView.setTextSize(isCheck ? 16 : 16);
            titleView.setTypeface(isCheck ? Typeface.defaultFromStyle(Typeface.BOLD) : Typeface.defaultFromStyle(Typeface.BOLD));
        }
    }

    private void initRank(List<String> list) {
        switch (list.size()) {
            case 0:
                list.add("");
                list.add("");
                list.add("");
                break;
            case 1:
                list.add("");
                list.add("");
                break;
            case 2:
                list.add("");
                break;
        }
        if (mRecyclerRank != null) {
            mRecyclerRank.clearData();
            mRecyclerRank.setUrls(list);
            mRecyclerRank.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    HnSuperRichRankActivity.Companion.actionStart(HnPrivilegeActivity.this);
                }
            });
        }
    }

    @Override
    public void getInitData() {
        if (mBiz != null) {
            mBiz.getSuperRichRankList(HnSuperRichBiz.TYPE_NOW, 3);
        }
    }

    @Override
    public void requesting() {

    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (isFinishing() || mBiz == null) {
            return;
        }
        if (mBiz.RichRankList.equals(type)) {
            HnSuperRichRankModel model = (HnSuperRichRankModel) obj;
            if (model == null || model.getD() == null || model.getD().getList() == null) {
                return;
            }
            List<String> lists = new ArrayList<>();
            for (HnSuperRichRankModel.DBean.ListBean bean : model.getD().getList()) {
                if (bean != null) {
                    lists.add(bean.getUser_avatar());
                }
            }
            initRank(lists);
        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (isFinishing() || mBiz == null) {
            return;
        }
        if (TextUtils.isEmpty(msg)) {
            HnToastUtils.showBottomToast(msg);
        }
    }
}
