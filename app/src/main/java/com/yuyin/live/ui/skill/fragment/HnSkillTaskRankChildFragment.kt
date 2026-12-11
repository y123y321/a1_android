package com.yuyin.live.ui.skill.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.hn.library.base.BaseRequestStateListener
import com.hn.library.base.HnViewPagerBaseFragment
import com.hn.library.loadstate.HnLoadingLayout
import com.hn.library.recycler.HnLinearLayoutManager
import com.hn.library.refresh.PtrDefaultHandler
import com.hn.library.refresh.PtrFrameLayout
import com.hn.library.utils.HnToastUtils
import com.reslibrarytwo.model.HnSkillDotRankModel
import com.yuyin.live.R
import com.yuyin.live.ui.skill.activity.HnSkillTaskActivity
import com.yuyin.live.ui.skill.adapter.HnSkillTaskRankChildAdapter
import com.yuyin.live.biz.HnSkillBiz
import com.hn.library.ext.no
import com.hn.library.ext.otherwise
import com.hn.library.ext.yes
import kotlinx.android.synthetic.main.fragment_skill_task_rank_child.*
import java.lang.Exception

/**
 * @Author: weijun
 * @Date: 2021/4/22 9:38
 * @Description: 陪玩任务排行榜
 */
class HnSkillTaskRankChildFragment : HnViewPagerBaseFragment(),BaseRequestStateListener{

    private val mSkillBiz by lazy { HnSkillBiz(mActivity).apply { setListener(this@HnSkillTaskRankChildFragment) } }
    private val isDay by lazy { arguments?.getInt("position", 0) == 0 }
    private val mAdapter by lazy { HnSkillTaskRankChildAdapter(ArrayList()) }

    override fun getContentViewId(): Int = R.layout.fragment_skill_task_rank_child

    override fun initView(inflater: LayoutInflater?, container: ViewGroup?, savedInstanceState: Bundle?) {

    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        initRefresh()
        mRecycler?.apply {
            layoutManager = HnLinearLayoutManager(
                mActivity,
                LinearLayoutManager.VERTICAL,
                false
            )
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
                    }catch (e:Exception){}
                }

                override fun onScrolled(recyclerView: RecyclerView, dx: Int, dy: Int) {
                    super.onScrolled(recyclerView, dx, dy)
                    isScrollToTop = dy > 0
                }
            })
        }
    }

    private fun initRefresh() {
        mLoadingLayout?.apply {
            status = HnLoadingLayout.Loading
            setOnReloadListener {
                status = HnLoadingLayout.Loading
                fetchData()
            }
        }
        mSpring?.apply {
            mode = PtrFrameLayout.Mode.NONE
            setPtrHandler(object : PtrDefaultHandler() {
                override fun onRefreshBegin(frame: PtrFrameLayout) {
                    fetchData()
                }
            })
        }
    }

    override fun fetchData() {

        mSkillBiz.getSkillDotRank(isDay)
    }

    companion object{
        fun newInstance(isDay: Boolean) : HnSkillTaskRankChildFragment = HnSkillTaskRankChildFragment()
    }
    override fun requesting() {}
    override fun requestSuccess(type: String?, response: String?, obj: Any?) {
        (mActivity == null || mActivity.isFinishing).no {
            when (type) {
                mSkillBiz.SkillDotRank -> {
                    mLoadingLayout.status = HnLoadingLayout.Success
                    (obj as HnSkillDotRankModel).let {
                        (it.d == null || it.d.list == null).no {
                            mAdapter.apply {
                                setList(it.d.list)
                                (data.size <= 0).yes {
                                    setEmptyView(layoutInflater.inflate(R.layout.layout_empty_page,null))
                                }
                            }
                            (mActivity is HnSkillTaskActivity).yes {
                                (mActivity as HnSkillTaskActivity).mMyRankInfo.add(it.d.user_info)
                                (mActivity as HnSkillTaskActivity).updateMyRank(it.d.user_info)
                            }
                        }.otherwise {
                            mAdapter.apply {
                                (data.size <= 0).yes {
                                    setEmptyView(layoutInflater.inflate(R.layout.layout_empty_page,null))
                                }
                            }
                        }
                    }
                }
                else -> { }
            }
        }
    }

    override fun requestFail(type: String?, code: Int, msg: String?) {
        (mActivity == null || mActivity.isFinishing).no {
            (msg == "").no{ HnToastUtils.showBottomToast(msg) }
        }
    }
}