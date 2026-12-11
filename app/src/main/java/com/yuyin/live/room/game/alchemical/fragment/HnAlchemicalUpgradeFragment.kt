package com.yuyin.live.room.game.alchemical.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import androidx.recyclerview.widget.SimpleItemAnimator
import com.hn.library.base.BaseRequestStateListener
import com.hn.library.loadstate.HnLoadingLayout
import com.hn.library.recycler.HnLinearLayoutManager
import com.yuyin.live.R
import com.yuyin.live.base.fragment.BaseScollFragment
import com.yuyin.live.biz.HnAlchemicalBiz
import com.hn.library.ext.toast
import com.yuyin.live.room.game.alchemical.HnRoomAlchemicalDialog
import com.yuyin.live.room.game.alchemical.HnRoomAlchemicalResultActivity
import com.yuyin.live.room.game.alchemical.adapter.HnAlchemicalUpgradeAdapter
import com.yuyin.live.room.game.alchemical.model.HnRoomAlchemicalModel
import com.yuyin.live.room.game.alchemical.model.HnRoomAlchemicalResultModel

/**
 * @Author: weijun
 * @Date: 2021/8/9 18:48
 * @Description:炼金实验室 -> 礼物升级
 */
class HnAlchemicalUpgradeFragment :
    BaseScollFragment(),BaseRequestStateListener{

    private val mRoomId by lazy { arguments?.getString("id","") ?: "" }
    private val mBiz by lazy { HnAlchemicalBiz().apply { setListener(this@HnAlchemicalUpgradeFragment) } }
    private lateinit var rvAlchemicalUpgrade: RecyclerView
    private lateinit var loadingLayout: HnLoadingLayout
    private val mAdapter by lazy {
        HnAlchemicalUpgradeAdapter().apply {
            setOnItemChildClickListener { adapter, view, position ->
                takeIf { position >= 0 && position < adapter.data.size } ?.run {
                    when (view.id){
                        R.id.viewClick -> {
                            checkPos = position
                            notifyItemRangeChanged(0,adapter.data.size)
                            (adapter.data[position] as HnRoomAlchemicalModel.DBean.AlchemyItemsBean?)?.apply {
                                (parentFragment as HnRoomAlchemicalDialog?)?.updateBtn(isHave_qualification)
                            }
                        }
                    }
                }
            }
        }
    }
    private var currentList:ArrayList<HnRoomAlchemicalModel.DBean.AlchemyItemsBean.AlchemyGiftSettingContentBean> = ArrayList()
    var mRuleContent:String = ""

    override fun getContentViewId(): Int = R.layout.fragment_alchemical_upgrade

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        rvAlchemicalUpgrade = view.findViewById(R.id.rvAlchemicalUpgrade)
        loadingLayout = view.findViewById(R.id.loadingLayout)
        loadingLayout.apply {
            status = HnLoadingLayout.Success
            setTopMargin(36)
        }
        (parentFragment as HnRoomAlchemicalDialog?)?.apply { showDoingDialog{ dismissAllowingStateLoss() } }

        mAdapter.setList(ArrayList<HnRoomAlchemicalModel.DBean.AlchemyItemsBean>().run {
            add(HnRoomAlchemicalModel.DBean.AlchemyItemsBean("-1"))
            add(HnRoomAlchemicalModel.DBean.AlchemyItemsBean("-1"))
            this
        })
        initAlchemicalRv()
        getListData()
    }

    fun getGiftList() : ArrayList<HnRoomAlchemicalModel.DBean.AlchemyItemsBean> = mAdapter.data as ArrayList<HnRoomAlchemicalModel.DBean.AlchemyItemsBean>

    fun getListData() {
        mBiz.getAlchemicalList(mRoomId,HnAlchemicalBiz.ALCHEMICAL_TYPE_UPGRADE)
    }

    private fun initAlchemicalRv() {
        rvAlchemicalUpgrade.apply {
            layoutManager =
                HnLinearLayoutManager(mActivity)
            itemAnimator?.let { it ->
                it.changeDuration = 0
                takeIf { it is SimpleItemAnimator } ?.run { (it as SimpleItemAnimator).supportsChangeAnimations = false }
            }
            adapter = mAdapter
        }
    }

    fun getCurrentUpgradeModel():HnRoomAlchemicalModel.DBean.AlchemyItemsBean?{
        if (mActivity == null || mActivity.isFinishing) {
            return null
        }
        mAdapter.apply {
            return if (checkPos >= 0 && checkPos < data.size){
                data[checkPos]
            }else{
                null
            }
        }
    }

    //升级礼物
    fun upgradeGift(){
        if (mActivity == null || mActivity.isFinishing) {
            return
        }
        getCurrentUpgradeModel()?.let {
            if ("-1" == it.alchemy_gift_setting_id) return
            if (it.isHave_qualification){
                (parentFragment as HnRoomAlchemicalDialog?)?.showDoingAlchemical("",null)
                currentList.clear()
                currentList.addAll(it.alchemy_gift_setting_content)
                mBiz.upgradeGift(mRoomId,it.alchemy_gift_setting_id)
            }
//            else{
//                "未集齐礼物".toast()
//            }
        } ?: let { "请选择要升级的礼物~".toast() }
    }

    override fun requestSuccess(type: String?, response: String?, obj: Any?) {
        if (mActivity == null || mActivity.isFinishing) return
        (parentFragment as HnRoomAlchemicalDialog?)?.done()
        if (mBiz.AlchemicalList == type){
            (obj as HnRoomAlchemicalModel?)?.d?.apply {
                if (alchemyItems == null || alchemyItems.isEmpty()){
                    loadingLayout.status = HnLoadingLayout.Empty
                }else{
//                    loadingLayout.status = HnLoadingLayout.Success
                    mAdapter.setList(alchemyItems)
                }
                alchemyGiftConsumables?.let { agc ->
                    parentFragment?.let {
                        (it as HnRoomAlchemicalDialog?)?.setStoneNum(agc.own_material)
                        mRuleContent = rule
                    }
                }

                mAdapter.apply {
                    if (checkPos >= 0 && checkPos < data.size){
                        (data[checkPos] as HnRoomAlchemicalModel.DBean.AlchemyItemsBean?)?.apply {
                            (parentFragment as HnRoomAlchemicalDialog?)?.updateUpgradeBtn(isHave_qualification)
                        }
                    }
                }

            } ?: apply { loadingLayout.status = HnLoadingLayout.Empty }
        }else if (mBiz.AlchemicalUpgrade == type){
            (obj as HnRoomAlchemicalResultModel?)?.d?.apply {
                mActivity?.let {
                    //更新合成页面，材料是互通的
                    (parentFragment as HnRoomAlchemicalDialog?)?.updateOtherPageData(false)
                    getListData()
                    HnRoomAlchemicalResultActivity.actionStart(it,false,this,currentList)
                }
            }
        }
    }

    override fun requestFail(type: String?, code: Int, msg: String?) {
        if (mActivity == null || mActivity.isFinishing) return
        (parentFragment as HnRoomAlchemicalDialog?)?.done()
        if (mBiz.AlchemicalList == type){
            loadingLayout.status = HnLoadingLayout.Empty
        }else if (mBiz.AlchemicalUpgrade == type){

        }
        msg?.toast()
    }

    companion object{

        fun getInstance() :HnAlchemicalUpgradeFragment = HnAlchemicalUpgradeFragment()
    }

    override fun getScrollableView(): View = rvAlchemicalUpgrade

    override fun pullToRefresh() {

    }

    override fun refreshComplete() {

    }

    override fun initView(inflater: LayoutInflater?, container: ViewGroup?, savedInstanceState: Bundle?) {}
    override fun fetchData() {}
    override fun requesting() {}
}