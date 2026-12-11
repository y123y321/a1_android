package com.yuyin.live.ui.login.activity;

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

public interface HnLocalPhoneListener {


    void  prefetchMobileNumberSuccess(String number,boolean isPrefetch);

    void  prefetchMobileNumberFail(String msg,boolean isPrefetch);

    void doOnePassSuccess( String YDToken,  String accessCode);

    void doOnePassFail(String msg);
    void doOnePassCancel(String msg);


}
