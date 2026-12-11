package com.rance.chatui.ui.fragment;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.hardware.Camera;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.MediaStore;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.core.content.FileProvider;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.alibaba.android.arouter.launcher.ARouter;
import com.control.TxPictureSelectControl;
import com.hn.library.base.adapter.BaseViewHolder;
import com.hn.library.base.adapter.CommRecyclerAdapter;
import com.hn.library.config.HnConstants;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.permission.HnCheckPermissionUtil;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.interfaces.OnResultCallbackSingleListener;
import com.rance.chatui.R;
import com.rance.chatui.base.BaseChatFragment;
import com.rance.chatui.enity.MessageFunctionEntity;
import com.rance.chatui.ui.OnSendFunctionMsgListener;
import com.hn.library.view.edit.HnSkinTextView;
import com.rance.chatui.util.ChatCameraExecutor;
import com.rance.chatui.util.ChatFileHelper;
import com.yanzhenjie.permission.runtime.Permission;


import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;

/**
 * 作者：Rance on 2016/12/13 16:01
 * 邮箱：rance935@163.com
 */
public class ChatFunctionChatFragment extends BaseChatFragment {
    private final int Album = 1;//相册
    private final int TakePhoto = 2;//拍照
    private final int Video = 3;//视频
    private View rootView;
    private static final int CROP_PHOTO = 2;
    private static final int CHOOSE_PHOTO = 10;
    private OnSendFunctionMsgListener mOnSendFunctionMsgListener;
    private RecyclerView mRecycler;
    private CommRecyclerAdapter mAdapter;
    private List<MessageFunctionEntity> mData = new ArrayList<>();

    public static ChatFunctionChatFragment newInstance() {
        ChatFunctionChatFragment fragment = new ChatFunctionChatFragment();
        return fragment;
    }

    public void setOnSendImgMsgListener(OnSendFunctionMsgListener onSendFunctionMsgListener) {
        mOnSendFunctionMsgListener = onSendFunctionMsgListener;
    }

    @Nullable
    @Override
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        if (rootView == null) {
            rootView = inflater.inflate(R.layout.fragment_chat_function, container, false);
            mRecycler = rootView.findViewById(R.id.mRecycler);
        }
        return rootView;
    }

    @Override
    public void onViewCreated(View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);


        mData.clear();
        mData.add(new MessageFunctionEntity(Album, "相片", R.drawable.chat_album));
        mData.add(new MessageFunctionEntity(Video, "视频", R.drawable.chat_video));

        mRecycler.setLayoutManager(new GridLayoutManager(mActivity, 5));
        mRecycler.setHasFixedSize(true);
        mAdapter = new CommRecyclerAdapter() {
            @Override
            protected void onBindView(BaseViewHolder holder, final int position) {
                if (position >= mData.size()) return;
                HnSkinTextView mTvItem = holder.getView(R.id.mTvItem);
                mTvItem.setText(mData.get(position).getName());
                mTvItem.setTopDrawable(mData.get(position).getImageId());
                mTvItem.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        checkPermission(mData.get(position).getType());
                    }
                });
            }

            @Override
            protected int getLayoutID(int position) {
                return R.layout.item_chat_function;
            }

            @Override
            public int getItemCount() {
                return mData.size();
            }
        };
        mRecycler.setAdapter(mAdapter);
    }


    private void checkPermission(final int type) {
        HnCheckPermissionUtil.getInstance().setOnCheckPermissionListener(new HnCheckPermissionUtil.OnCheckPermissionListener() {
            @Override
            public void onGranted() {
                if (mActivity == null) return;
                if (TakePhoto == type) {
                    takePhoto();
                } else if (Album == type) {
                    choosePhoto();
                } else if (Video == type) {

                    TxPictureSelectControl.getInstance().selectPictureVideo(getActivity(), false,
                            new OnResultCallbackSingleListener() {

                                @Override
                                public void onResult(LocalMedia result) {
                                    if (result.getDuration() < 5 * 1000) {
                                        HnToastUtils.showCenterToast("请选择大于5秒的视频");
                                        return;
                                    }
                                    if (result.getDuration() >= (60 * 1000)) {
                                        HnToastUtils.showCenterToast("请选择小于60秒的视频");
                                        return;
                                    }

                                    if (mOnSendFunctionMsgListener != null) {
                                        mOnSendFunctionMsgListener.onSendVideoMsg(result.getSandboxPath(), result.getVideoThumbnailPath());
                                    }

                                }

                                @Override
                                public void onCancel() {

                                }
                            });
                }
            }

            @Override
            public void onDenied(String message) {
                HnCheckPermissionUtil.getInstance().showToSettingDialog(getActivity(), message);
            }

            @Override
            public void rationale(boolean go) {

            }
        }).checkPermission(mActivity, Permission.Group.STORAGE);


    }

    /**
     * 从相册选取图片
     */
    private void choosePhoto() {
        TxPictureSelectControl.getInstance().selectPictureImage(getActivity(), false, true, true, true,
                new OnResultCallbackSingleListener() {

                    @Override
                    public void onResult(LocalMedia result) {
                        if (!TextUtils.isEmpty(result.getCompressPath())) {
                            if (mOnSendFunctionMsgListener != null) {
                                mOnSendFunctionMsgListener.onSendImgMsg(result.getCompressPath());
                            }
                        }
                    }

                    @Override
                    public void onCancel() {

                    }
                });
    }

    /**
     * 拍照
     */
    private void takePhoto() {
        startCamera(getActivity(), ChatFunctionChatFragment.this, ChatFileHelper.DEFAULT_SUB_DIR);
    }


    @Override
    public void onActivityResult(int req, int res, Intent data) {
        switch (req) {
            case CROP_PHOTO://拍照
                if (res == Activity.RESULT_OK) {
                    try {
                        if (mOutputFile != null && mOutputFile.exists())
                            if (mOnSendFunctionMsgListener != null) {
                                mOnSendFunctionMsgListener.onSendImgMsg(mOutputFile.getAbsolutePath());
                            }
                    } catch (Exception e) {
                    }
                } else {
                }
                break;

            default:
                break;
        }
    }


    public String getRealPathFromURI(Uri contentUri) {
        String res = null;
        String[] proj = {MediaStore.Images.Media.DATA};
        Cursor cursor = getActivity().getContentResolver().query(contentUri, proj, null, null, null);
        if (cursor.moveToFirst()) {
            int column_index = cursor.getColumnIndexOrThrow(MediaStore.Images.Media.DATA);
            res = cursor.getString(column_index);
        }
        cursor.close();
        return res;
    }


    @Override
    public void onDestroy() {
        super.onDestroy();
    }

    private String mSourceFilePath;
    private File mOutputFile;

    public void startCamera(final Activity activity, final Fragment fragment, final String subFolderPath) {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.M || !takePhotoSecure(activity, fragment, subFolderPath)) {
            FutureTask<Boolean> task = ChatCameraExecutor.getInstance().runWorker(new Callable<Boolean>() {
                @Override
                public Boolean call() throws Exception {
                    try {
                        // try...try...try
                        Camera camera = Camera.open();
                        camera.release();
                    } catch (Exception e) {
                        return false;
                    }
                    return true;
                }
            });
            try {
                if (task != null && task.get()) {
                    startCameraIntent(activity, fragment, subFolderPath, MediaStore.ACTION_IMAGE_CAPTURE, CROP_PHOTO);
                } else {
//                    callbackError();
                }
            } catch (InterruptedException | ExecutionException ignore) {
//                callbackError();
            }

        }
    }

    private boolean takePhotoSecure(Activity activity, Fragment fragment, String subDir) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.JELLY_BEAN_MR1) {
            try {
                startCameraIntent(activity, fragment, subDir, MediaStore.ACTION_IMAGE_CAPTURE, CROP_PHOTO);
                return true;
            } catch (ActivityNotFoundException ignore) {
                return false;
            }
        }
        return false;
    }

    private void startCameraIntent(final Activity activity, final Fragment fragment, String subFolder,
                                   final String action, final int requestCode) {
        final String cameraOutDir = ChatFileHelper.getExternalDCIM(subFolder);
        try {
            if (ChatFileHelper.createFile(cameraOutDir)) {
                mOutputFile = new File(cameraOutDir, System.currentTimeMillis() + ".jpg");
                mSourceFilePath = mOutputFile.getPath();
                Intent intent = new Intent(action);
                Uri uri = getFileUri(activity.getApplicationContext(), mOutputFile);
                intent.putExtra(MediaStore.EXTRA_OUTPUT, uri);
                try {
//                    startActivityForResult(activity, fragment, intent, requestCode);
                    startActivityForResult(intent, requestCode);
                } catch (ActivityNotFoundException ignore) {
//                    callbackError();
                }

            }
        } catch (ExecutionException | InterruptedException e) {
        }

    }

    private Uri getFileUri(@NonNull Context context, @NonNull File file) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
            return FileProvider.getUriForFile(context,
                    /*context.getApplicationContext().getPackageName() + ".file.provider"*/ context.getResources().getString(R.string.file_authorities), mOutputFile);
        } else {
            return Uri.fromFile(file);
        }
    }


}
