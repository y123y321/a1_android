package com.yuyin.live.ui.fansgroup.adapter

import android.view.animation.AnimationUtils
import android.view.animation.LinearInterpolator
import android.widget.ImageView
import android.widget.TextView
import com.chad.library.adapter.base.BaseMultiItemQuickAdapter
import com.chad.library.adapter.base.viewholder.BaseViewHolder
import com.reslibrarytwo.model.HnFansGroupInfoModel
import com.yuyin.live.R
import com.hn.library.ext.getResDrawable
import com.hn.library.ext.otherwise
import com.hn.library.ext.yes

/**
 * @Author: weijun
 * @Date: 2021/5/26 10:50
 * @Description:
 */
class HnFansGroupSignAdapter :
        BaseMultiItemQuickAdapter<HnFansGroupInfoModel.DBean.SignInInfoBean.ListBean, BaseViewHolder>() {

    init {
        addItemType(HnFansGroupInfoModel.DBean.SignInInfoBean.ListBean.SIGN_DAYNOMAL, R.layout.adapter_fans_group_sign_day_nomal)
        addItemType(HnFansGroupInfoModel.DBean.SignInInfoBean.ListBean.SIGN_DAYEND, R.layout.adapter_fans_group_sign_day_end)
    }

    var today:Int = 0

    override fun convert(holder: BaseViewHolder, item: HnFansGroupInfoModel.DBean.SignInInfoBean.ListBean) {
        holder.apply {
            item.apply {
                setText(R.id.tvGiftNum,"礼物*$gift_number")
                when {
                    adapterPosition + 1 < today -> {//当前item小于今天
                        ("Y" == sign_in_flg).yes {
                            //已签到
                            setGone(R.id.ivBlack,true)
                            setGone(R.id.tvSignText,true)
                            getView<TextView>(R.id.tvSignTitle).apply {
                                text = "已签到"
                                background = context.getResDrawable(R.drawable.shape_fans_group_sign_title_border)
                            }
                        }.otherwise {
                            //待补签
                            setGone(R.id.ivBlack,false)
                            setGone(R.id.tvSignText,false)
                            getView<TextView>(R.id.tvSignTitle).apply {
                                text = "第${adapterPosition + 1}天"
                                background = context.getResDrawable(R.drawable.shape_fans_group_sign_title_2)
                            }
                        }
                        getView<ImageView>(R.id.ivGiftBg).clearAnimation()
                    }
                    adapterPosition + 1 == today -> {//当前item == 今天
                        setGone(R.id.tvSignText,true)
                        setGone(R.id.ivBlack,true)
                        ("Y" == sign_in_flg).yes {
                            getView<TextView>(R.id.tvSignTitle).apply {
                                text = "已签到"
                                background = context.getResDrawable(R.drawable.shape_fans_group_sign_title_border)
                            }
                            getView<ImageView>(R.id.ivGiftBg).clearAnimation()
                        }.otherwise {
                            //转起来
                            getView<ImageView>(R.id.ivGiftBg).apply {
                                startAnimation(
                                        AnimationUtils.loadAnimation(context, R.anim.anim_rotate_from_self).apply {
                                            interpolator = LinearInterpolator()
                                            repeatCount = -1
                                            duration = 3000
                                        }
                                )
                            }
                            getView<TextView>(R.id.tvSignTitle).apply {
                                text = "第${adapterPosition + 1}天"
                                background = context.getResDrawable(R.drawable.shape_fans_group_sign_title_2)
                            }
                        }
                    }
                    adapterPosition + 1 > today -> {//当前item大于今天
                        setGone(R.id.ivBlack,true)
                        setGone(R.id.tvSignText,true)
                        getView<TextView>(R.id.tvSignTitle).apply {
                            text = "第${adapterPosition + 1}天"
                            background = context.getResDrawable(R.drawable.shape_fans_group_sign_title_2)
                        }
                        getView<ImageView>(R.id.ivGiftBg).clearAnimation()
                    }
                }

                when (itemViewType){
                    HnFansGroupInfoModel.DBean.SignInInfoBean.ListBean.SIGN_DAYNOMAL -> {

                    }
                    HnFansGroupInfoModel.DBean.SignInInfoBean.ListBean.SIGN_DAYEND -> {

                    }
                }
            }
        }
    }
}