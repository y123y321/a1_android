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
import com.reslibrarytwo.model.HnHomeVoiceRecommendModel;
import com.reslibrarytwo.model.HnIntegralDetailModel;
import com.reslibrarytwo.model.HnRecomdVoiceLikeModel;
import com.reslibrarytwo.model.HnSignAddModel;
import com.reslibrarytwo.model.HnSignDetailModel;
import com.reslibrarytwo.model.HnTaskDetailModel;
import com.reslibrarytwo.model.HnTaskGetRewardModel;
import com.reslibrarytwo.model.HnVoiceRecodContentModel;

/**
 * 声音接口类
 */

public class HnSignBiz {
    public final String SignDetail = "SignDetail";
    public final String SignAdd = "SignAdd";
    public final String TaskDetail = "TaskDetail";
    public final String TaskGetReward = "TaskGetReward";
    public final String IntegralDetail = "IntegralDetail";
    public final String PointExchange = "PointExchange";


    private BaseActivity context;
    private BaseRequestStateListener listener;

    public HnSignBiz(BaseActivity context) {
        this.context = context;
    }

    public void setListener(BaseRequestStateListener listener) {
        this.listener = listener;
    }

    /**
     * 签到详情
     */
    public void getSignDetail() {

        if (listener != null) listener.requesting();
        OkGo.<HnSignDetailModel>post(NetConstant.setHttpUrl(HnUrl.USER_TASK_SIGNINDETAIL))
                .execute(new JsonCallback<HnSignDetailModel>() {
                    @Override
                    public void onRequestSuccess(HnSignDetailModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(SignDetail, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(SignDetail, errCode, msg);
                        }
                    }
                });
    }

    /**
     * 签到
     */
    public void addSign() {
        if (listener != null) listener.requesting();
        OkGo.<HnSignAddModel>post(NetConstant.setHttpUrl(HnUrl.USER_TASK_SIGNINADD))
                .execute(new JsonCallback<HnSignAddModel>() {
                    @Override
                    public void onRequestSuccess(HnSignAddModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(SignAdd, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(SignAdd, errCode, msg);
                        }
                    }
                });
    }

    /**
     * 任务中心
     */
    public void getTaskDetail() {
        if (listener != null) listener.requesting();
        OkGo.<HnTaskDetailModel>post(NetConstant.setHttpUrl(HnUrl.USER_TASK_INDEX))
                .execute(new JsonCallback<HnTaskDetailModel>() {
                    @Override
                    public void onRequestSuccess(HnTaskDetailModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(TaskDetail, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(TaskDetail, errCode, msg);
                        }
                    }
                });
    }

    /**
     * 领取
     *
     * @param task_id
     * @param pos
     * @param isNew
     */
    public void getTaskReward(String task_id, int pos, boolean isNew) {
        if (listener != null) listener.requesting();
        OkGo.<HnTaskGetRewardModel>post(NetConstant.setHttpUrl(HnUrl.USER_TASK_GETREWARD))
                .params("task_id", task_id)
                .isMultipart(true)
                .execute(new JsonCallback<HnTaskGetRewardModel>() {
                    @Override
                    public void onRequestSuccess(HnTaskGetRewardModel model, String response) {
                        if (listener != null) {
                            model.getD().setNewUserTask(isNew);
                            model.getD().setPos(pos);
                            listener.requestSuccess(TaskGetReward, null, model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(TaskGetReward, errCode, msg);
                        }
                    }
                });
    }

    /**
     * 领取
     */
    public void getIntegralDetail(int page) {
        OkGo.<HnIntegralDetailModel>post(NetConstant.setHttpUrl(HnUrl.USER_PROFILE_SCORELOG))
                .params("page", page)
                .params("pagesize", "20")
                .isMultipart(true)
                .execute(new JsonCallback<HnIntegralDetailModel>() {
                    @Override
                    public void onRequestSuccess(HnIntegralDetailModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(IntegralDetail, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(IntegralDetail, errCode, msg);
                        }
                    }
                });
    }


    public void pointExchange(String star_num){
        if (listener != null) {
            listener.requesting();
        }
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.ORNAMENT_SCORE_EXCHANGE_STARS))
                .params("star_num", star_num)
                .isMultipart(true)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(PointExchange, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(PointExchange, errCode, msg);
                        }
                    }
                });
    }
}
