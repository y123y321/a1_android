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
import com.yuyin.live.room.game.alchemical.HnRoomAlchemicalConfirmDialog
import com.yuyin.live.room.game.alchemical.HnRoomAlchemicalDialog
import com.yuyin.live.room.game.alchemical.HnRoomAlchemicalResultActivity
import com.yuyin.live.room.game.alchemical.adapter.HnAlchemicalComposeAdapter
import com.yuyin.live.room.game.alchemical.model.HnRoomAlchemicalModel
import com.yuyin.live.room.game.alchemical.model.HnRoomAlchemicalResultModel

/**
 * @Author: weijun
 * @Date: 2021/8/10 11:28
 * @Description: 炼金实验室 -> 礼物合成
 */
class HnAlchemicalComposeFragment : BaseScollFragment() ,BaseRequestStateListener{

    private val mBiz by lazy { HnAlchemicalBiz().apply { setListener(this@HnAlchemicalComposeFragment) } }
    private val mRoomId by lazy { arguments?.getString("id","") ?: "" }

    private lateinit var rvAlchemicalCompose: RecyclerView
    private lateinit var loadingLayout: HnLoadingLayout
    var mRuleContent:String = ""

    private val mAdapter by lazy {
        HnAlchemicalComposeAdapter().apply {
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

    override fun getContentViewId(): Int = R.layout.fragment_alchemical_compose

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        rvAlchemicalCompose = view.findViewById(R.id.rvAlchemicalCompose)
        loadingLayout = view.findViewById(R.id.loadingLayout)
        loadingLayout.apply {
            status = HnLoadingLayout.Success
            setTopMargin(36)
        }
        mAdapter.setList(ArrayList<HnRoomAlchemicalModel.DBean.AlchemyItemsBean>().run {
            add(HnRoomAlchemicalModel.DBean.AlchemyItemsBean("-1"))
            add(HnRoomAlchemicalModel.DBean.AlchemyItemsBean("-1"))
            this
        })
        initComposeRv()
        getListData()
    }

    fun getGiftList() : ArrayList<HnRoomAlchemicalModel.DBean.AlchemyItemsBean> = mAdapter.data as ArrayList<HnRoomAlchemicalModel.DBean.AlchemyItemsBean>

    fun getListData(){
        mBiz.getAlchemicalList(mRoomId,HnAlchemicalBiz.ALCHEMICAL_TYPE_COMPOSE)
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

    fun composeGift(){
        if (mActivity == null || mActivity.isFinishing) {
            return
        }
        getCurrentUpgradeModel()?.let {
            if ("-1" == it.alchemy_gift_setting_id) return
            if (it.isHave_qualification){
                HnRoomAlchemicalConfirmDialog.getInstance(mRoomId,"","此次合成礼物需消耗 点金石*${it.alchemy_gift_setting_consumables_numbers}")
                        .setListener(object : HnRoomAlchemicalConfirmDialog.OnSureClickListener{
                            override fun onSureClick() {
                                (parentFragment as HnRoomAlchemicalDialog?)?.showDoingAlchemical("",null)
                                currentList.clear()
                                currentList.addAll(it.alchemy_gift_setting_content)
                                mBiz.composeGift(mRoomId,it.alchemy_gift_setting_id)
                            }
                        })
                        .show(childFragmentManager)
            }
//            else{
//                "未集齐礼物或者点金石不足".toast()
////                HnRoomAlchemicalComposeFailDialog.getInstance(it.alchemy_gift_setting_consumables_numbers).show(childFragmentManager)
//            }
        } ?: let { "请选择要合成的礼物~".toast() }
    }

    private fun initComposeRv() {
        rvAlchemicalCompose.apply {
            layoutManager =
                HnLinearLayoutManager(mActivity)
            itemAnimator?.let { it ->
                it.changeDuration = 0
                takeIf { it is SimpleItemAnimator } ?.run { (it as SimpleItemAnimator).supportsChangeAnimations = false }
            }
            adapter = mAdapter
        }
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
                            (parentFragment as HnRoomAlchemicalDialog?)?.updateComposeBtn(isHave_qualification)
                        }
                    }
                }

            } ?: apply { loadingLayout.status = HnLoadingLayout.Empty }
        }else if (mBiz.AlchemicalCompose == type){
            (obj as HnRoomAlchemicalResultModel?)?.d?.apply {
                mActivity?.let {
                    //更新升级页面，材料是互通的
                    (parentFragment as HnRoomAlchemicalDialog?)?.updateOtherPageData(true)
                    HnRoomAlchemicalResultActivity.actionStart(it,true,this,currentList)
                    getListData()
                }
            }
        }
    }

    override fun requestFail(type: String?, code: Int, msg: String?) {
        if (mActivity == null || mActivity.isFinishing) return
        (parentFragment as HnRoomAlchemicalDialog?)?.done()
        if (mBiz.AlchemicalList == type){
            loadingLayout.status = HnLoadingLayout.Empty
        }else if (mBiz.AlchemicalCompose == type){

        }
        msg?.toast()
    }

    companion object{

        fun getInstance() : HnAlchemicalComposeFragment = HnAlchemicalComposeFragment()
    }

    override fun getScrollableView(): View = rvAlchemicalCompose

    override fun pullToRefresh() {

    }

    override fun refreshComplete() {

    }

    override fun initView(inflater: LayoutInflater?, container: ViewGroup?, savedInstanceState: Bundle?) {}
    override fun fetchData() {}
    override fun requesting() {}
}