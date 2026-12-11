package com.yuyin.live.ui.skillauth.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.control.TxPictureSelectControl;
import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.base.adapter.BaseViewHolder;
import com.hn.library.base.adapter.CommRecyclerAdapter;
import com.hn.library.config.HnConstants;
import com.hn.library.control.HnUpLoadPhotoControl;
import com.hn.library.control.HnUserControl;
import com.hn.library.dialog.CommDialog;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.fresco.FrescoImageView;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.permission.HnCheckPermissionUtil;
import com.hn.library.recycler.HnLinearLayoutManager;
import com.hn.library.utils.HnLogUtils;
import com.hn.library.utils.HnPrefUtils;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.interfaces.OnResultCallbackSingleListener;
import com.rance.chatui.util.MediaManager;
import com.reslibrarytwo.model.HnMinePhotoAddModel;
import com.reslibrarytwo.model.HnMinePhotoAlbunModel;
import com.yanzhenjie.permission.runtime.Permission;
import com.yuyin.live.R;
import com.yuyin.live.biz.HnEditBiz;

import com.yuyin.live.ui.skill.dialog.HnSkillOrderReasonDialog;
import com.yuyin.live.ui.userhome.dialog.HnRecordSoundDialog;
import com.yuyin.live.ui.userhome.dialog.HnUserTimbreDialog;
import com.yuyin.live.track.HnTrackingConstant;
import com.yuyin.live.ui.user.activity.HnEditIntroActivity;

import java.util.ArrayList;
import java.util.List;

import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import butterknife.OnClick;

public class HnSkillAuthInputMessageActivity extends BaseActivity implements BaseRequestStateListener {
    @BindView(R.id.mIvImg)
    FrescoImageView mIvImg;
    @BindView(R.id.mLoadLayout)
    HnLoadingLayout mLoadLayout;
    @BindView(R.id.mRecycler)
    RecyclerView mRecycler;
    @BindView(R.id.mEtName)
    EditText mEtName;
    @BindView(R.id.mTvSign)
    TextView mTvSign;
    @BindView(R.id.mTvNoVoiceSign)
    TextView mTvNoVoiceSign;
    @BindView(R.id.mEtWx)
    EditText mEtWx;
    @BindView(R.id.mTvReason)
    TextView mTvReason;
    @BindView(R.id.rlVoice)
    LinearLayout mRlVoice;
    @BindView(R.id.ivPlay)
    ImageView mIvPlay;
    @BindView(R.id.mIvAnim)
    FrescoImageView mIvAnim;
    @BindView(R.id.mTvLong)
    TextView mTvLong;
    @BindView(R.id.mTvSoundType)
    TextView mTvSoundType;
    private HnEditBiz mEditBiz;
    private List<HnMinePhotoAlbunModel.DBean.ListBean> mData = new ArrayList<>();
    private CommRecyclerAdapter mAlbumAdapter;
    private boolean mUploadHead = false;
    private String mVoiceUrl;

    public static void actionStart(Context activity) {
        activity.startActivity(
                new Intent(activity, HnSkillAuthInputMessageActivity.class)

        );
    }

    @Override
    public int getContentViewId() {
        return R.layout.activity_skill_auth_input_message;
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {

        setImmersionStatue();
        setShowTitleBar(false);
        setContentLayoutColor(R.color.main_color);

        FrescoExtKt.setControllerDefUrl(mIvImg, HnUserControl.getInstance().getUserAvatar());
        mEtName.setText(HnUserControl.getInstance().getUserName());
        mEditBiz = new HnEditBiz(this);
        mEditBiz.setListener(this);
        mRecycler.setLayoutManager(new HnLinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));
        initAdapter();
        mRecycler.setHasFixedSize(true);
        mRecycler.setAdapter(mAlbumAdapter);
        initListener();

    }

    private void initListener() {
        HnUpLoadPhotoControl.setUpStutaListener(new HnUpLoadPhotoControl.UpStutaListener() {
            @Override
            public void uploadSuccess(String key, Object token, int type) {
                if (isFinishing()) return;
                done();
                if (mUploadHead) {
                    mEditBiz.editUserAvatar(key);
                } else {
                    mEditBiz.addMinePhotoAlbum(key);
                }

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

    private void initAdapter() {
        mData.add(new HnMinePhotoAlbunModel.DBean.ListBean("-1"));
        mAlbumAdapter = new CommRecyclerAdapter() {
            @Override
            protected void onBindView(BaseViewHolder holder, int position) {
                if ("-1".equals(mData.get(position).getUser_image_id())) {
                    holder.setGone(R.id.mIvAlbum, false);
                    holder.setGone(R.id.mIvDelete, false);
                    holder.setGone(R.id.mIvAdd, true);
                    holder.getView(R.id.mIvAdd).setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                            checkPhoto();
                        }
                    });
                } else {
                    holder.setGone(R.id.mIvAlbum, true);
                    holder.setGone(R.id.mIvDelete, true);
                    holder.setGone(R.id.mIvAdd, false);
                    FrescoExtKt.setControllerDefUrl(holder.getView(R.id.mIvAlbum), mData.get(position).getUser_image_url());
                    holder.getView(R.id.mIvDelete).setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                            CommDialog.newInstance(HnSkillAuthInputMessageActivity.this).setClickListen(new CommDialog.TwoSelDialog() {
                                @Override
                                public void leftClick() {

                                }

                                @Override
                                public void rightClick() {
                                    mEditBiz.deleteMinePhotoAlbum(mData.get(position).getUser_image_id(), position);
                                }
                            }).setContent(HnUiUtils.getString(R.string.sure_delete_choose_photo)).showDialog();
                        }
                    });
                    holder.getView(R.id.mIvAlbum).setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {

                        }
                    });
                }

            }

            @Override
            protected int getLayoutID(int position) {
                return R.layout.adapter_skill_auth_input_message;
            }

            @Override
            public int getItemCount() {
                return mData.size();
            }
        };
    }

    private void checkPhoto() {
        if (mData.size() < 10) {
            HnCheckPermissionUtil.getInstance().setOnCheckPermissionListener(new HnCheckPermissionUtil.OnCheckPermissionListener() {
                @Override
                public void onGranted() {
                    if (isFinishing()) return;
                    mUploadHead = false;
                    TxPictureSelectControl.getInstance().selectPictureImage(HnSkillAuthInputMessageActivity.this, false, true, true, false,
                            new OnResultCallbackSingleListener() {

                                @Override
                                public void onResult(LocalMedia result) {
                                    if (!TextUtils.isEmpty(result.getCompressPath())) {
                                        showDoing("",null);
                                        HnUpLoadPhotoControl.getTenSign(result.getCompressPath(), HnUpLoadPhotoControl.UploadImage);

                                    }
                                }

                                @Override
                                public void onCancel() {

                                }
                            });
                }

                @Override
                public void onDenied(String message) {
                    if (isFinishing()) return;
                    HnCheckPermissionUtil.getInstance().showToSettingDialog(HnSkillAuthInputMessageActivity.this, message);
                }

                @Override
                public void rationale(boolean goPeimission) {

                }
            }).checkPermission(this, Permission.Group.STORAGE);

        } else {
            HnToastUtils.showToastShort(HnUiUtils.getString(R.string.upload_photo_max_hint));
        }
    }

    @Override
    public void getInitData() {
        mEditBiz.getMinePhotoAlbum();
    }

    @OnClick({R.id.mIvFinish,R.id.mIvAdd, R.id.mTvSign, R.id.mLlVoice,R.id.mTvSoundType,
            R.id.mTvReason, R.id.mTvSave, R.id.rlVoice})
    public void onViewClicked(View view) {
        switch (view.getId()) {
            case R.id.mIvFinish:
                finish();
                break;
            case R.id.mTvSoundType:
                HnUserTimbreDialog
                        .newInstance(HnUserControl.getInstance().getUserSoundType())
                        .setOnSaveNameListener(name -> {
                            if (mTvSoundType != null){
                                mTvSoundType.setText(name);
                            }
                        })
                        .show(getSupportFragmentManager(),"");
                break;
            case R.id.rlVoice:
                if (HnPrefUtils.getBoolean(HnConstants.Setting.IS_IN_CALL_VOICE, false)) {
                    HnToastUtils.showCenterToast("当前正在通话中，结束通话再来吧");
                    return;
                }
                if (TextUtils.isEmpty(mVoiceUrl) || !mVoiceUrl.startsWith("http")) return;
                if (mIvAnim != null) {
                    FrescoExtKt.setControllerDefRes(mIvAnim,R.drawable.icon_white_wave_gif_big_1);
                }
                if (mIvPlay != null) {
                    mIvPlay.setImageResource(R.drawable.icon_skill_voice_play);
                }
                if (MediaManager.isPlaying()) {
                    MediaManager.pause();
                    HnLogUtils.logMediaPlayRelease(getClass().getSimpleName());
                    MediaManager.release();
                    return;
                }
                MediaManager.pause();
                HnLogUtils.logMediaPlayRelease(getClass().getSimpleName());
                MediaManager.release();

                mIvPlay.setImageResource(R.drawable.icon_skill_voice_pause);
                FrescoExtKt.setControllerDefRes(mIvAnim,R.drawable.icon_white_wave_gif_big,FrescoExtKt.Width_Size_Min);
                MediaManager.playSound(mVoiceUrl, mp -> {
                    setPlayingStop();
                });

                break;
            case R.id.mIvAdd:
                HnCheckPermissionUtil.getInstance().setOnCheckPermissionListener(new HnCheckPermissionUtil.OnCheckPermissionListener() {
                    @Override
                    public void onGranted() {
                        if (isFinishing()) return;
                        mUploadHead = true;
                        TxPictureSelectControl.getInstance().selectPictureImage(HnSkillAuthInputMessageActivity.this, true, true, true, false,
                                new OnResultCallbackSingleListener() {

                                    @Override
                                    public void onResult(LocalMedia result) {
                                        if (!TextUtils.isEmpty(result.getCompressPath())) {
                                            showDoing("", null);
                                            FrescoExtKt.setControllerDefUrl(mIvImg, result.getCompressPath());
                                            HnUpLoadPhotoControl.getTenSign(result.getCompressPath(), HnUpLoadPhotoControl.UploadImage);
                                        }
                                    }

                                    @Override
                                    public void onCancel() {

                                    }
                                });
                    }

                    @Override
                    public void onDenied(String message) {
                        if (isFinishing()) return;
                        HnCheckPermissionUtil.getInstance().showToSettingDialog(HnSkillAuthInputMessageActivity.this, message);
                    }

                    @Override
                    public void rationale(boolean goPeimission) {

                    }
                }).checkPermission(this, Permission.Group.STORAGE);
                break;
            case R.id.mTvSign:
                HnEditIntroActivity.launcher(this, HnUiUtils.getString(R.string.you_not_have_intro),
                        mTvSign.getText().toString(), 1001, false);
                break;
            case R.id.mLlVoice:
                if (HnPrefUtils.getBoolean(HnConstants.Setting.IS_IN_CALL_VOICE, false)) {
                    HnToastUtils.showCenterToast("当前正在通话中，结束通话再来吧");
                    return;
                }
                setPlayingStop();
                HnRecordSoundDialog.newInstance().setOnDismissListener(new HnRecordSoundDialog.OnDismissListener() {
                    @Override
                    public void onDismiss(String url, String time) {
                        mVoiceUrl = url;
                        if (!TextUtils.isEmpty(mVoiceUrl) && mVoiceUrl.startsWith("http")) {
                            mRlVoice.setVisibility(View.VISIBLE);
                            mTvNoVoiceSign.setVisibility(View.GONE);
                            mTvLong.setText(Long.parseLong(time) / 1000 + "''");
                        } else {
                            mRlVoice.setVisibility(View.GONE);
                            mTvNoVoiceSign.setVisibility(View.VISIBLE);
                        }
                    }
                }).show(getSupportFragmentManager(), "recordSoundDialog");
                break;
            case R.id.mTvReason:
                HnSkillOrderReasonDialog.newInstance("", HnSkillOrderReasonDialog.ReasonApplySkill).setOnItemClickListener(new HnSkillOrderReasonDialog.OnItemClickListener() {
                    @Override
                    public void sureClick(String reason) {
                        mTvReason.setText(reason);
                    }
                }).show(getSupportFragmentManager(), "");
                break;
            case R.id.mTvSave:
                if (mData.size() < 1) {
                    HnToastUtils.showCenterToast("至少上传1张照片哦～");
                    return;
                }
                if(mData.size()==1&&"-1".equals(mData.get(0).getUser_image_id())){
                    HnToastUtils.showCenterToast("至少上传1张照片哦～");
                    return;
                }
                if (TextUtils.isEmpty(mEtName.getText().toString()) || TextUtils.isEmpty(mEtName.getText().toString().trim())) {
                    HnToastUtils.showCenterToast("请输入昵称");
                    return;
                }
                if (TextUtils.isEmpty(mTvSign.getText().toString()) || TextUtils.isEmpty(mTvSign.getText().toString().trim())) {
                    HnToastUtils.showCenterToast("请输入个性签名");
                    return;
                }
//                if (TextUtils.isEmpty(mVoiceUrl)) {
//                    HnToastUtils.showCenterToast("请录制声音签名");
//                    return;
//                }
//                if (TextUtils.isEmpty(mEtWx.getText().toString()) || TextUtils.isEmpty(mEtWx.getText().toString().trim())) {
//                    HnToastUtils.showCenterToast("请输入微信号");
//                    return;
//                }
//                if (TextUtils.isEmpty(mTvReason.getText().toString()) || TextUtils.isEmpty(mTvReason.getText().toString().trim())) {
//                    HnToastUtils.showCenterToast("请选择原因");
//                    return;
//                }
                if (TextUtils.isEmpty(HnUserControl.getInstance().getUserSoundType())){
                    HnToastUtils.showCenterToast("请选择音色");
                    return;
                }
                mEditBiz.editUserName(mEtName.getText().toString());

                break;
        }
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
            setLoadViewState(HnLoadingLayout.Success, mLoadLayout);
            HnMinePhotoAlbunModel model = (HnMinePhotoAlbunModel) obj;
            if (model.getD() == null) {
                setLoadViewState(HnLoadingLayout.Empty, mLoadLayout);
                return;
            }
            if (!TextUtils.isEmpty(model.getD().getUser_voice_intro()) && model.getD().getUser_voice_intro().startsWith("http")) {
                mVoiceUrl = model.getD().getUser_voice_intro();
                mRlVoice.setVisibility(View.VISIBLE);
                mTvNoVoiceSign.setVisibility(View.GONE);
                mTvLong.setText(model.getD().getUser_voice_intro_duration() + "''");
            } else {
                mRlVoice.setVisibility(View.GONE);
                mTvNoVoiceSign.setVisibility(View.VISIBLE);
            }

            mTvSign.setText(model.getD().getUser_intro());
            if (model.getD().getList() != null) {
                mData.clear();
                mData.add(new HnMinePhotoAlbunModel.DBean.ListBean("-1"));
                mData.addAll(model.getD().getList());
                if (mAlbumAdapter != null) {
                    mAlbumAdapter.notifyDataSetChanged();
                }
            }

            mTvSoundType.setText(HnUserControl.getInstance().getUserSoundType());

        } else if (mEditBiz.MinePhotoAlbumAdd.equals(type)) {
            HnMinePhotoAddModel model = (HnMinePhotoAddModel) obj;
            mData.add(1, new HnMinePhotoAlbunModel.DBean.ListBean(model.getD().getUser_image_id(),
                    model.getD().getUser_image_url(), model.getD().getUser_image_check_flg(), false));
            if (mData.size() > 9) {
                mData.remove(0);
            }
            if (mAlbumAdapter != null) {
                mAlbumAdapter.notifyDataSetChanged();
            }
        } else if (mEditBiz.MinePhotoAlbumDelete.equals(type)) {
            int pos = Integer.parseInt(response);
            if (pos >= mData.size() || pos < 0) return;
            mData.remove(pos);
            if (!"-1".equals(mData.get(0).getUser_image_id())) {
                mData.add(0, new HnMinePhotoAlbunModel.DBean.ListBean("-1"));
            }
            mAlbumAdapter.notifyDataSetChanged();
        } else if (mEditBiz.EditAvatar.equals(type)) {
            if (!TextUtils.isEmpty(response)) {
                if (mIvImg != null) FrescoExtKt.setControllerDefUrl(mIvImg, response);
            }
        } else if (mEditBiz.EditName.equals(type)) {
            HnUserControl.getInstance().setSkillApplyHaveMessage();
            HnUserControl.getInstance().setSkillApplyMessage(mEtWx.getText().toString(),mTvReason.getText().toString());
            HnSkillAuthChooseSkillActivity.actionStart(this, HnTrackingConstant.Companion.getSKILL_APPLY_SELECT_SKILLS());
        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (isFinishing() || mEditBiz == null) return;
        done();
        HnToastUtils.showToastShort(msg);

    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 1001 && data != null) {
            if (TextUtils.isEmpty(data.getStringExtra("intro"))) {
                mTvSign.setText("");
            } else {
                mTvSign.setText(data.getStringExtra("intro"));
            }

        }
    }


    public void setPlayingStop() {
        MediaManager.pause();
        HnLogUtils.logMediaPlayRelease(getClass().getSimpleName());
        MediaManager.release();
        if (mIvAnim != null) {
            FrescoExtKt.setControllerDefRes(mIvAnim,R.drawable.icon_white_wave_gif_big_1);
        }
        if (mIvPlay != null) {
            mIvPlay.setImageResource(R.drawable.icon_skill_voice_play);
        }
    }

    @Override
    protected void onPause() {
        super.onPause();
        setPlayingStop();
    }
}
