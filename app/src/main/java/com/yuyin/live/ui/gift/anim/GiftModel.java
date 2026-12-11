package com.yuyin.live.ui.gift.anim;

import android.text.TextUtils;

import com.yuyin.live.room.entity.HnRoomImGiftMsgEntity;

/**
 * ClassName: GiftModel
 * Description  礼物模型
 * Auther lijun lee mingyangnc@163.com
 * Date 2016/6/23 10:59
 */
public class GiftModel {

    private String giftId;

    private String giftName;

    private String otherName;
    private String otherId;

    private int giftCuont;
    private int giftBaseNum;

    private String giftPic;

    private String sendUserId;

    private String sendUserName;

    private String sendUserPic;

    private HnRoomImGiftMsgEntity.DataBean entity;
    private boolean haveAnim;
    private boolean isBox=false;

    private String intimacy_relation;

    public String getIntimacy_relation() {
        return intimacy_relation;
    }

    public void setIntimacy_relation(String intimacy_relation) {
        this.intimacy_relation = intimacy_relation;
    }

    public static GiftModel create(String giftId, String giftName, int giftCont, String giftPic, String sendUserId,
                                   String sendUserName, String sendUserPic, String otherName, String otherId,
                                   HnRoomImGiftMsgEntity.DataBean entity, boolean haveAnim, boolean isBox, String intimacy_relation) {
        GiftModel giftModel = new GiftModel();
        giftModel.setGiftId(giftId);
        giftModel.setGiftName(giftName);
        giftModel.setGiftCuont(giftCont);
        giftModel.setGiftPic(giftPic);
        giftModel.setSendUserId(sendUserId);
        giftModel.setSendUserName(sendUserName);
        giftModel.setOtherName(otherName);
        giftModel.setSendUserPic(sendUserPic);
        giftModel.setOtherId(otherId);
        giftModel.setGiftBaseNum(giftCont);
        giftModel.setEntity(entity);
        giftModel.setHaveAnim(haveAnim);
        giftModel.setBox(isBox);
        giftModel.setIntimacy_relation(intimacy_relation);
        return giftModel;
    }

    public static GiftModel create(String giftId, String giftName, int giftCont, String giftPic, String sendUserId,
                                   String sendUserName, String sendUserPic, String otherName, String otherId,
                                   HnRoomImGiftMsgEntity.DataBean entity, boolean haveAnim,boolean isBox) {
        GiftModel giftModel = new GiftModel();
        giftModel.setGiftId(giftId);
        giftModel.setGiftName(giftName);
        giftModel.setGiftCuont(giftCont);
        giftModel.setGiftPic(giftPic);
        giftModel.setSendUserId(sendUserId);
        giftModel.setSendUserName(sendUserName);
        giftModel.setOtherName(otherName);
        giftModel.setSendUserPic(sendUserPic);
        giftModel.setOtherId(otherId);
        giftModel.setGiftBaseNum(giftCont);
        giftModel.setEntity(entity);
        giftModel.setHaveAnim(haveAnim);
        giftModel.setBox(isBox);
        return giftModel;
    }

    public boolean isBox() {
        return isBox;
    }

    public void setBox(boolean box) {
        isBox = box;
    }

    public boolean isHaveAnim() {
        return haveAnim;
    }

    public void setHaveAnim(boolean haveAnim) {
        this.haveAnim = haveAnim;
    }

    public HnRoomImGiftMsgEntity.DataBean getEntity() {
        return entity;
    }

    public void setEntity(HnRoomImGiftMsgEntity.DataBean entity) {
        this.entity = entity;
    }

    public int getGiftBaseNum() {
        if(giftBaseNum==0)return 1;
        return giftBaseNum;
    }

    public void setGiftBaseNum(int giftBaseNum) {
        this.giftBaseNum = giftBaseNum;
    }

    public String getOtherId() {
        return otherId;
    }

    public void setOtherId(String otherId) {
        this.otherId = otherId;
    }

    public String getGiftId() {
        return giftId;
    }

    public void setGiftId(String giftId) {
        this.giftId = giftId;
    }

    public String getGiftName() {
        return giftName;
    }

    public void setGiftName(String giftName) {
        this.giftName = giftName;
    }

    public int getGiftCuont() {
        if(giftCuont==0)return 1;
        return giftCuont;
    }

    public String getOtherName() {
        return otherName;
    }
    public String getOtherNameLength() {
        if (!TextUtils.isEmpty(otherName) && otherName.length() >6) {
            return otherName.substring(0, 6) + "...";
        }
        return otherName;
    }
    public void setOtherName(String otherName) {
        this.otherName = otherName;
    }

    public void setGiftCuont(int giftCuont) {
        this.giftCuont = giftCuont;
    }

    public String getSendUserId() {
        return sendUserId;
    }

    public void setSendUserId(String sendUserId) {
        this.sendUserId = sendUserId;
    }

    public String getSendUserName() {
        return sendUserName;
    }

    public void setSendUserName(String sendUserName) {
        this.sendUserName = sendUserName;
    }

    public String getSendUserPic() {
        return sendUserPic;
    }

    public void setSendUserPic(String sendUserPic) {
        this.sendUserPic = sendUserPic;
    }

    public String getGiftPic() {
        return giftPic;
    }

    public void setGiftPic(String giftPic) {
        this.giftPic = giftPic;
    }

}
