package com.rance.chatui.ui;

import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.Nullable;

import com.bumptech.glide.Glide;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.target.Target;
import com.hn.library.base.BaseActivity;
import com.hn.library.permission.HnCheckPermissionUtil;
import com.hn.library.progressbar.progress.MagicProgressCircle;
import com.hn.library.utils.HnLogUtils;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.utils.HnUtils;
import com.hn.library.view.image.PinchImageView;
import com.lzy.okgo.OkGo;
import com.lzy.okgo.model.Progress;
import com.lzy.okgo.request.GetRequest;
import com.lzy.okserver.OkDownload;
import com.lzy.okserver.download.DownloadListener;
import com.rance.chatui.R;
import com.rance.chatui.enity.MessageType;
import com.yanzhenjie.permission.runtime.Permission;

import java.io.File;


public class HnLookImageActivity extends BaseActivity {
    private final int TIME_DELAY = 0x010010;

    PinchImageView mIv;
    ImageView ivBack;
    TextView mTvTime;
    MagicProgressCircle mProgressCircle;
    private int mTimeNum = 5;
    private boolean isShow = false;
    private String mDialogId;
    private String isOnDestory = MessageType.READ_NORAML;
    private String url;

    @Override
    public int getContentViewId() {
        return R.layout.activity_look_image;
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {
        setShowTitleBar(false);
        setImmersionStatue();
        ivBack = findViewById(R.id.iv_back);
        mIv = findViewById(R.id.image);
        mTvTime = findViewById(R.id.mTvTime);
        mProgressCircle = findViewById(R.id.mProgressCircle);
        ivBack.setImageResource(R.drawable.ic_back_white);
        ivBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
        mIv.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
        url = getIntent().getStringExtra("url");
        mDialogId = getIntent().getStringExtra("dialog_id");
        isOnDestory = getIntent().getStringExtra("read_type");
        findViewById(R.id.mIvDown).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                HnCheckPermissionUtil.getInstance().setOnCheckPermissionListener(new HnCheckPermissionUtil.OnCheckPermissionListener() {
                    @Override
                    public void onGranted() {
                        downImage(url);
                    }

                    @Override
                    public void onDenied(String message) {
                        HnCheckPermissionUtil.getInstance().showToSettingDialog(HnLookImageActivity.this, message);
                    }

                    @Override
                    public void rationale(boolean goPeimission) {

                    }
                }).checkPermission(HnLookImageActivity.this, Permission.Group.STORAGE);

            }
        });

        Glide.with(this)
                .load(url)
                .override(540,960)
                .listener(new RequestListener<Drawable>() {
                    @Override
                    public boolean onLoadFailed(@Nullable GlideException e, Object model, Target<Drawable> target, boolean isFirstResource) {
                        return false;
                    }

                    @Override
                    public boolean onResourceReady(Drawable resource, Object model, Target<Drawable> target, DataSource dataSource, boolean isFirstResource) {
                        isShow = true;
                        if (!TextUtils.isEmpty(mDialogId) && MessageType.READ_ONCE.equals(isOnDestory)) {
                            if (mTvTime != null) mTvTime.setVisibility(View.VISIBLE);
                        }

                        return false;
                    }
                })
                .placeholder(R.drawable.icon_def_place_one)
                .error(R.drawable.icon_def_place_one)
                .into(mIv);

    }


    @Override
    public void getInitData() {

    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        destoryMsg();

    }

    private void destoryMsg() {
        if (TextUtils.isEmpty(mDialogId) || !MessageType.READ_ONCE.equals(isOnDestory) || !isShow)
            return;
    }


    private void downImage(String url) {
        if (TextUtils.isEmpty(url)) return;
        if (!url.toLowerCase().startsWith("http")) {
            HnToastUtils.showToastShort("非网络图片无法下载");
            return;
        }
        String path = HnUiUtils.getContext().getExternalFilesDir(null) + "/" + HnUtils.getPackageName() + "/images/";
        File dirFile = new File(path);
        if (!dirFile.exists()) {
            dirFile.mkdirs();
        }

        GetRequest<File> request = OkGo.<File>get(url);
        long l = System.currentTimeMillis();
        //这里第一个参数是tag，代表下载任务的唯一标识，传任意字符串都行，需要保证唯一,我这里用url作为了tag
        OkDownload.request(l + "", request)//
                .priority(1)//
                .folder(path)
                .fileName("tt" + l + "." + url.substring(url.lastIndexOf(".") + 1))
                .save()//
                .register(new DownloadListener(l + "") {
                    @Override
                    public void onStart(Progress progress) {

                    }

                    @Override
                    public void onProgress(final Progress progress) {
                        runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                if (mProgressCircle != null) {
                                    mProgressCircle.setPercent(progress.fraction);
                                }
                            }
                        });
                    }

                    @Override
                    public void onError(Progress progress) {
                        HnLogUtils.e("");
                    }

                    @Override
                    public void onFinish(File file, Progress progress) {
                        //更新数据
                        try {
                            if (mProgressCircle != null) {
                                mProgressCircle.setPercent(0);
                            }
                            if (file.exists()) {

                                Intent scanIntent = new Intent(Intent.ACTION_MEDIA_SCANNER_SCAN_FILE);
                                scanIntent.setData(Uri.fromFile(file));
                                sendBroadcast(scanIntent);
                                HnToastUtils.showToastShort("保存成功");
                            }
                        } catch (Exception e) {
                        }
                    }

                    @Override
                    public void onRemove(Progress progress) {

                    }
                })
                .start();
    }
}
