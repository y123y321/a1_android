package com.yuyin.live.ui.userrank.activity;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.viewpager.widget.ViewPager;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;

import com.hn.library.base.BaseActivity;
import com.hn.library.base.HnViewPagerBaseFragment;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.fresco.FrescoImageView;
import com.hn.library.tab.SlidingTabLayout;
import com.hn.library.tab.listener.OnTabSelectListener;
import com.hn.library.utils.HnDimenUtil;
import com.hn.library.utils.HnUiUtils;
import com.reslibrarytwo.bean.HnTabCateBean;
import com.yuyin.live.R;
import com.yuyin.live.ui.tab.HnTabPagerLazyAdapter;
import com.yuyin.live.track.HnTracking;
import com.yuyin.live.track.HnTrackingConstant;
import com.yuyin.live.ui.userrank.all.HnRankPartyLoveFragment;
import com.yuyin.live.ui.userrank.all.HnRoomRankFragment;
import com.yuyin.live.ui.userrank.all.HnRoomRankGuardFragment;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;
import butterknife.OnClick;

/**
 * 房间贡献榜
 */

public class HnRoomRankActivity extends BaseActivity {
    @BindView(R.id.mViewTop)
    View mViewTop;
    @BindView(R.id.mSlidTitleTab)
    SlidingTabLayout mSlidTitleTab;
    @BindView(R.id.mViewPager)
    ViewPager mViewPager;
    @BindView(R.id.mIvBg)
    FrescoImageView mIvBg;


    private List<HnViewPagerBaseFragment> mFragments = new ArrayList<>();
    private List<HnTabCateBean> mTitles = new ArrayList<>();
    private String mRoomId;

    public static void luncher(Activity activity, String roomId) {
      luncher(activity, roomId,0);
    }

    public static void luncher(Activity activity, String roomId,int pos) {
        activity.startActivity(new Intent(activity, HnRoomRankActivity.class)
                .putExtra("roomId", roomId).putExtra("pos",pos));
    }
    @Override
    public int getContentViewId() {
        return R.layout.activity_room_rank;
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {
        setShowTitleBar(false);
        addRelateStatusBar(mViewTop);
        setImmersionStatue();

        mRoomId = getIntent().getStringExtra("roomId");

        HnTabCateBean hotVideo = new HnTabCateBean(mRoomId, !"0".equals(mRoomId) ? HnUiUtils.getString(R.string.charm_rank) : "总魅力榜");
        mTitles.add(hotVideo);
        HnTabCateBean fouceVideo = new HnTabCateBean(mRoomId, !"0".equals(mRoomId) ? HnUiUtils.getString(R.string.contribute_rank) : "总贡献榜");
        mTitles.add(fouceVideo);



        mFragments.add(HnRoomRankFragment.newInstance(mRoomId,"0"));
        mFragments.add(HnRoomRankFragment.newInstance(mRoomId,"1"));

        if( !"0".equals(mRoomId)){
            HnTabCateBean love = new HnTabCateBean(mRoomId, "真爱榜");
            mTitles.add(love);
            HnTabCateBean guard = new HnTabCateBean(mRoomId,"守护榜");
            mTitles.add(guard);

            mFragments.add(HnRankPartyLoveFragment.newInstance(mRoomId));
            mFragments.add(HnRoomRankGuardFragment.newInstance(mRoomId));
        }

        mViewPager.setOffscreenPageLimit(mFragments.size());
        mViewPager.setAdapter(new HnTabPagerLazyAdapter(getSupportFragmentManager(), mFragments, mTitles));

        mSlidTitleTab.setViewPager(mViewPager);

        int pos=getIntent().getIntExtra("pos",0);

        mSlidTitleTab.setCurrentTab(pos);
        mViewPager.setCurrentItem(pos);
        RelativeLayout.LayoutParams params = (RelativeLayout.LayoutParams) mIvBg.getLayoutParams();
        params.width = RelativeLayout.LayoutParams.MATCH_PARENT;
        params.height = HnDimenUtil.dp2px(HnRoomRankActivity.this, 450);
        mIvBg.setLayoutParams(params);
        mSlidTitleTab.setOnTabSelectListener(new OnTabSelectListener() {
            @Override
            public void onTabSelect(int position) {
                if(position == 0){
                    FrescoExtKt.setControllerDefRes(mIvBg,R.drawable.icon_home_rank_main_bg_hot);
                    params.width = RelativeLayout.LayoutParams.MATCH_PARENT;
                    params.height = HnDimenUtil.dp2px(HnRoomRankActivity.this, 450);
                }else if(position == 1){
                    FrescoExtKt.setControllerDefRes(mIvBg,R.drawable.icon_home_rank_main_bg);
                    params.width = RelativeLayout.LayoutParams.MATCH_PARENT;
                    params.height = HnDimenUtil.dp2px(HnRoomRankActivity.this, 450);
                }else if(position == 2){
                    FrescoExtKt.setControllerDefRes(mIvBg,R.drawable.icon_home_rank_main_love_bg);
                    params.width = RelativeLayout.LayoutParams.MATCH_PARENT;
                    params.height = HnDimenUtil.dp2px(HnRoomRankActivity.this, 450);
                }else if(position == 3){
                    FrescoExtKt.setControllerDefRes(mIvBg,R.drawable.icon_home_rank_main_protect_bg);
                    params.width = RelativeLayout.LayoutParams.MATCH_PARENT;
                    params.height = HnDimenUtil.dp2px(HnRoomRankActivity.this, 200);
                }
                mIvBg.setLayoutParams(params);
            }

            @Override
            public void onTabReselect(int position) {

            }
        });
//            ViewExtKt.setBackgroundSample(mIvRoomBg, R.drawable.icon_rank_charm_bg, 2);


    }

    @Override
    public void getInitData() {

    }


    @OnClick(R.id.mIvBack)
    public void onViewClicked() {
        finish();
    }

    @Override
    public void onResume() {
        super.onResume();
        random = HnTracking.INSTANCE.getRandomStr();
        HnTracking.INSTANCE.onPageStart(HnTrackingConstant.Companion.getHOME_RANK(),random);
    }

    @Override
    public void onPause() {
        super.onPause();
        HnTracking.INSTANCE.onPageEnd(HnTrackingConstant.Companion.getHOME_RANK(),random);
        if(isFinishing()){
//            FrescoExtKt.clearCacheRes(R.drawable.icon_rank_charm_home_bg);
        }
    }
}
