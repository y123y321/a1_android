package com.yuyin.live.ui.mall.dialog

import android.os.Bundle
import android.view.View
import android.view.animation.Animation
import android.view.animation.LinearInterpolator
import android.view.animation.RotateAnimation
import android.widget.ImageView
import android.widget.LinearLayout
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.yuyin.live.R
import com.yuyin.live.base.dialog.BaseDialogFragment
import com.yuyin.live.base.dialog.DialogBuilder
import com.hn.library.ext.onClick
import com.yuyin.live.ui.gift.HnSendGiftModel

/**
 * @Author: weijun
 * @Date: 2021/8/12 14:54
 * @Description:
 */
class HnMallTreasureRewardDialog :
    BaseDialogFragment {

    constructor()
    constructor(dialogBuilder: DialogBuilder) : super(dialogBuilder)

    private var model:ArrayList<HnSendGiftModel.DBean.GiftListBean> ?= null

    override fun initView(rootView: View?) {
        model = arguments?.getParcelableArrayList(PARAM_MODEL)
        rootView?.apply {
            model?.let {
                findViewById<RecyclerView>(R.id.rvReward).apply {
                    layoutManager = GridLayoutManager(context, 3)
                    adapter = HnMallTreasureRewardAdapter().run {
                        addData(it)
                        this
                    }
                }
            }
            findViewById<LinearLayout>(R.id.rlRootClick).onClick { dismissAllowingStateLoss() }
            findViewById<ImageView>(R.id.mIvCancel).onClick { dismissAllowingStateLoss() }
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

        fun getInstance(model:ArrayList<HnSendGiftModel.DBean.GiftListBean>) : HnMallTreasureRewardDialog =
                HnMallTreasureRewardDialog(
                        DialogBuilder()
                                .setWidth(300)
                                .setDimAbout(0.7f)
                                .setShowBottomEnable(false)
                                .setResId(R.layout.dialog_mall_treasure_reward)

                ).apply {
                    arguments = Bundle().apply {
                        putParcelableArrayList(PARAM_MODEL,model)
                    }
                }
    }
}