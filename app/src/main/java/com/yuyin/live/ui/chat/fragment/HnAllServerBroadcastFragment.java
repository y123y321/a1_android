package com.yuyin.live.ui.chat.fragment;

import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.chad.library.adapter.base.listener.OnLoadMoreListener;
import com.google.gson.Gson;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.base.HnViewPagerBaseFragment;
import com.hn.library.config.HnConstants;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.fresco.FrescoImageView;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.recycler.HnLinearLayoutManager;
import com.hn.library.refresh.PtrClassicFrameLayout;
import com.hn.library.refresh.PtrDefaultHandler;
import com.hn.library.refresh.PtrFrameLayout;
import com.hn.library.utils.HnLogUtils;
import com.hn.library.utils.HnColorfulNicknameUtil;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.utils.HnUtils;
import com.hn.library.view.CustomLoadMoreView;
import com.reslibrarytwo.event.EventBusBean;
import com.reslibrarytwo.model.HnBroadCastCurrentModel;
import com.reslibrarytwo.model.HnBroadCastListModel;
import com.reslibrarytwo.model.HnBroadCastModel;
import com.yuyin.live.R;
import com.yuyin.live.ui.userhome.activity.HnUserHomeActivity;
import com.yuyin.live.ui.chat.adapter.HnAllServerBroadcastAdapter;
import com.yuyin.live.biz.HnBroadCastBiz;
import com.hn.library.ext.ExtKt;
import com.yuyin.live.room.activity.HnRoomEnterActivity;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;

import java.lang.ref.WeakReference;
import java.util.List;

import butterknife.BindView;

public class HnAllServerBroadcastFragment extends HnViewPagerBaseFragment implements BaseRequestStateListener {

    private static final int MESSAGE_UPDATE = 0x10;

    @BindView(R.id.ptr_refresh)
    PtrClassicFrameLayout mRefresh;
    @BindView(R.id.recyclerview)
    RecyclerView recyclerView;
    @BindView(R.id.loading)
    HnLoadingLayout loading;
    private HnAllServerBroadcastAdapter mAdapter;

    //置顶消息
    @BindView(R.id.clRoot)
    ConstraintLayout clRoot;
    @BindView(R.id.ivHeader)
    FrescoImageView ivHeader;
    @BindView(R.id.tvName)
    TextView tvName;
    @BindView(R.id.tvCoin)
    TextView tvCoin;
    @BindView(R.id.tvHint)
    TextView tvHint;

    private int mPage = 1;
    private HnBroadCastBiz mBiz;
    private HnBroadCastListModel.DBean.ListBean currentBean;
    private MyHandler mHandler = new MyHandler(this);
    private View mEmptyLayout;
    private HnLoadingLayout mLoadLayout;

    @Override
    public void requesting() { }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (mActivity == null || mActivity.isFinishing() || mBiz == null) return;
        mActivity.done();
        if (mBiz.BroadCastList.equals(type)){
            refreshFinish();
            HnBroadCastListModel model = (HnBroadCastListModel) obj;
            if (model == null || model.getD() == null || mAdapter == null){
                return;
            }
            if (mPage == 1){
                mAdapter.getData().clear();
            }
            int i = removeRepeatData(model.getD().getList());
            HnLogUtils.e("","全服广播 ---> remove_times：" + i);
            if (model.getD().getList().size() <= 0){
                mAdapter.getLoadMoreModule().loadMoreEnd(false);
            }else {
                mAdapter.addData(model.getD().getList());
                mAdapter.getLoadMoreModule().loadMoreComplete();
            }
            if (mEmptyLayout != null && loading != null){
                HnUiUtils.showEmptyView(loading,mAdapter.getData().size(),mAdapter,mEmptyLayout);
            }
//            HnUiUtils.setRefreshMode(mAdapter, mPage, 20 - i, mAdapter.getData().size());
        }else if (mBiz.BroadCastCurrent.equals(type)){
            HnBroadCastCurrentModel model = (HnBroadCastCurrentModel) obj;
            if (model == null || model.getD() == null || model.getD().getRow() == null){
                updateTopMsgData(null,-1);
                getData();
                return;
            }
            try {
                long send_time = Long.parseLong(model.getD().getRow().getSend_time());//发送时间
                long ser_time = Long.parseLong(model.getT());//当前服务器时间
                if (ser_time > send_time + Long.parseLong(model.getD().getRow().getDuration())){
                    updateTopMsgData(null,-1);
                    getData();
                    return;
                }
                currentBean = new HnBroadCastListModel.DBean.ListBean();
                currentBean.setCoin(model.getD().getRow().getCoin());
                currentBean.setUser_id(model.getD().getRow().getUser_id());
                currentBean.setUser_gender(model.getD().getRow().getUser_gender());
                currentBean.setUser_number(model.getD().getRow().getUser_gender());
                currentBean.setUser_nickname(model.getD().getRow().getUser_nickname());
                currentBean.setUser_avatar(model.getD().getRow().getUser_avatar());
                currentBean.setRoom_id(model.getD().getRow().getRoom_id());
                currentBean.setId(model.getD().getRow().getId());
                currentBean.setContent(model.getD().getRow().getContent());
                updateTopMsgData(currentBean,(Long.parseLong(model.getD().getRow().getRemove_time()) - ser_time) * 1000);

                getData();
            }catch (Exception e){
                updateTopMsgData(null,-1);
                getData();
            }
        }
    }

    private void updateTopMsgData(HnBroadCastListModel.DBean.ListBean bean,long duration){
        if (mActivity == null || mActivity.isFinishing() || clRoot == null || ivHeader == null) return;
        mHandler.removeCallbacksAndMessages(null);
        if (bean == null || currentBean == null){
            //清空置顶
            currentBean = null;
            FrescoExtKt.setControllerDefRes(ivHeader,R.drawable.icon_def_head_max);
            tvName.setText("虚位以待");
            tvCoin.setCompoundDrawablePadding(HnUtils.dip2px(mActivity,10));
            tvCoin.setText("0");
            tvHint.setText("当前的全服广播没有人哦～");
            HnLogUtils.e("","全服广播 ---> 清空置顶");
        }else {
            FrescoExtKt.setControllerDefUrlNoPlace(ivHeader,bean.getUser_avatar());
            tvName.setText(HnColorfulNicknameUtil.buildNickname(
                    bean.getUser_nickname(), bean.getUser_colorful_nickname()));
            tvCoin.setCompoundDrawablePadding(HnUtils.dip2px(mActivity,2));
            tvCoin.setText(bean.getCoin() + "");
            tvHint.setText(bean.getContent() + "");
            mHandler.sendEmptyMessageDelayed(MESSAGE_UPDATE,duration);
            HnLogUtils.e("","全服广播 ---> 开始置顶 duration：" + (duration / 1000) + "s");
        }
    }

    private synchronized int removeRepeatData(List<HnBroadCastListModel.DBean.ListBean> list){
        int times_remove = 0;
        try {
            if (list != null && list.size() > 0 && currentBean != null){
                for (int i = list.size() - 1;i >= 0;i--){
                    if (!TextUtils.isEmpty(currentBean.getId())){
                        if (currentBean.getId().equals(list.get(i).getId())){
                            list.remove(i);
                            times_remove++;
                            break;
                        }
                    }
                }
            }
        }catch (Exception e){}
        return times_remove;
    }

    private boolean checkNotHaveRepeat(){
        boolean haveRepeat = false;
        if (mAdapter != null && mAdapter.getData().size() > 0 && currentBean != null && !TextUtils.isEmpty(currentBean.getId())){
            for (int i = 0;i < mAdapter.getData().size()-1;i++){
                HnBroadCastListModel.DBean.ListBean bean = mAdapter.getData().get(i);
                if (bean != null){
                    if (currentBean.getId().equals(bean.getId())){
                        haveRepeat = true;
                        break;
                    }
                }
            }
        }
        return !haveRepeat;
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (mActivity == null || mActivity.isFinishing() || mBiz == null) return;
        mActivity.done();
        if (mBiz.BroadCastList.equals(type)){
            refreshFinish();
            loadMoreFinish(true);
            if (mEmptyLayout != null && loading != null){
                HnUiUtils.showEmptyView(loading,mAdapter.getData().size(),mAdapter,mEmptyLayout);
            }
        }else if (mBiz.BroadCastCurrent.equals(type)){
            updateTopMsgData(null,-1);
            getData();
        }
        if (!TextUtils.isEmpty(msg)){
            HnToastUtils.showBottomToast(msg);
        }
    }

    @Override
    public int getContentViewId() {
        return R.layout.fragment_all_server_broadcast;
    }

    @Override
    public void initView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }
        mBiz = new HnBroadCastBiz(mActivity);
        mBiz.setListener(this);
        initRefresh();
        initRv();
        if (clRoot != null){
            ExtKt.onClick(clRoot,1000,constraintLayout -> {
                if (currentBean != null){
                    if (!"0".equals(currentBean.getRoom_id())){
                        HnRoomEnterActivity.luncher(mActivity, currentBean.getRoom_id(), false, "0", "-1");
                    }else {
                        HnUserHomeActivity.luncher(mActivity,currentBean.getUser_id());
                    }
                }
                return null;
            });
        }
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        EventBus.getDefault().unregister(this);
        mHandler.removeCallbacksAndMessages(null);
    }

    private Gson mGson;
    @Subscribe(threadMode = ThreadMode.MAIN)
    public void eventBusData(EventBusBean event) throws JSONException {
        if (event == null) return;
        if (HnConstants.RoomImMsg.ALL_PLATFORM_BROADCAST.equals(event.getType())) {
            if (mGson == null) {
                mGson = new Gson();
            }
            HnBroadCastModel model = mGson.fromJson(new JSONObject(event.getObj().toString()).getJSONObject("data").toString(), HnBroadCastModel.class);
            if (model != null){
                //当前如果已有置顶，先加到下面列表
                if (currentBean != null){
                    if (checkNotHaveRepeat()){
                        mAdapter.addData(0,currentBean);
                        loadMoreFinish(true);
                        if (recyclerView != null){
                            recyclerView.smoothScrollToPosition(0);
                        }
                    }
                }
                HnBroadCastListModel.DBean.ListBean listBean = new HnBroadCastListModel.DBean.ListBean();
                listBean.setContent(model.getContent());
                listBean.setId(model.getId());
                listBean.setRoom_id(model.getRoom_id());
                listBean.setUser_avatar(model.getUser_avatar());
                listBean.setUser_nickname(model.getUser_nickname());
                listBean.setUser_number(model.getUser_number());
                listBean.setUser_gender(model.getUser_gender());
                listBean.setUser_id(model.getUser_id());
                listBean.setCoin(model.getCoin());
                currentBean = listBean;
                JSONObject jsonObject = new JSONObject(event.getObj().toString());
                String time = jsonObject.getString("time");
                long ser_time = Long.parseLong(time);//当前服务器时间
                updateTopMsgData(currentBean,(Long.parseLong(model.getRemove_time()) - ser_time) * 1000);
            }
        }
    }

    private void initRv() {
        mEmptyLayout = LayoutInflater.from(mActivity).inflate(R.layout.empty_data_layout, (ViewGroup) recyclerView.getParent(), false);
        mLoadLayout = mEmptyLayout.findViewById(R.id.mLoading);
        mLoadLayout.setEmptyText("这片荒土什么也没有~");
        mLoadLayout.setStatus(HnLoadingLayout.Empty);


        recyclerView.setLayoutManager(new HnLinearLayoutManager(mActivity, LinearLayoutManager.VERTICAL, false));
        mAdapter = new HnAllServerBroadcastAdapter();
        mAdapter.getLoadMoreModule().setLoadMoreView(new CustomLoadMoreView());
        mAdapter.getLoadMoreModule().setPreLoadNumber(6);
        mAdapter.getLoadMoreModule().setOnLoadMoreListener(new OnLoadMoreListener() {
            @Override
            public void onLoadMore() {
                if (mAdapter != null && mAdapter.getData().size() > 0){
                    mPage += 1;
                    getData(mAdapter.getData().get(mAdapter.getData().size()-1).getId());
                }
            }
        });
        mAdapter.setOnItemClickListener(new OnItemClickListener() {
            @Override
            public void onItemClick(@NonNull BaseQuickAdapter<?, ?> adapter, @NonNull View view, int position) {
                if (position >= adapter.getData().size() || mActivity == null) return;
                HnBroadCastListModel.DBean.ListBean model = ((HnBroadCastListModel.DBean.ListBean)adapter.getData().get(position));
                if (!"0".equals(model.getRoom_id())){
                    HnRoomEnterActivity.luncher(mActivity, model.getRoom_id(), false, "0", "-1");
                }else {
                    HnUserHomeActivity.luncher(mActivity,model.getUser_id());
                }
            }
        });
        mAdapter.setEmptyView(mEmptyLayout);
        recyclerView.setAdapter(mAdapter);
    }

    private void initRefresh() {
        mRefresh.setMode(PtrFrameLayout.Mode.REFRESH);
        mRefresh.setPtrHandler(new PtrDefaultHandler() {
            @Override
            public void onRefreshBegin(PtrFrameLayout frame) {
                mPage = 1;
                fetchData();
            }
        });
        loading.setOnReloadListener(v -> {
            mPage = 1;
            getData();
        });
        loading.setStatus(HnLoadingLayout.Loading);
    }

    private void getData(String last_log_id){
        if (mBiz != null){
            mBiz.getBroadCastList(mPage,last_log_id);
        }
    }

    private void getData(){
        if (mBiz != null){
            mBiz.getBroadCastList(mPage,"");
        }
    }

    @Override
    public void fetchData() {
        if (mBiz != null){
            mBiz.getCurrentBroadCast();
        }
    }

    protected void refreshFinish() {
        if (mRefresh != null) {
            mRefresh.refreshComplete();
        }
    }

    private void loadMoreFinish(boolean b){
        if (mAdapter != null){
            if (b){
                mAdapter.getLoadMoreModule().loadMoreComplete();
            }else {
                mAdapter.getLoadMoreModule().loadMoreEnd(true);
            }
        }
    }

    private static class MyHandler extends Handler{
        private WeakReference<HnAllServerBroadcastFragment> weakReference;

        MyHandler(HnAllServerBroadcastFragment fragment) {
            this.weakReference = new WeakReference<>(fragment);
        }

        @Override
        public void handleMessage(Message msg) {
            super.handleMessage(msg);
            if (msg.what == MESSAGE_UPDATE){
                HnAllServerBroadcastFragment fragment = weakReference.get();
                if (fragment.mAdapter != null){
                    if (fragment.currentBean != null){

                        if (fragment.checkNotHaveRepeat()){
                            fragment.mAdapter.addData(0,fragment.currentBean);
                            if (fragment.recyclerView != null){
                                fragment.recyclerView.smoothScrollToPosition(0);
                            }
                            fragment.loadMoreFinish(true);
                        }
                    }else {
                        fragment.mPage = 1;
                        fragment.getData();
                    }
                    fragment.updateTopMsgData(null,-1);

                }
            }
        }
    }
}
