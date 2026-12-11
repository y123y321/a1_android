package com.yuyin.live.ui.mall.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import androidx.recyclerview.widget.SimpleItemAnimator
import com.hn.library.base.BaseRequestStateListener
import com.hn.library.base.HnViewPagerBaseFragment
import com.hn.library.control.HnUserControl
import com.hn.library.loadstate.HnLoadingLayout
import com.hn.library.recycler.HnLinearLayoutManager
import com.hn.library.refresh.PtrClassicFrameLayout
import com.hn.library.refresh.PtrDefaultHandler
import com.hn.library.refresh.PtrFrameLayout
import com.hn.library.utils.HnUiUtils
import com.hn.library.view.CustomLoadMoreView
import com.reslibrarytwo.bean.HnColorfulNicknameBean
import com.reslibrarytwo.model.HnMallListModel
import com.yuyin.live.R
import com.yuyin.live.biz.HnMallBiz
import com.hn.library.ext.toast
import com.yuyin.live.ui.mall.adapter.HnMyDressUpWearAdapter
import com.yuyin.live.ui.mall.dialog.HnIntimacyAccelerationUseDialog
import com.yuyin.live.ui.mall.dialog.HnRoomHotCardUseDialog

/**
 * @Author: weijun
 * @Date: 2021/9/9 15:07
 * @Description:头饰
 */
class HnMyDressUpWearFragment:HnViewPagerBaseFragment(),BaseRequestStateListener {

    private lateinit var mLoadLayout:HnLoadingLayout
    private lateinit var mRefresh: PtrClassicFrameLayout
    private lateinit var recyclerView: RecyclerView

    private val mType by lazy { arguments?.getString("type", "") ?: "" }
    private var mPage = 1
    private var mPendingColorfulNickname: HnColorfulNicknameBean? = null
    private val mBiz by lazy { HnMallBiz(mActivity).apply { setListener(this@HnMyDressUpWearFragment) } }
    private val mAdapter by lazy {
        HnMyDressUpWearAdapter(mType).apply {
            loadMoreModule.apply {
                loadMoreView = CustomLoadMoreView()
                preLoadNumber = 6
                setOnLoadMoreListener {
                    mPage += 1
                    getData()
                }
            }
            setUseListener {
                if (useage_id == it.ornament_id || "Y" == it.expire_flg || mActivity == null || mActivity.isFinishing) return@setUseListener
                if (mType == HnPersonalityTireFragment.PersonalityRoomHot) {
                    HnRoomHotCardUseDialog.getInstance(it.user_ornament_id)
                        .setOnUseSuccessListener {
                            mPage = 1
                            getData()
                        }
                        .show(childFragmentManager)
                    return@setUseListener
                }
                if (mType == HnPersonalityTireFragment.PersonalityUserIntimacy) {
                    HnIntimacyAccelerationUseDialog.getInstance(it.user_ornament_id)
                        .setOnUseSuccessListener {
                            mPage = 1
                            getData()
                        }
                        .show(childFragmentManager)
                    return@setUseListener
                }
                mActivity.showDoing("",null)
                when(mType){
                    HnPersonalityTireFragment.PersonalityFrame -> mBiz.editUserAvatarFrame(it.ornament_id)
                    HnPersonalityTireFragment.PersonalitySoundWave -> mBiz.editUserSoundWave(it.ornament_id)
                    HnPersonalityTireFragment.PersonalityHeadTitle -> mBiz.editUserHeadTitle(it.ornament_id)
                    HnPersonalityTireFragment.PersonalityMount -> mBiz.editUserMount(it.ornament_id)
                    HnPersonalityTireFragment.PersonalityHome -> mBiz.editUserHomeEff(it.ornament_id)
                    HnPersonalityTireFragment.PersonalityBubble -> mBiz.editUserBubble(it.ornament_id)
                    HnPersonalityTireFragment.PersonalityName_Color -> {
                        mPendingColorfulNickname = it.ornament_attributes
                        mBiz.editUserColorfulNickname(it.ornament_id)
                    }
                    else -> mActivity.done()
                }
            }
        }
    }

    private lateinit var mEmptyLayout: View

    override fun getContentViewId(): Int = R.layout.fragment_my_dress_up_wear

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        view.apply {
            mLoadLayout = findViewById(R.id.loading)
            mRefresh = findViewById(R.id.ptr_refresh)
            recyclerView = findViewById(R.id.recyclerview)
        }
        setLoadViewState(HnLoadingLayout.Loading, mLoadLayout)

        /**空数据 */
        mEmptyLayout = LayoutInflater.from(mActivity).inflate(R.layout.empty_data_layout, recyclerView.parent as ViewGroup, false)
        val mLoadLayout: HnLoadingLayout = mEmptyLayout.findViewById(R.id.mLoading)
        mLoadLayout.setEmptyText(HnUiUtils.getString(R.string.now_no_data))
        mLoadLayout.status = HnLoadingLayout.Empty

        initRefresh()
        initRv()
        getData()
    }

    fun clearDress(){
        if (isAdded && !isDetached){
            when(mType){
                HnPersonalityTireFragment.PersonalityFrame -> mBiz.editUserAvatarFrame("0")
                HnPersonalityTireFragment.PersonalitySoundWave -> mBiz.editUserSoundWave("0")
                HnPersonalityTireFragment.PersonalityHeadTitle -> mBiz.editUserHeadTitle("0")
                HnPersonalityTireFragment.PersonalityMount -> mBiz.editUserMount("0")
                HnPersonalityTireFragment.PersonalityHome -> mBiz.editUserHomeEff("0")
                HnPersonalityTireFragment.PersonalityBubble -> mBiz.editUserBubble("0")
                HnPersonalityTireFragment.PersonalityName_Color -> mBiz.editUserColorfulNickname("0")
                else -> mActivity.done()
            }
        }
    }

    private fun initRv() {
        recyclerView.apply {
            try {
                itemAnimator?.changeDuration = 0
                if (itemAnimator is SimpleItemAnimator) {
                    (itemAnimator as SimpleItemAnimator).supportsChangeAnimations = false
                }
            }catch (e: Throwable){
                e.printStackTrace()
            }
            layoutManager =
                HnLinearLayoutManager(mActivity)
            adapter = mAdapter
        }
    }

    private fun getData(){
        mBiz.getMyMallList(mType, mPage)
    }

    private fun initRefresh() {
        mLoadLayout.setOnReloadListener { v: View? ->
            mPage = 1
            getData()
        }
        mRefresh.apply {
            mode = PtrFrameLayout.Mode.REFRESH
            setPtrHandler(object : PtrDefaultHandler() {
                override fun onRefreshBegin(frame: PtrFrameLayout) {
                    mPage = 1
                    getData()
                }
            })
        }
    }

    override fun requestSuccess(type: String?, response: String?, obj: Any?) {
        if (mActivity == null || mActivity.isFinishing) return
        if (mBiz.MallMyDressUpList == type) {
            mRefresh.refreshComplete()
            val model = obj as HnMallListModel?

            model?.d?.apply {
                when(mType){
                    HnPersonalityTireFragment.PersonalityFrame -> user_avatar_frame?.let { mAdapter.useage_id = it.ornament_id }
                    HnPersonalityTireFragment.PersonalityMount -> user_mount?.let { mAdapter.useage_id = it.ornament_id }
                    HnPersonalityTireFragment.PersonalityHome -> user_profile_effects?.let { mAdapter.useage_id = it.ornament_id }
                    HnPersonalityTireFragment.PersonalitySoundWave -> user_sound_wave?.let { mAdapter.useage_id = it.ornament_id }
                    HnPersonalityTireFragment.PersonalityHeadTitle -> user_title_id?.let { mAdapter.useage_id = it.ornament_id }
                    HnPersonalityTireFragment.PersonalityBubble -> user_bubble?.let { mAdapter.useage_id = it.ornament_id }
                    HnPersonalityTireFragment.PersonalityName_Color -> {
                        mAdapter.useage_id = user_colorful_nickname?.ornament_id.orEmpty()
                        HnUserControl.getInstance().getUserInfo()?.user_colorful_nickname =
                            user_colorful_nickname?.colorfulAttributes
                    }
                    else -> {}
                }
            }

            if (model == null || model.d == null || model.d.list == null) {

            } else {
                if (mPage == 1) {
                    mAdapter.setList(model.d.list)
                }else{
                    mAdapter.addData(model.d.list)
                }
            }
            showEmptyView()
            HnUiUtils.setRefreshMode(mAdapter, mPage, 20, mAdapter.data.size)
        }else if (mBiz.MallEditAvatarFrame == type
                    || mBiz.MallEditUserMount == type
                    || mBiz.MallEditUserHomeEff == type
                    || mBiz.MallEditUserSoundWave == type
                    || mBiz.MallEditUserHeadTitle == type
                    || mBiz.MallEditUserBubble == type
                    || mBiz.MallEditUserColorfulNickname == type){
            mActivity.done()
            response?.let {
                mAdapter.useage_id = it
                mAdapter.notifyDataSetChanged()
            }
            if (mBiz.MallEditUserColorfulNickname == type) {
                HnUserControl.getInstance().getUserInfo()?.user_colorful_nickname =
                    if (response == "0") null else mPendingColorfulNickname
                mPendingColorfulNickname = null
                mAdapter.notifyDataSetChanged()
            }
        }
    }

    override fun requestFail(type: String?, code: Int, msg: String?) {
        if (mActivity == null || mActivity.isFinishing) return
        mActivity.done()
        if (mBiz.MallMyDressUpList == type) {
            mRefresh.refreshComplete()
            showEmptyView()
            HnUiUtils.setRefreshMode(mAdapter, mPage, 20, mAdapter.data.size)
        }
        msg?.toast()
    }

    companion object{
        fun getInstance():HnMyDressUpWearFragment = HnMyDressUpWearFragment()
    }

    @Synchronized
    fun showEmptyView() {
        if (mAdapter.data.size < 1) {
            setLoadViewState(HnLoadingLayout.Empty, mLoadLayout)
//            (mEmptyLayout.parent as ViewGroup).removeView(mEmptyLayout)
//            mAdapter.setEmptyView(mEmptyLayout)
        }else{
            setLoadViewState(HnLoadingLayout.Success, mLoadLayout)
        }
    }

    override fun initView(inflater: LayoutInflater?, container: ViewGroup?, savedInstanceState: Bundle?) {}
    override fun fetchData() {}
    override fun requesting() {}
}
