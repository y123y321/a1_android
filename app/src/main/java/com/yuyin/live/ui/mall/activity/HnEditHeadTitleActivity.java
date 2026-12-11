package com.yuyin.live.ui.mall.activity;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.control.HnUserControl;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.view.CustomLoadMoreView;
import com.hn.library.fresco.FrescoImageView;
import com.reslibrarytwo.model.HnMallListModel;
import com.reslibrarytwo.model.HnMyDressUpModel;
import com.yuyin.live.R;
import com.yuyin.live.ui.mall.adapter.HnMallPersonalityTireMoreAdapter;
import com.yuyin.live.biz.HnMallBiz;
import com.yuyin.live.ui.mall.dialog.HnPersonalityHeadTitleDialog;
import com.yuyin.live.ui.mall.fragment.HnPersonalityTireFragment;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;

/**
 * 用户头像框
 */

public class HnEditHeadTitleActivity extends BaseActivity implements BaseRequestStateListener {
    @BindView(R.id.mIvHeadWear)
    FrescoImageView mIvHeadWear;
    @BindView(R.id.mRecycler)
    RecyclerView mRecycler;

    private HnMallBiz mUserBiz;


    private int mPage = 1;
    private View mEmptyLayout;
    private List<HnMallListModel.DBean.ListBean> mData = new ArrayList<>();
    private HnMallPersonalityTireMoreAdapter mAdapter;

    private HnMyDressUpModel.DBean.UserAvatarFrameBean mFrameBean;

    public static void luncher(Activity activity, boolean inRoom) {
        activity.startActivity(new Intent(activity, HnEditHeadTitleActivity.class).putExtra("inRoom", inRoom));
    }

    @Override
    public int getContentViewId() {
        return R.layout.activity_edit_user_head_title;
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {
        setShowBack(true);
        setTitle(R.string.head_title);
        setShowSubTitle(true);
        mUserBiz = new HnMallBiz(this);
        mUserBiz.setListener(this);
        mSubtitle.setText(R.string.cancle_head_title);
        mSubtitle.setOnClickListener(view -> {
            if (mFrameBean == null || "0".equals(mFrameBean.getOrnament_id())) {
                HnToastUtils.showToastShort("未选择头衔");
                return;
            }
            mUserBiz.editUserHeadTitle("0");
        });
        initAdapter();


    }

    private void initAdapter() {
        mRecycler.setBackgroundColor(ContextCompat.getColor(this, R.color.main_color));
        mRecycler.setPadding(10, 0, 10, 0);
        mRecycler.setHasFixedSize(true);
        mRecycler.setLayoutManager(new GridLayoutManager(this, 3));
        mAdapter = new HnMallPersonalityTireMoreAdapter(mData, true);

        /**空数据*/
        mEmptyLayout = LayoutInflater.from(this).inflate(R.layout.empty_data_layout, (ViewGroup) mRecycler.getParent(), false);
        HnLoadingLayout mLoadLayout = mEmptyLayout.findViewById(R.id.mLoading);
        mLoadLayout.setEmptyText(HnUiUtils.getString(R.string.now_no_head_title));
        mLoadLayout.setStatus(HnLoadingLayout.Empty);

        mRecycler.setAdapter(mAdapter);
        mAdapter.getLoadMoreModule().setLoadMoreView(new CustomLoadMoreView());
        mAdapter.getLoadMoreModule().setPreLoadNumber(6);
        mAdapter.getLoadMoreModule().setOnLoadMoreListener(() -> {
            mPage += 1;
            getInitData();
        });
        mAdapter.setOnItemClickListener((adapter, view, position) -> {
            if (position >= mData.size()) return;
            mAdapter.setSelectItem(mData.get(position).getOrnament_id());
            HnPersonalityHeadTitleDialog.getInstance(mData.get(position), false).setOnDialogCLickListener(() -> {
                if ("Y".equals(mData.get(position).getExpire_flg())) {
                    mPage = 1;
                    getInitData();
                } else {
                    if (mFrameBean == null)
                        mFrameBean = new HnMyDressUpModel.DBean.UserAvatarFrameBean();
                    mFrameBean.setOrnament_id(mData.get(position).getOrnament_id());
                    mFrameBean.setOrnament_name(mData.get(position).getOrnament_name());
                    mFrameBean.setOrnament_static_img(mData.get(position).getOrnament_static_img());
                    mFrameBean.setOrnament_source(mData.get(position).getOrnament_source());
                    mFrameBean.setOrnament_expire_time(mData.get(position).getOrnament_effective_day());
                    mFrameBean.setShow_time(mData.get(position).getShow_time());

                    HnUserControl.getInstance().getUserInfo().setUser_title_source(mData.get(position).getOrnament_source());

                    updateUserFrame();
                }
            }).show(getFragmentManager(), "personalityHeadTitle");
        });
    }

    @Override
    public void getInitData() {
        mUserBiz.getMyMallList(HnPersonalityTireFragment.PersonalityHeadTitle, mPage);
    }

    @Override
    public void requesting() {

    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (isFinishing() || mUserBiz == null) return;
        done();
       if (mUserBiz.MallMyDressUpList.equals(type)) {
            HnMallListModel model = (HnMallListModel) obj;
            if (model == null || model.getD() == null || model.getD().getList() == null) {
                showEmptyView();
            } else {
                if (mPage == 1) mData.clear();
                mData.addAll(model.getD().getList());
                mAdapter.notifyDataSetChanged();
                showEmptyView();
            }
            HnUiUtils.setRefreshMode(mAdapter, mPage, 20, mData.size());

            mFrameBean = model.getD().getUser_title_id();
            if (mPage == 1) {
                updateUserFrame();
                if (mFrameBean != null && !"0".equals(mFrameBean.getOrnament_id()) && mData.size() > 0) {
                    if (mAdapter != null) mAdapter.setSelectItem(mData.get(0).getOrnament_id());
                }
            }
        } else if (mUserBiz.MallEditUserHeadTitle.equals(type)) {
            if ("0".equals(response)) {
                mFrameBean.setOrnament_id("0");
                updateUserFrame();
                mAdapter.setSelectItem("-1");
                HnUserControl.getInstance().getUserInfo().setUser_title_source("");
            }
        }
    }


    @Override
    public void requestFail(String type, int code, String msg) {
        if (isFinishing() || mUserBiz == null) return;
        done();
       if (mUserBiz.MallMyDressUpList.equals(type)) {
            showEmptyView();
            HnUiUtils.setRefreshMode(mAdapter, mPage, 20, mData.size());
        } else {
            HnToastUtils.showToastShort(msg);
        }
    }

    /**
     * 没有直播列表数据时调用
     */
    public synchronized void showEmptyView() {
        if (mData == null || mData.size() < 1) {
            if (mAdapter != null && mEmptyLayout != null) {
                if ((ViewGroup) (mEmptyLayout.getParent()) != null)
                    ((ViewGroup) (mEmptyLayout.getParent())).removeView(mEmptyLayout);
                mAdapter.setEmptyView(mEmptyLayout);
            }
        }
    }

    private void updateUserFrame() {
        if (mIvHeadWear == null) return;
        if (mFrameBean == null || "0".equals(mFrameBean.getOrnament_id()) || TextUtils.isEmpty(mFrameBean.getOrnament_source())) {
            mIvHeadWear.setVisibility(View.GONE);
            FrescoExtKt.setControllerNull(mIvHeadWear);
        } else {

            mIvHeadWear.setVisibility(View.VISIBLE);
            FrescoExtKt.setControllerHeadWear(mIvHeadWear, mFrameBean.getOrnament_source());
        }
    }
}
