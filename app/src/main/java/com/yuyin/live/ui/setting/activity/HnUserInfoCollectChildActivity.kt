package com.yuyin.live.ui.setting.activity

import android.annotation.SuppressLint
import android.content.Context
import android.content.Intent
import android.os.Bundle
import com.chad.library.adapter.base.entity.node.BaseExpandNode
import com.chad.library.adapter.base.entity.node.BaseNode
import com.hn.library.base.BaseActivity
import com.hn.library.base.BaseRequestStateListener
import com.hn.library.recycler.HnLinearLayoutManager
import com.hn.library.utils.HnToastUtils
import com.reslibrarytwo.model.HnCollectInfoListModel
import com.yuyin.live.R
import com.yuyin.live.ui.setting.adapter.ChildNode
import com.yuyin.live.ui.setting.adapter.HnExpandInfoListAdapter
import com.yuyin.live.ui.setting.adapter.RootNode
import com.yuyin.live.biz.HnCollectInfoBiz
import com.hn.library.ext.putExtras
import com.yuyin.live.ui.setting.dialog.TimeSelectorDialog
import io.reactivex.Observable
import io.reactivex.android.schedulers.AndroidSchedulers
import io.reactivex.disposables.Disposable
import io.reactivex.schedulers.Schedulers
import kotlinx.android.synthetic.main.activity_user_info_collect.*
import kotlinx.android.synthetic.main.activity_user_info_collect.rvList
import kotlinx.android.synthetic.main.activity_user_info_collect_child.*

/**
 * 创建日期：2022/5/6 5:58 下午
 *
 * @author lixiaodong
 * @version 1.0
 * 类说明： 用户信息收集二级页面
 */
class HnUserInfoCollectChildActivity : BaseActivity(), BaseRequestStateListener {

    companion object {
        const val FIELD_ID = "id"
        const val FIELD_TIME_RANGE = "time_range"
        const val CONTENT_URL = "contentUrl"

        @JvmStatic
        fun launch(context: Context, id: String, list: ArrayList<String>,contentUrl:String) {
            context.startActivity(
                Intent(
                    context,
                    HnUserInfoCollectChildActivity::class.java
                ).putExtras(FIELD_ID to id, FIELD_TIME_RANGE to list, CONTENT_URL to contentUrl)
            )
        }
    }

    //时间范围
    private val mTimeRange by lazy {
        intent.getSerializableExtra(FIELD_TIME_RANGE) as ArrayList<String>
    }

    //id
    private val mId by lazy {
        intent.getStringExtra(FIELD_ID)
    }

    //内容链接
    private val mContentUrl by lazy {
        intent.getStringExtra(CONTENT_URL)
    }

    private val mCollectInfoBiz by lazy {
        HnCollectInfoBiz(this).apply {
            setListener(this@HnUserInfoCollectChildActivity)
        }
    }


    override fun getContentViewId() = R.layout.activity_user_info_collect_child
    override fun onCreateNew(savedInstanceState: Bundle?) {
        setColorStatue(R.color.main_color, true)
        setToolbarColor(R.color.main_color)
        setContentLayoutColor(R.color.main_color)
        setShowTitleBar(true)
        setShowBack(true)
        title = "APP收集个人信息清单"

        tvTime.setOnClickListener {
            TimeSelectorDialog.newInstance(mTimeRange)
                .setOnSelectedListener {
                    tvSelectedTime.text = it
                    requestCollectInfoList(it)
                }
                .show(supportFragmentManager, "TimeSelectorDialog")
        }

        rvList.apply {
            layoutManager =
                HnLinearLayoutManager(this@HnUserInfoCollectChildActivity)
            itemAnimator = null
            adapter = mAdapter
        }
    }


    override fun getInitData() {
        if (mTimeRange.size > 0) {
            tvSelectedTime.text = mTimeRange[0]
            requestCollectInfoList(mTimeRange[0])
        }
    }

    /**
     * 请求数据
     * @param timeRangeStr 时间范围字符串
     */
    private fun requestCollectInfoList(timeRangeStr: String) {
        mCollectInfoBiz.getCollectInfoList(mId, timeRangeStr)
    }

    private val mAdapter by lazy {
        mContentUrl?.let { HnExpandInfoListAdapter(it) }
    }

    override fun requesting() {
        showDoing("", null)
    }

    @SuppressLint("CheckResult")
    override fun requestSuccess(type: String?, response: String?, obj: Any?) {
        if (isFinishing || isDestroyed || mCollectInfoBiz == null) {
            return
        }
        if (HnCollectInfoBiz.REQUEST_COLLECT_INFO_LIST == type) {
            val model = obj as HnCollectInfoListModel?
            if (model != null && model.d != null) {
                //组装数据结构，让其符合adapter树形结构
                mDisposable = Observable.just(model.d.list)
                    .observeOn(Schedulers.io())
                    .map {
                        val list = mutableListOf<BaseExpandNode>()
                        it.forEachIndexed { index, collectInfo ->
                            //isLastData 判断是否是最后一条数据，主要是为了给最后一条数据加入paddingBottom值，不然样式比较丑
                            val childNode = ChildNode(collectInfo, isLastData = index == it.size - 1)
                            val childNodes = mutableListOf<BaseNode>()
                            childNodes.add(childNode)
                            list.add(RootNode(childNodes, collectInfo).apply {
                                //默认不展开
                                isExpanded = false
                            })
                        }
                        list
                    }
                    .subscribeOn(Schedulers.io())
                    .observeOn(AndroidSchedulers.mainThread())
                    .subscribe({
                        mAdapter?.setList(it)
                    }, {
                        it.printStackTrace()
                    })
            }
            done()
        }
    }

    private var mDisposable: Disposable? = null

    override fun requestFail(type: String?, code: Int, msg: String?) {
        if (isFinishing || isDestroyed || mCollectInfoBiz == null) {
            return
        }
        done()
        HnToastUtils.showCenterToast(msg)
    }

    override fun onDestroy() {
        super.onDestroy()
        mDisposable?.dispose()
    }
}
