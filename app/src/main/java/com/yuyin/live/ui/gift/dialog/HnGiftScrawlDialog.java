package com.yuyin.live.ui.gift.dialog;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import androidx.appcompat.app.AppCompatDialogFragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.request.target.SimpleTarget;
import com.bumptech.glide.request.transition.Transition;
import com.google.gson.Gson;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.config.HnConstants;
import com.hn.library.config.NetConstant;
import com.hn.library.control.HnAppConfigUtil;
import com.hn.library.control.HnUserControl;
import com.hn.library.dialog.CommDialog;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.fresco.FrescoImageView;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.network.HnNetworkUtils;
import com.hn.library.recycler.HnMeaRecyclerView;
import com.hn.library.recycler.HnLinearLayoutManager;
import com.hn.library.utils.HnDimenUtil;
import com.hn.library.utils.HnServiceErrorUtil;
import com.hn.library.utils.HnSystemUtils;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.utils.HnUtils;
import com.hn.library.view.edit.HnSkinTextView;
import com.hn.library.view.indicator.CirclePageIndicator;
import com.orhanobut.hawk.Hawk;
import com.reslibrarytwo.bean.HnGiftDownBean;
import com.reslibrarytwo.bean.HnGiftScrawlSendBean;
import com.reslibrarytwo.event.EventBusBean;
import com.reslibrarytwo.event.HnGiftEvent;
import com.reslibrarytwo.model.HnGiftListModel;
import com.reslibrarytwo.model.HnGiftScrawlModel;
import com.yuyin.live.R;
import com.yuyin.live.ui.account.activity.HnRechargeCoinActivity;
import com.yuyin.live.ui.gift.HnGiftBiz;
import com.yuyin.live.ui.gift.HnSendGiftModel;
import com.yuyin.live.ui.gift.adapter.HnGiftAdapter;
import com.yuyin.live.ui.gift.biganim.scrawl.GraffitiDrawView;
import com.yuyin.live.ui.gift.biganim.scrawl.GraffitiPosition;
import com.yuyin.live.room.adapter.HnRoomMicGiftAdapter;
import com.yuyin.live.room.model.TtEnterRoomMessageModel;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import butterknife.Unbinder;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;


/**
 * 类描述：礼物弹窗
 * 创建人：刘勇
 * 创建时间：2017/2/22 16:22
 * 修改人：刘勇
 * 修改时间：2017/2/22 16:34
 * 修改备注：
 * Version:  1.0.0
 */

public class HnGiftScrawlDialog extends AppCompatDialogFragment implements BaseRequestStateListener {
    public static final int ScrawlW_H = 36;

    @BindView(R.id.mTvSelectAll)
    TextView mTvSelectAll;
    @BindView(R.id.mViewSelect)
    View mViewSelect;
    @BindView(R.id.mRecyclerMic)
    RecyclerView mRecyclerMic;
    @BindView(R.id.mTvCoin)
    HnSkinTextView mTvCoin;
    @BindView(R.id.mTvToRecharge)
    TextView mTvToRecharge;
    @BindView(R.id.mTvSend)
    TextView mTvSend;
    @BindView(R.id.mRlMic)
    RelativeLayout mRlMic;
    @BindView(R.id.mLlUser)
    LinearLayout mLlUser;
    @BindView(R.id.mIvUserHead)
    FrescoImageView mIvUserHead;
    @BindView(R.id.mTvUserName)
    TextView mTvUserName;


    @BindView(R.id.mVpBackpack)
    ViewPager mViewPager;
    @BindView(R.id.mIndicatorBackpack)
    CirclePageIndicator mIndicator;
    @BindView(R.id.mLoadingLayout)
    HnLoadingLayout mLoadingLayout;
    @BindView(R.id.mGraffitiDrawView)
    GraffitiDrawView mGraffitiDrawView;
    @BindView(R.id.mTvHint)
    TextView mTvHint;
    @BindView(R.id.mTvNeedNum)
    TextView mTvNeedNum;


    private Activity mActivity;
    private static HnGiftScrawlDialog sDialog;
    private String mRoomOrPostId, mUserId, mUserName, mUserAvater, mSelectId;
    private long mSendNum = 1;//送出礼物数量
    private int mSendUserNum = 1;//送礼人数
    private List<String> mSelectUserId = new ArrayList<>();
    private List<TtEnterRoomMessageModel.DBean.RoomSeatBean> mMicData = new ArrayList<>();
    private HnRoomMicGiftAdapter mMicAdapter;

    private HnGiftBiz mGiftBiz;
    private boolean mSelectAllMic = false;
    private boolean mGetServerData = false;
    private HnGiftEvent mSelectGift;//选中的礼物
    private String mSendType = HnGiftDialog.SendUser;
    private List<GraffitiPosition> mPoints = new ArrayList<>();

    private List<List<HnGiftListModel.DBean.GiftBean.ItemsBean>> mPageLists = new ArrayList<>();
    private ViewPagerAdapter mPagerAdapter;
    private long mNeedPrice = 0;
    private Unbinder mUnbinder;

    public static HnGiftScrawlDialog newInstance(String roomOrPostId, String userId, String name, String avater,
                                                 ArrayList<TtEnterRoomMessageModel.DBean.RoomSeatBean> mAllMicUserData, String sendType,
                                                 boolean publicChat, String giftId) {
        if (sDialog == null) {
            sDialog = new HnGiftScrawlDialog();
        }
        Bundle bundle = new Bundle();
        bundle.putString("roomOrPostId", roomOrPostId);
        bundle.putString("userId", userId);
        bundle.putString("name", name);
        bundle.putString("avater", avater);
        bundle.putString("sendType", sendType);
        bundle.putString("giftId", giftId);
        bundle.putBoolean("publicChat", publicChat);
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
        mActivity = getActivity();
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        EventBus.getDefault().unregister(this);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        if (mUnbinder != null) mUnbinder.unbind();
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
        mSelectId = getArguments().getString("giftId");
        clearCacheData();

        View view = inflater.inflate(R.layout.dialog_gift_scrawl, container);
        mUnbinder = ButterKnife.bind(this, view);
        mLoadingLayout.setEmptyText("背包暂时没有礼物哦~");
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
            changePrice();

        } else {
            mRlMic.setVisibility(View.GONE);
            mLlUser.setVisibility(View.VISIBLE);
            mTvUserName.setText(mUserName);
            FrescoExtKt.setControllerDefUrl(mIvUserHead, mUserAvater);
        }
        setUserCoin(HnUserControl.getInstance().getUserCoin());


        HnGiftScrawlModel.DBean bean = Hawk.get(HnGiftDownBean.GIFT_LIST_SCRAWL_DATA);
        if (bean == null || bean.getList() == null || bean.getList().size() < 1) {
            mGetServerData = true;
            mGiftBiz.getScrawlGiftIndex();
        } else {
            mGetServerData = false;
            initTab(bean);
            mGiftBiz.getScrawlGiftIndex();
        }
        mGraffitiDrawView.setVisibility(View.VISIBLE);
        return view;
    }

    @Override
    public void onViewCreated(View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        mGraffitiDrawView.setOnPointsChanged(new Function1<ArrayList<GraffitiPosition>, Unit>() {
            @Override
            public Unit invoke(ArrayList<GraffitiPosition> graffitiPositions) {
                mPoints.clear();
                mPoints.addAll(graffitiPositions);
                changePrice();
                return null;
            }
        });
    }

    @SuppressLint("CheckResult")
    private synchronized void changePrice() {
        if (mPoints.size() >= 10) {
            mTvHint.setVisibility(View.GONE);
            try {
                Observable.just(mPoints)
                        .map(graffitiPositions -> {
                            long price = 0;
                            ListIterator<GraffitiPosition> iterator = graffitiPositions.listIterator();

                            while (iterator.hasNext()) {
                                GraffitiPosition next = iterator.next();
                                if (next != null && next.getGift() != null && !TextUtils.isEmpty(next.getGift().getGiftCoin())) {
                                    if (mSendUserNum == 0) {
                                        price = (long) (price + 1 * Double.parseDouble(next.getGift().getGiftCoin()));
                                    } else {
                                        price = (long) (price + mSendUserNum * Double.parseDouble(next.getGift().getGiftCoin()));
                                    }
                                }

                            }
                          /*  for (GraffitiPosition bean : graffitiPositions) {
                                if (mSendUserNum == 0) {
                                    price = (long) (price + 1 * Double.parseDouble(bean.getGift().getGiftCoin()));
                                } else {
                                    price = (long) (price + mSendUserNum * Double.parseDouble(bean.getGift().getGiftCoin()));
                                }
                            }*/
                            return price;
                        })
                        .observeOn(AndroidSchedulers.mainThread())
                        .subscribeOn(Schedulers.io())
                        .subscribe(new Consumer<Long>() {
                            @Override
                            public void accept(Long price) {
                                mNeedPrice = Long.valueOf(price);
                                if (mTvNeedNum != null)
                                    mTvNeedNum.setText("需花费" + price + "个" + HnAppConfigUtil.getCoinName());
                            }
                        });
            } catch (Exception e) {
            }
        } else if (mPoints.size() > 0) {
            mTvHint.setVisibility(View.GONE);
            mTvNeedNum.setText("礼物数量需不少于10个");
        } else {
            mTvHint.setVisibility(View.VISIBLE);
            mTvNeedNum.setText("礼物数量需不少于10个");
        }


    }

    private void getGiftBitmap(boolean update) {
        Glide.with(getActivity())
                .asBitmap()
                .load(NetConstant.setImageUriMid(mSelectGift.getGiftImage()))
                .diskCacheStrategy(DiskCacheStrategy.ALL)
                .centerCrop()
                .override(HnDimenUtil.dp2px(HnUiUtils.getContext(), ScrawlW_H), HnDimenUtil.dp2px(HnUiUtils.getContext(), ScrawlW_H))
                .into(new SimpleTarget<Bitmap>(HnDimenUtil.dp2px(HnUiUtils.getContext(), ScrawlW_H), HnDimenUtil.dp2px(HnUiUtils.getContext(), ScrawlW_H)) {
                    @Override
                    public void onResourceReady(@NonNull Bitmap resource, @Nullable Transition<? super Bitmap> transition) {
                        if (mActivity == null || getActivity() == null || isDetached()) return;
                        if (mPagerAdapter != null && update) {
                            mPagerAdapter.updateSelected(mSelectGift.getGiftId());
                        }
                        mGraffitiDrawView.setPicBitmap(resource, mSelectGift);
                    }
                });
    }

    @Override
    public void onStart() {
        super.onStart();
        Window window = getDialog().getWindow();
        WindowManager.LayoutParams params = window.getAttributes();
        params.width = WindowManager.LayoutParams.MATCH_PARENT;
        params.height = WindowManager.LayoutParams.MATCH_PARENT;
        params.gravity = Gravity.BOTTOM;
        window.setAttributes(params);
    }


    private void sendGift() {
        try {
            if (getActivity() == null) return;
            if (mSendNum == 0) {
                mSendNum = 1;
            }
            if (HnNetworkUtils.NETWORK_NONE == HnNetworkUtils.getNetWorkState(mActivity)) {
                HnToastUtils.showCenterToast("网络已断开,请先链接网络");
                return;
            }
            if (mSendUserNum == 0) {
                HnToastUtils.showCenterToast(HnUiUtils.getString(R.string.please_select_send_user));
                return;
            }
            if (mPoints.size() < 10) {
                HnToastUtils.showCenterToast("请绘制至少10个礼物");
                return;
            }
            if (!HnUserControl.getInstance().userCoinEnough(mNeedPrice + "")) {
                toRecharge();
                return;
            }
            toSendGift();
        } catch (Exception e) {
        }
    }

    private Gson mGson;
    private List<HnGiftScrawlSendBean> mSendData = new ArrayList<>();

    private void toSendGift() {
        mSendData.clear();
        for (GraffitiPosition bean : mPoints) {
            HnGiftListModel.DBean.GiftBean.ItemsBean itemsBean = new HnGiftListModel.DBean.GiftBean.ItemsBean();
            itemsBean.setGift_coin(bean.getGift().getGiftCoin());
            itemsBean.setGift_id(bean.getGift().getGiftId());
            itemsBean.setGift_name(bean.getGift().getGiftName());
            itemsBean.setGift_logo(bean.getGift().getGiftImage());
            mSendData.add(new HnGiftScrawlSendBean(bean.getX(), bean.getY(), itemsBean));
        }
        if (mSendData.size() > 0) {
            mSendData.get(0).setH(HnSystemUtils.getScreenH(mActivity));
            mSendData.get(0).setW(HnSystemUtils.getScreenW(mActivity));
        }
        if (mGson == null) mGson = new Gson();

        if (HnGiftDialog.SendRoomUser.equals(mSendType)) {
//            if (HnUserControl.getInstance().isMe(mUserId)) {
//
//                HnToastUtils.showBottomToast(HnUiUtils.getString(R.string.do_not_buy_gift_to_me));
//                return;
//            }
            mGraffitiDrawView.setVisibility(View.GONE);
            mGiftBiz.sendGift(mRoomOrPostId, mUserId, mGson.toJson(mSendData),mSendType);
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
            mGraffitiDrawView.setVisibility(View.GONE);
            mGiftBiz.sendGift(mRoomOrPostId, TextUtils.join(",", mSelectUserId), mGson.toJson(mSendData),mSendType);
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

            changePrice();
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
            changePrice();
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

    @OnClick({R.id.mRlMicAll, R.id.mTvToRecharge, R.id.mTvSend, R.id.mTvCancel, R.id.mIvCheXiao, R.id.mIvDelete})
    public void onViewClicked(View view) {
        switch (view.getId()) {
            case R.id.mIvDelete:
                mGraffitiDrawView.clear();
                break;
            case R.id.mIvCheXiao:
                mGraffitiDrawView.revocation();
                break;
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
                changePrice();
                break;
            case R.id.mTvToRecharge:
                mActivity.startActivity(new Intent(mActivity, HnRechargeCoinActivity.class));
                break;


        }
    }


    @Override
    public void requesting() {
        setSendButtonState(false);
    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (HnGiftBiz.GiftSendScrawl.equals(type)) {
            mSendNum = 1;
            setSendButtonState(true);
            HnSendGiftModel model = (HnSendGiftModel) obj;
            if (!TextUtils.isEmpty(model.getD().getUser_coin())) {
                HnUserControl.getInstance().setUserCoin(model.getD().getUser_coin());
            }
            setUserCoin(HnUserControl.getInstance().getUserCoin());
            dialogDismiss();
        } else if (HnGiftBiz.GiftScrawlData.equals(type)) {
            if (getActivity() == null) return;
            HnGiftScrawlModel model = (HnGiftScrawlModel) obj;
            if (isHidden() || !isAdded()) return;
            if (model.getD() != null && model.getD().getList() != null && model.getD().getList().size() > 0) {
                Hawk.put(HnGiftDownBean.GIFT_LIST_SCRAWL_DATA, model.getD());
                if (mGetServerData)
                    initTab(model.getD());
            } else {
                if (mGetServerData)
                    showEmpty(true);
            }

        }
    }

    private void initTab(HnGiftScrawlModel.DBean bean) {
        for (HnGiftListModel.DBean.GiftBean.ItemsBean item : bean.getList()) {
            if (mSelectId.equals(item.getGift_id())) {
                item.setCheck(true);
                if (mSelectGift == null) mSelectGift = new HnGiftEvent();
                mSelectGift.setGiftCoin(item.getGift_coin());
                mSelectGift.setGiftId(item.getGift_id());
                mSelectGift.setGiftImage(item.getGift_logo());
                mSelectGift.setGiftName(item.getGift_name());
                mSelectGift.setBackpack(false);
                getGiftBitmap(false);
            }
        }

        showEmpty(false);
        mPageLists.clear();
        mPageLists = setPaging(bean.getList());
        mPagerAdapter = new ViewPagerAdapter();
        mViewPager.setAdapter(mPagerAdapter);
        mIndicator.setViewPager(mViewPager);
        mIndicator.notifyDataSetChanged();
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (getActivity() == null) return;
        if (HnGiftBiz.GiftSendScrawl.equals(type)) {
            setSendButtonState(true);
            if (HnServiceErrorUtil.USER_COIN_NOT_ENOUGH == code) {
                toRecharge(msg);
            } else {
                HnToastUtils.showCenterToast(msg);
            }
            setUserCoin(HnUserControl.getInstance().getUserCoin());
        } else if (HnGiftBiz.GiftScrawlData.equals(type)) {
            showEmpty(true);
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
    }


    /**
     * 创建人：Mr.Xu
     * 方法描述：通过填充加载Recycle
     */
    class ViewPagerAdapter extends PagerAdapter {
        private WeakReference<ViewGroup> c;

        @Override
        public Object instantiateItem(ViewGroup container, int position) {
            c = new WeakReference<ViewGroup>(container);
            HnMeaRecyclerView gridView = (HnMeaRecyclerView) LayoutInflater.from(container.getContext()).inflate(R.layout.fragment_gift_list, null);
            gridView.setLayoutManager(new GridLayoutManager(mActivity, 4));
            gridView.setHasFixedSize(true);
            gridView.setAdapter(new HnGiftAdapter(container.getContext(), mPageLists.get(position)));
            container.addView(gridView);
            return gridView;
        }

        @Override
        public void destroyItem(ViewGroup container, int position, Object object) {
            container.removeView((View) object);
        }

        @Override
        public int getCount() {
            if (mPageLists != null) {
                return mPageLists.size();
            }
            return 0;
        }

        @Override
        public boolean isViewFromObject(View view, Object object) {
            return view == object;
        }


        /**
         * 清除选中状态
         */
        public void resetAll(String giftId) {
            if (c == null || c.get() == null) {
                return;
            }
            if (c.get().getChildCount() > 0) {
                for (int i = 0; i < c.get().getChildCount(); i++) {
                    ((HnGiftAdapter) ((RecyclerView) c.get().getChildAt(i)).getAdapter()).clearSelected(giftId);
                }
            }
        }

        /**
         * 更新各个GridView的数据状态
         */
        public void updateSelected(String id) {
            if (c == null || c.get() == null) {
                return;
            }
            if (c.get().getChildCount() > 0) {
                for (int i = 0; i < c.get().getChildCount(); i++) {
                    ((HnGiftAdapter) ((RecyclerView) c.get().getChildAt(i)).getAdapter()).updateSelected(id);
                }
            }
        }
    }

    /**
     * 分页数据，每页8个
     */
    public List<List<HnGiftListModel.DBean.GiftBean.ItemsBean>> setPaging(List<HnGiftListModel.DBean.GiftBean.ItemsBean> mData) {

        if (mData == null || mData.size() <= 0) {
            return null;
        }
        int pageNum = mData.size() / 4;
        int remainder = mData.size() % 4;
        if (remainder != 0) {
            pageNum = pageNum + 1;
        }
        List<List<HnGiftListModel.DBean.GiftBean.ItemsBean>> pagers = new ArrayList<>();
        for (int i = 0; i < pageNum; i++) {
            pagers.add(i, new ArrayList<>());
            pagers.get(i).addAll(mData.subList(i * 4, Math.min(i * 4 + 4, mData.size())));
        }
        if (pagers.size() == 0) {
            pagers.add(new ArrayList<>());
        }
        return pagers;

    }

    private void showEmpty(boolean isShowEmpty) {
        if (mLoadingLayout == null) return;
        if (isShowEmpty) {
            mLoadingLayout.setLoadViewState(HnLoadingLayout.Empty, mLoadingLayout);
        } else {
            mLoadingLayout.setLoadViewState(HnLoadingLayout.Success, mLoadingLayout);
        }
    }
//######################################        背包   ####################################################


    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onGiftEventHandle(HnGiftEvent event) {
        try {
            if (mSelectGift != null) mPagerAdapter.resetAll(mSelectGift.getGiftId());
            mSelectGift = event;
            getGiftBitmap(true);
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
                super.show(manager, "giftScrawl");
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
        if (mGraffitiDrawView != null) {
            mGraffitiDrawView.clear();
            mGraffitiDrawView.recycler();
        }
    }

    private void clearCacheData() {
        mSelectGift = null;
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
