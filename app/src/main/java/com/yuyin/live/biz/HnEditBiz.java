package com.yuyin.live.biz;

import android.text.TextUtils;

import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.config.HnUrl;
import com.hn.library.config.NetConstant;
import com.hn.library.control.HnUpLoadPhotoControl;
import com.hn.library.control.HnUserControl;
import com.hn.library.okgocallback.HnHashMap;
import com.hn.library.okgocallback.JsonCallback;
import com.hn.library.utils.DateUtils;
import com.lzy.okgo.OkGo;
import com.reslibrarytwo.model.BaseResponseModel;
import com.reslibrarytwo.model.HnMinePhotoAddModel;
import com.reslibrarytwo.model.HnMinePhotoAlbunModel;
import com.reslibrarytwo.model.HnProfileSelectModel;
import com.reslibrarytwo.model.HnUserHeadCerficationModel;
import com.reslibrarytwo.model.HnUserInfoEditModel;
import com.reslibrarytwo.model.HnVoiceWordModel;

/**
 * Copyright (C) 2017,  All rights reserved.
 * 项目名称：youbo
 * 类描述：业务逻辑类，用于处理登录界面的网络请求以及业务逻辑
 * 创建人：mj
 * 创建时间：2017/9/1 16:55
 * 修改人：Administrator
 * 修改时间：2017/9/1 16:55
 * 修改备注：
 * Version:  1.0.0
 */
public class HnEditBiz {
    public final String UserInfoEditDetail = "UserInfoEditDetail";//我的信息编辑详情
    public final String EditAvatar = "EditAvatar";
    public final String EditSoundType = "EditSoundType";
    public final String DeleteUserVoiceSign = "DeleteUserVoiceSign";
    public final String UserAvatarCerfication = "UserAvatarCerfication";
    public final String EditAvatarFrame = "EditAvatarFrame";
    public final String EditBirth = "EditBirth";
    public static final String EditName = "EditName";
    public final String EditIntro = "EditIntro";
    public final String EditCity = "EditCity";
    public final String EditJob = "EditJob";

    public final String ProfileSelect = "ProfileSelect";
    public final String VoiceWord = "VoiceWord";
    public final String EditVoice = "EditVoice";
    public final String EditSayHiFlg = "EditSayHiFlg";
    public final String EditSayHiContent = "EditSayHiContent";
    public final String EditSayHelloFlg = "EditSayHelloFlg";
    public final String EditRankFlg = "EditRankFlg";
    public final String EditRoomFlg = "EditRoomFlg";
    public final String EditRoomInFlg = "EditRoomInFlg";
    public final String EditLookUserHomeFlg = "EditLookUserHomeFlg";
    public final String EditStrangeMessageFlg = "EditStrangeMessageFlg";
    public final String MinePhotoAlbum = "MinePhotoAlbum";
    public final String MinePhotoAlbumAdd = "MinePhotoAlbumAdd";
    public final String MinePhotoAlbumDelete = "MinePhotoAlbumDelete";

    public final String LOGOUT = "LOGOUT";

    protected BaseActivity context;
    protected BaseRequestStateListener listener;

    public HnEditBiz(BaseActivity context) {
        this.context = context;
    }

    public void setListener(BaseRequestStateListener listener) {
        this.listener = listener;
    }


    /**
     * 用户信息编辑
     */
    public void getUserProfileInfo() {
        OkGo.<HnUserInfoEditModel>post(NetConstant.setHttpUrl(HnUrl.USER_PROFILE_EDITINFO))
                .execute(new JsonCallback<HnUserInfoEditModel>() {
                    @Override
                    public void onRequestSuccess(HnUserInfoEditModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(UserInfoEditDetail, null, model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(UserInfoEditDetail, errCode, msg);
                        }
                    }
                });

    }

    public void uploadHead(String path) {
        uploadHead(path, false);
    }

    public void uploadHead(String path, boolean isAnimatedAvatar) {
        if (listener != null) {
            listener.requesting();
        }
        HnUpLoadPhotoControl.getTenSign(path, HnUpLoadPhotoControl.UploadImage, new HnUpLoadPhotoControl.UpStutaListener() {
            @Override
            public void uploadSuccess(String key, Object token, int type) {
                editUserAvatar(key + "", isAnimatedAvatar);
            }

            @Override
            public void uploadProgress(int progress) {

            }

            @Override
            public void uploadError(int code, String msg) {
                if (listener != null) {
                    listener.requestFail(EditAvatar, 1, msg);
                }
            }
        });
    }

    /**
     * 修改头像
     */
    public void editUserAvatar(String avatar) {
        editUserAvatar(avatar, false);
    }

    public void editUserAvatar(String avatar, boolean isAnimatedAvatar) {
        HnHashMap param = new HnHashMap();
        param.put("user_avatar", avatar);
        param.put("isAnimatedUserAvatar", isAnimatedAvatar ? "Y" : "N");
        OkGo.<HnUserInfoEditModel>post(NetConstant.setHttpUrl(HnUrl.SAVE_USER_INFO))
                .params(param)
                .isMultipart(true)
                .execute(new JsonCallback<HnUserInfoEditModel>() {
                    @Override
                    public void onRequestSuccess(HnUserInfoEditModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(EditAvatar, avatar, null);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(EditAvatar, errCode, msg);
                        }


                    }
                });
    }

    /**
     * 获取头像审核详情
     */
    public void getAvatarCerfitcation(String response) {
        OkGo.<HnUserHeadCerficationModel>post(NetConstant.setHttpUrl(HnUrl.USER_PROFILE_AVATARCERTIFICATION))
                .execute(new JsonCallback<HnUserHeadCerficationModel>() {
                    @Override
                    public void onRequestSuccess(HnUserHeadCerficationModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(UserAvatarCerfication, response, model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(UserAvatarCerfication, errCode, msg);
                        }


                    }
                });
    }

    /**
     * 修改头像装饰
     */
    public void editUserAvatarFrame(String frame) {
        HnHashMap param = new HnHashMap();
        param.put("user_avatar_frame", frame);
        OkGo.<HnUserInfoEditModel>post(NetConstant.setHttpUrl(HnUrl.SAVE_USER_INFO))
                .params(param)
                .isMultipart(true)
                .execute(new JsonCallback<HnUserInfoEditModel>() {
                    @Override
                    public void onRequestSuccess(HnUserInfoEditModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(EditAvatarFrame, frame, model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(EditAvatarFrame, errCode, msg);
                        }


                    }
                });
    }


    /**
     * 修改生日
     */
    public void editUserBirth(String birth) {
        HnHashMap param = new HnHashMap();
        param.put("user_birth", birth);
        param.put("user_constellation", DateUtils.getUserStar(birth));
        OkGo.<HnUserInfoEditModel>post(NetConstant.setHttpUrl(HnUrl.SAVE_USER_INFO))
                .params(param)
                .isMultipart(true)
                .execute(new JsonCallback<HnUserInfoEditModel>() {
                    @Override
                    public void onRequestSuccess(HnUserInfoEditModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(EditBirth, birth, null);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(EditBirth, errCode, msg);
                        }
                    }
                });
    }

    /**
     * 修改昵称
     */
    public  void editUserName(String name){
        editUserName(name,null);
    }
    public  void editUserGender(String sex){
        editUserName(null,sex);
    }

    public void editUserName(String name,String sex) {
        if(listener!=null)listener.requesting();
        HnHashMap param = new HnHashMap();
        if(!TextUtils.isEmpty(name)){
            param.put("user_nickname", name);
        }
        if(!TextUtils.isEmpty(sex)){
            param.put("user_gender", sex);
        }

        OkGo.<HnUserInfoEditModel>post(NetConstant.setHttpUrl(HnUrl.SAVE_USER_INFO))
                .params(param)
                .isMultipart(true)
                .execute(new JsonCallback<HnUserInfoEditModel>() {
                    @Override
                    public void onRequestSuccess(HnUserInfoEditModel model, String response) {
                        HnUserControl.getInstance().setUserName(name);
                        if (listener != null) {
                            listener.requestSuccess(EditName, name, null);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(EditName, errCode, msg);
                        }
                    }
                });
    }

    /**
     * 修改签名
     */
    public void editUserIntro(String intro) {
        HnHashMap param = new HnHashMap();
        param.put("user_intro", intro);
        OkGo.<HnUserInfoEditModel>post(NetConstant.setHttpUrl(HnUrl.SAVE_USER_INFO))
                .params(param)
                .isMultipart(true)
                .execute(new JsonCallback<HnUserInfoEditModel>() {
                    @Override
                    public void onRequestSuccess(HnUserInfoEditModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(EditIntro, intro, null);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(EditIntro, errCode, msg);
                        }
                    }
                });
    }

    /**
     * 修改城市
     */
    public void editUserCity(String city) {
        HnHashMap param = new HnHashMap();
        param.put("user_city", city);
        OkGo.<HnUserInfoEditModel>post(NetConstant.setHttpUrl(HnUrl.SAVE_USER_INFO))
                .params(param)
                .isMultipart(true)
                .execute(new JsonCallback<HnUserInfoEditModel>() {
                    @Override
                    public void onRequestSuccess(HnUserInfoEditModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(EditCity, city, null);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(EditCity, errCode, msg);
                        }
                    }
                });
    }

    /**
     * 修改职业
     */
    public void editUserJob(String job) {
        HnHashMap param = new HnHashMap();
        param.put("user_profession", job);
        OkGo.<HnUserInfoEditModel>post(NetConstant.setHttpUrl(HnUrl.SAVE_USER_INFO))
                .params(param)
                .isMultipart(true)
                .execute(new JsonCallback<HnUserInfoEditModel>() {
                    @Override
                    public void onRequestSuccess(HnUserInfoEditModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(EditJob, job, null);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(EditJob, errCode, msg);
                        }
                    }
                });
    }

    /**
     * 获取标签
     */
    public void editUserSelectProfile(String type) {
        HnHashMap param = new HnHashMap();
        param.put("type", type);
        OkGo.<HnProfileSelectModel>post(NetConstant.setHttpUrl(HnUrl.USER_PROFILE_SELECT))
                .params(param)
                .isMultipart(true)
                .execute(new JsonCallback<HnProfileSelectModel>() {
                    @Override
                    public void onRequestSuccess(HnProfileSelectModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(ProfileSelect, type, model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(ProfileSelect, errCode, msg);
                        }
                    }
                });
    }

    public void editUserSelectProfile(String type,BaseRequestStateListener ll) {
        HnHashMap param = new HnHashMap();
        param.put("type", type);
        OkGo.<HnProfileSelectModel>post(NetConstant.setHttpUrl(HnUrl.USER_PROFILE_SELECT))
                .params(param)
                .isMultipart(true)
                .execute(new JsonCallback<HnProfileSelectModel>() {
                    @Override
                    public void onRequestSuccess(HnProfileSelectModel model, String response) {
                        if (ll != null) {
                            ll.requestSuccess("", type, model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (ll != null) {
                            ll.requestFail("", errCode, msg);
                        }
                    }
                });
    }

    /**
     * 获取录音文字
     */
    public void getVoiceWord() {
        OkGo.<HnVoiceWordModel>post(NetConstant.setHttpUrl(HnUrl.USER_PROFILE_VOICEWORD))
                .execute(new JsonCallback<HnVoiceWordModel>() {
                    @Override
                    public void onRequestSuccess(HnVoiceWordModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(VoiceWord, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(VoiceWord, errCode, msg);
                        }
                    }
                });
    }

    /**
     * 修改声音
     */
    public void editUserVoice(String path, String time) {
        HnHashMap param = new HnHashMap();
        param.put("user_voice_intro", path);
        param.put("user_voice_intro_duration", time);
        OkGo.<HnUserInfoEditModel>post(NetConstant.setHttpUrl(HnUrl.SAVE_USER_INFO))
                .params(param)
                .isMultipart(true)
                .execute(new JsonCallback<HnUserInfoEditModel>() {
                    @Override
                    public void onRequestSuccess(HnUserInfoEditModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(EditVoice, path, model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(EditVoice, errCode, msg);
                        }
                    }
                });
    }


    /**
     * 获取自己的相册
     */
    public void getMinePhotoAlbum() {
        OkGo.<HnMinePhotoAlbunModel>post(NetConstant.setHttpUrl(HnUrl.USER_PROFILE_IMAGES))
                .execute(new JsonCallback<HnMinePhotoAlbunModel>() {
                    @Override
                    public void onRequestSuccess(HnMinePhotoAlbunModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(MinePhotoAlbum, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(MinePhotoAlbum, errCode, msg);
                        }
                    }
                });
    }

    /**
     * 添加自己的相册
     */
    public void addMinePhotoAlbum(String image_url) {

        OkGo.<HnMinePhotoAddModel>post(NetConstant.setHttpUrl(HnUrl.USER_PROFILE_ADDIMAGE))
                .params("image_url", image_url)
                .isMultipart(true)
                .execute(new JsonCallback<HnMinePhotoAddModel>() {
                    @Override
                    public void onRequestSuccess(HnMinePhotoAddModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(MinePhotoAlbumAdd, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(MinePhotoAlbumAdd, errCode, msg);
                        }
                    }
                });
    }

    /**
     * 删除自己的相册
     */
    public void deleteMinePhotoAlbum(String image_url,int pos) {
        if (listener != null) listener.requesting();
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.USER_PROFILE_DELETEIMAGE))
                .params("image_ids", image_url)
                .isMultipart(true)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(MinePhotoAlbumDelete, pos+"", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {

                        if (listener != null) {
                            listener.requestFail(MinePhotoAlbumDelete, errCode, msg);
                        }
                    }
                });
    }


    /**
     * 修改是否允许打招呼
     */
    public void editUserSayHiFlg(String flg) {
        HnHashMap param = new HnHashMap();
        param.put("user_get_stranger_msg_flg", flg);
        OkGo.<HnUserInfoEditModel>post(NetConstant.setHttpUrl(HnUrl.SAVE_USER_INFO))
                .params(param)
                .isMultipart(true)
                .execute(new JsonCallback<HnUserInfoEditModel>() {
                    @Override
                    public void onRequestSuccess(HnUserInfoEditModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(EditSayHiFlg, flg, model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(EditSayHiFlg, errCode, msg);
                        }
                    }
                });
    }

    /**
     * 修改打招呼内容
     */
    public void editUserSayHiContent(String say_hi_content) {
        HnHashMap param = new HnHashMap();
        param.put("say_hi_content", say_hi_content);
        OkGo.<HnUserInfoEditModel>post(NetConstant.setHttpUrl(HnUrl.SAVE_USER_INFO))
                .params(param)
                .isMultipart(true)
                .execute(new JsonCallback<HnUserInfoEditModel>() {
                    @Override
                    public void onRequestSuccess(HnUserInfoEditModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(EditSayHiContent, say_hi_content, model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(EditSayHiContent, errCode, msg);
                        }
                    }
                });
    }

    /**
     * 修改打招呼开关
     */
    public void editUserSayHelloFlg(String say_hi_open_flg) {
        HnHashMap param = new HnHashMap();
        param.put("say_hi_open_flg", say_hi_open_flg);
        OkGo.<HnUserInfoEditModel>post(NetConstant.setHttpUrl(HnUrl.SAVE_USER_INFO))
                .params(param)
                .isMultipart(true)
                .execute(new JsonCallback<HnUserInfoEditModel>() {
                    @Override
                    public void onRequestSuccess(HnUserInfoEditModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(EditSayHelloFlg, say_hi_open_flg, model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(EditSayHelloFlg, errCode, msg);
                        }
                    }
                });
    }

    /**
     * 修改是否允许排行榜显示
     */
    public void editUserRankFlg(String flg) {
        HnHashMap param = new HnHashMap();
        param.put("user_rank_show_flg", flg);
        OkGo.<HnUserInfoEditModel>post(NetConstant.setHttpUrl(HnUrl.SAVE_USER_INFO))
                .params(param)
                .isMultipart(true)
                .execute(new JsonCallback<HnUserInfoEditModel>() {
                    @Override
                    public void onRequestSuccess(HnUserInfoEditModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(EditRankFlg, flg, model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(EditRankFlg, errCode, msg);
                        }
                    }
                });
    }

    /**
     * 修改是否是对外展示进入的房间
     */
    public void editUserRoomFlg(String flg) {
        HnHashMap param = new HnHashMap();
        param.put("user_enter_room_show_flg", flg);
        OkGo.<HnUserInfoEditModel>post(NetConstant.setHttpUrl(HnUrl.SAVE_USER_INFO))
                .params(param)
                .isMultipart(true)
                .execute(new JsonCallback<HnUserInfoEditModel>() {
                    @Override
                    public void onRequestSuccess(HnUserInfoEditModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(EditRoomFlg, flg, model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(EditRoomFlg, errCode, msg);
                        }
                    }
                });
    }

    /**
     * 入场展示
     * @param flg
     */
    public void editUserRoomInFlg(String flg) {
        HnHashMap param = new HnHashMap();
        param.put("user_enter_room_info_show_flg", flg);
        OkGo.<HnUserInfoEditModel>post(NetConstant.setHttpUrl(HnUrl.SAVE_USER_INFO))
                .params(param)
                .isMultipart(true)
                .execute(new JsonCallback<HnUserInfoEditModel>() {
                    @Override
                    public void onRequestSuccess(HnUserInfoEditModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(EditRoomInFlg, flg, model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(EditRoomInFlg, errCode, msg);
                        }
                    }
                });
    }
    public void editUserLookUserHomeFlg(String flg) {
        HnHashMap param = new HnHashMap();
        param.put("user_scan_profile_notice_flg", flg);
        OkGo.<HnUserInfoEditModel>post(NetConstant.setHttpUrl(HnUrl.SAVE_USER_INFO))
                .params(param)
                .isMultipart(true)
                .execute(new JsonCallback<HnUserInfoEditModel>() {
                    @Override
                    public void onRequestSuccess(HnUserInfoEditModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(EditLookUserHomeFlg, flg, model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(EditLookUserHomeFlg, errCode, msg);
                        }
                    }
                });
    }

    public void editStrangeMessageFlg(String flg) {
        OkGo.<HnUserInfoEditModel>post(NetConstant.setHttpUrl(HnUrl.SAVE_USER_INFO))
                .params("user_get_stranger_msg_flg", flg)
                .execute(new JsonCallback<HnUserInfoEditModel>() {
                    @Override
                    public void onRequestSuccess(HnUserInfoEditModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(EditStrangeMessageFlg, flg, model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(EditStrangeMessageFlg, errCode, msg);
                        }
                    }
                });
    }

    /**
     * 退出登录
     */
    public void logout() {
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.LOGOUT))
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(LOGOUT, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(LOGOUT, errCode, msg);
                        }
                    }
                });
    }

    /**
     * 修改音色
     */
    public void updateSoundType(String sound_type) {
        HnHashMap param = new HnHashMap();
        param.put("user_sound_type", sound_type);
        OkGo.<HnUserInfoEditModel>post(NetConstant.setHttpUrl(HnUrl.SAVE_USER_INFO))
                .params(param)
                .isMultipart(true)
                .execute(new JsonCallback<HnUserInfoEditModel>() {
                    @Override
                    public void onRequestSuccess(HnUserInfoEditModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(EditSoundType, sound_type, null);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(EditSoundType, errCode, msg);
                        }


                    }
                });
    }

    public void deleteUserVoiceSign() {
        OkGo.<HnUserInfoEditModel>post(NetConstant.setHttpUrl(HnUrl.DELETE_USER_VOICE_SIGN))
                .isMultipart(true)
                .execute(new JsonCallback<HnUserInfoEditModel>() {
                    @Override
                    public void onRequestSuccess(HnUserInfoEditModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(DeleteUserVoiceSign, "", null);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(DeleteUserVoiceSign, errCode, msg);
                        }
                    }
                });
    }
}
