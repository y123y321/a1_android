package com.yuyin.live.room.game.turntable

import android.os.Bundle
import android.view.View
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.hn.library.recycler.HnLinearLayoutManager
import com.yuyin.live.R
import com.yuyin.live.base.dialog.BaseDialogFragment
import com.yuyin.live.base.dialog.DialogBuilder
import com.hn.library.ext.onClick
import com.yuyin.live.room.game.turntable.adapter.HnTurntableRuleRateAdapter
import com.yuyin.live.room.game.turntable.model.HnTurntableInfoModel

/**
 * @Author: weijun
 * @Date: 2021/9/3 11:00
 * @Description:
 */
class HnTurntableRuleDialog : BaseDialogFragment {

    constructor()
    constructor(dialogBuilder: DialogBuilder) : super(dialogBuilder)

    private var model:HnTurntableInfoModel.DBean.RuleTextBean ?= null

    override fun initView(rootView: View?) {
        model = arguments?.getParcelable(PARAM_CONTENT)
        rootView?.apply {
            findViewById<ImageView>(R.id.ivBack).onClick { dismissAllowingStateLoss() }
            model?.let {
                findViewById<TextView>(R.id.tvRuleContent).text = "${it.text}"
                findViewById<RecyclerView>(R.id.rvEnergy).apply {
                    layoutManager = object :
                        HnLinearLayoutManager(mActivity){
                        override fun canScrollVertically(): Boolean = false
                    }
                    adapter = HnTurntableRuleRateAdapter().run energy@{
                        addData(it.turntable_s_gift)
                        this@energy
                    }
                }
                findViewById<RecyclerView>(R.id.rvLuxury).apply {
                    layoutManager = object :
                        HnLinearLayoutManager(mActivity){
                        override fun canScrollVertically(): Boolean = false
                    }
                    adapter = HnTurntableRuleRateAdapter().run energy@{
                        addData(it.turntable_m_gift)
                        this@energy
                    }
                }
            }

        }
    }

    companion object{

        private const val PARAM_CONTENT = "PARAM_CONTENT"

        fun getInstance(content: HnTurntableInfoModel.DBean.RuleTextBean):HnTurntableRuleDialog =
                HnTurntableRuleDialog(
                        DialogBuilder()
                                .setHeight(448)
                                .setShowBottomEnable(true)
                                .setResId(R.layout.dialog_turntable_rule)
                ).apply {
                    arguments = Bundle().apply { putParcelable(PARAM_CONTENT,content) }
                }
    }
}