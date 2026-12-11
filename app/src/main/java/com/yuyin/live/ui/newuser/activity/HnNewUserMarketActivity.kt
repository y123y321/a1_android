package com.yuyin.live.ui.newuser.activity

import android.app.Activity
import android.os.Bundle
import android.view.View
import android.view.ViewTreeObserver
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.widget.AppCompatImageButton
import androidx.appcompat.widget.AppCompatTextView
import androidx.recyclerview.widget.RecyclerView
import com.hn.library.base.BaseActivity
import com.hn.library.base.BaseParseModel
import com.hn.library.base.BaseRequestStateListener
import com.hn.library.config.HnConstants
import com.hn.library.ext.onClick
import com.hn.library.ext.viewId
import com.hn.library.ext.visible
import com.hn.library.loadstate.HnLoadingLayout
import com.hn.library.recycler.HnLinearLayoutManager
import com.hn.library.refresh.PtrClassicFrameLayout
import com.hn.library.refresh.PtrDefaultHandler
import com.hn.library.refresh.PtrFrameLayout
import com.hn.library.utils.HnDimenUtil
import com.hn.library.utils.HnUiUtils
import com.hn.library.view.CustomLoadMoreView
import com.reslibrarytwo.bean.HnChatFriendMsgBean
import com.reslibrarytwo.model.HnNewMarketUserModel
import com.reslibrarytwo.model.HnRoomSkillModel
import com.yuyin.live.R
import com.yuyin.live.ui.chat.activity.HnChatActivity
import com.yuyin.live.ui.newuser.adapter.HnNewUserMarketAdapter
import com.yuyin.live.ui.skill.adapter.filter.HnNewUserMarketFilterModel
import com.yuyin.live.biz.HnNewMarketBiz
import com.yuyin.live.ui.skill.dialog.HnNewMarketOrderDialog
import com.yuyin.live.ui.skill.dialog.filter.HnNewUserMarketSingleFilterPop
import com.hn.library.ext.*
import com.yuyin.live.widget.scollorlayout.ScrollableHelper.ScrollableContainer
import com.yuyin.live.widget.scollorlayout.ScrollableRecyclerLayout
import org.greenrobot.eventbus.EventBus
import razerdp.basepopup.BasePopupWindow

class HnNewUserMarketActivity : BaseActivity(), ScrollableContainer, BaseRequestStateListener {

    private val mIvToolbarBack by viewId<AppCompatImageButton>(this, R.id.mIvToolbarBack)
    private val llScrollTop by viewId<LinearLayout>(this, R.id.llScrollTop)
    private val mHnLoadingLayout by viewId<HnLoadingLayout>(this, R.id.mHnLoadingLayout)
    private val mRecycler by viewId<RecyclerView>(this, R.id.mRecycler)
    private val mScrollableLayout by viewId<ScrollableRecyclerLayout>(this, R.id.scrollable_layout)
    private val mTvAccompanyProject by viewId<TextView>(this, R.id.mTvAccompanyProject)
    private val mTvAccompanySex by viewId<TextView>(this, R.id.mTvAccompanySex)
    private val mTvToolbarTitle by viewId<AppCompatTextView>(this, R.id.mTvToolbarTitle)
    private val mRefresh by viewId<PtrClassicFrameLayout>(this, R.id.mRefresh)

    private val mAdapter by lazy(LazyThreadSafetyMode.NONE) {
        HnNewUserMarketAdapter().apply {
            loadMoreModule.apply {
                loadMoreView = CustomLoadMoreView()
                preLoadNumber = 6
                setOnLoadMoreListener {
                    mPage += 1
                    getSkillData()
                }
            }
            mSkillOrderClickListener = listener@{ userId, userName, userHead, skillId, skill_icon, skill_name, skill_type, skill_unit, skill_price ->
                if (isFinishing) {
                    return@listener
                }
                HnNewMarketOrderDialog
                        .getInstance(skillId, skill_icon, skill_name, skill_type, skill_unit, skill_price) {
                            HnChatActivity.luncher(this@HnNewUserMarketActivity, HnChatFriendMsgBean(userId, userHead, userName), false)
                            EventBus.getDefault().post(BaseParseModel(BaseParseModel.TYPE_REFRESH_HOME, ""))
                            finish()
                        }
                        .show(supportFragmentManager, "")
            }
        }
    }
    private val mFilterDataProject by lazy(LazyThreadSafetyMode.NONE) { arrayListOf(
        HnNewUserMarketFilterModel("", "全部陪伴", true)
    ) }
    private val mFilterProject by lazy(LazyThreadSafetyMode.NONE) {
        HnNewUserMarketSingleFilterPop(this).apply {
            init()
            onDismissListener = object : BasePopupWindow.OnDismissListener() {
                override fun onDismiss() {
                    mTvAccompanyProject.isSelected = false
                }
            }
            mOnItemClickListener = { model, position ->
                mFilterDataProject.forEachIndexed { index, m ->
                    m.status = index == position
                }
                model.apply {
                    mTvAccompanyProject.text = name
                    mPage = 1
                    mSkillId = id
                    getSkillData()
                }
            }
        }
    }
    private val mFilterDataSex by lazy(LazyThreadSafetyMode.NONE) {
        arrayListOf<HnNewUserMarketFilterModel>().apply {
            add(HnNewUserMarketFilterModel(HnConstants.BOY, "只看男生", false))
            add(HnNewUserMarketFilterModel(HnConstants.GIRL, "只看女生", false))
            add(HnNewUserMarketFilterModel(HnConstants.ALLSEX, "不限", true))
        }
    }
    private val mFilterSex by lazy(LazyThreadSafetyMode.NONE) {
        HnNewUserMarketSingleFilterPop(this).apply {
            init()
            onDismissListener = object : BasePopupWindow.OnDismissListener() {
                override fun onDismiss() {
                    mTvAccompanySex.isSelected = false
                }
            }
            mOnItemClickListener = { model, position ->
                mFilterDataSex.forEachIndexed { index, m ->
                    m.status = index == position
                }
                model.apply {
                    mTvAccompanySex.text = name
                    mPage = 1
                    mGender = id
                    getSkillData()
                }
            }
        }
    }

    private val mBiz by lazy(LazyThreadSafetyMode.NONE) { HnNewMarketBiz().apply { setListener(this@HnNewUserMarketActivity) } }
    private var mPage = 1
    private var mSkillId = ""
    private var mGender = HnConstants.ALLSEX

    override fun getContentViewId(): Int = R.layout.activity_hn_new_user_market

    override fun onCreateNew(savedInstanceState: Bundle?) {
        setImmersionStatue()
        setShowTitleBar(false)

        mTvToolbarTitle.apply {
            visible(false)
            text = "萌新集市"
        }
        mHnLoadingLayout.setLoadViewState(HnLoadingLayout.Success, mHnLoadingLayout)

        initScroll()
        initRv()
        initListener()
        mBiz.getNewMarketAllSkill()
    }

    private fun initRv() {
        mRecycler.apply {
            layoutManager =
                HnLinearLayoutManager(this@HnNewUserMarketActivity)
            adapter = mAdapter
        }
        mHnLoadingLayout.let {
            setLoadViewState(HnLoadingLayout.Loading, it)
            it.setOnReloadListener {
                mPage = 1
                getSkillData()
            }
            it
        }
    }

    private fun initScroll() {
        mScrollableLayout.setOnScrollListener { currentY, maxY ->
            mRefresh.mode = if (currentY < 10) PtrFrameLayout.Mode.REFRESH else PtrFrameLayout.Mode.NONE

            if (currentY <= HnDimenUtil.dp2px(this, 54f)) {
                if (mTvToolbarTitle.visibility == View.VISIBLE) {
                    mTvToolbarTitle.fadeOut(duration = 200)
                }
            } else {
                if (mTvToolbarTitle.visibility != View.VISIBLE) {
                    mTvToolbarTitle.fadeIn(duration = 200)
                }
            }
        }
        mRefresh.setPtrHandler(object : PtrDefaultHandler() {
            override fun onRefreshBegin(frame: PtrFrameLayout?) {
                mPage = 1
                getInitData()
            }
        })
        mScrollableLayout.helper.setCurrentScrollableContainer(this)
        llScrollTop.viewTreeObserver.addOnGlobalLayoutListener(object : ViewTreeObserver.OnGlobalLayoutListener {
            override fun onGlobalLayout() {
                mScrollableLayout.setScrollMaxY(llScrollTop.height)
                llScrollTop.viewTreeObserver.removeOnGlobalLayoutListener(this)
            }
        })
    }

    private fun initListener() {
        mIvToolbarBack.onClick { finish() }
        mTvAccompanyProject.onClick {
            mFilterProject.apply {
                setData(mFilterDataProject)
                if (!isShowing) {
                    it.isSelected = true
                    showPopupWindow(it)
                }
            }
        }
        mTvAccompanySex.onClick {
            mFilterSex.apply {
                setData(mFilterDataSex)
                if (!isShowing) {
                    it.isSelected = true
                    showPopupWindow(it)
                }
            }
        }
    }

    override fun getInitData() {
        getSkillData()
    }

    private fun getSkillData() {
        mBiz.getNewMarketSkillList(mSkillId, mGender, mPage)
    }

    override fun getScrollableView(): View = mRecycler

    override fun requesting() {}

    override fun requestSuccess(type: String?, response: String?, obj: Any?) {
        if (isFinishing) {
            return
        }
        when (type) {
            mBiz.hnRoomSkillModel -> (obj as? HnRoomSkillModel?)?.d?.list?.apply { takeIf { isNotEmpty() }?.run { forEach { bean -> mFilterDataProject.add(
                HnNewUserMarketFilterModel(bean.skill_id, bean.skill_name, false)
            ) } } }
            mBiz.NewMarketUserList -> {
                mRefresh.refreshComplete()
                (obj as? HnNewMarketUserModel)?.apply {
                    if (mPage == 1) {
                        mAdapter.data.clear()
                    }
                    takeUnless { d == null || d.list == null || d.list.isEmpty() }?.let { mAdapter.addData(d.list) }
                }
                showEmptyView()
                HnUiUtils.setRefreshMode(mAdapter, mPage, 20, mAdapter.data.size)
            }
            else -> {
            }
        }
    }

    override fun requestFail(type: String?, code: Int, msg: String?) {
        if (isFinishing) {
            return
        }
        if (mBiz.NewMarketUserList == type) {
            mRefresh.refreshComplete()
            showEmptyView()
            HnUiUtils.setRefreshMode(mAdapter, mPage, 20, mAdapter.data.size)
        } else {
            msg?.toast()
        }
    }

    private fun showEmptyView() {
        if (mAdapter.data.isEmpty()) {
            mHnLoadingLayout.setLoadViewState(HnLoadingLayout.Empty, mHnLoadingLayout)
        } else {
            mHnLoadingLayout.setLoadViewState(HnLoadingLayout.Success, mHnLoadingLayout)
        }
        setNetwork(mHnLoadingLayout)
    }

    companion object {

        fun actionStart(activity: Activity) {
            activity.startActivity<HnNewUserMarketActivity>()
        }
    }
}
