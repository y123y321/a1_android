package com.yuyin.live.ui.guild.fragment

import android.annotation.SuppressLint
import android.os.Bundle
import android.text.TextUtils
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.hn.library.base.BaseRequestStateListener
import com.hn.library.loadstate.HnLoadingLayout
import com.hn.library.recycler.HnLinearLayoutManager
import com.reslibrarytwo.model.HnGuildRankModel
import com.yuyin.live.R
import com.yuyin.live.ui.web.HnWebActivity
import com.yuyin.live.ui.guild.activity.HnGuildActivity
import com.yuyin.live.ui.guild.adapter.HnGuildHomeRankAdapter
import com.yuyin.live.base.fragment.BaseScollFragment
import com.yuyin.live.biz.HnGuildBiz
import com.hn.library.ext.toast
import com.hn.library.view.edit.HnEditText
import com.jakewharton.rxbinding2.widget.RxTextView
import io.reactivex.android.schedulers.AndroidSchedulers
import kotlinx.android.synthetic.main.activity_hn_my_center.*
import java.util.concurrent.TimeUnit

/**
 * @Author: weijun
 * @Date: 2022/1/11 18:10
 * @Description:
 */
class HnGuildHomeRankFragment : BaseScollFragment(), BaseRequestStateListener {

    private lateinit var mRvRank: RecyclerView
    private lateinit var mLoadingLayout: HnLoadingLayout
    private lateinit var mEtSearch: HnEditText
    private var mAllData: ArrayList<HnGuildRankModel.DBean.ListBean> = arrayListOf();
    private var mSearchData: ArrayList<HnGuildRankModel.DBean.ListBean> = arrayListOf();
    private val mType by lazy { arguments?.getString("type") ?: "1" }
    private val mAdapter by lazy(LazyThreadSafetyMode.NONE) {
        HnGuildHomeRankAdapter().apply {
//            loadMoreModule.apply {
//                preLoadNumber = 6
//                loadMoreView = CustomLoadMoreView()
//                setOnLoadMoreListener {
//                    mPage++
//                    getData()
//                }
//            }
            setOnItemClickListener { adapter, view, position ->
                takeIf { position < 0 || position >= data.size }?.run { return@setOnItemClickListener }
                HnGuildActivity.start(mActivity, data[position].organization_id)
            }
        }
    }

    private val mBiz by lazy { HnGuildBiz().apply { setListener(this@HnGuildHomeRankFragment) } }

    private var mPage = 1
    private var mRule1 = ""
    private var mRule2 = ""
    private var mRule3 = ""
    fun showRule1() {
        mActivity?.let {
            takeIf { mRule1.isNotEmpty() }?.run {
                HnWebActivity.luncher(
                    it,
                    "",
                    mRule1,
                    HnWebActivity.Banner
                )
            }
        }
    }

    fun showRule2() {
        mActivity?.let {
            takeIf { mRule2.isNotEmpty() }?.run {
                HnWebActivity.luncher(
                    it,
                    "",
                    mRule2,
                    HnWebActivity.Banner
                )
            }
        }
    }

    fun showRule3() {
        mActivity?.let {
            takeIf { mRule3.isNotEmpty() }?.run {
                HnWebActivity.luncher(
                    it,
                    "",
                    mRule3,
                    HnWebActivity.Banner
                )
            }
        }
    }

    override fun getContentViewId(): Int = R.layout.fragment_guild_home_rank

    @SuppressLint("CheckResult")
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        mRvRank = view.findViewById(R.id.mRvRank)
        mLoadingLayout =  view.findViewById(R.id.mLoadingLayout)
        mEtSearch =  view.findViewById(R.id.mEtSearch)
        view. findViewById<TextView>(R.id.mTvCancel).setOnClickListener {
            mEtSearch.setText("")
        }
        mLoadingLayout.setLoadViewState(HnLoadingLayout.Loading, mLoadingLayout)
        initRv()
        RxTextView.textChanges(mEtSearch)
            .debounce(300, TimeUnit.MILLISECONDS)
            .observeOn(AndroidSchedulers.mainThread())
            .subscribe { charSequence ->
                if (mAllData.isEmpty()) return@subscribe
                if (TextUtils.isEmpty(charSequence) || TextUtils.isEmpty(charSequence.trim())) {
                    mAdapter.setList(mAllData)
                } else {
                    mSearchData.clear()
                    for (c in mAllData) {
                        if (c.organization_name.contains(charSequence) || c.organization_id.equals(
                                charSequence
                            )
                        ) {
                            mSearchData.add(c)
                        }
                    }
                    mAdapter.setList(mSearchData)
                }
                showEmpty()

            }
    }



    private fun initRv() {
        mRvRank.apply {
            layoutManager =
                HnLinearLayoutManager(mActivity)
            adapter = mAdapter

        }
    }

    override fun getScrollableView(): View = mRvRank

    override fun pullToRefresh() {

    }

    override fun refreshComplete() {

    }

    override fun requestSuccess(type: String?, response: String?, obj: Any?) {
        if (mActivity == null || mActivity.isFinishing) {
            return
        }
        when (type) {
            mBiz.GuildRank -> {
                (obj as? HnGuildRankModel)?.d?.apply {
                    mAllData.clear()
                    if (list != null && list.isNotEmpty()) {
                        mAllData.addAll(list)
                        mAdapter.setList(list)
                    }
                    mRule1 = apply_for_create_url
                    mRule2 = organization_power_url
                    mRule3 = organization_boot_url
                }
                showEmpty()
            }
        }
    }

    fun showEmpty() {

        if (mAdapter.data.isEmpty()) {
            mLoadingLayout.setLoadViewState(HnLoadingLayout.Empty, mLoadingLayout)
        } else {
            mLoadingLayout.setLoadViewState(HnLoadingLayout.Success, mLoadingLayout)
        }
    }

    override fun requestFail(type: String?, code: Int, msg: String?) {
        if (mActivity == null || mActivity.isFinishing) {
            return
        }
        mLoadingLayout.setLoadViewState(HnLoadingLayout.Error, mLoadingLayout)
        msg?.toast()
    }

    override fun requesting() {}
    override fun initView(
        inflater: LayoutInflater?,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ) {
    }

    override fun fetchData() {
        mBiz.getGuildRank("1".equals(mType))
    }
}