package com.yuyin.live.room.dialog;

import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.coorchice.library.SuperTextView;
import com.hn.library.base.adapter.BaseViewHolder;
import com.hn.library.base.adapter.CommRecyclerAdapter;
import com.hn.library.base.adapter.OnItemClickListener;
import com.hn.library.control.HnUserControl;
import com.hn.library.dialog.TxBaseDialogBuilder;
import com.hn.library.dialog.TxBaseDialogFragment;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.fresco.FrescoImageView;
import com.hn.library.recycler.HnGridLayoutManager;
import com.hn.library.utils.HnToastUtils;
import com.yuyin.live.R;
import com.yuyin.live.room.model.HnRoomPattedGxInfoModel;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;
import butterknife.OnClick;


public class HnRoomPattedGXSetDialog extends TxBaseDialogFragment {


    @BindView(R.id.mTvTitle)
    TextView mTvTitle;
    @BindView(R.id.mTvHint)
    TextView mTvHint;
    @BindView(R.id.mViewLine1)
    View mViewLine1;
    @BindView(R.id.mIvHead1)
    FrescoImageView mIvHead1;
    @BindView(R.id.mTvUserName1)
    TextView mTvUserName1;
    @BindView(R.id.mIvHead2)
    FrescoImageView mIvHead2;
    @BindView(R.id.mTvUserName2)
    TextView mTvUserName2;
    @BindView(R.id.mViewLine2)
    View mViewLine2;
    @BindView(R.id.mTvHint2)
    TextView mTvHint2;
    @BindView(R.id.mRecycler)
    RecyclerView mRecycler;
    @BindView(R.id.mTvSure)
    TextView mTvSure;
    @BindView(R.id.mRlHead)
    RelativeLayout mRlHead;

    private String mSeletId = "-2";
    private CommRecyclerAdapter mAdapter;
    private HnRoomPattedGxInfoModel.DBean mBean;
    private String mSetDay = "3", mUserId1, mUserId2;
    private boolean mIsHost = false;
    private List<HnRoomPattedGxInfoModel.DBean.IntimateListBean.CategoryBean> mData = new ArrayList<>();

    public static HnRoomPattedGXSetDialog newInstance(HnRoomPattedGxInfoModel.DBean bean, boolean isHost) {
        Bundle bundle = new Bundle();
        bundle.putParcelable("bean", bean);
        bundle.putBoolean("isHost", isHost);
        HnRoomPattedGXSetDialog dialog = new HnRoomPattedGXSetDialog();
        dialog.setArguments(bundle);
        return dialog;
    }

    @Override
    public int getContentView() {
        return R.layout.dialog_room_patted_gx_set;
    }

    @Override
    public TxBaseDialogBuilder getDialogBuilder() {
        return new TxBaseDialogBuilder()
                .setStyleId(R.style.PXCenterDialog)
                .setGravity(Gravity.CENTER)
                .setHeight(PARAMS_WrapContent)
                .setWidth(80)
                ;
    }

    @Override
    public void initView(View view) {

        mAdapter = new CommRecyclerAdapter() {
            @Override
            protected void onBindView(BaseViewHolder holder, int position) {
                SuperTextView mTvGx = holder.getView(R.id.mTvGx);
                if ("-1".equals(mData.get(position).getIntimacy_category_id())) {
                    mTvGx.setText("不设置");
                } else {
                    if("0".equals(mSetDay)){
                        mTvGx.setText(mData.get(position).getIntimacy_category_name() );
                    }else {
                        mTvGx.setText(mData.get(position).getIntimacy_category_name() + mSetDay + "天");
                    }

                }

                if (mSeletId.equals(mData.get(position).getIntimacy_category_id())) {
                    mTvGx.setStrokeColor(0xffFF9937);
                } else {
                    mTvGx.setStrokeColor(0xff292676);
                }

            }

            @Override
            protected int getLayoutID(int position) {
                return R.layout.adapter_room_patted_gx_set;
            }

            @Override
            public int getItemCount() {
                return mData.size();
            }
        };
        mAdapter.setOnItemClickListener(new OnItemClickListener() {
            @Override
            public void onItemClick(int position) {
                if (position >= mData.size() || !mIsHost) return;
                mSeletId = mData.get(position).getIntimacy_category_id();
                mAdapter.notifyDataSetChanged();
            }
        });
        mRecycler.setLayoutManager(new HnGridLayoutManager(getContext(), 3));
        mRecycler.setHasFixedSize(true);
        mRecycler.setAdapter(mAdapter);

    }

    @Override
    public void initData() {
        mBean = getArguments().getParcelable("bean");
        mIsHost = getArguments().getBoolean("isHost", false);

        if (mBean == null || mBean.getUsers() == null || mBean.getUsers().size() < 2) {
            mTvHint.setText("无关系设置");
            mTvHint.setVisibility(View.VISIBLE);
            mViewLine1.setVisibility(View.GONE);
            mRlHead.setVisibility(View.GONE);
            mViewLine2.setVisibility(View.GONE);
            mTvHint2.setVisibility(View.GONE);
            mRecycler.setVisibility(View.GONE);
            mTvSure.setVisibility(View.VISIBLE);
            return;
        }

        if (mBean.getUsers() != null && !mBean.getUsers().isEmpty()) {
            FrescoExtKt.setControllerDefUrl(mIvHead1, mBean.getUsers().get(0).getAvatar());
            mTvUserName1.setText(mBean.getUsers().get(0).getNickname());
            mUserId1 = mBean.getUsers().get(0).getUser_id();
            if (mBean.getUsers().size() > 1) {
                mUserId2 = mBean.getUsers().get(1).getUser_id();
                FrescoExtKt.setControllerDefUrl(mIvHead2, mBean.getUsers().get(1).getAvatar());
                mTvUserName2.setText(mBean.getUsers().get(1).getNickname());
            }
        }
        if (mIsHost) {
            mTvHint.setVisibility(View.GONE);
            mViewLine1.setVisibility(View.GONE);

            mRlHead.setVisibility(View.VISIBLE);
            mViewLine2.setVisibility(View.VISIBLE);

            if (mBean.getIntimate_list() != null) {
                mSetDay = mBean.getIntimate_list().getDays();
                mData.clear();
                mData.addAll(mBean.getIntimate_list().getCategory());
                if (!mData.isEmpty()) {
                    mData.add(0, new HnRoomPattedGxInfoModel.DBean.IntimateListBean.CategoryBean("-1"));
                }
                mAdapter.notifyDataSetChanged();
            }
            if (mData.isEmpty()) {
                mTvHint2.setVisibility(View.VISIBLE);
                mTvHint2.setText("无关系设置");
                mRecycler.setVisibility(View.GONE);
            } else {
                mTvHint2.setVisibility(View.GONE);

                mRecycler.setVisibility(View.VISIBLE);

            }
            mTvSure.setVisibility(View.VISIBLE);
            mTvSure.setText(R.string.sure);
        } else {
            mTvHint.setVisibility(View.VISIBLE);
            mViewLine1.setVisibility(View.VISIBLE);

            mRlHead.setVisibility(View.VISIBLE);
            mViewLine2.setVisibility(View.GONE);
            mRecycler.setVisibility(View.GONE);
            mTvHint2.setVisibility(View.GONE);
            mTvSure.setVisibility(View.GONE);
            if (HnUserControl.getInstance().isMe(mUserId1) || HnUserControl.getInstance().isMe(mUserId2)) {
                mTvHint.setText("主持人正在为你们\n选择关系~");
            } else {
                mTvHint.setText("主持人正在为他们\n选择关系~");
            }

        }


    }


    @OnClick({R.id.mTvSure})
    public void onBindClick(View view) {
        switch (view.getId()) {
            case R.id.mTvSure:
                if (mBean == null || mBean.getUsers() == null || mBean.getUsers().size() < 2) {
                    if (mIsHost) {
                        if (mCallBack != null) mCallBack.callBack("-1", "", "");
                    }

                } else if (mIsHost) {

                    if (!mData.isEmpty() && "-2".equals(mSeletId)) {
                        HnToastUtils.showCenterToast("请选择关系");
                        return;
                    }
                    if ("-2".equals(mSeletId)) mSeletId = "-1";
                    if (mCallBack != null)
                        mCallBack.callBack(mSeletId, mUserId1 + "," + mUserId2, "");

                }
                dismissDialog();


                break;
        }
    }
}
