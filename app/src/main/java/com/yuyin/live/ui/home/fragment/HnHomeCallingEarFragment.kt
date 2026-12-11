package com.yuyin.live.ui.home.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import com.hn.library.base.BaseFragment
import com.hn.library.svga.loadSVGAFromAssets
import com.hn.library.utils.DateUtils
import com.opensource.svgaplayer.SVGAImageView
import com.reslibrarytwo.model.HnSkillOrderPayResultModel
import com.yuyin.live.R
import com.yuyin.live.ui.home.EarCallUtil
import com.yuyin.live.ui.home.activity.HnHomeNowCallEarActivity
import com.hn.library.ext.onClick
import com.hn.library.ext.visible

/**
 * @Author: weijun
 * @Date: 2021/6/23 11:53
 * @Description: 正在召唤达人
 */
class HnHomeCallingEarFragment :BaseFragment() {

    private lateinit var tvCountDown:TextView
    private lateinit var tvCallEar:TextView
    private lateinit var tvRetry:TextView
    private lateinit var svgaCalling:SVGAImageView
    private lateinit var svgaFail:SVGAImageView

    override fun getContentViewId(): Int = R.layout.fragment_home_calling_ear

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        tvCountDown = view.findViewById(R.id.tvCountDown)
        tvCallEar = view.findViewById(R.id.tvCallEar)
        tvRetry = view.findViewById(R.id.tvRetry)
        svgaCalling = view.findViewById(R.id.svgaCalling)
        svgaFail = view.findViewById(R.id.svgaFail)
        tvRetry.onClick {
            tvCountDown.visible(false)
            tvCallEar.visible(false)
            tvRetry.visible(false)
            svgaFail.visible(false)
            (mActivity as HnHomeNowCallEarActivity).getReleaseData()
        }

        loadSVGAFromAssets(svgaCalling, "svga_ear_calling.svga", complete = { videoItem ->
            svgaCalling.apply {
                setVideoItem(videoItem)
                stepToFrame(0, true)
            }
        })

        loadSVGAFromAssets(svgaFail, "svga_ear_call_fail.svga", complete = { videoItem ->
            svgaFail.apply {
                setVideoItem(videoItem)
                stepToFrame(0, true)
            }
        })
    }

    fun showCallingView(model: HnSkillOrderPayResultModel.DBean) {
        model.apply {
            svgaCalling.visible(true)
            tvCountDown.visible(true)
            tvCallEar.visible(true)
            tvRetry.visible(false)
            svgaFail.visible(false)
            mActivity?.let { act ->
                (act as HnHomeNowCallEarActivity).setTitleText("")
                act.showCancelBtn(true)
            }
            tvCallEar.text = "正在为你召唤达人"
            EarCallUtil.startCountDown(wait_accept_duration.toLong(), {
                tvCountDown.text = "倒计时 ${DateUtils.secondToTime(wait_accept_duration.toLong() - it)}"
                EarCallUtil.listener?.onCallingCountDown(wait_accept_duration.toLong(),it)
                //如果已经有人抢单了，更新calledfragment的倒计时
                mActivity?.let { act ->
                    (act as HnHomeNowCallEarActivity).updateCalledFragmentTimeCount("倒计时 ${DateUtils.secondToTime(wait_accept_duration.toLong() - it)}")

                }
            }, {
                mActivity?.let { act ->
                    (act as HnHomeNowCallEarActivity).setTitleText("挑选喜欢的达人~~")
                    if (act.havePigOrderReceiving()){
                        //倒计时结束有人接单，开始选人倒计时
                        act.startConfirmStep()
                        EarCallUtil.listener?.onCallingComplete(1)
                    }else{
                        //倒计时结束 无人接单
                        EarCallUtil.listener?.onCallingComplete(0)
                    }
                }
            })
        }
    }

    fun updateCallingEnd(){
        svgaCalling.visible(false)
        tvRetry.visible(true)
        svgaFail.visible(true)
        tvCallEar.text = "达人在来的路上跑丢了"
        tvCountDown.text = "(ˉ▽ˉ；)..."
        EarCallUtil.mCallStatus = false
        EarCallUtil.listener?.onCallFinish()
    }

    override fun initView(inflater: LayoutInflater?, container: ViewGroup?, savedInstanceState: Bundle?) {}
    override fun initData() {}

}