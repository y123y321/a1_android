package com.yuyin.live.ui.skillauth.activity;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.config.HnConstants;
import com.hn.library.control.HnUserControl;
import com.hn.library.dialog.CommDialog;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.recycler.HnSpacesItemDecoration;
import com.hn.library.refresh.PtrClassicFrameLayout;
import com.hn.library.refresh.PtrDefaultHandler;
import com.hn.library.refresh.PtrFrameLayout;
import com.hn.library.utils.HnDimenUtil;
import com.hn.library.utils.HnPrefUtils;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.reslibrarytwo.model.HnSkillAllCateModel;
import com.yuyin.live.R;
import com.yuyin.live.ui.bindphone.activity.HnBindPhoneHintActivity;
import com.yuyin.live.ui.setting.activity.HnRealNameActivity;
import com.yuyin.live.ui.skill.adapter.HnSkillAuthCateAdapter;
import com.yuyin.live.biz.HnHomeBiz;
import com.yuyin.live.biz.HnSkillBiz;
import com.yuyin.live.track.HnTracking;
import com.yuyin.live.track.HnTrackingConstant;

import java.util.ArrayList;

import butterknife.BindView;

/**
 * 技能认证选择技能
 */

public class HnSkillAuthChooseSkillActivity extends BaseActivity implements BaseRequestStateListener {
    @BindView(R.id.mRecycler)
    RecyclerView mRecycler;
    @BindView(R.id.mRefresh)
    PtrClassicFrameLayout mRefresh;
    @BindView(R.id.mLoadingLayout)
    HnLoadingLayout mLoadingLayout;


    private View mEmptyLayout;
    private HnSkillBiz mSkillAuthBiz;
    private HnHomeBiz mHomeBiz;
    private HnSkillAuthCateAdapter mAdapter;

    public static void luncher(Activity activity) {
        actionStart(activity, "");
    }

    public static void actionStart(Activity activity, String trackConst) {
        if (!HnUserControl.getInstance().isHavePhone()) {
            HnBindPhoneHintActivity.luncher(activity, "绑定手机号后才能认证达人哦~");
            return;
        }
        if (HnPrefUtils.getBoolean(HnConstants.Setting.IS_IN_CALL_VOICE, false)) {
            HnToastUtils.showCenterToast("当前正在通话中，结束通话再来吧");
            return;
        }
//        if(!HnUserControl.getInstance().haveSkill()&&!TextUtils.isEmpty(HnUserControl.getInstance().getSkillApplyIntroduceUrl())){
//            HnWebQuestionActivity.luncher(activity,
//                    "成为陪伴达人",
//                    HnUserControl.getInstance().getSkillApplyIntroduceUrl(),
//                    new HnSkillAllCateModel.DBean.ListBean());
//            return;
//        }
//        if(!HnUserControl.getInstance().haveSkill()&&!TextUtils.isEmpty(HnUserControl.getInstance().getSkillApplyQuestionUrl())){
//            HnWebQuestionActivity.luncher(activity,
//                    "答题测试",
//                    HnUserControl.getInstance().getSkillApplyQuestionUrl(),
//                    new HnSkillAllCateModel.DBean.ListBean());
//            return;
//        }
        if ("N".equals(HnUserControl.getInstance().getCertificationState()) || "R".equals(HnUserControl.getInstance().getCertificationState())) {
            HnRealNameActivity.actionStart(activity, true, HnTrackingConstant.Companion.getSKILL_APPLY_REAL_NAME());
            return;
        }
        if ("Y".equals(HnUserControl.getInstance().getSkillApplyHaveMessage())) {
            HnSkillAuthInputMessageActivity.actionStart(activity);
            return;
        }

//        if ("Y".equals(HnUserControl.getInstance().getSkillApplyState()) && !HnUserControl.getInstance().haveSkill()) {
//            activity.startActivity(new Intent(activity, HnSkillAuthStateActivity.class));
//            return;
//        }

        activity.startActivity(
                new Intent(activity, HnSkillAuthChooseSkillActivity.class)
                        .putExtra("trackConst", "-1".equals(trackConst) ? "" : trackConst)
        );
    }

    @Override
    public int getContentViewId() {
        return R.layout.activity_skill_auth_choose_skill;
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {
        setImmersionStatue();
        setShowTitleBar(false);
        setContentLayoutColor(R.color.main_color);

        mSkillAuthBiz = new HnSkillBiz(this);
        mSkillAuthBiz.setListener(this);

  /*      if (!TextUtils.isEmpty(getIntent().getStringExtra("trackConst"))){
            HnTracking.INSTANCE.onPageStart(getIntent().getStringExtra("trackConst"),HnTracking.INSTANCE.getRandomStr());
        }*/

        mHomeBiz = new HnHomeBiz(this);
        mHomeBiz.setListener(this);
        initListener();


    }

    private void initListener() {
        mRefresh.disableWhenHorizontalMove(true);
        mRefresh.setMode(PtrFrameLayout.Mode.REFRESH);
        mRefresh.setPtrHandler(new PtrDefaultHandler() {
            @Override
            public void onRefreshBegin(PtrFrameLayout frame) {
                mSkillAuthBiz.getSkillCateAll(true);
            }
        });
        mAdapter = new HnSkillAuthCateAdapter(new ArrayList<>());
        mRecycler.setLayoutManager(new GridLayoutManager(this, 2) {
            @Override
            public boolean canScrollVertically() {
                return false;
            }
        });
        mRecycler.addItemDecoration(new HnSpacesItemDecoration(HnDimenUtil.dp2px(this, 6), HnDimenUtil.dp2px(this, 4), false));
        mRecycler.setHasFixedSize(true);
        mRecycler.setAdapter(mAdapter);
//        if (mRecycler.getItemAnimator() != null && mRecycler.getItemAnimator() instanceof SimpleItemAnimator){
//            ((SimpleItemAnimator)mRecycler.getItemAnimator()).setSupportsChangeAnimations(false);
//            mRecycler.getItemAnimator().setChangeDuration(0);
//        }

//        RecyclerView.RecycledViewPool pool= new RecyclerView.RecycledViewPool();
//        pool.setMaxRecycledViews(0, 10);
//        mRecycler.setRecycledViewPool(pool);

        /**空数据*/
        mEmptyLayout = LayoutInflater.from(this).inflate(R.layout.empty_data_layout, (ViewGroup) mRecycler.getParent(), false);
        HnLoadingLayout mLoadLayout = mEmptyLayout.findViewById(R.id.mLoading);
        mLoadLayout.setEmptyText(HnUiUtils.getString(R.string.now_no_data));
        mLoadLayout.setStatus(HnLoadingLayout.Empty);

        mAdapter.setOnItemClickListener(new OnItemClickListener() {
            @Override
            public void onItemClick(@NonNull BaseQuickAdapter<?, ?> adapter, @NonNull View view, int position) {
                if (mAdapter == null || position >= mAdapter.getItemCount()) return;
                if ("N".equals(HnUserControl.getInstance().getCertificationState())) {
                    CommDialog.newInstance(HnSkillAuthChooseSkillActivity.this).setClickListen(new CommDialog.TwoSelDialog() {
                        @Override
                        public void leftClick() {

                        }

                        @Override
                        public void rightClick() {
                            HnRealNameActivity.actionStart(HnSkillAuthChooseSkillActivity.this, true, HnTrackingConstant.Companion.getSKILL_APPLY_REAL_NAME());
                        }

                    }).setContent("实名认证后才能认证达人哦~")
                            .showDialog();
                    return;
                }
                if ("C".equals(mAdapter.getItem(position).getCertification_flg())) {
                    openActivity(HnSkillAuthStateActivity.class);
                    return;
                }
                HnSkillAuthSkillIntroActivity.luncher(HnSkillAuthChooseSkillActivity.this, mAdapter.getItem(position));


            }
        });

        findViewById(R.id.mIvFinish).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });
    }

    @Override
    public void getInitData() {

    }

    @Override
    public void requesting() {

    }

    @Override
    protected void onResume() {
        super.onResume();
        mSkillAuthBiz.getSkillCateAll(true);
        random = HnTracking.INSTANCE.getRandomStr();
        HnTracking.INSTANCE.onPageStart(HnTrackingConstant.Companion.getSKILL_CHOOSE(), random);
    }

    @Override
    public void onPause() {
        super.onPause();
        HnTracking.INSTANCE.onPageEnd(HnTrackingConstant.Companion.getSKILL_CHOOSE(), random);
    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (isFinishing() || mSkillAuthBiz == null || mHomeBiz == null) return;
        if (mSkillAuthBiz.SkillCateAll.equals(type)) {
            HnSkillAllCateModel model = (HnSkillAllCateModel) obj;
            if (model.getD().getList() != null && model.getD().getList().size() > 0) {
                mAdapter.setList(model.getD().getList());
            }
            HnUiUtils.closeRefresh(mRefresh);
            HnUiUtils.showEmptyView(mLoadingLayout, mAdapter.getDefItemCount(), mAdapter, mEmptyLayout);
        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (isFinishing() || mSkillAuthBiz == null) return;
        if (mSkillAuthBiz.SkillCateAll.equals(type)) {
            HnUiUtils.closeRefresh(mRefresh);
            HnUiUtils.showEmptyView(mLoadingLayout, mAdapter.getDefItemCount(), mAdapter, mEmptyLayout);
        }
    }


}