package com.yuyin.live.biz;

import android.text.TextUtils;

import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.config.HnUrl;
import com.hn.library.config.NetConstant;
import com.hn.library.control.HnUserControl;
import com.hn.library.okgocallback.HnHashMap;
import com.hn.library.okgocallback.JsonCallback;
import com.lzy.okgo.OkGo;
import com.reslibrarytwo.model.HnGoodNumberModel;
import com.reslibrarytwo.model.HnIntimacyAccelerationModel;
import com.reslibrarytwo.model.HnMallIntegralModel;
import com.reslibrarytwo.model.HnMallListModel;
import com.reslibrarytwo.model.HnMallPartyLicenseBuyModel;
import com.reslibrarytwo.model.HnMallPartyRoomLicenseModel;
import com.reslibrarytwo.model.HnMallPersonalityListModel;
import com.reslibrarytwo.model.HnMyDressUpModel;
import com.reslibrarytwo.model.HnStringModel;
import com.reslibrarytwo.model.HnUserInfoEditModel;

/**
 * 首页接口类
 */

public class HnMallBiz extends HnEditBiz {


    public final String MallData = "MallData";//商城数据
    public final String MallDataV2 = "MallDataV2";//商城数据
    public final String MallIntegralData = "MallIntegralData";//积分商城
    public final String MallGoodNumberData = "MallGoodNumberData";//靓号数据
    public final String MallGoodNumberBuy = "MallGoodNumberBuy";//购买靓号
    public final String MallMyDressUp = "MallMyDressUp";//我的装扮
    public final String MallMyDressUpList = "MallMyDressUpList";//我的装扮列表
    public final String MallIntimacyAccelerationList = "MallIntimacyAccelerationList";//关系加速卡关系列表
    public final String MallUseIntimacyAcceleration = "MallUseIntimacyAcceleration";//使用关系加速卡
    public final String MallUseRoomHotBoost = "MallUseRoomHotBoost";//使用房间热度值卡

    public final String MallEditAvatarFrame = "MallEditAvatarFrame";//修改头饰
    public final String MallEditUserBubble = "MallEditUserBubble";//修改气泡
    public final String MallEditUserMount = "MallEditUserMount";//修改座驾
    public final String MallEditUserEntranceEffects = "MallEditUserEntranceEffects";//修改入场动画
    public final String MallEditUserSoundWave = "MallEditUserSoundWave";//修改发言光波
    public final String MallEditUserHeadTitle = "MallEditUserHeadTitle";//修改头衔
    public final String MallEditUserHomeEff = "MallEditUserHomeEff";//修改头衔
    public final String MallEditUserColorfulNickname = "MallEditUserColorfulNickname";//修改彩色昵称
    public final String MallEditHostFrame = "MallEditHostFrame";//修改主持装饰
    public final String MallEditUserClear = "MallEditUserClear";//恢复默认
    public final String MallPartyLicense = "MallPartyLicense";//恢复默认
    public final String MallPartyLicenseBuy = "MallPartyLicenseBuy";//恢复默认


    public final String MallBuy = "MallBuy";//购买头饰


    public HnMallBiz(BaseActivity context) {
        super(context);
    }

    public void setListener(BaseRequestStateListener listener) {
        super.setListener(listener);
    }

    /**
     * 获取商城列表
     */
    public void getMallList(int page, String type, boolean isCoin) {
        HnHashMap map = new HnHashMap();
        map.put("page", page + "");
        map.put("pagesize", "20");
        map.put("category", type);
        map.put("all_buy_category", "Y");
        map.put("buy_category", isCoin ? HnMallListModel.BuyTypeCoin : HnMallListModel.BuyTypeScore);


        OkGo.<HnMallListModel>post(NetConstant.setHttpUrl(HnUrl.ORNAMENT_ORNAMENT_LIST))
                .params(map)
                .isMultipart(true)
                .execute(new JsonCallback<HnMallListModel>() {
                    @Override
                    public void onRequestSuccess(HnMallListModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(MallData, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(MallData, errCode, msg);
                        }
                    }
                });
    }

    public void getMallList( String type) {
        HnHashMap map = new HnHashMap();
        map.put("category", type);
        OkGo.<HnMallPersonalityListModel>post(NetConstant.setHttpUrl(HnUrl.ORNAMENT_ORNAMENT_LISTV2))
                .params(map)
                .isMultipart(true)
                .execute(new JsonCallback<HnMallPersonalityListModel>() {
                    @Override
                    public void onRequestSuccess(HnMallPersonalityListModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(MallDataV2, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(MallDataV2, errCode, msg);
                        }
                    }
                });
    }

    /**
     * 获取积分商城
     */
    public void getIntegralMall() {

        OkGo.<HnMallIntegralModel>post(NetConstant.setHttpUrl(HnUrl.ORNAMENT_ORNAMENT_SCORESHOP))
                .execute(new JsonCallback<HnMallIntegralModel>() {
                    @Override
                    public void onRequestSuccess(HnMallIntegralModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(MallIntegralData, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(MallIntegralData, errCode, msg);
                        }
                    }
                });
    }


    /**
     * 获取靓号列表
     */
    public void getGoodNumberList(int page, String type) {
        HnHashMap map = new HnHashMap();
        map.put("page", page + "");
        map.put("pagesize", "20");
        map.put("category", type);

        OkGo.<HnGoodNumberModel>post(NetConstant.setHttpUrl(HnUrl.ORNAMENT_SPECIALNUMBER_INDEX))
                .params(map)
                .isMultipart(true)
                .execute(new JsonCallback<HnGoodNumberModel>() {
                    @Override
                    public void onRequestSuccess(HnGoodNumberModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(MallGoodNumberData, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(MallGoodNumberData, errCode, msg);
                        }
                    }
                });
    }

    /**
     * 购买靓号
     */
    public void buyGoodNumber(String number_id, boolean isUser) {
        HnHashMap map = new HnHashMap();
        map.put("number_id", number_id);
        OkGo.<HnStringModel>post(NetConstant.setHttpUrl(isUser ? HnUrl.ORNAMENT_SPECIALNUMBER_BUYUSERNUMBER : HnUrl.ORNAMENT_SPECIALNUMBER_BUYROOMNUMBER))
                .params(map)
                .isMultipart(true)
                .execute(new JsonCallback<HnStringModel>() {
                    @Override
                    public void onRequestSuccess(HnStringModel model, String response) {
                        if (model.getD() != null && !TextUtils.isEmpty(model.getD().getUser_coin())) {
                            HnUserControl.getInstance().setUserCoin(model.getD().getUser_coin());
                        }
                        if (listener != null) {
                            listener.requestSuccess(MallGoodNumberBuy, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(MallGoodNumberBuy, errCode, msg);
                        }
                    }
                });
    }


    /**
     * 我的装饰列表
     */
    public void getMyMallList(String type, int page) {
        HnHashMap map = new HnHashMap();
        map.put("page", page + "");
        map.put("pagesize", "20");
        map.put("category", type);
        OkGo.<HnMallListModel>post(NetConstant.setHttpUrl(HnUrl.ORNAMENT_ORNAMENT_OWNERLIST))
                .params(map)
                .isMultipart(true)
                .execute(new JsonCallback<HnMallListModel>() {
                    @Override
                    public void onRequestSuccess(HnMallListModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(MallMyDressUpList, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(MallMyDressUpList, errCode, msg);
                        }
                    }
                });
    }

    /**
     * 我的装饰
     */
    public void getMyMall() {
        OkGo.<HnMyDressUpModel>post(NetConstant.setHttpUrl(HnUrl.ORNAMENT_ORNAMENT_OWNER))
                .execute(new JsonCallback<HnMyDressUpModel>() {
                    @Override
                    public void onRequestSuccess(HnMyDressUpModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(MallMyDressUp, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(MallMyDressUp, errCode, msg);
                        }
                    }
                });

    }

    /**
     * 修改头像装饰
     */
    public void editUserAvatarFrame(String frame) {
        OkGo.<HnUserInfoEditModel>post(NetConstant.setHttpUrl(HnUrl.SAVE_USER_INFO))
                .params("user_avatar_frame", frame)
                .isMultipart(true)
                .execute(new JsonCallback<HnUserInfoEditModel>() {
                    @Override
                    public void onRequestSuccess(HnUserInfoEditModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(MallEditAvatarFrame, frame, model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(MallEditAvatarFrame, errCode, msg);
                        }


                    }
                });
    }

    /**
     * 修改主持装饰
     */
    public void editHostFrame(String frame) {
        OkGo.<HnUserInfoEditModel>post(NetConstant.setHttpUrl(HnUrl.SAVE_USER_INFO))
                .params("user_host_seat", frame)
                .isMultipart(true)
                .execute(new JsonCallback<HnUserInfoEditModel>() {
                    @Override
                    public void onRequestSuccess(HnUserInfoEditModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(MallEditHostFrame, frame, model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(MallEditHostFrame, errCode, msg);
                        }


                    }
                });
    }


    /**
     * 修改气泡
     */
    public void editUserBubble(String user_bubble) {
        OkGo.<HnUserInfoEditModel>post(NetConstant.setHttpUrl(HnUrl.SAVE_USER_INFO))
                .params("user_bubble", user_bubble)
                .isMultipart(true)
                .execute(new JsonCallback<HnUserInfoEditModel>() {
                    @Override
                    public void onRequestSuccess(HnUserInfoEditModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(MallEditUserBubble, user_bubble, model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(MallEditUserBubble, errCode, msg);
                        }


                    }
                });
    }

    /**
     * 修改座驾
     */
    public void editUserMount(String user_mount) {
        OkGo.<HnUserInfoEditModel>post(NetConstant.setHttpUrl(HnUrl.SAVE_USER_INFO))
                .params("user_mount", user_mount)
                .isMultipart(true)
                .execute(new JsonCallback<HnUserInfoEditModel>() {
                    @Override
                    public void onRequestSuccess(HnUserInfoEditModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(MallEditUserMount, user_mount, model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(MallEditUserMount, errCode, msg);
                        }


                    }
                });
    }
    /**
     * 修改入场动画
     */
    public void editUserEntranceEffects(String entrance_effects) {
        OkGo.<HnUserInfoEditModel>post(NetConstant.setHttpUrl(HnUrl.SAVE_USER_INFO))
                .params("user_entrance_effects", entrance_effects)
                .isMultipart(true)
                .execute(new JsonCallback<HnUserInfoEditModel>() {
                    @Override
                    public void onRequestSuccess(HnUserInfoEditModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(MallEditUserEntranceEffects, entrance_effects, model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(MallEditUserEntranceEffects, errCode, msg);
                        }


                    }
                });
    }
    /**
     * 修改光波
     */
    public void editUserSoundWave(String sound_wave) {
        OkGo.<HnUserInfoEditModel>post(NetConstant.setHttpUrl(HnUrl.SAVE_USER_INFO))
                .params("user_sound_wave", sound_wave)
                .isMultipart(true)
                .execute(new JsonCallback<HnUserInfoEditModel>() {
                    @Override
                    public void onRequestSuccess(HnUserInfoEditModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(MallEditUserSoundWave, sound_wave, model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(MallEditUserSoundWave, errCode, msg);
                        }


                    }
                });
    }

    /**
     * 修改头衔
     * @param headtitle
     */
    public void editUserHeadTitle(String headtitle) {
        OkGo.<HnUserInfoEditModel>post(NetConstant.setHttpUrl(HnUrl.SAVE_USER_INFO))
                .params("user_title_id", headtitle)
                .isMultipart(true)
                .execute(new JsonCallback<HnUserInfoEditModel>() {
                    @Override
                    public void onRequestSuccess(HnUserInfoEditModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(MallEditUserHeadTitle, headtitle, model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(MallEditUserHeadTitle, errCode, msg);
                        }


                    }
                });
    }

    /**
     * 修改主页特效
     * @param userHomeEff
     */
    public void editUserHomeEff(String userHomeEff) {
        OkGo.<HnUserInfoEditModel>post(NetConstant.setHttpUrl(HnUrl.SAVE_USER_INFO))
                .params("user_profile_effects", userHomeEff)
                .isMultipart(true)
                .execute(new JsonCallback<HnUserInfoEditModel>() {
                    @Override
                    public void onRequestSuccess(HnUserInfoEditModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(MallEditUserHomeEff, userHomeEff, model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(MallEditUserHomeEff, errCode, msg);
                        }


                    }
                });
    }

    /**
     * 获取用户可加速的关系及当前加速状态
     */
    public void getIntimacyAccelerationList() {
        OkGo.<HnIntimacyAccelerationModel>get(NetConstant.setHttpUrl(HnUrl.ORNAMENT_ORNAMENT_INTIMACY_ACCELERATION_LIST))
                .execute(new JsonCallback<HnIntimacyAccelerationModel>() {
                    @Override
                    public void onRequestSuccess(HnIntimacyAccelerationModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(MallIntimacyAccelerationList, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(MallIntimacyAccelerationList, errCode, msg);
                        }
                    }
                });
    }

    /**
     * 使用关系加速卡
     */
    public void useIntimacyAcceleration(String userOrnamentId, String intimacyId, String number) {
        HnHashMap map = new HnHashMap();
        map.put("user_ornament_id", userOrnamentId);
        map.put("intimacy_id", intimacyId);
        map.put("number", number);
        OkGo.<HnStringModel>post(NetConstant.setHttpUrl(HnUrl.ORNAMENT_ORNAMENT_USE_INTIMACY_ACCELERATION))
                .params(map)
                .isMultipart(true)
                .execute(new JsonCallback<HnStringModel>() {
                    @Override
                    public void onRequestSuccess(HnStringModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(MallUseIntimacyAcceleration, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(MallUseIntimacyAcceleration, errCode, msg);
                        }
                    }
                });
    }

    /**
     * 使用房间热度值卡
     */
    public void useRoomHotBoost(String userOrnamentId, String roomNumber, String number) {
        HnHashMap map = new HnHashMap();
        map.put("user_ornament_id", userOrnamentId);
        map.put("room_number", roomNumber);
        map.put("number", number);
        OkGo.<HnStringModel>post(NetConstant.setHttpUrl(HnUrl.ORNAMENT_ORNAMENT_USE_ROOM_HOT_BOOST))
                .params(map)
                .isMultipart(true)
                .execute(new JsonCallback<HnStringModel>() {
                    @Override
                    public void onRequestSuccess(HnStringModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(MallUseRoomHotBoost, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(MallUseRoomHotBoost, errCode, msg);
                        }
                    }
                });
    }

    /**
     * 修改彩色昵称装扮
     */
    public void editUserColorfulNickname(String ornamentId) {
        OkGo.<HnUserInfoEditModel>post(NetConstant.setHttpUrl(HnUrl.SAVE_USER_INFO))
                .params("user_colorful_nickname", ornamentId)
                .isMultipart(true)
                .execute(new JsonCallback<HnUserInfoEditModel>() {
                    @Override
                    public void onRequestSuccess(HnUserInfoEditModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(MallEditUserColorfulNickname, ornamentId, model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(MallEditUserColorfulNickname, errCode, msg);
                        }
                    }
                });
    }
    /**
     * 购买头饰
     */
    public void buyMall(String ornament_id) {
        HnHashMap map = new HnHashMap();
        map.put("ornament_id", ornament_id);
        OkGo.<HnStringModel>post(NetConstant.setHttpUrl(HnUrl.ORNAMENT_ORNAMENT_BUY))
                .params(map)
                .isMultipart(true)
                .execute(new JsonCallback<HnStringModel>() {
                    @Override
                    public void onRequestSuccess(HnStringModel model, String response) {
                        if (!TextUtils.isEmpty(model.getD().getUser_coin())) {
                            HnUserControl.getInstance().setUserCoin(model.getD().getUser_coin());
                        }
                        if (!TextUtils.isEmpty(model.getD().getUser_score())) {
                            HnUserControl.getInstance().setUserScore(model.getD().getUser_score());
                        }
                        if (listener != null) {
                            listener.requestSuccess(MallBuy, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(MallBuy, errCode, msg);
                        }
                    }
                });
    }

    /**
     * 购买头饰
     */
    public void buyMall(String ornament_id,String frame_source) {
        HnHashMap map = new HnHashMap();
        map.put("ornament_id", ornament_id);
        OkGo.<HnStringModel>post(NetConstant.setHttpUrl(HnUrl.ORNAMENT_ORNAMENT_BUY))
                .params(map)
                .isMultipart(true)
                .execute(new JsonCallback<HnStringModel>() {
                    @Override
                    public void onRequestSuccess(HnStringModel model, String response) {
                        if (!TextUtils.isEmpty(model.getD().getUser_coin())) {
                            HnUserControl.getInstance().setUserCoin(model.getD().getUser_coin());
                        }
                        if (!TextUtils.isEmpty(model.getD().getUser_score())) {
                            HnUserControl.getInstance().setUserScore(model.getD().getUser_score());
                        }
                        if (listener != null) {
                            listener.requestSuccess(MallBuy, frame_source, model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(MallBuy, errCode, msg);
                        }
                    }
                });
    }

    public void myDressUpClear() {
        OkGo.<HnUserInfoEditModel>post(NetConstant.setHttpUrl(HnUrl.SAVE_USER_INFO))
                .params("user_sound_wave", "0")
                .params("user_avatar_frame", "0")
                .params("user_bubble", "0")
                .params("user_mount", "0")
                .params("user_entrance_effects", "0")
                .params("user_title_id", "0")
                .params("user_profile_effects", "0")
                .params("user_colorful_nickname", "0")
                .isMultipart(true)
                .execute(new JsonCallback<HnUserInfoEditModel>() {
                    @Override
                    public void onRequestSuccess(HnUserInfoEditModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(MallEditUserClear, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(MallEditUserClear, errCode, msg);
                        }


                    }
                });
    }

    public void getPartyLicense() {
        OkGo.<HnMallPartyRoomLicenseModel>post(NetConstant.setHttpUrl(HnUrl.MALL_PARTY_LICENSE))
                .isMultipart(true)
                .execute(new JsonCallback<HnMallPartyRoomLicenseModel>() {
                    @Override
                    public void onRequestSuccess(HnMallPartyRoomLicenseModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(MallPartyLicense, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(MallPartyLicense, errCode, msg);
                        }


                    }
                });
    }

    public void buyPartyLicense(String party_license_id) {
        OkGo.<HnMallPartyLicenseBuyModel>post(NetConstant.setHttpUrl(HnUrl.MALL_PARTY_LICENSE_BUY))
                .params("party_license_id", party_license_id)
                .isMultipart(true)
                .execute(new JsonCallback<HnMallPartyLicenseBuyModel>() {
                    @Override
                    public void onRequestSuccess(HnMallPartyLicenseBuyModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(MallPartyLicenseBuy, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(MallPartyLicenseBuy, errCode, msg);
                        }


                    }
                });
    }
}
