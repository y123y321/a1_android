package com.yeyinglove.cheng.extra.ui.myRelation

import android.os.Bundle
import android.view.View
import com.alibaba.android.arouter.facade.annotation.Route
import com.bytedance.scene.ktx.set
import com.bytedance.scene.ktx.viewModels
import com.hn.library.RoutePath
import com.hn.library.statusbar.HnStatusBarCompat
import com.hn.library.utils.ViewColor
import com.yeyinglove.cheng.extra.base.ViewBindingScene
import com.yeyinglove.cheng.extra.base.repeatOnStarted
import com.yeyinglove.cheng.extra.base.setupTitle
import com.yeyinglove.cheng.extra.base.setupViewPager
import com.yeyinglove.cheng.extra.databinding.SceneMyRelationBinding

@Route(path = RoutePath.myRelation)
class MyRelationScene : ViewBindingScene<SceneMyRelationBinding>() {
    private val vm: MyRelationViewModel by viewModels()
    private var initOk = false

    /**是否显示删除按钮*/
    var editMode = false
        private set
    private var childScene: Array<MyRelationChildScene>? = null


    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        HnStatusBarCompat.cancelLightStatusBar(requireActivity())
        binding.statusBarView.layoutParams = binding.statusBarView.layoutParams.apply {
            height = ViewColor.getStatusBarHeight(requireActivity())
        }
        scope["vm"] = vm

        val userId = arguments?.getString("userId")
        if (userId == null) {
            setupTitle(binding.toolbar, "我的关系", "管理") {
                editMode = !editMode
                val scene = childScene?.get(binding.tabLayout.currentTab) ?: return@setupTitle
                scene.setEditMode(editMode)
            }
        } else {
            setupTitle(binding.toolbar, "Ta的关系")
        }

        val tabId = arguments?.getString("tabId")
        repeatOnStarted(vm.uiState) {
            val tabs = it.tabs
            if (tabs.isNotEmpty() && !initOk) {
                initOk = true

                var initTab = 0
                val labels = Array(tabs.size) { i ->
                    return@Array tabs[i].intimacy_category_name
                }
                val children = Array(tabs.size) { i ->
                    if (tabId != null && tabs[i].intimacy_category_id == tabId) {
                        initTab = i
                    }
                    return@Array MyRelationChildScene().apply {
                        setArguments(Bundle().apply {
                            putParcelable("data", tabs[i])
                            putString("userId", userId)
                        })
                    }
                }
                childScene = children

                setupViewPager(binding.viewPager, binding.tabLayout, children, labels, initTab)
            }
        }
    }
}
