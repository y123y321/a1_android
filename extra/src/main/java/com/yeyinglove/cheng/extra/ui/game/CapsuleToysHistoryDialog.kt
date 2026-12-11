package com.yeyinglove.cheng.extra.ui.game

import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.bytedance.scene.ktx.viewModels
import com.chad.library.adapter.base.BaseQuickAdapter
import com.chad.library.adapter.base.viewholder.BaseViewHolder
import com.hn.library.base.adapter.CommRecyclerAdapter
import com.hn.library.config.NetConstant
import com.hn.library.fresco.FrescoImageView
import com.hn.library.fresco.setControllerDefUrlNoPlace
import com.hn.library.okgocallback.JsonCallback
import com.hn.library.utils.HnToastUtils
import com.lzy.okgo.OkGo
import com.reslibrarytwo.model.CapsuleToysHistoryModel
import com.yeyinglove.cheng.extra.R
import com.yeyinglove.cheng.extra.base.MviViewModel
import com.yeyinglove.cheng.extra.base.UiEffect
import com.yeyinglove.cheng.extra.base.UiEvent
import com.yeyinglove.cheng.extra.base.UiState
import com.yeyinglove.cheng.extra.base.ViewBindingBottomSheetDialog
import com.yeyinglove.cheng.extra.base.repeatOnStarted
import com.yeyinglove.cheng.extra.databinding.SceneCapsuleToysHistoryDialogBinding

class CapsuleToysHistoryDialog :
    ViewBindingBottomSheetDialog<SceneCapsuleToysHistoryDialogBinding>() {
    private val vm: CapsuleToysHistoryViewModel by viewModels()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        canceledOnTouchOutside = true

        binding.recyclerView.layoutManager = LinearLayoutManager(sceneContext)
        val adapter = CapsuleToysHistoryAdapter()
        binding.recyclerView.adapter = adapter
        repeatOnStarted(vm.uiState) {
            adapter.setList(it.list)
        }
        vm.sendEvent(CapsuleToysHistoryEvent.LoadHistory)
    }
}

class CapsuleToysHistoryAdapter :
    BaseQuickAdapter<CapsuleToysHistoryModel.ListBean, BaseViewHolder>(R.layout.item_capsule_hostory) {
    override fun convert(holder: BaseViewHolder, item: CapsuleToysHistoryModel.ListBean) {
        holder.getView<TextView>(R.id.dateTv).text = "${item.show_time}  ${item.category}"

        val childRecyclerView = holder.getView<RecyclerView>(R.id.childRecyclerView)
        childRecyclerView.layoutManager = GridLayoutManager(context, 4)
        childRecyclerView.adapter = object : CommRecyclerAdapter() {
            override fun getItemCount(): Int {
                return item.capsule_toys_start_result?.size ?: 0
            }

            override fun onBindView(
                holder: com.hn.library.base.adapter.BaseViewHolder,
                position: Int
            ) {
                val gift = item.capsule_toys_start_result[position]
                holder.getView<FrescoImageView>(R.id.giftIcon)
                    .setControllerDefUrlNoPlace(gift.user_capsule_toys_extra_icon)
                holder.getView<TextView>(R.id.giftName).text =
                    "${gift.user_capsule_toys_extra_name} x${gift.user_capsule_toys_extra_number}"
            }

            override fun getLayoutID(position: Int): Int {
                return R.layout.item_capsule_history_gift
            }
        }
    }
}


class CapsuleToysHistoryViewModel :
    MviViewModel<CapsuleToysHistoryState, CapsuleToysHistoryEvent, UiEffect>() {
    override fun createInitialState() = CapsuleToysHistoryState(emptyList())

    override fun handleEvent(event: CapsuleToysHistoryEvent) {
        if (event is CapsuleToysHistoryEvent.LoadHistory) {
            OkGo.post<CapsuleToysHistoryModel>(NetConstant.setHttpUrl("/live/capsule_toys/ajaxRewardList"))
                .tag("CapsuleToysHistoryViewModel")
                .execute(object : JsonCallback<CapsuleToysHistoryModel>() {
                    override fun onRequestSuccess(
                        model: CapsuleToysHistoryModel?,
                        response: String?
                    ) {
                        val d = model?.d ?: return
                        setState { copy(list = d.list ?: emptyList()) }
                    }

                    override fun onRequestFailure(code: Int, msg: String?) {
                        HnToastUtils.showToastShort(msg ?: "加载失败")
                    }
                })
        }
    }

    override fun onCleared() {
        OkGo.getInstance().cancelTag("CapsuleToysHistoryViewModel")
    }
}

data class CapsuleToysHistoryState(
    val list: List<CapsuleToysHistoryModel.ListBean>
) : UiState

sealed class CapsuleToysHistoryEvent : UiEvent {
    object LoadHistory : CapsuleToysHistoryEvent()
}