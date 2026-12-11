package com.yuyin.live.room.game.alchemical

import android.os.Bundle
import android.view.View
import android.widget.ImageView
import android.widget.TextView
import com.yuyin.live.R
import com.yuyin.live.base.dialog.BaseDialogFragment
import com.yuyin.live.base.dialog.DialogBuilder
import com.hn.library.ext.onClick

/**
 * @Author: weijun
 * @Date: 2021/8/10 15:40
 * @Description:
 */
class HnRoomAlchemicalComposeFailDialog :
    BaseDialogFragment {

    constructor()
    constructor(dialogBuilder: DialogBuilder) : super(dialogBuilder)

    private val num by lazy { arguments?.getString(PARAM_NUM,"") ?: "" }
    override fun initView(rootView: View?) {
        rootView?.apply {
            findViewById<ImageView>(R.id.ivClose).onClick { dismissAllowingStateLoss() }
            findViewById<TextView>(R.id.tvContent).apply {
                text = "合成礼物需消耗 点金石x$num\\n当前点金石不足，无法合成礼物"
            }
        }
    }

    companion object{

        private const val PARAM_NUM = "PARAM_NUM"

        fun getInstance(num:String) : HnRoomAlchemicalComposeFailDialog =
                HnRoomAlchemicalComposeFailDialog(
                        DialogBuilder()
                                .setHeight(186)
                                .setWidth(295)
                                .setShowBottomEnable(false)
                                .setResId(R.layout.dialog_alchemical_compose_fail)
                ).apply {
                    arguments = Bundle().apply { putString(PARAM_NUM,num) }
                }
    }
}