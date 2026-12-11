package com.yuyin.live.ui.music

import com.reslibrarytwo.bean.HnMediaFileInfo

/**
 * @Author: weijun
 * @Date: 2021/11/16 11:52
 * @Description:
 */
data class HnMusicDataEventModel(val list: ArrayList<HnMediaFileInfo>)

enum class HnMusicStatus {
    UPLOADING, SUCCESS, ERROR, NORMAL
}

data class HnMusicUploadStatus(
        val model: HnMediaFileInfo,
        var uploadStatus: HnMusicStatus,
        var uploadProcess: Int,
        var url: String
)