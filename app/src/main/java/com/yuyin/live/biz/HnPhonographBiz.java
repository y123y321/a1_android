package com.yuyin.live.biz;

import android.app.Activity;
import android.util.Log;

import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.config.HnUrl;
import com.hn.library.config.NetConstant;
import com.hn.library.okgocallback.HnHashMap;
import com.hn.library.okgocallback.JsonCallback;
import com.lzy.okgo.OkGo;
import com.reslibrarytwo.model.HnPhonographModel;
import com.reslibrarytwo.model.HnUpdatePhonographModel;
import com.reslibrarytwo.model.HnUserPhonographModel;
import com.yuyin.live.floatingview.IFloatingView;

/**
 * 留声机接口类
 */
public class HnPhonographBiz {
    //用户留声机
    public static final String USER_PHONOGRAPH = "USER_PHONOGRAPH";
    //更新留声机
    public static final String UPDATE_PHONOGRAPH = "UPDATE_PHONOGRAPH";
    //获取留声机数据（首页调用）
    public static final String GET_PHONOGRAPH_DATA = "GET_PHONOGRAPH_DATA";
    //删除留声机数据
    public static final String DELETE_PHONOGRAPH_DATA = "DELETE_PHONOGRAPH_DATA";

    protected BaseRequestStateListener listener;

    public void setListener(BaseRequestStateListener listener) {
        this.listener = listener;
    }


    private Activity context;

    public HnPhonographBiz() {
    }

    public HnPhonographBiz(Activity context) {
        this.context = context;
    }

    /**
     * 获取用户留声机
     */
    public void userPhonograph() {
        OkGo.<HnUserPhonographModel>post(NetConstant.setHttpUrl(HnUrl.USER_PHONOGRAPH)).execute(new JsonCallback<HnUserPhonographModel>() {
            @Override
            public void onRequestSuccess(HnUserPhonographModel model, String response) {
                if (listener != null) {
                    listener.requestSuccess(USER_PHONOGRAPH, "", model);
                }
            }

            @Override
            public void onRequestFailure(int code, String msg) {
                if (listener != null) {
                    listener.requestFail(USER_PHONOGRAPH, code, msg);
                }
            }
        });
    }

    /**
     * 更新留声机内容
     *
     * @param text     标签文本
     * @param voiceUrl 语音链接
     * @param duration 语音时长
     */
    public void updatePhonograph(String text, String voiceUrl, String duration) {
        HnHashMap param = new HnHashMap();
        param.put("text", text);
        param.put("voice_url", voiceUrl);
        param.put("duration", duration);
        OkGo.<HnUpdatePhonographModel>post(NetConstant.setHttpUrl(HnUrl.UPDATE_PHONOGRAPH))
                .params(param)
                .isMultipart(true)
                .execute(new JsonCallback<HnUpdatePhonographModel>() {
                    @Override
                    public void onRequestSuccess(HnUpdatePhonographModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(UPDATE_PHONOGRAPH, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int code, String msg) {
                        if (listener != null) {
                            listener.requestFail(UPDATE_PHONOGRAPH, code, msg);
                        }
                    }
                });
    }

    /**
     * 删除留声机
     */
    public void deletePhonograph() {
        OkGo.<HnUserPhonographModel>post(NetConstant.setHttpUrl(HnUrl.DELETE_PHONOGRAPH)).execute(new JsonCallback<HnUserPhonographModel>() {
            @Override
            public void onRequestSuccess(HnUserPhonographModel model, String response) {
                if (listener != null) {
                    listener.requestSuccess(DELETE_PHONOGRAPH_DATA, "", null);
                }
            }

            @Override
            public void onRequestFailure(int code, String msg) {
                if (listener != null) {
                    listener.requestFail(DELETE_PHONOGRAPH_DATA, code, msg);
                }
            }
        });
    }

    /**
     * 获取留声机数据
     */
    public void phonograph(BaseRequestStateListener ll) {
//        HnPhonographModel model = new HnPhonographModel();
//        HnPhonographModel.DBean dBean = new HnPhonographModel.DBean();
//        dBean.setUser_id("753");
//        dBean.setUser_number("66761548");
//        dBean.setUser_nickname("吐鲁番的老相\uD83E\uDD8A");
//        dBean.setUser_avatar("https://thirdwx.qlogo.cn/mmopen/vi_32/micXy8gmrcvhxxh1PAuL4M5sicPNqKn7ib9aKleNdaiaBUBbBZQbicKTJQ9hrPLjTKPFrU7E4rw3PeOZoicJfA2KgenA/132");
//        dBean.setUser_gender("female");
//        dBean.setPhonograph_text("啦咯啦咯啦咯啦咯啦咯啦啦啦啦啦啦啦图聚聚JJ啦啦啦啦啦啦啦啦JJKKK图兔兔图图JJ太累了太累了");
//        dBean.setPhonograph_voice_url("https://tiantong-1259630769.file.myqcloud.com/voice/2021/12/23/1640231032395.mp3");
//        dBean.setPhonograph_duration("15");
//        model.setD(dBean);
//        if (ll != null) {
//            ll.requestSuccess(GET_PHONOGRAPH_DATA, "", model);
//            return;
//        }
        OkGo.<HnPhonographModel>post(NetConstant.setHttpUrl(HnUrl.GET_PHONOGRAPH_DATA)).execute(new JsonCallback<HnPhonographModel>() {
            @Override
            public void onRequestSuccess(HnPhonographModel model, String response) {
                if (ll != null) {
                    ll.requestSuccess(GET_PHONOGRAPH_DATA, "", model);
                }
            }

            @Override
            public void onRequestFailure(int code, String msg) {
                if (ll != null) {
                    ll.requestFail(GET_PHONOGRAPH_DATA, code, msg);
                }
            }
        });
    }
}
