package com.yuyin.live.room.activity;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.widget.ImageView;
import android.widget.TextView;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemChildClickListener;

import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.dialog.CommDialog;
import com.hn.library.fresco.FrescoImageView;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.recycler.HnLinearLayoutManager;
import com.hn.library.refresh.PtrClassicFrameLayout;
import com.hn.library.refresh.PtrDefaultHandler;
import com.hn.library.refresh.PtrFrameLayout;
import com.hn.library.utils.HnSystemUtils;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.view.CustomLoadMoreView;
import com.hn.library.view.edit.HnEditText;
import com.opensource.svgaplayer.SVGAImageView;
import com.reslibrarytwo.model.HnUserListModel;
import com.yuyin.live.R;
import com.yuyin.live.biz.HnRoomBiz;
import com.yuyin.live.biz.HnUserBiz;
import com.hn.library.ext.ImageViewExtKt;
import com.yuyin.live.room.TtRoomConstans;
import com.yuyin.live.room.adapter.HnRoomSearchUserAdapter;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;
import butterknife.OnClick;

/**
 * 房间信息操作  管理员  黑名单
 */

public class HnRoomMessageOperationActivity extends BaseActivity implements BaseRequestStateListener {


    @BindView(R.id.mIvBg)
    ImageView mIvBg;
    @BindView(R.id.mSVGARoomBg)
    SVGAImageView mSVGARoomBg;
    @BindView(R.id.mViewTop)
    View mViewTop;
    @BindView(R.id.search_et)
    HnEditText mEtSearch;
    @BindView(R.id.recyclerview)
    RecyclerView mRecyclerview;
    @BindView(R.id.ptr_refresh)
    PtrClassicFrameLayout mRefresh;
    @BindView(R.id.loading)
    HnLoadingLayout mLoading;
    @BindView(R.id.mTvSubTitle)
    TextView mTvSubTitle;

    private List<HnUserListModel.DBean.ListBean> mData = new ArrayList<>();
    private HnRoomSearchUserAdapter mAdapter;
    private HnUserBiz mUserBiz;
    private HnRoomBiz mRoomBiz;
    private View mEmptyLayout;
    private int mPage = 1;
    private String mSearchContent;
    private String mRoomId;
    private boolean mIsBack;
    private boolean isShowSub;
    private String roomBg;
    private String roomBgSvga;

    public static void luncher(Activity activity, String roomId, boolean isBack, String tip,int pos,String roomBg,String roomBgSvga) {
        activity.startActivity(new Intent(activity, HnRoomMessageOperationActivity.class).putExtra("roomId", roomId)
                .putExtra("isBack", isBack).putExtra("tip", tip)
                .putExtra("pos", pos)
                .putExtra("roomBg", roomBg)
                .putExtra("roomBgSvga", roomBgSvga)
        );
    }

    public static void luncher(Activity activity, String roomId, boolean isBack, String tip,int pos,boolean isShowSub) {
        activity.startActivity(new Intent(activity, HnRoomMessageOperationActivity.class).putExtra("roomId", roomId)
                .putExtra("isBack", isBack).putExtra("tip", tip).putExtra("pos", pos)
        .putExtra("isShowSub",isShowSub));
    }

    @Override
    public int getContentViewId() {
        return R.layout.activity_room_message_operation;
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {
        mIsBack = getIntent().getBooleanExtra("isBack", false);
        isShowSub = getIntent().getBooleanExtra("isShowSub", true);
        mTvSubTitle.setVisibility(isShowSub ? View.VISIBLE : View.GONE);
        mRoomId = getIntent().getStringExtra("roomId");
        roomBg = getIntent().getStringExtra("roomBg");
        roomBgSvga = getIntent().getStringExtra("roomBgSvga");
        setImmersionStatue();
        setShowTitleBar(false);
        mUserBiz = new HnUserBiz(this);
        mUserBiz.setListener(this);
        mRoomBiz = new HnRoomBiz(this);
        mRoomBiz.setListener(this);
        mLoading.setEmptyText(HnUiUtils.getString(R.string.now_no_data));
        setLoadViewState(HnLoadingLayout.Success, mLoading);
        initAdapter();
        initListener();

        TtRoomConstans.setRoomBg(mIvBg,mSVGARoomBg,roomBg, roomBgSvga);
    }

    private void initListener() {
        mRefresh.setPtrHandler(new PtrDefaultHandler() {
            @Override
            public void onRefreshBegin(PtrFrameLayout frame) {
                if (TextUtils.isEmpty(mSearchContent)) {
                    refreshFinish();
                    return;
                }
                mPage = 1;
                getData();
            }
        });
        mAdapter.getLoadMoreModule().setOnLoadMoreListener(() -> {
            mPage += 1;
            getData();
        });
        mAdapter.setOnItemChildClickListener(new OnItemChildClickListener() {
            @Override
            public void onItemChildClick(@NonNull BaseQuickAdapter<?, ?> adapter, @NonNull View view, int position) {
                if (position >= mData.size()) return;
                switch (view.getId()) {
                    case R.id.mTvOperation:
                        if (mIsBack) {
                            if("Y".equals(mData.get(position).getIs_black())){
                                mRoomBiz.setRoomBlack(mRoomId, mData.get(position).getUser_id(), mData.get(position).getIs_black(), position);
                            }else {
                                CommDialog.newInstance(HnRoomMessageOperationActivity.this).setClickListen(new CommDialog.TwoSelDialog() {
                                    @Override
                                    public void leftClick() {

                                    }

                                    @Override
                                    public void rightClick() {
                                        mRoomBiz.setRoomBlack(mRoomId, mData.get(position).getUser_id(), mData.get(position).getIs_black(), position);
                                    }
                                }).setContent(HnUiUtils.getString(R.string.sure_black_user_inroom)).showDialog();

                            }
                        } else {
                            mRoomBiz.setRoomAdmin(mRoomId, mData.get(position).getUser_id(), mData.get(position).getIs_admin(), position);
                        }
                        break;

                }
            }
        });
        mEtSearch.setOnEditorActionListener(new TextView.OnEditorActionListener() {
                                                @Override
                                                public boolean onEditorAction(TextView v, int actionId, KeyEvent event) {
                                                    if (actionId == EditorInfo.IME_ACTION_SEARCH) {
                                                        HnSystemUtils.hideSoftInput(mEtSearch);
                                                        mSearchContent = mEtSearch.getText().toString().trim();
                                                        if (TextUtils.isEmpty(mSearchContent)) {
                                                          HnToastUtils.showCenterToast(  HnUiUtils.getString(R.string.please_input_user_name_or_id));
                                                            return true;
                                                        }
                                                        mPage = 1;
                                                        getData();
                                                        return true;
                                                    }
                                                    return false;
                                                }
                                            }

        );
    }

    @Override
    public void getInitData() {

    }

    private void getData() {
        HnSystemUtils.hideSoftInput(mEtSearch);
        if (mUserBiz != null)
            mUserBiz.getUserList(mIsBack ? HnUserBiz.UserLocationNotRoomBlack : HnUserBiz.UserLocationNotRoomAdmin,
                    mSearchContent, mPage, mRoomId, null);
    }

    private void initAdapter() {
        mAdapter = new HnRoomSearchUserAdapter(mData,!mIsBack);
        mRecyclerview.setLayoutManager(new HnLinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
        mAdapter.getLoadMoreModule().setLoadMoreView(new CustomLoadMoreView());
        mAdapter.getLoadMoreModule().setPreLoadNumber(6);


        mRefresh.setMode(PtrFrameLayout.Mode.REFRESH);
        mLoading.setOnReloadListener(new HnLoadingLayout.OnReloadListener() {
            @Override
            public void onReload(View v) {
                mPage = 1;
                getData();

            }
        });

        /**空数据*/
        mEmptyLayout = LayoutInflater.from(this).inflate(R.layout.empty_data_layout, (ViewGroup) mRecyclerview.getParent(), false);
        HnLoadingLayout mLoadLayout = mEmptyLayout.findViewById(R.id.mLoading);
        mLoadLayout.setEmptyText(HnUiUtils.getString(R.string.now_no_data));
        mLoadLayout.setStatus(HnLoadingLayout.Empty);

        mRecyclerview.setAdapter(mAdapter);

    }


    @OnClick({R.id.mIvBtnBack, R.id.mTvSubTitle, R.id.mTvSearch})
    public void onViewClicked(View view) {
        switch (view.getId()) {
            case R.id.mIvBtnBack:
                finish();
                break;
            case R.id.mTvSubTitle:
                HnRoomSetMessageActivity.luncher(this, mRoomId, true);
                break;
            case R.id.mTvSearch:
                mSearchContent = mEtSearch.getText().toString().trim();
                if (TextUtils.isEmpty(mSearchContent)) {
                  HnToastUtils.showCenterToast(  HnUiUtils.getString(R.string.please_input_user_name_or_id));
                    return;
                }
                mPage = 1;
                getData();
                break;
        }
    }

    @Override
    public void requesting() {

    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (isFinishing() || mUserBiz == null) return;
        if (mUserBiz.UserList.equals(type)) {
            setLoadViewState(HnLoadingLayout.Success, mLoading);
            refreshFinish();
            HnUserListModel model = (HnUserListModel) obj;
            if (model == null || model.getD() == null || model.getD().getList() == null) {
                showEmptyView();
            } else {
                if (mPage == 1) mData.clear();
                mData.addAll(model.getD().getList());
                mAdapter.notifyDataSetChanged();
                showEmptyView();
            }
            HnUiUtils.setRefreshMode(mAdapter, mPage, 20, mData.size());
        } else if (mRoomBiz.RoomSetUserBlack.equals(type)) {
            int pos = (int) obj;
            if (pos >= mData.size()) return;
            mData.get(pos).setIs_black("Y".equals( mData.get(pos).getIs_black())?"N":"Y");
            if (mAdapter != null) mAdapter.notifyItemChanged(pos);
         HnToastUtils.showCenterToast( !"Y".equals( mData.get(pos).getIs_black())?"已取消拉黑": HnUiUtils.getString(R.string.set_room_black_success));

        } else if (mRoomBiz.RoomSetUserAdmin.equals(type)) {
            int pos = (int) obj;
            if (pos >= mData.size()) return;
            mData.get(pos).setIs_admin("Y".equals( mData.get(pos).getIs_admin())?"N":"Y");
            if (mAdapter != null) mAdapter.notifyItemChanged(pos);
         HnToastUtils.showCenterToast( !"Y".equals( mData.get(pos).getIs_admin())?"已取消管理员": HnUiUtils.getString(R.string.set_room_admin_success));

        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (isFinishing() || mUserBiz == null) return;
        if (mUserBiz.UserList.equals(type)) {
         HnToastUtils.showCenterToast(  msg);
            refreshFinish();
            showEmptyView();
            HnUiUtils.setRefreshMode(mAdapter, mPage, 20, mData.size());
        } else {
         HnToastUtils.showCenterToast(  msg);
        }
    }


    /**
     * 没有直播列表数据时调用
     */
    public synchronized void showEmptyView() {
        setLoadViewState(HnLoadingLayout.Success, mLoading);
        if (mData == null || mData.size() < 1) {
            if (mAdapter != null && mEmptyLayout != null) {
                if ((ViewGroup) (mEmptyLayout.getParent()) != null)
                    ((ViewGroup) (mEmptyLayout.getParent())).removeView(mEmptyLayout);
                mAdapter.setEmptyView(mEmptyLayout);
            }
        }
        setNetwork(mLoading);

    }

    protected void refreshFinish() {
        if (mRefresh != null) mRefresh.refreshComplete();
    }
    private boolean mSvgaAnimPause=false;

    @Override
    protected void onResume() {
        super.onResume();
        if (mSvgaAnimPause&&mSVGARoomBg != null &&mSVGARoomBg.getVisibility()==View.VISIBLE) {
            mSvgaAnimPause=false;
            mSVGARoomBg.startAnimation();
        }
    }

    @Override
    protected void onPause() {
        super.onPause();
        if (mSVGARoomBg != null &&mSVGARoomBg.getVisibility()==View.VISIBLE) {
            mSvgaAnimPause=true;
            mSVGARoomBg.stopAnimation();
        }

    }
    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (mSVGARoomBg != null &&mSVGARoomBg.getVisibility()==View.VISIBLE) {
            mSVGARoomBg.stopAnimation();
            mSVGARoomBg.clearAnimation();
        }
        if ( mIvBg != null){
           mIvBg.setImageDrawable(null);
        }
    }
}
