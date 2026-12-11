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
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.recycler.HnLinearLayoutManager;
import com.hn.library.refresh.PtrClassicFrameLayout;
import com.hn.library.refresh.PtrDefaultHandler;
import com.hn.library.refresh.PtrFrameLayout;
import com.hn.library.utils.HnUiUtils;
import com.reslibrarytwo.model.HnEggWinningsLogModel;
import com.yuyin.live.R;
import com.yuyin.live.biz.HnEggBiz;
import com.yuyin.live.ui.eggfrenzy.adapter.HnEggWinningLogsAdapter;

import java.util.ArrayList;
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

public class HnEggWinningLogsDialog extends AppCompatDialogFragment implements BaseRequestStateListener {
    @BindView(R.id.mRecycler)
    RecyclerView mRecycler;
    @BindView(R.id.ptr_refresh)
    PtrClassicFrameLayout mRefresh;
    @BindView(R.id.loading)
    HnLoadingLayout mLoadLayout;

    private BaseActivity mActivity;
    private static HnEggWinningLogsDialog dialog;


    private HnEggBiz mEggBiz;

    private List<HnEggWinningsLogModel.DBean.ListBean> mData = new ArrayList<>();
    private HnEggWinningLogsAdapter mAdapter;
    private Unbinder mUnbinder;
    @Override
    public void onDestroyView() {
        super.onDestroyView();
        if(mUnbinder!=null)mUnbinder.unbind();
    }
    public static HnEggWinningLogsDialog newInstance() {
        if (dialog == null) dialog = new HnEggWinningLogsDialog();
        return dialog;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        mActivity = (BaseActivity) getActivity();

    }

    @Override
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        mEggBiz = new HnEggBiz(mActivity);
        mEggBiz.setListener(this);
        View view = View.inflate(mActivity, R.layout.dialog_egg_winning_logs, null);
        mUnbinder= ButterKnife.bind(this, view);


        initAdapter();
        initListener();

        getData();
        Dialog dialog = new Dialog(mActivity, R.style.PXBottomTraDialog);
        dialog.setContentView(view);
        Window window = dialog.getWindow();
        window.setGravity(Gravity.BOTTOM);
        WindowManager.LayoutParams params = window.getAttributes();
        params.width = (mActivity.getWindowManager().getDefaultDisplay().getWidth());
        params.height = (int) (mActivity.getWindowManager().getDefaultDisplay().getWidth() * 1.2);
        window.setAttributes(params);
        return dialog;
    }

    private void initAdapter() {
        mRecycler.setLayoutManager(new HnLinearLayoutManager(getActivity(), LinearLayoutManager.VERTICAL, false));
        mAdapter = new HnEggWinningLogsAdapter(mData);
        mRecycler.setAdapter(mAdapter);

    }

    private void initListener() {

        mRefresh.setMode(PtrFrameLayout.Mode.REFRESH);
        mRefresh.setPtrHandler(new PtrDefaultHandler() {
            @Override
            public void onRefreshBegin(PtrFrameLayout frame) {
                getData();
            }
        });
        mActivity.setLoadViewState(HnLoadingLayout.Loading, mLoadLayout);
        mLoadLayout.setEmptyText(HnUiUtils.getString(R.string.now_no_logs));
        mLoadLayout.setOnReloadListener(new HnLoadingLayout.OnReloadListener() {
            @Override
            public void onReload(View v) {
                getData();
            }
        });

        mAdapter.notifyDataSetChanged();
        refreshFinish();
        showEmptyView();
    }


    private void getData() {
        if (mEggBiz != null) mEggBiz.getHammerEggWinningsLog();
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


    @Override
    public void requesting() {

    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (mActivity == null || mEggBiz == null) return;
        if (mEggBiz.UserEggWinningsLog.equals(type)) {
            refreshFinish();
            HnEggWinningsLogModel model = (HnEggWinningsLogModel) obj;
            if (model == null || model.getD() == null || model.getD().getList() == null) {
            } else {
                mData.clear();
                mData.addAll(model.getD().getList());
                mAdapter.notifyDataSetChanged();
            }
            showEmptyView();
        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (mActivity == null || mEggBiz == null) return;
        refreshFinish();
        showEmptyView();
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
