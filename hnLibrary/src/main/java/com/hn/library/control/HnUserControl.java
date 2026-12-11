package com.hn.library.control;

import android.content.Context;

import androidx.core.content.ContextCompat;

import android.text.TextUtils;

import com.coorchice.library.SuperTextView;
import com.hn.library.HnBaseApplication;
import com.hn.library.R;
import com.hn.library.dialog.CommDialog;
import com.hn.library.im.HnImInit;
import com.hn.library.im.TCLoginMgr;
import com.hn.library.okgocallback.HnHashMap;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.view.edit.HnSkinCenterTextView;
import com.ishumei.smantifraud.SmAntiFraud;
import com.orhanobut.hawk.Hawk;
import com.reslibrarytwo.bean.HnGameRoomSetBean;
import com.reslibrarytwo.event.EventBusBean;
import com.hn.library.config.HnConstants;
import com.hn.library.config.HnUrl;
import com.hn.library.config.NetConstant;
import com.reslibrarytwo.model.BaseResponseModel;
import com.reslibrarytwo.model.HnBannerModel;
import com.reslibrarytwo.model.HnFollowModel;
import com.reslibrarytwo.model.HnHomeRoomCateModel;
import com.reslibrarytwo.model.HnLoginModel;
import com.reslibrarytwo.bean.HnColorfulNicknameBean;
import com.hn.library.okgocallback.JsonCallback;
import com.hn.library.utils.HnPrefUtils;
import com.hn.library.utils.HnServiceErrorUtil;
import com.lzy.okgo.OkGo;
import com.reslibrarytwo.model.HnLoginTargetModel;
import com.reslibrarytwo.model.HnMusicRoomUserMessageModel;
import com.reslibrarytwo.model.HnOrderStatusModel;
import com.reslibrarytwo.model.HnSkillLevelSuperData;
import com.reslibrarytwo.model.TtUserMessageDialogModel;
import com.tencent.imsdk.v2.V2TIMManager;

import org.greenrobot.eventbus.EventBus;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

/**
 * Copyright (C) 2016,  All rights reserved.
 * 类描述：获取用户信息  关注  取消关注
 * 创建人：刘勇
 * 创建时间：2017/2/22 16:22
 * 修改人：刘勇
 * 修改时间：2017/2/22 16:34
 * 修改备注：
 * Version:  1.0.0
 */

public class HnUserControl {

    private static HnUserControl mUserControl;
    private boolean isGetDeviceId = false;


    public static HnUserControl getInstance() {
        if (mUserControl == null) {
            synchronized (HnUserControl.class) {
                if (mUserControl == null) {
                    mUserControl = new HnUserControl();
                }
            }
        }
        return mUserControl;
    }

    private HnLoginModel.DBean mUserBean;
    /**
     * 技能申请数据
     */
    private String mSkillApplyWx, mSkillApplyReason;

    public HnLoginModel.DBean getUserInfo() {
        if (mUserBean == null || mUserBean.getTim() == null) {
            if (Hawk.contains(NetConstant.User.USER_INFO)) {
                HnLoginModel model = Hawk.get(NetConstant.User.USER_INFO);
                if (model != null && model.getD() != null) {
                    mUserBean = model.getD();
                }
            }
        }
        return mUserBean;
    }

    public synchronized void setUserInfo(HnLoginModel.DBean mUserBean) {
        this.mUserBean = mUserBean;
    }

    public synchronized void getProfile(final OnUserInfoListener loginListener) {
        Map<String, String> map = new HashMap<>();
        map.put("special_channel", HnUiUtils.getAppMetaData());
        if (!isGetDeviceId) {
            isGetDeviceId = true;
            map.put(HnConstants.KEY_DEVICE_ID, HnUserControl.getInstance().getSmAntiFraudDeviceId());
        }
        OkGo.<HnLoginModel>post(NetConstant.setHttpUrl(HnUrl.PROFILE))
                .params(map)
                .execute(new JsonCallback<HnLoginModel>() {
                    @Override
                    public void onRequestSuccess(HnLoginModel model, String response) {
                        if (mUserBean != null) {
                            model.getD().setRegister_flg(mUserBean.getRegister_flg());
                        }
                        setUserInfo(model.getD());
                        if (model.getD() != null && !TextUtils.isEmpty(model.getD().getUser_id())) {
                            if (loginListener != null) {
                                loginListener.onSuccess(model.getD().getUser_id(), model, null);
                            }
                            HnConstants.setUserData(model);
                        } else {
                            if (loginListener != null) {
                                loginListener.onError(model.getC(), "账号信息不存在");
                            }
                        }
                    }

                    @Override
                    public void onRequestFailure(int code, String msg) {
                        if (loginListener != null) {
                            loginListener.onError(code, msg);
                        }
                        if (HnServiceErrorUtil.isAccessTokenInvalid(code)) {
                            EventBus.getDefault().post(new EventBusBean(0, HnConstants.EventBus.LoginFailure, msg));
                        }
                    }
                });
    }

    /**
     * 是否是游客
     *
     * @return
     */
    public boolean isTouristUser() {
        if (mUserBean != null && "Y".equals(mUserBean.getAccount_login_method_flg())) {
            return false;
        } else {
            return true;
        }
    }

    /**
     * 5个星星=1个月亮
     * 5个月亮=1个太阳
     * 5个太阳=1个皇冠
     */
    private List<Integer> mContribution = new ArrayList<>();

    public List<Integer> getContributionLevIcon(int user_stars) {
        mContribution.clear();
        if (user_stars >= 125) {
            calculateCrownNum(user_stars);
        } else if (user_stars >= 25) {
            calculateSum(user_stars);
        } else if (user_stars >= 5) {
            calculateMoon(user_stars);
        } else {
            calculateStar(user_stars);
        }
        return mContribution;
    }

    /**
     * 计算星星
     *
     * @param user_stars
     */
    private void calculateStar(int user_stars) {
        for (int i = 0; i < user_stars; i++) {
            mContribution.add(R.drawable.icon_stars_s);
        }
    }

    /**
     * 计算月亮
     *
     * @param user_stars
     * @return
     */
    private void calculateMoon(int user_stars) {
        int surplus;
        if (user_stars < 5) {
            calculateStar(user_stars);
        } else {
            surplus = user_stars % 5;
            for (int i = 0; i < user_stars / 5; i++) {
                mContribution.add(R.drawable.icon_moon_s);
            }
            if (surplus > 0)
                calculateStar(surplus);
        }
    }


    /**
     * 计算太阳
     *
     * @param user_stars
     * @return
     */
    private void calculateSum(int user_stars) {
        int surplus;
        if (user_stars < 25) {
            calculateMoon(user_stars);
        } else {
            surplus = user_stars % 25;
            for (int i = 0; i < user_stars / 25; i++) {
                mContribution.add(R.drawable.icon_sun_s);
            }
            if (surplus > 0)
                calculateMoon(surplus);
        }
    }

    /**
     * 计算皇冠
     *
     * @param user_stars
     * @return
     */
    private void calculateCrownNum(int user_stars) {
        int surplus = user_stars % 125;
        for (int i = 0; i < user_stars / 125; i++) {
            mContribution.add(R.drawable.icon_crown_s);
        }
        if (surplus > 0)
            calculateSum(surplus);
    }


    /**
     * 设置是否是游客
     *
     * @param isTouristUser
     */
    public void setTouristUser(boolean isTouristUser) {
        if (mUserBean == null) {
            mUserBean = getUserInfo();
        }
        if (mUserBean != null) {
            mUserBean.setAccount_login_method_flg(isTouristUser ? "N" : "Y");
        }
    }

    public String getUserAvatar() {
        if (mUserBean != null) return mUserBean.getUser_avatar();
        else return "";
    }

    public boolean isAnchor() {
        if (mUserBean == null || !"Y".equals(mUserBean.getAnchor_status())) {
            return false;
        }
        return true;
    }

    /**
     * 获取自己的ID
     */
    public String getUserId() {
        if (mUserBean != null && !TextUtils.isEmpty(mUserBean.getUser_id())) {
            return mUserBean.getUser_id();
        } else {
            return HnPrefUtils.getString(NetConstant.User.UID, "0");
        }
    }

    /**
     * 获取自己的ID
     */
    public String getUserNumber() {
        if (mUserBean != null && !TextUtils.isEmpty(mUserBean.getUser_number())) {
            return mUserBean.getUser_number();
        } else {
            return HnPrefUtils.getString(NetConstant.User.UID, "0");
        }
    }
    public boolean isSuperAdmin(String role){
        return ("S".equals(role));
    }

    public boolean haveCustomerServiceUrl() {
        return (mUserBean != null && !TextUtils.isEmpty(mUserBean.getCustomer_service_url())
                && mUserBean.getCustomer_service_url().startsWith("http"));

    }

    public boolean haveRecruitmentUrl() {
        return (mUserBean != null && !TextUtils.isEmpty(mUserBean.getActivity_invites_open_url())
                && mUserBean.getActivity_invites_open_url().startsWith("http"));

    }
    public boolean haveFeedBackUrl() {
        return (mUserBean != null && !TextUtils.isEmpty(mUserBean.getFeedback())
                && mUserBean.getFeedback().startsWith("http"));

    }

    public String getCustomerServiceUrl() {
        if (mUserBean != null && !TextUtils.isEmpty(mUserBean.getCustomer_service_url())
                && mUserBean.getCustomer_service_url().startsWith("http")) {
            return mUserBean.getCustomer_service_url();
        }
        return "";
    }

    /**
     * 获取自己的昵称
     */
    public String getUserName() {
        if (mUserBean != null && !TextUtils.isEmpty(mUserBean.getUser_nickname())) {
            return mUserBean.getUser_nickname();
        } else {
            return "";
        }
    }

    public HnColorfulNicknameBean getUserColorfulNickname() {
        return mUserBean == null ? null : mUserBean.getUser_colorful_nickname();
    }

    /**
     * 获取自己的昵称
     */
    public boolean userIsNewDevice() {
        return mUserBean != null && "Y".equals(mUserBean.getUser_register_device_first());
    }

    /**
     * 获取自己的昵称
     */
    public String getUserNameMaxLength() {
        if (mUserBean != null && !TextUtils.isEmpty(mUserBean.getUser_nickname())) {
            if (mUserBean.getUser_nickname().length() > 6) {
                return mUserBean.getUser_nickname().substring(0, 5) + "...";
            }
            return mUserBean.getUser_nickname();
        } else {
            return "";
        }
    }

    public String getUserNameMaxLength8() {
        if (mUserBean != null && !TextUtils.isEmpty(mUserBean.getUser_nickname())) {
            if (mUserBean.getUser_nickname().length() > 8) {
                return mUserBean.getUser_nickname().substring(0, 7) + "...";
            }
            return mUserBean.getUser_nickname();
        } else {
            return "";
        }
    }

    /**
     * 获取自己是否是新人
     */
    public boolean getUserShowNew() {
        if (mUserBean != null && mUserBean.getUserShowNew()) {
            return true;
        }
        return false;
    }

    public String getUserAgentCategory() {
        if (mUserBean != null) {
            return mUserBean.getUser_agent_category();
        }
        return "";
    }

    /**
     * 获取自己的昵称
     */
    public void setUserName(String name) {
        if (mUserBean != null) {
            mUserBean.setUser_nickname(name);
        }
    }

    /**
     * 判断是否是自己ID
     */
    public boolean isMe(String uid) {
        if (getUserId().equals(uid)) return true;
        return false;
    }

    /**
     * 判断是否有手机
     */
    public boolean isHavePhone() {
        if (mUserBean == null || TextUtils.isEmpty(mUserBean.getUser_phone()) || TextUtils.isEmpty(mUserBean.getUser_phone().trim()))
            return false;
        return true;
    }

    /**
     * 判断是否实名认证
     */
    public boolean isCertificationPass() {
        if (mUserBean != null
                && !TextUtils.isEmpty(mUserBean.getUser_certification_flg())
                && "Y".equals(mUserBean.getUser_certification_flg()))
            return true;
        return false;
    }

    public String getCertificationState() {
        if (mUserBean != null
                && !TextUtils.isEmpty(mUserBean.getUser_certification_flg()))
            return mUserBean.getUser_certification_flg();
        return "N";
    }

    /**
     * 判断是否有手机
     */
    public String getPhone() {
        if (mUserBean == null || TextUtils.isEmpty(mUserBean.getUser_phone()))
            return "";
        return mUserBean.getUser_phone();
    }

    /**
     * 获取自己的房间号
     */
    public String getUserRoomId() {
        if (mUserBean == null || TextUtils.isEmpty(mUserBean.getUser_own_room_id()))
            return "0";
        return mUserBean.getUser_own_room_id();
    }

    public String getUserLiveRoomId() {
        if (mUserBean == null || TextUtils.isEmpty(mUserBean.getUser_own_live_room_id()))
            return "0";
        return mUserBean.getUser_own_live_room_id();
    }

    /**
     * 设置自己的房间号
     */
    public void setUserRoomId(String roomId) {
        if (mUserBean != null)
            mUserBean.setUser_own_room_id(roomId);
    }

    /**
     * 获取性别
     */
    public int getUserSex() {
        if (mUserBean == null || "unset".equals(mUserBean.getUser_gender())) {
            return 0;
        } else if (HnConstants.BOY.equals(mUserBean.getUser_gender())) {
            return 1;
        } else {
            return 2;
        }
    }

    public String getUserGender() {
        if (mUserBean != null && !TextUtils.isEmpty(mUserBean.getUser_gender())) {
            return mUserBean.getUser_gender();
        }
        return HnConstants.GIRL;
    }

    /**
     * 获取自己金币
     *
     * @return
     */
    public String getUserCoin() {
        if (mUserBean == null || TextUtils.isEmpty(mUserBean.getUser_coin())) return "0";
        else return mUserBean.getUser_coin();
    }

    /**
     * 设置自己金币
     *
     * @return
     */
    public synchronized void setUserCoin(String coin) {
        if (TextUtils.isEmpty(coin)) return;
        if (mUserBean == null) {
            mUserBean = new HnLoginModel.DBean();
        }
        mUserBean.setUser_coin(coin);
    }

    /**
     * 获取自己积分
     *
     * @return
     */
    public String getUserScore() {
        if (mUserBean == null || TextUtils.isEmpty(mUserBean.getUser_score())) return "0";
        else return mUserBean.getUser_score();
    }

    /**
     * 设置自己积分
     *
     * @return
     */
    public synchronized void setUserScore(String score) {
        if (TextUtils.isEmpty(score)) return;
        if (mUserBean == null) {
            mUserBean = new HnLoginModel.DBean();
        }
        mUserBean.setUser_score(score);
    }

    /**
     * 获取自己陪玩金币
     *
     * @return
     */
    public String getUserDiamond() {
        if (mUserBean == null || TextUtils.isEmpty(mUserBean.getUser_technician_coin()))
            return "0";
        else return mUserBean.getUser_technician_coin();
    }

    /**
     * 设置自己陪玩金币
     *
     * @return
     */
    public synchronized void setUserDiamond(String diamond) {
        if (TextUtils.isEmpty(diamond)) return;
        if (mUserBean == null) {
            mUserBean = new HnLoginModel.DBean();
        }
        mUserBean.setUser_technician_coin(diamond);
    }

    /**
     * 设置自己推广收益
     *
     * @return
     */
    public synchronized void setUserCash(String cash) {
        if (TextUtils.isEmpty(cash)) return;
        if (mUserBean == null) {
            mUserBean = new HnLoginModel.DBean();
        }
        mUserBean.setUser_cash(cash);
    }

    /**
     * 获取自己推广收益
     *
     * @return
     */
    public String getUserCash() {
        if (mUserBean == null || TextUtils.isEmpty(mUserBean.getUser_cash())) return "0";
        else return mUserBean.getUser_cash();
    }

    /**
     * 获取自己所有陪玩收入
     *
     * @return
     */
    public String getUserTechnicianTotalDot() {
        if (mUserBean == null || TextUtils.isEmpty(mUserBean.getUser_technician_total_dot()))
            return "0.0";
        else return mUserBean.getUser_technician_total_dot();
    }

    /**
     * 获取自己佣金
     *
     * @return
     */
    public String getUserDot() {
        if (mUserBean == null || TextUtils.isEmpty(mUserBean.getUser_dot())) return "0";
        else return mUserBean.getUser_dot();
    }

    /**
     * 设置自己佣金
     *
     * @return
     */
    public synchronized void setUserDot(String dot) {
        if (TextUtils.isEmpty(dot)) return;
        if (mUserBean == null) {
            mUserBean = new HnLoginModel.DBean();
        }
        mUserBean.setUser_dot(dot);
    }

    /**
     * 用戶金币是否足够
     *
     * @param needCoin
     * @return
     */
    public boolean userCoinEnough(String needCoin) {
        if (mUserBean == null || TextUtils.isEmpty(mUserBean.getUser_coin()) || TextUtils.isEmpty(needCoin)) {
            return false;
        } else {
            if (Double.parseDouble(needCoin) > (Double.parseDouble(HnUserControl.getInstance().getUserCoin()))) {
                return false;
            } else {
                return true;
            }
        }
    }

    /**
     * 用戶陪玩币是否足够
     *
     * @param needCoin
     * @return
     */
    public boolean userTechnicianCoinEnough(String needCoin) {
        if (mUserBean == null || TextUtils.isEmpty(mUserBean.getUser_technician_coin()) || TextUtils.isEmpty(needCoin)) {
            return false;
        } else {
            if (Double.parseDouble(needCoin) > (Double.parseDouble(HnUserControl.getInstance().getUserDiamond()))) {
                return false;
            } else {
                return true;
            }
        }
    }

    /**
     * 用戶积分是否足够
     *
     * @param needScore
     * @return
     */
    public boolean userScoreEnough(String needScore) {
        if (mUserBean == null || TextUtils.isEmpty(mUserBean.getUser_score()) || TextUtils.isEmpty(needScore)) {
            return false;
        } else {
            if (Double.parseDouble(needScore) > (Double.parseDouble(HnUserControl.getInstance().getUserScore()))) {
                return false;
            } else {
                return true;
            }
        }
    }

    /**
     * 私信能否发送多媒体消息
     *
     * @return
     */
    public boolean chatCanSendMedia() {
        if (mUserBean == null || "N".equals(mUserBean.getMulti_media_flg())) {
            return false;
        } else {
            return true;
        }
    }

    public String getChatCanSendMediaLevel() {
        if (mUserBean == null || TextUtils.isEmpty(mUserBean.getMulti_media_level())) {
            return "";
        }
        return mUserBean.getMulti_media_level();
    }


    /**
     * 是否显示技能
     */
    public boolean showSkill() {
        return mUserBean != null && !"N".equals(mUserBean.getTechnician_show_flg());
    }

    //用户是否是陪玩
    public boolean userIsPlayWith() {
        return haveSkill() && mUserBean != null && "Y".equals(mUserBean.getTechnician_user_status());
    }

    /**
     * 是否有技能
     *
     * @return
     */
    public boolean haveSkill() {
        return mUserBean == null || !"N".equals(mUserBean.getTechnician_flg());
    }

    public String getSkillApplyState() {
        if (mUserBean != null) {
            return mUserBean.getTechnician_check_flg();
        }
        return "N";
    }

    public String getSkillApplyIntroduceUrl() {
        if (mUserBean != null) {
            return mUserBean.getSkill_intro_url();
        }
        return null;
    }

    public String getActivity_invites_open_url() {
        if (mUserBean != null) {
            return mUserBean.getActivity_invites_open_url();
        }
        return null;
    }

    public void setSkillApplyIntroduceUrl() {
        if (mUserBean != null) {
            mUserBean.setSkill_intro_url(null);
        }

    }

    public String getSkillApplyQuestionUrl() {
        if (mUserBean != null && mUserBean.getTechnician_answer() != null && !TextUtils.isEmpty(mUserBean.getTechnician_answer().getQuestion_url())) {
            return mUserBean.getTechnician_answer().getQuestion_url();
        }
        return null;
    }

    public void setSkillApplyQuestionUrl() {
        if (mUserBean != null) {
            mUserBean.setTechnician_answer(null);
        }

    }

    public String getSkillApplyHaveMessage() {
        if (mUserBean != null) {
            return mUserBean.getIs_perfect_data();
        }
        return "N";
    }

    public void setSkillApplyHaveMessage() {
        if (mUserBean != null) {
            mUserBean.setIs_perfect_data("N");
        }
    }

    public void setSkillApplyMessage(String wx, String reason) {
        this.mSkillApplyWx = wx;
        this.mSkillApplyReason = reason;
    }

    public String getSkillApplyMessageWx() {
        return this.mSkillApplyWx;
    }

    public String getSkillApplyMessageReason() {
        return this.mSkillApplyReason;
    }

    /**
     * @return
     */
    public String getUserZegoSign() {

        if (mUserBean == null || TextUtils.isEmpty(mUserBean.getZego_new_app_sign())) {
            return NetConstant.ZEGO_APPSIGN;
        }
        return mUserBean.getZego_new_app_sign();

    }

    public long getUserZegoAppID() {

        if (mUserBean == null || TextUtils.isEmpty(mUserBean.getZego_app_id())) {
            return NetConstant.ZEGO_APPID;
        }
        return Long.parseLong(mUserBean.getZego_app_id());

    }

    public String getUserZegoEnvironment() {
        if (mUserBean == null || TextUtils.isEmpty(mUserBean.getZego_product())) {
            return null;
        }
        return mUserBean.getZego_product();
    }

    public void changeOnlineState(Context context, SuperTextView mTvOnlineState, String flg) {
        if (!"N".equals(flg)) {
            mTvOnlineState.setText("在线");
            mTvOnlineState.setSolid(ContextCompat.getColor(context, R.color.comm_color_online_bg));
        } else {
            mTvOnlineState.setText("离线");
            mTvOnlineState.setSolid(ContextCompat.getColor(context, R.color.comm_color_offline_bg));
        }
    }


    /**
     * 是否用户靓号
     *
     * @param userID
     * @return
     */
    public boolean isGoodUserNumber(String userID, String type) {
        if (TextUtils.isEmpty(userID) || userID.length() > 7) {
            return false;
        } else {
            return true;
        }
    }

    /**
     * 用户信息回调
     */
    public interface OnUserInfoListener {
        void onSuccess(String uid, HnLoginModel model, String response);

        void onError(int errCode, String msg);
    }

    /**
     * 关注  、取消关注回调
     */
    public interface OnUserFollowListener {
        void onSuccess(String uid, String state, Object obj);

        void onError(int errCode, String msg);
    }

    /**
     * @param userId
     * @param state    是否是删除 Y 删除 N 添加  允许值: 'Y', 'N'
     * @param listener
     */
    public void setFollowState(final String userId, final String state,
                               final OnUserFollowListener listener) {
        HnHashMap map = new HnHashMap();
        map.put("to_user_id", userId);
        map.put("remove_flg", state);

        OkGo.<HnFollowModel>post(NetConstant.setHttpUrl(HnUrl.USER_USER_SET_FOLLOW))
                .params(map)
                .isMultipart(true)
                .execute(new JsonCallback<HnFollowModel>() {
                    @Override
                    public void onRequestSuccess(HnFollowModel model, String response) {
                        if (listener != null) {
                            listener.onSuccess(userId, state, model);
                        }

                    }

                    @Override
                    public void onRequestFailure(int code, String msg) {
                        if (listener != null) {
                            listener.onError(code, msg);
                        }
                    }
                });
    }


    /**
     * 用户收藏房间
     *
     * @param context
     * @param state
     * @param roomId
     */
    public void setCollectRoom(Context context, final String state, final String roomId) {
        if (!"0".equals(roomId) && "N".equals(state)) {
            CommDialog.newInstance(context).setClickListen(new CommDialog.TwoSelDialog() {
                @Override
                public void leftClick() {

                }

                @Override
                public void rightClick() {
                    setCollectRoom(state, roomId, new OnUserFollowListener() {
                        @Override
                        public void onSuccess(String uid, String state, Object obj) {
                            HnToastUtils.showToastShort(HnUiUtils.getString(R.string.collect_success));
                        }

                        @Override
                        public void onError(int errCode, String msg) {
                            HnToastUtils.showToastShort(msg);
                        }
                    });
                }
            }).setContent(HnUiUtils.getString(R.string.follow_success_collect_user_room)).showDialog();
        }
    }

    public void setCollectRoom(final String state, final String roomId,
                               final OnUserFollowListener listener) {
        HnHashMap map = new HnHashMap();
        map.put("room_id", roomId);
        map.put("remove_flg", state);//是否是删除 Y 删除 N 添加   允许值: 'Y', 'N'
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.LIVE_ROOM_SETCOLLECT))
                .params(map)
                .isMultipart(true)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (listener != null) listener.onSuccess(roomId, state, null);
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) listener.onError(errCode, msg);
                    }
                });


    }

    /**
     * 普通操作结果回调
     */
    public interface OnUserHandlerListener {
        void onSuccess();

        void onError(int errCode, String msg);
    }

    /**
     * 设置用户备注
     *
     * @param to_user_id 对方用户ID
     * @param remark     备注
     */
    public void setRemarks(String to_user_id, String remark, OnUserHandlerListener listener) {
        HnHashMap map = new HnHashMap();
        map.put("to_user_id", to_user_id);
        map.put("remark", remark);
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.USER_USER_SETUSERREMARK))
                .params(map)
                .isMultipart(true)
                .execute(new JsonCallback<BaseResponseModel>() {

                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (listener != null) {
                            listener.onSuccess();
                        }
                    }

                    @Override
                    public void onRequestFailure(int code, String msg) {
                        if (listener != null) {
                            listener.onError(code, msg);
                        }
                    }
                });
    }


    /**
     * 设置黑名单
     *
     * @param userId
     * @param state    是否是删除 Y 删除 N 添加  允许值: 'Y', 'N'
     * @param listener
     */
    public void setBlackState(final String userId, final String state,
                              final OnUserFollowListener listener) {
        HnHashMap map = new HnHashMap();
        map.put("to_user_id", userId);
        map.put("remove_flg", state);
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.USER_USER_SETBLACK))
                .params(map)
                .isMultipart(true)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (model.getC() == 0) {
                            if (listener != null) {
                                listener.onSuccess(userId, state, null);
                            }
                        } else {
                            if (listener != null) {
                                listener.onError(model.getC(), "操作失败，请稍后重试");
                            }
                        }
                    }

                    @Override
                    public void onRequestFailure(int code, String msg) {
                        if (listener != null) {
                            listener.onError(code, msg);
                        }
                    }
                });
    }


    /**
     * 获取房间卡片信息
     *
     * @param userId
     * @param listener
     */

    public void getRoomUserCardMessage(final String userId, String roomId,
                                       final OnUserFollowListener listener) {

        OkGo.<TtUserMessageDialogModel>post(NetConstant.setHttpUrl(HnUrl.LIVE_ROOM_USER))
                .params("room_id", roomId)
                .params("to_user_id", userId)
                .isMultipart(true)
                .execute(new JsonCallback<TtUserMessageDialogModel>() {
                    @Override
                    public void onRequestSuccess(TtUserMessageDialogModel model, String response) {
                        if (model.getC() == 0) {
                            if (listener != null) {
                                listener.onSuccess(userId, null, model.getD());
                            }
                        } else {
                            if (listener != null) {
                                listener.onError(model.getC(), "操作失败，请稍后重试");
                            }
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.onError(errCode, msg);
                        }
                    }
                });
    }

    public void getMusicRoomUserCardMessage(final String userId, String roomId,
                                            final OnUserFollowListener listener) {
        OkGo.<HnMusicRoomUserMessageModel>post(NetConstant.setHttpUrl(HnUrl.USER_MUSICGAME_GAMEUSERINFO))
                .params("to_user_id", userId)
                .isMultipart(true)
                .execute(new JsonCallback<HnMusicRoomUserMessageModel>() {
                    @Override
                    public void onRequestSuccess(HnMusicRoomUserMessageModel model, String response) {
                        if (model.getC() == 0) {
                            if (listener != null) {
                                listener.onSuccess(userId, null, model.getD());
                            }
                        } else {
                            if (listener != null) {
                                listener.onError(model.getC(), "操作失败，请稍后重试");
                            }
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.onError(errCode, msg);
                        }
                    }
                });
    }

    //获取游戏历史信息
    public void getMusicRoomUserGameHistoryCard(final String userId,
                                                final OnUserFollowListener listener) {
        OkGo.<HnGameRoomSetBean>post(NetConstant.setHttpUrl(HnUrl.USER_MUSICGAME_GAMEUSERINFO_SEAT))
                .params("to_user_id", userId)
                .isMultipart(true)
                .execute(new JsonCallback<HnGameRoomSetBean>() {
                    @Override
                    public void onRequestSuccess(HnGameRoomSetBean model, String response) {
                        if (model.getC() == 0) {
                            if (listener != null) {
                                listener.onSuccess(userId, null, model.getD());
                            }
                        } else {
                            if (listener != null) {
                                listener.onError(model.getC(), "操作失败，请稍后重试");
                            }
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.onError(errCode, msg);
                        }
                    }
                });
    }

    /**
     * 登录跳转
     */
    public void getLoginTarget(final OnUserFollowListener listener) {
        OkGo.<HnLoginTargetModel>post(NetConstant.setHttpUrl(HnUrl.USER_PROFILE_INDEXTARGET))
                .execute(new JsonCallback<HnLoginTargetModel>() {
                    @Override
                    public void onRequestSuccess(HnLoginTargetModel model, String response) {

                        if (model.getC() == 0) {
                            if (listener != null) {
                                listener.onSuccess("", null, model.getD());
                            }
                        } else {
                            if (listener != null) {
                                listener.onError(model.getC(), "操作失败，请稍后重试");
                            }
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.onError(errCode, msg);
                        }
                    }
                });
    }

    /**
     * 自己的直播间id
     *
     * @return
     */
    public String getOwnerLiveRoomId() {
        if (mUserBean == null || TextUtils.isEmpty(mUserBean.getUser_own_live_room_id())) {
            return "0";
        } else {
            return mUserBean.getUser_own_live_room_id();
        }
    }

    /**
     * 用户是否加入工会
     *
     * @return
     */
    public boolean isUserHaveOrganization() {
        if (mUserBean != null && !TextUtils.isEmpty(mUserBean.getUser_organization_id()) && !"0".equals(mUserBean.getUser_organization_id())) {
            return true;
        } else {
            return false;
        }
    }

    /**
     * 关注全部
     */
    public void followAll(String roomId, final OnUserFollowListener onUserFollowListener) {
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.ROOM_FOLLOW_ALL))
                .params("room_id", roomId)
                .isMultipart(true)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (onUserFollowListener != null) {
                            onUserFollowListener.onSuccess("", "", "");
                        }
                    }

                    @Override
                    public void onRequestFailure(int code, String msg) {
                        if (onUserFollowListener != null) {
                            onUserFollowListener.onError(code, msg);
                        }
                    }
                });
    }

    //正式环境是否可以打开调试窗口
    public boolean isLogDebug() {
        if (mUserBean != null && "Y".equals(mUserBean.getIm_push_log_flg())) {
            return true;
        } else {
            return false;
        }
    }

    //是否首冲
    public boolean isFirstRecharge() {
        if (mUserBean != null && "Y".equals(mUserBean.getFirst_recharge_reward_flg())) {
            return true;
        } else {
            return false;
        }
    }

    //获取首充弹窗图片地址
    public String getFirstRechargeImgUrl() {
        if (mUserBean != null && !TextUtils.isEmpty(mUserBean.getFirst_recharge_reward_img())) {
            return mUserBean.getFirst_recharge_reward_img();
        } else {
            return "";
//            return "https://weijun-1256805436.cos.ap-chongqing.myqcloud.com/icon_room_first_recharge_bg.png";
        }
    }

    //获取首充H5地址
    //3.0.2开始 使用 getDeviceRechargeUrl()
    public String getFirstRechargeH5Url() {
        if (mUserBean != null && !TextUtils.isEmpty(mUserBean.getFirst_recharge_reward_href())) {
            return mUserBean.getFirst_recharge_reward_href();
        } else {
            return "";
//            return "https://www.yuramax.cn/";
        }
    }

    //获取首冲地址
    public String getDeviceRechargeUrl() {
        if (mUserBean != null && !TextUtils.isEmpty(mUserBean.getDevice_first_recharge_url())) {
            return mUserBean.getDevice_first_recharge_url();
        } else {
            return "";
//            return "https://show.dev.tiantongkeji.cn/#/firstChargeLottery/haveTitle=haveStatue/429";
        }
    }

    public String getUser_Create_Time() {
        if (mUserBean != null && !TextUtils.isEmpty(mUserBean.getUser_create_time())) {
            return mUserBean.getUser_create_time();
        } else {
            return "";
        }
    }

    //我是否是超管 N=普通用户，S=超管，R=机器人
    public boolean meIsMaster() {
        if (mUserBean != null && !TextUtils.isEmpty(mUserBean.getUser_group_flg()) && "S".equals(mUserBean.getUser_group_flg())) {
            return true;
        } else {
            return false;
        }
    }


    /**
     * 打招呼
     * say_hi_type_profile=访问个人主页 say_hi_type_technician=陪玩技能 say_hi_type_enter_room=进入房间
     */
    public final String SAYHI_Type_Profile = "say_hi_type_profile";
    public final String SAYHI_Type_Technician = "say_hi_type_technician";
    public final String SAYHI_Type_Enter_Room = "say_hi_type_enter_room";

    public void sayHi(String say_hi_type, String userId, String technician_id, String
            room_seat_list) {
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.USER_USER_SENDSAYHI))
                .params("say_hi_type", say_hi_type)
                .params("to_user_id", userId)
                .params("technician_id", technician_id)
                .params("room_seat_list", room_seat_list)
                .isMultipart(true)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {

                    }

                    @Override
                    public void onRequestFailure(int code, String msg) {

                    }
                });
    }

    private int bg[] = {
            R.drawable.icon_userhomme_bg1,
            R.drawable.icon_userhomme_bg2,
            R.drawable.icon_userhomme_bg3,
            R.drawable.icon_userhomme_bg4,
            R.drawable.icon_userhomme_bg5
    };
    private Random mRandom = new Random();
    private int mUserBgRes = -1;

    public int getUserBgRes(String userId) {
        if (isMe(userId)) {
            if (mUserBgRes < 0) {
                mUserBgRes = mRandom.nextInt(bg.length);
            }
            if (mUserBgRes < 0) {
                mUserBgRes = 0;
            }
            if (mUserBgRes >= bg.length) {
                mUserBgRes = bg.length - 1;
            }
            return bg[mUserBgRes];
        } else {
            int otherRes = mRandom.nextInt(bg.length);
            if (otherRes < 0) {
                otherRes = 0;
            }
            if (otherRes >= bg.length) {
                otherRes = bg.length - 1;
            }
            return bg[otherRes];
        }
    }

    public boolean isSkillFiveResponseOpen() {
        return mUserBean != null && "Y".equals(mUserBean.getTechnician_user_five_response());
    }

    //五分钟响应状态 Y=开启五分钟响应，N=可接单，R=休息中
    public String getSkillResponseStatus() {
        if (mUserBean != null && !TextUtils.isEmpty(mUserBean.getTechnician_user_five_response())) {
            return mUserBean.getTechnician_user_five_response();
        }
        return "";
    }

    //接单状态说明
    public List<HnOrderStatusModel> getSkillResponseDesc() {
        if (mUserBean != null && mUserBean.getAccept_order_status_desc() != null) {
            return mUserBean.getAccept_order_status_desc();
        }
        return new ArrayList<>();
    }

    public ArrayList<HnSkillLevelSuperData.DBean.RuleBean> getFiveResponseDesc() {
        if (mUserBean != null) {
            return mUserBean.getFive_response_desc();
        }
        return new ArrayList<>();
    }

    //true：显示金主列表
    public boolean isShowSkillUI() {
        if (mUserBean != null && "technician".equals(mUserBean.getTechnician_show_type())) {
            return true;
        }
        return false;
    }

    //获取用户音色
    public String getUserSoundType() {
        if (mUserBean != null && !TextUtils.isEmpty(mUserBean.getUser_sound_type())) {
            return mUserBean.getUser_sound_type();
        }
        return "";
    }

    //设置用户音色
    public void setUserSoundType(String user_sound_type) {
        if (mUserBean != null) {
            mUserBean.setUser_sound_type(user_sound_type);
        }
    }

    public boolean haveFansGroup() {
        return mUserBean != null && "Y".equals(mUserBean.getShow_fans_group());
    }

    public HnLoginModel.DBean.LiveRoomRuleBean getLiveRoomRuleBean() {
        if (mUserBean != null) {
            return mUserBean.getOpen_live_room_rule();
        }
        return null;
    }

    public boolean havePassword() {
        return mUserBean != null && "Y".equals(mUserBean.getHas_password());
    }

    public void setHavePassword(String has_password) {
        if (mUserBean != null) {
            mUserBean.setHas_password(has_password);
        }
    }

    //是否处于玩柚两周年的活动中
    public boolean isInTt2YearActivity() {
        return mUserBean != null && "Y".equals(mUserBean.getActivity_open());
//        return false;
    }

    private HnHomeRoomCateModel.DBean mPartyCate;

    public HnHomeRoomCateModel.DBean getmPartyCate() {
        return mPartyCate;
    }

    public void setmPartyCate(HnHomeRoomCateModel.DBean mPartyCate) {
        this.mPartyCate = mPartyCate;
    }

    public interface OnBannerListener {
        void onSuccess(List<HnBannerModel.DBean.CarouselBean> banners);

        void onError(int errCode, String msg);
    }

    /**
     * Banner
     */
    public void getBanner(String type, final OnBannerListener onBannerListener) {
        OkGo.<HnBannerModel>post(NetConstant.setHttpUrl(HnUrl.APP_BASIC_CAROUSEL))
                .params("type", type)
                .isMultipart(true)
                .execute(new JsonCallback<HnBannerModel>() {
                    @Override
                    public void onRequestSuccess(HnBannerModel model, String response) {
                        if (onBannerListener != null) {
                            if (model.getD() != null && model.getD().getCarousel() != null && !model.getD().getCarousel().isEmpty()) {
                                onBannerListener.onSuccess(model.getD().getCarousel());
                            } else {
                                onBannerListener.onError(-1, "");
                            }
                        }
                    }

                    @Override
                    public void onRequestFailure(int code, String msg) {
                        if (onBannerListener != null) {
                            onBannerListener.onError(code, msg);
                        }
                    }
                });
    }

    public String getSmAntiFraudDeviceId() {
//        return HnBaseApplication.getUniqueid();
        try {
            return SmAntiFraud.getDeviceId();
        } catch (Throwable e) {
            return "";
        }
    }

    public void checkImLoginIn() {
        if (isImNotLogin()) {
            TCLoginMgr.getInstance().checkCacheAndLogin();
        }
    }
    public boolean isImNotLogin() {
        if (!HnImInit.ensureStarted(HnBaseApplication.getContext())) {
            return true;
        }
        try {
            String loginUser = V2TIMManager.getInstance().getLoginUser();
            return TextUtils.isEmpty(loginUser) || !loginUser.equals(getUserId());
        } catch (Throwable e) {
            return true;
        }
    }


    private String roomCategory;
    private int position;
    private String roomStep;
    public void setCanChangeSeatMic(String roomCategory, int position, String roomStep){
        this.roomCategory = roomCategory;
        this.position = position;
        this.roomStep = roomStep;
        this.invited = false;
    }

    private boolean invited;
    public void setInvited(boolean invited){
        this.invited = invited;
    }

    public boolean isBidingRoom(){
        return "biding".equals(roomCategory);
    }

    /**
     * roomStep 0等待开启  1设置关系中  2进行阶段
     * @param action  0上麦 1下麦 2换麦位
     * @return  0允许，1不允许，2需要申请
     */
    public int canChangeSeatMic(int action, int newPosition) {
        if ("patted".equals(roomCategory)) {
            return "0".equals(roomStep) ? 0 : 1;
        }
        if ("biding".equals(roomCategory)) {
            if (action == 0) {
                //只有拍卖位可以申请上麦，其他人不允许上麦
                if (newPosition == 7) {
//                    return (invited && !"2".equals(roomStep)) ? 0 : 1;
                    return 0;
                }
                //除了主持和老板，其他人不能主动上麦
                return (newPosition == 9 || newPosition == 0) ? 0 : 1;
            } else if (action == 1) {
                //拍卖位需要申请通过才能下麦
                if (position == 7) return "2".equals(roomStep) ? 2 : 0;
                //除了老板，其他位置0，1阶段可以下
//                return position == 9 || !"2".equals(roomStep) ? 0 : 1;
                return "2".equals(roomStep) ? 1 : 0;
            } else {
                //不允许切换
                return 1;
            }
        }
        return 0;
    }
}
