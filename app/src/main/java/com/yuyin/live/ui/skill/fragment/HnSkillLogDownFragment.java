package com.yuyin.live.ui.skill.fragment;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemChildClickListener;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.base.HnViewPagerBaseFragment;
import com.hn.library.config.HnSkillConstans;
import com.hn.library.control.HnAppConfigUtil;
import com.hn.library.control.HnUserControl;
import com.hn.library.dialog.CommDialog;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.recycler.HnLinearLayoutManager;
import com.hn.library.refresh.PtrClassicFrameLayout;
import com.hn.library.refresh.PtrDefaultHandler;
import com.hn.library.refresh.PtrFrameLayout;
import com.hn.library.utils.HnServiceErrorUtil;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.view.CustomLoadMoreView;
import com.reslibrarytwo.bean.HnChatFriendMsgBean;
import com.reslibrarytwo.event.EventBusBean;
import com.reslibrarytwo.model.HnOrderListModel;
import com.reslibrarytwo.model.HnOrderSubmitModel;
import com.yuyin.live.R;
import com.yuyin.live.ui.account.activity.HnRechargeDiamondActivity;
import com.yuyin.live.ui.chat.activity.HnChatActivity;
import com.yuyin.live.ui.skill.activity.HnOrderRefundDetailActivity;
import com.yuyin.live.ui.skill.activity.HnSkillOrderDownDetailActivity;
import com.yuyin.live.ui.skill.activity.HnSkillOrderReceivingDetailActivity;
import com.yuyin.live.ui.skill.activity.HnSkillSureOrderActivity;
import com.yuyin.live.ui.userhome.activity.HnUserHomeActivity;
import com.yuyin.live.ui.skill.adapter.HnSkillOrderLogAdapter;
import com.yuyin.live.biz.HnSkillBiz;
import com.yuyin.live.ui.skill.dialog.HnSkillOrderCommentDialog;
import com.yuyin.live.ui.skill.dialog.HnSkillOrderReasonDialog;
import com.yuyin.live.ui.skill.dialog.HnSkillSureOrderAgainDialog;
import com.yuyin.live.ui.skill.dialog.HnSkillSureOrderHintDialog;
import com.yuyin.live.ui.skill.dialog.HnSkillSureOrderRechargeDialog;
import com.yuyin.live.ui.skill.dialog.HnSkillSureOrderStateDialog;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

import java.util.ArrayList;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;

/**
 * 下单记录
 */
public class HnSkillLogDownFragment extends HnViewPagerBaseFragment implements BaseRequestStateListener {
    @BindView(R.id.recyclerview)
    RecyclerView mRecycler;
    @BindView(R.id.ptr_refresh)
    PtrClassicFrameLayout mRefresh;
    @BindView(R.id.loading)
    HnLoadingLayout mLoadLayout;

    private HnSkillOrderLogAdapter mAdapter;
    private int mPage = 1;
    private HnSkillBiz mSkillBiz;
    private View mEmptyLayout;
    private String mOrderState, mStateName;
    private boolean mIsReceivingOrder;
    private boolean mJoinDetail=false;
    public static HnSkillLogDownFragment newInstance() {
        HnSkillLogDownFragment fragment = new HnSkillLogDownFragment();
        return fragment;
    }

    @Override
    public int getContentViewId() {
        return R.layout.common_layout;
    }

    @Override
    public void initView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }
        mOrderState = getArguments().getString("type");
        mStateName = getArguments().getString("name");
        mIsReceivingOrder = "0".equals(getArguments().getString("id"));
        mLoadLayout.setEmptyText(HnUiUtils.getString(mIsReceivingOrder ? R.string.now_no_order_receiving_log : R.string.now_no_order_down_log));//HnUiUtils.getString():

        mSkillBiz = new HnSkillBiz(mActivity);
        mSkillBiz.setListener(this);
        initListener();
    }

    private void initListener() {
        mRefresh.setMode(PtrFrameLayout.Mode.REFRESH);
        setLoadViewState(HnLoadingLayout.Loading, mLoadLayout);
        mLoadLayout.setOnReloadListener(v -> {
            mPage = 1;
            fetchData();
        });
        mRefresh.setPtrHandler(new PtrDefaultHandler() {
            @Override
            public void onRefreshBegin(PtrFrameLayout frame) {
                mPage = 1;
                fetchData();
            }
        });
        mRecycler.setLayoutManager(new HnLinearLayoutManager(mActivity, LinearLayoutManager.VERTICAL, false));
        mAdapter = new HnSkillOrderLogAdapter(new ArrayList<>(), mIsReceivingOrder);
        mRecycler.setHasFixedSize(true);
        mRecycler.setAdapter(mAdapter);


        /**空数据*/
        mEmptyLayout = LayoutInflater.from(mActivity).inflate(R.layout.empty_data_layout, (ViewGroup) mRecycler.getParent(), false);
        HnLoadingLayout mLoadLayout = mEmptyLayout.findViewById(R.id.mLoading);
        mLoadLayout.setEmptyText(R.string.now_no_order_down_log);
        mLoadLayout.setStatus(HnLoadingLayout.Empty);


        mAdapter.getLoadMoreModule().setLoadMoreView(new CustomLoadMoreView());
        mAdapter.getLoadMoreModule().setPreLoadNumber(6);
        mAdapter.getLoadMoreModule().setOnLoadMoreListener(() -> {
            mPage += 1;
            fetchData();
        });

        mAdapter.setOnItemChildClickListener(new OnItemChildClickListener() {
            @Override
            public void onItemChildClick(@NonNull BaseQuickAdapter<?, ?> adapter, @NonNull View view, int position) {
                if (position >= mAdapter.getItemCount()) return;
                switch (view.getId()) {
                    case R.id.mIvHead:
                        HnUserHomeActivity.luncher( getContext(),mAdapter.getItem(position).getUser_id());
                        break;
                    case R.id.mLlClick:
                        mJoinDetail=true;
                        if (HnSkillConstans.isRefund(mAdapter.getItem(position).getOrder_status())) {
                            HnOrderRefundDetailActivity.luncher( getContext(),mAdapter.getItem(position).getOrder_id(),!mIsReceivingOrder);
                        } else if (mIsReceivingOrder) {
                            HnSkillOrderReceivingDetailActivity.luncher( getContext(),mAdapter.getItem(position).getOrder_id(),mAdapter.getItem(position).getUser_id());
                        } else {
                            HnSkillOrderDownDetailActivity.luncher( getContext(), mAdapter.getItem(position).getOrder_id(),mAdapter.getItem(position).getUser_id());
                        }
                        break;
                    case R.id.mTvLeft:
                        //再来一单
                        HnSkillSureOrderActivity.luncher(mActivity,mAdapter.getItem(position).getUser_id(), mAdapter.getItem(position).getOrder_technician_id());
                        break;
                    case R.id.mTvRight:
                        switch (mAdapter.getItem(position).getOrder_status()) {
                            case HnSkillConstans.ORDER_WaitPay:
                                if (HnUserControl.getInstance().userTechnicianCoinEnough(mAdapter.getItem(position).getOrder_coin())) {
                                    HnSkillSureOrderAgainDialog.newInstance(mAdapter.getItem(position).getOrder_coin()).setOnSureClickListener(new HnSkillSureOrderAgainDialog.OnSureClickListener() {
                                        @Override
                                        public void sure() {
                                            mSkillBiz.orderPay(mAdapter.getItem(position).getOrder_id(), position);
                                        }
                                    }).show(mActivity.getSupportFragmentManager(), "");
                                    return;
                                } else {
                                    mSkillBiz.orderPay(mAdapter.getItem(position).getOrder_id(), position);
                                }
                                break;
                            case HnSkillConstans.ORDER_WaitTake:
                                if (mIsReceivingOrder) {
                                    //接单
                                    mSkillBiz.getOrderAccept(mAdapter.getItem(position).getOrder_id(), position);
                                } else {
                                    //"取消订单");
                                    HnSkillOrderReasonDialog.newInstance("", HnSkillOrderReasonDialog.ReasonCancel).setOnItemClickListener(new HnSkillOrderReasonDialog.OnItemClickListener() {
                                        @Override
                                        public void sureClick(String reason) {
                                            mSkillBiz.getOrderCancel(mAdapter.getItem(position).getOrder_id(), reason,
                                                   false,position);
                                        }
                                    }).show(getChildFragmentManager(), "");

                                }
                                break;
                            case HnSkillConstans.ORDER_WaitServe:
                            case HnSkillConstans.ORDER_AdvancedApply:
                                if (mIsReceivingOrder) {
                                    //"开始陪伴");
                                    HnSkillSureOrderHintDialog.newInstance(mAdapter.getItem(position).getOrder_id(), R.string.skill_sure_order_start_server_hint).setOnSureClickListener(new HnSkillSureOrderHintDialog.OnSureClickListener() {
                                        @Override
                                        public void sureClick(String orderId) {
                                            mSkillBiz.getOrderSendStart(mAdapter.getItem(position).getOrder_id(), position);
                                        }
                                    }).show(getChildFragmentManager(), "");
                                } else {
                                    //"取消订单");
                                    HnSkillOrderReasonDialog.newInstance("", HnSkillOrderReasonDialog.ReasonCancel).setOnItemClickListener(new HnSkillOrderReasonDialog.OnItemClickListener() {
                                        @Override
                                        public void sureClick(String reason) {
                                            mSkillBiz.getOrderCancel(mAdapter.getItem(position).getOrder_id(), reason, false,position);
                                        }
                                    }).show(getChildFragmentManager(), "");

                                }
                                break;
                            case HnSkillConstans.ORDER_Running:
                                if (mIsReceivingOrder) {
                                    mSkillBiz.orderApplyFinish(mAdapter.getItem(position).getOrder_id(), position);
                                    //"陪伴结束");
                                }
                                break;
                            case HnSkillConstans.ORDER_CheckReject:
                            case HnSkillConstans.ORDER_WaitUserSure:
                                if (!mIsReceivingOrder) {
                                    //"确认完成");
                                    HnSkillSureOrderHintDialog.newInstance(mAdapter.getItem(position).getOrder_id(), R.string.skill_sure_order_finish_hint).setOnSureClickListener(new HnSkillSureOrderHintDialog.OnSureClickListener() {
                                        @Override
                                        public void sureClick(String orderId) {
                                            mSkillBiz.getOrderUserConfirmFinish(mAdapter.getItem(position).getOrder_id(), position);
                                        }
                                    }).show(getChildFragmentManager(), "");

                                }
                                break;

                            case HnSkillConstans.ORDER_WaitComment:
                                if (mIsReceivingOrder) {
                                    //"暂无评价");
                                } else {
                                    //"评价");
                                    HnSkillOrderCommentDialog.newInstance(mAdapter.getItem(position).getOrder_id(),
                                            mAdapter.getItem(position).getUser_avatar(),
                                            mAdapter.getItem(position).getUser_nickname(),
                                            mAdapter.getItem(position).getSkill_name(),
                                            mAdapter.getItem(position).getOrder_skill_id(), false).setOnSubmitClickListener(new HnSkillOrderCommentDialog.OnSubmitClickListener() {
                                        @Override
                                        public void submit() {
                                            operationResultAndCanRemove(position,HnSkillConstans.ORDER_Finish);
                                        }
                                    }).show(getChildFragmentManager(), "");
                                }
                                break;
                            case HnSkillConstans.ORDER_Finish:
                            default:
                                HnSkillOrderCommentDialog.newInstance(mAdapter.getItem(position).getOrder_id(),
                                        mAdapter.getItem(position).getUser_avatar(),
                                        mAdapter.getItem(position).getUser_nickname(),
                                        mAdapter.getItem(position).getSkill_name(),
                                        mAdapter.getItem(position).getOrder_skill_id(), true).show(getChildFragmentManager(), "");
                                break;
                        }
                }
            }
        });
    }

    @Override
    public void fetchData() {
        mSkillBiz.getSkillOrderLog(mPage, mIsReceivingOrder, mOrderState);
    }

    @Override
    public void onResume() {
        super.onResume();
        if(mJoinDetail&&isVisibleToUser){
            mPage=1;
            fetchData();
        }
    }

    @Override
    public void requesting() {
        if (mActivity == null) return;
        mActivity.showDoing("", null);
    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (mSkillBiz == null || mActivity == null) return;
        mActivity.done();
        if (mSkillBiz.SkillOrderLog.equals(type)) {
            closeRefresh(mRefresh);
            HnOrderListModel model = (HnOrderListModel) obj;
            if (model.getD() != null && model.getD().getList() != null) {
                if (mPage == 1)mAdapter.setNewInstance(model.getD().getList());
                else mAdapter.addData(model.getD().getList());
                mAdapter.notifyDataSetChanged();
            }
            setEmpty();
            HnUiUtils.setRefreshMode(mAdapter, mPage, 20, mAdapter.getItemCount());
        } else if (mSkillBiz.OrderAccept.equals(type)) {
            int pos = Integer.parseInt(response);
            if (pos< mAdapter.getItemCount()&&pos>=0) {
                HnChatActivity.luncher(mActivity, new HnChatFriendMsgBean(mAdapter.getItem(pos).getUser_id(),
                        mAdapter.getItem(pos).getUser_avatar(),
                        mAdapter.getItem(pos).getUser_nickname()), false);
            }

            operationResultAndCanRemove(pos,HnSkillConstans.ORDER_WaitServe);
        } else if (mSkillBiz.OrderCancel.equals(type)) {

            int pos = Integer.parseInt(response);
            operationResultAndCanRemove(pos,HnSkillConstans.ORDER_Cancel);
        } else if (mSkillBiz.OrderSendStart.equals(type)) {
            int pos = Integer.parseInt(response);
            operationResultAndCanRemove(pos,HnSkillConstans.ORDER_Running);
        } else if (mSkillBiz.OrderApplyFinish.equals(type)) {
            int pos = Integer.parseInt(response);
            operationResultAndCanRemove(pos,HnSkillConstans.ORDER_WaitUserSure);
        } else if (mSkillBiz.OrderUserConfirmFinish.equals(type)) {
            int pos = Integer.parseInt(response);
            operationResultAndCanRemove(pos,HnSkillConstans.ORDER_WaitComment);
        } else if (mSkillBiz.OrderPay.equals(type)) {
            HnOrderSubmitModel model = (HnOrderSubmitModel) obj;
            if ("1".equals(model.getD().getOrder_status())) {
                int pos = Integer.parseInt(response);
                if (pos >=  mAdapter.getItemCount() || pos < 0){
                    if(!TextUtils.isEmpty(model.getD().getPay_order_id())){
                        for (int i=0;i<mAdapter.getItemCount();i++){
                            if(model.getD().getPay_order_id().equals(mAdapter.getItem(i).getOrder_id())){
                                showSureOrderStateDialog(i);
                                break;
                            }
                        }
                    }
                    return;
                }
                showSureOrderStateDialog(pos);

            } else {
                HnSkillSureOrderRechargeDialog.newInstance(model.getD()).setOnRechargeSuccessClickListener(new HnSkillSureOrderRechargeDialog.OnRechargeSuccessClickListener() {
                    @Override
                    public void rechargeSuccess(String orderId) {
                        mSkillBiz.orderPay(orderId,-1);
                    }

                    @Override
                    public void rechargeToDetail(String orderId) {
                        HnSkillOrderDownDetailActivity.luncher( getContext(), orderId,"");
                    }
                }).show(mActivity.getSupportFragmentManager(), "");
            }
        }
    }

    private void showSureOrderStateDialog(int pos){
        if(pos>=mAdapter.getItemCount())return;
        HnOrderListModel.DBean.ListBean item = mAdapter.getItem(pos);
        operationResultAndCanRemove(pos,HnSkillConstans.ORDER_WaitTake);
        HnSkillSureOrderStateDialog.newInstance(true, item.getUser_nickname()).setOnSureClickListener(success -> {
                HnChatActivity.luncher(mActivity, new HnChatFriendMsgBean(item.getUser_id(),
                        item.getUser_avatar(),
                        item.getUser_nickname()), false);

        }).show(mActivity.getSupportFragmentManager(), "");
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (mSkillBiz == null || mActivity == null) return;
        mActivity.done();
        if (mSkillBiz.SkillOrderLog.equals(type)) {
            HnUiUtils.closeRefresh(mRefresh);
            setEmpty();
            HnUiUtils.setRefreshMode(mAdapter, mPage, 20, mAdapter.getData().size());
        } else if (mSkillBiz.OrderPay.equals(type)) {
            if (HnServiceErrorUtil.USER_DIAMOND_NOT_ENOUGH == code || HnServiceErrorUtil.USER_COIN_NOT_ENOUGH == code) {
                CommDialog.newInstance(mActivity).setClickListen(new CommDialog.TwoSelDialog() {
                    @Override
                    public void leftClick() {

                    }

                    @Override
                    public void rightClick() {
                        mActivity.openActivity(HnRechargeDiamondActivity.class);
                    }
                }).setContent(HnServiceErrorUtil.getUserCoinNotEnoughDialogContent(
                        code,
                        msg,
                        String.format("%1s不足, 是否前去充值", HnAppConfigUtil.getDiamondName())))
                        .showDialog();
            } else {
                HnToastUtils.showToastShort(msg);
            }
        } else {
            HnToastUtils.showCenterToast(msg);
        }
    }

    private void operationResultAndCanRemove(int pos,String newState){
        if (pos >= mAdapter.getItemCount()) return;
        if("-1".equals(mOrderState)){
            mAdapter.getItem(pos).setOrder_status(newState);
            mAdapter.notifyItemChanged(pos);
        }else {
            if(HnSkillConstans.ORDER_Finish.equals(newState)){
                mAdapter.getItem(pos).setOrder_status(newState);
                mAdapter.notifyItemChanged(pos);
                return;
            }
            mAdapter.removeAt(pos);
            setEmpty();
        }
    }
    private void setEmpty() {
        if (mLoadLayout == null || mAdapter == null || mEmptyLayout == null) return;
        HnUiUtils.showEmptyView(mLoadLayout, mAdapter.getData().size(), mAdapter, mEmptyLayout);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void changeOrderState(EventBusBean event) {
        if (HnSkillConstans.EventBus_ChangeOrderState.equals(event.getType())) {
           /* if (!TextUtils.isEmpty(event.getObj().toString())) {
                for (int i = 0; i < mAdapter.getItemCount(); i++) {
                    if (event.getObj().equals(mData.get(i).getOrder_id())) {
                        mData.get(i).setOrder_status(event.getOtherObj().toString());
                        if (mAdapter != null) mAdapter.notifyDataSetChanged();
                        break;
                    }
                }
            }*/
        }
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        EventBus.getDefault().unregister(this);
    }
}
