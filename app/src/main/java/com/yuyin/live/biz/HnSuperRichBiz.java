package com.yuyin.live.biz;

import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.config.HnUrl;
import com.hn.library.config.NetConstant;
import com.hn.library.okgocallback.JsonCallback;
import com.lzy.okgo.OkGo;
import com.reslibrarytwo.model.HnSuperRichRankModel;

public class HnSuperRichBiz {

    public final String RichRankList = "RichRankList";

    private BaseRequestStateListener listener;

    public void setListener(BaseRequestStateListener listener) {
        this.listener = listener;
    }

    public HnSuperRichBiz() {
    }

    public final static String TYPE_NOW = "now";
    public final static String TYPE_LAST = "last";

    public void getSuperRichRankList(String type, int pageSize) {
        OkGo.<HnSuperRichRankModel>post(NetConstant.setHttpUrl(HnUrl.SUPER_RICH_RANK_LIST))
                .params("type", type)
                .params("pagesize", pageSize + "")
                .execute(new JsonCallback<HnSuperRichRankModel>() {
                    @Override
                    public void onRequestSuccess(HnSuperRichRankModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(RichRankList, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(RichRankList, errCode, msg);
                        }
                    }
                });

    }
}
