package com.yuyin.live.ui.community.activity;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.os.Bundle;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;

import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.config.HnConstants;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.utils.HnDimenUtil;
import com.hn.library.utils.HnUiUtils;
import com.reslibrarytwo.event.EventBusBean;
import com.reslibrarytwo.model.HnHomeCateRoomModel;
import com.yuyin.live.R;
import com.yuyin.live.ui.community.adapter.HnVoicePublishPartyRoomAdapter;
import com.yuyin.live.biz.HnHomeBiz;
import com.yuyin.live.room.TtRoomConstans;
import com.yuyin.live.room.activity.HnRoomEnterActivity;

import org.greenrobot.eventbus.EventBus;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;
import butterknife.OnClick;

/**
 */

public class HnVoicePublishSuccessActivity extends BaseActivity implements BaseRequestStateListener {
    @BindView(R.id.mTvAnim)
    ImageView mIvAnim;
    @BindView(R.id.mRecycler)
    RecyclerView mRecycler;
    @BindView(R.id.mLoadingLayout)
    HnLoadingLayout mLoadingLayout;
    private HnHomeBiz mHomeBiz;

    private List<HnHomeCateRoomModel.DBean.ListBean> mData = new ArrayList<>();
    private HnVoicePublishPartyRoomAdapter mAdapter;
    private View mEmptyLayout;

    @Override
    public int getContentViewId() {
        return R.layout.activity_voice_publish_success;
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {
        setTitle(R.string.mood);
        setShowBack(true);
        mHomeBiz = new HnHomeBiz(this);
        mHomeBiz.setListener(this);
        initListener();
        startAnim();
    }

    private void initListener() {
        setLoadViewState(HnLoadingLayout.Loading, mLoadingLayout);
        mLoadingLayout.setOnReloadListener(v -> {
            getInitData();
        });
        mRecycler.setHasFixedSize(true);
        mRecycler.addItemDecoration(new HnSpacesItemDecoration(HnDimenUtil.dp2px(this, 4)));
        mRecycler.setLayoutManager(new GridLayoutManager(this, 3));
        mAdapter = new HnVoicePublishPartyRoomAdapter(mData);


        /**空数据*/
        mEmptyLayout = LayoutInflater.from(this).inflate(R.layout.empty_data_layout, (ViewGroup) mRecycler.getParent(), false);
        HnLoadingLayout mLoadLayout = mEmptyLayout.findViewById(R.id.mLoading);
        mLoadLayout.setEmptyText(HnUiUtils.getString(R.string.now_no_data));
        mLoadLayout.setStatus(HnLoadingLayout.Empty);

        mRecycler.setAdapter(mAdapter);

        mAdapter.setOnItemClickListener((adapter, view, position) -> {
            if (position >= mData.size()) return;
            HnRoomEnterActivity.luncher(this, mData.get(position).getRoom_id(),
                    "Y".equals(mData.get(position).getRoom_auth_flg()) ? true : false,
                    mData.get(position).getRoom_user_id(), null);
        });

    }

    @Override
    public void getInitData() {
        if (mHomeBiz != null)
            mHomeBiz.getRoomListData(TtRoomConstans.ROOM_LIST_TYPE_RECOMMEND, "-1", 1);
    }


    @OnClick({R.id.mTvMoreVoice, R.id.mTvMoreRoom})
    public void onViewClicked(View view) {
        switch (view.getId()) {
            case R.id.mTvMoreVoice:
                finish();
                break;
            case R.id.mTvMoreRoom:
                EventBus.getDefault().post(new EventBusBean(0, HnConstants.EventBus.Home_Change_Tab, null));
                finish();
                break;
        }
    }

    @Override
    public void requesting() {

    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (isFinishing() || mHomeBiz == null) return;
        if (mHomeBiz.HomeRoomList.equals(type)) {
            HnHomeCateRoomModel model = (HnHomeCateRoomModel) obj;
            if (model == null || model.getD() == null || model.getD().getList() == null) {
                showEmptyView();
            } else {
                mData.clear();
                if (model.getD().getList().size() > 6) {
                    mData.addAll(model.getD().getList().subList(0, 6));
                } else {
                    mData.addAll(model.getD().getList());
                }

                mAdapter.notifyDataSetChanged();
                showEmptyView();
            }
        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (isFinishing() || mHomeBiz == null) return;
        if (mHomeBiz.HomeRoomList.equals(type)) {
            showEmptyView();
        }
    }

    /**
     * 没有直播列表数据时调用
     */
    public synchronized void showEmptyView() {
        setLoadViewState(HnLoadingLayout.Success, mLoadingLayout);
        if (mData == null || mData.size() < 1) {
            if (mAdapter != null && mEmptyLayout != null) {
                if ((ViewGroup) (mEmptyLayout.getParent()) != null)
                    ((ViewGroup) (mEmptyLayout.getParent())).removeView(mEmptyLayout);
                mAdapter.setEmptyView(mEmptyLayout);
            }
        }
        setNetwork(mLoadingLayout);

    }


    private void startAnim() {
        ObjectAnimator alpha = ObjectAnimator.ofFloat(mIvAnim, View.ALPHA, 0f, 1f);
        alpha.setRepeatCount(ValueAnimator.INFINITE);//无限循环
        ObjectAnimator alpha2 = ObjectAnimator.ofFloat(mIvAnim, View.ALPHA, 1f, 0f);
        alpha2.setRepeatCount(ValueAnimator.INFINITE);//无限循环

        AnimatorSet enter = new AnimatorSet();
        enter.setDuration(1000);
        enter.setInterpolator(new LinearInterpolator());
        enter.playSequentially(alpha, alpha2);
        enter.setTarget(mIvAnim);
        enter.start();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (mIvAnim != null) mIvAnim.clearAnimation();
    }


    class HnSpacesItemDecoration extends RecyclerView.ItemDecoration {
        private int space;


        public HnSpacesItemDecoration(int space) {
            this.space = space;

        }


        @Override
        public void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
            //不是第一个的格子都设一个左边和底部的间距

            //由于每行都只有2个，所以第一个都是2的倍数，把左边距设为0
            if (parent.getLayoutManager() instanceof GridLayoutManager) {
                outRect.bottom = space;
                outRect.top = space;
                outRect.left = space;
                outRect.right = space;
            }
        }
    }
}
