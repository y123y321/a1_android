package com.yuyin.live.live.dialog

import android.app.Dialog
import android.content.DialogInterface
import android.os.Bundle
import android.view.Gravity
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.DialogFragment
import androidx.fragment.app.FragmentManager
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.hn.library.config.HnUrl
import com.hn.library.config.NetConstant
import com.hn.library.loadstate.HnLoadingLayout
import com.hn.library.okgocallback.HnHashMap
import com.hn.library.okgocallback.JsonCallback
import com.hn.library.recycler.HnLinearLayoutManager
import com.hn.library.utils.HnUiUtils
import com.hn.library.view.CustomLoadMoreView
import com.lzy.okgo.OkGo
import com.reslibrarytwo.model.HnLiveRoomHotRankModel
import com.yuyin.live.R
import com.hn.library.ext.onClick
import com.hn.library.ext.toast
import com.yuyin.live.live.adapter.HnLiveRoomFreeGiftRankLastAdapter

/**
 * @Author: weijun
 * @Date: 2021/6/29 10:20
 * @Description:
 */
class HnLiveRoomHotInfoLastDialog : DialogFragment(){

    private lateinit var mTvTitle:TextView
    private lateinit var mTvRule:TextView
    private lateinit var mTvTime:TextView
    private lateinit var tvLastRank:TextView
    private lateinit var mRecycler: RecyclerView
    private lateinit var loading: HnLoadingLayout

    private var mPage = 1
    private var mNowRank = false
    private val mRoomId by lazy { arguments?.getString(PARAM_ROOMID, "") ?: "" }
    private val mAdapter by lazy {
        HnLiveRoomFreeGiftRankLastAdapter(mRoomId,false).apply {
            nowRank = mNowRank
            setOnItemClickListener { adapter, _, position ->
                takeIf { position >= adapter.data.size } ?.run { return@setOnItemClickListener }
                (adapter.data[position] as HnLiveRoomHotRankModel.DBean.ListBean).let { bean ->
                    takeIf { bean.room_id != mRoomId } ?.apply {
                        mListener?.onEnter(bean.room_user_id)
                    }
                }
            }
            loadMoreModule.apply {
                loadMoreView = CustomLoadMoreView()
                preLoadNumber = 6
                setOnLoadMoreListener {
                    (mRecycler.adapter as HnLiveRoomFreeGiftRankLastAdapter).let {
                        if (it.data.size > 0){
                            mPage++
                            getHotRank(it.data[it.data.size - 1].id, mNowRank)
                        }
                    }
                }
            }
        }
    }
    private val mEmptyLayout by lazy {
        LayoutInflater.from(activity).inflate(R.layout.empty_data_layout, mRecycler.parent as ViewGroup, false).apply ev@{
            this@ev.findViewById<HnLoadingLayout>(R.id.mLoading).apply {
                setEmptyText(HnUiUtils.getString(R.string.now_no_rank))
                status = HnLoadingLayout.Empty
            }
        }
    }
    private var mListener: OnEnterOtherRoomListener? = null
    private var mRule : List<HnLiveRoomHotRankModel.DBean.RuleBean> ?= null
    private val pop by lazy { HnLiveRoomHotFloatPop(activity).apply { init() } }

    override fun onCreateDialog(savedInstanceState: Bundle?): Dialog {
        val view = View.inflate(activity, R.layout.dialog_live_room_free_gift_rank_last, null)
        initViewId(view)
        loading.status = HnLoadingLayout.Loading
        initRv()
        getHotRank(nowRank = false)
        initClickEvent()
        return initDialog(view)
    }

    private fun initDialog(view: View): Dialog {
        val dialog = activity?.let { Dialog(it, R.style.PXBottomDialog) }
        dialog!!.setContentView(view)
        val window = dialog.window
        window!!.setGravity(Gravity.BOTTOM)
        val params = window.attributes
        activity?.let {
            params.width = it.windowManager.defaultDisplay.width
            params.height = (it.windowManager.defaultDisplay.height * 0.7316).toInt()
            window.attributes = params
        }
        return dialog
    }

    private fun initClickEvent() {
        mTvRule.onClick {
            mRule?.let {
                fragmentManager?.let { fm ->
                    HnLiveRoomHotRuleDialog.getInstance(it as ArrayList<HnLiveRoomHotRankModel.DBean.RuleBean>).show(fm, "")
                }
            }
        }
        tvLastRank.onClick {
            fragmentManager?.let {
                HnLiveRoomHotInfoDialog
                        .newInstance(mRoomId)
                        .show(it,HnLiveRoomHotInfoDialog.TAG)
                dismissAllowingStateLoss()
            }
        }
    }

    private fun getHotRank(last_log_id: String = "", nowRank: Boolean = true) {
        OkGo.post<HnLiveRoomHotRankModel>(NetConstant.setHttpUrl(HnUrl.LIVE_ROOM_HOT_RANK))
                .params(HnHashMap().apply {
                    this["page"] = "$mPage"
                    this["pagesize"] = "20"
                    if (last_log_id.isNotEmpty()) this["last_log_id"] = last_log_id
                    this["range"] = if (nowRank) "half_hour" else "last_half_hour"
                    this["room_id"] = mRoomId
                })
                .isMultipart(true)
                .tag(this)
                .execute(object : JsonCallback<HnLiveRoomHotRankModel>() {
                    override fun onRequestSuccess(model: HnLiveRoomHotRankModel?, response: String) {
                        if (activity == null || isDetached) return
                        loading.status = HnLoadingLayout.Success
                        model?.d?.let {
                            setMessage(it, nowRank)
                        }
                    }

                    override fun onRequestFailure(errCode: Int, msg: String) {
                        if (activity == null || isDetached) return
                        msg.toast()
                        loading.status = HnLoadingLayout.Success
                        showEmptyView()
                    }
                })
    }

    private fun setMessage(bean: HnLiveRoomHotRankModel.DBean, nowRank: Boolean) {
        bean.apply data@{
            mRule = rule
            mTvTitle.text = if (nowRank) "实时热度排名" else "上期排名"
            tvLastRank.text = if (!nowRank) "实时热度排名" else "上期排名"
            mTvTime.text = range
            if (list == null || list.size <= 0){
                if (mPage == 1){
                    mAdapter.data.clear()
                    mAdapter.notifyDataSetChanged()
                    showEmptyView()
                }
                return
            }
            takeIf { list.size > 0 } ?.apply{
                mAdapter.apply adapter@{
                    if (mPage == 1){
                        data.clear()
                    }
                    data.addAll(list)
                    this@adapter.nowRank = mNowRank
                    notifyDataSetChanged()
                }
            }
            HnUiUtils.setRefreshMode(mAdapter,mPage,20,mAdapter.data.size)
            showEmptyView()
        }
    }

    private fun initRv() {
        mRecycler.apply {
            layoutManager = HnLinearLayoutManager(
                activity,
                LinearLayoutManager.VERTICAL,
                false
            )
            setHasFixedSize(true)
            adapter = mAdapter
        }
    }

    override fun show(manager: FragmentManager, tag: String?) {
        try {
            manager.let {
                it.beginTransaction().remove(this).commitAllowingStateLoss()
                super.show(it, tag)
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
    override fun onDismiss(dialog: DialogInterface) {
        super.onDismiss(dialog)
        OkGo.getInstance().cancelTag(this)
    }

    @Synchronized
    fun showEmptyView() {
        if (mAdapter.data.size < 1) {
            mAdapter.setEmptyView(mEmptyLayout)
        }
    }



    companion object{

        const val TAG = "liveRoomHotLastTag"
        const val PARAM_ROOMID = "PARAM_ROOMID"

        fun newInstance(roomId: String) :HnLiveRoomHotInfoLastDialog =
                HnLiveRoomHotInfoLastDialog().apply { arguments = Bundle().apply { putString(PARAM_ROOMID, roomId) } }

    }

    interface OnEnterOtherRoomListener {
        fun onEnter(roomId: String)
    }

    fun setOnEnterOtherRoomListener(mListener: OnEnterOtherRoomListener): HnLiveRoomHotInfoLastDialog {
        this.mListener = mListener
        return this@HnLiveRoomHotInfoLastDialog
    }

    private fun initViewId(view: View) {
        mTvTitle = view.findViewById(R.id.mTvTitle)
        mTvRule = view.findViewById(R.id.mTvRule)
        mTvTime = view.findViewById(R.id.mTvTime)
        mRecycler = view.findViewById(R.id.mRecycler)
        tvLastRank = view.findViewById(R.id.tvLastRank)
        loading = view.findViewById(R.id.loading)
    }

}