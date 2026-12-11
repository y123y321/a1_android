package com.yuyin.live.ui.music

import com.reslibrarytwo.model.HnMusicListUserModel
import com.yuyin.live.room.TtZegoInit
import im.zego.zegoexpress.ZegoMediaPlayer
import im.zego.zegoexpress.callback.IZegoMediaPlayerEventHandler
import im.zego.zegoexpress.constants.ZegoMediaPlayerState

/**
 * @Author: weijun
 * @Date: 2021/11/18 10:38
 * @Description:
 */
object HnMusicPlayerController {

    private var mMusicPlayer: ZegoMediaPlayer? = null

    init {
        if (TtZegoInit.getInstance().zegoAudioRoom != null) {
            mMusicPlayer = TtZegoInit.getInstance().zegoAudioRoom.createMediaPlayer()?.apply {
                muteLocal(false)//可以控制本地静音播放。
                enableAux(true)//可以将文件的声音混入正在推的流中。
                setEventHandler(PlayerEventHandler())
            }
        }
    }

    private var mCurrentPlayPos = -2
    private var mPlayStatus = false

    fun playFromFile(position: Int, listBean: HnMusicListUserModel.DBean.ListBean) {
        listBean.apply {
            if (local_path.isNullOrEmpty()) {
                return@apply
            }
            mMusicPlayer?.loadResource(local_path) {
                if (it == 0) {
                    mMusicPlayer?.start()
                    mCurrentPlayPos = position
                } else {
                    listener.onPlayError("资源加载失败，请稍后再试~")
                }
            }
        }
    }

    class PlayerEventHandler : IZegoMediaPlayerEventHandler() {
        override fun onMediaPlayerStateUpdate(mediaPlayer: ZegoMediaPlayer?, state: ZegoMediaPlayerState?, errorCode: Int) {
            if (errorCode == 0) {
                mPlayStatus = state == ZegoMediaPlayerState.PLAYING
                when (state) {
                    ZegoMediaPlayerState.PLAYING -> {
                    }
                    ZegoMediaPlayerState.PAUSING -> {
                    }
                    ZegoMediaPlayerState.PLAY_ENDED -> {
                        listener.onPlayEnd()
                    }
                    else -> {}
                }
            }
        }
    }

    private lateinit var listener: OnPlayStatusChangeListener
    fun setListener(listener: OnPlayStatusChangeListener) {
        this.listener = listener
    }

    interface OnPlayStatusChangeListener {
        fun onPlayEnd()
        fun onPlayError(msg: String)
    }
}