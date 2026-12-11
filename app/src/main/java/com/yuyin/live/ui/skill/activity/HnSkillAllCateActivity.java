package com.yuyin.live.ui.skill.activity;

import android.content.Intent;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.livedatabus.BusConstant;
import com.hn.library.livedatabus.LiveDataBus;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.refresh.PtrClassicFrameLayout;
import com.hn.library.refresh.PtrDefaultHandler;
import com.hn.library.refresh.PtrFrameLayout;
import com.hn.library.utils.HnUiUtils;
import com.reslibrarytwo.model.HnSkillAllCateModel;
import com.yuyin.live.R;
import com.yuyin.live.ui.skill.adapter.HnSkillAllCateAdapter;
import com.yuyin.live.biz.HnSkillBiz;
import com.yuyin.live.track.HnTracking;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;

/**
 */

public class HnSkillAllCateActivity extends BaseActivity implements BaseRequestStateListener {
    @BindView(R.id.mRecycler)
    RecyclerView mRecycler;
    @BindView(R.id.mRefresh)
    PtrClassicFrameLayout mRefresh;
    @BindView(R.id.mLoadingLayout)
    HnLoadingLayout mLoadingLayout;
    private View mEmptyLayout;
    private HnSkillBiz mSkillBiz;
    private HnSkillAllCateAdapter mAdapter;
    private List<HnSkillAllCateModel.DBean.ListBean> mData = new ArrayList<>();

    public static void actionStart(BaseActivity activity,String trackConst){
        activity.startActivity(
                new Intent(activity,HnSkillAllCateActivity.class)
                .putExtra("trackConst",trackConst)
        );
    }

    @Override
    public int getContentViewId() {
        return R.layout.activity_skill_all_cate;
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {
        setShowBack(true);
        setTitle(R.string.accompany_all);
        setColorStatue(R.color.main_color, true);
        setToolbarColor(R.color.main_color);
        setContentLayoutColor(R.color.main_color);
        if (!TextUtils.isEmpty(getIntent().getStringExtra("trackConst"))){
            HnTracking.INSTANCE.onPageStart(getIntent().getStringExtra("trackConst"),HnTracking.INSTANCE.getRandomStr());
        }

        mSkillBiz = new HnSkillBiz(this);
        mSkillBiz.setListener(this);
        initListener();
    }

    private void initListener() {
        mRefresh.disableWhenHorizontalMove(true);
        mRefresh.setMode(PtrFrameLayout.Mode.NONE);
        mRefresh.setPtrHandler(new PtrDefaultHandler() {
            @Override
            public void onRefreshBegin(PtrFrameLayout frame) {
               getInitData();
            }
        });
        mAdapter = new HnSkillAllCateAdapter(mData);
        mRecycler.setLayoutManager(new GridLayoutManager(this,2));
        mRecycler.setHasFixedSize(true);
        mRecycler.setAdapter(mAdapter);
        /**空数据*/
        mEmptyLayout = LayoutInflater.from(this).inflate(R.layout.empty_data_layout, (ViewGroup) mRecycler.getParent(), false);
        HnLoadingLayout mLoadLayout = mEmptyLayout.findViewById(R.id.mLoading);
        mLoadLayout.setEmptyText(HnUiUtils.getString(R.string.now_no_cate));
        mLoadLayout.setStatus(HnLoadingLayout.Empty);

        mAdapter.setOnItemClickListener(new OnItemClickListener() {
            @Override
            public void onItemClick(@NonNull BaseQuickAdapter<?, ?> adapter, @NonNull View view, int position) {
                if(position>=mData.size())return;
                LiveDataBus.INSTANCE.with(BusConstant.Setting.SKILL_CHECK).postStickData(position);
                SkillCateAllAndListActivity.Companion.start(HnSkillAllCateActivity.this, mData.get(position).getSkill_id());
            }
        });
    }

    @Override
    public void getInitData() {
        mSkillBiz.getSkillCateAll(false);
    }


    @Override
    public void requesting() {

    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (isFinishing() || mSkillBiz == null) return;
        if (mSkillBiz.SkillCateAll.equals(type)) {
            closeRefresh(mRefresh);
            setLoadViewState(HnLoadingLayout.Success, mLoadingLayout);
            HnSkillAllCateModel model = (HnSkillAllCateModel) obj;
            if (model.getD().getList() != null && model.getD().getList().size() > 0) {
                mData.clear();
                mData.addAll(model.getD().getList());
                if (mAdapter != null) mAdapter.notifyDataSetChanged();
            }
            showEmptyView();
        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (isFinishing() || mSkillBiz == null) return;
        if (mSkillBiz.SkillCateAll.equals(type)) {
            closeRefresh(mRefresh);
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
}
