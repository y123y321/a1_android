package com.yeyinglove.cheng.extra.ui.game

import com.hn.library.config.NetConstant
import com.hn.library.okgocallback.JsonCallback
import com.lzy.okgo.OkGo
import com.reslibrarytwo.model.CapsuleToysDetailModel
import com.reslibrarytwo.model.CapsuleToysPlayResult
import com.yeyinglove.cheng.extra.base.MviViewModel
import com.yeyinglove.cheng.extra.base.UiEffect
import com.yeyinglove.cheng.extra.base.UiEvent
import com.yeyinglove.cheng.extra.base.UiState

class CapsuleToysViewModel : MviViewModel<CapsuleToysState, CapsuleToysEvent, CapsuleToysEffect>() {
    override val clickInterval: Long
        get() = 500

    override fun createInitialState() = CapsuleToysState()

    private var roomId: String? = null
    override fun handleEvent(event: CapsuleToysEvent) {
        when (event) {
            is CapsuleToysEvent.LoadGameInfo -> {
                roomId = event.roomId
                refresh()
            }

            is CapsuleToysEvent.StartPlay -> {
                OkGo.post<CapsuleToysPlayResult>(NetConstant.setHttpUrl("/live/capsule_toys/start"))
                    .params("room_id", roomId)
                    .params("number", event.times)
                    .params("category", event.type)
                    .tag("CapsuleToysViewModel")
                    .execute(object : JsonCallback<CapsuleToysPlayResult>() {
                        override fun onRequestSuccess(
                            model: CapsuleToysPlayResult?,
                            response: String?
                        ) {
                            val d = model?.d
                            if (d != null) {
                                //修改钻石余额
                                setState {
                                    val newState = CapsuleToysDetailModel.DBean()
                                    newState.setoUserStatProfile(CapsuleToysDetailModel.ProfileBean().apply {
                                        user_coin = d.user_coin
                                    })
                                    newState.rule_url = info?.rule_url
                                    newState.singleCouponCoinM = info?.singleCouponCoinM ?: 0
                                    newState.singleCouponCoinS = info?.singleCouponCoinS ?: 0
                                    copy(info = newState)
                                }
                                //再来一次可能会用到
                                d.playCount = event.times
                                d.type = event.type
                                setEffect(CapsuleToysEffect.PlaySuccess(d))
                            } else {
                                setEffect(CapsuleToysEffect.PlayError(0, model?.m ?: "抽奖失败"))
                            }
                        }

                        override fun onRequestFailure(code: Int, msg: String?) {
                            setEffect(CapsuleToysEffect.PlayError(code, msg ?: "抽奖失败"))
                        }
                    })
            }
        }
    }

    private fun refresh() {
        OkGo.post<CapsuleToysDetailModel>(NetConstant.setHttpUrl("/live/capsule_toys/index"))
            .params("room_id", roomId)
            .tag("CapsuleToysViewModel")
            .execute(object : JsonCallback<CapsuleToysDetailModel>() {
                override fun onRequestSuccess(model: CapsuleToysDetailModel?, response: String?) {
                    val d = model?.d ?: return
                    setState { copy(info = d) }
                }

                override fun onRequestFailure(code: Int, msg: String?) {
                }
            })
    }

    override fun onCleared() {
        OkGo.getInstance().cancelTag("CapsuleToysViewModel")
    }
}

data class CapsuleToysState(
    val info: CapsuleToysDetailModel.DBean? = null
) : UiState

sealed class CapsuleToysEvent : UiEvent {
    data class LoadGameInfo(val roomId: String) : CapsuleToysEvent()
    data class StartPlay(val times: Int, val type: String) : CapsuleToysEvent()
}

sealed class CapsuleToysEffect : UiEffect {
    data class PlaySuccess(val result: CapsuleToysPlayResult.DBean) : CapsuleToysEffect()
    data class PlayError(val code: Int, val msg: String) : CapsuleToysEffect()
}