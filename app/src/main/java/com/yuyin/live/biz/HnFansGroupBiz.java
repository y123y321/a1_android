package com.yuyin.live.biz;

import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.config.HnUrl;
import com.hn.library.config.NetConstant;
import com.hn.library.okgocallback.HnHashMap;
import com.hn.library.okgocallback.JsonCallback;
import com.lzy.okgo.OkGo;
import com.reslibrarytwo.model.BaseResponseModel;
import com.reslibrarytwo.model.HnFansGroupInfoModel;
import com.reslibrarytwo.model.HnFansGroupJoinModel;
import com.reslibrarytwo.model.HnFansGroupRankModel;
import com.reslibrarytwo.model.HnFansGroupSignModel;
import com.reslibrarytwo.model.HnFansGroupStateModel;
import com.reslibrarytwo.model.HnFansGroupUserJoinModel;
import com.reslibrarytwo.model.HnFansGroupUserLevelModel;

public class HnFansGroupBiz {

    public final String UserJoinFansGroup = "UserJoinFansGroup";
    public final String FansGroupInfo = "FansGroupInfo";
    public final String FansGroupSetName = "FansGroupSetName";
    public final String FansGroupRankHide = "FansGroupRankHide";
    public final String FansGroupJoin = "FansGroupJoin";
    public final String FansGroupRank = "FansGroupRank";
    public final String FansGroupSign = "FansGroupSign";
    public final String FansGroupMyLevel = "FansGroupMyLevel";

    private BaseRequestStateListener listener;

    public HnFansGroupBiz(BaseActivity context) {
    }

    public void setListener(BaseRequestStateListener listener) {
        this.listener = listener;
    }

    /**
     * 用户加入的粉丝团
     */
    public void getUserJoinFansGroup(String to_user_id,int page) {
        if (listener != null) listener.requesting();
        HnHashMap param = new HnHashMap();
        param.put("to_user_id", to_user_id);
        param.put("page", page+"");
        param.put("pagesize", "20");
        OkGo.<HnFansGroupUserJoinModel>post(NetConstant.setHttpUrl(HnUrl.FANS_GROUP_USER_JOIN))
                .params(param)
                .isMultipart(true)
                .execute(new JsonCallback<HnFansGroupUserJoinModel>() {
                    @Override
                    public void onRequestSuccess(HnFansGroupUserJoinModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(UserJoinFansGroup, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(UserJoinFansGroup, errCode, msg);
                        }
                    }
                });
    }

    public void getFansGroupInfo(String userId){
        getFansGroupInfo(userId,1,false);
    }

    public void getFansGroupInfo(String to_user_id,int page,boolean isShowSignInfo){
        getFansGroupInfo(to_user_id, page, isShowSignInfo,1);
    }

    /**
     * 粉丝团信息
     */
    public void getFansGroupInfo(String to_user_id,int page,boolean isShowSignInfo,int pageSize){
        if (listener != null) listener.requesting();
        HnHashMap param = new HnHashMap();
        param.put("to_user_id", to_user_id);
        param.put("page", page+"");
        param.put("pagesize", pageSize+"");
        param.put("sign_in_info_flg", isShowSignInfo ? "Y" : "N");
        OkGo.<HnFansGroupInfoModel>post(NetConstant.setHttpUrl(HnUrl.FANS_GROUP_INFO))
                .params(param)
                .isMultipart(true)
                .execute(new JsonCallback<HnFansGroupInfoModel>() {
                    @Override
                    public void onRequestSuccess(HnFansGroupInfoModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(FansGroupInfo, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(FansGroupInfo, errCode, msg);
                        }
                    }
                });
    }

    /**
     * 设置粉丝团名称
     */
    public void setFansGroupName(String group_name){
        if (listener != null) listener.requesting();
        HnHashMap param = new HnHashMap();
        param.put("group_name", group_name);
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.FANS_GROUP_SET_NAME))
                .params(param)
                .isMultipart(true)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(FansGroupSetName, group_name, model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(FansGroupSetName, errCode, msg);
                        }
                    }
                });
    }

    /**
     * 打开或者关闭粉丝榜
     */
    public void openOrCloseFansGroup(String userId){
        if (listener != null) listener.requesting();
        OkGo.<HnFansGroupStateModel>post(NetConstant.setHttpUrl(HnUrl.FANS_GROUP_SET_HIDE))
                .params("to_user_id",userId)
                .isMultipart(true)
                .execute(new JsonCallback<HnFansGroupStateModel>() {
                    @Override
                    public void onRequestSuccess(HnFansGroupStateModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(FansGroupRankHide, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(FansGroupRankHide, errCode, msg);
                        }
                    }
                });
    }

    /**
     * 加入粉丝团
     */
    public void joinFansGroup(String userId){
        if (listener != null) listener.requesting();
        OkGo.<HnFansGroupJoinModel>post(NetConstant.setHttpUrl(HnUrl.FANS_GROUP_JOIN))
                .params("to_user_id",userId)
                .isMultipart(true)
                .execute(new JsonCallback<HnFansGroupJoinModel>() {
                    @Override
                    public void onRequestSuccess(HnFansGroupJoinModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(FansGroupJoin, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(FansGroupJoin, errCode, msg);
                        }
                    }
                });
    }

    public static final String FANS_GROUP_RANK_ALL = "all";//总榜
    public static final String FANS_GROUP_RANK_WEEK = "week";//周榜
    public static final String FANS_GROUP_RANK_DAY = "day";//日榜
    /**
     * 粉丝团排行榜
     */
    public void getFansGroupRankList(String userId,String category,int page){
        if (listener != null) listener.requesting();
        HnHashMap param = new HnHashMap();
        param.put("to_user_id",userId);
        param.put("category",category);
        param.put("page",page+"");
        param.put("pagesize","20");
        OkGo.<HnFansGroupRankModel>post(NetConstant.setHttpUrl(HnUrl.FANS_GROUP_RANK))
                .params(param)
                .isMultipart(true)
                .execute(new JsonCallback<HnFansGroupRankModel>() {
                    @Override
                    public void onRequestSuccess(HnFansGroupRankModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(FansGroupRank, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(FansGroupRank, errCode, msg);
                        }
                    }
                });
    }

    /**
     * 粉丝团签到
     * @param isSign true:签到  false:补签
     */
    public void signFansGroup(String to_user_id,boolean isSign){
        if (listener != null) listener.requesting();
        OkGo.<HnFansGroupSignModel>post(NetConstant.setHttpUrl(HnUrl.FANS_GROUP_SIGN))
                .params("to_user_id",to_user_id)
                .params("pay_flg",isSign ? "N" : "Y")
                .isMultipart(true)
                .execute(new JsonCallback<HnFansGroupSignModel>() {
                    @Override
                    public void onRequestSuccess(HnFansGroupSignModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(FansGroupSign, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(FansGroupSign, errCode, msg);
                        }
                    }
                });
    }

    public void getMyFansGroupLevel(String to_user_id){
        if (listener != null) listener.requesting();
        OkGo.<HnFansGroupUserLevelModel>post(NetConstant.setHttpUrl(HnUrl.FANSGROUP_USER_LEVEL))
                .params("user_ids",to_user_id)
                .isMultipart(true)
                .execute(new JsonCallback<HnFansGroupUserLevelModel>() {
                    @Override
                    public void onRequestSuccess(HnFansGroupUserLevelModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(FansGroupMyLevel, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(FansGroupMyLevel, errCode, msg);
                        }
                    }
                });
    }

}
