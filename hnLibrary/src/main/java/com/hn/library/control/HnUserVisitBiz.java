package com.hn.library.control;

import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.config.HnUrl;
import com.hn.library.config.NetConstant;
import com.hn.library.okgocallback.HnHashMap;
import com.hn.library.okgocallback.JsonCallback;
import com.lzy.okgo.OkGo;
import com.reslibrarytwo.model.BaseResponseModel;
import com.reslibrarytwo.model.HnIntegralDetailModel;
import com.reslibrarytwo.model.HnSignAddModel;
import com.reslibrarytwo.model.HnSignDetailModel;
import com.reslibrarytwo.model.HnTaskDetailModel;
import com.reslibrarytwo.model.HnTaskGetRewardModel;

/**
 * 声音接口类
 */

public class HnUserVisitBiz {

    public static final String TYPE_HOME_PAGE = "user_visit_homepage";//偷看主页
    public static final String TYPE_PRIVATE_CHAT = "user_visit_private_chat";//查看对话
    public static final String TYPE_VOICE = "user_visit_listen_voice";//偷听语音

    public synchronized static void userVisit(String to_user_id,String type) {
        HnHashMap params = new HnHashMap();
        params.put("to_user_id",to_user_id);
        params.put("type",type);
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.V3_USER_VISIT_CENSUS))
                .params(params)
                .isMultipart(true)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) { }
                    @Override
                    public void onRequestFailure(int errCode, String msg) { }
                });
    }
}
