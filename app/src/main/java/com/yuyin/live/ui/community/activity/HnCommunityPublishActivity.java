package com.yuyin.live.ui.community.activity;

import android.os.Bundle;

import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.KeyEvent;
import android.view.View;
import android.view.WindowManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;

import com.bumptech.glide.Glide;
import com.control.TxPictureSelectControl;
import com.coorchice.library.SuperTextView;

import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.base.adapter.OnItemClickListener;
import com.hn.library.config.HnUrl;
import com.hn.library.dialog.HnTipDialog;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.permission.HnCheckPermissionUtil;
import com.hn.library.recycler.FlowLayoutManager;
import com.hn.library.utils.HnDimenUtil;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.recycler.HnSpacesFlowDecoration;
import com.hn.library.utils.HnUiUtils;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.interfaces.OnResultCallbackListener;
import com.luck.picture.lib.interfaces.OnResultCallbackSingleListener;
import com.reslibrarytwo.event.EventBusBean;
import com.hn.library.base.adapter.BaseViewHolder;
import com.hn.library.base.adapter.CommRecyclerAdapter;
import com.hn.library.config.HnConstants;
import com.hn.library.picker.photo_picker.HnPhotoUtils;
import com.hn.library.utils.EncryptUtils;
import com.hn.library.utils.HnDateUtils;
import com.hn.library.utils.HnUtils;
import com.hn.library.dialog.CommDialog;
import com.hn.library.fresco.FrescoImageView;
import com.reslibrarytwo.model.HnDynamicsMoodModel;
import com.yanzhenjie.permission.runtime.Permission;
import com.yuyin.live.R;
import com.yuyin.live.ui.other.HnPlayBackQnActivity;
import com.yuyin.live.ui.web.HnWebActivity;
import com.yuyin.live.ui.web.HnWebFirstActivity;
import com.yuyin.live.biz.HnCommunityBiz;

import com.hn.library.control.HnUpLoadPhotoControl;
import com.hn.library.control.HnUploadListImageControl;
import com.hn.library.emoji.Emoji;
import com.hn.library.emoji.EmojiClickEvent;
import com.hn.library.emoji.EmojiDeleteEvent;
import com.hn.library.emoji.HnEmojiUtil;
import com.hn.library.utils.HnSystemUtils;
import com.yuyin.live.ui.community.dialog.HnCommunityMoodDialog;
import com.yuyin.live.ui.community.dialog.HnCommunityTipDialog;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;
import butterknife.OnClick;

/**
 * 发布动态
 */

public class HnCommunityPublishActivity extends BaseActivity implements BaseRequestStateListener {
    public final int CommunityWord = 0;
    public final int CommunityImage = 1;
    public final int CommunityVideo = 2;

    @BindView(R.id.mEtContent)
    EditText mEtContent;
    @BindView(R.id.mTvNum)
    TextView mTvNum;
    @BindView(R.id.mRecycler)
    RecyclerView mRecycler;
    @BindView(R.id.mIvImage)
    TextView mIvImage;
    @BindView(R.id.mIvVideo)
    TextView mIvVideo;
    @BindView(R.id.mTvMoodText)
    TextView mTvMoodText;
    @BindView(R.id.mIvEmoji)
    TextView mIvEmoji;

    @BindView(R.id.mMoodIcon)
    ImageView mMoodIcon;

    @BindView(R.id.mRlVideo)
    RelativeLayout mRlVideo;
    @BindView(R.id.mIvVideoImage)
    FrescoImageView mIvVideoImage;
    @BindView(R.id.mLlEmoji)
    LinearLayout mLlEmoji;
    @BindView(R.id.mScrollView)
    ScrollView mScrollView;
    @BindView(R.id.mTvSure)
    SuperTextView mTvSure;
    @BindView(R.id.mTvRule)
    TextView mTvRule;
    @BindView(R.id.mRecyclerTip)
    RecyclerView mRecyclerTip;


    private List<LocalMedia> mPathData = new ArrayList<>();
    private List<String> mUrlData = new ArrayList<>();
    private ArrayList<String> mTipData = new ArrayList<>();
    private String mVideoPath,mViderCover;

    private CommRecyclerAdapter mAdapter, mTipAdapter;

    private boolean isShowEmoj = false;

    private int mPublishType = CommunityWord;//0文字   1图片   2视频

    private HnCommunityBiz mCommunityBiz;

    private String mDefaultTag = "asdkflak";

    @Override
    public int getContentViewId() {
        return R.layout.bbs_activity_community_publish;
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {
        setColorStatue(R.color.main_color, true);
        setToolbarColor(R.color.main_color);
        setContentLayoutColor(R.color.main_color);

        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }
        mCommunityBiz = new HnCommunityBiz(this);
        mCommunityBiz.setBaseRequestStateListener(this);

        getWindow().setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_ADJUST_RESIZE);
        setSwipeBackEnable(false);
        setShowTitleBar(false);

        initAdapter();
        initListener();
        setPublishTypeState(true, true);

        setRule();
    }

    private void initListener() {
        mEtContent.setOnTouchListener((v, event) -> {
            closeEmojiAndKeybord();
            return false;
        });
        mScrollView.setOnTouchListener((view, motionEvent) -> {
            closeEmojiAndKeybord();
            return false;
        });
        mRecycler.setOnTouchListener((view, motionEvent) -> {
            closeEmojiAndKeybord();
            return false;
        });

        mEtContent.setOnKeyListener(new View.OnKeyListener() {
            @Override
            public boolean onKey(View v, int keyCode, KeyEvent event) {
                if (keyCode == KeyEvent.KEYCODE_DEL && event.getAction() != KeyEvent.ACTION_UP) {
                    String content = mEtContent.getText().toString();
                    int length = content.length();
                    if (length == 0) {
                        if (mMoodIcon.getVisibility() == View.GONE) return false;
                        mTvSure.setSolid(ContextCompat.getColor(HnCommunityPublishActivity.this, R.color.main_color_theme_tra_50));
                        currentMoodId = "";
                        mTvMoodText.setSelected(false);
                        mTvMoodText.setText("心情");
                        mMoodIcon.setVisibility(View.GONE);
                        mEtContent.setPadding(HnDimenUtil.dp2px(HnUiUtils.getContext(), 16), HnDimenUtil.dp2px(HnUiUtils.getContext(), 16),
                                HnDimenUtil.dp2px(HnUiUtils.getContext(), 16), HnDimenUtil.dp2px(HnUiUtils.getContext(), 16));
                    }
                }
                return false;
            }
        });

        mEtContent.addTextChangedListener(new TextWatcher() {
            CharSequence temp = null;
            int editStart = 0;
            int editEnd = 0;

            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                temp = s;
            }

            @Override
            public void afterTextChanged(Editable s) {
                editStart = mEtContent.getSelectionStart();
                editEnd = mEtContent.getSelectionEnd();
                if (temp != null && temp.length() <= 500)
                    mTvNum.setText(temp.length() + "/" + 500);
                if (temp != null && temp.length() > 500) {
                    s.delete(editStart - 1, editEnd);
                    int tempSelection = editStart;
                    mEtContent.setText(s);
                    mEtContent.setSelection(tempSelection);
                }
                if (!TextUtils.isEmpty(s) || !TextUtils.isEmpty(currentMoodId)) {
                    mTvSure.setSolid(ContextCompat.getColor(HnCommunityPublishActivity.this, R.color.main_color_theme));
                } else {
                    mTvSure.setSolid(ContextCompat.getColor(HnCommunityPublishActivity.this, R.color.main_color_theme_tra_50));
                }
            }
        });

    }

    private void closeEmojiAndKeybord() {
        isShowEmoj = false;
        if (mLlEmoji != null)
            mLlEmoji.setVisibility(View.GONE);
        if (mIvEmoji != null) {
            mIvEmoji.setCompoundDrawablesWithIntrinsicBounds(R.drawable.bbs_icon_publish_emoji, 0, 0, 0);
        }
        if (mEtContent != null) HnSystemUtils.hideSoftInput(mEtContent);
    }

    @Override
    public void getInitData() {

    }

    private void setPublishTypeState(boolean image, boolean video) {
        if (isFinishing() || mIvImage == null || mIvVideo == null) return;
        mIvImage.setSelected(image);
        mIvVideo.setSelected(video);

        mIvImage.setEnabled(image);
        mIvVideo.setEnabled(video);
    }

    private void initAdapter() {

        mAdapter = new CommRecyclerAdapter() {
            @Override
            protected void onBindView(BaseViewHolder holder, final int position) {
                if (position >= mPathData.size()) return;
                LocalMedia media = mPathData.get(position);
                FrescoExtKt.setControllerDefFile(holder.getView(R.id.mIvImage), media.getCompressPath());
                holder.getView(R.id.mIvImage).setOnClickListener(v -> closeEmojiAndKeybord());

                holder.getView(R.id.mIvDelete).setOnClickListener(v -> {
                    if (position >= mPathData.size()) return;
                    mPathData.remove(position);
                    mAdapter.notifyDataSetChanged();
                    if (mPathData.size() < 1) {
                        mRecycler.setVisibility(View.GONE);
                        setPublishTypeState(true, true);
                        mPublishType = CommunityWord;
                    } else {
                        setPublishTypeState(true, false);
                    }
                });
            }

            @Override
            protected int getLayoutID(int position) {
                return R.layout.bbs_adapter_community_publish;
            }

            @Override
            public int getItemCount() {
                return mPathData.size();
            }
        };

        mRecycler.setLayoutManager(new GridLayoutManager(this, 3));
        mRecycler.setHasFixedSize(true);
        mRecycler.setAdapter(mAdapter);


        if (!TextUtils.isEmpty(getIntent().getStringExtra("tagName"))) {
            mTipData.add(getIntent().getStringExtra("tagName"));
        }

        if (mTipData.size() <= 0) {
            mTipData.add(mDefaultTag);
        }
        mTipAdapter = new CommRecyclerAdapter() {
            @Override
            protected void onBindView(BaseViewHolder holder, int position) {
                if (position >= mTipData.size()) return;
                TextView mTvSelectTip = holder.getView(R.id.mTvSelectTip);
                if (mDefaultTag.equals(mTipData.get(position))) {
                    mTvSelectTip.setText("添加话题");
                } else {
                    mTvSelectTip.setText(mTipData.get(position));
                }

                mTvSelectTip.setCompoundDrawablesWithIntrinsicBounds(R.drawable.icon_cummunity_tag, 0, 0, 0);
                mTvSelectTip.setSelected(true);
                if (!mDefaultTag.equals(mTipData.get(position))) {
                    holder.getView(R.id.mIvSelectTipClose).setVisibility(View.VISIBLE);
                } else {
                    holder.getView(R.id.mIvSelectTipClose).setVisibility(View.GONE);
                }
                holder.getView(R.id.mIvSelectTipClose).setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        mTipData.remove(position);
                        if (mTipData.size() < 3) {
                            mTipData.add(mDefaultTag);
                        }
                        mTipAdapter.notifyDataSetChanged();
                    }
                });
            }

            @Override
            protected int getLayoutID(int position) {
                return R.layout.adapter_community_publish_tip;
            }

            @Override
            public int getItemCount() {
                return mTipData.size();
            }
        };
        mTipAdapter.setOnItemClickListener(new OnItemClickListener() {
            @Override
            public void onItemClick(int position) {
                addTag();
            }
        });
        mRecyclerTip.addItemDecoration(new HnSpacesFlowDecoration(HnDimenUtil.dp2px(this, 12), HnDimenUtil.dp2px(this, 16)));
        mRecyclerTip.setHasFixedSize(true);
        mRecyclerTip.setLayoutManager(new FlowLayoutManager());
        mRecyclerTip.setAdapter(mTipAdapter);
    }

    private void addTag() {
        closeEmojiAndKeybord();
        for (int i = 0; i < mTipData.size(); i++) {
            if (mDefaultTag.equals(mTipData.get(i))) {
                mTipData.remove(i);
                break;
            }
        }
        HnCommunityTipDialog.getInstance(mTipData)
                .setOnSuccessClickListener(new HnCommunityTipDialog.OnSuccessClickListener() {
                    @Override
                    public void sureClick(List<String> data) {
                        if (data == null) {
                            if (mTipData.size() <= 0) {
                                mTipData.add(mDefaultTag);
                            }
                            mTipAdapter.notifyDataSetChanged();
                            return;
                        }
                        mTipData.clear();
                        if (data.size() > 0) {
                            mTipData.addAll(data);
                        } else {
                            mTipData.add(mDefaultTag);
                        }
                        mTipAdapter.notifyDataSetChanged();
                    }
                }).show(getSupportFragmentManager(), "communityTip");
    }

    private int currentPos = 0;
    private String currentMoodId;

    @OnClick({R.id.mTvCancel, R.id.mTvSure, R.id.mIvImage, R.id.mIvVideo, R.id.mIvEmoji, R.id.mRlVideo, R.id.mLlMood,
            R.id.mIvVideoDelete})
    public void onViewClicked(View view) {
        switch (view.getId()) {
            case R.id.mRlVideo:
                if (TextUtils.isEmpty(mVideoPath)) return;
                closeEmojiAndKeybord();
                HnPlayBackQnActivity.luncher(this, mVideoPath, "");
                break;
            case R.id.mLlMood:
                HnCommunityMoodDialog.newInstance(currentPos).setOnItemClickListener(new HnCommunityMoodDialog.OnItemClickListener() {
                    @Override
                    public void itemClick(HnDynamicsMoodModel.DBean.ListBean currentBean, int pos) {
                        if (pos != -1) {
                            currentPos = pos;
                            currentMoodId = currentBean.getMood_id();
                            mTvMoodText.setText(currentBean.getMood_word());
                            mTvMoodText.setSelected(true);
                            mTvSure.setSolid(ContextCompat.getColor(HnCommunityPublishActivity.this, R.color.main_color_theme));

                            FrescoExtKt.setGlideUrl(mMoodIcon, currentBean.getMood_icon());
                            mMoodIcon.setVisibility(View.VISIBLE);
                            mEtContent.setPadding(HnDimenUtil.dp2px(HnUiUtils.getContext(), 52), HnDimenUtil.dp2px(HnUiUtils.getContext(), 16),
                                    HnDimenUtil.dp2px(HnUiUtils.getContext(), 16), HnDimenUtil.dp2px(HnUiUtils.getContext(), 16));
                        } else {
                            currentPos = 0;
                            currentMoodId = "";
                            mTvMoodText.setText("心情");
                            mTvMoodText.setSelected(false);
                            mMoodIcon.setVisibility(View.GONE);
                            if (!TextUtils.isEmpty(mEtContent.getText().toString())) {
                                mTvSure.setSolid(ContextCompat.getColor(HnCommunityPublishActivity.this, R.color.main_color_theme));
                            } else {
                                mTvSure.setSolid(ContextCompat.getColor(HnCommunityPublishActivity.this, R.color.main_color_theme_tra_50));
                            }
                            mEtContent.setPadding(HnDimenUtil.dp2px(HnUiUtils.getContext(), 16), HnDimenUtil.dp2px(HnUiUtils.getContext(), 16),
                                    HnDimenUtil.dp2px(HnUiUtils.getContext(), 16), HnDimenUtil.dp2px(HnUiUtils.getContext(), 16));
                        }
                    }
                }).show(this.getSupportFragmentManager(), "communityMood");
                break;
            case R.id.mIvVideoDelete:

                mVideoPath = null;
                mPublishType = CommunityWord;
                mRlVideo.setVisibility(View.GONE);
                setPublishTypeState(true, true);
                break;
            case R.id.mTvCancel:
                finishDialog();
                break;
            case R.id.mTvSure:
                publishCommunity();
                break;

            case R.id.mIvImage:
                closeEmojiAndKeybord();
                if (mPathData.size() < 9)
                    checkStoragePermission("image");
                else
                    HnToastUtils.showCenterToast("最多只能选9张哦~");

                break;
            case R.id.mIvVideo:
                closeEmojiAndKeybord();
                checkStoragePermission("video");

                break;
            case R.id.mIvEmoji:
                if (isShowEmoj) {
                    isShowEmoj = false;
                    mIvEmoji.setCompoundDrawablesWithIntrinsicBounds(R.drawable.bbs_icon_publish_emoji, 0, 0, 0);
                    if (mLlEmoji.getVisibility() == View.VISIBLE) {
                        if (HnSystemUtils.isKeyBoardShow(this)) {
                            mEtContent.postDelayed(() -> {
                                if (mLlEmoji != null)
                                    mLlEmoji.setVisibility(View.GONE);
                                HnSystemUtils.showKeyBoard(HnCommunityPublishActivity.this, mEtContent);
                            }, 0L);
                        } else {
                            mLlEmoji.setVisibility(View.GONE);
                        }
                    }
                    HnSystemUtils.showKeyBoard(mEtContent);
                } else {
                    isShowEmoj = true;
                    mIvEmoji.setCompoundDrawablesWithIntrinsicBounds(R.drawable.bbs_icon_publish_keyb, 0, 0, 0);
                    HnSystemUtils.hideSoftInput(mEtContent);
                    mEtContent.postDelayed(() -> {
                        if (mLlEmoji != null)
                            mLlEmoji.setVisibility(View.VISIBLE);
                    }, 120L);
                    getWindow().setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_STATE_ALWAYS_HIDDEN);
                }
                break;
        }
    }

    @Override
    protected void onPause() {
        super.onPause();
        Glide.with(this).pauseRequests();
    }

    @Override
    protected void onResume() {
        super.onResume();
        Glide.with(this).resumeRequests();
    }

    /**
     * 发布
     */
    private void publishCommunity() {
        if (TextUtils.isEmpty(mEtContent.getText().toString()) || TextUtils.isEmpty(mEtContent.getText().toString().trim())) {
            if (TextUtils.isEmpty(currentMoodId)) {
                HnToastUtils.showCenterToast("请分享这一刻的想法");
                return;
            }
        }
        if (mPublishType == CommunityVideo) {

            uploadVideo();
        } else if (mPublishType == CommunityImage) {
            mUrlData.clear();
            for (int i = 0; i < mPathData.size(); i++) {
                mUrlData.add(( mPathData.get(i)).getCompressPath());

            }
            showDoing("正在上传，请稍后", null);
            HnUploadListImageControl.putImgs(mUrlData, new HnUploadListImageControl.UploadCallback() {
                @Override
                public void onSuccess(List<String> picUrls) {
                    if (isFinishing() || mCommunityBiz == null) return;
                    if (picUrls == null || picUrls.size() < 1) {
                        done();
                        HnToastUtils.showCenterToast("上传失败，请重试");
                        return;
                    }
                    mCommunityBiz.setCommunityPublish(currentMoodId, mEtContent.getText().toString().trim(), "image",
                            TextUtils.join(",", picUrls), null, "未知", mTipData);
                }

                @Override
                public void onError(String msg) {
                    if (isFinishing()) return;
                    done();
                    HnToastUtils.showCenterToast("上传失败：" + msg);
                }
            });
        } else {
            showDoing("正在上传，请稍后", null);
            mCommunityBiz.setCommunityPublish(currentMoodId, mEtContent.getText().toString().trim(), "word",
                    null, null, "未知", mTipData);
        }
    }

    private void uploadVideo() {
        if(TextUtils.isEmpty(mViderCover)){
            String fileName = HnDateUtils.getCurrentDate("yyyyMMdd").toUpperCase() + EncryptUtils.encryptMD5ToString(HnUtils.createRandom(false, 5)) + ".png";
            File outFileImage = HnPhotoUtils.bitmapToFile(HnPhotoUtils.getVideoBg(mVideoPath), fileName);
            if (outFileImage == null || !outFileImage.exists()) {
                HnToastUtils.showToastShort("文件获取失败");
                return;
            }
            mViderCover=outFileImage.getAbsolutePath();
        }

        HnUpLoadPhotoControl.getTenSign(mViderCover, HnUpLoadPhotoControl.UploadImage);
        showDoing("正在上传，请稍后", null);
        HnUpLoadPhotoControl.setUpStutaListener(new HnUpLoadPhotoControl.UpStutaListener() {
            @Override
            public void uploadSuccess(String key, Object token, int type) {
                if (isFinishing() || mCommunityBiz == null) return;
                if (HnUpLoadPhotoControl.UploadImage == type) {
                    if (key != null) {
                        mUrlData.clear();
                        mUrlData.add(key);
                    }
                    HnUpLoadPhotoControl.getTenSign(mVideoPath, HnUpLoadPhotoControl.UploadVideo);
                } else {
                    HnUpLoadPhotoControl.removeUpListener();
                    if (mCommunityBiz != null) {
                        mCommunityBiz.setCommunityPublish(currentMoodId, mEtContent.getText().toString().trim(), "video",
                                mUrlData.get(0), key, "未知", mTipData);
                    }
                }
            }

            @Override
            public void uploadProgress(int progress) {

            }

            @Override
            public void uploadError(int code, String msg) {
                if (isFinishing()) return;
                HnUpLoadPhotoControl.removeUpListener();
                done();
            }
        });
    }




    private void finishDialog() {
        CommDialog.newInstance(this).setClickListen(new CommDialog.TwoSelDialog() {
            @Override
            public void leftClick() {

            }

            @Override
            public void rightClick() {
                finish();
            }
        }).setContent("是否放弃发布动态").setCanceledOnOutside(true).
                setRightText("确定放弃").show();
    }


    @Override
    public void onBackPressed() {
        finishDialog();

    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        EventBus.getDefault().unregister(this);
    }


    private void checkStoragePermission(final String type) {
        if (isFinishing()) return;
        HnCheckPermissionUtil.getInstance().setOnCheckPermissionListener(new HnCheckPermissionUtil.OnCheckPermissionListener() {
            @Override
            public void onGranted() {
                if (isFinishing()) return;
                if ("video".equals(type)) {

                    TxPictureSelectControl.getInstance().selectPictureVideo(HnCommunityPublishActivity.this, false,
                            new OnResultCallbackSingleListener() {

                                @Override
                                public void onResult(LocalMedia result) {
                                    if (result.getDuration() < 5 * 1000) {
                                        HnToastUtils.showCenterToast( "请选择大于5秒的视频");                                        return;
                                    }
                                    if (result.getDuration() >= (60 * 1000)) {
                                        HnToastUtils.showCenterToast( "请选择小于60秒的视频");
                                        return;
                                    }

                                    mVideoPath = result.getSandboxPath();
                                    mViderCover = result.getVideoThumbnailPath();
                                    if (!TextUtils.isEmpty(mVideoPath)) {
                                        mPublishType = CommunityVideo;
                                        FrescoExtKt.setControllerDefFile(mIvVideoImage,mViderCover);
//                                        Glide.with(HnCommunityPublishActivity.this).load(Uri.fromFile(new File(mVideoPath))).dontAnimate()
//                                                .placeholder(R.drawable.icon_def_place_one).into(mIvVideoImage);

                                        if (mRlVideo != null && mRlVideo.getVisibility() != View.VISIBLE)
                                            mRlVideo.setVisibility(View.VISIBLE);
                                        if (mRecycler != null) mRecycler.setVisibility(View.GONE);
                                        setPublishTypeState(false, true);
                                    }



                                }

                                @Override
                                public void onCancel() {

                                }
                            });
                } else {

                    TxPictureSelectControl.getInstance().selectPictureImage(HnCommunityPublishActivity.this, 9 - mPathData.size(), false,
                            true, true, true, null, new OnResultCallbackListener() {
                                @Override
                                public void onResult(ArrayList result) {

                                    if (result != null && result.size() > 0) {
                                        mPublishType = CommunityImage;
                                        setPublishTypeState(true, false);
                                        mPathData.addAll(result);
                                        if (mRecycler != null && mRecycler.getVisibility() != View.VISIBLE)
                                            mRecycler.setVisibility(View.VISIBLE);
                                        if (mRlVideo != null) mRlVideo.setVisibility(View.GONE);
                                        if (mAdapter != null) mAdapter.notifyDataSetChanged();

                                    }
                                }

                                @Override
                                public void onCancel() {

                                }
                            });
                }
            }

            @Override
            public void onDenied(String message) {

            }

            @Override
            public void rationale(boolean go) {

            }
        }).checkPermission(this, Permission.Group.STORAGE);
    }

    @Override
    public void requesting() {
        showDoing("", null);
    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (isFinishing() || mCommunityBiz == null) return;
        done();
        if (mCommunityBiz.Commnunity_Publish.equals(type)) {
            done();
            EventBus.getDefault().post(new EventBusBean(0, HnConstants.EventBus.Community_Punlish_Success, null));
            setTipDialog("动态审核中", HnTipDialog.Builder.ICON_TYPE_SUCCESS, () -> {
                if (isFinishing()) return;
                finish();
            });


        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (isFinishing() || mCommunityBiz == null) return;
        done();
        if (mCommunityBiz.Commnunity_Publish.equals(type)) {
            done();
            HnToastUtils.showCenterToast(msg);
        }
    }


    @Subscribe(threadMode = ThreadMode.MAIN)
    public void emojiDelete(EmojiDeleteEvent deleteEvent) {
        String text = mEtContent.getText().toString();
        if (text.isEmpty()) {
            return;
        }
        if ("]".equals(text.substring(text.length() - 1, text.length()))) {
            int index = text.lastIndexOf("[");
            if (index == -1) {
                int action = KeyEvent.ACTION_DOWN;
                int code = KeyEvent.KEYCODE_DEL;
                KeyEvent event = new KeyEvent(action, code);
                mEtContent.onKeyDown(KeyEvent.KEYCODE_DEL, event);
                displayTextView();
                return;
            }
            mEtContent.getText().delete(index, text.length());
            displayTextView();
            return;
        }
        int action = KeyEvent.ACTION_DOWN;
        int code = KeyEvent.KEYCODE_DEL;
        KeyEvent event = new KeyEvent(action, code);
        mEtContent.onKeyDown(KeyEvent.KEYCODE_DEL, event);
        displayTextView();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void emojiClick(EmojiClickEvent event) {

        Emoji emoji = event.getEmoji();
        if (emoji != null) {
            int index = mEtContent.getSelectionEnd();
            Editable editable = mEtContent.getEditableText();
            editable.append(emoji.getContent());

        }
        displayTextView();
    }

    private void displayTextView() {
        try {
            HnEmojiUtil.handlerEmojiText(mEtContent, mEtContent.getText().toString(), this);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void setRule() {
      /*  String content="为营造和谐友爱的社区环境，请遵守 "
                + "<u><font color=\"#F996FF\" ><b>"
                + "社区规则"
                +"</b></font></u>"
                +" 违者将根据情节严重程度进行处罚";
        mTvRule.setText(Html.fromHtml(content));*/

        String content = "为营造和谐友爱的社区环境，请遵守 社区规则 违者将根据情节严重程度进行处罚";
        SpannableStringBuilder builder = new SpannableStringBuilder(content);
        int i = content.indexOf("社区规则");//截取文字开始的下标
        builder.setSpan(new ClickableSpan() {
            @Override
            public void onClick(View widget) {
                //点击后的操作
                HnWebFirstActivity.luncher(HnCommunityPublishActivity.this, "社区规则", HnUrl.USER_APP_POSTS, HnWebActivity.Rule);
            }

            @Override
            public void updateDrawState(TextPaint ds) {
                super.updateDrawState(ds);
                ds.setColor(getResources().getColor(R.color.main_color_theme));       //设置文字颜色
                ds.setUnderlineText(true);      //设置下划线//根据需要添加
                ds.setAntiAlias(true);
            }
        }, i, i + 4, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
        mTvRule.setHighlightColor(getResources().getColor(R.color.main_color_theme)); //设置点击后的颜色为透明，否则会一直出现高亮
        mTvRule.setText(builder);
        mTvRule.setMovementMethod(LinkMovementMethod.getInstance());

    }

}
