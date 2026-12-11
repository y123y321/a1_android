package com.yuyin.live.room.fragment.micseat;

import androidx.annotation.Nullable;

import com.hn.library.base.BaseFragment;
import com.reslibrarytwo.event.HnRecomRoomViewEvent;
import com.yuyin.live.room.entity.HnMicSeatLocationEntity;
import com.yuyin.live.room.entity.HnMicSeatVacancy;
import com.yuyin.live.room.entity.HnRoomImGiftMsgEntity;
import com.yuyin.live.room.entity.HnRoomImMsgEntity;
import com.yuyin.live.room.model.HnRoomPattedValueBean;
import com.yuyin.live.room.model.TtEnterRoomMessageModel;

import java.util.List;

/**
 */

public abstract class HnBaseMicSeatFragment extends BaseFragment {

    protected HnMicSeatController mSeatController;
    protected long mClickTime = 0;

    /**
     * 判断是否可点击
     *
     * @return
     */
    protected boolean showCanClickTouch() {
        if ((System.currentTimeMillis() - mClickTime) < 1000) return false;
        mClickTime = System.currentTimeMillis();
        return true;
    }

    public void setMicSeatController(HnMicSeatController mSeatController) {
        this.mSeatController = mSeatController;
    }

    public void removeMicSeatController() {
        this.mSeatController = null;
    }

    /**
     * 设置麦上数据
     *
     * @param mMicData
     */
    public abstract void seatMicSeatDate(List<HnMicSeatVacancy> mMicData);

    /**
     * 通知数据改变
     * pos=-1  全部更新
     * pos>=0  item更新
     */
    public abstract void notifyChangedMicSeat(List<HnMicSeatVacancy> mMicData, int pos);

    /**
     * 上下麦通知数据改变
     * pos=-1  全部更新
     * pos>=0  item更新
     *
     * @param upMicSeat true上麦  false下麦
     */
    public abstract HnMicSeatVacancy roomMicSeatUpOrDown(HnRoomImMsgEntity entity, int pos, boolean upMicSeat);

    /**
     * 麦上信息变化
     *
     * @param entity
     * @param pos
     * @param singleFrame 单个头饰
     */
    public abstract void roomMicSeatUserMessageChange(HnRoomImMsgEntity entity, int pos, String singleFrame,String singleSpeak);

    /**
     * 麦上表情
     *
     * @param entity
     * @param pos
     */
    public abstract void roomMicSeatEmoticon(HnRoomImMsgEntity entity, int pos);
    public abstract void roomMicSeatMagical(String url, int pos);

    /**
     * 麦上倒计时
     *
     * @param time
     * @param pos
     */
    public abstract void roomMicSearCountDown(int time, int pos);

    /**
     * 用户自由麦修改座位
     */
    public abstract void userChangeMicSeat(int newSeat, int oldSeat);

    /**
     * 修改房间信息
     * @param mRoomBean
     */
    public abstract void roomChangeRoomMessage(TtEnterRoomMessageModel.DBean mRoomBean);


    /**
     * 是否锁麦
     *
     * @param flg
     */
    public abstract void roomMicSeatLock(int pos, String flg);

    /**
     * 房间心动值
     *
     * @param pos
     * @param coin
     */
    public abstract void roomMicSeatHeartCoin(HnRoomImMsgEntity entity, int pos, String coin);
    public abstract void roomMicSeatHeartCoinGift(HnRoomImGiftMsgEntity.DataBean entity, int pos, String coin);

    /**
     * 麦上声音变化
     *
     * @param pos
     * @param flg 自己点击
     */
    public abstract void roomMicSeatVoiceChange(int pos, String flg, boolean mineClick);

    /**
     * 获取自己的麦序
     *
     * @return
     */
    public abstract int roomGetMineMicPosition();
    public abstract void openHeadSvga(boolean open);


    /**
     * 是否显示心动值
     *
     * @param showHeart
     */
    public abstract void setShowHeart(String showHeart);

    /**
     * 开始动画
     */
    public abstract void startAnimations(int pos);

    /**
     * 清除动画
     */
    public abstract void forceStopAllAnimations();

    /**
     * 清除所有倒计时
     */
    public abstract void cancelAllTimers();

    /**
     * 设置等待上麦按钮  主要是团战相亲
     *
     * @param waitCount
     * @param isExit    -1只有数据变化   0上等待位   1下等待位
     */
    public abstract void setWaitNumState(String waitCount, int isExit,String waitLocation);


    public abstract List<HnMicSeatVacancy> getMicSeatUserData();

    public abstract List<HnMicSeatLocationEntity> getMicSeatUserLocationData();


    //**********************************  相亲  *******************************

    /**
     * 步骤推送
     *
     * @param step
     */
    public void setBlindStep(int step) {
    }

    /**设置特定房间数据*/
    public void setCustomData(@Nullable Object obj){
    }

    /**
     * 相亲选择心动用户推送
     */
    public void setSelectLoveUser(String userSeatNumber, String loveUserSeatNumber) {
    }

    /**
     * 心动公布
     */
    public void setSelectLoveUserFinish(HnRoomImMsgEntity entity) {
    }

    /**
     * 设置相亲心动帽子等级
     *
     * @param bean
     */
    public void setMicSeatHeartLevel(TtEnterRoomMessageModel.DBean.RoomFriendHatInfoBean bean) {

    }

    //**********************************  团战  *******************************

    /**
     * 团战结束
     */
    public void teamBattlesSetStepName() {
    }

    /**
     *
     */
    public void pattedChangeMicSeat(List<TtEnterRoomMessageModel.DBean.RoomSeatBean> seats, HnRoomPattedValueBean valueBeans) {
    }
    /**
     * 团战结束
     */
    public void teamBattlesFinish(HnRoomImMsgEntity entity) {
    }

    /**
     * 团战更新
     */
    public void teamBattlesValueChange(HnRoomImGiftMsgEntity.DataBean.RoomTeamBattlesValueBean entity) {

    }
    public void teamBattlesValueChange(HnRoomImMsgEntity.DataBean.RoomTeamBattlesValueBean entity) {

    }

    public abstract HnRecomRoomViewEvent getRoomUserMicId(String roomAndUserId);

    /**
     * 返回左右两边的具体麦位
     *
     * @param isLeft
     * @param pos
     * @return
     */
    protected int getToMicSeat(boolean isLeft, int pos) {
        switch (pos) {
            case 0:
                if (isLeft) return 0;
                else return 2;
            case 1:
                if (isLeft) return 1;
                else return 3;
            case 2:
                if (isLeft) return 4;
                else return 6;
            case 3:
                if (isLeft) return 5;
                else return 7;
            default:
                return pos;
        }
    }

    /**
     * 是否是左边的座位
     *
     * @param pos 位置
     * @return
     */

    protected boolean isLeftMicSeat(int pos) {
        if (pos == 0 || pos == 1 || pos == 4 || pos == 5) {
            return true;
        }
        return false;
    }

    /**
     * 在左右两边的位置
     *
     * @param pos
     * @return
     */
    protected int leftOrRightMicSeatPos(int pos) {
        switch (pos) {
            case 0:
            case 2:
                return 0;
            case 1:
            case 3:
                return 1;
            case 4:
            case 6:
                return 2;
            case 5:
            case 7:
                return 3;
            default:
                return -1;
        }
    }

}
