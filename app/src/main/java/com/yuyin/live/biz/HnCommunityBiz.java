package com.yuyin.live.biz;


import android.text.TextUtils;

import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.okgocallback.HnHashMap;
import com.hn.library.config.HnUrl;
import com.hn.library.config.NetConstant;
import com.reslibrarytwo.model.BaseResponseModel;
import com.hn.library.okgocallback.JsonCallback;
import com.reslibrarytwo.model.HnCommunityCommentModle;
import com.reslibrarytwo.model.HnCommunityCommentReplyModel;
import com.reslibrarytwo.model.HnCommunityDetailModel;
import com.reslibrarytwo.model.HnCommunityFunModel;
import com.reslibrarytwo.model.HnCommunityListModel;
import com.reslibrarytwo.model.HnCommunityMessageModel;
import com.reslibrarytwo.model.HnCommunityMyCommentModel;
import com.reslibrarytwo.model.HnCommunityRewardPeopleModel;
import com.reslibrarytwo.model.HnCommunitySendCommentModel;
import com.reslibrarytwo.model.HnCommunityTagModel;
import com.reslibrarytwo.model.HnCommunityTipModel;
import com.reslibrarytwo.model.HnCommunityZanPeopleModel;
import com.lzy.okgo.OkGo;
import com.reslibrarytwo.model.HnDynamicsMoodModel;
import com.reslibrarytwo.model.HnHomeFollowModel;
import com.reslibrarytwo.model.HnHomeFollowOnlineModel;

import java.util.ArrayList;
import java.util.List;


/**
 * Copyright (C) 2017,  All rights reserved.
 * 项目名称：youbo
 * 类描述：业务逻辑类，用于首页界面的网络请求以及业务逻辑
 * 创建人：mj
 * 创建时间：2017/9/13 13:54
 * 修改人：Administrator
 * 修改时间：2017/9/13 13:54
 * 修改备注：
 * Version:  1.0.0
 */
public class HnCommunityBiz {
    // 'hot(热门)', 'time(时间)', 'selection(精选)', 'collect(收藏)', 'like(点赞)', 'follow(关注)' ,'mine(自己发的)','其他用户id'
    public static final String CommunityHot = "hot";//热门
    public static final String CommunityNew = "time";//最新
    public static final String CommunityFollow = "follow";//关注
    public static final String CommunitySelection = "selection";//精选
    public static final String CommunityCollect = "collect";//收藏
    public static final String CommunityLike = "like";//点赞
    public static final String CommunitySearch = "search";//搜索
    public static final String CommunityMine = "mine";//自己发的


    public static final String CommunityTipHot = CommunitySelection;//自己发的
    public static final String CommunityTipNew = CommunityNew;//自己发的


    public final String Commnunity_List = "Commnunity_List";//动态列表
    public final String Commnunity_Tag_List = "Commnunity_Tag_List";//动态列表
    public final String Commnunity_Zan = "Commnunity_Zan";//动态点赞
    public final String Commnunity_CommentList = "Commnunity_CommentList";//动态评论
    public final String Commnunity_Detail = "Commnunity_Detail";//动态详情
    public final String Commnunity_Collect = "Commnunity_Collect";//动态收藏
    public final String Commnunity_AddComment = "Commnunity_AddComment";//动态评论
    public final String Commnunity_CommentZan = "Commnunity_CommentZan";//评论点赞
    public final String Commnunity_CommentReplyList = "Commnunity_CommentReplyList";//评论回复列表
    public final String Commnunity_AddCommentReply = "Commnunity_AddCommentReply";//评论回复
    public final String Commnunity_ZanPeopleList = "Commnunity_ZanPeopleList";//帖子点赞列表
    public final String Commnunity_RewardPeopleList = "Commnunity_RewardPeopleList";//帖子打赏列表
    public final String Commnunity_Publish = "Commnunity_Publish";//帖子发布
    public final String Commnunity_MyCommentList = "Commnunity_MyCommentList";//帖子我的评论列表
    public final String Commnunity_Delete = "Commnunity_Delete";//帖子删除
    public final String Commnunity_Comment_Delete = "Commnunity_Comment_Delete";//帖子评论删除
    public final String Commnunity_CommentReply_Delete = "Commnunity_CommentReply_Delete";//回复评论删除
    public final String Commnunity_Message = "Commnunity_Message";//动态消息
    public final String Commnunity_FunDialog = "Commnunity_FunDialog";//动态更多功能弹窗

    public final String Commnunity_Tip = "Commnunity_Tip";//动态标签
    public final String Commnunity_Add_Tip = "Commnunity_Add_Tip";//添加标签
    public final String Commnunity_Delete_Tip = "Commnunity_Delete_Tip";//添加标签
    public final String Commnunity_MOOD_CONFIG = "Commnunity_Mood_Config";//发布动态拿到表情配置

    public final String HomeFollow = "HomeFollow";//首页关注
    public final String HomeFollowOnline = "HomeFollowOnline";//首页关注在线列表
    public final String CommunityCancelRecommend = "CommunityCancelRecommend";//超管取消推荐


    private BaseRequestStateListener listener;

    public HnCommunityBiz(BaseActivity context) {
    }

    public void setBaseRequestStateListener(BaseRequestStateListener listener) {
        this.listener = listener;
    }


    /**
     * 获取动态
     * 'hot(热门)', 'time(时间)', 'selection(精选)', 'collect(收藏)', 'like(点赞)', 'follow(关注)'
     */
    public synchronized void getCommunityData(int page, String type) {
        getCommunityData(page, type, null, false, null);
    }

    public synchronized void getCommunityData(int page, final String type, String searchKey, boolean tag) {
        getCommunityData(page, type, tag ? null : searchKey, false, tag ? searchKey : null);
    }

    public synchronized void getCommunityData(int page, final String type, String searchKey, boolean voice, String tagId) {
        HnHashMap param = new HnHashMap();
        param.put("page", page + "");
        param.put("pagesize", "20");
        param.put("position", type);
        if (!TextUtils.isEmpty(searchKey)) {
            param.put("search_key", searchKey);
        }
        if (!TextUtils.isEmpty(tagId)) {
            param.put("tag_id", tagId);
        }

        param.put("user_voice_flg", voice ? "Y" : "N");
        OkGo.<HnCommunityListModel>post(NetConstant.setHttpUrl(HnUrl.USER_SHORTPOSTS_INDEX))
                .params(param)
                .isMultipart(true)
                .execute(new JsonCallback<HnCommunityListModel>() {
                    @Override
                    public void onRequestSuccess(HnCommunityListModel model, String response) {
                        if (model.getC() == 0) {
                            if (listener != null) {
                                listener.requestSuccess(Commnunity_List, type, model);
                            }
                        } else {
                            if (listener != null) {
                                listener.requestFail(Commnunity_List, model.getC(), model.getM());
                            }
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(Commnunity_List, errCode, msg);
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
     * 动态点赞
     * 是否为点赞 Y为点赞 N为取消
     */
    public synchronized void setCommunityZan(final String postId, String type, final int position) {
        HnHashMap param = new HnHashMap();
        param.put("posts_id", postId);
        param.put("is_like", type);
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.USER_SHORTPOSTS_LIKE))
                .params(param)
                .isMultipart(true)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (model.getC() == 0) {
                            if (listener != null) {
                                listener.requestSuccess(Commnunity_Zan, postId, position);
                            }
                        } else {
                            if (listener != null) {
                                listener.requestFail(Commnunity_Zan, model.getC(), model.getM());
                            }
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(Commnunity_Zan, errCode, msg);
                        }
                    }
                });

    }

    /**
     * 动态评论
     */
    public synchronized void getCommunityCommentList(int page, final String postId) {
        HnHashMap param = new HnHashMap();
        param.put("posts_id", postId);
        param.put("page", page + "");
        param.put("pagesize", "20");
        OkGo.<HnCommunityCommentModle>post(NetConstant.setHttpUrl(HnUrl.USER_SHORTPOSTS_COMMENTLIST))
                .params(param)
                .isMultipart(true)
                .execute(new JsonCallback<HnCommunityCommentModle>() {
                    @Override
                    public void onRequestSuccess(HnCommunityCommentModle model, String response) {
                        if (model.getC() == 0) {
                            if (listener != null) {
                                listener.requestSuccess(Commnunity_CommentList, postId, model);
                            }
                        } else {
                            if (listener != null) {
                                listener.requestFail(Commnunity_CommentList, model.getC(), model.getM());
                            }
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(Commnunity_CommentList, errCode, msg);
                        }
                    }
                });

    }

    /**
     * 动态详情
     */
    public synchronized void getCommunityDetail(final String postId, boolean isAddWatchNum) {
        HnHashMap param = new HnHashMap();
        param.put("posts_id", postId);
        param.put("is_new", isAddWatchNum ? "Y" : "N");//是否需要增加观看数允许值: 'Y', 'N'
        OkGo.<HnCommunityDetailModel>post(NetConstant.setHttpUrl(HnUrl.USER_SHORTPOSTS_DETAIL))
                .params(param)
                .isMultipart(true)
                .execute(new JsonCallback<HnCommunityDetailModel>() {
                    @Override
                    public void onRequestSuccess(HnCommunityDetailModel model, String response) {
                        if (model.getC() == 0) {
                            if (listener != null) {
                                listener.requestSuccess(Commnunity_Detail, postId, model);
                            }
                        } else {
                            if (listener != null) {
                                listener.requestFail(Commnunity_Detail, model.getC(), model.getM());
                            }
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(Commnunity_Detail, errCode, msg);
                        }
                    }
                });

    }

    /**
     * 动态收藏
     * 是否为收藏 Y为收藏 N为取消收藏
     */
    public synchronized void setCommunityCollect(final String postId, String isCollect, final int position) {
        HnHashMap param = new HnHashMap();
        param.put("posts_id", postId);
        param.put("is_collect", isCollect);
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.USER_SHORTPOSTS_COLLECT))
                .params(param)
                .isMultipart(true)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (model.getC() == 0) {
                            if (listener != null) {
                                listener.requestSuccess(Commnunity_Collect, postId, position);
                            }
                        } else {
                            if (listener != null) {
                                listener.requestFail(Commnunity_Collect, model.getC(), model.getM());
                            }
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(Commnunity_Collect, errCode, msg);
                        }
                    }
                });

    }

    /**
     * 动态评论
     */
    public synchronized void addCommunityComment(final String postId, String content) {
        HnHashMap param = new HnHashMap();
        param.put("posts_id", postId);
        param.put("content", content);
        OkGo.<HnCommunitySendCommentModel>post(NetConstant.setHttpUrl(HnUrl.USER_SHORTPOSTS_ADDCOMMENT))
                .params(param)
                .isMultipart(true)
                .execute(new JsonCallback<HnCommunitySendCommentModel>() {
                    @Override
                    public void onRequestSuccess(HnCommunitySendCommentModel model, String response) {
                        if (model.getC() == 0) {
                            if (listener != null) {
                                listener.requestSuccess(Commnunity_AddComment, postId, model);
                            }
                        } else {
                            if (listener != null) {
                                listener.requestFail(Commnunity_AddComment, model.getC(), model.getM());
                            }
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(Commnunity_AddComment, errCode, msg);
                        }
                    }
                });

    }


    /**
     * 评论点赞
     */
    public synchronized void addCommunityCommentZan(final String comment_id, String is_like, final int position) {
        HnHashMap param = new HnHashMap();
        param.put("comment_id", comment_id);
        param.put("is_like", is_like);
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.USER_SHORTPOSTS_LIKECOMMENT))
                .params(param)
                .isMultipart(true)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (model.getC() == 0) {
                            if (listener != null) {
                                listener.requestSuccess(Commnunity_CommentZan, comment_id, position);
                            }
                        } else {
                            if (listener != null) {
                                listener.requestFail(Commnunity_CommentZan, model.getC(), model.getM());
                            }
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(Commnunity_CommentZan, errCode, msg);
                        }
                    }
                });

    }

    /**
     * 评论回复列表
     */
    public synchronized void getCommunityCommentReplyList(int page, final String comment_id) {
        HnHashMap param = new HnHashMap();
        param.put("comment_id", comment_id);
        param.put("page", page + "");
        param.put("pagesize", "20");
        OkGo.<HnCommunityCommentReplyModel>post(NetConstant.setHttpUrl(HnUrl.USER_SHORTPOSTS_REPLYLIST))
                .params(param)
                .isMultipart(true)
                .execute(new JsonCallback<HnCommunityCommentReplyModel>() {
                    @Override
                    public void onRequestSuccess(HnCommunityCommentReplyModel model, String response) {
                        if (model.getC() == 0) {
                            if (listener != null) {
                                listener.requestSuccess(Commnunity_CommentReplyList, comment_id, model);
                            }
                        } else {
                            if (listener != null) {
                                listener.requestFail(Commnunity_CommentReplyList, model.getC(), model.getM());
                            }
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(Commnunity_CommentReplyList, errCode, msg);
                        }
                    }
                });

    }

    /**
     * 动态回复评论
     */

    public synchronized void addCommunityCommentReply(String content, final String comment_id, String posts_id) {
        addCommunityCommentReply(content, comment_id, posts_id, null);
    }

    public synchronized void addCommunityCommentReply(String content, final String comment_id, String posts_id, String atUserId) {
        HnHashMap param = new HnHashMap();
        param.put("comment_id", comment_id);
        param.put("posts_id", posts_id);
        param.put("content", content);
        if (!TextUtils.isEmpty(atUserId)) {
            param.put("at_user_id", atUserId);
        }
        OkGo.<HnCommunitySendCommentModel>post(NetConstant.setHttpUrl(HnUrl.USER_SHORTPOSTS_ADDCOMMENT))
                .params(param)
                .isMultipart(true)
                .execute(new JsonCallback<HnCommunitySendCommentModel>() {
                    @Override
                    public void onRequestSuccess(HnCommunitySendCommentModel model, String response) {
                        if (model.getC() == 0) {
                            if (listener != null) {
                                listener.requestSuccess(Commnunity_AddCommentReply, comment_id, model);
                            }
                        } else {
                            if (listener != null) {
                                listener.requestFail(Commnunity_AddCommentReply, model.getC(), model.getM());
                            }
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(Commnunity_AddCommentReply, errCode, msg);
                        }
                    }
                });

    }

    /**
     * 动态点赞列表
     */
    public synchronized void getCommunityZanPeople(int page, final String posts_id) {
        HnHashMap param = new HnHashMap();
        param.put("posts_id", posts_id);
        param.put("page", page + "");
        param.put("pagesize", "80");
        OkGo.<HnCommunityZanPeopleModel>post(NetConstant.setHttpUrl(HnUrl.USER_SHORTPOSTS_LIKELIST))
                .params(param)
                .isMultipart(true)
                .execute(new JsonCallback<HnCommunityZanPeopleModel>() {
                    @Override
                    public void onRequestSuccess(HnCommunityZanPeopleModel model, String response) {
                        if (model.getC() == 0) {
                            if (listener != null) {
                                listener.requestSuccess(Commnunity_ZanPeopleList, posts_id, model);
                            }
                        } else {
                            if (listener != null) {
                                listener.requestFail(Commnunity_ZanPeopleList, model.getC(), model.getM());
                            }
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(Commnunity_ZanPeopleList, errCode, msg);
                        }
                    }
                });

    }

    /**
     * 动态打赏列表
     */
    public synchronized void getCommunityRewardPeople(int page, final String posts_id) {
        HnHashMap param = new HnHashMap();
        param.put("posts_id", posts_id);
        param.put("page", page == -1 ? "1" : (page + ""));
        param.put("pagesize", page == -1 ? "6" : "20");
        OkGo.<HnCommunityRewardPeopleModel>post(NetConstant.setHttpUrl(HnUrl.USER_SHORTPOSTS_GIFTLIST_NEW))
                .params(param)
                .isMultipart(true)
                .execute(new JsonCallback<HnCommunityRewardPeopleModel>() {
                    @Override
                    public void onRequestSuccess(HnCommunityRewardPeopleModel model, String response) {
                        if (model.getC() == 0) {
                            if (listener != null) {
                                listener.requestSuccess(Commnunity_RewardPeopleList, posts_id, model);
                            }
                        } else {
                            if (listener != null) {
                                listener.requestFail(Commnunity_RewardPeopleList, model.getC(), model.getM());
                            }
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(Commnunity_RewardPeopleList, errCode, msg);
                        }
                    }
                });

    }

    /**
     * 动态我的评论
     */
    public synchronized void getCommunityMyComment(int page) {
        HnHashMap param = new HnHashMap();
        param.put("page", page + "");
        param.put("pagesize", "20");
        OkGo.<HnCommunityMyCommentModel>post(NetConstant.setHttpUrl(HnUrl.USER_SHORTPOSTS_MYCOMMENT))
                .params(param)
                .isMultipart(true)
                .execute(new JsonCallback<HnCommunityMyCommentModel>() {
                    @Override
                    public void onRequestSuccess(HnCommunityMyCommentModel model, String response) {
                        if (model.getC() == 0) {
                            if (listener != null) {
                                listener.requestSuccess(Commnunity_MyCommentList, "", model);
                            }
                        } else {
                            if (listener != null) {
                                listener.requestFail(Commnunity_MyCommentList, model.getC(), model.getM());
                            }
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(Commnunity_MyCommentList, errCode, msg);
                        }
                    }
                });

    }

    /**
     * 动态删除
     */
    public synchronized void getCommunityDelete(final String posts_id, final int position) {
        HnHashMap param = new HnHashMap();
        param.put("posts_id", posts_id);
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.USER_SHORTPOSTS_DELETE))
                .params(param)
                .isMultipart(true)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (model.getC() == 0) {
                            if (listener != null) {
                                listener.requestSuccess(Commnunity_Delete, posts_id, position);
                            }
                        } else {
                            if (listener != null) {
                                listener.requestFail(Commnunity_Delete, model.getC(), model.getM());
                            }
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(Commnunity_Delete, errCode, msg);
                        }
                    }
                });

    }


    /**
     * 发布动态
     *
     * @param mood_id      动态心情ID
     * @param post_content 文字内容
     * @param post_type    动态类型   'word(纯文字)', 'video(带视频)', 'image(带图片)'
     * @param images       图片地址 半角逗号分隔 最多9张
     * @param video        视频地址
     * @param position     定位
     */
    public synchronized void setCommunityPublish(String mood_id, String post_content, String post_type, String images, String video, String position, List<String> tips) {
        HnHashMap map = new HnHashMap();
        map.put("post_content", post_content);
        map.put("post_type", post_type);
        if (!TextUtils.isEmpty(images))
            map.put("images", images);
        if (!TextUtils.isEmpty(video))
            map.put("video", video);
        if (!TextUtils.isEmpty(mood_id))
            map.put("mood_id", mood_id);

        map.put("position", position);
        if (tips.size() > 0) {
            map.put("tags", TextUtils.join(",", tips));
        }

        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.USER_SHORTPOSTS_ADD))
                .params(map)
                .isMultipart(true)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (model.getC() == 0) {
                            if (listener != null) {
                                listener.requestSuccess(Commnunity_Publish, null, model);
                            }
                        } else {
                            if (listener != null) {
                                listener.requestFail(Commnunity_Publish, model.getC(), model.getM());
                            }
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(Commnunity_Publish, errCode, msg);
                        }
                    }
                });

    }


    /**
     * 删除我的评论
     */
    public synchronized void getCommunityCommentDelete(final String comment_id, final int position) {
        HnHashMap param = new HnHashMap();
        param.put("comment_id", comment_id);
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.USER_SHORTPOSTS_DELETECOMMENT))
                .params(param)
                .isMultipart(true)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (model.getC() == 0) {
                            if (listener != null) {
                                listener.requestSuccess(Commnunity_Comment_Delete, comment_id, position);
                            }
                        } else {
                            if (listener != null) {
                                listener.requestFail(Commnunity_Comment_Delete, model.getC(), model.getM());
                            }
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(Commnunity_Comment_Delete, errCode, msg);
                        }
                    }
                });

    }

    /**
     * 删除我的回复评论
     */
    public synchronized void getCommunityCommentReplyDelete(final String reply_id, final int position) {
        HnHashMap param = new HnHashMap();
        param.put("reply_id", reply_id);
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.USER_SHORTPOSTS_DELETEREPLY))
                .params(param)
                .isMultipart(true)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (model.getC() == 0) {
                            if (listener != null) {
                                listener.requestSuccess(Commnunity_CommentReply_Delete, reply_id, position);
                            }
                        } else {
                            if (listener != null) {
                                listener.requestFail(Commnunity_CommentReply_Delete, model.getC(), model.getM());
                            }
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(Commnunity_CommentReply_Delete, errCode, msg);
                        }
                    }
                });

    }

    /**
     * 我的动态消息
     */
    public synchronized void getCommunityMessage(int page) {
        HnHashMap param = new HnHashMap();
        param.put("page", page + "");
        param.put("pagesize", "10");
        OkGo.<HnCommunityMessageModel>post(NetConstant.setHttpUrl(HnUrl.USER_SHORTPOSTS_MESSAGE))
                .params(param)
                .isMultipart(true)
                .execute(new JsonCallback<HnCommunityMessageModel>() {
                    @Override
                    public void onRequestSuccess(HnCommunityMessageModel model, String response) {
                        if (model.getC() == 0) {
                            if (listener != null) {
                                listener.requestSuccess(Commnunity_Message, "", model);
                            }
                        } else {
                            if (listener != null) {
                                listener.requestFail(Commnunity_Message, model.getC(), model.getM());
                            }
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(Commnunity_Message, errCode, msg);
                        }
                    }
                });

    }

    /**
     * 动态弹窗获取是否关注收藏
     */
    public synchronized void getCommunityFunDialog(String postId) {
        HnHashMap param = new HnHashMap();
        param.put("posts_id", postId);
        OkGo.<HnCommunityFunModel>post(NetConstant.setHttpUrl(HnUrl.USER_SHORTPOSTS_SIMPLEDETAIL))
                .params(param)
                .isMultipart(true)
                .execute(new JsonCallback<HnCommunityFunModel>() {
                    @Override
                    public void onRequestSuccess(HnCommunityFunModel model, String response) {
                        if (model.getC() == 0) {
                            if (listener != null) {
                                listener.requestSuccess(Commnunity_FunDialog, "", model);
                            }
                        } else {
                            if (listener != null) {
                                listener.requestFail(Commnunity_FunDialog, model.getC(), model.getM());
                            }
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(Commnunity_FunDialog, errCode, msg);
                        }
                    }
                });

    }

    /**
     * 获取标签
     *
     * @param type
     * @param searchKey
     */
    public synchronized void getCommunityTip(String type, String searchKey) {
        HnHashMap param = new HnHashMap();
        param.put("type", type);
        if (!TextUtils.isEmpty(searchKey))
            param.put("search_key", searchKey);
        OkGo.<HnCommunityTipModel>post(NetConstant.setHttpUrl(HnUrl.USER_SHORTPOSTS_GETTAG))
                .params(param)
                .isMultipart(true)
                .execute(new JsonCallback<HnCommunityTipModel>() {
                    @Override
                    public void onRequestSuccess(HnCommunityTipModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(Commnunity_Tip, type, model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(Commnunity_Tip, errCode, msg);
                        }
                    }
                });

    }

    /**
     * 创建标签
     */
    public synchronized void addCommunityTip(String key) {
        HnHashMap param = new HnHashMap();
        param.put("content", key);
        OkGo.<HnCommunityTipModel>post(NetConstant.setHttpUrl(HnUrl.USER_SHORTPOSTS_ADDTAG))
                .params(param)
                .isMultipart(true)
                .execute(new JsonCallback<HnCommunityTipModel>() {
                    @Override
                    public void onRequestSuccess(HnCommunityTipModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(Commnunity_Add_Tip, key, model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(Commnunity_Add_Tip, errCode, msg);
                        }
                    }
                });

    }

    public synchronized void deleteCommunityTip() {
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.USER_SHORTPOSTS_DELETETAG))
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(Commnunity_Delete_Tip, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(Commnunity_Delete_Tip, errCode, msg);
                        }
                    }
                });

    }

    /**
     * 首页关注
     */
    public synchronized void getHomeFollowList() {
        OkGo.<HnHomeFollowModel>post(NetConstant.setHttpUrl(HnUrl.HOME_FOLLOW))
                .execute(new JsonCallback<HnHomeFollowModel>() {
                    @Override
                    public void onRequestSuccess(HnHomeFollowModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(HomeFollow, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int code, String msg) {
                        if (listener != null) {
                            listener.requestFail(HomeFollow, code, msg);
                        }
                    }
                });
    }

    /**
     * 首页关注
     */
    public synchronized void getHomeAttentionOnlineList(int page) {
        OkGo.<HnHomeFollowOnlineModel>post(NetConstant.setHttpUrl(HnUrl.V3_ATTENTION_FOLLOW_LIST))
                .params("page", page + "")
                .params("pagesize", "200")
                .isMultipart(true)
                .execute(new JsonCallback<HnHomeFollowOnlineModel>() {
                    @Override
                    public void onRequestSuccess(HnHomeFollowOnlineModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(HomeFollowOnline, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int code, String msg) {
                        if (listener != null) {
                            listener.requestFail(HomeFollowOnline, code, msg);
                        }
                    }
                });
    }

    /**
     * 超管取消推荐
     */
    public synchronized void masterCancelRecommend(String posts_id, String cancel_flg) {
        OkGo.<HnHomeFollowOnlineModel>post(NetConstant.setHttpUrl(HnUrl.V3_COMMUNITY_CANCEL_RECOMMEND))
                .params("posts_id", posts_id)
                .params("cancel_flg", cancel_flg)
                .isMultipart(true)
                .execute(new JsonCallback<HnHomeFollowOnlineModel>() {
                    @Override
                    public void onRequestSuccess(HnHomeFollowOnlineModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(CommunityCancelRecommend, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int code, String msg) {
                        if (listener != null) {
                            listener.requestFail(CommunityCancelRecommend, code, msg);
                        }
                    }
                });
    }

    /**
     * 获取发布动态时候的表情配置
     */
    public synchronized void getCommunityMood() {
        if (listener != null) {
            listener.requesting();
        }
        OkGo.<HnDynamicsMoodModel>post(NetConstant.setHttpUrl(HnUrl.USER_SHORTPOSTS_MOODCONFIG))
                .execute(new JsonCallback<HnDynamicsMoodModel>() {
                    @Override
                    public void onRequestSuccess(HnDynamicsMoodModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(Commnunity_MOOD_CONFIG, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int code, String msg) {
                        if (listener != null) {
                            listener.requestFail(Commnunity_MOOD_CONFIG, code, msg);
                        }
                    }
                });
    }


}
