package com.yuyin.live.room.activity;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;

import com.hn.library.config.HnConstants;
import com.hn.library.config.HnUrl;
import com.hn.library.config.NetConstant;
import com.hn.library.control.HnUserControl;
import com.hn.library.dialog.HnLoadingDialog;
import com.hn.library.manager.HnAppManager;
import com.hn.library.okgocallback.HnHashMap;
import com.hn.library.okgocallback.JsonCallback;
import com.hn.library.statusbar.StatusBarCompat;
import com.hn.library.utils.HnPrefUtils;
import com.hn.library.utils.HnServiceErrorUtil;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUtils;
import com.hn.library.writelog.HnWriteLogSDCard;
import com.lzy.okgo.OkGo;
import com.orhanobut.hawk.Hawk;
import com.reslibrarytwo.bean.HnRoomFloatBean;
import com.reslibrarytwo.event.EventBusBean;
import com.reslibrarytwo.model.BaseResponseModel;
import com.yuyin.live.R;
import com.yuyin.live.room.dialog.HnEditChatPwdDialog;
import com.yuyin.live.live.LiveRoomActivity;
import com.yuyin.live.room.TtRoomConstans;
import com.yuyin.live.room.TtZegoInit;
import com.yuyin.live.room.model.TtEnterRoomMessageModel;

import org.greenrobot.eventbus.EventBus;


public class HnRoomEnterActivity extends AppCompatActivity {

    private String mRoomId;
    private String trackConst;
    protected HnLoadingDialog mLoadingDialog;

    private HnRoomFloatBean mFloatBean;

    public static void actionStart(Context context, String trackConst,String roomId, boolean needPwd, String roomUserId, String inviteUserId) {
        if (HnPrefUtils.getBoolean(HnConstants.Setting.IS_IN_CALL_VOICE, false)) {
            HnToastUtils.showCenterToast("当前正在通话中，结束通话再来吧");
            return;
        }
        actionStart(context,trackConst,roomId,needPwd,roomUserId,inviteUserId,false);
    }
    public static void actionStart(Context context,String trackConst, String roomId, boolean needPwd, String roomUserId, String inviteUserId,boolean isTourist) {
        if (HnPrefUtils.getBoolean(HnConstants.Setting.IS_IN_CALL_VOICE, false)) {
            HnToastUtils.showCenterToast("当前正在通话中，结束通话再来吧");
            return;
        }

        //TODO:不直接获取权限
        HnAppManager.getInstance().finishActivity(LiveRoomActivity.class);
        HnAppManager.getInstance().finishActivity(HnRoomActivity.class);
        context.startActivity(new Intent(context, HnRoomEnterActivity.class)
                .putExtra("roomId", roomId)
                .putExtra("needPwd", needPwd)
                .putExtra("roomUserId", roomUserId)
                .putExtra("isTourist", isTourist)
                .putExtra("trackConst", trackConst)//进房类型
                .putExtra("inviteUserId", inviteUserId));
    }


    public static void luncher(Context context, String roomId, boolean needPwd, String roomUserId, String inviteUserId) {
        if (HnPrefUtils.getBoolean(HnConstants.Setting.IS_IN_CALL_VOICE, false)) {
            HnToastUtils.showCenterToast("当前正在通话中，结束通话再来吧");
            return;
        }
        luncher(context,roomId,needPwd,roomUserId,inviteUserId,false);
    }
    public static void luncher(Context context, String roomId, boolean needPwd, String roomUserId, String inviteUserId,boolean isTourist) {
        if (HnPrefUtils.getBoolean(HnConstants.Setting.IS_IN_CALL_VOICE, false)) {
            HnToastUtils.showCenterToast("当前正在通话中，结束通话再来吧");
            return;
        }
        HnAppManager.getInstance().finishActivity(LiveRoomActivity.class);
        HnAppManager.getInstance().finishActivity(HnRoomActivity.class);
        context.startActivity(new Intent(context, HnRoomEnterActivity.class)
                .putExtra("roomId", roomId)
                .putExtra("needPwd", needPwd)
                .putExtra("roomUserId", roomUserId)
                .putExtra("isTourist", isTourist)
                .putExtra("inviteUserId", inviteUserId));
//        AndPermission.with(context)
//                .runtime()
//                .permission(Permission.Group.MICROPHONE, Permission.Group.STORAGE)
//                .rationale(new RuntimeRationale())
//                .onGranted(new Action<List<String>>() {
//                    @Override
//                    public void onAction(List<String> data) {
//                        if (context == null) return;
//                        if (!checkConnectionOk(HnBaseApplication.getContext())) {
//                            CommDialog.newInstance(context).setClickListen(new CommDialog.OneSelDialog() {
//                                @Override
//                                public void sureClick() {
//
//                                }
//                            }).setContent("网络连接失败，请检查网络是否正常").showDialog();
//                            return;
//                        }
//
//                    }
//                })
//                .onDenied(new Action<List<String>>() {
//                    @Override
//                    public void onAction(List<String> permissions) {
//                        // 这些权限被用户总是拒绝。
//                        if (context == null) return;
//                        HnCheckPermissionUtil.getInstance().showToSettingDialog(context,String.format(HnUiUtils.getString(com.hn.library.R.string.message_permission_always_failed),
//                                TextUtils.join("\n",  Permission.transformText(context, permissions))));
//                    }
//                }).start();

    }

    private View mLoadingView;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (HnPrefUtils.getBoolean(HnConstants.Setting.IS_IN_CALL_VOICE, false)) {
            HnToastUtils.showCenterToast("当前正在通话中，结束通话再来吧");
            finish();
            return;
        }
        mLoadingView = LayoutInflater.from(this).inflate(R.layout.layout_enter_room, null);
        ((FrameLayout)findViewById(android.R.id.content)).addView(mLoadingView);

        HnAppManager.getInstance().addActivity(this);
        HnAppManager.getInstance().finishActivity(HnRoomExitCollectActivity.class);
        HnAppManager.getInstance().finishActivity(HnRoomRecommondDailyActivity.class);
        StatusBarCompat.translucentStatusBar(this, true);
        mRoomId = getIntent().getStringExtra("roomId");
        trackConst = getIntent().getStringExtra("trackConst");
        String roomUserId = getIntent().getStringExtra("roomUserId");
        String inviteUserId = getIntent().getStringExtra("inviteUserId");
        boolean needPwd = getIntent().getBooleanExtra("needPwd", false);
        if (TextUtils.isEmpty(mRoomId)) {
            finish();
            return;
        }
        if (trackConst == null){
            trackConst = "";
        }
        if(Hawk.contains(HnConstants.Setting.ROOM_FLOAT_SERVICE_BEAN)){
            mFloatBean=Hawk.get(HnConstants.Setting.ROOM_FLOAT_SERVICE_BEAN);
        }
        checkSuccess(mRoomId, needPwd, roomUserId, true, inviteUserId);



    }

    /**
     * 显示执行进度状态
     */
    public void showDoing(String TAG, DialogInterface.OnCancelListener listener) {
        if (isFinishing()) {
            return;
        }
        if (mLoadingDialog == null) {
            mLoadingDialog = HnUtils.progressLoading(this, TAG, listener);
        } else {
            if (mLoadingDialog.isShowing()) {
                mLoadingDialog.cancel();
            }
            mLoadingDialog.setTag(TAG);
            mLoadingDialog.setOnCancelListener(listener);
        }
        mLoadingDialog.show();
    }

    /**
     * 隐藏加载状态或执行状态
     */
    public void done() {
        if (mLoadingDialog != null && mLoadingDialog.isShowing()) {
            mLoadingDialog.dismiss();
        }
    }


    //##################################################################   进入房间 #####################################################################


    private void checkSuccess(String roomId, boolean needPwd, String roomUserId, boolean enterOtherRoom, String inviteUserId) {
        if (isFinishing()) return;
        if (TextUtils.isEmpty(roomUserId) || roomUserId.equals(HnUserControl.getInstance().getUserId()) || "S".equals(HnUserControl.getInstance().getUserInfo().getUser_group_flg()))
            needPwd = false;

        if (mFloatBean!=null
                && roomId.equals(mFloatBean.getRoomId())) {
            enterRoomDetail(roomId, true);
        } else {
            if (mFloatBean==null||TextUtils.isEmpty(mFloatBean.getRoomId())) {
                if (needPwd) {
                    enterRoomNeedPwd(roomId, inviteUserId);
                } else {
                    TtZegoInit.getInstance().destroyZGEngine();
                    enterRoom(roomId, null, inviteUserId);
                }
            } else {
                boolean finalNeedPwd = needPwd;
                if (enterOtherRoom) {
                    TtZegoInit.getInstance().destroyZGEngine();
                    OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.USER_PROFILE_LEAVEROOM))
                            .execute(new JsonCallback<BaseResponseModel>() {
                                @Override
                                public void onRequestSuccess(BaseResponseModel model, String response) {
                                    if (isFinishing()) return;
                                    if (finalNeedPwd) {
                                        enterRoomNeedPwd(roomId, inviteUserId);
                                    } else {
                                        enterRoom(roomId, null, inviteUserId);
                                    }
                                }

                                @Override
                                public void onRequestFailure(int errCode, String msg) {
                                    if (isFinishing()) return;
                                    HnToastUtils.showToastShort(msg);
                                    finish();
                                }
                            });
                } else if (needPwd) {
                    enterRoomNeedPwd(roomId, inviteUserId);
                } else {
                    TtZegoInit.getInstance().destroyZGEngine();
                    enterRoom(roomId, null, inviteUserId);
                }


            }

        }
    }

    private void enterRoom(String roomId, String roompPwd, String invite_user_id) {
        if (isFinishing()) return;
        if(mFloatBean!=null) {
            EventBus.getDefault().post(new EventBusBean(0, HnConstants.RoomImMsg.Finish_Room,mFloatBean.getRoomId() ));
        }
//        showDoing("", null);
        HnHashMap map = new HnHashMap();
        map.put("room_id", roomId);
        map.put("client_send_flg", "Y");
        if (!TextUtils.isEmpty(roompPwd)) {
            map.put("room_auth", roompPwd);
        }
        if (!TextUtils.isEmpty(invite_user_id)) {
            map.put(" invite_user_id", invite_user_id);
        }
        OkGo.<TtEnterRoomMessageModel>post(NetConstant.setHttpUrl(HnUrl.LIVE_ROOM_ENTER))
                .params(map)
                .isMultipart(true)
                .execute(new JsonCallback<TtEnterRoomMessageModel>() {
                    @Override
                    public void onRequestSuccess(TtEnterRoomMessageModel model, String response) {
                        if (isFinishing()) return;

                        done();
                        if (model.getD() == null) {
                            HnToastUtils.showToastShort("房间不存在");
                            finish();
                            return;
                        }
                        if(model.getD().getTreasure_float_creen_time()!=null&&!model.getD().getTreasure_float_creen_time().isEmpty()){
                            HnPrefUtils.setString(HnConstants.TREASURE_FLOAT_CREEN_TIME,model.getD().getTreasure_float_creen_time());
                        }
                        model.getD().setInviteUserId(invite_user_id);
                        HnWriteLogSDCard.writeLog("进入房间Success", "roomId=" + roomId, null);
                        if (TtRoomConstans.ROOM_LIVE.equals(model.getD().getRoom_category())){
                            //进入直播间
                            LiveRoomActivity.actionStart(HnRoomEnterActivity.this,trackConst, roomId, model.getD());
                        }else {
                            //进入玩柚房间
                            HnRoomActivity.actionStart(HnRoomEnterActivity.this,trackConst, roomId, model.getD());
                        }
                        finish();
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (isFinishing()) return;
                        done();
                        HnToastUtils.showToastShort(msg);
                        HnWriteLogSDCard.writeLog("进入房间Failure", "roomId=" + roomId + ",errCode=" + errCode + ",msg=" + msg, null);
                        if (HnServiceErrorUtil.ENTER_ROOM_PWD_ERROR == errCode) {
                            enterRoomNeedPwd(roomId, invite_user_id);
                        } else {
                            finish();
                        }
                    }
                });
    }

    private void enterRoomDetail(String roomId, boolean fromFloat) {
        if (isFinishing()) return;
//        showDoing("", null);
        HnHashMap map = new HnHashMap();
        map.put("room_id", roomId);
        OkGo.<TtEnterRoomMessageModel>post(NetConstant.setHttpUrl(HnUrl.LIVE_ROOM_DETAIL))
                .params(map)
                .isMultipart(true)
                .execute(new JsonCallback<TtEnterRoomMessageModel>() {
                    @Override
                    public void onRequestSuccess(TtEnterRoomMessageModel model, String response) {
                        if (isFinishing()) return;

                        done();
                        if (model.getD() == null) {
                            HnToastUtils.showToastShort("房间不存在");
                            finish();
                            return;
                        }
                        HnWriteLogSDCard.writeLog("重新房间Success", "roomId=" + roomId + ",fromFloat=" + fromFloat, null);
                        if (TtRoomConstans.ROOM_LIVE.equals(model.getD().getRoom_category())){
                            //进入直播间
                            LiveRoomActivity.luncher(HnRoomEnterActivity.this, roomId, model.getD(), false, fromFloat);
                        }else {
                            HnRoomActivity.luncher(HnRoomEnterActivity.this, roomId, model.getD(), false, fromFloat);
                        }
                        finish();
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (isFinishing()) return;
                        done();
                        HnWriteLogSDCard.writeLog("重新进入房间Failure", "roomId=" + roomId + ",errCode=" + errCode + ",msg=" + msg, null);
                        HnToastUtils.showToastShort(msg);
                        finish();
                    }
                });
    }

    private void enterRoomNeedPwd(String roomId, String inviteUserId) {
        HnEditChatPwdDialog.newInstance().setOnSureListener(new HnEditChatPwdDialog.OnSureListener() {
            @Override
            public void onSure(String password) {
                enterRoom(roomId, password, inviteUserId);
            }

            @Override
            public void onCancle() {
                finish();
            }
        }).show(getSupportFragmentManager(), "roomPwd");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if(getIntent().getBooleanExtra("isTourist",false)){
            EventBus.getDefault().post(new EventBusBean(0,HnConstants.Setting.TOURIST_FIRST_RECOMMEND_ROOM,""));
        }
        HnAppManager.getInstance().finishActivity(this);
    }
}
