package com.yuyin.live.ui.community.dialog;

import android.app.Dialog;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatDialogFragment;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;

import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.base.adapter.BaseViewHolder;
import com.hn.library.base.adapter.CommRecyclerAdapter;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.fresco.FrescoImageView;
import com.hn.library.recycler.HnGridLayoutManager;
import com.hn.library.utils.HnDimenUtil;
import com.hn.library.utils.HnToastUtils;
import com.reslibrarytwo.model.HnDynamicsMoodModel;
import com.yuyin.live.R;
import com.yuyin.live.ui.community.GridSpaceItemDecoration;
import com.yuyin.live.biz.HnCommunityBiz;

import java.util.ArrayList;
import java.util.List;


/**
 * Copyright (C) 2016,  All rights reserved.
 * 类描述：分享
 * 创建人：刘勇
 * 创建时间：2017/2/22 16:22
 * 修改人：刘勇
 * 修改时间：2017/2/22 16:34
 * 修改备注：
 * Version:  1.0.0
 */

public class HnCommunityMoodDialog extends AppCompatDialogFragment implements View.OnClickListener, BaseRequestStateListener {

    private BaseActivity mActivity;
    private static HnCommunityMoodDialog dialog;
    private RecyclerView mRecycler;
    private CommRecyclerAdapter mAdapter;
    private List<HnDynamicsMoodModel.DBean.ListBean> mData = new ArrayList<>();
    private HnCommunityBiz mCommunityBiz;

    private int selectPos = 0;
    private HnDynamicsMoodModel.DBean.ListBean mCurrentBean;

    public static HnCommunityMoodDialog newInstance(int lastPos) {
        dialog = new HnCommunityMoodDialog();
        Bundle b = new Bundle();
        b.putInt("lastPos", lastPos);
        dialog.setArguments(b);
        return dialog;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        mActivity = (BaseActivity) getActivity();
    }

    @Override
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        View view = View.inflate(mActivity, R.layout.popwind_community_mood, null);
        view.findViewById(R.id.mTvSubmit).setOnClickListener(this);

        Bundle arguments = getArguments();
        if (arguments != null) {
            selectPos = arguments.getInt("lastPos");
        }

        mCommunityBiz = new HnCommunityBiz(mActivity);
        mCommunityBiz.setBaseRequestStateListener(this);

        mRecycler = view.findViewById(R.id.mRecycler);
        if (mData == null) mData = new ArrayList<>();
        mData.clear();

        initAdapter();

        mCommunityBiz.getCommunityMood();
        Dialog dialog = new Dialog(mActivity, R.style.PXBottomDialog);
        dialog.setContentView(view);
        Window window = dialog.getWindow();
        window.setGravity(Gravity.BOTTOM);
        WindowManager.LayoutParams params = window.getAttributes();
        params.width = (mActivity.getWindowManager().getDefaultDisplay().getWidth());
        window.setAttributes(params);
        return dialog;
    }


    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.mTvSubmit:
                if (listener != null && mCurrentBean != null) {
                    listener.itemClick(mCurrentBean, selectPos);
                }
                dismissAllowingStateLoss();
                break;
        }
    }

    @Override
    public void requesting() {
    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (getActivity() == null || mCommunityBiz == null || isHidden()) return;
        if (mCommunityBiz.Commnunity_MOOD_CONFIG.equals(type)) {
            HnDynamicsMoodModel model = (HnDynamicsMoodModel) obj;
            mData.clear();
            if (model.getD() != null && model.getD().getList() != null &&model.getD().getList().size() > 0) {
                mData.addAll(model.getD().getList());
                if (mCurrentBean == null) mCurrentBean = mData.get(selectPos);
                if (mAdapter != null) mAdapter.notifyDataSetChanged();
            } else {
                //HnToastUtils.showBottomToast(msg);
            }
        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (getActivity() == null || mCommunityBiz == null || isHidden()) return;
        if (mCommunityBiz.Commnunity_MOOD_CONFIG.equals(type)) {
            HnToastUtils.showBottomToast(msg);
        }
    }

    private OnItemClickListener listener;

    public HnCommunityMoodDialog setOnItemClickListener(OnItemClickListener listener) {
        this.listener = listener;
        return dialog;
    }

    public interface OnItemClickListener {
        void itemClick(HnDynamicsMoodModel.DBean.ListBean currentBean, int pos);
    }

    @Override
    public void show(FragmentManager manager, String tag) {
        try {
            //在每个add事务前增加一个remove事务，防止连续的add
            manager.beginTransaction().remove(this).commitAllowingStateLoss();
            super.show(manager, tag);
        } catch (Exception e) {
            //同一实例使用不同的tag会异常,这里捕获一下
            e.printStackTrace();
        }
    }

    private void initAdapter() {
        mAdapter = new CommRecyclerAdapter() {

            @Override
            protected void onBindView(BaseViewHolder holder, int position) {
                if (getActivity() == null || position >= mData.size()) return;

                RelativeLayout mRootView = holder.getView(R.id.mRootView);
                TextView mTvMoodText = holder.getView(R.id.mTvMoodText);
                FrescoImageView mIvMood = holder.getView(R.id.mIvMood);
                FrameLayout fl = holder.getView(R.id.fl);

                FrescoExtKt.setControllerDefStatic(mIvMood, mData.get(position).getMood_icon());
                mTvMoodText.setText(mData.get(position).getMood_word());
                fl.setSelected(selectPos == position);

                mRootView.setOnClickListener(v -> {
                    if (getActivity() == null || position >= mData.size() || mCommunityBiz == null)
                        return;
                    if (selectPos == position) {
                        selectPos = -1;
                    } else {
                        selectPos = position;
                        mCurrentBean = mData.get(selectPos);
                    }
                    mAdapter.notifyDataSetChanged();
                });
            }

            @Override
            protected int getLayoutID(int position) {
                return R.layout.bbs_adapter_community_mood_pop;
            }

            @Override
            public int getItemCount() {
                return mData.size();
            }
        };
        mRecycler.setLayoutManager(new HnGridLayoutManager(getActivity(), 4));
        mRecycler.addItemDecoration(new GridSpaceItemDecoration(4,
                HnDimenUtil.dp2px(mActivity, 24),
                HnDimenUtil.dp2px(mActivity, 20)));
        mRecycler.setAdapter(mAdapter);
    }
}
