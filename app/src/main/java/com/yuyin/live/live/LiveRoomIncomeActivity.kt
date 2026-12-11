package com.yuyin.live.live

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.view.animation.AnimationUtils
import android.view.animation.LinearInterpolator
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.hn.library.base.BaseActivity
import com.hn.library.base.BaseRequestStateListener
import com.hn.library.control.HnAppConfigUtil
import com.hn.library.recycler.HnLinearLayoutManager
import com.hn.library.utils.DateUtils
import com.hn.library.utils.HnLogUtils
import com.hn.library.utils.HnToastUtils
import com.reslibrarytwo.model.HnLiveRoomIncomeModel
import com.yuyin.live.R
import com.yuyin.live.biz.HnRoomBiz
import com.hn.library.ext.*
import com.yuyin.live.live.adapter.HnLiveRoomIncomeChildAdapter
import kotlinx.android.synthetic.main.activity_live_room_income.*
import kotlinx.android.synthetic.main.adapter_live_room_income_item.*

class LiveRoomIncomeActivity : BaseActivity(),BaseRequestStateListener {

    private val mMaxCheckNum = 2//最大可以往前查看的月份数量
    private var mCheckNum = 2
    private val mRoomBiz:HnRoomBiz by lazy { HnRoomBiz(this).apply { setListener(this@LiveRoomIncomeActivity) } }
    private val roomId by lazy { intent?.getStringExtra(ROOM_ID) ?: "" }
//    private val organizationflg by lazy { intent?.getStringExtra(ORGANIZATIONFLG) ?: "" }

    private var mCurrentMonth by notNull<Int>()
    private var mCurrentYear by notNull<Int>()
    private val mAdapter by lazy { HnLiveRoomIncomeChildAdapter().apply { setEmptyView(layoutInflater.inflate(R.layout.common_empty_layout,null)) } }

    override fun getContentViewId(): Int = R.layout.activity_live_room_income

    override fun onCreateNew(savedInstanceState: Bundle?) {
        setMainColorTitleBar()
        title = "房间流水"
        setShowBack(true)
        tvCoinName.text = "总流水（${HnAppConfigUtil.getCoinName()}）"
        initIncomeRv()
        mCurrentMonth = DateUtils.getCurrentDateMonth()
        mCurrentYear = DateUtils.getCurrentDateYear()
        initEvent()
    }

    private fun initEvent() {
        ivRefresh?.onClick {
            ivRefresh?.startAnimation(AnimationUtils.loadAnimation(this, R.anim.anim_rotate_from_self).apply { interpolator = LinearInterpolator() })
            mCheckNum = mMaxCheckNum
            getInitData()
        }
        ivToLeft?.onClick {
            try {
                mCheckNum--
                (mCheckNum < 0).yes {
                    mCheckNum = 0
                    HnToastUtils.showBottomToast("最多只能查询${mMaxCheckNum + 1}个月的数据哦~")
                }.otherwise {
                    //2021-05  2021-01 2020-12 2020-11
                    mCurrentMonth--
                    when{
                        mCurrentMonth < 0 -> { HnToastUtils.showBottomToast("出错啦，请稍后再试~") }
                        mCurrentMonth == 0 -> {
                            mCurrentYear--
                            mCurrentMonth = 12
                        }
                        mCurrentMonth > 0 -> { }
                    }
                    getData("$mCurrentYear-${(mCurrentMonth < 10).yes { "0${mCurrentMonth}" }.otherwise { mCurrentMonth }}-01")
                }
            }catch (e: Exception){
                HnToastUtils.showBottomToast("系统出错啦，请稍后再试~")
            }
        }
        ivToRight?.onClick {
            try {
                mCheckNum++
                (mCheckNum > mMaxCheckNum).yes {
                    mCheckNum--
                    HnToastUtils.showBottomToast("还没有到下个月哦~")
                }.otherwise {
                    //2021-11  2021-12 2022-01 2022-02
                    mCurrentMonth++
                    when{
                        mCurrentMonth <= 0 -> { HnToastUtils.showBottomToast("出错啦，请稍后再试~") }
                        mCurrentMonth > 12 -> {
                            mCurrentYear++
                            mCurrentMonth -= 12
                        }
                    }
                    getData("$mCurrentYear-${(mCurrentMonth < 10).yes { "0${mCurrentMonth}" }.otherwise { mCurrentMonth }}-01")
                }
            }catch (e: Exception){
                HnToastUtils.showBottomToast("系统出错啦，请稍后再试~")
            }
        }
    }

    private fun initIncomeRv() {
        rvIncomeInfo.apply {
            layoutManager = object :
                HnLinearLayoutManager(this@LiveRoomIncomeActivity, LinearLayoutManager.VERTICAL, false){
                override fun canScrollHorizontally(): Boolean = false
            }
            adapter = mAdapter
            addOnScrollListener(object : RecyclerView.OnScrollListener(){
                private var isScrollToTop = false
                override fun onScrollStateChanged(recyclerView: RecyclerView, newState: Int) {
                    super.onScrollStateChanged(recyclerView, newState)
                    try {
                        (layoutManager as HnLinearLayoutManager).apply {
                            (findFirstCompletelyVisibleItemPosition() == 0).yes {
                                isNestedScrollingEnabled = !isScrollToTop
                            }.otherwise {
                                (findLastCompletelyVisibleItemPosition() == mAdapter.itemCount-1).yes {
                                    isNestedScrollingEnabled = isScrollToTop
                                }.otherwise {
                                    isNestedScrollingEnabled = true
                                }
                            }
                        }
                    }catch (e: java.lang.Exception){}
                }

                override fun onScrolled(recyclerView: RecyclerView, dx: Int, dy: Int) {
                    super.onScrolled(recyclerView, dx, dy)
                    isScrollToTop = dy > 0
                }
            })
        }
    }

    override fun getInitData() {
        getData("")
    }

    private fun getData(date: String){
        showDoing("liveRoomIncome", null)
        HnLogUtils.e("", "直播房收益请求时间：$date")
        mRoomBiz.getLiveRoomIncomeData(roomId, date)
    }

    companion object{
        const val ROOM_ID = "roomId"
//        const val ORGANIZATIONFLG = "organization_flg"

        fun actionStart(activity: Activity, roomId: String){
            activity.startActivity(
                    Intent(activity, LiveRoomIncomeActivity::class.java)
                            .putExtras(ROOM_ID to roomId)
//                            .putExtras(ORGANIZATIONFLG to organizationflg)

            )
        }
    }

    override fun requesting() {

    }

    override fun requestSuccess(type: String?, response: String?, obj: Any?) {
        (isFinishing).no {
            ivRefresh?.clearAnimation()
            done()
            (obj as HnLiveRoomIncomeModel).d.apply d@{
                year_month.split("-").apply {
                    mCurrentYear = this[0].toInt()
                    mCurrentMonth = this[1].toInt()
                }
                tvTotalCoin.text = total_live_dot
                tvTodayIncome.text = today_live_dot
                tvTodayTime.text = DateUtils.secondToTime(today_live_duration.toLong())
                tvYesterdayIncome.text = yesterday_live_dot
                tvYesterdayTime.text = DateUtils.secondToTime(yesterday_live_duration.toLong())
                tvDateTitle.text = "${mCurrentYear}年${mCurrentMonth}月"
                tvTotalIncome.text = month_total_dot
                tvNowDay.text = "${online_day_number}天"
                tvGetDays.text = "${accomplish_day_number}天"
                mAdapter.setList(month_list)
            }
        }
    }

    override fun requestFail(type: String?, code: Int, msg: String?) {
        (isFinishing && msg == null && msg == "").no {
            ivRefresh?.clearAnimation()
            done()
            HnToastUtils.showBottomToast(msg)
        }
    }
}
