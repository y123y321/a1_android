package com.yuyin.live.ui.fansgroup

import android.app.Activity
import android.content.Intent
import android.graphics.Typeface
import android.os.Bundle
import android.text.TextUtils
import android.widget.RelativeLayout
import android.widget.TextView
import com.hn.library.base.BaseActivity
import com.hn.library.base.BaseRequestStateListener
import com.hn.library.control.HnUserControl
import com.hn.library.utils.HnToastUtils
import com.reslibrarytwo.model.HnFansGroupInfoModel
import com.reslibrarytwo.model.HnFansGroupJoinModel
import com.reslibrarytwo.model.HnFansGroupRankModel
import com.reslibrarytwo.model.HnFansGroupStateModel
import com.yuyin.live.R
import com.yuyin.live.biz.HnFansGroupBiz
import com.hn.library.ext.*
import com.hn.library.fresco.setControllerDefUrl
import com.hn.library.utils.HnLevelUtil
import com.yuyin.live.ui.fansgroup.dialog.HnFansGroupUserNotJoinDialog
import com.yuyin.live.ui.fansgroup.fragment.HnFansGroupRankChildFragment
import kotlinx.android.synthetic.main.activity_hn_fans_group_rank.*

class HnFansGroupRankActivity : BaseActivity() ,BaseRequestStateListener{

    private lateinit var rlFans:RelativeLayout
    private lateinit var tvFansName:TextView
    private lateinit var tvFansLevel:TextView
    private val userId by lazy { intent?.getStringExtra(USER_ID) ?: let { "0" } }
    private val userName by lazy { intent?.getStringExtra(USER_NAME) ?: let { "" } }
    private val mFansBiz by lazy { HnFansGroupBiz(this).apply { setListener(this@HnFansGroupRankActivity) } }
    private val mChildFragment by lazy { HnFansGroupRankChildFragment.getInstance(userId) }

    override fun getContentViewId(): Int = R.layout.activity_hn_fans_group_rank

    override fun onCreateNew(savedInstanceState: Bundle?) {
        setColorStatue(R.color.main_color, true)
        setShowTitleBar(false)

        initTitleBar()
        initView()
        ivHeader.setControllerDefUrl( HnUserControl.getInstance().userAvatar)
        tvMyName.text = HnUserControl.getInstance().userName
        rlBottom.visible(!HnUserControl.getInstance().isMe(userId))
        tvJoinFansGroup.onClick { mFansBiz.getFansGroupInfo(userId) }
        supportFragmentManager
                .beginTransaction()
                .replace(R.id.flRank, mChildFragment)
                .commitAllowingStateLoss()
    }

    private fun initTitleBar() {
        ivBack?.onClick { finish() }
        tvEyes?.onClick { mFansBiz.openOrCloseFansGroup(userId) }
    }

    private fun initView() {
        rlFans = findViewById(R.id.rlFans)
        tvFansName = findViewById(R.id.tvFansName)
        tvFansLevel = findViewById(R.id.tvFansLevel)


        tvFansLevel.typeface = Typeface.createFromAsset(assets, "fonts/DIN_Alternate_Bold.ttf")
    }

    fun hideEyes(){
        tvEyes?.visible(false)
    }

    fun updateMineData(dBean: HnFansGroupRankModel.DBean) {
        dBean.apply {
            tvMyRank.text = ("Y" == my_exists_flg).yes { my_rank }.otherwise { "-" }
            tvJoinFansGroup.visible("Y" != my_exists_flg)
            rlFans.visible("Y" == my_exists_flg)
            tvMyHeart.visible("Y" == my_exists_flg)
            tvMyHeart.text = my_value
            tvFansName.text = group_name
            tvFansLevel.text = my_level


            if(my_level.isNotEmpty()){
                HnLevelUtil.setFansGroupBg(rlFans, tvFansLevel,my_level.toInt())
            }
            ("Y" == my_exists_flg).yes {
                ("Y" == my_show).yes {
                    tvMyName.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.icon_fans_group_eye_open, 0)
                    tvEyes.setCompoundDrawablesWithIntrinsicBounds(R.drawable.icon_fans_group_eye_open, 0, 0, 0)
                } .otherwise {
                    tvMyName.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.icon_fans_group_eye_close, 0)
                    tvEyes.setCompoundDrawablesWithIntrinsicBounds(R.drawable.icon_fans_group_eye_close, 0, 0, 0)
                }
            }.otherwise {
                tvMyName.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0)
            }
        }
    }

    override fun getInitData() {}

    companion object{
        const val USER_ID = "user_id"
        const val USER_NAME = "user_name"
        fun actionStart(activity: Activity, userId: String,nickName: String){
            activity.startActivity(
                    Intent(activity, HnFansGroupRankActivity::class.java)
                            .putExtras(USER_ID to userId,USER_NAME to nickName)
            )
        }
    }

    override fun requesting() {
        (isFinishing).no { showDoing("",null) }
    }

    override fun requestSuccess(type: String?, response: String?, obj: Any?) {
        (isFinishing).no {
            done()
            when (type){
                mFansBiz.FansGroupRankHide -> {
                    (obj as HnFansGroupStateModel?)?.d?.apply {
                        ("Y" == flg).yes {
                            tvMyName?.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.icon_fans_group_eye_open, 0)
                            tvEyes.setCompoundDrawablesWithIntrinsicBounds(R.drawable.icon_fans_group_eye_open, 0, 0, 0)
                        }.otherwise {
                            tvMyName?.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.icon_fans_group_eye_close, 0)
                            tvEyes?.setCompoundDrawablesWithIntrinsicBounds(R.drawable.icon_fans_group_eye_close, 0, 0, 0)
                        }
                        mChildFragment.getData()
                    }
                }
                mFansBiz.FansGroupInfo -> {
                    (obj as HnFansGroupInfoModel?)?.d?.apply {
                        HnFansGroupUserNotJoinDialog
                                .newInstance(
                                        group_info,
                                        HnUserControl.getInstance().isMe(userId),
                                        user_coin,
                                        fans_group_desc_url,
                                        userName
                                )
                                .setOnJoinFansGroupListener(object :HnFansGroupUserNotJoinDialog.OnJoinFansGroupListener{
                                    override fun joinSuccess(d: HnFansGroupJoinModel.DBean?) {
                                        HnToastUtils.showBottomToast("加入成功！")
                                        supportFragmentManager.fragments.let {
                                            (it.size > 0 && it[0] is HnFansGroupRankChildFragment).yes {
                                                (it[0] as HnFansGroupRankChildFragment).getData()
                                            }
                                        }
                                    }
                                    override fun onDismiss() {}
                                })
                                .show(supportFragmentManager, "")
                    }
                }
                else -> {}
            }
        }
    }

    override fun requestFail(type: String?, code: Int, msg: String?) {
        (isFinishing).no {
            done()
            (TextUtils.isEmpty(msg)).no { HnToastUtils.showBottomToast(msg) }
        }
    }
}
