package com.yuyin.live.ui.music.dialog

import android.graphics.Typeface
import android.os.Bundle
import android.view.KeyEvent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.inputmethod.EditorInfo
import android.widget.ImageView
import android.widget.ProgressBar
import android.widget.TextView
import androidx.viewpager.widget.ViewPager
import com.hn.library.base.HnViewPagerBaseFragment
import com.hn.library.pop.HorizontalPosition
import com.hn.library.pop.SmartPopupWindow
import com.hn.library.pop.VerticalPosition
import com.hn.library.tab.SlidingTabLayout
import com.hn.library.utils.HnDimenUtil
import com.hn.library.utils.HnPrefUtils
import com.hn.library.utils.HnSystemUtils
import com.hn.library.utils.HnUiUtils
import com.hn.library.view.edit.HnEditText
import com.hn.library.view.seekbar.OnRangeChangedListener
import com.hn.library.view.seekbar.RangeSeekBar
import com.hn.library.view.seekbar.VerticalRangeSeekBar
import com.reslibrarytwo.bean.HnTabCateBean
import com.reslibrarytwo.model.HnMusicListUserModel
import com.yuyin.live.R
import com.yuyin.live.ui.tab.HnTabPagerLazyAdapter
import com.yuyin.live.base.dialog.BaseDialogFragment
import com.yuyin.live.base.dialog.DialogBuilder
import com.hn.library.ext.onClick
import com.hn.library.ext.visible
import com.yuyin.live.ui.music.HnMusicContainerActivity
import com.yuyin.live.ui.music.fragment.HnMusicBothFragment
import com.yuyin.live.ui.music.fragment.HnMusicMyFragment
import com.yuyin.live.room.TtRoomConstans
import com.yuyin.live.room.music.util.ZegoMusicPlayContans
import com.yuyin.live.room.music.util.ZegoMusicPlayer


/**
 * @Author: weijun
 * @Date: 2021/11/15 16:36
 * @Description:
 */
class HnMusicHomeDialog : BaseDialogFragment {

    constructor()
    constructor(dialogBuilder: DialogBuilder?) : super(dialogBuilder)

    private val mFragments by lazy(LazyThreadSafetyMode.NONE) {
        arrayListOf<HnViewPagerBaseFragment>().apply {
            add(HnMusicMyFragment())
            add(HnMusicBothFragment())
        }
    }
    private val mTitles by lazy(LazyThreadSafetyMode.NONE) {
        arrayListOf<HnTabCateBean>().apply {
            add(HnTabCateBean("111", "我的歌单", "1"))
            add(HnTabCateBean("222", "一起听", "1"))
        }
    }

    private lateinit var mSlidTab: SlidingTabLayout
    private lateinit var ivAdd: ImageView
    private lateinit var mViewPager: ViewPager
    private lateinit var ivPlay: ImageView
    private lateinit var ivLast: ImageView
    private lateinit var ivNext: ImageView
    private lateinit var ivVoice: ImageView
    private lateinit var tvSearch: HnEditText
    private lateinit var ivMusicMode: ImageView
    private lateinit var mMusicProgress: ProgressBar

    private val mPop by lazy(LazyThreadSafetyMode.NONE) {
        HnAddMusicPop(mActivity).apply {
            setOnPopClickListener(object : HnAddMusicPop.OnPopClickListener {
                override fun onMyListClick() {
                    if (mActivity != null && !mActivity.isFinishing) {
                        HnMusicContainerActivity.actionStart(mActivity, "私人歌单", HnMusicContainerActivity.TYPE_MUSIC_MY)
                    }
                }

                override fun onUploadMusicClick() {
                    if (mActivity != null && !mActivity.isFinishing) {
                        HnMusicContainerActivity.actionStart(mActivity, "上传歌曲", HnMusicContainerActivity.TYPE_MUSIC_UPLOAD)
                    }
                }
            })
        }
    }

    private val mVoicePop by lazy(LazyThreadSafetyMode.NONE) {
        SmartPopupWindow.Builder
                .build(mActivity, View.inflate(context, R.layout.pop_music_progress, null)?.apply {
                    findViewById<VerticalRangeSeekBar>(R.id.vrsb)?.apply {
                        setProgress(HnPrefUtils.getInt(TtRoomConstans.MUSIC_SOUND_INDEX, 50).toFloat())
                        setOnRangeChangedListener(object : OnRangeChangedListener {
                            override fun onRangeChanged(view: RangeSeekBar?, leftValue: Float, rightValue: Float, isFromUser: Boolean) {}
                            override fun onStartTrackingTouch(view: RangeSeekBar?, isLeft: Boolean) {}
                            override fun onStopTrackingTouch(view: RangeSeekBar?, isLeft: Boolean) {
                                try {
                                    view?.leftSeekBar?.progress?.let {
                                        mMusicPlayer?.setMusicVolume(it.toInt() * 2)
                                        HnPrefUtils.setInt(TtRoomConstans.MUSIC_SOUND_INDEX, it.toInt())
                                        ivVoice.setImageResource(if (it > 0f) R.drawable.icon_music_new_voice else R.drawable.icon_music_new_voice_close)
                                    }
                                } catch (e: Exception) {
                                }
                            }
                        })
                    }
                })
                .setAlpha(1.0f)
                .setSize(HnDimenUtil.dp2px(HnUiUtils.getContext(), 52f), HnDimenUtil.dp2px(HnUiUtils.getContext(), 132f))
                .setOutsideTouchDismiss(true)
                .createPopupWindow()
    }

    private val mModePop by lazy(LazyThreadSafetyMode.NONE) {
        SmartPopupWindow.Builder
                .build(mActivity, View.inflate(context, R.layout.pop_music_mode, null)?.apply {
                    onModeEvent(
                            findViewById<TextView>(R.id.tvModeRandom),
                            findViewById<TextView>(R.id.tvModeOrder),
                            findViewById<TextView>(R.id.tvModeSingleLoop),
                            findViewById<TextView>(R.id.tvModeListLoop)
                    )
                })
                .setAlpha(1.0f)
                .setSize(HnDimenUtil.dp2px(HnUiUtils.getContext(), 120f), HnDimenUtil.dp2px(HnUiUtils.getContext(), 148f))
                .setOutsideTouchDismiss(true)
                .createPopupWindow()
    }

    private val mMusicPlayer by lazy(LazyThreadSafetyMode.NONE) { ZegoMusicPlayer.getInstance() }

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        val view = inflater.inflate(R.layout.dialog_music_home, container)
        view?.apply {
            mSlidTab = findViewById(R.id.mSlidTab)
            ivAdd = findViewById(R.id.ivAdd)
            mViewPager = findViewById(R.id.mViewPager)
            ivLast = findViewById(R.id.ivLast)
            ivNext = findViewById(R.id.ivNext)
            ivPlay = findViewById(R.id.ivPlay)
            ivVoice = findViewById(R.id.ivVoice)
            tvSearch = findViewById(R.id.tvSearch)
            ivMusicMode = findViewById(R.id.ivMusicMode)
            mMusicProgress = findViewById(R.id.mMusicProgress)
        }
        initBaseConfig()
        initVp()
        initListener()
        return view
    }

    fun setMusicProgress(current: Int, maxProgress: Int) {
        with(mMusicProgress) {
            max = maxProgress
            progress = current
        }
    }

    private fun onModeEvent(vararg viewIds: View) {
        viewIds.forEach { view ->
            view.onClick {
                mModePop.dismiss()
                when (view.id) {
                    R.id.tvModeRandom -> {//随机播放
                        ivMusicMode.setImageResource(R.drawable.icon_random_b)
                        mMusicPlayer.playMode = ZegoMusicPlayContans.RANDOM
                    }
                    R.id.tvModeOrder -> {//顺序播放
                        ivMusicMode.setImageResource(R.drawable.icon_order_cycle_b)
                        mMusicPlayer.playMode = ZegoMusicPlayContans.LOOP
                    }
                    R.id.tvModeSingleLoop -> {//单曲循环
                        ivMusicMode.setImageResource(R.drawable.icon_single_cycle_b)
                        mMusicPlayer.playMode = ZegoMusicPlayContans.REPEAT
                    }
                    R.id.tvModeListLoop -> {//列表循环
                        ivMusicMode.setImageResource(R.drawable.icon_list_cycle1)
                        mMusicPlayer.playMode = ZegoMusicPlayContans.LIST_LOOP
                    }
                }
            }
        }
    }

    private fun initBaseConfig() {
        HnPrefUtils.getInt(TtRoomConstans.MUSIC_SOUND_INDEX, 50).toFloat().let {
            ivVoice.setImageResource(if (it > 0f) R.drawable.icon_music_new_voice else R.drawable.icon_music_new_voice_close)
        }
        updatePlayStatus(mMusicPlayer.isPlaying)
        when (mMusicPlayer.playMode) {
            ZegoMusicPlayContans.RANDOM -> {
                ivMusicMode.setImageResource(R.drawable.icon_random_b)
            }
            ZegoMusicPlayContans.LOOP -> {
                ivMusicMode.setImageResource(R.drawable.icon_order_cycle_b)
            }
            ZegoMusicPlayContans.REPEAT -> {
                ivMusicMode.setImageResource(R.drawable.icon_single_cycle_b)
            }
            ZegoMusicPlayContans.LIST_LOOP -> {
                ivMusicMode.setImageResource(R.drawable.icon_list_cycle1)
            }
        }
    }

    fun hideSoftBar() {
        HnSystemUtils.hideSoftInput(tvSearch)
    }

    @Synchronized
    fun clearSearchText() {
        tvSearch.setText("")
    }

    @Synchronized
    fun updatePlayStatus(play: Boolean) {
        ivPlay.setImageResource(if (play) R.drawable.icon_music_new_play else R.drawable.icon_music_new_pause)
    }

    private fun initListener() {
        ivAdd.onClick { mPop.showUp(it) }
        ivVoice.onClick { mVoicePop?.showAtAnchorView(it, VerticalPosition.ABOVE, HorizontalPosition.CENTER) }
        ivMusicMode.onClick { mModePop?.showAtAnchorView(it, VerticalPosition.ABOVE, HorizontalPosition.CENTER) }
        ivLast.onClick {
            if (mFragments.isNotEmpty() && mFragments[0] is HnMusicMyFragment) {
                (mFragments[0] as HnMusicMyFragment).playLastMusic()
            }
        }
        ivNext.onClick {
            if (mFragments.isNotEmpty() && mFragments[0] is HnMusicMyFragment) {
                (mFragments[0] as HnMusicMyFragment).playNextMusic()
            }
        }
        ivPlay.onClick {

            if (mFragments.isNotEmpty() && mFragments[0] is HnMusicMyFragment) {
                (mFragments[0] as HnMusicMyFragment).playOrPause()
            }
        }
        tvSearch.setOnEditorActionListener { v: TextView?, actionId: Int, event: KeyEvent? ->
            if (actionId == EditorInfo.IME_ACTION_SEARCH) {
                HnSystemUtils.hideSoftInput(tvSearch)
                if (mFragments.size > 1 && mFragments[1] is HnMusicBothFragment) {
                    hideSoftBar()
                    (mFragments[1] as HnMusicBothFragment).getData(tvSearch.text.toString().trim { it <= ' ' })
                }
                return@setOnEditorActionListener true
            }
            false
        }
    }

    private fun initVp() {
        mViewPager.apply {
            offscreenPageLimit = mFragments.size
            adapter = HnTabPagerLazyAdapter(
                childFragmentManager,
                mFragments,
                mTitles
            )
            currentItem = 0
            addOnPageChangeListener(object : ViewPager.OnPageChangeListener {
                override fun onPageScrolled(position: Int, positionOffset: Float, positionOffsetPixels: Int) {}
                override fun onPageSelected(position: Int) {
                    tvSearch.visible(position != 0)
                    setCheckTitle(position)
                }

                override fun onPageScrollStateChanged(state: Int) {}
            })
            mSlidTab.setViewPager(this)
            setCheckTitle(0)
        }

    }

    private fun setCheckTitle(position: Int) {
        if (mActivity == null || mActivity.isFinishing) {
            return
        }
        try {
            for (i in mTitles.indices) {
                if (i == position) {
                    setTabTextStateTitle(position, true)
                } else {
                    setTabTextStateTitle(i, false)
                }
            }
        } catch (e: Exception) {
        }
    }

    private fun setTabTextStateTitle(position: Int, isCheck: Boolean) {
        val titleView = mSlidTab.getTitleView(position)
        if (titleView != null) {
            titleView.textSize = if (isCheck) 16.toFloat() else 14.toFloat()
            titleView.typeface = if (isCheck) Typeface.defaultFromStyle(Typeface.BOLD) else Typeface.defaultFromStyle(Typeface.NORMAL)
        }
    }

    fun musicAddToMySheet(listBean: HnMusicListUserModel.DBean.ListBean) {
        if (mFragments.isNotEmpty() && mFragments[0] is HnMusicMyFragment) {
            (mFragments[0] as HnMusicMyFragment).addMusicToTop(listBean)
        }
    }

    companion object {

        fun getInstance(): HnMusicHomeDialog =
                HnMusicHomeDialog(
                        DialogBuilder()
                                .setHeight(440)
                                .setShowBottomEnable(true)
                                .setResId(R.layout.dialog_music_home)
                )
    }

    fun killMySelf() {
        dismissAllowingStateLoss()
    }
}