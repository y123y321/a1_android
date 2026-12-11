package com.yuyin.live.room.dialog

import android.view.View
import com.hn.library.utils.HnPrefUtils
import com.hn.library.view.seekbar.OnRangeChangedListener
import com.hn.library.view.seekbar.RangeSeekBar
import com.yuyin.live.R
import com.yuyin.live.base.dialog.BaseDialogFragment
import com.yuyin.live.base.dialog.DialogBuilder
import com.yuyin.live.room.TtRoomConstans
import com.yuyin.live.room.TtZegoInit
import com.yuyin.live.room.music.util.ZegoMusicPlayer

/**
 * @Author: weijun
 * @Date: 2021/12/2 15:26
 * @Description:
 */
class HnRoomVolDialog : BaseDialogFragment {

    constructor()
    constructor(dialogBuilder: DialogBuilder) : super(dialogBuilder)

    override fun initView(rootView: View?) {
        rootView?.apply {
            findViewById<RangeSeekBar>(R.id.sbMusic)?.apply {
                setProgress(HnPrefUtils.getInt(TtRoomConstans.MUSIC_SOUND_INDEX, 50).toFloat())
                setOnRangeChangedListener(object : OnRangeChangedListener {
                    override fun onRangeChanged(view: RangeSeekBar?, leftValue: Float, rightValue: Float, isFromUser: Boolean) {}
                    override fun onStartTrackingTouch(view: RangeSeekBar?, isLeft: Boolean) {}
                    override fun onStopTrackingTouch(view: RangeSeekBar?, isLeft: Boolean) {
                        try {
                            view?.leftSeekBar?.progress?.let {
                                ZegoMusicPlayer.getInstance()?.setMusicVolume(it.toInt() * 2)
                                HnPrefUtils.setInt(TtRoomConstans.MUSIC_SOUND_INDEX, it.toInt())
                            }
                        } catch (e: Exception) {
                        }
                    }
                })
            }
            findViewById<RangeSeekBar>(R.id.sbPeople)?.apply {
                setProgress(HnPrefUtils.getInt(TtRoomConstans.MUSIC_SOUND, 50).toFloat())
                setOnRangeChangedListener(object : OnRangeChangedListener {
                    override fun onRangeChanged(view: RangeSeekBar?, leftValue: Float, rightValue: Float, isFromUser: Boolean) {}
                    override fun onStartTrackingTouch(view: RangeSeekBar?, isLeft: Boolean) {}
                    override fun onStopTrackingTouch(view: RangeSeekBar?, isLeft: Boolean) {
                        try {
                            view?.leftSeekBar?.progress?.let {
                                TtZegoInit.getInstance()?.zegoAudioRoom?.setCaptureVolume(it.toInt() * 2)
                                HnPrefUtils.setInt(TtRoomConstans.MUSIC_SOUND, it.toInt())
                            }
                        } catch (e: Exception) {
                        }
                    }
                })
            }
        }
    }

    companion object {

        fun getInstance(): HnRoomVolDialog =
                HnRoomVolDialog(
                        DialogBuilder()
                                .setShowBottomEnable(true)
                                .setHeight(216)
                                .setResId(R.layout.dialog_room_vol)
                )
    }
}