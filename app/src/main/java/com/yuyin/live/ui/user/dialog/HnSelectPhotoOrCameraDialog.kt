package com.yuyin.live.ui.user.dialog

import android.view.View
import android.widget.TextView
import com.yuyin.live.R
import com.yuyin.live.base.dialog.BaseDialogFragment
import com.yuyin.live.base.dialog.DialogBuilder
import com.hn.library.ext.onClick

/**
 * @Author: weijun
 * @Date: 2021/12/1 15:02
 * @Description:
 */
class HnSelectPhotoOrCameraDialog :
    BaseDialogFragment {

    constructor()
    constructor(dialogBuilder: DialogBuilder) : super(dialogBuilder)

    lateinit var mCameraListener: () -> Unit
    lateinit var mAlbumListener: () -> Unit

    override fun initView(rootView: View?) {
        rootView?.apply {
            findViewById<TextView>(R.id.tvCancel).onClick { dismissAllowingStateLoss() }
            findViewById<TextView>(R.id.tvCamera).onClick {
                dismissAllowingStateLoss()
                mCameraListener.invoke()
            }
            findViewById<TextView>(R.id.tvAlbum).onClick {
                dismissAllowingStateLoss()
                mAlbumListener.invoke()
            }
        }
    }

    companion object {

        fun getInstance(camera: () -> Unit, album: () -> Unit): HnSelectPhotoOrCameraDialog =
                HnSelectPhotoOrCameraDialog(
                        DialogBuilder()
                                .setShowBottomEnable(true)
                                .setHeight(196)
                                .setResId(R.layout.dialog_select_photo_or_camera)
                ).apply {
                    mCameraListener = camera
                    mAlbumListener = album
                }
    }
}