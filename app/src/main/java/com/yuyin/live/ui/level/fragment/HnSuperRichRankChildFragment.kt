package com.yuyin.live.ui.level.fragment

import com.hn.library.utils.HnColorfulNicknameUtil

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.hn.library.base.BaseRequestStateListener
import com.hn.library.fresco.*
import com.hn.library.loadstate.HnLoadingLayout
import com.hn.library.recycler.HnLinearLayoutManager
import com.reslibrarytwo.model.HnSuperRichRankModel
import com.yuyin.live.R
import com.yuyin.live.ui.level.activity.HnSuperRichRankActivity
import com.yuyin.live.ui.userhome.activity.HnUserHomeActivity
import com.yuyin.live.ui.level.adapter.HnSuperRichRankChildAdapter
import com.yuyin.live.base.fragment.BaseScollFragment
import com.yuyin.live.biz.HnSuperRichBiz
import com.hn.library.ext.onClick
import com.hn.library.ext.visible

/**
 * @Author: weijun
 * @Date: 2021/12/20 14:48
 * @Description:
 */
class HnSuperRichRankChildFragment : BaseScollFragment(), BaseRequestStateListener {

    private lateinit var mRvRank: RecyclerView
    private lateinit var mLoadingLayout: HnLoadingLayout

    private val mBiz by lazy(LazyThreadSafetyMode.NONE) { HnSuperRichBiz().apply { setListener(this@HnSuperRichRankChildFragment) } }
    private val mAdapter by lazy(LazyThreadSafetyMode.NONE) {
        HnSuperRichRankChildAdapter().apply {
            setOnItemChildClickListener { adapter, view, position ->
                takeIf { position < 0 || position >= data.size || mActivity == null || mActivity.isFinishing }?.run { return@setOnItemChildClickListener }
                when (view.id) {
                    R.id.mIvHead -> takeUnless { data[position].user_id.isNullOrEmpty() }?.run { HnUserHomeActivity.luncher(mActivity, data[position].user_id) }
                }
            }
        }
    }

    private val mHeaderView by lazy(LazyThreadSafetyMode.NONE) { LayoutInflater.from(mActivity).inflate(R.layout.header_super_rich_rank, null) }
    private val mType by lazy(LazyThreadSafetyMode.NONE) {
        arguments?.getString("type", HnSuperRichBiz.TYPE_NOW) ?: HnSuperRichBiz.TYPE_NOW
    }

    override fun getContentViewId(): Int = R.layout.fragment_hn_super_rich_child_rank
    override fun getScrollableView(): View = mRvRank

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        view.apply {
            mRvRank = findViewById(R.id.mRvRank)
            mLoadingLayout = findViewById(R.id.mLoadingLayout)
        }
        mLoadingLayout.setLoadViewState(HnLoadingLayout.Loading, mLoadingLayout)
        initRv()
        mBiz.getSuperRichRankList(mType, 20)
    }

    private fun initRv() {
        mRvRank.apply {
            layoutManager =
                HnLinearLayoutManager(mActivity)
            adapter = mAdapter.run {
                addHeaderView(mHeaderView)
                this
            }
        }
    }

    override fun requestSuccess(type: String?, response: String?, obj: Any?) {
        if (mActivity == null || mActivity.isFinishing) {
            return
        }
        if (mBiz.RichRankList == type) {
            (obj as? HnSuperRichRankModel?)?.apply {
                if (d == null || d.list == null || d.list.isEmpty()) {
                    showEmptyView()
                    initHeaderView(null)
                    return
                }
                if (d.list.size > 3) {
                    initHeaderView(d.list.subList(0, 3))
                    mAdapter.setList(d.list.subList(3, d.list.size))
                } else {
                    initHeaderView(d.list)
                }
                showEmptyView()
                takeIf { mActivity is HnSuperRichRankActivity && HnSuperRichBiz.TYPE_NOW == mType }?.run { (mActivity as HnSuperRichRankActivity).updateMineInfo(d?.user, d?.rule_url) }
            }
        }
    }

    private fun showEmptyView() {
        mLoadingLayout.setLoadViewState(HnLoadingLayout.Success, mLoadingLayout)
        mHeaderView.apply {
            findViewById<LinearLayout>(R.id.llEmptyRoot).visible(mAdapter.data.isEmpty())
            if (mAdapter.data.isEmpty()) {
                findViewById<FrescoImageView>(R.id.empty_img).setGlideGif(R.drawable.icon_def_empty)
            }
        }
    }

    override fun requestFail(type: String?, code: Int, msg: String?) {
        if (mActivity == null || mActivity.isFinishing) {
            return
        }
        if (mBiz.RichRankList == type) {
            showEmptyView()
            initHeaderView(null)
        }
    }

    private fun initHeaderView(subList: MutableList<HnSuperRichRankModel.DBean.ListBean>?) {
        mHeaderView.apply {
            val mIvHeadFirst = findViewById<FrescoImageView>(R.id.mIvHeadFirst)
            val tvNameFirst = findViewById<TextView>(R.id.tvNameFirst)
            val tvScoreFirst = findViewById<TextView>(R.id.tvScoreFirst)

            val mIvHeadSecond = findViewById<FrescoImageView>(R.id.mIvHeadSecond)
            val tvNameSecond = findViewById<TextView>(R.id.tvNameSecond)
            val tvScoreSecond = findViewById<TextView>(R.id.tvScoreSecond)

            val mIvHeadThird = findViewById<FrescoImageView>(R.id.mIvHeadThird)
            val tvNameThird = findViewById<TextView>(R.id.tvNameThird)
            val tvScoreThird = findViewById<TextView>(R.id.tvScoreThird)

            if (subList == null || subList.isEmpty()) {
                mIvHeadFirst.setControllerDefRes(R.drawable.icon_def_head_max)
                mIvHeadSecond.setControllerDefRes(R.drawable.icon_def_head_max)
                mIvHeadThird.setControllerDefRes(R.drawable.icon_def_head_max)
                tvNameFirst.text = "虚位以待~"
                tvNameSecond.text = "虚位以待~"
                tvNameThird.text = "虚位以待~"
                tvScoreFirst.text = "-"
                tvScoreSecond.text = "-"
                tvScoreThird.text = "-"
                return
            }

            when (subList.size) {
                1 -> {
                    mIvHeadFirst.apply {
                        setControllerDefUrlNoPlace(subList[0].user_avatar, Width_Size_Max)
                        onClick { takeIf { mActivity != null && !mActivity.isFinishing && !subList[0].user_id.isNullOrEmpty() }?.run { HnUserHomeActivity.luncher(mActivity, subList[0].user_id) } }
                    }
                    tvNameFirst.text = HnColorfulNicknameUtil.buildNickname(subList[0].user_nickname, subList[0].user_colorful_nickname)
                    tvScoreFirst.text = subList[0].score
                    mIvHeadSecond.setControllerDefRes(R.drawable.icon_def_head_max)
                    mIvHeadThird.setControllerDefRes(R.drawable.icon_def_head_max)
                    tvNameSecond.text = "虚位以待~"
                    tvNameThird.text = "虚位以待~"
                    tvScoreSecond.text = "-"
                    tvScoreThird.text = "-"
                }
                2 -> {
                    mIvHeadFirst.apply {
                        setControllerDefUrlNoPlace(subList[0].user_avatar, Width_Size_Max)
                        onClick { takeIf { mActivity != null && !mActivity.isFinishing && !subList[0].user_id.isNullOrEmpty() }?.run { HnUserHomeActivity.luncher(mActivity, subList[0].user_id) } }
                    }
                    tvNameFirst.text = HnColorfulNicknameUtil.buildNickname(subList[0].user_nickname, subList[0].user_colorful_nickname)
                    tvScoreFirst.text = subList[0].score
                    mIvHeadSecond.apply {
                        setControllerDefUrlNoPlace(subList[1].user_avatar, Width_Size_Max)
                        onClick { takeIf { mActivity != null && !mActivity.isFinishing && !subList[0].user_id.isNullOrEmpty() }?.run { HnUserHomeActivity.luncher(mActivity, subList[1].user_id) } }
                    }
                    tvNameSecond.text = HnColorfulNicknameUtil.buildNickname(subList[1].user_nickname, subList[1].user_colorful_nickname)
                    tvScoreSecond.text = subList[1].score
                    mIvHeadThird.setControllerDefRes(R.drawable.icon_def_head_max)
                    tvNameThird.text = "虚位以待~"
                    tvScoreThird.text = "-"
                }
                3 -> {
                    mIvHeadFirst.apply {
                        setControllerDefUrlNoPlace(subList[0].user_avatar, Width_Size_Max)
                        onClick { takeIf { mActivity != null && !mActivity.isFinishing && !subList[0].user_id.isNullOrEmpty() }?.run { HnUserHomeActivity.luncher(mActivity, subList[0].user_id) } }
                    }
                    tvNameFirst.text = HnColorfulNicknameUtil.buildNickname(subList[0].user_nickname, subList[0].user_colorful_nickname)
                    tvScoreFirst.text = subList[0].score
                    mIvHeadSecond.apply {
                        setControllerDefUrlNoPlace(subList[1].user_avatar, Width_Size_Max)
                        onClick { takeIf { mActivity != null && !mActivity.isFinishing && !subList[0].user_id.isNullOrEmpty() }?.run { HnUserHomeActivity.luncher(mActivity, subList[1].user_id) } }
                    }
                    tvNameSecond.text = HnColorfulNicknameUtil.buildNickname(subList[1].user_nickname, subList[1].user_colorful_nickname)
                    tvScoreSecond.text = subList[1].score
                    mIvHeadThird.apply {
                        setControllerDefUrlNoPlace(subList[2].user_avatar, Width_Size_Max)
                        onClick { takeIf { mActivity != null && !mActivity.isFinishing && !subList[0].user_id.isNullOrEmpty() }?.run { HnUserHomeActivity.luncher(mActivity, subList[2].user_id) } }
                    }
                    tvNameThird.text = HnColorfulNicknameUtil.buildNickname(subList[2].user_nickname, subList[2].user_colorful_nickname)
                    tvScoreThird.text = subList[2].score
                }
            }
        }

    }

    override fun pullToRefresh() {}
    override fun refreshComplete() {}
    override fun initView(inflater: LayoutInflater?, container: ViewGroup?, savedInstanceState: Bundle?) {}
    override fun fetchData() {}
    override fun requesting() {}

}