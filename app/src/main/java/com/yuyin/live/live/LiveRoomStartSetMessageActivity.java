package com.yuyin.live.live;

import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.control.TxPictureSelectControl;
import com.coorchice.library.SuperTextView;
import com.google.gson.Gson;
import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.base.adapter.BaseViewHolder;
import com.hn.library.base.adapter.CommRecyclerAdapter;
import com.hn.library.config.HnConstants;
import com.hn.library.config.HnUrl;
import com.hn.library.config.NetConstant;
import com.hn.library.control.HnUpLoadPhotoControl;
import com.hn.library.control.HnUserControl;
import com.hn.library.dialog.CommDialog;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.manager.HnAppManager;
import com.hn.library.okgocallback.JsonCallback;
import com.hn.library.permission.HnCheckPermissionUtil;
import com.hn.library.recycler.HnLinearLayoutManager;
import com.hn.library.utils.HnPrefUtils;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.fresco.FrescoImageView;
import com.hn.library.view.roundbutton.RoundButton;
import com.hn.library.writelog.HnWriteLogSDCard;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.interfaces.OnResultCallbackSingleListener;
import com.lzy.okgo.OkGo;
import com.orhanobut.hawk.Hawk;
import com.reslibrarytwo.bean.HnMediaFileInfo;
import com.reslibrarytwo.bean.HnRoomFloatBean;
import com.reslibrarytwo.event.EventBusBean;
import com.reslibrarytwo.model.BaseResponseModel;
import com.reslibrarytwo.model.HnBannerModel;
import com.yanzhenjie.permission.runtime.Permission;
import com.yuyin.live.R;
import com.yuyin.live.ui.web.HnWebActivity;
import com.yuyin.live.ui.setting.activity.HnRealNameActivity;
import com.yuyin.live.ui.setting.activity.HnRealNameStateActivity;

import com.yuyin.live.live.dialog.HnRealNameHintDialog;
import com.yuyin.live.floatingview.FloatingView;
import com.yuyin.live.ui.gift.biganim.TxGiftSVGACacheControl;
import com.yuyin.live.live.bean.HnLiveRoomSetModel;
import com.yuyin.live.live.bean.HnLiveRoomStartModel;
import com.yuyin.live.live.biz.HnLiveBiz;
import com.yuyin.live.live.dialog.HnLiveRoomSetDatePickDialog;
import com.yuyin.live.live.dialog.HnLiveRoomSetTopicDialog;
import com.yuyin.live.ui.music.dialog.HnMusicChooseFromMyDialog;
import com.yuyin.live.room.TtRoomConstans;
import com.yuyin.live.room.activity.HnRoomActivity;
import com.yuyin.live.room.activity.HnRoomEnterActivity;
import com.yuyin.live.room.activity.HnRoomMessageActivity;
import com.yuyin.live.room.activity.HnRoomMessageOperationActivity;
import com.yuyin.live.room.music.HnRoomAddMusicActivity;
import com.yuyin.live.room.music.HnRoomMusicActivity;
import com.yuyin.live.room.music.util.ZegoMusicPlayer;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;
import butterknife.OnClick;

/**
 * 个人直播间设置
 */
public class LiveRoomStartSetMessageActivity extends BaseActivity implements BaseRequestStateListener {

    @BindView(R.id.mLoading)
    HnLoadingLayout mLoading;
    @BindView(R.id.mIvImg)
    FrescoImageView mIvImg;
    @BindView(R.id.mImageStateBg)
    SuperTextView mImageStateBg;
    @BindView(R.id.mTvImageState)
    SuperTextView mTvImageState;
    @BindView(R.id.mEtName)
    EditText mEtName;
    @BindView(R.id.mTvTip)
    TextView mTvTip;
    @BindView(R.id.mRecyclerTip)
    RecyclerView mRecyclerTip;
    @BindView(R.id.rlRoomSetTopic)
    RelativeLayout rlRoomSetTopic;
    @BindView(R.id.rlRoomSetMusic)
    RelativeLayout rlRoomSetMusic;
    @BindView(R.id.mRecyclerBg)
    RecyclerView mRecyclerBg;
    @BindView(R.id.tvTopicReview)
    TextView tvTopicReview;
    @BindView(R.id.llRoomSetRoot)
    RelativeLayout llRoomSetRoot;
    @BindView(R.id.mLiveRoomSetToolbar)
    RelativeLayout mLiveRoomSetToolbar;
    @BindView(R.id.tvAuthHost)
    TextView tvAuthHost;
    @BindView(R.id.tvMusic)
    TextView tvMusic;
    @BindView(R.id.tvStartLive)
    TextView tvStartLive;
    @BindView(R.id.ivBg)
    ImageView ivBg;


    private String mRoomId;

    private HnLiveBiz mRoomBiz;
    private HnLiveRoomSetModel.DBean mRoomBean;
    private CommRecyclerAdapter mBgAdapter, mTipAdapter;
    private List<HnLiveRoomSetModel.DBean.RoomBackgroundListBean> mRoomBgData = new ArrayList<>();
    private List<HnLiveRoomSetModel.DBean.LiveCategoryBean> mRoomTipData = new ArrayList<>();
    private int mRoomBgItem = 0;
    private String mRoomTipItem = TtRoomConstans.ROOM_CATE_NORMAL;
    private String selectRoomTipItem = "";

    private String roomCover = "";//房间封面

    private List<String> mRandomTitles = new ArrayList<>();

    private ZegoMusicPlayer mMusicManager;

    public static void luncher(BaseActivity activity, String roomId) {
        luncher(activity, roomId, false);
    }

    public static void luncher(BaseActivity activity, String roomId, boolean inTheRoom) {
        if(!HnUserControl.getInstance().isCertificationPass()){
            if ("R".equals(HnUserControl.getInstance().getCertificationState()) ||
                    "C".equals(HnUserControl.getInstance().getCertificationState())) {
                HnRealNameStateActivity.luncher(activity);
            } else {
                HnRealNameHintDialog
                        .newInstance()
                        .setOnRealAuthListener(new HnRealNameHintDialog.OnRealAuthListener() {
                            @Override
                            public void toAuth() {
                                HnRealNameActivity.luncher(activity,false);
                            }
                        })
                        .show(activity.getSupportFragmentManager(),"");
            }
            return;
        }

        activity.startActivity(new Intent(activity, LiveRoomStartSetMessageActivity.class)
                .putExtra("roomId", roomId)
                .putExtra("inTheRoom", inTheRoom));
    }

    @Override
    public int getContentViewId() {
        return R.layout.activity_live_room_set;
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {
        if (EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }
        setImmersionStatue();
        setShowTitleBar(false);
        initConst();
        initRoomTipData();
        initAdapter();
    }

    /**
     * 获取状态栏高度
     */
    public int getStatusBarHeight() {
        Resources resources = getResources();
        int resourceId = resources.getIdentifier("status_bar_height", "dimen", "android");
        return resources.getDimensionPixelSize(resourceId);
    }


    private void initRoomTipData() {
        mRoomTipData.clear();
    }

    private void initConst() {
        mRoomId = getIntent().getStringExtra("roomId");
        mRoomBiz = new HnLiveBiz(this);
        mRoomBiz.setListener(this);

        mLoading.setEmptyText(HnUiUtils.getString(R.string.now_no_room_set_wait_try));
        setLoadViewState(HnLoadingLayout.Loading, mLoading);

        mEtName.setFocusable(true);
        mEtName.setFocusableInTouchMode(true);

        mTvTip.bringToFront();

        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) mLiveRoomSetToolbar.getLayoutParams();
        layoutParams.topMargin = getStatusBarHeight();
        mLiveRoomSetToolbar.setLayoutParams(layoutParams);

        if (HnUserControl.getInstance().isAnchor()) {
            //可进入或创建直播间
            tvAuthHost.setVisibility(View.GONE);
        } else {
            //进入认证页面
            tvAuthHost.setVisibility(View.GONE);
        }


        mMusicManager = ZegoMusicPlayer.getInstance();
        mMusicManager.initData();

        if (mMusicManager == null) return;
        if (mMusicManager.getPlayList().size() <= 0) return;
        for (HnMediaFileInfo info : mMusicManager.getPlayList()) {
            if (info == null) continue;
            if (info.isSelected()) {
                tvMusic.setText(info.getFileName());
                break;
            }
        }
    }

    private boolean isRequest = false;

    @Override
    public void getInitData() {
        String s = HnPrefUtils.getString(HnConstants.Setting.CACHE_LIVE_ROOM_START, "");
        if (TextUtils.isEmpty(s)){
            //没数据
            isRequest = true;
        }else {
            //有数据
            HnLiveRoomSetModel fromJson = new Gson().fromJson(s, HnLiveRoomSetModel.class);
            if (fromJson != null && fromJson.getD() != null){
                isRequest = false;
                mRoomBean = fromJson.getD();
                tvStartLive.setVisibility(View.VISIBLE);
                setLoadViewState(HnLoadingLayout.Success, mLoading);
                setMessage();
            }else {
                isRequest = true;
            }
        }
        mRoomBiz.getRoomSetMessage(mRoomId, HnLiveBiz.LIVE_ROOM_SET_LIVE);
    }


    private void initAdapter() {
        mRecyclerBg.setLayoutManager(new HnLinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));
        mRecyclerBg.setNestedScrollingEnabled(false);
        mBgAdapter = new CommRecyclerAdapter() {
            @Override
            protected void onBindView(BaseViewHolder holder, int position) {
                if (position >= mRoomBgData.size()) return;
                FrescoExtKt.setControllerDefUrl(holder.getView(R.id.mIvImg), mRoomBgData.get(position).getRoom_background_url());
                holder.setTextViewText(R.id.mTvName, mRoomBgData.get(position).getRoom_background_name());
                RelativeLayout mRlClick = holder.getView(R.id.mRlClick);
                if ("Y".equals(mRoomBgData.get(position).getSelected())) {
                    mRlClick.setBackgroundResource(R.drawable.shape_white_6);
                    loadRootBg(mRoomBgData.get(position).getRoom_background_url());
                } else {
                    mRlClick.setBackgroundResource(R.drawable.shape_transparent_6);
                }
                mRlClick.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        for (int i = 0;i < mRoomBgData.size();i++){
                            if (position == i){
                                mRoomBgData.get(i).setSelected("Y");
                            }else {
                                mRoomBgData.get(i).setSelected("N");
                            }
                        }
                        notifyDataSetChanged();
                        //点击的时候缓存
                        loadRootBg(mRoomBgData.get(position).getRoom_background_url());
                        try{
                            mRecyclerBg.scrollToPosition(position);
                        }catch (Exception e){
                            e.printStackTrace();
                        }
                    }
                });
            }

            @Override
            protected int getLayoutID(int position) {
                return R.layout.adapter_set_room_live_message_bg;
            }

            @Override
            public int getItemCount() {
                return mRoomBgData.size();
            }
        };
        mRecyclerBg.setAdapter(mBgAdapter);

        mRecyclerTip.setLayoutManager(new HnLinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));
        mRecyclerTip.setNestedScrollingEnabled(false);
        mTipAdapter = new CommRecyclerAdapter() {
            @Override
            protected void onBindView(BaseViewHolder holder, int position) {
                if (position >= mRoomTipData.size()) return;
                RoundButton mTvTip = holder.getView(R.id.mTvTip);
                mTvTip.setText(mRoomTipData.get(position).getCategory_name());
                if (mRoomTipData.get(position).isCheck()) {
                    mTvTip.setBackground(ContextCompat.getDrawable(LiveRoomStartSetMessageActivity.this, R.drawable.live_room_set_tab_select_bg));
                } else {
                    mTvTip.setBackground(ContextCompat.getDrawable(LiveRoomStartSetMessageActivity.this, R.drawable.live_set_message_tab_bg));
                }
                holder.getView(R.id.mTvTip).setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        selectRoomTipItem = mRoomTipData.get(position).getCategory_id();
                        for (int i = 0; i < mRoomTipData.size(); i++) {
                            mRoomTipData.get(i).setCheck(position == i);
                        }
                        notifyDataSetChanged();
                        if (mRandomTitles.size() > 0) {
                            mRandomTitles.clear();
                        }
                        mRandomTitles.addAll(mRoomTipData.get(position).getCategory_title_list());
//                        mEtName.setText(getRandomTitle());
                    }
                });
            }

            @Override
            protected int getLayoutID(int position) {
                return R.layout.adapter_set_live_room_message_tip;
            }

            @Override
            public int getItemCount() {
                return mRoomTipData.size();
            }
        };
        mRecyclerTip.setAdapter(mTipAdapter);
    }

    private synchronized void loadRootBg(String room_background_url) {
        if (llRoomSetRoot == null) return;
        String needDownloadBigGift = TxGiftSVGACacheControl.getInstance().isNeedDownloadBigGift(room_background_url, room_background_url);
        if (!TextUtils.isEmpty(needDownloadBigGift)){
            HnWriteLogSDCard.writeLog("个播房缓存","svga文件本地：设置页面大背景");
            FrescoExtKt.setGlideFileSelf(ivBg,needDownloadBigGift);
        }else {
            HnWriteLogSDCard.writeLog("个播房缓存","svga文件网络：设置页面大背景");
            FrescoExtKt.setGlideUrlSelf(ivBg,room_background_url);
        }

    }

    @OnClick({R.id.mRoomSetBack, R.id.mIvImg, R.id.rlRoomSetTopic, R.id.rlRoomSetMusic, R.id.mTvTip, R.id.tvAdvance,
            R.id.tvStartLive, R.id.tvAuthHost})
    public void onViewClicked(View view) {
        if (!showCanClickTouch()) return;
        switch (view.getId()) {
            case R.id.mRoomSetBack:
                finish();
                break;
            case R.id.mIvImg:
                checkPermission();
                break;
            case R.id.rlRoomSetTopic:
                showTopicDialog();
                break;
            case R.id.rlRoomSetMusic:
                showMusicChooseDialog();
                break;
            case R.id.mTvTip:
                if (mRandomTitles.size() > 0) {
                    mEtName.setText(getRandomTitle());
                }
                break;
            case R.id.tvAdvance:
                showDatePickDialog();
                break;
            case R.id.tvStartLive:
                if (HnPrefUtils.getBoolean(HnConstants.Setting.IS_IN_CALL_VOICE, false)) {
                    HnToastUtils.showCenterToast("当前正在通话中，结束通话再来吧");
                    return;
                }

                String name = mEtName.getText().toString();
                if (TextUtils.isEmpty(name)) {
                    HnToastUtils.showCenterToast("请输入房间标题");
                    return;
                }
                if (name.length() < 4 || name.length() > 20) {
                    HnToastUtils.showCenterToast("房间名称长度请保持在4-20位");
                    return;
                }
                if (TextUtils.isEmpty(roomCover)) {
                    HnToastUtils.showCenterToast("请上传房间封面");
                    return;
                }


                //当前是否在别的房间里面
                if (Hawk.contains(HnConstants.Setting.ROOM_FLOAT_SERVICE_BEAN)) {
                    HnRoomFloatBean mFloatBean = Hawk.get(HnConstants.Setting.ROOM_FLOAT_SERVICE_BEAN);
                    if (mFloatBean == null) {
                        startLive(name);
                    } else {
                        CommDialog.newInstance(this).setClickListen(new CommDialog.TwoSelDialog() {
                            @Override
                            public void leftClick() {

                            }

                            @Override
                            public void rightClick() {
                                closeFloat(mFloatBean.getRoomId(), mFloatBean);
                                OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.USER_PROFILE_LEAVEROOM))
                                        .execute(new JsonCallback<BaseResponseModel>() {
                                            @Override
                                            public void onRequestSuccess(BaseResponseModel model, String response) {
                                                if(isFinishing())return;

                                                startLive(name);
                                            }

                                            @Override
                                            public void onRequestFailure(int errCode, String msg) {
                                                if(isFinishing())return;
                                                HnToastUtils.showToastShort(msg);
                                            }
                                        });
                            }
                        })
                                .setCanceledOnOutside(false, false)
                                .setContent(R.string.enter_this_room_must_exit_now_room)
                                .showDialog();
                    }
                } else {
                    startLive(name);
                }

                break;
            case R.id.tvAuthHost:
                String url = HnUrl.LIVE_HOST_AUTH + HnUserControl.getInstance().getUserId();
                HnWebActivity.luncher(this, "主播认证申请", url, HnBannerModel.Certificatio);
                break;
        }

    }

    private void closeFloat(String roomId, HnRoomFloatBean mFloatBean) {
        FloatingView.get().remove();
        FloatingView.clearFloatData();
        HnAppManager.getInstance().finishActivity(HnRoomActivity.class);
        HnAppManager.getInstance().finishActivity(HnRoomMessageActivity.class);
        HnAppManager.getInstance().finishActivity(HnRoomMusicActivity.class);
        HnAppManager.getInstance().finishActivity(HnRoomAddMusicActivity.class);
        HnAppManager.getInstance().finishActivity(HnRoomMessageOperationActivity.class);
        HnAppManager.getInstance().finishActivity(LiveRoomActivity.class);

        if (!TextUtils.isEmpty(roomId)) {
            EventBus.getDefault().post(new EventBusBean(0, HnConstants.RoomImMsg.Finish_Room, roomId));
        }
    }

    private void doLiveEnd(String roomId) {
        if (mRoomBiz == null) {
            mRoomBiz = new HnLiveBiz(this);
        }
        mRoomBiz.endLive(new BaseRequestStateListener() {
            @Override
            public void requesting() {
            }

            @Override
            public void requestSuccess(String type, String response, Object obj) {
                HnToastUtils.showCenterToast("成功结束直播");
                if (mRoomBiz != null) mRoomBiz.leaveRoom(roomId);
            }

            @Override
            public void requestFail(String type, int code, String msg) {
                HnToastUtils.showCenterToast(msg);
            }
        });
    }

    private void startLive(String name) {

        HnCheckPermissionUtil.getInstance().setOnCheckPermissionListener(new HnCheckPermissionUtil.OnCheckPermissionListener() {
            @Override
            public void onGranted() {
                if(isFinishing() || mRoomBiz==null || mRoomBean == null)return;
                String roomBgId = "";
                if (!mRoomBgData.isEmpty()) {
                    for (int i = 0;i < mRoomBgData.size();i++){
                        if ("Y".equals(mRoomBgData.get(i).getSelected())){
                            roomBgId = mRoomBgData.get(i).getRoom_background_id();
                            break;
                        }
                    }
                }else {
                    roomBgId = mRoomBean.getRoom_background() + "";
                }
                if (TextUtils.isEmpty(roomBgId)){
                    HnToastUtils.showBottomToast("请选择房间背景~");
                    return;
                }
                mRoomBiz.startLive(name, roomCover, roomBgId,
                        selectRoomTipItem, mRoomBean.getRoom_notice_word());
            }

            @Override
            public void onDenied(String message) {
                if(isFinishing())return;
                HnCheckPermissionUtil.getInstance().showToSettingDialog(LiveRoomStartSetMessageActivity.this,message);
            }

            @Override
            public void rationale(boolean goPeimission) {

            }
        }).checkPermission(this,Permission.Group.MICROPHONE, Permission.Group.STORAGE);

    }

    private String mLocalMusicPath = "";
    private String mLocalMusicId = "";
    private int mMusicPos = -9;
    private void showMusicChooseDialog() {
        if (isFinishing()) return;
        HnMusicChooseFromMyDialog
                .Companion
                .getInstance()
                .setListener(builder -> {
                    builder.onSelectFun((listBean, position) -> {
                        if (tvMusic != null) {
                            if (listBean != null) {
                                if (!TextUtils.isEmpty(listBean.getMusic_source_title())) {
                                    mLocalMusicPath = listBean.getLocal_path();
                                    mLocalMusicId = listBean.getMusic_source_id();
                                    mMusicPos = position;
                                    tvMusic.setText(listBean.getMusic_source_title());
                                } else {
                                    tvMusic.setText("选择音乐");
                                }
                            } else {
                                tvMusic.setText("选择音乐");
                            }
                        }
                        return null;
                    });
                    return null;
                })
                .show(getSupportFragmentManager());
//        HnCheckPermissionUtil.getInstance().setOnCheckPermissionListener(new HnCheckPermissionUtil.OnCheckPermissionListener() {
//            @Override
//            public void onGranted() {
//                if (isFinishing()) return;
//                HnMusicChooseDialog.newInstance()
//                        .setOnButtonClickListener(new HnMusicChooseDialog.OnButtonClickListener() {
//                            @Override
//                            public void onSureClick(HnMediaFileInfo hnMediaFileInfo) {
//                                if (tvMusic != null) {
//                                    if (hnMediaFileInfo != null) {
//                                        if (!TextUtils.isEmpty(hnMediaFileInfo.getFileName())) {
//                                            tvMusic.setText(hnMediaFileInfo.getFileName());
//                                        } else {
//                                            tvMusic.setText("选择音乐");
//                                        }
//                                    } else {
//                                        tvMusic.setText("选择音乐");
//                                    }
//                                }
//                            }
//                        })
//                        .show(getSupportFragmentManager(), "musicChooseDialog");
//            }
//
//            @Override
//            public void onDenied(String message) {
//                if(isFinishing())return;
//                HnCheckPermissionUtil.getInstance().showToSettingDialog(LiveRoomStartSetMessageActivity.this,message);
//            }
//
//            @Override
//            public void rationale(boolean go) {
//
//            }
//        }).checkPermission(this, Permission.WRITE_EXTERNAL_STORAGE, Permission.READ_EXTERNAL_STORAGE);
    }

    private void showDatePickDialog() {
        HnLiveRoomSetDatePickDialog.newInstance()
                .setOnItemClickListener(new HnLiveRoomSetDatePickDialog.OnItemClickListener() {
                    @Override
                    public void onSureClick(String text) {
                        HnToastUtils.showCenterToast(text);
                    }
                })
                .show(getSupportFragmentManager(), "datePickDialog");
    }

    private void showTopicDialog() {
        if (mRoomBean == null) {
            return;
        }
        HnLiveRoomSetTopicDialog.newInstance(mRoomBean.getRoom_notice_word())
                .setOnItemClickListener(text -> {
                    mRoomBean.setRoom_notice_word(text);
                    if (!TextUtils.isEmpty(text)) {
                        tvTopicReview.setText(text);
                    }

                })
                .show(getSupportFragmentManager(), "topicDialog");
    }

    @Override
    public void requesting() {
        showDoing("", null);
    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (isFinishing() || mRoomBiz == null) return;
        done();
        if (mRoomBiz.LiveRoomMessage.equals(type)) {
            if (isRequest){
                tvStartLive.setVisibility(View.VISIBLE);
                setLoadViewState(HnLoadingLayout.Success, mLoading);
                HnLiveRoomSetModel model = (HnLiveRoomSetModel) obj;
                mRoomBean = model.getD();
                setMessage();
            }
        } else if (mRoomBiz.LiveRoomSetNotice.equals(type)) {
            HnToastUtils.showToastShort(response);
        } else if (mRoomBiz.LiveRoomStart.equals(type)) {
            HnLiveRoomStartModel model = (HnLiveRoomStartModel) obj;
            if (model != null && model.getD() != null) {
                if (!TextUtils.isEmpty(mLocalMusicPath) && !TextUtils.isEmpty(mLocalMusicId) && mMusicPos >= 0) {
                    List<HnMediaFileInfo> list = new ArrayList();
                    list.add(new HnMediaFileInfo(mLocalMusicPath, true, mMusicPos, mLocalMusicId));
                    mMusicManager.resetData(list);
                }
                HnRoomEnterActivity.luncher(this, model.getD().getRoom_id(), false, "0", null);
            } else {
                HnToastUtils.showCenterToast("房间不存在");
            }
        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (isFinishing() || mRoomBiz == null) return;
        done();
        if (mRoomBiz.LiveRoomMessage.equals(type)) {
            mLoading.setEmptyText(msg);
            setLoadViewState(HnLoadingLayout.Empty, mLoading);
            setNetwork(mLoading);
            tvStartLive.setVisibility(View.GONE);
            HnToastUtils.showCenterToast(msg);
        } else if (mRoomBiz.LiveRoomStart.equals(type)) {
            HnToastUtils.showCenterToast(msg);
        }
    }

    /**
     * 设置信息
     */
    private void setMessage() {
        if (mRoomBean == null) {
            setLoadViewState(HnLoadingLayout.Empty, mLoading);
            return;
        }
        if (!TextUtils.isEmpty(mRoomBean.getRoom_notice_word())) {
            tvTopicReview.setText(mRoomBean.getRoom_notice_word());
        }
        mEtName.setText(mRoomBean.getRoom_name());
        if ("Y".equals(mRoomBean.getRoom_cover_check_status())) {
            FrescoExtKt.setControllerDefUrl(mIvImg, mRoomBean.getRoom_cover(),FrescoExtKt.Width_Size_Max);
            roomCover = mRoomBean.getRoom_cover();
            mImageStateBg.setVisibility(View.GONE);
            mTvImageState.setVisibility(View.GONE);
        } else {
            roomCover = mRoomBean.getRoom_cover_check_image();
            FrescoExtKt.setControllerDefUrl(mIvImg, mRoomBean.getRoom_cover_check_image());
            mImageStateBg.setVisibility(View.VISIBLE);
            mTvImageState.setVisibility(View.VISIBLE);
            if ("C".equals(mRoomBean.getRoom_cover_check_status())) {
                mTvImageState.setText(R.string.under_review);
                mTvImageState.setSolid(ContextCompat.getColor(this, R.color.message_auditing));
                mImageStateBg.setSolid(ContextCompat.getColor(this, R.color.message_auditing_tra));
            } else {
                mTvImageState.setText("审核失败");
                mTvImageState.setSolid(ContextCompat.getColor(this, R.color.message_audit_nopass));
                mImageStateBg.setSolid(ContextCompat.getColor(this, R.color.message_audit_nopass_tra));
            }
        }


        mRoomTipItem = mRoomBean.getRoom_category();
        if (TextUtils.isEmpty(mRoomTipItem)) {
            mRoomTipItem = TtRoomConstans.ROOM_CATE_NORMAL;
            mRoomBean.setRoom_category(mRoomTipItem);
        }
        switch (mRoomTipItem) {
            case TtRoomConstans.ROOM_CATE_TEAMBATTLES:
                mRecyclerTip.scrollToPosition(4);
                break;
            case TtRoomConstans.ROOM_CATE_FRIEND:
                mRecyclerTip.scrollToPosition(0);
                break;
            case TtRoomConstans.ROOM_CATE_MUSIC:
                mRecyclerTip.scrollToPosition(2);
                break;
            case TtRoomConstans.ROOM_CATE_RADIO:
                mRecyclerTip.scrollToPosition(1);
                break;
            case TtRoomConstans.ROOM_CATE_ORDER:
                mRecyclerTip.scrollToPosition(5);
                break;
            case TtRoomConstans.ROOM_CATE_NORMAL:
            default:
                mRecyclerTip.scrollToPosition(3);
                break;
        }

        mRoomBgData.clear();
        mRoomBgData.addAll(mRoomBean.getRoom_background_list());
        if (!mRoomBgData.isEmpty()){
            boolean hasY = false;//是否有Y
            for (int i = 0;i < mRoomBgData.size();i++){
                if ("Y".equals(mRoomBgData.get(i).getSelected())) {
                    hasY = true;
                    break;
                }
            }
            if (!hasY){
                mRoomBgData.get(0).setSelected("Y");
            }
        }

        if (mBgAdapter != null) {
            mBgAdapter.notifyDataSetChanged();
        }
        try{
//            llRoomSetRoot.setBackgroundResource(mRoomBgData.get(mRoomBgItem).getImageBg());
        }catch (Error e){

        }catch (Exception e){}

        mRecyclerBg.scrollToPosition(mRoomBgItem);

        if (mRoomBean.getLive_category() != null) {
            if (mRoomBean.getLive_category().size() > 0) {
                List<HnLiveRoomSetModel.DBean.LiveCategoryBean> mTempList = new ArrayList<>(mRoomBean.getLive_category());
                for (int i = 0; i < mTempList.size(); i++) {
                    HnLiveRoomSetModel.DBean.LiveCategoryBean liveCategoryBean = mTempList.get(i);
                    liveCategoryBean.setCheck(i == 0);
                    mRoomTipData.add(liveCategoryBean);
                }
                if (mTipAdapter != null) {
                    mTipAdapter.notifyDataSetChanged();
                }
                mRandomTitles.addAll(mRoomTipData.get(0).getCategory_title_list());
            }
        }

        if (mRoomTipData.size() > 0) {
            selectRoomTipItem = mRoomTipData.get(0).getCategory_id();
        }
    }


    private void uploadHead(String path) {
        HnUpLoadPhotoControl.getTenSign(path, HnUpLoadPhotoControl.UploadImage);
        HnUpLoadPhotoControl.setUpStutaListener(new HnUpLoadPhotoControl.UpStutaListener() {
            @Override
            public void uploadSuccess(final String key, Object token, int type) {
                if (isFinishing()) return;
                done();
                roomCover = key;
                if (mImageStateBg != null) mImageStateBg.setVisibility(View.GONE);
                if (mRoomBean != null) mRoomBean.setRoom_cover(key);
                if (mIvImg != null) FrescoExtKt.setControllerDefUrl(mIvImg, key);
            }

            @Override
            public void uploadProgress(int progress) {

            }

            @Override
            public void uploadError(int code, String msg) {
                if (isFinishing()) return;
                done();
                HnToastUtils.showToastShort("上传失败");
            }
        });
    }

    private void checkPermission() {
        if (isFinishing()) return;
        HnCheckPermissionUtil.getInstance().setOnCheckPermissionListener(new HnCheckPermissionUtil.OnCheckPermissionListener() {
            @Override
            public void onGranted() {
                if (isFinishing()) return;
                TxPictureSelectControl.getInstance().selectPictureImage(LiveRoomStartSetMessageActivity.this, true, true, true, false,
                        new OnResultCallbackSingleListener() {

                            @Override
                            public void onResult(LocalMedia result) {
                                if (!TextUtils.isEmpty(result.getCompressPath())) {
                                    roomCover = result.getCompressPath();
                                    showDoing("", null);
                                    uploadHead(result.getCompressPath());                                }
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

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void finishActivity(EventBusBean busBean) {
        if (HnConstants.RoomImMsg.Close_SetRoomMessageActivity.equals(busBean.getType())) {
            if (isFinishing()) return;
            finish();
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        EventBus.getDefault().unregister(this);
    }

    private String getRandomTitle() {
        if (mRandomTitles.size() > 0) {
            int random = (int) (Math.random() * mRandomTitles.size());
            return mRandomTitles.get(random) + "";
        }
        return "";
    }

    private long mClickTime = 0;

    private boolean showCanClickTouch() {
        if ((System.currentTimeMillis() - mClickTime) < 1000) {
            return false;
        } else {
            mClickTime = System.currentTimeMillis();
            return true;
        }
    }
}
