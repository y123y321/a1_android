package com.yuyin.live.ui.skill.activity

import android.app.Activity
import android.os.Bundle
import android.text.TextUtils
import android.view.View
import android.widget.TextView
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.viewpager.widget.ViewPager
import com.chad.library.adapter.base.BaseQuickAdapter
import com.chad.library.adapter.base.viewholder.BaseViewHolder
import com.hn.library.base.BaseActivity
import com.hn.library.base.BaseRequestStateListener
import com.hn.library.base.HnViewPagerBaseFragment
import com.hn.library.config.HnConstants
import com.hn.library.fresco.FrescoImageView
import com.hn.library.fresco.Width_Size_Max
import com.hn.library.fresco.setControllerDefUrl
import com.hn.library.livedatabus.BusConstant
import com.hn.library.livedatabus.LiveDataBus
import com.hn.library.loadstate.HnLoadingLayout
import com.hn.library.recycler.HnLinearLayoutManager
import com.hn.library.view.edit.HnDrawableRightCenterTextView
import com.reslibrarytwo.bean.HnTabCateBean
import com.reslibrarytwo.model.HnSkillAllCateModel
import com.reslibrarytwo.model.HnSkillLevelModel
import com.yuyin.live.R
import com.yuyin.live.ui.home.activity.HnHomeNowCallEarActivity
import com.yuyin.live.ui.tab.HnTabPagerLazyAdapter
import com.yuyin.live.biz.HnSkillBiz
import com.yuyin.live.ui.skill.dialog.HnSkillSingleFilterPop
import com.yuyin.live.ui.skill.dialog.HnSkillSingleFilterPop.Companion.TYPE_SELECT_LV
import com.yuyin.live.ui.skill.dialog.HnSkillSingleFilterPop.Companion.TYPE_SELECT_OTHER
import com.yuyin.live.ui.skill.dialog.HnSkillSingleFilterPop.Companion.TYPE_SELECT_SEX
import com.hn.library.ext.*
import com.yuyin.live.ui.skill.fragment.HnSkillCateAllAndListFragment
import com.yuyin.live.ui.skill.model.HnSexFilterModel
import razerdp.basepopup.BasePopupWindow

class SkillCateAllAndListActivity : BaseActivity(), BaseRequestStateListener {

    private val rvCategory by viewId<RecyclerView>(this, R.id.rvCategory)
    private val tvAllCategory by viewId<TextView>(this, R.id.tvAllCategory)
    private val mAdapter by lazy(LazyThreadSafetyMode.NONE) {
        CategoryAdapter().apply {
            setOnItemClickListener { adapter, view, position ->
                takeIf { position < 0 || position >= data.size }?.run { return@setOnItemClickListener }
                try {
                    viewPager.currentItem = position
                } catch (e: Exception) {
                    e.printStackTrace()
                }
                checkTab(position)
            }
        }
    }

    private val mLayoutManager = HnLinearLayoutManager(
        this@SkillCateAllAndListActivity,
        LinearLayoutManager.HORIZONTAL,
        false
    )
    private val mSkillBiz by lazy(LazyThreadSafetyMode.NONE) { HnSkillBiz().apply { setListener(this@SkillCateAllAndListActivity) } }

    private val mTvAccompanyRecommend by viewId<TextView>(this, R.id.mTvAccompanyRecommend)
    private val mTvAccompanyOther by viewId<TextView>(this, R.id.mTvAccompanyOther)
    private val mTvAccompanyLv by viewId<HnDrawableRightCenterTextView>(this, R.id.mTvAccompanyLv)
    private val mTvAccompanySex by viewId<HnDrawableRightCenterTextView>(this, R.id.mTvAccompanySex)
    private val viewPager by viewId<ViewPager>(this, R.id.viewPager)
    private val loadingLayout by viewId<HnLoadingLayout>(this, R.id.loadingLayout)
    private val tvToEarCall by viewId<TextView>(this, R.id.tvToEarCall)

    private val mTitles = ArrayList<HnTabCateBean>()
    private val mFragments = ArrayList<HnViewPagerBaseFragment>()

    private val mCheckId by intent(PARAM_ID) { "0" }

    override fun getContentViewId(): Int = R.layout.activity_skill_cate_all_and_list

    override fun onCreateNew(savedInstanceState: Bundle?) {
        setMainColorTitleBar2()
        setShowBack(true)
        setContentLayoutColor(R.color.white)
        title = ""

        loadingLayout.setLoadViewState(HnLoadingLayout.Loading, loadingLayout)

        setFilterTextColor("")
        initRv()
        initEvent()
        initLvData()
    }

    private fun initLvData() {
        mSkillBiz.getSkillLv(object : BaseRequestStateListener {
            override fun requesting() {}
            override fun requestSuccess(type: String?, response: String?, obj: Any?) {
                if (isFinishing) {
                    return
                }
                (obj as? HnSkillLevelModel)?.d?.apply {
                    if (list != null && list.isNotEmpty()) {
                        mLvData.clear()
                        list.forEachIndexed { index, it ->
                            mLvMap[index] = it.technician_level_name
                            mLvData.add(
                                HnSexFilterModel(
                                    it.technician_level_level,
                                    it.technician_level_name,
                                    false
                                )
                            )
                        }
                        loadingLayout.setLoadViewState(HnLoadingLayout.Success, loadingLayout)
                    } else {
                        loadingLayout.setLoadViewState(HnLoadingLayout.Empty, loadingLayout)
                    }
                }
            }

            override fun requestFail(type: String?, code: Int, msg: String?) {
                if (isFinishing) {
                    return
                }
                loadingLayout.setLoadViewState(HnLoadingLayout.Empty, loadingLayout)
                msg?.toast()
            }
        })
    }

    private fun initRv() {
        rvCategory.apply {
            layoutManager = mLayoutManager
            adapter = mAdapter
        }
    }

    private fun checkTab(position: Int) {
        try {
            mAdapter.apply {
                mCheckIndex = position
                notifyDataSetChanged()
            }
            mLayoutManager.scrollToPositionWithOffset(position, 200)
            updateFilter(position)
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    private fun initEvent() {
        tvToEarCall.onClick { HnHomeNowCallEarActivity.actionStart(this) }
        tvAllCategory.onClick { HnSkillAllCateActivity.actionStart(this, "") }
        mTvAccompanyRecommend.onClick {
            setFilterTextColor("")
            mSelectLv = "0"
            mSelectSex = HnConstants.ALLSEX
            mSelectOther = HnConstants.ALLSEX
            if (mFragments.isNotEmpty() && viewPager.currentItem < mFragments.size) {
                (mFragments[viewPager.currentItem] as HnSkillCateAllAndListFragment).mPage = 1
                (mFragments[viewPager.currentItem] as HnSkillCateAllAndListFragment).refreshPage()
            }
        }
        mTvAccompanyLv.onClick {
            if (mFragments.isNotEmpty() && viewPager.currentItem < mFragments.size) {
                showFilterPop(it, TYPE_SELECT_LV, mSelectLvPos)
            }
        }
        mTvAccompanySex.onClick {
            if (mFragments.isNotEmpty() && viewPager.currentItem < mFragments.size) {
                showFilterPop(it, TYPE_SELECT_SEX, mSelectSexPos)
            }
        }
        mTvAccompanyOther.onClick {
            if (mFragments.isNotEmpty() && viewPager.currentItem < mFragments.size) {
                showFilterPop(it, TYPE_SELECT_OTHER, mSelectOtherPos)
            }
        }
    }

    override fun getInitData() {
        LiveDataBus.with<Int>(BusConstant.Setting.SKILL_CHECK).postStickData(-1)
        mSkillBiz.getSkillCateAll(false)
    }

    companion object {
        private const val PARAM_ID = "PARAM_ID"
        fun start(context: Activity, id: String = "") {
            context.startActivity<SkillCateAllAndListActivity>(PARAM_ID to id)
        }
    }

    inner class CategoryAdapter : BaseQuickAdapter<HnSkillAllCateModel.DBean.ListBean, BaseViewHolder>(R.layout.adaper_category) {
        var mCheckIndex = 0
        override fun convert(holder: BaseViewHolder, item: HnSkillAllCateModel.DBean.ListBean) {
            holder.getView<TextView>(R.id.tvCategory).apply {
                text = item.skill_name
                setTextColor(context.getResColor(if (holder.layoutPosition == mCheckIndex) R.color.comm_text_color_black else R.color.comm_text_color_black_s))
            }
            holder.getView<FrescoImageView>(R.id.mIvImg).setControllerDefUrl(item.skill_detail_img, Width_Size_Max)
        }
    }

    override fun requesting() {}

    override fun requestSuccess(type: String?, response: String?, obj: Any?) {
        if (isFinishing) {
            return
        }
        when (type) {
            mSkillBiz.SkillCateAll -> {
                (obj as? HnSkillAllCateModel)?.d?.apply {
                    if (list != null && list.isNotEmpty()) {
                        mAdapter.setList(list)
                        initViewPager(list)
                    }
                }
            }
        }
    }

    private fun initViewPager(list: MutableList<HnSkillAllCateModel.DBean.ListBean>) {
        var pos = 0
        list.forEachIndexed { index, model ->
            if (mCheckId == model.skill_id) {
                pos = index
            }
            mTitles.add(HnTabCateBean(model.skill_id, ""))
            mFragments.add(HnSkillCateAllAndListFragment())
        }
        viewPager.apply {
            doOnPageChange { pos -> takeIf { pos <= mLayoutManager.itemCount }?.run { checkTab(pos) } }
            offscreenPageLimit = mFragments.size
            adapter = HnTabPagerLazyAdapter(
                supportFragmentManager,
                mFragments,
                mTitles
            )
            currentItem = pos
            checkTab(pos)
        }
        LiveDataBus.with<Int>(BusConstant.Setting.SKILL_CHECK).observeStick(this, {
            if (it >= 0 && it < mFragments.size) {
                viewPager.currentItem = it
                checkTab(it)
            }
        })
    }

    override fun requestFail(type: String?, code: Int, msg: String?) {
        if (isFinishing) {
            return
        }
        msg?.toast()
        when (type) {
            mSkillBiz.SkillCateAll -> {

            }
        }
    }

    private val mLvData by lazy(LazyThreadSafetyMode.NONE) {
        ArrayList<HnSexFilterModel>().apply {
            add(HnSexFilterModel("1", "新人", false))
            add(HnSexFilterModel("2", "优质", false))
            add(HnSexFilterModel("3", "镇店", false))
            add(HnSexFilterModel("4", "金牌", false))
        }
    }
    private var mFilterPop: HnSkillSingleFilterPop? = null
    private val mLvMap = hashMapOf<Int, String>()
    private val mSexMap = hashMapOf<Int, String>()
    private val mOtherMap = hashMapOf<Int, String>()
    var mSelectLv = "0"
    var mSelectSex = HnConstants.ALLSEX
    var mSelectOther = HnConstants.ALLSEX
    var mSelectLvPos = -1
    var mSelectSexPos = -1
    var mSelectOtherPos = -1

    private fun updateFilter(position: Int = -1) {
        var pos = position
        if (pos == -1) {
            pos = viewPager.currentItem
        }
        try {
            mSelectLv = mLvMap[viewPager.currentItem] ?: "0"
            mSelectSex = mSexMap[viewPager.currentItem] ?: HnConstants.ALLSEX
            mSelectOther = mOtherMap[viewPager.currentItem] ?: HnConstants.ALLSEX

            when (mOtherMap[pos]) {
                "online" -> mTvAccompanyOther.text = "只看在线"
                "five_response" -> mTvAccompanyOther.text = "5分钟响应"
                "all" -> mTvAccompanyOther.text = "不限"
                else -> mTvAccompanyOther.text = "其他"
            }
            when (mSexMap[pos]) {
                HnConstants.BOY -> mTvAccompanySex.text = "只看男生"
                HnConstants.GIRL -> mTvAccompanySex.text = "只看女生"
                HnConstants.ALLSEX -> mTvAccompanySex.text = "不限"
                else -> mTvAccompanySex.text = "性别"
            }
            when (mLvMap[pos]) {
                "1" -> mTvAccompanyLv.text = "新人"
                "2" -> mTvAccompanyLv.text = "优质"
                "3" -> mTvAccompanyLv.text = "明星"
                "4" -> mTvAccompanyLv.text = "王牌"
                "5" -> mTvAccompanyLv.text = "男神/女神"
                else -> mTvAccompanyLv.text = "等级"
            }
        } catch (e: Exception) {
            mTvAccompanyOther.text = "其他"
            mTvAccompanySex.text = "性别"
            mTvAccompanyLv.text = "等级"
        }
    }

    private fun showFilterPop(view: View, type: String, mSelectPos: Int) {
        if (mFragments.isNotEmpty() && viewPager.currentItem < mFragments.size) {
            val fragment = mFragments[viewPager.currentItem] as HnSkillCateAllAndListFragment

            setFilterTextColor(type)
            if (mFilterPop == null) {
                mFilterPop = HnSkillSingleFilterPop(this)
                mFilterPop!!.init(type) { type: String, item: HnSexFilterModel, pos: Int ->
                    if (TYPE_SELECT_LV == type) {
                        mSelectLvPos = pos
                        mTvAccompanyLv.text = item.text
                        mSelectLv = item.id
                        mLvMap[viewPager.currentItem] = item.id
                    } else if (TYPE_SELECT_OTHER == type) {
                        mSelectOtherPos = pos
                        mTvAccompanyOther.text = item.text
                        mSelectOther = item.id
                        mOtherMap[viewPager.currentItem] = item.id
                        if (mSelectOtherPos == 1) mTvAccompanyOther.setText(R.string.order_receiving)
                    } else if (TYPE_SELECT_SEX == type) {
                        mSelectSexPos = pos
                        mTvAccompanySex.text = item.text
                        mSelectSex = item.id
                        mSexMap[viewPager.currentItem] = item.id
                    }
//                    if (mFragments.isNotEmpty() && pos < mFragments.size) {
//                        mFragments.forEach {
//                            (it as? HnSkillCateAllAndListFragment)?.mRefreshFlg = true
//                            (it as? HnSkillCateAllAndListFragment)?.mPage = 1
//                            (it as? HnSkillCateAllAndListFragment)?.refreshPage()
//                        }
//                    }

                    fragment.mPage = 1
                    fragment.refreshPage()
                    setFilterTextColor("-1")
                }
                mFilterPop!!.setOnDismissListener(object : BasePopupWindow.OnDismissListener() {
                    override fun onDismiss() {
                        mFilterPop = null
                        setFilterTextColor("-1")
                    }
                })
            }
            if (mFilterPop == null) return
            mFilterPop!!.setData(mSelectPos, type, mLvData)
            if (!mFilterPop!!.isShowing) {
                mFilterPop!!.showPopupWindow(view)
            }
        }
    }

    private fun setFilterTextColor(type: String) {
        if (TextUtils.isEmpty(type)) {
            mTvAccompanyRecommend.isSelected = true
            mTvAccompanyLv.isSelected = false
            mTvAccompanySex.isSelected = false
            mTvAccompanyOther.isSelected = false
            mTvAccompanyLv.setText(R.string.level)
            mTvAccompanySex.setText(R.string.user_sex)
            mTvAccompanyOther.setText(R.string.other)
            return
        }
        if (TYPE_SELECT_LV == type) {
            mTvAccompanyLv.isSelected = true
            mTvAccompanySex.isSelected = false
            mTvAccompanyOther.isSelected = false
            mTvAccompanyRecommend.isSelected = false
        } else if (TYPE_SELECT_OTHER == type) {
            mTvAccompanyLv.isSelected = false
            mTvAccompanySex.isSelected = false
            mTvAccompanyOther.isSelected = true
            mTvAccompanyRecommend.isSelected = false
        } else if (TYPE_SELECT_SEX == type) {
            mTvAccompanyLv.isSelected = false
            mTvAccompanySex.isSelected = true
            mTvAccompanyOther.isSelected = false
            mTvAccompanyRecommend.isSelected = false
        } else {
            mTvAccompanyLv.isSelected = false
            mTvAccompanySex.isSelected = false
            mTvAccompanyOther.isSelected = false
            mTvAccompanyRecommend.isSelected = false
        }
    }
}
