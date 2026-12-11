package com.yuyin.live.ui.chat.fragment;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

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

public class HnCallVoiceDialFragment extends BaseFragment implements BaseRequestStateListener, HnOnSendGiftListener {
    private final int CALL_USER_WAIT_CANCEL = 10014;
    private final int CALL_USER_WAIT_HINT = 10015;
    protected HnCallVoiceController mCallController;
    protected long mClickTime = 0;

    @BindView(R.id.mTvCloseMic)
    HnSkinTextView mTvCloseMic;
    @BindView(R.id.mTvHandsFree)
    HnSkinTextView mTvHandsFree;
    @BindView(R.id.mTvSendGift)
    ImageView mTvSendGift;

    private boolean mOpenMic = true;//麦克风是否开启
    private boolean mOpenSpeak = false;//免提是否开启
    private HnCallVoiceBean mRoomBean;
    private HnCallBiz mCallBiz;
    private Disposable mObservable;
    public static HnCallVoiceDialFragment getInstance(HnCallVoiceBean mRoomBean) {
        HnCallVoiceDialFragment fragment = new HnCallVoiceDialFragment();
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
        return R.layout.fragment_call_voice_dial;
    }

    @Override
    public void initView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        mRoomBean = getArguments().getParcelable("bean");
        mCallBiz = new HnCallBiz(mActivity);
        mCallBiz.setListener(this);
    }

    @Override
    protected void initData() {
        setMicOpenState();
        setSpeakOpenState();
        mHandler.sendEmptyMessageDelayed(CALL_USER_WAIT_HINT, 30 * 1000);
        startHeartBeat();
    }

    private void setSpeakOpenState() {
        if (mOpenSpeak) {
            mTvHandsFree.setTopDrawable(R.drawable.tx_icon_call_voice_mic_open);
        } else {
            mTvHandsFree.setTopDrawable(R.drawable.tx_icon_call_voice_mic_close);
        }
    }

    private void setMicOpenState() {
        if (mOpenMic) {
            mTvCloseMic.setTopDrawable(R.drawable.tx_icon_call_voice_speak_open);
        } else {
            mTvCloseMic.setTopDrawable(R.drawable.tx_icon_call_voice_speak_close);
        }
    }


    @OnClick({R.id.mTvCancel, R.id.mTvCloseMic, R.id.mTvHandsFree,R.id.mTvSendGift})
    public void onViewClicked(View view) {
        switch (view.getId()) {
            case R.id.mTvCancel:
                if (!showCanClickTouch()) return;
                mCallBiz.callVideoCancelAnswer(mRoomBean.getCall_id(), false);
                break;
            case R.id.mTvCloseMic:
                if (!showCanClickTouch()) return;
                mOpenMic = !mOpenMic;
                setMicOpenState();
                if (mCallController != null) mCallController.onCallOpenMic(mOpenMic);
                break;
            case R.id.mTvHandsFree:
                if (!showCanClickTouch()) return;
                mOpenSpeak = !mOpenSpeak;
                setSpeakOpenState();
                if (mCallController != null) mCallController.onCallOpenSpeak(mOpenSpeak);
                break;
            case R.id.mTvSendGift:
                if (getActivity() == null) return;
                if (!showCanClickTouch()) return;
                showGiftDialog();
                break;
        }
    }

    public void showGiftDialog() {
        if (HnUserControl.getInstance().isMe(mRoomBean.getSender_match_user().getUser_id())) {
            HnGiftDialog.newInstance(null, mRoomBean.getRecipient_match_user().getUser_id(), mRoomBean.getRecipient_match_user().getUser_name(), mRoomBean.getRecipient_match_user().getUser_avatar(),
                    null, HnGiftDialog.SendUser, false).setOnSendGiftListener(this).show(getChildFragmentManager(), "gift");
        }else {
            HnGiftDialog.newInstance(null, mRoomBean.getSender_match_user().getUser_id(), mRoomBean.getSender_match_user().getUser_name(), mRoomBean.getSender_match_user().getUser_avatar(),
                    null, HnGiftDialog.SendUser, false).setOnSendGiftListener(this).show(getChildFragmentManager(), "gift");
        }
    }

    @Override
    public void requesting() {

    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (mActivity == null || mCallBiz == null) return;
        if (mCallBiz.CallVideoCancel.equals(type)) {
            if ("Y".equals(response)) {
                HnToastUtils.showCenterToast(R.string.other_no_answer);
            }else {
                HnToastUtils.showCenterToast(R.string.you_have_cancel_voice_call);
            }
            if (mCallController != null) mCallController.onCallDialUserCancel();
        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (mActivity == null || mCallBiz == null) return;
        HnToastUtils.showCenterToast(msg);
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        if (mHandler != null) {
            mHandler.removeMessages(CALL_USER_WAIT_HINT);
            mHandler.removeMessages(CALL_USER_WAIT_CANCEL);
        }
        closeHeartBeatObservable();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        if (mHandler != null) {
            mHandler.removeMessages(CALL_USER_WAIT_HINT);
            mHandler.removeMessages(CALL_USER_WAIT_CANCEL);
        }
        closeHeartBeatObservable();
    }

    @SuppressLint("HandlerLeak")
    private Handler mHandler = new Handler() {
        @Override
        public void handleMessage(Message msg) {
            super.handleMessage(msg);
            switch (msg.what) {
                case CALL_USER_WAIT_HINT:
                    HnToastUtils.showCenterToast(R.string.other_phone_not_hand_please_wait_try);
                    mHandler.sendEmptyMessageDelayed(CALL_USER_WAIT_CANCEL, 30 * 1000);
                    break;
                case CALL_USER_WAIT_CANCEL:
                    mCallBiz.callVideoCancelAnswer(mRoomBean.getCall_id(), true);
                    break;
            }
        }
    };

    /**
     * 定时器：用于计算直播间的时间
     */
    public void startHeartBeat() {
        if (mRoomBean == null || TextUtils.isEmpty(mRoomBean.getCall_id())) return;
        closeHeartBeatObservable();
        mObservable = Observable.interval(0, 10, TimeUnit.SECONDS)
                .subscribeOn(Schedulers.io())
                .observeOn(AndroidSchedulers.mainThread())
                .subscribe(aLong -> {
                    if (mActivity == null) return;
                        HnCallBiz.callVoiceWaitAnswerHeart(mRoomBean.getCall_id());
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
