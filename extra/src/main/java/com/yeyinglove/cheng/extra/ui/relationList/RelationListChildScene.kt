package com.yeyinglove.cheng.extra.ui.relationList

import android.os.Bundle
import android.view.View
import android.view.animation.Animation
import android.view.animation.LinearInterpolator
import android.view.animation.RotateAnimation
import android.widget.TextView
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.GridLayoutManager
import com.bytedance.scene.ktx.get
import com.hn.library.base.adapter.BaseViewHolder
import com.hn.library.base.adapter.CommRecyclerAdapter
import com.hn.library.fresco.FrescoImageView
import com.hn.library.fresco.setControllerDefUrlNoPlace
import com.reslibrarytwo.model.RelationDetailModel
import com.reslibrarytwo.model.RelationListModel
import com.reslibrarytwo.model.RelationTopModel
import com.yeyinglove.cheng.extra.R
import com.yeyinglove.cheng.extra.base.ViewBindingChildScene
import com.yeyinglove.cheng.extra.databinding.SceneRelationListChildBinding
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch

class RelationListChildScene : ViewBindingChildScene<SceneRelationListChildBinding>() {
    private var tab: RelationListModel.DBean? = null
    private var top: RelationTopModel.ListBean? = null

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        tab = arguments?.getParcelable("data")
        top = arguments?.getParcelable("top")

        if (!firstVisible) {
            val vm: RelationListViewModel = scope["vm"]
            val detail = vm.uiState.value.details[tab?.intimacy_category_id ?: ""]
            if (detail == null) {
                initOk = false
                return
            }
            bindData(detail)
        }
    }

    private var firstVisible = true
    private var job: Job? = null
    override fun onVisibleChanged(visible: Boolean) {
        super.onVisibleChanged(visible)
        if (visible) {
            val vm: RelationListViewModel = scope["vm"]
            if (firstVisible) {
                firstVisible = false
                vm.sendEvent(RelationListEvent.LoadDetail(tab?.intimacy_category_id ?: ""))
            }
            if (!initOk) {
                job = lifecycleScope.launch {
                    vm.uiState.collect {
                        val detail = it.details[tab?.intimacy_category_id ?: ""] ?: return@collect
                        bindData(detail)
                    }
                }
            }
        } else {
            job?.cancel()
            job = null
        }
    }

    override fun onDestroyView() {
        job?.cancel()
        job = null
        super.onDestroyView()
    }

    private var initOk = false
    private fun bindData(detail: RelationDetailModel.DBean) {
        initOk = true
        val tab = this.tab ?: return
        val top = this.top

        val anim = RotateAnimation(
            0f,
            360f,
            Animation.RELATIVE_TO_SELF,
            0.5f,
            Animation.RELATIVE_TO_SELF,
            0.5f
        )
        anim.fillAfter = true
        anim.duration = 2000
        anim.repeatCount = -1
        anim.interpolator = LinearInterpolator()
        binding.mIvAnim.visibility = View.VISIBLE
        binding.mIvAnim.startAnimation(anim)

        binding.relationLogo.setControllerDefUrlNoPlace(tab.intimacy_category_icon_1, 219f)
        if (top == null) {
            binding.relationInfoView.visibility = View.GONE
        } else {
            binding.relationInfoView.visibility = View.VISIBLE
            top.intimacy_category_avatar = tab.intimacy_category_icon_3
            binding.relationInfoView.setData(top)
        }

        binding.descTv.text = detail.intimacy_category?.intimacy_category_caption ?: ""

        val reward = ArrayList<RelationDetailModel.Effect>()
        detail.intimacy_category_levels?.onEach {
            val list = it.ornaments
            if (!list.isNullOrEmpty()) {
                for (item in list) {
                    item.level = it.level
                    reward.add(item)
                }
            }
        }
        binding.rewardList.layoutManager = object : GridLayoutManager(sceneContext, 4) {
            override fun canScrollVertically(): Boolean {
                return false
            }
        }
        binding.rewardList.adapter = object : CommRecyclerAdapter() {
            override fun getItemCount(): Int {
                return reward.size
            }

            override fun onBindView(holder: BaseViewHolder, position: Int) {
                val item = reward[position]
                holder.getView<FrescoImageView>(R.id.icon)
                    .setControllerDefUrlNoPlace(item.ornament_static_img)
                holder.getView<TextView>(R.id.name).text = item.ornament_name
                holder.getView<TextView>(R.id.level).text =
                    "(${tab.intimacy_category_name}Lv.${item.level})"
            }

            override fun getLayoutID(position: Int): Int {
                return R.layout.item_relation_reward
            }
        }

        binding.levelList.layoutManager = object : GridLayoutManager(sceneContext, 4) {
            override fun canScrollVertically(): Boolean {
                return false
            }
        }
        binding.levelList.adapter = object : CommRecyclerAdapter() {
            override fun getItemCount(): Int {
                return detail.intimacy_category_levels?.size ?: 0
            }

            override fun onBindView(holder: BaseViewHolder, position: Int) {
                val item = detail.intimacy_category_levels[position]
                holder.getView<FrescoImageView>(R.id.relationLogo)
                    .setControllerDefUrlNoPlace(item.icon)
            }

            override fun getLayoutID(position: Int): Int {
                return R.layout.item_relation_level
            }
        }
    }
}