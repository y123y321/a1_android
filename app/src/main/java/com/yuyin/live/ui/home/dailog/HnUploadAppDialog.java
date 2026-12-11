package com.yuyin.live.ui.home.dailog;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Dialog;
import android.app.DialogFragment;
import android.app.FragmentManager;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Environment;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.TextView;

import com.hn.library.control.HnAppConfigUtil;
import com.hn.library.permission.HnCheckPermissionUtil;
import com.hn.library.permission.InstallRationale;
import com.hn.library.utils.HnDimenUtil;
import com.hn.library.utils.HnToastUtils;
import com.yanzhenjie.permission.Action;
import com.yanzhenjie.permission.AndPermission;
import com.yanzhenjie.permission.runtime.Permission;
import com.yuyin.live.R;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.control.down.VideoMaterialDownloadManager;
import com.hn.library.control.down.VideoMaterialDownloadProgress;

import java.io.File;

import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import butterknife.Unbinder;


/**
 * @创建者 songxuefeng
 * @创建时间 2016/12/8 9:50
 * @描述 升级apk
 */
@SuppressLint("NewApi")
public class HnUploadAppDialog extends DialogFragment implements DialogInterface.OnKeyListener {
    @BindView(R.id.px_dialog_description)
    TextView mPxDialogDescription;
    @BindView(R.id.px_dialog_ok)
    TextView mPxDialogOk;
    @BindView(R.id.mTvVersion)
    TextView mTvVersion;
    @BindView(R.id.mIvCancle)
    ImageView mIvCancle;

    private Activity mActivity;
    private String mDownUrl;

    private String mIsForce = "N";
    private String content, versionName;

    public static HnUploadAppDialog newInstance(String downurl, String versionName, String is_force, String content) {
        Bundle args = new Bundle();
        args.putString("downurl", downurl);
        args.putString("versionName", versionName);
        args.putString("mIsForce", is_force);
        args.putString("content", content);
        HnUploadAppDialog fragment = new HnUploadAppDialog();
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        mActivity = getActivity();
        Bundle bundle = getArguments();
        mDownUrl = bundle.getString("downurl");
        mIsForce = bundle.getString("mIsForce");
        content = bundle.getString("content");
        versionName = bundle.getString("versionName");

    }
    private Unbinder mUnbinder;

    @Override
    public Dialog onCreateDialog(Bundle savedInstanceState) {

        View rootView = View.inflate(mActivity, R.layout.dialog_upgrade, null);
        mUnbinder=  ButterKnife.bind(this, rootView);

        mTvVersion.setText(versionName);
        mPxDialogDescription.setText(TextUtils.isEmpty(content) ? HnUiUtils.getString(R.string.str_version_new_upload) : content);
        if ("Y".equals(mIsForce)) {
            mIvCancle.setVisibility(View.INVISIBLE);
        } else {
            mIvCancle.setVisibility(View.VISIBLE);
        }


        Dialog dialog = new Dialog(mActivity, R.style.PXRightDialog);
        dialog.setContentView(rootView);
        dialog.setCanceledOnTouchOutside(false);
        Window alertWindow = dialog.getWindow();
        alertWindow.setGravity(Gravity.CENTER);
        WindowManager.LayoutParams params = alertWindow.getAttributes();
        params.width = HnDimenUtil.dp2px(getActivity(), 296);
        alertWindow.setAttributes(params);

        dialog.setOnKeyListener(this);
        return dialog;
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        mPxDialogOk = null;
        if(mUnbinder!=null)mUnbinder.unbind();
    }

    @OnClick({R.id.px_dialog_ok, R.id.mIvCancle})
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.px_dialog_ok:
                if (TextUtils.isEmpty(mDownUrl)) {
                    HnToastUtils.showToastShort("安装包地址错误，请前往应用商店更新");
                    return;
                }
                checkPermission();
                break;
            case R.id.mIvCancle:
                dismiss();
                break;
        }
    }

    private void checkPermission() {
        if (mActivity == null || getActivity() == null) return;
        HnCheckPermissionUtil.getInstance().setOnCheckPermissionListener(new HnCheckPermissionUtil.OnCheckPermissionListener() {
            @Override
            public void onGranted() {
                downApk();
            }

            @Override
            public void onDenied(String message) {

            }

            @Override
            public void rationale(boolean go) {

            }
        }).checkPermission(getActivity(), Permission.Group.STORAGE);

    }


    private void downApk() {
        if (mPxDialogOk == null || mIvCancle == null) {
            return;
        }
        mPxDialogOk.setEnabled(false);
        mIsForce = "Y";
        mIvCancle.setVisibility(View.INVISIBLE);
        final VideoMaterialDownloadProgress downloadProgress = VideoMaterialDownloadManager.getInstance().get("YuYinShiPinJiaoYou" + System.currentTimeMillis(), mDownUrl);
        final VideoMaterialDownloadProgress.Downloadlistener listener = new VideoMaterialDownloadProgress.Downloadlistener() {
            @Override
            public void onDownloadFail(final String errorMsg) {
                if (mActivity == null || mPxDialogOk == null) return;
                mActivity.runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        HnToastUtils.showToastShort(errorMsg);
                        if(mIvCancle!=null)   mIvCancle.setVisibility(View.VISIBLE);
                        if (mPxDialogOk != null) mPxDialogOk.setEnabled(true);
                        if (mPxDialogOk != null)
                            mPxDialogOk.setText(HnUiUtils.getString(R.string.now_start_updata));
                    }
                });
            }

            @Override
            public void onDownloadProgress(final int progress) {
                if (mActivity == null || mPxDialogOk == null) return;
                mActivity.runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        if (mPxDialogOk != null) mPxDialogOk.setText(progress + "%");
                    }
                });
            }

            @Override
            public void onDownloadSuccess(final String filePath) {
                if (mActivity == null || mPxDialogOk == null) {
                    if (mActivity != null) {
                        mActivity.runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                installNormal(filePath);
                            }
                        });
                    }
                    return;
                } else {
                    mActivity.runOnUiThread(new Runnable() {
                        @Override
                        public void run() {
                            if(mIvCancle!=null)   mIvCancle.setVisibility(View.VISIBLE);
                            if (mPxDialogOk != null) mPxDialogOk.setEnabled(true);
                            if (mPxDialogOk != null)
                                mPxDialogOk.setText(HnUiUtils.getString(R.string.now_start_updata));
                            installNormal(filePath);
                        }
                    });
                }
            }
        };
        downloadProgress.start(listener);
    }

    /**
     * Request to read and write external storage permissions.
     */
    private void installNormal(String path) {
        try {
            if (getActivity() == null || TextUtils.isEmpty(path)) {
                HnToastUtils.showToastShort(getString(R.string.upload_fail_to_weixin_upload, HnAppConfigUtil.getAppName()));
                return;
            }
            AndPermission.with(getActivity())
                    .install()
                    .file(new File(path))
                    .rationale(new InstallRationale())
                    .onGranted(new Action<File>() {
                        @Override
                        public void onAction(File data) {
                            // Installing.
                        }
                    })
                    .onDenied(new Action<File>() {
                        @Override
                        public void onAction(File data) {
                            mIsForce = "N";
                            HnToastUtils.showToastShort(HnUiUtils.getString(R.string.install_apk_permission_to_set));
                        }
                    })
                    .start();
        } catch (Exception e) {
            mIsForce = "N";
            HnToastUtils.showToastShort(getString(R.string.upload_fail_to_weixin_upload, HnAppConfigUtil.getAppName()));
        }

    }

    public static boolean externalAvailable() {
        return Environment.MEDIA_MOUNTED.equals(Environment.getExternalStorageState());
    }

    @Override
    public void show(FragmentManager manager, String tag) {
        try {
            if (this.getDialog() != null && this.getDialog().isShowing()) {

            } else {
                //在每个add事务前增加一个remove事务，防止连续的add
                manager.beginTransaction().remove(this).commitAllowingStateLoss();
                super.show(manager, "HnUploadAppDialog");
            }
        } catch (Exception e) {
            //同一实例使用不同的tag会异常,这里捕获一下
            e.printStackTrace();
        }

    }

    @Override
    public boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        if (i == KeyEvent.KEYCODE_BACK && "Y".equals(mIsForce)) {
            return true;
        }
        return false;
    }
}
