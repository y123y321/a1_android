package com.yuyin.live.live.dialog;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import androidx.fragment.app.FragmentManager;
import androidx.appcompat.app.AppCompatDialogFragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.text.TextUtils;
import android.view.Gravity;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowManager;
import android.widget.LinearLayout;

import com.hn.library.base.BaseActivity;
import com.hn.library.base.adapter.BaseViewHolder;
import com.hn.library.base.adapter.CommRecyclerAdapter;
import com.hn.library.base.adapter.OnItemClickListener;
import com.hn.library.config.HnConstants;
import com.hn.library.config.HnUrl;
import com.hn.library.config.NetConstant;
import com.hn.library.control.HnUserControl;
import com.hn.library.okgocallback.JsonCallback;
import com.hn.library.permission.HnCheckPermissionUtil;
import com.hn.library.recycler.HnLinearLayoutManager;
import com.hn.library.utils.HnPrefUtils;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.view.edit.HnSkinTextView;
import com.lzy.okgo.OkGo;
import com.lzy.okgo.model.Progress;
import com.lzy.okserver.OkDownload;
import com.lzy.okserver.download.DownloadListener;
import com.orhanobut.hawk.Hawk;
import com.reslibrarytwo.bean.HnRoomSetBean;
import com.reslibrarytwo.model.HnRoomSoundEffectModel;
import com.yanzhenjie.permission.runtime.Permission;
import com.yuyin.live.R;
import com.yuyin.live.ui.user.activity.HnMineSignAndTaskActivity;
import com.yuyin.live.live.HnLiveRoomMessageActivity;
import com.yuyin.live.live.LiveRoomIncomeActivity;
import com.yuyin.live.live.dialog.pk.HnLiveRoomPkDialog;
import com.yuyin.live.ui.mall.activity.HnMyDressUpActivity;
import com.yuyin.live.room.model.pk.HnRoomPkPenaltyModel;
import com.yuyin.live.room.TtRoomConstans;
import com.yuyin.live.room.activity.HnRoomAddGameListActivity;
import com.yuyin.live.room.activity.HnRoomEarningsActivity;
import com.yuyin.live.room.activity.HnRoomMicCoinActivity;
import com.yuyin.live.room.dialog.HnRoomWelcomeSetDialog;
import com.yuyin.live.room.dialog.game.HnRoomGameListDialog;
import com.yuyin.live.room.fragment.pk.HnPkNowFragment;
import com.yuyin.live.room.music.util.ZegoMusicPlayer;

import org.greenrobot.eventbus.EventBus;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.Unbinder;


/**
 * 类描述：直播房间更多方法弹窗
 * 创建人：刘勇
 * 创建时间：2017/2/22 16:22
 * 修改人：刘勇
 * 修改时间：2017/2/22 16:34
 * 修改备注：
 * Version:  1.0.0
 */

public class HnLiveRoomMoreFunDialog extends AppCompatDialogFragment {

    private final String SoundEffect_Data = "SoundEffect_Data";
    private boolean mGetServerData = false;

    @BindView(R.id.mRecyclerSoundEff)
    RecyclerView mRecyclerSound;
    @BindView(R.id.viewLine1)
    View viewLine1;

    @BindView(R.id.llRoot)
    LinearLayout llRoot;
    @BindView(R.id.viewLine)
    View viewLine;

    @BindView(R.id.mRecycler)
    RecyclerView mRecycler;
    private List<HnRoomSetBean> mData = new ArrayList<>();
    private CommRecyclerAdapter mAdapter;

    private BaseActivity mActivity;
    private static HnLiveRoomMoreFunDialog dialog;
    private String mRoomId;
//    private String organization_flg;
    private boolean mIsAdmin = false;
    private boolean isOnLive = false;
    private boolean meIsHost = false;
    private boolean isMicOpen = false;
    private boolean isGameOpen = false;
    private boolean meIsOnSeat = false;//我不是房主，是否在麦上
    private boolean isShowPk = false;
    private boolean showPlayMethod = false;
    private String owernId, sign;
    private Unbinder mUnbinder;
    private int mInPk;
    private String mUserRole;


    private int mRootHeight = 0;//dialog高度

    private List<HnRoomSoundEffectModel.DBean.ListBean> mSoundData = new ArrayList<>();
    private CommRecyclerAdapter mSoundAdapter;
    private boolean mOnPlaying = false;
    private int mSelectItemPos = -1;
    protected long mClickTime = 0;

    @BindView(R.id.rvBottom)
    RecyclerView rvBottom;
    private List<HnRoomSetBean> mBottomData = new ArrayList<>();
    private CommRecyclerAdapter mBottomAdapter;

    private String roomBg;
    private String roomBgSvga;

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        if (mUnbinder != null) {
            mUnbinder.unbind();
        }
    }

    public static HnLiveRoomMoreFunDialog newInstance(String roomId, boolean meIsOnSeat, boolean isMicOpen, boolean meIsHost, boolean isOnLive, boolean isAdmin, String roomWelcomeWord, String heartFlg,
                                                      String owernId, String sign, int micPos, boolean isGameOpen,boolean isShowPk,int inPk) {
        dialog = new HnLiveRoomMoreFunDialog();
        Bundle bundle = new Bundle();
        bundle.putString("roomId", roomId);
        bundle.putBoolean("isOnLive", isOnLive);
        bundle.putBoolean("isAdmin", isAdmin);
        bundle.putBoolean("meIsHost", meIsHost);
        bundle.putBoolean("isMicOpen", isMicOpen);
        bundle.putBoolean("meIsOnSeat", meIsOnSeat);
        bundle.putInt("inPk", inPk);
        bundle.putBoolean("isGameOpen", isGameOpen);
        bundle.putBoolean("isShowPk", isShowPk);
        if (TextUtils.isEmpty(roomWelcomeWord)) roomWelcomeWord = "";
        bundle.putString("roomWelcomeWord", roomWelcomeWord);
        bundle.putString("heartFlg", heartFlg);
        bundle.putString("owernId", owernId);
        bundle.putString("sign", sign);
        bundle.putInt("micPos", micPos);

        dialog.setArguments(bundle);
        return dialog;
    }

    public static HnLiveRoomMoreFunDialog newInstance(
            String roomId, boolean meIsOnSeat, boolean isMicOpen,
            boolean meIsHost, boolean isOnLive, boolean isAdmin,
            String roomWelcomeWord, String heartFlg,
            String owernId, String sign, int micPos,
            boolean isGameOpen,boolean isShowPk,int inPk,
            boolean showPlayMethod,String user_role_flg,
            String roomBg,String roomBgSvga) {
        dialog = new HnLiveRoomMoreFunDialog();
        Bundle bundle = new Bundle();
        bundle.putString("roomId", roomId);
        bundle.putBoolean("isOnLive", isOnLive);
        bundle.putBoolean("isAdmin", isAdmin);
        bundle.putBoolean("meIsHost", meIsHost);
        bundle.putBoolean("isMicOpen", isMicOpen);
        bundle.putBoolean("meIsOnSeat", meIsOnSeat);
        bundle.putBoolean("showPlayMethod", showPlayMethod);
        bundle.putInt("inPk", inPk);
        bundle.putBoolean("isGameOpen", isGameOpen);
        bundle.putBoolean("isShowPk", isShowPk);
        if (TextUtils.isEmpty(roomWelcomeWord)) roomWelcomeWord = "";
        bundle.putString("roomWelcomeWord", roomWelcomeWord);
        bundle.putString("heartFlg", heartFlg);
        bundle.putString("owernId", owernId);
        bundle.putString("sign", sign);
        bundle.putString("roomBg", roomBg);
        bundle.putString("roomBgSvga", roomBgSvga);
        bundle.putString("user_role_flg", user_role_flg);
//        bundle.putString("organization_flg", organization_flg);
        bundle.putInt("micPos", micPos);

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
        mRoomId = getArguments().getString("roomId");
//        organization_flg = getArguments().getString("organization_flg");
        roomBg = getArguments().getString("roomBg");
        roomBgSvga = getArguments().getString("roomBgSvga");
        owernId = getArguments().getString("owernId");
        sign = getArguments().getString("sign");
        mIsAdmin = getArguments().getBoolean("isAdmin", false);
        isOnLive = getArguments().getBoolean("isOnLive", false);
        meIsHost = getArguments().getBoolean("meIsHost", false);
        isGameOpen = getArguments().getBoolean("isGameOpen", false);
        meIsOnSeat = getArguments().getBoolean("meIsOnSeat", false);
        isMicOpen = getArguments().getBoolean("isMicOpen", false);
        isShowPk = getArguments().getBoolean("isShowPk", false);
        mUserRole = getArguments().getString("user_role_flg");
        showPlayMethod = getArguments().getBoolean("showPlayMethod", false);
        mInPk = getArguments().getInt("inPk", HnPkNowFragment.PK_STEP_Ready);
        View view = View.inflate(mActivity, R.layout.dialog_room_more_fun, null);
        mUnbinder = ButterKnife.bind(this, view);
        mRecycler.setLayoutManager(new GridLayoutManager(mActivity, 5));
        mRecycler.setHasFixedSize(true);
        initAdapter(getArguments().getInt("micPos", -1));

        initSoundAdapter();
        initSoundData();

        llRoot.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() {
            @Override
            public void onGlobalLayout() {
                mRootHeight = llRoot.getHeight();
                llRoot.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            }
        });

        isShowPk = true;
        rvBottom.setLayoutManager(new GridLayoutManager(mActivity, 5));
        rvBottom.setHasFixedSize(true);
        initBottomAdapter(getArguments().getInt("micPos", -1));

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

    private void initBottomAdapter(int micPos) {
        if (isOnLive){
            if (meIsHost){
//                mBottomData.add(new HnRoomSetBean(R.drawable.icon_sound_eff,"音效","soundEffect"));
            }
            if (micPos >= 0){
//                mBottomData.add(new HnRoomSetBean(R.drawable.icon_mic_emotion, HnUiUtils.getString(R.string.room_mic_emjio), "roomMicEmoji"));
            }
        }
        if (micPos == 0 && isShowPk && meIsHost){
            switch (mInPk){
                case HnPkNowFragment.PK_STEP_PK:
                    mBottomData.add(new HnRoomSetBean(R.drawable.icon_room_pk_finish, "结束PK", "pk"));
                    break;
                case HnPkNowFragment.PK_STEP_Penalty:
                    mBottomData.add(new HnRoomSetBean(R.drawable.icon_room_pk_finish, "结束惩罚", "pk"));
                    break;
                default:
                    mBottomData.add(new HnRoomSetBean(R.drawable.icon_room_pk, "PK", "pk"));
            }
        }
        if (showPlayMethod){
//            mBottomData.add(new HnRoomSetBean(R.drawable.icon_room_play_each,"互动玩法","playMethod"));
        }
        if (mBottomData.size() <= 0){
            viewLine.setVisibility(View.GONE);
            rvBottom.setVisibility(View.GONE);
            return;
        }
        mBottomAdapter = new CommRecyclerAdapter() {
            @Override
            protected void onBindView(BaseViewHolder holder, int position) {
                if ((position >= mBottomData.size())) return;
                HnSkinTextView mTvName = holder.getView(R.id.mTvName);
                mTvName.setTopDrawable(mBottomData.get(position).getImageBg());
                mTvName.setText(mBottomData.get(position).getName());
            }

            @Override
            protected int getLayoutID(int position) {
                return R.layout.adapter_room_more_fun;
            }

            @Override
            public int getItemCount() {
                return mBottomData.size();
            }
        };
        mBottomAdapter.setOnItemClickListener(new OnItemClickListener() {
            @Override
            public void onItemClick(int position) {
                if ((position >= mBottomData.size())) return;
                switch (mBottomData.get(position).getType()) {
                    case "roomMicEmoji":
                        dismissAllowingStateLoss();
                        if (mListener != null) mListener.onClickType("roomMicEmoji");
                        break;
                    case "soundEffect":
                        if (View.VISIBLE == mRecyclerSound.getVisibility()){
                            viewLine1.setVisibility(View.GONE);
                            mRecyclerSound.setVisibility(View.GONE);
                        }else {
                            viewLine1.setVisibility(View.VISIBLE);
                            mRecyclerSound.setVisibility(View.VISIBLE);
                        }
                        break;
                    case "pk":
                        switch (mInPk){
                            case HnPkNowFragment.PK_STEP_PK:
                                if (mListener != null) {
                                    mListener.onClickType("pk");
                                }
                                break;
                            case HnPkNowFragment.PK_STEP_Penalty:
                                EventBus.getDefault().post(new HnRoomPkPenaltyModel());
                                break;
                            default:
                                HnLiveRoomPkDialog
                                        .newInstance(false,mRoomId)
                                        .show(getFragmentManager(),"pkDialogShow");
                        }
                        dismissAllowingStateLoss();
                        break;
                    case "playMethod":
                        HnRoomGameListDialog.newInstance(mRoomId, TtRoomConstans.userIsManage(mUserRole))
                                .show(getChildFragmentManager(), "gameListDialog");
                        break;
                }
            }
        });
        rvBottom.setAdapter(mBottomAdapter);
    }

    private void initAdapter(int micPos) {
        mData.clear();
        if (HnPrefUtils.getBoolean(HnConstants.Setting.ROOM_SOUND_OPEN, true)) {
            mData.add(new HnRoomSetBean(R.drawable.icon_room_mute, HnUiUtils.getString(R.string.room_close_mute), "roomMute"));
        } else {
            mData.add(new HnRoomSetBean(R.drawable.icon_room_close_mute, HnUiUtils.getString(R.string.room_open_mute), "roomMute"));
        }

        if (isOnLive){
            if (mIsAdmin) {
                mData.add(new HnRoomSetBean(R.drawable.icon_room_button_message, HnUiUtils.getString(R.string.room_message), "roomMessage"));
                if (meIsHost){
                    mData.add(new HnRoomSetBean(R.drawable.icon_live_room_bottom_topic, "话题", "topic"));
                    mData.add(new HnRoomSetBean(R.drawable.icom_live_room_bottom_bg, "背景", "bg"));
//                    mData.add(new HnRoomSetBean(R.drawable.icon_live_room_bottom_notice, "通知粉丝", "notice"));
                    if (isGameOpen){
//                        mData.add(new HnRoomSetBean(R.drawable.icon_game,"房间游戏", "roomGame"));
                    }
                }
//            mData.add(new HnRoomSetBean(R.drawable.icon_room_button_welcome, HnUiUtils.getString(R.string.welcome_hint), "welcome"));
//            mData.add(new HnRoomSetBean(R.drawable.icon_room_clear_chat, HnUiUtils.getString(R.string.room_clear_chat), "roomClearChat"));
            }

//            if ("Y".equals(sign) && HnUserControl.getInstance().isMe(owernId)) {
//                mData.add(new HnRoomSetBean(R.drawable.icon_room_earning, "房间收益", "roomEarning"));
//            }
//            if (mIsAdmin) {
//                mData.add(new HnRoomSetBean(R.drawable.icon_room_mic_coin, HnUiUtils.getString(R.string.mic_coin), "micCoin"));
//            }
//            if (meIsOnSeat && !meIsHost){
//                if (isMicOpen){
//                    mData.add(new HnRoomSetBean(R.drawable.icon_room_mic, "闭麦", "micOpen"));
//                }else {
//                    mData.add(new HnRoomSetBean(R.drawable.icon_room_close_mic, "开麦", "micOpen"));
//                }
//            }
            mData.add(new HnRoomSetBean(R.drawable.select_room_anim_state, HnUiUtils.getString(R.string.room_close_anim), "roomCloseAnim"));
//            mData.add(new HnRoomSetBean(R.drawable.select_room_anim_state, "房间飘屏", "roomCloseNotify"));

            mData.add(new HnRoomSetBean(R.drawable.icon_room_button_headwear, HnUiUtils.getString(R.string.head_wear), "headWear"));
//            mData.add(new HnRoomSetBean(R.drawable.icon_room_button_task, HnUiUtils.getString(R.string.room_task_center), "roomTaskCenter"));

        }else {
            mData.add(new HnRoomSetBean(R.drawable.select_room_anim_state, HnUiUtils.getString(R.string.room_close_anim), "roomCloseAnim"));
//            mData.add(new HnRoomSetBean(R.drawable.select_room_anim_state, "房间飘屏", "roomCloseNotify"));

            mData.add(new HnRoomSetBean(R.drawable.icon_room_button_headwear, HnUiUtils.getString(R.string.head_wear), "headWear"));
//            mData.add(new HnRoomSetBean(R.drawable.icon_room_button_task, HnUiUtils.getString(R.string.room_task_center), "roomTaskCenter"));
        }
        if (meIsHost){
            mData.add(new HnRoomSetBean(R.drawable.icon_live_room_income, "房间流水", "income"));
        }
        if (micPos >= 0) {
            mData.add(new HnRoomSetBean(R.drawable.icon_room_button_vol, "音量调节", "roomVol"));
        }
        if (TtRoomConstans.userIsOwner(mUserRole)||micPos==0) {
            mData.add(new HnRoomSetBean(R.drawable.icon_room_button_clear, "清空公屏", "clearPublic"));
        }
        mAdapter = new CommRecyclerAdapter() {
            @Override
            protected void onBindView(BaseViewHolder holder, int position) {
                if ((position >= mData.size())) return;
                HnSkinTextView mTvName = holder.getView(R.id.mTvName);
                mTvName.setTopDrawable(mData.get(position).getImageBg());
                mTvName.setText(mData.get(position).getName());
                if ("roomCloseAnim".equals(mData.get(position).getType())) {
                    setAnimState(mTvName);
                }else
                if ("roomCloseNotify".equals(mData.get(position).getType())) {
                    setNotifyState(mTvName);
                }
            }

            @Override
            protected int getLayoutID(int position) {
                return R.layout.adapter_room_more_fun;
            }

            @Override
            public int getItemCount() {
                return mData.size();
            }
        };
        mAdapter.setOnItemClickListener(new OnItemClickListener() {
            @Override
            public void onItemClick(int position) {
                if ((position >= mData.size())) return;
                switch (mData.get(position).getType()) {
                    case "clearPublic":
                        if (mListener != null) mListener.onClickType("clearPublic");
                        dismissAllowingStateLoss();
                        break;
                    case "roomEarning":
                        if (!"Y".equals(sign) || !HnUserControl.getInstance().isMe(owernId))
                            return;
                        HnRoomEarningsActivity.luncher(mActivity, mRoomId,mUserRole);
                        dismissAllowingStateLoss();
                        break;
                    case "roomMessage":
                        HnLiveRoomMessageActivity.luncher(mActivity, mRoomId,meIsHost,roomBg,roomBgSvga);
                        dismissAllowingStateLoss();
                        break;
                    case "welcome":
                        HnRoomWelcomeSetDialog.newInstance(mRoomId, getArguments().getString("roomWelcomeWord")).show(mActivity.getSupportFragmentManager(), "welcome");
                        dismissAllowingStateLoss();
                        break;
                    case "micCoin":
                        if (!"Y".equals(getArguments().getString("heartFlg"))) {
                            HnToastUtils.showToastShort("需要开启心动值才能进行麦位收益统计");
                            return;
                        }
                        HnRoomMicCoinActivity.luncher(getActivity(), mRoomId);
                        dismissAllowingStateLoss();
                        break;
                    case "roomCloseAnim":
                        if (HnPrefUtils.getBoolean(HnConstants.Setting.ROOM_ANIM_OPEN, true)) {
                            HnPrefUtils.setBoolean(HnConstants.Setting.ROOM_ANIM_OPEN, false);
                        } else {
                            HnPrefUtils.setBoolean(HnConstants.Setting.ROOM_ANIM_OPEN, true);
                        }
                        mAdapter.notifyDataSetChanged();
                        if (mListener != null) mListener.onClick(true);
                        dismissAllowingStateLoss();
                        break;
                    case "roomNotifyAnim":
                        if (HnPrefUtils.getBoolean(HnConstants.Setting.ROOM_NOTIFY_OPEN, true)) {
                            HnPrefUtils.setBoolean(HnConstants.Setting.ROOM_NOTIFY_OPEN, false);
                        } else {
                            HnPrefUtils.setBoolean(HnConstants.Setting.ROOM_NOTIFY_OPEN, true);
                        }
                        mAdapter.notifyDataSetChanged();
                        if (mListener != null) mListener.onClickNotify(true);
                        dismissAllowingStateLoss();
                        break;
                    case "roomClearChat":
                        if (mListener != null) mListener.onClickType("roomClearChat");
                        dismissAllowingStateLoss();
                        break;
                    case "headWear":
//                        HnEditHeadAndFrameActivity.luncher(mActivity, true);
                        HnMyDressUpActivity.luncher(mActivity, true);
                        dismissAllowingStateLoss();
                        break;
                    case "roomTaskCenter":
                        HnMineSignAndTaskActivity.luncher(mActivity);
                        dismissAllowingStateLoss();
                        break;
                    case "roomMute":
                        if (HnPrefUtils.getBoolean(HnConstants.Setting.ROOM_SOUND_OPEN, true)) {
                            HnPrefUtils.setBoolean(HnConstants.Setting.ROOM_SOUND_OPEN, false);
                        } else {
                            HnPrefUtils.setBoolean(HnConstants.Setting.ROOM_SOUND_OPEN, true);
                        }
                        if (mListener != null) mListener.onClickType("roomMute");
                        dismissAllowingStateLoss();
                        break;
                    case "roomMicEmoji":
                        if (mListener != null) mListener.onClickType("roomMicEmoji");
                        dismissAllowingStateLoss();
                        break;
                    case "notice":
                        if (mListener != null) mListener.onClickType("notice");
                        dismissAllowingStateLoss();
                        break;
                    case "roomGame":
                        HnRoomAddGameListActivity.actionStart(mActivity,mRoomId);
                        dismissAllowingStateLoss();
                        break;
                    case "bg":
                        if (mListener != null) mListener.onClickType("bg");
                        dismissAllowingStateLoss();
                        break;
                    case "topic":
                        if (mListener != null) mListener.onClickType("topic");
                        dismissAllowingStateLoss();
                        break;
                    case "micOpen":
                        if (mListener != null) mListener.onClickType("micOpen");
                        dismissAllowingStateLoss();
                        break;
                    case "income":
                        if (mActivity != null){
                            LiveRoomIncomeActivity.Companion.actionStart(mActivity,mRoomId);
                        }
                        dismissAllowingStateLoss();
                        break;
                    case "roomVol":
                        if (mListener != null) mListener.onClickType("roomVol");
                        dismissAllowingStateLoss();
                        break;
                }


            }
        });
        mRecycler.setAdapter(mAdapter);
    }


    private void setAnimState(HnSkinTextView mTvCloseAnim) {
        if (mTvCloseAnim == null) return;
        mTvCloseAnim.setSelected(HnPrefUtils.getBoolean(HnConstants.Setting.ROOM_ANIM_OPEN, true));
        mTvCloseAnim.setText(!HnPrefUtils.getBoolean(HnConstants.Setting.ROOM_ANIM_OPEN, true) ?
                HnUiUtils.getString(R.string.room_open_anim) : HnUiUtils.getString(R.string.room_close_anim));

    }
    private void setNotifyState(HnSkinTextView mTvCloseAnim) {
        if (mTvCloseAnim == null) return;
        mTvCloseAnim.setSelected(HnPrefUtils.getBoolean(HnConstants.Setting.ROOM_NOTIFY_OPEN, true));
        mTvCloseAnim.setText(!HnPrefUtils.getBoolean(HnConstants.Setting.ROOM_NOTIFY_OPEN, true) ?
                "房间飘屏" :"房间飘屏");

    }

    @Override
    public void show(FragmentManager manager, String tag) {
        try {
            //在每个add事务前增加一个remove事务，防止连续的add
            manager.beginTransaction().remove(this).commitAllowingStateLoss();
            super.show(manager, tag);
        } catch (Exception e) {
            //同一实例使用不同的tag会异常,这里捕获一下
            e.printStackTrace();
        }
    }


    public interface OnSmallOrAnimListener {
        /**
         * @param isAnim true 特效  false 最小化
         */
        void onClick(boolean isAnim);
        void onClickNotify(boolean isAnim);

        void onClickType(String type);

        void onMicOpenClick(int height);
    }

    private OnSmallOrAnimListener mListener;

    public HnLiveRoomMoreFunDialog setOnSmallOrAnimListener(OnSmallOrAnimListener mListener) {
        this.mListener = mListener;
        return dialog;
    }

    @Override
    public void onDismiss(DialogInterface dialog) {
        super.onDismiss(dialog);
        ZegoMusicPlayer.getInstance().setOnPlayEndListener(null);
    }

    private void initSoundData() {
        ZegoMusicPlayer.getInstance().setOnPlayEndListener(new ZegoMusicPlayer.OnPlayEndListener() {
            @Override
            public void onPlayEnd() {
                mOnPlaying = false;
                mSelectItemPos = -1;
                if (mSoundAdapter != null)
                    mSoundAdapter.notifyDataSetChanged();
            }
        });

        HnRoomSoundEffectModel.DBean bean = Hawk.get(SoundEffect_Data);
        if (bean == null || bean.getList() == null || bean.getList().size() < 1) {
            mGetServerData = true;
            getSoundEffectData();
        } else {
            mGetServerData = false;
            mSoundData.clear();
            mSoundData.addAll(bean.getList());
            mSoundAdapter.notifyDataSetChanged();
            getSoundEffectData();
        }
    }

    private void initSoundAdapter() {
        mSoundAdapter = new CommRecyclerAdapter() {
            @Override
            protected void onBindView(BaseViewHolder holder, int position) {
                if (position >= mSoundData.size()) return;
                holder.setTextViewText(R.id.mTvName, mSoundData.get(position).getSound_effect_name());
                if (mSelectItemPos == position) {
                    holder.getView(R.id.mTvName).setBackgroundResource(R.drawable.icon_room_sound_effect_bg);
                } else {
                    holder.getView(R.id.mTvName).setBackgroundResource(R.drawable.bg_sound_eff_item);
                }
            }

            @Override
            protected int getLayoutID(int position) {
                return R.layout.adapter_room_sound_effect;
            }

            @Override
            public int getItemCount() {
                return mSoundData.size();
            }
        };
        mRecyclerSound.setLayoutManager(new HnLinearLayoutManager(getActivity(), LinearLayoutManager.HORIZONTAL, false));
        mRecyclerSound.setHasFixedSize(true);
        mRecyclerSound.setAdapter(mSoundAdapter);
        mSoundAdapter.setOnItemClickListener(new OnItemClickListener() {
            @Override
            public void onItemClick(int position) {
                if (position < 0) return;
                if (position >= mSoundData.size()) return;
                if (!showCanClickTouch()) return;
                if (mOnPlaying) return;
                mOnPlaying = true;
                mSelectItemPos = position;
                mSoundAdapter.notifyDataSetChanged();

                String filePath = Hawk.get(SoundEffect_Data + mSoundData.get(position).getSound_effect_id());

                if (!TextUtils.isEmpty(filePath)) {
                    File file = new File(filePath);
                    if (file != null && file.exists()) {
                        ZegoMusicPlayer.getInstance().playSoundEffect(filePath);
                        return;
                    }
                }

                HnCheckPermissionUtil.getInstance().setOnCheckPermissionListener(new HnCheckPermissionUtil.OnCheckPermissionListener() {
                    @Override
                    public void onGranted() {
                        downMusic(mSoundData.get(position).getSound_effect_source(), mSoundData.get(position).getSound_effect_id());
                        ZegoMusicPlayer.getInstance().playSoundEffect(mSoundData.get(position).getSound_effect_source());
                    }

                    @Override
                    public void onDenied(String message) {
                        HnCheckPermissionUtil.getInstance().showToSettingDialog(getActivity(), message);
                    }

                    @Override
                    public void rationale(boolean goPeimission) {

                    }
                }).checkPermission(getActivity(), Permission.Group.STORAGE);

            }
        });
    }

    public void downMusic(String url, String soundId) {
        if (TextUtils.isEmpty(url) || !url.toLowerCase().startsWith("http")) return;

        try {
            int firstIndex = url.lastIndexOf("/");
            String fileName = url.substring(firstIndex + 1);
            String dir = HnUiUtils.getContext().getExternalFilesDir(null) + "/soundEffect/";
            String path = dir + fileName;
            File downloadFile = null;
            //主目录
            File mainFile = new File(dir);
            if (!mainFile.exists()) {
                mainFile.mkdirs();
            }
            if (mainFile != null && mainFile.exists()) {
                downloadFile = new File(path);
                if (downloadFile.exists()) {
                    downloadFile.delete();
                }
                downloadFile.createNewFile();
                OkDownload.request(soundId, OkGo.<File>get(url))//
                        .priority(1)//
                        .extra1(url)//
                        .save()//
                        .register(new DownloadListener(soundId) {
                            @Override
                            public void onStart(Progress progress) {
                            }

                            @Override
                            public void onProgress(Progress progress) {
                            }

                            @Override
                            public void onError(Progress progress) {
                            }

                            @Override
                            public void onFinish(File file, Progress progress) {
                                //更新数据
                                Hawk.put(SoundEffect_Data + soundId, file.getAbsolutePath());
                            }

                            @Override
                            public void onRemove(Progress progress) {
                            }
                        })
                        .start();
            }
        } catch (Exception e) {
        }
    }

    public void getSoundEffectData() {
        OkGo.<HnRoomSoundEffectModel>post(NetConstant.setHttpUrl(HnUrl.LIVE_ROOM_GETSOUNDEFFECT))
                .params("room_id", mRoomId)
                .isMultipart(true)
                .execute(new JsonCallback<HnRoomSoundEffectModel>() {
                    @Override
                    public void onRequestSuccess(HnRoomSoundEffectModel model, String response) {

                        if (model.getD() != null && model.getD().getList() != null && model.getD().getList().size() > 0) {
                            Hawk.put(SoundEffect_Data, model.getD());
                            if (getActivity() == null) return;
                            if (mGetServerData) {
                                mSoundData.clear();
                                mSoundData.addAll(model.getD().getList());
                                mSoundAdapter.notifyDataSetChanged();
                            }
                        } else if (getActivity() != null && isAdded()) {
                          mRecyclerSound.setVisibility(View.GONE);
                        }

                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (getActivity() != null && isAdded()) {
                            mRecyclerSound.setVisibility(View.GONE);
                        }
                    }
                });
    }

    protected boolean showCanClickTouch() {
        if ((System.currentTimeMillis() - mClickTime) < 1000) return false;
        mClickTime = System.currentTimeMillis();
        return true;
    }
}
