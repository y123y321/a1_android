package com.yuyin.live.biz;

import android.text.TextUtils;

import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.config.HnUrl;
import com.hn.library.config.NetConstant;
import com.hn.library.okgocallback.HnHashMap;
import com.hn.library.okgocallback.JsonCallback;
import com.hn.library.utils.HnRegexUtils;
import com.hn.library.utils.HnServiceErrorUtil;
import com.hn.library.utils.HnUiUtils;
import com.lzy.okgo.OkGo;
import com.reslibrarytwo.model.BaseResponseModel;
import com.reslibrarytwo.model.HnHomeVoiceRecommendModel;
import com.reslibrarytwo.model.HnNewMarketInfoModel;
import com.reslibrarytwo.model.HnNewMarketUserModel;
import com.reslibrarytwo.model.HnRecomdVoiceLikeModel;
import com.reslibrarytwo.model.HnRoomSkillModel;
import com.reslibrarytwo.model.HnVoiceRecodContentModel;
import com.yuyin.live.R;

/**
 * 声音接口类
 */

public class HnNewMarketBiz {
    public final String newMarketInfoModel = "newMarketInfoModel";
    public final String updateMarketInfoModel = "updateMarketInfoModel";
    public final String closeMarketInfoModel = "closeMarketInfoModel";
    public final String hnRoomSkillModel = "hnRoomSkillModel";
    public final String NewMarketUserList = "NewMarketUserList";
    public final String NewMarketOrder = "NewMarketOrder";

    private BaseRequestStateListener listener;

    public HnNewMarketBiz() {
    }

    public void setListener(BaseRequestStateListener listener) {
        this.listener = listener;
    }

    public void getNewMarketInfo() {
        if (listener != null) listener.requesting();
        OkGo.<HnNewMarketInfoModel>post(NetConstant.setHttpUrl(HnUrl.NEW_MARKET_INFO))
                .isMultipart(true)
                .execute(new JsonCallback<HnNewMarketInfoModel>() {
                    @Override
                    public void onRequestSuccess(HnNewMarketInfoModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(newMarketInfoModel, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(newMarketInfoModel, errCode, msg);
                        }
                    }
                });
    }

    private final static String NEW_MARKET_OPERATE_OPEN = "open";
    private final static String NEW_MARKET_OPERATE_CLOSE = "close";
    public void updateMarketInfo(String desc, String voice_url, String duration, String skill_ids) {
        if (listener != null) listener.requesting();
        HnHashMap params = new HnHashMap();
        params.put("status", NEW_MARKET_OPERATE_OPEN);
        params.put("desc", desc);
        if (!TextUtils.isEmpty(voice_url)) {
            params.put("voice_url", voice_url);
        }
        if (!TextUtils.isEmpty(duration) && !"0".equals(duration)) {
            params.put("duration", duration);
        }
        params.put("skill_ids", skill_ids);
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.NEW_MARKET_INFO_UPDATE))
                .params(params)
                .isMultipart(true)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(updateMarketInfoModel, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(updateMarketInfoModel, errCode, msg);
                        }
                    }
                });
    }

    public void closeMarketInfo(String desc) {
        if (listener != null) listener.requesting();
        HnHashMap params = new HnHashMap();
        params.put("status", NEW_MARKET_OPERATE_CLOSE);
        params.put("desc", desc);
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.NEW_MARKET_INFO_UPDATE))
                .params(params)
                .isMultipart(true)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(closeMarketInfoModel, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(closeMarketInfoModel, errCode, msg);
                        }
                    }
                });
    }

    public void getNewMarketAllSkill() {
        OkGo.<HnRoomSkillModel>post(NetConstant.setHttpUrl(HnUrl.V3_TECHNICIAN_SKILL_LIST))
                .params("category", "new_market")
                .isMultipart(true)
                .execute(new JsonCallback<HnRoomSkillModel>() {
                    @Override
                    public void onRequestSuccess(HnRoomSkillModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(hnRoomSkillModel, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(hnRoomSkillModel, errCode, msg);
                        }
                    }
                });
    }

    public void getNewMarketSkillList(String skill_id, String gender, int page) {
        HnHashMap params = new HnHashMap();
        if (!TextUtils.isEmpty(skill_id)) {
            params.put("skill_id", skill_id);
        }
        params.put("gender", gender);
        params.put("page", page + "");
        params.put("pagesize", "20");
        OkGo.<HnNewMarketUserModel>post(NetConstant.setHttpUrl(HnUrl.NEW_MARKET_USER_LIST))
                .params(params)
                .isMultipart(true)
                .execute(new JsonCallback<HnNewMarketUserModel>() {
                    @Override
                    public void onRequestSuccess(HnNewMarketUserModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(NewMarketUserList, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(NewMarketUserList, errCode, msg);
                        }
                    }
                });
    }

    public void addNewMarketOrder(String technician_id, String remark) {
        if (listener != null) {
            listener.requesting();
        }
        HnHashMap map = new HnHashMap();
        if (!TextUtils.isEmpty(remark) && !TextUtils.isEmpty(remark.trim())) {
            map.put("remark", remark);
        }
        map.put("technician_id", technician_id);
        map.put("new_market_order", "Y");

        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.TECHNICIAN_ORDER_ADD))
                .params(map)
                .isMultipart(true)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(NewMarketOrder, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(NewMarketOrder, errCode, msg);
                        }
                    }
                });
    }
}
