package com.yuyin.live.room.dialog.mic;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import androidx.fragment.app.FragmentManager;
import androidx.appcompat.app.AppCompatDialogFragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import android.view.Gravity;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;

import com.hn.library.base.BaseActivity;
import com.hn.library.base.adapter.BaseViewHolder;
import com.hn.library.base.adapter.CommRecyclerAdapter;
import com.hn.library.base.adapter.OnItemClickListener;
import com.hn.library.config.HnUrl;
import com.hn.library.config.NetConstant;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.okgocallback.JsonCallback;
import com.hn.library.recycler.HnLinearLayoutManager;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.recycler.HnMeaRecyclerView;
import com.lzy.okgo.OkGo;
import com.orhanobut.hawk.Hawk;
import com.reslibrarytwo.model.HnRoomMicTimerListModel;
import com.yuyin.live.R;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import butterknife.Unbinder;


/**
 * 类描述：倒计时时长
 * 创建人：刘勇
 * 创建时间：2017/2/22 16:22
 * 修改人：刘勇
 * 修改时间：2017/2/22 16:34
 * 修改备注：
 * Version:  1.0.0
 */

public class HnRoomMicTimerDialog extends AppCompatDialogFragment {
    private final String TIMER_DATA = "timerData";

    @BindView(R.id.mRecycler)
    HnMeaRecyclerView mRecycler;
    @BindView(R.id.loading)
    HnLoadingLayout mLoadLayout;

    private BaseActivity mActivity;
    private static HnRoomMicTimerDialog dialog;

    private List<HnRoomMicTimerListModel.DBean.CountDownListBean> mData = new ArrayList<>();
    private CommRecyclerAdapter mAdapter;
    private Unbinder mUnbinder;
    @Override
    public void onDestroyView() {
        super.onDestroyView();
        if(mUnbinder!=null)mUnbinder.unbind();
    }
    public static HnRoomMicTimerDialog newInstance() {
        dialog = new HnRoomMicTimerDialog();
        return dialog;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        mActivity = (BaseActivity) getActivity();
    }

    @Override
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        View view = View.inflate(mActivity, R.layout.dialog_room_mic_timer, null);
        mUnbinder= ButterKnife.bind(this, view);

        initAdapter();

        getData();
        Dialog dialog = new Dialog(mActivity, R.style.PXBottomDialog);
        dialog.setContentView(view);
        Window window = dialog.getWindow();
        window.setGravity(Gravity.BOTTOM);
        WindowManager.LayoutParams params = window.getAttributes();
        params.width = (mActivity.getWindowManager().getDefaultDisplay().getWidth());
//        params.height = (int) (mActivity.getWindowManager().getDefaultDisplay().getWidth() * 0.8);
        window.setAttributes(params);
        return dialog;
    }

    private void initAdapter() {
        mActivity.setLoadViewState(HnLoadingLayout.Loading, mLoadLayout);
        mRecycler.setLayoutManager(new HnLinearLayoutManager(getActivity(), LinearLayoutManager.VERTICAL, false));
        mAdapter = new CommRecyclerAdapter() {
            @Override
            protected void onBindView(BaseViewHolder holder, int position) {
                if (position >= mData.size()) return;
                holder.setTextViewText(R.id.mTvTime, mData.get(position).getTitle());
            }

            @Override
            protected int getLayoutID(int position) {
                return R.layout.adapter_room_mic_timer;
            }

            @Override
            public int getItemCount() {
                return mData.size();
            }
        };
        mRecycler.setAdapter(mAdapter);
        mAdapter.setOnItemClickListener(new OnItemClickListener() {
            @Override
            public void onItemClick(int position) {
                if (position >= mData.size()) return;
                try{
                    if (mListener != null)
                        mListener.onClick(position, mData.get(position).getDuration() + "");
                }catch (Exception e){}

                dialogDismiss();
            }
        });
    }

    private boolean isServer = false;

    private void getData() {
        List<HnRoomMicTimerListModel.DBean.CountDownListBean> mOldData = Hawk.get(TIMER_DATA);
        if (mOldData == null || mOldData.size() < 1) {
            isServer = true;
        } else {
            isServer = false;
            mData.clear();
            mData.addAll(mOldData);
            if (mAdapter != null) mAdapter.notifyDataSetChanged();
            showEmptyView();
        }
        getServerData();
    }

    private void getServerData() {
        OkGo.<HnRoomMicTimerListModel>post(NetConstant.setHttpUrl(HnUrl.LIVE_ROOM_COUNTDOWN_CONFIG))
                .execute(new JsonCallback<HnRoomMicTimerListModel>() {
                    @Override
                    public void onRequestSuccess(HnRoomMicTimerListModel model, String response) {
                        if (getActivity() == null || isDetached()) return;
                        if (model.getD().getCount_down_list() != null &&
                                model.getD().getCount_down_list().size() > 0) {
                            Hawk.put(TIMER_DATA, model.getD().getCount_down_list());
                        }
                        if (isServer) {
                            if (model.getD() != null && model.getD().getCount_down_list() != null) {
                                mData.addAll(model.getD().getCount_down_list());
                                if (mAdapter != null) mAdapter.notifyDataSetChanged();
                            }
                            showEmptyView();
                        }

                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (getActivity() == null || isDetached()) return;
                        if (isServer) {
                            showEmptyView();
                            HnToastUtils.showBottomToast(msg);
                        }
                    }
                });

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


    /**
     * 没有直播列表数据时调用
     */
    public synchronized void showEmptyView() {
        mActivity.setLoadViewState(HnLoadingLayout.Success, mLoadLayout);
        if (mData == null || mData.size() < 1) {
            mActivity.setLoadViewState(HnLoadingLayout.Empty, mLoadLayout);
        }
        mActivity.setNetwork(mLoadLayout);

    }


    /**
     * dialog消失
     */
    private void dialogDismiss() {
        if (dialog != null) {
            dialog.dismissAllowingStateLoss();
            dialog = null;
        }
    }

    @Override
    public void onDismiss(DialogInterface dialog) {
        super.onDismiss(dialog);

    }


    @OnClick(R.id.mTvCancel)
    public void onViewClicked() {
        dialogDismiss();
    }

    public interface OnItemTimeClickListener {
        void onClick(int position, String time);
    }

    private OnItemTimeClickListener mListener;

    public HnRoomMicTimerDialog setOnItemTimeClickListener(OnItemTimeClickListener listener) {
        this.mListener = listener;
        return this;
    }


}
