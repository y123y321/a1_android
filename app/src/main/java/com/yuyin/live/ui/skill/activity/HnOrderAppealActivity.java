package com.yuyin.live.ui.skill.activity;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;

import com.control.TxPictureSelectControl;
import com.hn.library.base.BaseActivity;
import com.hn.library.base.adapter.BaseViewHolder;
import com.hn.library.base.adapter.CommRecyclerAdapter;
import com.hn.library.config.HnUrl;
import com.hn.library.config.NetConstant;
import com.hn.library.control.HnUpLoadPhotoControl;
import com.hn.library.dialog.HnTipDialog;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.okgocallback.HnHashMap;
import com.hn.library.okgocallback.JsonCallback;
import com.hn.library.permission.HnCheckPermissionUtil;
import com.hn.library.recycler.HnLinearLayoutManager;
import com.hn.library.utils.HnToastUtils;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.interfaces.OnResultCallbackSingleListener;
import com.lzy.okgo.OkGo;
import com.rance.chatui.util.ChatUiUtils;
import com.reslibrarytwo.bean.HnLocalImageModel;
import com.reslibrarytwo.event.EventBusBean;
import com.reslibrarytwo.model.BaseResponseModel;
import com.yanzhenjie.permission.runtime.Permission;
import com.yuyin.live.R;

import com.yuyin.live.ui.skill.dialog.HnSkillOrderReasonDialog;
import com.hn.library.config.HnSkillConstans;

import org.greenrobot.eventbus.EventBus;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;
import butterknife.OnClick;

public class HnOrderAppealActivity extends BaseActivity {


    @BindView(R.id.mTvReason)
    TextView mTvReason;
    @BindView(R.id.mEtRemark)
    EditText mEtRemark;
    @BindView(R.id.mTvRemarkNum)
    TextView mTvRemarkNum;
    @BindView(R.id.mRecycler)
    RecyclerView mRecycler;
    private int mRemarkNum = 50;
    private CommRecyclerAdapter mAdapter;
    private String mReason;
    private List<HnLocalImageModel> mData = new ArrayList<>();
    private List<String> mSelectImageData = new ArrayList<>();
    private String mOrderId;

    public static void luncher(Activity activity, String orderId) {
        activity.startActivity(new Intent(activity, HnOrderAppealActivity.class)
                .putExtra("orderId", orderId));
    }

    @Override
    public int getContentViewId() {
        return R.layout.activity_order_appeal;
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {
        mOrderId = getIntent().getStringExtra("orderId");
        setShowBack(true);
        setMainColorTitleBar();
        setTitle(R.string.appeal);
        initAdapter();
        ChatUiUtils.saveKeyboardHeight(this);
        mTvRemarkNum.setText("（0/" + mRemarkNum + ")");
        mEtRemark.addTextChangedListener(mTextWatcher);
    }

    private void initAdapter() {
        mData.clear();
        HnLocalImageModel image = new HnLocalImageModel("", HnLocalImageModel.ADD);
        mData.add(image);

        mAdapter = new CommRecyclerAdapter() {
            @Override
            protected void onBindView(BaseViewHolder holder, int position) {
                HnLocalImageModel item = mData.get(position);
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
                        mData.remove(position);
                        if (!HnLocalImageModel.ADD.equals(mData.get(mData.size() - 1).getType())) {
                            HnLocalImageModel entity = new HnLocalImageModel();
                            entity.setType(HnLocalImageModel.ADD);
                            mData.add(entity);
                        }
                        mAdapter.notifyDataSetChanged();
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
                return mData.size();
            }
        };
        mRecycler.setHasFixedSize(true);
        mRecycler.setLayoutManager(new HnLinearLayoutManager(this, LinearLayoutManager.HORIZONTAL,false));
        mRecycler.setAdapter(mAdapter);
    }

    @Override
    public void getInitData() {


        HnUpLoadPhotoControl.setUpStutaListener(new HnUpLoadPhotoControl.UpStutaListener() {
            @Override
            public void uploadSuccess(final String key, Object token, int type) {
                if (isFinishing()) return;
                done();
                mData.remove(mData.size() - 1);
                HnLocalImageModel entity = new HnLocalImageModel();
                entity.setType(HnLocalImageModel.LOCAL_PATH);
                entity.setUrl(key);
                mData.add(entity);
                if (6 > mData.size()) {
                    HnLocalImageModel image = new HnLocalImageModel("", HnLocalImageModel.ADD);
                    mData.add(image);
                }
                mAdapter.notifyDataSetChanged();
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


    @OnClick({R.id.mTvReason, R.id.mTvSubmit})
    public void onViewClicked(View view) {
        switch (view.getId()) {
            case R.id.mTvReason:
                HnSkillOrderReasonDialog.newInstance(mReason, HnSkillOrderReasonDialog.ReasonAppeal).setOnItemClickListener(new HnSkillOrderReasonDialog.OnItemClickListener() {
                    @Override
                    public void sureClick(String reason) {
                        mReason = reason;
                        mTvReason.setText(mReason);
                    }
                }).show(getSupportFragmentManager(), "");
                break;
            case R.id.mTvSubmit:
                if (TextUtils.isEmpty(mReason)) {
                    HnToastUtils.showToastShort("请选择申诉原因");
                    return;
                }
              /*  if (TextUtils.isEmpty(mEtRemark.getText().toString()) || TextUtils.isEmpty(mEtRemark.getText().toString().trim())) {
                    HnToastUtils.showToastShort(HnUiUtils.getString(R.string.order_apply_remark));
                    return;
                }*/
                mSelectImageData.clear();
                for (int i = 0; i < mData.size(); i++) {
                    if (!HnLocalImageModel.ADD.equals(mData.get(i).getType())) {
                        mSelectImageData.add(mData.get(i).getUrl());
                    }
                }
                if(mSelectImageData.size()<1){
                    HnToastUtils.showToastShort("请上传服务凭证");
                    return;
                }
                submit();
                break;
        }
    }

    private void submit() {
        HnHashMap map = new HnHashMap();
        map.put("order_id", mOrderId);
        map.put("appeal_reason", mReason);
        if (!TextUtils.isEmpty(mEtRemark.getText().toString())&&!TextUtils.isEmpty(mEtRemark.getText().toString().trim())) {
            map.put("appeal_remark", mEtRemark.getText().toString().trim());
        }

        if (mSelectImageData != null && mSelectImageData.size() > 0) {
            map.put("appeal_images", TextUtils.join(",", mSelectImageData));
        }
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.TECHNICIAN_ORDER_APPEAL))
                .params(map)
                .isMultipart(true)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (isFinishing()) return;
                        EventBus.getDefault().post(new EventBusBean(0, HnSkillConstans.EventBus_RefundRefuse_Apply, mOrderId));
                        setTipDialog("提交成功", HnTipDialog.Builder.ICON_TYPE_SUCCESS, new OnTipDismissListener() {
                            @Override
                            public void onTipDisMiss() {
                                if (isFinishing()) return;
                                finish();
                            }
                        });
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (isFinishing()) return;
                        HnToastUtils.showToastShort(msg);
                    }
                });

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
                TxPictureSelectControl.getInstance().selectPictureImage(HnOrderAppealActivity.this, false, true, true, false,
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
                HnCheckPermissionUtil.getInstance().showToSettingDialog(HnOrderAppealActivity.this, message);
            }

            @Override
            public void rationale(boolean go) {

            }
        }).checkPermission(this, Permission.Group.STORAGE);

    }

    /**
     * 创建人：Mr.Xu
     * 方法描述：字数监听
     */
    TextWatcher mTextWatcher = new TextWatcher() {
        private CharSequence temp;
        private int editStart;
        private int editEnd;

        @Override
        public void onTextChanged(CharSequence s, int start, int before, int count) {
            temp = s;
        }

        @Override
        public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            //TextView.setText(s);//将输入的内容实时显示
        }

        @Override
        public void afterTextChanged(Editable s) {
            editStart = mEtRemark.getSelectionStart();
            editEnd = mEtRemark.getSelectionEnd();
            if (temp.length() <= mRemarkNum)
                mTvRemarkNum.setText("（" + temp.length() + "/" + mRemarkNum + ")");
            if (temp.length() > mRemarkNum) {
                try {
                    s.delete(editStart - 1, editEnd);
                    int tempSelection = editStart;
                    mEtRemark.setText(s);
                    mEtRemark.setSelection(tempSelection);
                } catch (Exception e) {
                }
            }
        }
    };


    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (mSelectImageData != null) mSelectImageData.clear();
        if (mData != null) mData.clear();
    }
}
