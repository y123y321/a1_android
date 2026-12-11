package com.yuyin.live.room.activity;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;


import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.base.adapter.BaseViewHolder;
import com.hn.library.base.adapter.CommRecyclerAdapter;
import com.hn.library.base.adapter.OnItemClickListener;
import com.hn.library.control.HnUserControl;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.utils.HnUtils;
import com.hn.library.fresco.FrescoImageView;
import com.hn.library.view.edit.HnSkinTextView;
import com.opensource.svgaplayer.SVGAImageView;
import com.reslibrarytwo.model.TtUserMessageDialogModel;
import com.yuyin.live.R;
import com.yuyin.live.biz.HnRoomBiz;
import com.yuyin.live.room.TtRoomConstans;
import com.yuyin.live.room.dialog.HnRoomUserMsgDialog;
import com.yuyin.live.room.model.TtRoomMessageInfoModel;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;
import butterknife.OnClick;

/**
 * 房间信息
 */

public class HnRoomMessageActivity extends BaseActivity implements BaseRequestStateListener {
    @BindView(R.id.mIvBg)
    ImageView mIvBg;
    @BindView(R.id.mSVGARoomBg)
    SVGAImageView mSVGARoomBg;
    @BindView(R.id.mViewTop)
    View mViewTop;
    @BindView(R.id.mIvRoomCover)
    FrescoImageView mIvRoomCover;
    @BindView(R.id.mTvRoomName)
    TextView mTvRoomName;
    @BindView(R.id.mTvRoomID)
    TextView mTvRoomID;
    @BindView(R.id.mTvRoomNum)
    TextView mTvRoomNum;
    @BindView(R.id.mTvRoomCollect)
    TextView mTvRoomCollect;
    @BindView(R.id.mTvRoomGift)
    HnSkinTextView mTvRoomGift;
    @BindView(R.id.mIvRoomHostHead)
    FrescoImageView mIvRoomHostHead;
    @BindView(R.id.mRecyclerAdmin)
    RecyclerView mRecyclerAdmin;
    @BindView(R.id.mRecyclerBlack)
    RecyclerView mRecyclerBlack;
    @BindView(R.id.mTvSubTitle)
    AppCompatTextView mTvSubTitle;
    @BindView(R.id.mLoading)
    HnLoadingLayout mLoading;

    private List<TtRoomMessageInfoModel.DBean.AdminListBean> mAdminData = new ArrayList<>();
    private List<TtRoomMessageInfoModel.DBean.AdminListBean> mBlackData = new ArrayList<>();
    private CommRecyclerAdapter mAdminAdapter, mBlackAdapter;

    private HnRoomBiz mRoomBiz;
    private TtRoomMessageInfoModel.DBean mRoomMessage;
    private String mRoomId;
    private String roomBg;
    private String roomBgSvga;

    private boolean mIsHost = false;
    private String mMineRole = TtRoomConstans.ROOM_ROLE_ADMIN;

    public static void luncher(Activity activity, String roomId,String roomBg,String roomBgSvga) {
        activity.startActivity(new Intent(activity, HnRoomMessageActivity.class)
                .putExtra("roomId", roomId)
                .putExtra("roomBg", roomBg)
                .putExtra("roomBgSvga", roomBgSvga)
        );
    }

    @Override
    public int getContentViewId() {
        return R.layout.activity_room_message;
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {
        setImmersionStatue();
        setShowTitleBar(false);
        mRoomId = getIntent().getStringExtra("roomId");
        roomBg = getIntent().getStringExtra("roomBg");
        roomBgSvga = getIntent().getStringExtra("roomBgSvga");
        mRoomBiz = new HnRoomBiz(this);
        mRoomBiz.setListener(this);
        addRelateStatusBar(mViewTop);
        mLoading.setEmptyText(HnUiUtils.getString(R.string.now_no_room_message));
        mLoading.setErrorText(HnUiUtils.getString(R.string.now_no_room_message));
        mLoading.setOnReloadListener(new HnLoadingLayout.OnReloadListener() {
            @Override
            public void onReload(View v) {
                if (mRoomBiz != null) mRoomBiz.getRoomMessageInfo(mRoomId);
            }
        });
        setLoadViewState(HnLoadingLayout.Loading, mLoading);
        initAdapter();
        initListener();

    }


    @Override
    public void getInitData() {

    }

    @Override
    protected void onResume() {
        super.onResume();
        if (mRoomBiz != null) mRoomBiz.getRoomMessageInfo(mRoomId);
        if (mSvgaAnimPause && mSVGARoomBg != null && mSVGARoomBg.getVisibility() == View.VISIBLE) {
            mSvgaAnimPause = false;
            mSVGARoomBg.startAnimation();
        }
    }

    private void initAdapter() {
        mAdminAdapter = new CommRecyclerAdapter() {
            @Override
            protected void onBindView(BaseViewHolder holder, int position) {
                if (position >= mAdminData.size()) return;
                if ("-1".equals(mAdminData.get(position).getUser_id())) {
                    FrescoExtKt.setControllerDefRes(holder.getView(R.id.mIvImg), R.drawable.icon_room_message_add);
                } else {
                    FrescoExtKt.setControllerDefStatic(holder.getView(R.id.mIvImg), mAdminData.get(position).getUser_avatar());
                }
            }

            @Override
            protected int getLayoutID(int position) {
                return R.layout.adapter_room_message_admin;
            }

            @Override
            public int getItemCount() {
                return mAdminData.size();
            }
        };
        mRecyclerAdmin.setLayoutManager(new GridLayoutManager(this, 5));
        mRecyclerAdmin.setHasFixedSize(true);
        mRecyclerAdmin.setAdapter(mAdminAdapter);
        mRecyclerAdmin.setNestedScrollingEnabled(false);


        mBlackAdapter = new CommRecyclerAdapter() {
            @Override
            protected void onBindView(BaseViewHolder holder, int position) {
                if (position >= mBlackData.size()) return;
                if ("-1".equals(mBlackData.get(position).getUser_id())) {
                    FrescoExtKt.setControllerDefRes(holder.getView(R.id.mIvImg), R.drawable.icon_room_message_add);
                } else {
                    FrescoExtKt.setControllerDefStatic(holder.getView(R.id.mIvImg), mBlackData.get(position).getUser_avatar());
                }
            }

            @Override
            protected int getLayoutID(int position) {
                return R.layout.adapter_room_message_admin;
            }

            @Override
            public int getItemCount() {
                return mBlackData.size();
            }
        };
        mRecyclerBlack.setLayoutManager(new GridLayoutManager(this, 5));
        mRecyclerBlack.setHasFixedSize(true);
        mRecyclerBlack.setAdapter(mBlackAdapter);
        mRecyclerBlack.setNestedScrollingEnabled(false);
    }

    private void initListener() {
        mBlackAdapter.setOnItemClickListener(new OnItemClickListener() {
            @Override
            public void onItemClick(int position) {
                if (position >= mBlackData.size() || mRoomMessage == null) return;
                if ("-1".equals(mBlackData.get(position).getUser_id())) {
                    HnRoomMessageOperationActivity.luncher(
                            HnRoomMessageActivity.this,
                            mRoomId, true,
                            mRoomMessage.getRoom().getRoom_category(),
                            mRoomMessage.getRoom().getRoom_background(),
                            roomBg,roomBgSvga
                    );
                } else {
                    showUserDialog(position, true);
                }
            }
        });
        mAdminAdapter.setOnItemClickListener(new OnItemClickListener() {
            @Override
            public void onItemClick(int position) {
                if (position >= mAdminData.size() || position < 0 || mRoomMessage == null) return;
                if ("-1".equals(mAdminData.get(position).getUser_id())) {
                    HnRoomMessageOperationActivity.luncher(HnRoomMessageActivity.this, mRoomId, false, mRoomMessage.getRoom().getRoom_category(), mRoomMessage.getRoom().getRoom_background(),roomBg,roomBgSvga);
                } else {
                    showUserDialog(position, false);
                }
            }
        });


    }

    private void showUserDialog(int position, boolean isBack) {
        if (isFinishing()) return;
        showDoing("", null);
        HnUserControl.getInstance().getRoomUserCardMessage(isBack ? mBlackData.get(position).getUser_id() : mAdminData.get(position).getUser_id(), mRoomId, new HnUserControl.OnUserFollowListener() {
            @Override
            public void onSuccess(String uid, String state, Object obj) {
                if (isFinishing()) return;
                done();
                if (isBack) {
                    if (position >= mBlackData.size()) return;
                } else {
                    if (position >= mAdminData.size()) return;
                }
                HnRoomUserMsgDialog.newInstance((TtUserMessageDialogModel.DBean) obj,
                        isBack ? mBlackData.get(position).getUser_id() : mAdminData.get(position).getUser_id(), mRoomId,
                        false)
                        .setOnUserMsgClickListener(new HnRoomUserMsgDialog.OnUserMsgClickListener() {
                            @Override
                            public void onClick(String type, String userId) {
                                if (HnRoomUserMsgDialog.UserBlack.equals(type)) {
                                    if (position >= mBlackData.size()) return;
                                    mBlackData.remove(position);
                                    if (mBlackAdapter != null) mBlackAdapter.notifyDataSetChanged();
                                } else if (HnRoomUserMsgDialog.UserAdmin.equals(type)) {
                                    if (position >= mAdminData.size()) return;
                                    mAdminData.remove(position);
                                    if (mAdminAdapter != null) mAdminAdapter.notifyDataSetChanged();
                                }
                            }
                        }).show(getSupportFragmentManager(), "userMessageDialog");
            }

            @Override
            public void onError(int errCode, String msg) {
                if (isFinishing()) return;
                done();
                HnToastUtils.showToastShort(msg);
            }
        });

    }

    @OnClick({R.id.mIvBtnBack, R.id.mTvSubTitle, R.id.mIvRoomHostHead, R.id.mTvRoomGift})
    public void onViewClicked(View view) {
        switch (view.getId()) {
            case R.id.mTvRoomGift:
                if (mRoomMessage == null || mRoomMessage.getRoom() == null
                        || !"Y".equals(mRoomMessage.getRoom().getRoom_sign_flg())
                )
                    return;
                if(TtRoomConstans.userIsManage(mRoomMessage.getRoom().getOwner_role_flg())){
                    HnRoomEarningsActivity.luncher(this, mRoomId,"");
                }


                break;
            case R.id.mIvBtnBack:
                finish();
                break;
            case R.id.mTvSubTitle:
                HnRoomSetMessageActivity.luncher(this, mRoomId, true);
                break;
            case R.id.mIvRoomHostHead:
                if (mRoomMessage == null || mRoomMessage.getOwner() == null) return;
                showUserDialog(mRoomMessage.getOwner().getUser_id());
                break;
        }
    }

    private void showUserDialog(String userId) {
        showDoing("", null);
        HnUserControl.getInstance().getRoomUserCardMessage(userId, mRoomId, new HnUserControl.OnUserFollowListener() {
            @Override
            public void onSuccess(String uid, String state, Object obj) {
                if (isFinishing()) return;
                done();
                HnRoomUserMsgDialog.newInstance((TtUserMessageDialogModel.DBean) obj, userId, mRoomId, true)
                        .setOnUserMsgClickListener((type, userName) -> {
                        }).show(getSupportFragmentManager(), "userMessageDialog");
            }

            @Override
            public void onError(int errCode, String msg) {
                if (isFinishing()) return;
                done();
                HnToastUtils.showToastShort(msg);
            }
        });


    }

    @Override
    public void requesting() {

    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (isFinishing() || mRoomBiz == null) return;
        if (mRoomBiz.RoomMessageInfo.equals(type)) {

            TtRoomMessageInfoModel model = (TtRoomMessageInfoModel) obj;
            mRoomMessage = model.getD();
            setMessage();
        }
    }


    @Override
    public void requestFail(String type, int code, String msg) {
        if (isFinishing() || mRoomBiz == null) return;
        if (mRoomBiz.RoomMessageInfo.equals(type)) {
            setLoadViewState(HnLoadingLayout.Error, mLoading);
            HnToastUtils.showCenterToast( msg);
        }

    }

    private void setMessage() {
        if (isFinishing() || mRoomMessage == null || mRoomMessage.getRoom() == null) {
            setLoadViewState(HnLoadingLayout.Empty, mLoading);
            return;
        }
        if (TtRoomConstans.userIsOwner(mRoomMessage.getRoom().getOwner_role_flg()) && "Y".equals(mRoomMessage.getRoom().getRoom_sign_flg())) {
            mTvRoomGift.setCompoundDrawablesWithIntrinsicBounds(R.drawable.icon_room_message_gift, 0, R.drawable.icon_room_to_earn, 0);
        } else {
            mTvRoomGift.setLeftDrawable(R.drawable.icon_room_message_gift);
        }
        setLoadViewState(HnLoadingLayout.Success, mLoading);
        TtRoomConstans.setRoomBg(mIvBg, mSVGARoomBg, roomBg,roomBgSvga);

        mMineRole = mRoomMessage.getRoom().getOwner_role_flg();
        mIsHost = ("Y".equals(mRoomMessage.getRoom().getHost_flg())) ? true : false;

        mTvRoomName.setText(mRoomMessage.getRoom().getRoom_name());
        mTvRoomID.setText(mRoomMessage.getRoom().getRoom_number());
        mTvRoomNum.setText(HnUtils.setNoPoint(mRoomMessage.getRoom().getRoom_online_count()));
        mTvRoomCollect.setText(HnUtils.setNoPoint(mRoomMessage.getRoom().getRoom_total_collect()));
        mTvRoomGift.setText(mRoomMessage.getRoom().getRoom_total_coin());

        FrescoExtKt.setControllerDefUrl(mIvRoomCover, mRoomMessage.getRoom().getRoom_cover(),FrescoExtKt.Width_Size_Max);
        FrescoExtKt.setControllerDefUrlNoPlace( mIvRoomHostHead, mRoomMessage.getOwner().getUser_avatar());

        mAdminData.clear();
        mAdminData.addAll(mRoomMessage.getAdmin_list());
        if (TtRoomConstans.userIsOwner(mMineRole) || TtRoomConstans.userIsSuperAdmin(mMineRole)) {
            mAdminData.add(new TtRoomMessageInfoModel.DBean.AdminListBean("-1"));
        }
        if (mAdminAdapter != null) mAdminAdapter.notifyDataSetChanged();


        mBlackData.clear();
        mBlackData.addAll(mRoomMessage.getBlack_list());
        if (TtRoomConstans.userIsManage(mMineRole)) {
            mBlackData.add(new TtRoomMessageInfoModel.DBean.AdminListBean("-1"));
        }
        if (mBlackAdapter != null) mBlackAdapter.notifyDataSetChanged();

        if (TtRoomConstans.userIsManage(mMineRole)) {
            mTvSubTitle.setVisibility(View.VISIBLE);
        }
    }

    private boolean mSvgaAnimPause = false;

    @Override
    protected void onPause() {
        super.onPause();
        if (mSVGARoomBg != null && mSVGARoomBg.getVisibility() == View.VISIBLE) {
            mSvgaAnimPause = true;
            mSVGARoomBg.stopAnimation();
        }

    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (mSVGARoomBg != null && mSVGARoomBg.getVisibility() == View.VISIBLE) {
            mSVGARoomBg.stopAnimation();
            mSVGARoomBg.clearAnimation();
        }
        if ( mIvBg != null){
           mIvBg.setImageDrawable(null);
        }
    }
}
