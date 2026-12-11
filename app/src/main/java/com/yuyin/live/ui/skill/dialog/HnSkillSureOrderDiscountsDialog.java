package com.yuyin.live.ui.skill.dialog;

import android.app.Dialog;
import android.os.Bundle;
import androidx.fragment.app.FragmentManager;
import androidx.appcompat.app.AppCompatDialogFragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.view.Gravity;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;

import com.hn.library.base.BaseActivity;
import com.hn.library.base.adapter.BaseViewHolder;
import com.hn.library.base.adapter.CommRecyclerAdapter;
import com.hn.library.config.HnUrl;
import com.hn.library.config.NetConstant;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.okgocallback.JsonCallback;
import com.hn.library.recycler.HnLinearLayoutManager;
import com.hn.library.refresh.PtrClassicFrameLayout;
import com.hn.library.refresh.PtrDefaultHandler;
import com.hn.library.refresh.PtrFrameLayout;
import com.lzy.okgo.OkGo;
import com.yuyin.live.R;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.Unbinder;


/**
 * 下单选择技能
 * Version:  1.0.0
 */

public class HnSkillSureOrderDiscountsDialog extends AppCompatDialogFragment {

    private BaseActivity mActivity;
    private static HnSkillSureOrderDiscountsDialog dialog;
    private String mDiscountsId;
    private List<String> mData = new ArrayList<>();
    private CommRecyclerAdapter mAdapter;
    @BindView(R.id.mRecycler)
    RecyclerView mRecycler;
    @BindView(R.id.ptr_refresh)
    PtrClassicFrameLayout mRefresh;
    @BindView(R.id.loading)
    HnLoadingLayout mLoadLayout;

    public static HnSkillSureOrderDiscountsDialog newInstance(String discountsId) {
        dialog = new HnSkillSureOrderDiscountsDialog();
        Bundle bundle = new Bundle();
        bundle.putString("discountsId", discountsId);
        dialog.setArguments(bundle);
        return dialog;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        mActivity = (BaseActivity) getActivity();
    }
    private Unbinder mUnbinder;
    @Override
    public void onDestroyView() {
        super.onDestroyView();
        if(mUnbinder!=null)mUnbinder.unbind();
    }
    @Override
    public Dialog onCreateDialog(Bundle savedInstanceState) {

        mDiscountsId = getArguments().getString("discountsId");
        View view = View.inflate(mActivity, R.layout.dialog_skill_sure_order_discounts, null);
        mUnbinder= ButterKnife.bind(this, view);
        initListener();
        mRecycler.setHasFixedSize(true);
        mRecycler.setLayoutManager(new HnLinearLayoutManager(mActivity, LinearLayoutManager.VERTICAL, false));
        mData.clear();
        mData.add("新人优惠劵");
        mData.add("优惠劵（满100减30）");
        mData.add("不使用优惠劵");
        mAdapter = new CommRecyclerAdapter() {
            @Override
            protected void onBindView(BaseViewHolder holder, int position) {
                holder.setTextViewText(R.id.mTvDiscounts, mData.get(position));
                if (mDiscountsId.equals(position + "")) {
                    holder.getView(R.id.mTvDiscounts).setSelected(true);
                } else {
                    holder.getView(R.id.mTvDiscounts).setSelected(false);
                }
            }

            @Override
            protected int getLayoutID(int position) {
                return R.layout.adapter_skill_order_discounts;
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
                if (listener != null) {
                    listener.sureClick(20, "1");
                }
                dismissAllowingStateLoss();
            }
        });
        mLoadLayout.setLoadViewState(HnLoadingLayout.Success,mLoadLayout);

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

    private void initListener() {
        mRefresh.setMode(PtrFrameLayout.Mode.REFRESH);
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

        OkGo.<String>post(NetConstant.setHttpUrl(HnUrl.USER_USER_INDEX))
                .execute(new JsonCallback<String>() {
                    @Override
                    public void onRequestSuccess(String model, String response) {
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                    }
                });

    }

    public HnSkillSureOrderDiscountsDialog setOnItemClickListener(OnItemClickListener listener) {
        this.listener = listener;
        return dialog;
    }

    private OnItemClickListener listener;


    public interface OnItemClickListener {
        void sureClick(int coin, String discountsId);
    }


    @Override
    public void show(FragmentManager manager, String tag) {
        try {
            //在每个add事务前增加一个remove事务，防止连续的add
            manager.beginTransaction().remove(this).commitAllowingStateLoss();
            super.show(manager, "orderDiscounts");
        } catch (Exception e) {
            //同一实例使用不同的tag会异常,这里捕获一下
            e.printStackTrace();
        }

    }


}
