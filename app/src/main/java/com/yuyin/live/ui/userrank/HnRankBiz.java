package com.yuyin.live.ui.userrank;

import android.text.TextUtils;

import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.config.HnUrl;
import com.hn.library.config.NetConstant;
import com.hn.library.okgocallback.HnHashMap;
import com.hn.library.okgocallback.JsonCallback;
import com.lzy.okgo.OkGo;
import com.reslibrarytwo.model.HnGuardRankModel;
import com.reslibrarytwo.model.HnPartyPkRankRoomModel;
import com.reslibrarytwo.model.HnRankHotModel;
import com.reslibrarytwo.model.HnRankModel;
import com.reslibrarytwo.model.HnRankPartyOrLiveModel;
import com.reslibrarytwo.model.HnRankPkWeekModel;
import com.reslibrarytwo.model.HnRoomRankGuardModel;
import com.reslibrarytwo.model.HnRoomRankLoveModel;
import com.reslibrarytwo.model.HnLuckRankModel;

/**
 * 首页接口类
 */

public class HnRankBiz {
    public final static String RANK_MODEL_DAY = "day";
    public final static String RANK_MODEL_YESTER = "yesterday";
    public final static String RANK_MODEL_WEEK = "week";
    public final static String RANK_MODEL_LASKWEEK = "lastweek";
    public final static String RANK_MODEL_MONTH = "month";
    public final static String RANK_MODEL_ALL = "all";

    public final static String RANK_HOUR = "hour_list";//小时榜
    public final static String RANK_DAILY = "daily_list";//日榜
    public final static String RANK_WEEKLY = "weekly_list";//周榜


    public final static String RankData = "RankData";//首页
    public final static String RankPartyOrLiveData = "RankPartyOrLiveData";//首页
    public final static String RankPartyLastData = "RankPartyLastData";//首页
    public final static String RankUserHome = "RankUserHome";//首页
    public final static String RankGuardData = "RankGuardData";//守护帮
    public final static String RankLuckData = "RankLuckData";//幸运榜
    public final static String RankHot = "RankHot";//热度榜
    public final static String ROOMPKING = "RoomPking";//正在PK的房间
    public final static String ROOMPKWEEK = "RoomPkWeek";//pk周榜


    private BaseActivity context;
    private BaseRequestStateListener listener;

    public HnRankBiz(BaseActivity context) {
        this.context = context;
    }

    public void setListener(BaseRequestStateListener listener) {
        this.listener = listener;
    }

    /**
     * 获取用户列表
     * 'day(日榜)', 'week(周榜)', 'all(总榜)'
     */
    public void getRankData(String roomId, boolean isRick, String type) {
        HnHashMap param = new HnHashMap();
        if (!TextUtils.isEmpty(roomId))
            param.put("room_id", roomId);
        param.put("category", type);
        OkGo.<HnRankModel>post(NetConstant.setHttpUrl(isRick ? HnUrl.LIVE_RANK_RICH : HnUrl.LIVE_RANK_CHARM))
                .params(param)
                .isMultipart(true)
                .execute(new JsonCallback<HnRankModel>() {
                    @Override
                    public void onRequestSuccess(HnRankModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(RankData, null, model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(RankData, errCode, msg);
                        }
                    }
                });
    }

    public void getRankLoveData(String roomId) {
        getRankLoveData(roomId, "0", "lv2", 1, 20);
    }

    /**
     * 获取爱榜数据。
     *
     * @param roomId   房间 ID，玩柚总榜传 0
     * @param day      0 表示今日，1 表示昨日
     * @param level    喜爱/真爱/挚爱榜等级（lv1/lv2/lv3）
     */
    public void getRankLoveData(String roomId, String day, String level) {
        getRankLoveData(roomId, day, level, 1, 20);
    }

    /**
     * 获取分页爱榜数据。
     *
     * @param page     页码，从 1 开始
     * @param pagesize 每页数量
     */
    public void getRankLoveData(String roomId, String day, String level, int page, int pagesize) {
        HnHashMap map=new HnHashMap();
        map.put("room_id", roomId);
        if (!TextUtils.isEmpty(day)) {
            map.put("day", day);
        }
        if (!TextUtils.isEmpty(level)) {
            map.put("level", level);
        }
        map.put("page", String.valueOf(page));
        map.put("pagesize", String.valueOf(pagesize));
        OkGo.<HnRoomRankLoveModel>post(NetConstant.setHttpUrl(HnUrl.LIVE_RANK_LOVE))
                .params(map)
                .isMultipart(true)
                .execute(new JsonCallback<HnRoomRankLoveModel>() {
                    @Override
                    public void onRequestSuccess(HnRoomRankLoveModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(RankData, null, model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(RankData, errCode, msg);
                        }
                    }
                });
    }
    public void getRankGuardData(String roomId) {
        OkGo.<HnRoomRankGuardModel>post(NetConstant.setHttpUrl(HnUrl.LIVE_RANK_GUARD))
                .params("room_id", roomId)
                .isMultipart(true)
                .execute(new JsonCallback<HnRoomRankGuardModel>() {
                    @Override
                    public void onRequestSuccess(HnRoomRankGuardModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(RankData, null, model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(RankData, errCode, msg);
                        }
                    }
                });
    }

    /**
     * 获取幸运榜数据。
     *
     * @param roomId 房间 ID，玩柚总榜传 0
     * @param day    0 表示今日，1 表示昨日
     */
    public void getRankLuckData(String roomId, String day) {
        getRankLuckData(roomId, day, 1, 20);
    }

    /**
     * 获取分页幸运榜数据。
     *
     * @param page     页码，从 1 开始
     * @param pagesize 每页数量
     */
    public void getRankLuckData(String roomId, String day, int page, int pagesize) {
        HnHashMap map = new HnHashMap();
        map.put("room_id", TextUtils.isEmpty(roomId) ? "0" : roomId);
        map.put("day", TextUtils.isEmpty(day) ? "0" : day);
        map.put("page", String.valueOf(page));
        map.put("pagesize", String.valueOf(pagesize));
        OkGo.<HnLuckRankModel>post(NetConstant.setHttpUrl(HnUrl.LIVE_RANK_LUCK))
                .params(map)
                .isMultipart(true)
                .execute(new JsonCallback<HnLuckRankModel>() {
                    @Override
                    public void onRequestSuccess(HnLuckRankModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(RankLuckData, null, model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(RankLuckData, errCode, msg);
                        }
                    }
                });
    }

    /**
     * 守护榜
     */
    public void getGuardRankData(String roomId, String guard_user_id, int page) {
        HnHashMap param = new HnHashMap();
        param.put("room_id", roomId);
        param.put("guard_user_id", guard_user_id);
        param.put("page", page + "");
        param.put("pagesize", "20");
        OkGo.<HnGuardRankModel>post(NetConstant.setHttpUrl(HnUrl.LIVE_ROOM_RADIOGUARD))
                .params(param)
                .isMultipart(true)
                .execute(new JsonCallback<HnGuardRankModel>() {
                    @Override
                    public void onRequestSuccess(HnGuardRankModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(RankGuardData, null, model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(RankGuardData, errCode, msg);
                        }
                    }
                });
    }

    public void getRankData(String to_user_id) {
        HnHashMap param = new HnHashMap();
        param.put("to_user_id", to_user_id);
        OkGo.<HnRankModel>post(NetConstant.setHttpUrl(HnUrl.LIVE_RANK_USERCOIN))
                .params(param)
                .isMultipart(true)
                .execute(new JsonCallback<HnRankModel>() {
                    @Override
                    public void onRequestSuccess(HnRankModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(RankUserHome, null, model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(RankUserHome, errCode, msg);
                        }
                    }
                });
    }

    /**
     * 玩柚  、直播绑
     */
    public void getRankPartyOrLiveData(String type, int page) {
        OkGo.<HnRankPartyOrLiveModel>post(NetConstant.setHttpUrl(HnUrl.LIVE_RANK_LIVERANKINGLIST))
                .params("type", type)
                .params("page", page)
                .params("pagesize", "20")
                .isMultipart(true)
                .execute(new JsonCallback<HnRankPartyOrLiveModel>() {
                    @Override
                    public void onRequestSuccess(HnRankPartyOrLiveModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(RankPartyOrLiveData, null, model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(RankPartyOrLiveData, errCode, msg);
                        }
                    }
                });
    }

    /**
     * 玩柚榜
     */
    public void getRankPartyData(int page, String type) {
        OkGo.<HnRankPartyOrLiveModel>post(NetConstant.setHttpUrl(HnUrl.LIVE_RANK_PARTYRANKINGLIST))
                .params("type", type)
                .params("page", page)
                .params("pagesize", "20")
                .isMultipart(true)
                .execute(new JsonCallback<HnRankPartyOrLiveModel>() {
                    @Override
                    public void onRequestSuccess(HnRankPartyOrLiveModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(RankPartyLastData, null, model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(RankPartyLastData, errCode, msg);
                        }
                    }
                });
    }

    /**
     * 往期榜单
     */
    public void getLastRankPartyData(int page) {
        OkGo.<HnRankPartyOrLiveModel>post(NetConstant.setHttpUrl(HnUrl.LIVE_RANK_PARTYRANKINGLIST))
                .params("type", RANK_HOUR)
                .params("last_hour", "1")
                .params("page", page)
                .params("pagesize", "20")
                .isMultipart(true)
                .execute(new JsonCallback<HnRankPartyOrLiveModel>() {
                    @Override
                    public void onRequestSuccess(HnRankPartyOrLiveModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(RankPartyLastData, null, model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(RankPartyLastData, errCode, msg);
                        }
                    }
                });
    }

    //热度榜
    public void getHotRank() {
        OkGo.<HnRankHotModel>post(NetConstant.setHttpUrl(HnUrl.LIVE_RANK_ROOMHOT))
                .params("room_id", "-1")
                .isMultipart(true)
                .execute(new JsonCallback<HnRankHotModel>() {
                    @Override
                    public void onRequestSuccess(HnRankHotModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(RankHot, null, model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(RankHot, errCode, msg);
                        }
                    }
                });
    }

    //获取正在pk的房间
    public void getPkingRoom() {
        OkGo.<HnPartyPkRankRoomModel>post(NetConstant.setHttpUrl(HnUrl.ROOM_PK_ING))
                .isMultipart(true)
                .execute(new JsonCallback<HnPartyPkRankRoomModel>() {
                    @Override
                    public void onRequestSuccess(HnPartyPkRankRoomModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(ROOMPKING, null, model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(ROOMPKING, errCode, msg);
                        }
                    }
                });
    }

    //pk周榜
    public void getPkWeekRankData(int page) {
        OkGo.<HnRankPkWeekModel>post(NetConstant.setHttpUrl(HnUrl.RANK_PK_WEEK))
                .params("page", page)
                .params("pagesize", "20")
                .isMultipart(true)
                .execute(new JsonCallback<HnRankPkWeekModel>() {
                    @Override
                    public void onRequestSuccess(HnRankPkWeekModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(ROOMPKWEEK, null, model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(ROOMPKWEEK, errCode, msg);
                        }
                    }
                });
    }
}
