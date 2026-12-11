package com.yuyin.live.ui.chat.activity

import android.app.Activity
import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

import com.hn.library.base.BaseActivity
import com.hn.library.base.BaseRequestStateListener
import com.hn.library.config.HnConstants
import com.hn.library.control.HnUserControl
import com.hn.library.loadstate.HnLoadingLayout
import com.hn.library.manager.HnAppManager
import com.hn.library.recycler.HnLinearLayoutManager
import com.hn.library.refresh.PtrClassicFrameLayout
import com.hn.library.refresh.PtrDefaultHandler
import com.hn.library.refresh.PtrFrameLayout
import com.hn.library.utils.HnUiUtils
import com.hn.library.view.CustomLoadMoreView
import com.rance.chatui.enity.MessageInfo
import com.rance.chatui.enity.MessageNumModel
import com.rance.chatui.enity.MessageType
import com.reslibrarytwo.bean.HnChatFriendMsgBean
import com.reslibrarytwo.event.HnSendMsgUpdataMsgListEvent
import com.reslibrarytwo.model.HnMessageListDataModel
import com.reslibrarytwo.model.HnMessageListDataModel.DBean.UserDialogBean
import com.reslibrarytwo.model.MsgStrangerDltModel
import com.yuyin.live.R
import com.yuyin.live.ui.userhome.activity.HnUserHomeActivity
import com.yuyin.live.ui.chat.adapter.HnMessageStrangerAdapter
import com.yuyin.live.biz.HnMessageBiz
import com.hn.library.ext.getValue
import com.hn.library.ext.startActivity
import com.hn.library.ext.toast
import com.hn.library.ext.viewId
import com.hn.library.im.TCLoginMgr
import com.hn.library.utils.HnToastUtils
import org.greenrobot.eventbus.EventBus
import org.greenrobot.eventbus.Subscribe
import org.greenrobot.eventbus.ThreadMode

class HnStrangerMessageActivity : BaseActivity(), BaseRequestStateListener, View.OnClickListener {

    private val mLoadingLayout by viewId<HnLoadingLayout>(this, R.id.loading)
    private val mRefresh by viewId<PtrClassicFrameLayout>(this, R.id.ptr_refresh)
    private val recyclerView by viewId<RecyclerView>(this, R.id.recyclerview)

    private var mPage = 1

    private val mMessageBiz by lazy { HnMessageBiz(this).apply { setListener(this@HnStrangerMessageActivity) } }
    private val mAdapter by lazy {
        HnMessageStrangerAdapter(arrayListOf()).apply {
            loadMoreModule.apply {
                loadMoreView = CustomLoadMoreView()
                preLoadNumber = 6
                setOnLoadMoreListener {
                    mPage += 1
                    getInitData()
                }
            }
            setOnItemChildClickListener { adapter, view, position ->
                if (position < 0 || position >= data.size) {
                    return@setOnItemChildClickListener
                }
                when (view.id) {
                    R.id.mIvHead -> HnUserHomeActivity.luncher(this@HnStrangerMessageActivity, data[position].user_id)
                    R.id.mLlClick -> {
                        try {
                            unreadTotalNum -= data[position].unread
                            if (unreadTotalNum < 0) {
                                unreadTotalNum = 0
                            }
                            if (unreadTotalNum == 0) {
                                EventBus.getDefault().post(MessageNumModel(-1))
                            } else {
                                EventBus.getDefault().post(MessageNumModel(data[position].unread))
                            }
                            data[position].unread = 0
                            notifyItemChanged(position)

                            HnChatActivity.luncher(this@HnStrangerMessageActivity, HnChatFriendMsgBean(data[position].user_id,
                                    data[position].user_avatar,
                                    data[position].user_nickname,
                                    data[position].user_frame_source,
                                    data[position].user_bubble_info
                            ), false)
                        } catch (e: Exception) {

                        }
                    }
                }
            }
            setOnFloatMenuItemClickListener { v, position, pos ->
                if (isFinishing || pos >= data.size || pos < 0) {
                    return@setOnFloatMenuItemClickListener
                }
                when (position) {
                    0 -> if (0 != data[pos].unread) {
                        clearUnreadNum(data[pos].user_id, pos)
                        notifyDataSetChanged()
                    }
                    1 -> mMessageBiz.removeMessage(data[pos].user_id, pos)
                }
            }
        }
    }
    private var unreadTotalNum = 0

    override fun getContentViewId(): Int = R.layout.activity_hn_stranger_message

    override fun onCreateNew(savedInstanceState: Bundle?) {
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this)
        }
        mLoadingLayout.apply {
            setEmptyText("哎呀，没有陌生人消息哦~")
            setEmptyImageStatic(R.drawable.icon_def_empty)
        }
        setShowBack(true)

        title = "陌生人消息"
        setTitleStyle(true)
        setTitleSize(16f)

        setShowSubTitle(true)
        (subView as TextView).apply {
            text = "一键已读"
            setOnClickListener(this@HnStrangerMessageActivity)
        }

        setMainColorTitleBar()
        setLoadViewState(HnLoadingLayout.Loading, mLoadingLayout)
        initRefresh()
        initRv()
    }

    private fun clearUnreadNum(userId: String, position: Int) {
        mAdapter.data[position].unread = 0
        TCLoginMgr.getInstance().clearUnReadMsg(userId)
    }

    private fun initRv() {
        recyclerView.apply {
            layoutManager =
                HnLinearLayoutManager(this@HnStrangerMessageActivity)
            adapter = mAdapter
        }
    }

    private fun initRefresh() {
        mRefresh.apply {
            disableWhenHorizontalMove(true)
            mode = PtrFrameLayout.Mode.REFRESH
            setPtrHandler(object : PtrDefaultHandler() {
                override fun onRefreshBegin(frame: PtrFrameLayout) {
                    mPage = 1
                    getInitData()
                }
            })
        }
    }

    override fun getInitData() {
        mMessageBiz.getStrangerMessageList(mPage)
    }

    override fun requesting() {}

    override fun requestSuccess(type: String?, response: String?, obj: Any?) {
        if (isFinishing) return
        if (mMessageBiz.Message_List_Stranger == type) {
            mRefresh.refreshComplete()
            val model = obj as HnMessageListDataModel?
            if (model != null && model.d != null) {
                if (model.d.user_dialog != null) {
                    if (mPage == 1) {
                        mAdapter.data.clear()
                    }
                    if (model.d.user_dialog.isNotEmpty()) {
                        for (i in model.d.user_dialog.indices) {
                            //获取会话扩展实例
//                            val con = TIMManager.getInstance().getConversation(TIMConversationType.C2C, model.d.user_dialog[i].user_id)
//                            model.d.user_dialog[i].unread = con.unreadMessageNum.toInt()
                            model.d.user_dialog[i].setItemType(UserDialogBean.TYPE_NORMAL)
                            unreadTotalNum += model.d.user_dialog[i].unread
                        }
                    }
                    mAdapter.data.addAll(model.d.user_dialog)
                    mAdapter.notifyDataSetChanged()

                    if (unreadTotalNum <= 0) {
                        EventBus.getDefault().post(MessageNumModel(-1))
                    }
                }
            }
            showEmpty()
            HnUiUtils.setRefreshMode(mAdapter, mPage, 20, mAdapter.data.size)
        } else if (mMessageBiz.Message_RemoveList == type) {
            try {
                val pos = response!!.toInt()
                if (pos >= mAdapter.data.size) return
                if (-1 == pos) {
                    mAdapter.data.clear()
                } else {
                    mAdapter.data.removeAt(pos)
                }
                mAdapter.notifyDataSetChanged()
                if (pos == 0) {
                    EventBus.getDefault().post(MsgStrangerDltModel())
                }
                showEmpty()
            } catch (e: java.lang.Exception) {
            }
        } else if (mMessageBiz.Message_One_Key_Read_Stranger == type) {
            try {
                mAdapter.run {
                    unreadTotalNum = 0
                    EventBus.getDefault().post(MessageNumModel(-1))

                    for (item in data) {
                        item.unread = 0
                    }
                    notifyDataSetChanged()
                }
            } catch (e: Exception) {}
        }
    }

    override fun requestFail(type: String?, code: Int, msg: String?) {
        if (isFinishing) return
        if (mMessageBiz.Message_List_Stranger == type) {
            mRefresh.refreshComplete()
            HnToastUtils.showCenterToast( msg)
            showEmpty()
            HnUiUtils.setRefreshMode(mAdapter, mPage, 20, mAdapter.data.size)
        } else {
            msg?.toast()
        }
    }

    private fun showEmpty() {
        setLoadViewState(if (mAdapter.data.size <= 0) HnLoadingLayout.Empty else HnLoadingLayout.Success, mLoadingLayout)
    }

    companion object {

        fun actionStart(activity: Activity) {
            activity.startActivity<HnStrangerMessageActivity>()
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        EventBus.getDefault().unregister(this)
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    @Synchronized
    fun receivePrivateEvent(event: MessageInfo?) {
        if (isFinishing || mAdapter.data.isEmpty()) return
        if (event != null) {
            if (HnConstants.EventBus.Send_Pri_Msg == event.type) {
                if (event != null) {
                    if (event.imMessage != null && "Y" != event.imMessage.is_stranger) {
                        return
                    }

                    var userId = event.imMessage.fromUser.user_id
                    if (HnUserControl.getInstance().isMe(userId)) {
                        userId = event.imMessage.toUser.user_id
                    }
                    var pos = -1
                    mAdapter.data.forEachIndexed { i, userDialogBean ->
                        if (mAdapter.data.get(i).getUser_id() == userId) {
                            pos = i
                            if (!HnUserControl.getInstance().isMe(userId)) {
                                if (HnAppManager.getInstance().currentActivity() != null && HnAppManager.getInstance().currentActivity() is HnChatActivity) {

                                } else {
                                    mAdapter.data.get(i).setUnread(mAdapter.data.get(i).getUnread() + 1)
                                }
                            }
                            mAdapter.data.get(i).setUpdate_time(event.time.toString() + "")
                            if (MessageType.AUDIO == event.imMessage.msgType) {
                                mAdapter.data.get(i).setContent("收到一条语音")
                            } else if (MessageType.GIFT == event.imMessage.msgType) {
                                mAdapter.data.get(i).setContent("收到一个礼物")
                            } else if (MessageType.IMAGE == event.imMessage.msgType) {
                                mAdapter.data.get(i).setContent("收到一张图片")
                            } else if (MessageType.VIDEO == event.imMessage.msgType) {
                                mAdapter.data.get(i).setContent("收到一个视频")
                            } else if (MessageType.VOICE_CALL == event.imMessage.msgType) {
                                mAdapter.data.get(i).setContent("[语音通话]")
                            } else {
                                mAdapter.data.get(i).setContent(event.content)
                            }
                            return@forEachIndexed
                        }
                    }
                    unreadTotalNum++
                    if (pos == -1) {
                        val bean = UserDialogBean()
                        bean.unread = if (HnUserControl.getInstance().isMe(userId)) 0 else 1
                        bean.user_id = userId
                        bean.user_avatar = if (HnUserControl.getInstance().isMe(event.imMessage.fromUser.user_id)) event.imMessage.toUser.user_avatar else event.imMessage.fromUser.user_avatar
                        bean.user_nickname = if (HnUserControl.getInstance().isMe(event.imMessage.fromUser.user_id)) event.imMessage.toUser.user_nickname else event.imMessage.fromUser.user_nickname
                        if (MessageType.AUDIO == event.imMessage.msgType) {
                            bean.content = "收到一条语音"
                        } else if (MessageType.GIFT == event.imMessage.msgType) {
                            bean.content = "收到一个礼物"
                        } else if (MessageType.IMAGE == event.imMessage.msgType) {
                            bean.content = "收到一张图片"
                        } else if (MessageType.VIDEO == event.imMessage.msgType) {
                            bean.content = "收到一个视频"
                        } else if (MessageType.VOICE_CALL == event.imMessage.msgType) {
                            bean.content = "[语音通话]"
                        } else {
                            bean.content = event.content
                        }
                        bean.update_time = event.time.toString() + ""
                        bean.setItemType(UserDialogBean.TYPE_NORMAL)
                        mAdapter.addData(0, bean)
//                        mAdapter.data.add(1, bean)
                    } else {
                        val model: UserDialogBean = mAdapter.data.get(pos)
                        mAdapter.removeAt(pos)
//                        mAdapter.data.removeAt(pos)
                        model.setItemType(UserDialogBean.TYPE_NORMAL)
//                        mAdapter.data.add(0, model)
                        mAdapter.addData(0, model)
                    }
//                    mAdapter.notifyDataSetChanged()
                    showEmpty()
                }
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    @Synchronized
    fun removeStrangerItem(model: HnSendMsgUpdataMsgListEvent?) {
        if (model == null) {
            return
        }
        try {
            mAdapter.data.forEachIndexed { index, it ->
                if (model.toUserId == it.user_id) {
                    mAdapter.data.removeAt(index)
                    mAdapter.notifyItemRemoved(index)
                    showEmpty()
                    return@forEachIndexed
                }
            }
        } catch (e: Exception) {
        }
    }

    override fun onClick(v: View?) {
        when (v?.id) {
            R.id.toolbar_subtitle -> {
                mMessageBiz.oneKeyReadStrangerMessage()
            }
        }
    }
}
