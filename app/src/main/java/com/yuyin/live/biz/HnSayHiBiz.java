package com.yuyin.live.biz;

import android.app.Activity;
import android.text.TextUtils;

import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.config.HnUrl;
import com.hn.library.config.NetConstant;
import com.hn.library.okgocallback.HnHashMap;
import com.hn.library.okgocallback.JsonCallback;
import com.lzy.okgo.OkGo;
import com.reslibrarytwo.model.BaseResponseModel;
import com.reslibrarytwo.model.HnSkillSayHiModel;

public class HnSayHiBiz {

    public final String SkillSayHiList = "SkillSayHiList";//打招呼配置列表
    public final String SkillSayHiAdd = "SkillSayHiAdd";
    public final String SkillSayHiDelete = "SkillSayHiDelete";
    public final String SkillSayHiAutoChatUp = "SkillSayHiAutoChatUp";

    private Activity context;
    private BaseRequestStateListener listener;

    public HnSayHiBiz(Activity context) {
        this.context = context;
    }

    public void setListener(BaseRequestStateListener listener) {
        this.listener = listener;
    }

    //打招呼配置列表
    public void getSkillSayHiList() {
        OkGo.<HnSkillSayHiModel>post(NetConstant.setHttpUrl(HnUrl.V3_TECHNICIAN_SAY_HI_LIST))
                .isMultipart(true)
                .execute(new JsonCallback<HnSkillSayHiModel>() {
                    @Override
                    public void onRequestSuccess(HnSkillSayHiModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(SkillSayHiList, null, model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(SkillSayHiList, errCode, msg);
                        }
                    }
                });

    }

    //打招呼 新增
    public void addSayHi(String content,boolean isWord,boolean isToBoy,String duration) {
        HnHashMap param = new HnHashMap();
        param.put("action_category","add");
        param.put("content",content);//文字内容 或音频地址
        param.put("category",isWord ? "word" : "voice");//true：文字，false：语音
        param.put("gender",isToBoy ? "male" : "female");//true：给男的，false：给女的
        if (!TextUtils.isEmpty(duration)){
            param.put("duration",duration);
        }
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.V3_TECHNICIAN_SAY_HI_OPERATE))
                .params(param)
                .isMultipart(true)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(SkillSayHiAdd, null, param);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(SkillSayHiAdd, errCode, msg);
                        }
                    }
                });

    }

    //打招呼 删除
    public void deleteSayHi(int position, boolean isBoy,String say_hi_id) {
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.V3_TECHNICIAN_SAY_HI_OPERATE))
                .params("action_category","delete")
                .params("say_hi_id",say_hi_id)
                .isMultipart(true)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(SkillSayHiDelete, "" + position, isBoy);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(SkillSayHiDelete, errCode, msg);
                        }
                    }
                });

    }

    //自动打招呼开关
    public void updateAutoChatUpFlg(String auto_chat_up_flg) {
        HnHashMap param = new HnHashMap();
        param.put("auto_chat_up_flg", auto_chat_up_flg);
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.SAVE_USER_INFO))
                .params(param)
                .isMultipart(true)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(SkillSayHiAutoChatUp, auto_chat_up_flg, model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(SkillSayHiAutoChatUp, errCode, msg);
                        }
                    }
                });
    }

}
