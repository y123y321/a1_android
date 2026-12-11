package com.yuyin.live.ui.skill.activity;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.hn.library.banner.convenientbanner.ConvenientBanner;
import com.hn.library.banner.mzbanner.MZBannerView;
import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.base.adapter.BaseViewHolder;
import com.hn.library.base.adapter.CommRecyclerAdapter;
import com.hn.library.config.HnUrl;
import com.hn.library.config.NetConstant;
import com.hn.library.control.HnUserControl;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.fresco.FrescoImageView;
import com.hn.library.okgocallback.JsonCallback;
import com.hn.library.progressbar.progress.MagicProgressBar;
import com.hn.library.recycler.HnMeaRecyclerView;
import com.hn.library.recycler.HnLinearLayoutManager;
import com.hn.library.utils.HnLevelUtil;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.lzy.okgo.OkGo;
import com.reslibrarytwo.model.BaseResponseModel;
import com.reslibrarytwo.model.HnBannerModel;
import com.reslibrarytwo.model.HnSkillMyInfoModel;
import com.reslibrarytwo.model.HnSkillMyTaskModel;
import com.yuyin.live.R;
import com.yuyin.live.ui.web.HnWebActivity;
import com.yuyin.live.ui.account.activity.HnRechargeCoinActivity;
import com.yuyin.live.ui.invite.activity.HnInviteActivity;
import com.yuyin.live.ui.user.activity.HnMineSignAndTaskActivity;
import com.yuyin.live.ui.userhome.activity.HnUserHomeActivity;
import com.yuyin.live.ui.banner.HnSkillBannerAdapter;
import com.yuyin.live.biz.HnHomeBiz;
import com.yuyin.live.biz.HnSkillBiz;
import com.hn.library.ext.ExtKt;
import com.yuyin.live.room.activity.HnRoomEnterActivity;
import com.yuyin.live.track.HnTracking;
import com.yuyin.live.track.HnTrackingConstant;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/**
 */

public class HnSkillManitoExclusiveMyActivity extends BaseActivity implements BaseRequestStateListener {

    @BindView(R.id.mTvName)
    TextView mTvName;
    @BindView(R.id.mIvLvLeft)
    ImageView mIvLvLeft;
    @BindView(R.id.mIvImg)
    FrescoImageView mIvImg;

    @BindView(R.id.mBanner)
    MZBannerView mBanner;
    @BindView(R.id.mRlBanner)
    RelativeLayout mRlBanner;
    private List<HnBannerModel.DBean.CarouselBean> mBannerData = new ArrayList<>();

    @BindView(R.id.tvProLevel)
    TextView tvProLevel;
    @BindView(R.id.tvMyBoss)
    TextView tvMyBoss;
    @BindView(R.id.tvBossTotal)
    TextView tvBossTotal;
    @BindView(R.id.tvBossWeek)
    TextView tvBossWeek;
    @BindView(R.id.tvBossWeekUp)
    TextView tvBossWeekUp;
    @BindView(R.id.tvTotal)
    TextView tvTotal;
    @BindView(R.id.tvRewardDetail)
    TextView tvRewardDetail;
    @BindView(R.id.tvTodayDot)
    TextView tvTodayDot;
    @BindView(R.id.tvWeekDot)
    TextView tvWeekDot;
    @BindView(R.id.tvLastWeekDot)
    TextView tvLastWeekDot;

    @BindView(R.id.tvMoreService)
    TextView tvMoreService;
    @BindView(R.id.rvRule)
    HnMeaRecyclerView rvRule;
    private CommRecyclerAdapter mAdapter;
    private List<HnSkillMyInfoModel.DBean.RuleListBean> mRuleData = new ArrayList<>();

    private String mRule;
    private HnHomeBiz mHomeBiz;
    private HnSkillBiz mSkillBiz;

    @BindView(R.id.mRecyclerDailyTask)
    RecyclerView mRecyclerDailyTask;
    private CommRecyclerAdapter mTaskAdapter;
    private List<HnSkillMyTaskModel.DBean.ListBean> mTaskData = new ArrayList<>();

    @Override
    public int getContentViewId() {
        return R.layout.activity_skill_manito_exclusive_my;
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {
        setMainColorTitleBar();
        setTitle("达人专属");
        setShowBack(true);
        mHomeBiz = new HnHomeBiz(this);
        mHomeBiz.setListener(this);
        mSkillBiz = new HnSkillBiz(this);
        mSkillBiz.setListener(this);
        initBanner();
        initRvRule();
        initRvTask();
        initListener();
    }

    private void initRvTask() {
        mRecyclerDailyTask.setLayoutManager(new HnLinearLayoutManager(this) {
            @Override
            public boolean canScrollVertically() {
                return false;
            }
        });
        mTaskAdapter = new CommRecyclerAdapter() {
            @Override
            protected void onBindView(BaseViewHolder holder, int position) {
                if (position >= mTaskData.size()) return;
                HnSkillMyTaskModel.DBean.ListBean bean = mTaskData.get(position);
                if (bean == null) return;

                if (!TextUtils.isEmpty(bean.getId())) {
                    TextView mTvGet = holder.getView(R.id.mTvGet);
                    switch (bean.getTechnician_task_status()) {
                        case "0":
                            mTvGet.setText("待完成");
                            mTvGet.setBackground(ContextCompat.getDrawable(HnSkillManitoExclusiveMyActivity.this, R.drawable.shape_bg_ccc_radius_14));
                            mTvGet.setOnClickListener(null);
                            mTvGet.setAlpha(1f);
                            break;
                        case "1":
                            mTvGet.setText("领取");
                            mTvGet.setAlpha(1f);
                            mTvGet.setBackground(ContextCompat.getDrawable(HnSkillManitoExclusiveMyActivity.this, R.drawable.shape_gradient_main_max));
                            ExtKt.onClick(mTvGet, 1000, new Function1<TextView, Unit>() {
                                @Override
                                public Unit invoke(TextView textView) {
                                    if (position < 0 || position >= mTaskData.size()) return null;
                                    getSkillTaskReward(mTaskData.get(position).getId(), position);
                                    return null;
                                }
                            });
                            break;
                        case "2":
                            mTvGet.setText("已领取");
                            mTvGet.setBackground(ContextCompat.getDrawable(HnSkillManitoExclusiveMyActivity.this, R.drawable.shape_gradient_main_max));
                            mTvGet.setOnClickListener(null);
                            mTvGet.setAlpha(0.5f);
                            break;
                    }
                    holder.setTextViewText(R.id.mTvTitle, bean.getTechnician_task_name() + "(" + bean.getTechnician_task_complete_number() + "/" + bean.getTechnician_task_number() + ")");
                    holder.setTextViewText(R.id.mTvContent, bean.getTechnician_task_name());
                    holder.setTextViewText(R.id.mTvIntegral, bean.getTechnician_task_reward());

                    float percent = Float.parseFloat(bean.getTechnician_task_complete_number()) / Float.parseFloat(bean.getTechnician_task_number());
                    MagicProgressBar mProgressRb = holder.getView(R.id.mProgressRb);
                    if (percent <= 0) {
                        mProgressRb.setPercent(0f);
                    } else if (percent <= 1) {
                        mProgressRb.setPercent(percent);
                    } else {
                        mProgressRb.setPercent(1f);
                    }
                }
            }

            @Override
            protected int getLayoutID(int position) {
                return R.layout.adapter_skill_manitor_exclusive;
            }

            @Override
            public int getItemCount() {
                return mTaskData.size();
            }
        };
        mRecyclerDailyTask.setAdapter(mTaskAdapter);
    }

    private synchronized void getSkillTaskReward(String taskId, int position) {
        if (TextUtils.isEmpty(taskId)) return;
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.V3_TECHNICIAN_RECEIVE_TASK))
                .params("task_id", taskId)
                .isMultipart(true)
                .execute(new JsonCallback<BaseResponseModel>() {

                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (isFinishing() || position >= mTaskData.size()) return;
                        mTaskData.get(position).setTechnician_task_status("2");
                        mTaskAdapter.notifyItemChanged(position);
                    }

                    @Override
                    public void onRequestFailure(int code, String msg) {
                        if (isFinishing()) return;
                        if (!TextUtils.isEmpty(msg)) {
                            HnToastUtils.showCenterToast(msg);
                        }
                    }
                });
    }

    private void initRvRule() {
        rvRule.setHasFixedSize(true);
        rvRule.setLayoutManager(new HnLinearLayoutManager(this));
        mAdapter = new CommRecyclerAdapter() {
            @Override
            protected void onBindView(BaseViewHolder holder, int position) {
                if (mRuleData.isEmpty() || position < 0 || position >= mRuleData.size()) return;
                ((TextView)holder.getView(R.id.tvRuleText)).setText(mRuleData.get(position).getTitle());
                ExtKt.onClick((RelativeLayout)holder.getView(R.id.rlRootView),1000,relativeLayout -> {
                    if (!TextUtils.isEmpty(mRuleData.get(position).getUrl())){
                        HnWebActivity.luncher(HnSkillManitoExclusiveMyActivity.this,"",mRuleData.get(position).getUrl(),HnWebActivity.Banner);
                    }
                    return null;
                });
            }

            @Override
            protected int getLayoutID(int position) {
                return R.layout.adapter_skill_manito_rule_item;
            }

            @Override
            public int getItemCount() {
                return mRuleData.size();
            }
        };
        rvRule.setAdapter(mAdapter);
    }

    private void initListener() {
        if (tvProLevel != null){
            ExtKt.onClick(tvProLevel,1000,textView -> {
                openActivity(HnSkillManitoExclusiveNewActivity.class);
                return null;
            });
        }
        if (tvMyBoss != null){
            ExtKt.onClick(tvMyBoss,1000,textView -> {
                HnSkillMyBossActivity.Companion.actionStart(this);
                return null;
            });
        }
        if (tvRewardDetail != null){
            ExtKt.onClick(tvRewardDetail,1000,textView -> {
                openActivity(HnSkillIncomeLogActivity.class);
                return null;
            });
        }
    }

    private void initBanner() {
        mBanner.setIndicatorVisible(true);
        mBanner.setBannerPageClickListener((view, position) -> {
            if (position < 0 || position > mBannerData.size() - 1 || isFinishing())
                return;
            //"externally(外链),inviteFriend(邀请好友),recharge(充值)
            if (mBannerData.get(position) != null
                    && !ConvenientBanner.NO_IMAGE.equals(mBannerData.get(position).getCarousel_url())) {
                if (HnBannerModel.InviteFriend.equals(mBannerData.get(position).getCarousel_target_type())) {
                    HnInviteActivity.actionStart(HnSkillManitoExclusiveMyActivity.this);
                } else if (HnBannerModel.Recharge.equals(mBannerData.get(position).getCarousel_target_type())) {
                    openActivity(HnRechargeCoinActivity.class);
                } else if (HnBannerModel.TodaySignIn.equals(mBannerData.get(position).getCarousel_target_type())) {
                    openActivity(HnMineSignAndTaskActivity.class);
                } else if (HnBannerModel.Room.equals(mBannerData.get(position).getCarousel_target_type())
                        && !TextUtils.isEmpty(mBannerData.get(position).getCarousel_href())) {
                    HnRoomEnterActivity.luncher(HnSkillManitoExclusiveMyActivity.this, mBannerData.get(position).getCarousel_href(), false, "0", null);
                } else if (!TextUtils.isEmpty(mBannerData.get(position).getCarousel_href())) {
                    HnWebActivity.luncher(HnSkillManitoExclusiveMyActivity.this, HnUiUtils.getString(R.string.app_name), mBannerData.get(position).getCarousel_href(),
                            HnWebActivity.Banner, mBannerData.get(position).getCarousel_id(), mBannerData.get(position).getShare_flg());
                } else if (HnBannerModel.UserProfile.equals(mBannerData.get(position).getCarousel_target_type())
                        && !TextUtils.isEmpty(mBannerData.get(position).getCarousel_href())) {
                    HnUserHomeActivity.luncher(HnSkillManitoExclusiveMyActivity.this, mBannerData.get(position).getCarousel_href());
                }
            }
        });
    }

    @Override
    public void getInitData() {
        FrescoExtKt.setControllerDefUrlNoPlace(mIvImg, HnUserControl.getInstance().getUserAvatar());
        mTvName.setText(HnUserControl.getInstance().getUserName());

        if (mHomeBiz != null){
            mHomeBiz.getBanner(mHomeBiz.BannerSkill);
        }
        getTaskData();
    }

    private void getTaskData() {
        OkGo.<HnSkillMyTaskModel>post(NetConstant.setHttpUrl(HnUrl.V3_TECHNICIAN_TASK_LIST))
                .isMultipart(true)
                .execute(new JsonCallback<HnSkillMyTaskModel>() {
                    @Override
                    public void onRequestSuccess(HnSkillMyTaskModel model, String response) {
                        if (isFinishing()) return;
                        if (model == null || model.getD() == null) return;
                        mTaskData.clear();
                        mTaskData.addAll(model.getD().getList());
                        mTaskAdapter.notifyDataSetChanged();
                    }

                    @Override
                    public void onRequestFailure(int code, String msg) {
                        if (isFinishing()) return;
                        HnToastUtils.showToastShort(msg);
                    }
                });
    }

    @Override
    protected void onResume() {
        super.onResume();
        startBanner();
        getData();
        random = HnTracking.INSTANCE.getRandomStr();
        HnTracking.INSTANCE.onPageStart(HnTrackingConstant.Companion.getMINE_SKILL(), random);
    }

    @Override
    public void onPause() {
        super.onPause();
        stopBanner();
        HnTracking.INSTANCE.onPageEnd(HnTrackingConstant.Companion.getMINE_SKILL(), random);
    }

    private void getData() {
        OkGo.<HnSkillMyInfoModel>post(NetConstant.setHttpUrl(HnUrl.TECHNICIAN_USER_MYINFO))
                .isMultipart(true)
                .execute(new JsonCallback<HnSkillMyInfoModel>() {
                    @Override
                    public void onRequestSuccess(HnSkillMyInfoModel model, String response) {
                        if (isFinishing() || model == null || mIvLvLeft == null || tvBossTotal == null) return;
                        if (model.getD() == null) return;
                        if (model.getD().getTechnician_user_level() != null) {
                            HnLevelUtil.setSkillLevel(mIvLvLeft,HnUserControl.getInstance().getUserGender(), model.getD().getTechnician_user_level().getTechnician_user_level());
                        }
                        //我的老板
                        tvBossTotal.setText(model.getD().getTotal_service() + "");
                        tvBossWeek.setText(model.getD().getWeek_service() + "");
                        tvBossWeekUp.setText(model.getD().getWeek_add() + "");
                        //累计收益
                        tvTotal.setText(model.getD().getUser_technician_total_dot() + "");
                        tvTodayDot.setText(model.getD().getToday_dot() + "");
                        tvWeekDot.setText(model.getD().getWeek_dot() + "");
                        tvLastWeekDot.setText(model.getD().getLast_week_dot() + "");

                        mRuleData.clear();
                        if (model.getD().getUrl_list() == null || model.getD().getUrl_list().isEmpty()){
                            tvMoreService.setVisibility(View.GONE);
                            rvRule.setVisibility(View.GONE);
                        }else {
                            tvMoreService.setVisibility(View.VISIBLE);
                            rvRule.setVisibility(View.VISIBLE);
                            mRuleData.addAll(model.getD().getUrl_list());
                            if (mAdapter != null){
                                mAdapter.notifyDataSetChanged();
                            }
                        }

                        mRule = model.getD().getRule_href();
                        if(TextUtils.isEmpty(mRule)){
                            setShowSubTitle(true);
                        }

                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (isFinishing()) return;
                        HnToastUtils.showToastShort(msg);
                    }
                });
    }

    @Override
    public void requesting() {

    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (isFinishing() || mHomeBiz == null || mSkillBiz == null) return;
        if (mHomeBiz.HomeBanner.equals(type)) {
            HnBannerModel model = (HnBannerModel) obj;
            mBannerData.clear();
            if (model.getD().getCarousel() != null && model.getD().getCarousel().size() > 0) {
                mBannerData.addAll(model.getD().getCarousel());
            }
            if (mBannerData.size() > 0) {
                mRlBanner.setVisibility(View.VISIBLE);
                if (mBanner != null)
                    mBanner.setPages(mBannerData, () -> new HnSkillBannerAdapter());
                startBanner();
            } else {
                mRlBanner.setVisibility(View.GONE);
            }
        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (isFinishing() || mHomeBiz == null || mSkillBiz == null) return;
        if (mHomeBiz.HomeBanner.equals(type)) {
            if (mRlBanner != null) mRlBanner.setVisibility(View.GONE);
        }
        if (!TextUtils.isEmpty(msg)){
            HnToastUtils.showBottomToast(msg);
        }
    }



    public void startBanner() {
        if (mBanner != null) mBanner.start();
    }

    public void stopBanner() {
        if (mBanner != null) mBanner.pause();
    }
}
