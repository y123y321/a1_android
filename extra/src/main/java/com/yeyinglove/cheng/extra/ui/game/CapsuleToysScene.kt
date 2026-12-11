package com.yeyinglove.cheng.extra.ui.game

import android.os.Bundle
import android.view.View
import android.view.ViewGroup.MarginLayoutParams
import androidx.lifecycle.lifecycleScope
import com.alibaba.android.arouter.facade.annotation.Route
import com.alibaba.android.arouter.launcher.ARouter
import com.bytedance.scene.ktx.viewModels
import com.hn.library.RoutePath
import com.hn.library.dialog.CommDialog
import com.hn.library.utils.HnServiceErrorUtil
import com.hn.library.utils.HnSystemUtils
import com.hn.library.utils.HnToastUtils
import com.hn.library.utils.HnUtils
import com.reslibrarytwo.model.CapsuleToysDetailModel
import com.reslibrarytwo.model.CapsuleToysPlayResult
import com.tencent.qgame.animplayer.AnimConfig
import com.tencent.qgame.animplayer.inter.IAnimListener
import com.tencent.qgame.animplayer.util.ScaleType
import com.yeyinglove.cheng.extra.R
import com.yeyinglove.cheng.extra.base.ViewBindingDialog
import com.yeyinglove.cheng.extra.base.finish
import com.yeyinglove.cheng.extra.base.repeatOnStarted
import com.yeyinglove.cheng.extra.databinding.SceneCapsuleToysBinding
import kotlinx.coroutines.launch

@Route(path = RoutePath.capsuleToys)
class CapsuleToysScene : ViewBindingDialog<SceneCapsuleToysBinding>() {

    private val vm: CapsuleToysViewModel by viewModels()
    private var roomId: String? = null
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val screenWidth = HnUtils.getWidthInPx(sceneContext)
        binding.animView.layoutParams = binding.animView.layoutParams.also {
            it.height = (screenWidth * 1.267).toInt()
        }
        binding.bgIv.layoutParams = binding.bgIv.layoutParams.also {
            it.height = (screenWidth * 1.267).toInt()
        }

        binding.bgIv2.layoutParams = binding.bgIv2.layoutParams.also {
            (it as MarginLayoutParams).bottomMargin =
                binding.bgIv.layoutParams.height - HnSystemUtils.dip2px(56)
        }
        binding.top.setOnClickListener { finish() }

        roomId = arguments?.getString("roomId")
        if (roomId == null) return
        binding.animView.setScaleType(ScaleType.CENTER_CROP)
        binding.animView.setLoop(1)
        binding.animView.setAnimListener(object : IAnimListener {
            override fun onVideoConfigReady(config: AnimConfig) = true
            override fun onFailed(errorType: Int, errorMsg: String?) {
                lifecycleScope.launch {
                    animState = 1
                    showPlayResult()
                }
            }

            override fun onVideoComplete() {
                lifecycleScope.launch {
                    animState = 1
                    showPlayResult()
                }
            }

            override fun onVideoDestroy() {
            }

            override fun onVideoRender(frameIndex: Int, config: AnimConfig?) {
            }

            override fun onVideoStart() {
            }

        })

        binding.historyIv.setOnClickListener { CapsuleToysHistoryDialog().show(this) }
        binding.ruleIv.setOnClickListener {
            val url = vm.uiState.value.info?.rule_url
            if (url == null) {
                vm.sendEvent(CapsuleToysEvent.LoadGameInfo(roomId!!))
                return@setOnClickListener
            }
            CapsuleToysRuleDialog(url).show(this)
        }

        //抽奖按钮
        binding.type1.setOnClickListener {
            if (type == "S") return@setOnClickListener
            type = "S"
            binding.type1.setImageResource(R.drawable.game_capsule_type_btn1)
            binding.type2.setImageResource(R.drawable.game_capsule_type_btn2_n)
            updateCostView(vm.uiState.value.info)
        }
        binding.type2.setOnClickListener {
            if (type == "M") return@setOnClickListener
            type = "M"
            binding.type2.setImageResource(R.drawable.game_capsule_type_btn2)
            binding.type1.setImageResource(R.drawable.game_capsule_type_btn1_n)
            updateCostView(vm.uiState.value.info)
        }
        binding.playBtn1.setOnClickListener { startPlay(1, type) }
        binding.playBtn10.setOnClickListener { startPlay(10, type) }
        binding.playBtn30.setOnClickListener { startPlay(30, type) }

        repeatOnStarted(vm.uiState) {
            binding.diamondTv.text =
                "${vm.uiState.value.info?.getoUserStatProfile()?.user_coin ?: 0}"
            updateCostView(it.info)
        }
        repeatOnStarted(vm.effect) {
            when (it) {
                is CapsuleToysEffect.PlaySuccess -> {
                    playResult = it.result
                    showPlayResult()
                }

                is CapsuleToysEffect.PlayError -> {
                    binding.loadingLayout.visibility = View.INVISIBLE
                    binding.animView.visibility = View.INVISIBLE
                    HnToastUtils.showToastShort(it.msg)
                    if (HnServiceErrorUtil.USER_COIN_NOT_ENOUGH == it.code) {
                        showRechargeDialog()
                    }
                }
            }
        }

        //加载游戏信息
        vm.sendEvent(CapsuleToysEvent.LoadGameInfo(roomId!!))
    }

    override fun onDestroyView() {
        binding.animView.stopPlay()
        super.onDestroyView()
    }

    private fun updateCostView(info: CapsuleToysDetailModel.DBean?) {
        val coin = if (type == "S") {
            info?.singleCouponCoinS
        } else {
            info?.singleCouponCoinM
        }
        if (coin == null) {
            binding.playCost1.visibility = View.INVISIBLE
            binding.playCost10.visibility = View.INVISIBLE
            binding.playCost30.visibility = View.INVISIBLE
        } else {
            binding.playCost1.text = "$coin"
            binding.playCost10.text = "${coin * 10}"
            binding.playCost30.text = "${coin * 30}"
            binding.playCost1.visibility = View.VISIBLE
            binding.playCost10.visibility = View.VISIBLE
            binding.playCost30.visibility = View.VISIBLE
        }
    }

    private var type = "S"
    private var animState = 0
    private var playResult: CapsuleToysPlayResult.DBean? = null
    private fun startPlay(times: Int, type: String) {
        animState = 0
        playResult = null
        binding.loadingLayout.visibility = View.VISIBLE
        binding.animView.visibility = View.VISIBLE
        binding.animView.startPlay(requireSceneContext().assets, "capsule_toys.mp4")
        vm.sendEvent(CapsuleToysEvent.StartPlay(times, type))
    }

    private fun showPlayResult() {
        if (animState == 1 && playResult != null) {
            binding.loadingLayout.visibility = View.INVISIBLE
            binding.animView.visibility = View.INVISIBLE
            val gift = playResult?.reward
            if (!gift.isNullOrEmpty()) {
                CapsuleToysResultDialog(gift).show(this)
            }
        }
    }

    private fun showRechargeDialog() {
        CommDialog.newInstance(activity)
            .setTitleHint("余额不足")
            .setContent("当前钻石不足，是否充值？")
            .setLeftText("取消")
            .setRightText("充值")
            .setClickTwoListener(object : CommDialog.TwoSelDialog {
                override fun leftClick() {}

                override fun rightClick() {
                    ARouter.getInstance().build("/main/HnRechargeCoinActivity", "app").navigation()
                }
            })
    }
}