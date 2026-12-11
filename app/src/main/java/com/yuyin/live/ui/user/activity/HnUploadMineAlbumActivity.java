package com.yuyin.live.ui.user.activity;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.control.TxPictureSelectControl;
import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.control.HnUpLoadPhotoControl;
import com.hn.library.dialog.CommDialog;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.fresco.FrescoImageView;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.permission.HnCheckPermissionUtil;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.interfaces.OnResultCallbackSingleListener;
import com.reslibrarytwo.model.HnMinePhotoAddModel;
import com.reslibrarytwo.model.HnMinePhotoAlbunModel;
import com.yanzhenjie.permission.runtime.Permission;
import com.yuyin.live.R;
import com.yuyin.live.ui.user.adapter.HnUploadMineAlbumAdapter;
import com.yuyin.live.biz.HnEditBiz;


import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;

/**
 */

public class HnUploadMineAlbumActivity extends BaseActivity implements BaseRequestStateListener {
    @BindView(R.id.mRecycler)
    RecyclerView mRecycler;
    @BindView(R.id.llEmptyView)
    LinearLayout llEmptyView;
    @BindView(R.id.empty_img)
    FrescoImageView empty_img;
    @BindView(R.id.mLoadingLayout)
    HnLoadingLayout mLoadingLayout;

    private boolean isEdit = false;//true：显示删除   false：显示管理
    private HnEditBiz mEditBiz;
    private HnUploadMineAlbumAdapter mAdapter;
    private List<HnMinePhotoAlbunModel.DBean.ListBean> mData = new ArrayList<>();
    private List<String> mDeleteData = new ArrayList<>();

    @Override
    public int getContentViewId() {
        return R.layout.activity_upload_mine_album;
    }


    @Override
    public void onCreateNew(Bundle savedInstanceState) {
        setTitle(R.string.photo_album);
        setShowSubTitle(true);
        setShowBack(true);
        mEditBiz = new HnEditBiz(this);
        mEditBiz.setListener(this);
        mSubtitle.setText("管理");
        mSubtitle.setOnClickListener(view -> {
            isEdit = !isEdit;
            mAdapter.setEdit(isEdit);
            mSubtitle.setText(isEdit ? "删除" : "管理");
            if (!isEdit){
                deletePhoto();
            }
        });
        initAdapter();
        initListener();

        mLoadingLayout.setEmptyText("暂无照片");
        mLoadingLayout.setLoadViewState(HnLoadingLayout.Loading, mLoadingLayout);
        mLoadingLayout.setOnReloadListener(new HnLoadingLayout.OnReloadListener() {
            @Override
            public void onReload(View v) {
                getInitData();
            }
        });
    }

    private void initAdapter() {
        mRecycler.setLayoutManager(new GridLayoutManager(this, 3));
        mRecycler.setHasFixedSize(true);
        mAdapter = new HnUploadMineAlbumAdapter(mData);
        mRecycler.setAdapter(mAdapter);
        mAdapter.setOnItemClickListener(new OnItemClickListener() {
            @Override
            public void onItemClick(@NonNull BaseQuickAdapter<?, ?> adapter, @NonNull View view, int position) {
                if (position >= mData.size()) return;
                if (TextUtils.isEmpty(mData.get(position).getUser_image_id())){
                    checkPhoto();
                }
            }
        });
        mAdapter.setOnItemChildClickListener((adapter, view, position) -> {
            if (position >= mData.size()) return;
            if (view.getId() == R.id.mIvSelect) {
                mData.get(position).setSelect(!mData.get(position).isSelect());
                mAdapter.notifyItemChanged(position);
            }
        });
    }

    private void initListener() {
        HnUpLoadPhotoControl.setUpStutaListener(new HnUpLoadPhotoControl.UpStutaListener() {
            @Override
            public void uploadSuccess(String key, Object token, int type) {
                if (isFinishing()) return;
                done();
                mEditBiz.addMinePhotoAlbum(key);
            }

            @Override
            public void uploadProgress(int progress) {

            }

            @Override
            public void uploadError(int code, String msg) {
                if (isFinishing()) return;
                done();
                HnToastUtils.showToastShort(msg);
            }
        });
    }

    @Override
    public void getInitData() {
        mEditBiz.getMinePhotoAlbum();
    }

    private void checkPhoto(){
        HnCheckPermissionUtil.getInstance().setOnCheckPermissionListener(new HnCheckPermissionUtil.OnCheckPermissionListener() {
            @Override
            public void onGranted() {
                if (isFinishing()) return;
                if (mData.size() < 9) {
                    TxPictureSelectControl.getInstance().selectPictureImage(HnUploadMineAlbumActivity.this, false, true, true, false,
                            new OnResultCallbackSingleListener() {

                                @Override
                                public void onResult(LocalMedia result) {
                                    if (!TextUtils.isEmpty(result.getCompressPath())) {
                                        showDoing("", null);
                                        HnUpLoadPhotoControl.getTenSign(result.getCompressPath(), HnUpLoadPhotoControl.UploadImage);
                                    }
                                }

                                @Override
                                public void onCancel() {

                                }
                            });

                } else {
                    if (TextUtils.isEmpty(mData.get(mData.size() - 1).getUser_image_id())) {
                        TxPictureSelectControl.getInstance().selectPictureImage(HnUploadMineAlbumActivity.this, false, true, true, false,
                                new OnResultCallbackSingleListener() {

                                    @Override
                                    public void onResult(LocalMedia result) {
                                        if (!TextUtils.isEmpty(result.getCompressPath())) {
                                            showDoing("", null);
                                            HnUpLoadPhotoControl.getTenSign(result.getCompressPath(), HnUpLoadPhotoControl.UploadImage);
                                        }
                                    }

                                    @Override
                                    public void onCancel() {

                                    }
                                });
                    } else {
                        HnToastUtils.showToastShort(HnUiUtils.getString(R.string.upload_photo_max_hint));
                    }
                }
            }

            @Override
            public void onDenied(String message) {
                if (isFinishing()) return;
            }

            @Override
            public void rationale(boolean goPeimission) {

            }
        }).checkPermission(this, Permission.Group.STORAGE);

    }

    private void deletePhoto() {
        if (mData.size() < 1) return;
        boolean hasSelect = false;
        for (HnMinePhotoAlbunModel.DBean.ListBean bean : mData){
            if (bean.isSelect()) {
                hasSelect = true;
                break;
            }
        }
        if (!hasSelect) return;
        CommDialog.newInstance(this).setClickListen(new CommDialog.TwoSelDialog() {
            @Override
            public void leftClick() {

            }

            @Override
            public void rightClick() {
                mDeleteData.clear();
                for (HnMinePhotoAlbunModel.DBean.ListBean bean : mData) {
                    if (bean.isSelect()) {
                        mDeleteData.add(bean.getUser_image_id());
                    }
                }
                if (mDeleteData.size() < 1) {
                    HnToastUtils.showToastShort(HnUiUtils.getString(R.string.choose_delete_photo));
                    return;
                }
                mEditBiz.deleteMinePhotoAlbum(TextUtils.join(",", mDeleteData),-1);
            }
        })
                .setContent(HnUiUtils.getString(R.string.sure_delete_choose_photo)).showDialog();
    }



    @Override
    public void requesting() {
        showDoing("", null);
    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (isFinishing() || mEditBiz == null) return;
        done();
        if (mEditBiz.MinePhotoAlbum.equals(type)) {
            HnMinePhotoAlbunModel model = (HnMinePhotoAlbunModel) obj;
            if (model.getD().getList() != null) {
                mData.clear();
                mData.addAll(model.getD().getList());
                if (mData.size() < 9){
                    mData.add(mData.size(),new HnMinePhotoAlbunModel.DBean.ListBean());
                }
                if (mAdapter != null) {
                    mAdapter.notifyDataSetChanged();
                }
            }
            showEmptyView();

        } else if (mEditBiz.MinePhotoAlbumAdd.equals(type)) {
            try {
                HnMinePhotoAddModel model = (HnMinePhotoAddModel) obj;
                mData.add(mData.size() - 1,new HnMinePhotoAlbunModel.DBean.ListBean(model.getD().getUser_image_id(),
                        model.getD().getUser_image_url(), model.getD().getUser_image_check_flg(), false));
                if (mData.size() > 9){
                    mData.remove(mData.size() - 1);
                }
                if (mAdapter != null) {
                    mAdapter.notifyDataSetChanged();
                }
                showEmptyView();
            }catch (Exception e){ }
        } else if (mEditBiz.MinePhotoAlbumDelete.equals(type)) {
            boolean hasAddPic = false;
            for (int i = mData.size() - 1; i >= 0; i--) {
                if (mData.get(i).isSelect()) {
                    mData.remove(i);
                }
                if (i < mData.size()){
                    if (TextUtils.isEmpty(mData.get(i).getUser_image_id())){
                        hasAddPic = true;
                    }
                }
            }
            if (!hasAddPic){
                mData.add(mData.size(),new HnMinePhotoAlbunModel.DBean.ListBean());
            }
            mAdapter.notifyDataSetChanged();
            showEmptyView();
        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (isFinishing() || mEditBiz == null) return;
        done();
        if (mEditBiz.MinePhotoAlbum.equals(type)) {
            showEmptyView();
        } else {
            HnToastUtils.showToastShort(msg);
        }
    }

    /**
     * 没有直播列表数据时调用
     */
    public synchronized void showEmptyView() {
        setLoadViewState(HnLoadingLayout.Success, mLoadingLayout);
        if (mData == null || mData.size() < 1) {
            mRecycler.setVisibility(View.GONE);
            llEmptyView.setVisibility(View.VISIBLE);
            FrescoExtKt.setControllerDefRes( empty_img,R.drawable.icon_def_empty);
        } else {
            if (View.VISIBLE != mRecycler.getVisibility()) mRecycler.setVisibility(View.VISIBLE);
            llEmptyView.setVisibility(View.GONE);
        }
        setNetwork(mLoadingLayout);

    }
}
