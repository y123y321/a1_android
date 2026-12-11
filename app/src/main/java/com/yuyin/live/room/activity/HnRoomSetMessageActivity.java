package com.yuyin.live.room.activity;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.control.TxPictureSelectControl;
import com.coorchice.library.SuperTextView;

import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.base.adapter.BaseViewHolder;
import com.hn.library.base.adapter.CommRecyclerAdapter;
import com.hn.library.config.HnConstants;
import com.hn.library.control.HnUpLoadPhotoControl;
import com.hn.library.control.HnUserControl;
import com.hn.library.dialog.HnTipDialog;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.permission.HnCheckPermissionUtil;
import com.hn.library.recycler.HnLinearLayoutManager;
import com.hn.library.utils.HnSystemUtils;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.fresco.FrescoImageView;
import com.hn.library.view.edit.HnEditText;
import com.hn.library.view.roundbutton.RoundButton;
import com.jakewharton.rxbinding2.view.RxView;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.interfaces.OnResultCallbackSingleListener;
import com.reslibrarytwo.bean.HnRoomSetBean;
import com.reslibrarytwo.event.EventBusBean;
import com.reslibrarytwo.model.HnRoomSetMessageModel;
import com.yanzhenjie.permission.runtime.Permission;
import com.yuyin.live.R;
import com.yuyin.live.biz.HnRoomBiz;

import com.yuyin.live.room.TtRoomConstans;
import com.yuyin.live.room.adapter.HnRoomBackgroundAdapter;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

import butterknife.BindView;
import butterknife.OnClick;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;

/**
 * 设置自己房间信息
 */

public class HnRoomSetMessageActivity extends BaseActivity implements BaseRequestStateListener {
    @BindView(R.id.mEtName)
    HnEditText mEtName;
    @BindView(R.id.mIvImg)
    FrescoImageView mIvImg;
    @BindView(R.id.mRecyclerBg)
    RecyclerView mRecyclerBg;
    @BindView(R.id.mRbPublic)
    RadioButton mRbPublic;
    @BindView(R.id.mRbEncrypt)
    RadioButton mRbEncrypt;
    @BindView(R.id.mRgPwd)
    RadioGroup mRgPwd;
    @BindView(R.id.mEtPwd)
    HnEditText mEtPwd;
    @BindView(R.id.mRbRowModel)
    RadioButton mRbRowModel;
    @BindView(R.id.mRbFreedomModel)
    RadioButton mRbFreedomModel;
    @BindView(R.id.mRgModel)
    RadioGroup mRgModel;
    @BindView(R.id.mRbTurnon)
    RadioButton mRbTurnon;
    @BindView(R.id.mRbTurnoff)
    RadioButton mRbTurnoff;

    @BindView(R.id.mRbLeaveModeOff)
    RadioButton mRbLeaveModeOff;
    @BindView(R.id.mRbLeaveModeOn)
    RadioButton mRbLeaveModeOn;

    @BindView(R.id.mRgState)
    RadioGroup mRgState;
    @BindView(R.id.mRgLeaveModeState)
    RadioGroup mRgLeaveModeState;
    @BindView(R.id.mRecyclerTip)
    RecyclerView mRecyclerTip;
    @BindView(R.id.mLoading)
    HnLoadingLayout mLoading;
    @BindView(R.id.mLlPwd)
    LinearLayout mLlPwd;
    @BindView(R.id.mLlPwdChose)
    LinearLayout mLlPwdChose;
    @BindView(R.id.mLlOpenState)
    LinearLayout mLlOpenState;


    @BindView(R.id.mRgHeartState)
    RadioGroup mRgHeartState;
    @BindView(R.id.mRbHeartOpen)
    RadioButton mRbHeartOpen;
    @BindView(R.id.mRbHeartClose)
    RadioButton mRbHeartClose;
    @BindView(R.id.mLlMicModel)
    LinearLayout mLlMicModel;
    @BindView(R.id.mLlOpenHeart)
    LinearLayout mLlOpenHeart;

    @BindView(R.id.mTvImageState)
    SuperTextView mTvImageState;
    @BindView(R.id.mImageStateBg)
    SuperTextView mImageStateBg;

    private String mRoomId;

    private HnRoomBiz mRoomBiz;
    private HnRoomSetMessageModel.DBean mRoomBean;
    private CommRecyclerAdapter mTipAdapter;
    private HnRoomBackgroundAdapter mBgAdapter;
    //    private List<HnRoomSetMessageModel.DBean.RoomBackgroundListBean> mRoomBgData = new ArrayList<>();
    private List<HnRoomSetBean> mRoomTipData = new ArrayList<>();
    private String mRoomTipItem = TtRoomConstans.ROOM_CATE_NORMAL;
    private boolean mChangePwd = false;

    public static void luncher(Activity activity, String roomId) {
        luncher(activity, roomId, false);
    }

    public static void luncher(Activity activity, String roomId, boolean inTheRoom) {
        activity.startActivity(new Intent(activity, HnRoomSetMessageActivity.class)
                .putExtra("roomId", roomId).putExtra("inTheRoom", inTheRoom));
    }

    @Override
    public int getContentViewId() {
        return R.layout.activity_set_room_message;
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {
        if (EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }
        setMainColorTitleBar();
        setShowBack(true);
        setShowTitleBar(true);
        setTitle(R.string.room_message_set);
        setShowSubTitle(true);
        mRoomId = getIntent().getStringExtra("roomId");
        mRoomBiz = new HnRoomBiz(this);
        mRoomBiz.setListener(this);
        mSubtitle.setTextColor(ContextCompat.getColor(this, R.color.comm_text_color_black));
        mSubtitle.setText(R.string.save);

        RxView.clicks(mSubtitle)
                .throttleFirst(1200, TimeUnit.MILLISECONDS)
                .subscribe(new Observer<Object>() {
                    @Override
                    public void onSubscribe(@NonNull Disposable d) {
                    }

                    @Override
                    public void onNext(@NonNull Object o) {
                        if (mRoomBean == null) return;
                        HnSystemUtils.hideSoftInput(mEtName);
                        HnSystemUtils.hideSoftInput(mEtPwd);
                        if (TextUtils.isEmpty(mEtName.getText().toString().trim())) {
                            HnToastUtils.showCenterToast(HnUiUtils.getString(R.string.please_input_you_room_name));
                            return;
                        }
                        if (mEtName.getText().toString().trim().length() < 4 || mEtName.getText().toString().trim().length() > 20) {
                            HnToastUtils.showCenterToast(HnUiUtils.getString(R.string.room_name_length_hint));
                            return;
                        }


//                        if (!mRoomBgData.isEmpty()) {
//                            for (int i = 0; i < mRoomBgData.size(); i++) {
//                                if ("Y".equals(mRoomBgData.get(i).getSelected())) {
//                                    roomBgId = mRoomBgData.get(i).getRoom_background_id();
//                                    break;
//                                }
//                            }
//                        } else {
//
//                        }
                        String roomBgId = "";
                        String roomBgUrl="";
                        if(mBgAdapter.haveSelect()){
                            if(mBgAdapter.getSelectPos()==0){
                                roomBgUrl=mBgAdapter.getItem(0).getRoom_background_url();
                                roomBgId = String.valueOf(mRoomBean.getRoom_background()) ;
                            }else {
                                roomBgId = mBgAdapter.getItem(mBgAdapter.getSelectPos()).getRoom_background_id();
                            }
                        }else {
                            roomBgId = String.valueOf(mRoomBean.getRoom_background()) ;
                        }

                        if (TextUtils.isEmpty(roomBgId)&&TextUtils.isEmpty(roomBgUrl)) {
                            HnToastUtils.showBottomToast("请选择房间背景~");
                            return;
                        }
                        if(TtRoomConstans.ROOM_CATE_PATTED.equals(mRoomTipItem)
                                &&TtRoomConstans.ROOM_MODEL_AUTH.equals(mRoomBean.getRoom_live_model())){
                            HnToastUtils.showCenterToast("拍拍厅只能设置自由麦模式");
                            return;
                        }
                        if(TtRoomConstans.ROOM_CATE_BIDING.equals(mRoomTipItem)
                                &&TtRoomConstans.ROOM_MODEL_FREE.equals(mRoomBean.getRoom_live_model())){
                            HnToastUtils.showCenterToast("拍卖厅只能设置排麦模式");
                            return;
                        }

                        if (mChangePwd) {
                            if ("Y".equals(mRoomBean.getRoom_auth_flg()) && TextUtils.isEmpty(mEtPwd.getText().toString().trim())) {
                                HnToastUtils.showCenterToast(HnUiUtils.getString(R.string.please_set_your_room_pwd));
                                return;
                            }
                            if ("Y".equals(mRoomBean.getRoom_auth_flg()) && mEtPwd.getText().toString().trim().length() < 6) {
                                HnToastUtils.showCenterToast(HnUiUtils.getString(R.string.room_pwd_length_hint));
                                return;
                            }
                            if (mEtPwd.getText().toString().trim().contains("*")) {
                                HnToastUtils.showCenterToast(HnUiUtils.getString(R.string.please_input_true_pwd_and_six_number));
                                return;
                            }
                            mRoomBiz.updateRoomSetMessage(mRoomId, mEtName.getText().toString().trim(),
                                    mRoomBean.getRoom_cover(), roomBgId,
                                    mRoomBean.getRoom_auth_flg(), mEtPwd.getText().toString().trim(),
                                    mRoomBean.getRoom_live_model(), mRoomBean.getRoom_open_flg(),
                                    mRoomTipItem, mRoomBean.getRoom_heart_stat_open_flg(),
                                    mRoomBean.getRoom_offline_mode_flg(),roomBgUrl
                            );
                        } else {
                            mRoomBiz.updateRoomSetMessage(mRoomId, mEtName.getText().toString().trim(),
                                    mRoomBean.getRoom_cover(), roomBgId,
                                    mRoomBean.getRoom_auth_flg(), "",
                                    mRoomBean.getRoom_live_model(), mRoomBean.getRoom_open_flg(),
                                    mRoomTipItem, mRoomBean.getRoom_heart_stat_open_flg(),
                                    mRoomBean.getRoom_offline_mode_flg(),roomBgUrl
                            );
                        }
                    }

                    @Override
                    public void onError(@NonNull Throwable e) {
                    }

                    @Override
                    public void onComplete() {
                    }
                });


        mLoading.setEmptyText(HnUiUtils.getString(R.string.now_no_room_set_wait_try));
        setLoadViewState(HnLoadingLayout.Loading, mLoading);
        mRoomTipData.clear();

//        mRoomTipData.add(new HnRoomSetBean(HnUiUtils.getString(R.string.making_friends), TtRoomConstans.ROOM_CATE_FRIEND));
//        mRoomTipData.add(new HnRoomSetBean(HnUiUtils.getString(R.string.radio), TtRoomConstans.ROOM_CATE_RADIO));
        mRoomTipData.add(new HnRoomSetBean(HnUiUtils.getString(R.string.music), TtRoomConstans.ROOM_CATE_MUSIC));
        mRoomTipData.add(new HnRoomSetBean(HnUiUtils.getString(R.string.normal_chat), TtRoomConstans.ROOM_CATE_NORMAL));
//        mRoomTipData.add(new HnRoomSetBean(HnUiUtils.getString(R.string.team_battles), TtRoomConstans.ROOM_CATE_TEAMBATTLES));
//        mRoomTipData.add(new HnRoomSetBean(HnUiUtils.getString(R.string.room_order), TtRoomConstans.ROOM_CATE_ORDER));
//        mRoomTipData.add(new HnRoomSetBean(HnUiUtils.getString(R.string.small_circle), TtRoomConstans.ROOM_SMALL_CIRCLE));
//        mRoomTipData.add(new HnRoomSetBean("拍拍厅", TtRoomConstans.ROOM_CATE_PATTED));
//        mRoomTipData.add(new HnRoomSetBean("拍卖厅", TtRoomConstans.ROOM_CATE_BIDING));

        initAdapter();
        initListener();
        mEtName.setFocusable(true);
        mEtName.setFocusableInTouchMode(true);
    }


    @Override
    public void getInitData() {
        mRoomBiz.getRoomSetMessage(mRoomId);
    }

    private void initListener() {
        mRgPwd.setOnCheckedChangeListener((group, checkedId) -> {
            switch (checkedId) {
                case R.id.mRbEncrypt:
                    if (mRoomBean != null) mRoomBean.setRoom_auth_flg("Y");
                    if (mLlPwd != null) mLlPwd.setVisibility(View.VISIBLE);
                    break;
                case R.id.mRbPublic:
                    if (mRoomBean != null) mRoomBean.setRoom_auth_flg("N");
                    if (mLlPwd != null) mLlPwd.setVisibility(View.GONE);
                    HnSystemUtils.hideSoftInput(mEtPwd);
                    break;
            }
        });

        mRgModel.setOnCheckedChangeListener((group, checkedId) -> {
            switch (checkedId) {
                case R.id.mRbFreedomModel:
                    if (mRoomBean != null)
                        mRoomBean.setRoom_live_model(TtRoomConstans.ROOM_MODEL_FREE);
                    break;
                case R.id.mRbRowModel:
                    if (mRoomBean != null)
                        mRoomBean.setRoom_live_model(TtRoomConstans.ROOM_MODEL_AUTH);
                    break;
            }
        });

        mRgState.setOnCheckedChangeListener((group, checkedId) -> {
            switch (checkedId) {
                case R.id.mRbTurnoff:
                    if (mRoomBean != null) mRoomBean.setRoom_open_flg("N");
                    break;
                case R.id.mRbTurnon:
                    if (mRoomBean != null) mRoomBean.setRoom_open_flg("Y");
                    break;
            }
        });
        mRgLeaveModeState.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(RadioGroup group, int checkedId) {
                switch (checkedId) {
                    case R.id.mRbLeaveModeOff:
                        if (mRoomBean != null) mRoomBean.setRoom_offline_mode_flg("0");
                        break;
                    case R.id.mRbLeaveModeOn:
                        if (mRoomBean != null) mRoomBean.setRoom_offline_mode_flg("1");
                        break;
                }
            }
        });

        mRgHeartState.setOnCheckedChangeListener((group, checkedId) -> {
            switch (checkedId) {
                case R.id.mRbHeartOpen:
                    if (mRoomBean != null) mRoomBean.setRoom_heart_stat_open_flg("Y");
                    break;
                case R.id.mRbHeartClose:
                    if (mRoomBean != null) mRoomBean.setRoom_heart_stat_open_flg("N");
                    break;
            }
        });

        mEtPwd.setOnTouchListener((v, event) -> {
            mChangePwd = true;
            mEtPwd.setText("");
            return false;
        });
    }

    private void initAdapter() {
        mRecyclerBg.setLayoutManager(new HnLinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false) {
            @Override
            public boolean canScrollVertically() {
                return false;
            }
        });
        mRecyclerBg.setNestedScrollingEnabled(false);
        mBgAdapter = new HnRoomBackgroundAdapter(new ArrayList<>());
        mRecyclerBg.setAdapter(mBgAdapter);
        mBgAdapter.setOnItemClickListener(new com.chad.library.adapter.base.listener.OnItemClickListener() {
            @Override
            public void onItemClick(@NonNull BaseQuickAdapter<?, ?> adapter, @NonNull View view, int position) {
                if (position == 0) {
                   checkPermission(false);
                } else {
                    mBgAdapter.setSelectPos(position);
                    try {
                        mRecyclerBg.scrollToPosition(position);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }


            }
        });


        mRecyclerTip.setLayoutManager(new HnLinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false) {
            @Override
            public boolean canScrollVertically() {
                return false;
            }
        });
        mRecyclerTip.setNestedScrollingEnabled(false);
        mTipAdapter = new CommRecyclerAdapter() {
            @Override
            protected void onBindView(BaseViewHolder holder, int position) {
                if (position >= mRoomTipData.size()) return;
                RoundButton mTvTip = holder.getView(R.id.mTvTip);
                mTvTip.setText(mRoomTipData.get(position).getName());
                if (mRoomTipItem.equals(mRoomTipData.get(position).getType())) {
                    mTvTip.setBtnBackgroundColor(ContextCompat.getColor(HnRoomSetMessageActivity.this, R.color.main_color_theme_tra_80));
                    mTvTip.setTextColor(ContextCompat.getColor(HnRoomSetMessageActivity.this, R.color.main_color_theme));

                } else {
                    mTvTip.setTextColor(ContextCompat.getColor(HnRoomSetMessageActivity.this, R.color.comm_text_color_black_hs));
                    mTvTip.setBtnBackgroundColor(0xfff5f5f5);
                }
                holder.getView(R.id.mTvTip).setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        mRoomTipItem = mRoomTipData.get(position).getType();
                        setRoomSetData();

                        notifyDataSetChanged();
                        if (mBgAdapter != null) mBgAdapter.notifyDataSetChanged();

                    }
                });
            }

            @Override
            protected int getLayoutID(int position) {
                return R.layout.adapter_set_room_message_tip;
            }

            @Override
            public int getItemCount() {
                return mRoomTipData.size();
            }
        };
        mRecyclerTip.setAdapter(mTipAdapter);
    }

    private ArrayList<HnRoomSetMessageModel.DBean.RoomBackgroundListBean> mFilterBg = new ArrayList();

    private void setRoomSetData() {
        switch (mRoomTipItem) {
            case TtRoomConstans.ROOM_CATE_TEAMBATTLES:
            case TtRoomConstans.ROOM_CATE_FRIEND:
                mLlMicModel.setVisibility(View.GONE);
                mLlOpenHeart.setVisibility(View.GONE);
                mRbHeartOpen.setChecked(true);
                mRbRowModel.setChecked(true);
                if (mRoomBean != null) {
                    mRoomBean.setRoom_heart_stat_open_flg("Y");
                    mRoomBean.setRoom_live_model(TtRoomConstans.ROOM_MODEL_AUTH);
                }

                break;
            case TtRoomConstans.ROOM_CATE_RADIO:
                mLlMicModel.setVisibility(View.GONE);
                mLlOpenHeart.setVisibility(View.VISIBLE);
                mRbRowModel.setChecked(true);
                if (mRoomBean != null)
                    mRoomBean.setRoom_live_model(TtRoomConstans.ROOM_MODEL_AUTH);

                break;
            case TtRoomConstans.ROOM_CATE_ORDER:
                mLlMicModel.setVisibility(View.GONE);
                mRbRowModel.setChecked(true);
                mLlOpenHeart.setVisibility(View.VISIBLE);
//                mRbHeartClose.setChecked(true);
                if (mRoomBean != null) {
//                    mRoomBean.setRoom_heart_stat_open_flg("N");
                    mRoomBean.setRoom_live_model(TtRoomConstans.ROOM_MODEL_AUTH);
                }
                break;
            case TtRoomConstans.ROOM_CATE_NORMAL:
            case TtRoomConstans.ROOM_CATE_MUSIC:
            default:
                mLlMicModel.setVisibility(View.VISIBLE);
                mLlOpenHeart.setVisibility(View.VISIBLE);
                break;
        }

        if (mRoomBean != null && !mRoomBean.getRoom_background_list().isEmpty()) {
            int pos = -1;//是否有Y
            mFilterBg.clear();
            mFilterBg.add(new HnRoomSetMessageModel.DBean.RoomBackgroundListBean("-1"));
            for (int i = 0; i < mRoomBean.getRoom_background_list().size(); i++) {
                if (mRoomBean.getRoom_background_list().get(i).getRoom_categorys().contains(mRoomTipItem)) {
                    mFilterBg.add(mRoomBean.getRoom_background_list().get(i));
                    if ("Y".equals(mRoomBean.getRoom_background_list().get(i).getSelected())) {
                        pos = mFilterBg.size()-1;
                    }
                }
            }
            mBgAdapter.setList(mFilterBg);
            if (pos == -1 && mFilterBg.size() > 1) {
                mBgAdapter.setSelectPos(1);
                mRecyclerBg.scrollToPosition(1);
            } else {
                mBgAdapter.setSelectPos(pos);
                mRecyclerBg.scrollToPosition(pos);
            }


        }
    }

    @OnClick(R.id.mIvImg)
    public void onViewClicked() {
        checkPermission(true);
    }

    @Override
    public void requesting() {

    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (isFinishing() || mRoomBiz == null) return;
        if (mRoomBiz.RoomSetMessage.equals(type)) {
            setLoadViewState(HnLoadingLayout.Success, mLoading);
            HnRoomSetMessageModel model = (HnRoomSetMessageModel) obj;
            mRoomBean = model.getD();
            setMessage();
        } else if (mRoomBiz.RoomUpdateMessage.equals(type)) {
            setTipDialog(response, HnTipDialog.Builder.ICON_TYPE_SUCCESS, () -> {
                if (isFinishing()) return;
                if (getIntent().getBooleanExtra("inTheRoom", false)) {
                    finish();
                } else {
                    HnRoomSetMessageModel model = (HnRoomSetMessageModel) obj;
                    HnUserControl.getInstance().setUserRoomId(model.getD().getRoom_id());
                    HnRoomEnterActivity.luncher(HnRoomSetMessageActivity.this, model.getD().getRoom_id(),
                            false, HnUserControl.getInstance().getUserId(), null);
                }
            });
        }
    }


    @Override
    public void requestFail(String type, int code, String msg) {
        if (isFinishing() || mRoomBiz == null) return;
        if (mRoomBiz.RoomSetMessage.equals(type)) {
            setLoadViewState(HnLoadingLayout.Empty, mLoading);
            setNetwork(mLoading);
        } else if (mRoomBiz.RoomUpdateMessage.equals(type)) {
            HnToastUtils.showCenterToast(msg);
        }
    }

    /**
     * 设置信息
     */
    private void setMessage() {
        if (mRoomBean == null) {
            setLoadViewState(HnLoadingLayout.Empty, mLoading);
            return;
        }

        mEtName.setText(mRoomBean.getRoom_name());
        if ("Y".equals(mRoomBean.getRoom_cover_check_status())) {
            FrescoExtKt.setControllerDefUrl(mIvImg, mRoomBean.getRoom_cover(), FrescoExtKt.Width_Size_Max);
            mImageStateBg.setVisibility(View.GONE);
            mTvImageState.setVisibility(View.GONE);
        } else {
            FrescoExtKt.setControllerDefUrl(mIvImg, mRoomBean.getRoom_cover_check_image());
            mImageStateBg.setVisibility(View.VISIBLE);
            mTvImageState.setVisibility(View.VISIBLE);
            if ("C".equals(mRoomBean.getRoom_cover_check_status())) {
                mTvImageState.setText(R.string.under_review);
                mTvImageState.setSolid(ContextCompat.getColor(this, R.color.message_auditing));
                mImageStateBg.setSolid(ContextCompat.getColor(this, R.color.message_auditing_tra));
            } else {
                mTvImageState.setText("审核失败");
                mTvImageState.setSolid(ContextCompat.getColor(this, R.color.message_audit_nopass));
                mImageStateBg.setSolid(ContextCompat.getColor(this, R.color.message_audit_nopass_tra));
            }
        }

        if ("Y".equals(mRoomBean.getShow_room_password())) {
//            mLlPwdChose.setVisibility(View.VISIBLE);
            if (TtRoomConstans.userIsManage(mRoomBean.getOwner_role_flg())) {
                mLlPwd.setVisibility(View.VISIBLE);
                mLlPwdChose.setVisibility(View.VISIBLE);
            } else {
                mLlPwd.setVisibility(View.GONE);
                mLlPwdChose.setVisibility(View.GONE);
            }
        }else {
            mLlPwdChose.setVisibility(View.GONE);
        }



        if (TtRoomConstans.userIsSuperOrOwner(mRoomBean.getOwner_role_flg())) {
            mLlOpenState.setVisibility(View.VISIBLE);
        } else {
            mLlOpenState.setVisibility(View.GONE);
        }


        if ("Y".equals(mRoomBean.getRoom_auth_flg())) {
            mRbEncrypt.setChecked(true);
            mLlPwd.setVisibility(View.VISIBLE);
            mEtPwd.setText("******");
        } else {
            mRbPublic.setChecked(true);
            mLlPwd.setVisibility(View.GONE);
        }


        if (TtRoomConstans.ROOM_MODEL_FREE.equals(mRoomBean.getRoom_live_model())) {
            mRbFreedomModel.setChecked(true);
        } else {
            mRbRowModel.setChecked(true);
        }
        if ("Y".equals(mRoomBean.getRoom_open_flg())) {
            mRbTurnon.setChecked(true);
        } else {
            mRbTurnoff.setChecked(true);
        }

        if ("1".equals(mRoomBean.getRoom_offline_mode_flg())) {
            mRbLeaveModeOn.setChecked(true);
        } else {
            mRbLeaveModeOff.setChecked(true);
        }

        if ("Y".equals(mRoomBean.getRoom_heart_stat_open_flg())) {
            mRbHeartOpen.setChecked(true);
        } else {
            mRbHeartClose.setChecked(true);
        }

        mRoomTipItem = mRoomBean.getRoom_category();
        if (TextUtils.isEmpty(mRoomTipItem)) {
            mRoomTipItem = TtRoomConstans.ROOM_CATE_NORMAL;
            mRoomBean.setRoom_category(mRoomTipItem);
        }
        if (mTipAdapter != null) mTipAdapter.notifyDataSetChanged();
        switch (mRoomTipItem) {
            case TtRoomConstans.ROOM_CATE_FRIEND:
                mRecyclerTip.scrollToPosition(0);
                break;
            case TtRoomConstans.ROOM_CATE_RADIO:
                mRecyclerTip.scrollToPosition(1);
                break;
            case TtRoomConstans.ROOM_CATE_MUSIC:
                mRecyclerTip.scrollToPosition(2);
                break;
            case TtRoomConstans.ROOM_CATE_TEAMBATTLES:
                mRecyclerTip.scrollToPosition(4);
                break;
            case TtRoomConstans.ROOM_CATE_ORDER:
                mRecyclerTip.scrollToPosition(5);
                break;
            case TtRoomConstans.ROOM_SMALL_CIRCLE:
                mRecyclerTip.scrollToPosition(6);
                break;
            case TtRoomConstans.ROOM_CATE_NORMAL:
                break;
            default:
                mRecyclerTip.scrollToPosition(3);
                break;
        }

        setRoomSetData();
        mRecyclerBg.scrollToPosition(0);
    }


    private void checkPermission(boolean isHead) {
        if (isFinishing()) return;
        HnCheckPermissionUtil.getInstance().setOnCheckPermissionListener(new HnCheckPermissionUtil.OnCheckPermissionListener() {
            @Override
            public void onGranted() {
                if (isFinishing()) return;
                if (isHead) {
                    TxPictureSelectControl.getInstance().selectPictureImage(HnRoomSetMessageActivity.this, true, true, true, false,
                            new OnResultCallbackSingleListener() {
                                @Override
                                public void onResult(LocalMedia result) {
                                    String imagePath = result == null ? "" : result.getAvailablePath();
                                    if (!TextUtils.isEmpty(imagePath)) {
                                        showDoing("", null);
                                        HnUpLoadPhotoControl.getTenSign(imagePath, HnUpLoadPhotoControl.UploadImage,
                                                HnUpLoadPhotoControl.TYPE_Room, new HnUpLoadPhotoControl.UpStutaListener() {
                                                    @Override
                                                    public void uploadSuccess(String key, Object token, int type) {
                                                        if (isFinishing()) return;
                                                        done();
                                                        if (mImageStateBg != null)
                                                            mImageStateBg.setVisibility(View.GONE);
                                                        if (mRoomBean != null)
                                                            mRoomBean.setRoom_cover(key);
                                                        if (mIvImg != null)
                                                            FrescoExtKt.setControllerDefUrl(mIvImg, key);
                                                    }

                                                    @Override
                                                    public void uploadProgress(int progress) {

                                                    }

                                                    @Override
                                                    public void uploadError(int code, String msg) {
                                                        if (isFinishing()) return;
                                                        done();
                                                        HnToastUtils.showCenterToast("上传失败");
                                                    }
                                                });

                                    } else {
                                        HnToastUtils.showCenterToast("图片处理失败，请重新选择");
                                    }
                                }

                                @Override
                                public void onCancel() {

                                }
                            });
                } else {
                    TxPictureSelectControl.getInstance().selectPictureImage(HnRoomSetMessageActivity.this, true, 9, 16, 560, 940, 512, true, false, false,
                            new OnResultCallbackSingleListener() {
                                @Override
                                public void onResult(LocalMedia result) {
                                    String imagePath = result == null ? "" : result.getAvailablePath();
                                    if (!TextUtils.isEmpty(imagePath)) {
                                        showDoing("", null);
                                        HnUpLoadPhotoControl.getTenSign(imagePath, HnUpLoadPhotoControl.UploadImage,
                                                HnUpLoadPhotoControl.TYPE_Room, new HnUpLoadPhotoControl.UpStutaListener() {
                                                    @Override
                                                    public void uploadSuccess(String key, Object token, int type) {
                                                        if (isFinishing()) return;
                                                        done();
                                                        mBgAdapter.getItem(0).setRoom_background_url(key);
                                                        mBgAdapter.setSelectPos(0);
                                                    }

                                                    @Override
                                                    public void uploadProgress(int progress) {

                                                    }

                                                    @Override
                                                    public void uploadError(int code, String msg) {
                                                        if (isFinishing()) return;
                                                        done();
                                                        HnToastUtils.showCenterToast("上传失败");
                                                    }
                                                });

                                    } else {
                                        HnToastUtils.showCenterToast("图片处理失败，请重新选择");
                                    }
                                }

                                @Override
                                public void onCancel() {

                                }
                            });
                }
            }

            @Override
            public void onDenied(String message) {
                if (isFinishing()) return;
                HnCheckPermissionUtil.getInstance().showToSettingDialog(HnRoomSetMessageActivity.this, message);
            }

            @Override
            public void rationale(boolean go) {

            }
        }).checkPermission(this, Permission.Group.STORAGE);


    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void finishActivity(EventBusBean busBean) {
        if (HnConstants.RoomImMsg.Close_SetRoomMessageActivity.equals(busBean.getType())) {
            if (isFinishing()) return;
            finish();
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        EventBus.getDefault().unregister(this);
    }
}
