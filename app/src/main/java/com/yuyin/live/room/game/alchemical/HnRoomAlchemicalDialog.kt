package com.yuyin.live.room.game.alchemical

import android.os.Bundle
import android.text.TextUtils
import android.view.*
import android.view.ViewTreeObserver.*
import android.widget.ImageView
import android.widget.RelativeLayout
import android.widget.TextView
import androidx.viewpager.widget.ViewPager
import com.hn.library.loadstate.HnLoadingLayout
import com.hn.library.refresh.PtrClassicFrameLayout
import com.hn.library.refresh.PtrDefaultHandler
import com.hn.library.refresh.PtrFrameLayout
import com.hn.library.utils.HnUtils
import com.reslibrarytwo.bean.HnTabCateBean
import com.yuyin.live.R
import com.yuyin.live.ui.tab.HnScrollViewPagerAdapter
import com.yuyin.live.base.fragment.BaseScollFragment
import com.yuyin.live.base.dialog.BaseDialogFragment
import com.yuyin.live.base.dialog.DialogBuilder
import com.hn.library.ext.onClick
import com.hn.library.ext.visible
import com.yuyin.live.room.game.alchemical.fragment.HnAlchemicalComposeFragment
import com.yuyin.live.room.game.alchemical.fragment.HnAlchemicalRecordFragment
import com.yuyin.live.room.game.alchemical.fragment.HnAlchemicalUpgradeFragment
import com.yuyin.live.room.game.alchemical.model.HnRoomAlchemicalModel
import com.yuyin.live.widget.scollorlayout.ScrollableViewPagerLayout

/**
 * @Author: weijun
 * @Date: 2021/8/9 18:09
 * @Description: 炼金实验室
 */
class HnRoomAlchemicalDialog : BaseDialogFragment {

    constructor()
    constructor(dialogBuilder: DialogBuilder) : super(dialogBuilder)

    private val mRoomId by lazy { arguments?.getString(PARAM_ROOM_ID,"") ?: "" }

    private val mFragments by lazy { ArrayList<BaseScollFragment>().apply {
        add(HnAlchemicalUpgradeFragment.getInstance())
        add(HnAlchemicalComposeFragment.getInstance())
        add(HnAlchemicalRecordFragment.getInstance())
    } }
    private val mTitles by lazy { ArrayList<HnTabCateBean>().apply {
        add(HnTabCateBean("", "", mRoomId))
        add(HnTabCateBean("", "", mRoomId))
        add(HnTabCateBean("", "", mRoomId))
    } }

    private lateinit var mScrollableLayout: ScrollableViewPagerLayout
    private lateinit var mHnLoadingLayout: HnLoadingLayout
    private lateinit var rlBottomTool: RelativeLayout
    private lateinit var ivTabUpgrade: ImageView
    private lateinit var ivTabCompose: ImageView
    private lateinit var ivTabRecord: ImageView
    private lateinit var ivUpgrade: ImageView
    private lateinit var mViewPager: ViewPager
    private lateinit var tvStone: TextView
    private lateinit var rlStone: RelativeLayout
    private lateinit var tvRule: TextView

    fun showDoingDialog(dismiss:() -> Unit){
        showDoingAlchemical("") { dismiss() }
    }

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        val view = inflater.inflate(R.layout.dialog_room_game_alchemical, container)
        view?.apply {
            mScrollableLayout = findViewById(R.id.scrollable_layout)
            mHnLoadingLayout = findViewById(R.id.mHnLoadingLayout)
            rlBottomTool = findViewById(R.id.rlBottomTool)
            ivTabUpgrade = findViewById(R.id.ivTabUpgrade)
            ivTabCompose = findViewById(R.id.ivTabCompose)
            ivTabRecord = findViewById(R.id.ivTabRecord)
            ivUpgrade = findViewById(R.id.ivUpgrade)
            mViewPager = findViewById(R.id.mViewPager)
            tvStone = findViewById(R.id.tvStone)
            rlStone = findViewById(R.id.rlStone)
            tvRule = findViewById(R.id.tvRule)

            mHnLoadingLayout.status = HnLoadingLayout.Success

            findViewById<PtrClassicFrameLayout>(R.id.mRefresh).apply {
                mode = PtrFrameLayout.Mode.NONE
                setPtrHandler(object : PtrDefaultHandler() {
                    override fun onRefreshBegin(frame: PtrFrameLayout) {}
                    override fun checkCanDoRefresh(frame: PtrFrameLayout, content: View, header: View): Boolean {
                        return if (mScrollableLayout.isCanPullToRefresh) {
                            checkContentCanBePulledDown(frame, content, header)
                        } else false
                    }
                })
            }
//            mScrollableLayout.setScrollMaxY(0)
            mViewPager.apply {
                offscreenPageLimit = mFragments.size
                adapter = HnScrollViewPagerAdapter(
                    childFragmentManager,
                    mFragments,
                    mTitles
                )
                currentItem = 0
                checkTab(0)
                mScrollableLayout.helper.setCurrentScrollableContainer(mFragments[0])
                addOnPageChangeListener(object : ViewPager.OnPageChangeListener {
                    override fun onPageScrolled(position: Int, positionOffset: Float, positionOffsetPixels: Int) {}
                    override fun onPageSelected(position: Int) {
                        checkTab(position)
                        mScrollableLayout.helper.setCurrentScrollableContainer(mFragments[position])
                    }

                    override fun onPageScrollStateChanged(state: Int) {}
                })
            }
            findViewById<RelativeLayout>(R.id.rlScollHead).apply {
                viewTreeObserver?.addOnGlobalLayoutListener(object : OnGlobalLayoutListener {
                    override fun onGlobalLayout() {

//                        mActivity?.let { mScrollableLayout.setScrollMaxY(height - HnUtils.dip2px(it,36.0f)) }
                        viewTreeObserver.removeOnGlobalLayoutListener(this)
                    }
                })
            }

            initListener()

        }
        return view
    }

    fun updateComposeBtn(can:Boolean){
        takeIf { mFragments.isNotEmpty() && mViewPager.currentItem < mFragments.size && mViewPager.currentItem >= 0 } ?.run {
            if(mViewPager.currentItem == 1){
                ivUpgrade.setImageResource(if (can) R.drawable.icon_alchemical_btn_compose else R.drawable.icon_alchemical_btn_compose_cant)
            }
        }
    }

    fun updateUpgradeBtn(can:Boolean){
        takeIf { mFragments.isNotEmpty() && mViewPager.currentItem < mFragments.size && mViewPager.currentItem >= 0 } ?.run {
            if(mViewPager.currentItem == 0){
                ivUpgrade.setImageResource(if (can) R.drawable.icon_alchemical_btn_upgrade else R.drawable.icon_alchemical_btn_upgrade_cant)
            }
        }
    }

    @Synchronized
    fun updateBtn(can:Boolean){
        takeIf { mFragments.isNotEmpty() && mViewPager.currentItem < mFragments.size && mViewPager.currentItem >= 0 } ?.run {
            when(mViewPager.currentItem){
                0 -> {
                    ivUpgrade.setImageResource(if (can) R.drawable.icon_alchemical_btn_upgrade else R.drawable.icon_alchemical_btn_upgrade_cant)
                }
                1 -> {
                    ivUpgrade.setImageResource(if (can) R.drawable.icon_alchemical_btn_compose else R.drawable.icon_alchemical_btn_compose_cant)
                }
            }
        }

    }

    private fun initListener() {
        ivTabUpgrade.onClick { takeIf { mFragments.isNotEmpty() && mViewPager.currentItem != 0 } ?.run { mViewPager.currentItem = 0 } }
        ivTabCompose.onClick { takeIf { mFragments.isNotEmpty() && mViewPager.currentItem != 1 } ?.run { mViewPager.currentItem = 1 } }
        ivTabRecord.onClick { takeIf { mFragments.isNotEmpty() && mViewPager.currentItem != 2 } ?.run { mViewPager.currentItem = 2 } }
        ivUpgrade.onClick {
            takeIf { mFragments.isNotEmpty() && mViewPager.currentItem < mFragments.size && mViewPager.currentItem >= 0 } ?.run {
                when(mViewPager.currentItem){
                    0 -> mActivity?.let {
//                        HnRoomAlchemicalConfirmDialog.getInstance(mRoomId,"","确定要升级礼物吗？")
//                                .setListener(object : HnRoomAlchemicalConfirmDialog.OnSureClickListener{
//                                    override fun onSureClick() {
                                        (mFragments[0] as HnAlchemicalUpgradeFragment?)?.upgradeGift()
//                                    }
//                                })
//                                .show(childFragmentManager)

                    }
                    1 -> mActivity?.let {
                        (mFragments[1] as HnAlchemicalComposeFragment?)?.composeGift()
                    }
                }
            }
        }
        rlStone.onClick { HnRoomAlchemicalHintDialog.getInstance().show(childFragmentManager) }
        tvRule.onClick {
            takeIf { mFragments.isNotEmpty() && mViewPager.currentItem < mFragments.size && mViewPager.currentItem >= 0 } ?.run {
                var gifts: ArrayList<HnRoomAlchemicalModel.DBean.AlchemyItemsBean> ?= (mFragments[0] as HnAlchemicalUpgradeFragment?)?.getGiftList()
                var rule:String ?= when (mViewPager.currentItem){
                    0 -> {
                        (mFragments[0] as HnAlchemicalUpgradeFragment?)?.mRuleContent
                    }
                    else -> {
//                        gifts = (mFragments[1] as HnAlchemicalComposeFragment?)?.getGiftList()
                        (mFragments[1] as HnAlchemicalComposeFragment?)?.mRuleContent
                    }
                }
                if (!TextUtils.isEmpty(rule)){
                    rule?.let {
                        HnRoomAlchemicalRuleDialog.getInstance(it,gifts).show(childFragmentManager)
                    }
                }

            }
        }
    }

    fun updateOtherPageData(isUpdateUpgrade:Boolean){
        if (mFragments.isNotEmpty() && mViewPager.currentItem < mFragments.size && mViewPager.currentItem >= 0){
            if (isUpdateUpgrade){
                (mFragments[0] as HnAlchemicalUpgradeFragment?)?.getListData()
            }else{
                (mFragments[1] as HnAlchemicalComposeFragment?)?.getListData()
            }
        }
    }

    override fun onStart() {
        super.onStart()
        try {
            val window = dialog?.window
            val params = window?.attributes
            params?.width = WindowManager.LayoutParams.MATCH_PARENT
            params?.height = HnUtils.dp2px(resources, 540.0f).toInt()
            params?.gravity = Gravity.BOTTOM
            window?.attributes = params
        } catch (e: Exception) {
        }
    }

    private fun checkTab(pos:Int){
        when (pos){
            0 -> {
                ivTabUpgrade.isSelected = true
                ivTabCompose.isSelected = false
                ivTabRecord.isSelected = false
                rlBottomTool.visible(true)
                rlStone.visible(false)
                if (mFragments.size > 1){
                    (mFragments[0] as HnAlchemicalUpgradeFragment?)?.getCurrentUpgradeModel()?.apply {
                        updateBtn(isHave_qualification)
                    }
                }
            }
            1 -> {
                ivTabUpgrade.isSelected = false
                ivTabCompose.isSelected = true
                ivTabRecord.isSelected = false
                rlBottomTool.visible(true)
                rlStone.visible(true)
                if (mFragments.size > 1){
                    (mFragments[1] as HnAlchemicalComposeFragment?)?.getCurrentUpgradeModel()?.apply {
                        updateBtn(isHave_qualification)
                    }
                }
            }
            2 -> {
                ivTabUpgrade.isSelected = false
                ivTabCompose.isSelected = false
                ivTabRecord.isSelected = true
                rlBottomTool.visible(false)
            }
        }
    }

    fun setStoneNum(num:String){
        takeUnless { mActivity == null || mActivity.isFinishing } ?.run { tvStone.text = num }
    }

    companion object{

        const val PARAM_ROOM_ID = "PARAM_ROOM_ID"

        fun getInstance(roomId:String) : HnRoomAlchemicalDialog =
                HnRoomAlchemicalDialog(
                        DialogBuilder()
                                .setHeight(540)
                                .setResId(R.layout.dialog_room_game_alchemical)
                ).apply {
                    arguments = Bundle().apply {
                        putString(PARAM_ROOM_ID, roomId)
                    }
                }
    }
}