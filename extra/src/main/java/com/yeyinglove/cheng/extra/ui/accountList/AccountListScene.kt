package com.yeyinglove.cheng.extra.ui.accountList

import android.os.Bundle
import android.view.View
import androidx.recyclerview.widget.LinearLayoutManager
import com.alibaba.android.arouter.facade.annotation.Route
import com.alibaba.android.arouter.launcher.ARouter
import com.bytedance.scene.ktx.viewModels
import com.hn.library.RoutePath
import com.hn.library.config.HnConstants
import com.hn.library.manager.HnAppManager
import com.hn.library.utils.HnPrefUtils
import com.yeyinglove.cheng.extra.MySceneActivity
import com.yeyinglove.cheng.extra.R
import com.yeyinglove.cheng.extra.base.ViewBindingScene
import com.yeyinglove.cheng.extra.base.repeatOnStarted
import com.yeyinglove.cheng.extra.base.setupTitle
import com.yeyinglove.cheng.extra.databinding.SceneAccountListBinding

@Route(path = RoutePath.accountList)
class AccountListScene : ViewBindingScene<SceneAccountListBinding>() {

    private val vm: AccountListViewModel by viewModels()
    private var adapter: AccountAdapter? = null

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val adapter = AccountAdapter()
        this.adapter = adapter

        setupTitle(binding.toolbar, "", "管理") {
            adapter.changeEditMode()
        }

        binding.recyclerView.layoutManager = LinearLayoutManager(sceneContext)
        binding.recyclerView.adapter = adapter
        //点击切换账号
        adapter.setOnItemClickListener { _, _, position ->
//            if (adapter.editMode) return@setOnItemClickListener
            val data = adapter.getItem(position)
            if (data.id.isEmpty()) {
                //添加账号
                resetTeenagersNotOpenTime()
                ARouter.getInstance().build("/main/HnLoginActivity", "app").with(Bundle().apply {
                    putBoolean("addAccount", true)
                }).navigation(sceneContext)
            } else if (data.id != vm.uiState.value.currentId) {
                resetTeenagersNotOpenTime()
                showLoadingDialog()
                vm.sendEvent(AccountListEvent.SelectAccount(data), 1000)
            }
        }
        //点击删除
        adapter.addChildClickViewIds(R.id.tvDelete)
        adapter.setOnItemChildClickListener { _, v, position ->
            val data = adapter.getItem(position)
            when (v.id) {
                R.id.tvDelete -> {
                    vm.sendEvent(AccountListEvent.DeleteAccount(data.id), 1000)
                }
            }
        }
        repeatOnStarted(vm.effect) {
            when (it) {
                is AccountListEffect.DeleteSuccess -> {
                    val index = adapter.data.indexOfFirst { item -> item.id == it.id }
                    if (index != -1) {
                        adapter.removeAt(index)
                    }
                }

                is AccountListEffect.SelectAccountSuccess -> {
                    hideLoadingDialog()
                    HnAppManager.getInstance().finishOthersActivity(MySceneActivity::class.java)
                    ARouter.getInstance().build("/app/HnMainActivity", "app")
                        .navigation(sceneContext)
                    activity?.finish()
                }

                is AccountListEffect.SelectAccountFailure -> {
                    hideLoadingDialog()
                    resetTeenagersNotOpenTime()
                    ARouter.getInstance().build("/main/HnLoginActivity", "app").with(Bundle().apply {
                        putBoolean("addAccount", true)
                        putString("phone", it.account.phone)
                    }).navigation(sceneContext)
                }
            }
        }

        repeatOnStarted(vm.uiState) {
            adapter.currentId = it.currentId
            adapter.setList(it.list)
        }
    }

    private fun resetTeenagersNotOpenTime() {
        HnPrefUtils.setLong(HnConstants.Setting.ADOLESCENT_MODEL_NOTOPEN, 0)
    }
}
