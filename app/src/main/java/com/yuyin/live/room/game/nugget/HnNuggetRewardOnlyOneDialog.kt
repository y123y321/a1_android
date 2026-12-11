package com.yuyin.live.room.game.nugget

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
import com.yuyin.live.room.game.nugget.model.HnNuggetResultModel

/**
 * @Author: weijun
 * @Date: 2021/8/17 15:27
 * @Description:
 */
class HnNuggetRewardOnlyOneDialog :
    BaseDialogFragment {

    constructor()
    constructor(dialogBuilder: DialogBuilder) : super(dialogBuilder)

    private val mIsLuck by lazy { arguments?.getBoolean(PARAM_IS_LUCK,false) ?: false}
    private var model:HnNuggetResultModel.DBean.GiftBean ?= null

    override fun initView(rootView: View?) {
        rootView?.apply {
            model = arguments?.getParcelable(PARAM_MODEL)
            model?.apply {
                findViewById<FrescoImageView>(R.id.fivGift).setControllerOriginal(gift_logo)
                findViewById<TextView>(R.id.tvGiftNameAndNum).text = "${gift_name}x$gift_number"
            }
            if (mIsLuck){
//                findViewById<ImageView>(R.id.ivTitle).setImageResource(R.drawable.icon_nugget_reward_only_one_title)
//                findViewById<ImageView>(R.id.ivBg).setImageResource(R.drawable.icon_nugget_reward_only_one_bg)
                findViewById<ImageView>(R.id.ivTitle).setImageResource(R.drawable.icon_nugget_reward_only_one_title_dream)
                findViewById<ImageView>(R.id.ivBg).setImageResource(R.drawable.icon_nugget_reward_only_one_bg_dream)

            }else{
                findViewById<ImageView>(R.id.ivTitle).setImageResource(R.drawable.icon_nugget_reward_only_one_title_dream)
                findViewById<ImageView>(R.id.ivBg).setImageResource(R.drawable.icon_nugget_reward_only_one_bg_dream)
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

        private const val PARAM_IS_LUCK = "PARAM_IS_LUCK"
        private const val PARAM_MODEL = "PARAM_MODEL"

        fun getInstance(isLuck: Boolean, giftBean: HnNuggetResultModel.DBean.GiftBean): HnNuggetRewardOnlyOneDialog =
                HnNuggetRewardOnlyOneDialog(
                        DialogBuilder()
                                .setWidth(261)
                                .setHeight(265)
                                .setDimAbout(0.7f)
                                .setShowBottomEnable(false)
                                .setResId(R.layout.dialog_nugget_reward_only_one)
                ).apply {
                    arguments = Bundle().apply {
                        putBoolean(PARAM_IS_LUCK,isLuck)
                        putParcelable(PARAM_MODEL,giftBean)
                    }
                }
    }
}