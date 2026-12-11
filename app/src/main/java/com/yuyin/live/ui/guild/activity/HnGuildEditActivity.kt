package com.yuyin.live.ui.guild.activity

import android.app.Activity
import android.os.Bundle
import android.text.Editable
import android.text.TextUtils
import android.text.TextWatcher
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import com.control.TxPictureSelectControl
import com.hn.library.base.BaseActivity
import com.hn.library.base.BaseRequestStateListener
import com.hn.library.control.HnUpLoadPhotoControl
import com.hn.library.control.HnUserControl
import com.hn.library.fresco.FrescoImageView
import com.hn.library.fresco.setControllerDefStatic
import com.hn.library.fresco.setControllerDefUrl
import com.hn.library.livedatabus.BusConstant
import com.hn.library.livedatabus.LiveDataBus
import com.hn.library.permission.HnCheckPermissionUtil
import com.hn.library.permission.HnCheckPermissionUtil.OnCheckPermissionListener
import com.hn.library.utils.HnToastUtils
import com.yanzhenjie.permission.runtime.Permission
import com.yuyin.live.R
import com.yuyin.live.ui.bindphone.activity.HnBindPhoneHintActivity
import com.yuyin.live.biz.HnGuildBiz
import com.hn.library.ext.*
import com.luck.picture.lib.entity.LocalMedia
import com.luck.picture.lib.interfaces.OnResultCallbackSingleListener

/**
 * @Author: weijun
 * @Date: 2022/1/12 18:41
 * @Description:
 */
class HnGuildEditActivity : BaseActivity() {
    private val MAX_COUNT = 50
    private val etName by viewId<EditText>(this, R.id.etName)
    private val mEdSign by viewId<EditText>(this, R.id.mEdSign)
    private val mTvNum by viewId<TextView>(this, R.id.mTvNum)
    private val ivAdd by viewId<ImageView>(this, R.id.ivAdd)
    private val mIvHead by viewId<FrescoImageView>(this, R.id.mIvHead)
    private val tvSave by viewId<TextView>(this, R.id.tvSave)
    private val ivDelete by viewId<ImageView>(this, R.id.ivDelete)

    private var mListener: ((String, Int) -> String)? = null
    private fun setListener(listener: (String, Int) -> String) {
        mListener = listener
    }

    private val mBiz by lazy(LazyThreadSafetyMode.NONE) { HnGuildBiz() }
    private var mUrl = ""

    override fun getContentViewId(): Int = R.layout.activity_guild_edit

    override fun onCreateNew(savedInstanceState: Bundle?) {
        setMainColorTitleBar()
        title = "修改资料"
        setShowBack(true)

        mTvNum.text = "0/$MAX_COUNT"
        initEditListener()
    }

    override fun getInitData() {
        etName.setText(name)
        mUrl = cover
        mIvHead.setControllerDefStatic(cover)
        ivDelete.visible(!TextUtils.isEmpty(mUrl))
        mEdSign.setText(content)

        HnUpLoadPhotoControl.setUpStutaListener(object : HnUpLoadPhotoControl.UpStutaListener {
            override fun uploadSuccess(key: String, token: Any?, type: Int) {
                if (isFinishing) return
                done()
                mUrl = key
                mIvHead.setControllerDefUrl(key)
                ivDelete.visible(!TextUtils.isEmpty(mUrl))
            }

            override fun uploadProgress(progress: Int) {}
            override fun uploadError(code: Int, msg: String) {
                if (isFinishing) return
                HnToastUtils.showCenterToast(msg)
                done()
            }
        })
    }

    private fun initEditListener() {
        mEdSign.addTextChangedListener(object : TextWatcher {
            private var temp: CharSequence? = null
            private var editStart = 0
            private var editEnd = 0
            override fun beforeTextChanged(s: CharSequence, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence, start: Int, before: Int, count: Int) {
                temp = s
            }

            override fun afterTextChanged(s: Editable) {
                editStart = mEdSign.selectionStart
                editEnd = mEdSign.selectionEnd
                temp?.let {
                    if (it.length <= MAX_COUNT) {
                        mTvNum.text = "${it.length}/$MAX_COUNT"
                    }
                    if (it.length > MAX_COUNT) {
                        try {
                            s.delete(editStart - 1, editEnd)
                            val tempSelection = editStart
                            mEdSign.setText(s)
                            mEdSign.setSelection(tempSelection)
                        } catch (e: Exception) {
                            e.printStackTrace()
                        }
                    }
                }
            }
        })
        ivAdd.onClick { checkPermission() }
        ivDelete.onClick {
            mUrl = ""
            mIvHead.setControllerDefUrl("")
        }
        tvSave.onClick {
            showDoing("", null)
            mBiz.update(
                etName.text.toString(),
                mUrl,
                mEdSign.text.toString(),
                object : BaseRequestStateListener {
                    override fun requesting() {}
                    override fun requestSuccess(type: String?, response: String?, obj: Any?) {
                        if (isFinishing) {
                            return
                        }
                        done()
                        LiveDataBus.with<String>(BusConstant.Setting.GUILD_REFRESH)
                            .postStickData("0")
                        finish()
                    }

                    override fun requestFail(type: String?, code: Int, msg: String?) {
                        if (isFinishing) {
                            return
                        }
                        done()
                        msg?.toast()
                    }
                })
        }
    }

    private fun checkPermission() {
        if (isFinishing) return
        if (!HnUserControl.getInstance().isHavePhone) {
            HnBindPhoneHintActivity.luncher(this, "请先绑定手机号哦~")
            return
        }
        HnCheckPermissionUtil.getInstance()
            .setOnCheckPermissionListener(object : OnCheckPermissionListener {
                override fun onGranted() {
                    if (isFinishing) return
                    TxPictureSelectControl.getInstance()
                        .selectPictureImage(this@HnGuildEditActivity, true,
                            true, true, false,
                            object : OnResultCallbackSingleListener {
                                override fun onResult(result: LocalMedia) {
                                    if (!TextUtils.isEmpty(result.compressPath)) {
                                        showDoing("", null)
                                        HnUpLoadPhotoControl.getTenSign(
                                            result.compressPath,
                                            HnUpLoadPhotoControl.UploadImage
                                        )
                                    }
                                }

                                override fun onCancel() {

                                }
                            })

                }

                override fun onDenied(message: String) {
                    if (isFinishing) return
                    HnCheckPermissionUtil.getInstance()
                        .showToSettingDialog(this@HnGuildEditActivity, message)
                }

                override fun rationale(goPeimission: Boolean) {}
            }).checkPermission(this, *Permission.Group.STORAGE)
    }


    private val name by intent(PARAM_NAME) { "" }
    private val cover by intent(PARAM_COVER) { "" }
    private val content by intent(PARAM_CONTENT) { "" }

    companion object {
        private const val PARAM_NAME = "PARAM_NAME"
        private const val PARAM_COVER = "PARAM_COVER"
        private const val PARAM_CONTENT = "PARAM_CONTENT"

        fun start(context: Activity, name: String, cover: String, content: String) {
            context.startActivity<HnGuildEditActivity>(
                PARAM_NAME to name,
                PARAM_COVER to cover,
                PARAM_CONTENT to content
            )
        }
    }
}