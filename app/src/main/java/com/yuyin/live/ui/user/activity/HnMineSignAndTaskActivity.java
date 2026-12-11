package com.yuyin.live.ui.user.activity;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Rect;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemChildClickListener;

import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.config.HnConstants;
import com.hn.library.config.HnUrl;
import com.hn.library.config.NetConstant;
import com.hn.library.control.HnUserControl;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.fresco.FrescoImageView;
import com.hn.library.okgocallback.JsonCallback;
import com.hn.library.recycler.HnLinearLayoutManager;
import com.hn.library.utils.HnDimenUtil;
import com.hn.library.utils.HnServiceErrorUtil;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.recycler.HnMeaRecyclerView;
import com.lzy.okgo.OkGo;
import com.orhanobut.hawk.Hawk;
import com.reslibrarytwo.event.EventBusBean;
import com.reslibrarytwo.model.BaseResponseModel;
import com.reslibrarytwo.model.HnSignAddModel;
import com.reslibrarytwo.model.HnSignDetailModel;
import com.reslibrarytwo.model.HnTaskDetailModel;
import com.reslibrarytwo.model.HnTaskGetRewardModel;
import com.umeng.socialize.ShareAction;
import com.umeng.socialize.UMShareAPI;
import com.yuyin.live.R;
import com.yuyin.live.ui.account.activity.HnRechargeCoinActivity;
import com.yuyin.live.ui.bindphone.activity.HnBindPhoneActivity;
import com.yuyin.live.ui.bindphone.activity.HnBindPhoneHintActivity;
import com.yuyin.live.ui.community.activity.HnCommunityActivity;
import com.yuyin.live.ui.community.activity.HnCommunityPublishActivity;
import com.yuyin.live.ui.community.activity.HnVoicePublishActivty;
import com.yuyin.live.ui.setting.activity.HnRealNameActivity;
import com.yuyin.live.ui.setting.activity.HnRealNameStateActivity;
import com.yuyin.live.ui.user.adapter.HnTaskAdapter;
import com.yuyin.live.ui.user.adapter.HnTaskCenterSignDayAdapter;
import com.yuyin.live.biz.HnSignBiz;
import com.yuyin.live.ui.mine.dailog.HnPointExchangeDialog;
import com.yuyin.live.ui.user.dialog.HnShareDialog;
import com.yuyin.live.ui.user.dialog.HnSignBoxOpenDialog;
import com.yuyin.live.ui.userhome.dialog.HnRecordSoundDialog;
import com.yuyin.live.track.HnTracking;
import com.yuyin.live.track.HnTrackingConstant;

import org.greenrobot.eventbus.EventBus;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;
import butterknife.OnClick;

/**
 */

public class HnMineSignAndTaskActivity extends BaseActivity implements BaseRequestStateListener {
    @BindView(R.id.mViewTop)
    View mViewTop;
    @BindView(R.id.mRecycler)
    HnMeaRecyclerView mRecyclerSign;
    @BindView(R.id.mTvIntegralNum)
    TextView mTvIntegralNum;
    @BindView(R.id.mTvNewUser)
    TextView mTvNewUser;
    @BindView(R.id.mRecyclerTaskNew)
    HnMeaRecyclerView mRecyclerTaskNew;
    @BindView(R.id.mTvOneDay)
    TextView mTvOneDay;
    @BindView(R.id.mRecyclerTaskDay)
    HnMeaRecyclerView mRecyclerTaskDay;

    @BindView(R.id.mIvHeadWear)
    FrescoImageView mIvHeadWear;

    @BindView(R.id.mIvHead)
    FrescoImageView mIvHead;

    @BindView(R.id.mTvSign)
    TextView mTvSign;

    @BindView(R.id.mFlExchange)
    FrameLayout mFlExchange;

    private HnSignBiz mSignBiz;

    private List<HnSignDetailModel.DBean.SigninConfigBean> mSignData = new ArrayList<>();
    private HnTaskCenterSignDayAdapter mSignAdapter;

    private List<HnTaskDetailModel.DBean.TaskListBean> mNewTaskData = new ArrayList<>();
    private HnTaskAdapter mNewTaskAdapter;

    private List<HnTaskDetailModel.DBean.TaskListBean> mDayTaskData = new ArrayList<>();
    private HnTaskAdapter mDayTaskAdapter;

    private HnTaskDetailModel.DBean mBean;

    private UMShareAPI mShareAPI = null;
    private ShareAction mShareAction;
    private boolean isFrist = true;

    public static void luncher(Activity activity) {
        activity.startActivity(new Intent(activity, HnMineSignAndTaskActivity.class));
    }

    @Override
    public int getContentViewId() {
        return R.layout.activity_mine_sign_and_task;
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {
        setImmersionStatue();
        addRelateStatusBar(mViewTop);
        setShowTitleBar(false);
        mSignBiz = new HnSignBiz(this);
        mSignBiz.setListener(this);

        mShareAPI = UMShareAPI.get(this);
        mShareAction = new ShareAction(this);

        FrescoExtKt.setControllerDefUrlNoPlace(mIvHead, HnUserControl.getInstance().getUserAvatar());
        if (HnUserControl.getInstance().getUserInfo() != null && !TextUtils.isEmpty(HnUserControl.getInstance().getUserInfo().getUser_frame_source())) {
            mIvHeadWear.setVisibility(View.VISIBLE);
            FrescoExtKt.setControllerHeadWear(mIvHeadWear, HnUserControl.getInstance().getUserInfo().getUser_frame_source());
        } else {
            mIvHeadWear.setVisibility(View.INVISIBLE);
        }


        initAdapter();
        initListener();
    }

    private void initListener() {
        mNewTaskAdapter.setOnItemChildClickListener(new OnItemChildClickListener() {
            @Override
            public void onItemChildClick(@NonNull BaseQuickAdapter<?, ?> adapter, @NonNull View view, int position) {
                if (position >= mNewTaskData.size()) return;
                taskItemClick(true, position);
            }
        });
        mDayTaskAdapter.setOnItemChildClickListener(new OnItemChildClickListener() {
            @Override
            public void onItemChildClick(@NonNull BaseQuickAdapter<?, ?> adapter, @NonNull View view, int position) {
                if (position >= mDayTaskData.size()) return;
                taskItemClick(false, position);
            }
        });
        mSignAdapter.setOnItemChildClickListener(new OnItemChildClickListener() {
            @Override
            public void onItemChildClick(@NonNull BaseQuickAdapter<?, ?> adapter, @NonNull View view, int position) {
                if (mBean == null || mSignBiz == null) return;
                if (position == mBean.getUser_signin_serial_total()) {
                    if (!"Y".equals(mBean.getToday_is_signin())) {
                        mSignBiz.addSign();
                    }
                }
            }
        });
    }

    private void initAdapter() {
        mSignAdapter = new HnTaskCenterSignDayAdapter(mSignData);
        mRecyclerSign.setAdapter(mSignAdapter);
        GridLayoutManager layoutManager = new GridLayoutManager(this, 7);
/*        layoutManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() {
            @Override
            public int getSpanSize(int position) {
                if (position >= mSignData.size()) {
                    return 1;
                } else if (HnSignDetailModel.SIGN_DAYEND == mSignData.get(position).getItemType()) {
                    return 2;
                } else {
                    return 1;//独占一行
                }
            }
        });*/
        mRecyclerSign.setLayoutManager(layoutManager);
        mRecyclerSign.setNestedScrollingEnabled(true);
        mRecyclerSign.setHasFixedSize(true);

        mNewTaskAdapter = new HnTaskAdapter(mNewTaskData);
        mRecyclerTaskNew.setLayoutManager(new HnLinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
        mRecyclerTaskNew.setHasFixedSize(true);
        mRecyclerTaskNew.setNestedScrollingEnabled(true);
        mRecyclerTaskNew.setAdapter(mNewTaskAdapter);
        mRecyclerTaskNew.addItemDecoration(new RecyclerView.ItemDecoration() {
            @Override
            public void getItemOffsets(@NonNull Rect outRect, @NonNull View view, @NonNull RecyclerView parent, @NonNull RecyclerView.State state) {
                outRect.bottom = HnDimenUtil.dp2px(HnUiUtils.getContext(), 8);
            }
        });

        mDayTaskAdapter = new HnTaskAdapter(mDayTaskData);
        mRecyclerTaskDay.setLayoutManager(new HnLinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
        mRecyclerTaskDay.setHasFixedSize(true);
        mRecyclerTaskDay.setNestedScrollingEnabled(true);
        mRecyclerTaskDay.setAdapter(mDayTaskAdapter);
        mRecyclerTaskDay.addItemDecoration(new RecyclerView.ItemDecoration() {
            @Override
            public void getItemOffsets(@NonNull Rect outRect, @NonNull View view, @NonNull RecyclerView parent, @NonNull RecyclerView.State state) {
                outRect.bottom = HnDimenUtil.dp2px(HnUiUtils.getContext(), 8);
            }
        });
    }

    private void taskItemClick(boolean isNew, int pos) {
        HnTaskDetailModel.DBean.TaskListBean item = isNew ? mNewTaskData.get(pos) : mDayTaskData.get(pos);
        if (item == null || TextUtils.isEmpty(item.getTask_id())) return;
        //'Y(已领取)', 'N(未完成)', 'C(待领取)'
        if ("C".equals(item.getReward_flg())) {
            mSignBiz.getTaskReward(item.getTask_id(), pos, isNew);
        } else if ("N".equals(item.getReward_flg())) {
            if(item.getTask_flg().startsWith("task_daily_recharge_")){
                openActivity(HnRechargeCoinActivity.class);
                return;
            }
            switch (item.getTask_flg()) {
                case HnTaskDetailModel.Task_Once_Set_Voice:
                    if (Hawk.contains(HnConstants.Setting.ROOM_FLOAT_SERVICE_BEAN)) {
                        HnToastUtils.showToastShort(HnUiUtils.getString(R.string.exit_room_can_change_sound_sign));
                        return;
                    }
                    HnRecordSoundDialog.newInstance().setOnDismissListener(new HnRecordSoundDialog.OnDismissListener() {
                        @Override
                        public void onDismiss(String url, String time) {
                            getInitData();
                        }
                    }).show(getSupportFragmentManager(), "");
//                    startActivityForResult(new Intent(this, HnRecordSoundActivity.class), HnRecordSoundActivity.REQUEST_CODE);
                    break;
                case HnTaskDetailModel.Task_Once_Bind_Phone:
                    openActivity(HnBindPhoneActivity.class);
                    break;
                case HnTaskDetailModel.Task_Once_Certification:
                    if ("Y".equals(HnUserControl.getInstance().getUserInfo().getUser_certification_flg()) ||
                            "R".equals(HnUserControl.getInstance().getUserInfo().getUser_certification_flg()) ||
                            "C".equals(HnUserControl.getInstance().getUserInfo().getUser_certification_flg())) {
                        openActivity(HnRealNameStateActivity.class);
                    } else {
                        openActivity(HnRealNameActivity.class);
                    }
                    break;
                case HnTaskDetailModel.Task_Once_Has_Pass_Posts:
                    openActivity(HnCommunityActivity.class);
                    break;
                case HnTaskDetailModel.Task_Once_Set_Image:

                    startActivityForResult(new Intent(this, HnUploadMineAlbumActivity.class), 11001);
                    break;
                case HnTaskDetailModel.Task_Once_Finish_Once_Task:
                    break;
                case HnTaskDetailModel.Task_Daily_Finish_Daily_Task:
                    break;
                case HnTaskDetailModel.Task_Daily_Chat_User_Number:
                    EventBus.getDefault().post(new EventBusBean(2, HnConstants.EventBus.Home_Change_Tab, null));
                    finish();
                    break;
                case HnTaskDetailModel.Task_Daily_Get_Score_Gift:
                case HnTaskDetailModel.Task_Daily_Room_Buy_Gift:
                case HnTaskDetailModel.Task_Daily_Room_Send_Chat:
                case HnTaskDetailModel.Task_Once_Collect_Room:
                    EventBus.getDefault().post(new EventBusBean(0, HnConstants.EventBus.Home_Change_Tab, null));
                    finish();
                    break;
                case HnTaskDetailModel.Task_Daily_Online_Minute:
                    finish();
                    break;
                case HnTaskDetailModel.Task_Daily_Recharge_Times:
                    openActivity(HnRechargeCoinActivity.class);
                    break;
                case HnTaskDetailModel.Task_Daily_Share_Times:
                    if (mBean == null || mBean.getShare() == null) return;
                    HnShareDialog.newInstance(mShareAction, mBean.getShare().getTitle(), mBean.getShare().getContent(), mBean.getShare().getImage(),
                            mBean.getShare().getUrl(), HnShareDialog.ShareTypeDownload).show(getSupportFragmentManager(), "share");
                    break;
            }

        }

    }


    /**
     * 动态发布权限
     */
    public synchronized void getCommunityPublishPermission(boolean isVoice) {
        showDoing("", null);
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.USER_SHORTPOSTS_CHECKRULE))
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (isFinishing()) return;
                        done();
                        if (isVoice) {
                            openActivity(HnVoicePublishActivty.class);
                        } else {
                            openActivity(HnCommunityPublishActivity.class);
                        }

                    }

                    @Override
                    public void onRequestFailure(final int code, String msg) {
                        if (isFinishing()) return;
                        done();
                        if (HnServiceErrorUtil.NOT_BIND_PHONE == code) {
                            HnBindPhoneHintActivity.luncher(HnMineSignAndTaskActivity.this);
                        } else {
                            HnToastUtils.showCenterToast(  msg);
                        }

                    }
                });

    }

    @Override
    public void getInitData() {
        if (mSignBiz != null) mSignBiz.getTaskDetail();

    }

    @Override
    protected void onResume() {
        super.onResume();
        if (isFrist) {
            isFrist = false;
        } else {
            if (mSignBiz != null) mSignBiz.getTaskDetail();
        }
        random = HnTracking.INSTANCE.getRandomStr();
        HnTracking.INSTANCE.onPageStart(HnTrackingConstant.Companion.getMINE_TASK(), random);
    }

    @Override
    protected void onPause() {
        super.onPause();
        HnTracking.INSTANCE.onPageEnd(HnTrackingConstant.Companion.getMINE_TASK(), random);
    }

    @OnClick({R.id.mIvFinish, R.id.mTvIntegralDetail, R.id.mFlExchange})
    public void onViewClicked(View view) {
        switch (view.getId()) {
            case R.id.mIvFinish:
                finish();
                break;
            case R.id.mTvIntegralDetail:
                openActivity(HnMineIntegralDetailActivity.class);
                break;
            case R.id.mFlExchange:
                if (mBean == null||mBean.getExchange_star()==null||mBean.getExchange_star().isEmpty()) return;
                HnPointExchangeDialog.newInstance(mBean.getExchange_star(), mBean.getExchange_rule()).setOnUpdateListener(new HnPointExchangeDialog.OnUpdateListener() {
                    @Override
                    public void update(long deductionNum) {
                        updateIntegral(deductionNum);
                    }
                }).show(getSupportFragmentManager(), "");
                break;
        }
    }





    @Override
    public void requesting() {
        if (isFinishing()) return;
        showDoing("", null);
    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (isFinishing() || mSignBiz == null) return;
        done();
        if (mSignBiz.TaskDetail.equals(type)) {
            HnTaskDetailModel model = (HnTaskDetailModel) obj;
            if (model.getD() == null) {
                HnToastUtils.showToastShort(HnUiUtils.getString(R.string.now_not_open));
                finish();
            } else {
                mBean = model.getD();
                setMessgae();
            }
        } else if (mSignBiz.TaskGetReward.equals(type)) {
            HnTaskGetRewardModel model = (HnTaskGetRewardModel) obj;
            int pos = model.getD().getPos();
            if (model.getD().isNewUserTask()) {
                if (pos < mNewTaskData.size()) {
                    mNewTaskData.remove(pos);
                    mNewTaskAdapter.notifyDataSetChanged();
                }
                if (mNewTaskData.size() == 0) {
                    mRecyclerTaskNew.setVisibility(View.GONE);
                    mTvNewUser.setVisibility(View.GONE);
                }
            } else {
                if (pos < mDayTaskData.size()) {
                    mDayTaskData.remove(pos);
                    mDayTaskAdapter.notifyDataSetChanged();
                }
                if (mDayTaskData.size() == 0) {
                    mRecyclerTaskDay.setVisibility(View.GONE);
                    mTvOneDay.setVisibility(View.GONE);
                }
            }
            HnUserControl.getInstance().setUserScore(model.getD().getUser_score());
            if (mTvIntegralNum != null) mTvIntegralNum.setText(model.getD().getUser_score() + "");
            HnToastUtils.showToastShort("恭喜你获得" + model.getD().getScore() + "积分");

        } else if (mSignBiz.SignAdd.equals(type)) {
            HnSignAddModel model = (HnSignAddModel) obj;
            mBean.setToday_is_signin("Y");
            mBean.setUser_signin_serial_total(mBean.getUser_signin_serial_total() + 1);
            mSignAdapter.setTodaySign(mBean.getToday_is_signin(), mBean.getUser_signin_serial_total());
            mSignAdapter.notifyDataSetChanged();
            //setSignState();

            HnUserControl.getInstance().setUserScore(model.getD().getUser_score());
            if (mTvIntegralNum != null) mTvIntegralNum.setText(model.getD().getUser_score() + "");
            if (model.getD() != null) {
                if ("Y".equals(model.getD().getSpecial_goods_flg())) {
                    HnSignBoxOpenDialog.getInstance(model.getD()).setOnDismissDialogListener(new HnSignBoxOpenDialog.OnDismissDialogListener() {
                        @Override
                        public void onDismiss() {
                        }
                    }).show(getSupportFragmentManager(), "boxOpen");
                } else {
                    HnToastUtils.showToastShort(HnUiUtils.getString(R.string.sign_success));
                }
            } else {
                HnToastUtils.showToastShort(HnUiUtils.getString(R.string.sign_success));
            }
        }
    }

    /**
     * 用于兑换星星时候扣除积分
     *
     * @param num
     */
    private void updateIntegral(long num) {
        if (mTvIntegralNum != null) {
            Integer value = Integer.valueOf(mTvIntegralNum.getText().toString());
            mTvIntegralNum.setText(String.valueOf(value - num));
        }
    }


    private void setMessgae() {
        if (isFinishing()) return;
        mTvIntegralNum.setText(mBean.getUser_score() + "");

        if (mBean.getSignin_config() == null || mBean.getSignin_config().size() < 1) {
            mTvSign.setVisibility(View.GONE);
            mRecyclerSign.setVisibility(View.GONE);
        } else {
            mTvSign.setVisibility(View.VISIBLE);
            mRecyclerSign.setVisibility(View.VISIBLE);

            mSignData.clear();
            mSignData.addAll(mBean.getSignin_config());
            if (mSignAdapter != null) {
                mSignAdapter.setTodaySign(mBean.getToday_is_signin(), mBean.getUser_signin_serial_total());
                mSignAdapter.notifyDataSetChanged();
            }
            //setSignState();

        }
        if (mBean.getOnce_task_list() == null || mBean.getOnce_task_list().size() < 1) {
            mTvNewUser.setVisibility(View.GONE);
            mRecyclerTaskNew.setVisibility(View.GONE);
        } else {
            mTvNewUser.setVisibility(View.VISIBLE);
            mRecyclerTaskNew.setVisibility(View.VISIBLE);
            //'Y(已领取)', 'N(未完成)', 'C(待领取)'
            mNewTaskData.clear();
            mNewTaskData.addAll(mBean.getOnce_task_list());
            for (int i = mNewTaskData.size() - 1; i >= 0; i--) {
                if ("Y".equals(mNewTaskData.get(i).getReward_flg())) {
                    mNewTaskData.remove(i);
                }
            }
            if (mNewTaskAdapter != null) mNewTaskAdapter.notifyDataSetChanged();
            if (mNewTaskData.size() == 0) {
                mTvNewUser.setVisibility(View.GONE);
                mRecyclerTaskNew.setVisibility(View.GONE);
            }
        }

        if (mBean.getDaily_task_list() == null || mBean.getDaily_task_list().size() < 1) {
            mTvOneDay.setVisibility(View.GONE);
            mRecyclerTaskDay.setVisibility(View.GONE);
        } else {
            mTvOneDay.setVisibility(View.VISIBLE);
            mRecyclerTaskDay.setVisibility(View.VISIBLE);
            //'Y(已领取)', 'N(未完成)', 'C(待领取)'
            mDayTaskData.clear();
            mDayTaskData.addAll(mBean.getDaily_task_list());
            for (int i = mDayTaskData.size() - 1; i >= 0; i--) {
                if ("Y".equals(mDayTaskData.get(i).getReward_flg())) {
                    mDayTaskData.remove(i);
                }
            }
            if (mDayTaskAdapter != null) mDayTaskAdapter.notifyDataSetChanged();
            if (mDayTaskData.size() == 0) {
                mTvOneDay.setVisibility(View.GONE);
                mRecyclerTaskDay.setVisibility(View.GONE);
            }
        }


    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (isFinishing() || mSignBiz == null) return;
        done();
        if (HnServiceErrorUtil.NOT_BIND_PHONE == code) {
            HnBindPhoneHintActivity.luncher(HnMineSignAndTaskActivity.this, HnUiUtils.getString(R.string.sign_need_bind_phone));
        } else {
            HnToastUtils.showToastShort(msg);
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        mSignBiz = null;
        UMShareAPI.get(this).release();
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        //将数据返给SDK处理
        UMShareAPI.get(this).onActivityResult(requestCode, resultCode, data);
    }


}
