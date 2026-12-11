package com.yuyin.live.room.music.util;

import com.reslibrarytwo.bean.HnMediaFileInfo;

/**
 */

public interface ZegoMusicPlayCallback {


    void onMusicPlayStateChange(HnMediaFileInfo var1, int var2, ZegoResultCode var3);

    void onMusicSeekTo(long var1);

    void onSoundEffectStart(HnMediaFileInfo var1);

    void onMusicPlayProgress(int mPlayedIndex, long currentPosition, long duration);
}
