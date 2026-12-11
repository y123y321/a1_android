package com.rance.chatui;

import com.rance.chatui.enity.IMessage;

/**
 * Copyright (C) 2018,  All rights reserved.
 * 项目名称：IMLib
 * 类描述：
 * 创建人：kevinxie
 * 创建时间：2018/2/5 16:37
 * 修改人：
 * 修改时间：2018/2/5 16:37
 * 修改备注：
 * Version:  1.0.0
 */

public interface ChatController {
    void loadChatLog(boolean isLoadMore);

    IMessage onSendTextMsg(String content,boolean mTopSelect);

    IMessage onSendSayHiMsg(String content);

    IMessage onSendImgMsg(String imgPath,boolean isEmotion);
    IMessage onSendEmotionMsg(String imgPath,String emotionId);

    IMessage onSendVideoMsg(String videoPath,String cover,boolean onDestory);

    IMessage onSendVoiceMsg(long time, String filePath);



    void onDeleteMsg(int position);

    void onRevokeMsg(int position);

    void resendMsg(int position);

    void onAvatarClick(int position);

    void onShowGiftDialog();
    void onFollowUser();
    void enterRoom(String roomId);

    void onSkillOrder(int position,int click ,String orderId,boolean toDetail);

    void onMusicTeam(String roomId);

    void onCallVoice();

    void onRelationAccept(String intimacy_log_id,int position);
    void onRelationRefuse(String intimacy_log_id,int position);

    void onRelationSplitAccept(String intimacy_log_id, int position);

    void onRelationSplitRefuse(String intimacy_log_id, int position);
}
