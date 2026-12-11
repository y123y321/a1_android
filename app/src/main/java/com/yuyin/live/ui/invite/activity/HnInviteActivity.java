package com.yuyin.live.ui.invite.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.recyclerview.widget.LinearLayoutManager;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;

import com.hn.library.control.HnAppConfigUtil;
import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.base.adapter.BaseViewHolder;
import com.hn.library.base.adapter.CommRecyclerAdapter;
import com.hn.library.control.HnUserControl;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.recycler.HnLinearLayoutManager;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.recycler.HnMeaRecyclerView;
import com.reslibrarytwo.model.HnInviteInfoModel;
import com.umeng.socialize.ShareAction;
import com.umeng.socialize.UMShareAPI;
import com.yuyin.live.R;
import com.yuyin.live.ui.web.HnWebActivity;
import com.yuyin.live.ui.account.activity.HnInviteEarningsActivity;
import com.yuyin.live.biz.HnInviteBiz;
import com.yuyin.live.ui.user.dialog.HnShareDialog;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;
import butterknife.OnClick;

/**
 */

public class HnInviteActivity extends BaseActivity implements BaseRequestStateListener {
    @BindView(R.id.mTvEarning)
    TextView mTvEarning;
    @BindView(R.id.mTvPeople)
    TextView mTvPeople;
    @BindView(R.id.mRecycler)
    HnMeaRecyclerView mRecycler;
    @BindView(R.id.mLoading)
    HnLoadingLayout mLoading;

    private HnInviteInfoModel.DBean mBean;
    private List<HnInviteInfoModel.DBean.RuleBean> mData = new ArrayList<>();
    private CommRecyclerAdapter mAdapter;
    private HnInviteBiz mInviteBiz;

    private UMShareAPI mShareAPI = null;
    private ShareAction mShareAction;

    public static void actionStart(Context context){
        if (TextUtils.isEmpty(HnUserControl.getInstance().getUserInfo().getInvite_page_url())){
            HnToastUtils.showCenterToast("出错啦，请稍后再试");
            return;
        }
        HnWebActivity.luncher(context,"邀请好友",HnUserControl.getInstance().getUserInfo().getInvite_page_url(),"");
    }

    @Override
    public int getContentViewId() {
        return R.layout.activity_invite;
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {
        ((TextView) findViewById(R.id.mTvHint)).setText(getString(R.string.power_of_interpretation_in_service_hand, HnAppConfigUtil.getAppName()));
        setShowBack(true);
        setTitle(R.string.mine_invite_friend);
        mInviteBiz = new HnInviteBiz(this);
        mInviteBiz.setListener(this);
        mShareAPI = UMShareAPI.get(this);
        mShareAction = new ShareAction(this);
        mLoading.setEmptyText(HnUiUtils.getString(R.string.now_no_open));
        mLoading.setLoadViewState(HnLoadingLayout.Loading, mLoading);
        initAdapter();
    }

    private void initAdapter() {
        mAdapter = new CommRecyclerAdapter() {
            @Override
            protected void onBindView(BaseViewHolder holder, int position) {
                if (position >= mData.size()) return;
                holder.setTextViewText(R.id.mTvNum, (position + 1) + "");
                holder.setTextViewText(R.id.mTvContent, mData.get(position).getContent());
            }

            @Override
            protected int getLayoutID(int position) {
                return R.layout.adapter_invite_rule;
            }

            @Override
            public int getItemCount() {
                return mData.size();
            }
        };
        mRecycler.setLayoutManager(new HnLinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
        mRecycler.setNestedScrollingEnabled(false);
        mRecycler.setAdapter(mAdapter);
    }

    @Override
    public void getInitData() {
        mInviteBiz.getInviteInfo();

    }


    @OnClick({R.id.mLlEarning, R.id.mLlPeople, R.id.mTvShare})
    public void onViewClicked(View view) {
        switch (view.getId()) {
            case R.id.mLlEarning:
                openActivity(HnInviteEarningsActivity.class);
                break;
            case R.id.mLlPeople:
                openActivity(HnInvitePeopleActivity.class);
                break;
            case R.id.mTvShare:
                if (mBean == null || mBean.getShare() == null) return;
                HnShareDialog.newInstance(mShareAction, mBean.getShare().getTitle(), mBean.getShare().getContent(), mBean.getShare().getImage(),
                        mBean.getShare().getUrl(), HnShareDialog.ShareTypeDownload).show(getSupportFragmentManager(), "share");
                break;
        }
    }

    @Override
    public void requesting() {

    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (mInviteBiz == null || isFinishing()) return;
        if (mInviteBiz.InviteInfo.equals(type)) {
            HnInviteInfoModel model = (HnInviteInfoModel) obj;
            mBean = model.getD();
            setMessage();
        }
    }


    @Override
    public void requestFail(String type, int code, String msg) {
        if (mInviteBiz == null || isFinishing()) return;
        if (mInviteBiz.InviteInfo.equals(type)) {
            mLoading.setLoadViewState(HnLoadingLayout.Empty, mLoading);
        }
    }

    private void setMessage() {
        if (mBean == null) {
            mLoading.setLoadViewState(HnLoadingLayout.Empty, mLoading);
            return;
        }
        mLoading.setLoadViewState(HnLoadingLayout.Success, mLoading);

        mTvEarning.setText(mBean.getUser_cash() + "");
        mTvPeople.setText(mBean.getUser_invite_total() + "");
        mData.clear();
        mData.addAll(mBean.getRule());
        if (mAdapter != null) mAdapter.notifyDataSetChanged();
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        //将数据返给SDK处理
        UMShareAPI.get(this).onActivityResult(requestCode, resultCode, data);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        UMShareAPI.get(this).release();
    }
}
