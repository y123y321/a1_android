package com.yuyin.live.biz;

import android.text.TextUtils;

import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.config.HnUrl;
import com.hn.library.config.NetConstant;
import com.hn.library.okgocallback.HnHashMap;
import com.hn.library.okgocallback.JsonCallback;
import com.lzy.okgo.OkGo;
import com.reslibrarytwo.model.BaseResponseModel;
import com.reslibrarytwo.model.HnBillDetailModel;
import com.reslibrarytwo.model.HnConfessionWallCommDetailModel;
import com.reslibrarytwo.model.HnConfessionWallCommentModel;
import com.reslibrarytwo.model.HnConfessionWallDetailModel;
import com.reslibrarytwo.model.HnConfessionWallRankModel;
import com.reslibrarytwo.model.HnDotEaringLogModel;
import com.reslibrarytwo.model.HnExchangeCoinLogModel;
import com.reslibrarytwo.model.HnExchangeListModel;
import com.reslibrarytwo.model.HnStringModel;
import com.reslibrarytwo.model.HnWallAddCommModel;
import com.reslibrarytwo.model.HnWallModel;
import com.reslibrarytwo.model.HnWithDrawLogModel;
import com.reslibrarytwo.model.HnWithdrawServiceChargeModel;

/**
 * 首页接口类
 */

public class HnWallBiz {
    //'hot(最热)', 'new(最新)', 'my_send(我送出的)', 'my_get(我收到的)'
    public static final String Wall_Hot = "hot";
    public static final String Wall_New = "new";
    public static final String Wall_MySend = "my_send";
    public static final String Wall_MyGet = "my_get";

    public final String WallData = "WallData";
    public final String WallDetail = "WallDetail";
    public final String WallLike = "WallLike";
    public final String WallCommData = "WallCommData";
    public final String WallCommDelete = "WallCommDelete";
    public final String WallCommAdd = "WallCommAdd";
    public final String WallReport = "WallReport";
    public final String WallRank = "WallRank";
    public final String WallCommDetail = "WallCommDetail";
    public final String WallDataMostHot = "WallDataMostHot";

    private BaseActivity context;
    private BaseRequestStateListener listener;

    public HnWallBiz(BaseActivity context) {
        this.context = context;
    }

    public void setListener(BaseRequestStateListener listener) {
        this.listener = listener;
    }


    public void getWallData(int page, String type) {
        OkGo.<HnWallModel>post(NetConstant.setHttpUrl(HnUrl.USER_LOVE_WALL_LIST))
                .params("location", type)
                .params("page", page)
                .params("pagesize", 20)
                .execute(new JsonCallback<HnWallModel>() {
                    @Override
                    public void onRequestSuccess(HnWallModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(WallData, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(WallData, errCode, msg);
                        }
                    }
                });
    }

    public void getWallDataMostHot() {
        OkGo.<HnWallModel>post(NetConstant.setHttpUrl(HnUrl.USER_LOVE_WALL_LIST))
                .params("location", Wall_Hot)
                .params("page", 1)
                .params("pagesize", 1)
                .execute(new JsonCallback<HnWallModel>() {
                    @Override
                    public void onRequestSuccess(HnWallModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(WallDataMostHot, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(WallDataMostHot, errCode, msg);
                        }
                    }
                });
    }

    public void getWallDetail(String id,boolean refresh) {
        OkGo.<HnConfessionWallDetailModel>post(NetConstant.setHttpUrl(HnUrl.USER_LOVE_WALL_DETAIL))
                .params("love_wall_id", id)
                .execute(new JsonCallback<HnConfessionWallDetailModel>() {
                    @Override
                    public void onRequestSuccess(HnConfessionWallDetailModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(WallDetail, refresh?"Y":"N", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(WallDetail, errCode, msg);
                        }
                    }
                });
    }

    public void getWallLike(String id, String type, int pos) {
        //'Y(添加)', 'N(取消)'
        OkGo.<HnStringModel>post(NetConstant.setHttpUrl(HnUrl.USER_LOVE_WALL_LIKE))
                .params("love_wall_id", id)
                .params("add_flg", "Y".equals(type) ? "N" : "Y")
                .execute(new JsonCallback<HnStringModel>() {
                    @Override
                    public void onRequestSuccess(HnStringModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(WallLike, pos + "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(WallLike, errCode, msg);
                        }
                    }
                });
    }

    public void getWallComment(String id, String commId, int page) {
        //'Y(添加)', 'N(取消)'
        OkGo.<HnConfessionWallCommentModel>post(NetConstant.setHttpUrl(HnUrl.USER_LOVE_WALL_REPLY_LIST))
                .params("love_wall_id", id)
                .params("love_wall_reply_id", commId)
                .params("page", page + "")
                .params("pagesize", "20")
                .execute(new JsonCallback<HnConfessionWallCommentModel>() {
                    @Override
                    public void onRequestSuccess(HnConfessionWallCommentModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(WallCommData, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(WallCommData, errCode, msg);
                        }
                    }
                });
    }

    public void deleteComm(String commId, int pos) {
        OkGo.<HnStringModel>post(NetConstant.setHttpUrl(HnUrl.USER_LOVE_WALL_DELETEREPLY))
                .params("love_wall_reply_id", commId)
                .execute(new JsonCallback<HnStringModel>() {
                    @Override
                    public void onRequestSuccess(HnStringModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(WallCommDelete, pos + "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(WallCommDelete, errCode, msg);
                        }
                    }
                });
    }

    public void addComm(String commId,  String content, String love_wall_id, String at_user_id) {
        HnHashMap map = new HnHashMap();
        map.put("content", content);
        map.put("love_wall_id", love_wall_id);
        map.put("love_wall_reply_id", commId);
        if (!TextUtils.isEmpty(at_user_id))
            map.put("at_user_id", at_user_id);
        OkGo.<HnWallAddCommModel>post(NetConstant.setHttpUrl(HnUrl.USER_LOVE_WALL_ADDREPLY))
                .params(map)
                .execute(new JsonCallback<HnWallAddCommModel>() {
                    @Override
                    public void onRequestSuccess(HnWallAddCommModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(WallCommAdd,   commId, model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(WallCommAdd, errCode, msg);
                        }
                    }
                });
    }
    public void report(String content, String love_wall_id) {
        HnHashMap map = new HnHashMap();
        map.put("content", content);
        map.put("love_wall_id", love_wall_id);
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.USER_LOVE_WALL_REPORT))
                .params(map)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(WallReport,   "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(WallReport, errCode, msg);
                        }
                    }
                });
    }
    public void getRank() {
        OkGo.<HnConfessionWallRankModel>post(NetConstant.setHttpUrl(HnUrl.USER_LOVE_WALL_RANK))
                .execute(new JsonCallback<HnConfessionWallRankModel>() {
                    @Override
                    public void onRequestSuccess(HnConfessionWallRankModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(WallRank,   "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(WallRank, errCode, msg);
                        }
                    }
                });
    }
    public void getCommDetail(String commId) {
        OkGo.<HnConfessionWallCommDetailModel>post(NetConstant.setHttpUrl(HnUrl.USER_LOVE_WALL_REPLYDETAILS))
                .params("love_wall_reply_id",commId)
                .isMultipart(true)
                .execute(new JsonCallback<HnConfessionWallCommDetailModel>() {
                    @Override
                    public void onRequestSuccess(HnConfessionWallCommDetailModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(WallCommDetail,   "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(WallCommDetail, errCode, msg);
                        }
                    }
                });
    }


}
