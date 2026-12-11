package com.yeyinglove.cheng.extra.ui.relationList

import androidx.collection.ArrayMap
import com.hn.library.config.NetConstant
import com.hn.library.okgocallback.JsonCallback
import com.hn.library.utils.HnToastUtils
import com.lzy.okgo.OkGo
import com.reslibrarytwo.model.RelationDetailModel
import com.reslibrarytwo.model.RelationListModel
import com.reslibrarytwo.model.RelationTopModel
import com.yeyinglove.cheng.extra.base.MviViewModel
import com.yeyinglove.cheng.extra.base.UiEffect
import com.yeyinglove.cheng.extra.base.UiEvent
import com.yeyinglove.cheng.extra.base.UiState

class RelationListViewModel : MviViewModel<RelationListState, RelationListEvent, UiEffect>() {
    override fun createInitialState() = RelationListState(emptyList(), ArrayMap(), ArrayMap())

    override fun handleEvent(event: RelationListEvent) {
        when (event) {
            is RelationListEvent.LoadData -> {
                loadTabs(event.userId)
                loadTopList(event.userId)
            }

            is RelationListEvent.LoadDetail -> tabDetail(event.tabId)
        }
    }

    private fun loadTabs(userId: String?) {
        OkGo.post<RelationListModel>(NetConstant.setHttpUrl("/user/user/getIntimacyCategoryList"))
            .apply {
                if (userId != null) {
                    params("to_user_id", userId)
                }
            }
            .tag("RelationListViewModel")
            .execute(object : JsonCallback<RelationListModel>() {
                override fun onRequestSuccess(model: RelationListModel?, response: String?) {
                    tabTemp = model ?: RelationListModel()
                    postData()
                }

                override fun onRequestFailure(code: Int, msg: String?) {
                    if (msg != null) errorMsg = msg
                    tabTemp = RelationListModel()
                    postData()
                }
            })
    }

    private fun loadTopList(userId: String?) {
        OkGo.post<RelationTopModel>(NetConstant.setHttpUrl("/user/user/getUserIntimacyListDistinctTop"))
            .apply {
                if (userId != null) {
                    params("to_user_id", userId)
                }
            }
            .tag("RelationListViewModel")
            .execute(object : JsonCallback<RelationTopModel>() {
                override fun onRequestSuccess(model: RelationTopModel?, response: String?) {
                    topTemp = model ?: RelationTopModel()
                    postData()
                }

                override fun onRequestFailure(code: Int, msg: String?) {
                    if (msg != null) errorMsg = msg
                    topTemp = RelationTopModel()
                    postData()
                }
            })
    }

    private var tabTemp: RelationListModel? = null
    private var topTemp: RelationTopModel? = null
    private var errorMsg: String? = null

    private fun postData() {
        if (tabTemp != null && topTemp != null) {
            val tabs = tabTemp!!.d
            val topList = topTemp!!.d?.list
            if (tabs == null || topList == null) {
                HnToastUtils.showToastShort(errorMsg ?: "加载失败")
                return
            }
            val pages = ArrayMap<String, RelationTopModel.ListBean>()
            for (tab in tabs) {
                topList.firstOrNull {
                    it.intimacy_category_id == tab.intimacy_category_id
                }?.let {
                    pages[tab.intimacy_category_id] = it
                }
            }

            setState { copy(tabs = tabs, pages = pages) }
        }
    }

    private fun tabDetail(tabId: String) {
        //勾八接口不能一次都返回来，要再次调用接口
        OkGo.post<RelationDetailModel>(NetConstant.setHttpUrl("/user/user/getIntimacyCategoryById"))
            .params("intimacy_category_id", tabId)
            .tag("RelationListViewModel")
            .execute(object : JsonCallback<RelationDetailModel>() {
                override fun onRequestSuccess(model: RelationDetailModel?, response: String?) {
                    val d = model?.d ?: return
                    setState {
                        copy(
                            details = ArrayMap<String, RelationDetailModel.DBean>(details).apply {
                                put(tabId, d)
                            })
                    }
                }

                override fun onRequestFailure(code: Int, msg: String?) {
                }
            })
    }

    override fun onCleared() {
        OkGo.getInstance().cancelTag("RelationListViewModel")
    }
}

data class RelationListState(
    val tabs: List<RelationListModel.DBean>,
    val pages: ArrayMap<String, RelationTopModel.ListBean>,
    val details: ArrayMap<String, RelationDetailModel.DBean>,
) : UiState

sealed class RelationListEvent : UiEvent {
    data class LoadData(val userId: String?) : RelationListEvent()
    data class LoadDetail(val tabId: String) : RelationListEvent()
}