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
import com.reslibrarytwo.model.HnRecomdVoiceLikeModel;
import com.reslibrarytwo.model.HnVoiceRecodContentModel;

/**
 * 声音接口类
 */

public class HnVoiceBiz {
    public final String VoiceRecodContent = "VoiceRecodContent";
    public final String VoiceRecodPublish = "VoiceRecodPublish";
    public final String VoiceRecommend = "VoiceRecommend";
    public final String VoiceRecommendDisLike = "VoiceRecommendDisLike";
    public final String VoiceRecommendLike = "VoiceRecommendLike";


    private BaseActivity context;
    private BaseRequestStateListener listener;

    public HnVoiceBiz(BaseActivity context) {
        this.context = context;
    }

    public void setListener(BaseRequestStateListener listener) {
        this.listener = listener;
    }

    /**
     * 推荐
     */
    public void getRecommendUserVoice(String sex) {

        if (listener != null) listener.requesting();
        OkGo.<HnHomeVoiceRecommendModel>post(NetConstant.setHttpUrl(HnUrl.USER_VOICE_INDEX))
                .params("search_gender",sex)
                .isMultipart(true)
                .execute(new JsonCallback<HnHomeVoiceRecommendModel>() {
                    @Override
                    public void onRequestSuccess(HnHomeVoiceRecommendModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(VoiceRecommend, null, model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(VoiceRecommend, errCode, msg);
                        }
                    }
                });
    }

    /**
     * 不喜欢
     */
    public void disLikeVoice(String posts_id) {
        if (listener != null) listener.requesting();
        HnHashMap map = new HnHashMap();
        map.put("posts_id", posts_id);
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.USER_VOICE_DISLIKE))
                .params(map)
                .isMultipart(true)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(VoiceRecommendDisLike, null, model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(VoiceRecommendDisLike, errCode, msg);
                        }
                    }
                });
    }

    /**
     * 喜欢
     */
    public void likeVoice(String posts_id, HnHomeVoiceRecommendModel.DBean.ListBean item) {
        if (listener != null) listener.requesting();
        HnHashMap map = new HnHashMap();
        map.put("posts_id", posts_id);
        OkGo.<HnRecomdVoiceLikeModel>post(NetConstant.setHttpUrl(HnUrl.USER_VOICE_LIKE))
                .params(map)
                .isMultipart(true)
                .execute(new JsonCallback<HnRecomdVoiceLikeModel>() {
                    @Override
                    public void onRequestSuccess(HnRecomdVoiceLikeModel model, String response) {
                        if (listener != null) {
                            model.getD().setItem(item);
                            listener.requestSuccess(VoiceRecommendLike, item.getUser_id(), model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(VoiceRecommendLike, errCode, msg);
                        }
                    }
                });
    }

    /**
     * 录制内容
     */
    public void getUserRecodVoiceInfo() {
        if (listener != null) listener.requesting();
        OkGo.<HnVoiceRecodContentModel>post(NetConstant.setHttpUrl(HnUrl.USER_VOICE_ADDINFO))
                .execute(new JsonCallback<HnVoiceRecodContentModel>() {
                    @Override
                    public void onRequestSuccess(HnVoiceRecodContentModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(VoiceRecodContent, null, model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(VoiceRecodContent, errCode, msg);
                        }
                    }
                });
    }

    /**
     * 发布
     */
    public void publishUserRecodVoice(String voice_word_id, String topic_id, String voice_url, long voice_duration) {
        if (listener != null) listener.requesting();
        HnHashMap map = new HnHashMap();
        if (!TextUtils.isEmpty(voice_word_id))
            map.put("voice_word_id", voice_word_id);
        if (!TextUtils.isEmpty(topic_id))
            map.put("topic_id", topic_id);
        map.put("voice_url", voice_url);
        map.put("voice_duration", voice_duration + "");
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.USER_VOICE_ADD))
                .params(map)
                .isMultipart(true)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(VoiceRecodPublish, null, model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(VoiceRecodPublish, errCode, msg);
                        }
                    }
                });
    }


}
