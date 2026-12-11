package com.yuyin.live.ui.search.activity;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.viewpager.widget.ViewPager;
import android.text.TextUtils;
import android.view.inputmethod.EditorInfo;
import android.widget.LinearLayout;

import com.hn.library.base.BaseActivity;
import com.hn.library.base.HnViewPagerBaseFragment;
import com.hn.library.tab.SlidingTabLayout;
import com.hn.library.tab.listener.OnTabSelectListener;
import com.hn.library.utils.HnSystemUtils;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.utils.HnUtils;
import com.hn.library.view.edit.HnEditText;
import com.jakewharton.rxbinding2.widget.RxTextView;
import com.rance.chatui.util.ChatUiUtils;
import com.reslibrarytwo.bean.HnTabCateBean;
import com.reslibrarytwo.event.HnSearchEvent;
import com.yuyin.live.R;
import com.yuyin.live.ui.tab.HnTabPagerLazyAdapter;
import com.yuyin.live.ui.search.fragment.HnSearchRoomFragment;
import com.yuyin.live.ui.search.fragment.HnSearchUserFragment;

import org.greenrobot.eventbus.EventBus;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

import butterknife.BindView;
import butterknife.OnClick;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;

/**
 */

public class HnSearchResultActivity extends BaseActivity {
    @BindView(R.id.mEtSearch)
    HnEditText mEtSearch;
    @BindView(R.id.mSlidTab)
    SlidingTabLayout mSlidTab;
    @BindView(R.id.mViewPager)
    ViewPager mViewPager;
    @BindView(R.id.mLlClick)
    LinearLayout mLlClick;


    private List<HnTabCateBean> mTitles = new ArrayList<>();
    private List<HnViewPagerBaseFragment> mFragments = new ArrayList<>();
    private String mSearchKey;

    public static void luncher(Activity activity, String searchKey) {
        activity.startActivity(new Intent(activity, HnSearchResultActivity.class).putExtra("searchKey", searchKey));
    }

    @Override
    public int getContentViewId() {
        return R.layout.activity_search_result;
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {
//        setContentLayoutColor(R.color.black);
        setColorStatue(R.color.search_bg,false);
        setShowTitleBar(false);

        mSearchKey = getIntent().getStringExtra("searchKey");
        mEtSearch.setText(mSearchKey);
        initViewPager();
    }

    private void initViewPager() {

//        mTitles.add(new HnTabCateBean("0", HnUiUtils.getString(R.string.all), mSearchKey));
        mTitles.add(new HnTabCateBean("0", "找用户", mSearchKey));
//        mTitles.add(new HnTabCateBean("2", HnUiUtils.getString(R.string.paly_with), mSearchKey));
        mTitles.add(new HnTabCateBean("1", "找房间", mSearchKey));
//        mTitles.add(new HnTabCateBean("1", "标签", mSearchKey));


//        mFragments.add(HnSearchAllFragment.getInstance());
        mFragments.add(HnSearchUserFragment.getInstance());
//        mFragments.add(HnSearchSkillFragment.getInstance());
        mFragments.add(HnSearchRoomFragment.getInstance());
//        mFragments.add(HnSearchTipFragment.getInstance());

        mViewPager.setOffscreenPageLimit(mTitles.size());
        mViewPager.setAdapter(new HnTabPagerLazyAdapter(getSupportFragmentManager(), mFragments, mTitles));

        mSlidTab.setViewPager(mViewPager);
        mSlidTab.setOnTabSelectListener(new OnTabSelectListener() {
            @Override
            public void onTabSelect(int position) {
            }

            @Override
            public void onTabReselect(int position) {
            }
        });
        mViewPager.addOnPageChangeListener(new ViewPager.OnPageChangeListener() {
            @Override
            public void onPageScrolled(int i, float v, int i1) {

            }

            @Override
            public void onPageSelected(int i) {
                if (mEtSearch != null) {
                    mEtSearch.setText("");
                }
            }

            @Override
            public void onPageScrollStateChanged(int i) {

            }
        });
        mEtSearch.setOnEditorActionListener((v, actionId, event) -> {
                    if (actionId == EditorInfo.IME_ACTION_SEARCH) {
                        HnSystemUtils.hideSoftInput(mEtSearch);
                        mSearchKey = mEtSearch.getText().toString().trim();
                        if (TextUtils.isEmpty(mSearchKey)) {
                            HnToastUtils.showToastShort(HnUiUtils.getString(R.string.search_hint));
                        } else {
//                            if (mViewPager != null){
//                                switch (mViewPager.getCurrentItem()){
//                                    case 0:
//                                        HnHawkUtil.insertStrList(HnHawkUtil.SearchHistoryUser, mSearchKey);
//                                        break;
//                                    case 1:
//                                        HnHawkUtil.insertStrList(HnHawkUtil.SearchHistoryRoom, mSearchKey);
//                                        break;
//                                }
//                            }
                            if (mViewPager != null && mFragments.size() > 1 && mViewPager.getCurrentItem() < mFragments.size()) {
                                switch (mViewPager.getCurrentItem()) {
                                    case 0:
                                        if (mFragments.get(0) instanceof HnSearchUserFragment) {
                                            ((HnSearchUserFragment) mFragments.get(0)).searchUser(new HnSearchEvent(mSearchKey, 0));
                                        }
                                        break;
                                    case 1:
                                        if (mFragments.get(1) instanceof HnSearchRoomFragment) {
                                            ((HnSearchRoomFragment) mFragments.get(1)).searchRoom(new HnSearchEvent(mSearchKey, 1));
                                        }
                                        break;
                                }
                            }
//                            if (mViewPager != null){
//                                EventBus.getDefault().post(new HnSearchEvent(mSearchKey, mViewPager.getCurrentItem()));
//                            }
                        }

                        return true;
                    }
                    return false;
                }

        );

        RxTextView.textChanges(mEtSearch)
                .debounce(200, TimeUnit.MILLISECONDS)
                .observeOn(AndroidSchedulers.mainThread())
                .subscribe(new Consumer<CharSequence>() {
                    @Override
                    public void accept(CharSequence charSequence) throws Exception {
                      /*  mSearchKey = charSequence.toString();
                        boolean isEmpty = TextUtils.isEmpty(mSearchKey);*/
                    }
                });

        ChatUiUtils.saveKeyboardHeight(this);
        mViewPager.setOnTouchListener((view, motionEvent) -> {
            HnSystemUtils.hideSoftInput(mEtSearch);
            return false;
        });
    }

    public void setCurrentItem(int pos) {
        if (pos > 4) return;
        mViewPager.setCurrentItem(pos);
    }

    @Override
    public void getInitData() {

    }

    @Override
    protected void onPause() {
        super.onPause();
        HnUtils.hideSoftInputFrom(mEtSearch, this);
    }

    @OnClick({R.id.mTvCancel, R.id.ivBack})
    public void onViewClicked() {
        finish();
    }

    public void setSearchKey(String key) {
        mEtSearch.setText(key);
        mSearchKey = key;
        EventBus.getDefault().post(new HnSearchEvent(mSearchKey, mViewPager.getCurrentItem()));
    }
}
