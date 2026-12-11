package com.yuyin.live.live

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.text.TextUtils
import android.view.KeyEvent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.inputmethod.EditorInfo
import android.widget.RelativeLayout
import android.widget.TextView
import com.hn.library.base.BaseRequestStateListener
import com.hn.library.loadstate.HnLoadingLayout
import com.hn.library.refresh.PtrFrameLayout
import com.hn.library.statusbar.StatusBarCompat
import com.hn.library.utils.HnSystemUtils
import com.hn.library.utils.HnToastUtils
import com.hn.library.utils.HnUiUtils
import com.yuyin.live.R
import com.yuyin.live.biz.HnRoomPkBiz
import com.yuyin.live.live.adapter.pk.HnLiveRoomPkSearchAdapter
import com.yuyin.live.room.model.pk.HnRoomPkModel
import com.hn.library.ext.onClick
import com.hn.library.ext.putExtras
import kotlinx.android.synthetic.main.activity_hn_room_pk_search.*
import kotlinx.android.synthetic.main.common_layout.*

open class HnLiveRoomPkSearchActivity : AppCompatActivity() {

    private val mData = arrayListOf<HnRoomPkModel.DBean.ListBean>()
    private val mAdapter: HnLiveRoomPkSearchAdapter by lazy { HnLiveRoomPkSearchAdapter(mData) }

    private var mEmptyLayout: View? = null
    private var mPkBiz: HnRoomPkBiz = HnRoomPkBiz()
    private var mRoomId : String ?= ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_hn_room_pk_search)
        intent?.let {
            mRoomId = it.getStringExtra("mRoomId")
        }
        StatusBarCompat.translucentStatusBar(this, true)

        initUI()
        initListener()
        loadHistoryData()
    }

    override fun onDestroy() {
        super.onDestroy()
    }

    private fun loadHistoryData() {
        mPkBiz.getHistoryPkList(mRoomId, object : BaseRequestStateListener {
            override fun requesting() {}
            override fun requestSuccess(type: String, response: String?, obj: Any) {
                if (isFinishing) {
                    return
                }
                refreshFinish()
                loading?.status = HnLoadingLayout.Success
                (obj as HnRoomPkModel).apply {
                    if (d == null || d.list == null || d.list.size <= 0) {
                        return
                    }
                    mData.apply {
                        clear()
                        addAll(d.list)
                    }
                    mAdapter.notifyDataSetChanged()
                }
            }

            override fun requestFail(type: String, code: Int, msg: String) {
                if (isFinishing) {
                    return
                }
                if (!TextUtils.isEmpty(msg)) {
                    HnToastUtils.showCenterToast(msg)
                }
            }
        })
    }

    private var mClickTime: Long = 0

    private fun showCanClickTouch(): Boolean =
         if (System.currentTimeMillis() - mClickTime < 1000) {
            false
        } else {
            mClickTime = System.currentTimeMillis()
            true
        }

    private fun initListener() {
        rlPkDialogTop?.setOnClickListener { finish() }
        ivBack?.onClick {
            finish()
        }
        mEtSearch?.setOnEditorActionListener { v: TextView?, actionId: Int, event: KeyEvent? ->
            if (actionId == EditorInfo.IME_ACTION_SEARCH) {
                HnSystemUtils.hideSoftInput(mEtSearch)
                searchPkRoomList(mEtSearch.text.toString().trim { it <= ' ' })
                return@setOnEditorActionListener true
            }
            false
        }
    }

    private fun searchPkRoomList(mSearchKey: String) {
        mPkBiz.getSearchPkList(mRoomId, mSearchKey, object : BaseRequestStateListener {
            override fun requesting() {}
            override fun requestSuccess(type: String, response: String?, obj: Any) {
                if (isFinishing) {
                    return
                }
                refreshFinish()
                loading?.status = HnLoadingLayout.Success
                (obj as HnRoomPkModel).apply {
                    if (d == null || d.list == null || d.list.size <= 0) {
                        return
                    }
                    mData.apply {
                        clear()
                        addAll(d.list)
                    }
                    mAdapter.notifyDataSetChanged()
                }
            }

            override fun requestFail(type: String, code: Int, msg: String) {
                if (isFinishing) {
                    return
                }
                if (!TextUtils.isEmpty(msg)) {
                    HnToastUtils.showCenterToast(msg)
                }
            }
        })
    }

    //设置宽高坐标
    private fun initUI() {
        rlPkDialogTop?.apply {
            layoutParams = (layoutParams as RelativeLayout.LayoutParams).run {
                width = RelativeLayout.LayoutParams.MATCH_PARENT
                intent?.let{
                    height = it.getIntExtra("topHeight",(windowManager.defaultDisplay.height * 0.38).toInt())
                } ?: let {
                    height = (windowManager.defaultDisplay.height * 0.38).toInt()
                }
                this
            }
        }
        initRefresh()
        initRv()
    }

    private fun initRefresh() {
        ptr_refresh.mode = PtrFrameLayout.Mode.NONE
        loading?.status = HnLoadingLayout.Loading
        mEmptyLayout = LayoutInflater.from(this).inflate(R.layout.empty_data_layout, recyclerview.parent as ViewGroup, false).run {
            val mLoadLayout: HnLoadingLayout = findViewById(R.id.mLoading)
            mLoadLayout.setEmptyText(HnUiUtils.getString(R.string.now_no_data))
            mLoadLayout.status = HnLoadingLayout.Empty
            this
        }
    }

    private fun sendPkInvite(position: Int, listBean: HnRoomPkModel.DBean.ListBean?) {
        if (listBean == null) return
        mPkBiz.sendPkInvite(mRoomId, listBean.room_id, HnRoomPkBiz.PK_INVITE_CATEGORY_SELECT, object : BaseRequestStateListener {
            override fun requesting() {}
            override fun requestSuccess(type: String, response: String?, obj: Any) {
                if (isFinishing) {
                    return
                }
                try {
                    listBean.in_invite_flg = "Y"
                    mAdapter.notifyItemChanged(position)
                } catch (e: Exception) {
                    e.printStackTrace()
                }
            }

            override fun requestFail(type: String, code: Int, msg: String) {
                if (isFinishing) {
                    return
                }
                if (!TextUtils.isEmpty(msg)) {
                    HnToastUtils.showCenterToast(msg)
                }
            }
        })
    }

    private fun initRv() {
        recyclerview?.apply {
            layoutManager = androidx.recyclerview.widget.LinearLayoutManager(this@HnLiveRoomPkSearchActivity)
            setHasFixedSize(true)
            adapter = mAdapter.run{
                setOnItemChildClickListener { adapter, view, position ->
                    when (view.id) {
                        R.id.tvInvite -> sendPkInvite(position, mAdapter.data[position])
                    }
                }
                loadMoreModule.preLoadNumber = 6
                mEmptyLayout?.let {
                    setEmptyView(it)
                }
                this
            }
        }

    }

    private fun refreshFinish() {
        ptr_refresh?.refreshComplete()
    }

    companion object{
        fun actionStart(activity:Activity,mRoomId:String,topHeight:Int){
            activity.startActivity(
                    Intent(activity,HnLiveRoomPkSearchActivity::class.java)
                            .putExtras("mRoomId" to mRoomId,"topHeight" to topHeight)
            )
        }
    }

}
