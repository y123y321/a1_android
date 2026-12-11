package com.yuyin.live.biz;

import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.config.HnUrl;
import com.hn.library.config.NetConstant;
import com.hn.library.control.HnUserControl;
import com.hn.library.okgocallback.JsonCallback;
import com.lzy.okgo.OkGo;
import com.reslibrarytwo.model.BaseResponseModel;
import com.reslibrarytwo.model.HnLoginModel;
import com.reslibrarytwo.model.RelationTopModel;
import com.yuyin.live.ui.relationship.model.HnRelationShipApplyBuildModel;
import com.yuyin.live.ui.relationship.model.HnRelationShipListModel;
import com.yuyin.live.ui.relationship.model.HnRelationShipTypeModel;

public class HnRelationShipBiz {

    public final String RelationShipType = "RelationShipType";
    public final String RelationShipApplyBuild = "RelationShipApplyBuild";
    public final String RelationShipList = "RelationShipList";
    public final String RelationShipSplit = "RelationShipSplit";
    public final String RelationShipSort = "RelationShipSort";
    public final String RelationShipText = "RelationShipText";

    private BaseRequestStateListener listener;

    public void setListener(BaseRequestStateListener listener) {
        this.listener = listener;
    }

    public void getRelationShipType(String userId) {
        OkGo.<HnRelationShipTypeModel>post(NetConstant.setHttpUrl(HnUrl.RELATION_SHIP_TYPE))
                .params("to_user_id",userId)
                .execute(new JsonCallback<HnRelationShipTypeModel>() {
                    @Override
                    public void onRequestSuccess(HnRelationShipTypeModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(RelationShipType, null, model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(RelationShipType, errCode, msg);
                        }
                    }
                });
    }

    public void applyBuildRelationShip(String to_user_id,String intimacy_category_id,String declaration){
        OkGo.<HnRelationShipApplyBuildModel>post(NetConstant.setHttpUrl(HnUrl.RELATION_SHIP_APPLY_BUILD))
                .params("to_user_id",to_user_id)
                .params("intimacy_category_id",intimacy_category_id)
                .params("declaration",declaration)
                .execute(new JsonCallback<HnRelationShipApplyBuildModel>() {
                    @Override
                    public void onRequestSuccess(HnRelationShipApplyBuildModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(RelationShipApplyBuild, null, model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(RelationShipApplyBuild, errCode, msg);
                        }
                    }
                });
    }

    public void getRelationTop(String to_user_id){
        OkGo.<RelationTopModel>post(NetConstant.setHttpUrl("/user/user/getUserIntimacyListDistinctTop"))
                .params("to_user_id",to_user_id)
                .execute(new JsonCallback<RelationTopModel>() {

                    @Override
                    public void onRequestSuccess(RelationTopModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(RelationShipList, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int code, String msg) {
                        if (listener != null) {
                            listener.requestFail(RelationShipList, code, msg);
                        }
                    }
                });
    }

    public void getRelationShipList(String to_user_id,boolean update){
        OkGo.<HnRelationShipListModel>post(NetConstant.setHttpUrl(HnUrl.RELATION_SHIP_LIST))
                .params("to_user_id",to_user_id)
                .params("page","1")
                .params("pagesize","999")
                .execute(new JsonCallback<HnRelationShipListModel>() {
                    @Override
                    public void onRequestSuccess(HnRelationShipListModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(RelationShipList, update + "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(RelationShipList, errCode, msg);
                        }
                    }
                });
    }

    public void splitRelationShipN(String user_intimacy_id, BaseRequestStateListener ll) {
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.RELATION_SHIP_SPLIT))
                .params("user_intimacy_id", user_intimacy_id)
                .params("pay", "N")
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (ll != null) {
                            ll.requestSuccess(RelationShipSplit, null, model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (ll != null) {
                            ll.requestFail(RelationShipSplit, errCode, msg);
                        }
                    }
                });
    }

    public void splitRelationShip(String user_intimacy_id,BaseRequestStateListener ll){
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.RELATION_SHIP_SPLIT))
                .params("user_intimacy_id",user_intimacy_id)
                .params("pay", "Y")
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (ll != null) {
                            ll.requestSuccess(RelationShipSplit, null, model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (ll != null) {
                            ll.requestFail(RelationShipSplit, errCode, msg);
                        }
                    }
                });
    }

    public void acceptRelationShip(String intimacy_log_id,BaseRequestStateListener ll){
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.RELATION_SHIP_ACCEPT))
                .params("intimacy_log_id",intimacy_log_id)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (ll != null) {
                            ll.requestSuccess("", null, model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (ll != null) {
                            ll.requestFail("", errCode, msg);
                        }
                    }
                });
    }

    public void acceptRelationShipSplit(String intimacy_log_id, BaseRequestStateListener ll) {
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.RELATION_SPLIT_AGREE))
                .params("intimacy_log_id", intimacy_log_id)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (ll != null) {
                            ll.requestSuccess("", null, model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (ll != null) {
                            ll.requestFail("", errCode, msg);
                        }
                    }
                });
    }

    public void refuseRelationShip(String intimacy_log_id, BaseRequestStateListener ll){
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.RELATION_SHIP_REFUSE))
                .params("intimacy_log_id",intimacy_log_id)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (ll != null) {
                            ll.requestSuccess("", null, model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (ll != null) {
                            ll.requestFail("", errCode, msg);
                        }
                    }
                });
    }

    public void refuseRelationShipSplit(String intimacy_log_id, BaseRequestStateListener ll) {
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.RELATION_SPLIT_REFRUSE))
                .params("intimacy_log_id", intimacy_log_id)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (ll != null) {
                            ll.requestSuccess("", null, model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (ll != null) {
                            ll.requestFail("", errCode, msg);
                        }
                    }
                });
    }

    public void updateRelationShipSort(String relation_lists) {
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.RELATION_SHIP_SORT))
                .params("relation_lists", relation_lists)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(RelationShipSort, null, model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(RelationShipSort, errCode, msg);
                        }
                    }
                });
    }

    public void updateRelationShipText(String user_intimacy_id, String declaration) {
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.RELATION_SHIP_UPDATE_TEXT))
                .params("user_intimacy_id", user_intimacy_id)
                .params("declaration", declaration)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(RelationShipText, declaration, model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(RelationShipText, errCode, msg);
                        }
                    }
                });
    }
}
