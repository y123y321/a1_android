package com.yuyin.live.ui.mall.activity;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.NinePatch;
import android.graphics.Rect;
import android.graphics.drawable.NinePatchDrawable;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;

import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.request.target.SimpleTarget;
import com.bumptech.glide.request.transition.Transition;
import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.fresco.FrescoImageView;
import com.hn.library.glide.GlideUtil;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.view.CustomLoadMoreView;
import com.rance.chatui.util.ChatUiUtils;
import com.reslibrarytwo.model.HnMallListModel;
import com.reslibrarytwo.model.HnMyDressUpModel;
import com.yuyin.live.R;
import com.yuyin.live.ui.mall.adapter.HnMallPersonalityTireMoreAdapter;
import com.yuyin.live.biz.HnMallBiz;
import com.yuyin.live.ui.mall.dialog.HnPersonalityBubbleDialog;
import com.yuyin.live.ui.mall.fragment.HnPersonalityTireFragment;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;

/**
 * 用户气泡
 */

public class HnEditBubbleActivity extends BaseActivity implements BaseRequestStateListener {
    @BindView(R.id.mRecycler)
    RecyclerView mRecycler;
    @BindView(R.id.mTvState)
    TextView mTvState;
    @BindView(R.id.mTvContent)
    TextView mTvContent;
    @BindView(R.id.mFlContent)
    FrameLayout mFlContent;
    @BindView(R.id.mIvLeftTop)
    FrescoImageView mIvLeftTop;
    @BindView(R.id.mIvRightTop)
    FrescoImageView mIvRightTop;
    @BindView(R.id.mIvLeftBottom)
    FrescoImageView mIvLeftBottom;
    @BindView(R.id.mIvRightBottom)
    FrescoImageView mIvRightBottom;
    @BindView(R.id.mIvBigLeftBottom)
    FrescoImageView mIvBigLeftBottom;
    @BindView(R.id.mIvBigRightBottom)
    FrescoImageView mIvBigRightBottom;

    private HnMallBiz mUserBiz;

    private boolean mInRoom;

    private int mPage = 1;
    private View mEmptyLayout;
    private List<HnMallListModel.DBean.ListBean> mData = new ArrayList<>();
    private HnMallPersonalityTireMoreAdapter mAdapter;

    private HnMyDressUpModel.DBean.UserAvatarFrameBean mBubbleBean;

    public static void luncher(Activity activity, boolean inRoom) {
        activity.startActivity(new Intent(activity, HnEditBubbleActivity.class).putExtra("inRoom", inRoom));
    }

    @Override
    public int getContentViewId() {
        return R.layout.activity_edit_user_bubble;
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {
        setShowBack(true);
        setTitle(R.string.bubble);
        setShowSubTitle(true);
        mInRoom = getIntent().getBooleanExtra("inRoom", false);
        mUserBiz = new HnMallBiz(this);
        mUserBiz.setListener(this);
        mSubtitle.setText(R.string.cancle_bubble);
        mSubtitle.setOnClickListener(view -> {
            if (mBubbleBean == null || "0".equals(mBubbleBean.getOrnament_id())) {
                HnToastUtils.showToastShort("未选择气泡");
                return;
            }
            mUserBiz.editUserBubble("0");
        });
        initAdapter();


    }

    private void initAdapter() {
        mRecycler.setBackgroundColor(ContextCompat.getColor(this, R.color.main_color));
        mRecycler.setPadding(10, 0, 10, 0);
        mRecycler.setHasFixedSize(true);
        mRecycler.setLayoutManager(new GridLayoutManager(this, 3));
        mAdapter = new HnMallPersonalityTireMoreAdapter(mData, true);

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
            if (position >= mData.size()) return;
            mAdapter.setSelectItem(mData.get(position).getOrnament_id());
            HnPersonalityBubbleDialog.getInstance(mData.get(position), false).setOnDialogCLickListener(() -> {
                if ("Y".equals(mData.get(position).getExpire_flg())) {
                    mPage = 1;
                    getInitData();
                } else {
                    if (mBubbleBean == null)
                        mBubbleBean = new HnMyDressUpModel.DBean.UserAvatarFrameBean();
                    mBubbleBean.setOrnament_id(mData.get(position).getOrnament_id());
                    mBubbleBean.setOrnament_name(mData.get(position).getOrnament_name());
                    mBubbleBean.setOrnament_static_img(mData.get(position).getOrnament_static_img());
                    mBubbleBean.setOrnament_source(mData.get(position).getOrnament_source());
                    mBubbleBean.setOrnament_expire_time(mData.get(position).getOrnament_effective_day());
                    mBubbleBean.setShow_time(mData.get(position).getShow_time());
                    mBubbleBean.setOrnament_9patch(mData.get(position).getOrnament_9patch());
                    mBubbleBean.setBobble_gif_list(mData.get(position).getBobble_gif_list());
                    updataBubble();
                }

            }).show(getFragmentManager(), "personalityBubble");
        });
    }

    @Override
    public void getInitData() {
        mUserBiz.getMyMallList(HnPersonalityTireFragment.PersonalityBubble, mPage);
    }


    @Override
    public void requesting() {

    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (isFinishing() || mUserBiz == null) return;
        done();
        if (mUserBiz.MallMyDressUpList.equals(type)) {
            HnMallListModel model = (HnMallListModel) obj;
            if (model == null || model.getD() == null || model.getD().getList() == null) {
                showEmptyView();
            } else {
                if (mPage == 1) mData.clear();
                mData.addAll(model.getD().getList());
                mAdapter.notifyDataSetChanged();
                showEmptyView();
            }
            HnUiUtils.setRefreshMode(mAdapter, mPage, 20, mData.size());

            mBubbleBean = model.getD().getUser_bubble();
            if (mPage == 1) {
                updataBubble();
                if (mBubbleBean != null && !"0".equals(mBubbleBean.getOrnament_id()) && mData.size() > 0) {
                    if (mAdapter != null) mAdapter.setSelectItem(mData.get(0).getOrnament_id());
                }
            }
        } else if (mUserBiz.MallEditUserBubble.equals(type)) {
            if ("0".equals(response)) {
                mBubbleBean.setOrnament_id("0");
                updataBubble();
                mAdapter.setSelectItem("-1");
            }
        }
    }


    @Override
    public void requestFail(String type, int code, String msg) {
        if (isFinishing() || mUserBiz == null) return;
        done();
        if (mUserBiz.MallMyDressUpList.equals(type)) {
            showEmptyView();
            HnUiUtils.setRefreshMode(mAdapter, mPage, 20, mData.size());
        } else {
            HnToastUtils.showToastShort(msg);
        }
    }

    /**
     * 没有直播列表数据时调用
     */
    public synchronized void showEmptyView() {
        if (mData == null || mData.size() < 1) {
            if (mAdapter != null && mEmptyLayout != null) {
                if ((ViewGroup) (mEmptyLayout.getParent()) != null)
                    ((ViewGroup) (mEmptyLayout.getParent())).removeView(mEmptyLayout);
                mAdapter.setEmptyView(mEmptyLayout);
            }
        }
    }

    private void updataBubble() {
        if (mFlContent == null) return;
        if (mBubbleBean == null || "0".equals(mBubbleBean.getOrnament_id()) || TextUtils.isEmpty(mBubbleBean.getOrnament_9patch())) {
            ChatUiUtils.setBubbleGif(null, mIvLeftTop, mIvLeftBottom, mIvRightTop, mIvRightBottom, mIvBigLeftBottom, mIvBigRightBottom);
        } else {
            Glide.with(this)
                    .asBitmap()
                    .load(mBubbleBean.getOrnament_9patch())//签到整体 背景
                    .diskCacheStrategy(DiskCacheStrategy.RESOURCE)
                    .into(new SimpleTarget<Bitmap>() {
                        @Override
                        public void onResourceReady(@NonNull Bitmap resource, @Nullable Transition<? super Bitmap> transition) {
                            if (NinePatch.isNinePatchChunk(resource.getNinePatchChunk())) {
                                NinePatchDrawable drawable = new NinePatchDrawable(resource, resource.getNinePatchChunk(), new Rect(), null);
                                mTvContent.setBackground(drawable);    //设置背景
                            }else {
                                NinePatchDrawable drawable = new NinePatchDrawable(resource, GlideUtil.createNinePic(resource.getWidth(),resource.getHeight()), new Rect(), null);
                                mTvContent.setBackground(drawable);    //设置背景
                            }
                        }
            });
            ChatUiUtils.setBubbleGif(mBubbleBean.getBobble_gif_list(), mIvLeftTop, mIvLeftBottom, mIvRightTop, mIvRightBottom, mIvBigLeftBottom, mIvBigRightBottom);
            mFlContent.setVisibility(View.VISIBLE);

        }
    }

}
