package com.yuyin.live.ui.gift.dialog;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;
import androidx.core.content.ContextCompat;
import androidx.appcompat.app.AppCompatDialogFragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.text.Editable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.ForegroundColorSpan;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.coorchice.library.SuperTextView;
import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.config.HnConstants;
import com.hn.library.control.HnAppConfigUtil;
import com.hn.library.control.HnUserControl;
import com.hn.library.dialog.CommDialog;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.network.HnNetworkUtils;
import com.hn.library.recycler.HnLinearLayoutManager;
import com.hn.library.utils.HnServiceErrorUtil;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.utils.HnUtils;
import com.hn.library.fresco.FrescoImageView;
import com.hn.library.view.edit.HnSkinTextView;
import com.hn.library.writelog.HnWriteLogSDCard;
import com.orhanobut.hawk.Hawk;
import com.reslibrarytwo.bean.HnGiftSendSucceccBean;
import com.reslibrarytwo.event.EventBusBean;
import com.reslibrarytwo.event.HnGiftEvent;
import com.yuyin.live.R;
import com.yuyin.live.ui.account.activity.HnRechargeCoinActivity;
import com.yuyin.live.room.adapter.HnRoomMicGiftAdapter;
import com.yuyin.live.room.model.TtEnterRoomMessageModel;
import com.yuyin.live.ui.gift.HnGiftBiz;
import com.yuyin.live.ui.gift.HnOnSendGiftListener;
import com.yuyin.live.ui.gift.HnSendGiftModel;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import butterknife.Unbinder;


/**
 * 类描述：礼物弹窗
 * 创建人：刘勇
 * 创建时间：2017/2/22 16:22
 * 修改人：刘勇
 * 修改时间：2017/2/22 16:34
 * 修改备注：
 * Version:  1.0.0
 */

public class HnGiftWallDialog extends AppCompatDialogFragment implements BaseRequestStateListener {


    @BindView(R.id.mTvSelectAll)
    TextView mTvSelectAll;
    @BindView(R.id.mViewSelect)
    View mViewSelect;
    @BindView(R.id.mRecyclerMic)
    RecyclerView mRecyclerMic;
    @BindView(R.id.mTvCoin)
    HnSkinTextView mTvCoin;
    @BindView(R.id.mTvSend)
    TextView mTvSend;
    @BindView(R.id.mTvSendNum)
    EditText mTvSendNum;
    @BindView(R.id.mLlPer)
    LinearLayout mLlPer;
    @BindView(R.id.mRlMic)
    RelativeLayout mRlMic;
    @BindView(R.id.mLlUser)
    LinearLayout mLlUser;
    @BindView(R.id.mIvUserHead)
    FrescoImageView mIvUserHead;
    @BindView(R.id.mTvUserName)
    TextView mTvUserName;
    @BindView(R.id.mRlMicAll)
    RelativeLayout mRlMicAll;
    @BindView(R.id.mTvDay)
    TextView mTvDay;
    @BindView(R.id.mTvNeedCoin)
    TextView mTvNeedCoin;
    @BindView(R.id.mIvGift)
    FrescoImageView mIvGift;
    @BindView(R.id.mTvGiftName)
    TextView mTvGiftName;
    @BindView(R.id.mTvGiftCoin)
    TextView mTvGiftCoin;
    @BindView(R.id.mTvWall)
    SuperTextView mTvWall;
    @BindView(R.id.mEtContent)
    EditText mEtContent;


    private BaseActivity mActivity;
    private static HnGiftWallDialog sDialog;
    private String mRoomOrPostId, mUserId, mUserName, mUserAvater;
    private HnGiftSendNumPopWindow mNumPopWindow;
    private long mSendNum = 1;//送出礼物数量
    private int mSendUserNum = 1;//送礼人数

    private List<String> mSelectUserId = new ArrayList<>();

    private List<TtEnterRoomMessageModel.DBean.RoomSeatBean> mMicData = new ArrayList<>();
    private HnRoomMicGiftAdapter mMicAdapter;

    private HnGiftBiz mGiftBiz;
    private boolean mSelectAllMic = false;
    private boolean mPublicChat = false;//公聊大厅送礼
    private boolean mInRoom = false;//是否在房间
    private HnGiftEvent mSelectGift;//选中的礼物
    private String mSendType = HnGiftDialog.SendUser;

    private Unbinder mUnbinder;
    private String mWallContent;

    public static HnGiftWallDialog newInstance(String roomOrPostId, String userId, String name, String avater,
                                               ArrayList<TtEnterRoomMessageModel.DBean.RoomSeatBean> mAllMicUserData, String sendType,
                                               boolean publicChat, boolean inRoom, HnGiftEvent event) {
        if (sDialog == null) {
            sDialog = new HnGiftWallDialog();
        }
        Bundle bundle = new Bundle();
        bundle.putString("roomOrPostId", roomOrPostId);
        bundle.putString("userId", userId);
        bundle.putString("name", name);
        bundle.putString("avater", avater);
        bundle.putString("sendType", sendType);
        bundle.putBoolean("publicChat", publicChat);
        bundle.putBoolean("inRoom", inRoom);
        bundle.putParcelable("event", event);
        bundle.putParcelableArrayList("micSeat",  mAllMicUserData);
        sDialog.setArguments(bundle);

        return sDialog;
    }


    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }
        setStyle(DialogFragment.STYLE_NO_TITLE, R.style.BottomDialogTranslucent);
        mActivity = (BaseActivity) getActivity();
    }


    @Override
    public void onDestroyView() {
        super.onDestroyView();
        if (mUnbinder != null) mUnbinder.unbind();
        EventBus.getDefault().unregister(this);
    }

    @Nullable
    @Override
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        getDialog().setCanceledOnTouchOutside(true);
        mGiftBiz = new HnGiftBiz(mActivity);
        mGiftBiz.setListener(this);
        mRoomOrPostId = getArguments().getString("roomOrPostId");
        mUserId = getArguments().getString("userId");
        mUserName = getArguments().getString("name");
        mUserAvater = getArguments().getString("avater");
        mSendType = getArguments().getString("sendType");
        mPublicChat = getArguments().getBoolean("publicChat", false);
        mInRoom = getArguments().getBoolean("inRoom", false);
        mSelectGift = getArguments().getParcelable("event");
        clearCacheData();
        if(Hawk.contains(HnConstants.Setting.Gift_Num_Select_Save)){
//            mSendNum=Hawk.get(HnConstants.Setting.Gift_Num_Select_Save,1);
        }

        View view = inflater.inflate(R.layout.dialog_gift_wall, container);
        mUnbinder = ButterKnife.bind(this, view);
        if (HnGiftDialog.SendRoomMic.equals(mSendType)) {
            if (getArguments().getParcelableArrayList("micSeat") != null)
                mMicData.addAll(getArguments().getParcelableArrayList("micSeat"));

//            if (mMicData.size() > 0 && "0".equals(mMicData.get(0).getRoom_seat_number())) {
////
//                if (mMicData.size() == 1) {
//                    mMicData.get(0).setCheck(true);
//                    mSelectAllMic = true;
//                    mViewSelect.setVisibility(mSelectAllMic ? View.VISIBLE : View.GONE);
//                    mTvSelectAll.setBackgroundResource(mSelectAllMic ? R.drawable.shape_gift_mic_select : R.drawable.shape_gift_mic_unselect);
//                }
//            } else {
            mSendUserNum = 0;
//            }
            mRlMic.setVisibility(View.VISIBLE);
            mLlUser.setVisibility(View.GONE);
            initAdapterMic();

            for (TtEnterRoomMessageModel.DBean.RoomSeatBean bean : mMicData) {
                if (!bean.isCheck()) {
                    mSelectAllMic = false;
                } else {
                    mSendUserNum++;
                }
            }
            if (mSendUserNum == mMicData.size()) mSelectAllMic = true;
            mViewSelect.setVisibility(mSelectAllMic ? View.VISIBLE : View.GONE);
            mTvSelectAll.setBackgroundResource(mSelectAllMic ? R.drawable.shape_gift_mic_select : R.drawable.shape_gift_mic_unselect);
            mMicAdapter.selectAllMic(mSelectAllMic);

        } else {
            mRlMic.setVisibility(View.GONE);
            mLlUser.setVisibility(View.VISIBLE);
            mTvUserName.setText(mUserName);
            FrescoExtKt.setControllerDefUrl(mIvUserHead, mUserAvater);
        }
        setNeedPrice();
        setUserCoin(HnUserControl.getInstance().getUserCoin());
        if (mTvSendNum != null) mTvSendNum.setText( String.valueOf(mSendNum));
        return view;
    }


    @Override
    public void onViewCreated(View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        mTvSendNum.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {

            }

            @Override
            public void afterTextChanged(Editable s) {
                if (TextUtils.isEmpty(s.toString())) {
                    mSendNum = 0;
                } else {
                    mSendNum = Long.parseLong(s.toString());
                }
            }
        });
        setMessage();
    }

    private SpannableString mSpannableString;

    private void setNeedPrice() {
        long price = (long) (mSendUserNum * 1 * Double.parseDouble(mSelectGift.getGiftCoin()));
        if (mTvNeedCoin != null) {
            mSpannableString = new SpannableString("需花费" + price + HnAppConfigUtil.getCoinName());
            mSpannableString.setSpan(new ForegroundColorSpan(ContextCompat.getColor(getActivity(),
                    R.color.comm_text_color_main)), 3, (price+"").length()+3, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
            mTvNeedCoin.setText(mSpannableString);
        }
    }

    private void setMessage() {
        mTvDay.setText(String.format(HnUiUtils.getString(R.string.wall_show_day), mSelectGift.getWallShowDay()));
        FrescoExtKt.setControllerOriginal(mIvGift, mSelectGift.getGiftImage());
        mTvWall.setVisibility(View.VISIBLE);
        mTvGiftCoin.setText(mSelectGift.getGiftCoin() + HnAppConfigUtil.getmConfihBean().getCoin_name());
        mTvGiftName.setText(mSelectGift.getGiftName());
    }

    @Override
    public void onStart() {
        super.onStart();

        Window window = getDialog().getWindow();
        WindowManager.LayoutParams params = window.getAttributes();
        params.width = WindowManager.LayoutParams.MATCH_PARENT;
        params.height = WindowManager.LayoutParams.WRAP_CONTENT;
        params.gravity = Gravity.BOTTOM;

        window.setAttributes(params);
    }


    private void sendGift() {
        try {
            if (getActivity() == null) return;
//            if (mSendNum == 0) {
                mSendNum = 1;
//            }

            if (HnNetworkUtils.NETWORK_NONE == HnNetworkUtils.getNetWorkState(mActivity)) {
                HnToastUtils.showCenterToast("网络已断开,请先链接网络");
                return;
            }
            if (mSelectGift == null || TextUtils.isEmpty(mSelectGift.getGiftId())) {
                HnToastUtils.showCenterToast("请选择礼物");
                return;
            }

            if (!HnUserControl.getInstance().userCoinEnough(mSelectGift.getGiftCoin())) {
                toRecharge();
                return;
            }
            if (!HnUserControl.getInstance().userCoinEnough((Double.parseDouble(mSelectGift.getGiftCoin()) * mSendNum * mSendUserNum) + "")) {
                toRecharge();
                return;
            }


            toSendGift();
        } catch (Exception e) {
        }


    }

    private void toSendGift() {
        if (mSelectGift == null) return;
        mWallContent=mEtContent.getText().toString();
        if(TextUtils.isEmpty(mWallContent)){
            mWallContent="爱在不言中...";
        }
        if (HnGiftDialog.SendRoomUser.equals(mSendType)) {
//            if (HnUserControl.getInstance().isMe(mUserId)) {
//                HnToastUtils.showCenterToast(HnUiUtils.getString(R.string.do_not_buy_gift_to_me));
//                return;
//            }
            mGiftBiz.sendGift(mRoomOrPostId, mSelectGift.getGiftId(), mUserId, mSendNum, mSendType,  mWallContent,mPublicChat);
        } else if (HnGiftDialog.SendRoomMic.equals(mSendType)) {
            mSelectUserId.clear();
            for (TtEnterRoomMessageModel.DBean.RoomSeatBean bean : mMicData) {
                if (mSelectAllMic || bean.isCheck()) {
                    mSelectUserId.add(bean.getUser_id());
                }
            }
            if (mSelectUserId.size() == 0) {
                if (mMicData.size() != 0) {
                    HnToastUtils.showCenterToast(HnUiUtils.getString(R.string.please_select_send_user));
                } else {
                    HnToastUtils.showCenterToast(HnUiUtils.getString(R.string.please_select_send_no_user));
                    dialogDismiss();
                }
                return;
            }
            mGiftBiz.sendGift(mRoomOrPostId, mSelectGift.getGiftId(), TextUtils.join(",", mSelectUserId),
                    mSendNum, mSendType, mWallContent, mPublicChat);
        } else {
//            if (HnUserControl.getInstance().isMe(mUserId)) {
//                HnToastUtils.showCenterToast(HnUiUtils.getString(R.string.do_not_buy_gift_to_me));
//                return;
//            }
            mGiftBiz.sendGift(null, mSelectGift.getGiftId(), mUserId, mSendNum, mSendType,mWallContent, mPublicChat);
        }
    }

    private void toRecharge() {
        toRecharge(null);
    }

    private void toRecharge(String msg) {
        CommDialog.newInstance(mActivity).setClickListen(new CommDialog.TwoSelDialog() {
            @Override
            public void leftClick() {

            }

            @Override
            public void rightClick() {
                mActivity.startActivity(new Intent(mActivity, HnRechargeCoinActivity.class));
            }
        }).setCanceledOnOutside(false)
                .setContent(HnServiceErrorUtil.getUserCoinNotEnoughDialogContent(
                        HnServiceErrorUtil.USER_COIN_NOT_ENOUGH,
                        msg,
                        String.format(HnUiUtils.getString(R.string.user_coin_not_send_gift_to_recharge), HnAppConfigUtil.getmConfihBean().getCoin_name())))
                .setRightText(HnUiUtils.getString(R.string.go_to_recharge)).showDialog();


    }

    private void initAdapterMic() {

        mRecyclerMic.setLayoutManager(new HnLinearLayoutManager(mActivity, LinearLayoutManager.HORIZONTAL, false));
        mMicAdapter = new HnRoomMicGiftAdapter(mMicData);
        mRecyclerMic.setAdapter(mMicAdapter);
        mMicAdapter.setOnItemClickListener((adapter, view, position) -> {
            if (position >= mMicData.size()) return;
            mMicData.get(position).setCheck(!mMicData.get(position).isCheck());
            boolean isAll = true;
            mSendUserNum = 0;
            for (TtEnterRoomMessageModel.DBean.RoomSeatBean bean : mMicData) {
                if (!bean.isCheck()) {
                    isAll = false;
                } else {
                    mSendUserNum++;
                }
            }
            mSelectAllMic = isAll;
            mViewSelect.setVisibility(mSelectAllMic ? View.VISIBLE : View.GONE);
            mTvSelectAll.setBackgroundResource(mSelectAllMic ? R.drawable.shape_gift_mic_select : R.drawable.shape_gift_mic_unselect);
            mMicAdapter.selectAllMic(mSelectAllMic);

            setNeedPrice();
        });
    }

    private void updateAdapterMic(ArrayList<TtEnterRoomMessageModel.DBean.RoomSeatBean> mMicData) {
        if (mMicAdapter != null) {
            boolean isAll = true;
            mSendUserNum = 0;

            for (TtEnterRoomMessageModel.DBean.RoomSeatBean bean : mMicData) {
                boolean isCheck = isExists(bean.getUser_id());
                if (!isCheck) {
                    isAll = false;
                } else {
                    bean.setCheck(true);
                    mSendUserNum++;
                }
            }
            mSelectAllMic = isAll;
            mViewSelect.setVisibility(mSelectAllMic ? View.VISIBLE : View.GONE);
            mTvSelectAll.setBackgroundResource(mSelectAllMic ? R.drawable.shape_gift_mic_select : R.drawable.shape_gift_mic_unselect);

            mMicAdapter.updateDate(mMicData, isAll);
            setNeedPrice();
        }
    }

    private boolean isExists(String id) {
        if (TextUtils.isEmpty(id)) return false;
        for (TtEnterRoomMessageModel.DBean.RoomSeatBean item : mMicData) {
            if (id.equals(item.getUser_id())) {
                return true;
            }
        }
        return false;
    }

    private void setUserCoin(String coin) {
        if (getActivity() == null) return;
        if (mTvCoin == null) return;
        mTvCoin.setText(HnUtils.setTwoPoint(coin));
    }

    @OnClick({R.id.mRlMicAll, R.id.mTvToRecharge, R.id.mIvSelectNum, R.id.mTvSend,R.id.mTvCancel})
    public void onViewClicked(View view) {
        switch (view.getId()) {
            case R.id.mTvCancel:
                dialogDismiss();
                break;
            case R.id.mTvSend:
                sendGift();
                break;
            case R.id.mRlMicAll:
                if (mMicData.size() < 0) return;
                mSelectAllMic = !mSelectAllMic;
                if (mSelectAllMic) {
                    mSendUserNum = mMicData.size();
                    for (int i = 0; i < mMicData.size(); i++) {
                        mMicData.get(i).setCheck(true);
                    }
                } else {
                    mSendUserNum = 0;
                   /* for (TtEnterRoomMessageModel.DBean.RoomSeatBean bean : mMicData) {
                        if (bean.isCheck()) {
                            mSendUserNum++;
                        }
                    }*/
                    for (int i = 0; i < mMicData.size(); i++) {
                        mMicData.get(i).setCheck(false);
                    }
                }
                mViewSelect.setVisibility(mSelectAllMic ? View.VISIBLE : View.GONE);
                mTvSelectAll.setBackgroundResource(mSelectAllMic ? R.drawable.shape_gift_mic_select : R.drawable.shape_gift_mic_unselect);
                mMicAdapter.selectAllMic(mSelectAllMic);

                setNeedPrice();
                break;
            case R.id.mTvToRecharge:
                mActivity.startActivity(new Intent(mActivity, HnRechargeCoinActivity.class));
                break;
            case R.id.mIvSelectNum:
                showPopWindow(view);
                break;

        }
    }


    private void showPopWindow(View view) {
        if (mNumPopWindow == null) {
            mNumPopWindow = new HnGiftSendNumPopWindow(getActivity(), mSendNum);
            mNumPopWindow.setOnItemClickListener(new HnGiftSendNumPopWindow.OnItemClickListener() {
                @Override
                public void itemClick(int num) {
                    mSendNum = num;
                    if (mTvSendNum != null) mTvSendNum.setText(num + "");
                    setNeedPrice();
                }
            });
        }
        mNumPopWindow.resetType(mSendNum);
        mNumPopWindow.showUp(view, mLlPer.getMeasuredHeight());
    }

    @Override
    public void requesting() {
        setSendButtonState(false);
    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {

        if (HnGiftBiz.GiftSend.equals(type)) {
            mSendNum = 1;
            setSendButtonState(true);
            HnSendGiftModel model = (HnSendGiftModel) obj;
            if (!TextUtils.isEmpty(model.getD().getUser_coin())) {
                HnUserControl.getInstance().setUserCoin(model.getD().getUser_coin());
            }
            if (!TextUtils.isEmpty(model.getD().getUser_score())) {
                HnUserControl.getInstance().setUserScore(model.getD().getUser_score());
            }
            setUserCoin(HnUserControl.getInstance().getUserCoin());

            HnWriteLogSDCard.writeLog("赠送礼物成功", "giftId=" + model.getD().getGift_id(), null);

            if (mSendListener != null)
                mSendListener.onSuccess(new HnGiftSendSucceccBean(model.getD().getGift_id(), model.getD().getGift_name(),
                        model.getD().getGift_logo(), model.getD().getGift_number(), model.getD().getRich_exp(), model.getD().getCharm_exp(),model.getD().getGift_source()));
            HnToastUtils.showToastShort("表白发送成功");
            dialogDismiss();
        }
    }
    private HnOnSendGiftListener mSendListener;

    public HnGiftWallDialog setOnSendGiftListener(HnOnSendGiftListener mListener) {
        this.mSendListener = mListener;
        return this;
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (getActivity() == null) return;
        if (HnGiftBiz.GiftSend.equals(type)) {
            setSendButtonState(true);
            if (HnServiceErrorUtil.USER_COIN_NOT_ENOUGH == code) {
                toRecharge(msg);
            } else {
                HnToastUtils.showBottomToast(msg);
            }
            setUserCoin(HnUserControl.getInstance().getUserCoin());
        }
    }

    /**
     * 赠送时设置是否可点击
     *
     * @param enabled
     */
    private void setSendButtonState(boolean enabled) {
        if (getActivity() == null) return;
        if (mTvSend != null) mTvSend.setEnabled(enabled);
        try {
            if (enabled) {
                if (mTvSendNum != null)
                    mSendNum = Long.parseLong(mTvSendNum.getText().toString());
            }
        } catch (Exception e) {
        }
    }


    @Subscribe(threadMode = ThreadMode.MAIN)
    public synchronized void micSeatNumUpdate(EventBusBean bean) {
        if (HnConstants.RoomImMsg.Room_Seat_SendALL_Update.equals(bean.getType())) {
            updateAdapterMic((ArrayList<TtEnterRoomMessageModel.DBean.RoomSeatBean>) bean.getObj());
        }
    }

    @Override
    public void show(FragmentManager manager, String tag) {
        try {
            //在每个add事务前增加一个remove事务，防止连续的add
            if (sDialog != null && sDialog.getDialog() != null && sDialog.getDialog().isShowing()) {
            } else {
                manager.beginTransaction().remove(this).commitAllowingStateLoss();
                super.show(manager, "giftWall");
            }
        } catch (Exception e) {
            //同一实例使用不同的tag会异常,这里捕获一下
            e.printStackTrace();
        }
    }



    @Override
    public void onDismiss(DialogInterface dialog) {
        super.onDismiss(dialog);
        sDialog = null;
    }

    private void clearCacheData() {
        mSelectUserId.clear();
        mSelectAllMic = false;
        mMicData.clear();
        mSendNum = 1;
        mSendUserNum = 1;

    }

    /**
     * dialog消失
     */
    private void dialogDismiss() {
        if (getActivity() == null) return;
        if (sDialog != null) {
            sDialog.dismissAllowingStateLoss();
            sDialog = null;
        }
    }

    @Override
    public void onResume() {
        super.onResume();
        setUserCoin(HnUserControl.getInstance().getUserCoin());
    }


}
