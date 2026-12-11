package com.yeyinglove.cheng.extra.ui.relationList

import android.os.Bundle
import android.view.View
import com.alibaba.android.arouter.facade.annotation.Route
import com.bytedance.scene.ktx.set
import com.bytedance.scene.ktx.viewModels
import com.hn.library.RoutePath
import com.hn.library.statusbar.HnStatusBarCompat
import com.yeyinglove.cheng.extra.base.ViewBindingScene
import com.yeyinglove.cheng.extra.base.repeatOnStarted
import com.yeyinglove.cheng.extra.base.setupTitle
import com.yeyinglove.cheng.extra.base.setupViewPager
import com.yeyinglove.cheng.extra.databinding.SceneRelationListBinding

@Route(path = RoutePath.relationList)
class RelationListScene : ViewBindingScene<SceneRelationListBinding>() {
    private val vm: RelationListViewModel by viewModels()
    private var initOk = false

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        HnStatusBarCompat.cancelLightStatusBar(requireActivity())
        scope["vm"] = vm
        setupTitle(binding.toolbar, "关系")

        repeatOnStarted(vm.uiState) {
            val tabs = it.tabs
            if (tabs.isNotEmpty() && !initOk) {
                initOk = true

                val labels = Array(tabs.size) { i ->
                    return@Array tabs[i].intimacy_category_name
                }
                val children = Array(tabs.size) { i ->
                    return@Array RelationListChildScene().apply {
                        setArguments(Bundle().apply {
                            putParcelable("data", tabs[i])
                            val topList = it.pages[tabs[i].intimacy_category_id]
                            if (topList != null) {
                                putParcelable("top", topList)
                            }
                        })
                    }
                }

                setupViewPager(binding.viewPager, binding.tabLayout, children, labels)
            }
        }

        val userId = arguments?.getString("userId")
        vm.sendEvent(RelationListEvent.LoadData(userId))
    }
}