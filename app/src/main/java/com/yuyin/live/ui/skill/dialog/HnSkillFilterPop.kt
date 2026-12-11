package com.yuyin.live.ui.skill.dialog

import android.content.Context
import android.view.Gravity
import android.view.View
import android.widget.TextView
import com.hn.library.config.HnConstants
import com.reslibrarytwo.model.HnSkillFilterModel
import com.yuyin.live.R
import com.yuyin.live.ui.skill.adapter.filter.HnSkillFilterCoinPriceAdapter
import com.yuyin.live.ui.skill.adapter.filter.HnSkillFilterPriceAdapter
import com.yuyin.live.ui.skill.adapter.filter.HnSkillFilterSexAdapter
import com.yuyin.live.ui.skill.model.HnPriceFilterModel
import com.yuyin.live.ui.skill.model.HnSexFilterModel
import com.hn.library.ext.onClick
import com.hn.library.ext.visible
import razerdp.basepopup.BasePopupWindow

/**
 * @ClassName: HnSkillFilterPop
 * @Author: TTKJ-A
 * @Date: 2021/1/27 10:39
 * @Description:
 */
class HnSkillFilterPop constructor(context: Context) :BasePopupWindow(context) {

    override fun onCreateContentView(): View = createPopupById(R.layout.page_skill_filter)

    private var lastSexPosition :Int= 0
    private val mSexAdapter by lazy {
        HnSkillFilterSexAdapter(arrayListOf<HnSexFilterModel>()).apply sexAdapter@{
            setOnItemClickListener { a, view, position ->
                try {
                    (a.data as ArrayList<HnSexFilterModel>).let {
                        if (lastSexPosition >= data.size || lastSexPosition >= a.data.size) {
                            return@setOnItemClickListener
                        }
                        it[lastSexPosition].isCheck = false
                        this@sexAdapter.notifyItemChanged(lastSexPosition)

                        it[position].isCheck = true
                        this@sexAdapter.notifyItemChanged(position)

                        lastSexPosition = position
                    }
                }catch (e:ClassCastException){
                    e.printStackTrace()
                }
            }
            contentView?.apply {
                findViewById<androidx.recyclerview.widget.RecyclerView>(R.id.rvFilterSex)?.apply {
                    layoutManager = androidx.recyclerview.widget.GridLayoutManager(context, 3)
                    setHasFixedSize(true)
                    adapter = this@sexAdapter
                }
            }
        }
    }

    private var lastPricePosition :Int= 0
    private val mPriceAdapter by lazy {
        HnSkillFilterPriceAdapter(arrayListOf<HnPriceFilterModel>()).apply priceAdapter@{
            setOnItemClickListener { a, view, position ->
                try {
                    (a.data as ArrayList<HnPriceFilterModel>).let {
                        if (lastPricePosition >= data.size || lastPricePosition >= a.data.size) {
                            return@setOnItemClickListener
                        }
                        it[lastPricePosition].isCheck = false
                        this@priceAdapter.notifyItemChanged(lastPricePosition)

                        it[position].isCheck = true
                        this@priceAdapter.notifyItemChanged(position)

                        lastPricePosition = position
                    }
                }catch (e:ClassCastException){
                    e.printStackTrace()
                }
            }
            contentView?.apply {
                findViewById<androidx.recyclerview.widget.RecyclerView>(R.id.rvFilterPrice)?.apply {
                    layoutManager = androidx.recyclerview.widget.GridLayoutManager(context, 3)
                    setHasFixedSize(true)
                    adapter = this@priceAdapter
                }
            }
        }
    }

    private var lastCoinPricePosition :Int= 0
    private val mCoinPriceAdapter by lazy {
        HnSkillFilterCoinPriceAdapter(arrayListOf<HnSkillFilterModel.DBean.PriceBean>()).apply coinPriceAdapter@{
            setOnItemClickListener { a, view, position ->
                try {
                    (a.data as ArrayList<HnSkillFilterModel.DBean.PriceBean>).let {
                        if (lastCoinPricePosition >= data.size || lastCoinPricePosition >= a.data.size) {
                            return@setOnItemClickListener
                        }
                        it[lastCoinPricePosition].isCheck = false
                        this@coinPriceAdapter.notifyItemChanged(lastCoinPricePosition)

                        it[position].isCheck = true
                        this@coinPriceAdapter.notifyItemChanged(position)

                        lastCoinPricePosition = position
                    }
                }catch (e:ClassCastException){
                    e.printStackTrace()
                }
            }
            contentView?.apply {
                findViewById<androidx.recyclerview.widget.RecyclerView>(R.id.rvFilterCoinPrice)?.apply {
                    layoutManager = androidx.recyclerview.widget.GridLayoutManager(context, 3)
                    setHasFixedSize(true)
                    adapter = this@coinPriceAdapter
                }
            }
        }
    }


    private var sexPos :Int= 0
    private var sortPos :Int= 0
    private var pricePos :Int= -1

    fun setData(sex :Int,sort :Int ,price :Int){
        sexPos=sex;
        sortPos=sort;
        pricePos=price;
        if(sex>=0&&sex<mSexAdapter.data.size){
            if (lastSexPosition >= mSexAdapter.data.size) {
                return
            }
            mSexAdapter.data[lastSexPosition].isCheck = false
            mSexAdapter.notifyItemChanged(lastSexPosition)
            mSexAdapter.data[sex].isCheck = true
            mSexAdapter.notifyItemChanged(sex)
            lastSexPosition = sex
        }

        if(sort>=0&&sort<mPriceAdapter.data.size){
            if (lastPricePosition >= mPriceAdapter.data.size) {
                return
            }
            mPriceAdapter.data[lastPricePosition].isCheck = false
            mPriceAdapter.notifyItemChanged(lastPricePosition)
            mPriceAdapter.data[sort].isCheck = true
            mPriceAdapter.notifyItemChanged(sort)
            lastPricePosition = sort
        }
        if(price>=0&&price<mCoinPriceAdapter.data.size){
            if (lastCoinPricePosition >= mCoinPriceAdapter.data.size) {
                return
            }
            mCoinPriceAdapter.data[lastCoinPricePosition].isCheck = false
            mCoinPriceAdapter.notifyItemChanged(lastCoinPricePosition)
            mCoinPriceAdapter.data[price].isCheck = true
            mCoinPriceAdapter.notifyItemChanged(price)
            lastCoinPricePosition = price
        }
    }

    fun init(mCoinPriceData: ArrayList<HnSkillFilterModel.DBean.PriceBean>,callback : (sex:String,price:String,min:Int,max:Int,sexPos:Int,sortPos:Int,pricePos:Int) -> Unit) {
//        isOutSideTouchable = true
        setAlignBackground(true)
        setAlignBackgroundGravity(Gravity.TOP)
        setOutSideDismiss(true)
        mSexAdapter.apply {
            data.clear()
            addData(arrayListOf<HnSexFilterModel>().run {
                add(
                    HnSexFilterModel(
                        HnConstants.ALLSEX,
                        "不限",
                        true
                    )
                )
                add(
                    HnSexFilterModel(
                        HnConstants.BOY,
                        "只看男生",
                        false
                    )
                )
                add(
                    HnSexFilterModel(
                        HnConstants.GIRL,
                        "只看女生",
                        false
                    )
                )
                this
            })
            notifyDataSetChanged()
        }
        mPriceAdapter.apply {
            data.clear()
            addData(arrayListOf<HnPriceFilterModel>().run {
                add(
                    HnPriceFilterModel(
                        "",
                        "不限",
                        true
                    )
                )
                add(
                    HnPriceFilterModel(
                        "high_price",
                        "高至低",
                        false
                    )
                )
                add(
                    HnPriceFilterModel(
                        "low_price",
                        "低至高",
                        false
                    )
                )
                this
            })
            notifyDataSetChanged()
        }
        if (mCoinPriceData.size > 0){
            mCoinPriceAdapter.apply {
                data.clear()
                addData(mCoinPriceData)
                notifyDataSetChanged()
            }
        }
        contentView?.apply {
            findViewById<androidx.recyclerview.widget.RecyclerView>(R.id.rvFilterCoinPrice).visible(mCoinPriceData.size > 0)
            findViewById<androidx.recyclerview.widget.RecyclerView>(R.id.tvCoinPriceTitle).visible(mCoinPriceData.size > 0)
            findViewById<TextView>(R.id.mTvReset).onClick {
                lastSexPosition = 0
                lastPricePosition = 0
                lastCoinPricePosition = 0

                var sex = ""
                var price = ""

                mSexAdapter.apply {
                    data.forEachIndexed { index, it ->
                        it.isCheck = index == 0
                        if (it.isCheck){
                            sex = it.id
                        }
                    }
                    notifyDataSetChanged()
                }
                mPriceAdapter.apply {
                    data.forEachIndexed{ index, it ->
                        it.isCheck = index == 0
                        if (it.isCheck){
                            price = it.id
                        }
                    }
                    notifyDataSetChanged()
                }
                mCoinPriceAdapter.apply adapter@{
                    data.apply {
                        if (size > 0){
                            forEachIndexed { index, it ->
                                it.isCheck = false
                            }
                            this@adapter.notifyDataSetChanged()
                        }
                    }
                }

                callback(sex,price,-1, -1,0,0,-1)
            }
            findViewById<TextView>(R.id.mTvSure).onClick {
                var sex = ""
                var price = ""
                var min = -1
                var max = -1

                var sexPos=0;
                var sortPos=0;
                var pricePos=-1;
                mSexAdapter.data.forEach {
                    if (it.isCheck){
                        sex = it.id
                        sexPos=mSexAdapter.data.indexOf(it);
                    }
                }
                mPriceAdapter.data.forEach {
                    if (it.isCheck){
                        price = it.id
                        sortPos=mPriceAdapter.data.indexOf(it);
                    }
                }
                mCoinPriceAdapter.apply price@{
                    data.apply {
                        if (size > 0){
                            forEach {
                                if (it.isCheck){
                                    min = it.min
                                    max = it.max
                                    pricePos=mCoinPriceAdapter.data.indexOf(it);
                                }
                            }
                        }
                    }
                }
                callback(sex,price,min, max,sexPos,sortPos,pricePos)
                dismiss()
            }
        }
       setData(sexPos,sortPos,pricePos);
    }
}