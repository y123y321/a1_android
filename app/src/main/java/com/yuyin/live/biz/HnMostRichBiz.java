package com.yuyin.live.biz;

import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.config.HnUrl;
import com.hn.library.config.NetConstant;
import com.hn.library.okgocallback.JsonCallback;
import com.lzy.okgo.OkGo;
import com.yuyin.live.ui.chat.model.HnMostRichModel;

public class HnMostRichBiz {

    public final static String Constant_Most_Rich = "max";//最好榜
    public final static String Constant_Most_New = "latest";//最新帮
    public final static String Constant_First_Max = "first_max";
    public final static String Constant_Latest_Max = "latest_max";

    public final String Most_Rich_List = "Most_Rich_List";
    public final String Most_Rich = "Most_Rich";

    private BaseRequestStateListener listener;

    public void setListener(BaseRequestStateListener listener) {
        this.listener = listener;
    }

    public void getMostRichList(int page,String type) {
        OkGo.<HnMostRichModel>post(NetConstant.setHttpUrl(HnUrl.MOST_RICH_LIST))
                .params("type",type)
                .params("page", page)
                .params("pagesize", "20")
                .isMultipart(true)
                .execute(new JsonCallback<HnMostRichModel>() {
                    @Override
                    public void onRequestSuccess(HnMostRichModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(Most_Rich_List, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(Most_Rich_List, errCode, msg);
                        }
                    }
                });
    }

    public void getMostRich(BaseRequestStateListener l) {
        OkGo.<HnMostRichModel>post(NetConstant.setHttpUrl(HnUrl.MOST_RICH_LIST))
                .params("type",Constant_Most_Rich)
                .params("page", 1)
                .params("pagesize", "1")
                .isMultipart(true)
                .execute(new JsonCallback<HnMostRichModel>() {
                    @Override
                    public void onRequestSuccess(HnMostRichModel model, String response) {
                        if (l != null) {
                            l.requestSuccess(Most_Rich, null, model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (l != null) {
                            l.requestFail(Most_Rich, errCode, msg);
                        }
                    }
                });
    }

    public void getFirstRich(BaseRequestStateListener l) {
        OkGo.<HnMostRichModel>post(NetConstant.setHttpUrl(HnUrl.MOST_RICH_LIST))
                .params("type",Constant_Latest_Max)
                .params("page", 1)
                .params("pagesize", "1")
                .isMultipart(true)
                .execute(new JsonCallback<HnMostRichModel>() {
                    @Override
                    public void onRequestSuccess(HnMostRichModel model, String response) {
                        if (l != null) {
                            l.requestSuccess(Most_Rich, null, model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (l != null) {
                            l.requestFail(Most_Rich, errCode, msg);
                        }
                    }
                });
    }

    public void getLastRich(BaseRequestStateListener l) {
        OkGo.<HnMostRichModel>post(NetConstant.setHttpUrl(HnUrl.MOST_RICH_LIST))
                .params("type",Constant_First_Max)
                .params("page", 1)
                .params("pagesize", "1")
                .isMultipart(true)
                .execute(new JsonCallback<HnMostRichModel>() {
                    @Override
                    public void onRequestSuccess(HnMostRichModel model, String response) {
                        if (l != null) {
                            l.requestSuccess(Most_Rich, null, model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (l != null) {
                            l.requestFail(Most_Rich, errCode, msg);
                        }
                    }
                });
    }
}
