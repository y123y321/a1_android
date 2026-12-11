package com.yuyin.live.ui.skill.dialog

import android.content.Context
import android.view.Gravity
import android.view.View
import androidx.recyclerview.widget.RecyclerView
import com.hn.library.recycler.HnLinearLayoutManager
import com.yuyin.live.R
import com.yuyin.live.ui.skill.adapter.HnSkillSimpleTextFilterAdapter
import com.hn.library.ext.no
import com.yuyin.live.ui.skill.model.HnSkillSimpleTextFilterModel
import razerdp.basepopup.BasePopupWindow

/**
 * @Author: weijun
 * @Date: 2021/4/23 11:31
 * @Description:
 */
class HnSkillGoldPop constructor(context: Context) :BasePopupWindow(context){

    override fun onCreateContentView(): View = createPopupById(R.layout.page_skill_gold_filter)

    var mCurrentType = -1
    val mAdapter by lazy {
        HnSkillSimpleTextFilterAdapter().apply mm@{
            contentView?.apply {
                findViewById<RecyclerView>(R.id.rvFilter)?.apply {
                    layoutManager =
                        HnLinearLayoutManager(
                            context,
                            HnLinearLayoutManager.VERTICAL,
                            false
                        )
                    setHasFixedSize(true)
                    adapter = this@mm
                }
            }
        }
    }

    inline fun init(crossinline block : (pos:Int,model: HnSkillSimpleTextFilterModel) -> Unit) {
        setAlignBackground(true)
        setAlignBackgroundGravity(Gravity.TOP)
        setOutSideDismiss(true)
        mAdapter.setOnItemClickListener { _, _, position ->
            mAdapter.apply {
                (position >= data.size).no {
                    data.forEachIndexed { index, model ->
                        model.isCheck = position == index
                    }
                    notifyDataSetChanged()
                    dismiss()
                    block(position,data[position])
                }
            }
        }
    }

    fun show(anchorView: View?,type:Int,mData:ArrayList<HnSkillSimpleTextFilterModel>){
        mCurrentType = type
        mAdapter.apply {
            data.clear()
            addData(mData)
        }
        showPopupWindow(anchorView)
    }
}