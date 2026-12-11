package com.yuyin.live.biz;

import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.config.HnUrl;
import com.hn.library.config.NetConstant;
import com.hn.library.okgocallback.JsonCallback;
import com.lzy.okgo.OkGo;
import com.reslibrarytwo.model.HnAliMetaInfoModel;
import com.reslibrarytwo.model.HnAliResultModel;
import com.reslibrarytwo.model.HnSkillSayHiModel;

public class HnRealNameBiz {

    public HnRealNameBiz() {
    }

    public void realNameInit(BaseRequestStateListener listener, String mate_info) {
        OkGo.<HnAliMetaInfoModel>post(NetConstant.setHttpUrl(HnUrl.REAL_NAME_DIRECT_INIT))
                .params("certification_category", "ali_cloud")
                .params("mate_info", mate_info)
                .isMultipart(true)
                .execute(new JsonCallback<HnAliMetaInfoModel>() {
                    @Override
                    public void onRequestSuccess(HnAliMetaInfoModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess("", "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail("", errCode, msg);
                        }
                    }
                });
    }

    public void realNameResult(BaseRequestStateListener listener, String certify_id, String order_id) {
        OkGo.<HnAliResultModel>post(NetConstant.setHttpUrl(HnUrl.REAL_NAME_DIRECT_RESULT))
                .params("certify_id", certify_id)
                .params("order_id", order_id)
                .isMultipart(true)
                .execute(new JsonCallback<HnAliResultModel>() {
                    @Override
                    public void onRequestSuccess(HnAliResultModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess("", "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail("", errCode, msg);
                        }
                    }
                });
    }

}
