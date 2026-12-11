package com.yeyinglove.cheng.extra.ui.game

import android.os.Bundle
import android.util.Log
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import androidx.recyclerview.widget.GridLayoutManager
import com.alibaba.android.arouter.facade.annotation.Route
import com.alibaba.android.arouter.launcher.ARouter
import com.bytedance.scene.ktx.viewModels
import com.hn.library.MainModule
import com.hn.library.RoutePath
import com.hn.library.config.HnUrl
import com.hn.library.config.NetConstant
import com.hn.library.fresco.setControllerDefUrl
import com.hn.library.loadstate.HnLoadingLayout
import com.hn.library.okgocallback.JsonCallback
import com.hn.library.utils.HnToastUtils
import com.kiwi.sdk.Kiwi
//import com.kiwi.sdk.Kiwi
import com.lzy.okgo.OkGo
import com.reslibrarytwo.model.GameDetailResponseModel
import com.reslibrarytwo.model.GameListResponseModel
import com.reslibrarytwo.model.HnNuggetInfoModel
import com.yeyinglove.cheng.extra.base.BindingViewHolder
import com.yeyinglove.cheng.extra.base.MviViewModel
import com.yeyinglove.cheng.extra.base.UiEffect
import com.yeyinglove.cheng.extra.base.UiEvent
import com.yeyinglove.cheng.extra.base.UiState
import com.yeyinglove.cheng.extra.base.ViewBindingAdapter
import com.yeyinglove.cheng.extra.base.ViewBindingBottomSheetDialog
import com.yeyinglove.cheng.extra.base.repeatOnStarted
import com.yeyinglove.cheng.extra.databinding.DialogGameListBinding
import com.yeyinglove.cheng.extra.databinding.ItemGameBinding
import kotlin.math.roundToInt

@Route(path = RoutePath.gameList)
class GameListDialog : ViewBindingBottomSheetDialog<DialogGameListBinding>() {

    private val vm: GameListViewModel by viewModels()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        canceledOnTouchOutside = true
        setDraggable(false)

        val roomId = arguments?.getString("roomId") ?: return

        binding.recyclerView.layoutManager = GridLayoutManager(sceneContext, 4)
        val adapter = GameAdapter()
        adapter.setOnItemClickListener { _, _, position ->
            val item = adapter.getItem(position)
            if (item.status != 1 ) {
                if(!item.noticeMessage.isNullOrEmpty()){
                    HnToastUtils.showToastShort(item.noticeMessage)
                }
                return@setOnItemClickListener
            }
            val code = item.gameCode ?: ""
            if (code == "nugget") {
                vm.sendEvent(GameListEvent.LoadNuggetInfo(roomId))
                return@setOnItemClickListener
            }
            if (item.gameType == "1") { //原生游戏
                ARouter.getInstance().navigation(MainModule::class.java)
                    ?.openGamePage(roomId,item.gameName, item.gameId, code,item.showRate, null)
                activity?.finish()
            } else {//需要获取详情的H5游戏或者cocos游戏 SUD
                vm.sendEvent(GameListEvent.LoadGameDetail(roomId, item.gameName, item.gameId ?: "", item.showRate, code, false))
            }
        }
        binding.recyclerView.adapter = adapter

        repeatOnStarted(vm.uiState) {
            val list = it.list
            // Calculate the maximum height for RecyclerView
            val maxHeight = calculateMaxHeight(list, adapter)
            binding.recyclerView.layoutParams = LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                maxHeight
            )
            adapter.setList(list)
        }

        repeatOnStarted(vm.effect) {
            when (it) {
                is GameListEffect.LoadGameDetailSuccess -> { //获取游戏详情后加载游戏
                    ARouter.getInstance().navigation(MainModule::class.java)
                        ?.openGamePage(roomId,it.gameName, it.gameId, it.code,it.showRate, it.data)
                    activity?.finish()
                }
                is GameListEffect.LoadNuggetInfoSuccess -> { //获取许愿的游戏详情后加载游戏
                    ARouter.getInstance().navigation(MainModule::class.java)
                        ?.openGamePage(roomId, null,"" , "nugget","",it.data)
                    activity?.finish()
                }
            }
        }

//        binding.loadingLayout.status = HnLoadingLayout.Loading
        vm.sendEvent(GameListEvent.LoadGameList(roomId))
    }
    private fun calculateMaxHeight(
        list: List<GameListResponseModel.DBean>,
        adapter: GameAdapter
    ): Int {
        val itemHeight = calculateItemHeight(adapter)
        var mins = 0f
        if(list.size%4 == 0){
            mins = (list.size/4).toFloat()
        }else{
            mins = (list.size/4 + 1).toFloat()
        }
        return (itemHeight * Math.min(mins, 3.5f)).roundToInt()
    }

    private fun calculateItemHeight(adapter: GameAdapter): Int {
        val binding = ItemGameBinding.inflate(layoutInflater)
        val view = binding.root
        view.measure(View.MeasureSpec.UNSPECIFIED, View.MeasureSpec.UNSPECIFIED)
        return view.measuredHeight
    }

}


class GameAdapter : ViewBindingAdapter<GameListResponseModel.DBean, ItemGameBinding>() {
    override fun convert(
        holder: BindingViewHolder<ItemGameBinding>,
        item: GameListResponseModel.DBean
    ) {
        holder.binding.gameIcon.setControllerDefUrl(item.gameSmallIcon)
        holder.binding.gameName.text = item.gameName
    }
}

class GameListViewModel : MviViewModel<GameListState, GameListEvent, GameListEffect>() {
    override fun createInitialState() = GameListState(emptyList())

    private var roomId: String? = null

    override fun handleEvent(event: GameListEvent) {
        when (event) {
            is GameListEvent.LoadGameList -> {
                roomId = event.roomId
                loadGameList()
            }

            is GameListEvent.LoadGameDetail -> {
                OkGo.post<GameDetailResponseModel>(NetConstant.setHttpUrl("/games/common/getGameInfo"))
                    .params("roomId", event.roomId)
                    .params("gameId", event.gameId)
                    .tag("GameListViewModel")
                    .execute(object : JsonCallback<GameDetailResponseModel>() {
                        override fun onRequestSuccess(
                            model: GameDetailResponseModel?,
                            response: String?
                        ) {
                            val d = model?.d ?: return
                            if (d.status != 1) {
                                val msg = d.noticeMessage
                                if (!msg.isNullOrEmpty()) HnToastUtils.showToastShort(msg)
                                return
                            }
                            if (d.gameType == "4") {
                                if (d.code.isNullOrEmpty() || d.uid.isNullOrEmpty()) {
                                    HnToastUtils.showToastShort("游戏登录信息为空")
                                    return
                                }
                                setEffect(
                                    GameListEffect.LoadGameDetailSuccess(
                                        event.gameId,
                                        event.gameName,
                                        event.code,
                                        event.showRate,
                                        d
                                    )
                                )
                                return
                            }
                            var url = ""
                            if(!d.proxyFlag.isNullOrEmpty()){
                                var kiwiUrl = kiwiUrl(d.proxyFlag,"")
//                                Log.e("----gameurlkiwiUrl",kiwiUrl)

                                if(kiwiUrl.isNullOrEmpty())return
                                url = kiwiUrl+d.proxyPath
                            }else{
                                url = d.gameUrl
                            }
                            setEffect(
                                GameListEffect.LoadGameDetailSuccess(event.gameId,event.gameName, event.code,event.showRate, url)
                            )
                        }

                        override fun onRequestFailure(code: Int, msg: String?) {
                            if (!msg.isNullOrEmpty()) HnToastUtils.showToastShort(msg)
                        }
                    })
            }

            is GameListEvent.LoadNuggetInfo -> {
                OkGo.post<HnNuggetInfoModel>(NetConstant.setHttpUrl(HnUrl.ROOM_GAME_NUGGET_INFO))
                    .params("room_id", event.roomId)
                    .tag("GameListViewModel")
                    .execute(object : JsonCallback<HnNuggetInfoModel>() {
                        override fun onRequestSuccess(
                            model: HnNuggetInfoModel?,
                            response: String?
                        ) {
                            val d = model?.d ?: return
                            setEffect(GameListEffect.LoadNuggetInfoSuccess(d))
                        }

                        override fun onRequestFailure(code: Int, msg: String?) {
                            if (!msg.isNullOrEmpty()) HnToastUtils.showToastShort(msg)
                        }
                    })
            }
        }
    }

    private fun loadGameList() {
        OkGo.post<GameListResponseModel>(NetConstant.setHttpUrl("/games/common/index"))
            .params("roomId", roomId)
            .tag("GameListViewModel")
            .execute(object : JsonCallback<GameListResponseModel>() {
                override fun onRequestSuccess(
                    model: GameListResponseModel?,
                    response: String?
                ) {
                    val d = model?.d?: return
//                    setState { copy(list = d.filter { it.status == 1 }) }
                    setState { copy(list = d) }
                }

                override fun onRequestFailure(code: Int, msg: String?) {
                    if (!msg.isNullOrEmpty()) HnToastUtils.showToastShort(msg)
                }
            })
    }

//    init {
//        EventBus.getDefault().register(this)
//    }

    private fun kiwiUrl(name: String, defaultUrl: String): String {
        val ip = StringBuffer()
        val port = StringBuffer()
        val ret = Kiwi.ServerToLocal(name, ip, port)
        if (ret == 0) {
            return "http://$ip:$port"
        }
        return defaultUrl
    }



    override fun onCleared() {
//        EventBus.getDefault().unregister(this)
        OkGo.getInstance().cancelTag("GameListViewModel")
    }

//    @Subscribe
//    fun onEventBusCallBack(event: EventBusBean) {
//        if ("game_list_update" == event.type) {
//            loadGameList()
//        }
//    }
}

data class GameListState(
    val list: List<GameListResponseModel.DBean>
) : UiState

sealed class GameListEvent : UiEvent {
    data class LoadGameList(val roomId: String) : GameListEvent()
    data class LoadGameDetail(val roomId: String,val gameName: String, val gameId: String,val showRate: String, val code: String, val isSudGame: Boolean) :
        GameListEvent()

    data class LoadNuggetInfo(val roomId: String) : GameListEvent()
}

sealed class GameListEffect : UiEffect {
    data class LoadGameDetailSuccess(val gameId: String,val gameName: String, val code: String, val showRate: String,val data: Any) :
        GameListEffect()

    data class LoadNuggetInfoSuccess(val data: HnNuggetInfoModel.DBean) : GameListEffect()
}
