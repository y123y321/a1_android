package com.yuyin.live.ui.invite.activity;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;


import com.hn.library.base.BaseActivity;
import com.hn.library.permission.HnCheckPermissionUtil;
import com.hn.library.picker.photo_picker.HnPhotoUtils;
import com.hn.library.qrcodecreate.QRCodeUtil;
import com.hn.library.utils.EncryptUtils;
import com.hn.library.utils.HnDateUtils;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUtils;
import com.yanzhenjie.permission.runtime.Permission;
import com.yuyin.live.R;

import java.io.File;

import butterknife.BindView;
import butterknife.OnClick;

/**
 */

public class HnQCodeActivity extends BaseActivity {
    @BindView(R.id.mIvQRCode)
    ImageView mIvQRCode;
    @BindView(R.id.mTvSave)
    TextView mTvSave;
    @BindView(R.id.mRlSave)
    LinearLayout mRlSave;

    private String mUrl;

    public static void luncher(Activity activity, String url) {
        activity.startActivity(new Intent(activity, HnQCodeActivity.class).putExtra("url", url));
    }

    @Override
    public int getContentViewId() {
        return R.layout.activity_q_code;
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {
        setShowBack(true);
        setTitle(R.string.mine_invite_friend);
        if (savedInstanceState != null)
            mUrl = savedInstanceState.getString("url");
        else
            mUrl = getIntent().getStringExtra("url");
        mIvQRCode.setImageBitmap(QRCodeUtil.createQRCodeBitmap(mUrl, 300, BitmapFactory.decodeResource(this.getResources(), R.drawable.logo), 0.2F));
    }

    @Override
    public void getInitData() {

    }


    @OnClick(R.id.mTvSave)
    public void onViewClicked() {
        if (mRlSave == null) {
            HnToastUtils.showCenterToast( "保存失败，请重试");
            return;
        }
        HnCheckPermissionUtil.getInstance().setOnCheckPermissionListener(new HnCheckPermissionUtil.OnCheckPermissionListener() {
            @Override
            public void onGranted() {
                saveQRCode();
            }

            @Override
            public void onDenied(String message) {
                HnCheckPermissionUtil.getInstance().showToSettingDialog(HnQCodeActivity.this,message);
            }

            @Override
            public void rationale(boolean goPeimission) {

            }
        }).checkPermission(this, Permission.Group.STORAGE);
    }

    private void saveQRCode() {
        try {
            mTvSave.setVisibility(View.GONE);
            Bitmap screenshot = Bitmap.createBitmap(mRlSave.getWidth(), mRlSave.getHeight(), Bitmap.Config.ARGB_4444);
            Canvas canvas = new Canvas(screenshot);
            canvas.translate(-mRlSave.getScrollX(), -mRlSave.getScrollY());//我们在用滑动View获得它的Bitmap时候，获得的是整个View的区域（包括隐藏的），如果想得到当前区域，需要重新定位到当前可显示的区域
            mRlSave.draw(canvas);// 将 view 画到画布上
            String fileName = HnDateUtils.getCurrentDate("yyyyMMdd").toUpperCase() + EncryptUtils.encryptMD5ToString(HnUtils.createRandom(false, 5)) + ".png";
            File picFile = HnPhotoUtils.bitmapToFile(screenshot, fileName);
            if (picFile.exists()) {
                Intent scanIntent = new Intent(Intent.ACTION_MEDIA_SCANNER_SCAN_FILE);
                scanIntent.setData(Uri.fromFile(picFile));
                sendBroadcast(scanIntent);
                HnToastUtils.showCenterToast( "保存成功");
            }
        } catch (Exception e) {
            HnToastUtils.showCenterToast( "保存失败，请重试");
        } finally {
            if (mTvSave != null) mTvSave.setVisibility(View.VISIBLE);
        }
    }
}
