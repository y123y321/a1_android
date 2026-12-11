package com.yuyin.live.ui.wall.dialog;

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
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.base.adapter.BaseViewHolder;
import com.hn.library.base.adapter.CommRecyclerAdapter;
import com.hn.library.recycler.HnLinearLayoutManager;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.yuyin.live.R;
import com.yuyin.live.biz.HnWallBiz;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import butterknife.Unbinder;


/**
 * 下单选择优惠券
 * Version:  1.0.0
 */

public class HnConfessionWallReportDialog extends AppCompatDialogFragment implements BaseRequestStateListener {

    private BaseActivity mActivity;
    private static HnConfessionWallReportDialog dialog;
    private List<String> mData = new ArrayList<>();
    private CommRecyclerAdapter mAdapter;
    @BindView(R.id.mRecycler)
    RecyclerView mRecycler;
    private Unbinder mUnbinder;
    private String mWallId;

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        if (mUnbinder != null) mUnbinder.unbind();
    }

    private HnWallBiz mWallBiz;

    public static HnConfessionWallReportDialog newInstance(String wallId) {
        dialog = new HnConfessionWallReportDialog();
        Bundle bundle = new Bundle();
        bundle.putString("wallId", wallId);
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
        mWallId = getArguments().getString("wallId");
        mWallBiz = new HnWallBiz(mActivity);
        mWallBiz.setListener(this);
        View view = View.inflate(mActivity, R.layout.dialog_confession_wall_report, null);
        mUnbinder = ButterKnife.bind(this, view);

        mData.add("政治敏感");
        mData.add("色情低俗");
        mData.add("广告骚扰");
        mData.add("人身攻击");
        mData.add("其他");

        mRecycler.setHasFixedSize(true);
        mRecycler.setLayoutManager(new HnLinearLayoutManager(mActivity, LinearLayoutManager.VERTICAL, false));
        mAdapter = new CommRecyclerAdapter() {
            @Override
            protected void onBindView(BaseViewHolder holder, int position) {
                if (position >= mData.size()) return;
                holder.setTextViewText(R.id.mTvContent, mData.get(position));
            }

            @Override
            protected int getLayoutID(int position) {
                return R.layout.adapter_confession_wall_report;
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
                if (position == mData.size() - 1) {
                    if (listener != null) listener.sureClick("");
                    dismiss();
                } else {
                    mWallBiz.report(mData.get(position), mWallId);
                }
            }
        });
        getData();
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


    private void getData() {
    }

    public HnConfessionWallReportDialog setOnItemClickListener(OnItemClickListener listener) {
        this.listener = listener;
        return dialog;
    }

    private OnItemClickListener listener;

    @Override
    public void requesting() {

    }

    @OnClick({R.id.mTvCancel})
    public void onViewClicked(View view) {
        switch (view.getId()) {
            case R.id.mTvCancel:
                dismissAllowingStateLoss();
                break;
        }

    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (mActivity == null || mWallBiz == null) return;
        if (mWallBiz.WallReport.equals(type)) {
            HnToastUtils.showToastShort(HnUiUtils.getString(R.string.report_success));
            dismissAllowingStateLoss();
        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (mActivity == null || mWallBiz == null) return;
        HnToastUtils.showToastShort(msg);
    }


    public interface OnItemClickListener {
        void sureClick(String skillId);
    }


    @Override
    public void show(FragmentManager manager, String tag) {
        try {
            //在每个add事务前增加一个remove事务，防止连续的add
            manager.beginTransaction().remove(this).commitAllowingStateLoss();
            super.show(manager, "wallReport");
        } catch (Exception e) {
            //同一实例使用不同的tag会异常,这里捕获一下
            e.printStackTrace();
        }

    }


}
