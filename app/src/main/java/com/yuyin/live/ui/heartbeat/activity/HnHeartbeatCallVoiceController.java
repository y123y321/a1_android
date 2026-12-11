package com.yuyin.live.ui.heartbeat.activity;

import android.content.DialogInterface;

import com.reslibrarytwo.model.HnHeartbeatConfigModel;
import com.reslibrarytwo.model.HnSkillOrderCenterModel;

/**
 * 创建日期：2022/4/7 9:54 上午
 *
 * @author lixiaodong
 * @version 1.0
 * 类说明：
 */
public interface HnHeartbeatCallVoiceController {

    void showDoing(String TAG, DialogInterface.OnCancelListener listener);

    void done();

    /**
     * 判断是否连接成功过
     *
     * @return true 连接成功过  false 从没连接过
     */
    boolean isConnectionSuccess();

    /**
     * 设置是否连接成功过
     *
     * @return true 连接成功过  false 从没连接过
     */
    void setConnectionSuccess(boolean isConnectionSuccess);


    boolean isCallingSuccess();

    void setCallingSuccess(boolean isCallingSuccess);

    /**
     * 显示通话中页面
     *
     * @param isBos true 老板视角 false陪玩视角
     */
    void showCallingFragment(boolean isBos);
    /**
     * 显示通话中断页面
     *
     * @param isBos true 老板视角 false陪玩视角
     */
    void showCallingDroppedFragment(boolean isBos);

    /**
     * 销毁引擎并且重新创建
     */
    void destroyEngineAndCreate(String newOrderId);

    /**
     * 显示拨打连接页面
     */
    void showCallFragment();

    /**
     * 获取心动配置项数据
     */
    HnHeartbeatConfigModel.Config getConfig();

    /**
     * 设置换一位陪玩标志位
     */
    void setReplaceTechnician(boolean isReplaceTechnician);

    /**
     * 是否替换过陪玩
     * 用来控制一笔订单只能替换一次陪玩
     *
     * @return true 替换过 false 没有
     */
    boolean isReplaceTechnician();

    /**
     * 更新静音状态
     *
     * @param isOpen true 打开 false关闭
     */
    void openMuteState(boolean isOpen);

    /**
     * 更新免提按钮状态
     *
     * @param isOpen true 打开 false关闭
     */
    void openHandset(boolean isOpen);

    /**
     * 退出直播房间，并且销毁引擎
     */
    void logoutRoomAndDestroyZGEngine();

    /**
     * 获取陪玩数据
     */
    HnSkillOrderCenterModel.DBean.ListBean getPlayWithModel();
}
