package com.yuyin.live.room.fragment.micseat;

import com.yuyin.live.room.entity.HnMicSeatLocationEntity;
import com.yuyin.live.room.entity.HnMicSeatVacancy;

import java.util.List;

/**
 * 麦上事件控制器
 * 创建时间：2018/2/5 16:37
 * 修改人：
 * 修改时间：2018/2/5 16:37
 * 修改备注：
 * Version:  1.0.0
 */

public interface HnMicSeatController {

    /**
     * 上麦接口
     * @param micPos
     */
    void onGotoMicSeat(String  micPos);

    /**
     * 下麦
     * @param micPos
     */
    void onLeveaMicSeat(int micPos);

    /**
     * 改变等待列表按钮背景
     * @param res
     */
    void onChangeTvGoMicAndNumBackground(int res);

    /**
     * 设置倒计时
     * @param micPos
     * @param time
     * @param flg
     */
    void onSetMicTimerState(String micPos,String time ,String flg);

    /**
     * 设置心跳
     * @param micPos
     * @param isReset
     */
    void onSetMicHeartCoin(String micPos,boolean isReset);

    /**
     * 设置锁麦
     * @param micPos
     * @param flg
     */
    void onSetRoomMicLock(String micPos,String flg);

    /**
     * 座位改变
     * @param nowMicPos
     * @param newMicPos
     */
    void onChangeMicSeatNumber(int nowMicPos,int newMicPos);

    void onSendMicGift(String userId,String userName,String userAvatar);

    /**
     * 显示用户信息弹窗
     * @param userId
     * @param showSelectBlind 显示选择心动（相亲）
     */
    void onShowUserMessageDialig(String userId,boolean showSelectBlind);

    /**
     * 返回我当前麦序  0-9    -1不在麦序上
     * @return
     */
    int getMineMicSeatPosition();

    /**
     * 获取八个麦上用户信息
     * @return
     */
    List<HnMicSeatVacancy> getMicSeatUserData();

    /**
     * 获取麦上的绝对坐标
     * @return
     */
    List<HnMicSeatLocationEntity> getMicSeatUserLocationData();

    /**
     * 相亲 团战点击等待位
     */
    void clickToWaitMicSeat(boolean isInHost);
}
