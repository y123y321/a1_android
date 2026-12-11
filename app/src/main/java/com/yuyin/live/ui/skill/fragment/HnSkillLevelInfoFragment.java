package com.yuyin.live.ui.skill.fragment;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ScrollView;
import android.widget.TextView;

import androidx.recyclerview.widget.GridLayoutManager;

import com.bumptech.glide.Glide;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.recycler.HnMeaRecyclerView;
import com.hn.library.recycler.HnLinearLayoutManager;
import com.hn.library.utils.HnToastUtils;
import com.reslibrarytwo.model.HnSkillLevelSuperData;
import com.yuyin.live.R;
import com.yuyin.live.ui.skill.adapter.HnSkillLevelSuperAdapter;
import com.yuyin.live.ui.skill.adapter.HnSkillTaskConditionAdapter;
import com.yuyin.live.base.fragment.BaseScollFragment;
import com.yuyin.live.biz.HnSkillBiz;
import com.hn.library.ext.ExtKt;

import java.util.ArrayList;

import butterknife.BindView;

/**
 * 首页玩柚聊天室列表
 */
public class HnSkillLevelInfoFragment extends BaseScollFragment implements BaseRequestStateListener {

    @BindView(R.id.mScrollView)
    ScrollView mScrollView;
    @BindView(R.id.tvSkillTitle)
    TextView tvSkillTitle;

    @BindView(R.id.recyclerview)
    HnMeaRecyclerView recyclerview;
    private HnSkillLevelSuperAdapter mAdapter;
    private ArrayList<HnSkillLevelSuperData.DBean.ListBean> mList = new ArrayList<>();

    @BindView(R.id.rvTaskCondition)
    HnMeaRecyclerView rvTaskCondition;
    private HnSkillTaskConditionAdapter mTaskAdapter;

    @BindView(R.id.ivArrowLeft)
    ImageView ivArrowLeft;
    @BindView(R.id.ivArrowRight)
    ImageView ivArrowRight;
    @BindView(R.id.tvNotify)
    TextView tvNotify;

    private HnSkillBiz hnSkillBiz;

    private ArrayList<HnSkillLevelSuperData.DBean.RuleBean> mRuleList = new ArrayList<>();
    public ArrayList<HnSkillLevelSuperData.DBean.RuleBean> getRuleList(){
        return mRuleList;
    }

    public static HnSkillLevelInfoFragment newInstance(String id, String type) {
        Bundle bundle = new Bundle();
        HnSkillLevelInfoFragment fragment = new HnSkillLevelInfoFragment();
        bundle.putString("id", id);
        bundle.putString("type", type);
        fragment.setArguments(bundle);
        return fragment;
    }

    @Override
    public int getContentViewId() {
        return R.layout.fragment_skill_level_info;
    }

    @Override
    public void initView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        hnSkillBiz = new HnSkillBiz(mActivity);
        hnSkillBiz.setListener(this);
        initRv();
        initTaskRv();
        if (getArguments() != null){
            hnSkillBiz.getSkillLevelData(getArguments().getString("type","1"));
            if (tvSkillTitle != null){
                tvSkillTitle.setText(getArguments().getString("id",""));
            }
        }
    }

    public void showOrHideArrow(boolean left,boolean right){
        if (ivArrowLeft != null){
            ExtKt.visible(ivArrowLeft,left);
        }
        if (ivArrowRight != null){
            ExtKt.visible(ivArrowRight,right);
        }
    }

    public void showNotify(boolean isStart,String text){
        if (tvNotify != null){
            ExtKt.visible(tvNotify,!isStart);
            if (!isStart){
                tvNotify.setText(text);
            }
        }
    }

    private void initTaskRv() {
        rvTaskCondition.setLayoutManager(new HnLinearLayoutManager(mActivity, HnLinearLayoutManager.VERTICAL,false){
            @Override
            public boolean canScrollVertically() {
                return false;
            }
        });
        mTaskAdapter = new HnSkillTaskConditionAdapter();
        rvTaskCondition.setAdapter(mTaskAdapter);
    }

    private void initRv() {
        recyclerview.setLayoutManager(new GridLayoutManager(mActivity,3){
            @Override
            public boolean canScrollVertically() {
                return false;
            }
        });
        mAdapter = new HnSkillLevelSuperAdapter();
        mAdapter.setNewInstance(mList);
        recyclerview.setAdapter(mAdapter);
    }

    @Override
    public void fetchData() { }

    public void updateHeaderRightLevel(int pos){

    }


    @Override
    public void onDestroyView() {
        super.onDestroyView();
    }

    @Override
    public void requesting() {

    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (mActivity == null || hnSkillBiz == null) return;
        if (hnSkillBiz.OrderLevel.equals(type)){
            HnSkillLevelSuperData model = (HnSkillLevelSuperData) obj;
            if (model == null ||
                    model.getD() == null ||
                    model.getD().getList() == null ||
                    model.getD().getUpgrade_task_list() == null) {
                return;
            }

            if (model.getD().getList().size() > 0){
                mList.clear();
                mList.addAll(model.getD().getList());
                if (mAdapter != null){
                    mAdapter.notifyDataSetChanged();
                }
            }

            if (model.getD().getUpgrade_task_list().size() > 0){
                if (mTaskAdapter != null){
                    mTaskAdapter.setList(model.getD().getUpgrade_task_list());
                }
            }

            mRuleList.clear();
            mRuleList.addAll(model.getD().getRule());
        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (mActivity == null) return;
        if (!TextUtils.isEmpty(msg)){
            HnToastUtils.showCenterToast(msg);
        }
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
    }

    @Override
    public void onResume() {
        super.onResume();
        Glide.with(this).resumeRequests();
    }

    @Override
    public void onPause() {
        super.onPause();
        Glide.with(this).pauseRequests();
    }

    @Override
    public void gotoTop() {
        super.gotoTop();
    }


    @Override
    public void pullToRefresh() {

    }

    @Override
    public void refreshComplete() {

    }

    @Override
    public View getScrollableView() {
        return mScrollView;
    }
}
