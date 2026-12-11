package com.yuyin.live.biz;

import android.text.TextUtils;

import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.config.HnUrl;
import com.hn.library.config.NetConstant;
import com.hn.library.control.HnUserControl;
import com.hn.library.okgocallback.HnHashMap;
import com.hn.library.okgocallback.JsonCallback;
import com.lzy.okgo.OkGo;
import com.reslibrarytwo.model.HnBannerModel;
import com.reslibrarytwo.model.HnCommunityTagModel;
import com.reslibrarytwo.model.HnCommunityTagsModel;
import com.reslibrarytwo.model.HnHomeCateRoomModel;
import com.reslibrarytwo.model.HnHomeManitoModel;
import com.reslibrarytwo.model.HnHomeModel;
import com.reslibrarytwo.model.HnHomeRecomdModel;
import com.reslibrarytwo.model.HnHomeRecommendHotChatModel;
import com.reslibrarytwo.model.HnHomeRoomCateModel;
import com.reslibrarytwo.model.HnHomeSkillFunModel;
import com.reslibrarytwo.model.HnHomeSkillFunNewModel;
import com.reslibrarytwo.model.HnHomeSkillPageModel;
import com.reslibrarytwo.model.HnHomeUserAtPlayModel;
import com.reslibrarytwo.model.HnHomeUserModel;
import com.reslibrarytwo.model.HnLiveRoomCategoryModel;
import com.reslibrarytwo.model.HnLiveRoomModel;
import com.reslibrarytwo.model.HnPublicMsgTopRankModel;
import com.reslibrarytwo.model.HnRankPartyOrLiveModel;
import com.reslibrarytwo.model.HnRoomTopRecomModel;
import com.reslibrarytwo.model.HnSearchResultRoomModel;
import com.reslibrarytwo.model.HnStringModel;
import com.yuyin.live.model.HnMyActivityCenterModel;
import com.yuyin.live.ui.chat.model.HnPublicChatHistoryModel;
import com.reslibrarytwo.model.HnPublicChatTopModel;
import com.yuyin.live.model.HnUserRegressionRewardsModel;
import com.yuyin.live.room.TtRoomConstans;
import com.yuyin.live.ui.chat.model.HnQuickRoomModel;

/**
 * 首页接口类
 */

public class HnHomeBiz {

    public final String HomeData = "HomeData";
    public final String HomeUserData = "HomeUserData";
    public final String HomeBanner = "HomeBanner";
    public final String HomeRoomList = "HomeRoomList";
    public final String HomeLive = "HomeLive";
    public final String HomeParty = "HomeParty";
    public final String HomeSkill = "HomeSkill";
    public final String Home_UserRegressionRewards= "Home_UserRegressionRewards";
    public final String HomeRoomTop = "HomeRoomTop";
    public final String HomeRoomCate = "HomeRoomCate";
    public final String HomeManitoList = "HomeManitoList";

    public final String PublicChatTop = "PublicChatTop";
    public final String PublicChatHistory = "PublicChatHistory";
    public final String QuickRoom = "QuickRoom";
    public final String PublicChatTopRank = "PublicChatTopRank";

    public final String BannerIndex = "index";//首页banner
    public final String Bannerposts = "posts";//首页banner
    public final String BannerSkill = "skill";//认证技能
    public final String BannerTechnician = "technician";//(达人专属)'

    public final String Commnunity_Tag_List = "Commnunity_Tag_List";//动态列表
    public final String V3_Commnunity_Tag_List = "V3_Commnunity_Tag_List";//标签
    public final String LiveRoom_Category = "LiveRoom_Category";//直播房分类
    public final String LiveRoom_List = "LiveRoom_List";//直播房列表
    public final String Home_Hot_Chat = "Home_Hot_Chat";//首页推荐热聊中
    public final String Home_Live_Rank = "Home_Live_Rank";//首页直播三个头
    public final String Home_Recommend_Data = "Home_Recommend_Data";//首页推荐
    public final String Home_Recommend_RoomId = "Home_Recommend_RoomId";//首页推荐房间

    public final String Home_My_Activity_Center = "Home_My_Activity_Center";//活动中心
    public final String Home_Skill_Fun = "Home_Skill_Fun";//首页头部功能
    public final String Home_Skill_Fun_NEW = "Home_Skill_Fun_NEW";//首页头部功能
    public final String SKILL_TASK_REWARD = "SKILL_TASK_REWARD";//领取陪玩任务奖励
    private BaseRequestStateListener listener;

    public HnHomeBiz(BaseActivity context) {
    }
    public HnHomeBiz() {
    }

    public void setListener(BaseRequestStateListener listener) {
        this.listener = listener;
    }

    /**
     * 甜甜圈
     */
    @Deprecated
    public void getRoomListDataTian(String location, String category, String userId, String searchKey, int page) {
        HnHashMap param = new HnHashMap();
        param.put("location", "doughnut_live");
        if (TtRoomConstans.ROOM_LIST_TYPE_PART_CATEGORY.equals(location)) {
            param.put("party_category_id", category);
        } else if (!"-1".equals(category) && !"-10".equals(category)) {
            param.put("category", category);
        }
        if (!TextUtils.isEmpty(userId)) {
            param.put("to_user_id", userId);
        }
        if (!TextUtils.isEmpty(searchKey)) {
            param.put("search_key", searchKey);
        }
        param.put("page", page + "");
        param.put("pagesize", "-10".equals(category) ? "6" : "20");
        OkGo.<HnHomeCateRoomModel>post(NetConstant.setHttpUrl(HnUrl.LIVE_ROOM_INDEX))
                .params(param)
                .isMultipart(true)
                .execute(new JsonCallback<HnHomeCateRoomModel>() {
                    @Override
                    public void onRequestSuccess(HnHomeCateRoomModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(HomeRoomList, location, model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(HomeRoomList, errCode, location);
                        }
                    }
                });
    }

    public void getRoomListData(String location, String category, int page) {
        getRoomListData(location, category, null, null, page);
    }

    public void getRoomListData(String location, String category, int page,boolean isPartyHome) {
        getRoomListData(location, category, null, null, page,isPartyHome);
    }

    public void getRoomListData(String location, String category, String userId, String searchKey, int page,boolean isPartyHome) {
        HnHashMap param = new HnHashMap();
        param.put("location", location);
        if (isPartyHome){
            param.put("recommend_list_flg", "Y");
        }
        if (TtRoomConstans.ROOM_LIST_TYPE_PART_CATEGORY.equals(location)) {
            param.put("party_category_id", category);
        } else if (!"-1".equals(category) && !"-10".equals(category)) {
            param.put("category", category);
        }
        if (!TextUtils.isEmpty(userId)) {
            param.put("to_user_id", userId);
        }
        if (!TextUtils.isEmpty(searchKey)) {
            param.put("search_key", searchKey);
        }
        param.put("page", page + "");
        param.put("pagesize", "-10".equals(category) ? "6" : "20");
        OkGo.<HnHomeCateRoomModel>post(NetConstant.setHttpUrl(HnUrl.LIVE_ROOM_INDEX))
                .params(param)
                .isMultipart(true)
                .execute(new JsonCallback<HnHomeCateRoomModel>() {
                    @Override
                    public void onRequestSuccess(HnHomeCateRoomModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(HomeRoomList, location, model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(HomeRoomList, errCode, location);
                        }
                    }
                });
    }

    public void getRoomListData(String location, String category, String userId, String searchKey, int page) {
        HnHashMap param = new HnHashMap();
        param.put("location", location);
        if (TtRoomConstans.ROOM_LIST_TYPE_PART_CATEGORY.equals(location)) {
            param.put("party_category_id", category);
        } else if (!"-1".equals(category) && !"-10".equals(category)) {
            param.put("category", category);
        }
        if (!TextUtils.isEmpty(userId)) {
            param.put("to_user_id", userId);
        }
        if (!TextUtils.isEmpty(searchKey)) {
            param.put("search_key", searchKey);
        }
        param.put("page", page + "");
        param.put("pagesize", "-10".equals(category) ? "6" : "20");
        OkGo.<HnHomeCateRoomModel>post(NetConstant.setHttpUrl(HnUrl.LIVE_ROOM_INDEX))
                .params(param)
                .isMultipart(true)
                .execute(new JsonCallback<HnHomeCateRoomModel>() {
                    @Override
                    public void onRequestSuccess(HnHomeCateRoomModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(HomeRoomList, location, model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(HomeRoomList, errCode, location);
                        }
                    }
                });
    }

    public void getUserAllRoomListData(String location, String category, String userId) {
        HnHashMap param = new HnHashMap();
        param.put("location", location);
        if (TtRoomConstans.ROOM_LIST_TYPE_PART_CATEGORY.equals(location)) {
            param.put("party_category_id", category);
        } else if (!"-1".equals(category) && !"-10".equals(category)) {
            param.put("category", category);
        }
        if (!TextUtils.isEmpty(userId)) {
            param.put("to_user_id", userId);
        }
        param.put("page", "1");
        param.put("pagesize", "100");
        OkGo.<HnHomeCateRoomModel>post(NetConstant.setHttpUrl(HnUrl.LIVE_ROOM_INDEX))
                .params(param)
                .isMultipart(true)
                .execute(new JsonCallback<HnHomeCateRoomModel>() {
                    @Override
                    public void onRequestSuccess(HnHomeCateRoomModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(HomeRoomList, location, model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(HomeRoomList, errCode, location);
                        }
                    }
                });
    }

    //玩柚头部推荐房间
    public void getRoomRecomed(){
        OkGo.<HnRoomTopRecomModel>post(NetConstant.setHttpUrl(HnUrl.LIVE_ROOM_TOP_RECOMMENDLIST))
                .execute(new JsonCallback<HnRoomTopRecomModel>() {
                    @Override
                    public void onRequestSuccess(HnRoomTopRecomModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(HomeRoomTop, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(HomeRoomTop, errCode, msg);
                        }
                    }
                });
    }


    /**
     * 房间分类
     */
    public void getRoomCate(boolean server) {
        if(listener!=null&&server){
            listener.requesting();
        }
        OkGo.<HnHomeRoomCateModel>post(NetConstant.setHttpUrl(HnUrl.LIVE_ROOM_PARTYCATEGORYLIST))
                .params("has_circle", "Y")
                .execute(new JsonCallback<HnHomeRoomCateModel>() {
                    @Override
                    public void onRequestSuccess(HnHomeRoomCateModel model, String response) {
                        if (listener != null) {
                            HnUserControl.getInstance().setmPartyCate(model.getD());
                            listener.requestSuccess(HomeRoomCate, server?"Y":"N", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(HomeRoomCate, errCode, server?"Y":"N");
                        }
                    }
                });
    }

    /**
     * 获取banner
     */
    public void getBanner(String type) {
        HnHashMap param = new HnHashMap();
        param.put("type", type);
        OkGo.<HnBannerModel>post(NetConstant.setHttpUrl(HnUrl.APP_BASIC_CAROUSEL))
                .params(param)
                .isMultipart(true)
                .execute(new JsonCallback<HnBannerModel>() {
                    @Override
                    public void onRequestSuccess(HnBannerModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(HomeBanner, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(HomeBanner, errCode, msg);
                        }
                    }
                });
    }

    /**
     * 公聊基础信息
     */
    public void getPublicChatTop() {
        OkGo.<HnPublicChatTopModel>post(NetConstant.setHttpUrl(HnUrl.LIVE_PUBLICCHAT_INDEX))
                .execute(new JsonCallback<HnPublicChatTopModel>() {
                    @Override
                    public void onRequestSuccess(HnPublicChatTopModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(PublicChatTop, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(PublicChatTop, errCode, msg);
                        }
                    }
                });
    }

    /**
     * 公聊历史记录
     */
    public void getPublicChatHistory(boolean isHome) {
        OkGo.<HnPublicChatHistoryModel>post(NetConstant.setHttpUrl(HnUrl.LIVE_PUBLICCHAT_HISTORY))
                .params("page", "1")
                .params("pagesize", isHome ? "2" : "50")
                .params("detail_flg", isHome ? "N" : "Y")
                .isMultipart(true)
                .execute(new JsonCallback<HnPublicChatHistoryModel>() {
                    @Override
                    public void onRequestSuccess(HnPublicChatHistoryModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(PublicChatHistory, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(PublicChatHistory, errCode, msg);
                        }
                    }
                });
    }

    /**
     * 获取顶部快速进房的信息
     */
    public void getQuickRoom(String category) {
        OkGo.<HnQuickRoomModel>post(NetConstant.setHttpUrl(HnUrl.LIVE_QUICK_ROOM))
                .params("category", category)
                .isMultipart(true)
                .execute(new JsonCallback<HnQuickRoomModel>() {
                    @Override
                    public void onRequestSuccess(HnQuickRoomModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(QuickRoom, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(QuickRoom, errCode, msg);
                        }
                    }
                });
    }

    /**
     * 公聊消息置顶排名
     *
     * @param msg
     */
    public void getTopMsgRank(String msg) {
        OkGo.<HnPublicMsgTopRankModel>post(NetConstant.setHttpUrl(HnUrl.LIVE_PUBLICCHAT_GETTOPINDEX))
                .execute(new JsonCallback<HnPublicMsgTopRankModel>() {
                    @Override
                    public void onRequestSuccess(HnPublicMsgTopRankModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(PublicChatTopRank, msg, model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {

                        if (listener != null) {
                            listener.requestFail(PublicChatTopRank, errCode, msg);
                        }
                    }
                });
    }

    /**
     * 达人在线
     */
    public void getHomeManito() {
        OkGo.<HnHomeManitoModel>post(NetConstant.setHttpUrl(HnUrl.TECHNICIAN_USER_ONLINE))
                .execute(new JsonCallback<HnHomeManitoModel>() {
                    @Override
                    public void onRequestSuccess(HnHomeManitoModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(HomeManitoList, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(HomeManitoList, errCode, msg);
                        }
                    }
                });
    }

    public void getHomeData() {
        OkGo.<HnHomeModel>post(NetConstant.setHttpUrl(HnUrl.APP_BASIC_HOME))
                .execute(new JsonCallback<HnHomeModel>() {
                    @Override
                    public void onRequestSuccess(HnHomeModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(HomeData, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(HomeData, errCode, msg);
                        }
                    }
                });
    }

    /**
     * 首页在玩列表
     */
    public void getHomeUserAtPlayData(int page,String sex) {
        OkGo.<HnHomeUserAtPlayModel>post(NetConstant.setHttpUrl(HnUrl.HOME_AT_PLAY_LIST))
                .params("gender",sex)
                .params("page",page+"")
                .params("pagesize","20")
                .execute(new JsonCallback<HnHomeUserAtPlayModel>() {
                    @Override
                    public void onRequestSuccess(HnHomeUserAtPlayModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(HomeUserData, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(HomeUserData, errCode, msg);
                        }
                    }
                });
    }

    public void getHomeUserData(int page,String sex,boolean online) {
        OkGo.<HnHomeUserModel>post(NetConstant.setHttpUrl(online?HnUrl.USER_USER_ONLINE:HnUrl.USER_USER_ATPLAY))
                .params("gender",sex)
                .params("page",page+"")
                .params("pagesize","20")
                .execute(new JsonCallback<HnHomeUserModel>() {
                    @Override
                    public void onRequestSuccess(HnHomeUserModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(HomeUserData, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(HomeUserData, errCode, msg);
                        }
                    }
                });
    }



    public synchronized void getCommunityTagData() {
        OkGo.<HnCommunityTagModel>post(NetConstant.setHttpUrl(HnUrl.USER_SHORTPOSTS_POSTTAG))
                .execute(new JsonCallback<HnCommunityTagModel>() {
                    @Override
                    public void onRequestSuccess(HnCommunityTagModel model, String response) {
                        if (model.getC() == 0) {
                            if (listener != null) {
                                listener.requestSuccess(Commnunity_Tag_List, "", model);
                            }
                        } else {
                            if (listener != null) {
                                listener.requestFail(Commnunity_Tag_List, model.getC(), model.getM());
                            }
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(Commnunity_Tag_List, errCode, msg);
                        }
                    }
                });

    }

    /**
     * 首页直播房分类
     */
    public synchronized void getLiveRoomCategory(boolean server){
        if (listener != null&&server){
            listener.requesting();
        }
        OkGo.<HnLiveRoomCategoryModel>post(NetConstant.setHttpUrl(HnUrl.LIVE_ROOM_CATEGORY))
                .isMultipart(true)
                .execute(new JsonCallback<HnLiveRoomCategoryModel>() {
                    @Override
                    public void onRequestSuccess(HnLiveRoomCategoryModel model, String response) {
                        if (listener != null){
                            listener.requestSuccess(LiveRoom_Category,server?"Y":"N",model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int code, String msg) {
                        if (listener != null) {
                            listener.requestFail(LiveRoom_Category, code, server?"Y":"N");
                        }
                    }
                });
    }

    /**
     * 首页直播间列表
     */
    public synchronized void getLiveRoomList(String category_id,int page){
        HnHashMap param = new HnHashMap();
        param.put("category_id", "-1");
        param.put("page", page + "");
        param.put("pagesize", "20");
        OkGo.<HnLiveRoomModel>post(NetConstant.setHttpUrl(HnUrl.LIVE_ROOM_LIST))
                .params(param)
                .isMultipart(true)
                .execute(new JsonCallback<HnLiveRoomModel>() {
                    @Override
                    public void onRequestSuccess(HnLiveRoomModel model, String response) {
                        if (listener != null){
                            listener.requestSuccess(LiveRoom_List,"",model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int code, String msg) {
                        if (listener != null) {
                            listener.requestFail(LiveRoom_List, code, msg);
                        }
                    }
                });
    }

    public synchronized void getHomeRecommendHotChatList(){
        OkGo.<HnHomeRecommendHotChatModel>post(NetConstant.setHttpUrl(HnUrl.HOME_RECOMMEND_HOT_CHAT))
                .isMultipart(true)
                .execute(new JsonCallback<HnHomeRecommendHotChatModel>() {
                    @Override
                    public void onRequestSuccess(HnHomeRecommendHotChatModel model, String response) {
                        if (listener != null){
                            listener.requestSuccess(Home_Hot_Chat,"",model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int code, String msg) {
                        if (listener != null) {
                            listener.requestFail(Home_Hot_Chat, code, msg);
                        }
                    }
                });
    }

    public void getDayRankLiveData() {
        HnHashMap param = new HnHashMap();
        param.put("type", "daily_list");
        OkGo.<HnRankPartyOrLiveModel>post(NetConstant.setHttpUrl(HnUrl.LIVE_RANK_LIVERANKINGLIST))
                .params(param)
                .isMultipart(true)
                .execute(new JsonCallback<HnRankPartyOrLiveModel>() {
                    @Override
                    public void onRequestSuccess(HnRankPartyOrLiveModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(Home_Live_Rank, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(Home_Live_Rank, errCode, msg);
                        }
                    }
                });
    }
    public synchronized void getHomeRecommendList(int page,String gender){
        OkGo.<HnHomeRecomdModel>post(NetConstant.setHttpUrl(HnUrl.HOME_USER_RECOMEND_INDEX))
                .params("page",page)
                .params("gender",gender)
                .params("has_quick_match","1")
                .isMultipart(true)
                .execute(new JsonCallback<HnHomeRecomdModel>() {
                    @Override
                    public void onRequestSuccess(HnHomeRecomdModel model, String response) {
                        if (listener != null){
                            listener.requestSuccess(Home_Recommend_Data,"",model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int code, String msg) {
                        if (listener != null) {
                            listener.requestFail(Home_Recommend_Data, code, msg);
                        }
                    }
                });
    }

    /**
     * 首页推荐房间
     * @param target_type
     * @param category_id
     */
    public synchronized void getHomeRecommendRoom(String target_type,String category_id,String pageId){
        if (listener != null){
            listener.requesting();
        }
        OkGo.<HnStringModel>post(NetConstant.setHttpUrl(HnUrl.HOME_LIVE_ROOM_GETHOTVALUEROOMID))
                .params("target_type",target_type)
                .params("category_id",category_id)
                .isMultipart(true)
                .execute(new JsonCallback<HnStringModel>() {
                    @Override
                    public void onRequestSuccess(HnStringModel model, String response) {
                        if (listener != null){
                            listener.requestSuccess(Home_Recommend_RoomId,pageId,model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int code, String msg) {
                        if (listener != null) {
                            listener.requestFail(Home_Recommend_RoomId, code, msg);
                        }
                    }
                });
    }


    public synchronized void getActivityCenterData(){
        if (listener != null){
            listener.requesting();
        }
        OkGo.<HnMyActivityCenterModel>post(NetConstant.setHttpUrl(HnUrl.HOME_ACTIVITY_CENTER))
                .isMultipart(true)
                .execute(new JsonCallback<HnMyActivityCenterModel>() {
                    @Override
                    public void onRequestSuccess(HnMyActivityCenterModel model, String response) {
                        if (listener != null){
                            listener.requestSuccess(Home_My_Activity_Center,response,model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int code, String msg) {
                        if (listener != null) {
                            listener.requestFail(Home_My_Activity_Center, code, msg);
                        }
                    }
                });
    }

    private final String CACHE_HOME_RECOMMEND_FUN = "CACHE_HOME_RECOMMEND_FUN";

    public synchronized void getHomeSkillFun(){
//        if (Hawk.contains(CACHE_HOME_RECOMMEND_FUN)){
//            //已经有缓存
//            HnHomeSkillFunModel model = Hawk.get(CACHE_HOME_RECOMMEND_FUN);
//            if (listener != null){
//                listener.requestSuccess(Home_Skill_Fun,"",model);
//            }
//            getHomeSkillFunData(false);
//        }else {
        getHomeSkillFunDataV3();
//            getHomeSkillFunData(true);
//        }
    }

    public synchronized void getHomeSkillFunData(boolean should_call_back){
        OkGo.<HnHomeSkillFunModel>post(NetConstant.setHttpUrl(HnUrl.V3_TECHNICIAN_SKILL_HOME))
                .params("has_new_market", "Y")
                .isMultipart(true)
                .execute(new JsonCallback<HnHomeSkillFunModel>() {
                    @Override
                    public void onRequestSuccess(HnHomeSkillFunModel model, String response) {
                        if (should_call_back){
                            if (listener != null){
                                listener.requestSuccess(Home_Skill_Fun,"",model);
                            }
                        }
                    }

                    @Override
                    public void onRequestFailure(int code, String msg) {
                        if (listener != null) {
                            listener.requestFail(Home_Skill_Fun, code, msg);
                        }
                    }
                });
    }

    public synchronized void getHomeSkillFunDataV3() {
        OkGo.<HnHomeSkillFunModel>post(NetConstant.setHttpUrl(HnUrl.SKILL_HOME_V3))
                .params("has_new_market", "Y")
                .isMultipart(true)
                .execute(new JsonCallback<HnHomeSkillFunModel>() {
                    @Override
                    public void onRequestSuccess(HnHomeSkillFunModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(Home_Skill_Fun, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int code, String msg) {
                        if (listener != null) {
                            listener.requestFail(Home_Skill_Fun, code, msg);
                        }
                    }
                });
    }

    public synchronized void getHomeSkillFunDataNew() {
        OkGo.<HnHomeSkillFunNewModel>post(NetConstant.setHttpUrl(HnUrl.HOME_SKILL_NEW))
                .isMultipart(true)
                .execute(new JsonCallback<HnHomeSkillFunNewModel>() {
                    @Override
                    public void onRequestSuccess(HnHomeSkillFunNewModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(Home_Skill_Fun_NEW, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int code, String msg) {
                        if (listener != null) {
                            listener.requestFail(Home_Skill_Fun_NEW, code, msg);
                        }
                    }
                });
    }

    /**
     * @param type
     * 0=获取推荐标签(后台添加)
     * 1=获取更多标签(用户添加)
     * 2=获取所有标签
     * 3=获取使用过的标签(历史记录)
     * @param search_key
     */
    public synchronized void getCommunityTags(String type,String search_key){
        HnHashMap param = new HnHashMap();
        if (!TextUtils.isEmpty(type)){
            param.put("type",type);
        }
        if (!TextUtils.isEmpty(search_key)){
            param.put("search_key",search_key);
        }
        OkGo.<HnCommunityTagsModel>post(NetConstant.setHttpUrl(HnUrl.V3_HOME_HOT_TAG))
                .params(param)
                .isMultipart(true)
                .execute(new JsonCallback<HnCommunityTagsModel>() {
                    @Override
                    public void onRequestSuccess(HnCommunityTagsModel model, String response) {
                        if (listener != null){
                            listener.requestSuccess(V3_Commnunity_Tag_List,response,model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int code, String msg) {
                        if (listener != null) {
                            listener.requestFail(V3_Commnunity_Tag_List, code, msg);
                        }
                    }
                });
    }



    public void searchRoomData(String keyword, int page) {
        HnHashMap map = new HnHashMap();
        map.put("keyword", keyword);
        OkGo.<HnSearchResultRoomModel>post(NetConstant.setHttpUrl(HnUrl.SEARCH_RESULT_ROOM))
                .params(map)
                .isMultipart(true)
                .execute(new JsonCallback<HnSearchResultRoomModel>() {
                    @Override
                    public void onRequestSuccess(HnSearchResultRoomModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(HomeRoomList, keyword, model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(HomeRoomList, errCode, "");
                        }
                    }
                });
    }

    public void getHomeLive() {
//        HnLiveRoomModel model = new HnLiveRoomModel();
//        HnLiveRoomModel.DBean dBean = new HnLiveRoomModel.DBean();
//        List<HnLiveRoomModel.DBean.ListBean> listBeans = new ArrayList<>();
//        for (int i = 0; i < 20; i++) {
//            HnLiveRoomModel.DBean.ListBean listBean = new HnLiveRoomModel.DBean.ListBean();
//            listBean.setRoom_id("85");
//            listBean.setRoom_cover("https://tiantong-1259630769.image.myqcloud.com/image/20210826/1629945806155108.jpeg");
//            listBean.setLive_room_category_name("玩柚");
//            listBean.setLive_room_title("衡水的煎酿三宝的房间");
//            listBean.setUser_nickname("拉拉裤找我打理论");
//            listBean.setUser_gender("male");
//            listBean.setRoom_online_count("2");
//            listBean.setRoom_hot_sort("0");
//            listBean.setRoom_hot_value("0");
//            listBean.setLive_room_category_bg_image("https://tiantong-1259630769.image.myqcloud.com/image/20201119/1605776707474223.png");
//            listBean.setIn_pk_flg("Y");
//            listBean.setHaveBanner(false);
//            listBeans.add(listBean);
//        }
//        dBean.setList(listBeans);
//        model.setD(dBean);
//        if (listener != null) {
//            listener.requestSuccess(HomeLive, "", model);
//        }
        HnHashMap map = new HnHashMap();
        OkGo.<HnLiveRoomModel>post(NetConstant.setHttpUrl(HnUrl.HOME_LIVE))
                .params(map)
                .isMultipart(true)
                .execute(new JsonCallback<HnLiveRoomModel>() {
                    @Override
                    public void onRequestSuccess(HnLiveRoomModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(HomeLive, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(HomeLive, errCode, "");
                        }
                    }
                });
    }

    public void getHomeParty() {
//        HnHomeCateRoomModel model = new HnHomeCateRoomModel();
//        HnHomeCateRoomModel.DBean dBean = new HnHomeCateRoomModel.DBean();
//        List<HnHomeCateRoomModel.DBean.ListBean> listBeans = new ArrayList<>();
//        for (int i = 0;i < 6;i++){
//            HnHomeCateRoomModel.DBean.ListBean listBean = new HnHomeCateRoomModel.DBean.ListBean();
//            listBean.setRoom_id("109");
//            listBean.setRoom_number("55555");
//            listBean.setRoom_name("丽水的鱼蛋粉的房间");
//            listBean.setRoom_cover("https://tiantong-1259630769.image.myqcloud.com/image/20210301/1614574720704336.jpeg");
//            listBean.setRoom_auth_flg("N");
//            listBean.setRoom_live_model("free");
//            listBean.setRoom_open_flg("Y");
//            listBean.setRoom_online_count("1");
//            listBean.setRoom_category("circle");
//            listBean.setRoom_user_id("429");
//            listBean.setUser_role_flg("normal");
//            listBean.setUser_nickname("别偷我头像111");
//            listBean.setRoom_selection_flg("N");
//            listBean.setRoom_hot_reward_number("100");
//            listBean.setRoom_hot_value("0");
//            listBean.setRoom_party_category_id("7");
//            listBean.setPk_title("first_place");
//            listBean.setRoom_show_tag("first_sort");
//            List<String> list = new ArrayList<>();
//            list.add("https://tiantong-1259630769.image.myqcloud.com/image/2021/04/29/61356888c8.gif");
//            list.add("https://tiantong-1259630769.image.myqcloud.com/image/2021/04/29/61356888c8.gif");
//            list.add("https://tiantong-1259630769.image.myqcloud.com/image/2021/04/29/61356888c8.gif");
//            listBean.setRoom_seat_list(list);
//            listBean.setIn_pk_flg("Y");
//            listBeans.add(listBean);
//        }
//        dBean.setList(listBeans);
//        model.setD(dBean);
//        if (listener != null) {
//            listener.requestSuccess(HomeParty, "", model);
//        }

        HnHashMap map = new HnHashMap();
        OkGo.<HnHomeCateRoomModel>post(NetConstant.setHttpUrl(HnUrl.HOME_PARTY))
                .params(map)
                .isMultipart(true)
                .execute(new JsonCallback<HnHomeCateRoomModel>() {
                    @Override
                    public void onRequestSuccess(HnHomeCateRoomModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(HomeParty, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(HomeParty, errCode, "");
                        }
                    }
                });
    }

    public void getSkillHomePage() {
        OkGo.<HnHomeSkillPageModel>post(NetConstant.setHttpUrl(HnUrl.SKILL_HOME_PAGE))
                .isMultipart(true)
                .execute(new JsonCallback<HnHomeSkillPageModel>() {
                    @Override
                    public void onRequestSuccess(HnHomeSkillPageModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(HomeSkill, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(HomeSkill, errCode, "");
                        }
                    }
                });
    }
    public void getUserRegressionRewards() {
        OkGo.<HnUserRegressionRewardsModel>post(NetConstant.setHttpUrl(HnUrl.RECALL_REWARD))
                .isMultipart(true)
                .execute(new JsonCallback<HnUserRegressionRewardsModel>() {
                    @Override
                    public void onRequestSuccess(HnUserRegressionRewardsModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(Home_UserRegressionRewards, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(Home_UserRegressionRewards, errCode, "");
                        }
                    }
                });
    }
}
