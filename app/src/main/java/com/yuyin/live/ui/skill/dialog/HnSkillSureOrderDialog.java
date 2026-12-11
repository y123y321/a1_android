package com.yuyin.live.ui.skill.dialog;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;

import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.base.adapter.BaseViewHolder;
import com.hn.library.base.adapter.CommRecyclerAdapter;
import com.hn.library.control.HnAppConfigUtil;
import com.hn.library.control.HnUserControl;
import com.hn.library.dialog.CommDialog;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.recycler.FlowLayoutManager;
import com.hn.library.recycler.HnSpacesFlowDecoration;
import com.hn.library.utils.HnDimenUtil;
import com.hn.library.utils.HnServiceErrorUtil;
import com.hn.library.utils.HnToastUtils;
import com.reslibrarytwo.bean.HnChatFriendMsgBean;
import com.reslibrarytwo.model.HnOrderPrepareDetailModel;
import com.reslibrarytwo.model.HnOrderSubmitModel;
import com.yuyin.live.R;
import com.yuyin.live.ui.account.activity.HnRechargeDiamondActivity;
import com.yuyin.live.ui.bindphone.activity.HnBindPhoneHintActivity;
import com.yuyin.live.ui.chat.activity.HnChatActivity;
import com.yuyin.live.ui.skill.activity.HnSkillOrderDownDetailActivity;
import com.yuyin.live.ui.skill.activity.HnSkillOrderLogActivity;
import com.yuyin.live.biz.HnSkillBiz;
import com.hn.library.ext.ExtKt;
import com.yuyin.live.track.HnTracking;
import com.yuyin.live.track.HnTrackingConstant;

import org.greenrobot.eventbus.EventBus;

import java.util.ArrayList;
import java.util.List;

import androidx.appcompat.app.AppCompatDialogFragment;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import butterknife.Unbinder;


/**
 * 类描述 :拒绝退款原因
 * 创建人：刘勇
 * 创建时间：2017/2/22 16:22
 * 修改人：刘勇
 * 修改时间：2017/2/22 16:34
 * 修改备注：
 * Version:  1.0.0
 */

public class HnSkillSureOrderDialog extends AppCompatDialogFragment implements BaseRequestStateListener, DialogInterface.OnKeyListener {


    @BindView(R.id.mTvSkillName)
    TextView mTvSkillName;
    @BindView(R.id.mRecyclerType)
    RecyclerView mRecyclerType;
    @BindView(R.id.mRecyclerTime)
    RecyclerView mRecyclerTime;
    @BindView(R.id.mEtRemark)
    EditText mEtRemark;
    @BindView(R.id.mTvRemarkNum)
    TextView mTvRemarkNum;
    @BindView(R.id.mTvAllPrice)
    TextView mTvAllPrice;
    @BindView(R.id.mTvCoinName)
    TextView mTvCoinName;
    @BindView(R.id.mTvSure)
    TextView mTvSure;
    @BindView(R.id.loading)
    HnLoadingLayout mLoadingLayout;
    @BindView(R.id.tvOrderMsg)
    TextView tvOrderMsg;

    @BindView(R.id.tvOrderNum)
    TextView tvOrderNum;
    @BindView(R.id.ivReduce)
    ImageView ivReduce;
    @BindView(R.id.ivAdd)
    ImageView ivAdd;


    private BaseActivity mActivity;
    private static HnSkillSureOrderDialog mDialog;
    private HnSkillBiz mSkillBiz;
    private HnOrderPrepareDetailModel.DBean mBean;
    private int mRemarkNum = 50;
    private String mUserId, mSkillId, mPriceId, mTotalPrice = "0", mSelectTimeId, mSelectTypeId;

    private int mSelectTimePos = 0, mSelectTypePos = 0;
    private List<HnOrderPrepareDetailModel.DBean.AccompanyTypeBean> mTypeData = new ArrayList<>();
    private List<HnOrderPrepareDetailModel.DBean.SkillUnitBean> mTimeData = new ArrayList<>();
    private CommRecyclerAdapter mTypeAdapter, mTimeAdapter;

    private String random;
    private int mOrderNum = 1;

    public static HnSkillSureOrderDialog newInstance(String userId, String skillId) {
        mDialog = new HnSkillSureOrderDialog();
        Bundle bundle = new Bundle();
        bundle.putString("userId", userId);
        bundle.putString("skillId", skillId);
        mDialog.setArguments(bundle);
        return mDialog;
    }

    private Unbinder mUnbinder;

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        if (mUnbinder != null) mUnbinder.unbind();
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        mActivity = (BaseActivity) getActivity();
    }

    @Override
    public Dialog onCreateDialog(Bundle savedInstanceState) {

        mUserId = getArguments().getString("userId");
        mSkillId = getArguments().getString("skillId");

        random = HnTracking.INSTANCE.getRandomStr();
        HnTracking.INSTANCE.onPageStart(HnTrackingConstant.Companion.getSKILL_APPLY_FIRM_ORDER(),random);

        mSkillBiz = new HnSkillBiz(mActivity);
        mSkillBiz.setListener(this);
        View view = View.inflate(mActivity, R.layout.dialog_skill_sure_order, null);
        mUnbinder = ButterKnife.bind(this, view);
        mTvRemarkNum.setText("（0/" + mRemarkNum + ")");
        mEtRemark.addTextChangedListener(mTextWatcher);
        mTvCoinName.setText(HnAppConfigUtil.getDiamondName());
        mLoadingLayout.setErrorText(getString(R.string.this_skill_can_not_down_order));
        mLoadingLayout.setOnReloadListener(new HnLoadingLayout.OnReloadListener() {
            @Override
            public void onReload(View v) {
                getInitData();
            }
        });
        initAdapter();
        getInitData();
        Dialog dialog = new Dialog(mActivity, R.style.PXBottomDialog);
        dialog.setContentView(view);
        dialog.setCanceledOnTouchOutside(false);
        Window window = dialog.getWindow();
        window.setGravity(Gravity.BOTTOM);
        WindowManager.LayoutParams params = window.getAttributes();
        params.width = (mActivity.getWindowManager().getDefaultDisplay().getWidth());
//        params.height = (int) (mActivity.getWindowManager().getDefaultDisplay().getWidth() * 0.8);
        window.setAttributes(params);
        dialog.setOnKeyListener(this);
        return dialog;
    }

    private void initAdapter() {
        mTimeAdapter = new CommRecyclerAdapter() {
            @Override
            protected void onBindView(BaseViewHolder holder, int position) {
                if (position >= mTimeData.size()) return;
                holder.setTextViewText(R.id.mTvSelect, mTimeData.get(position).getSkill_unit_name());
                holder.getView(R.id.mTvSelect).setSelected(!mTimeData.get(position).isSelect());
            }

            @Override
            protected int getLayoutID(int position) {
                return R.layout.adapter_skill_sure_order_select;
            }

            @Override
            public int getItemCount() {
                return mTimeData.size();
            }
        };
        mRecyclerTime.addItemDecoration(new HnSpacesFlowDecoration(HnDimenUtil.dp2px(mActivity, 10), HnDimenUtil.dp2px(mActivity, 20)));
        mRecyclerTime.setHasFixedSize(true);
        mRecyclerTime.setLayoutManager(new FlowLayoutManager());
        mRecyclerTime.setAdapter(mTimeAdapter);
        mTimeAdapter.setOnItemClickListener(new com.hn.library.base.adapter.OnItemClickListener() {
            @Override
            public void onItemClick(int position) {
                if (position < 0 || position >= mTimeData.size()) return;
                if (mSelectTimePos >= mTimeData.size()) return;
                mTimeData.get(mSelectTimePos).setSelect(false);


                mSelectTimePos = position;
                mSelectTimeId = mTimeData.get(position).getSkill_unit_id();
                mTimeData.get(position).setSelect(true);
                mTimeAdapter.notifyDataSetChanged();
                setTotalPrice();
            }
        });

        mTypeAdapter = new CommRecyclerAdapter() {
            @Override
            protected void onBindView(BaseViewHolder holder, int position) {
                if (position >= mTypeData.size()) return;
                holder.setTextViewText(R.id.mTvSelect, mTypeData.get(position).getName());
                holder.getView(R.id.mTvSelect).setSelected(!mTypeData.get(position).isSelect());
            }

            @Override
            protected int getLayoutID(int position) {
                return R.layout.adapter_skill_sure_order_select;
            }

            @Override
            public int getItemCount() {
                return mTypeData.size();
            }
        };
        mRecyclerType.addItemDecoration(new HnSpacesFlowDecoration(HnDimenUtil.dp2px(mActivity, 10), HnDimenUtil.dp2px(mActivity, 20)));
        mRecyclerType.setHasFixedSize(true);
        mRecyclerType.setLayoutManager(new FlowLayoutManager());
        mRecyclerType.setAdapter(mTypeAdapter);
        mTypeAdapter.setOnItemClickListener(new com.hn.library.base.adapter.OnItemClickListener() {
            @Override
            public void onItemClick(int position) {
                if (position < 0 || position >= mTypeData.size()) return;
                mTypeData.get(mSelectTypePos).setSelect(false);

                mSelectTypePos = position;
                mSelectTypeId = mTypeData.get(position).getId();
                mTypeData.get(position).setSelect(true);
                mTypeAdapter.notifyDataSetChanged();


                if (mTimeData != null && mTypeData.get(position) != null && mTypeData.get(position).getSkill_unit() != null) {
                    mTimeData.clear();
                    mTimeData.addAll(mTypeData.get(position).getSkill_unit());
                    mSelectTimePos = 0;
                    if (!mTimeData.isEmpty()) {
                        for (int i = 0; i < mTimeData.size(); i++) {
                            if (mSelectTimePos == i) {
                                mTimeData.get(i).setSelect(true);
                                mSelectTimeId = mTimeData.get(mSelectTimePos).getSkill_unit_id();
                            } else {
                                mTimeData.get(i).setSelect(false);
                            }
                        }
//                        mSelectTimeId = mTimeData.get(mSelectTimePos).getSkill_unit_id();
//                        mTimeData.get(mSelectTimePos).setSelect(true);
                    }
                    if (mTimeAdapter != null) {
                        mTimeAdapter.notifyDataSetChanged();
                    }
                    setTotalPrice();
                }
            }
        });
    }

    private void getInitData() {
        mSkillBiz.getOrderPrepareDetail(mSkillId);
    }

    @Override
    public void show(FragmentManager manager, String tag) {
        try {
            //在每个add事务前增加一个remove事务，防止连续的add
            manager.beginTransaction().remove(this).commitAllowingStateLoss();
            super.show(manager, "sureOrder");
        } catch (Exception e) {
            //同一实例使用不同的tag会异常,这里捕获一下
            e.printStackTrace();
        }

    }


    @Override
    public void requesting() {

    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (mActivity == null || mSkillBiz == null || mLoadingLayout == null) return;
        mActivity.done();
        if (mSkillBiz.OrderPrepareDetail.equals(type)) {
            HnOrderPrepareDetailModel model = (HnOrderPrepareDetailModel) obj;
            if (model.getD() == null || TextUtils.isEmpty(model.getD().getUser_id())) {
                mLoadingLayout.setLoadViewState(HnLoadingLayout.Error, mLoadingLayout);
            } else {
                mLoadingLayout.setLoadViewState(HnLoadingLayout.Success, mLoadingLayout);
                mBean = model.getD();
                setMessageDetail();

            }
        } else if (mSkillBiz.OrderAdd.equals(type)) {
            HnOrderSubmitModel model = (HnOrderSubmitModel) obj;
            if ("1".equals(model.getD().getOrder_status())) {
                HnSkillSureOrderStateDialog.newInstance(true, mBean.getUser_nickname()).setOnSureClickListener(new HnSkillSureOrderStateDialog.OnSureClickListener() {
                    @Override
                    public void sureClick(boolean success) {
                        if (mBean != null) {
                            HnChatActivity.luncher(mActivity, new HnChatFriendMsgBean(mBean.getUser_id(),
                                    mBean.getUser_avatar(),
                                    mBean.getUser_nickname()), false);
                        } else {
                            HnSkillOrderLogActivity.luncher(mActivity, false);
                        }
                        dialogDismiss();
                    }
                }).show(mActivity.getSupportFragmentManager(), "");
            } else {
                showRechargeDialog(model.getD());
            }
        }else if(mSkillBiz.OrderPay.equals(type)){
            HnOrderSubmitModel model = (HnOrderSubmitModel) obj;
            if ("1".equals(model.getD().getOrder_status())) {
                HnSkillSureOrderStateDialog.newInstance(true, mBean.getUser_nickname()).setOnSureClickListener(new HnSkillSureOrderStateDialog.OnSureClickListener() {
                    @Override
                    public void sureClick(boolean success) {
                        if (mBean != null) {
                            HnChatActivity.luncher(mActivity, new HnChatFriendMsgBean(mBean.getUser_id(),
                                    mBean.getUser_avatar(),
                                    mBean.getUser_nickname()), false);
                        } else {
                            HnSkillOrderLogActivity.luncher(mActivity, false);
                        }
                        dialogDismiss();
                    }
                }).show(mActivity.getSupportFragmentManager(), "");
            } else {
              showRechargeDialog(model.getD());
            }
        }
    }

    private void showRechargeDialog(HnOrderSubmitModel.DBean bean){
        HnSkillSureOrderRechargeDialog.newInstance(bean).setOnRechargeSuccessClickListener(new HnSkillSureOrderRechargeDialog.OnRechargeSuccessClickListener() {
            @Override
            public void rechargeSuccess(String orderId) {
                mSkillBiz.orderPay(orderId,-1);
            }

            @Override
            public void rechargeToDetail(String orderId) {
                HnSkillOrderDownDetailActivity.luncher( getContext(), orderId,mBean.getUser_id());
                dialogDismiss();
            }
        }).show(mActivity.getSupportFragmentManager(), "");
    }
    @Override
    public void requestFail(String type, int code, String msg) {
        if (mActivity == null || mSkillBiz == null || mLoadingLayout == null) return;
        mActivity.done();
        if (mSkillBiz.OrderPrepareDetail.equals(type)) {
            HnToastUtils.showToastShort(msg);
            mLoadingLayout.setLoadViewState(HnLoadingLayout.Error, mLoadingLayout);
        } else if (mSkillBiz.OrderAdd.equals(type)||mSkillBiz.OrderPay.equals(type)) {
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
        }
    }

    private void initSelect() {
        mSelectTimeId = null;
        mSelectTypeId = null;
        mSelectTimePos =0;
        mSelectTypePos = 0;
    }

    private void setMessageDetail() {
        initSelect();
        mTvSkillName.setText(mBean.getSkill_name());

        mTimeData.clear();
        if (mBean.getAccompany_type() != null
                && !mBean.getAccompany_type().isEmpty()
                && mBean.getAccompany_type().get(0) != null
                && mBean.getAccompany_type().get(0).getSkill_unit() != null
                && !mBean.getAccompany_type().get(0).getSkill_unit().isEmpty()
        ) {
            mTimeData.addAll(mBean.getAccompany_type().get(0).getSkill_unit());
            if (mTimeData.size() > 0) {
                mSelectTimeId = mTimeData.get(0).getSkill_unit_id();
                mTimeData.get(0).setSelect(true);
            }
        }
        mTimeAdapter.notifyDataSetChanged();

        mTypeData.clear();
        if (mBean.getSkill_unit() != null) {
            mTypeData.addAll(mBean.getAccompany_type());
            if (mTypeData.size() > 0) {
                mSelectTypeId = mTypeData.get(0).getId();
                mTypeData.get(0).setSelect(true);
            }
        }
        mTypeAdapter.notifyDataSetChanged();
        tvOrderMsg.setText(mBean.getDuration_desc());
        setTotalPrice();
        initAddOrReduceEvent();
    }

    private void initAddOrReduceEvent() {
        if (ivAdd != null) {
            ExtKt.onClick(ivAdd, 100, imageView -> {
                mOrderNum++;
                if (mOrderNum >= 100) {
                    mOrderNum = 99;
                    HnToastUtils.showBottomToast("订单数量已达到最大值~");
                }
                updateOrderNum();
                return null;
            });
        }
        if (ivReduce != null) {
            ExtKt.onClick(ivReduce, 100, imageView -> {
                mOrderNum--;
                if (mOrderNum <= 0) {
                    mOrderNum = 1;
                    HnToastUtils.showBottomToast("订单数量不能小于0~");
                }
                updateOrderNum();
                return null;
            });
        }
    }

    private void updateReduceResource() {
        if (ivReduce == null) {
            return;
        }
        if (mOrderNum <= 1) {
            ivReduce.setImageResource(R.drawable.icon_main_reduce_no_more);
        } else {
            ivReduce.setImageResource(R.drawable.icon_main_reduce);
        }
    }

    /**
     * dialog消失
     */
    private void dialogDismiss() {
        if (mDialog != null) {
            if (mActivity != null && !mActivity.isDestroyed()){
                mDialog.dismissAllowingStateLoss();
            }
            mDialog = null;
        }
    }


    public HnSkillSureOrderDialog setOnItemClickListener(OnItemClickListener listener) {
        this.listener = listener;
        return this;
    }

    private OnItemClickListener listener;

    @OnClick({R.id.mTvSkillName, R.id.mTvSure, R.id.mIvClose})
    public void onViewClicked(View view) {
        switch (view.getId()) {
            case R.id.mIvClose:
               dialogDismiss();
                break;
            case R.id.mTvSkillName:
                HnSkillSureOrderSkillDialog.newInstance(mUserId,mSkillId).setOnItemClickListener(new HnSkillSureOrderSkillDialog.OnItemClickListener() {
                    @Override
                    public void sureClick(String skillId) {
                        if (mActivity == null) return;
                        if (!TextUtils.isEmpty(mSkillId) && mSkillId.equals(skillId)) return;
                        mSkillId = skillId;
                        mActivity.showDoing("", null);
                        getInitData();
                    }
                }).show(mActivity.getSupportFragmentManager(), "orderSkill");

                break;
            case R.id.mTvSure:
                sureDownOrder();
                break;
        }
    }
    private void sureDownOrder(){
        if (HnUserControl.getInstance().isMe(mUserId)) {
            HnToastUtils.showCenterToast((R.string.do_not_down_order_to_mine));
            return;
        }
        if (HnUserControl.getInstance().isTouristUser()) {
            HnBindPhoneHintActivity.luncher(mActivity);
            return;
        }
        if (TextUtils.isEmpty(mPriceId)) {
            HnToastUtils.showCenterToast("请选择陪伴类型和陪伴时长");
            return;
        }
        if(HnUserControl.getInstance().userTechnicianCoinEnough(mTotalPrice)){
            try {
                float price = Float.parseFloat(mTotalPrice);
                mTotalPrice = String.valueOf(price * mOrderNum);
                HnSkillSureOrderAgainDialog.newInstance(mTotalPrice).setOnSureClickListener(new HnSkillSureOrderAgainDialog.OnSureClickListener() {
                    @Override
                    public void sure() {
                        mSkillBiz.addSkillOrder(mSkillId, mPriceId, mEtRemark.getText().toString(), mOrderNum);
                    }
                }).show(mActivity.getSupportFragmentManager(), "");
            } catch (Exception e) {
                dismissAllowingStateLoss();
            }
            return;
        }
        mSkillBiz.addSkillOrder(mSkillId, mPriceId, mEtRemark.getText().toString(), mOrderNum);
    }


    private void setTotalPrice() {
        if (mBean == null || mBean.getSkill_price() == null || mBean.getSkill_price().size() == 0
                || TextUtils.isEmpty(mSelectTimeId) || TextUtils.isEmpty(mSelectTypeId)) {
            mTotalPrice = "0";
            mPriceId = null;
            if (mTvAllPrice != null) mTvAllPrice.setText(mTotalPrice);
            if (mTvSure != null) {
                mTvSure.setEnabled(false);
                mTvSure.setBackgroundResource(R.drawable.shape_ddd_30);
            }
            return;
        }
        mTotalPrice = "0";
        mPriceId = null;
        for (HnOrderPrepareDetailModel.DBean.SkillPriceBean bean : mBean.getSkill_price()) {
            if (mSelectTypeId.equals(bean.getAccompany_type()) && mSelectTimeId.equals(bean.getSkill_unit_id())) {
                mTotalPrice = bean.getSkill_price();
                mPriceId = bean.getSkill_price_id();
                break;
            }
        }
        if (mTvAllPrice != null) mTvAllPrice.setText(mTotalPrice);
        if (mTvSure == null) return;
        if (TextUtils.isEmpty(mPriceId)) {
            mTvSure.setEnabled(false);
            mTvSure.setBackgroundResource(R.drawable.shape_ddd_30);
        } else {
            mTvSure.setEnabled(true);
            mTvSure.setBackgroundResource(R.drawable.shape_gradient_main_max);
        }
        mOrderNum = 1;
        updateOrderNum();
    }

    private void updateOrderNum() {
        if (tvOrderNum != null) {
            tvOrderNum.setText("" + mOrderNum);
        }
        if (mTvAllPrice != null) {
            try {
                float price = Float.parseFloat(mTotalPrice);
                mTvAllPrice.setText(String.valueOf(price * mOrderNum));
            } catch (Exception e) {
                dismissAllowingStateLoss();
            }
        }
        updateReduceResource();
    }

    public interface OnItemClickListener {
        void sureClick(String reason);
    }

    @Override
    public void onDismiss(DialogInterface dialog) {
        super.onDismiss(dialog);

        HnTracking.INSTANCE.onPageEnd(HnTrackingConstant.Companion.getSKILL_APPLY_FIRM_ORDER(),random);

        EventBus.getDefault().unregister(this);
        mDialog = null;
    }



    @Override
    public boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        if (i == KeyEvent.KEYCODE_BACK) {
            return true;
        }
        return false;
    }

    TextWatcher mTextWatcher = new TextWatcher() {
        private CharSequence temp;
        private int editStart;
        private int editEnd;

        @Override
        public void onTextChanged(CharSequence s, int start, int before, int count) {
            temp = s;
        }

        @Override
        public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            //TextView.setText(s);//将输入的内容实时显示
        }

        @Override
        public void afterTextChanged(Editable s) {
            editStart = mEtRemark.getSelectionStart();
            editEnd = mEtRemark.getSelectionEnd();
            if (temp.length() <= mRemarkNum)
                mTvRemarkNum.setText("（" + temp.length() + "/" + mRemarkNum + ")");
            if (temp.length() > mRemarkNum) {
                try {
                    s.delete(editStart - 1, editEnd);
                    int tempSelection = editStart;
                    mEtRemark.setText(s);
                    mEtRemark.setSelection(tempSelection);
                } catch (Exception e) {
                }
            }
        }
    };
}
