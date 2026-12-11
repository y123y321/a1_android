package com.yuyin.live.ui.user.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.EditText;

import com.control.TxPictureSelectControl;

import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.base.adapter.BaseViewHolder;
import com.hn.library.base.adapter.CommRecyclerAdapter;
import com.hn.library.config.HnUrl;
import com.hn.library.config.NetConstant;
import com.hn.library.control.HnUpLoadPhotoControl;
import com.hn.library.control.HnUserControl;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.okgocallback.HnHashMap;
import com.hn.library.okgocallback.JsonCallback;
import com.hn.library.permission.HnCheckPermissionUtil;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUtils;
import com.hn.library.view.group.KeyboardLayout;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.interfaces.OnResultCallbackSingleListener;
import com.lzy.okgo.OkGo;
import com.reslibrarytwo.bean.HnLocalImageModel;
import com.reslibrarytwo.model.BaseResponseModel;
import com.yanzhenjie.permission.runtime.Permission;
import com.yuyin.live.R;
import com.yuyin.live.ui.web.HnWebActivity;

import com.yuyin.live.ui.web.HnWebServiceActivity;
import com.yuyin.live.room.dialog.HnRoomReportSuccessDialog;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;
import butterknife.OnClick;

/**
 */

public class HnFeedbackActivity extends BaseActivity {
    @BindView(R.id.mEtReason)
    EditText mEtReason;
    @BindView(R.id.mImageRecycler)
    RecyclerView mImageRecycler;
    @BindView(R.id.mEtPhone)
    EditText mEtPhone;
    @BindView(R.id.mKeyBoard)
    KeyboardLayout mKeyBoard;

    private CommRecyclerAdapter mImageAdapter;
    private List<HnLocalImageModel> mImageData = new ArrayList<>();
    private List<String> mSelectImageData = new ArrayList<>();
    private HnRoomReportSuccessDialog mSuccessDialog;
    public static  void  luncher(Context context){
        context.startActivity(new Intent(context,HnFeedbackActivity.class));
    }

    @Override
    public int getContentViewId() {
        return R.layout.activity_feed_back;
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {
        setTitle(R.string.feedback);
        setShowBack(true);
//        setShowSubTitle(true);
        setMainColorTitleBar();
        mSubtitle.setText("联系客服");

        initAdapter();
        mKeyBoard.setOnTouchListener(new View.OnTouchListener() {
            @Override
            public boolean onTouch(View v, MotionEvent event) {
                HnUtils.hideSoftInputFrom(mEtPhone, HnFeedbackActivity.this);
                HnUtils.hideSoftInputFrom(mEtReason, HnFeedbackActivity.this);
                return false;
            }
        });
        mImageRecycler.setOnTouchListener(new View.OnTouchListener() {
            @Override
            public boolean onTouch(View v, MotionEvent event) {
                HnUtils.hideSoftInputFrom(mEtPhone, HnFeedbackActivity.this);
                HnUtils.hideSoftInputFrom(mEtReason, HnFeedbackActivity.this);
                return false;
            }
        });

        mSubtitle.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    if (HnUserControl.getInstance().haveCustomerServiceUrl()) {
                        HnWebServiceActivity.luncher(HnFeedbackActivity.this, "", HnUserControl.getInstance().getCustomerServiceUrl(), HnWebActivity.Help);
                    }
                } catch (Exception e) {
                }

//                if (!TextUtils.isEmpty(HnWriteLogSDCard.nowUsedFile)) {
//                    showDoing("", null);
//                    HnUpLoadPhotoControl.getTenSign(HnWriteLogSDCard.nowUsedFile, HnUpLoadPhotoControl.UploadFile, new HnUpLoadPhotoControl.UpStutaListener() {
//                        @Override
//                        public void uploadSuccess(String key, Object token, int type) {
//                            if (isFinishing()) return;
//                            done();
//                            HnToastUtils.showToastShort("上报成功");
//                        }
//
//                        @Override
//                        public void uploadProgress(int progress) {
//
//                        }
//
//                        @Override
//                        public void uploadError(int code, String msg) {
//                            done();
//
//                        }
//                    });
//                }
            }
        });
    }

    private void initAdapter() {
        mImageData.clear();
        HnLocalImageModel image = new HnLocalImageModel("", HnLocalImageModel.ADD);
        mImageData.add(image);


        mImageRecycler.setLayoutManager(new GridLayoutManager(this, 4));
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
                return R.layout.adapter_feekback_image;
            }

            @Override
            public int getItemCount() {
                return mImageData.size();
            }
        };
        mImageRecycler.setHasFixedSize(true);
        mImageRecycler.setAdapter(mImageAdapter);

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
                if (4 > mImageData.size()) {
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

    @Override
    public void getInitData() {

    }


    @OnClick(R.id.mTvCommit)
    public void onViewClicked() {

        if (TextUtils.isEmpty(mEtReason.getText().toString().trim())) {
            HnToastUtils.showCenterToast( "请描述您遇到的问题");
            return;
        }
        if (TextUtils.isEmpty(mEtPhone.getText().toString().trim())) {
            HnToastUtils.showCenterToast( "请填写您的联系方式（请填写QQ/手机号/邮箱）");
            return;
        }

        mSelectImageData.clear();
        for (int i = 0; i < mImageData.size(); i++) {
            if (!HnLocalImageModel.ADD.equals(mImageData.get(i).getType())) {
                mSelectImageData.add(mImageData.get(i).getUrl());
            }
        }

        feekBack(mEtReason.getText().toString().trim(), mEtPhone.getText().toString().trim(),
                mSelectImageData.size() < 1 ? null : TextUtils.join(",", mSelectImageData));
    }



    private void upLoadImag(String path) {
        showDoing("", null);
        HnUpLoadPhotoControl.getTenSign(path, HnUpLoadPhotoControl.UploadImage);

    }

    private void checkPermission() {
        if (isFinishing()) return;
        HnCheckPermissionUtil.getInstance().setOnCheckPermissionListener(new HnCheckPermissionUtil.OnCheckPermissionListener() {
            @Override
            public void onGranted() {
                if (isFinishing()) return;
                TxPictureSelectControl.getInstance().selectPictureImage(HnFeedbackActivity.this, false, true, true, false,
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
                HnCheckPermissionUtil.getInstance().showToSettingDialog(HnFeedbackActivity.this, message);
            }

            @Override
            public void rationale(boolean go) {

            }
        }).checkPermission(this, Permission.Group.STORAGE);

    }


    private void feekBack(String content, String phone, String images) {
        HnHashMap map = new HnHashMap();
        map.put("content", content);
        map.put("user_link", phone);
        if (!TextUtils.isEmpty(images))
            map.put("images", images);
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.USER_BASIC_FEEDBACK))
                .params(map)
                .isMultipart(true)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (isFinishing() || mImageRecycler == null) return;
                        if (mSuccessDialog == null)
                            mSuccessDialog = HnRoomReportSuccessDialog.newInstance();
                        mSuccessDialog.show(getSupportFragmentManager(), "reportSuccess");
                        mImageRecycler.postDelayed(new Runnable() {
                            @Override
                            public void run() {
                                if (isFinishing()) return;
                                if (mSuccessDialog != null) mSuccessDialog.dismissAllowingStateLoss();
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


    private void getServiceUrl(BaseRequestStateListener listener) {
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.SERVICE_URL_WITHOUT_LOGIN))
                .isMultipart(true)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess("", "", null);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail("", errCode, msg);
                        }
                    }
                });
    }
}
