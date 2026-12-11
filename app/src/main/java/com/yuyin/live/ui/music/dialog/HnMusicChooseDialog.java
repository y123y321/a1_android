package com.yuyin.live.ui.music.dialog;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentManager;
import androidx.core.content.ContextCompat;
import androidx.appcompat.app.AppCompatDialogFragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.hn.library.base.BaseActivity;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.recycler.HnLinearLayoutManager;
import com.hn.library.utils.HnUiUtils;
import com.orhanobut.hawk.Hawk;
import com.reslibrarytwo.bean.HnMediaFileInfo;
import com.yuyin.live.R;
import com.yuyin.live.ui.music.HnAddLocalMusicActivity;
import com.yuyin.live.ui.music.adapter.HnMusicChooseAdapter;
import com.yuyin.live.room.TtRoomConstans;
import com.yuyin.live.room.music.HnMusicAddBus;
import com.yuyin.live.room.music.HnMusicPlayBus;
import com.yuyin.live.room.music.util.ZegoMusicPlayer;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;


/**
 * 选择音乐
 */

public class HnMusicChooseDialog extends AppCompatDialogFragment{

    private BaseActivity mActivity;
    private static HnMusicChooseDialog dialog;


    private TextView tvCancel,tvSure,tvAddMusic,tvTotalCount;

    private RecyclerView rvMusic;
    private HnMusicChooseAdapter mAdapter;
    private ZegoMusicPlayer mMusicPlayer;
    private View mEmptyLayout;

    private int onShowPosition = -1;//showdialog的时候显示选中的position
    private int selectPos = -1;//选中的position
    private boolean isRepeatClick = false;//是否点击选择了同一首

    private boolean isCancelClick = false;//是否点击取消

    public static HnMusicChooseDialog newInstance() {
        if (dialog == null){
            dialog = new HnMusicChooseDialog();
        }
        return dialog;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (!EventBus.getDefault().isRegistered(this)){
            EventBus.getDefault().register(this);
        }
        isCancelClick = false;
        mActivity = (BaseActivity) getActivity();
    }

    @Override
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        View view = View.inflate(mActivity, R.layout.dialog_music_choose, null);
        tvCancel = view.findViewById(R.id.tvCancel);
        tvSure = view.findViewById(R.id.tvSure);
        tvAddMusic = view.findViewById(R.id.tvAddMusic);
        rvMusic = view.findViewById(R.id.rvMusic);
        tvTotalCount = view.findViewById(R.id.tvTotalCount);

        for (int i = 0;i < getMusicPlayer().getPlayList().size();i++){
            if (getMusicPlayer().getPlayList().get(i).isSelected()){
                selectPos = i;
                onShowPosition = i;
                break;
            }
        }
        tvTotalCount.setText("共" + getMusicPlayer().getPlayList().size() + "首");

        initEmptyView();
        initListener();
        initMusicRv();
        return initDialog(view);
    }

    private void initListener() {
        tvCancel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                isCancelClick = true;
                dismissAllowingStateLoss();
                if (onShowPosition >= 0){
                    //还原
                    for (int i = 0;i < getMusicPlayer().getPlayList().size();i++) {
                        HnMediaFileInfo info = getMusicPlayer().getPlayList().get(i);
                        if (info == null) continue;
                        if (onShowPosition == i){
                            info.setSelected(true);
                            info.setMusicState(0);
                        }else {
                            info.setSelected(false);
                        }
                    }
                }
            }
        });
        tvSure.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dismissAllowingStateLoss();
            }
        });
        tvAddMusic.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mActivity.openActivity(HnAddLocalMusicActivity.class);
            }
        });
    }

    @Override
    public void onResume() {
        super.onResume();
        if (getDialog() != null){
            if (getDialog().getWindow() != null){
                getDialog().getWindow().setLayout(
                        mActivity.getWindowManager().getDefaultDisplay().getWidth(),
                        (int) (mActivity.getWindowManager().getDefaultDisplay().getHeight() * 0.5)
                );
            }
        }
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        EventBus.getDefault().unregister(this);
    }

    @Override
    public void onDismiss(DialogInterface dialog) {
        super.onDismiss(dialog);
        if (!isCancelClick){
            //不是取消，当前状态
            if (onButtonClickListener != null){
                if (selectPos < 0){
                    onButtonClickListener.onSureClick(null);
                }else if(selectPos<getMusicPlayer().getPlayList().size()){
                    onButtonClickListener.onSureClick(getMusicPlayer().getPlayList().get(selectPos));
                }
            }
        }
    }

    private void initEmptyView() {
        mEmptyLayout = mActivity.getLayoutInflater().inflate(R.layout.empty_data_layout, null);
        HnLoadingLayout m1 = mEmptyLayout.findViewById(R.id.mLoading);
        mEmptyLayout.setBackgroundColor(ContextCompat.getColor(mActivity, R.color.main_item_bg));
        m1.setEmptyText(HnUiUtils.getString(R.string.now_no_data));
        m1.setStatus(HnLoadingLayout.Empty);
    }

    private synchronized void showEmptyView() {
        if (getMusicPlayer().getPlayList().size() < 1) {
            if (mAdapter != null && mEmptyLayout != null) {
                if (mEmptyLayout.getParent() != null){
                    ((ViewGroup) (mEmptyLayout.getParent())).removeView(mEmptyLayout);
                }
                mAdapter.setEmptyView(mEmptyLayout);
            }
        }
    }

    private void initMusicRv() {
        mAdapter = new HnMusicChooseAdapter(getMusicPlayer().getPlayList());
        mAdapter.setOnItemClickListener(new OnItemClickListener() {
            @Override
            public void onItemClick(@NonNull BaseQuickAdapter<?, ?> adapter, @NonNull View view, int position) {
                if (getMusicPlayer().getPlayList().get(position).isSelected()){
                    selectPos = -1;
                    isRepeatClick = true;
                }else {
                    isRepeatClick = false;
                }
                selectPos = position;
                onMusicSelect();
            }
        });
        rvMusic.setLayoutManager(new HnLinearLayoutManager(mActivity, LinearLayoutManager.VERTICAL, false));
        rvMusic.setAdapter(mAdapter);
        showEmptyView();
    }

    private void onMusicSelect() {
        if (isRepeatClick){
            if (selectPos < getMusicPlayer().getPlayList().size()){
                if (getMusicPlayer().getPlayList().get(selectPos).isSelected()){
                    getMusicPlayer().getPlayList().get(selectPos).setSelected(false);
                    if (mAdapter != null) mAdapter.notifyItemChanged(selectPos);
                    selectPos = -1;
                }
            }
        }else {
            //点击了没有选中的item
            for (int i = 0;i < getMusicPlayer().getPlayList().size();i++){
                HnMediaFileInfo info = getMusicPlayer().getPlayList().get(i);
                if (i == selectPos){
                    if (info == null) {
                        break;
                    }
                    info.setSelected(true);
                }else {
                    info.setSelected(false);
                }
            }
            if (mAdapter != null) mAdapter.notifyDataSetChanged();
        }
    }

    private ZegoMusicPlayer getMusicPlayer() {
        if (mMusicPlayer == null) {
            mMusicPlayer = ZegoMusicPlayer.getInstance();
        }
        return mMusicPlayer;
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

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void musicAddEvent(HnMusicAddBus event) {
        if (event.isAdd()) {
            HnMediaFileInfo ef = new HnMediaFileInfo(event.getInfo().getFileId(),event.getInfo().getFilePath(),event.getInfo().getFileName(),event.getInfo().getThumbPath(),event.getInfo().getFileId());
            ef.setSelected(false);
            getMusicPlayer().addMusicsToCurrentPlaylist(ef);
            Hawk.put(TtRoomConstans.MUSIC_DATA, getMusicPlayer().getPlayList());
        } else {
            for (int i = getMusicPlayer().getPlayList().size() - 1; i >= 0; i--) {
                if (event.getInfo().getFilePath().equals(getMusicPlayer().getPlayList().get(i).getFilePath())) {
                    getMusicPlayer().removeMusicFromPlaylistByIndex(i);
                    break;
                }
            }
            Hawk.put(TtRoomConstans.MUSIC_DATA, getMusicPlayer().getPlayList());
            if (getMusicPlayer().getPlayList().size() < 1) {
                getMusicPlayer().stop();
                EventBus.getDefault().post(new HnMusicPlayBus(null, false));
                Hawk.delete(TtRoomConstans.MUSIC_DATA);
            }
        }
        if (mAdapter != null) {
            mAdapter.notifyDataSetChanged();
            showEmptyView();
        }
        tvTotalCount.setText("共" + getMusicPlayer().getPlayList().size() + "首");
    }

    private OnButtonClickListener onButtonClickListener;
    public HnMusicChooseDialog setOnButtonClickListener(OnButtonClickListener onButtonClickListener) {
        this.onButtonClickListener = onButtonClickListener;
        return this;
    }
    public interface OnButtonClickListener{
        void onSureClick(HnMediaFileInfo hnMediaFileInfo);
    }
}