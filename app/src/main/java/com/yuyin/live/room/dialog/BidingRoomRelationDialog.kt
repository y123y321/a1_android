package com.yuyin.live.room.dialog

import android.os.Bundle
import android.view.Gravity
import android.view.View
import android.widget.EditText
import android.widget.TextView
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.hn.library.base.adapter.BaseViewHolder
import com.hn.library.base.adapter.CommRecyclerAdapter
import com.hn.library.dialog.TxBaseDialogBuilder
import com.hn.library.dialog.TxBaseDialogFragment
import com.hn.library.utils.HnToastUtils
import com.yuyin.live.R
import com.yuyin.live.room.model.BidingRoomConfigModel

class BidingRoomRelationDialog : TxBaseDialogFragment() {
    override fun getContentView() = R.layout.dialog_biding_room_relation

    override fun getDialogBuilder(): TxBaseDialogBuilder {
        return TxBaseDialogBuilder()
            .setStyleId(R.style.PXTransDialog)
            .setGravity(Gravity.CENTER)
            .setHeight(PARAMS_WrapContent)
            .setWidth(80)
    }

    companion object {
        fun getInstance(model: BidingRoomConfigModel.DBean): BidingRoomRelationDialog {
            val args = Bundle().apply {
                putParcelable("data", model)
            }
            return BidingRoomRelationDialog().apply {
                arguments = args
            }
        }
    }

    override fun initView(view: View) {
        val data = arguments?.getParcelable<BidingRoomConfigModel.DBean>("data") ?: return

        var checkedRelation = -1
        var checkedDays = -1

        isCancelable = false
        var daysAdapter: CommRecyclerAdapter? = null
        val relationRecyclerView = view.findViewById<RecyclerView>(R.id.relationRecyclerView)
        relationRecyclerView.layoutManager = GridLayoutManager(context, 4)
        relationRecyclerView.adapter = object : CommRecyclerAdapter() {
            override fun getItemCount(): Int {
                return data.intimacy_categorys?.size ?: 0
            }

            override fun onBindView(holder: BaseViewHolder, position: Int) {
                val contentTv = holder.getView<TextView>(R.id.contentTv)
                val checkedContentTv = holder.getView<TextView>(R.id.checkedContentTv)
                val disableContentTv = holder.getView<TextView>(R.id.disableContentTv)
                val item = data.intimacy_categorys[position]

                if (item.disable == 1) {
                    disableContentTv.visibility = View.VISIBLE
                    disableContentTv.text = item.intimacy_category_name
                    contentTv.visibility = View.GONE
                    checkedContentTv.visibility = View.GONE
                    return
                }
                disableContentTv.visibility = View.GONE

                if (checkedRelation == position) {
                    contentTv.visibility = View.GONE
                    checkedContentTv.visibility = View.VISIBLE
                    checkedContentTv.text = item.intimacy_category_name
                } else {
                    checkedContentTv.visibility = View.GONE
                    contentTv.visibility = View.VISIBLE
                    contentTv.text = item.intimacy_category_name
                }
            }

            override fun getLayoutID(position: Int): Int {
                return R.layout.item_biding_relation
            }
        }.also {
            it.setOnItemClickListener { position ->
                val clickItem = data.intimacy_categorys[position]
                if (clickItem.disable == 1) {
                    HnToastUtils.showToastShort("关系已达上限，请选择其他关系")
                    return@setOnItemClickListener
                }
                if (checkedRelation != position) {
                    val prePosition = checkedRelation
                    checkedRelation = position
                    if (prePosition != -1) it.notifyItemChanged(prePosition)
                    it.notifyItemChanged(position)
                    //天数关联刷新
                    checkedDays =
                        if (checkedDays < (clickItem.intimacy_days?.size ?: 0)) checkedDays else -1
                    daysAdapter?.notifyDataSetChanged()
                }
            }
        }
        val dayRecyclerView = view.findViewById<RecyclerView>(R.id.dayRecyclerView)
        dayRecyclerView.layoutManager = GridLayoutManager(context, 4)
        dayRecyclerView.adapter = object : CommRecyclerAdapter() {
            override fun getItemCount(): Int {
                val intimacy_days =
                    data.intimacy_categorys?.getOrNull(checkedRelation)?.intimacy_days
                return intimacy_days?.size ?: 0
            }

            override fun onBindView(holder: BaseViewHolder, position: Int) {
                val intimacy_days =
                    data.intimacy_categorys?.getOrNull(checkedRelation)?.intimacy_days ?: return
                val contentTv = holder.getView<TextView>(R.id.contentTv)
                val checkedContentTv = holder.getView<TextView>(R.id.checkedContentTv)
                val item = intimacy_days[position]
                if (checkedDays == position) {
                    contentTv.visibility = View.GONE
                    checkedContentTv.visibility = View.VISIBLE
                    checkedContentTv.text = "${item.days}天"
                } else {
                    checkedContentTv.visibility = View.GONE
                    contentTv.visibility = View.VISIBLE
                    contentTv.text = "${item.days}天"
                }
            }

            override fun getLayoutID(position: Int): Int {
                return R.layout.item_biding_relation
            }
        }.also {
            daysAdapter = it
            it.setOnItemClickListener { position ->
                if (checkedDays != position) {
                    val prePosition = checkedDays
                    checkedDays = position
                    if (prePosition != -1) it.notifyItemChanged(prePosition)
                    it.notifyItemChanged(position)
                }
            }
        }

        val priceEt = view.findViewById<EditText>(R.id.priceEt)

        view.findViewById<View>(R.id.cancelBtn).setOnClickListener {
            mCallBack?.callBack("-1", "", "")
            dismissAllowingStateLoss()
        }
        view.findViewById<View>(R.id.confirmBtn).setOnClickListener {
            if (checkedRelation == -1) {
                HnToastUtils.showToastShort("请选择拍卖关系")
                return@setOnClickListener
            }
            if (checkedDays == -1) {
                HnToastUtils.showToastShort("请选择拍卖天数")
                return@setOnClickListener
            }
            val price = priceEt.text.toString().toIntOrNull()
            if (price == null) {
                HnToastUtils.showToastShort("请设置起拍价格")
                return@setOnClickListener
            }
            val relation =
                data.intimacy_categorys?.getOrNull(checkedRelation) ?: return@setOnClickListener
            val day = relation.intimacy_days?.getOrNull(checkedDays) ?: return@setOnClickListener
            if (price < day.min_price) {
                HnToastUtils.showToastShort("最低起拍价${day.min_price}钻石")
                return@setOnClickListener
            }
            if (price > day.max_price) {
                HnToastUtils.showToastShort("最高起拍价${day.max_price}钻石")
                return@setOnClickListener
            }
            mCallBack?.callBack(relation.intimacy_category_id, day.days, price.toString())
            dismissAllowingStateLoss()
        }
    }

    override fun initData() {
    }
}