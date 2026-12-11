package com.yuyin.live.ui.skill.fragment;

import android.graphics.drawable.AnimationDrawable;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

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
import com.hn.library.utils.HnUtils;
import com.hn.library.view.PortraitAnimator;
import com.hn.library.view.image.HnImageView;
import com.orhanobut.hawk.Hawk;
import com.rance.chatui.util.AudioRecoderUtils;
import com.rance.chatui.util.MediaManager;
import com.reslibrarytwo.model.HnMySkillDetailModel;
import com.yanzhenjie.permission.runtime.Permission;
import com.yuyin.live.R;
import com.yuyin.live.base.fragment.BaseScollFragment;
import com.yuyin.live.biz.HnSkillBiz;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;
import butterknife.OnClick;

/**
 * 项目资料
 */
public class HnSkillDataFragment extends BaseScollFragment implements BaseRequestStateListener {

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
//    @BindView(R.id.mTvWordIntro)
EditText mTvWordIntro;
//    @BindView(R.id.mTvRemarkNum)
    TextView mTvRemarkNum;
    @BindView(R.id.mRecycler)
    RecyclerView mRecycler;
    @BindView(R.id.mTvSave)
    TextView mTvSave;
    @BindView(R.id.llRootView)
    LinearLayout llRootView;
    private View mEditView;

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

    public static HnSkillDataFragment getInstance() {
        HnSkillDataFragment fragment = new HnSkillDataFragment();
        return fragment;
    }

    @Override
    public int getContentViewId() {
        return R.layout.fragment_skill_data;
    }

    @Override
    public void initView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        mSkillBiz = new HnSkillBiz(mActivity);
        mSkillBiz.setListener(this);

        if (getArguments() != null){
            mSkillId = getArguments().getString("id","");
        }

        mPortraitAnimator = new PortraitAnimator(mActivity, mIvLayer1, mIvLayer2);
        initAudioRecoder();
        initRv();
        addEditView();
        getData();
    }

    private void getData(){
        mSkillBiz.getMySkillDetail(mSkillId);
    }

    public void hideKeyBord(){
        if (mTvWordIntro != null && mActivity != null){
            HnUtils.hideSoftInputFrom(mTvWordIntro, mActivity);
        }
    }

    private void initRv() {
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
        mRecycler.addItemDecoration(new HnSpacesFlowDecoration(HnDimenUtil.dp2px(mActivity, 12), HnDimenUtil.dp2px(mActivity, 12)));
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

    private void initAudioRecoder() {
        mAudioRecoderUtils = new AudioRecoderUtils();
        //录音回调
        mAudioRecoderUtils.setOnAudioStatusUpdateListener(new AudioRecoderUtils.OnAudioStatusUpdateListener() {
            //录音中....db为声音分贝，time为录音时长
            @Override
            public void onUpdate(double db, long time) {
                if (mActivity == null || mActivity.isFinishing()) return;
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
                if (mActivity == null || mActivity.isFinishing()) return;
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
    public void fetchData() {

    }

    @Override
    public void requesting() {
        if (mActivity != null){
            mActivity.showDoing("",null);
        }
    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (mActivity == null || mActivity.isFinishing() || mSkillBiz == null) return;
        mActivity.done();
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
            mActivity.setTipDialog("修改成功,请等待审核", HnTipDialog.Builder.ICON_TYPE_SUCCESS, new BaseActivity.OnTipDismissListener() {
                @Override
                public void onTipDisMiss() {
                    getData();
                }
            });
        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (mActivity == null || mActivity.isFinishing() || mSkillBiz == null) return;
        mActivity.done();
        if (mSkillBiz.SkillMineSkillDetail.equals(type)) {
            setLoadViewState(HnLoadingLayout.Empty, mLoadingLayout);
        } else {
            HnToastUtils.showToastShort(msg);
        }
    }

    @Override
    public void gotoTop() {
        super.gotoTop();
    }

    @Override
    public void pullToRefresh() {
        getData();
    }

    @Override
    public void refreshComplete() {

    }


    @Override
    public View getScrollableView() {
        return mRecycler;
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
                if (mTvWordIntro != null){
                    if (TextUtils.isEmpty(mTvWordIntro.getText().toString())) {
                        HnToastUtils.showToastShort("请设置文字介绍");
                        return;
                    }
                    if (mTvWordIntro.getText().length() < 10) {
                        HnToastUtils.showToastShort("最少需要10字的文字介绍哦~");
                        return;
                    }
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
                    if (mActivity != null){
                        mActivity.showDoing("",null);
                    }
                    HnUpLoadPhotoControl.getTenSign(mVoicePath, HnUpLoadPhotoControl.UploadVoice, new HnUpLoadPhotoControl.UpStutaListener() {
                        @Override
                        public void uploadSuccess(String key, Object token, int type) {
                            if (mActivity == null || mActivity.isFinishing()) return;
                            mActivity.done();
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
                            if (mActivity == null || mActivity.isFinishing()) return;
                            mActivity.done();
                            HnToastUtils.showToastShort(msg);
                        }
                    });
                }
                break;
            case R.id.mRlVoiceRecord:
                if ("C".equals(mBean.getTechnician_update_status()) || mActivity == null) return;
                if (Hawk.contains(HnConstants.Setting.ROOM_FLOAT_SERVICE_BEAN)) {
                    HnToastUtils.showCenterToast((R.string.exit_room_can_record_voice));
                    return;
                }

                HnCheckPermissionUtil.getInstance().setOnCheckPermissionListener(new HnCheckPermissionUtil.OnCheckPermissionListener() {
                    @Override
                    public void onGranted() {
                        if (mActivity == null || mActivity.isFinishing()) return;
                        if (mRecording) {
                            mRecording = false;
                            mAudioRecoderUtils.stopRecord();
                            mPortraitAnimator.forceStop();
                            mTvNoVoice.setText("点击录制6-30s");
                        } else {
                            mVoicePath=null;
                            mRecording = true;
                            mAudioRecoderUtils.startRecord(mActivity);
                            mPortraitAnimator.startAnimation();
                            mTvNoVoice.setText("点击结束录制");
                        }

                    }

                    @Override
                    public void onDenied(String message) {
                        if (mActivity == null || mActivity.isFinishing()) return;
                        HnCheckPermissionUtil.getInstance().showToSettingDialog(mActivity, message);
                    }

                    @Override
                    public void rationale(boolean goPeimission) {

                    }
                }).checkPermission(mActivity, Permission.Group.MICROPHONE, Permission.Group.STORAGE);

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
        if (mTvWordIntro != null) {
            mTvWordIntro.addTextChangedListener(null);
        }

        if (mAudioRecoderUtils != null) mAudioRecoderUtils.cancelRecord();
        if (mIvVoiceAnim != null)
            mIvVoiceAnim.setImageResource(R.drawable.skill_voice_min_00000);
        if (mIvVoicePlay != null)
            mIvVoicePlay.setImageResource(R.drawable.icon_manito_voice_play);
    }

    private void setIntroMessage(){
        if (mBean == null || mTvWordIntro == null) {
            return;
        }
        if (!TextUtils.isEmpty(mBean.getTechnician_intro())) {
            mTvWordIntro.setText(mBean.getTechnician_intro() + "");
        } else {
            mTvWordIntro.setText("");
        }
        if ("C".equals(mBean.getTechnician_update_status())) {
            mTvWordIntro.setEnabled(false);
        }else {
            mTvWordIntro.setEnabled(true);
        }
    }

    private void setMessage() {
        if (mTagData == null || mBean == null) return;
        mTagData.clear();
        if(mBean.getSkill_tags()!=null){
            mTagData.addAll(mBean.getSkill_tags());
        }
        mAdapter.notifyDataSetChanged();
        mVoicePath=mBean.getTechnician_voice_intro();
        mVoiceTime=mBean.getTechnician_voice_duration();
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
        setIntroMessage();
    }

    private TextWatcher mTextChangedListener = new TextWatcher() {
        @Override
        public void beforeTextChanged(CharSequence s, int start, int count, int after) {
        }
        @Override
        public void onTextChanged(CharSequence s, int start, int before, int count) {
            if (mTvRemarkNum != null) {
                if (s == null) {
                    mTvRemarkNum.setText("0/" + 40);
                } else {
                    mTvRemarkNum.setText(s.length() + "/" + 40);
                }
            }
        }
        @Override
        public void afterTextChanged(Editable s) {
        }
    };

    public void addEditView(){
        if(mEditView == null){
            mEditView = getLayoutInflater().inflate(R.layout.layout_text_intro,null);
            mTvWordIntro = mEditView.findViewById(R.id.mTvWordIntro);
            mTvRemarkNum = mEditView.findViewById(R.id.mTvRemarkNum);
            mTvWordIntro.addTextChangedListener(mTextChangedListener);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,LinearLayout.LayoutParams.WRAP_CONTENT
                    );
            layoutParams.topMargin = (int) HnUtils.dp2px(getResources(),16.0f);
            mEditView.setLayoutParams(layoutParams);
            if (llRootView != null){
                llRootView.addView(mEditView,2);
            }
            setIntroMessage();
        }
    }

    public void removeEditView() {
        if (llRootView != null){
            llRootView.removeViewAt(2);
        }
        mEditView = null;
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        if (mTvWordIntro != null) {
            mTvWordIntro.removeTextChangedListener(mTextChangedListener);
            mTextChangedListener = null;
        }
    }
}
