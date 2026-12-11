package com.yeyinglove.cheng.extra.ui.accountList

import com.hn.library.config.CachedAccount
import com.hn.library.config.HnConstants
import com.hn.library.config.NetConstant
import com.hn.library.control.HnUserControl
import com.hn.library.okgocallback.JsonCallback
import com.hn.library.utils.HnToastUtils
import com.lzy.okgo.OkGo
import com.orhanobut.hawk.Hawk
import com.reslibrarytwo.model.HnLoginModel
import com.yeyinglove.cheng.extra.base.MviViewModel
import com.yeyinglove.cheng.extra.base.UiEffect
import com.yeyinglove.cheng.extra.base.UiEvent
import com.yeyinglove.cheng.extra.base.UiState

class AccountListViewModel : MviViewModel<AccountListState, AccountListEvent, AccountListEffect>() {
    override fun createInitialState(): AccountListState {
        return AccountListState(emptyList(), "")
    }

    private val mList = mutableListOf<CachedAccount>()

    override fun handleEvent(event: AccountListEvent) {
        when (event) {
            is AccountListEvent.DeleteAccount -> {
                mList.removeAll { it.id == event.id }
//                setState { copy(list = list) }
                setEffect(AccountListEffect.DeleteSuccess(event.id))
                Hawk.put(NetConstant.User.CACHED_ACCOUNT_LIST, mList)
            }

            is AccountListEvent.SelectAccount -> {
                OkGo.post<HnLoginModel>(NetConstant.setHttpUrl("/account/login/switchAccount"))
                    .params("token", event.account.token)
                    .tag("AccountListViewModel")
                    .execute(object : JsonCallback<HnLoginModel>() {
                        override fun onRequestSuccess(model: HnLoginModel?, response: String?) {
                            val d = model?.d
                            if (d != null && d.user_id?.isNotEmpty() == true && d.tim?.sign?.isNotEmpty() == true) {
                                HnConstants.setUserData(model)
                                HnUserControl.getInstance().setUserInfo(d)
                                setEffect(AccountListEffect.SelectAccountSuccess(model))
                            } else {
                                HnToastUtils.showCenterToast(model?.m ?: "切换账号失败")
                                setEffect(AccountListEffect.SelectAccountFailure(event.account))
                            }
                        }

                        override fun onRequestFailure(code: Int, msg: String?) {
                            HnToastUtils.showCenterToast(msg ?: "切换账号失败")
                            setEffect(AccountListEffect.SelectAccountFailure(event.account))
                        }
                    })
            }
        }
    }

    private fun loadAccountList() {
        val currentId = HnUserControl.getInstance().userId
        val cachedList = Hawk.get<List<CachedAccount>>(NetConstant.User.CACHED_ACCOUNT_LIST)
        mList.addAll(cachedList)
        val list = mutableListOf<CachedAccount>()
        if (cachedList != null && cachedList.isNotEmpty()) {
            cachedList.forEach {
                if (it.id != currentId) {
                    list.add(it)
                } else {
                    list.add(0, it)
                }
            }
        }
        list.add(CachedAccount("", "", "", "", ""))
        setState { copy(list = list, currentId = currentId) }
    }

    init {
        loadAccountList()
    }

    override fun onCleared() {
        OkGo.getInstance().cancelTag("AccountListViewModel")
    }
}

data class AccountListState(
    /**账号列表*/
    val list: List<CachedAccount>,
    /**当前登录用户id*/
    val currentId: String,
) : UiState


sealed class AccountListEvent : UiEvent {
    /**删除账号*/
    data class DeleteAccount(val id: String) : AccountListEvent()

    /**切换账号*/
    data class SelectAccount(val account: CachedAccount) : AccountListEvent()
}

sealed class AccountListEffect : UiEffect {
    /**删除成功*/
    data class DeleteSuccess(val id: String) : AccountListEffect()

    /**切换账号成功*/
    data class SelectAccountSuccess(val userInfo: HnLoginModel) : AccountListEffect()

    /**切换账号失败*/
    data class  SelectAccountFailure(val account: CachedAccount) : AccountListEffect()
}