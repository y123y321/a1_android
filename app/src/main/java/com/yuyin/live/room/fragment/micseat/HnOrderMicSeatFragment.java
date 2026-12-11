package com.yuyin.live.room.fragment.micseat;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;

import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.config.HnConstants;
import com.hn.library.control.HnUserControl;
import com.hn.library.dialog.CommDialog;
import com.hn.library.recycler.HnMeaRecyclerView;
import com.hn.library.recycler.HnSpacesGridDecoration;
import com.hn.library.recycler.HnGridLayoutManager;
import com.hn.library.recycler.HnLinearLayoutManager;
import com.hn.library.utils.HnDimenUtil;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.utils.ViewColor;
import com.hn.library.writelog.HnWriteLogSDCard;
import com.reslibrarytwo.event.HnRecomRoomViewEvent;
import com.reslibrarytwo.model.HnRoomOrderBossModel;
import com.reslibrarytwo.model.HnRoomSkillModel;
import com.yuyin.live.R;
import com.yuyin.live.ui.bindphone.activity.HnBindPhoneHintActivity;
import com.yuyin.live.biz.HnSkillBiz;
import com.hn.library.ext.ExtKt;
import com.yuyin.live.room.TtRoomConstans;
import com.yuyin.live.room.activity.HnRoomOnlineUserActivity;
import com.yuyin.live.room.adapter.order.HnRoomOrderSkillAdapter;
import com.yuyin.live.room.adapter.order.HnRoomOrderSkillDetailAdapter;
import com.yuyin.live.room.adapter.seat.HnRoomMicSeatOrderAdapter;
import com.yuyin.live.room.dialog.mic.HnRoomMicOperateDialog;
import com.yuyin.live.room.dialog.mic.HnRoomMicRankAdminDialog;
import com.yuyin.live.room.dialog.mic.HnRoomMicRankUserDialog;
import com.yuyin.live.room.dialog.mic.HnRoomMicTimerDialog;
import com.yuyin.live.room.entity.HnMicSeatLocationEntity;
import com.yuyin.live.room.entity.HnMicSeatVacancy;
import com.yuyin.live.room.entity.HnRoomImGiftMsgEntity;
import com.yuyin.live.room.entity.HnRoomImMsgEntity;
import com.yuyin.live.room.fragment.HnRoomFragment;
import com.yuyin.live.room.model.TtEnterRoomMessageModel;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import butterknife.BindView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/**
 * 盘带厅
 */

public class HnOrderMicSeatFragment extends HnBaseMicSeatFragment {
    @BindView(R.id.mRecycler)
    HnMeaRecyclerView mRecyclerMic;
    private List<HnMicSeatVacancy> mMicData = new ArrayList<>();
    private List<HnMicSeatLocationEntity> mMicLocationData = new ArrayList<>();
    private HnRoomMicSeatOrderAdapter mMicAdapter;
    /**
     * 房间信息
     */
    private TtEnterRoomMessageModel.DBean mRoomBean;
    private boolean isFirstJoin = true;
    private String mRoomId;
    private HnGridLayoutManager mLayoutManager;

    //技能
    @BindView(R.id.llSkillPort)
    LinearLayout llSkillPort;//显示技能的视角
    @BindView(R.id.rvSkill)
    RecyclerView rvSkill;
    private HnRoomOrderSkillAdapter mSkillAdapter;
    @BindView(R.id.llBtnOrder)
    LinearLayout llBtnOrder;
    @BindView(R.id.tvIWantOrder)
    TextView tvIWantOrder;

    @BindView(R.id.llBossPort)
    LinearLayout llBossPort;//显示老板的视角
    @BindView(R.id.rlSkillHostHeader)
    RelativeLayout rlSkillHostHeader;
    @BindView(R.id.tvSkillHeaderOther)
    TextView tvSkillHeaderOther;
    @BindView(R.id.rvSkillList)
    RecyclerView rvSkillList;
    private HnRoomOrderSkillDetailAdapter mBossAdapter;
    @BindView(R.id.tvOrderFinish)
    TextView tvOrderFinish;
    @BindView(R.id.tvOrderCancel)
    TextView tvOrderCancel;
    @BindView(R.id.tvBossNeed)
    TextView tvBossNeed;
    @BindView(R.id.ivShare)
    ImageView ivShare;

    private HnSkillBiz mSkillBiz;
    private int mStatusBarHeight = 0;

    public static HnOrderMicSeatFragment newInstance(String roomId, TtEnterRoomMessageModel.DBean bean, boolean mIsJoin) {
        Bundle bundle = new Bundle();
        HnOrderMicSeatFragment fragment = new HnOrderMicSeatFragment();
        bundle.putString("roomId", roomId);
        bundle.putParcelable("bean", bean);
        bundle.putBoolean("join", mIsJoin);
        fragment.setArguments(bundle);
        return fragment;
    }

    @Override
    public int getContentViewId() {
        for (int i = 0; i < 8; i++) {
            mMicLocationData.add(new HnMicSeatLocationEntity());
        }
        return R.layout.fragment_order_mic_seat;
    }

    @Override
    public void initView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        mRoomId = getArguments().getString("roomId");
        mRoomBean = getArguments().getParcelable("bean");
        isFirstJoin = getArguments().getBoolean("join", mRoomBean.isFirstJoin());

        mLayoutManager = new HnGridLayoutManager(mActivity, 8);
        mRecyclerMic.setLayoutManager(mLayoutManager);
        mRecyclerMic.addItemDecoration(new HnSpacesGridDecoration(4, false, 8));
//        mRecyclerMic.setHasFixedSize(true);
        try {
            ((SimpleItemAnimator) mRecyclerMic.getItemAnimator()).setSupportsChangeAnimations(false);
        } catch (Exception e) {
        }

        if (getParentFragment() != null && getParentFragment() instanceof HnRoomFragment) {
            ((HnRoomFragment) getParentFragment()).setBossOrderShow();
        }
        initSkillView();
        initBossView();
        if (mActivity != null) {
            mStatusBarHeight = ViewColor.getStatusBarHeight(mActivity) + HnDimenUtil.dp2px(mActivity, 44.0f);
        }
        if (ivShare != null) {
            ExtKt.onClick(ivShare, 1000, new Function1<ImageView, Unit>() {
                @Override
                public Unit invoke(ImageView imageView) {
                    if (mActivity != null && mRoomBean != null && mBossAdapter != null) {
                        ClipboardManager cbm = (ClipboardManager) mActivity.getSystemService(Context.CLIPBOARD_SERVICE);
                        StringBuilder sb = new StringBuilder();
                        sb.append("房间ID：").append(mRoomBean.getRoom_number()).append("\n");
                        sb.append("房间名：").append(mRoomBean.getRoom_name()).append("\n");
                        for (int i = 0; i < mBossAdapter.getData().size(); i++) {
                            HnRoomOrderBossModel model = mBossAdapter.getData().get(i);
                            if (model != null) {
                                sb.append(model.getTitle()).append(model.getContent()).append("\n");
                            }
                        }
                        cbm.setPrimaryClip(ClipData.newPlainText("", sb.toString()));
                        HnToastUtils.showBottomToast("派单信息复制成功，快去告诉小伙伴吧~");

                    }
                    return null;
                }
            });
        }
    }

    /**
     * @param skillFlg true:显示技能  false:显示老板的需求
     */
    public void setOrderSkillPort(boolean skillFlg) {
        if (llSkillPort == null || llBossPort == null) {
            return;
        }
        ExtKt.visible(llSkillPort, skillFlg);
        ExtKt.visible(llBossPort, !skillFlg);
    }

    @Override
    public void openHeadSvga(boolean open) {
//        notifyDataSeatChanged();
    }

    public void changeOrderBossHeader() {
        if (rlSkillHostHeader == null || tvSkillHeaderOther == null || tvIWantOrder == null) {
            return;
        }
        ExtKt.visible(rlSkillHostHeader, getMineSeatPosition() == TtRoomConstans.HOST_SEAT_NUMBER);
        ExtKt.visible(tvSkillHeaderOther, getMineSeatPosition() != TtRoomConstans.HOST_SEAT_NUMBER);

        if (getMineSeatPosition() == TtRoomConstans.HOST_SEAT_NUMBER) {
            tvIWantOrder.setText("老板需求");
            tvIWantOrder.setCompoundDrawablesWithIntrinsicBounds(R.drawable.icon_room_order_skill_add, 0, 0, 0);
        } else {
            tvIWantOrder.setText("我要点单");
            tvIWantOrder.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
        }
    }

    public void setBossNeedInfo(TtEnterRoomMessageModel.DBean.OrderDemandBean orderDemandBean) {
        if (orderDemandBean == null) {
            return;
        }
        if (mBossAdapter != null) {
            mBossAdapter.getData().clear();
            mBossAdapter.addData(new HnRoomOrderBossModel(orderDemandBean.getId(), "项目：", orderDemandBean.getSkill_name()));
//            mBossAdapter.addData(new HnRoomOrderBossModel(orderDemandBean.getId(), "方式：", orderDemandBean.getAccompany_type()));
//            mBossAdapter.addData(new HnRoomOrderBossModel(orderDemandBean.getId(), "时长：", orderDemandBean.getSkill_unit()));
            mBossAdapter.addData(new HnRoomOrderBossModel(orderDemandBean.getId(), "性别：", (HnConstants.BOY.equals(orderDemandBean.getGender()) ? "男" : (HnConstants.GIRL.equals(orderDemandBean.getGender()) ? "女" : "不限"))));
            mBossAdapter.addData(new HnRoomOrderBossModel(orderDemandBean.getId(), "单价：", orderDemandBean.getMin_price() + "-" + orderDemandBean.getMax_price()));
            mBossAdapter.addData(new HnRoomOrderBossModel(orderDemandBean.getId(), "备注：", (TextUtils.isEmpty(orderDemandBean.getRemark()) ? "无" : orderDemandBean.getRemark())));
        }
    }

    private void initBossView() {
        if (mActivity == null || tvSkillHeaderOther == null
                || rlSkillHostHeader == null || rvSkillList == null) {
            return;
        }
        changeOrderBossHeader();

        rvSkillList.setLayoutManager(new HnLinearLayoutManager(mActivity));
        if (mBossAdapter == null) {
            mBossAdapter = new HnRoomOrderSkillDetailAdapter();
            rvSkillList.setAdapter(mBossAdapter);
            if (mRoomBean != null && mRoomBean.getOrder_demand() != null) {
                setBossNeedInfo(mRoomBean.getOrder_demand());
            }
        }

        if (tvOrderCancel != null) {
            ExtKt.onClick(tvOrderCancel, 1000, textView -> {
                if (getParentFragment() != null && getParentFragment() instanceof HnRoomFragment) {
                    ((HnRoomFragment) getParentFragment()).orderCancel();
                }
                return null;
            });
        }
        if (tvOrderFinish != null) {
            ExtKt.onClick(tvOrderFinish, 1000, textView -> {
                if (getParentFragment() != null && getParentFragment() instanceof HnRoomFragment) {
                    ((HnRoomFragment) getParentFragment()).orderComplete();
                }
                return null;
            });
        }
        if (tvBossNeed != null) {
            ExtKt.onClick(tvBossNeed, 1000, textView -> {
                if (getParentFragment() != null && getParentFragment() instanceof HnRoomFragment) {
                    ((HnRoomFragment) getParentFragment()).orderEdit();
                }
                return null;
            });
        }
    }

    private void initSkillView() {
        if (rvSkill == null || mActivity == null || tvIWantOrder == null) {
            return;
        }
        if (getMineSeatPosition() == TtRoomConstans.HOST_SEAT_NUMBER) {
            tvIWantOrder.setText("老板需求");
            tvIWantOrder.setCompoundDrawablesWithIntrinsicBounds(R.drawable.icon_room_order_skill_add, 0, 0, 0);
        } else {
            tvIWantOrder.setText("我要点单");
            tvIWantOrder.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
        }
        rvSkill.setLayoutManager(new HnLinearLayoutManager(mActivity, LinearLayoutManager.HORIZONTAL, false) {
            @Override
            public boolean canScrollVertically() {
                return false;
            }
        });
        if (mSkillAdapter == null) {
            mSkillAdapter = new HnRoomOrderSkillAdapter();
            rvSkill.setAdapter(mSkillAdapter);
        }
        ExtKt.onClick(tvIWantOrder, 1000, textView -> {
            if (getParentFragment() != null && getParentFragment() instanceof HnRoomFragment) {
                if (getMineSeatPosition() == TtRoomConstans.HOST_SEAT_NUMBER) {
                    ((HnRoomFragment) getParentFragment()).bossNeedClick();
                } else {
                    ((HnRoomFragment) getParentFragment()).clickBossApply();
                }
            }
            return null;
        });

        initSkillData();
    }

    private int mRequestSkillCount = 0;

    private void initSkillData() {
        if (mRequestSkillCount >= 3) {
            return;
        }
        if (mSkillBiz == null) {
            mSkillBiz = new HnSkillBiz(mActivity);
        }
        mSkillBiz.getRoomSkillList(new BaseRequestStateListener() {
            @Override
            public void requesting() {
            }

            @Override
            public void requestSuccess(String type, String response, Object obj) {
                if (mActivity == null || mActivity.isFinishing() || tvIWantOrder == null) {
                    return;
                }
                HnRoomSkillModel model = (HnRoomSkillModel) obj;
                if (model != null && model.getD() != null
                        && model.getD().getList() != null && !model.getD().getList().isEmpty()) {
                    if (mSkillAdapter != null) {
                        mSkillAdapter.setList(model.getD().getList());
                    }
                }
            }

            @Override
            public void requestFail(String type, int code, String msg) {
                if (mActivity == null || mActivity.isFinishing() || tvIWantOrder == null) {
                    return;
                }
                tvIWantOrder.postDelayed(new Runnable() {
                    @Override
                    public void run() {
                        mRequestSkillCount++;
                        initSkillData();
                    }
                }, 1000);
            }
        });
    }

    @Override
    protected void initData() {
        if (mRoomBean.getRoom_seat() != null) {
            mMicData.clear();
            for (int i = 0; i < mRoomBean.getRoom_seat().size(); i++) {
                if (!"0".equals(mRoomBean.getRoom_seat().get(i).getRoom_seat_number())) {
                    mMicData.add(new HnMicSeatVacancy(mRoomBean.getRoom_seat().get(i)));
                }
            }
        }

        mMicAdapter = new HnRoomMicSeatOrderAdapter(mMicData, mActivity, mRoomBean.getRoom_category());
        mMicAdapter.setShowHeart(mRoomBean.getRoom_heart_stat_open_flg());
        mRecyclerMic.setAdapter(mMicAdapter);
        mMicAdapter.setOnItemClickListener((position, vacancy) -> {
            if (!showCanClickTouch()) return;
            micAdapterItemClick(vacancy, position);
        });

        getRecyclerItemLocation();
    }


    private void getRecyclerItemLocation() {
        if (mRecyclerMic != null)
            mRecyclerMic.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() {
                @Override
                public void onGlobalLayout() {
                    if (getActivity() == null) return;
                    if (mRecyclerMic != null && mRecyclerMic.getMeasuredHeight() > 10) {
                        for (int i = 0; i < mMicAdapter.getItemCount(); i++) {
                            RecyclerView.ViewHolder holder = mRecyclerMic.findViewHolderForAdapterPosition(i);
                            if (holder != null && holder instanceof HnRoomMicSeatOrderAdapter.ViewHolder) {
                                HnRoomMicSeatOrderAdapter.ViewHolder viewHolder = (HnRoomMicSeatOrderAdapter.ViewHolder) holder;
                                int[] location = new int[2];
                                viewHolder.mIvHead.getLocationOnScreen(location);
                                mMicLocationData.set(i, new HnMicSeatLocationEntity(location[0], location[1] - mStatusBarHeight));
                            }
                        }
                        getActivity().getWindow().getDecorView().getViewTreeObserver().removeOnGlobalLayoutListener(this);
                    }
                }
            });
    }

    /**
     * 麦位点击
     *
     * @param vacancy
     * @param position
     */
    private synchronized void micAdapterItemClick(HnMicSeatVacancy vacancy, int position) {
        if (vacancy == null || vacancy.getSeat() == null || "0".equals(vacancy.getSeat().getUser_id())) {

            /**
             * 该位置无人
             */
            if (-1 == getMineSeatPosition()) {//不在麦上
                if ("N".equals(vacancy.getSeat().getRoom_seat_open_flg())) {
                    HnToastUtils.showToastShort(HnUiUtils.getString(R.string.this_seat_do_not_mic));
                    return;
                }
                if (mActivity != null && !HnUserControl.getInstance().isHavePhone()) {
                    HnBindPhoneHintActivity.luncher(mActivity, "请先绑定手机号哦~");
                    return;
                }
                if (TtRoomConstans.ROOM_MODEL_FREE.equals(mRoomBean.getRoom_live_model())) {
                    /**
                     * 自由麦
                     */

                    if (mSeatController != null) mSeatController.onGotoMicSeat(position + 1 + "");
                } else {
                    /**
                     * 排麦
                     */
                    if (mRoomBean.getWait_flg()) {//在等待位
                        if (TtRoomConstans.isRoomWaitBoss(mRoomBean.getNew_wait_location())) return;
                        if (mSeatController != null)
                            mSeatController.onChangeTvGoMicAndNumBackground(R.drawable.shape_round_room_bottom_bg);
                        HnRoomMicRankUserDialog.newInstance(mRoomId, mRoomBean.getRoom_category()).show(mActivity.getSupportFragmentManager(), "micUserAdmin");
                    } else {
                        //不在等待位
                        CommDialog.newInstance(mActivity).setClickListen(new CommDialog.TwoSelDialog() {
                            @Override
                            public void leftClick() {
                            }

                            @Override
                            public void rightClick() {
                                if (mSeatController != null)
                                    mSeatController.onGotoMicSeat(position + 1 + "");
                            }
                        })
                                .setContent("是否确定要上麦?").showDialog();
                    }
                }
            } else if (TtRoomConstans.HOST_SEAT_NUMBER == getMineSeatPosition()) {//我是主持
                HnRoomMicOperateDialog
                        .newInstance(vacancy.getSeat().getRoom_seat_open_flg(),
                                mRoomBean.getRoom_heart_stat_open_flg(),
                                vacancy.getSeat().getRoom_seat_count_down_duration())
                        .setOnItemClickListener(new HnRoomMicOperateDialog.OnItemClickListener() {
                            @Override
                            public void onTimer(boolean isStart) {
                                if (isStart) {
                                    HnRoomMicTimerDialog.newInstance()
                                            .setOnItemTimeClickListener(new HnRoomMicTimerDialog.OnItemTimeClickListener() {
                                                @Override
                                                public void onClick(int position, String time) {

                                                    if (mSeatController != null)
                                                        mSeatController.onSetMicTimerState(vacancy.getSeat().getRoom_seat_number(), time, "Y");
                                                }
                                            })
                                            .show(mActivity.getSupportFragmentManager(), "timer");
                                } else {
                                    if (mSeatController != null)
                                        mSeatController.onSetMicTimerState(vacancy.getSeat().getRoom_seat_number(), "0", "N");
                                }
                            }

                            @Override
                            public void onClearHeartbeat() {
                                /**
                                 清空心动值
                                 */
                                CommDialog.newInstance(getActivity()).setClickListen(new CommDialog.TwoSelDialog() {
                                    @Override
                                    public void leftClick() {

                                    }

                                    @Override
                                    public void rightClick() {
                                        if (mSeatController != null)
                                            mSeatController.onSetMicHeartCoin(vacancy.getSeat().getRoom_seat_number(), true);

                                    }
                                })
                                        .setContent(getString(R.string.sure_clear_mic_heartbeat)).showDialog();
                            }

                            @Override
                            public void onClick(boolean isLock, boolean lockOpen) {
                                if (isLock) {
                                    /**
                                     * 解锁 解锁
                                     */
                                    if (lockOpen) {
                                        CommDialog.newInstance(mActivity).setClickListen(new CommDialog.TwoSelDialog() {
                                            @Override
                                            public void leftClick() {

                                            }

                                            @Override
                                            public void rightClick() {
                                                if (mSeatController != null)
                                                    mSeatController.onSetRoomMicLock(position + 1 + "", "Y");
                                            }
                                        })
                                                .setContent(HnUiUtils.getString(R.string.sure_open_this_mic_lock))
                                                .showDialog();

                                    } else {
                                        if (mSeatController != null)
                                            mSeatController.onSetRoomMicLock(position + 1 + "", "N");
                                    }


                                } else {
                                    if (TtRoomConstans.ROOM_MODEL_FREE.equals(mRoomBean.getRoom_live_model())) {
                                        /**
                                         * 自由模式邀请用户上麦
                                         */
                                        HnRoomOnlineUserActivity.luncher(mActivity, mRoomId, mRoomBean, position + 1);
                                    } else {
                                        if (mSeatController != null)
                                            mSeatController.onChangeTvGoMicAndNumBackground(R.drawable.shape_round_room_bottom_bg);
                                        HnRoomMicRankAdminDialog.newInstance(mRoomId, mRoomBean.getRoom_category()).show(mActivity.getSupportFragmentManager(), "micRankAdmin");
                                    }
                                }
                            }
                        }).show(mActivity.getSupportFragmentManager(), "micOperate");
            } else {
                /**
                 * 其他麦上的用户
                 * 自由麦可改变位置
                 * 排麦不做操作
                 */
                if (TtRoomConstans.ROOM_MODEL_FREE.equals(mRoomBean.getRoom_live_model())) {
                    if ("N".equals(vacancy.getSeat().getRoom_seat_open_flg())) {
                        HnToastUtils.showToastShort(HnUiUtils.getString(R.string.this_seat_do_not_mic));
                    } else {
                        if (mSeatController != null)
                            mSeatController.onChangeMicSeatNumber(getMineSeatPosition(), position + 1);

                    }
                }
            }
        } else if (HnUserControl.getInstance().isMe(vacancy.getSeat().getUser_id())) {
            /**
             * 该位置上的人是本人
             */
            if (mSeatController != null)
                mSeatController.onShowUserMessageDialig(mMicData.get(position).getSeat().getUser_id(), false);
        /*    CommDialog.newInstance(mActivity).setClickListen(new CommDialog.TwoSelDialog() {
                @Override
                public void leftClick() {

                }

                @Override
                public void rightClick() {
                    if (mSeatController != null) mSeatController.onLeveaMicSeat(position + 1);

                }
            })
                    .setContent(HnUiUtils.getString(R.string.if_you_sure_leave_seat))
                    .showDialog();*/
        } else {
            /**
             * 该位置上的人是他人
             */
            if (mSeatController != null)
                mSeatController.onShowUserMessageDialig(mMicData.get(position).getSeat().getUser_id(), false);

        }
    }

    @Override
    public void seatMicSeatDate(List<HnMicSeatVacancy> micData) {
        mMicData.clear();

        mMicData.addAll(micData);
        notifyDataSeatChanged();
    }

    private void notifyDataSeatChanged() {
        if (mMicAdapter != null) {
            mMicAdapter.notifyItemRangeChanged(0, 8);
        }
    }

    /**
     * 其他数据改变
     *
     * @param micData
     * @param pos
     */
    @Override
    public void notifyChangedMicSeat(List<HnMicSeatVacancy> micData, int pos) {
        if (pos != -1) {
            mMicData.set(pos, micData.get(pos));
            if (mMicAdapter != null) mMicAdapter.notifyItemChanged(pos);
        } else {
            mMicData.clear();
            mMicData.addAll(micData);
            notifyDataSeatChanged();
        }
    }

    /**
     * 上下麦
     *
     * @param entity
     * @param pos
     * @param upMicSeat true上麦  false下麦
     */
    @Override
    public HnMicSeatVacancy roomMicSeatUpOrDown(HnRoomImMsgEntity entity, int pos, boolean upMicSeat) {
        HnWriteLogSDCard.writeLog("玩柚房消息分配-roomMicSeatUpOrDown", upMicSeat + "," + pos, null);
        if (upMicSeat && pos >= 0) {
            HnMicSeatVacancy vacancy = mMicData.get(Integer.parseInt(entity.getData().getSeat_number()) - 1);
            if (vacancy.getSeat() == null) {
                vacancy.setSeat(new TtEnterRoomMessageModel.DBean.RoomSeatBean());
                vacancy.getSeat().setRoom_seat_voice_flg("Y");
                vacancy.getSeat().setRoom_seat_open_flg("Y");
            }
            vacancy.getSeat().setRoom_seat_voice_flg(entity.getData().getRoom_seat_voice_flg());
            vacancy.getSeat().setRoom_seat_number(entity.getData().getSeat_number());
            vacancy.getSeat().setUser_id(entity.getData().getFuser().getUser_id());
            vacancy.getSeat().setUser_avatar(entity.getData().getFuser().getUser_avatar());
            vacancy.getSeat().setUser_nickname(entity.getData().getFuser().getUser_nickname());
            vacancy.getSeat().setUser_colorful_nickname(entity.getData().getFuser().getUser_colorful_nickname());
            vacancy.getSeat().setUser_gender(entity.getData().getFuser().getUser_gender());
            vacancy.getSeat().setUser_avatar_frame(entity.getData().getFuser().getUser_avatar_frame());
            vacancy.getSeat().setUser_frame_source(entity.getData().getFuser().getUser_frame_source());
            vacancy.getSeat().setUser_sound_wave_source(entity.getData().getFuser().getUser_sound_wave_source());
            vacancy.getSeat().setIs_last_month_super_user(entity.getData().getFuser().getIs_last_month_super_user());
            vacancy.getSeat().setUser_avatar_frame_svga(entity.getData().getFuser().getUser_avatar_frame_svga());

            if (mMicAdapter != null) mMicAdapter.notifyItemChanged(pos);
            return vacancy;
        } else {
            if (pos == -1) {
                for (int i = 0; i < mMicData.size(); i++) {
                    mMicData.get(i).getSeat().setUser_avatar_frame("0");
                    mMicData.get(i).getSeat().setUser_frame_source(null);
                    mMicData.get(i).getSeat().setUser_sound_wave_source("");
                    mMicData.get(i).getSeat().setUser_avatar_frame_svga(null);
                    mMicData.get(i).getSeat().setUser_avatar("");
                    mMicData.get(i).getSeat().setUser_nickname("");
                    mMicData.get(i).getSeat().setUser_id("0");
                    mMicData.get(i).getSeat().setUser_gender("");
                }
                notifyDataSeatChanged();
            } else {
                HnMicSeatVacancy vacancy = mMicData.get(pos);
                vacancy.getSeat().setUser_id("0");
                vacancy.getSeat().setUser_avatar("");
                vacancy.getSeat().setUser_nickname("");
                vacancy.getSeat().setUser_avatar_frame("0");
                vacancy.getSeat().setUser_frame_source(null);
                vacancy.getSeat().setUser_sound_wave_source("");
                vacancy.getSeat().setUser_avatar_frame_svga(null);
                vacancy.getSeat().setUser_gender("");
                if (vacancy.getAnimator() != null) vacancy.getAnimator().forceStop();
                if (mMicAdapter != null) mMicAdapter.notifyItemChanged(pos);
            }


            return null;
        }
    }

    /**
     * 用户自由麦修改座位
     *
     * @param newSeat
     * @param oldSeat
     */
    @Override
    public void userChangeMicSeat(int newSeat, int oldSeat) {
        if (newSeat > mMicData.size() || oldSeat > mMicData.size()) return;
        mMicData.get(newSeat - 1).setSeatIndex(oldSeat + "");
        mMicData.get(oldSeat - 1).setSeatIndex(newSeat + "");


        String room_seat_voice_flg = mMicData.get(newSeat - 1).getSeat().getRoom_seat_voice_flg();
        mMicData.get(newSeat - 1).getSeat().setRoom_seat_voice_flg(mMicData.get(oldSeat - 1).getSeat().getRoom_seat_voice_flg());
        mMicData.get(oldSeat - 1).getSeat().setRoom_seat_voice_flg(room_seat_voice_flg);

        int time = mMicData.get(newSeat - 1).getSeat().getRoom_seat_count_down_duration();
        mMicData.get(newSeat - 1).getSeat().setRoom_seat_count_down_duration(mMicData.get(oldSeat - 1).getSeat().getRoom_seat_count_down_duration());
        mMicData.get(oldSeat - 1).getSeat().setRoom_seat_count_down_duration(time);

        String heartValue = mMicData.get(newSeat - 1).getSeat().getRoom_seat_heart_value();
        mMicData.get(newSeat - 1).getSeat().setRoom_seat_heart_value(mMicData.get(oldSeat - 1).getSeat().getRoom_seat_heart_value());
        mMicData.get(oldSeat - 1).getSeat().setRoom_seat_heart_value(heartValue);


        Collections.swap(mMicData, (oldSeat - 1), (newSeat - 1));

        if (mMicAdapter != null) {
            mMicAdapter.notifyItemChanged(oldSeat - 1);
            mMicAdapter.notifyItemChanged(newSeat - 1);
        }

    }

    @Override
    public synchronized void roomChangeRoomMessage(TtEnterRoomMessageModel.DBean roomChangeBean) {
        if (getActivity() == null) return;

        mRoomBean.setRoom_name(roomChangeBean.getRoom_name());
        mRoomBean.setRoom_category(roomChangeBean.getRoom_category());
        mRoomBean.setRoom_name(roomChangeBean.getRoom_name());
        mRoomBean.setRoom_cover(roomChangeBean.getRoom_cover());
        mRoomBean.setRoom_background(roomChangeBean.getRoom_background());
        mRoomBean.setRoom_live_model(roomChangeBean.getRoom_live_model());
        mRoomBean.setRoom_auth_flg(roomChangeBean.getRoom_auth_flg());
        mRoomBean.setRoom_heart_stat_open_flg(roomChangeBean.getRoom_heart_stat_open_flg());
    }

    @Override
    public void roomMicSeatVoiceChange(int pos, String flg, boolean isClick) {
        if (pos < 0 || pos >= mMicData.size()) return;
        if (isClick) {
            mMicData.get(pos).getSeat().setMine_seat_voice_flg(flg);
        } else {
            mMicData.get(pos).getSeat().setRoom_seat_voice_flg(flg);
        }
        if (mMicAdapter != null)
            mMicAdapter.notifyItemChanged(pos);
    }

    @Override
    public void roomMicSeatUserMessageChange(HnRoomImMsgEntity entity, int pos, String singleFrame, String singleSpeak) {
        if (pos < 0 || pos >= mMicData.size()) return;
        if (!TextUtils.isEmpty(singleFrame)) {
            mMicData.get(pos).getSeat().setUser_avatar_frame(HnUserControl.getInstance().getUserInfo().getUser_avatar_frame());
            mMicData.get(pos).getSeat().setUser_frame_source(HnUserControl.getInstance().getUserInfo().getUser_frame_source());
        } else if (!TextUtils.isEmpty(singleSpeak)) {
            mMicData.get(pos).getSeat().setUser_sound_wave_source(entity.getData().getFuser().getUser_sound_wave_source());
        } else if (mMicData.get(pos).getSeat().getUser_id().equals(entity.getData().getFuser().getUser_id())) {
            mMicData.get(pos).getSeat().setUser_avatar_frame(entity.getData().getFuser().getUser_avatar_frame());
            mMicData.get(pos).getSeat().setUser_frame_source(entity.getData().getFuser().getUser_frame_source());
            mMicData.get(pos).getSeat().setUser_sound_wave_source(entity.getData().getFuser().getUser_sound_wave_source());
            mMicData.get(pos).getSeat().setUser_avatar(entity.getData().getFuser().getUser_avatar());
            mMicData.get(pos).getSeat().setUser_avatar_frame_svga(entity.getData().getFuser().getUser_avatar());
            mMicData.get(pos).getSeat().setUser_nickname(entity.getData().getFuser().getUser_nickname());
            mMicData.get(pos).getSeat().setUser_colorful_nickname(entity.getData().getFuser().getUser_colorful_nickname());
        }
        if (mMicAdapter != null) mMicAdapter.notifyItemChanged(pos);
    }

    @Override
    public void roomMicSeatEmoticon(HnRoomImMsgEntity entity, int pos) {
        if (pos < 0 || pos >= mMicData.size() || mMicData.get(pos).getSeat() == null) return;
        mMicData.get(pos).getSeat().getEmojiEmojiIds().add(entity.getData().getEmoticon_id());
        if (mMicAdapter != null) mMicAdapter.notifyItemChanged(pos);
    }

    @Override
    public void roomMicSeatMagical(String url, int pos) {
        if (pos < 0 || pos >= mMicData.size() || mMicData.get(pos).getSeat() == null) return;
        mMicData.get(pos).getSeat().getMagicalUrls().add(url);
        if (mMicAdapter != null) mMicAdapter.notifyItemChanged(pos);
    }

    /**
     * 锁麦
     *
     * @param flg
     */
    @Override
    public void roomMicSeatLock(int pos, String flg) {
        if (pos < 0 || pos >= mMicData.size()) return;
        mMicData.get(pos).getSeat().setRoom_seat_open_flg(flg);
        if (mMicAdapter != null)
            mMicAdapter.notifyItemChanged(pos);
    }

    /**
     * 是否显示心动值
     *
     * @param showHeart
     */
    @Override
    public void setShowHeart(String showHeart) {
        if (mMicAdapter != null) {
            mMicAdapter.setShowHeart(showHeart);
            notifyDataSeatChanged();
        }
    }

    /**
     * 心动值
     *
     * @param pos
     * @param coin
     */
    @Override
    public void roomMicSeatHeartCoin(HnRoomImMsgEntity entity, int pos, String coin) {
        if (pos == -1 && entity != null) {
            for (TtEnterRoomMessageModel.DBean.RoomSeatBean roomSeatBean : entity.getData().getRoom_seat()) {
                int seat = Integer.parseInt(roomSeatBean.getRoom_seat_number());
                if (seat > 0 && (seat - 1) < mMicData.size()) {
                    mMicData.get(seat - 1).getSeat().setRoom_seat_heart_value(roomSeatBean.getRoom_seat_heart_value());
                }
            }
            notifyDataSeatChanged();
        } else {
            if (pos < 0 || pos >= mMicData.size()) return;
            mMicData.get(pos).getSeat().setRoom_seat_heart_value(coin);
            if (mMicAdapter != null) mMicAdapter.notifyItemChanged(pos);
        }
    }

    @Override
    public void roomMicSeatHeartCoinGift(HnRoomImGiftMsgEntity.DataBean entity, int pos, String coin) {
        if (pos == -1 && entity != null) {
            for (HnRoomImGiftMsgEntity.DataBean.RoomSeatBean roomSeatBean : entity.getRoom_seat()) {
                int seat = Integer.parseInt(roomSeatBean.getRoom_seat_number());
                if (seat > 0 && (seat - 1) < mMicData.size()) {
                    if (!TextUtils.equals(mMicData.get(seat - 1).getSeat().getRoom_seat_heart_value(),
                            roomSeatBean.getRoom_seat_heart_value())) {
                        mMicData.get(seat - 1).getSeat().setRoom_seat_heart_value(roomSeatBean.getRoom_seat_heart_value());
                        if (mMicAdapter != null) mMicAdapter.notifyItemChanged(seat - 1,
                                com.yuyin.live.room.adapter.seat.HnRoomMicSeatNormalAdapter.HEART_PAYLOAD);
                    }
                }
            }
        } else {
            if (pos < 0 || pos >= mMicData.size()) return;
            mMicData.get(pos).getSeat().setRoom_seat_heart_value(coin);
            if (mMicAdapter != null) mMicAdapter.notifyItemChanged(pos,
                    com.yuyin.live.room.adapter.seat.HnRoomMicSeatNormalAdapter.HEART_PAYLOAD);
        }
    }


    /**
     * 倒计时
     *
     * @param time
     * @param pos
     */
    @Override
    public void roomMicSearCountDown(int time, int pos) {
        if (pos < 0 || pos >= mMicData.size()) return;
        mMicData.get(pos).getSeat().setRoom_seat_count_down_duration(time);
        if (mMicAdapter != null) mMicAdapter.notifyItemChanged(pos);
    }

    @Override
    public void startAnimations(int pos) {
        if (pos < 0 || pos >= mMicData.size()) return;
        mMicData.get(pos).startAnimation();
    }

    @Override
    public void forceStopAllAnimations() {
        if (mMicAdapter != null) mMicAdapter.forceStopAllAnimations();
    }

    @Override
    public void cancelAllTimers() {
        if (mMicAdapter != null) mMicAdapter.cancelAllTimers();
    }

    private int getMineSeatPosition() {
        return roomGetMineMicPosition();
    }

    @Override
    public int roomGetMineMicPosition() {
        if (mSeatController != null) {
            return mSeatController.getMineMicSeatPosition();
        } else if (getParentFragment() instanceof HnRoomFragment) {
            return ((HnRoomFragment) getParentFragment()).getMineSeatPosition();
        }
        return -1;
    }

    @Override
    public List<HnMicSeatVacancy> getMicSeatUserData() {
        return mMicData;
    }

    @Override
    public List<HnMicSeatLocationEntity> getMicSeatUserLocationData() {
        return mMicLocationData;
    }

    @Override
    public void setWaitNumState(String waitCount, int isExit, String waitLocation) {
        if (mRoomBean != null) {
            mRoomBean.getNew_room_seat_wait_count().setOrdinary(Integer.parseInt(waitCount));
            mRoomBean.setNew_wait_location(waitLocation);
            if (0 == isExit) {
                mRoomBean.setWait_flg("Y");
            } else if (1 == isExit) {
                mRoomBean.setWait_flg("N");
            }
        }
    }

    @Override
    public HnRecomRoomViewEvent getRoomUserMicId(String roomAndUserId) {
        if (TextUtils.isEmpty(roomAndUserId)) return null;
        View view = null;
        int pos = -1;
        String userId = null;
        for (int i = 0; i < mMicData.size(); i++) {
            if (roomAndUserId.startsWith(mRoomId + "_" + mMicData.get(i).getSeat().getUser_id())
                    || roomAndUserId.equals(mMicData.get(i).getSeat().getUser_id())) {
                if (mRecyclerMic.findViewHolderForAdapterPosition(i) == null) {
                    break;
                }
                view = ((HnRoomMicSeatOrderAdapter.ViewHolder) mRecyclerMic.findViewHolderForAdapterPosition(i)).mRlHead;
                pos = i;
                userId = mMicData.get(i).getSeat().getUser_id();
                break;
            }
        }
        if (view == null || -1 == pos || TextUtils.isEmpty(userId) || "0".equals(userId))
            return null;

        return new HnRecomRoomViewEvent(view, userId, isLeftMicSeat(pos));
    }
}
