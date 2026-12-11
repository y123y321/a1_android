package com.yuyin.live.ui.mall.fragment;

import android.os.Bundle;
import androidx.recyclerview.widget.GridLayoutManager;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;

import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.base.HnViewPagerBaseFragment;
import com.hn.library.dialog.HnTipDialog;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.recycler.HnMeaRecyclerView;
import com.reslibrarytwo.model.HnMallIntegralModel;
import com.reslibrarytwo.model.HnMallListModel;
import com.yuyin.live.R;
import com.yuyin.live.ui.mall.activity.HnPersonalityEnterRoomEffectActivity;
import com.yuyin.live.ui.mall.activity.HnPersonalityMallActivity;
import com.yuyin.live.ui.mall.activity.HnPersonalityMallMoreActivity;
import com.yuyin.live.ui.mall.adapter.HnMallPersonalityTireMoreAdapter;
import com.yuyin.live.biz.HnMallBiz;
import com.yuyin.live.ui.mall.dialog.HnPersonalityBubbleDialog;
import com.yuyin.live.ui.mall.dialog.HnPersonalityEnterRoomDialog;
import com.yuyin.live.ui.mall.dialog.HnPersonalityFrameDialog;
import com.yuyin.live.ui.mall.dialog.HnPersonalityMountDialog;
import com.yuyin.live.ui.mall.dialog.HnPersonalitySpeakHaloDialog;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;
import butterknife.OnClick;

/**
 */

public class HnIntegralMallFragment extends HnViewPagerBaseFragment implements BaseRequestStateListener {
    @BindView(R.id.mRlFrame)
    RelativeLayout mRlFrame;
    @BindView(R.id.mRecyclerFrame)
    HnMeaRecyclerView mRecyclerFrame;
    @BindView(R.id.mRlBubble)
    RelativeLayout mRlBubble;
    @BindView(R.id.mRecyclerBubble)
    HnMeaRecyclerView mRecyclerBubble;
    @BindView(R.id.mRlMount)
    RelativeLayout mRlMount;
    @BindView(R.id.mRecyclerMount)
    HnMeaRecyclerView mRecyclerMount;

    @BindView(R.id.mRlEnter)
    RelativeLayout mRlEnter;
    @BindView(R.id.mRecyclerEnter)
    HnMeaRecyclerView mRecyclerEnter;

    @BindView(R.id.mRlSpeck)
    RelativeLayout mRlSpeck;
    @BindView(R.id.mRecyclerSpeck)
    HnMeaRecyclerView mRecyclerSpeck;

    @BindView(R.id.loading)
    HnLoadingLayout mLoadLayout;

    private HnMallBiz mMallBiz;

    private List<HnMallListModel.DBean.ListBean> mFrameData = new ArrayList();
    private HnMallPersonalityTireMoreAdapter mFrameAdapter;

    private List<HnMallListModel.DBean.ListBean> mBubbleData = new ArrayList();
    private HnMallPersonalityTireMoreAdapter mBubbleAdapter;

    private List<HnMallListModel.DBean.ListBean> mMountData = new ArrayList();
    private HnMallPersonalityTireMoreAdapter mMountAdapter;

    private List<HnMallListModel.DBean.ListBean> mEnterData = new ArrayList();
    private HnMallPersonalityTireMoreAdapter mEnterAdapter;

    private List<HnMallListModel.DBean.ListBean> mSpeckData = new ArrayList();
    private HnMallPersonalityTireMoreAdapter mSpeckAdapter;

    public static HnIntegralMallFragment newInstance() {
        HnIntegralMallFragment fragment = new HnIntegralMallFragment();
        return fragment;
    }

    @Override
    public int getContentViewId() {
        return R.layout.fragment_integral_mall;
    }

    @Override
    public void initView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        setLoadViewState(HnLoadingLayout.Loading, mLoadLayout);
        mMallBiz = new HnMallBiz(mActivity);
        mMallBiz.setListener(this);
        initListener();
    }

    private void initListener() {
        setLoadViewState(HnLoadingLayout.Loading, mLoadLayout);
        mLoadLayout.setOnReloadListener(v -> {
            fetchData();
        });
        mRecyclerFrame.setNestedScrollingEnabled(false);
        mRecyclerMount.setNestedScrollingEnabled(false);
        mRecyclerSpeck.setNestedScrollingEnabled(false);
        mRecyclerEnter.setNestedScrollingEnabled(false);
        mRecyclerBubble.setNestedScrollingEnabled(false);


        mRecyclerFrame.setHasFixedSize(true);
        mRecyclerFrame.setPadding(10, 0, 10, 0);
        mRecyclerFrame.setLayoutManager(new GridLayoutManager(mActivity, 3));
        mFrameAdapter = new HnMallPersonalityTireMoreAdapter(mFrameData, false);
        mRecyclerFrame.setAdapter(mFrameAdapter);


        mRecyclerBubble.setHasFixedSize(true);
        mRecyclerBubble.setPadding(10, 0, 10, 0);
        mRecyclerBubble.setLayoutManager(new GridLayoutManager(mActivity, 3));
        mBubbleAdapter = new HnMallPersonalityTireMoreAdapter(mBubbleData, false);
        mRecyclerBubble.setAdapter(mBubbleAdapter);


        mRecyclerMount.setHasFixedSize(true);
        mRecyclerMount.setPadding(10, 0, 10, 0);
        mRecyclerMount.setLayoutManager(new GridLayoutManager(mActivity, 3));
        mMountAdapter = new HnMallPersonalityTireMoreAdapter(mMountData, false);
        mRecyclerMount.setAdapter(mMountAdapter);


        mRecyclerEnter.setHasFixedSize(true);
        mRecyclerEnter.setPadding(10, 0, 10, 0);
        mRecyclerEnter.setLayoutManager(new GridLayoutManager(mActivity, 3));
        mEnterAdapter = new HnMallPersonalityTireMoreAdapter(mEnterData, false);
        mRecyclerEnter.setAdapter(mEnterAdapter);


        mRecyclerSpeck.setHasFixedSize(true);
        mRecyclerSpeck.setPadding(10, 0, 10, 0);
        mRecyclerSpeck.setLayoutManager(new GridLayoutManager(mActivity, 3));
        mSpeckAdapter = new HnMallPersonalityTireMoreAdapter(mSpeckData, false);
        mRecyclerSpeck.setAdapter(mSpeckAdapter);

        mFrameAdapter.setOnItemClickListener((adapter, view, position) -> {
            if (position >= mFrameData.size()) return;
            mFrameAdapter.setSelectItem(mFrameData.get(position).getOrnament_id());
            mBubbleAdapter.setSelectItem("-1");
            mMountAdapter.setSelectItem("-1");
            mSpeckAdapter.setSelectItem("-1");
            mEnterAdapter.setSelectItem("-1");
            HnPersonalityFrameDialog.getInstance(mFrameData.get(position), true).setOnDialogCLickListener(() -> {
                if (mActivity != null) {
                    buySuccess();
                }
                if (getActivity() != null)
                    ((HnPersonalityMallActivity) getActivity()).setUserFrame();
            }).show(mActivity.getFragmentManager(), "personalityFrame");
        });
        mBubbleAdapter.setOnItemClickListener((adapter, view, position) -> {
            if (position >= mBubbleData.size()) return;
            mBubbleAdapter.setSelectItem(mBubbleData.get(position).getOrnament_id());
            mSpeckAdapter.setSelectItem("-1");
            mEnterAdapter.setSelectItem("-1");
            mFrameAdapter.setSelectItem("-1");
            mMountAdapter.setSelectItem("-1");
            HnPersonalityBubbleDialog.getInstance(mBubbleData.get(position), true).setOnDialogCLickListener(() -> {
                if (mActivity != null) {
                    buySuccess();
                }
            }).show(mActivity.getFragmentManager(), "personalityBubble");
        });
        mMountAdapter.setOnItemClickListener((adapter, view, position) -> {
            if (position >= mMountData.size()) return;
            mMountAdapter.setSelectItem(mMountData.get(position).getOrnament_id());
            mSpeckAdapter.setSelectItem("-1");
            mEnterAdapter.setSelectItem("-1");
            mFrameAdapter.setSelectItem("-1");
            mBubbleAdapter.setSelectItem("-1");
            HnPersonalityMountDialog.getInstance(mMountData.get(position), true).setOnDialogCLickListener(() -> {
                if (mActivity != null) {
                    buySuccess();
                }
            }).show(mActivity.getFragmentManager(), "personalityMount");
        });

        mEnterAdapter.setOnItemClickListener((adapter, view, position) -> {
            if (position >= mEnterData.size()) return;
            mEnterAdapter.setSelectItem(mEnterData.get(position).getOrnament_id());
            mSpeckAdapter.setSelectItem("-1");
            mMountAdapter.setSelectItem("-1");
            mFrameAdapter.setSelectItem("-1");
            mBubbleAdapter.setSelectItem("-1");
            HnPersonalityEnterRoomDialog.getInstance(mEnterData.get(position), true).setOnDialogCLickListener(() -> {
                if (mActivity != null) {
                    buySuccess();
                }
            }).show(mActivity.getFragmentManager(), "enterRoom");
        });

        mSpeckAdapter.setOnItemClickListener((adapter, view, position) -> {
            if (position >= mSpeckData.size()) return;
            mSpeckAdapter.setSelectItem(mSpeckData.get(position).getOrnament_id());
            mMountAdapter.setSelectItem("-1");
            mEnterAdapter.setSelectItem("-1");
            mFrameAdapter.setSelectItem("-1");
            mBubbleAdapter.setSelectItem("-1");
            HnPersonalitySpeakHaloDialog.getInstance(mSpeckData.get(position), true).setOnDialogCLickListener(() -> {
                if (mActivity != null) {
                    buySuccess();
                }
            }).show(mActivity.getFragmentManager(), "speakHalo");
        });

    }

    private void buySuccess() {
        mActivity.setTipDialog("恭喜你，购买成功", HnTipDialog.Builder.ICON_TYPE_SUCCESS);
    }

    @Override
    public void fetchData() {
        mMallBiz.getIntegralMall();
    }


    @OnClick({R.id.mTvFrameMore, R.id.mTvBubbleMore, R.id.mTvMountMore,R.id.mTvEnterMore,R.id.mTvSpeckMore})
    public void onViewClicked(View view) {
        switch (view.getId()) {
            case R.id.mTvSpeckMore:
                HnPersonalityMallMoreActivity.luncher(mActivity, HnPersonalityTireFragment.PersonalitySoundWave,false);
                break;
            case R.id.mTvEnterMore:
                HnPersonalityEnterRoomEffectActivity.luncher(mActivity,HnPersonalityTireFragment.PersonalityEntranceEffects,false);
                break;
            case R.id.mTvFrameMore:
                HnPersonalityMallMoreActivity.luncher(mActivity, HnPersonalityTireFragment.PersonalityFrame,false);
                break;
            case R.id.mTvBubbleMore:
                HnPersonalityMallMoreActivity.luncher(mActivity, HnPersonalityTireFragment.PersonalityBubble,false);
                break;
            case R.id.mTvMountMore:
                HnPersonalityMallMoreActivity.luncher(mActivity, HnPersonalityTireFragment.PersonalityMount,false);
                break;
        }
    }

    @Override
    public void requesting() {

    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (mActivity == null || mMallBiz == null) return;
        if (mMallBiz.MallIntegralData.equals(type)) {
            HnMallIntegralModel model = (HnMallIntegralModel) obj;
            if (model == null || model.getD() == null) {
                showEmptyView();
            } else {
                mFrameData.clear();
                if (model.getD().getAvatar_frame() != null && model.getD().getAvatar_frame().size() > 3) {
                    mFrameData.addAll(model.getD().getAvatar_frame().subList(0, 3));
                } else {
                    mFrameData.addAll(model.getD().getAvatar_frame());
                }
                mFrameAdapter.notifyDataSetChanged();

                mBubbleData.clear();
                if (model.getD().getBubble() != null && model.getD().getBubble().size() > 3) {
                    mBubbleData.addAll(model.getD().getBubble().subList(0, 3));
                } else {
                    mBubbleData.addAll(model.getD().getBubble());
                }
                mBubbleAdapter.notifyDataSetChanged();

                mMountData.clear();
                if (model.getD().getMount() != null && model.getD().getMount().size() > 3) {
                    mMountData.addAll(model.getD().getMount().subList(0, 3));
                } else {
                    mMountData.addAll(model.getD().getMount());
                }
                mMountAdapter.notifyDataSetChanged();

                mEnterData.clear();
                if (model.getD().getEntrance_effects() != null && model.getD().getEntrance_effects().size() > 3) {
                    mEnterData.addAll(model.getD().getEntrance_effects().subList(0, 3));
                } else {
                    mEnterData.addAll(model.getD().getEntrance_effects());
                }
                mEnterAdapter.notifyDataSetChanged();

                mSpeckData.clear();
                if (model.getD().getSound_wave() != null && model.getD().getSound_wave().size() > 3) {
                    mSpeckData.addAll(model.getD().getSound_wave().subList(0, 3));
                } else {
                    mSpeckData.addAll(model.getD().getSound_wave());
                }
                mSpeckAdapter.notifyDataSetChanged();

                showEmptyView();
            }
        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (mActivity == null || mMallBiz == null) return;
        if (mMallBiz.MallIntegralData.equals(type)) {
            showEmptyView();
        }
    }

    /**
     * 没有直播列表数据时调用
     */
    public synchronized void showEmptyView() {
        setLoadViewState(HnLoadingLayout.Success, mLoadLayout);
        if (mFrameData.size() < 1) {
            mRlFrame.setVisibility(View.GONE);
            mRecyclerFrame.setVisibility(View.GONE);
        } else {
            mRlFrame.setVisibility(View.VISIBLE);
            mRecyclerFrame.setVisibility(View.VISIBLE);
        }

        if (mBubbleData.size() < 1) {
            mRlBubble.setVisibility(View.GONE);
            mRecyclerBubble.setVisibility(View.GONE);
        } else {
            mRlBubble.setVisibility(View.VISIBLE);
            mRecyclerBubble.setVisibility(View.VISIBLE);
        }

        if (mMountData.size() < 1) {
            mRlMount.setVisibility(View.GONE);
            mRecyclerMount.setVisibility(View.GONE);
        } else {
            mRlMount.setVisibility(View.VISIBLE);
            mRecyclerMount.setVisibility(View.VISIBLE);
        }

        if (mEnterData.size() < 1) {
            mRlEnter.setVisibility(View.GONE);
            mRecyclerEnter.setVisibility(View.GONE);
        } else {
            mRlEnter.setVisibility(View.VISIBLE);
            mRecyclerEnter.setVisibility(View.VISIBLE);
        }  if (mSpeckData.size() < 1) {
            mRlSpeck.setVisibility(View.GONE);
            mRecyclerSpeck.setVisibility(View.GONE);
        } else {
            mRlSpeck.setVisibility(View.VISIBLE);
            mRecyclerSpeck.setVisibility(View.VISIBLE);
        }


        if (mFrameData.size() < 1 && mBubbleData.size() < 1
                && mMountData.size() < 1 && mSpeckData.size() < 1
                && mEnterData.size() < 1) {
            setLoadViewState(HnLoadingLayout.Empty, mLoadLayout);
        }
        setNetwork(mLoadLayout);

    }
}
