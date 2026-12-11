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
import com.yuyin.live.room.game.turntable.adapter.HnTurntableRuleAdapter
import com.yuyin.live.room.game.turntable.model.HnTurntableIntroModel

/**
 * @Author: weijun
 * @Date: 2021/9/2 19:23
 * @Description:
 */
class HnTurntableEnergyIntroDialog :
    BaseDialogFragment {

    constructor()
    constructor(dialogBuilder: DialogBuilder) : super(dialogBuilder)

    private val intro by lazy { arguments?.getString(PARAM_INTRO,"") ?: "" }
    private val category by lazy { arguments?.getString(PARAM_CATEGORY,"") ?: "" }
    private var model:ArrayList<HnTurntableIntroModel.DBean.ListBean> ?= null

    override fun initView(rootView: View?) {
        model = arguments?.getParcelableArrayList(PARAM_MODEL)
        rootView?.apply {
            findViewById<ImageView>(R.id.ivBack).onClick { dismissAllowingStateLoss() }
            findViewById<TextView>(R.id.tvRuleContent).text = "$intro"
            model?.let {
                findViewById<RecyclerView>(R.id.rvRule).apply {
                    layoutManager =
                        HnLinearLayoutManager(context)
                    adapter = HnTurntableRuleAdapter().apply { addData(it) }
                }
            }
        }
    }

    companion object{

        private const val PARAM_INTRO = "PARAM_INTRO"
        private const val PARAM_CATEGORY = "PARAM_CATEGORY"
        private const val PARAM_MODEL = "PARAM_MODEL"

        fun getInstance(category:String,intro:String?,model:ArrayList<HnTurntableIntroModel.DBean.ListBean>) : HnTurntableEnergyIntroDialog =
                HnTurntableEnergyIntroDialog(
                    DialogBuilder()
                            .setHeight(448)
                            .setShowBottomEnable(true)
                            .setResId(R.layout.dialog_turntable_energy_intro)
            ).apply {
                arguments = Bundle().apply {
                    putString(PARAM_INTRO,intro)
                    putString(PARAM_CATEGORY,category)
                    putParcelableArrayList(PARAM_MODEL,model)
                }
            }

    }
}