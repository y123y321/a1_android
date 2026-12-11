package com.yuyin.live.ui.community.dialog;

import android.app.Dialog;
import android.os.Bundle;

import androidx.fragment.app.FragmentManager;
import androidx.appcompat.app.AppCompatDialogFragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.text.TextUtils;
import android.view.Gravity;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;

import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.base.adapter.BaseViewHolder;
import com.hn.library.base.adapter.CommRecyclerAdapter;
import com.hn.library.control.HnUserControl;
import com.hn.library.recycler.HnLinearLayoutManager;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.dialog.CommDialog;
import com.hn.library.dialog.HnTipDialog;
import com.reslibrarytwo.model.HnFollowModel;
import com.yuyin.live.R;
import com.yuyin.live.ui.community.activity.HnCommunityDetailActivity;
import com.yuyin.live.biz.HnCommunityBiz;
import com.reslibrarytwo.model.HnCommunityFunModel;
import com.reslibrarytwo.model.HnCommunityPopModel;
import com.hn.library.view.edit.HnSkinTextView;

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

public class HnCommunityFunDialog extends AppCompatDialogFragment implements View.OnClickListener, BaseRequestStateListener {


    private BaseActivity mActivity;
    private static HnCommunityFunDialog dialog;
    private RecyclerView mRecycler;
    private CommRecyclerAdapter mAdapter;
    private List<HnCommunityPopModel> mData = new ArrayList<>();
    private String mType = HnCommunityPopModel.CommunityListAndDetail;
    private String mPostId, mUserId;
    private boolean mNeedFollow = true;
    private int mPostItemPosition;
    private HnCommunityBiz mCommunityBiz;
    private String isSelect;//是否精选 Y=精选，N=未精选

    public static HnCommunityFunDialog newInstance(String type, String mUserId, String mPostId, int mPostItemPosition) {
        dialog = new HnCommunityFunDialog();
        Bundle bundle = new Bundle();
        bundle.putString("type", type);
        bundle.putString("mPostId", mPostId);
        bundle.putInt("mPostItemPosition", mPostItemPosition);
        bundle.putString("mUserId", mUserId);
        bundle.putBoolean("needFollow", true);
        dialog.setArguments(bundle);
        return dialog;
    }

    public static HnCommunityFunDialog newInstance(String type, String mUserId, String mPostId, int mPostItemPosition, boolean needFollow) {
        dialog = new HnCommunityFunDialog();
        Bundle bundle = new Bundle();
        bundle.putString("type", type);
        bundle.putString("mPostId", mPostId);
        bundle.putInt("mPostItemPosition", mPostItemPosition);
        bundle.putString("mUserId", mUserId);
        bundle.putBoolean("needFollow", needFollow);
        dialog.setArguments(bundle);
        return dialog;
    }

    public static HnCommunityFunDialog newInstance(String type,
                                                   String mUserId,
                                                   String mPostId,
                                                   int mPostItemPosition,
                                                   boolean needFollow,
                                                   String isSelect) {
        dialog = new HnCommunityFunDialog();
        Bundle bundle = new Bundle();
        bundle.putString("type", type);
        bundle.putString("mPostId", mPostId);
        bundle.putInt("mPostItemPosition", mPostItemPosition);
        bundle.putString("mUserId", mUserId);
        bundle.putString("isSelect", isSelect);
        bundle.putBoolean("needFollow", needFollow);
        dialog.setArguments(bundle);
        return dialog;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        mActivity = (BaseActivity) getActivity();
    }

    @Override
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        View view = View.inflate(mActivity, R.layout.popwind_community, null);
        view.findViewById(R.id.mTvCancel).setOnClickListener(this);
        mCommunityBiz = new HnCommunityBiz(mActivity);
        mCommunityBiz.setBaseRequestStateListener(this);
        mType = getArguments().getString("type");
        mNeedFollow = getArguments().getBoolean("needFollow", true);
        mPostId = getArguments().getString("mPostId");
        mUserId = getArguments().getString("mUserId");
        isSelect = getArguments().getString("isSelect");
        mPostItemPosition = getArguments().getInt("mPostItemPosition", -1);

        mRecycler = view.findViewById(R.id.mRecycler);
        if (mData == null) mData = new ArrayList<>();
        mData.clear();


        initAdapter();

        mCommunityBiz.getCommunityFunDialog(mPostId);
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
            case R.id.mTvCancel:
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
        if (mCommunityBiz.Commnunity_FunDialog.equals(type)) {
            HnCommunityFunModel model = (HnCommunityFunModel) obj;
            mData.clear();
            if (model.getD() == null) {
                mData.add(new HnCommunityPopModel("举报", 0, HnCommunityPopModel.REPORT));
            } else {
                if (!HnCommunityPopModel.CommunityMine.equals(mType) && mNeedFollow) {
                    if ("Y".equals(model.getD().getIs_follow())) {
                        mData.add(new HnCommunityPopModel("取消关注", 0, HnCommunityPopModel.FOLLOW, "Y"));
                    } else {
                        mData.add(new HnCommunityPopModel("关注", 0, HnCommunityPopModel.FOLLOW, "N"));
                    }
                }
                if ("Y".equals(model.getD().getIs_collect())) {
                    mData.add(new HnCommunityPopModel("已收藏", 0, HnCommunityPopModel.COLLECT, "Y"));
                } else {
                    mData.add(new HnCommunityPopModel("收藏", 0, HnCommunityPopModel.COLLECT, "N"));
                }

                if (HnCommunityPopModel.CommunityMine.equals(mType)) {
                    mData.add(new HnCommunityPopModel("删除", 0, HnCommunityPopModel.DELETE));
                }
                if (!HnCommunityPopModel.CommunityMine.equals(mType)) {
                    mData.add(new HnCommunityPopModel("举报", 0, HnCommunityPopModel.REPORT));
                }

                if (HnUserControl.getInstance().meIsMaster()){
                    //我是超管
                    if ("Y".equals(isSelect)){
                        mData.add(new HnCommunityPopModel("取消热门", 0, HnCommunityPopModel.SELECTTION_CANCEL));
                    }else {
                        mData.add(new HnCommunityPopModel("上热门", 0, HnCommunityPopModel.SELECTTION));
                    }
                    mData.add(new HnCommunityPopModel("删除", 0, HnCommunityPopModel.MASTER_DELETE));
                }

            }
            if (mAdapter != null) mAdapter.notifyDataSetChanged();
        } else if (mCommunityBiz.Commnunity_Delete.equals(type)) {
            if (TextUtils.isEmpty(response)) return;
            int item = Integer.parseInt(obj.toString());
            mActivity.setTipDialog("删除成功", HnTipDialog.Builder.ICON_TYPE_SUCCESS);
            if (item >= mData.size() || item < 0) return;
            mData.remove(item);
            if (mAdapter != null) mAdapter.notifyItemRemoved(item);

            if (listener != null)
                listener.itemClick(HnCommunityPopModel.DELETE, mPostId, mPostItemPosition);
            dismiss();
        } else if (mCommunityBiz.Commnunity_Collect.equals(type)) {
            if (TextUtils.isEmpty(response)) return;
            int item = Integer.parseInt(obj.toString());
            if (item >= mData.size() || item < 0) return;

            if (!"Y".equals(mData.get(item).getIsAdd())) {
                mData.get(item).setIsAdd("Y");
                mData.get(item).setName("已收藏");
            } else {
                mData.get(item).setIsAdd("N");
                mData.get(item).setName("收藏");
                if (listener != null)
                    listener.itemClick(HnCommunityPopModel.COLLECT, mPostId, mPostItemPosition);
            }
            mActivity.setTipDialog(!"Y".equals(mData.get(item).getIsAdd()) ? "已取消收藏" : "已收藏", HnTipDialog.Builder.ICON_TYPE_SUCCESS);
            dismiss();
        }else if (mCommunityBiz.CommunityCancelRecommend.equals(type)){
            if (mActivity == null)return;
            try {
                if ("Y".equals(isSelect)){
                    ((HnCommunityDetailActivity)mActivity).setIsSelect("N");
                }else {
                    ((HnCommunityDetailActivity)mActivity).setIsSelect("Y");
                }
                dismissAllowingStateLoss();
                HnToastUtils.showBottomToast("设置成功");
            }catch (Exception e){}
        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (getActivity() == null || mCommunityBiz == null || isHidden()) return;
        if (mCommunityBiz.Commnunity_FunDialog.equals(type)) {
            mData.clear();
            mData.add(new HnCommunityPopModel("举报", 0, HnCommunityPopModel.REPORT));
            if (mAdapter != null) mAdapter.notifyDataSetChanged();
        } else if (mCommunityBiz.Commnunity_Delete.equals(type)) {
            mActivity.setTipDialog("删除失败", HnTipDialog.Builder.ICON_TYPE_FAIL);
        } else if (mCommunityBiz.Commnunity_Collect.equals(type)) {
            mActivity.setTipDialog("操作失败，请重试", HnTipDialog.Builder.ICON_TYPE_FAIL);
        }else if (mCommunityBiz.CommunityCancelRecommend.equals(type)){
            HnToastUtils.showBottomToast("设置失败");
        }
    }

    private OnItemClickListener listener;

    public HnCommunityFunDialog setOnItemClickListener(OnItemClickListener listener) {
        this.listener = listener;
        return dialog;
    }


    public interface OnItemClickListener {
        void itemClick(int type, String postId, int mPostItemPosition);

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
                HnSkinTextView mTvName = holder.getView(R.id.mTvName);
                mTvName.setText(mData.get(position).getName());
                mTvName.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        if (getActivity() == null || position >= mData.size() || mCommunityBiz == null)
                            return;
                        if (HnCommunityPopModel.MASTER_DELETE == mData.get(position).getType()){
                            mCommunityBiz.getCommunityDelete(mPostId,mPostItemPosition);
                        }else if (HnCommunityPopModel.SELECTTION == mData.get(position).getType()){
                            mCommunityBiz.masterCancelRecommend(mPostId,"N");
                        }else if (HnCommunityPopModel.SELECTTION_CANCEL == mData.get(position).getType()){
                            mCommunityBiz.masterCancelRecommend(mPostId,"Y");
                        }else if (HnCommunityPopModel.DELETE == mData.get(position).getType()) {
                            CommDialog.newInstance(getActivity()).setClickListen(new CommDialog.TwoSelDialog() {
                                @Override
                                public void leftClick() {

                                }

                                @Override
                                public void rightClick() {
                                    if (getActivity() != null && mCommunityBiz != null)
                                        mCommunityBiz.getCommunityDelete(mPostId, mPostItemPosition);
                                }
                            })
                                    .setContent(HnUiUtils.getString(R.string.community_delete)).show();
                        } else if (HnCommunityPopModel.REPORT == mData.get(position).getType()) {
                            HnCommunityReportDialog.getInstance(mPostId).setOnDialogCLickListener((content, success) -> {
                                if (getActivity() == null) return;
                                mActivity.setTipDialog(content, success ? HnTipDialog.Builder.ICON_TYPE_SUCCESS : HnTipDialog.Builder.ICON_TYPE_INFO);
                                if (success)
                                    dismiss();
                            }).show(mActivity.getFragmentManager(), "report");

                        } else if (HnCommunityPopModel.COLLECT == mData.get(position).getType()) {

                            if (!"Y".equals(mData.get(position).getIsAdd())) {
                                mCommunityBiz.setCommunityCollect(mPostId, "Y", position);
                            } else {
                                CommDialog.newInstance(getActivity()).setClickListen(new CommDialog.TwoSelDialog() {
                                    @Override
                                    public void leftClick() {

                                    }

                                    @Override
                                    public void rightClick() {
                                        mCommunityBiz.setCommunityCollect(mPostId, "N", position);
                                    }
                                })
                                        .setContent(HnUiUtils.getString(R.string.community_cancle_collect)).show();
                            }
                        } else if (HnCommunityPopModel.FOLLOW == mData.get(position).getType()) {
                            if (!"Y".equals(mData.get(position).getIsAdd())) {
                                HnUserControl.getInstance().setFollowState(mUserId, "N", new HnUserControl.OnUserFollowListener() {
                                    @Override
                                    public void onSuccess(String uid, String state, Object obj) {
                                        if (getActivity() != null && mCommunityBiz != null) {
                                            mActivity.setTipDialog("已关注成功", HnTipDialog.Builder.ICON_TYPE_SUCCESS);
                                            mData.get(position).setIsAdd("Y");
                                            mData.get(position).setName("取消关注");
                                        }
                                        if ("N".equals(state)) {
                                            HnFollowModel model = (HnFollowModel) obj;
                                            HnUserControl.getInstance().setCollectRoom(mActivity, model.getD().getRoom_collect_flg(), model.getD().getRoom_id());
                                        }
                                        dismiss();

                                    }

                                    @Override
                                    public void onError(int errCode, String msg) {
                                        if (getActivity() != null && mCommunityBiz != null)
                                            mActivity.setTipDialog("操作失败，请重试", HnTipDialog.Builder.ICON_TYPE_FAIL);
                                    }
                                });
                            } else {
                                CommDialog.newInstance(getActivity()).setClickListen(new CommDialog.TwoSelDialog() {
                                    @Override
                                    public void leftClick() {
                                    }

                                    @Override
                                    public void rightClick() {
                                        HnUserControl.getInstance().setFollowState(mUserId, "Y", new HnUserControl.OnUserFollowListener() {
                                            @Override
                                            public void onSuccess(String uid, String state, Object obj) {
                                                if (getActivity() != null && mCommunityBiz != null) {
                                                    mData.get(position).setIsAdd("N");
                                                    mData.get(position).setName("关注");
                                                    mActivity.setTipDialog("已取消关注", HnTipDialog.Builder.ICON_TYPE_SUCCESS);
                                                }
                                                dismiss();

                                            }

                                            @Override
                                            public void onError(int errCode, String msg) {
                                                if (getActivity() != null && mCommunityBiz != null)
                                                    mActivity.setTipDialog("操作失败，请重试", HnTipDialog.Builder.ICON_TYPE_FAIL);
                                            }
                                        });
                                    }
                                })
                                        .setContent(HnUiUtils.getString(R.string.cancle_focus_cannot_receive_live_msg)).show();
                            }
                        }
                    }
                });
            }

            @Override
            protected int getLayoutID(int position) {
                return R.layout.bbs_adapter_community_pop;
            }

            @Override
            public int getItemCount() {
                return mData.size();
            }
        };
        mRecycler.setLayoutManager(new HnLinearLayoutManager(getActivity(), LinearLayoutManager.VERTICAL, false));
        mRecycler.setAdapter(mAdapter);
    }


}
