package com.yuyin.live.room.dialog;

import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import androidx.fragment.app.FragmentManager;
import androidx.appcompat.app.AppCompatDialogFragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowManager;
import android.widget.LinearLayout;

import com.hn.library.base.adapter.BaseViewHolder;
import com.hn.library.base.adapter.CommRecyclerAdapter;
import com.hn.library.base.adapter.OnItemClickListener;
import com.hn.library.config.HnUrl;
import com.hn.library.config.NetConstant;
import com.hn.library.okgocallback.JsonCallback;
import com.hn.library.permission.HnCheckPermissionUtil;
import com.hn.library.recycler.HnLinearLayoutManager;
import com.hn.library.utils.HnUiUtils;
import com.lzy.okgo.OkGo;
import com.lzy.okgo.model.Progress;
import com.lzy.okserver.OkDownload;
import com.lzy.okserver.download.DownloadListener;
import com.orhanobut.hawk.Hawk;
import com.reslibrarytwo.model.HnRoomSoundEffectModel;
import com.yanzhenjie.permission.runtime.Permission;
import com.yuyin.live.R;
import com.yuyin.live.room.music.util.ZegoMusicPlayer;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import butterknife.Unbinder;


/**
 * 房间声效
 * 创建人：刘勇
 * 创建时间：2017/2/22 16:22
 * 修改人：刘勇
 * 修改时间：2017/2/22 16:34
 * 修改备注：
 * Version:  1.0.0
 */

public class HnRoomSoundEffectDialog extends AppCompatDialogFragment {
    private final String SoundEffect_Data = "SoundEffect_Data";
    private boolean mGetServerData = false;
    @BindView(R.id.llRoot)
    LinearLayout llRoot;
    @BindView(R.id.mRecycler)
    RecyclerView mRecycler;
    private Activity mActivity;
    private static HnRoomSoundEffectDialog dialog;
    private Unbinder mUnbinder;

    private List<HnRoomSoundEffectModel.DBean.ListBean> mData = new ArrayList<>();
    private CommRecyclerAdapter mAdapter;
    private String mRoomId;
    private boolean mOnPlaying = false;
    private int mSelectItemPos = -1;
    protected long mClickTime = 0;

    private int height = 0;

    /**
     * 判断是否可点击
     *
     * @return
     */
    protected boolean showCanClickTouch() {
        if ((System.currentTimeMillis() - mClickTime) < 1000) return false;
        mClickTime = System.currentTimeMillis();
        return true;
    }
    @Override
    public void onDestroyView() {
        super.onDestroyView();
        if (mUnbinder != null) mUnbinder.unbind();
    }

    public static HnRoomSoundEffectDialog newInstance(String room_id) {
        dialog = new HnRoomSoundEffectDialog();
        Bundle bundle = new Bundle();
        bundle.putString("room_id", room_id);
        dialog.setArguments(bundle);
        return dialog;
    }

    public static HnRoomSoundEffectDialog newInstance(String room_id,int height) {
        dialog = new HnRoomSoundEffectDialog();
        Bundle bundle = new Bundle();
        bundle.putString("room_id", room_id);
        bundle.putInt("height", height);
        dialog.setArguments(bundle);
        return dialog;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        mActivity = getActivity();
    }

    @Override
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        mRoomId = getArguments().getString("room_id");
        height = getArguments().getInt("height");

        View view = View.inflate(mActivity, R.layout.dialog_room_sound_effect, null);
        mUnbinder = ButterKnife.bind(this, view);
        initAdapter();
        initData();

        llRoot.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() {
            @Override
            public void onGlobalLayout() {
                height = height + llRoot.getHeight() - 56;
                if (getDialog() != null){
                    Window window = getDialog().getWindow();
                    if (window != null){
                        WindowManager.LayoutParams params = window.getAttributes();
                        params.height = height;
                        window.setAttributes(params);
                    }
                }
                llRoot.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            }
        });

        Dialog dialog = new Dialog(mActivity, R.style.PXBottomTraDialog);
        dialog.setContentView(view);
        Window window = dialog.getWindow();
        window.setGravity(Gravity.BOTTOM);
        WindowManager.LayoutParams params = window.getAttributes();
        params.width = (mActivity.getWindowManager().getDefaultDisplay().getWidth());
        window.setAttributes(params);
        return dialog;
    }

    private void initData() {

        ZegoMusicPlayer.getInstance().setOnPlayEndListener(new ZegoMusicPlayer.OnPlayEndListener() {
            @Override
            public void onPlayEnd() {
                mOnPlaying = false;
                mSelectItemPos = -1;
                if (mAdapter != null)
                    mAdapter.notifyDataSetChanged();
            }
        });

        HnRoomSoundEffectModel.DBean bean = Hawk.get(SoundEffect_Data);
        if (bean == null || bean.getList() == null || bean.getList().size() < 1) {
            mGetServerData = true;
            getSoundEffectData();
        } else {
            mGetServerData = false;
            mData.clear();
            mData.addAll(bean.getList());
            mAdapter.notifyDataSetChanged();
            getSoundEffectData();
        }
    }

    private void initAdapter() {
        mAdapter = new CommRecyclerAdapter() {
            @Override
            protected void onBindView(BaseViewHolder holder, int position) {
                if (position >= mData.size()) return;
                holder.setTextViewText(R.id.mTvName, mData.get(position).getSound_effect_name());
                if (mSelectItemPos == position) {
                    holder.getView(R.id.mTvName).setBackgroundResource(R.drawable.icon_room_sound_effect_bg);
                } else {
                    holder.getView(R.id.mTvName).setBackgroundResource(R.drawable.shape_white_max);
                }
            }

            @Override
            protected int getLayoutID(int position) {
                return R.layout.adapter_room_sound_effect;
            }

            @Override
            public int getItemCount() {
                return mData.size();
            }
        };
        mRecycler.setLayoutManager(new HnLinearLayoutManager(getActivity(), LinearLayoutManager.HORIZONTAL, false));
        mRecycler.setHasFixedSize(true);
        mRecycler.setAdapter(mAdapter);
        mAdapter.setOnItemClickListener(new OnItemClickListener() {
            @Override
            public void onItemClick(int position) {
                if (position < 0) return;
                if (position >= mData.size()) return;
                if (!showCanClickTouch()) return;
                if (mOnPlaying) return;
                mOnPlaying = true;
                mSelectItemPos = position;
                mAdapter.notifyDataSetChanged();

                String filePath = Hawk.get(SoundEffect_Data + mData.get(position).getSound_effect_id());

                if (!TextUtils.isEmpty(filePath)) {
                    File file = new File(filePath);
                    if (file != null && file.exists()) {
                        ZegoMusicPlayer.getInstance().playSoundEffect(filePath);
                        return;
                    }
                }

                HnCheckPermissionUtil.getInstance().setOnCheckPermissionListener(new HnCheckPermissionUtil.OnCheckPermissionListener() {
                    @Override
                    public void onGranted() {
                        downMusic(mData.get(position).getSound_effect_source(), mData.get(position).getSound_effect_id());
                        ZegoMusicPlayer.getInstance().playSoundEffect(mData.get(position).getSound_effect_source());
                    }

                    @Override
                    public void onDenied(String message) {
                        HnCheckPermissionUtil.getInstance().showToSettingDialog(getActivity(), message);
                    }

                    @Override
                    public void rationale(boolean goPeimission) {

                    }
                }).checkPermission(getActivity(), Permission.Group.STORAGE);
            }
        });
    }


    @Override
    public void show(FragmentManager manager, String tag) {
        try {
            //在每个add事务前增加一个remove事务，防止连续的add
            manager.beginTransaction().remove(this).commitAllowingStateLoss();
            super.show(manager, "soundEffect");
        } catch (Exception e) {
            //同一实例使用不同的tag会异常,这里捕获一下
            e.printStackTrace();
        }

    }


    public void getSoundEffectData() {
        OkGo.<HnRoomSoundEffectModel>post(NetConstant.setHttpUrl(HnUrl.LIVE_ROOM_GETSOUNDEFFECT))
                .params("room_id", mRoomId)
                .isMultipart(true)
                .execute(new JsonCallback<HnRoomSoundEffectModel>() {
                    @Override
                    public void onRequestSuccess(HnRoomSoundEffectModel model, String response) {

                        if (model.getD() != null && model.getD().getList() != null && model.getD().getList().size() > 0) {
                            Hawk.put(SoundEffect_Data, model.getD());
                            if (getActivity() == null) return;
                            if (mGetServerData) {
                                mData.clear();
                                mData.addAll(model.getD().getList());
                                mAdapter.notifyDataSetChanged();
                            }
                        } else if (getActivity() != null && isAdded()) {
                            dismissAllowingStateLoss();
                        }

                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (getActivity() != null && isAdded()) {
                            dismissAllowingStateLoss();
                        }
                    }
                });
    }


    @OnClick(R.id.mSpace)
    public void onViewClicked() {
        dismissAllowingStateLoss();
    }

    @Override
    public void onDismiss(DialogInterface dialog) {
        super.onDismiss(dialog);
        ZegoMusicPlayer.getInstance().setOnPlayEndListener(null);
    }

    public void downMusic(String url, String soundId) {
        if (TextUtils.isEmpty(url) || !url.toLowerCase().startsWith("http")) return;
        try {
            int firstIndex = url.lastIndexOf("/");
            String fileName = url.substring(firstIndex + 1);
            String dir = HnUiUtils.getContext().getExternalFilesDir(null) + "/soundEffect/";
            String path = dir + fileName;
            File downloadFile = null;
            //主目录
            File mainFile = new File(dir);
            if (!mainFile.exists()) {
                mainFile.mkdirs();
            }
            if (mainFile != null && mainFile.exists()) {
                downloadFile = new File(path);
                if (downloadFile.exists()) {
                    downloadFile.delete();
                }
                downloadFile.createNewFile();
                OkDownload.request(soundId, OkGo.<File>get(url))//
                        .priority(1)//
                        .extra1(url)//
                        .save()//
                        .register(new DownloadListener(soundId) {
                            @Override
                            public void onStart(Progress progress) {
                            }

                            @Override
                            public void onProgress(Progress progress) {
                            }

                            @Override
                            public void onError(Progress progress) {
                            }

                            @Override
                            public void onFinish(File file, Progress progress) {
                                //更新数据
                                Hawk.put(SoundEffect_Data + soundId, file.getAbsolutePath());
                            }

                            @Override
                            public void onRemove(Progress progress) {
                            }
                        })
                        .start();
            }
        } catch (Exception e) {
        }

    }
}
