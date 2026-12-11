package com.yuyin.live.room.game.turntable

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentManager
import androidx.fragment.app.FragmentPagerAdapter
import androidx.viewpager.widget.ViewPager
import com.hn.library.base.BaseRequestStateListener
import com.hn.library.base.HnViewPagerBaseFragment
import com.hn.library.tab.SegmentTabLayout
import com.hn.library.tab.listener.OnTabSelectListener
import com.yuyin.live.R
import com.yuyin.live.biz.HnTurntableBiz
import com.yuyin.live.base.dialog.BaseDialogFragment
import com.yuyin.live.base.dialog.DialogBuilder
import com.hn.library.ext.onClick
import com.hn.library.ext.toast
import com.yuyin.live.room.game.turntable.fragment.HnTurntableExchangeShopFragment
import com.yuyin.live.room.game.turntable.model.HnTurntableExchangeShopModel
import com.yuyin.live.widget.NoScrollViewPager

/**
 * @Author: weijun
 * @Date: 2021/9/3 10:26
 * @Description:
 */
class HnTurntableExchangeShopDialog : BaseDialogFragment, BaseRequestStateListener {

    constructor()
    constructor(dialogBuilder: DialogBuilder) : super(dialogBuilder)

    private val mBiz by lazy { HnTurntableBiz().apply { setListener(this@HnTurntableExchangeShopDialog) } }

    private val mFragments = ArrayList<HnViewPagerBaseFragment>()
    private val mTitles = arrayOf("礼物兑换", "装饰兑换")
    var model:HnTurntableExchangeShopModel.DBean ?= null

    private lateinit var stl:SegmentTabLayout
    private lateinit var viewPager:NoScrollViewPager
    private lateinit var tvGiftNum:TextView
    private lateinit var tvWearNum:TextView

    var mGiftPatch = 0 //礼物碎片余额
    var mOrnamentPatch = 0 //皮肤碎片余额

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        mFragments.add(HnTurntableExchangeShopFragment.getInstance(true))
        mFragments.add(HnTurntableExchangeShopFragment.getInstance(false))

        val view = inflater.inflate(R.layout.dialog_turntable_exchange_shop, container)
        view.apply {
            stl = findViewById(R.id.stl)
            viewPager = findViewById(R.id.viewPager)
            tvGiftNum = findViewById(R.id.tvGiftNum)
            tvWearNum = findViewById(R.id.tvWearNum)
            findViewById<ImageView>(R.id.ivBack).onClick { dismissAllowingStateLoss() }
        }
        initViewPager()
        getData()
        return view
    }

    fun dismissMyself(){
        dismissAllowingStateLoss()
    }

    fun updateResultNum(){
        tvGiftNum.text = "$mGiftPatch"
        tvWearNum.text = "$mOrnamentPatch"
    }

    private fun getData() {
        mBiz.turntableExchangeShop()
    }

    private fun initViewPager() {
        viewPager.adapter = MyPagerAdapter(childFragmentManager)
        stl.apply {
            setTabData(mTitles, null, null)
            setOnTabSelectListener(object : OnTabSelectListener{
                override fun onTabSelect(position: Int) {
                    viewPager.currentItem = position
                }
                override fun onTabReselect(position: Int) {}
            })
        }
        viewPager.addOnPageChangeListener(object : ViewPager.OnPageChangeListener{
            override fun onPageScrolled(position: Int, positionOffset: Float, positionOffsetPixels: Int) {}
            override fun onPageSelected(position: Int) {
                stl.currentTab = position
            }
            override fun onPageScrollStateChanged(state: Int) {}
        })

    }

    companion object{

        fun getInstance():HnTurntableExchangeShopDialog =
                HnTurntableExchangeShopDialog(
                        DialogBuilder()
                                .setHeight(591)
                                .setShowBottomEnable(true)
                                .setResId(R.layout.dialog_turntable_exchange_shop)

                )
    }

    override fun requesting() {}

    override fun requestSuccess(type: String?, response: String?, obj: Any?) {
        if (mActivity == null || mActivity.isFinishing) return
        if (mBiz.TurntableShop == type){
            (obj as HnTurntableExchangeShopModel?)?.d?.apply {
                model = this
                oUserStatProfile?.let {
                    mGiftPatch = it.user_gift_patch.toInt()
                    mOrnamentPatch = it.user_ornament_patch.toInt()
                    updateResultNum()
                }
                if (mFragments.isNotEmpty()){
                    (mFragments[0] as HnTurntableExchangeShopFragment?)?.updateData()
                    (mFragments[1] as HnTurntableExchangeShopFragment?)?.updateData()
                }
            }
        }
    }

    override fun requestFail(type: String?, code: Int, msg: String?) {
        if (mActivity == null || mActivity.isFinishing) return
        msg?.toast()
    }

    private inner class MyPagerAdapter(fm: FragmentManager?) : FragmentPagerAdapter(fm!!) {
        override fun getCount(): Int = mFragments.size
        override fun getPageTitle(position: Int): CharSequence = mTitles[position]
        override fun getItem(position: Int): Fragment = mFragments[position]
    }
}