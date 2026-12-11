package com.yuyin.live.ui.heartbeat.activity;

import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.viewpager.widget.ViewPager;

import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.base.HnViewPagerBaseFragment;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.utils.HnToastUtils;
import com.reslibrarytwo.model.HnHeartbeatCardModel;
import com.yuyin.live.R;
import com.yuyin.live.activity.heartbeat.CustomMZBannerView;
import com.yuyin.live.biz.HnHeartBeatCallBiz;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;

/**
 * 创建日期：2022/4/6 10:03 上午
 *
 * @author lixiaodong
 * @version 1.0
 * 类说明：
 */
public class HnHeartbeatCardFragment extends HnViewPagerBaseFragment implements BaseRequestStateListener {

    //加载
    @BindView(R.id.loading)
    HnLoadingLayout mLoading;
    //卡片视图
    @BindView(R.id.mBanner)
    CustomMZBannerView mBanner;

    //心动卡片/挚爱卡片数据集
    private List<HnHeartbeatCardModel.Card> mData = new ArrayList<>();

    private HnHeartBeatCallBiz mCallBiz;

    //性别
    private String mGender;
    //是否是明星订单
    private boolean isSuper;
    //是否从首页进入
    private boolean isHomeEnter;

    //ViewPager当前选中下标
    private int mSelectedCardIndex = 0;

    @Override
    public int getContentViewId() {
        return R.layout.fragment_heatbeat_card;
    }

    public static HnHeartbeatCardFragment newInstance(boolean isSupper, String gender) {
        return newInstance(isSupper, gender, false);
    }

    /**
     * 创建
     *
     * @param isSupper    是否明星订单
     * @param gender      性别
     * @param isHomeEnter 是否从首页进入
     * @return
     */
    public static HnHeartbeatCardFragment newInstance(boolean isSupper, String gender, boolean isHomeEnter) {
        HnHeartbeatCardFragment fragment = new HnHeartbeatCardFragment();
        Bundle args = new Bundle();
        args.putBoolean("isSupper", isSupper);
        args.putBoolean("isHomeEnter", isHomeEnter);
        args.putString("gender", gender);
        fragment.setArguments(args);
        return fragment;
    }


    @Override
    public void initView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        mCallBiz = new HnHeartBeatCallBiz(mActivity);
        mCallBiz.setListener(this);
        initViewPager();
        if (getArguments() != null) {
            isSuper = getArguments().getBoolean("isSupper");
            isHomeEnter = getArguments().getBoolean("isHomeEnter");
            mGender = getArguments().getString("gender");
        }
        if (!isHomeEnter) {
            mCallBiz.getHeartbeatCard(isSuper, mGender);
        }
    }


    private void initViewPager() {
        mBanner.setIndicatorVisible(false);
        mBanner.pause();
        mBanner.addPageChangeListener(new ViewPager.OnPageChangeListener() {
            @Override
            public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {

            }

            @Override
            public void onPageSelected(int position) {
                mSelectedCardIndex = position;
                Log.e("onBind", "onPageSelected=" + position);
            }

            @Override
            public void onPageScrollStateChanged(int state) {

            }
        });
    }


    @Override
    public void fetchData() {
        mCallBiz.getHeartbeatCard(isSuper, mGender);
    }

    @Override
    public void requesting() {
        setLoadViewState(HnLoadingLayout.Loading, mLoading);
    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (mActivity == null || mActivity.isFinishing() || mActivity.isDestroyed() || mCallBiz == null)
            return;
        setLoadViewState(HnLoadingLayout.Success, mLoading);
        if (mCallBiz.HEARTBEAT_CARD.equals(type)) {
            //获取心动卡片
            HnHeartbeatCardModel model = (HnHeartbeatCardModel) obj;
            mData.clear();
            mData.addAll(model.getD().getCard_list());
            mBanner.setPages(mData, isSuper);
        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        setLoadViewState(HnLoadingLayout.Success, mLoading);
        HnToastUtils.showCenterToast(msg);
    }

    @Override
    public void onStop() {
        super.onStop();
        if (mBanner.getAdapter() != null) {
            mBanner.getAdapter().stopPlayingVoice();
        }
    }

    /**
     * 获取当前选中的卡片数据
     */
    public HnHeartbeatCardModel.Card getSelectedCard() {
        if (mSelectedCardIndex == -1) {
            return null;
        }
        try {
            return mData.get(mSelectedCardIndex);
        } catch (IndexOutOfBoundsException e) {
            e.printStackTrace();
        }
        return null;
    }
}
