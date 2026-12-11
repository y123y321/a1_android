package com.yuyin.live.ui.skill.activity;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.ScrollView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.config.HnUrl;
import com.hn.library.config.NetConstant;
import com.hn.library.control.HnUserControl;
import com.hn.library.ext.RecyclerViewExtKt;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.fresco.FrescoImageView;
import com.hn.library.okgocallback.JsonCallback;
import com.hn.library.recycler.HnLinearLayoutManager;
import com.hn.library.utils.HnLevelUtil;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUtils;
import com.lzy.okgo.OkGo;
import com.reslibrarytwo.model.HnSkillLevelDataModel;
import com.reslibrarytwo.model.HnSkillLevelModel;
import com.reslibrarytwo.model.HnSkillLevelSuperData;
import com.reslibrarytwo.model.HnSkillMyInfoModel;
import com.yuyin.live.R;
import com.yuyin.live.ui.skill.adapter.HnSkillLevelInfoAdapter;
import com.yuyin.live.ui.skill.adapter.HnSkillLevelNameAdapter;
import com.yuyin.live.ui.skill.adapter.HnSkillLevelServiceAdapter;
import com.yuyin.live.ui.skill.adapter.HnSkillQuestionAdapter;
import com.yuyin.live.biz.HnHomeBiz;
import com.yuyin.live.biz.HnSkillBiz;
import com.yuyin.live.ui.skill.dialog.HnSkillServiceQuestionDialog;
import com.hn.library.ext.ExtKt;
import com.yuyin.live.track.HnTracking;
import com.yuyin.live.track.HnTrackingConstant;

import java.util.List;

import butterknife.BindView;

/**
 */

public class HnSkillManitoExclusiveNewActivity extends BaseActivity implements BaseRequestStateListener {

    @BindView(R.id.scrollView)
    ScrollView scrollView;
    @BindView(R.id.mTvName)
    TextView mTvName;
    @BindView(R.id.mIvLvLeft)
    ImageView mIvLvLeft;
    @BindView(R.id.mIvImg)
    FrescoImageView mIvImg;
    @BindView(R.id.rvLevel)
    RecyclerView rvLevel;

    @BindView(R.id.rvLevelInfo)
    RecyclerView rvLevelInfo;
    private HnSkillLevelInfoAdapter mSkillLevelAdapter;
    @BindView(R.id.rvQuestion)
    RecyclerView rvQuestion;
    private HnSkillQuestionAdapter mQuestionAdapter;
    @BindView(R.id.ivQuestion)
    ImageView ivQuestion;
    @BindView(R.id.tvtvtvttt)
    TextView tvtvtvttt;
    @BindView(R.id.rvService)
    RecyclerView rvService;
    private HnSkillLevelServiceAdapter mServiceAdapter;

    private String mRule;
    private HnHomeBiz mHomeBiz;
    private HnSkillBiz mSkillBiz;

    private List<HnSkillLevelModel.DBean.ListBean> levelList;
    private int currentPos = 0;

    @Override
    public int getContentViewId() {
        return R.layout.activity_skill_manito_exclusive_new;
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {
        setMainColorTitleBar();
        setTitle(R.string.manito_exclusive);
        setShowBack(true);
        mHomeBiz = new HnHomeBiz(this);
        mHomeBiz.setListener(this);
        mSkillBiz = new HnSkillBiz(this);
        mSkillBiz.setListener(this);
        initLevelInfoRv();
        initServiceRv();
        initQuestionRv();
        if (ivQuestion != null){
            ExtKt.onClick(ivQuestion,1000,imageView -> {
                if (mSkillLevelAdapter == null || currentPos >= mSkillLevelAdapter.getData().size()){
                    return null;
                }
                try {
                    HnSkillServiceQuestionDialog
                            .newInstance(mSkillLevelAdapter.getData().get(currentPos).getUpgrade_task_list())
                            .show(getSupportFragmentManager(),"");
                }catch (Exception e){}
                return null;
            });
        }
    }

    private void initServiceRv() {
        rvService.setLayoutManager(new HnLinearLayoutManager(this, HnLinearLayoutManager.HORIZONTAL,false));
        mServiceAdapter = new HnSkillLevelServiceAdapter(
                ExtKt.screenWidth(this) / 4 - 18
        );
        rvService.setAdapter(mServiceAdapter);
    }

    private void initQuestionRv() {
        rvQuestion.setHasFixedSize(true);
        rvQuestion.setLayoutManager(new HnLinearLayoutManager(this, HnLinearLayoutManager.VERTICAL,false));
        mQuestionAdapter = new HnSkillQuestionAdapter();
        rvQuestion.setAdapter(mQuestionAdapter);
        rvQuestion.setOnTouchListener((v, event) -> true);
    }

    private void initLevelInfoRv() {
        rvLevelInfo.setLayoutManager(new HnLinearLayoutManager(this, LinearLayoutManager.HORIZONTAL,false){
            @Override
            public boolean canScrollVertically() {
                return false;
            }
        });
        RecyclerViewExtKt.setMaxFlingVelocity(rvLevelInfo,0);
        mSkillLevelAdapter = new HnSkillLevelInfoAdapter(
                ExtKt.screenWidth(this) - HnUtils.dip2px(this,36)
        );
        rvLevelInfo.addOnScrollListener(new RecyclerView.OnScrollListener() {

            private boolean isScrollToLeft = false;
            private int lastpos = -1;//上一次SCROLL_STATE_IDLE的位置

            @Override
            public void onScrollStateChanged(@NonNull RecyclerView recyclerView, int newState) {
                super.onScrollStateChanged(recyclerView, newState);
                try {
                    if (newState == RecyclerView.SCROLL_STATE_IDLE){
                        HnLinearLayoutManager manager = (HnLinearLayoutManager) recyclerView.getLayoutManager();
                        if (manager != null && recyclerView.getAdapter() != null){
                            int itemCount = recyclerView.getAdapter().getItemCount();
                            if (isScrollToLeft){
                                int lastVisibleItemPosition = manager.findLastVisibleItemPosition();
                                if (lastVisibleItemPosition >= 0 && lastVisibleItemPosition < itemCount){
                                    if (lastpos != lastVisibleItemPosition){
                                        recyclerView.smoothScrollToPosition(lastVisibleItemPosition);
                                        updateServiceInfo(lastVisibleItemPosition,false);
                                        lastpos = lastVisibleItemPosition;
                                    }
                                }
                            }else {
                                int firstVisibleItemPosition = manager.findFirstVisibleItemPosition();
                                if (firstVisibleItemPosition >= 0 && firstVisibleItemPosition < itemCount){
                                    if (lastpos != firstVisibleItemPosition){
                                        recyclerView.smoothScrollToPosition(firstVisibleItemPosition);
                                        updateServiceInfo(firstVisibleItemPosition,false);
                                        lastpos = firstVisibleItemPosition;
                                    }
                                }
                            }

                        }
                    }
                }catch (Exception e){}
            }

            @Override
            public void onScrolled(@NonNull RecyclerView recyclerView, int dx, int dy) {
                super.onScrolled(recyclerView, dx, dy);
                isScrollToLeft = dx > 0;
            }
        });
        rvLevelInfo.setAdapter(mSkillLevelAdapter);
    }

    private synchronized void updateServiceInfo(int position,boolean isFirst) {
        if (mSkillLevelAdapter == null
                || mServiceAdapter == null
                || mQuestionAdapter == null
                || position >= mSkillLevelAdapter.getData().size()) return;
        currentPos = position;
        mServiceAdapter.setList(mSkillLevelAdapter.getData().get(position).getUpgrade_task_list());
        if (tvtvtvttt != null){
            if (isFirst){
                tvtvtvttt.setText("完成以下" + mSkillLevelAdapter.getData().get(position).getUpgrade_task_list().size() + "个条件即可晋升下一级");
            }else {
                if (position == mSkillLevelAdapter.getData().size() - 1){
                    tvtvtvttt.setText("更多权益正在升级中~");
                }else {
                    tvtvtvttt.setText("完成以下" + mSkillLevelAdapter.getData().get(position).getUpgrade_task_list().size() + "个条件即可晋升下一级");
                }
            }
        }
        mQuestionAdapter.setList(mSkillLevelAdapter.getData().get(position).getRule());
    }

    @Override
    public void getInitData() {
        FrescoExtKt.setControllerDefUrlNoPlace( mIvImg, HnUserControl.getInstance().getUserAvatar());
        mTvName.setText(HnUserControl.getInstance().getUserName());
        getLevelData();
    }

    private void getLevelData() {
        if (mSkillBiz != null){
            mSkillBiz.getSkillLv(new BaseRequestStateListener() {
                @Override
                public void requesting() { }
                @Override
                public void requestSuccess(String type, String response, Object obj) {
                    if (isFinishing() || mSkillBiz == null || rvLevel == null ) {
                        return;
                    }
                    HnSkillLevelModel model = (HnSkillLevelModel) obj;
                    if (model == null ||
                            model.getD() == null ||
                            model.getD().getList() == null ||
                            model.getD().getUser_level() == null ||
                            TextUtils.isEmpty(model.getD().getUser_level().getTechnician_user_level())){
                        return;
                    }

                    //头上自己的信息
                    int myLevel = Integer.parseInt(model.getD().getUser_level().getTechnician_user_level());
                    rvLevel.setLayoutManager(new HnLinearLayoutManager(HnSkillManitoExclusiveNewActivity.this, HnLinearLayoutManager.HORIZONTAL,false){
                        @Override
                        public boolean canScrollHorizontally() {
                            return false;
                        }
                    });
                    if( model.getD().getList()!=null&&! model.getD().getList().isEmpty()) {
                        HnSkillLevelNameAdapter adapter = new HnSkillLevelNameAdapter(
                                (int) (ExtKt.screenWidth(HnSkillManitoExclusiveNewActivity.this) - HnUtils.dp2px(getResources(), 32.0f)) / model.getD().getList().size(),
                                myLevel
                        );
                        rvLevel.setAdapter(adapter);
                        adapter.setNewInstance(model.getD().getList());
                    }

                    //获取到所有等级后
                    getLaterData(model.getD().getList());
                }

                @Override
                public void requestFail(String type, int code, String msg) {

                }
            });
        }
    }

    private void getLaterData(List<HnSkillLevelModel.DBean.ListBean> list) {
        if (list == null || list.size() == 0) return;
        levelList = list;
        getLevelDetailData(list.get(0).getTechnician_level_level());
    }

    private void getLevelDetailData(String technician_level_level){
        if (mSkillBiz != null){
            mSkillBiz.getSkillLevelData(technician_level_level);
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        getData();
        random = HnTracking.INSTANCE.getRandomStr();
        HnTracking.INSTANCE.onPageStart(HnTrackingConstant.Companion.getMINE_SKILL(), random);
    }

    @Override
    public void onPause() {
        super.onPause();
        HnTracking.INSTANCE.onPageEnd(HnTrackingConstant.Companion.getMINE_SKILL(), random);
    }

    private void getData() {
        OkGo.<HnSkillMyInfoModel>post(NetConstant.setHttpUrl(HnUrl.TECHNICIAN_USER_MYINFO))
                .isMultipart(true)
                .execute(new JsonCallback<HnSkillMyInfoModel>() {
                    @Override
                    public void onRequestSuccess(HnSkillMyInfoModel model, String response) {
                        if (isFinishing() || model == null || mIvLvLeft == null ) return;
                        if (model.getD() == null) return;

                        mRule = model.getD().getRule_href();
                        if(TextUtils.isEmpty(mRule)){
                            setShowSubTitle(true);
                        }
                        if (model.getD().getTechnician_user_level() != null) {
                            HnLevelUtil.setSkillLevel(mIvLvLeft,HnUserControl.getInstance().getUserGender(), model.getD().getTechnician_user_level().getTechnician_user_level());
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
        if (mSkillBiz.OrderLevel.equals(type)){
            HnSkillLevelSuperData model = (HnSkillLevelSuperData) obj;
            if (model == null ||
                    model.getD() == null ||
                    model.getD().getList() == null ||
                    model.getD().getUpgrade_task_list() == null) {
                return;
            }

            int current_level = Integer.parseInt(response);
            mSkillLevelAdapter.addData(
                    new HnSkillLevelDataModel(
                            current_level,
                            model.getD().getList(),
                            model.getD().getUpgrade_task_list(),
                            model.getD().getRule()
                    )
            );
            if (levelList != null){
                if (levelList.size() > 0){
                    if (current_level == Integer.parseInt(levelList.get(0).getTechnician_level_level())){
                        updateServiceInfo(0,true);
                    }
                }
                if (current_level < levelList.size()){
                    getLevelDetailData(levelList.get(current_level).getTechnician_level_level());
                }
            }
        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (isFinishing() || mHomeBiz == null || mSkillBiz == null) return;
        if (!TextUtils.isEmpty(msg)){
            HnToastUtils.showBottomToast(msg);
        }
    }
}
