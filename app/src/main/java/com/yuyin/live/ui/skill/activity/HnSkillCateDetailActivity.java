package com.yuyin.live.ui.skill.activity;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.text.TextUtils;
import android.text.method.ScrollingMovementMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import com.chad.library.adapter.base.listener.OnLoadMoreListener;
import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.config.HnConstants;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.fresco.FrescoImageView;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.recycler.HnLinearLayoutManager;
import com.hn.library.refresh.PtrClassicFrameLayout;
import com.hn.library.refresh.PtrDefaultHandler;
import com.hn.library.refresh.PtrFrameLayout;
import com.hn.library.statusbar.HnStatusBarCompat;
import com.hn.library.utils.HnDimenUtil;
import com.hn.library.utils.HnUiUtils;
import com.reslibrarytwo.model.HnSkillLevelModel;
import com.reslibrarytwo.model.HnSkillUserListModel;
import com.yuyin.live.R;
import com.yuyin.live.ui.skill.adapter.HnSkillCateUserAdapter;
import com.yuyin.live.biz.HnSkillBiz;
import com.yuyin.live.ui.skill.dialog.HnSkillSingleFilterPop;
import com.yuyin.live.ui.skill.model.HnSexFilterModel;
import com.yuyin.live.track.HnTracking;
import com.yuyin.live.widget.scollorlayout.ScrollableHelper;
import com.yuyin.live.widget.scollorlayout.ScrollableRecyclerLayout;

import java.util.ArrayList;

import androidx.appcompat.widget.AppCompatImageButton;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import butterknife.OnClick;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import razerdp.basepopup.BasePopupWindow;

/**
 * 单个技能用户列表
 */
public class HnSkillCateDetailActivity extends BaseActivity implements BaseRequestStateListener, ScrollableHelper.ScrollableContainer {
    @BindView(R.id.mViewBg)
    View mViewBg;
    @BindView(R.id.mIvToolbarBack)
    AppCompatImageButton mIvToolbarBack;
    @BindView(R.id.mTvToolbarTitle)
    AppCompatTextView mTvToolbarTitle;
    @BindView(R.id.mIvImage)
    FrescoImageView mIvImage;
    @BindView(R.id.mViewTop)
    View mViewTop;
    @BindView(R.id.mTvAccompanyRecommend)
    TextView mTvAccompanyRecommend;
    @BindView(R.id.mTvAccompanyLv)
    TextView mTvAccompanyLv;
    @BindView(R.id.mTvAccompanySex)
    TextView mTvAccompanySex;
    @BindView(R.id.mTvAccompanyOther)
    TextView mTvAccompanyOther;
    @BindView(R.id.mTvSkillTitle)
    TextView mTvSkillTitle;
    @BindView(R.id.mTvContent)
    TextView mTvContent;
    @BindView(R.id.recyclerview)
    RecyclerView mRecycler;
    @BindView(R.id.ptr_refresh)
    PtrClassicFrameLayout mRefresh;
    @BindView(R.id.loading)
    HnLoadingLayout mLoadLayout;
    @BindView(R.id.scrollable_layout)
    ScrollableRecyclerLayout mScrollableLayout;

    private String mCateId;
    private int mPage = 1;
    private View mEmptyLayout;
    private HnSkillCateUserAdapter mAdapter;

    private HnSkillBiz mSkillBiz;
    private String mSelectLv = "0", mSelectSex = HnConstants.ALLSEX, mSelectOther = HnConstants.ALLSEX;
    private int mSelectLvPos = -1, mSelectSexPos = -1, mSelectOtherPos = -1;
    private HnSkillSingleFilterPop mFilterPop;
    private ArrayList<HnSexFilterModel> mLvData = new ArrayList<>();
    private boolean mTextColorWhite = true;

    public static void luncher(Activity activity, String cateId, String color, String title, String textColor) {
        activity.startActivity(new Intent(activity, HnSkillCateDetailActivity.class)
                .putExtra("cateId", cateId)
                .putExtra("color", color)
                .putExtra("title", title)
                .putExtra("textColor", textColor)
        );
    }

    public static void actionStart(Activity activity, String cateId, String color, String title, String textColor, String trackConst) {
        activity.startActivity(new Intent(activity, HnSkillCateDetailActivity.class)
                .putExtra("cateId", cateId)
                .putExtra("color", color)
                .putExtra("title", title)
                .putExtra("textColor", textColor)
                .putExtra("trackConst", trackConst)
        );
    }

    @Override
    public int getContentViewId() {
        return R.layout.activity_skill_cate_detail;
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {
        mCateId = getIntent().getStringExtra("cateId");
        setImmersionStatue();
        setShowTitleBar(false);

        if (!TextUtils.isEmpty(getIntent().getStringExtra("trackConst"))) {
            HnTracking.INSTANCE.onPageStart(getIntent().getStringExtra("trackConst"), HnTracking.INSTANCE.getRandomStr());
        }

        addRelateStatusBar(mViewTop);
        mTvToolbarTitle.setVisibility(View.GONE);
        mTvSkillTitle.setText(getIntent().getStringExtra("title"));
        mTvToolbarTitle.setText(getIntent().getStringExtra("title"));
        if (!TextUtils.isEmpty(getIntent().getStringExtra("color"))) {
            mViewBg.setBackgroundColor(Color.parseColor(getIntent().getStringExtra("color")));
        }
        mTextColorWhite = !"1".equals(getIntent().getStringExtra("textColor"));
        setTextColor();

        mSkillBiz = new HnSkillBiz(this);
        mSkillBiz.setListener(this);
        mLoadLayout.setStatus(HnLoadingLayout.Loading);
        mLoadLayout.setEmptyText((R.string.now_no_data));
        mLoadLayout.setOnReloadListener(new HnLoadingLayout.OnReloadListener() {
            @Override
            public void onReload(View v) {
                mPage = 1;
                getInitData();
            }
        });
        mRecycler.setLayoutManager(new HnLinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
        mAdapter = new HnSkillCateUserAdapter(new ArrayList<>(), true);
        mRecycler.setHasFixedSize(true);
        mRecycler.setAdapter(mAdapter);
        mRefresh.setPtrHandler(new PtrDefaultHandler() {
            @Override
            public void onRefreshBegin(PtrFrameLayout frame) {
                mPage = 1;
                getInitData();
            }
        });
        mAdapter.getLoadMoreModule().setPreLoadNumber(6);
        mAdapter.getLoadMoreModule().setOnLoadMoreListener(new OnLoadMoreListener() {
            @Override
            public void onLoadMore() {
                mPage += 1;
                getInitData();
            }
        });

        /**空数据*/
        mEmptyLayout = LayoutInflater.from(this).inflate(R.layout.empty_data_layout, (ViewGroup) mRecycler.getParent(), false);
        HnLoadingLayout mLoadLayout = mEmptyLayout.findViewById(R.id.mLoading);
        mLoadLayout.setEmptyText((R.string.now_no_data));
        mLoadLayout.setStatus(HnLoadingLayout.Empty);
      /*  mAdapter.setOnItemClickListener(new OnItemClickListener() {
            @Override
            public void onItemClick(@NonNull BaseQuickAdapter<?, ?> adapter, @NonNull View view, int position) {
                if (position >= mAdapter.getItemCount()) return;
                HnSkillUserCenterActivity.luncher(HnSkillCateDetailActivity.this,
                        mAdapter.getItem(position).getUser_id(),
                        mAdapter.getItem(position).getTechnician_id());
            }
        });*/
        mScrollableLayout.setOnScrollListener((currentY, maxY) -> {
            if (mTvToolbarTitle == null) return;
            if (currentY < 10) {
                mRefresh.setMode(PtrFrameLayout.Mode.REFRESH);
            } else {
                mRefresh.setMode(PtrFrameLayout.Mode.NONE);
            }
            if (currentY <= HnDimenUtil.dp2px(this, 50)) {
                if (mTvToolbarTitle.getVisibility() == View.VISIBLE) {
                    mTvToolbarTitle.setVisibility(View.GONE);
                }
            } else {
                if (mTvToolbarTitle.getVisibility() != View.VISIBLE) {
                    mTvToolbarTitle.setVisibility(View.VISIBLE);
                }
            }
        });
        mScrollableLayout.getHelper().setCurrentScrollableContainer(this);

        mSkillBiz.getSkillLv(new BaseRequestStateListener() {
            @Override
            public void requesting() {

            }

            @Override
            public void requestSuccess(String type, String response, Object obj) {
                if (isFinishing()) return;
                HnSkillLevelModel model = (HnSkillLevelModel) obj;
                mLvData.clear();
                if (model.getD() != null) {
                    for (HnSkillLevelModel.DBean.ListBean bean : model.getD().getList()) {
                        mLvData.add(new HnSexFilterModel(bean.getTechnician_level_level(), bean.getTechnician_level_name(), false));
                    }
                }
                setSkillLevelData();
            }

            @Override
            public void requestFail(String type, int code, String msg) {
                if (isFinishing()) return;
                setSkillLevelData();
            }
        });
        setFilterTextColor("");
        if (mTvContent != null){
            mTvContent.setMovementMethod(ScrollingMovementMethod.getInstance());
        }
    }

    private void setSkillLevelData() {
        if (mLvData.size() <= 0) {
            mLvData.add(new HnSexFilterModel("1", "新人", false));
            mLvData.add(new HnSexFilterModel("2", "优质", false));
            mLvData.add(new HnSexFilterModel("3", "镇店", false));
            mLvData.add(new HnSexFilterModel("4", "金牌", false));
        }
    }

    @Override
    public void getInitData() {
        mSkillBiz.getSkillUserList(mCateId, mPage, mSelectLv, mSelectSex, mSelectOther, false);
    }

    private void setTextColor() {
        mTvSkillTitle.setSelected(mTextColorWhite);
        mTvContent.setSelected(mTextColorWhite);
        mTvToolbarTitle.setTextColor(ContextCompat.getColor(this, mTextColorWhite ? R.color.comm_text_color_white : R.color.comm_text_color_black));
        mIvToolbarBack.setImageResource(mTextColorWhite ? R.drawable.ic_back_white : R.drawable.ic_back_black);
        if (!mTextColorWhite) {
            HnStatusBarCompat.changeToLightStatusBar(this);
        } else {
            HnStatusBarCompat.cancelLightStatusBar(this);
        }
    }

    @OnClick({R.id.mIvToolbarBack, R.id.mTvAccompanyLv, R.id.mTvAccompanySex, R.id.mTvAccompanyOther,R.id.mTvAccompanyRecommend})
    public void onViewClicked(View view) {
        switch (view.getId()) {
            case R.id.mIvToolbarBack:
                finish();
                break;
            case R.id.mTvAccompanyRecommend:
                setFilterTextColor("");
                mSelectLv = "0";
                mSelectSex = HnConstants.ALLSEX;
                mSelectOther = HnConstants.ALLSEX;
                mPage = 1;
                getInitData();
                break;
            case R.id.mTvAccompanyLv:
                showFilterPop(view, HnSkillSingleFilterPop.Companion.getTYPE_SELECT_LV(), mSelectLvPos);
                break;
            case R.id.mTvAccompanySex:
                showFilterPop(view, HnSkillSingleFilterPop.Companion.getTYPE_SELECT_SEX(), mSelectSexPos);
                break;
            case R.id.mTvAccompanyOther:
                showFilterPop(view, HnSkillSingleFilterPop.Companion.getTYPE_SELECT_OTHER(), mSelectOtherPos);
                break;
        }
    }

    private void showFilterPop(View view, String type, int mSelectPos) {
        if (!mScrollableLayout.isSticked()) {
            mScrollableLayout.scrollTo(0, mScrollableLayout.getMaxY());
        }
        setFilterTextColor(type);
        if (mFilterPop == null) {
            mFilterPop = new HnSkillSingleFilterPop(HnSkillCateDetailActivity.this);
            mFilterPop.init(type, new Function3<String, HnSexFilterModel, Integer, Unit>() {
                @Override
                public Unit invoke(String type, HnSexFilterModel item, Integer pos) {
                    if (HnSkillSingleFilterPop.Companion.getTYPE_SELECT_LV().equals(type)) {
                        mSelectLvPos = pos;
                        mTvAccompanyLv.setText(item.getText());
                        mSelectLv = item.getId();
                    } else if (HnSkillSingleFilterPop.Companion.getTYPE_SELECT_OTHER().equals(type)) {
                        mSelectOtherPos = pos;
                        mTvAccompanyOther.setText(item.getText());
                        mSelectOther = item.getId();
                        if (mSelectOtherPos == 1)
                            mTvAccompanyOther.setText(R.string.order_receiving);
                    } else if (HnSkillSingleFilterPop.Companion.getTYPE_SELECT_SEX().equals(type)) {
                        mSelectSexPos = pos;
                        mTvAccompanySex.setText(item.getText());
                        mSelectSex = item.getId();
                    }

                    mPage = 1;
                    getInitData();
                    setFilterTextColor("-1");
                    return null;
                }
            });
            mFilterPop.setOnDismissListener(new BasePopupWindow.OnDismissListener() {
                @Override
                public void onDismiss() {
                    mFilterPop = null;
                    setFilterTextColor("-1");
                }
            });
        }
        if (mFilterPop == null) return;
        mFilterPop.setData(mSelectPos, type, mLvData);

        if (!mFilterPop.isShowing()) {
            mFilterPop.showPopupWindow(view);
        }
    }

    @Override
    public void requesting() {

    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (mSkillBiz == null || isFinishing()) return;
        if (mSkillBiz.SkillUserList.equals(type)) {
            HnUiUtils.closeRefresh(mRefresh);
            HnSkillUserListModel model = (HnSkillUserListModel) obj;
            if (model.getD() != null && model.getD().getList() != null) {
                if (mPage == 1) mAdapter.setNewInstance(model.getD().getList());
                else mAdapter.addData(model.getD().getList());
            }
            if (model.getD() != null && model.getD().getSkill_info() != null) {
                mTvSkillTitle.setText(model.getD().getSkill_info().getSkill_name());
                mTvContent.setText(model.getD().getSkill_info().getSkill_text_detail());
                if (!TextUtils.isEmpty(model.getD().getSkill_info().getSkill_detail_bg_color())) {
                    mViewBg.setBackgroundColor(Color.parseColor(model.getD().getSkill_info().getSkill_detail_bg_color()));
                }
                FrescoExtKt.setControllerOriginal( mIvImage, model.getD().getSkill_info().getSkill_detail_img());
                mTextColorWhite = !"1".equals(model.getD().getSkill_info().getSkill_text_color());
                setTextColor();
            }
            HnUiUtils.showEmptyView(mLoadLayout, mAdapter.getData().size(), mAdapter, mEmptyLayout);
            HnUiUtils.setRefreshMode(mAdapter, mPage, 20, mAdapter.getData().size());

            if (mPage == 1&&mRecycler != null && mAdapter != null && mAdapter.getData().size() > 0){
                mRecycler.smoothScrollToPosition(0);
            }
        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (mSkillBiz == null || isFinishing()) return;
        if (mSkillBiz.SkillUserList.equals(type)) {
            HnUiUtils.closeRefresh(mRefresh);
            HnUiUtils.showEmptyView(mLoadLayout, mAdapter.getData().size(), mAdapter, mEmptyLayout);
            HnUiUtils.setRefreshMode(mAdapter, mPage, 20, mAdapter.getData().size());
        }
    }

    @Override
    protected void onPause() {
        super.onPause();
        if (mAdapter != null) mAdapter.setPlayingStop();
    }

    private void setFilterTextColor(String type) {
        if (TextUtils.isEmpty(type)) {
            mTvAccompanyRecommend.setSelected(true);
            mTvAccompanyLv.setSelected(false);
            mTvAccompanySex.setSelected(false);
            mTvAccompanyOther.setSelected(false);

            mTvAccompanyLv.setText(R.string.level);
            mTvAccompanySex.setText(R.string.user_sex);
            mTvAccompanyOther.setText(R.string.other);
            return;
        }
        if (HnSkillSingleFilterPop.Companion.getTYPE_SELECT_LV().equals(type)) {
            mTvAccompanyLv.setSelected(true);
            mTvAccompanySex.setSelected(false);
            mTvAccompanyOther.setSelected(false);
            mTvAccompanyRecommend.setSelected(false);
        } else if (HnSkillSingleFilterPop.Companion.getTYPE_SELECT_OTHER().equals(type)) {
            mTvAccompanyLv.setSelected(false);
            mTvAccompanySex.setSelected(false);
            mTvAccompanyOther.setSelected(true);
            mTvAccompanyRecommend.setSelected(false);
        } else if (HnSkillSingleFilterPop.Companion.getTYPE_SELECT_SEX().equals(type)) {
            mTvAccompanyLv.setSelected(false);
            mTvAccompanySex.setSelected(true);
            mTvAccompanyOther.setSelected(false);
            mTvAccompanyRecommend.setSelected(false);
        }else {
            mTvAccompanyLv.setSelected(false);
            mTvAccompanySex.setSelected(false);
            mTvAccompanyOther.setSelected(false);
            mTvAccompanyRecommend.setSelected(false);
        }
    }

    @Override
    public View getScrollableView() {
        return mRecycler;
    }
}
