package com.yuyin.live.ui.mall.activity;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;

import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import com.control.TxPictureSelectControl;
import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.config.HnConstants;
import com.hn.library.control.HnUserControl;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.permission.HnCheckPermissionUtil;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.view.CustomLoadMoreView;
import com.hn.library.fresco.FrescoImageView;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.interfaces.OnResultCallbackSingleListener;
import com.reslibrarytwo.event.EventBusBean;
import com.reslibrarytwo.model.HnMallListModel;
import com.reslibrarytwo.model.HnMyDressUpModel;
import com.reslibrarytwo.model.HnUserHeadCerficationModel;
import com.yanzhenjie.permission.runtime.Permission;
import com.yuyin.live.R;
import com.yuyin.live.ui.bindphone.activity.HnBindPhoneHintActivity;
import com.yuyin.live.ui.mall.adapter.HnMallPersonalityTireMoreAdapter;
import com.yuyin.live.biz.HnMallBiz;

import com.yuyin.live.ui.mall.dialog.HnPersonalityFrameDialog;
import com.yuyin.live.ui.mall.fragment.HnPersonalityTireFragment;

import org.greenrobot.eventbus.EventBus;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;
import butterknife.OnClick;

/**
 * 用户头像框
 */

public class HnEditHeadAndFrameActivity extends BaseActivity implements BaseRequestStateListener {
    @BindView(R.id.mIvHead)
    FrescoImageView mIvHead;
    @BindView(R.id.mIvHeadWear)
    FrescoImageView mIvHeadWear;
    @BindView(R.id.mRecycler)
    RecyclerView mRecycler;
    @BindView(R.id.mTvState)
    TextView mTvState;

    private HnMallBiz mUserBiz;

    private boolean mInRoom;

    private int mPage = 1;
    private View mEmptyLayout;
    private List<HnMallListModel.DBean.ListBean> mData = new ArrayList<>();
    private HnMallPersonalityTireMoreAdapter mAdapter;

    private HnMyDressUpModel.DBean.UserAvatarFrameBean mFrameBean;

    public static void luncher(Activity activity, boolean inRoom) {
        activity.startActivity(new Intent(activity, HnEditHeadAndFrameActivity.class).putExtra("inRoom", inRoom));
    }

    @Override
    public int getContentViewId() {
        return R.layout.activity_edit_user_head_and_frame;
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {
        setShowBack(true);
        setTitle(R.string.head);
        setShowSubTitle(true);
        mInRoom = getIntent().getBooleanExtra("inRoom", false);
        mUserBiz = new HnMallBiz(this);
        mUserBiz.setListener(this);
        mSubtitle.setText(R.string.cancle_head_wear);
        mSubtitle.setOnClickListener(view -> {
            if (mFrameBean == null || "0".equals(mFrameBean.getOrnament_id())) {
                HnToastUtils.showToastShort("未选择头像装饰");
                return;
            }
            mUserBiz.editUserAvatarFrame("0");
        });
        initAdapter();


    }

    private void initAdapter() {
        mRecycler.setBackgroundColor(ContextCompat.getColor(this, R.color.main_color));
        mRecycler.setPadding(10, 0, 10, 0);
        mRecycler.setHasFixedSize(true);
        mRecycler.setLayoutManager(new GridLayoutManager(this, 3));
        mAdapter = new HnMallPersonalityTireMoreAdapter(mData, true);
        /**空数据*/
        mEmptyLayout = LayoutInflater.from(this).inflate(R.layout.empty_data_layout, (ViewGroup) mRecycler.getParent(), false);
        HnLoadingLayout mLoadLayout = mEmptyLayout.findViewById(R.id.mLoading);
        mLoadLayout.setEmptyText(HnUiUtils.getString(R.string.now_no_data));
        mLoadLayout.setStatus(HnLoadingLayout.Empty);

        mRecycler.setAdapter(mAdapter);
        mAdapter.getLoadMoreModule().setLoadMoreView(new CustomLoadMoreView());
        mAdapter.getLoadMoreModule().setPreLoadNumber(6);
        mAdapter.getLoadMoreModule().setOnLoadMoreListener(() -> {
            mPage += 1;
            getInitData();
        });
        mAdapter.setOnItemClickListener((adapter, view, position) -> {
            if (position >= mData.size()) return;
            mAdapter.setSelectItem(mData.get(position).getOrnament_id());
            HnPersonalityFrameDialog.getInstance(mData.get(position), false).setOnDialogCLickListener(() -> {
                if ("Y".equals(mData.get(position).getExpire_flg())) {
                    mPage = 1;
                    getInitData();
                } else {
                    if (mFrameBean == null)
                        mFrameBean = new HnMyDressUpModel.DBean.UserAvatarFrameBean();
                    mFrameBean.setOrnament_id(mData.get(position).getOrnament_id());
                    mFrameBean.setOrnament_name(mData.get(position).getOrnament_name());
                    mFrameBean.setOrnament_static_img(mData.get(position).getOrnament_static_img());
                    mFrameBean.setOrnament_source(mData.get(position).getOrnament_source());
                    mFrameBean.setOrnament_expire_time(mData.get(position).getOrnament_effective_day());
                    mFrameBean.setShow_time(mData.get(position).getShow_time());

                    HnUserControl.getInstance().getUserInfo().setUser_frame_source(mData.get(position).getOrnament_source());
                    HnUserControl.getInstance().getUserInfo().setUser_avatar_frame_svga(mData.get(position).getOrnament_svga_source());
                    EventBus.getDefault().post(new EventBusBean(0, HnConstants.RoomImMsg.Change_HeadWear_Success, ""));

                    updateUserFrame();
                }
            }).show(getFragmentManager(), "personalityFrame");
        });
    }

    @Override
    public void getInitData() {

        FrescoExtKt.setControllerDefUrl(mIvHead, HnUserControl.getInstance().getUserAvatar());


        mUserBiz.getAvatarCerfitcation(null);
        mUserBiz.getMyMallList(HnPersonalityTireFragment.PersonalityFrame, mPage);
    }


    @OnClick({R.id.mIvHead})
    public void onViewClicked(View view) {
        switch (view.getId()) {
            case R.id.mIvHead:
                checkPermission();
                break;
        }
    }

    private void checkPermission() {
        if (isFinishing()) return;
        if (!HnUserControl.getInstance().isHavePhone()) {
            HnBindPhoneHintActivity.luncher(this, "请先绑定手机号哦~");
            return;
        }
        HnCheckPermissionUtil.getInstance().setOnCheckPermissionListener(new HnCheckPermissionUtil.OnCheckPermissionListener() {
            @Override
            public void onGranted() {
                if (isFinishing()) return;

                TxPictureSelectControl.getInstance().selectPictureImage(HnEditHeadAndFrameActivity.this, true, true, true, false,
                        new OnResultCallbackSingleListener() {

                            @Override
                            public void onResult(LocalMedia result) {
                                if (!TextUtils.isEmpty(result.getCompressPath())) {
                                    FrescoExtKt.setControllerDefFile(mIvHead, result.getCompressPath());
                                    showDoing("", null);
                                    mUserBiz.uploadHead(result.getCompressPath());                        }
                            }

                            @Override
                            public void onCancel() {

                            }
                        });
            }

            @Override
            public void onDenied(String message) {
                if (isFinishing()) return;
                HnCheckPermissionUtil.getInstance().showToSettingDialog(HnEditHeadAndFrameActivity.this, message);

            }

            @Override
            public void rationale(boolean goPeimission) {

            }
        }).checkPermission(this, Permission.Group.STORAGE);


    }



    @Override
    public void requesting() {

    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (isFinishing() || mUserBiz == null) return;
        done();
        if (mUserBiz.EditAvatar.equals(type)) {
            if (!TextUtils.isEmpty(response)) {
                if (mIvHead != null) FrescoExtKt.setControllerDefUrl(mIvHead, response);
            }
            mUserBiz.getAvatarCerfitcation(response);
        } else if (mUserBiz.UserAvatarCerfication.equals(type)) {
            HnUserHeadCerficationModel model = (HnUserHeadCerficationModel) obj;
            FrescoExtKt.setControllerDefUrl(mIvHead, model.getD().getCertification_url());
            //允许值: 'C', 'Y', 'N'
            switch (model.getD().getCheck_flg()) {
                case "C":
                    setState(false);
                    break;
                case "N":
                    setState(true);
                    break;
                case "Y":
                default:
                    if (HnUserControl.getInstance().getUserInfo() != null) {
                        HnUserControl.getInstance().getUserInfo().setUser_avatar(model.getD().getCertification_url());
                    }
                    mTvState.setVisibility(View.GONE);
                    break;
            }

        } else if (mUserBiz.MallMyDressUpList.equals(type)) {
            HnMallListModel model = (HnMallListModel) obj;
            if (model == null || model.getD() == null || model.getD().getList() == null) {
                showEmptyView();
            } else {
                if (mPage == 1) mData.clear();
                mData.addAll(model.getD().getList());
                mAdapter.notifyDataSetChanged();
                showEmptyView();
            }
            HnUiUtils.setRefreshMode(mAdapter, mPage, 20, mData.size());

            mFrameBean = model.getD().getUser_avatar_frame();
            if (mPage == 1) {
                updateUserFrame();
                if (mFrameBean != null && !"0".equals(mFrameBean.getOrnament_id()) && mData.size() > 0) {
                    if (mAdapter != null) mAdapter.setSelectItem(mData.get(0).getOrnament_id());
                }
            }
        } else if (mUserBiz.MallEditAvatarFrame.equals(type)) {
            if ("0".equals(response)) {
                mFrameBean.setOrnament_id("0");
                updateUserFrame();
                mAdapter.setSelectItem("-1");
                HnUserControl.getInstance().getUserInfo().setUser_frame_source(null);
                HnUserControl.getInstance().getUserInfo().setUser_avatar_frame_svga(null);
                EventBus.getDefault().post(new EventBusBean(0, HnConstants.RoomImMsg.Change_HeadWear_Success, ""));
            }
        }
    }

    private void setState(boolean noPass) {
        if (!noPass) {
            mTvState.setVisibility(View.VISIBLE);
            mTvState.setText("头像审核中..");
            mTvState.setBackgroundColor(ContextCompat.getColor(this, R.color.message_auditing));
        } else {
            mTvState.setVisibility(View.VISIBLE);
            mTvState.setText("头像审核不通过，请重新上传");
            mTvState.setBackgroundColor(ContextCompat.getColor(this, R.color.message_audit_nopass));
        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (isFinishing() || mUserBiz == null) return;
        done();
        if (mUserBiz.EditAvatar.equals(type)) {
            HnToastUtils.showToastShort(msg);
        } else if (mUserBiz.MallMyDressUpList.equals(type)) {
            showEmptyView();
            HnUiUtils.setRefreshMode(mAdapter, mPage, 20, mData.size());
        } else {
            HnToastUtils.showToastShort(msg);
        }
    }

    /**
     * 没有直播列表数据时调用
     */
    public synchronized void showEmptyView() {
        if (mData == null || mData.size() < 1) {
            if (mAdapter != null && mEmptyLayout != null) {
                if ((ViewGroup) (mEmptyLayout.getParent()) != null)
                    ((ViewGroup) (mEmptyLayout.getParent())).removeView(mEmptyLayout);
                mAdapter.setEmptyView(mEmptyLayout);
            }
        }
    }

    private void updateUserFrame() {
        if (mIvHeadWear == null) return;
        if (mFrameBean == null || "0".equals(mFrameBean.getOrnament_id()) || TextUtils.isEmpty(mFrameBean.getOrnament_source())) {
            mIvHeadWear.setVisibility(View.GONE);
        } else {

            mIvHeadWear.setVisibility(View.VISIBLE);
            FrescoExtKt.setControllerHeadWear(mIvHeadWear, mFrameBean.getOrnament_source());
        }
    }
}
