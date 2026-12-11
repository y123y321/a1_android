package com.yuyin.live.ui.skill.dialog;

import android.app.Dialog;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;

import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.base.adapter.BaseViewHolder;
import com.hn.library.base.adapter.CommRecyclerAdapter;
import com.hn.library.control.HnUserControl;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.recycler.HnLinearLayoutManager;
import com.hn.library.refresh.PtrClassicFrameLayout;
import com.hn.library.refresh.PtrDefaultHandler;
import com.hn.library.refresh.PtrFrameLayout;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.view.edit.HnSkinTextView;
import com.reslibrarytwo.model.HnOrderReasonModel;
import com.yuyin.live.R;
import com.yuyin.live.biz.HnSkillBiz;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import androidx.appcompat.app.AppCompatDialogFragment;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.LinearLayoutManager;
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

public class HnSkillOrderReasonDialog extends AppCompatDialogFragment implements BaseRequestStateListener {
    public static final String ReasonRefund = "refund";//退款
    public static final String ReasonAppeal = "appeal";//申诉
    public static final String ReasonRefuseRefund = "refuse_refund";//拒绝退款
    public static final String ReasonCancel = "cancel";//取消订单原因
    public static final String ReasonApplySkill = "apply_skill";//取消订单原因
    public static final String ReasonSkillCancel = "technician_cancel";//陪玩取消订单原因

    @BindView(R.id.mRecycler)
    RecyclerView mRecycler;
    @BindView(R.id.ptr_refresh)
    PtrClassicFrameLayout mRefresh;
    @BindView(R.id.loading)
    HnLoadingLayout mLoadLayout;
    @BindView(R.id.mTvTitle)
    TextView mTvTitle;

    private BaseActivity mActivity;
    private static HnSkillOrderReasonDialog dialog;
    //    private String mReason;
    private String mType = ReasonRefund;

    private List<String> mData = new ArrayList<>();
    private CommRecyclerAdapter mAdapter;
    private HnSkillBiz mSkillBiz;
    private int mSelectPos = -1;

    public static HnSkillOrderReasonDialog newInstance(String reason, String type) {
        dialog = new HnSkillOrderReasonDialog();
        Bundle bundle = new Bundle();
        bundle.putString("reason", reason);
        bundle.putString("type", type);
        dialog.setArguments(bundle);
        return dialog;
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
//        mReason = getArguments().getString("reason");
        mType = getArguments().getString("type");
        mSkillBiz = new HnSkillBiz(mActivity);
        mSkillBiz.setListener(this);
        View view = View.inflate(mActivity, R.layout.dialog_skill_refuse_refund_reason, null);
        mUnbinder = ButterKnife.bind(this, view);
        switch (mType) {
            case ReasonRefund:
                mTvTitle.setText("退款原因");
                break;
            case ReasonAppeal:
                mTvTitle.setText("申诉原因");
                break;
            case ReasonRefuseRefund:
                mTvTitle.setText("拒绝原因");
                break;
            case ReasonCancel:
                mTvTitle.setText("取消原因");
                break;
            case ReasonApplySkill:
                mTvTitle.setText("申请原因");
                break;
        }

        initAdapter();
        initListener();
        if (ReasonApplySkill.equals(mType)) {
            try {
                String apply_desc = HnUserControl.getInstance().getUserInfo().getApply_desc();
                if (!TextUtils.isEmpty(apply_desc)) {
                    String[] split = apply_desc.split(",");
                    mData.clear();
                    mData.addAll(Arrays.asList(split));
                    mAdapter.notifyDataSetChanged();
                }
            } catch (Exception e) {
            }
            showEmptyView();
        } else {
            getData();
        }


        Dialog dialog = new Dialog(mActivity, R.style.PXBottomDialog);
        dialog.setContentView(view);
        Window window = dialog.getWindow();
        window.setGravity(Gravity.BOTTOM);
        WindowManager.LayoutParams params = window.getAttributes();
        params.width = (mActivity.getWindowManager().getDefaultDisplay().getWidth());
//        params.height = (int) (mActivity.getWindowManager().getDefaultDisplay().getWidth() * 0.8);
        window.setAttributes(params);
        return dialog;
    }

    private void initAdapter() {
        mRecycler.setLayoutManager(new HnLinearLayoutManager(getActivity(), LinearLayoutManager.VERTICAL, false));
        mAdapter = new CommRecyclerAdapter() {
            @Override
            protected void onBindView(BaseViewHolder holder, int position) {
                if (position >= mData.size()) return;
                HnSkinTextView mTvReason = holder.getView(R.id.mTvReason);
                mTvReason.setText(mData.get(position));
                if (mSelectPos == position) {
                    mTvReason.setRightDrawable(R.drawable.icon_report_check);
                } else {
                    mTvReason.setRightDrawable(0);
                }

            }

            @Override
            protected int getLayoutID(int position) {
                return R.layout.adapter_skill_refuse_refund_reason;
            }

            @Override
            public int getItemCount() {
                return mData.size();
            }
        };
        mRecycler.setAdapter(mAdapter);
        mAdapter.setOnItemClickListener(new com.hn.library.base.adapter.OnItemClickListener() {
            @Override
            public void onItemClick(int position) {
                if (position >= mData.size()) return;
                mSelectPos = position;
                mAdapter.notifyDataSetChanged();
            }
        });
    }


    private void initListener() {
        mRefresh.setMode(PtrFrameLayout.Mode.NONE);
        mActivity.setLoadViewState(HnLoadingLayout.Loading, mLoadLayout);
        mLoadLayout.setOnReloadListener(new HnLoadingLayout.OnReloadListener() {
            @Override
            public void onReload(View v) {
                getData();
            }
        });

        mRefresh.setPtrHandler(new PtrDefaultHandler() {
            @Override
            public void onRefreshBegin(PtrFrameLayout frame) {
                getData();
            }
        });
    }

    private void getData() {
        if (mSkillBiz != null) mSkillBiz.getRefuseRefundReason(mType);
    }

    @Override
    public void show(FragmentManager manager, String tag) {
        try {
            //在每个add事务前增加一个remove事务，防止连续的add
            manager.beginTransaction().remove(this).commitAllowingStateLoss();
            super.show(manager, "reason");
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
        if (mActivity == null || mSkillBiz == null) return;
        if (mSkillBiz.OrderReasonList.equals(type)) {
            refreshFinish();
            HnOrderReasonModel model = (HnOrderReasonModel) obj;
            if (model == null || model.getD() == null || TextUtils.isEmpty(model.getD().getReason())) {
            } else {
                mData.clear();
                mData.addAll(Arrays.asList(model.getD().getReason().split(",")));
                mAdapter.notifyDataSetChanged();
            }
            showEmptyView();
        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (mActivity == null || mSkillBiz == null) return;
        if (mSkillBiz.OrderReasonList.equals(type)) {
            refreshFinish();
            showEmptyView();
        }
    }

    /**
     * 没有直播列表数据时调用
     */
    public synchronized void showEmptyView() {
        mActivity.setLoadViewState(HnLoadingLayout.Success, mLoadLayout);
        if (mData == null || mData.size() < 1) {
            mActivity.setLoadViewState(HnLoadingLayout.Empty, mLoadLayout);
        }
        mActivity.setNetwork(mLoadLayout);

    }

    protected void refreshFinish() {
        if (mRefresh != null) mRefresh.refreshComplete();
    }


    /**
     * dialog消失
     */
    private void dialogDismiss() {
        if (dialog != null) {
            dialog.dismissAllowingStateLoss();
            dialog = null;
        }
    }


    public HnSkillOrderReasonDialog setOnItemClickListener(OnItemClickListener listener) {
        this.listener = listener;
        return dialog;
    }

    private OnItemClickListener listener;

    @OnClick({R.id.mIvClose, R.id.mTvSure})
    public void onViewClicked(View view) {
        switch (view.getId()) {
            case R.id.mIvClose:

                break;
            case R.id.mTvSure:
                if (mSelectPos >= mData.size() || mSelectPos < 0) {
                    HnToastUtils.showCenterToast("请选择原因");
                    return;
                }
                if (listener != null) {
                    listener.sureClick(mData.get(mSelectPos));
                }
                break;
        }
        dialogDismiss();
    }


    public interface OnItemClickListener {
        void sureClick(String reason);
    }
}
