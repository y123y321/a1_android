package com.yuyin.live.ui.setting.activity

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import com.hn.library.base.BaseActivity
import com.hn.library.base.BaseRequestStateListener
import com.hn.library.okgocallback.HnHashMap
import com.hn.library.recycler.HnLinearLayoutManager
import com.hn.library.utils.HnToastUtils
import com.reslibrarytwo.model.HnSkillSayHiModel
import com.yuyin.live.R
import com.yuyin.live.ui.setting.adapter.HnSayHelloEditAdapter
import com.yuyin.live.biz.HnSayHiBiz
import com.yuyin.live.ui.setting.dialog.HnEditSayHelloDialog
import com.yuyin.live.ui.setting.dialog.HnEditSayHelloSoundDialog
import com.yuyin.live.ui.setting.dialog.HnSettingChooseSayHelloDialog
import com.hn.library.ext.no
import com.hn.library.ext.otherwise
import com.hn.library.ext.yes
import kotlinx.android.synthetic.main.activity_hn_edit_say_hello.*
import java.lang.Exception


//设置 打招呼
class HnEditSayHelloActivity : BaseActivity(),BaseRequestStateListener {

    private val MAX_COUNT = 5 //最大数量
    private val mSayHiBiz by lazy { HnSayHiBiz(this).apply { setListener(this@HnEditSayHelloActivity) } }
    private var mAutoChatUpFlg = "N"

    private val mGirlAdapter by lazy {
        HnSayHelloEditAdapter().apply {
            setOnItemChildClickListener { adapter, view, position ->
                (position >= data.size || 0 == data[position].id).no{
                    when(view.id){
                        R.id.tvStatus -> data[position].apply { ("1" == status).yes { mSayHiBiz.deleteSayHi(position,false,say_hi_id) } }
                        else -> {}
                    }
                }
            }
            setOnItemClickListener { _, _, position ->
                (position >= data.size).no {
                    (data[position].id == 0).yes {
                        HnSettingChooseSayHelloDialog
                                .newInstance()
                                .setOnSelectListener(object :
                                    HnSettingChooseSayHelloDialog.OnSelectListener{
                                    override fun onText() {
                                        HnEditSayHelloDialog
                                                .newInstance()
                                                .setOnEditSayHelloDismissListener {
                                                    mSayHiBiz.addSayHi(it,true,false,"")
                                                }.show(supportFragmentManager, "")
                                    }

                                    override fun onSound() {
                                        HnEditSayHelloSoundDialog
                                                .newInstance()
                                                .setOnDismissListener { path,duration ->
                                                    mSayHiBiz.addSayHi(path,false,false,"$duration")
                                                }
                                                .show(supportFragmentManager,"")
                                    }
                                })
                                .show(supportFragmentManager, "chooseSayHelloDialog")
                    }.otherwise {
                        ("1" == data[position].category).yes {
                            //语音
                            stopOtherVoice(false)
                            data.forEachIndexed { index, it ->
                                it.isPlaying = index == position
                            }
                            notifyDataSetChanged()
                        }.otherwise {
                            //文字
                        }
                    }
                }
            }
        }
    }

    private val mBoyAdapter by lazy {
        HnSayHelloEditAdapter().apply {
            setOnItemChildClickListener { adapter, view, position ->
                (position >= data.size || 0 == data[position].id).no{
                    when(view.id){
                        R.id.tvStatus -> data[position].apply { ("1" == status).yes { mSayHiBiz.deleteSayHi(position,true,say_hi_id) } }
                        else -> {}
                    }
                }
            }
            setOnItemClickListener { _, view, position ->
                (position >= data.size).no {
                    (data[position].id == 0).yes {
                        HnSettingChooseSayHelloDialog
                                .newInstance()
                                .setOnSelectListener(object :
                                    HnSettingChooseSayHelloDialog.OnSelectListener{
                                    override fun onText() {
                                        HnEditSayHelloDialog
                                                .newInstance()
                                                .setOnEditSayHelloDismissListener {
                                                    mSayHiBiz.addSayHi(it,true,true,"")
                                                }.show(supportFragmentManager, "")
                                    }

                                    override fun onSound() {
                                        HnEditSayHelloSoundDialog
                                                .newInstance()
                                                .setOnDismissListener { path,duration ->
                                                    mSayHiBiz.addSayHi(path,false,true,"$duration")
                                                }
                                                .show(supportFragmentManager,"")
                                    }
                                })
                                .show(supportFragmentManager, "chooseSayHelloDialog")
                    }.otherwise {
                        ("1" == data[position].category).yes {
                            //语音
                            stopOtherVoice(true)
                            data.forEachIndexed { index, it ->
                                it.isPlaying = index == position
                            }
                            notifyDataSetChanged()
                        }.otherwise {
                            //文字
                        }
                    }
                }
            }
        }
    }

    private fun stopOtherVoice(isBoy : Boolean){
        isBoy.yes {
            mGirlAdapter.stopVoicePlay()
        }.otherwise {
            mBoyAdapter.stopVoicePlay()
        }
    }

    override fun onCreateNew(savedInstanceState: Bundle?) {
        setMainColorTitleBar()
        setShowBack(true)
        title = "编辑打招呼"

        initAutoChatUpSwitch()
        initGirlRv()
        initBoyRv()
    }

    private fun initAutoChatUpSwitch() {
        mIvShowAuto?.setOnCheckedChangeListener { _, isChecked ->
            mIvShowAuto?.isEnabled = false
            mSayHiBiz.updateAutoChatUpFlg(if (isChecked) "Y" else "N")
        }
    }

    private fun initBoyRv() {
        rvSendToBoy?.apply {
            layoutManager = HnLinearLayoutManager(
                this@HnEditSayHelloActivity,
                HnLinearLayoutManager.VERTICAL,
                false
            )
            adapter = mBoyAdapter
        }
    }

    private fun initGirlRv() {
        rvSendToGirl?.apply {
            layoutManager = HnLinearLayoutManager(
                this@HnEditSayHelloActivity,
                HnLinearLayoutManager.VERTICAL,
                false
            )
            adapter = mGirlAdapter
        }
    }

    override fun getInitData() {
        mSayHiBiz.getSkillSayHiList()
    }

    fun addGirlDefaultData() =
            mGirlAdapter.apply {
                (data.size < MAX_COUNT).yes {
                    addData(data.size,HnSkillSayHiModel.DBean.ListBean().apply {
                        id = 0
                        content = "点击添加第${data.size+1}条"
                    })
                }
            }

    fun addBoyDefaultData() =
            mBoyAdapter.apply {
                (data.size < MAX_COUNT).yes {
                    addData(data.size,HnSkillSayHiModel.DBean.ListBean().apply {
                        id = 0
                        content = "点击添加第${data.size+1}条"
                    })
                }
            }

    override fun getContentViewId(): Int = R.layout.activity_hn_edit_say_hello

    override fun requestFail(type: String?, code: Int, msg: String?) {
        if (type == mSayHiBiz.SkillSayHiAutoChatUp) {
            mIvShowAuto?.isEnabled = true
            mIvShowAuto?.setChecked(isAutoChatUpOpen(mAutoChatUpFlg))
        }
        msg?.let {
            HnToastUtils.showCenterToast(msg)
        }
    }

    override fun requestSuccess(type: String?, response: String?, obj: Any?) {
        isFinishing.no {
            when(type){
                mSayHiBiz.SkillSayHiList -> {
                    (obj as HnSkillSayHiModel).let {
                        mAutoChatUpFlg = if (isAutoChatUpOpen(it.d?.auto_chat_up_flg)) "Y" else "N"
                        mIvShowAuto?.setChecked(isAutoChatUpOpen(mAutoChatUpFlg))
                        (it.d == null).no {
                            (it.d.female_list == null).yes {
                                addGirlDefaultData()
                            }.otherwise {
                                mGirlAdapter.apply {
                                    setList(it.d.female_list)
                                    (data.size < MAX_COUNT).yes {
                                        addGirlDefaultData()
                                    }
                                }
                            }

                            (it.d.male_list == null).yes {
                                addBoyDefaultData()
                            }.otherwise {
                                mBoyAdapter.apply {
                                    setList(it.d.male_list)
                                    (data.size < MAX_COUNT).yes {
                                        addBoyDefaultData()
                                    }
                                }
                            }
                        }
                    }
                }
                mSayHiBiz.SkillSayHiAutoChatUp -> {
                    mAutoChatUpFlg = if (isAutoChatUpOpen(response)) "Y" else "N"
                    mIvShowAuto?.isEnabled = true
                }
                mSayHiBiz.SkillSayHiAdd -> {
                    done()
                    try {
                        (obj as HnHashMap).apply {
                            (get("gender") == "male").yes {
                                addItem(mBoyAdapter,this)
                            }.otherwise {
                                addItem(mGirlAdapter,this)
                            }
                        }
                    }catch (e:Exception){
                        getInitData()
                    }
                }
                mSayHiBiz.SkillSayHiDelete -> {
                    try {
                        obj.toString().toBoolean().yes {//男的
                            (response != null).yes {
                                mBoyAdapter.apply {
                                    data.removeAt(response!!.toInt())
                                    notifyDataSetChanged()
                                    (data.size == MAX_COUNT-1 && data[data.size-1].id != 0).yes {
                                        addData(data.size,HnSkillSayHiModel.DBean.ListBean().apply {
                                            id = 0
                                            content = "点击添加第${data.size+1}条"
                                        })
                                    }.otherwise {
                                        data[data.size-1].apply {
                                            (id == 0).yes {
                                                content = "点击添加第${data.size}条"
                                                notifyItemChanged(data.size-1)
                                            }
                                        }
                                    }
                                }
                            }
                        }.otherwise {//女的
                            (response != null).yes {
                                mGirlAdapter.apply {
                                    data.removeAt(response!!.toInt())
                                    notifyDataSetChanged()
                                    (data.size == MAX_COUNT-1 && data[data.size-1].id != 0).yes {
                                        addData(data.size,HnSkillSayHiModel.DBean.ListBean().apply {
                                            id = 0
                                            content = "点击添加第${data.size+1}条"
                                        })
                                    }.otherwise {
                                        data[data.size-1].apply {
                                            (id == 0).yes {
                                                content = "点击添加第${data.size}条"
                                                notifyItemChanged(data.size-1)
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }catch (e:Exception){
                        getInitData()
                    }
                }
                else -> {}
            }
        }
    }

    private fun isAutoChatUpOpen(flg: String?) = "Y".equals(flg, true) || "1" == flg

    fun addItem(adapter: HnSayHelloEditAdapter, hnHashMap: HnHashMap){
        hnHashMap.apply {
            adapter.apply {
                (data.size < MAX_COUNT).yes{
                    addData(data.size-1,HnSkillSayHiModel.DBean.ListBean().apply {
                        id = data.size
                        content = get("content").toString()
                        category = if (get("category").toString() == "voice") "1" else "0"
                        voice_duration = if (get("category").toString() == "voice") get("duration") else ""
                        status = "0"
                    })
                    //更新最后一个
                    data[data.size-1].content = "点击添加第${data.size}条"
                    notifyItemInserted(data.size-1)
                }.otherwise {
                    data.removeAt(data.size-1)
                    addData(data.size,HnSkillSayHiModel.DBean.ListBean().apply {
                        id = data.size
                        content = get("content").toString()
                        category = if (get("category").toString() == "voice") "1" else "0"
                        voice_duration = if (get("category").toString() == "voice") get("duration") else ""
                        status = "0"
                    })
                }
            }
        }
    }

    override fun requesting() {

    }

    companion object{
        fun actionStart(activity: Activity){
            activity.startActivity(
                    Intent(activity, HnEditSayHelloActivity::class.java)
            )
        }
    }
}
