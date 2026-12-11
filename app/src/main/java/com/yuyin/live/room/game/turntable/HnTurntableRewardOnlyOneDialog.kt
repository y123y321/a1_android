package com.yuyin.live.room.game.turntable

import android.os.Bundle
import android.view.View
import android.view.animation.Animation
import android.view.animation.LinearInterpolator
import android.view.animation.RotateAnimation
import android.widget.ImageView
import android.widget.RelativeLayout
import android.widget.TextView
import com.hn.library.fresco.FrescoImageView
import com.hn.library.fresco.setControllerOriginal
import com.yuyin.live.R
import com.yuyin.live.base.dialog.BaseDialogFragment
import com.yuyin.live.base.dialog.DialogBuilder
import com.hn.library.ext.onClick
import com.hn.library.fresco.setControllerDefRes
import com.yuyin.live.room.game.turntable.model.HnTurntableResultModel

/**
 * @Author: weijun
 * @Date: 2021/8/17 15:27
 * @Description:
 */
class HnTurntableRewardOnlyOneDialog :
    BaseDialogFragment {

    constructor()
    constructor(dialogBuilder: DialogBuilder) : super(dialogBuilder)

    private var model:HnTurntableResultModel.DBean.RewardBean ?= null

    override fun initView(rootView: View?) {
        rootView?.apply {
            model = arguments?.getParcelable(PARAM_MODEL)
            model?.apply {
                when(user_turntable_extra_id){
                    "-1"->{
                        findViewById<FrescoImageView>(R.id.fivGift).setControllerDefRes(R.drawable.icon_turntable_fragment_gift)

                    }
                    "-2"->{
                        findViewById<FrescoImageView>(R.id.fivGift).setControllerDefRes(R.drawable.icon_turntable_fragment_wear)

                    }
                    else->{
                        findViewById<FrescoImageView>(R.id.fivGift).setControllerOriginal(user_turntable_extra_icon)

                    }
                }

                findViewById<TextView>(R.id.tvGiftNameAndNum).text = "${user_turntable_extra_name}x$user_turntable_extra_number"
            }
            findViewById<RelativeLayout>(R.id.rlRootView).onClick { dismissAllowingStateLoss() }
            //转起来转起来
            findViewById<ImageView>(R.id.ivBg).apply {
                clearAnimation()
                startAnimation(getRotateAnimation())
                postDelayed({
                    try {
                        if (activity == null || isDetached || dialog == null)
                            return@postDelayed
                        dismissAllowingStateLoss()
                    } catch (e: Exception) {
                    }
                }, 3000)
            }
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

        fun getInstance(giftBean: HnTurntableResultModel.DBean.RewardBean): HnTurntableRewardOnlyOneDialog =
                HnTurntableRewardOnlyOneDialog(
                        DialogBuilder()
                                .setWidth(259)
                                .setHeight(261)
                                .setDimAbout(0.7f)
                                .setShowBottomEnable(false)
                                .setResId(R.layout.dialog_turntable_reward_only_one)
                ).apply {
                    arguments = Bundle().apply {
                        putParcelable(PARAM_MODEL,giftBean)
                    }
                }
    }
}