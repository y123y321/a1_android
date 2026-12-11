package com.yuyin.live.ui.chat.fragment;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import com.hn.library.base.BaseFragment;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.control.HnUserControl;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.view.edit.HnSkinTextView;
import com.reslibrarytwo.bean.HnCallVoiceBean;
import com.reslibrarytwo.bean.HnGiftSendSucceccBean;
import com.reslibrarytwo.event.HnGiftEvent;
import com.yuyin.live.R;
import com.yuyin.live.biz.HnCallBiz;
import com.yuyin.live.ui.gift.dialog.HnGiftDialog;
import com.yuyin.live.ui.gift.dialog.HnGiftWallDialog;
import com.yuyin.live.ui.gift.HnOnSendGiftListener;
import com.yuyin.live.ui.chat.model.HnCallVoiceSendGiftEventBusBean;
import com.yuyin.live.room.model.TtEnterRoomMessageModel;

import org.greenrobot.eventbus.EventBus;

import java.util.ArrayList;
import java.util.concurrent.TimeUnit;

import butterknife.BindView;
import butterknife.OnClick;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;

/**
 */

public class HnCallVoiceChatFragment extends BaseFragment implements BaseRequestStateListener, HnOnSendGiftListener {

    protected HnCallVoiceController mCallController;
    protected long mClickTime = 0;

    @BindView(R.id.mTvConnectSuccess)
    TextView mTvConnectSuccess;
    @BindView(R.id.mTvCloseMic)
    HnSkinTextView mTvCloseMic;
    @BindView(R.id.mTvHandsFree)
    HnSkinTextView mTvHandsFree;


    private boolean mOpenMic = true;//麦克风是否开启
    private boolean mOpenSpeak = false;//是否免提


    private HnCallVoiceBean mRoomBean;
    private HnCallBiz mCallBiz;
    private Disposable mObservable;

    public static HnCallVoiceChatFragment getInstance(HnCallVoiceBean mRoomBean) {
        HnCallVoiceChatFragment fragment = new HnCallVoiceChatFragment();
        Bundle bundle = new Bundle();
        bundle.putParcelable("bean", mRoomBean);
        fragment.setArguments(bundle);
        return fragment;
    }

    /**
     * 判断是否可点击
     *
     * @return
     */
    protected boolean showCanClickTouch() {
        if ((System.currentTimeMillis() - mClickTime) < 1000) return false;
        mClickTime = System.currentTimeMillis();
        return true;
    }

    public void setCallUserController(HnCallVoiceController mCallController) {
        this.mCallController = mCallController;
    }

    public void removeCallUserController() {
        this.mCallController = null;
    }


    @Override
    public int getContentViewId() {
        return R.layout.fragment_call_voice_chat;
    }

    @Override
    public void initView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        mCallBiz = new HnCallBiz(mActivity);
        mCallBiz.setListener(this);
        mRoomBean = getArguments().getParcelable("bean");


        if (HnUserControl.getInstance().isMe(mRoomBean.getSender_match_user().getUser_id())) {
            startHeartBeat(0);
        }
    }

    @Override
    protected void initData() {
        setMicOpenState();
        setSpeakOpenState();
    }

    @OnClick({R.id.mTvCloseMic, R.id.mTvHangup, R.id.mTvHandsFree,R.id.mTvSendGift})
    public void onViewClicked(View view) {
        if (!showCanClickTouch()) return;
        switch (view.getId()) {
            case R.id.mTvCloseMic:
                mOpenMic = !mOpenMic;
                setMicOpenState();
                if (mCallController != null) mCallController.onCallOpenMic(mOpenMic);
                break;
            case R.id.mTvHangup:

                hangUp();
                break;
            case R.id.mTvHandsFree:
                mOpenSpeak = !mOpenSpeak;
                setSpeakOpenState();
                if (mCallController != null) mCallController.onCallOpenSpeak(mOpenSpeak);
                break;
            case R.id.mTvSendGift:
                if (getActivity() == null) return;
                showGiftDialog();
                break;
        }
    }

    public void showGiftDialog() {
        if (HnUserControl.getInstance().isMe(mRoomBean.getSender_match_user().getUser_id())) {
            HnGiftDialog.newInstance(null, mRoomBean.getRecipient_match_user().getUser_id(),
                    mRoomBean.getRecipient_match_user().getUser_name(),
                    mRoomBean.getRecipient_match_user().getUser_avatar(),
                    null, HnGiftDialog.SendUser, false)
                    .setOnSendGiftListener(this)
                    .show(getChildFragmentManager(), "gift");
        }else {
            HnGiftDialog.newInstance(null, mRoomBean.getSender_match_user().getUser_id(),
                    mRoomBean.getSender_match_user().getUser_name(),
                    mRoomBean.getSender_match_user().getUser_avatar(),
                    null, HnGiftDialog.SendUser, false)
                    .setOnSendGiftListener(this)
                    .show(getChildFragmentManager(), "gift");
        }
    }

    public void hangUp(){
        if (mRoomBean == null) return;
        mCallBiz.callVideoHangup(mRoomBean.getCall_id());
    }

    public void setMicOpenState(boolean state) {
        mOpenMic = state;

    }

    public void setSpeakerOpenState(boolean state) {
        mOpenSpeak = state;
    }

    /**
     * 麦克风开关
     */
    private void setMicOpenState() {
        if (mTvCloseMic == null) return;
        if (mOpenMic) {
            mTvCloseMic.setTopDrawable(R.drawable.tx_icon_call_voice_speak_open);
        } else {
            mTvCloseMic.setTopDrawable(R.drawable.tx_icon_call_voice_speak_close);
        }
    }

    /**
     * 是否免提
     */
    private void setSpeakOpenState() {
        if (mTvHandsFree == null) return;
        if (mOpenSpeak) {
            mTvHandsFree.setTopDrawable(R.drawable.tx_icon_call_voice_mic_open);
        } else {
            mTvHandsFree.setTopDrawable(R.drawable.tx_icon_call_voice_mic_close);
        }
    }


    @Override
    public void onDestroy() {
        super.onDestroy();
        closeHeartBeatObservable();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        closeHeartBeatObservable();
    }

    @Override
    public void requesting() {
        if (mActivity == null) return;
        mActivity.showDoing("", true, null);
    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (mActivity == null || mCallBiz == null) return;
        mActivity.done();
        if (mCallBiz.CallVideoHangup.equals(type)) {
            if (mCallController != null) mCallController.onCallChatHangup();
        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (mActivity == null || mCallBiz == null) return;
        mActivity.done();
        if (mCallBiz.CallVideoHangup.equals(type)) {
            HnToastUtils.showCenterToast(msg);
        }
    }

    /**
     * 定时器：用于计算直播间的时间
     */
    public void startHeartBeat(long time) {
        if (mRoomBean == null || TextUtils.isEmpty(mRoomBean.getCall_id())) return;
        if (mTvConnectSuccess != null) {
            mTvConnectSuccess.setVisibility(View.VISIBLE);
            mTvConnectSuccess.postDelayed(new Runnable() {
                @Override
                public void run() {
                    if (mTvConnectSuccess == null || mActivity == null) return;
                    mTvConnectSuccess.setVisibility(View.GONE);
                }
            }, 3000);
        }
        closeHeartBeatObservable();
        mObservable = Observable.interval(0, 1, TimeUnit.SECONDS)
                .subscribeOn(Schedulers.io())
                .observeOn(AndroidSchedulers.mainThread())
                .subscribe(aLong -> {
                    if (mActivity == null) return;
                    if (aLong % 10 == 0) {
                        HnCallBiz.callVoiceHeart(mRoomBean.getCall_id());
                    }
                    if (mCallController != null) {
                        mCallController.onUpdateChatTime(getChatTime(aLong + 1 + time));
                    }
                });
    }

    /**
     * 关闭定时器
     */
    public void closeHeartBeatObservable() {
        if (mObservable != null) {
            mObservable.dispose();
            mObservable=null;
        }
    }


    public static String getChatTime(long seconds) {
        if (seconds == 0) return "00:00";
        long hour = seconds / 60 / 60;
        long minute = (seconds - hour * 60 * 60) / 60;
        long sec = (seconds - hour * 60 * 60) - minute * 60;
        if (hour == 0) {
            return ((minute < 10) ? ("0" + minute) : minute) + ":" + ((sec < 10) ? ("0" + sec) : sec);
        } else {
            return ((hour < 10) ? ("0" + hour) : hour) + ":" + ((minute < 10) ? ("0" + minute) : minute) + ":" + ((sec < 10) ? ("0" + sec) : sec);
        }
    }

    @Override
    public void onSuccess(HnGiftSendSucceccBean bean) {
        EventBus.getDefault().post(new HnCallVoiceSendGiftEventBusBean(bean));

    }


    @Override
    public void onWall(String mRoomOrPostId, String mUserId, String mUserName, String mUserAvater, ArrayList<TtEnterRoomMessageModel.DBean.RoomSeatBean> mMicData, String mSendType, boolean mPublicChat, boolean mInRoom, HnGiftEvent mSelectGift) {
        HnGiftWallDialog.newInstance(mRoomOrPostId, mUserId, mUserName, mUserAvater, mMicData, mSendType, mPublicChat, mInRoom, mSelectGift).setOnSendGiftListener(this)
                .show(getChildFragmentManager(), "");
    }
}
