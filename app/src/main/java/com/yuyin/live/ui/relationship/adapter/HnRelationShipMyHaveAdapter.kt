package com.yuyin.live.ui.relationship.adapter

import com.hn.library.utils.HnColorfulNicknameUtil

import android.graphics.Typeface
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.RelativeLayout
import android.widget.TextView
import com.chad.library.adapter.base.BaseQuickAdapter
import com.chad.library.adapter.base.viewholder.BaseViewHolder
import com.hn.library.fresco.FrescoImageView
import com.yuyin.live.R
import com.hn.library.ext.*
import com.hn.library.fresco.setControllerDefUrlNoPlace
import com.yuyin.live.ui.relationship.model.HnRelationShipListModel

/**
 * @Author: weijun
 * @Date: 2021/10/13 17:01
 * @Description:
 */
class HnRelationShipMyHaveAdapter
    :
    BaseQuickAdapter<HnRelationShipListModel.DBean.ListBean, BaseViewHolder>(R.layout.adapter_relationship_my_have) {


    private var mEditStatus = true
    override fun convert(holder: BaseViewHolder, item: HnRelationShipListModel.DBean.ListBean) {
        holder.apply {
            item.apply item@{
                /**
                 * return when (relationId) {
                "5" -> "情侣 .lovers"
                "3" -> "闺蜜 .confidante"
                "2" -> "兄弟 .brother"
                "1" -> "小跟班 .attendant"
                else -> "挚友 .friend"
                }
                 */
                if (user_intimacy_id == "-987") {
                    setGone(R.id.rlMyRelationRoot, true)
                    setGone(R.id.ivNoPeople, false)
                    getView<ImageView>(R.id.ivNoPeople).onClick {
                        onItemChildClickListener.onItemClick(
                            this@item,
                            adapterPosition
                        )
                    }
                    getView<LinearLayout>(R.id.rlMyRelationRoot).setOnClickListener(null)
                    getView<ImageView>(R.id.ivReduce).setOnClickListener(null)
                    getView<FrescoImageView>(R.id.fivRelationHeader).setOnClickListener(null)
                } else {
                    setGone(R.id.ivNoPeople, true)
                    when (user_intimacy_category_id) {
                        "5" -> {
                            getView<TextView>(R.id.tvRelationName).apply {
                                text = intimacy_category_name
                                setTextColor(context.getResColor(R.color.color_relation_ship_lovers_text))
                            }
                            getView<LinearLayout>(R.id.rlMyRelationRoot).apply {
                                setBackgroundSample(R.drawable.icon_userhome_relation_ship_lovers_bg)
                                onClick {
                                    onItemChildClickListener.onItemClick(
                                        this@item,
                                        adapterPosition
                                    )
                                }
                            }
                            getView<ImageView>(R.id.ivRelationBorder).setBitmapSample(R.drawable.icon_relation_ship_lovers_wear_big)
                            getView<TextView>(R.id.tvRelationDays).apply {
//                                text = "${build_duration}天"
                                text = getDayShowText(false)
                                setTextColor(context.getResColor(R.color.color_relation_ship_lovers_text))
                            }
                            getView<TextView>(R.id.tvRelationText).apply {
                                text = user_intimacy_declaration
                                setTextColor(context.getResColor(R.color.color_relation_ship_lovers_text))
                            }
                            getView<RelativeLayout>(R.id.rlTextRoot).setBackgroundSample(R.drawable.icon_relation_ship_lovers_text_big)
                        }
                        "3" -> {
                            getView<TextView>(R.id.tvRelationName).apply {
                                text = intimacy_category_name
                                setTextColor(context.getResColor(R.color.color_relation_ship_confidante_text))
                            }
                            getView<LinearLayout>(R.id.rlMyRelationRoot).apply {
                                setBackgroundSample(R.drawable.icon_userhome_relation_ship_confidante_bg)
                                onClick {
                                    onItemChildClickListener.onItemClick(
                                        this@item,
                                        adapterPosition
                                    )
                                }
                            }
                            getView<ImageView>(R.id.ivRelationBorder).setBitmapSample(R.drawable.icon_relation_ship_confidante_wear_big)
                            getView<TextView>(R.id.tvRelationDays).apply {
//                                text = "${build_duration}天"
                                text = getDayShowText(false)
                                setTextColor(context.getResColor(R.color.color_relation_ship_confidante_text))
                            }
                            getView<TextView>(R.id.tvRelationText).apply {
                                text = user_intimacy_declaration
                                setTextColor(context.getResColor(R.color.color_relation_ship_confidante_text))
                            }
                            getView<RelativeLayout>(R.id.rlTextRoot).background =
                                context.getResDrawable(R.drawable.icon_relation_ship_confidante_text_big)
                        }
                        "2" -> {
                            getView<TextView>(R.id.tvRelationName).apply {
                                text = intimacy_category_name
                                setTextColor(context.getResColor(R.color.color_relation_ship_brother_text))
                            }
                            getView<LinearLayout>(R.id.rlMyRelationRoot).apply {
                                setBackgroundSample(R.drawable.icon_userhome_relation_ship_brother_bg)
                                onClick {
                                    onItemChildClickListener.onItemClick(
                                        this@item,
                                        adapterPosition
                                    )
                                }
                            }
                            getView<ImageView>(R.id.ivRelationBorder).setBitmapSample(R.drawable.icon_relation_ship_brother_wear_big)
                            getView<TextView>(R.id.tvRelationDays).apply {
//                                text = "${build_duration}天"
                                text = getDayShowText(false)
                                setTextColor(context.getResColor(R.color.color_relation_ship_brother_text))
                            }
                            getView<TextView>(R.id.tvRelationText).apply {
                                text = user_intimacy_declaration
                                setTextColor(context.getResColor(R.color.color_relation_ship_brother_text))
                            }
                            getView<RelativeLayout>(R.id.rlTextRoot).background =
                                context.getResDrawable(R.drawable.icon_relation_ship_brother_text_big)
                        }
                        "1" -> {
                            getView<TextView>(R.id.tvRelationName).apply {
                                text = intimacy_category_name
                                setTextColor(context.getResColor(R.color.color_relation_ship_attendant_text))
                            }
                            getView<LinearLayout>(R.id.rlMyRelationRoot).apply {
                                setBackgroundSample(R.drawable.icon_userhome_relation_ship_attendant_bg)
                                onClick {
                                    onItemChildClickListener.onItemClick(
                                        this@item,
                                        adapterPosition
                                    )
                                }
                            }
                            getView<ImageView>(R.id.ivRelationBorder).setBitmapSample(R.drawable.icon_relation_ship_attendant_wear_big)
                            getView<TextView>(R.id.tvRelationDays).apply {
//                                text = "${build_duration}天"
                                text = getDayShowText(false)
                                setTextColor(context.getResColor(R.color.color_relation_ship_attendant_text))
                            }
                            getView<TextView>(R.id.tvRelationText).apply {
                                text = user_intimacy_declaration
                                setTextColor(context.getResColor(R.color.color_relation_ship_attendant_text))
                            }
                            getView<RelativeLayout>(R.id.rlTextRoot).background =
                                context.getResDrawable(R.drawable.icon_relation_ship_attendant_text_big)
                        }
                        else -> {
                            getView<TextView>(R.id.tvRelationName).apply {
                                text = intimacy_category_name
                                setTextColor(context.getResColor(R.color.color_relation_ship_friend_text))
                            }
                            getView<LinearLayout>(R.id.rlMyRelationRoot).apply {
                                setBackgroundSample(R.drawable.icon_userhome_relation_ship_friend_bg)
                                onClick {
                                    onItemChildClickListener.onItemClick(
                                        this@item,
                                        adapterPosition
                                    )
                                }
                            }
                            getView<ImageView>(R.id.ivRelationBorder).setBitmapSample(R.drawable.icon_relation_ship_friend_wear_big)
                            getView<TextView>(R.id.tvRelationDays).apply {
//                                text = "${build_duration}天"
                                text = getDayShowText(false)
                                setTextColor(context.getResColor(R.color.color_relation_ship_friend_text))
                            }
                            getView<TextView>(R.id.tvRelationText).apply {
                                text = user_intimacy_declaration
                                setTextColor(context.getResColor(R.color.color_relation_ship_friend_text))
                            }
                            getView<RelativeLayout>(R.id.rlTextRoot).background =
                                context.getResDrawable(R.drawable.icon_relation_ship_friend_text_big)
                        }
                    }
                    getView<FrescoImageView>(R.id.fivRelationHeader).apply {
                        setControllerDefUrlNoPlace(user_avatar)
                        onClick { onItemChildClickListener.onUserHeaderClick(user_id) }
                    }
                    getView<TextView>(R.id.tvRelationLv).apply {
                        text = "LV$user_level"
                        typeface =
                            Typeface.createFromAsset(context.assets, "fonts/DIN_Alternate_Bold.ttf")
                    }
                    setText(R.id.tvRelationUserName, HnColorfulNicknameUtil.buildNickname(user_nickname, user_colorful_nickname))
                    setGone(R.id.ivReduce, mEditStatus)
                    getView<ImageView>(R.id.ivReduce).onClick {
                        onItemChildClickListener.onReduceClick(this@item, adapterPosition)
                    }
                }

            }
        }
    }

   public override fun getDefItemCount(): Int {
        return super.getDefItemCount()
    }

    fun updateEditStatus(status: Boolean) {
        mEditStatus = status
        notifyDataSetChanged()
    }

    interface OnItemChildClickListener {
        fun onUserHeaderClick(userId: String)
        fun onReduceClick(model: HnRelationShipListModel.DBean.ListBean, pos: Int)
        fun onItemClick(model: HnRelationShipListModel.DBean.ListBean, pos: Int)
    }

    private lateinit var onItemChildClickListener: OnItemChildClickListener

    inner class Builder : OnItemChildClickListener {
        private lateinit var onUserHeaderClickVal: (userId: String) -> Unit
        private lateinit var onReduceClickVal: (model: HnRelationShipListModel.DBean.ListBean, pos: Int) -> Unit
        private lateinit var onItemClickVal: (model: HnRelationShipListModel.DBean.ListBean, pos: Int) -> Unit

        fun onUserHeaderClickFun(listener: (userId: String) -> Unit) {
            onUserHeaderClickVal = listener
        }

        override fun onUserHeaderClick(userId: String) {
            onUserHeaderClickVal.invoke(userId)
        }

        fun onReduceClickFun(listener: (model: HnRelationShipListModel.DBean.ListBean, pos: Int) -> Unit) {
            onReduceClickVal = listener
        }

        override fun onReduceClick(model: HnRelationShipListModel.DBean.ListBean, pos: Int) {
            onReduceClickVal.invoke(model, pos)
        }

        fun onItemClickFun(listener: (model: HnRelationShipListModel.DBean.ListBean, pos: Int) -> Unit) {
            onItemClickVal = listener
        }

        override fun onItemClick(model: HnRelationShipListModel.DBean.ListBean, pos: Int) {
            onItemClickVal.invoke(model, pos)
        }
    }

    fun setListener(listener: Builder.() -> Unit) {
        this.onItemChildClickListener = Builder().apply { listener() }
    }
}