package com.yuyin.live.ui.eggfrenzy.dialog;

import android.app.Dialog;
import android.content.DialogInterface;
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
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.recycler.HnLinearLayoutManager;
import com.hn.library.utils.HnUiUtils;
import com.yuyin.live.ui.eggfrenzy.model.HnEggHammerModel;
import com.yuyin.live.R;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import butterknife.Unbinder;


/**
 * 类描述：本次中奖纪录
 * 创建人：刘勇
 * 创建时间：2017/2/22 16:22
 * 修改人：刘勇
 * 修改时间：2017/2/22 16:34
 * 修改备注：
 * Version:  1.0.0
 */

public class HnEggNowLogDialog extends AppCompatDialogFragment {
    @BindView(R.id.mRecycler)
    RecyclerView mRecycler;
    @BindView(R.id.loading)
    HnLoadingLayout mLoadLayout;

    private BaseActivity mActivity;
    private static HnEggNowLogDialog dialog;


    private List<HnEggHammerModel.DBean.GiftBean> mData = new ArrayList<>();
    private CommRecyclerAdapter mAdapter;
    private Unbinder mUnbinder;
    @Override
    public void onDestroyView() {
        super.onDestroyView();
        if(mUnbinder!=null)mUnbinder.unbind();
    }
    public static HnEggNowLogDialog newInstance(List<HnEggHammerModel.DBean.GiftBean> mGiftData) {
        if (dialog == null) dialog = new HnEggNowLogDialog();
        Bundle bundle = new Bundle();
        bundle.putSerializable("giftData", (Serializable) mGiftData);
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

        View view = View.inflate(mActivity, R.layout.dialog_egg_now_log, null);
        mUnbinder=ButterKnife.bind(this, view);


        initAdapter();
        initListener();

        Dialog dialog = new Dialog(mActivity, R.style.PXBottomTraDialog);
        dialog.setContentView(view);
        Window window = dialog.getWindow();
        window.setGravity(Gravity.BOTTOM);
        WindowManager.LayoutParams params = window.getAttributes();
        params.width = mActivity.getWindowManager().getDefaultDisplay().getWidth();
        params.height = (int) (mActivity.getWindowManager().getDefaultDisplay().getWidth() * 1.2);
        window.setAttributes(params);
        return dialog;
    }

    private void initAdapter() {
        mRecycler.setLayoutManager(new HnLinearLayoutManager(getActivity(), LinearLayoutManager.VERTICAL, false));
        mAdapter = new CommRecyclerAdapter() {
            @Override
            protected void onBindView(BaseViewHolder holder, int position) {
                if (position >= mData.size()) return;
                holder.setTextViewText(R.id.mTvNameAndNum, mData.get(position).getGift_name() + " x" + mData.get(position).getGift_number());
                holder.setTextViewText(R.id.mTvCoin, mData.get(position).getGift_coin());
                FrescoExtKt.setControllerOriginal(holder.getView(R.id.mIvImg), mData.get(position).getGift_logo());
            }

            @Override
            protected int getLayoutID(int position) {
                return R.layout.adapter_egg_now_log;
            }

            @Override
            public int getItemCount() {
                return mData.size();
            }
        };
        mRecycler.setAdapter(mAdapter);

    }

    private void initListener() {

        mActivity.setLoadViewState(HnLoadingLayout.Loading, mLoadLayout);
        mLoadLayout.setEmptyText(HnUiUtils.getString(R.string.now_no_logs));
        mData.clear();
        if (getArguments().getSerializable("giftData") != null) {
            mData.addAll((Collection<? extends HnEggHammerModel.DBean.GiftBean>) getArguments().getSerializable("giftData"));
        }
        mAdapter.notifyDataSetChanged();
        showEmptyView();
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


    /**
     * dialog消失
     */
    private void dialogDismiss() {
        if (dialog != null) {
            dialog.dismissAllowingStateLoss();
            dialog = null;
        }
    }

    @Override
    public void onDismiss(DialogInterface dialog) {
        super.onDismiss(dialog);
        dialog = null;
    }


    @OnClick(R.id.mIvClose)
    public void onViewClicked() {
        dialogDismiss();
    }
}
