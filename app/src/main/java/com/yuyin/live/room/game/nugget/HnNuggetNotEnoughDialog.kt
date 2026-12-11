package com.yuyin.live.room.game.nugget

import android.os.Bundle
import android.view.View
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import com.yuyin.live.R
import com.yuyin.live.ui.account.activity.HnRechargeCoinActivity
import com.yuyin.live.base.dialog.BaseDialogFragment
import com.yuyin.live.base.dialog.DialogBuilder
import com.hn.library.ext.getResColor
import com.hn.library.ext.onClick
import com.hn.library.ext.setResBackground

/**
 * @Author: weijun
 * @Date: 2021/8/11 20:22
 * @Description:
 */
class HnNuggetNotEnoughDialog : BaseDialogFragment {

    constructor()
    constructor(dialogBuilder: DialogBuilder) : super(dialogBuilder)

    private val mIsLuck by lazy { arguments?.getBoolean(PARAM_IS_LICK,false) ?: false  }

    override fun initView(rootView: View?) {
        rootView?.apply {
            findViewById<ImageView>(R.id.ivTitle).setImageResource(if (mIsLuck) R.drawable.icon_nugget_dream_buy_not_enough_title else R.drawable.icon_nugget_dream_buy_not_enough_title)
            mActivity?.let {
                findViewById<TextView>(R.id.tvHint).setTextColor(it.getResColor(if (mIsLuck) R.color.color_nugget_dream_text else R.color.color_nugget_dream_text))
            }
            findViewById<ImageView>(R.id.ivCancel).apply {
                setImageResource(if (mIsLuck) R.drawable.icon_nugget_dream_buy_not_enough_cancel else R.drawable.icon_nugget_dream_buy_not_enough_cancel)
                onClick { dismissAllowingStateLoss() }
            }
            findViewById<ImageView>(R.id.ivRecharge).apply {
                setImageResource(if (mIsLuck) R.drawable.icon_nugget_dream_buy_not_enough_recharge else R.drawable.icon_nugget_dream_buy_not_enough_recharge)
                onClick {
                    dismissAllowingStateLoss()
                    mActivity?.let { HnRechargeCoinActivity.luncher(it) }
                }
            }
            findViewById<LinearLayout>(R.id.llRootView).setResBackground(if (mIsLuck) R.drawable.icon_nugget_buy_tool_dream else R.drawable.icon_nugget_buy_tool_dream)
        }
    }

    companion object{

        const val PARAM_IS_LICK = "PARAM_IS_LICK"

        fun getInstance(isLuck:Boolean):HnNuggetNotEnoughDialog =
                HnNuggetNotEnoughDialog(
                        DialogBuilder()
                                .setWidth(311)
                                .setHeight(222)
                                .setShowBottomEnable(false)
                                .setResId(R.layout.dialog_nugget_recharge_not_enough)
                ).apply {
                    arguments = Bundle().apply {
                        putBoolean(PARAM_IS_LICK,isLuck)
                    }
                }
    }
}