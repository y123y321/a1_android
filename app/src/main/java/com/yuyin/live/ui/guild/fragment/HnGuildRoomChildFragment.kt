package com.yuyin.live.ui.guild.fragment

import android.graphics.Typeface
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.chad.library.adapter.base.BaseQuickAdapter
import com.chad.library.adapter.base.viewholder.BaseViewHolder
import com.hn.library.base.BaseFragment
import com.hn.library.base.BaseRequestStateListener
import com.hn.library.loadstate.HnLoadingLayout
import com.hn.library.recycler.HnLinearLayoutManager
import com.reslibrarytwo.model.HnGuildRoomModel
import com.yuyin.live.R
import com.yuyin.live.biz.HnGuildBiz
import com.hn.library.ext.toast

/**
 * @Author: weijun
 * @Date: 2022/1/12 14:12
 * @Description:
 */
class HnGuildRoomChildFragment : BaseFragment(), BaseRequestStateListener {

    private lateinit var tvTihsiDollar: TextView
    private lateinit var tvLastDollar: TextView
    private lateinit var tvTihsiCattle: TextView
    private lateinit var tvLastCattle: TextView
    private lateinit var loadingLayout: HnLoadingLayout

    private val mBiz by lazy(LazyThreadSafetyMode.NONE) { HnGuildBiz().apply { setListener(this@HnGuildRoomChildFragment) } }
    private val ROOMiD by lazy { arguments?.getString("roomId") ?: "" }

    override fun getContentViewId(): Int = R.layout.fragment_guild_room_content

    private lateinit var rvRoom: RecyclerView
    private val mRoomAdapter by lazy(LazyThreadSafetyMode.NONE) {
        HnGuildRoomRewardAdapter().apply {

        }
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        view.apply {
            rvRoom = findViewById(R.id.rvRoom)
            tvTihsiDollar = findViewById(R.id.tvTihsiDollar)
            tvLastDollar = findViewById(R.id.tvLastDollar)
            tvTihsiCattle = findViewById(R.id.tvTihsiCattle)
            tvLastCattle = findViewById(R.id.tvLastCattle)
            loadingLayout = findViewById(R.id.loadingLayout)
        }
        loadingLayout.setLoadViewState(HnLoadingLayout.Loading, loadingLayout)
        tvTihsiDollar.typeface = Typeface.createFromAsset(mActivity.assets, "fonts/DIN_Alternate_Bold.ttf")
        tvLastDollar.typeface = Typeface.createFromAsset(mActivity.assets, "fonts/DIN_Alternate_Bold.ttf")
        tvTihsiCattle.typeface = Typeface.createFromAsset(mActivity.assets, "fonts/DIN_Alternate_Bold.ttf")
        tvLastCattle.typeface = Typeface.createFromAsset(mActivity.assets, "fonts/DIN_Alternate_Bold.ttf")

        initRvRoom()
        getData()
    }

    private fun getData() {
        mBiz.getStatInfo(ROOMiD)
    }

    private fun initRvRoom() {
        rvRoom.apply {
            isNestedScrollingEnabled = false
            setHasFixedSize(true)
            layoutManager = object : HnLinearLayoutManager(mActivity) {
                override fun canScrollHorizontally(): Boolean = false
                override fun canScrollVertically(): Boolean = false
            }.apply {
                isSmoothScrollbarEnabled = true
                isAutoMeasureEnabled = true
            }
            adapter = mRoomAdapter
        }
    }

    override fun initView(inflater: LayoutInflater?, container: ViewGroup?, savedInstanceState: Bundle?) {}
    override fun initData() {}
    override fun requesting() {}

    override fun requestSuccess(type: String?, response: String?, obj: Any?) {
        if (mActivity == null || mActivity.isFinishing) {
            return
        }
        if (mBiz.GuildREWARD == type) {
            (obj as? HnGuildRoomModel)?.d?.apply {
                tvTihsiDollar.text = "$room_week_coin"
                tvLastDollar.text = "$room_last_week_coin"
//                tvTihsiCattle.text = "$cattle_week_coin"
//                tvLastCattle.text = "$cattle_last_week_coin"

                if (room_days_coin_list != null && room_days_coin_list.isNotEmpty()) {
                    mRoomAdapter.addData(room_days_coin_list)
                }
                if (mRoomAdapter.data.isEmpty()) {
                    loadingLayout.setLoadViewState(HnLoadingLayout.Empty, loadingLayout)
                } else {
                    loadingLayout.setLoadViewState(HnLoadingLayout.Success, loadingLayout)
                }
            }
        }
    }

    override fun requestFail(type: String?, code: Int, msg: String?) {
        if (mActivity == null || mActivity.isFinishing) {
            return
        }
        loadingLayout.setLoadViewState(HnLoadingLayout.Empty, loadingLayout)
        msg?.toast()
    }
}

class HnGuildRoomRewardAdapter : BaseQuickAdapter<HnGuildRoomModel.DBean.RoomDaysCoinListBean, BaseViewHolder>(R.layout.adapter_guild_room_reward) {
    override fun convert(holder: BaseViewHolder, item: HnGuildRoomModel.DBean.RoomDaysCoinListBean) {
        holder.apply {
            item.apply {
                setText(R.id.tvKey, stat_date)
                setText(R.id.tvValue, stat_coin)
            }
        }
    }
}