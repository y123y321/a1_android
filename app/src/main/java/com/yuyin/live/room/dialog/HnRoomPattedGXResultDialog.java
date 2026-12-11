package com.yuyin.live.room.dialog;

import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.request.target.SimpleTarget;
import com.bumptech.glide.request.transition.Transition;
import com.hn.library.base.adapter.BaseViewHolder;
import com.hn.library.base.adapter.CommRecyclerAdapter;
import com.hn.library.config.NetConstant;
import com.hn.library.dialog.TxBaseDialogBuilder;
import com.hn.library.dialog.TxBaseDialogFragment;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.fresco.FrescoImageView;
import com.hn.library.recycler.HnGridLayoutManager;
import com.hn.library.svga.SVGAUtilKt;
import com.hn.library.utils.HnDimenUtil;
import com.opensource.svgaplayer.SVGADrawable;
import com.opensource.svgaplayer.SVGADynamicEntity;
import com.opensource.svgaplayer.SVGAImageView;
import com.opensource.svgaplayer.SVGAVideoEntity;
import com.yuyin.live.R;
import com.yuyin.live.room.model.HnRoomPattedGxResultModel;
import com.yuyin.live.utils.HnBitmapUtil;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import butterknife.BindView;
import butterknife.OnClick;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;


public class HnRoomPattedGXResultDialog extends TxBaseDialogFragment {


    @BindView(R.id.mTvHint)
    TextView mTvHint;
    @BindView(R.id.mTvUserName1)
    TextView mTvUserName1;
    @BindView(R.id.mTvUserName2)
    TextView mTvUserName2;
    @BindView(R.id.mSVGATitle)
    SVGAImageView mSVGATitle;
    @BindView(R.id.mSVGAHead)
    SVGAImageView mSVGAHead;
    private HnRoomPattedGxResultModel.Dbean mBean;

    public static HnRoomPattedGXResultDialog newInstance(HnRoomPattedGxResultModel.Dbean bean) {
        Bundle bundle = new Bundle();
        bundle.putParcelable("bean", bean);
        HnRoomPattedGXResultDialog dialog = new HnRoomPattedGXResultDialog();
        dialog.setArguments(bundle);
        return dialog;
    }


    @Override
    public int getContentView() {
        return R.layout.dialog_room_patted_gx_result;
    }

    @Override
    public TxBaseDialogBuilder getDialogBuilder() {
        return new TxBaseDialogBuilder()
                .setStyleId(R.style.PXCenterDialog)
                .setGravity(Gravity.CENTER)
                .setHeight(PARAMS_WrapContent)
                .setWidth(HnDimenUtil.dp2px(getContext(), 280))
                ;
    }

    @Override
    public void initView(View view) {


    }
    private Bitmap mLeftBitmap, mRightBitmap;
    @Override
    public void initData() {
        mBean = getArguments().getParcelable("bean");
        if (mBean == null || mBean.getUsers() == null || mBean.getUsers().size() < 2) {
            mSVGAHead.setVisibility(View.GONE);
            SVGAUtilKt.loadSVGAFromAssets(mSVGATitle, "svga_patted_fail.svga", new Function1<SVGAVideoEntity, Unit>() {
                @Override
                public Unit invoke(SVGAVideoEntity videoItem) {
                    if (mSVGATitle != null) {
                        mSVGATitle.setVideoItem(videoItem);
                        mSVGATitle.startAnimation();
                    }
                    return null;
                }
            }, () -> null);
            mTvHint.setText("本场没有拍成关系的用户");
            return;
        }
        mTvHint.setText(String.format("拍成【%1s】的关系%2s天", mBean.getRelationship_info().getRelation_name(), mBean.getRelationship_info().getAdd_days()));
        mTvUserName1.setText(mBean.getUsers().get(0).getNickname());
        mTvUserName2.setText(mBean.getUsers().get(1).getNickname());
        SVGAUtilKt.loadSVGAFromAssets(mSVGATitle, "svga_patted_success.svga", new Function1<SVGAVideoEntity, Unit>() {
            @Override
            public Unit invoke(SVGAVideoEntity videoItem) {
                if (mSVGATitle != null) {
                    mSVGATitle.setVideoItem(videoItem);
                    mSVGATitle.startAnimation();
                }
                return null;
            }
        }, () -> null);

        Glide.with(requireContext())
                .asBitmap()
                .load(NetConstant.setImageUriMin(mBean.getUsers().get(0).getAvatar()))
                .diskCacheStrategy(DiskCacheStrategy.ALL)
                .centerCrop()
                .override(300, 300)
                .into(new SimpleTarget<Bitmap>() {
                    @Override
                    public void onResourceReady(@NonNull Bitmap resource, @Nullable Transition<? super Bitmap> transition) {
                        if (getActivity() == null) return;
                        Glide.with(requireContext())
                                .asBitmap()
                                .load(NetConstant.setImageUriMin(mBean.getUsers().get(1).getAvatar()))
                                .diskCacheStrategy(DiskCacheStrategy.ALL)
                                .centerCrop()
                                .override(300, 300)
                                .into(new SimpleTarget<Bitmap>() {
                                    @Override
                                    public void onResourceReady(@NonNull Bitmap resource2, @Nullable Transition<? super Bitmap> transition) {
                                        if (getActivity() == null) return;
                                        try {
                                            SVGAUtilKt.loadSVGAFromAssets(mSVGAHead, "svga_patted_head.svga", new Function1<SVGAVideoEntity, Unit>() {
                                                @Override
                                                public Unit invoke(SVGAVideoEntity videoItem) {
                                                    if (mSVGAHead != null) {
                                                        mLeftBitmap = HnBitmapUtil.getCirleBitmap(resource);
                                                        mRightBitmap = HnBitmapUtil.getCirleBitmap(resource2);
                                                        SVGADynamicEntity dynamicEntity = new SVGADynamicEntity();
                                                        dynamicEntity.setDynamicImage(mLeftBitmap, "psd_28"); // Here is the KEY implementation.
                                                        dynamicEntity.setDynamicImage(mRightBitmap, "psd_30"); // Here is the KEY implementation.


                                                        SVGADrawable drawable = new SVGADrawable(videoItem, dynamicEntity);
                                                        mSVGAHead.setImageDrawable(drawable);
                                                        mSVGAHead.startAnimation();
                                                    }
                                                    return null;
                                                }
                                            }, () -> null);
                                        } catch (Exception e) {

                                        }
                                    }
                                });


                    }
                });

    }

    @Override
    public void onDismiss(@NonNull DialogInterface dialog) {
        super.onDismiss(dialog);
        if (mLeftBitmap != null && !mLeftBitmap.isRecycled()) {
            mLeftBitmap.recycle();
        }
        if (mRightBitmap != null && !mRightBitmap.isRecycled()) {
            mRightBitmap.recycle();
        }
    }
}
