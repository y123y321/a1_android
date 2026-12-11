package com.yuyin.live.room.activity;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.EditText;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.alibaba.android.arouter.facade.annotation.Route;

import com.control.TxPictureSelectControl;
import com.hn.library.base.BaseActivity;
import com.hn.library.base.adapter.BaseViewHolder;
import com.hn.library.base.adapter.CommRecyclerAdapter;
import com.hn.library.config.HnUrl;
import com.hn.library.config.NetConstant;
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
import com.yuyin.live.ui.web.HnWebActivity;

import com.hn.library.ext.ExtKt;
import com.yuyin.live.room.dialog.HnRoomReportSuccessDialog;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;


/**
 * 举报房间
 */
@Route(path = "/app/HnRoomReportActivity") // 必须标明注解
public class HnRoomReportActivity extends BaseActivity {
    @BindView(R.id.mTypeRecycler)
    RecyclerView mTypeRecycler;
    @BindView(R.id.mEtReason)
    EditText mEtReason;
    @BindView(R.id.mImageRecycler)
    RecyclerView mImageRecycler;
    @BindView(R.id.mTvCommit)
    TextView mTvCommit;
    @BindView(R.id.mTvName)
    TextView mTvName;
    private CommRecyclerAdapter mTypeAdapter;
    private CommRecyclerAdapter mImageAdapter;

    private List<HnReportDataBean> mTypeData = new ArrayList<>();
    private List<HnLocalImageModel> mImageData = new ArrayList<>();
    private List<String> mSelectTypeData = new ArrayList<>();
    private List<String> mSelectImageData = new ArrayList<>();
    private String mRoomOrUserId;
    private boolean mIsRoom;
    private HnRoomReportSuccessDialog mSuccessDialog;

    public static void luncher(Activity activity, String mRoomOrUserId, String name, boolean isRoom) {
        activity.startActivity(new Intent(activity, HnRoomReportActivity.class).putExtra("mRoomOrUserId", mRoomOrUserId)
                .putExtra("name", name).putExtra("isRoom", isRoom));
    }

    @Override
    public int getContentViewId() {
        return R.layout.activity_room_report;
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {
        mIsRoom = getIntent().getBooleanExtra("isRoom", false);
        mRoomOrUserId = getIntent().getStringExtra("mRoomOrUserId");
        setTitle(R.string.report);
        setShowBack(true);
        String targetName = getIntent().getStringExtra("name");
        if (mIsRoom) {
            String name = String.format(HnUiUtils.getString(R.string.report_user_room), targetName);
            if (!TextUtils.isEmpty(name) && !TextUtils.isEmpty(targetName)) {
                int bstart = name.indexOf(targetName);
                int bend = bstart + targetName.length();
                if (bstart > -1 && bend > -1) {
                    SpannableString spannableString = new SpannableString(name);
                    spannableString.setSpan(new ForegroundColorSpan(ContextCompat.getColor(this, R.color.main_color_theme)), bstart, bend, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
                    mTvName.setText(spannableString);
                } else {
                    mTvName.setText(name);
                }
            }

        } else {
            String name = HnUiUtils.getString(R.string.report) + targetName;
            if (!TextUtils.isEmpty(name) && !TextUtils.isEmpty(targetName)) {
                int bstart = name.indexOf(targetName);
                int bend = bstart + targetName.length();
                if (bstart > -1 && bend > -1) {
                    SpannableString spannableString = new SpannableString(name);
                    spannableString.setSpan(new ForegroundColorSpan(ContextCompat.getColor(this, R.color.main_color_theme)), bstart, bend, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
                    mTvName.setText(spannableString);
                } else {
                    mTvName.setText(name);
                }
            }
        }

        initView();

    }


    private void initView() {

        mTvCommit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                mSelectTypeData.clear();
                for (int i = 0; i < mTypeData.size(); i++) {
                    if (mTypeData.get(i).isSelect())
                        mSelectTypeData.add(mTypeData.get(i).getTypeName());
                }
                if (mSelectTypeData == null || mSelectTypeData.size() < 1) {
                    HnToastUtils.showToastShort(HnUiUtils.getString(R.string.please_select_report_type));
                    return;
                }
//                if (TextUtils.isEmpty(mEtReason.getText().toString().trim())) {
//                    HnToastUtils.showToastShort(HnUiUtils.getString(R.string.input_report_content));
//                    return;
//                }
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
                reportUser(TextUtils.join(",", mSelectTypeData),
                        mEtReason.getText().toString().trim(),
                        mSelectImageData.size() < 1 ? null : TextUtils.join(",", mSelectImageData));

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
                TextView tvReportExample = holder.getView(R.id.tvReportExample);
                RelativeLayout rlRoot = holder.getView(R.id.rlRoot);
                if (mTypeData.get(position).isSelect()) {
                    mTvReportType.setTextColor(ContextCompat.getColor(HnRoomReportActivity.this, R.color.comm_text_color_white));
                    tvReportExample.setTextColor(ContextCompat.getColor(HnRoomReportActivity.this, R.color.comm_text_color_white));
                    rlRoot.setSelected(true);
                } else {
                    mTvReportType.setTextColor(ContextCompat.getColor(HnRoomReportActivity.this, R.color.comm_text_color_black));
                    tvReportExample.setTextColor(ContextCompat.getColor(HnRoomReportActivity.this, R.color.comm_text_color_main));
                    rlRoot.setSelected(false);
                }
                rlRoot.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        if (mTypeData.get(position).isSelect()) {
                            mTypeData.get(position).setSelect(false);
                        } else {
                            mTypeData.get(position).setSelect(true);
                        }
                        mTypeAdapter.notifyDataSetChanged();
                    }
                });

                holder.setGone(R.id.tvReportExample, position == mTypeData.size() - 1);
                if (tvReportExample != null) {
                    ExtKt.onClick(tvReportExample, 1000, textView -> {
                        if (!isFinishing()) {

                            HnWebActivity.luncher(HnRoomReportActivity.this, "", NetConstant.REPORT_URL, HnWebActivity.Banner);
                        }
                        return null;
                    });
                }
            }

            @Override
            protected int getLayoutID(int position) {
                return R.layout.adapter_room_reprot_type_new;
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
        mTypeData.add(new HnReportDataBean("广告拉人", false));
        mTypeData.add(new HnReportDataBean("侮辱诋毁", false));
        mTypeData.add(new HnReportDataBean("政治敏感", false));
        mTypeData.add(new HnReportDataBean("侵权举报", false));
        mTypeData.add(new HnReportDataBean("涉嫌诈骗", false));
        mTypeData.add(new HnReportDataBean("脱离平台交易", false));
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
                TxPictureSelectControl.getInstance().selectPictureImage(HnRoomReportActivity.this, false, true, true, false,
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

    private void reportUser(String type, String content, String images) {
        HnHashMap map = new HnHashMap();
        if (mIsRoom) {
            map.put("room_id", mRoomOrUserId);
        } else {
            map.put("to_user_id", mRoomOrUserId);
        }
        map.put("report_title", type);
        map.put("report_content", content);
        if (!TextUtils.isEmpty(images))
            map.put("report_images", images);
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(mIsRoom ? HnUrl.LIVE_ROOM_ADDREPORT : HnUrl.USER_USER_ADDREPORT))
                .params(map)
                .isMultipart(true)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (isFinishing() || mTvName == null) return;
                        if (mSuccessDialog == null)
                            mSuccessDialog = HnRoomReportSuccessDialog.newInstance();
                        mSuccessDialog.show(getSupportFragmentManager(), "reportSuccess");
                        mTvName.postDelayed(new Runnable() {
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
                        HnToastUtils.showCenterToast(  msg);
                    }
                });
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (mSelectImageData != null) mSelectImageData.clear();
        if (mImageData != null) mImageData.clear();
        if (mSelectTypeData != null) mSelectTypeData.clear();
    }

}
