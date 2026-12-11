package com.yeyinglove.cheng.extra.ui.myRelation

import androidx.collection.ArrayMap
import com.hn.library.config.NetConstant
import com.hn.library.okgocallback.HnHashMap
import com.hn.library.okgocallback.JsonCallback
import com.hn.library.utils.HnToastUtils
import com.lzy.okgo.OkGo
import com.reslibrarytwo.model.BaseResponseModel
import com.reslibrarytwo.model.MyRelationModel
import com.reslibrarytwo.model.RelationListModel
import com.yeyinglove.cheng.extra.base.MviViewModel
import com.yeyinglove.cheng.extra.base.UiEffect
import com.yeyinglove.cheng.extra.base.UiEvent
import com.yeyinglove.cheng.extra.base.UiState

class MyRelationViewModel : MviViewModel<MyRelationState, MyRelationEvent, MyRelationEffect>() {
    override fun createInitialState() = MyRelationState(emptyList(), ArrayMap())

    override fun handleEvent(event: MyRelationEvent) {
        when (event) {
            is MyRelationEvent.LoadData -> {
                val map = HnHashMap()
                map["intimacy_category_id"] = event.tabId
                if (event.userId != null) {
                    map["to_user_id"] = event.userId
                }
                OkGo.post<MyRelationModel>(NetConstant.setHttpUrl("/user/user/getUserIntimacyListByCategoryId"))
                    .params(map)
                    .tag("MyRelationViewModel")
                    .execute(object : JsonCallback<MyRelationModel>() {
                        override fun onRequestSuccess(
                            model: MyRelationModel?,
                            response: String?
                        ) {
                            val list = model?.d?.list
                            if (list != null) {
                                setState {
                                    copy(
                                        pages = ArrayMap<String, List<MyRelationModel.ListBean>>(
                                            pages
                                        ).apply {
                                            put(event.tabId, list)
                                        })
                                }
                            } else {
                                setState {
                                    copy(
                                        pages = ArrayMap<String, List<MyRelationModel.ListBean>>(
                                            pages
                                        ).apply {
                                            put(event.tabId, emptyList())
                                        })
                                }
                                HnToastUtils.showToastShort(model?.m ?: "加载失败")
                            }
                        }


                        override fun onRequestFailure(code: Int, msg: String?) {
                            setState {
                                copy(pages = ArrayMap<String, List<MyRelationModel.ListBean>>(pages).apply {
                                    put(event.tabId, emptyList())
                                })
                            }
                            HnToastUtils.showToastShort(msg ?: "加载失败")
                        }
                    })
            }

            is MyRelationEvent.Delete -> {
                OkGo.post<BaseResponseModel>(NetConstant.setHttpUrl("/user/user/splitRelation"))
                    .params("user_intimacy_id", event.id)
                    .params("pay", "Y")
                    .tag("MyRelationViewModel")
                    .execute(object : JsonCallback<BaseResponseModel>() {
                        override fun onRequestSuccess(
                            model: BaseResponseModel?,
                            response: String?
                        ) {
                            setState {
                                val newPages = ArrayMap<String, List<MyRelationModel.ListBean>>()
                                for (entry in pages.entries) {
                                    val newList = ArrayList<MyRelationModel.ListBean>()
                                    for (item in entry.value) {
                                        if (item.user_intimacy_id != event.id) {
                                            newList.add(item)
                                        }
                                    }
                                    newPages[entry.key] = newList
                                }
                                copy(pages = newPages)
                            }
                            setEffect(MyRelationEffect.DeleteSuccess(event.id))
                        }

                        override fun onRequestFailure(code: Int, msg: String?) {
                            HnToastUtils.showToastShort(msg ?: "解除关系失败")
                        }
                    })
            }
        }
    }

    init {
        OkGo.post<RelationListModel>(NetConstant.setHttpUrl("/user/user/getIntimacyCategoryList"))
            .tag("MyRelationViewModel")
            .execute(object : JsonCallback<RelationListModel>() {
                override fun onRequestSuccess(model: RelationListModel?, response: String?) {
                    val d = model?.d
                    if (d != null) {
                        setState { copy(tabs = d) }
                    } else {
                        HnToastUtils.showToastShort(model?.m ?: "加载失败")
                    }
                }

                override fun onRequestFailure(code: Int, msg: String?) {
                    HnToastUtils.showToastShort(msg ?: "加载失败")
                }
            })
    }

    override fun onCleared() {
        OkGo.getInstance().cancelTag("MyRelationViewModel")
    }
}

data class MyRelationState(
    val tabs: List<RelationListModel.DBean>,
    val pages: ArrayMap<String, List<MyRelationModel.ListBean>>,
) : UiState

sealed class MyRelationEvent : UiEvent {
    data class LoadData(val tabId: String, val userId: String?) : MyRelationEvent()
    data class Delete(val id: String) : MyRelationEvent()
}

sealed class MyRelationEffect : UiEffect {
    data class DeleteSuccess(val id: String) : MyRelationEffect()
}