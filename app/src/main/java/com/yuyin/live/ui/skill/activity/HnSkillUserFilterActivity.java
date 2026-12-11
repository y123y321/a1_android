package com.yuyin.live.ui.skill.activity;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import com.coorchice.library.SuperTextView;
import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.base.adapter.BaseViewHolder;
import com.hn.library.base.adapter.CommRecyclerAdapter;
import com.hn.library.base.adapter.OnItemClickListener;
import com.hn.library.config.HnConstants;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.recycler.HnLinearLayoutManager;
import com.hn.library.refresh.PtrClassicFrameLayout;
import com.hn.library.refresh.PtrDefaultHandler;
import com.hn.library.refresh.PtrFrameLayout;
import com.hn.library.utils.HnDimenUtil;
import com.hn.library.utils.HnLogUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.view.CustomLoadMoreView;
import com.hn.library.view.DropDownMenu;
import com.hn.library.view.edit.HnSkinTextView;
import com.hn.library.recycler.HnSpacesItemDecoration;
import com.rance.chatui.util.MediaManager;
import com.reslibrarytwo.bean.HnTabCateBean;
import com.reslibrarytwo.model.HnSkillFilterModel;
import com.reslibrarytwo.model.HnSkillUserListModel;
import com.yuyin.live.R;
import com.yuyin.live.ui.skill.adapter.HnSkillCateUserAdapter;
import com.yuyin.live.biz.HnSkillBiz;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;

/**
 */

public class HnSkillUserFilterActivity extends BaseActivity implements BaseRequestStateListener {

    @BindView(R.id.dropDownMenu)
    DropDownMenu mDropDownMenu;

    private List<String> mHeaders = new ArrayList<>();
    private List<HnTabCateBean> mCompositeData = new ArrayList<>();
    private List<HnTabCateBean> mSexData = new ArrayList<>();

    private List<View> mPopupViews = new ArrayList<>();
    private CommRecyclerAdapter mCompositeAdapter, mSexAdapter, mPriceAdapter;
    private List<HnSkillFilterModel.DBean.PriceBean> mPriceData = new ArrayList<>();


    private RecyclerView mCompositeRecycler, mSexRecycler, mRecyclerPrice, mRecycler;
    private SuperTextView mTvOnline;
    private TextView mTvSure, mTvReset;
    private PtrClassicFrameLayout mRefresh;
    private HnLoadingLayout mLoadLayout;


    private String mCateId;
    private int mCompositeSelectPos = 0, mSexSelectPos = 0, mPriceSelectPos = -1;
    private boolean mOnlineSelect = false;


    private List<HnSkillUserListModel.DBean.ListBean> mData = new ArrayList<>();
    private HnSkillCateUserAdapter mAdapter;
    private View mEmptyLayout;
    private int mPage = 1;
    private HnSkillBiz mSkillBiz;

    public static void luncher(Activity activity, String cateId, String cateName) {
        activity.startActivity(new Intent(activity, HnSkillUserFilterActivity.class)
                .putExtra("cateId", cateId)
                .putExtra("cateName", cateName));
    }

    @Override
    public int getContentViewId() {
        return R.layout.activity_skill_user_filter;
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {
        mCateId = getIntent().getStringExtra("cateId");
        setTitle(getIntent().getStringExtra("cateName"));
        setShowBack(true);
        mSkillBiz = new HnSkillBiz(this);
        mSkillBiz.setListener(this);

        initPopupView();

        mSkillBiz.getSkillFilter();
    }

    private void initPopupView() {
        mHeaders.clear();
        mHeaders.add("综合排序");
        mHeaders.add("不限性别");
        mHeaders.add("筛选");

        mCompositeData.clear();
        mCompositeData.add(new HnTabCateBean("default", "综合排序"));
        mCompositeData.add(new HnTabCateBean("low_price", "低价优先"));
        mCompositeData.add(new HnTabCateBean("new", "最新达人"));

        mSexData.clear();
        mSexData.add(new HnTabCateBean(HnConstants.ALLSEX, "不限性别"));
        mSexData.add(new HnTabCateBean(HnConstants.BOY, "只看男生"));
        mSexData.add(new HnTabCateBean(HnConstants.GIRL, "只看女生"));

        mCompositeAdapter = new CommRecyclerAdapter() {
            @Override
            protected void onBindView(BaseViewHolder holder, int position) {
                if (position >= mCompositeData.size()) return;
                HnSkinTextView mTvOption = holder.getView(R.id.mTvOption);
                mTvOption.setText(mCompositeData.get(position).getName());
                if (mCompositeSelectPos == position) {
                    mTvOption.setSelected(true);
                    mTvOption.setRightDrawable(R.drawable.drop_down_checked);
                } else {
                    mTvOption.setSelected(false);
                    mTvOption.setRightDrawable(0);
                }
                if(position==mCompositeData.size()-1){
                    holder.getView(R.id.line).setVisibility(View.GONE);
                }else {
                    holder.getView(R.id.line).setVisibility(View.VISIBLE);
                }
            }

            @Override
            protected int getLayoutID(int position) {
                return R.layout.adapter_skill_filter_item_text;
            }

            @Override
            public int getItemCount() {
                return mCompositeData.size();
            }
        };
        mSexAdapter = new CommRecyclerAdapter() {
            @Override
            protected void onBindView(BaseViewHolder holder, int position) {
                if (position >= mSexData.size()) return;
                HnSkinTextView mTvOption = holder.getView(R.id.mTvOption);
                mTvOption.setText(mSexData.get(position).getName());
                if (mSexSelectPos == position) {
                    mTvOption.setSelected(true);
                    mTvOption.setRightDrawable(R.drawable.drop_down_checked);
                } else {
                    mTvOption.setSelected(false);
                    mTvOption.setRightDrawable(0);
                }
                if(position==mSexData.size()-1){
                    holder.getView(R.id.line).setVisibility(View.GONE);
                }else {
                    holder.getView(R.id.line).setVisibility(View.VISIBLE);
                }
            }

            @Override
            protected int getLayoutID(int position) {
                return R.layout.adapter_skill_filter_item_text;
            }

            @Override
            public int getItemCount() {
                return mSexData.size();
            }
        };

        mPriceAdapter = new CommRecyclerAdapter() {
            @Override
            protected void onBindView(BaseViewHolder holder, int position) {
                if (position >= mPriceData.size()) return;
                SuperTextView mTvPrice = holder.getView(R.id.mTvPrice);
                mTvPrice.setText(mPriceData.get(position).getMin() + "-" + (0 == mPriceData.get(position).getMax() ? "以上" : mPriceData.get(position).getMax()));
                if (mPriceSelectPos == position) {
                    mTvPrice.setTextColor(ContextCompat.getColor(HnSkillUserFilterActivity.this, R.color.comm_text_color_main));
                    mTvPrice.setSolid(0x33CC96FF);
                } else {
                    mTvPrice.setTextColor(ContextCompat.getColor(HnSkillUserFilterActivity.this, R.color.comm_text_color_black_hs));
                    mTvPrice.setSolid(0xffeeeeee);
                }
            }

            @Override
            protected int getLayoutID(int position) {
                return R.layout.adapter_skill_filter_price;
            }

            @Override
            public int getItemCount() {
                return mPriceData.size();
            }
        };

        View firstView = LayoutInflater.from(this).inflate(R.layout.layout_skill_filter_recycler, null);
        mCompositeRecycler = firstView.findViewById(R.id.mRecycler);
        mCompositeRecycler.setLayoutManager(new HnLinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
        mCompositeRecycler.setAdapter(mCompositeAdapter);

        View secondView = LayoutInflater.from(this).inflate(R.layout.layout_skill_filter_recycler, null);
        mSexRecycler =  secondView.findViewById(R.id.mRecycler);
        mSexRecycler.setLayoutManager(new HnLinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
        mSexRecycler.setAdapter(mSexAdapter);

        View constellationView = LayoutInflater.from(this).inflate(R.layout.layout_skill_filter, null);
        mTvOnline = constellationView.findViewById(R.id.mTvOnline);
        mTvReset = constellationView.findViewById(R.id.mTvReset);
        mTvSure = constellationView.findViewById(R.id.mTvSure);
        mRecyclerPrice = constellationView.findViewById(R.id.mRecyclerPrice);
        mRecyclerPrice.setLayoutManager(new GridLayoutManager(this, 4));
        mRecyclerPrice.setHasFixedSize(true);
        mRecyclerPrice.setAdapter(mPriceAdapter);


        mPopupViews.add(firstView);
        mPopupViews.add(secondView);
        mPopupViews.add(constellationView);
        //init context view
        View contentView = LayoutInflater.from(this).inflate(R.layout.common_layout, null);
        mRecycler = contentView.findViewById(R.id.recyclerview);
        mLoadLayout = contentView.findViewById(R.id.loading);
        mRefresh = contentView.findViewById(R.id.ptr_refresh);
        //init dropdownview
        mDropDownMenu.setDropDownMenu(mHeaders, mPopupViews, contentView);

        setFilterState();
        setHeadersListener();
        setContentListener();
    }

    private void setContentListener() {
        mRefresh.setMode(PtrFrameLayout.Mode.REFRESH);
        setLoadViewState(HnLoadingLayout.Loading, mLoadLayout);
        mRefresh.setPtrHandler(new PtrDefaultHandler() {
            @Override
            public void onRefreshBegin(PtrFrameLayout frame) {
                mPage = 1;
                getInitData();
            }
        });
        mLoadLayout.setOnReloadListener(v -> {
            mPage = 1;
            getInitData();
        });
        mRefresh.setBackgroundColor(ContextCompat.getColor(this, R.color.main_color));
        mRecycler.setHasFixedSize(true);
        mRecycler.addItemDecoration(new HnSpacesItemDecoration(HnDimenUtil.dp2px(this, 6), HnDimenUtil.dp2px(this, 4), false));
        mRecycler.setLayoutManager(new HnLinearLayoutManager(this));
//        mAdapter = new HnSkillCateUserAdapter(mData);


        /**空数据*/
        mEmptyLayout = LayoutInflater.from(this).inflate(R.layout.empty_data_layout, (ViewGroup) mRecycler.getParent(), false);
        HnLoadingLayout mLoadLayout = mEmptyLayout.findViewById(R.id.mLoading);
        mLoadLayout.setEmptyText(HnUiUtils.getString(R.string.now_no_data));
        mLoadLayout.setStatus(HnLoadingLayout.Empty);

        mRecycler.setAdapter(mAdapter);
        mAdapter.getLoadMoreModule().setLoadMoreView(new CustomLoadMoreView());
        mAdapter.getLoadMoreModule().setPreLoadNumber(6);
        mAdapter.getLoadMoreModule().setOnLoadMoreListener(() -> {
            mPage += 1;
            getInitData();
        });
        mAdapter.setOnItemClickListener((adapter, view, position) -> {
            if (position >= mData.size()||position<0) return;
            HnSkillUserCenterActivity.luncher(
                    HnSkillUserFilterActivity.this,
                    mData.get(position).getUser_id(),
                    mData.get(position).getTechnician_id(),
                    mData.get(position).getSkill_name()
            );

        });

    }

    private void setHeadersListener() {
        mCompositeAdapter.setOnItemClickListener(new OnItemClickListener() {
            @Override
            public void onItemClick(int position) {
                if (position >= mCompositeData.size()||position<0) return;
                mCompositeSelectPos = position;
                mCompositeAdapter.notifyDataSetChanged();
                mDropDownMenu.setTabText(position == 0 ? mHeaders.get(0) : mCompositeData.get(position).getName());
                mDropDownMenu.closeMenu();

                mPage=1;
                getInitData();
            }
        });
        mSexAdapter.setOnItemClickListener(new OnItemClickListener() {
            @Override
            public void onItemClick(int position) {
                if (position >= mSexData.size()||position<0) return;
                mSexSelectPos = position;
                mSexAdapter.notifyDataSetChanged();
                mDropDownMenu.setTabText(position == 0 ? mHeaders.get(1) : mSexData.get(position).getName());
                mDropDownMenu.closeMenu();

                mPage=1;
                getInitData();
            }
        });

        mPriceAdapter.setOnItemClickListener(new OnItemClickListener() {
            @Override
            public void onItemClick(int position) {
                if (position >= mPriceData.size()||position<0) return;
                if(mPriceSelectPos==position){
                    mPriceSelectPos=-1;
                }else {
                    mPriceSelectPos = position;
                }
                mPriceAdapter.notifyDataSetChanged();

            }
        });
        mTvOnline.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (!mOnlineSelect) {
                    mOnlineSelect = true;
                    mTvOnline.setTextColor(ContextCompat.getColor(HnSkillUserFilterActivity.this, R.color.comm_text_color_main));
                    mTvOnline.setSolid(0x33CC96FF);
                } else {
                    mOnlineSelect = false;
                    mTvOnline.setTextColor(ContextCompat.getColor(HnSkillUserFilterActivity.this, R.color.comm_text_color_black_hs));
                    mTvOnline.setSolid(0xffeeeeee);
                }
            }
        });


        mTvReset.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                mOnlineSelect = false;
                mCompositeSelectPos = 0;
                mSexSelectPos = 0;
                mPriceSelectPos = -1;
                if (mPriceAdapter != null) mPriceAdapter.notifyDataSetChanged();
                if (mCompositeAdapter != null) mCompositeAdapter.notifyDataSetChanged();
                if (mSexAdapter != null) mSexAdapter.notifyDataSetChanged();
                mDropDownMenu.setTabText(mCompositeData.get(0).getName(),1);
                mDropDownMenu.setTabText(mSexData.get(0).getName(),4);
                mDropDownMenu.closeMenu();
                setFilterState();

                mPage = 1;
                getInitData();
            }
        });
        mTvSure.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                mDropDownMenu.closeMenu();
                mPage = 1;
                getInitData();
            }
        });
    }

    private void setFilterState() {


        if (mOnlineSelect) {
            mTvOnline.setTextColor(ContextCompat.getColor(HnSkillUserFilterActivity.this, R.color.comm_text_color_main));
            mTvOnline.setSolid(0x33CC96FF);
        } else {
            mTvOnline.setTextColor(ContextCompat.getColor(HnSkillUserFilterActivity.this, R.color.comm_text_color_black_hs));
            mTvOnline.setSolid(0xffeeeeee);
        }
    }

    @Override
    public void getInitData() {
        if (mSkillBiz == null) return;
        if(mCompositeSelectPos>=mCompositeData.size())mCompositeSelectPos=0;
        if(mSexSelectPos>=mSexData.size())mSexSelectPos=0;
        if (mPriceSelectPos == -1 || mPriceSelectPos >= mPriceData.size()) {
            mSkillBiz.getSkillUserList(mCateId, mPage,
                    mCompositeData.get(mCompositeSelectPos).getId(),
                    mSexData.get(mSexSelectPos).getId(),
                    mOnlineSelect ? "Y" : "N",
                    -1,
                    -1,"Y");
        } else {
            mSkillBiz.getSkillUserList(mCateId, mPage,
                    mCompositeData.get(mCompositeSelectPos).getId(),
                    mSexData.get(mSexSelectPos).getId(),
                    mOnlineSelect ? "Y" : "N",
                    mPriceData.get(mPriceSelectPos).getMin(),
                    mPriceData.get(mPriceSelectPos).getMax(),"Y");
        }
    }

    @Override
    public void onBackPressed() {
        //退出activity前关闭菜单
        if (mDropDownMenu.isShowing()) {
            mDropDownMenu.closeMenu();
        } else {
            super.onBackPressed();
        }
    }

    @Override
    public void requesting() {

    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (isFinishing() || mSkillBiz == null) return;
        if (mSkillBiz.SkillUserList.equals(type)) {
            refreshFinish();
            HnSkillUserListModel model = (HnSkillUserListModel) obj;
            if (model == null || model.getD() == null || model.getD().getList() == null) {

            } else {
                if (mPage == 1) mData.clear();
                mData.addAll(model.getD().getList());
                mAdapter.notifyDataSetChanged();
            }
            showEmptyView();
            HnUiUtils.setRefreshMode(mAdapter, mPage, 20, mData.size());
        } else if (mSkillBiz.SkillUserListFilter.equals(type)) {
            HnSkillFilterModel model = (HnSkillFilterModel) obj;
            mPriceData.clear();
            if (model.getD() == null || model.getD().getPrice() == null || model.getD().getPrice().size() == 0) {
                mPriceData.add(new HnSkillFilterModel.DBean.PriceBean(6, 10));
                mPriceData.add(new HnSkillFilterModel.DBean.PriceBean(11, 15));
                mPriceData.add(new HnSkillFilterModel.DBean.PriceBean(16, 20));
                mPriceData.add(new HnSkillFilterModel.DBean.PriceBean(20, 0));
            } else {
                mPriceData.addAll(model.getD().getPrice());
            }
            if (mPriceAdapter != null) mAdapter.notifyDataSetChanged();
        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (isFinishing() || mSkillBiz == null) return;
        if (mSkillBiz.SkillUserList.equals(type)) {
            refreshFinish();
            showEmptyView();
            HnUiUtils.setRefreshMode(mAdapter, mPage, 20, mData.size());
        }
    }

    protected void refreshFinish() {
        if (mRefresh != null) mRefresh.refreshComplete();
    }

    /**
     * 没有直播列表数据时调用
     */
    public synchronized void showEmptyView() {
        setLoadViewState(HnLoadingLayout.Success, mLoadLayout);
        if (mData == null || mData.size() < 1) {
            if (mAdapter != null && mEmptyLayout != null) {
                if ((ViewGroup) (mEmptyLayout.getParent()) != null)
                    ((ViewGroup) (mEmptyLayout.getParent())).removeView(mEmptyLayout);
                mAdapter.setEmptyView(mEmptyLayout);
            }
        }
        setNetwork(mLoadLayout);

    }

    @Override
    protected void onPause() {
        super.onPause();
        MediaManager.pause();
        HnLogUtils.logMediaPlayRelease(getClass().getSimpleName());
        MediaManager.release();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        MediaManager.pause();
        HnLogUtils.logMediaPlayRelease(getClass().getSimpleName());
        MediaManager.release();
    }
}
