package com.yeyinglove.cheng.extra.ui.myRelation

import android.os.Bundle
import android.view.View
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.bytedance.scene.ktx.get
import com.hn.library.loadstate.HnLoadingLayout
import com.reslibrarytwo.model.MyRelationModel
import com.reslibrarytwo.model.RelationListModel
import com.yeyinglove.cheng.extra.R
import com.yeyinglove.cheng.extra.base.ViewBindingChildScene
import com.yeyinglove.cheng.extra.databinding.SceneMyRelationChildBinding
import com.yeyinglove.cheng.extra.dialog.DeleteRelationDialog
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch

class MyRelationChildScene : ViewBindingChildScene<SceneMyRelationChildBinding>() {
    private var adapter: MyRelationAdapter? = null
    private var tab: RelationListModel.DBean? = null
    private var userId: String? = null

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val vm: MyRelationViewModel = scope["vm"]
        tab = arguments?.getParcelable("data")
        userId = arguments?.getString("userId")

        binding.loadingLayout.setEmptyText(R.string.now_no_data)
        binding.recyclerView.layoutManager = LinearLayoutManager(sceneContext)
        binding.recyclerView.adapter = MyRelationAdapter().also {
            adapter = it
            it.addChildClickViewIds(R.id.tvDelete)
            it.setOnItemChildClickListener { _, v, position ->
                val item = it.getItem(position)
                when (v.id) {
                    R.id.tvDelete -> {
                        DeleteRelationDialog(item) {
                            vm.sendEvent(MyRelationEvent.Delete(item.user_intimacy_id))
                        }.show(this)
                    }
                }
            }
        }


        if (!firstVisible) {
            val list = vm.uiState.value.pages[tab?.intimacy_category_id]
            if (list == null) {
                binding.loadingLayout.status = HnLoadingLayout.Loading
                return
            }
            bindData(list)
        }
    }

    private var firstVisible = true
    private var job: Job? = null
    override fun onVisibleChanged(visible: Boolean) {
        super.onVisibleChanged(visible)
        if (visible) {
            val vm: MyRelationViewModel = scope["vm"]
            if (firstVisible) {
                firstVisible = false
                binding.loadingLayout.status = HnLoadingLayout.Loading
                vm.sendEvent(MyRelationEvent.LoadData(tab?.intimacy_category_id ?: "", userId))
            }

            if (binding.loadingLayout.status == HnLoadingLayout.Loading) {
                job = lifecycleScope.launch {
                    vm.uiState.collect {
                        val list = it.pages[tab?.intimacy_category_id] ?: return@collect
                        bindData(list)
                    }
                }
            }

            val newState = (parentScene as? MyRelationScene)?.editMode ?: return
            setEditMode(newState)
        } else {
            job?.cancel()
            job = null
        }
    }

    fun setEditMode(editMode: Boolean) {
        adapter?.setEditMode(editMode)
    }

    override fun onDestroyView() {
        job?.cancel()
        job = null
        super.onDestroyView()
    }

    private fun bindData(list: List<MyRelationModel.ListBean>) {
        binding.loadingLayout.status =
            if (list.isEmpty()) HnLoadingLayout.Empty else HnLoadingLayout.Success
        list.onEach {
            it.intimacy_category_avatar = tab?.intimacy_category_icon_3
        }
        adapter?.setList(list)
    }
}