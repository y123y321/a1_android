package com.yuyin.live.ui.guild.fragment

import android.os.Bundle
import android.text.TextUtils
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.chad.library.adapter.base.BaseQuickAdapter
import com.chad.library.adapter.base.viewholder.BaseViewHolder
import com.hn.library.base.BaseFragment
import com.hn.library.base.BaseRequestStateListener
import com.hn.library.control.HnUserControl
import com.hn.library.fresco.FrescoImageView
import com.hn.library.fresco.setControllerDefStatic
import com.hn.library.fresco.setControllerDefUrl
import com.hn.library.livedatabus.BusConstant
import com.hn.library.livedatabus.LiveDataBus
import com.hn.library.recycler.HnLinearLayoutManager
import com.reslibrarytwo.model.HnGuildDetailModel
import com.yuyin.live.R
import com.yuyin.live.ui.guild.activity.HnGuildActivity
import com.yuyin.live.ui.guild.activity.HnGuildMemberActivity
import com.yuyin.live.ui.guild.activity.HnGuildRoomRewardActivity
import com.yuyin.live.biz.HnGuildBiz
import com.hn.library.ext.onClick
import com.hn.library.ext.toast
import com.yuyin.live.room.activity.HnRoomEnterActivity

/**
 * @Author: weijun
 * @Date: 2022/1/12 14:12
 * @Description:
 */
class HnGuildChildFragment : BaseFragment(), BaseRequestStateListener {

    override fun getContentViewId(): Int = R.layout.fragment_guild_content

    private lateinit var rvHeader: RecyclerView
    private val mHeaderAdapter by lazy(LazyThreadSafetyMode.NONE) {
        HnGuildHeaderAdapter().apply {
            setOnItemClickListener { adapter, view, position ->
                if (status) {
                    mActivity?.let { act -> HnGuildMemberActivity.start(act) }
                }
//                takeIf { position < 0 || position > data.size }?.run { return@setOnItemClickListener }
//                mActivity?.let { act -> HnUserHomeActivity.luncher(act, data[position].user_id) }
            }
        }
    }
    private lateinit var rvRoom: RecyclerView
    private val mRoomAdapter by lazy(LazyThreadSafetyMode.NONE) {
        HnGuildRoomAdapter().apply {
            setOnItemClickListener { adapter, view, position ->
                takeIf { position < 0 || position > data.size }?.run { return@setOnItemClickListener }
                if (mStatus) {
                    HnGuildRoomRewardActivity.start(mActivity, data[position].room_id, data[position].room_name, data[position].room_number, data[position].room_cover)
                } else {
                    HnRoomEnterActivity.luncher(mActivity, data[position].room_id, "Y" == data[position].room_auth_flg, "", "")
                }
            }
        }
    }
    private val mBiz by lazy(LazyThreadSafetyMode.NONE) { HnGuildBiz().apply { setListener(this@HnGuildChildFragment) } }

    private lateinit var tvGuildtitle: TextView

    private val mRoomId by lazy { arguments?.getString("roomId") ?: "" }
    private var mStatus = false

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        view.apply {
            rvHeader = findViewById(R.id.rvHeader)
            rvRoom = findViewById(R.id.rvRoom)
            tvGuildtitle = findViewById(R.id.tvGuildtitle)
        }
        initObservable()
        initRvHeader()
        initRvRoom()
        getData()
    }

    private fun initObservable() {
        LiveDataBus.with<String>(BusConstant.Setting.GUILD_EXIT).observeStick(this, {
            if ("0" == it) {
                mActivity?.finish()
            }
        })
        LiveDataBus.with<String>(BusConstant.Setting.GUILD_REFRESH).observeStick(this, {
            if ("0" == it) {
                getData()
            }
        })
    }

    private fun getData() {
        if (TextUtils.isEmpty(mRoomId)) {
            HnUserControl.getInstance().userInfo?.let {
                mBiz.getGuildDetail(it.user_organization_id)
            }

            //mBiz.getGuildDetail(HnUserControl.getInstance().userInfo.user_organization_id)

//            if (HnUserControl.getInstance().isUserHaveOrganization
//                    && HnUserControl.getInstance().userInfo != null
//                    && !TextUtils.isEmpty(HnUserControl.getInstance().userInfo.user_organization_id)
//                    && "0" != HnUserControl.getInstance().userInfo.user_organization_id) {
//                mBiz.getGuildDetail(HnUserControl.getInstance().userInfo.user_organization_id)
//            } else {
//                mActivity?.finish()
//            }

        } else {
            mBiz.getGuildDetail(mRoomId)
        }
    }

    private fun initRvRoom() {
        rvRoom.apply {
            layoutManager = object : HnLinearLayoutManager(mActivity) {
                override fun canScrollHorizontally(): Boolean = false
            }
            adapter = mRoomAdapter
        }
    }

    private fun initRvHeader() {
        rvHeader.apply {
            layoutManager = object : HnLinearLayoutManager(mActivity, LinearLayoutManager.HORIZONTAL, false) {
                override fun canScrollVertically(): Boolean = false
                override fun canScrollHorizontally(): Boolean = false
            }
            adapter = mHeaderAdapter
        }
    }

    override fun initView(inflater: LayoutInflater?, container: ViewGroup?, savedInstanceState: Bundle?) {}
    override fun initData() {}
    override fun requesting() {}

    override fun requestSuccess(type: String?, response: String?, obj: Any?) {
        if (mActivity == null || mActivity.isFinishing) {
            return
        }
        when (type) {
            mBiz.GuildDetail -> {
                (obj as? HnGuildDetailModel)?.d?.apply {
                    mStatus = HnUserControl.getInstance().isMe(organization_user_id)
                    if (mActivity != null) {
                        (mActivity as HnGuildActivity).updateGuildInfo(this)
                    }

                    try {
                        if (organization_user_list != null && organization_user_list.isNotEmpty()) {
                            if (organization_user_list.size > 6) {
                                mHeaderAdapter.setList(organization_user_list.subList(0, 6))
                            } else {
                                mHeaderAdapter.setList(organization_user_list)
                            }
                        }
                    } catch (e: Exception) {

                    }
                    if (organization_room_list != null && organization_room_list.isNotEmpty()) {
                        mRoomAdapter.setList(organization_room_list)
                    }
                    if (organization_user_list != null) {
                        if (apply_for_status == "joined") {
                            try {
                                HnUserControl.getInstance().userInfo.user_organization_id = organization_id
                            } catch (e: Exception) {

                            }
                            status = true
                            tvGuildtitle.text = "公会成员（${organization_user_list.size}）"
                            tvGuildtitle.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.icon_arrow_end_gray, 0)
                            tvGuildtitle.onClick { mActivity?.let { act -> HnGuildMemberActivity.start(act) } }
                        } else {
                            status = false
                            tvGuildtitle.text = "公会成员"
                            tvGuildtitle.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0)
                            tvGuildtitle.setOnClickListener(null)
                        }
                    }

                }
            }
        }
    }

    private var status = false

    override fun requestFail(type: String?, code: Int, msg: String?) {
        if (mActivity == null || mActivity.isFinishing) {
            return
        }
        msg?.toast()
    }
}

class HnGuildHeaderAdapter : BaseQuickAdapter<HnGuildDetailModel.DBean.OrganizationUserListBean, BaseViewHolder>(R.layout.adapter_guild_header) {
    override fun convert(holder: BaseViewHolder, item: HnGuildDetailModel.DBean.OrganizationUserListBean) {
        holder.apply {
            item.apply {
                getView<FrescoImageView>(R.id.mIvHead).setControllerDefUrl(user_avatar)
            }
        }
    }
}

class HnGuildRoomAdapter : BaseQuickAdapter<HnGuildDetailModel.DBean.OrganizationRoomListBean, BaseViewHolder>(R.layout.adapter_guild_room) {
    override fun convert(holder: BaseViewHolder, item: HnGuildDetailModel.DBean.OrganizationRoomListBean) {
        holder.apply {
            item.apply {
                getView<FrescoImageView>(R.id.mIvHead).setControllerDefUrl(room_cover)
                setText(R.id.tvname, room_name)
                setText(R.id.tvId, "ID:$room_number")
                setGone(R.id.mRlSuo, "Y" != room_auth_flg)
            }
        }
    }
}