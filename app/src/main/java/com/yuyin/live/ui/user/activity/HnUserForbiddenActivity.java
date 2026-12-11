package com.yuyin.live.ui.user.activity;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;


import com.control.TxPictureSelectControl;
import com.hn.library.base.BaseActivity;
import com.hn.library.base.adapter.BaseViewHolder;
import com.hn.library.base.adapter.CommRecyclerAdapter;
import com.hn.library.config.HnUrl;
import com.hn.library.config.NetConstant;
import com.hn.library.control.HnAppConfigUtil;
import com.hn.library.control.HnUpLoadPhotoControl;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.okgocallback.HnHashMap;
import com.hn.library.okgocallback.JsonCallback;
import com.hn.library.permission.HnCheckPermissionUtil;
import com.hn.library.recycler.HnLinearLayoutManager;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.interfaces.OnResultCallbackSingleListener;
import com.lzy.okgo.OkGo;
import com.reslibrarytwo.bean.HnLocalImageModel;
import com.reslibrarytwo.bean.HnReportDataBean;
import com.reslibrarytwo.model.BaseResponseModel;
import com.yanzhenjie.permission.runtime.Permission;
import com.yuyin.live.R;

import com.yuyin.live.room.dialog.HnRoomReportSuccessDialog;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;


/**
 * 封禁用户
 */
public class HnUserForbiddenActivity extends BaseActivity {
    @BindView(R.id.mTypeRecycler)
    RecyclerView mTypeRecycler;
    @BindView(R.id.mEtReason)
    EditText mEtReason;
    @BindView(R.id.mImageRecycler)
    RecyclerView mImageRecycler;
    @BindView(R.id.mTvCommit)
    TextView mTvCommit;

    @BindView(R.id.mRgDeviceModel)
    RadioGroup mRgDeviceModel;
    @BindView(R.id.mRbDeviceYes)
    RadioButton mRbDeviceYes;
    @BindView(R.id.mRbDeviceNo)
    RadioButton mRbDeviceNo;
    private boolean mCheckDevice = true;

    @BindView(R.id.mRgIpModel)
    RadioGroup mRgIpModel;
    @BindView(R.id.mRbIpYes)
    RadioButton mRbIpYes;
    @BindView(R.id.mRbIpNo)
    RadioButton mRbIpNo;
    private boolean mCheckIp = true;

    private CommRecyclerAdapter mTypeAdapter;
    private CommRecyclerAdapter mImageAdapter;

    private List<HnReportDataBean> mTypeData = new ArrayList<>();
    private List<HnLocalImageModel> mImageData = new ArrayList<>();
    private List<String> mSelectImageData = new ArrayList<>();
    private String to_user_id;
    private HnRoomReportSuccessDialog mSuccessDialog;

    private int checkPos = 0;//选中下标

    public static void luncher(Activity activity, String to_user_id,String userName) {
        activity.startActivity(
                new Intent(activity, HnUserForbiddenActivity.class)
                        .putExtra("to_user_id", to_user_id)
                        .putExtra("userName", userName)
        );
    }

    @Override
    public int getContentViewId() {
        return R.layout.activity_user_report;
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {
        to_user_id = getIntent().getStringExtra("to_user_id");
        setMainColorTitleBar();
        setTitle("封号：" + getIntent().getStringExtra("userName"));
        setShowBack(true);
        initView();
        initRb();
    }

    private void initRb() {
        mRbDeviceYes.setChecked(mCheckDevice);
        mRbDeviceNo.setChecked(!mCheckDevice);
        mRgDeviceModel.setOnCheckedChangeListener((group, checkedId) -> {
            switch (checkedId) {
                case R.id.mRbDeviceYes:
                    mCheckDevice = true;
                    break;
                case R.id.mRbDeviceNo:
                    mCheckDevice = false;
                    break;
            }
        });

        mRbIpYes.setChecked(mCheckIp);
        mRbIpNo.setChecked(!mCheckIp);
        mRgIpModel.setOnCheckedChangeListener((group, checkedId) -> {
            switch (checkedId) {
                case R.id.mRbIpYes:
                    mCheckIp = true;
                    break;
                case R.id.mRbIpNo:
                    mCheckIp = false;
                    break;
            }
        });
    }


    private void initView() {
        mTvCommit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                if (TextUtils.isEmpty(mEtReason.getText().toString().trim())) {
                    HnToastUtils.showToastShort(HnUiUtils.getString(R.string.input_report_content));
                    return;
                }
                mSelectImageData.clear();
                for (int i = 0; i < mImageData.size(); i++) {
                    if (!HnLocalImageModel.ADD.equals(mImageData.get(i).getType())) {
                        mSelectImageData.add(mImageData.get(i).getUrl());
                    }
                }

                if(mSelectImageData.size()==0){
                    HnToastUtils.showToastShort("请上传违规证据图");
                    return;
                }

                if (checkPos < mTypeData.size()){
                    reportUser(mTypeData.get(checkPos).getTypeId(),
                            mEtReason.getText().toString().trim(),
                            mSelectImageData.size() < 1 ? null : TextUtils.join(",", mSelectImageData));
                }
            }
        });
    }

    @Override
    public void getInitData() {
        initAdapter();
    }

    private void initAdapter() {
        initTypeData();
        mImageData.clear();
        HnLocalImageModel image = new HnLocalImageModel("", HnLocalImageModel.ADD);
        mImageData.add(image);

        mTypeRecycler.setLayoutManager(new GridLayoutManager(this, 2));
        mTypeAdapter = new CommRecyclerAdapter() {
            @Override
            protected void onBindView(BaseViewHolder holder, final int position) {
                TextView mTvReportType = holder.getView(R.id.mTvReportType);
                mTvReportType.setText(mTypeData.get(position).getTypeName());
                if (mTypeData.get(position).isSelect()) {
                    mTvReportType.setSelected(true);
                } else {
                    mTvReportType.setSelected(false);
                }
                mTvReportType.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        for (int i = 0;i < mTypeData.size();i++){
                            if (position == i){
                                checkPos = position;
                                mTypeData.get(i).setSelect(true);
                            }else {
                                mTypeData.get(i).setSelect(false);
                            }
                        }
                        mTypeAdapter.notifyDataSetChanged();
                    }
                });

            }

            @Override
            protected int getLayoutID(int position) {
                return R.layout.adapter_room_reprot_type;
            }

            @Override
            public int getItemCount() {
                return mTypeData.size();
            }
        };
        mTypeRecycler.setHasFixedSize(true);
        mTypeRecycler.setAdapter(mTypeAdapter);

        mImageRecycler.setLayoutManager(new HnLinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));
        mImageAdapter = new CommRecyclerAdapter() {
            @Override
            protected void onBindView(BaseViewHolder holder, final int position) {
                HnLocalImageModel item = mImageData.get(position);
                if (HnLocalImageModel.ADD.equals(item.getType())) {
                    holder.getView(R.id.mIvImage).setVisibility(View.GONE);
                    holder.getView(R.id.mIvAddImage).setVisibility(View.VISIBLE);
                    holder.getView(R.id.mIvDelete).setVisibility(View.GONE);
                } else {
                    holder.getView(R.id.mIvImage).setVisibility(View.VISIBLE);
                    holder.getView(R.id.mIvAddImage).setVisibility(View.GONE);
                    FrescoExtKt.setControllerDefUrl(holder.getView(R.id.mIvImage), item.getUrl());
                    holder.getView(R.id.mIvDelete).setVisibility(View.VISIBLE);
                }
                holder.getView(R.id.mIvDelete).setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        mImageData.remove(position);
                        if (!HnLocalImageModel.ADD.equals(mImageData.get(mImageData.size() - 1).getType())) {
                            HnLocalImageModel entity = new HnLocalImageModel();
                            entity.setType(HnLocalImageModel.ADD);
                            mImageData.add(entity);
                        }
                        mImageAdapter.notifyDataSetChanged();
                    }
                });

                holder.getView(R.id.mIvAddImage).setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        checkPermission();
                    }
                });
            }

            @Override
            protected int getLayoutID(int position) {
                return R.layout.adapter_room_report_image;
            }

            @Override
            public int getItemCount() {
                return mImageData.size();
            }
        };
        mImageRecycler.setHasFixedSize(true);
        mImageRecycler.setAdapter(mImageAdapter);
    }

    private void initTypeData() {
        mTypeData.clear();
        if (HnAppConfigUtil.getmConfihBean() == null) return;
        if (HnAppConfigUtil.getmConfihBean().getForbid_duration() == null) return;
        if (HnAppConfigUtil.getmConfihBean().getForbid_duration().size() == 0) return;
        for (int i = 0;i < HnAppConfigUtil.getmConfihBean().getForbid_duration().size();i++){
            String time = HnAppConfigUtil.getmConfihBean().getForbid_duration().get(i);
            if (time == null) continue;
            if ("-1".equals(time)){
                mTypeData.add(new HnReportDataBean(time,"永久", i == 0));
            }else {
                mTypeData.add(new HnReportDataBean(time,time + "天", i == 0));
            }
        }
    }

    private void upLoadImag(String path) {
        showDoing("", null);
        HnUpLoadPhotoControl.getTenSign(path, HnUpLoadPhotoControl.UploadImage);
        HnUpLoadPhotoControl.setUpStutaListener(new HnUpLoadPhotoControl.UpStutaListener() {
            @Override
            public void uploadSuccess(final String key, Object token, int type) {
                if (isFinishing()) return;
                done();
                mImageData.remove(mImageData.size() - 1);
                HnLocalImageModel entity = new HnLocalImageModel();
                entity.setType(HnLocalImageModel.LOCAL_PATH);
                entity.setUrl(key);
                mImageData.add(entity);
                if (3 > mImageData.size()) {
                    HnLocalImageModel image = new HnLocalImageModel("", HnLocalImageModel.ADD);
                    mImageData.add(image);
                }
                mImageAdapter.notifyDataSetChanged();
            }

            @Override
            public void uploadProgress(int progress) {

            }

            @Override
            public void uploadError(int code, String msg) {
                done();
                HnToastUtils.showToastShort(msg);
            }
        });
    }

    private void checkPermission() {
        if (isFinishing()) return;
        HnCheckPermissionUtil.getInstance().setOnCheckPermissionListener(new HnCheckPermissionUtil.OnCheckPermissionListener() {
            @Override
            public void onGranted() {
                if (isFinishing()) return;
                TxPictureSelectControl.getInstance().selectPictureImage(HnUserForbiddenActivity.this, false, true, true, false,
                        new OnResultCallbackSingleListener() {
                            @Override
                            public void onResult(LocalMedia result) {
                                if (!TextUtils.isEmpty(result.getCompressPath())) {
                                    upLoadImag(result.getCompressPath());
                                }
                            }

                            @Override
                            public void onCancel() {

                            }
                        });
            }

            @Override
            public void onDenied(String message) {

            }

            @Override
            public void rationale(boolean go) {

            }
        }).checkPermission(this, Permission.Group.STORAGE);

    }

    private void reportUser(String duration, String content, String images) {
        HnHashMap map = new HnHashMap();
        if (!TextUtils.isEmpty(images)){
            map.put("images", images);
        }
        map.put("duration", duration);
        map.put("desc", content);
        map.put("to_user_id", to_user_id);
        map.put("device_forbid", mCheckDevice ? "Y":"N");
        map.put("ip_forbid", mCheckIp ? "Y":"N");

        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.FORBID_ACCOUNT))
                .params(map)
                .isMultipart(true)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (isFinishing() || mRgDeviceModel == null) return;
                        if (mSuccessDialog == null)
                            mSuccessDialog = HnRoomReportSuccessDialog.newInstance();
                        mSuccessDialog.show(getSupportFragmentManager(), "reportSuccess");
                        mRgDeviceModel.postDelayed(new Runnable() {
                            @Override
                            public void run() {
                                if (isFinishing()) return;
                                if (mSuccessDialog != null&&mSuccessDialog.isAdded()&&mSuccessDialog.isResumed()) mSuccessDialog.dismiss();
                                finish();
                            }
                        }, 1500);
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (isFinishing()) return;
                        HnToastUtils.showCenterToast( msg);
                    }
                });
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (mSelectImageData != null) mSelectImageData.clear();
        if (mImageData != null) mImageData.clear();
    }

}
