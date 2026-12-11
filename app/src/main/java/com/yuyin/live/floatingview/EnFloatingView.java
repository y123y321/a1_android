package com.yuyin.live.floatingview;

import android.content.Context;
import androidx.annotation.NonNull;
import android.view.View;
import android.widget.ImageView;

import com.hn.library.config.HnConstants;
import com.hn.library.fresco.FrescoConfig;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.utils.HnPrefUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.fresco.FrescoImageView;
import com.reslibrarytwo.bean.HnRoomFloatBean;
import com.yuyin.live.R;


/**
 * @Description 悬浮窗
 */
public class EnFloatingView extends FloatingMagnetView {

    private FrescoImageView mIvHead;
    private ImageView mIvOpenSound;
    private ImageView mIvClose;
    private View mViewClick;


    public EnFloatingView(@NonNull Context context) {
        super(context, null);
        inflate(context, R.layout.float_room_samll, this);
        mIvHead = findViewById(R.id.mIvHead);
        mIvOpenSound = findViewById(R.id.mIvOpenSound);
        mIvClose = findViewById(R.id.mIvClose);
        mViewClick = findViewById(R.id.mViewClick);


    }

    public EnFloatingView(@NonNull Context context,int layoutId,OnFloatingViewCallback onFloatingViewCallback) {
        super(context, null);
        View mRootView = inflate(context, layoutId, this);
        if (onFloatingViewCallback != null){
            onFloatingViewCallback.onCallBack(mRootView);
        }
    }

    public void setRoomBean(HnRoomFloatBean mBean) {
        this.mRoomId = mBean.getRoomId();
        if (mIvHead != null)
            FrescoExtKt.setControllerDefStatic(mIvHead, mBean.getRoomCover());

        setSoundState();
        if (mIvClose != null)
            mIvClose.setOnClickListener(new OnClickListener() {
                @Override
                public void onClick(View view) {
                    if (mOnFloatClickListener != null)
                        mOnFloatClickListener.onClickCloseFloat(mRoomId);
                }
            });
//        if (mViewClick != null)
//            mViewClick.setOnClickListener(new OnClickListener() {
//                @Override
//                public void onClick(View view) {
//                    if (mOnFloatClickListener != null)
//                        mOnFloatClickListener.onClickFloat(mRoomId);
//                    if (onFloatCallClickListener != null)
//                        onFloatCallClickListener.onCallClick();
//                }
//            });
        if (mIvOpenSound != null)
            mIvOpenSound.setOnClickListener(new OnClickListener() {
                @Override
                public void onClick(View view) {
                    if (HnPrefUtils.getBoolean(HnConstants.Setting.ROOM_SOUND_OPEN, true)) {
                        HnPrefUtils.setBoolean(HnConstants.Setting.ROOM_SOUND_OPEN, false);
                    } else {
                        HnPrefUtils.setBoolean(HnConstants.Setting.ROOM_SOUND_OPEN, true);
                    }
                    setSoundState();
                }
            });


    }

    private void setSoundState() {
        if (mIvOpenSound == null) return;
        mIvOpenSound.setSelected(HnPrefUtils.getBoolean(HnConstants.Setting.ROOM_SOUND_OPEN, true));
        if (HnPrefUtils.getBoolean(HnConstants.Setting.ROOM_SOUND_OPEN, true)) {
            setOtherMuteState(true);
        } else {
            setOtherMuteState(false);
        }
    }

    /**
     * 停止/恢复接收所有音频流
     * 即是否静音
     *
     * @param open true开启   false 停止
     */
    private void setOtherMuteState(boolean open) {
        if (mOnFloatClickListener != null) mOnFloatClickListener.onClickOpenMute(open);
    }


}
