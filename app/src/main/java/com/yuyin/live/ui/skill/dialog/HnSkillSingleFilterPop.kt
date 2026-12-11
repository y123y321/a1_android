package com.yuyin.live.ui.skill.dialog

import android.content.Context
import androidx.recyclerview.widget.RecyclerView
import android.view.Gravity
import android.view.View
import androidx.recyclerview.widget.LinearLayoutManager
import com.hn.library.config.HnConstants
import com.hn.library.recycler.HnLinearLayoutManager
import com.yuyin.live.R
import com.yuyin.live.ui.skill.adapter.filter.HnSkillSingleFilterAdapter
import com.yuyin.live.ui.skill.model.HnSexFilterModel
import razerdp.basepopup.BasePopupWindow

/**
 * @ClassName: HnSkillFilterPop
 * @Author: TTKJ-A
 * @Date: 2021/1/27 10:39
 * @Description:
 */
class HnSkillSingleFilterPop constructor(context: Context) : BasePopupWindow(context) {
    companion object {
         var TYPE_SELECT_SEX = "select_sex"
         var TYPE_SELECT_LV = "select_level"
         var TYPE_SELECT_OTHER = "select_other"
    }

    override fun onCreateContentView(): View = createPopupById(R.layout.page_skill_single_filter)

    private val mAdapter by lazy {
        HnSkillSingleFilterAdapter(arrayListOf<HnSexFilterModel>()).apply sexAdapter@{
            contentView?.apply {
                findViewById<RecyclerView>(R.id.mRecycler)?.apply {
                    layoutManager =
                        HnLinearLayoutManager(
                            context,
                            LinearLayoutManager.VERTICAL,
                            false
                        )
                    setHasFixedSize(true)
                    adapter = this@sexAdapter
                }
            }
        }
    }


    private var mSelectPos: Int = 0

    private var mType :String = TYPE_SELECT_LV;
    fun setData(select: Int, type: String, mLvData: ArrayList<HnSexFilterModel>) {
        mType=type;
        mAdapter.apply {
            mAdapter.setType(mType)
            data.clear()
            when {
                TYPE_SELECT_LV == type -> {
                    setList(mLvData)
                    addData(
                        HnSexFilterModel(
                            "0",
                            "不限",
                            false
                        )
                    )
                }
                TYPE_SELECT_SEX == type -> {
                    setList(arrayListOf<HnSexFilterModel>().run {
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
                        add(
                            HnSexFilterModel(
                                HnConstants.ALLSEX,
                                "不限",
                                false
                            )
                        )
                        this
                    })
                }
                TYPE_SELECT_OTHER == type -> {
                    setList(arrayListOf<HnSexFilterModel>().run {
                        add(
                            HnSexFilterModel(
                                "online",
                                "只看在线",
                                false
                            )
                        )
                        add(
                            HnSexFilterModel(
                                "five_response",
                                "5分钟响应",
                                false
                            )
                        )
                        add(
                            HnSexFilterModel(
                                "all",
                                "不限",
                                false
                            )
                        )
                        this
                    })
                }
            }
            notifyDataSetChanged()
        }
        mSelectPos = select;
        if(-1==mSelectPos) mSelectPos=(mAdapter.data.size-1)

        if (mSelectPos >= 0 && mSelectPos < mAdapter.data.size) {
            mAdapter.apply {
               data.apply {
                   forEach {
                       it.isCheck = mSelectPos==data.indexOf(it)
                   }
               }
            }
            mAdapter.notifyDataSetChanged()
        }
    }

     fun  init(type: String, callback: (String, HnSexFilterModel, Int) -> Unit) {
        mType=type
//        isOutSideTouchable = true
        setAlignBackground(true)
        setAlignBackgroundGravity(Gravity.TOP)
        setOutSideDismiss(true)
        mAdapter.setOnItemClickListener { adapter, view, position ->
            callback(mType, mAdapter.data[position], position)
            dismiss()
        }
     }

}