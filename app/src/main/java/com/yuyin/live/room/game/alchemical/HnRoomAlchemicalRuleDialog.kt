package com.yuyin.live.room.game.alchemical

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.hn.library.recycler.HnLinearLayoutManager
import com.yuyin.live.R
import com.yuyin.live.base.dialog.BaseDialogFragment
import com.yuyin.live.base.dialog.DialogBuilder
import com.yuyin.live.room.game.alchemical.adapter.HnAlchemicalRuleAdapter
import com.yuyin.live.room.game.alchemical.model.HnRoomAlchemicalModel

/**
 * @Author: weijun
 * @Date: 2021/8/16 12:00
 * @Description:
 */
class HnRoomAlchemicalRuleDialog :
    BaseDialogFragment {

    constructor()
    constructor(dialogBuilder: DialogBuilder) : super(dialogBuilder)

    private val mContent by lazy { arguments?.getString(PARAM_CONTENT,"") ?: "" }
    private var mData:ArrayList<HnRoomAlchemicalModel.DBean.AlchemyItemsBean> ?= null
    private val mHeaderView by lazy {
        LayoutInflater.from(mActivity).inflate(R.layout.header_alchemical_rule,null).run {
            findViewById<TextView>(R.id.tvContent).text = mContent
            this
        }
    }

    override fun initView(rootView: View?) {
        mData = arguments?.getParcelableArrayList(PARAM_DATA)
        rootView?.apply {
//            findViewById<TextView>(R.id.tvContent).apply {
//                text = mContent
//                movementMethod = ScrollingMovementMethod.getInstance()
//            }
            findViewById<RecyclerView>(R.id.rvContent).apply {
                layoutManager =
                    HnLinearLayoutManager(mActivity)
                adapter = HnAlchemicalRuleAdapter().apply {
                    addHeaderView(mHeaderView)
                    mData?.let { addData(it) }
                }
            }
        }
    }

    companion object{

        private const val PARAM_CONTENT = "PARAM_CONTENT"
        private const val PARAM_DATA = "PARAM_DATA"

        fun getInstance(content:String,mData:ArrayList<HnRoomAlchemicalModel.DBean.AlchemyItemsBean>?):HnRoomAlchemicalRuleDialog =
                HnRoomAlchemicalRuleDialog(
                        DialogBuilder()
                                .setHeight(448)
                                .setWidth(295)
                                .setShowBottomEnable(false)
                                .setResId(R.layout.dialog_alchemical_rule)
                ).apply {
                    arguments = Bundle().apply {
                        putString(PARAM_CONTENT,content)
                        putParcelableArrayList(PARAM_DATA,mData)
                    }
                }
    }
}