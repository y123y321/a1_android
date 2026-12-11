package com.yuyin.live.ui.fansgroup.fragment

import com.hn.library.utils.HnColorfulNicknameUtil

import android.graphics.Typeface
import android.os.Bundle
import android.text.TextUtils
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.RelativeLayout
import android.widget.TextView
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.hn.library.base.BaseRequestStateListener
import com.hn.library.base.HnViewPagerBaseFragment
import com.hn.library.fresco.*
import com.hn.library.recycler.HnLinearLayoutManager
import com.hn.library.refresh.PtrClassicFrameLayout
import com.hn.library.refresh.PtrDefaultHandler
import com.hn.library.refresh.PtrFrameLayout
import com.hn.library.utils.HnLevelUtil
import com.hn.library.utils.HnLogUtils
import com.hn.library.utils.HnToastUtils
import com.hn.library.utils.HnUiUtils
import com.hn.library.view.CustomLoadMoreView
import com.reslibrarytwo.model.HnFansGroupRankModel
import com.yuyin.live.R
import com.yuyin.live.ui.userhome.activity.HnUserHomeActivity
import com.yuyin.live.biz.HnFansGroupBiz
import com.hn.library.ext.*
import com.yuyin.live.ui.fansgroup.HnFansGroupRankActivity
import com.yuyin.live.ui.fansgroup.adapter.HnFansGroupRoomRankChildAdapter

/**
 * @Author: weijun
 * @Date: 2021/5/25 17:27
 * @Description:
 */
class HnFansGroupRankChildFragment : HnViewPagerBaseFragment(),BaseRequestStateListener {

    private val mFansBiz by lazy { HnFansGroupBiz(mActivity).apply { setListener(this@HnFansGroupRankChildFragment) } }
    private var mPage = 1
    private val mUserId by lazy { arguments?.getString(USER_ID) ?: let { "0" } }
    private val mAdapter by lazy {
        HnFansGroupRoomRankChildAdapter().apply {
            setOnItemClickListener { _, _, position ->
                (mActivity == null || position >= data.size).no {
                    HnUserHomeActivity.luncher(mActivity, data[position].user_id)
                }
            }
            loadMoreModule.apply {
                loadMoreView = CustomLoadMoreView()
                preLoadNumber = 6
                setOnLoadMoreListener {
                    mPage += 1
                    getData()
                }
            }
        }
    }
    private lateinit var mRefresh: PtrClassicFrameLayout
    private lateinit var rvFansList: RecyclerView
    private lateinit var tvFansGroupHide:TextView
    private var mHeaderView : View ?= null

    override fun getContentViewId(): Int = R.layout.fragment_fans_group_rank

    override fun initView(inflater: LayoutInflater?, container: ViewGroup?, savedInstanceState: Bundle?) {}
    override fun fetchData() {}

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        mRefresh = view.findViewById(R.id.mRefresh)
        rvFansList = view.findViewById(R.id.rvFansList)
        tvFansGroupHide = view.findViewById(R.id.tvFansGroupHide)

        initRefresh()
        initHeaderView()
        initRv()
        getData()
    }

    private fun initRv() {
        rvFansList.apply {
            layoutManager = HnLinearLayoutManager(
                context,
                LinearLayoutManager.VERTICAL,
                false
            )
            adapter = mAdapter.apply { mHeaderView?.let { addHeaderView(it) } }
        }
    }

    private fun initRefresh() {
        mRefresh.apply {
            mode = PtrFrameLayout.Mode.REFRESH
            setPtrHandler(object : PtrDefaultHandler (){

                override fun onRefreshBegin(frame: PtrFrameLayout?) {
                    mPage = 1
                    getData()
                }
            })
        }
    }

    fun getData(){
        mFansBiz.getFansGroupRankList(mUserId, HnFansGroupBiz.FANS_GROUP_RANK_ALL, mPage)
    }

    companion object{
        const val USER_ID = "user_id"
        fun getInstance(userId: String) = HnFansGroupRankChildFragment().apply { arguments = Bundle().apply { putString(USER_ID, userId) } }
    }

    override fun requesting() {}

    override fun requestSuccess(type: String?, response: String?, obj: Any?) {
        (mActivity == null || mActivity.isFinishing).no{
            when (type){
                mFansBiz.FansGroupRank -> {
                    mRefresh.refreshComplete()
                    (obj as HnFansGroupRankModel?)?.d?.apply {
                        HnLogUtils.e("","粉丝团排行 --- 返回结果：${list.size}")
                        tvFansGroupHide.visible("Y" != fans_group_show)
                        mRefresh.visible("Y" == fans_group_show)
                        (list.size > 3).yes {
                            llEmptyView?.visible(false)
                            loadHeaderData(list.subList(0, 3), group_name)
                            (mPage == 1).yes {
                                mAdapter.setList(list.subList(3, list.size))
                            }.otherwise {
                                mAdapter.addData(list)
                            }
                        }.otherwise {
                            llEmptyView?.visible(list.size <= 0)
                            loadHeaderData(list, group_name)
                        }
                        HnLogUtils.e("","粉丝团排行 --- mPage：${mPage}")
                        (mPage == 1).yes {
                            HnUiUtils.setRefreshMode(mAdapter, mPage, 17, mAdapter.data.size)
                        }.otherwise {
                            HnUiUtils.setRefreshMode(mAdapter, mPage, 20, mAdapter.data.size)
                        }
                        HnLogUtils.e("","粉丝团排行 --- mAdapter.size：${mAdapter.data.size}")
                        (mActivity as HnFansGroupRankActivity).updateMineData(this)
                    }
                }
                else -> {

                }
            }
        }
    }

    override fun requestFail(type: String?, code: Int, msg: String?) {
        (mActivity == null || mActivity.isFinishing).no{
            mRefresh.refreshComplete()
            if (mFansBiz.FansGroupRank == type) {
                (mActivity as HnFansGroupRankActivity).hideEyes()
            }
            TextUtils.isEmpty(msg).no {
                HnToastUtils.showBottomToast(msg)
            }
        }
    }

    private fun loadHeaderData(list: MutableList<HnFansGroupRankModel.DBean.ListBean>, group_name: String) {
        mActivity?.let { act ->
            when {
                list.size <= 0 -> {
                    ivHead1?.let {
                        it.setControllerDefRes( R.drawable.icon_fans_group_rank_no_1)
                    }
                    tvName1?.text = "虚位以待"
                    tvHeart1?.text = "-"
                    rlFans1?.visible(false)

                    ivHead2?.let {
                        it.setControllerDefRes( R.drawable.icon_fans_group_rank_no_2)
                    }
                    tvName2?.text = "虚位以待"
                    tvHeart2?.text = "-"
                    rlFans2?.visible(false)

                    ivHead3?.let {
                        it.setControllerDefRes( R.drawable.icon_fans_group_rank_no_3)
                    }
                    tvName3?.text = "虚位以待"
                    tvHeart3?.text = "-"
                    rlFans3?.visible(false)
                }
                list.size == 1 -> {
                    ivHead1?.let {
                        it.setControllerDefUrlNoPlace(list[0].user_avatar)
                        it.onClick {
                            HnUserHomeActivity.luncher(act,list[0].user_id)
                        }
                    }
                    tvName1?.text = HnColorfulNicknameUtil.buildNickname(list[0].user_nickname, list[0].user_colorful_nickname)
                    tvHeart1?.text = list[0].fans_value
                    tvFansName1?.text = group_name
                    rlFans1?.let {
                        HnLevelUtil.setFansGroupBg(it, tvFansLevel1,list[0].user_group_level)
                    }
                    tvFansLevel1?.text = "${list[0].user_group_level}"

                    ivHead2?.let {
                        it.setControllerDefRes( R.drawable.icon_fans_group_rank_no_2)
                    }
                    tvName2?.text = "虚位以待"
                    tvHeart2?.text = "-"
                    rlFans2?.visible(false)

                    ivHead3?.let {
                        it.setControllerDefRes( R.drawable.icon_fans_group_rank_no_3)
                    }
                    tvName3?.text = "虚位以待"
                    tvHeart3?.text = "-"
                    rlFans3?.visible(false)
                }
                list.size == 2 -> {
                    ivHead1?.let {
                        it.setControllerDefUrlNoPlace(list[0].user_avatar)
                        it.onClick {
                            HnUserHomeActivity.luncher(act,list[0].user_id)
                        }
                    }
                    tvName1?.text = HnColorfulNicknameUtil.buildNickname(list[0].user_nickname, list[0].user_colorful_nickname)
                    tvHeart1?.text = list[0].fans_value
                    tvFansName1?.text = group_name
                    rlFans1?.let {
                        HnLevelUtil.setFansGroupBg(it,tvFansLevel1, list[0].user_group_level)
                    }
                    tvFansLevel1?.text = "${list[0].user_group_level}"

                    ivHead2?.let {
                        it.setControllerDefUrlNoPlace(list[1].user_avatar)
                        it.onClick {
                            HnUserHomeActivity.luncher(act,list[1].user_id)
                        }
                    }
                    tvName2?.text = HnColorfulNicknameUtil.buildNickname(list[1].user_nickname, list[1].user_colorful_nickname)
                    tvHeart2?.text = list[1].fans_value
                    tvFansName2?.text = group_name
                    rlFans2?.let {
                        HnLevelUtil.setFansGroupBg(it, tvFansLevel2,list[1].user_group_level)
                    }
                    tvFansLevel2?.text = "${list[1].user_group_level}"

                    ivHead3?.let {
                        it.setControllerDefRes(R.drawable.icon_fans_group_rank_no_3)
                    }
                    tvName3?.text = "虚位以待"
                    tvHeart3?.text = "-"
                    rlFans3?.visible(false)
                }
                list.size == 3 -> {
                    ivHead1?.let {
                        it.setControllerDefUrlNoPlace( list[0].user_avatar)
                        it.onClick {
                            HnUserHomeActivity.luncher(act,list[0].user_id)
                        }
                    }
                    tvName1?.text = HnColorfulNicknameUtil.buildNickname(list[0].user_nickname, list[0].user_colorful_nickname)
                    tvHeart1?.text = list[0].fans_value
                    tvFansName1?.text = group_name
                    rlFans1?.let {
                        HnLevelUtil.setFansGroupBg(it,tvFansLevel1, list[0].user_group_level)
                    }
                    tvFansLevel1?.text = "${list[0].user_group_level}"

                    ivHead2?.let {
                        it.setControllerDefUrlNoPlace(list[1].user_avatar)
                        it.onClick {
                            HnUserHomeActivity.luncher(act,list[1].user_id)
                        }
                    }
                    tvName2?.text = HnColorfulNicknameUtil.buildNickname(list[1].user_nickname, list[1].user_colorful_nickname)
                    tvHeart2?.text = list[1].fans_value
                    tvFansName2?.text = group_name
                    rlFans2?.let {
                        HnLevelUtil.setFansGroupBg(it,tvFansLevel2, list[1].user_group_level)
                    }
                    tvFansLevel2?.text = "${list[1].user_group_level}"

                    ivHead3?.let {
                        it.setControllerDefUrlNoPlace( list[2].user_avatar)
                        it.onClick {
                            HnUserHomeActivity.luncher(act,list[2].user_id)
                        }
                    }
                    tvName3?.text = HnColorfulNicknameUtil.buildNickname(list[2].user_nickname, list[2].user_colorful_nickname)
                    tvHeart3?.text = list[2].fans_value
                    tvFansName3?.text = group_name
                    rlFans3?.let {
                        HnLevelUtil.setFansGroupBg(it,tvFansLevel3, list[2].user_group_level)
                    }
                    tvFansLevel3?.text = "${list[2].user_group_level}"
                }
                else -> {
                    llEmptyView?.visible(false)
                }
            }
        }
    }

    private fun initHeaderView() {
        mHeaderView = LayoutInflater.from(mActivity).inflate(R.layout.adapter_fans_group_header_3_item, null).let {
            rlRank1 = it.findViewById(R.id.rlRank1)
            ivHead1 = it.findViewById(R.id.ivHead1)
            tvName1 = it.findViewById(R.id.tvName1)
            tvHeart1 = it.findViewById(R.id.tvHeart1)
            rlFans1 = it.findViewById(R.id.rlFans1)
            tvFansName1 = it.findViewById(R.id.tvFansName1)
            tvFansLevel1 = it.findViewById(R.id.tvFansLevel1)

            rlRank2 = it.findViewById(R.id.rlRank2)
            ivHead2 = it.findViewById(R.id.ivHead2)
            tvName2 = it.findViewById(R.id.tvName2)
            tvHeart2 = it.findViewById(R.id.tvHeart2)
            rlFans2 = it.findViewById(R.id.rlFans2)
            tvFansName2 = it.findViewById(R.id.tvFansName2)
            tvFansLevel2 = it.findViewById(R.id.tvFansLevel2)

            rlRank3 = it.findViewById(R.id.rlRank3)
            ivHead3 = it.findViewById(R.id.ivHead3)
            tvName3 = it.findViewById(R.id.tvName3)
            tvHeart3 = it.findViewById(R.id.tvHeart3)
            rlFans3 = it.findViewById(R.id.rlFans3)
            tvFansName3 = it.findViewById(R.id.tvFansName3)
            tvFansLevel3 = it.findViewById(R.id.tvFansLevel3)

            llEmptyView = it.findViewById(R.id.llEmptyView)

            tvFansLevel1?.typeface = Typeface.createFromAsset(mActivity.assets, "fonts/DIN_Alternate_Bold.ttf")
            tvFansLevel2?.typeface = Typeface.createFromAsset(mActivity.assets, "fonts/DIN_Alternate_Bold.ttf")
            tvFansLevel3?.typeface = Typeface.createFromAsset(mActivity.assets, "fonts/DIN_Alternate_Bold.ttf")
            it
        }
    }

    private var rlRank1:RelativeLayout ?= null
    private var ivHead1:FrescoImageView ?= null
    private var tvName1:TextView ?= null
    private var tvHeart1:TextView ?= null
    private var tvFansName1:TextView ?= null
    private var tvFansLevel1:TextView ?= null
    private var rlFans1:RelativeLayout ?= null

    private var rlRank2:RelativeLayout ?= null
    private var ivHead2:FrescoImageView ?= null
    private var tvName2:TextView ?= null
    private var tvHeart2:TextView ?= null
    private var tvFansName2:TextView ?= null
    private var tvFansLevel2:TextView ?= null
    private var rlFans2:RelativeLayout ?= null

    private var rlRank3:RelativeLayout ?= null
    private var ivHead3:FrescoImageView ?= null
    private var tvName3:TextView ?= null
    private var tvHeart3:TextView ?= null
    private var tvFansName3:TextView ?= null
    private var tvFansLevel3:TextView ?= null
    private var rlFans3:RelativeLayout ?= null

    private var llEmptyView:LinearLayout ?= null
}