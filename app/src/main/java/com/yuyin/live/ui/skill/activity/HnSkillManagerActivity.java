package com.yuyin.live.ui.skill.activity;

import android.content.Intent;
import android.os.Bundle;

import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;

import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.fresco.FrescoImageView;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.refresh.PtrClassicFrameLayout;
import com.hn.library.refresh.PtrDefaultHandler;
import com.hn.library.refresh.PtrFrameLayout;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.view.edit.HnSkinCenterTextView;
import com.reslibrarytwo.model.HnMineSkillModel;
import com.reslibrarytwo.model.HnStringModel;
import com.yuyin.live.R;
import com.yuyin.live.ui.newuser.activity.HnNewUserMarketEditActivity;
import com.yuyin.live.ui.skillauth.activity.HnSkillAuthChooseSkillActivity;
import com.yuyin.live.ui.skill.adapter.HnSkillMyCateAdapter;
import com.yuyin.live.biz.HnHomeBiz;
import com.yuyin.live.biz.HnSkillBiz;
import com.hn.library.ext.ExtKt;
import com.yuyin.live.track.HnTracking;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;

/**
 */

public class HnSkillManagerActivity extends BaseActivity implements BaseRequestStateListener {
    @BindView(R.id.recyclerview)
    RecyclerView mRecycler;
    @BindView(R.id.ptr_refresh)
    PtrClassicFrameLayout mRefresh;
    @BindView(R.id.loading)
    HnLoadingLayout mLoadLayout;

    private List<HnMineSkillModel.DBean.ListBean> mData = new ArrayList<>();
    //    private HnSkillMangerAdapter2 mAdapter;
    private HnSkillBiz mSkillBiz;
    private HnSkinCenterTextView mTvAddNewSkill;

    private HnSkillMyCateAdapter mAdapter;

    private HnHomeBiz mHomeBiz;
    private FrescoImageView rlNewUserEnter;

    public static void actionStart(BaseActivity activity, String trackConst) {
        activity.startActivity(
                new Intent(activity, HnSkillManagerActivity.class)
                        .putExtra("trackConst", trackConst)
        );
    }

    @Override
    public int getContentViewId() {
        return R.layout.activity_skill_manager;
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {
        setImmersionStatue();
        setShowTitleBar(false);
        setContentLayoutColor(R.color.main_color);

        mSkillBiz = new HnSkillBiz(this);
        mSkillBiz.setListener(this);
        mHomeBiz = new HnHomeBiz(this);
        mHomeBiz.setListener(this);

        if (!TextUtils.isEmpty(getIntent().getStringExtra("trackConst"))) {
            HnTracking.INSTANCE.onPageStart(getIntent().getStringExtra("trackConst"), HnTracking.INSTANCE.getRandomStr());
        }

        initListener();
    }

    @Override
    public void getInitData() {
        mHomeBiz.getBanner(mHomeBiz.BannerSkill);
    }

    @Override
    protected void onResume() {
        super.onResume();
        getData();
    }

    @Override
    protected void onPause() {
        super.onPause();

    }

    private void getData() {
        if (mSkillBiz != null) {
            mSkillBiz.getMySkillManager();
        }
    }

    private void initListener() {
        mRefresh.setMode(PtrFrameLayout.Mode.NONE);
        setLoadViewState(HnLoadingLayout.Loading, mLoadLayout);
        mLoadLayout.setOnReloadListener(v -> {
            getData();
        });
        mRefresh.setPtrHandler(new PtrDefaultHandler() {
            @Override
            public void onRefreshBegin(PtrFrameLayout frame) {
                getData();
            }
        });
        mRecycler.setLayoutManager(new GridLayoutManager(this, 2));

        mAdapter = new HnSkillMyCateAdapter(mData);
//        mAdapter.setOnTagClickListener(new HnSkillMangerAdapter2.OnTagClickListener() {
//            @Override
//            public void onTagClick(String technician_id, String skill_name) {
//                HnSkillEditVoiceAndIntroActivity.luncher(HnSkillManagerActivity.this,technician_id,skill_name);
//            }
//        });
        mRecycler.setAdapter(mAdapter);
        View header = LayoutInflater.from(this).inflate(R.layout.layout_skill_head_banner, null);
        rlNewUserEnter = header.findViewById(R.id.rlNewUserEnter);
        if (rlNewUserEnter != null) {
            ExtKt.onClick(rlNewUserEnter, 1000, relativeLayout -> {
                if (!isFinishing()) {
                    HnNewUserMarketEditActivity.Companion.actionStart(this);
                }
                return null;
            });
        }
        mAdapter.addHeaderView(header);

        View footer = LayoutInflater.from(this).inflate(R.layout.footer_skill_manager_add, null);
        mTvAddNewSkill = footer.findViewById(R.id.mTvAddNewSkill);
        mTvAddNewSkill.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                HnSkillAuthChooseSkillActivity.luncher(HnSkillManagerActivity.this);
            }
        });
        mAdapter.addFooterView(footer);

//        mAdapter.setOnItemClickListener(new OnItemClickListener() {
//            @Override
//            public void onItemClick(@NonNull BaseQuickAdapter<?, ?> adapter, @NonNull View view, int position) {
//                if (position >= mData.size()) return;
//                HnSkillManagerSettingActivity.actionStart(
//                        HnSkillManagerActivity.this,
//                        mData.get(position).getSkill_name(),
//                        mData.get(position).getSkill_intro(),
//                        mData.get(position).getTechnician_id(),
//                        "Y".equals(mData.get(position).getIs_heartbeat_skill())
//                );
//            }
//        });
//        mAdapter.setOnItemChildClickListener((adapter, view, position) -> {
//            if (position >= mData.size()) return;
//            switch (view.getId()) {
//                case R.id.mIvOpen:
//                    mSkillBiz.getChangeSkillOpenState(mData.get(position).getTechnician_id(), position);
//                    break;
//            }
//        });

        findViewById(R.id.mIvFinish).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });

    }

    @Override
    public void requesting() {
        showDoing("", null);
    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (isFinishing() || mSkillBiz == null) return;
        done();
        if (mRefresh != null) {
            mRefresh.refreshComplete();
        }
        if (mSkillBiz.SkillMineManager.equals(type)) {
            HnMineSkillModel model = (HnMineSkillModel) obj;
            if (model == null || model.getD() == null || model.getD().getList() == null) {
            } else {
                mData.clear();
                mData.addAll(model.getD().getList());
            }
//            if (model != null && model.getD() != null && rlNewUserEnter != null) {
//                if ("Y".equals(model.getD().getNew_market_status())) {
//                    FrescoExtKt.setControllerDefRes(rlNewUserEnter, R.drawable.icon_new_user_banner, Width_Size_Max);
//                    rlNewUserEnter.setVisibility(View.VISIBLE);
//                } else {
//                    rlNewUserEnter.setVisibility(View.GONE);
//                }
//            }
            setLoadViewState(HnLoadingLayout.Success, mLoadLayout);
        } else if (mSkillBiz.SkillChangeOpenState.equals(type)) {
            HnStringModel model = (HnStringModel) obj;
            if (model.getD().getPos() >= mData.size())
                return;
            mData.get(model.getD().getPos()).setTechnician_open_flg(model.getD().getTechnician_open_flg());
            mAdapter.notifyItemChanged(model.getD().getPos() + mAdapter.getHeaderLayoutCount());
        } else if (mSkillBiz.SkillSetTopSkill.equals(type)) {
            mSubtitle.setText("选择主技能");
            getData();
        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (isFinishing() || mSkillBiz == null) return;
        done();
        if (mSkillBiz.SkillMineManager.equals(type)) {
            HnToastUtils.showToastShort(msg);
            closeRefresh(mRefresh);
            setLoadViewState(HnLoadingLayout.Success, mLoadLayout);
        } else {
            HnToastUtils.showToastShort(msg);
        }
    }

}
