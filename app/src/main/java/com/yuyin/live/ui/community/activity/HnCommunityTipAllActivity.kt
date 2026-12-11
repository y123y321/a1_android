package com.yuyin.live.ui.community.activity

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.text.TextUtils
import android.view.View
import com.hn.library.base.BaseActivity
import com.hn.library.base.BaseRequestStateListener
import com.hn.library.base.adapter.BaseViewHolder
import com.hn.library.base.adapter.CommRecyclerAdapter
import com.hn.library.fresco.FrescoImageView
import com.hn.library.fresco.setControllerDefRes
import com.hn.library.fresco.setControllerDefUrl
import com.hn.library.loadstate.HnLoadingLayout
import com.hn.library.recycler.HnGridLayoutManager
import com.hn.library.recycler.HnLinearLayoutManager
import com.hn.library.recycler.HnSpacesItemDecoration
import com.hn.library.refresh.PtrDefaultHandler
import com.hn.library.refresh.PtrFrameLayout
import com.hn.library.utils.HnDimenUtil
import com.hn.library.utils.HnUtils
import com.reslibrarytwo.model.HnCommunityTagsModel
import com.yuyin.live.R
import com.yuyin.live.biz.HnHomeBiz
import kotlinx.android.synthetic.main.common_layout.*
import java.util.*

/**
 * 全部话题
 */
class HnCommunityTipAllActivity : BaseActivity(), BaseRequestStateListener {

    private val mHomeBiz by lazy { HnHomeBiz(this).apply { setListener(this@HnCommunityTipAllActivity) } }
    private val mTipAdapter by lazy {
        val adapter = object : CommRecyclerAdapter() {
            override fun onBindView(holder: BaseViewHolder, position: Int) {
                if (position >= mTipData.size) return
                holder.apply {
                    setTextViewText(R.id.mTvTip, mTipData[position].short_posts_tag_text)
                    setTextViewText(R.id.tvCommunityNum, "${mTipData[position].short_posts_num}条动态")
                    getView<FrescoImageView>(R.id.mIvImg).setControllerDefUrl(mTipData[position].short_posts_tag_bg_image)
                }
            }

            override fun getLayoutID(position: Int): Int = R.layout.adapter_community_tip_all
            override fun getItemCount(): Int = mTipData.size
        }.run {
            setOnItemClickListener {
                if (it >= mTipData.size) return@setOnItemClickListener
                mTipData[it].apply {
                    HnCommunityTipActivity.luncher(
                        this@HnCommunityTipAllActivity,
                        short_posts_tag_id,
                        short_posts_tag_text
                    )
                }
            }
            this
        }
        adapter
    }
    private val mTipData: ArrayList<HnCommunityTagsModel.DBean.ListBean> = ArrayList()

    override fun getContentViewId(): Int = R.layout.common_layout

    override fun onCreateNew(savedInstanceState: Bundle?) {
        title = "全部话题"
        setShowBack(true)
        setSwipeBackEnable(true)
        initRefresh()
        initRv()
    }

    private fun initRv() {
        recyclerview.apply {
            layoutManager =
                HnGridLayoutManager(this@HnCommunityTipAllActivity,2)
            adapter = mTipAdapter
            addItemDecoration(
                HnSpacesItemDecoration(
                    HnDimenUtil.dp2px(this@HnCommunityTipAllActivity, 5f),
                    HnDimenUtil.dp2px(this@HnCommunityTipAllActivity, 6f),
                    false
                )
            )

        }
    }

    private fun initRefresh() {
        ptr_refresh.apply {
            mode = PtrFrameLayout.Mode.REFRESH
            setPtrHandler(object : PtrDefaultHandler() {
                override fun onRefreshBegin(frame: PtrFrameLayout?) {
                    getInitData()
                }
            })
        }
        loading.let {
            setLoadViewState(HnLoadingLayout.Loading, it)
            it.setOnReloadListener { v: View? ->
                getInitData()
            }
            it
        }
    }

    override fun getInitData() {
        mHomeBiz.getCommunityTags("", "")
    }

    override fun requesting() {

    }

    override fun requestSuccess(type: String?, response: String?, obj: Any?) {
        if (isFinishing) return
        refreshFinish()
        if (mHomeBiz.V3_Commnunity_Tag_List == type) {
            val model = obj as HnCommunityTagsModel
            mTipData.apply {
                clear()
                if (model.d != null && model.d.list != null && model.d.list.size > 0) {
                    addAll(model.d.list)
                }
                showEmptyView()
                mTipAdapter.notifyDataSetChanged()
            }
        }
    }

    override fun requestFail(type: String?, code: Int, msg: String?) {
        showEmptyView()
    }

    private fun refreshFinish() {
        ptr_refresh.refreshComplete()
    }

    @Synchronized
    fun showEmptyView() {
        if (mTipData.size < 1) {
            setLoadViewState(HnLoadingLayout.Empty, loading)
        } else {
            setLoadViewState(HnLoadingLayout.Success, loading)
        }
        setNetwork(loading)
    }

    companion object {
        fun actionStart(activity: Activity) {
            activity.startActivity(Intent(activity, HnCommunityTipAllActivity::class.java))
        }
    }
}
