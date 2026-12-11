package com.yuyin.live.room.game.turntable.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.hn.library.base.HnViewPagerBaseFragment
import com.hn.library.recycler.HnLinearLayoutManager
import com.yuyin.live.R
import com.hn.library.ext.toast
import com.yuyin.live.room.game.turntable.HnTurntableExchangeDialog
import com.yuyin.live.room.game.turntable.HnTurntableExchangeShopDialog
import com.yuyin.live.room.game.turntable.adapter.HnTurntableExchangeShopAdapter
import com.yuyin.live.room.game.turntable.model.HnTurntableExchangeShopModel

/**
 * @Author: weijun
 * @Date: 2021/8/31 17:01
 * @Description: 兑换商店
 */
class HnTurntableExchangeShopFragment: HnViewPagerBaseFragment() {

    private val mIsGift by lazy { arguments?.getBoolean(PARAM_IS_GIFT,false) ?: false }
    private val mAdapter by lazy {
        HnTurntableExchangeShopAdapter(mIsGift).apply {
            setOnItemClickListener { adapter, _, position ->
                if (position < 0 || position >= adapter.data.size || mActivity == null || mActivity.isFinishing) return@setOnItemClickListener
                (adapter.data[position] as HnTurntableExchangeShopModel.DBean.GiftPatchDataBean).apply {
                    var result = 0
                    (parentFragment as HnTurntableExchangeShopDialog?)?.apply {
                        result = if (mIsGift) mGiftPatch else mOrnamentPatch
                    }
                    HnTurntableExchangeDialog
                            .getInstance("",patch_number.toInt(),mIsGift,this,result)
                            .apply {
                                setAfterExchangeListener { after ->
                                    //更新碎片余额
                                    (this@HnTurntableExchangeShopFragment.parentFragment as HnTurntableExchangeShopDialog?)?.apply {
                                        mGiftPatch = after.user_gift_patch.toInt()
                                        mOrnamentPatch = after.user_ornament_patch.toInt()
                                        updateResultNum()
                                        "兑换成功!".toast()
                                    }
                                }
                                setToOrnamentListener { (this@HnTurntableExchangeShopFragment.parentFragment as HnTurntableExchangeShopDialog?)?.dismissMyself() }
                                show(this@HnTurntableExchangeShopFragment.childFragmentManager)
                            }
                }
            }
        }
    }

    override fun getContentViewId(): Int = R.layout.fragment_turntable_exchange_shop

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        view.findViewById<RecyclerView>(R.id.rvShop).apply {
            layoutManager =
                HnLinearLayoutManager(mActivity)
            adapter = mAdapter
        }
    }

    fun updateData() {
        if (!isAdded || isDetached) return
        (parentFragment as HnTurntableExchangeShopDialog?)?.model?.apply {
            if (mIsGift){
                giftPatchData?.let { mAdapter.addData(it) }
            }else{
                ornamentPatchData?.let { mAdapter.addData(it) }
            }
        }
    }

    companion object{

        private const val PARAM_IS_GIFT = "PARAM_IS_GIFT"

        fun getInstance(isGift:Boolean): HnTurntableExchangeShopFragment = HnTurntableExchangeShopFragment().apply { arguments = Bundle().apply { putBoolean(PARAM_IS_GIFT,isGift) } }
    }

    override fun initView(inflater: LayoutInflater?, container: ViewGroup?, savedInstanceState: Bundle?) {}
    override fun fetchData() {}
}