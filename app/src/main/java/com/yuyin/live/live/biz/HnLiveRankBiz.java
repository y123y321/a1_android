package com.yuyin.live.live.biz;

import android.app.Activity;
import android.text.TextUtils;

import com.google.gson.Gson;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.config.HnUrl;
import com.hn.library.config.NetConstant;
import com.hn.library.okgocallback.HnHashMap;
import com.hn.library.okgocallback.JsonCallback;
import com.hn.library.utils.HnLogUtils;
import com.lzy.okgo.OkGo;
import com.reslibrarytwo.model.HnLiveAnchorRankModel;
import com.reslibrarytwo.model.HnRankModel;

/**
 * 首页接口类
 */

public class HnLiveRankBiz {

    public static final String LIVE_RANK_DAY = "day";
    public static final String LIVE_RANK_WEEK = "week";
    public static final String LIVE_RANK_MONTH = "all";

    public final String LiveRoomRank = "LiveRoomRank";//房间设置的信息



    private Activity context;
    private BaseRequestStateListener listener;

    public HnLiveRankBiz(Activity context) {
        this.context = context;
    }

    public void setListener(BaseRequestStateListener listener) {
        this.listener = listener;
    }

    /**
     * 获取直播间内贡献榜
     */
    public void getLiveRoomRankList(String room_id,String category) {
        HnHashMap param = new HnHashMap();
        if (!TextUtils.isEmpty(room_id)){
            param.put("room_id", room_id);
        }
        param.put("category", category);
        OkGo.<HnRankModel>post(NetConstant.setHttpUrl(HnUrl.LIVE_RANK_RICH))
                .params(param)
                .isMultipart(true)
                .execute(new JsonCallback<HnRankModel>() {
                    @Override
                    public void onRequestSuccess(HnRankModel model, String response) {
                        if (model != null){
                            String s = new Gson().toJson(model);
                            HnLogUtils.e(s);
                        }
                        if (listener != null) {
                            listener.requestSuccess(LiveRoomRank, null, model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(LiveRoomRank, errCode, msg);
                        }
                    }
                });
    }


    public static final String THIS_WEEK = "this_week";
    public static final String LAST_WEEK = "last_week";
    public static final String THIS_MONTH = "this_month";
    public static final String LAST_MONTH = "last_month";
    public final String LiveAnchorRank = "LiveAnchorRank";
    /**
     * 主播榜单
     * this_week=本周榜，last_week=上周榜，this_month=本月榜，last_month=上月榜
     */
    public void getAnchorRankList(String type) {
        OkGo.<HnLiveAnchorRankModel>post(NetConstant.setHttpUrl(HnUrl.LIVE_ROOM_ANCHOR_RANK))
                .params("type",type)
                .isMultipart(true)
                .execute(new JsonCallback<HnLiveAnchorRankModel>() {
                    @Override
                    public void onRequestSuccess(HnLiveAnchorRankModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(LiveAnchorRank, null, model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(LiveAnchorRank, errCode, msg);
                        }
                    }
                });
    }

}
