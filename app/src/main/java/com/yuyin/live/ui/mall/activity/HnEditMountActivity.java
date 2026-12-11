package com.yuyin.live.ui.mall.activity;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.svga.SVGAUtilKt;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.view.CustomLoadMoreView;
import com.opensource.svgaplayer.SVGADrawable;
import com.opensource.svgaplayer.SVGADynamicEntity;
import com.opensource.svgaplayer.SVGAImageView;
import com.opensource.svgaplayer.SVGAVideoEntity;
import com.reslibrarytwo.model.HnMallListModel;
import com.reslibrarytwo.model.HnMyDressUpModel;
import com.yuyin.live.R;
import com.yuyin.live.ui.mall.adapter.HnMallPersonalityTireMoreAdapter;
import com.yuyin.live.biz.HnMallBiz;
import com.yuyin.live.ui.mall.dialog.HnPersonalityMountDialog;
import com.yuyin.live.ui.mall.fragment.HnPersonalityTireFragment;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/**
 * 用户座驾
 */

public class HnEditMountActivity extends BaseActivity implements BaseRequestStateListener {
    @BindView(R.id.mRecycler)
    RecyclerView mRecycler;
    @BindView(R.id.mSVGAImage)
    SVGAImageView mSVGAImage;

    private HnMallBiz mUserBiz;

    private boolean mInRoom;

    private int mPage = 1;
    private View mEmptyLayout;
    private List<HnMallListModel.DBean.ListBean> mData = new ArrayList<>();
    private HnMallPersonalityTireMoreAdapter mAdapter;
    private HnMyDressUpModel.DBean.UserAvatarFrameBean mMountBean;

    public static void luncher(Activity activity, boolean inRoom) {
        activity.startActivity(new Intent(activity, HnEditMountActivity.class).putExtra("inRoom", inRoom));
    }

    @Override
    public int getContentViewId() {
        return R.layout.activity_edit_user_mount;
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {
        setShowBack(true);
        setTitle(R.string.mount);
        setShowSubTitle(true);
        mInRoom = getIntent().getBooleanExtra("inRoom", false);
        mUserBiz = new HnMallBiz(this);
        mUserBiz.setListener(this);
        mSubtitle.setText(R.string.cancel_mount);
        mSubtitle.setOnClickListener(view -> {
            if (mMountBean == null || "0".equals(mMountBean.getOrnament_id())) {
                HnToastUtils.showToastShort("未选择座驾");
                return;
            }
            mUserBiz.editUserMount("0");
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
            HnPersonalityMountDialog.getInstance(mData.get(position), false).setOnDialogCLickListener(() -> {
                if ("Y".equals(mData.get(position).getExpire_flg())) {
                    mPage = 1;
                    getInitData();
                } else {
                    if (mMountBean == null)
                        mMountBean = new HnMyDressUpModel.DBean.UserAvatarFrameBean();
                    mMountBean.setOrnament_id(mData.get(position).getOrnament_id());
                    mMountBean.setOrnament_name(mData.get(position).getOrnament_name());
                    mMountBean.setOrnament_static_img(mData.get(position).getOrnament_static_img());
                    mMountBean.setOrnament_source(mData.get(position).getOrnament_source());
                    mMountBean.setOrnament_expire_time(mData.get(position).getOrnament_effective_day());
                    mMountBean.setShow_time(mData.get(position).getShow_time());

                    updataMount();
                }
            }).show(getFragmentManager(), "personalityMount");
        });
    }

    @Override
    public void getInitData() {

        mUserBiz.getMyMallList(HnPersonalityTireFragment.PersonalityMount, mPage);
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
            mMountBean = model.getD().getUser_mount();
            if (mPage == 1) {
                updataMount();
                if (mMountBean != null && !"0".equals(mMountBean.getOrnament_id()) && mData.size() > 0) {
                    if (mAdapter != null) mAdapter.setSelectItem(mData.get(0).getOrnament_id());
                }
            }
        } else if (mUserBiz.MallEditUserMount.equals(type)) {
            if ("0".equals(response)) {
                mMountBean.setOrnament_id("0");

                updataMount();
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

    private void updataMount() {
        if (mSVGAImage == null) return;
        if (mMountBean == null || "0".equals(mMountBean.getOrnament_id()) || TextUtils.isEmpty(mMountBean.getOrnament_source())) {
            mSVGAImage.stopAnimation();
            mSVGAImage.setVisibility(View.GONE);

        } else {
            mSVGAImage.setVisibility(View.VISIBLE);
            try {
                SVGAUtilKt.loadSVGAFromUrl(mSVGAImage, mMountBean.getOrnament_source(), new Function1<SVGAVideoEntity, Unit>() {
                    @Override
                    public Unit invoke(SVGAVideoEntity videoItem) {
                        if (!TextUtils.isEmpty(mMountBean.getOrnament_name())) {
                            if (mMountBean.getOrnament_name().contains("骑士")) {
                                SVGADynamicEntity dynamicEntity = new SVGADynamicEntity();
                                dynamicEntity.setHidden(true, "psd_1248");
                                SVGADrawable drawable = new SVGADrawable(videoItem, dynamicEntity);
                                mSVGAImage.setImageDrawable(drawable);
                            } else if (mMountBean.getOrnament_name().contains("男爵")) {
                                SVGADynamicEntity dynamicEntity = new SVGADynamicEntity();
                                dynamicEntity.setHidden(true, "psd_17");
                                SVGADrawable drawable = new SVGADrawable(videoItem, dynamicEntity);
                                mSVGAImage.setImageDrawable(drawable);
                            } else if (mMountBean.getOrnament_name().contains("子爵")) {
                                SVGADynamicEntity dynamicEntity = new SVGADynamicEntity();
                                dynamicEntity.setHidden(true, "psd_1319");
                                SVGADrawable drawable = new SVGADrawable(videoItem, dynamicEntity);
                                mSVGAImage.setImageDrawable(drawable);
                            } else if (mMountBean.getOrnament_name().contains("伯爵")) {
                                SVGADynamicEntity dynamicEntity = new SVGADynamicEntity();
                                dynamicEntity.setHidden(true, "psd_1602");
                                SVGADrawable drawable = new SVGADrawable(videoItem, dynamicEntity);
                                mSVGAImage.setImageDrawable(drawable);
                            } else if (mMountBean.getOrnament_name().contains("侯爵")) {
                                SVGADynamicEntity dynamicEntity = new SVGADynamicEntity();
                                dynamicEntity.setHidden(true, "psd_1857");
                                SVGADrawable drawable = new SVGADrawable(videoItem, dynamicEntity);
                                mSVGAImage.setImageDrawable(drawable);
                            } else if (mMountBean.getOrnament_name().contains("公爵")) {
                                SVGADynamicEntity dynamicEntity = new SVGADynamicEntity();
                                dynamicEntity.setHidden(true, "psd_2003");
                                SVGADrawable drawable = new SVGADrawable(videoItem, dynamicEntity);
                                mSVGAImage.setImageDrawable(drawable);
                            } else if (mMountBean.getOrnament_name().contains("君王")) {
                                SVGADynamicEntity dynamicEntity = new SVGADynamicEntity();
                                dynamicEntity.setHidden(true, "psd_2277");
                                SVGADrawable drawable = new SVGADrawable(videoItem, dynamicEntity);
                                mSVGAImage.setImageDrawable(drawable);
                            } else {
                                if (mSVGAImage != null) mSVGAImage.setVideoItem(videoItem);
                            }
                        } else {
                            if (mSVGAImage != null) mSVGAImage.setVideoItem(videoItem);
                        }
                        if (mSVGAImage != null) {
                            mSVGAImage.stepToFrame(0, true);
                        }
                        return null;
                    }
                }, () -> null);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
    private void setText(SVGADynamicEntity dynamicEntity,String name,String giftName,String key){
        StringBuilder spannableStringBuilder = new StringBuilder(giftName+" "+name+"来了      ");
        TextPaint textPaint = new TextPaint();
        textPaint.setColor(Color.WHITE);
        textPaint.setTextSize(22);
//        textPaint.setShadowLayer(3, 2, 2, 0xff000000);
        dynamicEntity.setDynamicText(new StaticLayout(
                spannableStringBuilder,
                0,
                spannableStringBuilder.length(),
                textPaint,
                0,
                Layout.Alignment.ALIGN_NORMAL,
                1.0f,
                0.0f,
                false
        ), key);
    }

}
