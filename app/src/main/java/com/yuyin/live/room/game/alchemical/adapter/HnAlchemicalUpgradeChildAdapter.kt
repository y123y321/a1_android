package com.yuyin.live.room.game.alchemical.adapter

import android.view.View
import android.view.animation.Animation
import android.view.animation.LinearInterpolator
import android.view.animation.RotateAnimation
import android.widget.ImageView
import android.widget.TextView
import com.chad.library.adapter.base.BaseQuickAdapter
import com.chad.library.adapter.base.viewholder.BaseViewHolder
import com.hn.library.fresco.FrescoImageView
import com.hn.library.fresco.setControllerOriginal
import com.hn.library.utils.HnLogUtils
import com.yuyin.live.R
import com.hn.library.ext.getResColor
import com.hn.library.ext.visible
import com.yuyin.live.room.game.alchemical.model.HnRoomAlchemicalModel

/**
 * @Author: weijun
 * @Date: 2021/8/10 10:26
 * @Description:
 */
class HnAlchemicalUpgradeChildAdapter :
        BaseQuickAdapter<HnRoomAlchemicalModel.DBean.AlchemyItemsBean.AlchemyGiftSettingContentBean,BaseViewHolder>
        (R.layout.adapter_item_alchemical_upgrade_child) {

    override fun convert(holder: BaseViewHolder, item: HnRoomAlchemicalModel.DBean.AlchemyItemsBean.AlchemyGiftSettingContentBean) {
        holder.apply {
            item.apply {
                getView<ImageView>(R.id.ivLight).apply light@{
                    if (this@light.tag is View.OnAttachStateChangeListener){
                        (this@light.tag as View.OnAttachStateChangeListener?)?.let { listener ->
                            this@light.removeOnAttachStateChangeListener(listener)
                        }
                    }
                }
                if ("-11" == gift_id){

                }else{
                    getView<TextView>(R.id.tvHave).apply {
                        text = "$own_material/"
                        setTextColor(

                                context.getResColor(
                                        if (own_material.toInt() < need_numbers.toInt()) {
                                            getView<FrescoImageView>(R.id.fivGiftChild).imageAlpha = 125
                                            getView<ImageView>(R.id.ivLight).apply light@{
                                                this@light.clearAnimation()
                                                this@light.visible(false)
                                            }
                                            R.color.color_alchemical_unselect
                                        } else{
                                            getView<FrescoImageView>(R.id.fivGiftChild).imageAlpha = 255
                                            getView<ImageView>(R.id.ivLight).apply light@{
                                                this@light.visible(true)
                                                this@light.clearAnimation()
                                                val listener = object : View.OnAttachStateChangeListener{
                                                    override fun onViewAttachedToWindow(v: View?) {
                                                        this@light.startAnimation(RotateAnimation(0f, 360f, Animation.RELATIVE_TO_SELF, 0.5f, Animation.RELATIVE_TO_SELF, 0.5f).apply {
                                                            duration = 5000
                                                            repeatCount = Animation.INFINITE
                                                            interpolator = LinearInterpolator()
                                                            fillAfter = true
                                                        })
                                                    }
                                                    override fun onViewDetachedFromWindow(v: View?) {}
                                                }
                                                this@light.addOnAttachStateChangeListener(listener)
                                                this@light.tag = listener
                                            }
                                            R.color.color_alchemical
                                        }
                                )
                        )
                    }
                    setText(R.id.tvNeed,"$need_numbers")
                    setText(R.id.tvGiftName,gift_name)
                    getView<FrescoImageView>(R.id.fivGiftChild).setControllerOriginal(gift_logo)
                }
            }
        }
    }
}