package com.yuyin.live.ui.chat.activity;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.viewpager.widget.ViewPager;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;

import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.base.HnViewPagerBaseFragment;
import com.hn.library.config.HnUrl;
import com.hn.library.config.NetConstant;
import com.hn.library.okgocallback.HnHashMap;
import com.hn.library.okgocallback.JsonCallback;
import com.hn.library.tab.SlidingTabLayout;
import com.hn.library.utils.HnToastUtils;
import com.lzy.okgo.OkGo;
import com.reslibrarytwo.bean.HnTabCateBean;
import com.reslibrarytwo.model.HnUserMessageDetailModel;
import com.yuyin.live.R;
import com.yuyin.live.ui.tab.HnTabPagerLazyAdapter;
import com.yuyin.live.biz.HnHomeBiz;
import com.yuyin.live.ui.chat.dialog.HnMostRichQuestionPop;
import com.yuyin.live.ui.chat.dialog.HnUserMsgDialog;
import com.yuyin.live.ui.chat.fragment.HnHotChatFragment;
import com.yuyin.live.ui.chat.fragment.HnLoveWallFragment;
import com.yuyin.live.ui.chat.fragment.HnRichFragment;
import com.yuyin.live.ui.chat.model.HnMostRichModel;
import com.yuyin.live.room.dialog.HnRoomUserMsgDialog;
import java.util.ArrayList;
import java.util.List;
import butterknife.BindView;
import butterknife.OnClick;

public class HnChatPublicAndRichActivity extends BaseActivity implements BaseRequestStateListener {

    @BindView(R.id.mSlidTab)
    SlidingTabLayout mSlidTab;
    @BindView(R.id.mViewPager)
    ViewPager mViewPager;
    @BindView(R.id.ivQuestion)
    ImageView ivQuestion;

    private HnHomeBiz mHomeBiz;
    private List<HnViewPagerBaseFragment> mFragments = new ArrayList<>();
    private HnHotChatFragment HnHotChatFragment;
    private List<HnTabCateBean> mTitles = new ArrayList<>();

    private String mRoomId = "-1";

    private HnMostRichQuestionPop mPopWindow;


    private boolean isInitFinish = false;//是否加载完成

    public static void actionStart(Activity activity, int position, String roomId) {
        activity.startActivity(
                new Intent(activity, HnChatPublicAndRichActivity.class)
                        .putExtra("position", position)
                        .putExtra("roomId", roomId)
        );
    }

    @Override
    public int getContentViewId() {
        return R.layout.activity_hn_chat_public_and_rich;
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {
        setShowTitleBar(false);
        setColorStatue(R.color.publichat_top, false);
        // 不使用沉浸式状态栏，避免影响键盘调整
        // setImmersionStatue();


        mRoomId = getIntent().getStringExtra("roomId");
        if (TextUtils.isEmpty(mRoomId)) {
            mRoomId = "-1";
        }

        mHomeBiz = new HnHomeBiz(this);
        mHomeBiz.setListener(this);

        initFragments();
    }

    private void initFragments() {
        mTitles.clear();
        mFragments.clear();

        mTitles.add(new HnTabCateBean("home", "热聊大厅", "-1"));
        HnHotChatFragment = HnHotChatFragment.newInstance("home");
        mFragments.add(HnHotChatFragment);
//        mTitles.add(new HnTabCateBean("-1", "礼物头条"));
//        mFragments.add(new HnRichFragment());
//        mTitles.add(new HnTabCateBean("-1", "表白墙"));
//        mFragments.add(new HnLoveWallFragment());

        mViewPager.addOnPageChangeListener(new ViewPager.OnPageChangeListener() {
            @Override
            public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {

            }

            @Override
            public void onPageSelected(int position) {
//                if (ivQuestion == null) return;
//                ExtKt.visible(ivQuestion, position == 1);
            }

            @Override
            public void onPageScrollStateChanged(int state) {

            }
        });

        HnTabPagerLazyAdapter adapter = new HnTabPagerLazyAdapter(getSupportFragmentManager(), mFragments, mTitles);
        mViewPager.setOffscreenPageLimit(mFragments.size());
        mViewPager.setAdapter(adapter);
        mSlidTab.setViewPager(mViewPager);
        mViewPager.setCurrentItem(getIntent().getIntExtra("position", 0));
    }

    @Override
    public void getInitData() {

    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        isInitFinish = false;
    }

    @OnClick({R.id.ivBack, R.id.ivQuestion})
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.ivBack:
                finish();
                break;
            case R.id.ivQuestion:
                showQuestionWindow(view);
                break;
            case R.id.tvEatWatermelon:
                HnToastUtils.showCenterToast("去围观");
                break;
        }
    }

    private void showUserDialog(String userId) {
        /**
         * 用户信息
         */
        HnHashMap map = new HnHashMap();
        map.put("to_user_id", userId);
        OkGo.<HnUserMessageDetailModel>post(NetConstant.setHttpUrl(HnUrl.USER_USER_INDEX))
                .params(map)
                .isMultipart(true)
                .execute(new JsonCallback<HnUserMessageDetailModel>() {
                    @Override
                    public void onRequestSuccess(HnUserMessageDetailModel model, String response) {
                        if (isFinishing()) return;
                        HnUserMsgDialog.newInstance(model.getD(), userId, mRoomId)
                                .setOnUserMsgClickListener((type, userName) -> {
                                    if (HnRoomUserMsgDialog.UserAtUser.equals(type)) {
                                        if (HnHotChatFragment != null) {
                                            HnHotChatFragment.atUser(userName);
                                        }

                                    }
                                }).show(getSupportFragmentManager(), "userMessageDialog");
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
        if (mHomeBiz == null) return;
    }


    @Override
    public void requestFail(String type, int code, String msg) {
        if (mHomeBiz == null) return;

    }


    private void showQuestionWindow(View view) {
        if (mPopWindow == null) {
            mPopWindow = new HnMostRichQuestionPop(this);
        }
        mPopWindow.showUp(view);
    }

    public void setMostRichRule(List<HnMostRichModel.DBean.RuleBean> list) {
        if (list == null) return;
        if (mPopWindow == null) {
            mPopWindow = new HnMostRichQuestionPop(this);
        }
        mPopWindow.setText(list);
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (isInitFinish && mViewPager != null && mViewPager.getCurrentItem() < mFragments.size()) {
            switch (mViewPager.getCurrentItem()) {
                case 1:
                    ((HnHotChatFragment) mFragments.get(0)).pageResume();
                    break;
                case 2:
                    ((HnRichFragment) mFragments.get(1)).pageResume();
                    break;
            }
        }
        isInitFinish = true;
    }

    @Override
    protected void onPause() {
        super.onPause();
        if (isInitFinish && mViewPager != null && mViewPager.getCurrentItem() < mFragments.size()) {
            switch (mViewPager.getCurrentItem()) {
                case 1:
                    ((HnHotChatFragment) mFragments.get(0)).pagePause();
                    break;
                case 2:
                    ((HnRichFragment) mFragments.get(1)).pagePause();
                    break;
            }
        }
    }

}
