package com.yuyin.live.ui.setting.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.hn.library.base.BaseActivity;
import com.hn.library.config.HnUrl;
import com.hn.library.config.NetConstant;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.okgocallback.JsonCallback;
import com.hn.library.utils.HnUiUtils;
import com.lzy.okgo.OkGo;
import com.reslibrarytwo.model.HnRealNameStateModel;
import com.yuyin.live.R;

import butterknife.BindView;
import butterknife.OnClick;

/**
 */
@Route(path = "/main/HnRealNameStateActivity", group = "app")
public class HnRealNameStateActivity extends BaseActivity {
    @BindView(R.id.mIvState)
    ImageView mIvState;
    @BindView(R.id.mTvTitle)
    TextView mTvTitle;
    @BindView(R.id.mTvContent)
    TextView mTvContent;
    @BindView(R.id.mTvRealName)
    TextView mTvRealName;
    @BindView(R.id.mTvCardId)
    TextView mTvCardId;
    @BindView(R.id.mTvCommit)
    TextView mTvCommit;
    @BindView(R.id.mLoading)
    HnLoadingLayout mLoadLayout;

    public static void luncher(Context activity){
        activity.startActivity(new Intent(activity,HnRealNameStateActivity.class));
    }
    @Override
    public int getContentViewId() {
        return R.layout.activity_real_name_state;
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {
        setTitle(R.string.real_name_authentication);
        setShowBack(true);
        mLoadLayout.setEmptyText(HnUiUtils.getString(R.string.now_no_real_name));
        mLoadLayout.setStatus(HnLoadingLayout.Loading);
    }

    @Override
    public void getInitData() {
        getRealNameMessage();
    }


    @OnClick({R.id.mTvCommit, R.id.mLoading})
    public void onViewClicked(View view) {
        switch (view.getId()) {
            case R.id.mTvCommit:
                openActivity(HnRealNameActivity.class);
                break;

        }
    }

    @Override
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        getInitData();
    }

    public void getRealNameMessage() {
        OkGo.<HnRealNameStateModel>post(NetConstant.setHttpUrl(HnUrl.USER_PROFILE_CENTIFICATION))
                .execute(new JsonCallback<HnRealNameStateModel>() {
                    @Override
                    public void onRequestSuccess(HnRealNameStateModel model, String response) {
                        if (isFinishing() || mLoadLayout == null) return;
                        mLoadLayout.setStatus(HnLoadingLayout.Success);
                        setMessage(model.getD());
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (isFinishing() || mLoadLayout == null) return;
                        mLoadLayout.setStatus(HnLoadingLayout.Empty);

                    }
                });
    }

    private void setMessage(HnRealNameStateModel.DBean bean) {
        if (bean == null) {
            mLoadLayout.setStatus(HnLoadingLayout.Empty);
            return;
        }
        if (!TextUtils.isEmpty(bean.getReal_name()) && bean.getReal_name().length() > 1) {
            for (int i = 1; i < bean.getReal_name().length() - 1; i++) {
                StringBuilder sb = new StringBuilder(bean.getReal_name());
                sb.replace(i, i + 1, "*");
                bean.setReal_name(sb.toString());
            }
            mTvRealName.setText(bean.getReal_name());
        } else {
            mTvRealName.setText(bean.getReal_name());
        }
        if (!TextUtils.isEmpty(bean.getId_number()) && bean.getId_number().length() > 7) {
            for (int i = 4; i < bean.getId_number().length() - 1; i++) {
                StringBuilder sb = new StringBuilder(bean.getId_number());
                sb.replace(i, i + 1, "*");
                bean.setId_number(sb.toString());
            }
            mTvCardId.setText(bean.getId_number());
        } else {
            mTvCardId.setText(bean.getId_number());
        }
//实名认证状态允许值: 'Y(审核通过)', 'N(没有提交)', 'C(审核中)', 'R(被拒绝)'
        if ("Y".equals(bean.getUser_certification_flg())) {
            mTvTitle.setText("实名认证成功");
            mTvContent.setVisibility(View.INVISIBLE);
            mTvCommit.setVisibility(View.GONE);
            mIvState.setImageResource(R.drawable.iocn_real_name_pass);
        } else if ("R".equals(bean.getUser_certification_flg())) {
            mTvTitle.setText("实名认证不通过，请重新提交");
            mTvContent.setText(bean.getRemark());
            mTvContent.setVisibility(View.VISIBLE);
            mTvCommit.setVisibility(View.VISIBLE);
            mIvState.setImageResource(R.drawable.iocn_real_name_no_pass);
        } else if ("C".equals(bean.getUser_certification_flg())) {
            mTvTitle.setText("实名认证审核中");
            mTvContent.setText(bean.getRemark());
            mTvContent.setVisibility(View.VISIBLE);
            mTvCommit.setVisibility(View.GONE);
            mIvState.setImageResource(R.drawable.iocn_real_name_applying);
        } else {
            openActivity(HnRealNameActivity.class);
            finish();
        }
    }
}
