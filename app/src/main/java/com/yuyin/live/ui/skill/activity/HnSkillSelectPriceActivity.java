package com.yuyin.live.ui.skill.activity;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemChildClickListener;
import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.dialog.HnTipDialog;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.recycler.HnLinearLayoutManager;
import com.hn.library.refresh.PtrClassicFrameLayout;
import com.hn.library.refresh.PtrDefaultHandler;
import com.hn.library.refresh.PtrFrameLayout;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.reslibrarytwo.model.HnSelectSelectPriceModel;
import com.yuyin.live.R;
import com.yuyin.live.ui.skill.adapter.HnSkillSelectPriceAdapter;
import com.yuyin.live.biz.HnSkillBiz;

import java.util.ArrayList;
import java.util.List;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import butterknife.OnClick;

/**
 */

public class HnSkillSelectPriceActivity extends BaseActivity implements BaseRequestStateListener {

    @BindView(R.id.recyclerview)
    RecyclerView mRecycler;
    @BindView(R.id.ptr_refresh)
    PtrClassicFrameLayout mRefresh;
    @BindView(R.id.loading)
    HnLoadingLayout mLoadLayout;
    private List<HnSelectSelectPriceModel.DBean.ListBean> mData = new ArrayList<>();
    private HnSkillSelectPriceAdapter mAdapter;
    private View mEmptyLayout;
    private int mPage = 1;

    private HnSkillBiz mSkillBiz;
    private int mSelectItem = -1;
    private String mTechnicianId;
    private String accompany_type;
    public static void luncher(Activity activity, String skillId, boolean isWord, String accompany_type) {
        activity.startActivity(
                new Intent(activity, HnSkillSelectPriceActivity.class)
                .putExtra("skillId", skillId)
                .putExtra("isWord",isWord)
                .putExtra("accompany_type",accompany_type)
        );
    }
    @Override
    public int getContentViewId() {
        return R.layout.activity_skill_select_price;
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {
        setColorStatue(R.color.main_color, true);
        setToolbarColor(R.color.main_color);
        setContentLayoutColor(R.color.main_color);
        setTitle(R.string.change_price);
        setShowBack(true);
        mTechnicianId = getIntent().getStringExtra("skillId");
        accompany_type = getIntent().getStringExtra("accompany_type");
        mSkillBiz = new HnSkillBiz(this);
        mSkillBiz.setListener(this);
        initListener();
    }

    private void initListener() {
        mRefresh.setMode(PtrFrameLayout.Mode.REFRESH);
        setLoadViewState(HnLoadingLayout.Loading, mLoadLayout);
        mLoadLayout.setOnReloadListener(v -> {
            mPage = 1;
            getInitData();
        });
        mRefresh.setPtrHandler(new PtrDefaultHandler() {
            @Override
            public void onRefreshBegin(PtrFrameLayout frame) {
                mPage = 1;
                getInitData();
            }
        });
        mRecycler.setLayoutManager(new HnLinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
        mAdapter = new HnSkillSelectPriceAdapter(mData);


        /**空数据*/
        mEmptyLayout = LayoutInflater.from(this).inflate(R.layout.empty_data_layout, (ViewGroup) mRecycler.getParent(), false);
        HnLoadingLayout mLoadLayout = mEmptyLayout.findViewById(R.id.mLoading);
        mLoadLayout.setEmptyText(HnUiUtils.getString(R.string.now_no_data));
        mLoadLayout.setStatus(HnLoadingLayout.Empty);

        mRecycler.setAdapter(mAdapter);


        mAdapter.setOnItemChildClickListener(new OnItemChildClickListener() {
            @Override
            public void onItemChildClick(@NonNull BaseQuickAdapter<?, ?> adapter, @NonNull View view, int position) {
                if (position >= mData.size()) return;
                switch (view.getId()) {
                    case R.id.mIvSelect:
                        if("Y".equals(mData.get(position).getCan_use())){
                            if(mSelectItem>=0&&mSelectItem<mData.size()){
                                mData.get(mSelectItem).setIs_selected("N");
                                mAdapter.notifyItemChanged(mSelectItem);
                            }
                            mSelectItem=position;
                            mData.get(position).setIs_selected("Y");
                            mAdapter.notifyItemChanged(mSelectItem);
                        }else {
                            HnToastUtils.showCenterToast("当前等级不够");
                        }
                        break;
                }
            }
        });

    }

    @Override
    public void getInitData() {
        mSkillBiz.getSkillPriceList(mTechnicianId,getIntent().getBooleanExtra("isWord",false));
    }

    @Override
    public void requesting() {
        showDoing("",null);
    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (mSkillBiz == null || isFinishing()) return;
        done();
        if (mSkillBiz.SkillPriceList.equals(type)) {
            HnUiUtils.closeRefresh(mRefresh);
            HnSelectSelectPriceModel model = (HnSelectSelectPriceModel) obj;
            if (model == null || model.getD() == null || model.getD().getList() == null) {
            } else {
                if (mPage == 1) mData.clear();
                mData.addAll(model.getD().getList());
                mAdapter.notifyDataSetChanged();
                for (int i = 0; i < mData.size(); i++) {
                    if ("Y".equals(mData.get(i).getIs_selected())) {
                        mSelectItem = i;
                        break;
                    }
                }
            }
            HnUiUtils.showEmptyView(mLoadLayout, mAdapter.getData().size(), mAdapter, mEmptyLayout);
            HnUiUtils.setRefreshMode(mAdapter, mPage, 20, mData.size());
        }else if(mSkillBiz.SkillMineSkillChangePrice.equals(type)){
            setTipDialog(HnUiUtils.getString(R.string.save_success), HnTipDialog.Builder.ICON_TYPE_SUCCESS, new OnTipDismissListener() {
                @Override
                public void onTipDisMiss() {
                    if(isFinishing())return;
                    finish();
                }
            });
        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (mSkillBiz == null || isFinishing()) return;
        done();
        if (mSkillBiz.SkillPriceList.equals(type)) {
            HnUiUtils.closeRefresh(mRefresh);
            HnToastUtils.showToastShort(msg);
            HnUiUtils.showEmptyView(mLoadLayout, mAdapter.getData().size(), mAdapter, mEmptyLayout);
            HnUiUtils.setRefreshMode(mAdapter, mPage, 20, mData.size());
        }else {
            HnToastUtils.showCenterToast(msg);
        }
    }


    @OnClick(R.id.mTvSave)
    public void onViewClicked() {
        if(-1==mSelectItem||mSelectItem>=mData.size()){
            return;
        }
        mSkillBiz.getMySkillChangePrice(mTechnicianId, mData.get(mSelectItem).getTechnician_level_level(),accompany_type);
    }
}
