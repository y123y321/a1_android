package com.yuyin.live.biz;

import com.google.gson.Gson;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.config.HnUrl;
import com.hn.library.config.NetConstant;
import com.hn.library.okgocallback.JsonCallback;
import com.lzy.okgo.OkGo;
import com.reslibrarytwo.model.BaseResponseModel;
import com.reslibrarytwo.model.HnGuildDetailModel;
import com.reslibrarytwo.model.HnGuildJoinLogModel;
import com.reslibrarytwo.model.HnGuildRankModel;
import com.reslibrarytwo.model.HnGuildRightsModel;
import com.reslibrarytwo.model.HnGuildRoomModel;
import com.yuyin.live.room.game.alchemical.model.HnAlchemicalRecordModel;
import com.yuyin.live.room.game.alchemical.model.HnRoomAlchemicalModel;
import com.yuyin.live.room.game.alchemical.model.HnRoomAlchemicalResultModel;

import org.json.JSONException;
import org.json.JSONObject;

/**
 * 炼金实验室
 */

public class HnGuildBiz {

    public final String GuildDetail = "GuildDetail";
    public final String GuildjOin = "GuildjOin";
    public final String GuildjOinLog = "GuildjOinLog";
    public final String GuildExitLog = "GuildExitLog";
    public final String GuildExit = "GuildExit";
    public final String GuildRMOVE = "GuildRMOVE";
    public final String GuildSetAdmin = "GuildSetAdmin";
    public final String GuildUPDATE = "GuildUPDATE";
    public final String GuildREWARD = "GuildREWARD";
    public final String GuildRank = "GuildRank";
    public final String GuildSearch = "GuildSearch";
    public final String GuildRedEnvelope = "GuildRedEnvelope";

    private BaseRequestStateListener listener;

    public void setListener(BaseRequestStateListener listener) {
        this.listener = listener;
    }

    public void getGuildDetail(String organization_id) {
        if (listener != null) listener.requesting();
        OkGo.<HnGuildDetailModel>post(NetConstant.setHttpUrl(HnUrl.GUILD_DETAIL))
                .params("organization_id", organization_id)
                .isMultipart(true)
                .execute(new JsonCallback<HnGuildDetailModel>() {
                    @Override
                    public void onRequestSuccess(HnGuildDetailModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(GuildDetail, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(GuildDetail, errCode, msg);
                        }
                    }
                });
    }

    public void applyJoin(String organization_id, BaseRequestStateListener ll) {
        if (ll != null) ll.requesting();
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.GUILD_APPLY_JOIN))
                .params("organization_id", organization_id)
                .isMultipart(true)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (ll != null) {
                            ll.requestSuccess(GuildjOin, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (ll != null) {
                            ll.requestFail(GuildjOin, errCode, msg);
                        }
                    }
                });
    }

    public void joinLog(int page) {
        if (listener != null) listener.requesting();
        OkGo.<HnGuildJoinLogModel>post(NetConstant.setHttpUrl(HnUrl.GUILD_LOG_JOIN))
                .params("pagesize", "20")
                .params("page", page + "")
                .isMultipart(true)
                .execute(new JsonCallback<HnGuildJoinLogModel>() {
                    @Override
                    public void onRequestSuccess(HnGuildJoinLogModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(GuildjOinLog, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(GuildjOinLog, errCode, msg);
                        }
                    }
                });
    }

    public void exitLog(int page) {
        if (listener != null) listener.requesting();
        OkGo.<HnGuildJoinLogModel>post(NetConstant.setHttpUrl(HnUrl.GUILD_LOG_EXIT))
                .params("pagesize", "20")
                .params("page", page + "")
                .isMultipart(true)
                .execute(new JsonCallback<HnGuildJoinLogModel>() {
                    @Override
                    public void onRequestSuccess(HnGuildJoinLogModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(GuildExitLog, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(GuildExitLog, errCode, msg);
                        }
                    }
                });
    }

    public void agree(String log_id, BaseRequestStateListener ll) {
        if (ll != null) ll.requesting();
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.GUILD_AGREE))
                .params("log_id", log_id)
                .isMultipart(true)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (ll != null) {
                            ll.requestSuccess("", "", model);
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

    public void refuse(String log_id, BaseRequestStateListener ll) {
        if (ll != null) ll.requesting();
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.GUILD_REFRUSE))
                .params("log_id", log_id)
                .isMultipart(true)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (ll != null) {
                            ll.requestSuccess("", "", model);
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

    public void exit() {
        if (listener != null) listener.requesting();
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.GUILD_EXIT))
                .params("is_pay", "Y")
                .isMultipart(true)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(GuildExit, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(GuildExit, errCode, msg);
                        }
                    }
                });
    }

    public void remove(String to_user_id, int pos) {
        if (listener != null) listener.requesting();
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.GUILD_REMOVE))
                .params("to_user_id", to_user_id)
                .isMultipart(true)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(GuildRMOVE,  String.valueOf(pos), model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(GuildRMOVE, errCode, msg);
                        }
                    }
                });
    }
    public void setAndCancelAdmin(String organization_id,String to_user_id, int pos,boolean cancel) {
        if (listener != null) listener.requesting();
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.GUILD_ADMIN_SET))
                .params("organization_id", organization_id)
                .params("role_user_id", to_user_id)
                .params("role_id", cancel?0:100)//角色id，100管理员 ，0普通成员
                .isMultipart(true)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(GuildSetAdmin,  String.valueOf(pos), cancel?"N":"Y");
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(GuildSetAdmin, errCode, msg);
                        }
                    }
                });
    }

    public void update(String name, String cover, String manifesto, BaseRequestStateListener ll) {
        if (ll != null) ll.requesting();
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.GUILD_UPDATE))
                .params("name", name)
                .params("cover", cover)
                .params("manifesto", manifesto)
                .isMultipart(true)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (ll != null) {
                            ll.requestSuccess(GuildUPDATE, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (ll != null) {
                            ll.requestFail(GuildUPDATE, errCode, msg);
                        }
                    }
                });
    }

    public void getStatInfo(String room_id) {
        if (listener != null) listener.requesting();
        OkGo.<HnGuildRoomModel>post(NetConstant.setHttpUrl(HnUrl.GUILD_REWARD))
                .params("room_id", room_id)
                .isMultipart(true)
                .execute(new JsonCallback<HnGuildRoomModel>() {
                    @Override
                    public void onRequestSuccess(HnGuildRoomModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(GuildREWARD, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(GuildREWARD, errCode, msg);
                        }
                    }
                });
    }

    public void getGuildRank(boolean isMouth) {
        if (listener != null) listener.requesting();
        OkGo.<HnGuildRankModel>post(NetConstant.setHttpUrl(HnUrl.GUILD_RANK))
                .params("type",isMouth?"month":"week")
                .isMultipart(true)
                .execute(new JsonCallback<HnGuildRankModel>() {
                    @Override
                    public void onRequestSuccess(HnGuildRankModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(GuildRank, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(GuildRank, errCode, msg);
                        }
                    }
                });
    }
    public void getGuildSearch(String search) {
        if (listener != null) listener.requesting();
        OkGo.<HnGuildRankModel>post(NetConstant.setHttpUrl(HnUrl.GUILD_RANK))
                .params("keyword",search)
                .isMultipart(true)
                .execute(new JsonCallback<HnGuildRankModel>() {
                    @Override
                    public void onRequestSuccess(HnGuildRankModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(GuildSearch, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(GuildSearch, errCode, msg);
                        }
                    }
                });
    }

    public void getGuildRights(BaseRequestStateListener ll) {
        if (ll != null) ll.requesting();
        OkGo.<HnGuildRightsModel>post(NetConstant.setHttpUrl(HnUrl.GUILD_RIGHTS))
                .isMultipart(true)
                .execute(new JsonCallback<HnGuildRightsModel>() {
                    @Override
                    public void onRequestSuccess(HnGuildRightsModel model, String response) {
                        if (ll != null) {
                            ll.requestSuccess("", "", model);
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

    /**
     * 设置发红包权限
     */
    public void setGuildMemberRedRights(String organization_id,String user_id, String red_envelope_flag,int pos) throws JSONException {
        if (listener != null) listener.requesting();
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.SET_RED_ENVELOPE))
                .params("organization_id", organization_id)
                .params("organization_user_id", user_id)
                .params("red_envelope_flag", red_envelope_flag)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(GuildRedEnvelope, String.valueOf(pos), "1".equals(red_envelope_flag) ? "Y" : "N");
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(GuildRedEnvelope, errCode, msg);
                        }
                    }
                });
    }
}
