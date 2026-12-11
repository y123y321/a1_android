package com.yuyin.live.ui.skill.activity

import com.hn.library.utils.HnColorfulNicknameUtil

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.text.TextUtils
import android.view.View
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.viewpager.widget.ViewPager
import com.hn.library.base.BaseActivity
import com.hn.library.base.HnViewPagerBaseFragment
import com.hn.library.base.adapter.BaseViewHolder
import com.hn.library.base.adapter.CommRecyclerAdapter
import com.hn.library.config.HnUrl
import com.hn.library.config.NetConstant
import com.hn.library.control.HnUserControl
import com.hn.library.okgocallback.JsonCallback
import com.hn.library.progressbar.progress.MagicProgressBar
import com.hn.library.recycler.HnLinearLayoutManager
import com.hn.library.utils.HnToastUtils
import com.lzy.okgo.OkGo
import com.reslibrarytwo.bean.HnTabCateBean
import com.reslibrarytwo.model.*
import com.yuyin.live.R
import com.yuyin.live.ui.tab.HnTabPagerLazyAdapter
import com.hn.library.ext.onClick
import com.hn.library.ext.yes
import com.hn.library.fresco.setControllerDefUrlNoPlace
import com.yuyin.live.ui.skill.fragment.HnSkillTaskRankChildFragment
import kotlinx.android.synthetic.main.activity_hn_skill_task.*
import kotlin.properties.Delegates

class HnSkillTaskActivity : BaseActivity() {

    val mMyRankInfo = arrayListOf<HnSkillDotRankModel.DBean.UserInfoBean>()
    private lateinit var mViewPager: ViewPager
    private val mTaskData: ArrayList<HnSkillMyTaskModel.DBean.ListBean> by Delegates.observable(ArrayList()){ _, _, _ -> }
    private val mAdapter: CommRecyclerAdapter by lazy {
        val adapter = object : CommRecyclerAdapter() {
            override fun onBindView(holder: BaseViewHolder, position: Int) {
                if (position >= mTaskData.size) return
                mTaskData[position].apply {
                    holder.apply {
                        if (!TextUtils.isEmpty(id)) {
                            getView<TextView>(R.id.mTvGet).apply {
                                when (technician_task_status.toInt()) {
                                    0 -> {
                                        text = "待完成"
                                        background = ContextCompat.getDrawable(this@HnSkillTaskActivity, R.drawable.shape_bg_ccc_radius_14)
                                    }
                                    1 -> {
                                        text = "领取"
                                        background = ContextCompat.getDrawable(this@HnSkillTaskActivity, R.drawable.shape_main_max)
                                        onClick(1000) {
                                            if (position >= mTaskData.size) return@onClick
                                            getSkillTaskReward(mTaskData[position].id, position)
                                        }
                                    }
                                    2 -> {
                                        text = "已领取"
                                        background = ContextCompat.getDrawable(this@HnSkillTaskActivity, R.drawable.shape_main_max_t50)
                                    }
                                }
                            }

                            setTextViewText(R.id.mTvTitle, "$technician_task_name($technician_task_complete_number/$technician_task_number)")
                            setTextViewText(R.id.mTvContent, technician_task_name)
                            setTextViewText(R.id.mTvIntegral, technician_task_reward)
                            (technician_task_complete_number.toFloat() / technician_task_number.toFloat()).let {
                                when {
                                    it <= 0 -> (holder.getView<View>(R.id.mProgressRb) as MagicProgressBar).percent = 0f
                                    it <= 1 -> (holder.getView<View>(R.id.mProgressRb) as MagicProgressBar).percent = it
                                    else -> (holder.getView<View>(R.id.mProgressRb) as MagicProgressBar).percent = 1f
                                }
                            }

                        }

                    }
                }
            }
            override fun getLayoutID(position: Int): Int = R.layout.adapter_skill_manitor_exclusive
            override fun getItemCount(): Int = mTaskData.size
        }
        adapter
    }

    override fun getContentViewId(): Int = R.layout.activity_hn_skill_task

    override fun onCreateNew(savedInstanceState: Bundle?) {
        setColorStatue(R.color.main_color, true)
        setToolbarColor(R.color.main_color)
        setContentLayoutColor(R.color.main_color)
        setSwipeBackEnable(true)
        setShowBack()
        title = "陪伴任务"
        setShowSubTitle(true)
        mSubtitle?.apply {
            text = "收益明细"
            onClick { openActivity(HnSkillIncomeLogActivity::class.java) }
        }

        mViewPager = findViewById(R.id.mViewPager)
        initRvDailyTask()
        initSlideTab()
        initMyRank()
    }

    private fun initMyRank() {
        ivMyHeader.setControllerDefUrlNoPlace(HnUserControl.getInstance().userAvatar)
        tvMyName.text = HnUserControl.getInstance().userName
    }

    private fun initSlideTab() {
        val fragments = ArrayList<HnViewPagerBaseFragment>().run {
            add(HnSkillTaskRankChildFragment.newInstance(true))
            add(HnSkillTaskRankChildFragment.newInstance(false))
            this
        }
        mViewPager.apply vp@{
            offscreenPageLimit = 2
            adapter = HnTabPagerLazyAdapter(
                supportFragmentManager,
                fragments,
                ArrayList<HnTabCateBean>().run {
                    add(HnTabCateBean("0", "日榜"))
                    add(HnTabCateBean("0", "周榜"))
                    this
                })
            mSlidTitleTab?.apply {
                setViewPager(this@vp)
                currentTab = 0
            }
            addOnPageChangeListener(object :ViewPager.OnPageChangeListener{
                override fun onPageScrolled(position: Int, positionOffset: Float, positionOffsetPixels: Int) {}
                override fun onPageSelected(position: Int) {
                    //更新我的
                    (mMyRankInfo.size >= 2 && position < mMyRankInfo.size).yes {
                        updateMyRank(mMyRankInfo[position])
                    }
                }
                override fun onPageScrollStateChanged(state: Int) {}
            })
        }
    }

    private fun initRvDailyTask() {
        mRecyclerDailyTask.apply {
            layoutManager = object : HnLinearLayoutManager(this@HnSkillTaskActivity, VERTICAL, false) {
                override fun canScrollVertically(): Boolean {
                    return false
                }
            }
            adapter = mAdapter
        }
    }

    override fun getInitData() {
        getTaskData()
    }

    @Synchronized
    fun getSkillTaskReward(taskId: String?, position: Int) {
        if (TextUtils.isEmpty(taskId)) return
        OkGo.post<BaseResponseModel>(NetConstant.setHttpUrl(HnUrl.V3_TECHNICIAN_RECEIVE_TASK))
                .params("task_id", taskId)
                .isMultipart(true)
                .execute(object : JsonCallback<BaseResponseModel?>() {
                    override fun onRequestSuccess(model: BaseResponseModel?, response: String) {
                        if (isFinishing || position >= mTaskData.size) return
                        mTaskData[position].technician_task_status = "2"
                        mAdapter.notifyItemChanged(position)
                    }

                    override fun onRequestFailure(code: Int, msg: String) {
                        if (isFinishing) return
                        if (!TextUtils.isEmpty(msg)) {
                            HnToastUtils.showCenterToast(msg)
                        }
                    }
                })
    }

    private fun getTaskData() {
        OkGo.post<HnSkillMyTaskModel>(NetConstant.setHttpUrl(HnUrl.V3_TECHNICIAN_TASK_LIST))
                .isMultipart(true)
                .execute(object : JsonCallback<HnSkillMyTaskModel?>() {
                    override fun onRequestSuccess(model: HnSkillMyTaskModel?, response: String) {
                        if (isFinishing) return
                        if (model == null || model.d == null) return
                        mTaskData.clear()
                        mTaskData.addAll(model.d.list)
                        mAdapter.notifyDataSetChanged()
                    }

                    override fun onRequestFailure(errCode: Int, msg: String) {
                        if (isFinishing) return
                        HnToastUtils.showToastShort(msg)
                    }
                })
    }

    fun updateMyRank(userInfo: HnSkillDotRankModel.DBean.UserInfoBean?) {
        userInfo?.apply {
            tvMyRank?.text = ranking
            ivMyHeader?.let { ivMyHeader.setControllerDefUrlNoPlace(user_avatar) }
            tvYuan?.text = "${total_dot}元"
            tvMyName?.text = HnColorfulNicknameUtil.buildNickname(user_nickname, user_colorful_nickname)
        }

    }

    companion object{
        fun actionStart(activity: Activity){
            activity.startActivity(
                    Intent(activity, HnSkillTaskActivity::class.java)
            )
        }
    }
}
