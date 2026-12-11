package com.yuyin.live.ui.guild.activity;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.base.HnViewPagerBaseFragment;
import com.hn.library.base.adapter.BaseViewHolder;
import com.hn.library.base.adapter.CommRecyclerAdapter;
import com.hn.library.base.adapter.OnItemClickListener;
import com.hn.library.ext.ExtKt;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.recycler.FlowLayoutManager;
import com.hn.library.recycler.HnLinearLayoutManager;
import com.hn.library.refresh.PtrClassicFrameLayout;
import com.hn.library.refresh.PtrDefaultHandler;
import com.hn.library.refresh.PtrFrameLayout;
import com.hn.library.utils.HnSystemUtils;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.view.edit.HnEditText;
import com.reslibrarytwo.event.HnSearchEvent;
import com.reslibrarytwo.model.HnGuildRankModel;
import com.reslibrarytwo.model.HnSearchResultUserModel;
import com.yuyin.live.R;
import com.yuyin.live.biz.HnGuildBiz;
import com.yuyin.live.biz.HnUserBiz;
import com.yuyin.live.ui.guild.adapter.HnGuildHomeRankAdapter;
import com.yuyin.live.ui.guild.adapter.HnGuildSearchAdapter;
import com.yuyin.live.ui.search.adapter.HnSearchResultUserAdapter;
import com.yuyin.live.ui.search.fragment.HnSearchRoomFragment;
import com.yuyin.live.ui.search.fragment.HnSearchUserFragment;
import com.yuyin.live.ui.userhome.activity.HnUserHomeActivity;
import com.yuyin.live.utils.HnHawkUtil;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;
import butterknife.OnClick;

/**
 */

public class HnGuildSearchActivity extends BaseActivity implements BaseRequestStateListener {

    @BindView(R.id.mRecycler)
    RecyclerView mRecycler;
    @BindView(R.id.mRefresh)
    PtrClassicFrameLayout mRefresh;
    @BindView(R.id.mLoading)
    HnLoadingLayout mLoadLayout;
    @BindView(R.id.mEtSearch)
    HnEditText mEtSearch;
    @BindView(R.id.mTvSearch)
    TextView mTvSearch;


    private View mEmptyLayout;
    private HnGuildSearchAdapter mAdapter;

    private HnGuildBiz mGuildBiz;
    private int mPage=1;


    @Override
    public int getContentViewId() {
        return R.layout.fragment_guild_search;
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {
        setShowTitleBar(true);
        setShowBack(true);
        setTitle(R.string.search_guild);
        mGuildBiz = new HnGuildBiz();
        mGuildBiz.setListener(this);
        initListener();
        ExtKt.onClick(mTvSearch, 1000, tv -> {
            mPage=1;
            getSearchData();
            return null;
        });
    }

    @Override
    public void getInitData() {

        mEtSearch.setOnEditorActionListener((v, actionId, event) -> {
                    if (actionId == EditorInfo.IME_ACTION_SEARCH) {
                        HnSystemUtils.hideSoftInput(mEtSearch);
                        getSearchData();

                        return true;
                    }
                    return false;
                }

        );
    }




    private void initListener() {
        mRefresh.setMode(PtrFrameLayout.Mode.NONE);
        setLoadViewState(HnLoadingLayout.Success, mLoadLayout);
        mLoadLayout.setOnReloadListener(v -> {
            mPage=1;
            getSearchData();
        });
        mRecycler.setLayoutManager(new HnLinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
        mAdapter = new HnGuildSearchAdapter();
        mRecycler.setHasFixedSize(true);
        mRecycler.setAdapter(mAdapter);

//        mUserAdapter.getLoadMoreModule().setLoadMoreView(new CustomLoadMoreView());
//        mUserAdapter.getLoadMoreModule().setPreLoadNumber(6);
//        mUserAdapter.getLoadMoreModule().setOnLoadMoreListener(() -> {
////            mPage += 1;
////            getSearchData();
//        });

        /**空数据*/
        mEmptyLayout = LayoutInflater.from(this).inflate(R.layout.empty_data_layout, (ViewGroup) mRecycler.getParent(), false);
        HnLoadingLayout mLoadLayout = mEmptyLayout.findViewById(R.id.mLoading);
        mLoadLayout.setEmptyText((R.string.now_no_search));
        mLoadLayout.setEmptyImage((R.drawable.tx_icon_search_empty));
        mLoadLayout.setStatus(HnLoadingLayout.Empty);
        mRefresh.setPtrHandler(new PtrDefaultHandler() {
            @Override
            public void onRefreshBegin(PtrFrameLayout frame) {
                mPage=1;
                getSearchData();
            }
        });
        mAdapter.setOnItemClickListener((adapter, view, position) -> {
            if (position >= mAdapter.getDefItemCount()) return;
            HnGuildActivity.Companion.start(HnGuildSearchActivity.this, mAdapter.getItem(position).getOrganization_id());
        });
    }



    private void getSearchData() {
        if(TextUtils.isEmpty(mEtSearch.getText())||TextUtils.isEmpty(mEtSearch.getText().toString().trim())){
            HnToastUtils.showCenterToast("请输入公会名称");
            return;
        }
        HnSystemUtils.hideSoftInput(mEtSearch);
        if (mGuildBiz != null) {
            mGuildBiz.getGuildSearch(mEtSearch.getText().toString().trim());
        }
    }





    @Override
    public void requesting() {

        setLoadViewState(HnLoadingLayout.Loading, mLoadLayout);
    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (mGuildBiz == null ||isFinishing()) return;
        if (mGuildBiz.GuildSearch.equals(type)) {
            refreshFinish();
            HnGuildRankModel model = (HnGuildRankModel) obj;
            if (model == null || model.getD() == null || model.getD().getList() == null) {
                showEmptyView();
            } else {
                if (mPage == 1) mAdapter.setList(model.getD().getList());
               else mAdapter.addData(model.getD().getList());
                showEmptyView();
            }
            HnUiUtils.setRefreshMode(mAdapter, mPage, 20, mAdapter.getDefItemCount());
        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (mGuildBiz == null ||isFinishing()) return;
        if (mGuildBiz.GuildSearch.equals(type)) {
            HnToastUtils.showCenterToast( msg);
            refreshFinish();
            showEmptyView();
            HnUiUtils.setRefreshMode(mAdapter, mPage, 20, mAdapter.getDefItemCount());
        }
    }

    /**
     * 没有直播列表数据时调用
     */
    public synchronized void showEmptyView() {
        setLoadViewState(HnLoadingLayout.Success, mLoadLayout);
        if (mAdapter == null || mAdapter.getDefItemCount() < 1) {
            if (mAdapter != null && mEmptyLayout != null) {
                if ((ViewGroup) (mEmptyLayout.getParent()) != null)
                    ((ViewGroup) (mEmptyLayout.getParent())).removeView(mEmptyLayout);
                mAdapter.setEmptyView(mEmptyLayout);
            }
        }
        setNetwork(mLoadLayout);

    }

    protected void refreshFinish() {
        if (mRefresh != null) mRefresh.refreshComplete();
    }


}
