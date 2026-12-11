package com.yuyin.live.room.dialog.roomhotrank;

import com.hn.library.utils.HnColorfulNicknameUtil;

import android.content.DialogInterface;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import androidx.fragment.app.FragmentManager;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.hn.library.config.HnUrl;
import com.hn.library.config.NetConstant;
import com.hn.library.dialog.BaseFullBottomSheetFragment;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.okgocallback.HnHashMap;
import com.hn.library.okgocallback.JsonCallback;
import com.hn.library.recycler.HnLinearLayoutManager;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.fresco.FrescoImageView;
import com.hn.library.view.edit.HnSkinTextView;
import com.hn.library.view.loading.ZLoadingView;
import com.lzy.okgo.OkGo;
import com.reslibrarytwo.model.HnRoomFreeGiftRankModel;
import com.yuyin.live.R;
import com.yuyin.live.ui.eggfrenzy.dialog.HnEggHowPlayDialog;
import com.yuyin.live.room.adapter.HnRoomFreeGiftRankAdapter;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import butterknife.Unbinder;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;

/**
 * 免费礼物  、实时热度排名
 */
public class HnRoomFreeGiftRankDialog extends BaseFullBottomSheetFragment {
    @BindView(R.id.mTvTitle)
    TextView mTvTitle;
    @BindView(R.id.mTvTime)
    TextView mTvTime;
    @BindView(R.id.mTvOnlineNum)
    TextView mTvOnlineNum;
    @BindView(R.id.mIvRankOne)
    FrescoImageView mIvRankOne;
    @BindView(R.id.mTvRankOne)
    TextView mTvRankOne;
    @BindView(R.id.mTvNowHot)
    TextView mTvNowHot;
    @BindView(R.id.mIvRankUserOne)
    FrescoImageView mIvRankUserOne;
    @BindView(R.id.mTvRankUserOne)
    TextView mTvRankUserOne;
    @BindView(R.id.mLlUserOne)
    LinearLayout mLlUserOne;
    @BindView(R.id.mTvNowRankNum)
    TextView mTvNowRankNum;
    @BindView(R.id.mRecycler)
    RecyclerView mRecycler;
    @BindView(R.id.mTvMore)
    HnSkinTextView mTvMore;
    @BindView(R.id.mTvCompare)
    HnSkinTextView mTvCompare;
    @BindView(R.id.mZLoadingView)
    ZLoadingView mZLoadingView;
    @BindView(R.id.mLlOne)
    LinearLayout mLlOne;
    @BindView(R.id.mTvNo)
    TextView mTvNo;
    private View mEmptyLayout;
    private HnFreeGiftRankSelectPop mPopWindow;

    private Unbinder mUnbinder;
    private String mRoomId, mRule;
    private HnRoomFreeGiftRankAdapter mAdapter;
    private List<HnRoomFreeGiftRankModel.DBean.ListBean> mData = new ArrayList<>();

    private boolean mNowRank = true;
    private Disposable mObservable;
    private int mNowRoomRank=-1;

    public static HnRoomFreeGiftRankDialog getInstance(String roomId) {
        HnRoomFreeGiftRankDialog dialog = new HnRoomFreeGiftRankDialog();
        Bundle bundle = new Bundle();
        bundle.putString("roomId", roomId);
        dialog.setArguments(bundle);
        return dialog;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.dialog_room_free_gift_rank, container, false);
        mUnbinder = ButterKnife.bind(this, view);
        mRoomId = getArguments().getString("roomId");
        setTopOffset(300);
        return view;
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        initAdapter();

        getHotRank(true, true);
        startObservable();

    }

    private void initAdapter() {
        mAdapter = new HnRoomFreeGiftRankAdapter(mData,mRoomId);
        mRecycler.setLayoutManager(new HnLinearLayoutManager(getActivity(), LinearLayoutManager.VERTICAL, false));
        mRecycler.setHasFixedSize(true);
        mRecycler.setAdapter(mAdapter);
        mAdapter.setNowRank(mNowRank);
        mAdapter.setOnItemClickListener(new OnItemClickListener() {
            @Override
            public void onItemClick(@NonNull BaseQuickAdapter<?, ?> adapter, @NonNull View view, int position) {
                if (position >= mData.size()) return;
                if (mListener != null && !mData.get(position).getRoom_id().equals(mRoomId)) {
                    mListener.onEnter(mData.get(position).getRoom_id());
                    dismissAllowingStateLoss();
                }
            }
        });

        /**空数据*/
        mEmptyLayout = LayoutInflater.from(getActivity()).inflate(R.layout.empty_data_layout, (ViewGroup) mRecycler.getParent(), false);
        HnLoadingLayout mLoadLayout = mEmptyLayout.findViewById(R.id.mLoading);
        mLoadLayout.setEmptyText(HnUiUtils.getString(R.string.now_no_rank));
        mLoadLayout.setStatus(HnLoadingLayout.Empty);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        if (mUnbinder != null) mUnbinder.unbind();
    }

    @OnClick({R.id.mTvRule, R.id.mIvRankOne, R.id.mIvRankUserOne, R.id.mTvMore,R.id.mTvNowRoom,R.id.mTvNowRankNum})
    public void onViewClicked(View view) {
        switch (view.getId()) {
            case R.id.mTvNowRankNum:
            case R.id.mTvNowRoom:
                if(-1==mNowRoomRank){
                    return;
                }
                if(mNowRoomRank>1){
                    if(mNowRoomRank<=mData.size()){
                        getBehavior().setState(BottomSheetBehavior.STATE_EXPANDED);
                        mRecycler.scrollToPosition(mNowRoomRank-1);
                    }
                }
                break;
            case R.id.mTvMore:
                initPop();
                mTvMore.setRightDrawable(R.drawable.icon_free_gift_rank_more_open);
                mPopWindow.showUp(view, mNowRank);
                break;
            case R.id.mTvRule:
                if (TextUtils.isEmpty(mRule)) return;
                HnEggHowPlayDialog.newInstance(mRule, "规则").show(getActivity().getSupportFragmentManager(), "howPlay");
                break;
            case R.id.mIvRankOne:
                if (mFirstRoom == null) return;
                if (mListener != null && !mFirstRoom.getRoom_id().equals(mRoomId)) {
                    mListener.onEnter(mFirstRoom.getRoom_id());
                    dismissAllowingStateLoss();
                }

                break;
            case R.id.mIvRankUserOne:
                break;
        }
    }

    private void initPop() {
        if (mPopWindow == null) {
            mPopWindow = new HnFreeGiftRankSelectPop(getActivity());
            mPopWindow.setOnItemClickListener(new HnFreeGiftRankSelectPop.OnItemClickListener() {
                @Override
                public void itemClick(boolean now, String text) {
                    if (mNowRank == now) return;
                    if (!now) {
                        OkGo.getInstance().cancelTag(this);
                        closeObservable();
                    }
                    mTvMore.setText(text);
                    mNowRank = now;
                    mAdapter.notifyDataSetChanged();

                    getHotRank(now, true);
                }

                @Override
                public void dismissLis() {
                    mTvMore.setRightDrawable(R.drawable.icon_free_gift_rank_more);
                }
            });
        }
    }

    private void startObservable() {
        if (mObservable != null) mObservable.dispose();
        mObservable = Observable.interval(1, 1, TimeUnit.MINUTES)
                .subscribeOn(Schedulers.io())
                .observeOn(AndroidSchedulers.mainThread())
                .subscribe(aLong -> {
                    if (getActivity() == null || isDetached())
                        return;
                    if (mNowRank)
                        getHotRank(true, false);
                });
    }

    public void closeObservable() {
        if (mObservable != null) {
            mObservable.dispose();
        }

    }

    @Override
    public void onDismiss(DialogInterface dialog) {
        super.onDismiss(dialog);
        OkGo.getInstance().cancelTag(this);
        closeObservable();
    }

    public interface OnEnterOtherRoomListener {
        void onEnter(String roomId);
    }

    private OnEnterOtherRoomListener mListener;

    public HnRoomFreeGiftRankDialog setOnEnterOtherRoomListener(OnEnterOtherRoomListener mListener) {
        this.mListener = mListener;
        return this;
    }

    private void getHotRank(boolean now, boolean show) {
        if (mZLoadingView != null && show) mZLoadingView.setVisibility(View.VISIBLE);
        HnHashMap map = new HnHashMap();
        map.put("room_id", mRoomId);
        OkGo.<HnRoomFreeGiftRankModel>post(NetConstant.setHttpUrl(now ? HnUrl.LIVE_RANK_ROOMHOT : HnUrl.LIVE_RANK_LAST_HOUR_ROOMHOT))
                .params(map)
                .isMultipart(true)
                .tag(this)
                .execute(new JsonCallback<HnRoomFreeGiftRankModel>() {
                    @Override
                    public void onRequestSuccess(HnRoomFreeGiftRankModel model, String response) {
                        if (getActivity() == null || isDetached()) return;
                        if (mZLoadingView != null && show) mZLoadingView.setVisibility(View.GONE);
                        setMessage(model.getD(), now);
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (getActivity() == null || isDetached()) return;
                        if (mZLoadingView != null && show) mZLoadingView.setVisibility(View.GONE);
                        HnToastUtils.showCenterToast(msg);
                    }
                });
    }

    private HnRoomFreeGiftRankModel.DBean.ListBean mFirstRoom;

    private void setMessage(HnRoomFreeGiftRankModel.DBean bean, boolean isNow) {
        if(mTvTitle==null||mAdapter==null)return;
        if (bean != null&&!TextUtils.isEmpty( bean.getRule_href())) {
            mRule = bean.getRule_href();
        }
        mTvTitle.setText(isNow?"实时热度排名":"上1小时热度排名");
        mTvTime.setVisibility(isNow?View.VISIBLE:View.INVISIBLE);
        if (bean == null || bean.getList().size() == 0) {
            if (mLlOne != null) mLlOne.setVisibility(View.GONE);
            if (mTvCompare != null) mTvCompare.setVisibility(View.GONE);
            if (mTvNo != null) mTvNo.setVisibility(View.VISIBLE);
            mData.clear();
            mAdapter.notifyDataSetChanged();
            showEmptyView();
            return;
        }
        if (mLlOne != null) mLlOne.setVisibility(View.VISIBLE);
        if (mTvNo != null) mTvNo.setVisibility(View.GONE);
        mFirstRoom = bean.getList().get(0);
        FrescoExtKt.setControllerDefUrl(mIvRankOne, mFirstRoom.getRoom_cover(),FrescoExtKt.Width_Size_Max);
        mTvRankOne.setText(mFirstRoom.getRoom_name());
        mTvNowRankNum.setText("-1".equals(bean.getRoom_info().getRankIndex())?"未上榜":bean.getRoom_info().getRankIndex());
        mNowRoomRank=Integer.parseInt(bean.getRoom_info().getRankIndex());
        if (isNow) {
            mTvOnlineNum.setVisibility(View.VISIBLE);
            mLlUserOne.setVisibility(View.GONE);
            mTvTime.setVisibility(View.VISIBLE);
            mTvCompare.setVisibility(View.VISIBLE);
            if (mTvCompare != null) mTvCompare.setVisibility(View.VISIBLE);
            mTvOnlineNum.setText(mFirstRoom.getRoom_online_count() + "\n在线人数");
            mTvNowHot.setText(mFirstRoom.getRoom_hot_rank_total_value() + "\n当前热度");
            mTvTime.setText(bean.getRank_time());
            if (mFirstRoom.getChange_number() > 0) {
                mTvCompare.setTextColor(0xFFFF6B64);
                mTvCompare.setRightDrawable(R.drawable.icon_free_gift_rank_up);
            } else if (mFirstRoom.getChange_number() == 0) {
                mTvCompare.setTextColor(ContextCompat.getColor(getActivity(), R.color.comm_text_color_black_s));
                mTvCompare.setRightDrawable(R.drawable.icon_free_gift_rank_balance);
            } else if (mFirstRoom.getChange_number() < 0) {
                mTvCompare.setTextColor(0xFF29EB80);
                mTvCompare.setRightDrawable(R.drawable.icon_free_gift_rank_down);
            }
            startObservable();
        } else {

            mTvOnlineNum.setVisibility(View.GONE);
            mLlUserOne.setVisibility(View.VISIBLE);
            mTvCompare.setVisibility(View.GONE);
            closeObservable();

            mTvNowHot.setText("热度：" + mFirstRoom.getRoom_hot_rank_total_value());
            FrescoExtKt.setControllerDefUrlNoPlace(mIvRankUserOne, mFirstRoom.getUser_avatar());
            mTvRankUserOne.setText( HnColorfulNicknameUtil.buildNickname(mFirstRoom.getUser_nickname(), mFirstRoom.getUser_colorful_nickname()));
        }

        mData.clear();
        if (bean.getList().size() > 1)
            mData.addAll(bean.getList().subList(1, bean.getList().size()));
        mAdapter.setNowRank(mNowRank);
        mAdapter.notifyDataSetChanged();

        showEmptyView();
    }

    /**
     * 没有直播列表数据时调用
     */
    public synchronized void showEmptyView() {
        if (mData == null || mData.size() < 1) {
            if (mAdapter != null && mEmptyLayout != null) {
                if ((ViewGroup) (mEmptyLayout.getParent()) != null)
                    ((ViewGroup) (mEmptyLayout.getParent())).removeView(mEmptyLayout);
                mAdapter.setEmptyView(mEmptyLayout);
            }
        }

    }

    @Override
    public void show(FragmentManager manager, String tag) {
        try {
            //在每个add事务前增加一个remove事务，防止连续的add
            manager.beginTransaction().remove(this).commitAllowingStateLoss();
            super.show(manager, tag);
        } catch (Exception e) {
            //同一实例使用不同的tag会异常,这里捕获一下
            e.printStackTrace();
        }
    }
}
