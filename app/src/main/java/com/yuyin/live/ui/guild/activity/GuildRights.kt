package com.yuyin.live.ui.guild.activity

import android.graphics.Color
import android.graphics.Typeface
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.viewpager.widget.ViewPager
import com.chad.library.adapter.base.BaseQuickAdapter
import com.chad.library.adapter.base.viewholder.BaseViewHolder
import com.hn.library.base.BaseActivity
import com.hn.library.base.BaseRequestStateListener
import com.hn.library.base.HnViewPagerBaseFragment
import com.hn.library.fresco.FrescoImageView
import com.hn.library.fresco.setControllerDefUrl
import com.hn.library.tab.SlidingTabLayout
import com.reslibrarytwo.bean.HnTabCateBean
import com.reslibrarytwo.model.HnGuildRightsModel
import com.yuyin.live.R
import com.yuyin.live.ui.tab.HnTabPagerLazyAdapter
import com.yuyin.live.biz.HnGuildBiz
import com.hn.library.ext.*
import kotlin.collections.ArrayList

/**
 * @Author: weijun
 * @Date: 2022/1/19 10:42
 * @Description:
 * 公会权益
 */
class GuildRightsActivity : BaseActivity() {

    private val mViewPager by viewId<ViewPager>(this, R.id.mViewPager)
    private val mSlidTab by viewId<SlidingTabLayout>(this, R.id.mSlidTab)
    private val ivBack by viewId<ImageView>(this, R.id.ivBack)
    private val mBiz by lazy { HnGuildBiz() }

    private val mFragments = ArrayList<HnViewPagerBaseFragment>()
    private val mTitles = ArrayList<HnTabCateBean>()

    var model: ArrayList<HnGuildRightsModel.DBean.ListBean> = ArrayList()

    override fun getContentViewId(): Int = R.layout.activity_guild_rights

    override fun onCreateNew(savedInstanceState: Bundle?) {
        setMainColorTitleBar()
        setImmersionStatue()
        setShowTitleBar(false)
        setContentLayoutColor(R.color.white)
        ivBack.onClick { finish() }
    }

    override fun getInitData() {
        mBiz.getGuildRights(object : BaseRequestStateListener {
            override fun requesting() {}
            override fun requestSuccess(type: String?, response: String?, obj: Any?) {
                if (isFinishing) {
                    return
                }

                (obj as? HnGuildRightsModel?)?.d?.apply {
                    if (list == null || list.isEmpty()) {
                        finish()
                    } else {
                        model.clear()
                        model.addAll(list)
                        list.forEachIndexed { index, listBean ->
                            mTitles.add(HnTabCateBean("$index", listBean.organization_level_name))
                            mFragments.add(GuildRightsFragment())
                        }
                        mViewPager.apply {
                            doOnPageChange { setCheckTitle(it) }
                            offscreenPageLimit = mFragments.size
                            adapter =
                                HnTabPagerLazyAdapter(
                                    supportFragmentManager,
                                    mFragments,
                                    mTitles
                                )
                            mSlidTab.setViewPager(this)
                            currentItem = 0
                            setCheckTitle(0)
                        }
                    }
                }
            }

            override fun requestFail(type: String?, code: Int, msg: String?) {
                if (isFinishing) {
                    return
                }

            }
        })
    }

    private fun setCheckTitle(position: Int) {
        if (mSlidTab == null) return
        try {
            for (i in mTitles.indices) {
                if (i == position) {
                    setTabTextStateTitle(position, true, mSlidTab)
                } else {
                    setTabTextStateTitle(i, false, mSlidTab)
                }
            }
        } catch (e: Exception) {
        }
    }

    override fun setTabTextStateTitle(position: Int, isCheck: Boolean, mSlidTab: SlidingTabLayout?) {
        if (mSlidTab == null) return
        val titleView = mSlidTab.getTitleView(position)
        if (titleView != null) {
            titleView.setTextColor(ContextCompat.getColor(this, if (isCheck) Color.parseColor("#FDDFBD") else R.color.comm_text_color_white_t50))
            titleView.textSize = if (isCheck) 12.toFloat() else 12.toFloat()
            titleView.typeface = if (isCheck) Typeface.defaultFromStyle(Typeface.BOLD) else Typeface.defaultFromStyle(Typeface.BOLD)
        }
    }

    companion object {
        fun start(activity: BaseActivity) {
            activity.startActivity<GuildRightsActivity>()
        }
    }
}

class GuildRightsFragment : HnViewPagerBaseFragment() {

    override fun getContentViewId(): Int = R.layout.fragment_guild_rights
    private lateinit var mIvHead: FrescoImageView
    private lateinit var tv: TextView
    private lateinit var rv: RecyclerView
    private val mPos by lazy(LazyThreadSafetyMode.NONE) {
        (arguments?.getString("id", "0") ?: "0").toInt()
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        view.apply {
            mIvHead = findViewById(R.id.mIvHead)
            tv = findViewById(R.id.tv)
            rv = findViewById(R.id.rv)
        }
        mActivity?.let {
            (it as? GuildRightsActivity)?.model?.apply {
                if (isNotEmpty()) {
                    with(this[mPos]) {
                        mIvHead.setControllerDefUrl(organization_level_img)
                        tv.text = "公会旗下房间月流水$organization_level_flow"
                        initRv(rule)
                    }
                }

            }
        }
    }

    private fun initRv(rule: List<HnGuildRightsModel.DBean.ListBean.RuleBean>?) {
        rv.apply {
            layoutManager = object : GridLayoutManager(mActivity, 3) {
                override fun canScrollHorizontally(): Boolean = false
                override fun canScrollVertically(): Boolean = false
            }
            adapter = GuildRightsAdapter().apply {
                rule?.let { addData(it) }
            }
        }
    }

    override fun initView(inflater: LayoutInflater?, container: ViewGroup?, savedInstanceState: Bundle?) {}
    override fun fetchData() {}

    inner class GuildRightsAdapter : BaseQuickAdapter<HnGuildRightsModel.DBean.ListBean.RuleBean, BaseViewHolder>(R.layout.adapter_guild_rights) {
        override fun convert(holder: BaseViewHolder, item: HnGuildRightsModel.DBean.ListBean.RuleBean) {
            holder.apply {
                item.apply {

                }
            }
        }

    }
}