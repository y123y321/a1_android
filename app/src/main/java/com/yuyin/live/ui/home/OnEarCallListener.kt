package com.yuyin.live.ui.home

/**
 * @Author: weijun
 * @Date: 2021/9/10 11:43
 * @Description:
 */
interface OnEarCallListener {
    fun onCallingCountDown(total:Long,current: Long) // 正在召唤中倒计时
    fun onCallingComplete(num:Int) //正在召唤中倒计时结束
    fun onCallingHaveOrder(size: Int) //派单中有几个人抢单
    fun onCalledCountDown(total:Long,current: Long)// 选人倒计时
    fun onCalledComplete() //选人倒计时结束
    fun onCallFinish() // 派单流程结束，需要隐藏悬浮窗
}