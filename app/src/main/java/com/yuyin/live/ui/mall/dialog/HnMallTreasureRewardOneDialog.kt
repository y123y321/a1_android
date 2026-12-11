package com.yuyin.live.ui.mall.dialog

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
import com.yuyin.live.ui.gift.HnSendGiftModel

/**
 * @Author: weijun
 * @Date: 2021/8/17 15:27
 * @Description:
 */
class HnMallTreasureRewardOneDialog :
    BaseDialogFragment {

    constructor()
    constructor(dialogBuilder: DialogBuilder) : super(dialogBuilder)

    private var model: HnSendGiftModel.DBean.GiftListBean? = null

    override fun initView(rootView: View?) {
        rootView?.apply {
            model = arguments?.getParcelable(PARAM_MODEL)
            model?.apply {
                findViewById<FrescoImageView>(R.id.fivGift).setControllerOriginal(gift_logo)
                findViewById<TextView>(R.id.tvGiftNameAndNum).text ="${gift_name}x$gift_number"
//                findViewById<TextView>(R.id.tvGiftNameCoin).text = "${gift_coin}x$gift_number"
//                findViewById<TextView>(R.id.tvGiftNameCoin).visibility=View.VISIBLE
            }
            findViewById<RelativeLayout>(R.id.rlRootView).onClick { dismissAllowingStateLoss() }
            findViewById<ImageView>(R.id.mIvCancel).onClick { dismissAllowingStateLoss() }
            //转起来转起来
            findViewById<ImageView>(R.id.ivBg).apply {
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
        RotateAnimation(
            0f,
            360f,
            Animation.RELATIVE_TO_SELF,
            0.5f,
            Animation.RELATIVE_TO_SELF,
            0.5f
        ).apply {
            duration = 5000
            repeatCount = Animation.INFINITE
            interpolator = LinearInterpolator()
            fillAfter = true
        }

    companion object {

        private const val PARAM_MODEL = "PARAM_MODEL"

        fun getInstance(giftBean: HnSendGiftModel.DBean.GiftListBean): HnMallTreasureRewardOneDialog =
            HnMallTreasureRewardOneDialog(
                DialogBuilder()
                    .setWidth(300)
                    .setHeight(296)
                    .setDimAbout(0.7f)
                    .setShowBottomEnable(false)
                    .setResId(R.layout.dialog_mall_treasure_reward_only_one)
            ).apply {
                arguments = Bundle().apply {
                    putParcelable(PARAM_MODEL, giftBean)
                }
            }
    }
}