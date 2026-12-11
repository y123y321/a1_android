package com.yuyin.live.ui.skillauth.activity;

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.AnimationDrawable;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.control.TxPictureSelectControl;
import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.base.adapter.BaseViewHolder;
import com.hn.library.base.adapter.CommRecyclerAdapter;
import com.hn.library.base.adapter.OnItemClickListener;
import com.hn.library.config.HnUrl;
import com.hn.library.config.NetConstant;
import com.hn.library.control.HnUpLoadPhotoControl;
import com.hn.library.control.HnUserControl;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.fresco.FrescoImageView;
import com.hn.library.manager.HnAppManager;
import com.hn.library.okgocallback.JsonCallback;
import com.hn.library.permission.HnCheckPermissionUtil;
import com.hn.library.recycler.FlowLayoutManager;
import com.hn.library.recycler.HnSpacesFlowDecoration;
import com.hn.library.utils.HnDimenUtil;
import com.hn.library.utils.HnLogUtils;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.view.PortraitAnimator;
import com.hn.library.view.image.HnImageView;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.interfaces.OnResultCallbackSingleListener;
import com.lzy.okgo.OkGo;
import com.rance.chatui.util.AudioRecoderUtils;
import com.rance.chatui.util.MediaManager;
import com.reslibrarytwo.model.HnProfileSelectModel;
import com.reslibrarytwo.model.HnSkillAllCateModel;
import com.yanzhenjie.permission.runtime.Permission;
import com.yuyin.live.R;
import com.yuyin.live.ui.community.activity.HnCommunityLookMaxImageActivity;
import com.yuyin.live.biz.HnEditBiz;

import com.hn.library.ext.StringExtKt;
import com.yuyin.live.ui.skill.model.HnAddSkillModel;
import com.yuyin.live.ui.skill.model.HnSkillTagModel;
import com.yuyin.live.track.HnTracking;
import com.yuyin.live.track.HnTrackingConstant;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import androidx.recyclerview.widget.RecyclerView;

import butterknife.BindView;
import butterknife.OnClick;

public class HnSkillAuthMessageActivity extends BaseActivity {
    @BindView(R.id.mIvSkillImgHint)
    FrescoImageView mIvSkillImgHint;
    @BindView(R.id.mTvSkillImgHint)
    TextView mTvSkillImgHint;
    @BindView(R.id.mIvSkillImg)
    FrescoImageView mIvSkillImg;
    @BindView(R.id.mRecycler)
    RecyclerView mRecycler;
    @BindView(R.id.mTvNoVoice)
    TextView mTvNoVoice;
    @BindView(R.id.mIvVoicePlay)
    HnImageView mIvVoicePlay;
    @BindView(R.id.mIvVoiceAnim)
    HnImageView mIvVoiceAnim;
    @BindView(R.id.mTvLong)
    TextView mTvLong;
    @BindView(R.id.mRlSkillVoice)
    RelativeLayout mRlSkillVoice;
    @BindView(R.id.mTvTimeLone)
    TextView mTvTimeLone;
    @BindView(R.id.mIvLayer2)
    ImageView mIvLayer2;
    @BindView(R.id.mIvLayer1)
    ImageView mIvLayer1;
    @BindView(R.id.mRlVoiceRecord)
    RelativeLayout mRlVoiceRecord;
    @BindView(R.id.mTvWordIntro)
    EditText mTvWordIntro;
    @BindView(R.id.mTvRemarkNum)
    TextView mTvRemarkNum;
    @BindView(R.id.mLlSkillImage)
    LinearLayout mLlSkillImage;
    private HnSkillAllCateModel.DBean.ListBean mBean;

    @BindView(R.id.tvHintText)
    TextView tvHintText;

    private String mSkillImagePath;
    private String mVoicePath, mVoiceTime = "0";
    private boolean mRecording = false;
    private PortraitAnimator mPortraitAnimator;
    private AudioRecoderUtils mAudioRecoderUtils;

    private List<HnSkillTagModel> mTagData = new ArrayList<>();
    private CommRecyclerAdapter mAdapter;
    private List<String> mImageData;
    private List<String> mSelectTag = new ArrayList<>();
    private boolean mNeedSkillImage = true;

    private HnEditBiz mBiz;

    public static void luncher(Context activity, HnSkillAllCateModel.DBean.ListBean item) {
        activity.startActivity(new Intent(activity, HnSkillAuthMessageActivity.class).putExtra("bean", item));
    }

    public static void actionStart(Context activity, HnSkillAllCateModel.DBean.ListBean item,String trackConst) {
        activity.startActivity(
                new Intent(activity, HnSkillAuthMessageActivity.class)
                        .putExtra("bean", item).putExtra("trackConst",trackConst));
    }

    @Override
    public int getContentViewId() {
        return R.layout.activity_skill_auth_message;
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {
        setColorStatue(R.color.main_color, true);
        setToolbarColor(R.color.main_color);
        setContentLayoutColor(R.color.main_color);
        mBean = getIntent().getParcelableExtra("bean");
        setShowBack(true);

    }

    private void initTagData() {
        List<String> list;
        if (mBean.getSkill_tags() == null) {
            list = new ArrayList<>();
        } else {
            list = Arrays.asList(mBean.getSkill_tags().split(","));
        }
        if (list.size() <= 0) {
            list = new ArrayList<>();
        }
        for (int i = 0; i < list.size(); i++) {
            mTagData.add(new HnSkillTagModel(false, list.get(i)));
        }
    }

    @Override
    public void getInitData() {
        if (mBean == null) {
            HnToastUtils.showCenterToast("系统出错啦，请稍后再来");
            finish();
            return;
        }
        initTagData();
        setTitle(mBean.getSkill_name());

        mNeedSkillImage = "Y".equals(mBean.getSkill_image_required_flg());
        if (mNeedSkillImage) {
            mLlSkillImage.setVisibility(View.VISIBLE);
            FrescoExtKt.setControllerDefUrl(mIvSkillImgHint, mBean.getSkill_diagram());
        } else {
            mLlSkillImage.setVisibility(View.GONE);
        }

        mPortraitAnimator = new PortraitAnimator(this, mIvLayer1, mIvLayer2);
        mAudioRecoderUtils = new AudioRecoderUtils();
        //录音回调
        mAudioRecoderUtils.setOnAudioStatusUpdateListener(new AudioRecoderUtils.OnAudioStatusUpdateListener() {
            //录音中....db为声音分贝，time为录音时长
            @Override
            public void onUpdate(double db, long time) {
                if (isFinishing()) return;
                if (View.VISIBLE != mTvTimeLone.getVisibility()) {
                    mTvTimeLone.setVisibility(View.VISIBLE);
                }
                mTvTimeLone.setText((time / 1000) + "″");
                if (mPortraitAnimator != null) mPortraitAnimator.startAnimation();
                if (time > 30 * 1000) {
                    mAudioRecoderUtils.stopRecord();
                    setRecordState(true);
                    mTvNoVoice.setText("点击可重新录制");
                    mTvTimeLone.setVisibility(View.GONE);
                    if (mPortraitAnimator != null) mPortraitAnimator.forceStop();
                }
            }

            //录音结束，filePath为保存路径
            @Override
            public void onStop(long time, String filePath) {
                if (isFinishing()) return;
                if (mPortraitAnimator != null) mPortraitAnimator.forceStop();
                if (time > 6 * 1000) {
                    mVoicePath = filePath;
                    mVoiceTime = time / 1000 + "";
                    setRecordState(true);
                    mRecording = false;
                    mTvTimeLone.setVisibility(View.GONE);
                    mTvNoVoice.setText("点击可重新录制");
                } else {
                    mRecording = false;
                    setRecordState(false);
                    mTvTimeLone.setVisibility(View.GONE);
                    mTvNoVoice.setText("点击录制6-30s");
                    HnToastUtils.showToastShort(HnUiUtils.getString(R.string.record_user_hint_time));
                }
            }

            @Override
            public void onError() {
            }
        });
        mTvWordIntro.addTextChangedListener(mTextWatcher);

        mAdapter = new CommRecyclerAdapter() {
            @Override
            protected void onBindView(BaseViewHolder holder, int position) {
                if (position >= mTagData.size()) return;
                holder.setTextViewText(R.id.mTvSelect, mTagData.get(position).getTagName());
                holder.getView(R.id.mTvSelect).setSelected(mTagData.get(position).isSelect());
            }

            @Override
            protected int getLayoutID(int position) {
                return R.layout.adapter_skill_edit_tag;
            }

            @Override
            public int getItemCount() {
                return mTagData.size();
            }
        };
        mAdapter.setOnItemClickListener(new OnItemClickListener() {
            @Override
            public void onItemClick(int position) {
                if (position < 0 || position >= mTagData.size() || mAdapter == null) return;
                mTagData.get(position).setSelect(!mTagData.get(position).isSelect());
                mAdapter.notifyDataSetChanged();
            }
        });

        mRecycler.addItemDecoration(new HnSpacesFlowDecoration(HnDimenUtil.dp2px(this, 12), HnDimenUtil.dp2px(this, 12)));
        mRecycler.setLayoutManager(new FlowLayoutManager());
        mRecycler.setHasFixedSize(true);
        mRecycler.setAdapter(mAdapter);

        if (mBiz == null){
            mBiz = new HnEditBiz(this);
        }
        mBiz.editUserSelectProfile("sound_intro", new BaseRequestStateListener() {
            @Override
            public void requesting() { }
            @Override
            public void requestSuccess(String type, String response, Object obj) {
                if (isFinishing()) return;
                HnProfileSelectModel model = (HnProfileSelectModel) obj;
                if (model == null || model.getD() == null || TextUtils.isEmpty(model.getD().getSelect())){
                    return;
                }
                if (tvHintText != null){
                    tvHintText.setText(model.getD().getSelect() + "");
                }
            }

            @Override
            public void requestFail(String type, int code, String msg) {
                if (isFinishing()) return;
                if (!TextUtils.isEmpty(msg)){
                    StringExtKt.toast(msg);
                }
            }
        });
    }

    private void setRecordState(boolean stop) {
        if (stop) {
            mRlVoiceRecord.setVisibility(View.GONE);
            mRlSkillVoice.setVisibility(View.VISIBLE);
            mTvLong.setText(mVoiceTime + "″");
            mPortraitAnimator.forceStop();
        } else {
            mTvLong.setText(mVoiceTime + "″");
            mRlVoiceRecord.setVisibility(View.VISIBLE);
            mRlSkillVoice.setVisibility(View.GONE);
        }

    }

    @OnClick({R.id.mRlSkillImg, R.id.mIvVoicePlay, R.id.mRlVoiceRecord, R.id.mIvSkillImgHint, R.id.mTvNext, R.id.mRlSkillVoice, R.id.mTvNoVoice})
    public void onViewClicked(View view) {
        switch (view.getId()) {
            case R.id.mIvSkillImgHint:
                if (mBean == null || TextUtils.isEmpty(mBean.getSkill_diagram()))
                    return;
                if (mImageData == null) mImageData = new ArrayList<>();
                mImageData.clear();
                mImageData.add(mBean.getSkill_diagram());
                HnCommunityLookMaxImageActivity.luncher(this, mImageData, 0);
                break;
            case R.id.mRlSkillImg:
                HnCheckPermissionUtil.getInstance().setOnCheckPermissionListener(new HnCheckPermissionUtil.OnCheckPermissionListener() {
                    @Override
                    public void onGranted() {
                        if (isFinishing()) return;

                        TxPictureSelectControl.getInstance().selectPictureImage(HnSkillAuthMessageActivity.this, true, 1875, 1000,true, true, false,
                                new OnResultCallbackSingleListener() {
                                    @Override
                                    public void onResult(LocalMedia result) {
                                        if (!TextUtils.isEmpty(result.getCompressPath())) {
                                            if (mIvSkillImg != null) mIvSkillImg.setVisibility(View.VISIBLE);
                                            FrescoExtKt.setControllerDefFile(mIvSkillImg, result.getCompressPath());
                                            showDoing("", null);
                                            uploadImage(result.getCompressPath());
                                        }
                                    }

                                    @Override
                                    public void onCancel() {

                                    }
                                });
                    }

                    @Override
                    public void onDenied(String message) {
                        HnCheckPermissionUtil.getInstance().showToSettingDialog(HnSkillAuthMessageActivity.this, message);
                    }

                    @Override
                    public void rationale(boolean goPeimission) {
                    }
                }).checkPermission(HnSkillAuthMessageActivity.this, Permission.Group.STORAGE);
                break;
            case R.id.mIvVoicePlay:
                if (TextUtils.isEmpty(mVoicePath)) {

                } else {
                    mIvVoiceAnim.setImageResource(R.drawable.anim_skill_voice_min);
                    ((AnimationDrawable) mIvVoiceAnim.getDrawable()).start();
                    mIvVoicePlay.setImageResource(R.drawable.icon_manito_voice_stop);
                    MediaManager.playSound(mVoicePath, mp -> {
                        if (mIvVoiceAnim != null)
                            mIvVoiceAnim.setImageResource(R.drawable.skill_voice_min_00000);
                        if (mIvVoicePlay != null)
                            mIvVoicePlay.setImageResource(R.drawable.icon_manito_voice_play);
                    });
                }
                break;
            case R.id.mRlVoiceRecord:
                HnCheckPermissionUtil.getInstance().setOnCheckPermissionListener(new HnCheckPermissionUtil.OnCheckPermissionListener() {
                    @Override
                    public void onGranted() {
                        if (mRecording) {
                            mRecording = false;
                            mAudioRecoderUtils.stopRecord();
                            mPortraitAnimator.forceStop();
//                            mTvNoVoice.setText("点击录制6-30s");
                        } else {
                            mVoicePath = null;
                            mRecording = true;
                            mAudioRecoderUtils.startRecord(HnSkillAuthMessageActivity.this);
                            mPortraitAnimator.startAnimation();
                            mTvNoVoice.setText("点击结束录制");
                        }

                    }

                    @Override
                    public void onDenied(String message) {
                        HnCheckPermissionUtil.getInstance().showToSettingDialog(HnSkillAuthMessageActivity.this, message);
                    }

                    @Override
                    public void rationale(boolean goPeimission) {

                    }
                }).checkPermission(HnSkillAuthMessageActivity.this, Permission.Group.MICROPHONE, Permission.Group.STORAGE);
                break;
            case R.id.mTvNext:
                if (TextUtils.isEmpty(mSkillImagePath) && mNeedSkillImage) {
                    HnToastUtils.showToastShort("请上传技能截图");
                    return;
                }
                if (TextUtils.isEmpty(mVoicePath)) {
                    HnToastUtils.showToastShort("请录制语音介绍");
                    return;
                }
                if (TextUtils.isEmpty(mTvWordIntro.getText().toString())) {
                    HnToastUtils.showToastShort("请设置文字介绍~");
                    return;
                }
                if (mTvWordIntro.getText().length() < 10) {
                    HnToastUtils.showToastShort("最少需要10字的文字介绍哦~");
                    return;
                }
                mSelectTag.clear();
                for (HnSkillTagModel bean : mTagData) {
                    if (bean.isSelect()) {
                        mSelectTag.add(bean.getTagName());
                    }
                }
                if (mSelectTag.size() < 3) {
                    HnToastUtils.showToastShort("至少选择三个标签~");
                    return;
                }

                if (mSelectTag.size() > 6) {
                    HnToastUtils.showToastShort("至多选择六个标签~");
                    return;
                }
                showDoing("", null);
                HnTracking.INSTANCE.onPageStart(HnTrackingConstant.Companion.getSKILL_APPLY_SUBMIT_INFOMATION(),HnTracking.INSTANCE.getRandomStr());
                HnUpLoadPhotoControl.getTenSign(mVoicePath, HnUpLoadPhotoControl.UploadVoice, new HnUpLoadPhotoControl.UpStutaListener() {
                    @Override
                    public void uploadSuccess(String key, Object token, int type) {
                        if (isFinishing()) return;
                        done();
                        submitMessage(mSkillImagePath, key, mVoiceTime, mTvWordIntro.getText().toString(), "", TextUtils.join(",", mSelectTag));
                    }

                    @Override
                    public void uploadProgress(int progress) { }
                    @Override
                    public void uploadError(int code, String msg) {
                        if (isFinishing()) return;
                        done();
                        HnToastUtils.showCenterToast(msg);
                    }
                });
                break;
            case R.id.mRlSkillVoice:
            case R.id.mTvNoVoice:
                setRecordState(false);
                mRecording = false;
                mPortraitAnimator.forceStop();
                MediaManager.pause();
                HnLogUtils.logMediaPlayRelease(getClass().getSimpleName());
                MediaManager.release();
                mTvNoVoice.setText("点击录制6-30s");
                mVoicePath = null;
                mVoiceTime = "0";
                break;
        }
    }

    private void submitMessage(String imageSkillUrl, String voiceUrl, String voiceTime, String wordIntro, String skillLv, String tag) {
        showDoing("", null);
        OkGo.<HnAddSkillModel>post(NetConstant.setHttpUrl(HnUrl.TECHNICIAN_USER_ADDTECHNICIAN))
                .params("screenshot", TextUtils.isEmpty(imageSkillUrl)?"":imageSkillUrl)
                .params("voice", voiceUrl)
                .params("voice_duration", voiceTime)
                .params("intro", wordIntro)
                .params("skill_id", mBean.getSkill_id())
//                .params("subtitle", skillLv)
                .params("tags", tag)
                .params("wx_number", HnUserControl.getInstance().getSkillApplyMessageWx())
                .params("apply_desc",  HnUserControl.getInstance().getSkillApplyMessageReason())
                .isMultipart(true)
                .execute(new JsonCallback<HnAddSkillModel>() {
                    @Override
                    public void onRequestSuccess(HnAddSkillModel model, String response) {
                        if (isFinishing()) return;
                        done();
                        if (model == null || model.getD() == null) return;
                        openActivity(HnSkillAuthStateActivity.class);
                        if(!HnUserControl.getInstance().haveSkill()){
                            HnAppManager.getInstance().finishActivity(HnSkillAuthChooseSkillActivity.class);
                        }
                        HnAppManager.getInstance().finishActivity(HnWebQuestionActivity.class);
                        HnAppManager.getInstance().finishActivity(HnSkillAuthSkillIntroActivity.class);
                        HnAppManager.getInstance().finishActivity(HnSkillAuthInputMessageActivity.class);
                        finish();

                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (isFinishing()) return;
                        done();
                        HnToastUtils.showToastShort(msg);
                    }
                });

    }


    private void uploadImage(String path) {
        if (isFinishing()) return;
        HnUpLoadPhotoControl.getTenSign(path, HnUpLoadPhotoControl.UploadImage, new HnUpLoadPhotoControl.UpStutaListener() {
            @Override
            public void uploadSuccess(String key, Object token, int type) {
                if (isFinishing()) return;
                done();
                mSkillImagePath = key;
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
    protected void onPause() {
        super.onPause();
        MediaManager.pause();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        HnLogUtils.logMediaPlayRelease(getClass().getSimpleName());
        MediaManager.release();
        if (mAudioRecoderUtils != null) mAudioRecoderUtils.cancelRecord();
        if (mIvVoiceAnim != null)
            mIvVoiceAnim.setImageResource(R.drawable.skill_voice_min_00000);
        if (mIvVoicePlay != null)
            mIvVoicePlay.setImageResource(R.drawable.icon_manito_voice_play);
    }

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
            editStart = mTvWordIntro.getSelectionStart();
            editEnd = mTvWordIntro.getSelectionEnd();
            if (temp.length() <= 40)
                mTvRemarkNum.setText(temp.length() + "/" + 40);
            if (temp.length() > 40) {
                try {
                    s.delete(editStart - 1, editEnd);
                    int tempSelection = editStart;
                    mTvWordIntro.setText(s);
                    mTvWordIntro.setSelection(tempSelection);
                } catch (Exception e) {
                }
            }
        }
    };
}
