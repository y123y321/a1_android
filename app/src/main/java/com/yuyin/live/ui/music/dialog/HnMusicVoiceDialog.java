package com.yuyin.live.ui.music.dialog;

import android.app.Dialog;
import android.os.Bundle;
import androidx.fragment.app.FragmentManager;
import androidx.appcompat.app.AppCompatDialogFragment;

import android.view.Gravity;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;

import com.hn.library.base.BaseActivity;
import com.hn.library.progressbar.seek.BubbleSeekBar;
import com.yuyin.live.R;


/**
 * 播放音乐
 */

public class HnMusicVoiceDialog extends AppCompatDialogFragment{

    private BaseActivity mActivity;
    private static HnMusicVoiceDialog dialog;

    private BubbleSeekBar sbUserVoice;
    private BubbleSeekBar sbMusicVoice;

    private int musicVoice,userVoice;

    public static HnMusicVoiceDialog newInstance(int musicVoice, int userVoice) {
        if (dialog == null){
            dialog = new HnMusicVoiceDialog();
        }
        Bundle bundle = new Bundle();
        bundle.putInt("musicVoice",musicVoice);
        bundle.putInt("userVoice",userVoice);
        dialog.setArguments(bundle);
        return dialog;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        mActivity = (BaseActivity) getActivity();
    }

    @Override
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        View view = View.inflate(mActivity, R.layout.dialog_music_voice, null);
        sbUserVoice = view.findViewById(R.id.sbUserVoice);
        sbMusicVoice = view.findViewById(R.id.sbMusicVoice);

        musicVoice = getArguments().getInt("musicVoice");
        userVoice = getArguments().getInt("userVoice");
        initSeekBar();
        return initDialog(view);
    }

    private void initSeekBar() {
        sbUserVoice.setProgress(userVoice);
        sbUserVoice.setOnProgressChangedListener(new BubbleSeekBar.OnProgressChangedListener() {
            @Override
            public void onProgressChanged(BubbleSeekBar bubbleSeekBar, int progress, float progressFloat, boolean fromUser) { }
            @Override
            public void getProgressOnActionUp(BubbleSeekBar bubbleSeekBar, int progress, float progressFloat) {
                if (onSeekChangeListener != null){
                    onSeekChangeListener.onUserVoiceSet(progress);
                }
            }
            @Override
            public void getProgressOnFinally(BubbleSeekBar bubbleSeekBar, int progress, float progressFloat, boolean fromUser) { }
        });

        sbMusicVoice.setProgress(musicVoice);
        sbMusicVoice.setOnProgressChangedListener(new BubbleSeekBar.OnProgressChangedListener() {
            @Override
            public void onProgressChanged(BubbleSeekBar bubbleSeekBar, int progress, float progressFloat, boolean fromUser) { }
            @Override
            public void getProgressOnActionUp(BubbleSeekBar bubbleSeekBar, int progress, float progressFloat) {
                if (onSeekChangeListener != null){
                    onSeekChangeListener.onMusicVoiceSet(progress);
                }
            }
            @Override
            public void getProgressOnFinally(BubbleSeekBar bubbleSeekBar, int progress, float progressFloat, boolean fromUser) { }
        });
    }

    @Override
    public void onDestroy() {
        super.onDestroy();

    }

    private Dialog initDialog(View view){
        Dialog dialog = new Dialog(mActivity, R.style.PXBottomDialog);
        dialog.setContentView(view);
        Window window = dialog.getWindow();
        window.setGravity(Gravity.BOTTOM);
        WindowManager.LayoutParams params = window.getAttributes();
        params.width = (mActivity.getWindowManager().getDefaultDisplay().getWidth());
        window.setAttributes(params);
        return dialog;
    }


    @Override
    public void show(FragmentManager manager, String tag) {
        try {
            //在每个add事务前增加一个remove事务，防止连续的add
            manager.beginTransaction().remove(this).commitAllowingStateLoss();
            super.show(manager, tag);
        } catch (Exception e) {
            //同一实例使用不同的tag会异常,这里捕获一下
            e.printStackTrace();
        }
    }

    private OnSeekChangeListener onSeekChangeListener;
    public HnMusicVoiceDialog setOnSeekChangeListener(OnSeekChangeListener onSeekChangeListener) {
        this.onSeekChangeListener = onSeekChangeListener;
        return this;
    }
    public interface OnSeekChangeListener{
        void onMusicVoiceSet(float value);
        void onUserVoiceSet(float value);
    }
}