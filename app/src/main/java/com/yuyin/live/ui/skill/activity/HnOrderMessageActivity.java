package com.yuyin.live.ui.skill.activity;

import android.graphics.Color;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hn.library.UnUsed;
import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.config.HnConstants;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.recycler.HnLinearLayoutManager;
import com.hn.library.refresh.PtrClassicFrameLayout;
import com.hn.library.refresh.PtrDefaultHandler;
import com.hn.library.refresh.PtrFrameLayout;
import com.hn.library.utils.HnNotifyUtil;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.view.CustomLoadMoreView;
import com.reslibrarytwo.bean.HnImMessageBean;
import com.reslibrarytwo.event.EventBusBean;
import com.yuyin.live.ui.skill.adapter.HnOrderMessageAdapter;
import com.yuyin.live.ui.chat.model.HnOrderMessageModel;
import com.yuyin.live.R;
import com.yuyin.live.biz.HnSkillBiz;
import com.yuyin.live.room.TtRoomConstans;
import com.yuyin.live.room.activity.HnRoomEnterActivity;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

import butterknife.BindView;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;

@UnUsed
public class HnOrderMessageActivity extends BaseActivity implements BaseRequestStateListener {
    @BindView(R.id.recyclerview)
    RecyclerView mRecycler;
    @BindView(R.id.ptr_refresh)
    PtrClassicFrameLayout mRefresh;
    @BindView(R.id.loading)
    HnLoadingLayout mLoadLayout;
    @BindView(R.id.mTvNewOrder)
    TextView mTvNewOrder;

    private List<HnOrderMessageModel.DBean.ListBean> mData = new ArrayList<>();
    private HnOrderMessageAdapter mAdapter;
    private View mEmptyLayout;
    private HnSkillBiz mSkillBiz;
    private Disposable mObservable;
    private int mNewMsgNum = 0;
    private HnLinearLayoutManager manager;
    private int mPage = 1;
    private HnNotifyUtil mNotifyUtil;

    @Override
    public int getContentViewId() {
        return R.layout.activity_order_message;
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }
        setShowSubTitle(true);
        setSubLeftDrawable(R.drawable.icon_order_message_setting);
        setTitle(R.string.order_message);
        setShowBack(true);
        mSkillBiz = new HnSkillBiz(this);
        mSkillBiz.setListener(this);
        initListener();
        mSubtitle.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openActivity(HnOrderMessageSetActivity.class);
            }
        });
        mTvNewOrder.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mPage = 1;
                getInitData();
            }
        });
        mNotifyUtil = new HnNotifyUtil(this, HnConstants.Setting.ORDER_NOTIFY_ID);
        mNotifyUtil.clear(HnConstants.Setting.ORDER_NOTIFY_ID);
    }

    private void initListener() {
        mRefresh.setMode(PtrFrameLayout.Mode.REFRESH);
        setLoadViewState(HnLoadingLayout.Loading, mLoadLayout);
        mLoadLayout.setOnReloadListener(v -> {
            mPage = 1;
            getInitData();
        });
        manager = new HnLinearLayoutManager(this, LinearLayoutManager.VERTICAL, false);
        mRecycler.setBackgroundColor(ContextCompat.getColor(this, R.color.main_color));
        mRecycler.setLayoutManager(manager);
        mAdapter = new HnOrderMessageAdapter(mData);

        mRecycler.setHasFixedSize(true);
        /**空数据*/
        mEmptyLayout = LayoutInflater.from(this).inflate(R.layout.empty_data_layout, (ViewGroup) mRecycler.getParent(), false);
        HnLoadingLayout mLoadLayout = mEmptyLayout.findViewById(R.id.mLoading);
        mLoadLayout.setEmptyText(HnUiUtils.getString(R.string.now_no_order_message));
        mLoadLayout.setStatus(HnLoadingLayout.Empty);

        mRecycler.setAdapter(mAdapter);
        mRefresh.setPtrHandler(new PtrDefaultHandler() {
            @Override
            public void onRefreshBegin(PtrFrameLayout frame) {
                mPage = 1;
                getInitData();
            }
        });
        mAdapter.getLoadMoreModule().setLoadMoreView(new CustomLoadMoreView());
        mAdapter.getLoadMoreModule().setPreLoadNumber(6);
        mAdapter.getLoadMoreModule().setOnLoadMoreListener(() -> {
            mPage += 1;
            getInitData();
        });
        mAdapter.setOnItemClickListener(new OnItemClickListener() {
            @Override
            public void onItemClick(@NonNull BaseQuickAdapter<?, ?> adapter, @NonNull View view, int position) {
                if (position >= mData.size()) return;
                if (!TtRoomConstans.ORDER_STATE_CANCEL.equals(mData.get(position).getState())
                        && !TtRoomConstans.ORDER_STATE_OVER.equals(mData.get(position).getState())) {
                    HnRoomEnterActivity.luncher(HnOrderMessageActivity.this, mData.get(position).getRoom_id(), false, "0", null);
                }
            }
        });

    }

    @Override
    public void getInitData() {
        mSkillBiz.getOrderMessage(mPage);
    }

    @Override
    public void requesting() {

    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (mSkillBiz == null || isFinishing()) return;
        if (mSkillBiz.OrderMessage.equals(type)) {
            refreshFinish();
            HnOrderMessageModel model = (HnOrderMessageModel) obj;
            if (model.getD() != null || model.getD().getList() != null) {
                if (mPage == 1)
                    mData.clear();
                mData.addAll(model.getD().getList());
            }
            mNewMsgNum = 0;
            setNewMsg();
            if (mAdapter != null) mAdapter.notifyDataSetChanged();
            showEmptyView();
            HnUiUtils.setRefreshMode(mAdapter, mPage, 20, mData.size());
        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (mSkillBiz == null || isFinishing()) return;
        if (mSkillBiz.OrderMessage.equals(type)) {
            refreshFinish();
            showEmptyView();
            HnUiUtils.setRefreshMode(mAdapter, mPage, 20, mData.size());
        }
    }

    /**
     * 没有直播列表数据时调用
     */
    public synchronized void showEmptyView() {
        setLoadViewState(HnLoadingLayout.Success, mLoadLayout);
        if (mData == null || mData.size() < 1) {
            if (mAdapter != null && mEmptyLayout != null) {
                if ((ViewGroup) (mEmptyLayout.getParent()) != null)
                    ((ViewGroup) (mEmptyLayout.getParent())).removeView(mEmptyLayout);
                mAdapter.setEmptyView(mEmptyLayout);
            }
        } else {
            startHeartBeat();
        }
        setNetwork(mLoadLayout);

    }

    protected void refreshFinish() {
        if (mRefresh != null) mRefresh.refreshComplete();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void orderNewMessage(EventBusBean event) {
        if (HnConstants.RoomImMsg.User_Order_Demand.equals(event.getType())) {
            HnImMessageBean bean = (HnImMessageBean) event.getObj();
            if (TtRoomConstans.ORDER_STATE_OVER.equals(bean.getData().getState())
                    || TtRoomConstans.ORDER_STATE_CANCEL.equals(bean.getData().getState())) {
                for (int i = 0; i < mData.size(); i++) {
                    if (mData.get(i).getId().equals(bean.getData().getId())) {
                        mData.get(i).setState(bean.getData().getState());
                        mNewMsgNum--;
                        if (mAdapter != null) mAdapter.notifyItemChanged(i);
                    }
                    break;
                }
                setNewMsg();
            } else {
                mNewMsgNum++;
                setNewMsg();

            }

        }
    }


    private void setNewMsg() {
        if (mNewMsgNum <= 0) {
            mNewMsgNum = 0;
            mTvNewOrder.setVisibility(View.GONE);
            return;
        }
        SpannableString spannableString = new SpannableString(String.format("有%1$s条新的派单消息", mNewMsgNum));
        spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#FF6B64")), 1, (mNewMsgNum + "").length() + 1, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
        mTvNewOrder.setText(spannableString);
        mTvNewOrder.setVisibility(View.VISIBLE);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        EventBus.getDefault().unregister(this);
        closeHeartBeatObservable();
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (mData.size() > 0) {
            startHeartBeat();
        }
        if (mNotifyUtil != null) mNotifyUtil.clear(HnConstants.Setting.ORDER_NOTIFY_ID);
    }

    @Override
    protected void onPause() {
        super.onPause();
        closeHeartBeatObservable();
    }

    public void startHeartBeat() {
        if (mObservable != null) mObservable.dispose();
        if (mData.size() == 0) return;
        mObservable = Observable.interval(0L, 1L, TimeUnit.MILLISECONDS)
                .subscribeOn(Schedulers.io())
                .observeOn(AndroidSchedulers.mainThread())
                .subscribe(aLong -> {
                    if (isFinishing()) return;
                    int firstVisible = manager.findFirstVisibleItemPosition();
                    int lastVisible = manager.findLastVisibleItemPosition();
                    for (int i = 0; i < mData.size(); i++) {

                        if (i >= firstVisible && i <= lastVisible) {
                            if (!TtRoomConstans.ORDER_STATE_CANCEL.equals(mData.get(i).getState())
                                    && !TtRoomConstans.ORDER_STATE_OVER.equals(mData.get(i).getState())) {
                                ((BaseViewHolder) mRecycler.findViewHolderForPosition(i)).setText(R.id.mTvTime,
                                        "已持续 " + mAdapter.getHour((System.currentTimeMillis() / 1000) - Integer.parseInt(mData.get(i).getCreate_time())));
                            } else {
                                ((BaseViewHolder) mRecycler.findViewHolderForPosition(i)).setText(R.id.mTvTime, "已结束");
                            }
                        }
                    }
                });

    }

    /**
     * 关闭定时器
     */
    public void closeHeartBeatObservable() {
        if (mObservable != null) {
            mObservable.dispose();
            mObservable = null;
        }

    }
}
