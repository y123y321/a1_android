package com.yuyin.live.ui.fansgroup.fragment

import android.os.Bundle
import android.text.TextUtils
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.RelativeLayout
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.hn.library.base.BaseRequestStateListener
import com.hn.library.control.HnUserControl
import com.hn.library.loadstate.HnLoadingLayout
import com.hn.library.recycler.HnLinearLayoutManager
import com.hn.library.refresh.PtrClassicFrameLayout
import com.hn.library.refresh.PtrDefaultHandler
import com.hn.library.refresh.PtrFrameLayout
import com.hn.library.utils.HnToastUtils
import com.hn.library.utils.HnUiUtils
import com.hn.library.view.CustomLoadMoreView
import com.reslibrarytwo.model.HnFansGroupInfoModel
import com.reslibrarytwo.model.HnFansGroupStateModel
import com.yuyin.live.R
import com.yuyin.live.ui.userhome.activity.HnUserHomeActivity
import com.yuyin.live.base.fragment.BaseScollFragment
import com.yuyin.live.biz.HnFansGroupBiz
import com.hn.library.ext.*
import com.yuyin.live.ui.fansgroup.adapter.HnMyFansGroupAdapter
import com.yuyin.live.ui.fansgroup.dialog.HnFansGroupCreateDialog

/**
 * @Author: weijun
 * @Date: 2021/5/24 16:05
 * @Description:我创建的粉丝团
 */
class HnCreateFansGroupFragment: BaseScollFragment(),BaseRequestStateListener {

//    private lateinit var ivMyHeader:FrescoImageView
    private lateinit var tvSettingName:TextView
//    private lateinit var tvMyFansName:TextView
    private lateinit var tvFansNum:TextView
    private lateinit var tvNoFansGroup:TextView
    private lateinit var ivOpenOrClose:ImageView
    private lateinit var mRefresh: PtrClassicFrameLayout
    private lateinit var rvFansList: RecyclerView
    private lateinit var mHnLoadingLayout: HnLoadingLayout
    private lateinit var mEmptyLayout:View

    private val mFansBiz by lazy { HnFansGroupBiz(mActivity).apply { setListener(this@HnCreateFansGroupFragment) } }
    private var mPage = 1
    private var hasFansGroup = true

    private val mAdapter by lazy {
        HnMyFansGroupAdapter().apply {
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

    override fun getContentViewId(): Int = R.layout.fragment_creat_fans_group
    override fun getScrollableView(): View? = mRefresh

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
//        ivMyHeader = view.findViewById(R.id.ivMyHeader)
        tvSettingName = view.findViewById(R.id.tvSettingName)
//        tvMyFansName = view.findViewById(R.id.tvMyFansName)
        tvFansNum = view.findViewById(R.id.tvFansNum)
        ivOpenOrClose = view.findViewById(R.id.ivOpenOrClose)
        mRefresh = view.findViewById(R.id.mRefresh)
        rvFansList = view.findViewById(R.id.rvFansList)
        tvNoFansGroup = view.findViewById(R.id.tvNoFansGroup)
        mHnLoadingLayout = view.findViewById(R.id.loading)
        mHnLoadingLayout.status = HnLoadingLayout.Loading
        val rlHead:RelativeLayout = view.findViewById(R.id.rlHead)
        val rlFoot:RelativeLayout = view.findViewById(R.id.rlFoot)
        val llMiddle:LinearLayout = view.findViewById(R.id.llMiddle)

        tvNoFansGroup.visible(!HnUserControl.getInstance().haveFansGroup())
        rlHead.visible(HnUserControl.getInstance().haveFansGroup())
        rlFoot.visible(HnUserControl.getInstance().haveFansGroup())
        llMiddle.visible(HnUserControl.getInstance().haveFansGroup())

        mRefresh.apply {
            mode = PtrFrameLayout.Mode.REFRESH
            setPtrHandler(object : PtrDefaultHandler() {
                override fun onRefreshBegin(frame: PtrFrameLayout?) {
                    mPage = 1
                    getData()
                }
            })
        }

        rvFansList.apply {
            layoutManager =
                HnLinearLayoutManager(context)
            adapter = mAdapter
        }

//        ivMyHeader.setControllerDefStatic(HnUserControl.getInstance().userAvatar)
        tvSettingName.text = "点击输出粉丝团名称"
        tvSettingName.setTextColor(ContextCompat.getColor(mActivity, R.color.comm_text_color_black_s))
//        tvMyFansName.text = HnUserControl.getInstance().userName

        initEmptyView()
        initEvent()
        getData()
    }

    private fun initEmptyView() {
        mEmptyLayout = LayoutInflater.from(mActivity).inflate(R.layout.empty_data_layout, rvFansList.parent as ViewGroup, false)
        val mLoadLayout: HnLoadingLayout = mEmptyLayout.findViewById(R.id.mLoading)
        mLoadLayout.setEmptyText("这片荒土什么也没有~")
        mLoadLayout.status = HnLoadingLayout.Empty
    }

    private fun initEvent() {
        tvSettingName.onClick {
            HnFansGroupCreateDialog
                    .newInstance()
                    .setOnFansNameSetListener {
                        tvSettingName.text = it
                        tvSettingName.setTextColor(ContextCompat.getColor(mActivity, R.color.comm_text_color_black_hs))
                        hasFansGroup = true
                        getData()
                    }.show(childFragmentManager, "")
/*            hasFansGroup.no {
                HnFansGroupCreateDialog
                        .newInstance()
                        .setOnFansNameSetListener {
                            tvSettingName.text = it
                            tvSettingName.setTextColor(ContextCompat.getColor(mActivity, R.color.comm_text_color_black_hs))
                            hasFansGroup = true
                            getData()
                        }
                        .show(childFragmentManager, "")
            }*/
        }
        ivOpenOrClose.onClick {
            mFansBiz.openOrCloseFansGroup(HnUserControl.getInstance().userId)
        }
    }

    override fun initView(inflater: LayoutInflater?, container: ViewGroup?, savedInstanceState: Bundle?) {}
    override fun fetchData() {}
    override fun refreshComplete() {}
    override fun requesting() {}

    override fun pullToRefresh() {
        getData()
    }

    private fun getData() {
        mFansBiz.getFansGroupInfo(HnUserControl.getInstance().userId, mPage, false, 20)
    }

    override fun requestSuccess(type: String?, response: String?, obj: Any?) {
        (mActivity == null || mActivity.isFinishing).no {
            when (type){
                mFansBiz.FansGroupInfo -> {
                    mRefresh.refreshComplete()
                    (obj as HnFansGroupInfoModel?)?.d?.apply {
                        (group_info.can_edit_name == "Y").yes {
                            hasFansGroup = false
                            tvSettingName.text = "设置粉丝团名称"
                        }.otherwise {
                            hasFansGroup = true
                            group_info?.apply { tvSettingName.text = group_name }
                        }
                        (group_info != null).yes {
                            group_info.apply {
                                tvFansNum.text = "粉丝列表（${fans_total_number}人）"
//                                ivMyHeader.setControllerDefStatic(user_avatar)
                                //tvMyFansName.text = user_nickname
                                ivOpenOrClose.isSelected = "N" != fans_group_show
                            }
                        }
                        mAdapter.apply {
                            (mPage == 1).yes {
                                setList(list)
                            }.otherwise {
                                addData(list)
                            }
                            HnUiUtils.setRefreshMode(mAdapter, mPage, 20, data.size)
                        }
                    }
                    HnUiUtils.showEmptyView(mHnLoadingLayout, mAdapter.data.size, mAdapter, mEmptyLayout)
                }
                mFansBiz.FansGroupRankHide -> {
                    obj?.let {
                        (it as HnFansGroupStateModel).d?.apply {
                            ivOpenOrClose.isSelected = "N" != flg
                        }
                    }

                }
                else -> {}
            }
        }
    }

    override fun requestFail(type: String?, code: Int, msg: String?) {
        (mActivity == null || mActivity.isFinishing).no {
            mRefresh.refreshComplete()
            (TextUtils.isEmpty(msg)).no { HnToastUtils.showBottomToast(msg) }
            HnUiUtils.showEmptyView(mHnLoadingLayout, mAdapter.data.size, mAdapter, mEmptyLayout)
        }
    }
}