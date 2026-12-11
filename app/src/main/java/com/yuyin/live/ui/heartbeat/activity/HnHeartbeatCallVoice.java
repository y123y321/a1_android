package com.yuyin.live.ui.heartbeat.activity;

import com.reslibrarytwo.bean.HnAcceptVoiceCallBean;
import com.reslibrarytwo.model.HnHeartbeatConfigModel;
import com.reslibrarytwo.model.HnSkillOrderCenterModel;
import com.yuyin.live.ui.heartbeat.activity.HnHeartbeatCallVoiceController;

/**
 * 创建日期：2022/3/25 5:27 下午
 *
 * @author lixiaodong
 * @version 1.0
 * 类说明：心动通话行为抽象接口
 */
public interface HnHeartbeatCallVoice {

    default void setCallVoiceController(HnHeartbeatCallVoiceController callVoiceController) {

    }

    /**
     * 更新配置项数据
     *
     * @param config 数据
     */
    default void updateConfig(HnHeartbeatConfigModel.Config config) {

    }

    /**
     * 初次连接成功
     */
    default void onConnectionSuccess(HnAcceptVoiceCallBean callBean) {
    }

    /**
     * 当在一次连接成功
     */
    default void onAgainConnectionSuccess(HnSkillOrderCenterModel.DBean.ListBean callBean) {

    }

    /**
     * 通话中断
     */
    default void onCallDropped() {
    }

    /**
     * 通话被替换
     */
    default void onCallReplace() {
    }

    /**
     * 续费成功
     */
    default void onRenewalSuccess() {
    }
}
