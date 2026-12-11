package com.yuyin.live.ui.heartbeat.dialog;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.os.Vibrator;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.core.content.ContextCompat;

import com.hn.library.control.HnAppConfigUtil;
import com.yuyin.live.HnApplication;
import com.yuyin.live.R;
import com.yuyin.live.base.dialog.BaseDialogFragment;
import com.yuyin.live.base.dialog.DialogBuilder;
import com.yuyin.live.room.TtZegoInit;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import im.zego.zegoexpress.ZegoExpressEngine;
import im.zego.zegoexpress.ZegoAudioEffectPlayer;
import im.zego.zegoexpress.callback.IZegoAudioEffectPlayerEventHandler;
import im.zego.zegoexpress.constants.ZegoAudioEffectPlayState;

/**
 * 创建日期：2022/3/26 4:49 下午
 *
 * @author lixiaodong
 * @version 1.0
 * 类说明： 续费弹窗
 */
public class HnHeartbeatRenewalDialog extends BaseDialogFragment {
    private static final String BOSS_FIELD = "boss";
    private static final String PRICE_FIELD = "price";
    private static final String TIME_FIELD = "time";

    public HnHeartbeatRenewalDialog() {
        super();
    }

    public HnHeartbeatRenewalDialog(DialogBuilder builder) {
        super(builder);
    }

    /**
     * 创建弹窗
     *
     * @param isBoss 是否是老板标识符
     * @param price  价格
     * @param time   时间
     * @return
     */
    public static HnHeartbeatRenewalDialog getInstance(boolean isBoss, String price, String time) {
        DialogBuilder builder = new DialogBuilder();
        builder.setResId(R.layout.dialog_heartbeat_renewal);
        Bundle args = new Bundle();
        args.putBoolean(BOSS_FIELD, isBoss);
        args.putString(PRICE_FIELD, price);
        args.putString(TIME_FIELD, time);
        builder.setBundle(args);
        builder.setMargin(16);
        builder.setOutCancel(false);
        return new HnHeartbeatRenewalDialog(builder);
    }


    private boolean isBoss;
    private String mPrice;
    private String mTime;

    @BindView(R.id.tv_des)
    TextView mTvDes;
    @BindView(R.id.iv_confirm)
    ImageView mIvConfirm;
    @BindView(R.id.iv_call_text)
    ImageView mIvCallText;
    @BindView(R.id.iv_confirm_text)
    ImageView mIvConfirmText;
    @BindView(R.id.tv_price)
    TextView mTvPrice;

    @Override
    protected void initView(View rootView) {
        super.initView(rootView);
        ButterKnife.bind(this, rootView);

        Bundle arguments = getArguments();
        if (arguments != null) {
            isBoss = arguments.getBoolean(BOSS_FIELD, true);
            mPrice = arguments.getString(PRICE_FIELD);
            mTime = arguments.getString(TIME_FIELD);
        }


        if (isBoss) {
            bossUi();
        } else {
            normalUi();
        }

        startVibrator();
        playRingtone();
    }


    private Vibrator mVibrator;

    @Override
    public void onDestroy() {
        super.onDestroy();
        stopVibrator();
        stopRingtone();
    }

    @Override
    public void onStart() {
        super.onStart();
        if (getDialog() != null) {
            getDialog().getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
        }
    }

    /**
     * 震动提醒（两次震动）
     */
    private void startVibrator() {
        mVibrator = (Vibrator) getAppContext().getSystemService(Context.VIBRATOR_SERVICE);
        if (mVibrator.hasVibrator()) {
            mVibrator.vibrate(new long[]{800, 300, 800, 300}, -1);
        }
    }

    private void stopVibrator() {
        if (mVibrator != null) {
            mVibrator.cancel();
            mVibrator = null;
        }
    }

    private int mPlayCount = 0;


    /**
     * 获取铃声文件
     */
    private File getRingtoneFile() {
        return new File(getAppContext().getExternalCacheDir(), "music_heartbeat_ringtone.mp3");
    }

    private Context getAppContext() {
        Context context = getContext();
        if (context == null) {
            context = HnApplication.getAppContext();
        }
        return context;
    }

    /**
     * 拷贝铃声文件到外部应用目录
     */
    private void copyRingtoneFile() {
        InputStream is = null;
        FileOutputStream os = null;
        try {
            File file = getRingtoneFile();
            is = getAppContext().getResources().openRawResource(R.raw.music_heartbeat_ringtone);
            os = new FileOutputStream(file);
            byte data[] = new byte[1024];
            int len;
            while ((len = is.read(data, 0, 1024)) != -1) {
                os.write(data, 0, len);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (is != null) {
                try {
                    is.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
            if (os != null) {
                try {
                    os.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
    }


    private ZegoAudioEffectPlayer mZegoAudioEffectPlayer;

    /**
     * 播放铃声
     */
    private void playRingtone() {
        File ringtoneFile = getRingtoneFile();
        if (!ringtoneFile.exists()) {
            copyRingtoneFile();
        }
        if (mZegoAudioEffectPlayer == null) {
            ZegoExpressEngine engine = TtZegoInit.getInstance().getZegoAudioRoom();
            if (engine == null) {
                return;
            }
            mZegoAudioEffectPlayer = engine.createAudioEffectPlayer();
            mZegoAudioEffectPlayer.setEventHandler(new IZegoAudioEffectPlayerEventHandler() {
                @Override
                public void onAudioEffectPlayStateUpdate(ZegoAudioEffectPlayer audioEffectPlayer, int audioEffectID, ZegoAudioEffectPlayState state, int errorCode) {
//                    if (state == ZegoAudioEffectPlayState.PLAY_ENDED) {
//                        if (mPlayCount < 2) {
//                            playRingtone();
//                            HnLogUtils.e("mPlayRingtoneCount=" + mPlayCount);
//                        }
//                        mPlayCount++;
//                    }
                }
            });
        }
        mZegoAudioEffectPlayer.start(R.raw.music_heartbeat_ringtone, ringtoneFile.getAbsolutePath(), null);
    }

    private void stopRingtone() {
        if (mZegoAudioEffectPlayer != null) {
            mZegoAudioEffectPlayer.stop(R.raw.music_heartbeat_ringtone);
            mZegoAudioEffectPlayer = null;
        }
    }

    /**
     * 获取系统铃声
     */
   /* private Uri getSystemDefaultRingtoneUri() {
        return RingtoneManager.getActualDefaultRingtoneUri(getContext(), RingtoneManager.TYPE_RINGTONE);
    }*/

    private void bossUi() {
        String subStr = mTime;
        String completeStr = String.format("心动时间还剩下最后%s，觉得TA还不错的话可以继续下单增加通话时长哦～", subStr);
        mTvDes.setText(getSubTextColorStr(completeStr, subStr));
        mTvPrice.setText(String.format("(%s%s)", mPrice, HnAppConfigUtil.getDiamondName()));
        mTvPrice.setVisibility(View.VISIBLE);
        mIvConfirmText.setVisibility(View.GONE);
    }

    private void normalUi() {
        String subStr = mTime;
        String completeStr = String.format("你的声音太好听了，老板又给你续单了。通话时长增加%s，继续聊天吧～", subStr);
        mTvDes.setText(getSubTextColorStr(completeStr, subStr));
        mTvPrice.setVisibility(View.GONE);
        mIvCallText.setVisibility(View.GONE);
        mIvConfirmText.setVisibility(View.VISIBLE);
    }


    private SpannableString getSubTextColorStr(String completeText, String subStr) {
        SpannableString spannableString = new SpannableString(completeText);
        int startIndex = completeText.indexOf(subStr);
        int endIndex = startIndex + subStr.length();
        spannableString.setSpan(new ForegroundColorSpan(ContextCompat.getColor(mActivity, R.color.heartbeat_alert_dialog_text_light_color)), startIndex, endIndex, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
        return spannableString;
    }


    @OnClick({R.id.iv_confirm, R.id.iv_close})
    public void onViewClicked(View view) {
        dismissAllowingStateLoss();
        switch (view.getId()) {
            case R.id.iv_confirm:
                if (mOnConfirmListener != null) {
                    mOnConfirmListener.onConfirm(isBoss);
                }
                break;
        }
    }

    private OnConfirmListener mOnConfirmListener;

    public void setOnConfirmListener(OnConfirmListener listener) {
        mOnConfirmListener = listener;
    }

    public interface OnConfirmListener {
        void onConfirm(boolean isBoss);
    }

}
