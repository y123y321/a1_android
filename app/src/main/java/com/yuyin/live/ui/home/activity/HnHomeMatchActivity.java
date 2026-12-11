package com.yuyin.live.ui.home.activity;

import android.os.Bundle;
import androidx.recyclerview.widget.RecyclerView;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.google.gson.Gson;

import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.config.HnConstants;
import com.hn.library.config.HnUrl;
import com.hn.library.config.NetConstant;
import com.hn.library.control.HnUserControl;
import com.hn.library.dialog.CommDialog;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.okgocallback.JsonCallback;
import com.hn.library.svga.SVGAUtilKt;
import com.hn.library.utils.HnDimenUtil;
import com.hn.library.utils.HnLogUtils;
import com.hn.library.utils.HnServiceErrorUtil;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.fresco.FrescoImageView;
import com.hn.library.view.swipecards.CardLayoutManager;
import com.hn.library.view.swipecards.CardSetting;
import com.hn.library.view.swipecards.CardTouchHelperCallback;
import com.hn.library.view.swipecards.OnSwipeCardListener;
import com.hn.library.view.swipecards.utils.ReItemTouchHelper;
import com.hn.library.writelog.HnWriteLogSDCard;
import com.lzy.okgo.OkGo;
import com.opensource.svgaplayer.SVGACallback;
import com.opensource.svgaplayer.SVGAImageView;
import com.opensource.svgaplayer.SVGAVideoEntity;
import com.rance.chatui.enity.IMMessageImpl;
import com.rance.chatui.enity.MessageBuilder;
import com.rance.chatui.enity.MessageInfo;
import com.rance.chatui.enity.MessageType;
import com.rance.chatui.imsdk.ChatSendMessageUtil;
import com.rance.chatui.util.MediaManager;
import com.reslibrarytwo.bean.HnChatFriendMsgBean;
import com.reslibrarytwo.event.HnSendMsgUpdataMsgListEvent;
import com.reslibrarytwo.model.BaseResponseModel;
import com.reslibrarytwo.model.HnHomeVoiceRecommendModel;
import com.reslibrarytwo.model.HnRecomdVoiceLikeModel;
import com.tencent.imsdk.v2.V2TIMMessage;
import com.yuyin.live.R;
import com.yuyin.live.ui.bindphone.activity.HnBindPhoneHintActivity;
import com.yuyin.live.ui.chat.activity.HnChatActivity;
import com.yuyin.live.ui.community.activity.HnVoicePublishActivty;
import com.yuyin.live.ui.user.adapter.HnMatchAdapter;
import com.yuyin.live.biz.HnVoiceBiz;
import com.yuyin.live.ui.home.dailog.HnMatchSelectPop;
import com.yuyin.live.track.HnTracking;
import com.yuyin.live.track.HnTrackingConstant;
import com.yuyin.live.widget.startAnim.HnStartAnimEntity;
import com.yuyin.live.widget.startAnim.HnStartAnimLayout;

import org.greenrobot.eventbus.EventBus;

import java.util.ArrayList;
import java.util.List;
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

/**
 */

public class HnHomeMatchActivity extends BaseActivity implements BaseRequestStateListener {
    @BindView(R.id.mViewTop)
    View mViewTop;
    @BindView(R.id.loading)
    HnLoadingLayout mLoadLayout;
    @BindView(R.id.mRecycler)
    RecyclerView mRecycler;
    @BindView(R.id.mEmpty)
    LinearLayout mEmpty;
    @BindView(R.id.mRlBottom)
    RelativeLayout mRlBottom;
    @BindView(R.id.mSVGAImage)
    SVGAImageView mSVGAImage;
    @BindView(R.id.mLlSvga)
    RelativeLayout mLlSvga;
    @BindView(R.id.mStartAnim)
    HnStartAnimLayout mStartAnim;
    @BindView(R.id.mIvImg)
    FrescoImageView mIvImg;
    @BindView(R.id.mRlWave)
    RelativeLayout mRlWave;

    private Disposable mChatObservable;

    private List<HnHomeVoiceRecommendModel.DBean.ListBean> mData = new ArrayList<>();
    private HnMatchAdapter mAdapter;
    private List<HnStartAnimEntity> mPointData = new ArrayList<>();
    private Random mRandom = new Random();

    private ReItemTouchHelper mReItemTouchHelper;
    private CardTouchHelperCallback mHelperCallback;
    private HnVoiceBiz mVoiceBiz;
    private long mClickTime = 0;
    private Gson mGson;

    private String mErrMsg = "想进一步了解Ta，快去录制声音吧!";
    private boolean isShowErrDialog = false;

    private CardSetting mCardSetting;


    private HnMatchSelectPop mPopWindow;

    private String mSelectSex = HnConstants.ALLSEX;
    private boolean isChangeSelect = false;

    private boolean showDialog = false;

    @Override
    public int getContentViewId() {
        return R.layout.fragment_match;
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {
        addRelateStatusBar(mViewTop);
        setImmersionStatue();
        setShowTitleBar(false);

        if (HnConstants.BOY.equals(HnUserControl.getInstance().getUserGender())) {
            mSelectSex = HnConstants.GIRL;
        } else {
            mSelectSex = HnConstants.BOY;
        }

        mVoiceBiz = new HnVoiceBiz(this);
        mVoiceBiz.setListener(this);
        setLoadViewState(HnLoadingLayout.Loading, mLoadLayout);
        mLoadLayout.setOnReloadListener(v -> {
            getData();
        });

        FrescoExtKt.setControllerDefUrlNoPlace(mIvImg,HnUserControl.getInstance().getUserAvatar());

        mLlSvga.setOnTouchListener(new View.OnTouchListener() {
            @Override
            public boolean onTouch(View view, MotionEvent motionEvent) {
                return true;
            }
        });

        mSVGAImage.setCallback(new SVGACallback() {
            @Override
            public void onPause() {

            }

            @Override
            public void onFinished() {
                mHelperCallback.setSwitchListener(true);
                if (mLlSvga != null) mLlSvga.setVisibility(View.GONE);
            }

            @Override
            public void onRepeat() {

            }

            @Override
            public void onStep(int i, double v) {

            }
        });

        mCardSetting = new CardSetting();
        mCardSetting.setSwipeListener(new OnSwipeCardListener<HnHomeVoiceRecommendModel.DBean.ListBean>() {
            @Override
            public void onSwiping(RecyclerView.ViewHolder viewHolder, float dx, float dy, int direction) {
                switch (direction) {
                    case ReItemTouchHelper.LEFT:
                    case ReItemTouchHelper.RIGHT:
                        if (isShowErrDialog) {
                            showErrDialog(null);
                        }
                        break;
                }
            }

            @Override
            public void onSwipedOut(RecyclerView.ViewHolder viewHolder, HnHomeVoiceRecommendModel.DBean.ListBean item, int direction) {
                if (isFinishing()) return;
                switch (direction) {
                    case ReItemTouchHelper.LEFT:
                        if (mVoiceBiz != null) mVoiceBiz.disLikeVoice(item.getShort_posts_id());
                        break;
                    case ReItemTouchHelper.RIGHT:
                        startLikeAnim();
                        mHelperCallback.setSwitchListener(false);
                        if (mVoiceBiz != null)
                            mVoiceBiz.likeVoice(item.getShort_posts_id(), item);
                        break;
                }
                stopVoicePlay();
//               if (mAdapter != null && mAdapter.getItemCount() < 2) {
//                    getData();
//                }
//                showSuccess();
//                showEmptyView();
            }

            @Override
            public void onSwipedClear() {
                getData();
                showSuccess();
                showEmptyView();
            }
        });
        mHelperCallback = new CardTouchHelperCallback(mRecycler, mData, mCardSetting);
        mReItemTouchHelper = new ReItemTouchHelper(mHelperCallback);
        CardLayoutManager layoutManager = new CardLayoutManager(mReItemTouchHelper, mCardSetting);
        mRecycler.setLayoutManager(layoutManager);
        mAdapter = new HnMatchAdapter(mData);
        mRecycler.setAdapter(mAdapter);
    }

    @Override
    public void getInitData() {
        showDoing("", null);
        getData();


    }


    private void initPop() {
        if (mPopWindow == null) {
            mPopWindow = new HnMatchSelectPop(this);
            mPopWindow.setOnItemClickListener(new HnMatchSelectPop.OnItemClickListener() {
                @Override
                public void itemClick(String type) {
                    if (!mSelectSex.equals(type)) {
                        isChangeSelect = true;
                        mSelectSex = type;
                        showDoing("", null);
                        getData();
                    }
                }

                @Override
                public void dismissLis() {
                }
            });
        }
    }


    /**
     * 定时器：用于计算直播间的时间
     */
    public void startHeartBeat() {
        try {
            if (mPointData.size() == 0) {
                mPointData.add(new HnStartAnimEntity(0, 0,
                        HnDimenUtil.getScreenWidth(HnUiUtils.getContext()),
                        HnDimenUtil.getScreenWidth(HnUiUtils.getContext())));
                mPointData.add(new HnStartAnimEntity(HnDimenUtil.getScreenWidth(HnUiUtils.getContext()) / 2, 0,
                        HnDimenUtil.getScreenWidth(HnUiUtils.getContext()),
                        HnDimenUtil.getScreenWidth(HnUiUtils.getContext()) / 2));
                mPointData.add(new HnStartAnimEntity(0, HnDimenUtil.getScreenWidth(HnUiUtils.getContext()),
                        HnDimenUtil.getScreenWidth(HnUiUtils.getContext()),
                        HnDimenUtil.getScreenWidth(HnUiUtils.getContext()) * 2));
                mPointData.add(new HnStartAnimEntity(0, HnDimenUtil.getScreenHeight(HnUiUtils.getContext()) / 4,
                        HnDimenUtil.getScreenWidth(HnUiUtils.getContext()),
                        HnDimenUtil.getScreenWidth(HnUiUtils.getContext()) + HnDimenUtil.getScreenHeight(HnUiUtils.getContext()) / 4));
            }
            if (mChatObservable != null) mChatObservable.dispose();
            mChatObservable = Observable.interval(1, 2 * 1000, TimeUnit.MILLISECONDS)
                    .subscribeOn(Schedulers.io())
                    .observeOn(AndroidSchedulers.mainThread())
                    .subscribe(aLong -> {
                        if (isFinishing() || !mActivityOnResume)
                            return;
                        if (mStartAnim != null)
                            mStartAnim.addHeart(mPointData.get(mRandom.nextInt(mPointData.size())));
                    });
        } catch (Exception e) {
        }
    }

    /**
     * 关闭定时器
     */
    public void closeHeartBeatObservable() {
        if (mChatObservable != null) {
            HnWriteLogSDCard.writeLog("房间定时器--Activity", "关闭", null);
            mChatObservable.dispose();
        }

    }


    private void startLikeAnim() {
        if (mLlSvga == null || !mActivityOnResume) return;
        mLlSvga.setVisibility(View.VISIBLE);
        SVGAUtilKt.loadSVGAFromAssets(mSVGAImage, "svga_match_like.svga", new Function1<SVGAVideoEntity, Unit>() {
            @Override
            public Unit invoke(SVGAVideoEntity videoItem) {
                if (mSVGAImage != null) {
                    mSVGAImage.setVideoItem(videoItem);
                    mSVGAImage.stepToFrame(0, true);
                }
                return null;
            }
        }, () -> {
            if (mLlSvga != null) mLlSvga.setVisibility(View.GONE);
            return null;
        });
    }

    private void getData() {
        mVoiceBiz.getRecommendUserVoice(mSelectSex);
    }


    private void stopVoicePlay() {
        if (mAdapter != null) mAdapter.setPlayingStop();
        MediaManager.pause();
        HnLogUtils.logMediaPlayRelease(getClass().getSimpleName());
        MediaManager.release();
    }

    @Override
    public void onResume() {
        super.onResume();
        startHeartBeat();
        setWaveVisibility(true);
        random = HnTracking.INSTANCE.getRandomStr();
        HnTracking.INSTANCE.onPageStart(HnTrackingConstant.Companion.getHOME_DISCOVERY_FRIEND(),random);
    }

    @Override
    public void onPause() {
        super.onPause();
        stopVoicePlay();
        closeHeartBeatObservable();
        setWaveVisibility(false);
        HnTracking.INSTANCE.onPageEnd(HnTrackingConstant.Companion.getHOME_DISCOVERY_FRIEND(),random);
    }

    @OnClick({R.id.mLlPublish, R.id.mIvUnLove, R.id.mIvChatVoice, R.id.mIvLove,
            R.id.mEmpty, R.id.mTvGo, R.id.mIvSelect, R.id.mTvBack})
    public void onViewClicked(View view) {
        switch (view.getId()) {
            case R.id.mTvBack:
            case R.id.mTvGo:
                finish();
                break;
            case R.id.mIvSelect:
                initPop();
                mPopWindow.showUp(view, mSelectSex);

                break;
            case R.id.mEmpty:
                if (isShowErrDialog) {
                    showErrDialog(null);
                    return;
                }

                if ((System.currentTimeMillis() - mClickTime) < 1500) {
                    return;
                }
                mClickTime = System.currentTimeMillis();
                showDoing("", null);
                getData();
                break;
            case R.id.mLlPublish:
                getCommunityPublishPermission();
                break;
            case R.id.mIvChatVoice:
                if (mAdapter == null || mAdapter.getData() == null || mAdapter.getData().size() == 0)
                    return;
                HnChatActivity.luncher(this,
                        new HnChatFriendMsgBean(mAdapter.getData().get(0).getUser_id(),
                                mAdapter.getData().get(0).getUser_avatar(),
                                mAdapter.getData().get(0).getUser_nickname(),
                                mAdapter.getData().get(0).getUser_frame_source(),
                                mAdapter.getData().get(0).getUser_bubble_info()), true);
                break;
            case R.id.mIvUnLove:
                if (isShowErrDialog) {
                    showErrDialog(null);
                    return;
                }

                if ((System.currentTimeMillis() - mClickTime) < 1000) {
                    return;
                }
                mClickTime = System.currentTimeMillis();
                mReItemTouchHelper.swipeManually(ReItemTouchHelper.LEFT);
                break;

            case R.id.mIvLove:
                if (isShowErrDialog) {
                    showErrDialog(null);
                    return;
                }

                if ((System.currentTimeMillis() - mClickTime) < 1000) {
                    return;
                }
                mClickTime = System.currentTimeMillis();
                mReItemTouchHelper.swipeManually(ReItemTouchHelper.RIGHT);
                break;

        }
    }


    @Override
    public void requesting() {

    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (isFinishing() || mVoiceBiz == null) return;
        done();
        if (mVoiceBiz.VoiceRecommend.equals(type)) {
            HnHomeVoiceRecommendModel model = (HnHomeVoiceRecommendModel) obj;
            showSuccess();
            if (isChangeSelect) {
                mData.clear();
                if (mAdapter != null) mAdapter.notifyDataSetChanged();
            }

            if (model.getD().getList() != null) {
                mData.addAll(model.getD().getList());
            }
            if (mAdapter != null) mAdapter.notifyDataSetChanged();
            showEmptyView();

        } else if (mVoiceBiz.VoiceRecommendLike.equals(type)) {

            HnRecomdVoiceLikeModel model = (HnRecomdVoiceLikeModel) obj;
            if (!TextUtils.isEmpty(model.getD().getSay_hi_content())
                    && model.getD().getItem() != null) {

                if (HnUserControl.getInstance().isMe(model.getD().getItem().getUser_id())) return;
                // 创建一个文本消息
                IMMessageImpl textMessage = MessageBuilder.createTextSayHiMessage(model.getD().getItem().getUser_id(),
                        MessageType.P2P, model.getD().getSay_hi_content());
                setMessageUserAndDestory(textMessage, model.getD().getItem());
                MessageInfo messageInfo = new MessageInfo(textMessage);
                sendMessage(messageInfo, model.getD().getItem().getUser_id());
            }

        }
    }


    @Override
    public void requestFail(String type, int code, String msg) {
        if (isFinishing() || mVoiceBiz == null) return;
        done();
        if (mVoiceBiz.VoiceRecommend.equals(type)) {
            HnToastUtils.showToastShort(msg);
            showSuccess();
            showEmptyView();
        } else {
            HnToastUtils.showToastShort(msg);
        }
        if (HnServiceErrorUtil.MATCH_NEED_PUBLISH_VOICE == code) {
            mErrMsg = msg;
            isShowErrDialog = true;
            showErrDialog(msg);
        }

    }

    private synchronized void showErrDialog(String msg) {
        try {
            if (TextUtils.isEmpty(msg)) msg = mErrMsg;
            if (isFinishing() || !mActivityOnResume) return;
            if (showDialog) return;
            showDialog = true;
            CommDialog.newInstance(this).setClickListen(new CommDialog.TwoSelDialog() {
                @Override
                public void leftClick() {
                    isShowErrDialog = true;
                    showDialog = false;
                    if (mCardSetting != null) mCardSetting.setIsCanSwipeOutDirection(false);
                }

                @Override
                public void rightClick() {
                    isShowErrDialog = false;
                    showDialog = false;
                    if (mCardSetting != null) mCardSetting.setIsCanSwipeOutDirection(true);
                    getCommunityPublishPermission();

                }
            })
                    .setContent(msg)
                    .setCanceledOnOutside(false)
                    .showDialog();

        } catch (Exception e) {
        }
    }

    private void setMessageUserAndDestory(IMMessageImpl message, HnHomeVoiceRecommendModel.DBean.ListBean item) {
        message.setReadType(MessageType.READ_NORAML);
        message.setToUser(new IMMessageImpl.UserBean(item.getUser_avatar(), item.getUser_id(), item.getUser_nickname()));
        message.setFromUser(new IMMessageImpl.UserBean(HnUserControl.getInstance().getUserAvatar(), HnUserControl.getInstance().getUserId(), HnUserControl.getInstance().getUserName()));
    }

    /**
     * 发送消息
     *
     * @return
     */


    private void sendMessage(MessageInfo messageInfo, String userId) {
        if (isFinishing()) return;

        ChatSendMessageUtil.getInstence().sendP2PMessage(userId, messageInfo, true, new ChatSendMessageUtil.OnMessageSendListener() {
            @Override
            public void onSuccess(MessageInfo messageInfo, V2TIMMessage msg, String isStranger) {
                messageInfo.setTimMessage(msg);
                messageInfo.getImMessage().setStatus(MessageType.SENDSUCCESS);
                messageInfo.getImMessage().setTime(msg.getTimestamp());
                HnSendMsgUpdataMsgListEvent mSendMsg = new HnSendMsgUpdataMsgListEvent(messageInfo.getImMessage().getToUser().getUser_avatar(),
                        messageInfo.getImMessage().getToUser().getUser_nickname(), messageInfo.getImMessage().getTime(),
                        messageInfo.getContent(), userId);
                if (MessageType.VIDEO.equals(messageInfo.getImMessage().getMsgType())) {
                    mSendMsg.setContent("发送一个视频");
                } else if (MessageType.IMAGE.equals(messageInfo.getImMessage().getMsgType())) {
                    mSendMsg.setContent("发送一张图片");
                } else if (MessageType.AUDIO.equals(messageInfo.getImMessage().getMsgType())) {
                    mSendMsg.setContent("发送一段语音");
                } else if (MessageType.GIFT.equals(messageInfo.getImMessage().getMsgType())) {
                    mSendMsg.setContent("送了" + messageInfo.getImMessage().getGift().getGiftNum() + "个" + messageInfo.getImMessage().getGift().getGiftName());
                }
                EventBus.getDefault().post(mSendMsg);
                HnToastUtils.showToastShort("招呼已发送");

            }

            @Override
            public void onFailure(int code, String desc, V2TIMMessage msg, MessageInfo messageInfo, boolean forbid) {

            }
        });

    }


    private void showSuccess() {
        if (!isFinishing() && mLoadLayout != null)
            setLoadViewState(HnLoadingLayout.Success, mLoadLayout);
    }

    /**
     * 没有直播列表数据时调用
     */
    public synchronized void showEmptyView() {

        if (mData == null || mData.size() < 1) {
            mRecycler.setVisibility(View.GONE);
            mEmpty.setVisibility(View.VISIBLE);
            mRlBottom.setVisibility(View.GONE);
        } else {
            mRecycler.setVisibility(View.VISIBLE);
            mRlBottom.setVisibility(View.VISIBLE);
            mEmpty.setVisibility(View.GONE);
        }
        setWaveVisibility(true);

    }

    private void setWaveVisibility(boolean visibility) {
        if (mRlWave == null) return;
        if (mData == null || mData.size() < 1 || !visibility) {
            mRlWave.setVisibility(View.GONE);
        } else {
            mRlWave.setVisibility(View.VISIBLE);
        }
    }

    /**
     * 动态发布权限
     */
    public synchronized void getCommunityPublishPermission() {
        showDoing("", null);
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.USER_SHORTPOSTS_CHECKRULE))
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (isFinishing()) return;
                        done();
                        openActivity(HnVoicePublishActivty.class);
                    }

                    @Override
                    public void onRequestFailure(final int code, String msg) {
                        if (isFinishing()) return;
                        done();
                        if (HnServiceErrorUtil.NOT_BIND_PHONE == code) {
                            HnBindPhoneHintActivity.luncher(HnHomeMatchActivity.this);
                        } else {
                            HnToastUtils.showCenterToast(  msg);
                        }

                    }
                });

    }
}
