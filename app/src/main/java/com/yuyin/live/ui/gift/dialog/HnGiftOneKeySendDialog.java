package com.yuyin.live.ui.gift.dialog;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.hn.library.base.BaseLoadingDialog;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.dialog.TxBaseDialogBuilder;
import com.hn.library.dialog.TxBaseDialogFragment;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.fresco.FrescoImageView;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.recycler.HnGridLayoutManager;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.writelog.HnWriteLogSDCard;
import com.reslibrarytwo.bean.HnTabCateBean;
import com.reslibrarytwo.model.HnGiftBackpackModel;
import com.yuyin.live.R;
import com.yuyin.live.ui.gift.HnGiftBiz;
import com.yuyin.live.ui.gift.HnSendGiftModel;
import com.yuyin.live.ui.gift.adapter.HnGiftBackpackOneKeyAdapter;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;
import butterknife.OnClick;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.ObservableSource;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;

public class HnGiftOneKeySendDialog extends TxBaseDialogFragment implements BaseRequestStateListener {
    @BindView(R.id.mRecycler)
    RecyclerView mRecycler;
    @BindView(R.id.mIvBack)
    ImageView mIvBack;
    @BindView(R.id.mTvSelectAll)
    TextView mTvSelectAll;
    @BindView(R.id.mTvTitle)
    TextView mTvTitle;
    @BindView(R.id.mTvSend)
    TextView mTvSend;
    @BindView(R.id.mLoadLayout)
    HnLoadingLayout mLoadLayout;
    @BindView(R.id.mIvUserHead)
    FrescoImageView mIvUserHead;
    @BindView(R.id.mTvUserName)
    TextView mTvUserName;
    @BindView(R.id.mTvBackpackTotalValue)
    TextView mTvBackpackTotalValue;
    @BindView(R.id.mLlSend)
    LinearLayout mLlSend;
    @BindView(R.id.mLlUser)
    LinearLayout mLlUser;
    private HnGiftBiz mGiftBiz;
    private HnGiftBackpackOneKeyAdapter mAdapter;
    private String mRoomOrPostId, mUserId, mUserName, mUserAvatar, mSendType;
    private boolean mPublicChat, mInRoom,mCanSend;
    private int mSelectItem = 0;
    private List<HnTabCateBean> mSelectId = new ArrayList<>();

    public static HnGiftOneKeySendDialog newInstance(String userName,
                                                     String userId, String userAvatar,
                                                     String roomOrPostId, String sendType,
                                                     boolean publicChat, boolean inRoom,boolean canSend) {
        HnGiftOneKeySendDialog dialog = new HnGiftOneKeySendDialog();
        Bundle bundle = new Bundle();
        bundle.putString("roomOrPostId", roomOrPostId);
        bundle.putString("userName", userName);
        bundle.putString("userId", userId);
        bundle.putString("userAvatar", userAvatar);
        bundle.putString("sendType", sendType);
        bundle.putBoolean("publicChat", publicChat);
        bundle.putBoolean("inRoom", inRoom);
        bundle.putBoolean("canSend", canSend);
        dialog.setArguments(bundle);
        return dialog;
    }

    @Override
    public int getContentView() {
        return R.layout.dialog_gift_one_key;
    }

    @Override
    public TxBaseDialogBuilder getDialogBuilder() {
        return new TxBaseDialogBuilder()
                .setStyleId(R.style.PXBottomDialog)
                .setGravity(Gravity.BOTTOM)
                .setHeight(60)
                .setWidth(PARAMS_MatchParent)
                .setCanCancel(false)
                .setKeyIntercept(true)
                ;
    }

    @Override
    public void initView(View view) {
        mRoomOrPostId = getArguments().getString("roomOrPostId");
        mUserId = getArguments().getString("userId");
        mUserName = getArguments().getString("userName");
        mUserAvatar = getArguments().getString("userAvatar");
        mSendType = getArguments().getString("sendType");
        mPublicChat = getArguments().getBoolean("publicChat", false);
        mInRoom = getArguments().getBoolean("inRoom", false);
        mCanSend = getArguments().getBoolean("canSend", false);
        mGiftBiz = new HnGiftBiz(getActivity());
        mGiftBiz.setListener(this);
        mLoadLayout.setEmptyText("背包暂时没有礼物哦~");
        mAdapter = new HnGiftBackpackOneKeyAdapter(new ArrayList<>());
        mLoadLayout.setLoadViewState(HnLoadingLayout.Loading, mLoadLayout);
        mRecycler.setHasFixedSize(true);
        mRecycler.setLayoutManager(new HnGridLayoutManager(getActivity(), 4));
        mRecycler.setAdapter(mAdapter);
        mAdapter.setOnItemClickListener(new OnItemClickListener() {
            @Override
            public void onItemClick(@NonNull BaseQuickAdapter<?, ?> adapter, @NonNull View view, int position) {
                if (position >= mAdapter.getDefItemCount()) return;
                if(!mCanSend)return;
                if (mAdapter.getItem(position).isCheck()) {
                    mAdapter.getItem(position).setCheck(false);
                    mSelectItem--;
                } else {
                    mAdapter.getItem(position).setCheck(true);
                    mSelectItem++;
                }
                mAdapter.notifyItemChanged(position);
                setAllStata();
            }
        });
        if(!mCanSend){
            mLlSend.setVisibility(View.GONE);
            mLlUser.setVisibility(View.GONE);
            mTvTitle.setText(R.string.backpack);
        }
    }

    private void setAllStata() {
        mTvSelectAll.setSelected(mSelectItem == mAdapter.getDefItemCount());
        mTvSend.setSelected(mSelectItem > 0);
    }

    @Override
    public void initData() {
        mTvUserName.setText(mUserName);
        FrescoExtKt.setControllerDefUrlNoPlace(mIvUserHead, mUserAvatar);
        mGiftBiz.getGiftBackpack(mInRoom, mRoomOrPostId,!mInRoom);
    }


    private void showBackpackEmpty() {
        if (mLoadLayout == null) return;
        if (mAdapter.getDefItemCount() <= 0) {
            mLoadLayout.setLoadViewState(HnLoadingLayout.Empty, mLoadLayout);
        } else {
            mLoadLayout.setLoadViewState(HnLoadingLayout.Success, mLoadLayout);
        }
    }

    @OnClick({R.id.mTvSelectAll, R.id.mTvSend, R.id.mIvBack})

    public void onBindClick(View view) {
        switch (view.getId()) {
            case R.id.mTvSelectAll:
                if (mSelectItem == mAdapter.getDefItemCount()) {
                    for (HnGiftBackpackModel.DBean.ListBean item : mAdapter.getData()) {
                        item.setCheck(false);
                    }

                    mSelectItem = 0;
                } else {
                    for (HnGiftBackpackModel.DBean.ListBean item : mAdapter.getData()) {
                        item.setCheck(true);
                    }
                    mSelectItem = mAdapter.getDefItemCount();
                }
                mAdapter.notifyDataSetChanged();
                setAllStata();
                break;
            case R.id.mTvSend:
                mSelectId.clear();
                for (HnGiftBackpackModel.DBean.ListBean item : mAdapter.getData()) {
                    if (item.isCheck()) {
                        mSelectId.add(new HnTabCateBean(item.getKnapsack_item_id(), item.getGift_number()));
                    }
                }
                if (mSelectId.isEmpty()) {
                    HnToastUtils.showCenterToast((R.string.please_select_gift));
                    return;
                }

                sendGift();
                break;
            case R.id.mIvBack:
                dismissDialog();
                break;
        }
    }

    @SuppressLint("CheckResult")
    private void sendGift() {
        // 七牛返回的文件名
        ArrayList<HnSendGiftModel> resultImagePath = new ArrayList<>();
        try {
            BaseLoadingDialog.getInstance().showDoing(getActivity(), "", null);
            mIvBack.setEnabled(false);
            Observable
                    .fromIterable(mSelectId)
                    .doOnError(throwable -> {})
                    .concatMap(new Function<HnTabCateBean, ObservableSource<HnSendGiftModel>>() {
                        @Override
                        public ObservableSource<HnSendGiftModel> apply(final HnTabCateBean bean) {
                            return Observable.create(new ObservableOnSubscribe<HnSendGiftModel>() {
                                @Override
                                public void subscribe(final ObservableEmitter<HnSendGiftModel> emitter) throws Exception {
                                    mGiftBiz.sendGiftBackpack(mRoomOrPostId, bean.getId(), mUserId, Integer.parseInt(bean.getName()), mSendType, mPublicChat, new BaseRequestStateListener() {
                                        @Override
                                        public void requesting() {
                                        }
                                        @Override
                                        public void requestSuccess(String type, String response, Object obj) {
                                            HnWriteLogSDCard.writeLog("赠送礼物成功", "giftId=" + bean.getId(), null);
                                            emitter.onNext((HnSendGiftModel) obj);
                                            emitter.onComplete();
                                        }

                                        @Override
                                        public void requestFail(String type, int code, String msg) {

                                            emitter.onNext(new HnSendGiftModel(code,msg));
                                            emitter.onComplete();

                                        }
                                    });
                                }
                            }).subscribeOn(Schedulers.io());
                        }
                    })
                    // 线程切换
                    .observeOn(AndroidSchedulers.mainThread())
                    .subscribe(new Consumer<HnSendGiftModel>() {
                        @Override
                        public void accept(HnSendGiftModel o) {
                            try {
                                resultImagePath.add(o);
                                // 如果全部完成，调用成功接口
                                if (o.getD() != null) {
                                    if (mCallBack != null) {
                                        mCallBack.callBack("send", "", o);
                                    }
                                }
                                if (resultImagePath.size() == mSelectId.size()) {
                                    if(o.getC()!=0){
                                        HnToastUtils.showCenterToast(o.getM());
                                    }
                                    sendDismissDialog();
                                }
                            } catch (Exception e) {
                                sendDismissDialog();
                            }

                        }
                    });

        } catch (Exception e) {
            sendDismissDialog();
        }


    }

    private void sendDismissDialog() {
        if(isShowing()){
            mIvBack.setEnabled(true);
            BaseLoadingDialog.getInstance().done();
        }
        dismissDialog();
        if (mCallBack != null) {
            mCallBack.callBack("dismiss", "", "");
        }
    }

    @Override
    public void requesting() {

    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (!isShowing() || mGiftBiz == null) return;
        if (HnGiftBiz.GiftBackpack.equals(type)) {
            HnGiftBackpackModel model = (HnGiftBackpackModel) obj;
            if (model.getD() != null && model.getD().getList() != null && !model.getD().getList().isEmpty()) {
                mAdapter.setList(model.getD().getList());
                // 计算并显示礼物总价值
                calculateAndShowBackpackTotalValue(model.getD().getTotal_coin());
            } else {
                // 隐藏总价值显示
                if (mTvBackpackTotalValue != null) {
                    mTvBackpackTotalValue.setVisibility(View.GONE);
                }
            }
            showBackpackEmpty();
        }
    }

    /**
     * 计算并显示背包礼物总价值
     */
    private void calculateAndShowBackpackTotalValue(String totalCoin) {
        if (mTvBackpackTotalValue == null) return;
        mTvBackpackTotalValue.setText("礼物总价值："+totalCoin );
        mTvBackpackTotalValue.setVisibility(View.VISIBLE);
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (!isShowing() || mGiftBiz == null) return;
        if (HnGiftBiz.GiftBackpack.equals(type)) {
            showBackpackEmpty();
        }
    }


}
