package com.yuyin.live.room.game.turntable

import android.os.Bundle
import android.view.View
import android.view.animation.Animation
import android.view.animation.LinearInterpolator
import android.view.animation.RotateAnimation
import android.widget.LinearLayout
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.yuyin.live.R
import com.yuyin.live.base.dialog.BaseDialogFragment
import com.yuyin.live.base.dialog.DialogBuilder
import com.hn.library.ext.onClick
import com.yuyin.live.room.game.turntable.adapter.HnTurntableRewardAdapter
import com.yuyin.live.room.game.turntable.model.HnTurntableResultModel

/**
 * @Author: weijun
 * @Date: 2021/8/12 14:54
 * @Description:
 */
class HnTurntableRewardDialog : BaseDialogFragment {

    constructor()
    constructor(dialogBuilder: DialogBuilder) : super(dialogBuilder)

    private var model:ArrayList<HnTurntableResultModel.DBean.RewardBean> ?= null

    override fun initView(rootView: View?) {
        model = arguments?.getParcelableArrayList(PARAM_MODEL)
        rootView?.apply {
            model?.let {
                findViewById<RecyclerView>(R.id.rvReward).apply {
                    layoutManager = GridLayoutManager(context,if (it.size == 2 || it.size == 4) 2 else 3)
                    adapter = HnTurntableRewardAdapter().run {
                        addData(it)
                        this
                    }
                }
            }
            findViewById<LinearLayout>(R.id.rlRootClick).onClick { dismissAllowingStateLoss() }
        }
    }

    private fun getRotateAnimation(): RotateAnimation =
            RotateAnimation(0f, 360f, Animation.RELATIVE_TO_SELF, 0.5f, Animation.RELATIVE_TO_SELF, 0.5f).apply {
                duration = 5000
                repeatCount = Animation.INFINITE
                interpolator = LinearInterpolator()
                fillAfter = true
            }

    companion object{

        private const val PARAM_MODEL = "PARAM_MODEL"

        fun getInstance(model:ArrayList<HnTurntableResultModel.DBean.RewardBean>) : HnTurntableRewardDialog =
                HnTurntableRewardDialog(
                        DialogBuilder()
                                .setDimAbout(0.7f)
                                .setShowBottomEnable(false)
                                .setResId(R.layout.dialog_turntable_reward)

                ).apply {
                    arguments = Bundle().apply {
                        putParcelableArrayList(PARAM_MODEL,model)
                    }
                }
    }
}