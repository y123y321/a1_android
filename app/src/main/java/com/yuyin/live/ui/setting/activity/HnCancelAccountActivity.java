package com.yuyin.live.ui.setting.activity;

import android.os.Bundle;

import androidx.recyclerview.widget.RecyclerView;
import android.view.View;
import android.widget.TextView;

import com.hn.library.base.BaseActivity;
import com.hn.library.base.adapter.BaseViewHolder;
import com.hn.library.base.adapter.CommRecyclerAdapter;
import com.hn.library.config.HnConstants;
import com.hn.library.config.HnUrl;
import com.hn.library.config.NetConstant;
import com.hn.library.dialog.CommDialog;
import com.hn.library.manager.HnAppManager;
import com.hn.library.okgocallback.JsonCallback;
import com.hn.library.recycler.HnLinearLayoutManager;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.lzy.okgo.OkGo;
import com.reslibrarytwo.model.BaseResponseModel;
import com.reslibrarytwo.model.HnAllAppModel;
import com.hn.library.im.TCLoginMgr;
import com.yuyin.live.HnMainActivity;
import com.yuyin.live.R;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;

/**
 */

public class HnCancelAccountActivity extends BaseActivity {

    @BindView(R.id.mTvCancelAccount)
    TextView mTvCancelAccount;

    @BindView(R.id.mRecycler)
    RecyclerView mRecycler;

    private List<HnAllAppModel.DBean.MessageBean> mData = new ArrayList<>();
    private CommRecyclerAdapter mAdapter;

    @Override
    public int getContentViewId() {
        return R.layout.activity_cancel_account;
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {
        setTitle(R.string.cancel_account);
        setShowBack(true);
        initAdapter();
    }

    private void initAdapter() {
        mAdapter = new CommRecyclerAdapter() {
            @Override
            protected void onBindView(BaseViewHolder holder, int position) {
                if (position >= mData.size()) return;
                TextView tvTitle = holder.getView(R.id.tvTitle);
                TextView tvContent = holder.getView(R.id.tvContent);
                tvTitle.setText(mData.get(position).getTitle());
                tvContent.setText(mData.get(position).getContent());
            }

            @Override
            protected int getLayoutID(int position) {
                return R.layout.adapter_all_app;
            }

            @Override
            public int getItemCount() {
                return mData.size();
            }
        };

        mRecycler.setLayoutManager(new HnLinearLayoutManager(this));
        mRecycler.setHasFixedSize(true);
        mRecycler.setAdapter(mAdapter);
    }

    @Override
    public void getInitData() {
        getAppData();
    }

    private void getAppData() {
        OkGo.<HnAllAppModel>post(NetConstant.setHttpUrl(HnUrl.USER_PROFILE_WEITTENOFFINFO))
                .execute(new JsonCallback<HnAllAppModel>() {
                    @Override
                    public void onRequestSuccess(HnAllAppModel model, String response) {
                        if (isFinishing()) return;
                        if (model.getD().getMessage() != null) {
                            mData.clear();
                            mData.addAll(model.getD().getMessage());
                            if (mAdapter != null) mAdapter.notifyDataSetChanged();
                            if (mTvCancelAccount != null){
                                mTvCancelAccount.setOnClickListener(new View.OnClickListener() {
                                    @Override
                                    public void onClick(View v) {
                                        CommDialog.newInstance(HnCancelAccountActivity.this).setClickListen(new CommDialog.TwoSelDialog() {
                                            @Override
                                            public void leftClick() {

                                            }

                                            @Override
                                            public void rightClick() {
                                                cancelAccount();
                                            }
                                        })
                                                .setContent(HnUiUtils.getString(R.string.cancel_account_can_not_login))
                                                .showDialog();
                                    }
                                });
                            }
                        }
                    }


                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (isFinishing()) return;
                        HnToastUtils.showCenterToast(msg);
                    }
                });

    }

    private void cancelAccount() {
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.USER_PROFILE_WEITTENOFF))
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (isFinishing()) return;
                        TCLoginMgr.getInstance().imLogout();
                        HnConstants.clearCacheData();
                        HnAppManager.getInstance().finishActivity(HnSettingActivity.class);
                        HnAppManager.getInstance().finishActivity(HnMainActivity.class);
                        openActivity(HnCancelAccountSuccessActivity.class);
                        finish();
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (isFinishing()) return;
                        HnToastUtils.showToastShort(msg);
                    }
                });

    }
}
