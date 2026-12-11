package com.yuyin.live.ui.skill.adapter

import android.view.View
import android.widget.TextView
import androidx.core.content.ContextCompat
import com.chad.library.adapter.base.BaseQuickAdapter
import com.chad.library.adapter.base.viewholder.BaseViewHolder
import com.hn.library.config.HnConstants
import com.hn.library.control.HnUserControl
import com.hn.library.utils.HnUtils
import com.reslibrarytwo.model.HnSkillLevelModel
import com.yuyin.live.R
import com.hn.library.ext.getResDrawable
import com.hn.library.ext.otherwise
import com.hn.library.ext.yes

/**
 * @Author: weijun
 * @Date: 2021/4/22 11:26
 * @Description:
 */
class HnSkillLevelNameAdapter(private val itemWidth:Int,private val myLevel:Int):
        BaseQuickAdapter<HnSkillLevelModel.DBean.ListBean,BaseViewHolder>(R.layout.adapter_skill_level_name_item){

    override fun convert(holder: BaseViewHolder, item: HnSkillLevelModel.DBean.ListBean) {
        holder.apply {
            itemView.apply {
                layoutParams = layoutParams.apply {
                    width = itemWidth
                }
            }
            item.apply {
                setText(R.id.tvLevelName,"V$technician_level_level${technician_level_name.run {
                    contains("/").yes {
                        (HnConstants.BOY == HnUserControl.getInstance().userGender).yes {
                            substring(0,indexOf("/"))
                        }.otherwise {
                            substring(indexOf("/")+1,length)
                        }
                    }.otherwise { 
                        this
                    }
                }}")
                setVisible(R.id.ivV, myLevel == technician_level_level.toInt())
                setVisible(R.id.viewLevelLeft,adapterPosition != 0)
                setVisible(R.id.viewLevelRight,adapterPosition != itemCount-1)
                when (adapterPosition) {
                    0 -> getView<TextView>(R.id.tvLevelName).setPadding(HnUtils.dip2px(context,14.0f),0,0,0)
                    itemCount - 1 -> getView<TextView>(R.id.tvLevelName).setPadding(0,0,HnUtils.dip2px(context,10.0f),0)
                    else -> getView<TextView>(R.id.tvLevelName).setPadding(0,0,0,0)
                }
                when {
                    myLevel == technician_level_level.toInt() -> {
                        when {
                            adapterPosition == 0 -> {
//                                getView<View>(R.id.viewLevelLeft).background = context.getResDrawable(R.drawable.shape_main_left_radius_4)
                                getView<View>(R.id.viewLevelRight).background = context.getResDrawable(R.drawable.shape_main_left_transparent)
                            }
                            adapterPosition+1 == itemCount -> {
                                getView<View>(R.id.viewLevelLeft).background = context.getResDrawable(R.drawable.shape_main_right_radius_4)
//                                getView<View>(R.id.viewLevelRight).background = context.getResDrawable(R.drawable.shape_main_right_radius_4)
                            }
                            else -> {
                                getView<View>(R.id.viewLevelLeft).background = context.getResDrawable(R.drawable.shape_main_left)
                                getView<View>(R.id.viewLevelRight).background = context.getResDrawable(R.drawable.shape_main_right_transparent)
                            }
                        }
                        setTextColor(R.id.tvLevelName,ContextCompat.getColor(context,R.color.comm_text_color_main))
                    }
                    //2>1
                    myLevel > technician_level_level.toInt() -> {
                        when {
                            adapterPosition == 0 -> {
//                                getView<View>(R.id.viewLevelLeft).background = context.getResDrawable(R.drawable.shape_main_left_radius_4)
                                getView<View>(R.id.viewLevelRight).background = context.getResDrawable(R.drawable.shape_main_left_radius_4)
                            }
                            adapterPosition+1 == itemCount -> {
                                getView<View>(R.id.viewLevelLeft).background = context.getResDrawable(R.drawable.shape_main_right_radius_4)
//                                getView<View>(R.id.viewLevelRight).background = context.getResDrawable(R.drawable.shape_main_right_radius_4)
                            }
                            else -> {
                                getView<View>(R.id.viewLevelLeft).background = context.getResDrawable(R.drawable.shape_main_left)
                                getView<View>(R.id.viewLevelRight).background = context.getResDrawable(R.drawable.shape_main_left)
                            }
                        }
                        setTextColor(R.id.tvLevelName,ContextCompat.getColor(context,R.color.comm_text_color_main))
                    }
                    else -> {
                        when {
                            adapterPosition == 0 -> {
//                                getView<View>(R.id.viewLevelLeft).background = context.getResDrawable(R.drawable.shape_main_left_radius_4_transparent)
                                getView<View>(R.id.viewLevelRight).background = context.getResDrawable(R.drawable.shape_main_left_radius_4_transparent)
                            }
                            adapterPosition+1 == itemCount -> {
                                getView<View>(R.id.viewLevelLeft).background = context.getResDrawable(R.drawable.shape_main_right_radius_4_transparent)
//                                getView<View>(R.id.viewLevelRight).background = context.getResDrawable(R.drawable.shape_main_right_radius_4_transparent)
                            }
                            else -> {
                                getView<View>(R.id.viewLevelLeft).background = context.getResDrawable(R.drawable.shape_main_left_transparent)
                                getView<View>(R.id.viewLevelRight).background = context.getResDrawable(R.drawable.shape_main_right_transparent)
                            }
                        }
                        setTextColor(R.id.tvLevelName,ContextCompat.getColor(context,R.color.comm_text_color_black_s))
                    }
                }
            }
        }
    }
}