package com.yuyin.live.ui.skill.fragment;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.recyclerview.widget.RecyclerView;

import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.recycler.HnLinearLayoutManager;
import com.hn.library.refresh.PtrClassicFrameLayout;
import com.hn.library.refresh.PtrDefaultHandler;
import com.hn.library.refresh.PtrFrameLayout;
import com.hn.library.utils.HnToastUtils;
import com.reslibrarytwo.model.HnSkillTypeConfigModel;
import com.reslibrarytwo.model.HnStringModel;
import com.yuyin.live.R;
import com.yuyin.live.ui.skill.activity.HnSkillManagerSettingActivity;
import com.yuyin.live.ui.skill.activity.HnSkillSelectPriceActivity;
import com.yuyin.live.ui.skill.adapter.HnSkillMangerAdapter2;
import com.yuyin.live.base.fragment.BaseScollFragment;
import com.yuyin.live.biz.HnSkillBiz;
import com.yuyin.live.ui.skill.dialog.HnSkillChooseWithTimeDialog;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;

/**
 * 项目设置
 */

public class HnSkillSettingFragment extends BaseScollFragment implements BaseRequestStateListener {

    @BindView(R.id.recyclerview)
    RecyclerView mRecycler;
    @BindView(R.id.ptr_refresh)
    PtrClassicFrameLayout mRefresh;
    @BindView(R.id.loading)
    HnLoadingLayout mLoadLayout;

    private HnSkillMangerAdapter2 mAdapter;
    private List<HnSkillTypeConfigModel.DBean.ListBean> mData = new ArrayList<>();

    private HnSkillBiz mSkillBiz;
    private String skillId = "";



    public static HnSkillSettingFragment getInstance() {
        HnSkillSettingFragment fragment = new HnSkillSettingFragment();
        return fragment;
    }

    @Override
    public int getContentViewId() {
        return R.layout.fragment_skill_setting;
    }

    @Override
    public void initView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        mSkillBiz = new HnSkillBiz(mActivity);
        mSkillBiz.setListener(this);

        if (getArguments() != null){
            skillId = getArguments().getString("id","");
        }
        initListener();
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
        mRecycler.setLayoutManager(new HnLinearLayoutManager(mActivity, HnLinearLayoutManager.VERTICAL,false));
        mAdapter = new HnSkillMangerAdapter2(new ArrayList<>());
        mRecycler.setAdapter(mAdapter);
        mAdapter.setOnItemChildClickListener((adapter, view, position) -> {
            if (position >= mAdapter.getData().size() || mActivity == null || mSkillBiz == null) return;
            switch (view.getId()) {
                case R.id.mIvOpen:
//                    mSkillBiz.getChangeSkillOpenState(mData.get(position).getTechnician_id(), position);

                    mSkillBiz.changeSkillType(
                            skillId,
                            mData.get(position).getId(),
                            "Y".equals(mData.get(position).getSelected()),
                            position,
                            new BaseRequestStateListener() {
                                @Override
                                public void requesting() { }
                                @Override
                                public void requestSuccess(String type, String response, Object obj) {
                                    if (mActivity == null || mActivity.isFinishing() || mAdapter == null) return;
                                    try {
                                        int pos = Integer.parseInt(response);
                                        if (mData == null || mData.size() <= 0 || pos >= mData.size()) return;
                                        if ("Y".equals(mData.get(pos).getSelected())){
                                            mData.get(pos).setSelected("N");
                                        }else {
                                            mData.get(pos).setSelected("Y");
                                        }
                                        mAdapter.notifyItemChanged(pos);
                                    }catch (Exception e){}
                                }

                                @Override
                                public void requestFail(String type, int code, String msg) {
                                    if (mActivity == null || mActivity.isFinishing()) return;
                                    if (!TextUtils.isEmpty(msg)){
                                        HnToastUtils.showBottomToast(msg);
                                    }
                                }
                    });
                    break;
                case R.id.rlPrice:
                    //先移除掉第三个fragment的输入框
                    if (mActivity != null){
                        ((HnSkillManagerSettingActivity)mActivity).removeEditView();
                        HnSkillSelectPriceActivity.luncher(
                                mActivity,
                                skillId,
                                "0".equals(mData.get(position).getId()),
                                mData.get(position).getAccompany_type());
                    }
                    break;
                case R.id.tvWithTime:
                    HnSkillChooseWithTimeDialog
                            .newInstance(
                                    mData.get(position).getAccompany_duration(),
                                    skillId,
                                    mData.get(position).getId()
                                    )
                            .setListener(new HnSkillChooseWithTimeDialog.OnChooseDismissListener() {
                                @Override
                                public void dismiss() {
                                    getData();
                                }
                            })
                            .show(getChildFragmentManager(),"");
                    break;
            }
        });
        getData();
    }

    @Override
    public void fetchData() {

    }

    @Override
    public void onResume() {
        super.onResume();

    }

    public void getData(){
        if (mSkillBiz != null){
            mSkillBiz.getSkillTypeConfig(skillId);
        }
    }

    @Override
    public void requesting() {
        if (mActivity != null){
            mActivity.showDoing("",null);
        }
    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (mActivity == null || mActivity.isFinishing() || mSkillBiz == null) return;
        mActivity.done();
        if (mRefresh != null){
            mRefresh.refreshComplete();
        }
        if (mSkillBiz.SkillChangeOpenState.equals(type)) {
            HnStringModel model = (HnStringModel) obj;
            if (model.getD().getPos() >= mData.size())
                return;
//            mData.get(model.getD().getPos()).setTechnician_open_flg(model.getD().getTechnician_open_flg());
            mAdapter.notifyItemChanged(model.getD().getPos());
        }else if (mSkillBiz.SkillTypeConfig.equals(type)){
            HnSkillTypeConfigModel model = (HnSkillTypeConfigModel) obj;
            if (model == null || model.getD() == null || model.getD().getList() == null){
                return;
            }
            mData.clear();
            mData.addAll(model.getD().getList());
            if (mAdapter != null){
                mAdapter.setNewInstance(model.getD().getList());
            }
            setLoadViewState(HnLoadingLayout.Success, mLoadLayout);
        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (mActivity == null || mActivity.isFinishing() || mSkillBiz == null) return;
        mActivity.done();
        if (mSkillBiz.SkillMineManager.equals(type)) {
            HnToastUtils.showToastShort(msg);
            closeRefresh(mRefresh);
            setLoadViewState(HnLoadingLayout.Success, mLoadLayout);
        } else{
            HnToastUtils.showToastShort(msg);
        }
    }

    @Override
    public void gotoTop() {
        super.gotoTop();
    }

    @Override
    public void pullToRefresh() {
        getData();
    }

    @Override
    public void refreshComplete() {

    }


    @Override
    public View getScrollableView() {
        return mRecycler;
    }
}
