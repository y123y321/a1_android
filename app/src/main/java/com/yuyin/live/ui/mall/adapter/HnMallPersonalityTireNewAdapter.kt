package com.yuyin.live.ui.mall.adapter

import android.text.TextUtils
import android.widget.RelativeLayout
import android.widget.TextView
import com.chad.library.adapter.base.BaseQuickAdapter
import com.chad.library.adapter.base.module.LoadMoreModule
import com.chad.library.adapter.base.viewholder.BaseViewHolder
import com.facebook.drawee.drawable.ScalingUtils
import com.hn.library.fresco.FrescoImageView
import com.hn.library.fresco.setControllerOriginal
import com.hn.library.utils.HnUtils
import com.hn.library.view.edit.HnSkinTextView
import com.reslibrarytwo.model.HnMallListModel
import com.yuyin.live.R
import com.hn.library.ext.getResDrawable
import com.hn.library.ext.invisible
import com.hn.library.ext.visible
import com.yuyin.live.ui.mall.fragment.HnPersonalityTireFragment

/**
 * @Author: weijun
 * @Date: 2021/9/7 14:19
 * @Description:
 */
class HnMallPersonalityTireNewAdapter(
        private val isShowPreview:Boolean,
        private val isEntranceEffects:Boolean,
        private val isScore:Boolean,
        private val mType:String
) :BaseQuickAdapter<HnMallListModel.DBean.ListBean, BaseViewHolder>
    (R.layout.adapter_mall_personality_tire_new),LoadMoreModule{

    var pressPosition = 0 //选中位置
    var lastPressPosition = 0 //上次选中位置

    override fun convert(holder: BaseViewHolder, item: HnMallListModel.DBean.ListBean) {
        holder.apply {
            item.apply {
                getView<RelativeLayout>(R.id.hrlRootView).apply {
                    background = context.getResDrawable(if (adapterPosition == pressPosition) R.drawable.shape_mall_item_bg_select else R.drawable.shape_mall_item_bg)
                }
                getView<TextView>(R.id.tvPreview).apply { visible(isShowPreview) }
                getView<HnSkinTextView>(R.id.mTvPrice).apply {
                    text = when(ornament_buy_category){
                        HnMallListModel.BuyTypeScore -> {
                            setLeftDrawable(R.drawable.icon_integral_small)
                            if (ornament_effective_day == "-1"){
                                "$ornament_sale_score/永久"
                            }else{
                                "$ornament_sale_score/${ornament_effective_day}天"
                            }
                        }
                        HnMallListModel.BuyTypeCoin -> {
                            setLeftDrawable(R.drawable.icon_coin_48)
                            if (ornament_effective_day == "-1"){
                                "$ornament_sale_coin/永久"
                            }else{
                                "$ornament_sale_coin/${ornament_effective_day}天"
                            }
                        }
                        "-1" -> {
                            setLeftDrawable(0)
                            "永久"
                        }
                        else -> {
                            setLeftDrawable(0)
                            ""
                        }
                    }
                }
                getView<FrescoImageView>(R.id.mIvImage).apply iv@{
                    hierarchy?.let { gdh ->
                        gdh.actualImageScaleType = if (HnPersonalityTireFragment.PersonalityHeadTitle == mType)
                            ScalingUtils.ScaleType.CENTER_INSIDE
                        else
                            ScalingUtils.ScaleType.CENTER_CROP
                    }
                    this@iv.layoutParams = (this@iv.layoutParams as RelativeLayout.LayoutParams).apply {
                        width = if (isEntranceEffects)
                                    RelativeLayout.LayoutParams.MATCH_PARENT
                                else
                                    HnUtils.dip2px(context,92.0f)
                        height = RelativeLayout.LayoutParams.WRAP_CONTENT
                        leftMargin = if (isEntranceEffects) HnUtils.dip2px(context,4.0f) else 0
                        rightMargin = if (isEntranceEffects) HnUtils.dip2px(context,4.0f) else 0
                    }
                    aspectRatio=if(isEntranceEffects) 2.477f else 1f  //2.177f
                    setControllerOriginal(ornament_static_img)
                }
                setText(R.id.tvName, ornament_name)

                getView<TextView>(R.id.tvTag).apply {
                    if (TextUtils.isEmpty(buy_category)){
                        invisible(false)
                    }else{
                        invisible(true)
                        text = buy_category
                    }
                }

//                if (isShowPreview){
//                    getView<TextView>(R.id.tvPreview).onClick { mListener.invoke(adapterPosition,this) }
//                    getView<TextView>(R.id.tvName).onClick { mListener.invoke(adapterPosition,this) }
//                }
            }
        }
    }

    lateinit var mListener:(pos:Int,HnMallListModel.DBean.ListBean) -> Unit
    fun setPreviewListener(listener : (pos:Int,HnMallListModel.DBean.ListBean) -> Unit){
        this.mListener = listener
    }
}