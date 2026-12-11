package com.yuyin.live.ui.skill.activity;

import android.app.Activity;
import android.content.Intent;
import android.graphics.drawable.AnimationDrawable;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.base.adapter.BaseViewHolder;
import com.hn.library.base.adapter.CommRecyclerAdapter;
import com.hn.library.base.adapter.OnItemClickListener;
import com.hn.library.config.HnConstants;
import com.hn.library.control.HnUpLoadPhotoControl;
import com.hn.library.dialog.HnTipDialog;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.permission.HnCheckPermissionUtil;
import com.hn.library.recycler.FlowLayoutManager;
import com.hn.library.recycler.HnSpacesFlowDecoration;
import com.hn.library.utils.HnDimenUtil;
import com.hn.library.utils.HnLogUtils;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.view.image.HnImageView;
import com.hn.library.view.PortraitAnimator;
import com.orhanobut.hawk.Hawk;
import com.rance.chatui.util.AudioRecoderUtils;
import com.rance.chatui.util.MediaManager;
import com.reslibrarytwo.model.HnMySkillDetailModel;
import com.yanzhenjie.permission.runtime.Permission;
import com.yuyin.live.R;
import com.yuyin.live.biz.HnSkillBiz;

import java.util.ArrayList;
import java.util.List;

import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import butterknife.OnClick;

public class HnSkillEditVoiceAndIntroActivity extends BaseActivity implements BaseRequestStateListener {

    @BindView(R.id.mLoadingLayout)
    HnLoadingLayout mLoadingLayout;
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
    @BindView(R.id.mRecycler)
    RecyclerView mRecycler;
    @BindView(R.id.mTvSave)
    TextView mTvSave;

    private String mVoicePath, mVoiceTime = "0";
    private boolean mRecording = false;
    private PortraitAnimator mPortraitAnimator;
    private AudioRecoderUtils mAudioRecoderUtils;

    private String mSkillId;
    private HnSkillBiz mSkillBiz;
    private HnMySkillDetailModel.DBean mBean;
    private List<HnMySkillDetailModel.DBean.SkillTagsBean> mTagData=new ArrayList<>();
    private CommRecyclerAdapter mAdapter;
    private List<String>mSelectTag=new ArrayList<>();

    public static void luncher(Activity activity,  String skillId, String skillName){
        activity.startActivity(new Intent(activity, HnSkillEditVoiceAndIntroActivity.class)
                .putExtra("skillId", skillId).putExtra("skillName", skillName));
    }
    @Override
    public int getContentViewId() {
        return R.layout.activity_skill_edit_voice_and_intro;
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {
        setColorStatue(R.color.main_color, true);
        setToolbarColor(R.color.main_color);
        setContentLayoutColor(R.color.main_color);


        setTitle(getIntent().getStringExtra("skillName"));
        mSkillId = getIntent().getStringExtra("skillId");
        mSkillBiz = new HnSkillBiz(this);
        mSkillBiz.setListener(this);
        setShowBack(true);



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


        mAdapter=new CommRecyclerAdapter() {
            @Override
            protected void onBindView(BaseViewHolder holder, int position) {
                if(position>=mTagData.size())return;
                holder.setTextViewText(R.id.mTvSelect,mTagData.get(position).getText());
                holder.getView(R.id.mTvSelect).setSelected("Y".equals(mTagData.get(position).getSelect()));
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
        mRecycler.addItemDecoration(new HnSpacesFlowDecoration(HnDimenUtil.dp2px(this, 12), HnDimenUtil.dp2px(this, 12)));
        mRecycler.setLayoutManager(new FlowLayoutManager());
        mRecycler.setHasFixedSize(true);
        mRecycler.setAdapter(mAdapter);
        mAdapter.setOnItemClickListener(new OnItemClickListener() {
            @Override
            public void onItemClick(int position) {
                if(position>=mTagData.size())return;
                if (mBean==null||"C".equals(mBean.getTechnician_update_status())) return;
                if("Y".equals(mTagData.get(position).getSelect())){
                    mTagData.get(position).setSelect("N");
                }else {
                    mTagData.get(position).setSelect("Y");
                }
                mAdapter.notifyDataSetChanged();
            }
        });


    }
    private void setRecordState(boolean stop) {
        if (stop) {
            mRlVoiceRecord.setVisibility(View.GONE);
            mRlSkillVoice.setVisibility(View.VISIBLE);
            mTvLong.setText(mVoiceTime + "″");
            mTvTimeLone.setText( "0″");
            mTvNoVoice.setText("点击录制6-30s");
            mPortraitAnimator.forceStop();

        } else {
            mTvLong.setText(mVoiceTime + "″");
            mRlVoiceRecord.setVisibility(View.VISIBLE);
            mRlSkillVoice.setVisibility(View.GONE);
            mTvLong.setText(mVoiceTime + "″");
            mTvNoVoice.setText("点击可重新录制");
        }

    }

    @Override
    public void getInitData() {
        mSkillBiz.getMySkillDetail(mSkillId);
    }



    @OnClick({R.id.mIvVoicePlay, R.id.mRlSkillVoice,  R.id.mRlVoiceRecord, R.id.mTvNoVoice,R.id.mTvSave})
    public void onViewClicked(View view) {
        if(mBean==null)return;
        switch (view.getId()) {
            case R.id.mTvSave:
                if ("C".equals(mBean.getTechnician_update_status())) return;
                if (TextUtils.isEmpty(mVoicePath)) {
                    HnToastUtils.showToastShort("请录制语音介绍");
                    return;
                }
                if (TextUtils.isEmpty(mTvWordIntro.getText().toString())) {
                    HnToastUtils.showToastShort("请设置文字介绍");
                    return;
                }
                if (mTvWordIntro.getText().length() < 10) {
                    HnToastUtils.showToastShort("最少需要10字的文字介绍哦~");
                    return;
                }
                mSelectTag.clear();
                for (HnMySkillDetailModel.DBean.SkillTagsBean bean:mTagData) {
                    if("Y".equals(bean.getSelect())){
                        mSelectTag.add(bean.getText());
                    }
                }
                if(mSelectTag.size() < 3){
                    HnToastUtils.showToastShort("最少选择三个标签~");
                    return;
                }
                if (mSelectTag.size() > 6){
                    HnToastUtils.showToastShort("最多选择六个标签~");
                    return;
                }

                if (!TextUtils.isEmpty(mVoicePath)&&mVoicePath.startsWith("http")) {
                    mSkillBiz.getMySkillChange(mSkillId, mBean.getTechnician_voice_intro(),
                            mBean.getTechnician_voice_duration(),
                            mTvWordIntro.getText().toString(),TextUtils.join(",",mSelectTag),mBean.getTechnician_screenshot());
                } else {
                    showDoing("",null);
                    HnUpLoadPhotoControl.getTenSign(mVoicePath, HnUpLoadPhotoControl.UploadVoice, new HnUpLoadPhotoControl.UpStutaListener() {
                        @Override
                        public void uploadSuccess(String key, Object token, int type) {
                            if (isFinishing()) return;
                            done();
                            mSkillBiz.getMySkillChange(mSkillId, key,
                                    mVoiceTime,
                                    mTvWordIntro.getText().toString(),
                                    TextUtils.join(",",mSelectTag),mBean.getTechnician_screenshot());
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
                break;
            case R.id.mRlVoiceRecord:
                if ("C".equals(mBean.getTechnician_update_status())) return;
                if (Hawk.contains(HnConstants.Setting.ROOM_FLOAT_SERVICE_BEAN)) {
                    HnToastUtils.showCenterToast((R.string.exit_room_can_record_voice));
                    return;
                }

                HnCheckPermissionUtil.getInstance().setOnCheckPermissionListener(new HnCheckPermissionUtil.OnCheckPermissionListener() {
                    @Override
                    public void onGranted() {
                        if (mRecording) {
                            mRecording = false;
                            mAudioRecoderUtils.stopRecord();
                            mPortraitAnimator.forceStop();
                            mTvNoVoice.setText("点击录制6-30s");
                        } else {
                            mVoicePath=null;
                            mRecording = true;
                            mAudioRecoderUtils.startRecord(HnSkillEditVoiceAndIntroActivity.this);
                            mPortraitAnimator.startAnimation();
                            mTvNoVoice.setText("点击结束录制");
                        }

                    }

                    @Override
                    public void onDenied(String message) {
                        HnCheckPermissionUtil.getInstance().showToSettingDialog(HnSkillEditVoiceAndIntroActivity.this, message);
                    }

                    @Override
                    public void rationale(boolean goPeimission) {

                    }
                }).checkPermission(this, Permission.Group.MICROPHONE, Permission.Group.STORAGE);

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
            case R.id.mRlSkillVoice:
            case R.id.mTvNoVoice:
                if ("C".equals(mBean.getTechnician_update_status())) return;
                if (Hawk.contains(HnConstants.Setting.ROOM_FLOAT_SERVICE_BEAN)) {
                    HnToastUtils.showCenterToast((R.string.exit_room_can_record_voice));
                    return;
                }

                setRecordState(false);
                mRecording = false;
                mPortraitAnimator.forceStop();
                MediaManager.pause();
                HnLogUtils.logMediaPlayRelease(getClass().getSimpleName());
                MediaManager.release();
                mTvNoVoice.setText("点击录制6-30s");
                mVoicePath=null;
                break;

        }
    }
    @Override
    public void onPause() {
        super.onPause();
        MediaManager.pause();
    }

    @Override
    public void onStop() {
        super.onStop();
        HnLogUtils.logMediaPlayRelease(getClass().getSimpleName());
        MediaManager.release();
        mTvWordIntro.addTextChangedListener(null);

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

    @Override
    public void requesting() {

    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (isFinishing() || mSkillBiz == null) return;
        done();
        if (mSkillBiz.SkillMineSkillDetail.equals(type)) {
            HnMySkillDetailModel model = (HnMySkillDetailModel) obj;
            if (model.getD() == null) {
                setLoadViewState(HnLoadingLayout.Empty, mLoadingLayout);
            } else {
                mBean = model.getD();
                setLoadViewState(HnLoadingLayout.Success, mLoadingLayout);
                setMessage();
            }
        }else if (mSkillBiz.SkillMineSkillChange.equals(type)) {
            mBean.setTechnician_update_status("C");
            setTipDialog("修改成功,请等待审核", HnTipDialog.Builder.ICON_TYPE_SUCCESS, new OnTipDismissListener() {
                @Override
                public void onTipDisMiss() {
                    if(isFinishing())return;
                    finish();
                }
            });
        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (isFinishing() || mSkillBiz == null) return;
        done();
        if (mSkillBiz.SkillMineSkillDetail.equals(type)) {
            setLoadViewState(HnLoadingLayout.Empty, mLoadingLayout);
        } else {
            HnToastUtils.showToastShort(msg);
        }
    }

    private void setMessage() {
        mTagData.clear();
        if(mBean.getSkill_tags()!=null){
            mTagData.addAll(mBean.getSkill_tags());
        }
        mAdapter.notifyDataSetChanged();
        mVoicePath=mBean.getTechnician_voice_intro();
        mVoiceTime=mBean.getTechnician_voice_duration();
        mTvWordIntro.setText(mBean.getTechnician_intro());
        mTvLong.setText(mVoiceTime+ "″");
        if(TextUtils.isEmpty(mVoicePath)){
            mRlVoiceRecord.setVisibility(View.VISIBLE);
            mTvLong.setVisibility(View.GONE);
            mRlSkillVoice.setVisibility(View.GONE);
            mTvNoVoice.setText("点击录制6-30s");
            mTvTimeLone.setVisibility(View.VISIBLE);
        }else {
            mRlVoiceRecord.setVisibility(View.GONE);
            mTvLong.setVisibility(View.VISIBLE);
            mRlSkillVoice.setVisibility(View.VISIBLE);
            mTvTimeLone.setVisibility(View.GONE);
            mTvNoVoice.setText("点击可重新录制");
        }
        if ("C".equals(mBean.getTechnician_update_status())) {
            mTvSave.setText(R.string.under_review);
            mTvSave.setEnabled(false);
            mTvSave.setBackgroundResource(R.drawable.shape_main_t50_max);
        }
    }
}
