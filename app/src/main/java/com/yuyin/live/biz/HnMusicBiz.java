package com.yuyin.live.biz;

import android.content.Context;
import android.text.TextUtils;

import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.config.HnUrl;
import com.hn.library.config.NetConstant;
import com.hn.library.okgocallback.HnHashMap;
import com.hn.library.okgocallback.JsonCallback;
import com.lzy.okgo.OkGo;
import com.lzy.okgo.convert.StringConvert;
import com.lzy.okgo.model.Progress;
import com.lzy.okgo.model.Response;
import com.lzy.okgo.request.PostRequest;
import com.lzy.okserver.OkUpload;
import com.lzy.okserver.upload.UploadListener;
import com.lzy.okserver.upload.UploadTask;
import com.reslibrarytwo.model.BaseResponseModel;
import com.reslibrarytwo.model.HnFastEnterTeamModel;
import com.reslibrarytwo.model.HnHeartModel;
import com.reslibrarytwo.model.HnMusicGameFinishModel;
import com.reslibrarytwo.model.HnMusicInviteUserListModel;
import com.reslibrarytwo.model.HnMusicListUserModel;
import com.reslibrarytwo.model.HnMusicMd5CheckModel;
import com.reslibrarytwo.model.HnMusicStringModel;
import com.reslibrarytwo.model.HnMusicListModel;
import com.reslibrarytwo.model.HnMusicRankModel;
import com.reslibrarytwo.model.HnMusicRoomListBean;
import com.reslibrarytwo.model.HnMusicSearchModel;
import com.reslibrarytwo.model.HnStringModel;

import java.io.File;

/**
 * 声音接口类
 */

public class HnMusicBiz {
    /**
     * 进入组队方式：hall 抢唱大厅、create 自建组队、fast_match 快速匹配、profile 个人主页、share 好友邀请
     */
    public final static String TEAM_ROOM_Hall = "hall";//抢唱大厅
    public final static String TEAM_ROOM_FastMatch = "fast_match";//快速匹配
    public final static String TEAM_ROOM_Profile = "profile";//个人主页
    public final static String TEAM_ROOM_Share = "share";//好友邀请
    public final static String TEAM_ROOM_Return = "return";//返回

    /**
     * 领唱状态
     */
    public final static String STATE_WaitChallenge = "wait_challenge";//等待挑战
    public final static String STATE_WaitLeader = "wait_leader";//等待领唱
    public final static String STATE_ChallengeSuccess = "challenge_success";//挑战成功
    public final static String STATE_LeaderSuccess = "leader_success";//领唱成功
    public final static String STATE_ChallengeFailed = "challenge_failed";//挑战失败
    public final static String STATE_LeaderFailed = "leader_failed";//领唱失败
    public final static String STATE_LeaderCheck = "leader_check";//审核中
    public final static String STATE_LeaderOver = "leader_over";//领唱已被挑战成功

    /**
     * 歌曲列表类型
     */
    public final static String TYPE_Music = "music";//歌曲查询
    public final static String TYPE_Singer = "singer";//歌手查询
    public final String TYPE_NoLeader = "no_leader";//未领唱随机
    public final String TYPE_MyChallenge = "my_challenge";//我的跳转


    public final String MusicList = "MusicList";
    public final String MusicAddChallenge = "MusicAddChallenge";
    public final String MusicUpload = "MusicUpload";
    public final String MusicDelete = "MusicDelete";
    public final String MusicSearch = "MusicSearch";
    public final String MusicRank = "MusicRank";
    public final String MusicInviteList = "MusicInviteList";
    public final String MusicRoomList = "MusicRoomList";
    public final String MusicExitTeamRoom = "MusicExitTeamRoom";
    public final String MusicKickTeamRoom = "MusicKickTeamRoom";
    public final String MusicReadyTeamRoom = "MusicReadyTeamRoom";
    public final String MusicInviteInTeamRoom = "MusicInviteInTeamRoom";
    public final String MusicMatchTeamRoom = "MusicMatchTeamRoom";
    public final String MusicCancelMatchTeamRoom = "MusicCancelMatchTeamRoom";
    public final String MusicSendChatTeamRoomTeamRoom = "MusicSendChatTeamRoomTeamRoom";
    public final String MusicGameFinishRank = "MusicGameFinishRank";
    public final String MusicExitGameRoom = "MusicExitGameRoom";
    public final String MusicGrabMusicGame = "MusicGrabMusicGame";
    public final String MusicAICheck = "MusicAICheck";
    public final String MusicHeartBeat = "MusicHeartBeat";

    public final String MusicCheckInRoom= "MusicCheckInRoom";
    public final String MusicRoomSetSeatHaveVoice= "MusicRoomSetSeatHaveVoice";
    public final String MusicFastMatchTeamRoom = "MusicFastMatchTeamRoom";

    public final String MusicGameStart = "MusicGameStart";//开始游戏
    public final String MusicGameSeatReady = "MusicGameSeatReady";//组队房坐下并准备
    public final String MusicMd5Check = "MusicMd5Check";//组队房坐下并准备
    public final String MusicListUser = "MusicListUser";//组队房坐下并准备
    public final String MusicListCommon = "MusicListCommon";//组队房坐下并准备
    public final String MusicAdd = "MusicAdd";//组队房坐下并准备
    public final String MusicReport = "MusicReport";//组队房坐下并准备

    private BaseRequestStateListener listener;

    public HnMusicBiz(Context context) {
    }

    public void setListener(BaseRequestStateListener listener) {
        this.listener = listener;
    }

    /**
     * 歌曲列表
     */
    public void getMusicList(String type, String musicId, int page) {
        if (listener != null) listener.requesting();
        HnHashMap map = new HnHashMap();
        map.put("category", type);
        if (!TextUtils.isEmpty(musicId)) {
            map.put("music_id", musicId);
        }
        if (TYPE_MyChallenge.equals(type)) {
            map.put("page", page + "");
            map.put("pagesize", "20");
        }
        OkGo.<HnMusicListModel>post(NetConstant.setHttpUrl(HnUrl.USER_MUSIC_DETAILLIST))
                .params(map)
                .isMultipart(true)
                .execute(new JsonCallback<HnMusicListModel>() {
                    @Override
                    public void onRequestSuccess(HnMusicListModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(MusicList, null, model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(MusicList, errCode, msg);
                        }
                    }
                });
    }

    /**
     * 添加挑战
     *
     * @param musicId
     * @param pos
     */
    public void addToChallenge(String musicId, int pos) {
        if (listener != null) listener.requesting();
        OkGo.<HnStringModel>post(NetConstant.setHttpUrl(HnUrl.USER_MUSIC_GET))
                .params("music_question_id", musicId)
                .isMultipart(true)
                .execute(new JsonCallback<HnStringModel>() {
                    @Override
                    public void onRequestSuccess(HnStringModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(MusicAddChallenge, pos + "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(MusicAddChallenge, errCode, msg);
                        }
                    }
                });
    }

    /**
     * 上传领唱
     *
     * @param musicId
     * @param music_source
     */
    public void uploadMusic(String musicId, String music_source) {
        if (listener != null) listener.requesting();
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.USER_MUSIC_UPLOAD))
                .params("music_question_id", musicId)
                .params("music_source", music_source)
                .isMultipart(true)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(MusicUpload, null, model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(MusicUpload, errCode, msg);
                        }
                    }
                });

    }

    /**
     * 删除领唱 和挑战
     *
     * @param musicId
     * @param pos
     */
    public void deleteMusic(String musicId, int pos) {
        if (listener != null) listener.requesting();
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.USER_MUSIC_DELETEMYCHALLENGE))
                .params("music_question_id", musicId)
                .isMultipart(true)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(MusicDelete, pos + "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(MusicDelete, errCode, msg);
                        }
                    }
                });

    }

    /**
     * 搜索
     *
     * @param key
     * @param page
     */
    public void searchMusic(String key, int page) {
        if (listener != null) listener.requesting();
        OkGo.<HnMusicSearchModel>post(NetConstant.setHttpUrl(HnUrl.USER_MUSIC_INDEX))
                .params("search_key", key)
                .params("page", page)
                .params("pagesize", "20")
                .isMultipart(true)
                .execute(new JsonCallback<HnMusicSearchModel>() {
                    @Override
                    public void onRequestSuccess(HnMusicSearchModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(MusicSearch, null, model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(MusicSearch, errCode, msg);
                        }
                    }
                });

    }

    /**
     * 抢唱排名
     */
    public void musicRank() {
        if (listener != null) listener.requesting();
        OkGo.<HnMusicRankModel>post(NetConstant.setHttpUrl(HnUrl.LIVE_RANK_MUSIC))
                .execute(new JsonCallback<HnMusicRankModel>() {
                    @Override
                    public void onRequestSuccess(HnMusicRankModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(MusicRank, null, model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(MusicRank, errCode, msg);
                        }
                    }
                });

    }

    /**
     * 邀请列表
     *
     * @param isChat
     * @param page
     */
    public void getInviteList(boolean isChat, int page) {
        if (listener != null) listener.requesting();
        //chat 最近聊天，game 最近游戏对局
        OkGo.<HnMusicInviteUserListModel>post(NetConstant.setHttpUrl(HnUrl.USER_MUSICGAME_GET_INVITE_USERLIST))
                .params("page", page + "")
                .params("get_type", isChat ? "chat" : "game")
                .params("pagesize", "20")
                .isMultipart(true)
                .execute(new JsonCallback<HnMusicInviteUserListModel>() {
                    @Override
                    public void onRequestSuccess(HnMusicInviteUserListModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(MusicInviteList, null, model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(MusicInviteList, errCode, msg);
                        }
                    }
                });
    }

    /**
     * 房间列表
     *
     * @param page
     * @param game
     */
    public void getSongRoomList(int page, boolean game) {
        OkGo.<HnMusicRoomListBean>post(NetConstant.setHttpUrl(game ? HnUrl.USER_MUSICGAME_GAMEROOMLIST : HnUrl.USER_MUSICGAME_TEAMROOMLIST))
                .params("page", page + "")
                .params("pagesize", "20")
                .isMultipart(true)
                .execute(new JsonCallback<HnMusicRoomListBean>() {
                    @Override
                    public void onRequestSuccess(HnMusicRoomListBean model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(MusicRoomList, null, model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(MusicRoomList, errCode, msg);
                        }
                    }
                });
    }

    /**
     * 进入组队房间
     *
     * @param team_id
     * @param enter_type
     */

    /**
     * 创建抢唱组对房
     */

    /**
     * 退出组队
     */
    public void exitTeamRoom() {
        if (listener != null) listener.requesting();
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.USER_MUSICGAME_EXITTEAMROOM))
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(MusicExitTeamRoom, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(MusicExitTeamRoom, errCode, msg);
                        }
                    }
                });
    }

    /**
     * 组对房踢人
     */
    public void kickUserTeamRoom(String userId, int pos) {
        if (listener != null) listener.requesting();
        OkGo.<HnStringModel>post(NetConstant.setHttpUrl(HnUrl.USER_MUSICGAME_REMOVETEAMUSER))
                .params("to_user_id", userId)
                .execute(new JsonCallback<HnStringModel>() {
                    @Override
                    public void onRequestSuccess(HnStringModel model, String response) {
                        if (listener != null) {
                            if (model.getD() == null) {
                                model.setD(new HnStringModel.DBean());
                            }
                            model.getD().setUserId(userId);
                            model.getD().setPos(pos);
                            listener.requestSuccess(MusicKickTeamRoom, userId, model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(MusicKickTeamRoom, errCode, msg);
                        }
                    }
                });
    }

    /**
     * 组对房准备
     */
    public void readyTeamRoom(boolean ready) {
        if (listener != null) listener.requesting();
        //ready准备，not_ready未准备
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.USER_MUSICGAME_READY))
                .params("type", ready ? "ready" : "not_ready")
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(MusicReadyTeamRoom, ready ? "Y" : "N", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(MusicReadyTeamRoom, errCode, msg);
                        }
                    }
                });
    }

    /**
     * 邀请
     *
     * @param userId
     * @param pos
     */
    public void inviteInTeamRoom(String userId, int pos) {
        if (listener != null) listener.requesting();
        //ready准备，not_ready未准备
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.USER_MUSICGAME_INVITEUSER))
                .params("to_user_id", userId)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(MusicInviteInTeamRoom, pos + "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(MusicInviteInTeamRoom, errCode, msg);
                        }
                    }
                });
    }

    /**
     * 开始匹配
     */
    public void matchTeamRoom(String showDialog) {
        //ready准备，not_ready未准备
        OkGo.<HnStringModel>post(NetConstant.setHttpUrl(HnUrl.USER_MUSICGAME_MATCH))
                .execute(new JsonCallback<HnStringModel>() {
                    @Override
                    public void onRequestSuccess(HnStringModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(MusicMatchTeamRoom, showDialog, model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(MusicMatchTeamRoom, errCode, msg);
                        }
                    }
                });
    }

    /**
     * 取消匹配
     */
    public void cancelMatchTeamRoom() {
        //ready准备，not_ready未准备
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.USER_MUSICGAME_CANCELMATCH))
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(MusicCancelMatchTeamRoom, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(MusicCancelMatchTeamRoom, errCode, msg);
                        }
                    }
                });
    }

    /**
     * 消息
     */
    public void sendChatTeamRoom(String id, String content, boolean isTeam,boolean expression) {
        //ready准备，not_ready未准备
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.USER_MUSICGAME_SEND_CHAT))
                .params("room_id", id)
                .params("content", content)
                .params("content_type",expression?"expression":"text" )
                .params("room_type", isTeam ? "team" : "game")//team 组队房消息，game 游戏房消息

                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(MusicSendChatTeamRoomTeamRoom, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(MusicSendChatTeamRoomTeamRoom, errCode, msg);
                        }
                    }
                });
    }

    /**
     * 游戏房战绩排名
     */
    public void getMusicGameFinishRank(String id) {
        //ready准备，not_ready未准备
        OkGo.<HnMusicGameFinishModel>post(NetConstant.setHttpUrl(HnUrl.USER_MUSICGAME_MUSIC_GAME_RANKING))
                .params("game_id",id)
                .isMultipart(true)
                .execute(new JsonCallback<HnMusicGameFinishModel>() {
                    @Override
                    public void onRequestSuccess(HnMusicGameFinishModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(MusicGameFinishRank, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(MusicGameFinishRank, errCode, msg);
                        }
                    }
                });
    }

    /**
     * 退出游戏房
     *
     * @param id
     */
    public void exitMusicGameRoom(String id) {
        //ready准备，not_ready未准备
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.USER_MUSICGAME_EXITGAMEROOM))
//                .params("game_id",id)
//                .isMultipart(true)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(MusicExitGameRoom, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(MusicExitGameRoom, errCode, msg);
                        }
                    }
                });
    }


    /**
     * 抢
     */
    public void grabMusicGame(String musicId) {
        //ready准备，not_ready未准备
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.USER_MUSICGAME_GRABSING))
                .params("question_id", musicId)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(MusicGrabMusicGame, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(MusicGrabMusicGame, errCode, msg);
                        }
                    }
                });
    }

    /**
     * 歌曲识别
     *
     * @param musicId
     */
    public void musicAICheck(String musicId, String path) {

        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.USER_MUSICGAME_AIIDENTIFY))//
                .params("question_id", musicId)
                .params("check_music" , new File(path))
                .params("file_type" , "aac")
                .isMultipart(true)
                .execute(new JsonCallback<BaseResponseModel>() {

                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(MusicAICheck, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int code, String msg) {
                        if (listener != null) {
                            listener.requestFail(MusicAICheck, code, msg);
                        }
                    }
                });

    }

    /**
     * 抢唱大厅列表心跳
     */
    public void roomGameHeartBeat(boolean team) {
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.USER_MUSICGAME_GAME_HEARTBEAT))
                .params("category", team?"music_team":"music_game")
                .isMultipart(true)
                .execute(new JsonCallback<BaseResponseModel>() {

                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(MusicHeartBeat, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int code, String msg) {
                        if (listener != null) {
                            listener.requestFail(MusicHeartBeat, code, msg);
                        }
                    }
                });

    }

    /**
     * 心跳
     */
    public void roomHeartBeat(String roomId,boolean team) {
        //房间类型：musicTeam 音乐组队房，musicGame 音乐游戏房
        OkGo.<HnHeartModel>post(NetConstant.setHttpUrl(HnUrl.USER_MUSICGAME_HEARTBEAT))//
                .params("room_id", roomId)
                .params("room_type", team?"musicTeam":"musicGame")
                .isMultipart(true)
                .execute(new JsonCallback<HnHeartModel>() {

                    @Override
                    public void onRequestSuccess(HnHeartModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(MusicHeartBeat, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int code, String msg) {
                        if (listener != null) {
                            listener.requestFail(MusicHeartBeat, code, msg);
                        }
                    }
                });

    }
    public void checkInMusicRoom() {
        OkGo.<HnMusicStringModel>post(NetConstant.setHttpUrl(HnUrl.USER_MUSICGAME_USERMUSICROOMINFO))//
                .execute(new JsonCallback<HnMusicStringModel>() {

                    @Override
                    public void onRequestSuccess(HnMusicStringModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(MusicCheckInRoom, "", model);
                        }
                    }
                    @Override
                    public void onRequestFailure(int code, String msg) {
                        if (listener != null) {
                            listener.requestFail(MusicCheckInRoom, code, msg);
                        }
                    }
                });

    }


    /**
     * 设置麦序声音
     *
     * @param voice_flg 是否关闭 Y N
     *                  允许值: 'Y', 'N'
     */
    public void setSeatHaveVoice( String userID,String voice_flg, int pos) {
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.USER_MUSICGAME_LOCKSOUND))
                .params("to_user_id",userID)
                .params("lock_status",voice_flg)
                .isMultipart(true)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(MusicRoomSetSeatHaveVoice, userID, pos);
                        }

                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(MusicRoomSetSeatHaveVoice, errCode, msg);
                        }
                    }
                });
    }

    /**
     * 自己的状态
     */
    public void setMineState( String game_id) {
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.USER_MUSICGAME_GETGAMEUSERSTATUS))
                .params("game_id",game_id)
                .isMultipart(true)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {

                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                    }
                });
    }


    public void matchTeamRoom() {

        if (listener != null) {
            listener.requesting();
        }
        OkGo.<HnFastEnterTeamModel>post(NetConstant.setHttpUrl(HnUrl.USER_MUSICGAME_FASTMATCH))
                .execute(new JsonCallback<HnFastEnterTeamModel>() {
                    @Override
                    public void onRequestSuccess(HnFastEnterTeamModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(MusicFastMatchTeamRoom, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(MusicFastMatchTeamRoom, errCode, msg);
                        }
                    }
                });
    }

    //开始游戏接口，之后接到推送
    public void startGame(){
        if (listener != null){
            listener.requesting();
        }
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.USER_MUSICGAME_START))
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(MusicGameStart, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int code, String msg) {
                        if (listener != null) {
                            listener.requestFail(MusicGameStart, code, msg);
                        }
                    }
                });
    }

    //组队房坐下并准备
    public void enterRoomSeatReady(){
        if (listener != null){
            listener.requesting();
        }
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.USER_MUSICGAME_TEAMENTER_SEAT))
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(MusicGameSeatReady, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int code, String msg) {
                        if (listener != null) {
                            listener.requestFail(MusicGameSeatReady, code, msg);
                        }
                    }
                });
    }

    //组队房下麦
    public void roomSeatLeave(){
        if (listener != null){
            listener.requesting();
        }
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.USER_MUSICGAME_TEAMLEAVESEAT))
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(MusicGameSeatReady, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int code, String msg) {
                        if (listener != null) {
                            listener.requestFail(MusicGameSeatReady, code, msg);
                        }
                    }
                });
    }

    public void checkMusicMd5(int position, String file_md5, BaseRequestStateListener ll) {
        OkGo.<HnMusicMd5CheckModel>post(NetConstant.setHttpUrl(HnUrl.MUSIC_MD5_CHECK))
                .params("file_md5", file_md5)
                .execute(new JsonCallback<HnMusicMd5CheckModel>() {
                    @Override
                    public void onRequestSuccess(HnMusicMd5CheckModel model, String response) {
                        if (ll != null) {
                            ll.requestSuccess(MusicMd5Check, position + "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int code, String msg) {
                        if (ll != null) {
                            ll.requestFail(MusicMd5Check, position, msg);
                        }
                    }
                });
    }

    public void saveUploadMusicInfo(String type, String music_lists, BaseRequestStateListener ll) {
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.MUSIC_SAVE_INFO))
                .params("type", type)
                .params("music_lists", music_lists)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (ll != null) {
                            ll.requestSuccess("", "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int code, String msg) {
                        if (ll != null) {
                            ll.requestFail("", code, msg);
                        }
                    }
                });
    }

    public void getMusicUserList(int page) {
        OkGo.<HnMusicListUserModel>post(NetConstant.setHttpUrl(HnUrl.MUSIC_LIST_USER))
                .params("page", page + "")
                .params("pagesize", "200")
                .execute(new JsonCallback<HnMusicListUserModel>() {
                    @Override
                    public void onRequestSuccess(HnMusicListUserModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(MusicListUser, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int code, String msg) {
                        if (listener != null) {
                            listener.requestFail(MusicListUser, code, msg);
                        }
                    }
                });
    }

    public void getMusicCommonList(int page, String keyword) {
        OkGo.<HnMusicListUserModel>post(NetConstant.setHttpUrl(HnUrl.MUSIC_LIST_COMMON))
                .params("keyword", keyword)
                .params("page", page + "")
                .params("pagesize", "20")
                .execute(new JsonCallback<HnMusicListUserModel>() {
                    @Override
                    public void onRequestSuccess(HnMusicListUserModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(MusicListCommon, keyword, model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int code, String msg) {
                        if (listener != null) {
                            listener.requestFail(MusicListCommon, code, msg);
                        }
                    }
                });
    }

    public final String MUSIC_ADD = "add";
    public final String MUSIC_DEL = "del";

    public void musicAddOrDelete(int pos, String music_source_id, String operate) {
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.MUSIC_ADD_OR_DELETE))
                .params("music_source_id", music_source_id)
                .params("operate", operate)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(MusicAdd, pos + "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int code, String msg) {
                        if (listener != null) {
                            listener.requestFail(MusicAdd, code, msg);
                        }
                    }
                });
    }

    public void musicReport(String music_source_id, String desc, BaseRequestStateListener ll) {
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.MUSIC_REPORT))
                .params("music_source_id", music_source_id)
                .params("desc", desc)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (ll != null) {
                            ll.requestSuccess(MusicReport, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int code, String msg) {
                        if (ll != null) {
                            ll.requestFail(MusicReport, code, msg);
                        }
                    }
                });
    }
}
