package com.yuyin.live.ui.chat.activity;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.view.animation.AnimationUtils;
import android.view.animation.ScaleAnimation;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.coorchice.library.SuperTextView;
import com.hn.library.base.BaseActivity;
import com.hn.library.config.HnUrl;
import com.hn.library.config.NetConstant;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.fresco.FrescoImageView;
import com.hn.library.location.HnLocationBiz;
import com.hn.library.okgocallback.HnHashMap;
import com.hn.library.okgocallback.JsonCallback;
import com.hn.library.svga.SVGAUtilKt;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUtils;
import com.lzy.okgo.OkGo;
import com.opensource.svgaplayer.SVGADrawable;
import com.opensource.svgaplayer.SVGADynamicEntity;
import com.opensource.svgaplayer.SVGAImageView;
import com.opensource.svgaplayer.SVGAVideoEntity;
import com.reslibrarytwo.bean.HnChatFriendMsgBean;
import com.reslibrarytwo.event.HnChatMatchSuccessEvent;
import com.reslibrarytwo.model.BaseResponseModel;
import com.reslibrarytwo.model.HnChatMatchStartModel;
import com.yuyin.live.R;
import com.yuyin.live.ui.chat.model.HnMessageListModel;
import com.yuyin.live.track.HnTracking;
import com.yuyin.live.track.HnTrackingConstant;
import com.yuyin.live.widget.fastmatch.TtFastMatchView;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

import java.util.Random;
import java.util.concurrent.TimeUnit;

import butterknife.BindView;
import butterknife.OnClick;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

public class HnChatMatchActivity extends BaseActivity {
    @BindView(R.id.mSVGAAnim)
    SVGAImageView mSVGAAnim;
    @BindView(R.id.mIvMatchHead)
    FrescoImageView mIvMatchHead;
    @BindView(R.id.mTvHint)
    TextView mTvHint;
    @BindView(R.id.mTvState)
    TextView mTvState;
    @BindView(R.id.mTvCancel)
    SuperTextView mTvCancel;
    @BindView(R.id.ivGifP)
    FrescoImageView ivGifP;
    @BindView(R.id.ivFastMatchFail)
    ImageView ivFastMatchFail;
    @BindView(R.id.rlRoot)
    RelativeLayout rlRoot;

    private final int Match_Start=0;
    private final int Match_Fail=1;
    private final int Match_Success=2;

    private int mType=Match_Start;

    private  long mMinWaitSeconds=3,mMaxWaitSeconds=10;
    private String mStartAnim="svga_chat_match_anim.svga",mFailAnim="svga_chat_match_fail.svga",mSuccessAnim="svga_chat_match_success.svga";
    private HnChatMatchSuccessEvent.DataBean mSuccessBean;

    private Disposable mObservable;

    private int mHeaderRes[] = {
            R.drawable.touxiang_1,
            R.drawable.touxiang_2,
            R.drawable.touxiang_3,
            R.drawable.touxiang_4,
            R.drawable.touxiang_5,
            R.drawable.touxiang_6,
            R.drawable.touxiang_7,
            R.drawable.touxiang_8,
            R.drawable.touxiang_9,
            R.drawable.touxiang_10,
            R.drawable.touxiang_11,
            R.drawable.touxiang_12,
            R.drawable.touxiang_13,
            R.drawable.touxiang_14,
            R.drawable.touxiang_15,
            R.drawable.touxiang_16,
            R.drawable.touxiang_17,
            R.drawable.touxiang_18,
            R.drawable.touxiang_19,
            R.drawable.touxiang_20,
    };
    private Random mRandom;

    private TtFastMatchView ttFastView;

    @Override
    public int getContentViewId() {
        return R.layout.activity_chat_match;
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {
        if(!EventBus.getDefault().isRegistered(this)){
            EventBus.getDefault().register(this);
        }
        setImmersionStatue();
        setShowTitleBar(false);
        setSwipeBackEnable(false);
    }

    @Override
    public void getInitData() {
//        setSVGAAnimAndState(mStartAnim,Match_Start,null);
        startMatch();

    }

    private void addFastViewToParent(){
        ttFastView = new TtFastMatchView(this);
        RelativeLayout.LayoutParams params = new RelativeLayout.LayoutParams(RelativeLayout.LayoutParams.MATCH_PARENT,RelativeLayout.LayoutParams.MATCH_PARENT);
        params.topMargin = (int) HnUtils.dp2px(getResources(),60.0f);
        ttFastView.setLayoutParams(params);
        if (rlRoot != null){
            rlRoot.addView(ttFastView,0);
        }
    }

    @SuppressLint("SetTextI18n")
    private void setSVGAAnimAndState(String anim, int state, String userName){
        mType=state;
        switch (state){
            case Match_Start:
                if (ttFastView == null){
                    addFastViewToParent();
                }
                ttFastView.setVisibility(View.VISIBLE);
                ttFastView.startAnim();
                mSVGAAnim.setVisibility(View.GONE);
                mTvHint.setText(R.string.chat_match_now_hint);
                mTvState.setText(R.string.chat_match_ing);
                mTvCancel.setText(R.string.cancel);
                mTvCancel.setVisibility(View.GONE);
                mIvMatchHead.setVisibility(View.GONE);
                ivGifP.setVisibility(View.VISIBLE);
                ivFastMatchFail.setVisibility(View.GONE);
                FrescoExtKt.setControllerDefRes(ivGifP,R.drawable.icon_gif_fast_match_p);

                SVGAUtilKt.loadSVGAFromAssets(mSVGAAnim, anim, new Function1<SVGAVideoEntity, Unit>() {
                    @Override
                    public Unit invoke(SVGAVideoEntity videoItem) {
                        try {
                            SVGADynamicEntity dynamicEntity = new SVGADynamicEntity();
                            if (mRandom == null) {
                                mRandom = new Random();
                            }
                            int result;
                            for (int i = 0; i < 5; i++) {
                                result = mRandom.nextInt(mHeaderRes.length);
                                if (result < 0) {
                                    result = 0;
                                }
                                if (result >= mHeaderRes.length) {
                                    result = mHeaderRes.length - 1;
                                }
                                Bitmap bitmap = BitmapFactory.decodeResource(getResources(), mHeaderRes[result]);
                                switch (i) {
                                    case 0:
                                        dynamicEntity.setDynamicImage(bitmap, "psd_17");
                                        break;
                                    case 1:
                                        dynamicEntity.setDynamicImage(bitmap, "psd_19");
                                        break;
                                    case 2:
                                        dynamicEntity.setDynamicImage(bitmap, "psd_21");
                                        break;
                                    case 3:
                                        dynamicEntity.setDynamicImage(bitmap, "psd_23");
                                        break;
                                    case 4:
                                        dynamicEntity.setDynamicImage(bitmap, "psd_25");
                                        break;
                                }
                            }
                            if (mSVGAAnim != null) {
                                SVGADrawable drawable = new SVGADrawable(videoItem, dynamicEntity);
                                mSVGAAnim.setImageDrawable(drawable);
                                mSVGAAnim.stepToFrame(0, true);
                            }
                        } catch (Exception e) {
                            if (mSVGAAnim != null) {
                                mSVGAAnim.setVideoItem(videoItem);
                                mSVGAAnim.startAnimation();
                            }
                        }
                        return null;
                    }
                }, () -> null);
                break;
            case Match_Fail:
                mSVGAAnim.setVisibility(View.GONE);
                if (rlRoot != null && rlRoot.getChildAt(0) instanceof TtFastMatchView){
                    rlRoot.removeViewAt(0);
                    ttFastView = null;
                }
                mTvState.setText(R.string.chat_match_fail);
                mTvHint.setText(R.string.chat_match_fail_hint);
                mTvCancel.setText(R.string.again_try);
                mIvMatchHead.setVisibility(View.GONE);
                ivGifP.setVisibility(View.GONE);

                ivFastMatchFail.setVisibility(View.VISIBLE);
                startAlphaAnim(ivFastMatchFail, 0.0f, 1.0f);
                ivGifP.setVisibility(View.GONE);
//                startAlphaAnim(ivGifP,1.0f,0.0f);
                mTvCancel.setVisibility(View.VISIBLE);
                startAlphaAnim(mTvCancel, 0.0f, 1.0f);
                break;
            case Match_Success:
                mSVGAAnim.setVisibility(View.GONE);
                if (rlRoot != null && rlRoot.getChildAt(0) instanceof TtFastMatchView){
                    rlRoot.removeViewAt(0);
                    ttFastView = null;
                }
                mTvState.setText(userName);
                mTvHint.setText(R.string.chat_match_success_hint);
                mTvCancel.setVisibility(View.GONE);
                FrescoExtKt.setControllerDefUrlNoPlace(mIvMatchHead, mSuccessBean.getSuccess_user_avatar());
                mIvMatchHead.setVisibility(View.VISIBLE);
                startScaleAnim();
                ivFastMatchFail.setVisibility(View.GONE);
                ivGifP.setVisibility(View.VISIBLE);
                FrescoExtKt.setControllerDefRes(ivGifP,R.drawable.icon_fast_match_success_p);
                break;
        }
    }

    private void startScaleAnim(){
        ScaleAnimation scaleAnimation = (ScaleAnimation) AnimationUtils.loadAnimation(this, R.anim.scale_to_visible);
        mIvMatchHead.startAnimation(scaleAnimation);
    }

    private synchronized void startAlphaAnim(View view,float from,float to){
        AlphaAnimation alphaAnimation2 = new AlphaAnimation(from, to);
        alphaAnimation2.setDuration(800);
        alphaAnimation2.setFillAfter(true);
        alphaAnimation2.setRepeatCount(0);
        view.startAnimation(alphaAnimation2);
    }

    @OnClick({R.id.mTvCancel,R.id.mIvFinish})
    public void onViewClicked(View view) {
        switch (view.getId()){
            case R.id.mIvFinish:
                if(Match_Success==mType)return;
                finish();
                break;
            case R.id.mTvCancel:
                switch (mType){
                    case Match_Start:
                        finish();
                        break;
                    case Match_Fail:
                        startMatch();
                        break;
                }
                break;
        }

    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (mSVGAAnim != null) {
            mSVGAAnim.stopAnimation();
            mSVGAAnim.clearAnimation();
            mSVGAAnim.clear();
        }
        mSuccessBean=null;
        closeHeartBeatObservable();
        EventBus.getDefault().unregister(this);
    }

    private void startMatch() {
        if (ivGifP != null){
            ivGifP.clearAnimation();
            mTvCancel.clearAnimation();
            ivFastMatchFail.clearAnimation();
            mIvMatchHead.clearAnimation();
        }

        HnHashMap map = new HnHashMap();
        if (HnLocationBiz.getInsrance().getLocation() != null) {
            map.put("province", HnLocationBiz.getInsrance().getLocation().getProvince());
            map.put("city", HnLocationBiz.getInsrance().getLocation().getCity());
            map.put("zone", HnLocationBiz.getInsrance().getLocation().getAddress());
        }
        mSuccessBean=null;
        OkGo.<HnChatMatchStartModel>post(NetConstant.setHttpUrl(HnUrl.USER_USER_QUICKMATCH))
                .params(map)
                .isMultipart(true)
                .execute(new JsonCallback<HnChatMatchStartModel>() {
                    @Override
                    public void onRequestSuccess(HnChatMatchStartModel model, String response) {
                        if(model.getD()!=null){
                            mMinWaitSeconds=model.getD().getMin_wait_seconds();
                            mMaxWaitSeconds=model.getD().getMax_wait_seconds();
                        }

                        setSVGAAnimAndState(mStartAnim,Match_Start,null);
                        startHeartBeat();
                    }

                    @Override
                    public void onRequestFailure(int code, String msg) {
                        if(isFinishing())return;
                        HnToastUtils.showCenterToast(msg);
                        setSVGAAnimAndState(mFailAnim,Match_Fail,null);
                    }
                });
    }
    private void sureMatch() {
        if (mSuccessBean == null) return;
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.USER_USER_CONFIRMQUICKMATCH))
                .params("match_id",mSuccessBean.getQuick_match_id())
                .isMultipart(true)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (mSuccessBean == null) return;
                        HnChatActivity.luncher(HnChatMatchActivity.this,
                                new HnChatFriendMsgBean(mSuccessBean.getSuccess_user_id(),
                                        mSuccessBean.getSuccess_user_avatar(),
                                        mSuccessBean.getSuccess_user_nickname()), false);

//                        EventBus.getDefault().post( new HnSendMsgUpdataMsgListEvent(mSuccessBean.getUser_avatar(),
//                                mSuccessBean.getUser_nickname(), System.currentTimeMillis(),
//                                HnUiUtils.getString(R.string.match_success_hint), mSuccessBean.getUser_id()));
                        EventBus.getDefault().post(new HnMessageListModel());
                        finish();
                    }

                    @Override
                    public void onRequestFailure(int code, String msg) {
                        if(isFinishing())return;
                        HnToastUtils.showCenterToast(msg);
                    }
                });
    }
    @Subscribe(threadMode = ThreadMode.MAIN)
    public void matchSuccessData(HnChatMatchSuccessEvent event){
        if(event.getData()!=null){
            mSuccessBean=event.getData();
        }
    }

    /**
     * 定时器：用于计算直播间的时间
     */
    public void startHeartBeat() {

        if (mObservable != null) mObservable.dispose();
        mObservable = Observable.interval(0, 1, TimeUnit.SECONDS)
                .subscribeOn(Schedulers.io())
                .observeOn(AndroidSchedulers.mainThread())
                .subscribe(aLong -> {
                    if (isFinishing()) return;

                    if (aLong>mMaxWaitSeconds) {
                        closeHeartBeatObservable();
                       setSVGAAnimAndState(mFailAnim,Match_Fail,null);
//                       setSVGAAnimAndState(mFailAnim,Match_Success,"12355");
                    }else if(aLong>=mMinWaitSeconds){
                        if(mSuccessBean!=null&&mSuccessBean.haveUser()){
                            setSVGAAnimAndState(mSuccessAnim,Match_Success,mSuccessBean.getSuccess_user_nickname());
                            closeHeartBeatObservable();
                            if(mTvState!=null){
                                mTvState.postDelayed(new Runnable() {
                                    @Override
                                    public void run() {
                                        if(isFinishing())return;
                                        sureMatch();
                                    }
                                },1000);
                            }

                        }
                    }
                });

    }

    /**
     * 关闭定时器
     */
    public void closeHeartBeatObservable() {
        if (mObservable != null) {
            mObservable.dispose();
        }

    }

    @Override
    protected void onResume() {
        super.onResume();
        random = HnTracking.INSTANCE.getRandomStr();
        HnTracking.INSTANCE.onPageStart(HnTrackingConstant.Companion.getHOME_SPEED_MATCHING(),random);
    }

    @Override
    protected void onPause() {
        super.onPause();
        HnTracking.INSTANCE.onPageEnd(HnTrackingConstant.Companion.getHOME_SPEED_MATCHING(),random);
    }
}
