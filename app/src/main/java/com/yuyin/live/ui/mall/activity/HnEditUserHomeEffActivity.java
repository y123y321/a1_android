package com.yuyin.live.ui.mall.activity;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.svga.SVGAUtilKt;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.view.CustomLoadMoreView;
import com.opensource.svgaplayer.SVGAImageView;
import com.opensource.svgaplayer.SVGAVideoEntity;
import com.reslibrarytwo.model.HnMallListModel;
import com.reslibrarytwo.model.HnMyDressUpModel;
import com.yuyin.live.R;
import com.yuyin.live.ui.mall.adapter.HnMallPersonalityTireMoreAdapter;
import com.yuyin.live.biz.HnMallBiz;
import com.yuyin.live.ui.mall.dialog.HnPersonalityHomeEffDialog;
import com.yuyin.live.ui.mall.fragment.HnPersonalityTireFragment;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/**
 * 用户座驾
 */

@SuppressLint("Registered")
public class HnEditUserHomeEffActivity extends BaseActivity implements BaseRequestStateListener {
    @BindView(R.id.mRecycler)
    RecyclerView mRecycler;
    @BindView(R.id.mSVGAImage)
    SVGAImageView mSVGAImage;
    @BindView(R.id.mRlHint)
    TextView mRlHint;

    private HnMallBiz mUserBiz;


    private int mPage = 1;
    private View mEmptyLayout;
    private List<HnMallListModel.DBean.ListBean> mData = new ArrayList<>();
    private HnMallPersonalityTireMoreAdapter mAdapter;
    private HnMyDressUpModel.DBean.UserAvatarFrameBean mHomeEffBean;

    public static void luncher(Activity activity) {
        activity.startActivity(new Intent(activity, HnEditUserHomeEffActivity.class));
    }

    @Override
    public int getContentViewId() {
        return R.layout.activity_edit_user_mount;
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {
        setShowBack(true);
        setTitle(R.string.user_home_effects);
        setShowSubTitle(true);
        mUserBiz = new HnMallBiz(this);
        mUserBiz.setListener(this);
        mSubtitle.setText(R.string.cancel_enter_room_effect);
        mSubtitle.setOnClickListener(view -> {
            if (mHomeEffBean == null || "0".equals(mHomeEffBean.getOrnament_id())) {
                HnToastUtils.showToastShort("未选择特效");
                return;
            }
            mUserBiz.editUserHomeEff("0");
        });
        initAdapter();
        mRlHint.setText("我的特效");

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
            HnPersonalityHomeEffDialog.getInstance(mData.get(position), false).setOnDialogCLickListener(() -> {
                if ("Y".equals(mData.get(position).getExpire_flg())) {
                    mPage = 1;
                    getInitData();
                } else {
                    if (mHomeEffBean == null)
                        mHomeEffBean = new HnMyDressUpModel.DBean.UserAvatarFrameBean();
                    mHomeEffBean.setOrnament_id(mData.get(position).getOrnament_id());
                    mHomeEffBean.setOrnament_name(mData.get(position).getOrnament_name());
                    mHomeEffBean.setOrnament_static_img(mData.get(position).getOrnament_static_img());
                    mHomeEffBean.setOrnament_source(mData.get(position).getOrnament_source());
                    mHomeEffBean.setOrnament_expire_time(mData.get(position).getOrnament_effective_day());
                    mHomeEffBean.setShow_time(mData.get(position).getShow_time());

                    updateEff();
                }
            }).show(getFragmentManager(), "personalityHomeEff");


        });
    }

    @Override
    public void getInitData() {

        mUserBiz.getMyMallList(HnPersonalityTireFragment.PersonalityHome, mPage);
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
            mHomeEffBean = model.getD().getUser_profile_effects();
            if (mPage == 1) {
                updateEff();
                if (mHomeEffBean != null && !"0".equals(mHomeEffBean.getOrnament_id()) && mData.size() > 0) {
                    if (mAdapter != null) mAdapter.setSelectItem(mData.get(0).getOrnament_id());
                }
            }
        } else if (mUserBiz.MallEditUserHomeEff.equals(type)) {
            if ("0".equals(response)) {
                mHomeEffBean.setOrnament_id("0");
                updateEff();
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

    private void updateEff() {
        if (mSVGAImage == null) return;
        if (mHomeEffBean == null || "0".equals(mHomeEffBean.getOrnament_id()) || TextUtils.isEmpty(mHomeEffBean.getOrnament_source())) {
            mSVGAImage.stopAnimation();
            mSVGAImage.setVisibility(View.GONE);

        } else {
            mSVGAImage.setVisibility(View.VISIBLE);
            try {
                SVGAUtilKt.loadSVGAFromUrl(mSVGAImage, mHomeEffBean.getOrnament_source(), new Function1<SVGAVideoEntity, Unit>() {
                    @Override
                    public Unit invoke(SVGAVideoEntity videoItem) {
                        if (mSVGAImage != null) {
                            mSVGAImage.setVideoItem(videoItem);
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
 

}
