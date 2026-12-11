package com.yuyin.live.ui.user.activity;

import com.hn.library.utils.HnColorfulNicknameUtil;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.GridLayoutManager;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.control.TxPictureSelectControl;
import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.config.HnConstants;
import com.hn.library.config.HnUrl;
import com.hn.library.config.NetConstant;
import com.hn.library.control.HnUserControl;
import com.hn.library.dialog.CommDialog;
import com.hn.library.dialog.HnTipDialog;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.livedatabus.BusConstant;
import com.hn.library.livedatabus.LiveDataBus;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.okgocallback.JsonCallback;
import com.hn.library.permission.HnCheckPermissionUtil;
import com.hn.library.permission.RuntimeRationale;
import com.hn.library.picker.address_picker.City;
import com.hn.library.picker.address_picker.HnAddressPickerTask;
import com.hn.library.picker.address_picker.Province;
import com.hn.library.picker.date_picker.HnDatePickerDialog;
import com.hn.library.recycler.HnMeaRecyclerView;
import com.hn.library.recycler.HnLinearLayoutManager;
import com.hn.library.utils.HnLogUtils;
import com.hn.library.utils.HnPrefUtils;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.fresco.FrescoImageView;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.interfaces.OnResultCallbackSingleListener;
import com.lzy.okgo.OkGo;
import com.rance.chatui.util.ChatUiUtils;
import com.rance.chatui.util.MediaManager;
import com.reslibrarytwo.model.HnAccreditsModel;
import com.reslibrarytwo.model.HnUserHeadCerficationModel;
import com.reslibrarytwo.model.HnUserInfoEditModel;
import com.yanzhenjie.permission.Action;
import com.yanzhenjie.permission.AndPermission;
import com.yanzhenjie.permission.runtime.Permission;
import com.yuyin.live.R;
import com.yuyin.live.ui.bindphone.activity.HnBindPhoneHintActivity;
import com.yuyin.live.ui.community.activity.HnCommunityLookMaxImageActivity;
import com.yuyin.live.activity.user.HnEditVoiceActivity;
import com.yuyin.live.activity.user.VoiceSignUpdateModel;
import com.yuyin.live.ui.userhome.adapter.HnUserHomeAlbumAdapter;
import com.yuyin.live.biz.HnEditBiz;

import com.yuyin.live.ui.userhome.dialog.HnUserEditJobDialog;
import com.yuyin.live.ui.userhome.dialog.HnUserEditNameDialog;
import com.yuyin.live.ui.userhome.dialog.HnUserEditSignDialog;
import com.yuyin.live.ui.userhome.dialog.HnUserTimbreDialog;
import com.hn.library.ext.ExtKt;
import com.yuyin.live.manager.HnSuperRichConfig;
import com.yuyin.live.utils.HnAnimatedImageUtils;


import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

import butterknife.BindView;
import butterknife.OnClick;
import io.reactivex.disposables.Disposable;

/**
 */

public class HnEditMessageActivity extends BaseActivity implements BaseRequestStateListener {
    @BindView(R.id.mIvHead)
    FrescoImageView mIvHead;
    @BindView(R.id.mTvSign)
    TextView mTvSign;

    @BindView(R.id.mEtName)
    TextView mEtName;
    @BindView(R.id.mTvSex)
    TextView mTvSex;
    @BindView(R.id.mTvBirth)
    TextView mTvBirth;
    @BindView(R.id.mTvJob)
    TextView mTvJob;
    @BindView(R.id.mTvCity)
    TextView mTvCity;
    @BindView(R.id.loading)
    HnLoadingLayout mLoadLayout;
    @BindView(R.id.mTvSoundType)
    TextView mTvSoundType;
    @BindView(R.id.layoutDynamicAvatarAccredit)
    LinearLayout mDynamicAvatarAccreditLayout;
    @BindView(R.id.mTvDynamicAvatarAccredit)
    TextView mTvDynamicAvatarAccredit;

    private HnEditBiz mUserBiz;
    private HnUserInfoEditModel.DBean mBean;

    private HnAddressPickerTask mAreaTask;
    private HnDatePickerDialog mDateDialog;

    @BindView(R.id.rvAlbum)
    HnMeaRecyclerView rvAlbum;
    private HnUserHomeAlbumAdapter mAlbumAdapter;
    @BindView(R.id.ivHeaderStatus)
    ImageView ivHeaderStatus;
    private Disposable mCameraDisposable;
    private Disposable mAlbumDisposable;

    @BindView(R.id.mIvVoicePlay)
    ImageView mIvVoicePlay;
    @BindView(R.id.ivVoiceWave)
    FrescoImageView ivVoiceWave;
    @BindView(R.id.mTvLong)
    TextView mTvLong;
    @BindView(R.id.llVoice)
    LinearLayout llVoice;
    @BindView(R.id.rlVoiceToEdit)
    RelativeLayout rlVoiceToEdit;
    @BindView(R.id.tvVoiceHint)
    TextView tvVoiceHint;
    private boolean isPlayVoice = false;
    private boolean mHasValidDynamicAvatarAccredit = false;

    @Override
    public int getContentViewId() {
        return R.layout.activity_edit_message;
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {
        setColorStatue(R.color.main_color, true);
        setToolbarColor(R.color.main_color);
        setContentLayoutColor(R.color.main_color);

        setTitle(R.string.edit_user_message);
        setShowBack(true);

        mUserBiz = new HnEditBiz(this);
        mUserBiz.setListener(this);
        mLoadLayout.setEmptyText(HnUiUtils.getString(R.string.now_no_user_info));
        mLoadLayout.setLoadViewState(HnLoadingLayout.Loading, mLoadLayout);

        mAreaTask = new HnAddressPickerTask(this, mTvCity);
        mAreaTask.execute();

        initRvAlbum();
        initObservable();
        initListener();
        ChatUiUtils.saveKeyboardHeight(this);
    }

    private void initObservable() {
        LiveDataBus.INSTANCE.with(BusConstant.Setting.UPDATE_VOICE_SIGN).observeStick(this, object -> {
            if (!isFinishing() && mBean != null && object instanceof VoiceSignUpdateModel) {
                mBean.setUser_voice_intro_duration(((VoiceSignUpdateModel) object).getDuration());
                mBean.setUser_voice_intro(((VoiceSignUpdateModel) object).getVoice_url());
                updateVoiceInfo();
            }
        }, true);
    }

    private void initListener() {
        if (llVoice != null) {
            ExtKt.onClick(llVoice, 1000, linearLayout -> {
                if (mBean == null) {
                    return null;
                }
                if (HnPrefUtils.getBoolean(HnConstants.Setting.IS_IN_CALL_VOICE, false)) {
                    HnToastUtils.showCenterToast("当前正在通话中，结束通话再来吧");
                    return null;
                }
                playVoice();
                return null;
            });
        }
        if (rlVoiceToEdit != null) {
            ExtKt.onClick(rlVoiceToEdit, 1000, relativeLayout -> {
                if (isFinishing() || mBean == null) {
                    return null;
                }
                if (HnPrefUtils.getBoolean(HnConstants.Setting.IS_IN_CALL_VOICE, false)) {
                    HnToastUtils.showCenterToast("当前正在通话中，结束通话再来吧");
                    return null;
                }
                if (TextUtils.isEmpty(mBean.getUser_voice_intro())) {
                    mBean.setUser_voice_intro("");
                }
                if (TextUtils.isEmpty(mBean.getUser_voice_intro_duration())) {
                    mBean.setUser_voice_intro_duration("0");
                }
                HnEditVoiceActivity.Companion.actionStart(this, mBean.getUser_voice_intro(), mBean.getUser_voice_intro_duration());
                return null;
            });
        }
    }

    private void playVoice() {
        if (ivVoiceWave == null) {
            return;
        }
        if (mBean == null || TextUtils.isEmpty(mBean.getUser_voice_intro())) {
            HnEditVoiceActivity.Companion.actionStart(this, "", "0");
            return;
        }
        if (isPlayVoice) {
            updateVoiceState();
            MediaManager.pause();
            isPlayVoice = false;
        } else {
            setVoicePlay();
            isPlayVoice = true;
            MediaManager.playSound(mBean.getUser_voice_intro(), mp -> {
                isPlayVoice = false;
                updateVoiceState();
            });
        }
    }

    private void setVoicePlay() {
        if (ivVoiceWave == null || mIvVoicePlay == null) {
            return;
        }
        FrescoExtKt.setControllerDefRes(ivVoiceWave, R.drawable.icon_white_wave_gif_big, FrescoExtKt.Width_Size_Min);
        mIvVoicePlay.setImageDrawable(ContextCompat.getDrawable(this, R.drawable.icon_skill_voice_pause));
    }

    private void updateVoiceState() {
        if (mBean == null || mIvVoicePlay == null || mTvLong == null) return;
        if (!TextUtils.isEmpty(mBean.getUser_voice_intro()) && mBean.getUser_voice_intro().startsWith("http")) {

            tvVoiceHint.setHint("");
            llVoice.setVisibility(View.VISIBLE);

            FrescoExtKt.setControllerDefRes(ivVoiceWave, R.drawable.icon_white_wave_gif_big_1);
            mIvVoicePlay.setImageDrawable(ContextCompat.getDrawable(this, R.drawable.icon_skill_voice_play));
            mTvLong.setText(mBean.getUser_voice_intro_duration() + "''");
            mTvLong.setTextColor(ContextCompat.getColor(this, R.color.comm_text_color_white));
            ivVoiceWave.setVisibility(View.VISIBLE);
            mIvVoicePlay.setVisibility(View.VISIBLE);
            mTvLong.setVisibility(View.VISIBLE);

        } else {

            tvVoiceHint.setHint("暂无声音签名，点击录制");
            llVoice.setVisibility(View.GONE);

            ivVoiceWave.setVisibility(View.GONE);
            mIvVoicePlay.setVisibility(View.GONE);
            mTvLong.setVisibility(View.GONE);

        }
    }

    @Override
    public void getInitData() {
        mUserBiz.getUserProfileInfo();
        getDynamicAvatarAccredit();
    }

    private void getDynamicAvatarAccredit() {
        OkGo.<HnAccreditsModel>post(NetConstant.setHttpUrl(HnUrl.USER_PROFILE_ACCREDITS))
                .tag(this)
                .execute(new JsonCallback<HnAccreditsModel>() {
                    @Override
                    public void onRequestSuccess(HnAccreditsModel model, String response) {
                        showDynamicAvatarAccredit(model);
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        hideDynamicAvatarAccredit();
                    }
                });
    }

    private void showDynamicAvatarAccredit(HnAccreditsModel model) {
        if (isFinishing() || model == null || model.getD() == null
                || model.getD().getAccredits() == null) {
            hideDynamicAvatarAccredit();
            return;
        }

        long nowSeconds = System.currentTimeMillis() / 1000L;
        long earliestExpireTime = Long.MAX_VALUE;
        boolean hasPermanentAccredit = false;
        for (HnAccreditsModel.AccreditBean accredit : model.getD().getAccredits()) {
            if (accredit == null || !"dynamic_avatar".equals(accredit.getCategory())
                    || accredit.getItems() == null) {
                continue;
            }
            for (HnAccreditsModel.ItemBean item : accredit.getItems()) {
                if (item == null || parseAccreditCount(item.getNumber()) <= 0
                        || (item.getExpire_time() > 0 && item.getExpire_time() <= nowSeconds)) {
                    continue;
                }
                if (item.getExpire_time() <= 0) {
                    hasPermanentAccredit = true;
                } else {
                    earliestExpireTime = Math.min(earliestExpireTime, item.getExpire_time());
                }
            }
        }

        if (earliestExpireTime != Long.MAX_VALUE) {
            mHasValidDynamicAvatarAccredit = true;
            SimpleDateFormat format = new SimpleDateFormat("MM/dd HH:mm", Locale.CHINA);
            mTvDynamicAvatarAccredit.setText(
                    format.format(new Date(earliestExpireTime * 1000L)) + "到期");
            mDynamicAvatarAccreditLayout.setVisibility(View.VISIBLE);
        } else if (hasPermanentAccredit) {
            mHasValidDynamicAvatarAccredit = true;
            mTvDynamicAvatarAccredit.setText("长期有效");
            mDynamicAvatarAccreditLayout.setVisibility(View.VISIBLE);
        } else {
            hideDynamicAvatarAccredit();
        }
    }

    private int parseAccreditCount(String number) {
        if (TextUtils.isEmpty(number)) {
            return 0;
        }
        try {
            return Integer.parseInt(number.trim());
        } catch (NumberFormatException ignored) {
            return 0;
        }
    }

    private void hideDynamicAvatarAccredit() {
        mHasValidDynamicAvatarAccredit = false;
        if (mDynamicAvatarAccreditLayout != null) {
            mDynamicAvatarAccreditLayout.setVisibility(View.GONE);
        }
    }

    private void showDateDialog() {
        if (mDateDialog == null) {
            mDateDialog = new HnDatePickerDialog(this);
            mDateDialog.setBirthdayListener((year, months, day) -> {
                if (TextUtils.isEmpty(year) || TextUtils.isEmpty(months) || TextUtils.isEmpty(day))
                    return;

                int month = Integer.parseInt(months);
                String mMonth = "01";
                if (month < 10) mMonth = "0" + month;
                else mMonth = month + "";
                String birth = year + "-" + mMonth + "-" + day;

                if (mUserBiz != null)
                    mUserBiz.editUserBirth(birth);
            });
        }
        mDateDialog.show();

    }

    @Override
    protected void onResume() {
        super.onResume();
        if (mBean != null && HnUserControl.getInstance().getUserInfo() != null) {
            mBean.setUser_avatar(HnUserControl.getInstance().getUserAvatar());
            mBean.setUser_avatar_frame(HnUserControl.getInstance().getUserInfo().getUser_avatar_frame());
//            FrescoExtKt.setControllerDefStatic(mIvHead, mBean.getUser_avatar());
            FrescoExtKt.setControllerDefUrl(mIvHead, mBean.getUser_avatar());
        }
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 1001 && data != null) {
            if (mBean != null) {
                mBean.setUser_intro(data.getStringExtra("intro") + "");
                if (TextUtils.isEmpty(mBean.getUser_intro())) {
                    mTvSign.setText("");
                } else {
                    mTvSign.setText(mBean.getUser_intro());
                }
            }

        } else if (requestCode == HnEditInfoSelectActivity.MyJob && data != null) {
            if (mBean != null) {
                mBean.setUser_profession(data.getStringExtra("job"));
                mTvJob.setText(TextUtils.isEmpty(mBean.getUser_profession()) ? HnUiUtils.getString(R.string.choose_your_job) : mBean.getUser_profession());
            }
        } else if (HnRecordSoundActivity.REQUEST_CODE == requestCode && data != null) {
            if (mBean != null) {
                mBean.setUser_voice_intro(data.getStringExtra("path"));
                mBean.setUser_voice_intro_duration(data.getStringExtra("time"));
            }
        } else if (requestCode == 11001) {
            getInitData();
        }
    }

    @Override
    public void requesting() {
        showDoing("", null);
    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (isFinishing() || mUserBiz == null) return;
        done();
        if (mUserBiz.EditAvatar.equals(type)) {
            if (!TextUtils.isEmpty(response)) {
                if (mIvHead != null) FrescoExtKt.setControllerDefUrl(mIvHead, response);
            }
            mUserBiz.getAvatarCerfitcation(response);
        } else if (mUserBiz.UserAvatarCerfication.equals(type)) {
            HnUserHeadCerficationModel model = (HnUserHeadCerficationModel) obj;
            //允许值: 'C', 'Y', 'N'
            if (ivHeaderStatus == null) {
                return;
            }
            switch (model.getD().getCheck_flg()) {
                case "C":
                    ivHeaderStatus.setImageResource(R.drawable.icon_edit_change_header_checking);
                    FrescoExtKt.setControllerDefUrl(mIvHead, model.getD().getCertification_url());
                    break;
                default:
                    if (HnUserControl.getInstance().getUserInfo() != null) {
                        HnUserControl.getInstance().getUserInfo().setUser_avatar(model.getD().getCertification_url());
                    }
                    ivHeaderStatus.setImageResource(R.drawable.icon_edit_change_header);
                    break;
            }

        } else if (mUserBiz.UserInfoEditDetail.equals(type)) {
            mLoadLayout.setLoadViewState(HnLoadingLayout.Success, mLoadLayout);
            HnUserInfoEditModel model = (HnUserInfoEditModel) obj;
            mBean = model.getD();
            setMessage();
        } else if (mUserBiz.EditBirth.equals(type)) {
            if (HnUserControl.getInstance().getUserInfo() != null)
                HnUserControl.getInstance().getUserInfo().setUser_birth(response);
            mBean.setUser_birth(response);
            mTvBirth.setText(TextUtils.isEmpty(mBean.getUser_birth()) ? HnUiUtils.getString(R.string.choose_you_age) : (mBean.getUser_birth() + ""));
        } else if (mUserBiz.EditCity.equals(type)) {
            mBean.setUser_city(response);
            mTvCity.setText(TextUtils.isEmpty(mBean.getUser_city()) ? HnUiUtils.getString(R.string.choose_your_city) : mBean.getUser_city());
        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (HnEditBiz.EditName.equals(type)) {
            HnToastUtils.showToastShort(msg);
        }
        if (isFinishing() || mUserBiz == null) return;
        done();
        if (mUserBiz.UserInfoEditDetail.equals(type)) {
            mLoadLayout.setLoadViewState(HnLoadingLayout.Empty, mLoadLayout);
        } else if (mUserBiz.EditBirth.equals(type) || mUserBiz.EditCity.equals(type)) {
            setTipDialog(msg, HnTipDialog.Builder.ICON_TYPE_FAIL);
        } else {
            HnToastUtils.showToastShort(msg);
        }
    }

    private void setMessage() {
        if (isFinishing()) return;
        if (mBean == null) {
            mLoadLayout.setLoadViewState(HnLoadingLayout.Empty, mLoadLayout);
            return;
        }
//        FrescoExtKt.setControllerDefStatic(mIvHead, mBean.getUser_avatar());
        FrescoExtKt.setControllerDefUrl(mIvHead, mBean.getUser_avatar());
        mEtName.setText( HnColorfulNicknameUtil.buildNickname(mBean.getUser_nickname(), mBean.getUser_colorful_nickname()));
        if (TextUtils.isEmpty(mBean.getUser_intro())) {
            mTvSign.setText("");
        } else {
            mTvSign.setText(mBean.getUser_intro());
        }

        if (HnConstants.BOY.equals(mBean.getUser_gender())) {
            mTvSex.setText(R.string.boy);
        } else {
            mTvSex.setText(R.string.girl);
        }


        if (TextUtils.isEmpty(mBean.getUser_birth())) {
            mTvBirth.setText("");
        } else {
            mTvBirth.setText((mBean.getUser_birth()) + "");
        }

        if (TextUtils.isEmpty(mBean.getUser_city())) {
            mTvCity.setText("");
        } else {
            mTvCity.setText(mBean.getUser_city());
        }
        if (TextUtils.isEmpty(mBean.getUser_profession())) {
            mTvJob.setText("");
        } else {
            mTvJob.setText(mBean.getUser_profession());
        }

        if (mTvSoundType != null) {
            mTvSoundType.setText(HnUserControl.getInstance().getUserSoundType());
        }

        if (mUserBiz != null) {
            mUserBiz.getAvatarCerfitcation("");
        }

        updateAlbumData();

        updateVoiceInfo();
    }

    private void updateVoiceInfo() {
        if (mBean == null || mIvVoicePlay == null) {
            return;
        }
        if (TextUtils.isEmpty(mBean.getUser_voice_intro())) {
            tvVoiceHint.setHint("暂无声音签名，点击录制");
            llVoice.setVisibility(View.GONE);


        } else {
            tvVoiceHint.setHint("");
            llVoice.setVisibility(View.VISIBLE);

            FrescoExtKt.setControllerDefRes(ivVoiceWave, R.drawable.icon_white_wave_gif_big_1);
            mIvVoicePlay.setImageDrawable(ContextCompat.getDrawable(this, R.drawable.icon_skill_voice_play));
            mTvLong.setText(mBean.getUser_voice_intro_duration() + "''");
            mTvLong.setTextColor(ContextCompat.getColor(this, R.color.comm_text_color_white));
        }
    }

    @Override
    protected void onPause() {
        super.onPause();
        MediaManager.pause();
        HnLogUtils.logMediaPlayRelease(getClass().getSimpleName());
        MediaManager.release();
        isPlayVoice = false;

        if (isFinishing()) {
            if (mCameraDisposable != null && !mCameraDisposable.isDisposed()) {
                mCameraDisposable.dispose();
            }
            if (mAlbumDisposable != null && !mAlbumDisposable.isDisposed()) {
                mAlbumDisposable.dispose();
            }
        }
    }

    @Override
    protected void onStop() {
        super.onStop();
        HnLogUtils.logMediaPlayRelease(getClass().getSimpleName());
        MediaManager.release();
    }

    @Override
    protected void onDestroy() {
        OkGo.getInstance().cancelTag(this);
        super.onDestroy();

    }

    @OnClick({R.id.mIvHead, R.id.mRlHead, R.id.mTvSign, R.id.mEtName, R.id.mTvSoundType,
            R.id.mTvBirth, R.id.mTvJob, R.id.mTvCity})
    public void onViewClicked(View view) {
        switch (view.getId()) {
            case R.id.mTvSoundType:
                if (mBean != null) {
                    HnUserTimbreDialog
                            .newInstance(HnUserControl.getInstance().getUserSoundType())
                            .setOnSaveNameListener(name -> {
                                if (mTvSoundType != null) {
                                    mTvSoundType.setText(name);
                                }
                            })
                            .show(getSupportFragmentManager(), "");
                }
                break;
            case R.id.mEtName:
                if (!HnUserControl.getInstance().isHavePhone()) {
                    HnBindPhoneHintActivity.luncher(this, "请先绑定手机号哦~");
                    return;
                }
                if (mBean != null) {
                    HnUserEditNameDialog
                            .newInstance(mBean.getUser_nickname())
                            .setOnSaveNameListener(name -> {
                                if (mEtName != null) {
                                    mEtName.setText(name);
                                    if (mBean != null) {
                                        mBean.setUser_nickname(name);
                                    }
                                }
                            })
                            .show(getSupportFragmentManager(), "");
                }
                break;
            case R.id.mIvHead:
            case R.id.mRlHead:
                if (this.isFinishing()) return;
                if (!HnUserControl.getInstance().isHavePhone()) {
                    HnBindPhoneHintActivity.luncher(this, "请先绑定手机号哦~");
                    return;
                }
                showSelectDialog();
                break;
            case R.id.mTvSign:
                if (!HnUserControl.getInstance().isHavePhone()) {
                    HnBindPhoneHintActivity.luncher(this, "请先绑定手机号哦~");
                    return;
                }
                if (mBean != null) {
                    HnUserEditSignDialog
                            .newInstance(mBean.getUser_intro())
                            .setOnSaveNameListener(name -> {
                                if (mTvSign != null) {
                                    mTvSign.setText(name);
                                    if (mBean != null) {
                                        mBean.setUser_intro(name);
                                    }
                                }
                            })
                            .show(getSupportFragmentManager(), "");
                }
                break;
            case R.id.mTvBirth:
                showDateDialog();
                break;
            case R.id.mTvJob:
                if (mBean != null) {
                    HnUserEditJobDialog
                            .newInstance(mBean.getUser_profession())
                            .setOnSaveNameListener(name -> {
                                if (mTvJob != null) {
                                    mTvJob.setText(name);
                                    if (mBean != null) {
                                        mBean.setUser_profession(name);
                                    }
                                }
                            })
                            .show(getSupportFragmentManager(), "");
                }
//                HnEditInfoSelectActivity.luncher(this, HnEditInfoSelectActivity.MyJob, false, mBean.getUser_profession());
                break;
            case R.id.mTvCity:
                Province selectProvince = mAreaTask.getSelectProvince();
                City selectCity = mAreaTask.getSelectCity();
                if (selectProvince != null && selectCity != null) {
                    mAreaTask.showAddressDialog(selectProvince, selectCity, null, false, (provinceName, cityName, CountName) -> {
                        if (mUserBiz != null)
                            mUserBiz.editUserCity(cityName);
                    });
                } else {
                    mAreaTask.showAddressDialog(new Province(""), new City(""), null, false, new HnAddressPickerTask.onPickedListener() {
                        @Override
                        public void onPicked(String provinceName, String cityName, String CountName) {
                            if (mUserBiz != null)
                                mUserBiz.editUserCity(cityName);
                        }
                    });
                }
                break;

        }
    }

    private void showSelectDialog() {
//        HnSelectPhotoOrCameraDialog
//                .Companion
//                .getInstance(() -> {
//                    checkCameraPermission();
//                    return null;
//                }, () -> {
//                    checkAlbumPermission();
//                    return null;
//                })
//                .show(getSupportFragmentManager());
        // 先显示权限说明弹窗，然后再请求权限
        checkAlbumPermission();
    }


    private void checkAlbumPermission() {
        AndPermission.with(this)
                .runtime()
                .permission(Permission.READ_EXTERNAL_STORAGE)
                .rationale(new RuntimeRationale())
                .onGranted(new Action<List<String>>() {
                    @Override
                    public void onAction(List<String> data) {
                        if (isFinishing()) return;
                        TxPictureSelectControl.getInstance().selectPictureImage(HnEditMessageActivity.this, true, true, true, true,
                                new OnResultCallbackSingleListener() {
                                    @Override
                                    public void onResult(LocalMedia result) {
                                        if (result != null && !TextUtils.isEmpty(result.getCompressPath())) {
                                            String animatedImagePath = HnAnimatedImageUtils
                                                    .findAnimatedImagePath(HnEditMessageActivity.this, result);
                                            if (!TextUtils.isEmpty(animatedImagePath)) {
                                                if (HnSuperRichConfig.getInstance().isLastMonthSuperUser()
                                                        || mHasValidDynamicAvatarAccredit) {
                                                    if (result.getSize() > 5 * 1024 * 1024) {
                                                        HnToastUtils.showCenterToast("请选择小于5MB的图片");
                                                    } else {
                                                        FrescoExtKt.setControllerDefFile(mIvHead, animatedImagePath);
                                                        showDoing("", null);
                                                        mUserBiz.uploadHead(animatedImagePath, true);
                                                    }
                                                    return;
                                                }
                                                HnToastUtils.showCenterToast("暂未解锁动态头像权益");
                                                return;
                                            }
                                            FrescoExtKt.setControllerDefFile(mIvHead, result.getCompressPath());
                                            if (isFinishing() || mUserBiz == null) {
                                                return;
                                            }
                                            showDoing("", null);
                                            mUserBiz.uploadHead(result.getCompressPath(), false);

                                        }
                                    }

                                    @Override
                                    public void onCancel() {

                                    }
                                });
                    }
                })
                .onDenied(new Action<List<String>>() {
                    @Override
                    public void onAction(List<String> permissions) {
                        // 这些权限被用户总是拒绝。
                        if (isFinishing()) return;
                        HnCheckPermissionUtil.getInstance().showToSettingDialog(getApplicationContext(), String.format(HnUiUtils.getString(R.string.message_permission_always_failed),
                                TextUtils.join("\n", Permission.transformText(getApplicationContext(), permissions))));
                    }
                }).start();
    }

    private void checkCameraPermission() {
        AndPermission.with(this)
                .runtime()
                .permission(Permission.Group.CAMERA)
                .rationale(new RuntimeRationale())
                .onGranted(new Action<List<String>>() {
                    @Override
                    public void onAction(List<String> data) {
                        if (isFinishing()) return;
//                        HnSelectPhotoUitls.openCamera(HnEditMessageActivity.this);
                    }
                })
                .onDenied(new Action<List<String>>() {
                    @Override
                    public void onAction(List<String> permissions) {
                        // 这些权限被用户总是拒绝。
                        if (isFinishing()) return;
                        HnCheckPermissionUtil.getInstance().showToSettingDialog(getApplicationContext(), String.format(HnUiUtils.getString(R.string.message_permission_always_failed),
                                TextUtils.join("\n", Permission.transformText(getApplicationContext(), permissions))));
                    }
                }).start();
    }

    private void initRvAlbum() {
        if (isFinishing() || rvAlbum == null) return;
        rvAlbum.setLayoutManager(new HnLinearLayoutManager(this, GridLayoutManager.HORIZONTAL, false) {
            @Override
            public boolean canScrollVertically() {
                return false;
            }
        });
        rvAlbum.setHasFixedSize(true);
        mAlbumAdapter = new HnUserHomeAlbumAdapter();
        mAlbumAdapter.setOnItemClickListener(new OnItemClickListener() {
            @Override
            public void onItemClick(@NonNull BaseQuickAdapter<?, ?> adapter, @NonNull View view, int position) {
                if (isFinishing() || position < 0 || position >= mAlbumAdapter.getData().size())
                    return;
                if ("-1".equals(mAlbumAdapter.getData().get(position))) {
                    startActivityForResult(new Intent(HnEditMessageActivity.this, HnUploadMineAlbumActivity.class), 11001);
                } else {
                    HnCommunityLookMaxImageActivity.luncher(HnEditMessageActivity.this, mAlbumAdapter.getData(), position);
                }
            }
        });
        rvAlbum.setAdapter(mAlbumAdapter);
    }

    private void updateAlbumData() {
        if (rvAlbum == null || mBean == null) {
            return;
        }
        mAlbumAdapter.getData().clear();
        if (mBean.getImages() != null) {
            for (HnUserInfoEditModel.DBean.ImagesBean imageBean : mBean.getImages()) {
                mAlbumAdapter.addData(imageBean.getUser_image_url());
            }
        }
        mAlbumAdapter.addData(0, "-1");
    }
}
