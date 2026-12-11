package com.yuyin.live.ui.mall.activity;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.request.target.SimpleTarget;
import com.bumptech.glide.request.transition.Transition;
import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.config.NetConstant;
import com.hn.library.control.HnUserControl;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.recycler.HnLinearLayoutManager;
import com.hn.library.svga.SVGAUtilKt;
import com.hn.library.utils.HnLevelUtil;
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
import com.yuyin.live.ui.mall.adapter.HnMallEnterRoomEffectAdapter;
import com.yuyin.live.biz.HnMallBiz;
import com.yuyin.live.ui.mall.dialog.HnPersonalityEnterRoomDialog;
import com.yuyin.live.ui.mall.fragment.HnPersonalityTireFragment;
import com.yuyin.live.room.manager.TtEnterRoomManager;
import com.yuyin.live.utils.HnBitmapUtil;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/**
 * 用户入场动销
 */

public class HnEditEnterEffectActivity extends BaseActivity implements BaseRequestStateListener {
    @BindView(R.id.mRecycler)
    RecyclerView mRecycler;
    @BindView(R.id.mSVGAImage)
    SVGAImageView mSVGAImage;

    private HnMallBiz mUserBiz;

    private boolean mInRoom;
    private Bitmap mBitmap;

    private int mPage = 1;
    private View mEmptyLayout;
    private List<HnMallListModel.DBean.ListBean> mData = new ArrayList<>();
    private HnMallEnterRoomEffectAdapter mAdapter;
    private HnMyDressUpModel.DBean.UserAvatarFrameBean mMountBean;

    public static void luncher(Activity activity, boolean inRoom) {
        activity.startActivity(new Intent(activity, HnEditEnterEffectActivity.class).putExtra("inRoom", inRoom));
    }

    @Override
    public int getContentViewId() {
        return R.layout.activity_edit_user_enter_effect;
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {
        setShowBack(true);
        setTitle(R.string.enter_room_effect);
        setShowSubTitle(true);
        mInRoom = getIntent().getBooleanExtra("inRoom", false);
        mUserBiz = new HnMallBiz(this);
        mUserBiz.setListener(this);
        mSubtitle.setText(R.string.cancel_enter_room_effect);
        mSubtitle.setOnClickListener(view -> {
            if (mMountBean == null || "0".equals(mMountBean.getOrnament_id())) {
                HnToastUtils.showToastShort("未选择特效");
                return;
            }
            mUserBiz.editUserEntranceEffects("0");
        });
        initAdapter();


    }

    private void initAdapter() {
        mRecycler.setBackgroundColor(ContextCompat.getColor(this, R.color.main_color));
        mRecycler.setPadding(10, 0, 10, 0);
        mRecycler.setHasFixedSize(true);
        mRecycler.setLayoutManager(new HnLinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
        mAdapter = new HnMallEnterRoomEffectAdapter(mData, true);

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
            HnPersonalityEnterRoomDialog.getInstance(mData.get(position), false).setOnDialogCLickListener(() -> {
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

        mUserBiz.getMyMallList(HnPersonalityTireFragment.PersonalityEntranceEffects, mPage);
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
            mMountBean = model.getD().getUser_entrance_effects();
            if (mPage == 1) {
                updataMount();
                if (mMountBean != null && !"0".equals(mMountBean.getOrnament_id()) && mData.size() > 0) {
                    if (mAdapter != null) mAdapter.setSelectItem(mData.get(0).getOrnament_id());
                }
            }
        } else if (mUserBiz.MallEditUserEntranceEffects.equals(type)) {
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
        if(mSVGAImage.isAnimating()){
            mSVGAImage.stopAnimation();
            mSVGAImage.clearAnimation();
        }
        mSVGAImage.setVisibility(View.VISIBLE);
        if (mMountBean == null || "0".equals(mMountBean.getOrnament_id()) || TextUtils.isEmpty(mMountBean.getOrnament_source())) {
            try {
                Glide.with(this)
                        .asBitmap()
                        .load(NetConstant.setImageUriMin(HnUserControl.getInstance().getUserAvatar()))
                        .diskCacheStrategy(DiskCacheStrategy.ALL)
                        .centerCrop()
                        .override(50, 50)
                        .into(new SimpleTarget<Bitmap>() {
                            @Override
                            public void onResourceReady(@NonNull Bitmap resource, @Nullable Transition<? super Bitmap> transition) {
                                if (isFinishing()) return;
                                SVGAUtilKt.loadSVGAFromAssets(mSVGAImage, "def_enter_room.svga", new Function1<SVGAVideoEntity, Unit>() {
                                    @Override
                                    @RequiresApi(api = Build.VERSION_CODES.P)
                                    public Unit invoke(SVGAVideoEntity videoItem) {
                                        startAnim(resource, videoItem);
                                        return null;
                                    }
                                }, () -> null);

                            }
                        });

            } catch (Exception e) {
                e.printStackTrace();
            }
        } else {
            Glide.with(this)
                    .asBitmap()
                    .load(NetConstant.setImageUriMin(HnUserControl.getInstance().getUserAvatar()))
                    .diskCacheStrategy(DiskCacheStrategy.ALL)
                    .centerCrop()
                    .override(50, 50)
                    .into(new SimpleTarget<Bitmap>() {
                        @Override
                        public void onResourceReady(@NonNull Bitmap resource, @Nullable Transition<? super Bitmap> transition) {
                            try {
                                if(isFinishing())return;
                                SVGAUtilKt.loadSVGAFromUrl(mSVGAImage, mMountBean.getOrnament_source(), new Function1<SVGAVideoEntity, Unit>() {
                                    @RequiresApi(api = Build.VERSION_CODES.P)
                                    @Override
                                    public Unit invoke(SVGAVideoEntity videoItem) {
                                        startAnim(resource, videoItem);
                                        return null;
                                    }
                                }, () -> null);
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                        }
                    });
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (mSVGAImage != null && mSVGAImage.isAnimating()) {
            mSVGAImage.stopAnimation();
        }
        if (mBitmap != null) {
            mBitmap.recycle();
        }
    }

    @RequiresApi(api = Build.VERSION_CODES.P)
    private void startAnim(Bitmap resource, SVGAVideoEntity videoItem) {
        if (isFinishing()) return;
        if(videoItem==null||resource.isRecycled())return;
        SVGADynamicEntity dynamicEntity = new SVGADynamicEntity();
        mBitmap = HnBitmapUtil.getCirleBitmap(resource);
        dynamicEntity.setDynamicImage(mBitmap, TtEnterRoomManager.SVGA_HEAD); // Here is the KEY implementation.
        dynamicEntity.setDynamicImage(BitmapFactory.decodeResource(getResources(),
                HnLevelUtil.setRichLevel(HnUserControl.getInstance().getUserInfo().getUser_rich_level())), TtEnterRoomManager.SVGA_LV); // Here is the KEY implementation.

        StringBuilder spannableStringBuilder = new StringBuilder(HnUserControl.getInstance().getUserNameMaxLength8() + HnUiUtils.getString(R.string.user_enter_room));
//                                                    spannableStringBuilder.setSpan(new ForegroundColorSpan(Color.YELLOW), 0, 4, Spannable.SPAN_INCLUSIVE_INCLUSIVE);
        TextPaint textPaint = new TextPaint();
        textPaint.setColor(Color.WHITE);
        textPaint.setTextSize(24);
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
        ), TtEnterRoomManager.SVGA_NAME);
        SVGADrawable drawable = new SVGADrawable(videoItem, dynamicEntity);
        mSVGAImage.setImageDrawable(drawable);

        mSVGAImage.stepToFrame(0, true);
    }
}
