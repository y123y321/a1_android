package com.yuyin.live.biz;

import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.config.HnUrl;
import com.hn.library.config.NetConstant;
import com.hn.library.okgocallback.JsonCallback;
import com.lzy.okgo.OkGo;
import com.reslibrarytwo.model.BaseResponseModel;
import com.yuyin.live.live.bean.topic.HnRoomTopicCategoryModel;
import com.yuyin.live.live.bean.topic.HnRoomTopicModel;

public class HnRoomTopicBiz {


    /**
     * 获取房间话题分类
     */
    public void getRoomTopicCategory(BaseRequestStateListener listener){
        OkGo.<HnRoomTopicCategoryModel>post(NetConstant.setHttpUrl(HnUrl.ROOM_TOPIC_CATEGORY))
                .isMultipart(true)
                .execute(new JsonCallback<HnRoomTopicCategoryModel>() {
                    @Override
                    public void onRequestSuccess(HnRoomTopicCategoryModel model, String response) {
                        if (listener != null){
                            listener.requestSuccess("",response,model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int code, String msg) {
                        if (listener != null){
                            listener.requestFail("",code,msg);
                        }
                    }
                });
    }

    /**
     * 获取房间话题列表
     */
    public void getRoomTopicList(String room_id,String category_id,BaseRequestStateListener listener){
        OkGo.<HnRoomTopicModel>post(NetConstant.setHttpUrl(HnUrl.ROOM_TOPIC_LIST))
                .params("room_id",room_id)
                .params("category_id",category_id)
                .isMultipart(true)
                .execute(new JsonCallback<HnRoomTopicModel>() {
                    @Override
                    public void onRequestSuccess(HnRoomTopicModel model, String response) {
                        if (listener != null){
                            listener.requestSuccess("",response,model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int code, String msg) {
                        if (listener != null){
                            listener.requestFail("",code,msg);
                        }
                    }
                });
    }

    /**
     * 勾选房间话题
     */
    public void getRoomTopicSelect(String room_id,String room_topic_id,BaseRequestStateListener listener){
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.ROOM_TOPIC_SELECT))
                .params("room_id",room_id)
                .params("room_topic_id",room_topic_id)
                .isMultipart(true)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (listener != null){
                            listener.requestSuccess("",response,model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int code, String msg) {
                        if (listener != null){
                            listener.requestFail("",code,msg);
                        }
                    }
                });
    }

    /**
     * 切换下一个房间话题
     */
    public void nextRoomTopic(String room_id,BaseRequestStateListener listener){
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.ROOM_TOPIC_NEXT))
                .params("room_id",room_id)
                .isMultipart(true)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (listener != null){
                            listener.requestSuccess("",response,model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int code, String msg) {
                        if (listener != null){
                            listener.requestFail("",code,msg);
                        }
                    }
                });
    }

    /**
     * 关闭房间话题
     */
    public void closeRoomTopic(String room_id,BaseRequestStateListener listener){
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.ROOM_TOPIC_CLOSE))
                .params("room_id",room_id)
                .isMultipart(true)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (listener != null){
                            listener.requestSuccess("",response,model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int code, String msg) {
                        if (listener != null){
                            listener.requestFail("",code,msg);
                        }
                    }
                });
    }
}
