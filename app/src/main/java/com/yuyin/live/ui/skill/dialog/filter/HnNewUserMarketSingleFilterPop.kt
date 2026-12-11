package com.yuyin.live.ui.skill.dialog.filter

import android.content.Context
import android.view.Gravity
import android.view.View
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.hn.library.recycler.HnLinearLayoutManager
import com.yuyin.live.R
import com.yuyin.live.ui.skill.adapter.filter.HnNewUserMarketFilterAdapter
import com.yuyin.live.ui.skill.adapter.filter.HnNewUserMarketFilterModel
import razerdp.basepopup.BasePopupWindow

/**
 * @Author: weijun
 * @Date: 2021/12/10 15:08
 * @Description:
 */
class HnNewUserMarketSingleFilterPop constructor(context: Context) : BasePopupWindow(context) {

    override fun onCreateContentView(): View = createPopupById(R.layout.page_skill_single_filter)

    private val mAdapter by lazy(LazyThreadSafetyMode.NONE) {
        HnNewUserMarketFilterAdapter().apply adapter@{
            contentView?.findViewById<RecyclerView>(R.id.mRecycler)?.apply {
                layoutManager = HnLinearLayoutManager(
                    context,
                    LinearLayoutManager.VERTICAL,
                    false
                )
                setHasFixedSize(true)
                adapter = this@adapter
            }
            setOnItemClickListener { adapter, view, position ->
                takeIf { position < 0 || position > data.size }?.run { return@setOnItemClickListener }
                mOnItemClickListener.invoke(data[position], position)
                dismiss()
            }
        }
    }

    fun setData(list: ArrayList<HnNewUserMarketFilterModel>) {
        mAdapter.setList(list)
    }

    fun init() {
        setAlignBackground(true)
        setAlignBackgroundGravity(Gravity.TOP)
        setOutSideDismiss(true)
    }

    lateinit var mOnItemClickListener: (model: HnNewUserMarketFilterModel, position: Int) -> Unit
}