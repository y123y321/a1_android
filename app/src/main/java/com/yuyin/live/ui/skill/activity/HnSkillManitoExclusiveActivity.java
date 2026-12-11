package com.yuyin.live.ui.skill.activity;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;

import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.config.HnUrl;
import com.hn.library.config.NetConstant;
import com.hn.library.control.HnUserControl;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.fresco.FrescoImageView;
import com.hn.library.okgocallback.JsonCallback;
import com.hn.library.recycler.HnLinearLayoutManager;
import com.hn.library.utils.HnLevelUtil;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUtils;
import com.lzy.okgo.OkGo;
import com.reslibrarytwo.bean.HnTabCateBean;
import com.reslibrarytwo.model.HnSkillLevelModel;
import com.reslibrarytwo.model.HnSkillMyInfoModel;
import com.yuyin.live.R;
import com.yuyin.live.ui.skill.adapter.HnSkillLevelNameAdapter;
import com.yuyin.live.ui.tab.HnScrollViewPagerAdapter;
import com.yuyin.live.base.fragment.BaseScollFragment;
import com.yuyin.live.biz.HnHomeBiz;
import com.yuyin.live.biz.HnSkillBiz;
import com.yuyin.live.ui.skill.dialog.HnSkillQuestionDialog;
import com.hn.library.ext.ExtKt;
import com.yuyin.live.ui.skill.fragment.HnSkillLevelInfoFragment;
import com.yuyin.live.track.HnTracking;
import com.yuyin.live.track.HnTrackingConstant;
import com.yuyin.live.widget.scollorlayout.ScrollableViewPagerLayout;

import java.util.ArrayList;

import butterknife.BindView;

/**
 */

public class HnSkillManitoExclusiveActivity extends BaseActivity implements BaseRequestStateListener {

    @BindView(R.id.mTvName)
    TextView mTvName;
    @BindView(R.id.mIvLvLeft)
    ImageView mIvLvLeft;
    @BindView(R.id.mIvImg)
    FrescoImageView mIvImg;
    @BindView(R.id.rvLevel)
    RecyclerView rvLevel;

    @BindView(R.id.mViewPager)
    ViewPager mViewPager;
    @BindView(R.id.rlScrollHead)
    RelativeLayout rlScrollHead;
    @BindView(R.id.mScrollView)
    ScrollableViewPagerLayout mScrollView;

    private String mRule;
    private HnHomeBiz mHomeBiz;
    private HnSkillBiz mSkillBiz;

    private ArrayList<HnTabCateBean> mTitles = new ArrayList<>();
    private ArrayList<BaseScollFragment> mFragments = new ArrayList<>();

    @Override
    public int getContentViewId() {
        return R.layout.activity_skill_manito_exclusive;
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {
        setMainColorTitleBar();
        setTitle(R.string.manito_exclusive);
        setShowBack(true);
        setShowSubTitle(true);
        setSubLeftDrawable(R.drawable.icon_skill_subtitle_question);
        mSubtitle.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (mViewPager == null ||
                        mFragments == null ||
                        mFragments.size() <= 0 ||
                        mViewPager.getCurrentItem() >= mFragments.size()){
                    return;
                }
                HnSkillQuestionDialog.newInstance(((HnSkillLevelInfoFragment)mFragments.get(mViewPager.getCurrentItem())).getRuleList())
                        .show(getSupportFragmentManager(),"");
            }
        });

        mHomeBiz = new HnHomeBiz(this);
        mHomeBiz.setListener(this);
        mSkillBiz = new HnSkillBiz(this);
        mSkillBiz.setListener(this);
    }

    @Override
    public void getInitData() {
        FrescoExtKt.setControllerDefUrlNoPlace( mIvImg, HnUserControl.getInstance().getUserAvatar());
        mTvName.setText(HnUserControl.getInstance().getUserName());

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
                    rvLevel.setLayoutManager(new HnLinearLayoutManager(HnSkillManitoExclusiveActivity.this, HnLinearLayoutManager.HORIZONTAL,false){
                        @Override
                        public boolean canScrollHorizontally() {
                            return false;
                        }
                    });
                    HnSkillLevelNameAdapter adapter = new HnSkillLevelNameAdapter(
                            (int) (ExtKt.screenWidth(HnSkillManitoExclusiveActivity.this) - HnUtils.dp2px(getResources(),32.0f)) / model.getD().getList().size(),
                            myLevel
                    );
                    rvLevel.setAdapter(adapter);
                    adapter.setNewInstance(model.getD().getList());

                    //下面
                    for (int i = 0;i < model.getD().getList().size();i++){
                        mTitles.add(new HnTabCateBean(model.getD().getList().get(i).getTechnician_level_level(), model.getD().getList().get(i).getTechnician_level_name(), model.getD().getList().get(i).getTechnician_level_name()));
                        mFragments.add(
                                HnSkillLevelInfoFragment.newInstance(
                                        model.getD().getList().get(i).getTechnician_level_name(),
                                        model.getD().getList().get(i).getTechnician_level_level())
                        );
                    }
                    mViewPager.setOffscreenPageLimit(mFragments.size());
                    mViewPager.setAdapter(new HnScrollViewPagerAdapter(getSupportFragmentManager(), mFragments, mTitles));
                    int pos = myLevel;
                    if (pos < 0){
                        pos = 0;
                    } else if (pos >= mFragments.size()){
                        pos = mFragments.size() - 1;
                    }
                    mViewPager.setCurrentItem(pos);
                    mScrollView.getHelper().setCurrentScrollableContainer(mFragments.get(pos));
                    showOrHideArrow(pos);
                    mViewPager.addOnPageChangeListener(new ViewPager.OnPageChangeListener() {
                        @Override
                        public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) { }
                        @Override
                        public void onPageSelected(int position) {
                            if (position >= mFragments.size()) return;
                            mScrollView.getHelper().setCurrentScrollableContainer(mFragments.get(position));
                            showOrHideArrow(position);
                        }
                        @Override
                        public void onPageScrollStateChanged(int state) { }
                    });
                    rlScrollHead.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() {
                        @Override
                        public void onGlobalLayout() {
                            if (mScrollView != null){
                                mScrollView.setScrollMaxY((int) (rlScrollHead.getHeight() ));
                            }
                            rlScrollHead.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                        }
                    });
                }

                @Override
                public void requestFail(String type, int code, String msg) {

                }
            });
        }
    }

    private void showOrHideArrow(int pos){
        try {
            if (pos == 0){
                ((HnSkillLevelInfoFragment)mFragments.get(0)).showOrHideArrow(false,true);
                ((HnSkillLevelInfoFragment)mFragments.get(0)).showNotify(true,"");
            }else if (pos == mFragments.size() - 1){
                ((HnSkillLevelInfoFragment)mFragments.get(mFragments.size() - 1)).showOrHideArrow(true,false);
                ((HnSkillLevelInfoFragment)mFragments.get(0)).showNotify(false,"更多权益正在升级中");
            }else {
                ((HnSkillLevelInfoFragment)mFragments.get(pos)).showOrHideArrow(true,true);
            }
        }catch (Exception e){}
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
        if (isFinishing() || mHomeBiz == null) return;
        if (mHomeBiz.HomeBanner.equals(type)) {

        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
    }
}
