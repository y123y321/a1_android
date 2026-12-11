package com.yuyin.live.ui.permission;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.hn.library.base.BaseActivity;
import com.hn.library.base.adapter.BaseViewHolder;
import com.hn.library.base.adapter.CommRecyclerAdapter;
import com.hn.library.base.adapter.OnItemClickListener;
import com.hn.library.config.HnConstants;
import com.hn.library.dialog.CommDialog;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.permission.HnCheckPermissionUtil;
import com.hn.library.recycler.HnLinearLayoutManager;
import com.hn.library.utils.HnNotificationUtil;
import com.hn.library.utils.HnUiUtils;
import com.yuyin.live.R;
import com.yuyin.live.ui.community.activity.HnCommunityLookMaxImageActivity;

import java.util.ArrayList;

import butterknife.BindView;
import butterknife.OnClick;


public class TxMessagePermissionSettingActivity extends BaseActivity {
    @BindView(R.id.mTvNotifyOpen)
    TextView mTvNotifyOpen;
    @BindView(R.id.mTvNotifyOpened)
    TextView mTvNotifyOpened;
    @BindView(R.id.mTvWindowOpen)
    TextView mTvWindowOpen;
    @BindView(R.id.mTvWindowOpened)
    TextView mTvWindowOpened;
    @BindView(R.id.mTvWhiteOpen)
    TextView mTvWhiteOpen;
    @BindView(R.id.mTvWhiteOpened)
    TextView mTvWhiteOpened;
    @BindView(R.id.mRecycler)
    RecyclerView mRecycler;

    private CommRecyclerAdapter mAdapter;
    private ArrayList<String> mData = new ArrayList<>();

    @Override
    public int getContentViewId() {
        return R.layout.tx_activity_message_permission_setting;
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {
        setTitle(R.string.message_permission_setting);
        setShowBack(true);
    }

    @Override
    public void getInitData() {
        mData.clear();
        //push_close
//        switch (PushRegisterSet.getSupportPushPlatform(this)) {
//            case PushConstants.PushPlatform.PLATFORM_XIAOMI:
//                mData.add("https://tiantong-1259630769.file.myqcloud.com/phoneback/xiaomi1.png");
//                mData.add("https://tiantong-1259630769.file.myqcloud.com/phoneback/xiaomi2.png");
//                mData.add("https://tiantong-1259630769.file.myqcloud.com/phoneback/xiaomi3.png");
//                break;
//            case PushConstants.PushPlatform.PLATFORM_HUAWEI:
//                mData.add("https://tiantong-1259630769.file.myqcloud.com/phoneback/huawei1.png");
//                mData.add("https://tiantong-1259630769.file.myqcloud.com/phoneback/huawei2.png");
//                break;
//            case PushConstants.PushPlatform.PLATFORM_OPPO:
//                mData.add("https://tiantong-1259630769.file.myqcloud.com/phoneback/oppo1.png");
//                mData.add("https://tiantong-1259630769.file.myqcloud.com/phoneback/oppo2.png");
//                mData.add("https://tiantong-1259630769.file.myqcloud.com/phoneback/oppo3.png");
//                break;
//            case PushConstants.PushPlatform.PLATFORM_VIVO:
//                mData.add("https://tiantong-1259630769.file.myqcloud.com/phoneback/vivo1.png");
//                mData.add("https://tiantong-1259630769.file.myqcloud.com/phoneback/vivo2.png");
//                mData.add("https://tiantong-1259630769.file.myqcloud.com/phoneback/vivo3.png");
//                mData.add("https://tiantong-1259630769.file.myqcloud.com/phoneback/vivo4.png");
//                break;
//            case PushConstants.PushPlatform.PLATFORM_FLYME:
//            default:
                mData.add("https://tiantong-1259630769.file.myqcloud.com/phoneback/meizu1.png");
                mData.add("https://tiantong-1259630769.file.myqcloud.com/phoneback/meizu2.png");
                mData.add("https://tiantong-1259630769.file.myqcloud.com/phoneback/meizu3.png");
//                break;

//        }

        mAdapter = new CommRecyclerAdapter() {
            @Override
            protected void onBindView(BaseViewHolder holder, int position) {
                if (position >= mData.size()) return;
                FrescoExtKt.setControllerMax(holder.getView(R.id.mIvImg),mData.get(position));
            }

            @Override
            protected int getLayoutID(int position) {
                return R.layout.tx_adapter_message_permission_setting;
            }

            @Override
            public int getItemCount() {
                return mData.size();
            }
        };
        mRecycler.setHasFixedSize(true);
        mRecycler.setLayoutManager(new HnLinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));
        mRecycler.setAdapter(mAdapter);
        mAdapter.setOnItemClickListener(new OnItemClickListener() {
            @Override
            public void onItemClick(int position) {
                HnCommunityLookMaxImageActivity.luncher(TxMessagePermissionSettingActivity.this, mData, 0);
            }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        checkNotificationOpen(false);
        checkWhiteOpen();
//        checkWindowOpen();
    }

    /**
     * 是否开始通知
     *
     * @param isApply
     */
    private void checkNotificationOpen(boolean isApply) {
        HnCheckPermissionUtil.getInstance().setOnCheckPermissionListener(new HnCheckPermissionUtil.OnCheckPermissionListener() {
            @Override
            public void onGranted() {
                if (mTvNotifyOpen != null) mTvNotifyOpen.setVisibility(View.GONE);
                if (mTvNotifyOpened != null) mTvNotifyOpened.setVisibility(View.VISIBLE);
            }

            @Override
            public void onDenied(String message) {
                if (mTvNotifyOpen != null) mTvNotifyOpen.setVisibility(View.VISIBLE);
                if (mTvNotifyOpened != null) mTvNotifyOpened.setVisibility(View.GONE);
            }

            @Override
            public void rationale(boolean goPeimission) {
                if (mTvNotifyOpen != null) mTvNotifyOpen.setVisibility(View.VISIBLE);
                if (mTvNotifyOpened != null) mTvNotifyOpened.setVisibility(View.GONE);
            }
        }).checkNotificationPermissions(this, isApply);
    }

    /**
     * 是否开启电池优化
     */
    private void checkWhiteOpen() {
        if (TxWhiteListAndBatterySetting.haveIgnoreBatteryOptimization(this)) {
            if (mTvWhiteOpen != null) mTvWhiteOpen.setVisibility(View.GONE);
            if (mTvWhiteOpened != null) mTvWhiteOpened.setVisibility(View.VISIBLE);
        } else {
            if (mTvWhiteOpen != null) mTvWhiteOpen.setVisibility(View.VISIBLE);
            if (mTvWhiteOpened != null) mTvWhiteOpened.setVisibility(View.GONE);
        }
    }

    /**
     * 悬浮窗是否开启
     */
    private void checkWindowOpen() {
        if (OverlayPermissionCheck.getInstance().checkRequestResult(this)) {
            if (mTvWindowOpen != null) mTvWindowOpen.setVisibility(View.GONE);
            if (mTvWindowOpened != null) mTvWindowOpened.setVisibility(View.VISIBLE);
        } else {
            if (mTvWindowOpen != null) mTvWindowOpen.setVisibility(View.VISIBLE);
            if (mTvWindowOpened != null) mTvWindowOpened.setVisibility(View.GONE);
        }
    }

    @OnClick({R.id.mTvNotifyOpen, R.id.mTvWindowOpen, R.id.mTvWhiteOpen, R.id.mTvBackOpen})
    public void onViewClicked(View view) {
        switch (view.getId()) {
            case R.id.mTvNotifyOpen:
                HnNotificationUtil.toSetting(this);
                break;
            case R.id.mTvWindowOpen:
                OverlayPermissionCheck.getInstance().toOpenOverly(this);
                break;
            case R.id.mTvWhiteOpen:
                TxWhiteListAndBatterySetting.openIgnoreBatteryOptimization(this);
                break;
            case R.id.mTvBackOpen:
                CommDialog.newInstance(this)
                        .setContent(String.format(HnUiUtils.getString(R.string.please_open_start_hint), HnUiUtils.getString(R.string.app_name), HnUiUtils.getString(R.string.app_name)))
                        .setClickTwoListener(new CommDialog.TwoSelDialog() {
                            @Override
                            public void leftClick() {

                            }

                            @Override
                            public void rightClick() {
                                TxWhiteListAndBatterySetting.enterWhiteListSetting(TxMessagePermissionSettingActivity.this);
                            }
                        })
                        .show();
                break;
        }
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        checkRequestResult(requestCode);
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        checkRequestResult(requestCode);
    }

    private CommDialog mPermissionDialog;

    private void checkRequestResult(int requestCode) {
        if (HnConstants.IntegerNum.Permission_Type_ALERT_WINDOW == requestCode
                || HnConstants.IntegerNum.Permission_Type_OVERLAY == requestCode) {
            if (OverlayPermissionCheck.getInstance().checkRequestResult(this)) {
                if (mPermissionDialog != null && mPermissionDialog.isShowing())
                    mPermissionDialog.dismiss();
            } else {
                if (mPermissionDialog == null)
                    mPermissionDialog = CommDialog.newInstance(this).setClickListen(new CommDialog.TwoSelDialog() {
                        @Override
                        public void leftClick() {

                        }

                        @Override
                        public void rightClick() {
                            OverlayPermissionCheck.getInstance().toOpenOverly(TxMessagePermissionSettingActivity.this);
                        }
                    }).setCanceledOnOutside(false)
                            .setContent((R.string.open_overlay_can_min_window));
                if (mPermissionDialog.isShowing()) mPermissionDialog.dismiss();
                mPermissionDialog.showDialog();
            }
        }
    }

}
