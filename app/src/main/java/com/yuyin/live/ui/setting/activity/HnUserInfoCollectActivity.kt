package com.yuyin.live.ui.setting.activity

import android.content.Context
import android.content.Intent
import android.os.Bundle
import com.hn.library.base.BaseActivity
import com.hn.library.base.BaseRequestStateListener
import com.hn.library.base.adapter.BaseViewHolder
import com.hn.library.base.adapter.CommRecyclerAdapter
import com.hn.library.loadstate.HnLoadingLayout
import com.hn.library.recycler.HnLinearLayoutManager
import com.hn.library.utils.HnToastUtils
import com.reslibrarytwo.model.HnCollectInfoCategoryModel
import com.yuyin.live.R
import com.yuyin.live.biz.HnCollectInfoBiz
import kotlinx.android.synthetic.main.activity_user_info_collect.*

/**
 * 创建日期：2022/5/6 5:58 下午
 *
 * @author lixiaodong
 * @version 1.0
 * 类说明： 用户信息收集一级页面
 */
class HnUserInfoCollectActivity : BaseActivity(), BaseRequestStateListener {
    override fun getContentViewId() = R.layout.activity_user_info_collect
    override fun onCreateNew(savedInstanceState: Bundle?) {
        setColorStatue(R.color.main_color, true)
        setToolbarColor(R.color.main_color)
        setContentLayoutColor(R.color.main_color)
        setShowTitleBar(true)
        setShowBack(true)
        title = "APP收集个人信息清单"

        rvList.apply {
            layoutManager =
                HnLinearLayoutManager(this@HnUserInfoCollectActivity)
            setHasFixedSize(true)
            itemAnimator = null
            adapter = mAdapter
        }
    }

    private val mCollectInfoBiz by lazy {
        HnCollectInfoBiz(this).apply {
            setListener(this@HnUserInfoCollectActivity)
        }
    }

    private val mLoadLayout: HnLoadingLayout by lazy {
        findViewById<HnLoadingLayout>(R.id.loading).apply {
            setOnReloadListener {
                getInitData()
            }
        }
    }

    override fun getInitData() {
        mCollectInfoBiz.getCollectInfoCategory()

        mAdapter.setOnItemClickListener {
            if (mTimeRange != null) {
                HnUserInfoCollectChildActivity.launch(
                    this@HnUserInfoCollectActivity,
                    mDatas[it].collect_info_id,
                    mTimeRange!!,
                    mContentUrl
                )
            }
        }
    }

    private val mDatas = arrayListOf<HnCollectInfoCategoryModel.CollectInfo>()

    private val mAdapter by lazy {
        object : CommRecyclerAdapter() {
            override fun getItemCount(): Int = mDatas.size

            override fun onBindView(holder: BaseViewHolder?, position: Int) {
                holder?.apply {
                    setTextViewText(R.id.tv_name, mDatas[position].collect_info_title)
                    setGone(R.id.view_line, adapterPosition != itemCount - 1)
                }
            }

            override fun getLayoutID(position: Int) = R.layout.adapter_user_info_collect_list
        }
    }

    companion object {
        @JvmStatic
        fun launch(context: Context) {
            context.startActivity(Intent(context, HnUserInfoCollectActivity::class.java))
        }
    }

    override fun requesting() {
        setLoadViewState(HnLoadingLayout.Loading, mLoadLayout)
    }

    private var mTimeRange: ArrayList<String>? = null
    private var mContentUrl: String = ""

    override fun requestSuccess(type: String?, response: String?, obj: Any?) {
        if (isFinishing || isDestroyed) {
            return
        }
        setLoadViewState(HnLoadingLayout.Success, mLoadLayout)
        if (HnCollectInfoBiz.REQUEST_COLLECT_INFO_CATEGORY == type) {
            val model = obj as HnCollectInfoCategoryModel
            mDatas.clear()

            if (model.d != null) {
                mContentUrl = model.d.content_url
            }
            if (model.d != null && model.d.list != null && model.d.list.size > 0) {
                mDatas.addAll(model.d.list)
                mAdapter.notifyDataSetChanged()
                mTimeRange = model.d.time_range as ArrayList<String>?
            } else {
                setLoadViewState(HnLoadingLayout.Empty, mLoadLayout)
            }
        }
    }

    override fun requestFail(type: String?, code: Int, msg: String?) {
        if (isFinishing || isDestroyed) {
            return
        }
        setLoadViewState(HnLoadingLayout.Error, mLoadLayout)
        HnToastUtils.showCenterToast(msg)
    }
}
