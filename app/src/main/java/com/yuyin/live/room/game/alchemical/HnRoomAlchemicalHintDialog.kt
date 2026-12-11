package com.yuyin.live.room.game.alchemical

import android.view.View
import com.yuyin.live.R
import com.yuyin.live.base.dialog.BaseDialogFragment
import com.yuyin.live.base.dialog.DialogBuilder

/**
 * @Author: weijun
 * @Date: 2021/8/12 17:54
 * @Description:
 */
class HnRoomAlchemicalHintDialog :
    BaseDialogFragment {

    constructor()
    constructor(dialogBuilder: DialogBuilder) : super(dialogBuilder)

    override fun initView(rootView: View?) {

    }

    companion object{

        fun getInstance(): HnRoomAlchemicalHintDialog =
                HnRoomAlchemicalHintDialog(
                        DialogBuilder()
                                .setWidth(295)
                                .setHeight(173)
                                .setShowBottomEnable(false)
                                .setResId(R.layout.dialog_alchemical_hint)
                )
    }
}