package com.yuyin.live.ui.skill.activity

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.text.TextUtils
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.chad.library.adapter.base.viewholder.BaseViewHolder
import com.google.gson.Gson
import com.hn.library.base.BaseActivity
import com.hn.library.base.BaseParseModel
import com.hn.library.base.BaseRequestStateListener
import com.hn.library.config.HnConstants
import com.hn.library.dialog.CommDialog
import com.hn.library.loadstate.HnLoadingLayout
import com.hn.library.recycler.HnLinearLayoutManager
import com.hn.library.refresh.PtrDefaultHandler
import com.hn.library.refresh.PtrFrameLayout
import com.hn.library.utils.DateUtils
import com.hn.library.utils.HnPrefUtils
import com.hn.library.utils.HnToastUtils
import com.hn.library.view.CustomLoadMoreView
import com.orhanobut.hawk.Hawk
import com.reslibrarytwo.bean.HnImMessageBean
import com.reslibrarytwo.event.EventBusBean
import com.reslibrarytwo.model.HnAcceptOrderModel
import com.reslibrarytwo.model.HnHeartbeatConfigModel
import com.yuyin.live.R
import com.yuyin.live.ui.skill.adapter.HnOrderMessageNewAdapter
import com.yuyin.live.biz.HnSkillBiz
import com.hn.library.ext.*
import com.reslibrarytwo.model.HnSkillOrderCenterModel
import com.yuyin.live.ui.userhome.activity.HnUserHomeActivity
import com.yuyin.live.room.activity.HnRoomEnterActivity
import com.yuyin.live.ui.heartbeat.activity.HnHeartbeatCallVoiceActivity
import io.reactivex.Observable
import io.reactivex.android.schedulers.AndroidSchedulers
import io.reactivex.disposables.Disposable
import io.reactivex.schedulers.Schedulers
import kotlinx.android.synthetic.main.activity_hn_order_message_new.*
import org.greenrobot.eventbus.EventBus
import org.greenrobot.eventbus.Subscribe
import org.greenrobot.eventbus.ThreadMode
import org.json.JSONObject
import java.util.concurrent.TimeUnit

/**
 * 新版派单中心 20210617
 */
    class HnOrderMessageNewActivity : BaseActivity(),BaseRequestStateListener {

    //心动信号订单
    private val ORDER_CATEGORY_HEARTBEAT = "heartbeat_order"

    private val mAdapter by lazy {
        HnOrderMessageNewAdapter().apply {
            setOnItemChildClickListener { adapter, view, position ->
                (position < adapter.data.size).yes {
                    if (view.id == R.id.tvGetOrder) {
                        (adapter.data[position] as HnSkillOrderCenterModel.DBean.ListBean?)?.apply {
                            if (order_category == ORDER_CATEGORY_HEARTBEAT) {
                                takeIf { "acceptable" == accept_status }?.run {
                                    if (HnPrefUtils.getBoolean(HnConstants.Setting.IS_IN_CALL_VOICE, false)) {
                                        HnToastUtils.showCenterToast("当前正在通话中，结束通话再来吧")
                                        return@setOnItemChildClickListener
                                    }
                                    if (Hawk.contains(HnConstants.Setting.ROOM_FLOAT_SERVICE_BEAN)) {
                                        CommDialog.newInstance(context)
                                            .setClickListen(object : CommDialog.TwoSelDialog {
                                                override fun leftClick() {}
                                                override fun rightClick() {
                                                    //退出房间
                                                    EventBus.getDefault().post(
                                                        EventBusBean(
                                                            0,
                                                            HnConstants.RoomImMsg.LEAVE_ROOM,
                                                            null
                                                        )
                                                    )
                                                    mSkillBiz.acceptHeartbeatOrder(release_order_id, position)
                                                }
                                            }).setCanceledOnOutside(false)
                                            .setContent("是否离开房间")
                                            .setLeftText("否")
                                            .setRightText("是")
                                            .showDialog()
                                        return@setOnItemChildClickListener
                                    }
                                    mSkillBiz.acceptHeartbeatOrder(release_order_id, position)
                                }
                            } else {
                                takeIf { "acceptable" == accept_status }?.run { mSkillBiz.acceptReleaseOrder(release_order_id, position) }
                            }
                        }
                    }
                }
            }
            setOnItemClickListener { adapter, view, position ->
                (position < adapter.data.size && position >= 0).yes {
                    (adapter.data[position] as HnSkillOrderCenterModel.DBean.ListBean).apply {
                        if(room_id.isNullOrEmpty()){
                            HnUserHomeActivity.luncher(this@HnOrderMessageNewActivity, user_id)
                        }else{
                            if("0" != room_id ){
                                HnRoomEnterActivity.luncher(this@HnOrderMessageNewActivity, room_id, false, "", "")
                            }
                        }
                    }
                }
            }
            loadMoreModule.apply {
                loadMoreView = CustomLoadMoreView()
                setOnLoadMoreListener {
                    mPage += 1
                    getInitData()
                }
            }
        }
    }
    private var mPage = 1
    private var last_log_id = ""
    private val mSkillBiz by lazy { HnSkillBiz(this).apply { setListener(this@HnOrderMessageNewActivity) } }

    private var disposable: Disposable? = null
    private var manager =
        HnLinearLayoutManager(this@HnOrderMessageNewActivity)

    private val mGson by lazy { Gson() }

    private fun startTimeCount() {
        if (mAdapter.data.size > 0) {
            disposable?.dispose()
            disposable = Observable.interval(0, 1, TimeUnit.SECONDS)
                .observeOn(AndroidSchedulers.mainThread())
                .subscribeOn(Schedulers.io())
                .subscribe {
                    isFinishing.yes { return@subscribe }
                    val nowTime = System.currentTimeMillis() / 1000
                    mAdapter.apply {
                        if (manager.findFirstVisibleItemPosition() == RecyclerView.NO_POSITION || manager.findLastVisibleItemPosition() == RecyclerView.NO_POSITION) {
                            return@apply
                        }
                        (manager.findFirstVisibleItemPosition()..manager.findLastVisibleItemPosition()).forEachIndexed { index, count ->
                            takeIf { count >= 0 && count < data.size }?.run adapter@{
                                data[count].apply lb@{
                                    //不是心动信号订单，那么开启订单失效倒计时
                                    if (order_category != "heartbeat_order") {
                                        (recyclerview?.findViewHolderForAdapterPosition(count) as BaseViewHolder?)?.apply {
                                            if (TextUtils.isEmpty(room_id) || "0" == room_id) {
                                                //用户派单
                                                getView<TextView>(R.id.tvCountDown).apply {
                                                    val diffTime = countdown - nowTime
                                                    text = if (diffTime <= 0) {
                                                        setTextColor(getResColor(R.color.comm_text_color_black_s))
                                                        countdown = 0
                                                        getView<TextView>(R.id.tvGetOrder).visible(false)
                                                        when (accept_status) {
                                                            "unacceptable" -> "已过期"
                                                            else -> "已失效"
                                                        }
                                                    } else {
                                                        setTextColor(getResColor(R.color.comm_text_color_black))
                                                        getView<TextView>(R.id.tvGetOrder).visible(true)
                                                        status + DateUtils.secondToTime(diffTime)
                                                    }
                                                }
                                                getView<TextView>(R.id.tvGetOrder).visible(countdown > 0)
                                            } else {
                                                //派单厅来的
                                                getView<TextView>(R.id.tvCountDown).setTextColor(getResColor(R.color.comm_text_color_black_s))
                                                getView<TextView>(R.id.tvCountDown).text = status
                                                getView<TextView>(R.id.tvGetOrder).visible(false)
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    fun eventBusData(event: EventBusBean?) {
        event?.let {
            when {

                HnConstants.RoomImMsg.User_Release_Order == it.type -> {
                    mGson.fromJson(
                        JSONObject(it.obj.toString()).getJSONObject("data").toString(),
                        HnSkillOrderCenterModel.DBean.ListBean::class.java
                    )?.apply {
                        mAdapter.addData(0, this)
                        recyclerview?.smoothScrollToPosition(0)
                        loading?.apply {
                            if (status != HnLoadingLayout.Success) {
                                setLoadViewState(HnLoadingLayout.Success, loading)
                            }
                        }
                    }
                }
                HnConstants.RoomImMsg.Match_Technician_Voice_Calls == it.type -> {
                    mGson.fromJson(
                        JSONObject(it.obj.toString()).getJSONObject("data").toString(),
                        HnSkillOrderCenterModel.DBean.ListBean::class.java
                    )?.apply {
                        this.order_category="heartbeat_order"
                        mAdapter.addData(0, this)
                        recyclerview?.smoothScrollToPosition(0)
                        loading?.apply {
                            if (status != HnLoadingLayout.Success) {
                                setLoadViewState(HnLoadingLayout.Success, loading)
                            }
                        }
                    }
                }

                HnConstants.RoomImMsg.User_Order_Demand == it.type -> {
                    (it.obj as HnImMessageBean?)?.data?.order_center?.let { bean ->
                        mAdapter.addData(0, bean)
                        recyclerview?.smoothScrollToPosition(0)
                        loading?.apply {
                            if (status != HnLoadingLayout.Success) {
                                setLoadViewState(HnLoadingLayout.Success, loading)
                            }
                        }
                    }
                }
                else -> {

                }
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    fun eventToDestroy(model: BaseParseModel?) {
        model?.let { bm -> takeIf { BaseParseModel.TYPE_FINISH_ORDER_MESSAGE == bm.type }?.run { finish() } }
    }

    override fun getContentViewId(): Int = R.layout.activity_hn_order_message_new

    override fun onCreateNew(savedInstanceState: Bundle?) {
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this)
        }
        setMainColorTitleBar()
        title = "派单中心"
        setShowBack(true)
        setShowSubTitle(true)
        setSubLeftDrawable(R.drawable.icon_order_message_setting)
        mSubtitle?.onClick { openActivity(HnOrderMessageSetActivity::class.java) }
        loading?.apply {
            setLoadViewState(HnLoadingLayout.Loading, this)
            setOnReloadListener {
                mPage = 1
                getInitData()
            }
        }
        initRefresh()
        initRv()
    }

    private fun refreshFinish() {
        ptr_refresh?.refreshComplete()
    }

    private fun initRefresh() {
        ptr_refresh?.apply {
            mode = PtrFrameLayout.Mode.REFRESH
            setPtrHandler(object : PtrDefaultHandler() {
                override fun onRefreshBegin(frame: PtrFrameLayout?) {
                    mPage = 1
                    getInitData()
                }
            })
        }
    }

    private fun initRv() {
        recyclerview?.apply {
            layoutManager = manager
            adapter = mAdapter
        }
    }

    override fun getInitData() {
        mSkillBiz.getReleaseOrderCenterData(mPage, last_log_id)
    }

    override fun requesting() {}

    override fun requestSuccess(type: String?, response: String?, obj: Any?) {
        if (isFinishing) return
        done()
        if (mSkillBiz.SkillOrderReleaseCenter == type) {
            refreshFinish()
            (obj as HnSkillOrderCenterModel).d?.let {
                if (mPage == 1) {
                    mAdapter.data.clear()
                }

                if (it.list.size <= 0) {
                    mAdapter.loadMoreModule.loadMoreEnd()
                } else {
                    mAdapter.addData(it.list)
                    mAdapter.loadMoreModule.loadMoreComplete()
                }

                if (mAdapter.data.size <= 0) {
                    setLoadViewState(HnLoadingLayout.Empty, loading)
                } else {
                    setLoadViewState(HnLoadingLayout.Success, loading)
                }

                startTimeCount()
            } ?: run {
                setLoadViewState(HnLoadingLayout.Empty, loading)
            }
        } else if (mSkillBiz.SkillAcceptOrder == type) {
            (obj as HnAcceptOrderModel?)?.d?.apply {
                response?.let {
                    (it.toInt() < mAdapter.data.size).yes {
                        mAdapter.data[it.toInt()].status = status
                        mAdapter.data[it.toInt()].countdown = countdown.toLong()
                        mAdapter.data[it.toInt()].accept_status = "accepted"
                        mAdapter.notifyItemChanged(it.toInt())
                    }
                }
            }
        } else if (mSkillBiz.SkillHeartbeatAcceptOrder == type) {
            (obj as HnHeartbeatConfigModel?)?.d?.apply {
                response?.let {
                    (it.toInt() < mAdapter.data.size).yes {
                        mAdapter.data[it.toInt()].accept_status = "accepted"
                        mAdapter.notifyItemChanged(it.toInt())
                        HnHeartbeatCallVoiceActivity.launch(this@HnOrderMessageNewActivity,this,mAdapter.data[it.toInt()])
                        finish()
                    }
                }
            }
        }
    }

    override fun requestFail(type: String?, code: Int, msg: String?) {
        if (isFinishing) return
        done()
        if (mSkillBiz.SkillAcceptOrder == type) {
            code.let {
                mAdapter.data[it].status = "已失效"
                mAdapter.data[it].countdown = 0
                mAdapter.data[it].accept_status = "unacceptable"
                mAdapter.notifyItemChanged(it)
            }
        } else if (mSkillBiz.SkillHeartbeatAcceptOrder == type) {
            code.let {
                mAdapter.data[it].status = "已失效"
                mAdapter.data[it].countdown = 0
                mAdapter.data[it].accept_status = "unacceptable"
                mAdapter.notifyItemChanged(it)
            }
        }
        msg?.toast()
    }

    companion object {
        fun actionStart(activity: Activity) {
            activity.startActivity(Intent(activity, HnOrderMessageNewActivity::class.java))
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        disposable?.dispose()
        EventBus.getDefault().unregister(this)
    }


}
