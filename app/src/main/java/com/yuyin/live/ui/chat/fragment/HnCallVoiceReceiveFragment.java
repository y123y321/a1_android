package com.yuyin.live.ui.chat.fragment;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;

import com.hn.library.base.BaseFragment;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.permission.HnCheckPermissionUtil;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.reslibrarytwo.bean.HnCallVoiceBean;
import com.tbruyelle.rxpermissions2.RxPermissions;
import com.yanzhenjie.permission.runtime.Permission;
import com.yuyin.live.R;
import com.yuyin.live.ui.chat.activity.HnCallVoiceActivity;
import com.yuyin.live.biz.HnCallBiz;

import java.util.concurrent.TimeUnit;

import butterknife.OnClick;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;

/**
 */

public class HnCallVoiceReceiveFragment extends BaseFragment implements BaseRequestStateListener {

    protected HnCallVoiceController mCallController;
    protected long mClickTime = 0;

    private boolean mHavePermission = false;
    private HnCallVoiceBean mRoomBean;
    private HnCallBiz mCallBiz;
    private Disposable mObservable;
    public static HnCallVoiceReceiveFragment getInstance(HnCallVoiceBean mRoomBean) {
        HnCallVoiceReceiveFragment fragment = new HnCallVoiceReceiveFragment();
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

    public void setCallUserController(HnCallVoiceController mSeatController) {
        this.mCallController = mSeatController;
    }

    public void removeCallUserController() {
        this.mCallController = null;
    }


    @Override
    public int getContentViewId() {
        return R.layout.fragment_call_voice_receive;
    }

    @Override
    public void initView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        mRoomBean = getArguments().getParcelable("bean");
        mCallBiz = new HnCallBiz(mActivity);
        mCallBiz.setListener(this);

    }


    @Override
    protected void initData() {
        startHeartBeat();
    }

    @SuppressLint("WrongConstant")
    @OnClick({R.id.mTvRefuse, R.id.mTvAnswer})
    public void onViewClicked(View view) {
        switch (view.getId()) {
            case R.id.mTvRefuse:
                if (!showCanClickTouch()) return;
                mCallBiz.callVideoRefuseAnswer(mRoomBean.getCall_id());
                break;
            case R.id.mTvAnswer:
                if (!showCanClickTouch()) return;
                if (mHavePermission) {
                    mCallBiz.callVideoAnswer(mRoomBean.getCall_id());
                    return;
                }

                new RxPermissions(this).request(Permission.RECORD_AUDIO)
                        .subscribe(new Consumer<Boolean>() {
                            @Override
                            public void accept(@NonNull Boolean granted) throws Exception {
                                if (granted){
                                    if (mActivity == null) return;
                                    ((HnCallVoiceActivity)mActivity).openMic();
                                    mHavePermission = true;
                                    mCallBiz.callVideoAnswer(mRoomBean.getCall_id());
                                }else {
                                    if (mActivity.isFinishing()) return;
                                    HnCheckPermissionUtil.getInstance().showToSettingDialog(mActivity,
                                            String.format(HnUiUtils.getString(R.string.message_permission_always_failed),
                                                    TextUtils.join("\n", Permission.transformText(mActivity,Permission.RECORD_AUDIO))));
                                }
                            }});
                break;
        }
    }

    @Override
    public void requesting() {

    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (mActivity == null || mActivity.isFinishing() || mActivity.isDestroyed() || mCallBiz == null) return;
        if (mCallBiz.CallVideoAnswer.equals(type)) {
            if (mCallController != null) mCallController.onCallReceiveUserAnswer("", true);

        } else if (mCallBiz.CallVideoRefuse.equals(type)) {
            HnToastUtils.showCenterToast(R.string.you_have_refuse_call_voice);
            if (mCallController != null) mCallController.onCallReceiveUserRefuse();
        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (mActivity == null || mCallBiz == null) return;
        HnToastUtils.showCenterToast(msg);
    }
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
    public void onDestroy() {
        super.onDestroy();
        closeHeartBeatObservable();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        closeHeartBeatObservable();
    }
}
