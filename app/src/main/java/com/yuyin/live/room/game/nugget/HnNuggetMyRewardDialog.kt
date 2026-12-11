package com.yuyin.live.room.game.nugget

import android.os.Bundle
import android.view.View
import android.widget.ImageView
import android.widget.LinearLayout
import androidx.recyclerview.widget.RecyclerView
import com.hn.library.base.BaseRequestStateListener
import com.hn.library.loadstate.HnLoadingLayout
import com.hn.library.recycler.HnLinearLayoutManager
import com.yuyin.live.R
import com.yuyin.live.biz.HnNuggetBiz
import com.yuyin.live.base.dialog.BaseDialogFragment
import com.yuyin.live.base.dialog.DialogBuilder
import com.hn.library.ext.onClick
import com.hn.library.ext.setResBackground
import com.hn.library.ext.toast
import com.hn.library.ext.visible
import com.yuyin.live.room.game.nugget.adapter.HnNuggetMyRewardLogAdapter
import com.yuyin.live.room.game.nugget.model.HnNuggetMyRewardLogModel

/**
 * @Author: weijun
 * @Date: 2021/8/16 9:47
 * @Description:
 */
class HnNuggetMyRewardDialog : BaseDialogFragment, BaseRequestStateListener {

    constructor()
    constructor(dialogBuilder: DialogBuilder) : super(dialogBuilder)

    private val mBiz by lazy { HnNuggetBiz().apply { setListener(this@HnNuggetMyRewardDialog) } }
    private val mIsLuck by lazy { arguments?.getBoolean(PARAM_IS_LUCK,false) ?: false }
    private val mAdapter by lazy { HnNuggetMyRewardLogAdapter(mIsLuck) }

    private lateinit var ivEmpty:ImageView
    private lateinit var loadingLayout:HnLoadingLayout

    override fun initView(rootView: View?) {
        rootView?.apply {
            ivEmpty = findViewById(R.id.ivEmpty)
            loadingLayout = findViewById(R.id.loadingLayout)
            loadingLayout.apply {
                setLoadingImg(R.drawable.icon_gif_loading_nugget)
                setLoadViewState(HnLoadingLayout.Loading,loadingLayout)
            }

            if (mIsLuck){
//                findViewById<LinearLayout>(R.id.llRootView).setResBackground(R.drawable.icon_nugget_reward_bg)
//                findViewById<ImageView>(R.id.ivBack).setImageResource(R.drawable.icon_nugget_reward_luck_back)
//                findViewById<ImageView>(R.id.ivTitle).setImageResource(R.drawable.icon_nugget_reward_luck_title)
                findViewById<LinearLayout>(R.id.llRootView).setResBackground(R.drawable.icon_dream_reward_bg)
                findViewById<ImageView>(R.id.ivBack).setImageResource(R.drawable.icon_nugget_reward_dream_back)
                findViewById<ImageView>(R.id.ivTitle).setImageResource(R.drawable.icon_nugget_reward_dream_title)

            }else{
                findViewById<LinearLayout>(R.id.llRootView).setResBackground(R.drawable.icon_dream_reward_bg)
                findViewById<ImageView>(R.id.ivBack).setImageResource(R.drawable.icon_nugget_reward_dream_back)
                findViewById<ImageView>(R.id.ivTitle).setImageResource(R.drawable.icon_nugget_reward_dream_title)
            }
            findViewById<ImageView>(R.id.ivBack).onClick { dismissAllowingStateLoss() }
            findViewById<RecyclerView>(R.id.rvReward).apply {
                layoutManager =
                    HnLinearLayoutManager(mActivity)
                adapter = mAdapter
            }
            mBiz.getMyHistoryLog(mIsLuck)
        }
    }

    companion object{

        private const val PARAM_IS_LUCK = "PARAM_IS_LUCK"

        fun getInstance(isLuck:Boolean,dialogHeight:Int): HnNuggetMyRewardDialog =
                HnNuggetMyRewardDialog(
                        DialogBuilder()
                                .setHeight(dialogHeight)
                                .setShowBottomEnable(true)
                                .setResId(R.layout.dialog_nugget_my_reward)
                ).apply {
                    arguments = Bundle().apply { putBoolean(PARAM_IS_LUCK,isLuck) }
                }
    }

    override fun requesting() {

    }

    override fun requestSuccess(type: String?, response: String?, obj: Any?) {
        if (mActivity == null || mActivity.isFinishing) return
        if (mBiz.NuggetMyRewardLog == type){
            loadingLayout.setLoadViewState(HnLoadingLayout.Success,loadingLayout)
            (obj as HnNuggetMyRewardLogModel?)?.d?.apply {
                list?.apply {
                    mAdapter.setList(this)
                    showEmptyView()
                } ?: apply { showEmptyView() }
            } ?: apply{ showEmptyView() }
        }
    }

    private fun showEmptyView(){
        if (mAdapter.data.isEmpty()){
            ivEmpty.setImageResource(if (mIsLuck) R.drawable.icon_nugget_my_reward_log_empty_dream else R.drawable.icon_nugget_my_reward_log_empty_dream)
            ivEmpty.visible(true)
        }else{
            ivEmpty.visible(false)
        }
    }

    override fun requestFail(type: String?, code: Int, msg: String?) {
        if (mActivity == null || mActivity.isFinishing) return
        msg?.toast()
        loadingLayout.setLoadViewState(HnLoadingLayout.Success,loadingLayout)
        showEmptyView()
    }
}