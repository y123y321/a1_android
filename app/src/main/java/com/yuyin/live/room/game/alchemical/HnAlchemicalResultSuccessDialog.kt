package com.yuyin.live.room.game.alchemical

import android.os.Bundle
import android.view.View
import android.view.animation.*
import android.widget.ImageView
import android.widget.TextView
import com.hn.library.control.HnAppConfigUtil
import com.hn.library.fresco.FrescoImageView
import com.hn.library.fresco.setControllerOriginal
import com.yuyin.live.R
import com.yuyin.live.base.dialog.BaseDialogFragment
import com.yuyin.live.base.dialog.DialogBuilder
import com.hn.library.ext.onClick

/**
 * @Author: weijun
 * @Date: 2021/8/11 12:01
 * @Description:
 */
class HnAlchemicalResultSuccessDialog :
    BaseDialogFragment {

    constructor()
    constructor(dialogBuilder: DialogBuilder) : super(dialogBuilder)

    private val giftLogo by lazy { arguments?.getString(PARAM_GIFT_LOGO,"") ?: "" }
    private val giftName by lazy { arguments?.getString(PARAM_GIFT_NAME,"") ?: "" }
    private val giftCoin by lazy { arguments?.getString(PARAM_GIFT_COIN,"") ?: "" }

    private val isCompose by lazy { arguments?.getBoolean(PARAM_IS_COMPOSE,false) ?: false }

    override fun initView(rootView: View?) {
        rootView?.apply {
            findViewById<ImageView>(R.id.ivBg1).apply {
                clearAnimation()
                startAnimation(getRotateAnimation())
            }
            findViewById<ImageView>(R.id.ivCloud1).apply {
                clearAnimation()
                startAnimation(AnimationUtils.loadAnimation(mActivity, R.anim.shake_nugget_reward))
            }
            findViewById<ImageView>(R.id.ivCloud2).apply {
                clearAnimation()
                startAnimation(AnimationUtils.loadAnimation(mActivity, R.anim.shake_nugget_reward_2))
            }
            findViewById<ImageView>(R.id.ivCloud3).apply {
                clearAnimation()
                startAnimation(AnimationUtils.loadAnimation(mActivity, R.anim.shake_nugget_reward_3))
            }
            findViewById<FrescoImageView>(R.id.fivGift).setControllerOriginal(giftLogo)
            val ivTitle = findViewById<ImageView>(R.id.ivTitle)
            val tvGiftBtn = findViewById<TextView>(R.id.tvGiftBtn)
            val tvHint = findViewById<TextView>(R.id.tvHint)
            if (isCompose){
                ivTitle.setImageResource(R.drawable.icon_alchemical_compose_success_title)
                tvGiftBtn.text = giftName
                tvHint.text = "合成礼物已放入背包"
            }else{
                ivTitle.setImageResource(R.drawable.icon_alchemical_upgrade_success_title)
                tvGiftBtn.text = "$giftName（${giftCoin}${HnAppConfigUtil.getCoinName()}）"
                tvHint.text = "礼物已放入背包"
            }
            tvGiftBtn.onClick { dismissAllowingStateLoss() }
        }
    }

    private fun getRotateAnimation():RotateAnimation =
            RotateAnimation(0f, 360f, Animation.RELATIVE_TO_SELF, 0.5f, Animation.RELATIVE_TO_SELF, 0.5f).apply {
                duration = 5000
                repeatCount = Animation.INFINITE
                interpolator = LinearInterpolator()
                fillAfter = true
            }

    private fun getTranslateAnimation(toY:Float = 180.0f,time:Long = 5000):Animation =
            AnimationUtils.loadAnimation(mActivity, R.anim.shake_nugget_reward)
//            TranslateAnimation(0f,0f,0f,toY).apply {
//                duration = time
//                repeatCount = Animation.INFINITE
//                interpolator = LinearInterpolator()
//                fillAfter = true
//                isFillEnabled = true
//            }

    companion object{

        private const val PARAM_IS_COMPOSE = "PARAM_IS_COMPOSE"
        private const val PARAM_GIFT_LOGO = "PARAM_GIFT_LOGO"
        private const val PARAM_GIFT_NAME = "PARAM_GIFT_NAME"
        private const val PARAM_GIFT_COIN = "PARAM_GIFT_COIN"

        fun getInstance(giftLogo:String,giftName:String,giftCoin:String,isCompose:Boolean,dismiss:() -> Unit): HnAlchemicalResultSuccessDialog =
                HnAlchemicalResultSuccessDialog(
                        DialogBuilder()
                                .setShowBottomEnable(false)
                                .setOnBaseDialogDismiss { dismiss() }
                                .setResId(R.layout.dialog_alchemical_result_success)

                ).apply {
                    arguments = Bundle().apply {
                        putBoolean(PARAM_IS_COMPOSE,isCompose)
                        putString(PARAM_GIFT_LOGO,giftLogo)
                        putString(PARAM_GIFT_NAME,giftName)
                        putString(PARAM_GIFT_COIN,giftCoin)
                    }
                }
    }
}