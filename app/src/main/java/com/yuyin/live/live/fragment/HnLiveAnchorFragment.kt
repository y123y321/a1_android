package com.yuyin.live.live.fragment

import com.hn.library.utils.HnColorfulNicknameUtil

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.ViewTreeObserver
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.hn.library.base.BaseFragment
import com.hn.library.base.BaseRequestStateListener
import com.hn.library.fresco.FrescoImageView
import com.hn.library.fresco.setControllerDefRes
import com.hn.library.livedatabus.BusConstant
import com.hn.library.livedatabus.LiveDataBus
import com.hn.library.recycler.HnLinearLayoutManager
import com.hn.library.utils.DateUtils
import com.reslibrarytwo.model.HnLiveAnchorRankModel
import com.yuyin.live.R
import com.yuyin.live.ui.userhome.activity.HnUserHomeActivity
import com.yuyin.live.live.adapter.HnLiveAnchorAdapter
import com.hn.library.ext.*
import com.hn.library.fresco.setControllerDefUrl
import com.yuyin.live.live.biz.HnLiveRankBiz
import com.yuyin.live.room.activity.HnRoomEnterActivity
import io.reactivex.disposables.Disposable

/**
 * @Author: weijun
 * @Date: 2021/6/30 17:00
 * @Description:
 */
class HnLiveAnchorFragment :BaseFragment(),BaseRequestStateListener{

    private lateinit var ivHeaderWear:ImageView
    private lateinit var ivHeader:FrescoImageView
    private lateinit var tvName:TextView
    private lateinit var tvNum:TextView
    private lateinit var tvCountDown:TextView
    private lateinit var rvRank: RecyclerView
    private val mRankBiz by lazy { HnLiveRankBiz(mActivity).apply { setListener(this@HnLiveAnchorFragment) } }
    private val mAdapter by lazy {
        HnLiveAnchorAdapter().apply {
//            mActivity?.let { setEmptyView(LayoutInflater.from(it).inflate(R.layout.common_empty_view, null)) }
            setOnItemClickListener { adapter, _, position ->
                if (position >= adapter.data.size) return@setOnItemClickListener
                mActivity?.let {
                    (adapter.data[position] as HnLiveAnchorRankModel.DBean.ListBean).apply {
                        if ("0" == room_id){
                            HnUserHomeActivity.luncher(it, user_id)
                        }else{
                            HnRoomEnterActivity.luncher(it,room_id,false,"","")
                        }
                    }
                }
            }
        }
    }
    var mType:String = HnLiveRankBiz.THIS_WEEK
    private var mDisposable:Disposable ?= null
    var ruleUrl:String ?= null

    override fun getContentViewId(): Int = R.layout.fragment_live_anchor

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        mType = arguments?.getString(PARAM_TYPE, HnLiveRankBiz.THIS_WEEK) ?: HnLiveRankBiz.THIS_WEEK
        initViewId(view)
        tvCountDown.viewTreeObserver.addOnGlobalLayoutListener(object : ViewTreeObserver.OnGlobalLayoutListener {
            override fun onGlobalLayout() {
                val location = IntArray(2)
                tvCountDown.getLocationOnScreen(location)
                LiveDataBus.with<Int>(BusConstant.Setting.LIVE_ANCHOR_RANK_BG_HEIGHT).postStickData(location[1])
                tvCountDown.viewTreeObserver.removeOnGlobalLayoutListener(this)
            }
        })
        initRv()
        getData()
    }

    private fun initRv() {
        rvRank.apply {
            layoutManager = object :
                HnLinearLayoutManager(mActivity){
//                override fun canScrollVertically(): Boolean = false
                override fun canScrollHorizontally(): Boolean = false
            }
            adapter = mAdapter
        }
    }

    private fun getData() {
        mActivity?.showDoing("", false,null)
        mRankBiz.getAnchorRankList(mType)
    }

    fun resetData(type: String){
        mType = type
        getData()
    }

    override fun requestSuccess(type: String?, response: String?, obj: Any?) {
        if (mActivity == null || mActivity.isFinishing) return
        mActivity?.done()
        if (mRankBiz.LiveAnchorRank == type){
            try {
                (obj as HnLiveAnchorRankModel).apply obj@{
                    d?.apply {
                        ruleUrl = rule_url
                        if(list.size > 0){
                            list[0].let {
                                mActivity?.let { act ->
                                    ivHeader.setControllerDefUrl(it.user_avatar)
                                    ivHeader.onClick { _ ->
                                        if ("0" == it.room_id){
                                            HnUserHomeActivity.luncher(act, it.user_id)
                                        }else{
                                            HnRoomEnterActivity.luncher(act,it.room_id,false,"","")
                                        }
                                    }
                                }
                                tvName.invisible(true)
                                tvName.text = HnColorfulNicknameUtil.buildNickname(it.user_nickname, it.user_colorful_nickname)
                                tvNum.text = it.total_score
                                takeIf { end_timestamp > this@obj.t.toLong() } ?.apply {
                                    mDisposable?.dispose()
                                    mDisposable = startCountDown(0,(end_timestamp - this@obj.t.toLong()), { its ->
                                        tvCountDown.text = DateUtils.secondToTimeDay((end_timestamp - this@obj.t.toLong()) - its)
                                    }, {
                                        getData()
                                    })
                                } ?: run { tvCountDown.text = "00天00时00分00秒" }
                            }
                        } else {
                            mActivity?.let { act -> ivHeader.setControllerDefRes(R.drawable.icon_def_head_max) }
                            tvName.invisible(false)
                            tvNum.text = ""
                            tvCountDown.text = "00天00时00分00秒"
                        }
                        mAdapter.apply {
                            data.clear()
                            if (list.size > 1){
                                list.removeAt(0)
                                addData(list)
                            }else{
                                notifyDataSetChanged()
                            }
                        }
                    }
                }
            }catch (e: Exception){
                mAdapter.apply {
                    data.clear()
                    notifyDataSetChanged()
                }
            }
        }
    }

    override fun requestFail(type: String?, code: Int, msg: String?) {
        if (mActivity == null || mActivity.isFinishing) return
        mActivity?.done()
        msg?.toast()
    }

    override fun onDestroy() {
        super.onDestroy()
        mDisposable?.dispose()
    }

    companion object{
        const val PARAM_TYPE = "PARAM_TYPE"
        fun getInstance(): HnLiveAnchorFragment = HnLiveAnchorFragment()
    }

    private fun initViewId(view: View) {
        ivHeaderWear = view.findViewById(R.id.ivHeaderWear)
        ivHeader = view.findViewById(R.id.ivHeader)
        tvName = view.findViewById(R.id.tvName)
        tvNum = view.findViewById(R.id.tvNum)
        tvCountDown = view.findViewById(R.id.tvCountDown)
        rvRank = view.findViewById(R.id.rvRank)
    }

    override fun initView(inflater: LayoutInflater?, container: ViewGroup?, savedInstanceState: Bundle?) {}
    override fun initData() {}
    override fun requesting() {}
}