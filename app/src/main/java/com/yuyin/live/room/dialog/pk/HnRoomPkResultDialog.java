package com.yuyin.live.room.dialog.pk;

import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import androidx.fragment.app.FragmentManager;
import androidx.core.content.ContextCompat;
import androidx.appcompat.app.AppCompatDialogFragment;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.coorchice.library.SuperTextView;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.control.HnUserControl;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.fresco.FrescoImageView;
import com.hn.library.utils.HnToastUtils;
import com.yuyin.live.R;
import com.yuyin.live.biz.HnRoomPkBiz;
import com.yuyin.live.room.entity.HnRoomImPkEntity;
import com.yuyin.live.room.model.TtEnterRoomMessageModel;

import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import butterknife.Unbinder;


/**
 * 类描述：PK结果
 * 创建人：刘勇
 * 创建时间：2017/2/22 16:22
 * 修改人：刘勇
 * 修改时间：2017/2/22 16:34
 * 修改备注：
 * Version:  1.0.0
 */

public class HnRoomPkResultDialog extends AppCompatDialogFragment {


    @BindView(R.id.mTvRedNum)
    TextView mTvRedNum;
    @BindView(R.id.mTvBlueNum)
    TextView mTvBlueNum;
    @BindView(R.id.mViewRed)
    View mViewRed;
    @BindView(R.id.mViewBlue)
    View mViewBlue;
    @BindView(R.id.mIvRedHead)
    FrescoImageView mIvRedHead;
    @BindView(R.id.mTvRedName)
    TextView mTvRedName;
    @BindView(R.id.mLlRed)
    LinearLayout mLlRed;
    @BindView(R.id.mIvBlueHead)
    FrescoImageView mIvBlueHead;
    @BindView(R.id.mTvBlueName)
    TextView mTvBlueName;
    @BindView(R.id.mLlBlue)
    LinearLayout mLlBlue;
    @BindView(R.id.mIvRedPkResult)
    ImageView mIvRedPkResult;
    @BindView(R.id.mIvBluePkResult)
    ImageView mIvBluePkResult;
    @BindView(R.id.mTvRedCollect)
    SuperTextView mTvRedCollect;
    @BindView(R.id.mTvBlueCollect)
    SuperTextView mTvBlueCollect;
    @BindView(R.id.mTvAgain)
    TextView mTvAgain;
    private Activity mActivity;
    private static HnRoomPkResultDialog dialog;
    private Unbinder mUnbinder;
    private HnRoomImPkEntity.DataBean mBean;
    private String mCollectFlg, mHostId;
    private String mMyRoomId;//我方房间ID
    private String mOtherRoomId;//我方房间ID
    private HnRoomPkBiz mPkBiz;

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        if (mUnbinder != null) mUnbinder.unbind();
    }

    public static HnRoomPkResultDialog newInstance(HnRoomImPkEntity.DataBean data, String collect_flg,
                                                   TtEnterRoomMessageModel.DBean.RoomSeatBean mHostMessage,
                                                   String mRoomId,
                                                   String mRoomName,
                                                   String mRoomCover) {
        dialog = new HnRoomPkResultDialog();
        Bundle bundle = new Bundle();
        bundle.putParcelable("data", data);
        bundle.putString("collect_flg", collect_flg);
        if (mHostMessage != null && mHostMessage.haveUser()) {
            bundle.putString("hostId", mHostMessage.getUser_id());
        }
        bundle.putString("roomId", mRoomId);
        bundle.putString("roomName", mRoomName);
        bundle.putString("roomCover", mRoomCover);
        dialog.setArguments(bundle);
        return dialog;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        mActivity = getActivity();
    }

    @Override
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        mBean = getArguments().getParcelable("data");
        mCollectFlg = getArguments().getString("collect_flg");
        mHostId = getArguments().getString("hostId");
        mMyRoomId = getArguments().getString("roomId");
        String mRoomName = getArguments().getString("roomName");
        String mRoomCover = getArguments().getString("roomCover");
        mBean = getArguments().getParcelable("data");
        mOtherRoomId = mBean.getPk_room_id();

        View view = View.inflate(mActivity, R.layout.dialog_room_pk_result, null);
        mUnbinder = ButterKnife.bind(this, view);


        mTvRedName.setText(mRoomName);
        FrescoExtKt.setControllerDefStatic( mIvRedHead, mRoomCover);

        mTvBlueName.setText(mBean.getPk_room_name());
        FrescoExtKt.setControllerDefStatic( mIvBlueHead, mBean.getPk_room_cover());

        setProgress(mBean.getMy_value(), mBean.getPk_value());
        setWinState(mBean.getSuccess_room_id());
        if (HnUserControl.getInstance().isMe(mHostId)) {
            mTvBlueCollect.setVisibility(View.GONE);
            mTvRedCollect.setVisibility(View.GONE);
            mTvAgain.setVisibility(View.VISIBLE);
        } else {
            mTvBlueCollect.setVisibility(View.VISIBLE);
            mTvRedCollect.setVisibility(View.VISIBLE);
            mTvAgain.setVisibility(View.GONE);
            setRedCollectState();
            setBlueCollectState();

        }


        Dialog dialog = new Dialog(mActivity, R.style.PXCenterDialog);
        dialog.setContentView(view);
        Window window = dialog.getWindow();
        window.setGravity(Gravity.CENTER);
        WindowManager.LayoutParams params = window.getAttributes();
        params.width = (int) (mActivity.getWindowManager().getDefaultDisplay().getWidth() * 0.86);
        window.setAttributes(params);
        return dialog;
    }

    private void setRedCollectState() {
        if (mTvRedCollect == null) return;
        mTvRedCollect.setEnabled(true);
        mTvRedCollect.setText("N".equals(mCollectFlg) ? "+ 关注" : "已关注");
        mTvRedCollect.setStrokeColor("N".equals(mCollectFlg) ?
                ContextCompat.getColor(getActivity(), R.color.comm_color_follow) :
                ContextCompat.getColor(getActivity(), R.color.comm_color_followed));
        mTvRedCollect.setTextColor("N".equals(mCollectFlg) ?
                ContextCompat.getColor(getActivity(), R.color.comm_color_follow) :
                ContextCompat.getColor(getActivity(), R.color.comm_color_followed));
    }

    private void setBlueCollectState() {
        if (mTvBlueCollect == null) return;
        mTvBlueCollect.setEnabled(true);
        mTvBlueCollect.setText("N".equals(mBean.getPk_room_follow_flg()) ? "+ 关注" : "已关注");
        mTvBlueCollect.setStrokeColor("N".equals(mBean.getPk_room_follow_flg()) ?
                ContextCompat.getColor(getActivity(), R.color.comm_color_follow) :
                ContextCompat.getColor(getActivity(), R.color.comm_color_followed));
        mTvBlueCollect.setTextColor("N".equals(mBean.getPk_room_follow_flg()) ?
                ContextCompat.getColor(getActivity(), R.color.comm_color_follow) :
                ContextCompat.getColor(getActivity(), R.color.comm_color_followed));
    }

    @Override
    public void show(FragmentManager manager, String tag) {
        try {
            //在每个add事务前增加一个remove事务，防止连续的add
            manager.beginTransaction().remove(this).commitAllowingStateLoss();
            super.show(manager, "RoomPkResult");
        } catch (Exception e) {
            //同一实例使用不同的tag会异常,这里捕获一下
            e.printStackTrace();
        }

    }

    public void setProgress(String myNum, String otherNum) {
        if (getActivity() == null || mTvRedNum == null) return;
        mTvRedNum.setText(myNum);
        mTvBlueNum.setText(otherNum);
        float redNum = 0, blueNum = 0;
        try {
            redNum = Float.parseFloat(myNum);
            blueNum = Float.parseFloat(otherNum);
        } catch (Exception e) {
        }
        if (blueNum == 0 && redNum == 0) {
            ((LinearLayout.LayoutParams) mViewRed.getLayoutParams()).weight = 1;
            ((LinearLayout.LayoutParams) mViewBlue.getLayoutParams()).weight = 1;
            return;
        }else if(blueNum < 0 && redNum < 0){
            if(redNum<blueNum){
                if((redNum/blueNum)>20){
                    ((LinearLayout.LayoutParams) mViewRed.getLayoutParams()).weight =  1;
                    ((LinearLayout.LayoutParams) mViewBlue.getLayoutParams()).weight =20 ;
                }else  if((blueNum/redNum)>20){
                    ((LinearLayout.LayoutParams) mViewRed.getLayoutParams()).weight =  20;
                    ((LinearLayout.LayoutParams) mViewBlue.getLayoutParams()).weight =1;
                }else {
                    ((LinearLayout.LayoutParams) mViewRed.getLayoutParams()).weight =  1;
                    ((LinearLayout.LayoutParams) mViewBlue.getLayoutParams()).weight = (redNum/blueNum);
                }
            }else if(redNum>blueNum){
                ((LinearLayout.LayoutParams) mViewBlue.getLayoutParams()).weight =  1;
                if((blueNum/redNum)>20){
                    ((LinearLayout.LayoutParams) mViewBlue.getLayoutParams()).weight =  1;
                    ((LinearLayout.LayoutParams) mViewRed.getLayoutParams()).weight = 20;
                }else  if((redNum/blueNum)>20){
                    ((LinearLayout.LayoutParams) mViewBlue.getLayoutParams()).weight =  20;
                    ((LinearLayout.LayoutParams) mViewRed.getLayoutParams()).weight = 1;
                }else {
                    ((LinearLayout.LayoutParams) mViewBlue.getLayoutParams()).weight =  1;
                    ((LinearLayout.LayoutParams) mViewRed.getLayoutParams()).weight = (blueNum/redNum);
                }
            }else {
                ((LinearLayout.LayoutParams) mViewRed.getLayoutParams()).weight = 1;
                ((LinearLayout.LayoutParams) mViewBlue.getLayoutParams()).weight = 1;
            }
            return;
        }else if(blueNum > 0 && redNum > 0){
            if((redNum/blueNum)>20){
                ((LinearLayout.LayoutParams) mViewBlue.getLayoutParams()).weight = 1;
                ((LinearLayout.LayoutParams) mViewRed.getLayoutParams()).weight =20;
            }else if((blueNum/redNum)>20){
                ((LinearLayout.LayoutParams) mViewBlue.getLayoutParams()).weight = 20;
                ((LinearLayout.LayoutParams) mViewRed.getLayoutParams()).weight =1;
            }else {
                ((LinearLayout.LayoutParams) mViewBlue.getLayoutParams()).weight = 1;
                ((LinearLayout.LayoutParams) mViewRed.getLayoutParams()).weight = (redNum / blueNum);
            }
        }else if(blueNum==0){
            if(redNum>0){
                ((LinearLayout.LayoutParams) mViewRed.getLayoutParams()).weight = 20;
                ((LinearLayout.LayoutParams) mViewBlue.getLayoutParams()).weight =1;
            }else {
                ((LinearLayout.LayoutParams) mViewBlue.getLayoutParams()).weight = 20;
                ((LinearLayout.LayoutParams) mViewRed.getLayoutParams()).weight =1;
            }
        }else if(blueNum<0){
            if(redNum>=0){
                ((LinearLayout.LayoutParams) mViewBlue.getLayoutParams()).weight =1;
                ((LinearLayout.LayoutParams) mViewRed.getLayoutParams()).weight =20;
            }
        }else if(redNum==0){
            if(blueNum>0){
                ((LinearLayout.LayoutParams) mViewBlue.getLayoutParams()).weight = 20;
                ((LinearLayout.LayoutParams) mViewRed.getLayoutParams()).weight =1;
            }else {
                ((LinearLayout.LayoutParams) mViewBlue.getLayoutParams()).weight = 1;
                ((LinearLayout.LayoutParams) mViewRed.getLayoutParams()).weight =20;
            }
        }else if(redNum<0){
            if(blueNum>=0){
                ((LinearLayout.LayoutParams) mViewBlue.getLayoutParams()).weight =20;
                ((LinearLayout.LayoutParams) mViewRed.getLayoutParams()).weight =1;
            }
        }
    }

    private void setWinState(String success_room_id) {
        if (!TextUtils.isEmpty(success_room_id)&&success_room_id.equals(mMyRoomId)) {//我方赢了
            mIvRedPkResult.setImageResource(R.drawable.icon_room_pk_win);
            mLlRed.setBackgroundResource(R.drawable.shape_room_pk_result_win);

            mIvBluePkResult.setImageResource(R.drawable.icon_room_pk_fail);
            mLlBlue.setBackgroundResource(R.drawable.shape_room_pk_result_fail);
        } else if (!TextUtils.isEmpty(success_room_id)&&success_room_id.equals(mOtherRoomId)) {//敌方赢了
            mIvRedPkResult.setImageResource(R.drawable.icon_room_pk_fail);
            mLlRed.setBackgroundResource(R.drawable.shape_room_pk_result_fail);

            mIvBluePkResult.setImageResource(R.drawable.icon_room_pk_win);
            mLlBlue.setBackgroundResource(R.drawable.shape_room_pk_result_win);
        } else {//平局
            mIvRedPkResult.setImageResource(R.drawable.icon_room_pk_tie);
            mLlRed.setBackgroundResource(R.drawable.shape_room_pk_result_tie);

            mIvBluePkResult.setImageResource(R.drawable.icon_room_pk_tie);
            mLlBlue.setBackgroundResource(R.drawable.shape_room_pk_result_tie);
        }
    }


    @OnClick({R.id.mTvAgain, R.id.mTvRedCollect, R.id.mTvBlueCollect})
    public void onViewClicked(View v) {
        switch (v.getId()) {
            case R.id.mTvAgain:
                if (mPkBiz == null) {
                    mPkBiz = new HnRoomPkBiz();
                }
                mTvAgain.setEnabled(false);
                mPkBiz.sendPkInvite(mMyRoomId, mOtherRoomId, HnRoomPkBiz.PK_INVITE_CATEGORY_SELECT, new BaseRequestStateListener() {
                    @Override
                    public void requesting() {
                    }

                    @Override
                    public void requestSuccess(String type, String response, Object obj) {
                        if (mPkBiz == null || mActivity == null || mActivity.isFinishing() || mTvAgain == null) {
                            return;
                        }
                        mTvAgain.setEnabled(true);
                        HnToastUtils.showCenterToast("已发送PK邀请");
                        dismissAllowingStateLoss();
                    }

                    @Override
                    public void requestFail(String type, int code, String msg) {
                        if (mPkBiz == null || mActivity == null || mActivity.isFinishing() || mTvAgain == null) {
                            return;
                        }
                        mTvAgain.setEnabled(true);
                        HnToastUtils.showCenterToast(msg);
                    }
                });
                break;
            case R.id.mTvRedCollect:
                HnUserControl.getInstance().setCollectRoom(mCollectFlg, mMyRoomId, new HnUserControl.OnUserFollowListener() {
                    @Override
                    public void onSuccess(String uid, String state, Object response) {
                        if (getActivity() == null) return;
                        if ("Y".equals(state)) {
                            mCollectFlg = ("N");
                        } else {
                            mCollectFlg = ("Y");
                        }
                        setRedCollectState();

                    }

                    @Override
                    public void onError(int errCode, String msg) {
                        if (getActivity() == null) return;
                        HnToastUtils.showCenterToast(msg);
                        mTvRedCollect.setEnabled(true);
                    }
                });
                break;
            case R.id.mTvBlueCollect:
                if (mBean == null) return;
                mTvBlueCollect.setEnabled(false);
                HnUserControl.getInstance().setCollectRoom(mBean.getPk_room_follow_flg(), mOtherRoomId, new HnUserControl.OnUserFollowListener() {
                    @Override
                    public void onSuccess(String uid, String state, Object response) {
                        if (getActivity() == null) return;
                        if ("Y".equals(state)) {
                            mBean.setPk_room_follow_flg("N");
                        } else {
                            mBean.setPk_room_follow_flg("Y");
                        }
                        setBlueCollectState();
                    }

                    @Override
                    public void onError(int errCode, String msg) {
                        if (getActivity() == null) return;
                        mTvBlueCollect.setEnabled(true);
                        HnToastUtils.showCenterToast(msg);
                    }
                });
                break;
        }
    }

    @Override
    public void onDismiss(DialogInterface dialog) {
        super.onDismiss(dialog);
        if (onPkResultDismiss != null){
            onPkResultDismiss.dismiss();
        }
    }

    private OnPkResultDismiss onPkResultDismiss;
    public HnRoomPkResultDialog setOnPkResultDismiss(OnPkResultDismiss onPkResultDismiss) {
        this.onPkResultDismiss = onPkResultDismiss;
        return this;
    }
    public interface OnPkResultDismiss{
        void dismiss();
    }
}
