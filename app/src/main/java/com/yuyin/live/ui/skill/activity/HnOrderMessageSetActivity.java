package com.yuyin.live.ui.skill.activity;

import android.os.Bundle;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;

import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.config.HnUrl;
import com.hn.library.config.NetConstant;
import com.hn.library.dialog.CommDialog;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.okgocallback.HnHashMap;
import com.hn.library.okgocallback.JsonCallback;
import com.hn.library.permission.HnCheckPermissionUtil;
import com.hn.library.recycler.HnLinearLayoutManager;
import com.hn.library.refresh.PtrClassicFrameLayout;
import com.hn.library.refresh.PtrDefaultHandler;
import com.hn.library.refresh.PtrFrameLayout;
import com.hn.library.utils.HnNotificationUtil;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.view.image.HnImageView;
import com.lzy.okgo.OkGo;
import com.reslibrarytwo.model.HnMineSkillModel;
import com.reslibrarytwo.model.HnUserInfoEditModel;
import com.yuyin.live.R;
import com.yuyin.live.ui.skill.adapter.HnOrderMessageSetAdapter;
import com.yuyin.live.biz.HnSkillBiz;
import com.yuyin.live.ui.chat.dialog.HnOpenNotificationDialog;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;

public class HnOrderMessageSetActivity extends BaseActivity implements BaseRequestStateListener {
    @BindView(R.id.recyclerview)
    RecyclerView mRecycler;
    @BindView(R.id.ptr_refresh)
    PtrClassicFrameLayout mRefresh;
    @BindView(R.id.loading)
    HnLoadingLayout mLoadLayout;

    private List<HnMineSkillModel.DBean.ListBean> mData = new ArrayList<>();
    private HnOrderMessageSetAdapter mAdapter;
    private HnSkillBiz mSkillBiz;
    private HnImageView mIvSysOpen;
    private boolean openNotify = false;
    private String mSysOpen = "N";

    @Override
    public int getContentViewId() {
        return R.layout.common_layout;
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {
        setTitle(R.string.order_message_setting);
        setShowBack(true);
        mSkillBiz = new HnSkillBiz(this);
        mSkillBiz.setListener(this);
        initListener();
    }

    private void initListener() {
        mRefresh.setMode(PtrFrameLayout.Mode.REFRESH);
        setLoadViewState(HnLoadingLayout.Success, mLoadLayout);
        mLoadLayout.setOnReloadListener(v -> {
            getInitData();
        });
        mRefresh.setPtrHandler(new PtrDefaultHandler() {
            @Override
            public void onRefreshBegin(PtrFrameLayout frame) {
                getInitData();
            }
        });
        mRecycler.setBackgroundColor(ContextCompat.getColor(this, R.color.main_color));
        mRecycler.setLayoutManager(new HnLinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
        mAdapter = new HnOrderMessageSetAdapter(mData);
        mRecycler.setAdapter(mAdapter);

        View footer = LayoutInflater.from(this).inflate(R.layout.layout_footer_order_message_set, null);
        mIvSysOpen = footer.findViewById(R.id.mIvSysOpen);
        mIvSysOpen.setSelected("Y".equals(mSysOpen));
        mIvSysOpen.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if ("Y".equals(mSysOpen)) {
                    setSystemNotify("N");
                } else {
                    if (!openNotify) {
                        CommDialog.newInstance(HnOrderMessageSetActivity.this).setClickListen(new CommDialog.TwoSelDialog() {
                            @Override
                            public void leftClick() {
                                setSystemNotify("Y");
                            }

                            @Override
                            public void rightClick() {
                                setCheckNotification(true);
                                setSystemNotify("Y");
                            }
                        }).setContent("接收派单通知需要开启通知权限哦~").showDialog();
                    } else {
                        setSystemNotify("Y");
                    }
                }
            }
        });
        mAdapter.addFooterView(footer);

        mAdapter.setOnItemChildClickListener((adapter, view, position) -> {
            if (position >= mData.size()) return;
            switch (view.getId()) {
                case R.id.mIvOpen:
                    if ("Y".equals(mData.get(position).getTechnician_receive_flg())) {
                        mSkillBiz.setOrderMessage(mData.get(position).getTechnician_id(), "N", position);
                    } else if (!"Y".equals(mData.get(position).getTechnician_open_flg())) {
                        CommDialog.newInstance(this).setClickListen(new CommDialog.TwoSelDialog() {
                            @Override
                            public void leftClick() {

                            }

                            @Override
                            public void rightClick() {
//                                mSkillBiz.getChangeSkillOpenState(mData.get(position).getTechnician_id(), position);
                                mSkillBiz.setOrderMessage(mData.get(position).getTechnician_id(), "Y", position);
                            }
                        }).setContent("是否在技能管理内开启技能并在派单中心接收此技能派单消息").showDialog();
                    } else {
                        mSkillBiz.setOrderMessage(mData.get(position).getTechnician_id(), "Y", position);
                    }
                    break;
            }
        });

    }

    private void setSystemNotify(String flg) {
        HnHashMap param = new HnHashMap();
        param.put("receive_order_demand_notice_flg", flg);
        OkGo.<HnUserInfoEditModel>post(NetConstant.setHttpUrl(HnUrl.SAVE_USER_INFO))
                .params(param)
                .isMultipart(true)
                .execute(new JsonCallback<HnUserInfoEditModel>() {
                    @Override
                    public void onRequestSuccess(HnUserInfoEditModel model, String response) {
                        if (isFinishing() || mIvSysOpen == null) return;
                        mSysOpen = flg;
                        mIvSysOpen.setSelected("Y".equals(mSysOpen));
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (isFinishing() || mIvSysOpen == null) return;
                        HnToastUtils.showToastShort(msg);
                    }
                });
    }

    private void setCheckNotification(boolean isApply) {
        HnCheckPermissionUtil.getInstance().setOnCheckPermissionListener(new HnCheckPermissionUtil.OnCheckPermissionListener() {
            @Override
            public void onGranted() {
                openNotify = true;
            }

            @Override
            public void onDenied(String message) {
                openNotify = false;
                if (isApply) {
                    HnOpenNotificationDialog.getInstance().setOnDialogCLickListener(() -> HnNotificationUtil.toSetting(HnOrderMessageSetActivity.this))
                            .show(getFragmentManager(), "notify");
                }

            }

            @Override
            public void rationale(boolean goPeimission) {
                if (isApply) {
                    HnOpenNotificationDialog.getInstance().setOnDialogCLickListener(() -> HnNotificationUtil.toSetting(HnOrderMessageSetActivity.this))
                            .show(getFragmentManager(), "notify");
                }

            }
        }).checkNotificationPermissions(this, isApply);
    }

    @Override
    public void getInitData() {
        mSkillBiz.getMySkillManager();
    }

    @Override
    protected void onResume() {
        super.onResume();
        setCheckNotification(false);
    }

    @Override
    public void requesting() {

    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (isFinishing() || mSkillBiz == null) return;
        done();
        if (mSkillBiz.SkillMineManager.equals(type)) {
            closeRefresh(mRefresh);
            HnMineSkillModel model = (HnMineSkillModel) obj;
            if (model == null || model.getD() == null || model.getD().getList() == null) {
            } else {
                mData.clear();
                mData.addAll(model.getD().getList());
            }
            mSysOpen=model.getD().getUser_receive_order_demand_notice_flg();
            mAdapter.notifyDataSetChanged();
            if(mIvSysOpen!=null)mIvSysOpen.setSelected("Y".equals(mSysOpen));
            setLoadViewState(HnLoadingLayout.Success, mLoadLayout);
        } else if (mSkillBiz.OrderMessageSet.equals(type)) {
            int pos = Integer.parseInt(response);
            if (pos >= mData.size()) return;
            mData.get(pos).setTechnician_receive_flg("Y".equals(mData.get(pos).getTechnician_receive_flg()) ? "N" : "Y");
            mAdapter.notifyItemChanged(pos);
        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (isFinishing() || mSkillBiz == null) return;
        done();
        if (mSkillBiz.SkillMineManager.equals(type)) {
            HnToastUtils.showToastShort(msg);
            closeRefresh(mRefresh);
            setLoadViewState(HnLoadingLayout.Success, mLoadLayout);
        }
    }
}
