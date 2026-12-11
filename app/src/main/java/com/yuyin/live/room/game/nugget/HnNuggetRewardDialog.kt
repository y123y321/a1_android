package com.yuyin.live.room.game.nugget

import android.os.Bundle
import android.view.View
import android.view.animation.Animation
import android.view.animation.LinearInterpolator
import android.view.animation.RotateAnimation
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.RelativeLayout
import android.widget.TextView
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.hn.library.fresco.FrescoImageView
import com.hn.library.fresco.setControllerOriginal
import com.yuyin.live.R
import com.yuyin.live.base.dialog.BaseDialogFragment
import com.yuyin.live.base.dialog.DialogBuilder
import com.hn.library.ext.invisible
import com.hn.library.ext.onClick
import com.hn.library.ext.setResBackground
import com.yuyin.live.room.game.nugget.adapter.HnNuggetRewardAdapter
import com.yuyin.live.room.game.nugget.model.HnNuggetResultModel

/**
 * @Author: weijun
 * @Date: 2021/8/12 14:54
 * @Description:
 */
class HnNuggetRewardDialog : BaseDialogFragment {

    constructor()
    constructor(dialogBuilder: DialogBuilder) : super(dialogBuilder)

    private val mIsLuck by lazy { arguments?.getBoolean(PARAM_IS_LUCK,false) ?: false }
    private var model:ArrayList<HnNuggetResultModel.DBean.GiftBean> ?= null

    private lateinit var rlRootViewParent:RelativeLayout
    private lateinit var rlRootViewChild:RelativeLayout

    override fun initView(rootView: View?) {
        model = arguments?.getParcelableArrayList(PARAM_MODEL)
        rootView?.apply {
            rlRootViewParent = findViewById(R.id.rlRootViewParent)
            rlRootViewChild = findViewById(R.id.rlRootView)
            if (mIsLuck){
//                rlRootViewParent.setResBackground(R.drawable.icon_nugget_luck_reward_bg)
//                findViewById<ImageView>(R.id.ivRewardTitle).setImageResource(R.drawable.icon_nugget_luck_reward_title)
//                findViewById<ImageView>(R.id.ivTitleBg).setImageResource(R.drawable.icon_nugget_luck_reward_title_bg)
                rlRootViewParent.setResBackground(R.drawable.icon_nugget_dream_reward_bg)
                findViewById<ImageView>(R.id.ivRewardTitle).setImageResource(R.drawable.icon_nugget_dream_reward_title)
                findViewById<ImageView>(R.id.ivTitleBg).setImageResource(R.drawable.icon_nugget_dream_reward_title_bg)

            }else{
                rlRootViewParent.setResBackground(R.drawable.icon_nugget_dream_reward_bg)
                findViewById<ImageView>(R.id.ivRewardTitle).setImageResource(R.drawable.icon_nugget_dream_reward_title)
                findViewById<ImageView>(R.id.ivTitleBg).setImageResource(R.drawable.icon_nugget_dream_reward_title_bg)
            }
            findViewById<ImageView>(R.id.ivBgLight).apply {
                setImageResource(if (mIsLuck) R.drawable.icon_nugget_dream_reward_bg_light else R.drawable.icon_nugget_dream_reward_bg_light)
                clearAnimation()
                startAnimation(getRotateAnimation())
            }
            val rvReward = findViewById<RecyclerView>(R.id.rvReward)
            val llRootView = findViewById<LinearLayout>(R.id.llRootView)
            model?.let {
                if (it.isNotEmpty()){
                    if (it.size == 1){
                        llRootView.invisible(true)
                        rvReward.invisible(false)

                        findViewById<FrescoImageView>(R.id.fivGift).setControllerOriginal(it[0].gift_logo)
                        findViewById<TextView>(R.id.tvNum).apply {
                            text = "x${it[0].gift_number}"
                            setResBackground(if (mIsLuck) R.drawable.icon_nugget_dream_reward_num_bg else R.drawable.icon_nugget_dream_reward_num_bg)
                        }
                        findViewById<TextView>(R.id.tvGiftName).apply {
                            text = "${it[0].gift_name}x${it[0].gift_number}"
                        }
                        rlRootViewChild.setResBackground(if (mIsLuck) R.drawable.icon_nugget_dream_reward_item_bg else R.drawable.icon_nugget_dream_reward_item_bg)
                    } else {
                        llRootView.invisible(false)
                        rvReward.invisible(true)
                        rvReward.apply {
                            layoutManager = GridLayoutManager(context,2)
                            adapter = HnNuggetRewardAdapter().run {
                                isLuck = mIsLuck
                                addData(it)
                                this
                            }
                        }
                    }
                }

            }

            findViewById<RelativeLayout>(R.id.rlRootClick).onClick { dismissAllowingStateLoss() }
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

        fun getInstance(isLuck:Boolean,model:ArrayList<HnNuggetResultModel.DBean.GiftBean>,dismiss:() -> Unit) : HnNuggetRewardDialog =
                HnNuggetRewardDialog(
                        DialogBuilder()
                                .setHeight(358)
                                .setWidth(260)
                                .setShowBottomEnable(false)
                                .setOnBaseDialogDismiss { dismiss() }
                                .setResId(R.layout.dialog_nugget_reward)

                ).apply {
                    arguments = Bundle().apply {
                        putBoolean(PARAM_IS_LUCK,isLuck)
                        putParcelableArrayList(PARAM_MODEL,model)
                    }
                }
    }
}