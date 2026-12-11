package com.yuyin.live.ui.skill.fragment

import android.graphics.Color
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.recyclerview.widget.SimpleItemAnimator
import com.hn.library.base.BaseRequestStateListener
import com.hn.library.control.HnUserControl
import com.hn.library.loadstate.HnLoadingLayout
import com.hn.library.recycler.HnLinearLayoutManager
import com.hn.library.refresh.PtrDefaultHandler
import com.hn.library.refresh.PtrFrameLayout
import com.hn.library.refresh.PtrHandler
import com.hn.library.utils.HnLogUtils
import com.hn.library.utils.HnToastUtils
import com.hn.library.utils.HnUiUtils
import com.hn.library.view.CustomLoadMoreView
import com.reslibrarytwo.model.HnSkillGoldModel
import com.reslibrarytwo.model.HnSkillSayHiToGoldModel
import com.yuyin.live.R
import com.yuyin.live.ui.setting.activity.HnEditSayHelloActivity
import com.yuyin.live.ui.userhome.activity.HnUserHomeActivity
import com.yuyin.live.ui.skill.adapter.HnSkillGoldChildAdapter
import com.yuyin.live.base.fragment.BaseScollFragment
import com.yuyin.live.biz.HnSkillBiz
import com.yuyin.live.ui.skill.dialog.HnSkillGoldPop
import com.yuyin.live.ui.skill.dialog.HnSkillToAddSayHiDialog
import com.hn.library.ext.no
import com.hn.library.ext.onClick
import com.hn.library.ext.otherwise
import com.hn.library.ext.yes
import com.hn.library.utils.HnUtils
import com.yuyin.live.floatingview.RedEnvelopeFloatingView
import com.yuyin.live.ui.home.fragment.HnHomePlayWithFragment
import com.yuyin.live.ui.search.activity.HnSearchActivity
import com.yuyin.live.ui.skill.model.HnSkillSimpleTextFilterModel
import kotlinx.android.synthetic.main.fragment_skill_gold_child.*
import kotlinx.android.synthetic.main.layout_skill_gold_filter.*
import razerdp.basepopup.BasePopupWindow

/**
 * 首页-扩列
 */
class HnSkillGoldChildFragment : BaseScollFragment(),BaseRequestStateListener {

    private var mClickTime: Long = 0
    private val mSkillBiz by lazy { HnSkillBiz(mActivity).apply { setListener(this@HnSkillGoldChildFragment) } }
    private val pos by lazy { arguments?.getInt(POS, 0) ?: 0 }
    private val mAdapter : HnSkillGoldChildAdapter by lazy {
        HnSkillGoldChildAdapter(pos).apply {
            loadMoreModule.apply {
                loadMoreView = CustomLoadMoreView()
                preLoadNumber = 2
                setOnLoadMoreListener {
                    mPage += 1
                    fetchData()
                }
            }
            setOnItemChildClickListener { _, view, position ->
                (position < 0 || position >= data.size).no {
                    showCanClickTouch().yes {
                        when(view.id){
                            R.id.tvSayHello -> {
//                            HnToastUtils.showBottomToast("asdasdasda")
                                data[position].apply {
                                    mSkillBiz.skillUserSayHi(user_id, user_avatar, user_nickname, position)

                                }
                            }
                            else -> {}
                        }
                    }
                }
            }
            setOnItemClickListener { _, _, position ->
                (position < 0 || position >= data.size).no {
                    HnUserHomeActivity.luncher(mActivity, data[position].user_id)
                }
            }

            val headView = LayoutInflater.from(mActivity).inflate(R.layout.include_search_dada, null)
            val lp = ViewGroup.MarginLayoutParams(-1, HnUtils.dip2px(mActivity, 30f))
            val marginHorizontal = HnUtils.dip2px(mActivity, 12.5f)
            lp.leftMargin = marginHorizontal
            lp.rightMargin = marginHorizontal
            lp.topMargin = HnUtils.dip2px(mActivity, 6f)
            headView.layoutParams = lp
            headView.setOnClickListener {
                HnSearchActivity.actionStart(mActivity)
            }
            addHeaderView(headView)
        }
    }
    private var mPage = 1
    private val mFilterPop by lazy {
        HnSkillGoldPop(mActivity).apply pop@{
            init { _, model ->
                when (model.type){
                    HnSkillSimpleTextFilterModel.TYPE_SEX -> {
                        mSelectData[0] = model
                        mTvAccompanySex?.text = model.text
                    }
                    HnSkillSimpleTextFilterModel.TYPE_OTHER -> {
                        mSelectData[1] = model
                        mTvAccompanyOther?.text = model.text
                    }
                }
                fetchData()
            }
            onDismissListener = object : BasePopupWindow.OnDismissListener() {
                override fun onDismiss() {
                    mTvAccompanyRecommend?.isSelected = false
                    mTvAccompanySex?.isSelected = false
                    mTvAccompanyOther?.isSelected = false

                    when(mCurrentType){
                        HnSkillSimpleTextFilterModel.TYPE_SEX -> mSexData.apply {
                            clear()
                            addAll(this@pop.mAdapter.data)
                        }
                        HnSkillSimpleTextFilterModel.TYPE_OTHER -> mOtherData.apply {
                            clear()
                            addAll(this@pop.mAdapter.data)
                        }
                    }
                }
            }
        }
    }
    private val mSexData by lazy {
        arrayListOf<HnSkillSimpleTextFilterModel>().apply {
            add(
                HnSkillSimpleTextFilterModel(
                    0,
                    "只看男生",
                    false,
                    HnSkillSimpleTextFilterModel.TYPE_SEX,
                    "male"
                )
            )
            add(
                HnSkillSimpleTextFilterModel(
                    1,
                    "只看女生",
                    false,
                    HnSkillSimpleTextFilterModel.TYPE_SEX,
                    "female"
                )
            )
            add(
                HnSkillSimpleTextFilterModel(
                    2,
                    "不限",
                    false,
                    HnSkillSimpleTextFilterModel.TYPE_SEX,
                    "all"
                )
            )
        }
    }
    private val mOtherData by lazy {
        arrayListOf<HnSkillSimpleTextFilterModel>().apply {
            add(
                HnSkillSimpleTextFilterModel(
                    0,
                    "只看在线",
                    false,
                    HnSkillSimpleTextFilterModel.TYPE_OTHER,
                    "online"
                )
            )
            add(
                HnSkillSimpleTextFilterModel(
                    1,
                    "不限",
                    false,
                    HnSkillSimpleTextFilterModel.TYPE_OTHER,
                    "all"
                )
            )
        }
    }
    //筛选条件
    private val mSelectData = ArrayList<HnSkillSimpleTextFilterModel>().apply {
        add(
            HnSkillSimpleTextFilterModel(
                0,
                "不限",
                false,
                HnSkillSimpleTextFilterModel.TYPE_SEX,
                "all"
            )
        )
        add(
            HnSkillSimpleTextFilterModel(
                1,
                "不限",
                false,
                HnSkillSimpleTextFilterModel.TYPE_OTHER,
                "all"
            )
        )
    }
    private lateinit var mRecycler:RecyclerView

    override fun getContentViewId(): Int = R.layout.fragment_skill_gold_child

    override fun initView(inflater: LayoutInflater?, container: ViewGroup?, savedInstanceState: Bundle?) {}

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        mRecycler = view.findViewById(R.id.mRecycler)

        mTvAccompanyRecommend?.isSelected = true
        initListener()
        // 先设置 RecyclerView 的 layoutManager，再初始化下拉刷新
        mRecycler.apply {
            layoutManager = HnLinearLayoutManager(
                mActivity,
                LinearLayoutManager.VERTICAL,
                false
            )
            (itemAnimator as SimpleItemAnimator).supportsChangeAnimations = false
            adapter = mAdapter
        }
        initRefresh()
        fetchData()


//        view.findViewById<View>(R.id.mIvSearch).setOnClickListener {
//            HnSearchActivity.actionStart(mActivity)
//        }
    }

    private fun initListener() {
        mTvAccompanyRecommend?.onClick {
            it.isSelected = true
            mTvAccompanySex?.isSelected = false
            mTvAccompanyOther?.isSelected = false
            mTvAccompanySex?.text = "性别"
            mTvAccompanyOther?.text = "其他"

            mSelectData.apply {
                clear()
                add(
                    HnSkillSimpleTextFilterModel(
                        0,
                        "不限",
                        false,
                        HnSkillSimpleTextFilterModel.TYPE_SEX,
                        "all"
                    )
                )
                add(
                    HnSkillSimpleTextFilterModel(
                        1,
                        "不限",
                        false,
                        HnSkillSimpleTextFilterModel.TYPE_OTHER,
                        "all"
                    )
                )
            }
            fetchData()
        }
        mTvAccompanySex?.onClick {
            it.isSelected = true
            mTvAccompanyRecommend?.isSelected = false
            mTvAccompanyOther?.isSelected = false
            mFilterPop.apply { isShowing.no { show(it, HnSkillSimpleTextFilterModel.TYPE_SEX, mSexData) } }
        }
        mTvAccompanyOther?.onClick {
            it.isSelected = true
            mTvAccompanyRecommend?.isSelected = false
            mTvAccompanySex?.isSelected = false
            mFilterPop.apply { isShowing.no { show(it, HnSkillSimpleTextFilterModel.TYPE_OTHER, mOtherData) } }
        }
    }

    private fun initRefresh() {
        mLoadingLayout?.apply {
            status = HnLoadingLayout.Loading
            setOnReloadListener {
                status = HnLoadingLayout.Loading
                fetchData()
            }
        }
        mRefresh?.apply {
            // 所有页面都启用下拉刷新
            mode = PtrFrameLayout.Mode.REFRESH
            setPtrHandler(object : PtrHandler {
                override fun onRefreshBegin(frame: PtrFrameLayout?) {
                    mPage = 1
                    fetchData()
                    RedEnvelopeFloatingView.getInstance().refreshRedEnvelopeList()
                }

                override fun checkCanDoRefresh(frame: PtrFrameLayout?, content: View?, header: View?): Boolean {
                    // 只有当RecyclerView滚动到顶部时才能触发下拉刷新
                    if (mRecycler != null) {
                        // 方法1：检查是否可以向上滚动（最简单可靠）
                        if (!mRecycler.canScrollVertically(-1)) {
                            return true
                        }
                        // 方法2：使用layoutManager检查（作为备份）
                        val layoutManager = mRecycler.layoutManager as? HnLinearLayoutManager
                        if (layoutManager != null) {
                            // 检查第一个完全可见的项是否是第一个
                            val firstCompletelyVisiblePosition = layoutManager.findFirstCompletelyVisibleItemPosition()
                            if (firstCompletelyVisiblePosition == 0) {
                                return true
                            }
                            // 检查第一个可见项
                            val firstVisiblePosition = layoutManager.findFirstVisibleItemPosition()
                            if (firstVisiblePosition == 0) {
                                val firstVisibleView = layoutManager.findViewByPosition(0)
                                if (firstVisibleView != null) {
                                    return firstVisibleView.top >= 0
                                }
                                return true
                            }
                        }
                    }
                    return false
                }
            })
        }
    }

    override fun fetchData() {
        HnLogUtils.e("", "当前筛选条件：${mSelectData[0].flg},${mSelectData[1].flg}")
//        mSkillBiz.getSkillGoldList(mPage, mSelectData[1].flg, mSelectData[0].flg, when (pos) {
//            0 -> HnSkillBiz.SKILL_GOLD_MY_CONSUMER
//            1 -> HnSkillBiz.SKILL_GOLD_ACTIVE_CONSUMER
//            2 -> HnSkillBiz.SKILL_GOLD_NEW
//            else -> HnSkillBiz.SKILL_GOLD_HOME
//        })
        mSkillBiz.getSkillGoldList(mPage, mSelectData[1].flg, mSelectData[0].flg, HnSkillBiz.SKILL_GOLD_HOME)
    }

    companion object{
        const val POS = "POS" //0:我的金主  1:活跃金主  2:新客  3:首页
        fun newInstance(pos: Int) : HnSkillGoldChildFragment =
                HnSkillGoldChildFragment().run {
                    arguments = Bundle().apply { putInt(POS, pos) }
                    this
                }

    }
    override fun requesting() {}
    override fun requestSuccess(type: String?, response: String?, obj: Any?) {
        (mActivity != null && !mActivity.isFinishing).yes {
            when (type) {
                mSkillBiz.SkillGoldList -> {
                    mLoadingLayout.setLoadViewState(HnLoadingLayout.Success, mLoadingLayout)
                    mRefresh?.refreshComplete()
                    (obj as HnSkillGoldModel).let {
                        (it.d == null || it.d.list == null).no {
                            mAdapter.apply {
                                (mPage == 1).yes {
                                    data.clear()
                                }
                                addData(it.d.list)
                                (data.size <= 0).yes {
                                    val emptyView = layoutInflater.inflate(R.layout.layout_empty_page, null)
//                                    emptyView.findViewById<TextView>(R.id.empty_text).setTextColor(Color.WHITE)
                                    setEmptyView(emptyView)
                                }
                            }
                        }.otherwise {
                            mAdapter.apply {
                                (data.size <= 0).yes {
                                    val emptyView = layoutInflater.inflate(R.layout.layout_empty_page, null)
//                                    emptyView.findViewById<TextView>(R.id.empty_text).setTextColor(Color.WHITE)
                                    setEmptyView(emptyView)
                                }
                            }
                        }
                    }
                    HnUiUtils.setRefreshMode(mAdapter, mPage, 20, mAdapter.data.size)
                }
                mSkillBiz.SkillSayHiToGold -> {
                    (obj as HnSkillSayHiToGoldModel).let {
                        (it.d == null).no {
                            it.d.apply {
                                (HnUserControl.getInstance().isMe(toUserId)).no {
                                    mAdapter.sendSayHiMessage(this)
                                }
                            }
                        }
                    }
                }
                else -> { }
            }
        }
    }

    override fun requestFail(type: String?, code: Int, msg: String?) {
        (mActivity != null && !mActivity.isFinishing).yes {
            (mSkillBiz.SkillGoldList == type).yes {
                (msg == "").no{
                    HnToastUtils.showBottomToast(msg)
                }
                (mLoadingLayout != null).yes {
                    mLoadingLayout.setLoadViewState(HnLoadingLayout.Success, mLoadingLayout)
                }
                // 下拉刷新失败时也要调用refreshComplete()，避免刷新控件卡住
                mRefresh?.refreshComplete(); Unit
            }
            (code == 10079).yes{
                //没有设置过打招呼内容
                HnSkillToAddSayHiDialog(
                    mActivity,
                    msg
                ) { (mActivity != null).yes { HnEditSayHelloActivity.actionStart(mActivity) } }.show()
            }
            (mSkillBiz.SkillSayHiToGold == type).yes {
                (msg == "").no{
                    HnToastUtils.showBottomToast(msg)
                }
            }
        }
    }

    override fun getScrollableView(): View = mRefresh
    override fun pullToRefresh() {
        mPage = 1
        fetchData()
    }

    override fun refreshComplete() {
        (mActivity == null).no {
            (parentFragment != null && this.parentFragment is HnHomePlayWithFragment).yes {
                (this.parentFragment as HnHomePlayWithFragment).refreshComplete()
            }
        }
    }



    private fun showCanClickTouch(): Boolean =
            if (System.currentTimeMillis() - mClickTime < 1000) {
                false
            } else {
                mClickTime = System.currentTimeMillis()
                true
            }

}