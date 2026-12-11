package com.yuyin.live.ui.setting.dialog

import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.hn.library.base.adapter.BaseViewHolder
import com.hn.library.base.adapter.CommRecyclerAdapter
import com.hn.library.recycler.HnLinearLayoutManager
import com.yuyin.live.R
import com.yuyin.live.base.dialog.BaseDialogFragment
import com.yuyin.live.base.dialog.DialogBuilder
import com.yuyin.live.ui.setting.activity.HnUserInfoCollectChildActivity

/**
 * 创建日期：2022/5/7 9:38 上午
 *
 * @author lixiaodong
 * @version 1.0
 * 类说明：时间选择器
 */
class TimeSelectorDialog : BaseDialogFragment {
    constructor(builder: DialogBuilder) : super(builder)
    constructor() : super()

    companion object {
        fun newInstance(list: ArrayList<String>): TimeSelectorDialog {
            val args = Bundle()
                .apply {
                    putSerializable(HnUserInfoCollectChildActivity.FIELD_TIME_RANGE, list)
                }
            val builder = DialogBuilder().apply {
                mShowBottomEnable = true
                resId = R.layout.dialog_time_selector
                bundle = args
            }
            return TimeSelectorDialog(builder)
        }
    }

    override fun initView(rootView: View?) {
        super.initView(rootView)
        val recyclerView = rootView?.findViewById<RecyclerView>(R.id.rv_list)
        rootView?.findViewById<TextView>(R.id.tv_cancel)
            ?.setOnClickListener { dismissAllowingStateLoss() }

        recyclerView?.apply {
            layoutManager =
                HnLinearLayoutManager(activity)
            adapter = mAdapter
            setHasFixedSize(true)
        }

        val timeRanges =
            arguments?.getSerializable(HnUserInfoCollectChildActivity.FIELD_TIME_RANGE) as ArrayList<String>
        if (timeRanges != null) {
            mTimes.clear()
            mTimes.addAll(timeRanges)
            mAdapter.notifyDataSetChanged()
        }
    }

    private val mTimes: ArrayList<String> = arrayListOf()

    private val mAdapter by lazy {
        object : CommRecyclerAdapter() {
            override fun getItemCount() = mTimes.size

            override fun onBindView(holder: BaseViewHolder?, position: Int) {
                holder?.apply {
                    setTextViewText(R.id.tv_name, mTimes[position])
                    setGone(R.id.view_line, adapterPosition != itemCount - 1)
                }
            }

            override fun getLayoutID(position: Int) = R.layout.adapter_time_selector_list
        }.apply {
            setOnItemClickListener {
                mCallback?.invoke(mTimes[it])
                dismissAllowingStateLoss()
            }
        }
    }

    private var mCallback: ((value: String) -> Unit)? = null
    fun setOnSelectedListener(callback: (value: String) -> Unit): TimeSelectorDialog {
        mCallback = callback
        return this
    }
}