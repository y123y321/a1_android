package com.yuyin.live.ui.chat.fragment;

import com.hn.library.utils.HnColorfulNicknameUtil;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.coorchice.library.SuperTextView;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.base.HnViewPagerBaseFragment;
import com.hn.library.config.HnUrl;
import com.hn.library.config.NetConstant;
import com.hn.library.fresco.FrescoConfig;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.fresco.FrescoImageView;
import com.hn.library.okgocallback.HnHashMap;
import com.hn.library.okgocallback.JsonCallback;
import com.hn.library.utils.HnDimenUtil;
import com.hn.library.utils.HnLevelUtil;
import com.hn.library.utils.HnSystemUtils;
import com.hn.library.utils.HnToastUtils;
import com.lzy.okgo.OkGo;
import com.rance.chatui.util.EmotionUtils;
import com.reslibrarytwo.model.HnPublicChatTopModel;
import com.reslibrarytwo.model.HnUserMessageDetailModel;
import com.yuyin.live.R;
import com.yuyin.live.biz.HnHomeBiz;
import com.yuyin.live.ui.chat.dialog.HnUserMsgDialog;
import com.hn.library.ext.ExtKt;
import com.yuyin.live.room.dialog.HnRoomUserMsgDialog;
import com.yuyin.live.widget.HnTextCountDownTimer;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

import butterknife.BindView;
import butterknife.OnClick;

/**
 * 热聊大厅
 */
public class HnHotChatFragment extends HnViewPagerBaseFragment implements BaseRequestStateListener {


    @BindView(R.id.tvTopMsgEmpty)
    FrescoImageView tvTopMsgEmpty;
    @BindView(R.id.mIvTopUserImg)
    FrescoImageView mIvTopUserImg;
    @BindView(R.id.mRlTopLeft)
    RelativeLayout mRlTopLeft;
    @BindView(R.id.mTvTopUserName)
    TextView mTvTopUserName;


    @BindView(R.id.mIvRichLv)
    ImageView mIvRichLv;
    @BindView(R.id.mIvCharmLv)
    ImageView mIvCharmLv;
    @BindView(R.id.mIvMedal)
    FrescoImageView mIvMedal;


    @BindView(R.id.llTopUserMsg)
    LinearLayout llTopUserMsg;
    @BindView(R.id.mTvTopUserContent)
    TextView mTvTopUserContent;
    @BindView(R.id.mTvCountDown)
    SuperTextView mTvCountDown;
    @BindView(R.id.llTopMsg)
    RelativeLayout llTopMsg;
    @BindView(R.id.mRlTopUser)
    RelativeLayout mRlTopUser;
    @BindView(R.id.mFrame)
    FrameLayout mFrame;
    @BindView(R.id.ivRob)
    FrescoImageView ivRob;
    private String mRoomId;
    private HnChatPublicFragment chatPublicFragment;
    private HnHomeBiz mHomeBiz;
    private HnTextCountDownTimer mCTimer;
    private HnPublicChatTopModel.DBean mRoomBean;

    private boolean mChatInHome = false;


    public static HnHotChatFragment newInstance(String isHome) {
        HnHotChatFragment fragment = new HnHotChatFragment();
        Bundle bundle = new Bundle();
        bundle.putString("type", isHome);
        fragment.setArguments(bundle);
        return fragment;
    }

    public static HnHotChatFragment newInstance(String isHome, String isFromMessage) {
        HnHotChatFragment fragment = new HnHotChatFragment();
        Bundle bundle = new Bundle();
        bundle.putString("type", isHome);
        bundle.putString("isFromMessage", isFromMessage);
        fragment.setArguments(bundle);
        return fragment;
    }

    @Override
    public int getContentViewId() {
        return R.layout.fragment_hot_chat;
    }

    @Override
    public void initView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }
        mHomeBiz = new HnHomeBiz(mActivity);
        mHomeBiz.setListener(this);
        mRoomId = getArguments().getString("roomId");
        mChatInHome = "home".equals(getArguments().getString("type"));

        if (mChatInHome) {
            ((RelativeLayout.LayoutParams) mFrame.getLayoutParams()).topMargin = HnDimenUtil.dp2px(getActivity(), -18);
        }
        chatPublicFragment = HnChatPublicFragment.getInstance(mRoomId, false);
        getChildFragmentManager().beginTransaction().replace(R.id.mFrame, chatPublicFragment).commitAllowingStateLoss();

        if (ivRob != null) {
            ExtKt.onClick(ivRob, 1000, imageView -> {
                if (chatPublicFragment != null) {
                    chatPublicFragment.showSoftAndSelectTopMsg();
                }
                return null;
            });
        }

        if (!TextUtils.isEmpty(getArguments().getString("isFromMessage"))) {
            fetchData();
        }
    }

    public void hintSoftAndMoreFun() {
        if (chatPublicFragment != null) {
            chatPublicFragment.hintSoftAndMoreFun();
        }
    }

    public void atUser(String username) {
        if (chatPublicFragment != null) {
            chatPublicFragment.atUser(username);
        }
    }

    @Override
    public void fetchData() {
        if (mChatInHome) {
            mRlTopUser.setVisibility(View.VISIBLE);
            mHomeBiz.getPublicChatTop();
        }

    }

    @Override
    public void onResume() {
        super.onResume();
        if (chatPublicFragment != null) {
            chatPublicFragment.backAttachEditText();
        }
    }

    @Override
    public void setUserVisibleHint(boolean isVisibleToUser) {
        super.setUserVisibleHint(isVisibleToUser);
        if (isVisibleToUser) {
            pageResume();
            if (chatPublicFragment != null) {
                chatPublicFragment.backAttachEditText();
            }
        } else {
            pagePause();
            HnSystemUtils.hideInput(mActivity);
        }
    }

    public void pageResume() {

    }

    public void pagePause() {

    }


    @Subscribe(threadMode = ThreadMode.MAIN)
    public void topMsgUpdata(HnPublicChatTopModel.DBean.TopMsgBean bean) {
        if (!mChatInHome) return;
        if (bean != null) {

            if (mRoomBean == null) {
                mRoomBean = new HnPublicChatTopModel.DBean();
            }
            mRoomBean.setTop_msg(bean);

            HnPublicChatTopModel.DBean.TopMsgBean model = new HnPublicChatTopModel.DBean.TopMsgBean();
            model.setDuration(bean.getDuration());
            model.setMsg_content(bean.getMsg_content());
            model.setUser_avatar(bean.getUser_avatar());
            model.setUser_avatar_frame(bean.getUser_avatar_frame());
            model.setUser_charm_level(bean.getUser_charm_level());
            model.setUser_frame_source(bean.getUser_frame_source());
            model.setUser_id(bean.getUser_id());
            model.setUser_nickname(bean.getUser_nickname());
            model.setUser_colorful_nickname(bean.getUser_colorful_nickname());
            model.setUser_rich_level(bean.getUser_rich_level());
            setTopMessage(model);
        }

    }

    private void setTopMessage(HnPublicChatTopModel.DBean.TopMsgBean model) {
        if (mRlTopUser != null) mRlTopUser.setVisibility(View.VISIBLE);
        if (model != null && !TextUtils.isEmpty(model.getUser_id())
                && !"0".equals(model.getUser_id())) {
            setTopMsgVisible(true);
            startCountDown(model.getDuration());

            FrescoExtKt.setControllerDefUrl(mIvTopUserImg, model.getUser_avatar());

            if (mTvTopUserName != null) {
                mTvTopUserName.getPaint().setShader(null);
                HnColorfulNicknameUtil.setNickname(mTvTopUserName,
                        model.getUser_nickname(), model.getUser_colorful_nickname());
            }

            if (mTvTopUserContent != null) {
                mTvTopUserContent.setText(EmotionUtils.getEmotionContent(mActivity, mTvTopUserContent, model.getMsg_content()));
            }

            if (mIvCharmLv != null && mIvRichLv != null) {
                HnLevelUtil.setUserLevel(mIvCharmLv, model.getUser_charm_level(),
                        mIvRichLv, model.getUser_rich_level()
                );
            }
        } else {
//            setTopMsgVisible(false);
        }
    }

    private void startCountDown(long time) {
        stopCountDown();
        if (mTvCountDown == null) return;
        if (time < 60) {
            mTvCountDown.setText("<1分钟");
            mTvCountDown.setVisibility(View.GONE);
        } else {
            mCTimer = new HnTextCountDownTimer(time * 1000, 1000, mTvCountDown);
            mCTimer.setOnTimeCountFinishListener(new HnTextCountDownTimer.OnTimeCountFinishListener() {
                @Override
                public void onFinish() {
//                    setTopMsgVisible(false);
                }
            });
            mCTimer.start();
        }

    }

    private void stopCountDown() {
        if (mCTimer != null) {
            mCTimer.cancel();
            mCTimer = null;
        }
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        EventBus.getDefault().unregister(this);
        stopCountDown();
    }

    @Override
    public void requesting() {

    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (mHomeBiz == null) return;
        if (mHomeBiz.PublicChatTop.equals(type)) {
            HnPublicChatTopModel model = (HnPublicChatTopModel) obj;
            if (model != null) {
                mRoomBean = model.getD();
            }
            if (model == null || model.getD() == null || model.getD().getTop_msg() == null) return;
            setTopMessage(model.getD().getTop_msg());
        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (mHomeBiz == null) return;
        if (mHomeBiz.PublicChatTop.equals(type)) {
            setTopMsgVisible(false);
        }
    }

    //热聊头条消息是否显示
    private void setTopMsgVisible(boolean visible) {
        if (visible) {
            if (tvTopMsgEmpty != null) {
                tvTopMsgEmpty.setVisibility(View.GONE);
            }
            if (llTopMsg != null) {
                llTopMsg.setVisibility(View.VISIBLE);
            }
            if (ivRob != null) {
                ivRob.setVisibility(View.VISIBLE);
            }
        } else {
            if (tvTopMsgEmpty != null) {
                tvTopMsgEmpty.setVisibility(View.VISIBLE);
            }
            if (llTopMsg != null) {
                llTopMsg.setVisibility(View.GONE);
            }
            if (ivRob != null) {
                ivRob.setVisibility(View.GONE);
            }
        }

    }

    @OnClick(R.id.mIvTopUserImg)
    public void onViewClicked() {
        if (mRoomBean != null && mRoomBean.getTop_msg() != null && !TextUtils.isEmpty(mRoomBean.getTop_msg().getUser_id())) {
            try {
                if (chatPublicFragment != null) {
                    chatPublicFragment.hintSoftAndMoreFun();
                }
                showUserDialog(mRoomBean.getTop_msg().getUser_id());
            } catch (Exception e) {
            }
        }
    }

    private void showUserDialog(String userId) {
        /**
         * 用户信息
         */
        HnHashMap map = new HnHashMap();
        map.put("to_user_id", userId);
        OkGo.<HnUserMessageDetailModel>post(NetConstant.setHttpUrl(HnUrl.USER_USER_INDEX))
                .params(map)
                .isMultipart(true)
                .execute(new JsonCallback<HnUserMessageDetailModel>() {
                    @Override
                    public void onRequestSuccess(HnUserMessageDetailModel model, String response) {
                        if (getActivity() == null || mActivity == null) return;
                        HnUserMsgDialog.newInstance(model.getD(), userId, mRoomId)
                                .setOnUserMsgClickListener((type, userName) -> {
                                    if (HnRoomUserMsgDialog.UserAtUser.equals(type)) {
                                        if (chatPublicFragment != null) {
                                            chatPublicFragment.atUser(userName);
                                        }

                                    }
                                }).show(mActivity.getSupportFragmentManager(), "userMessageDialog");
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (getActivity() == null) return;
                        HnToastUtils.showToastShort(msg);
                    }
                });

    }

  
}
