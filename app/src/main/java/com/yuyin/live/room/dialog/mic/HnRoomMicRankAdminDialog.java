package com.yuyin.live.room.dialog.mic;

import com.hn.library.utils.HnColorfulNicknameUtil;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import androidx.fragment.app.FragmentManager;
import androidx.appcompat.app.AppCompatDialogFragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;

import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.base.adapter.BaseViewHolder;
import com.hn.library.base.adapter.CommRecyclerAdapter;
import com.hn.library.config.HnConstants;
import com.hn.library.dialog.HnTipDialog;
import com.hn.library.dialogDismissLis.HnOnDialogDismissBean;
import com.hn.library.dialogDismissLis.HnOnDialogDismissListener;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.recycler.HnLinearLayoutManager;
import com.hn.library.refresh.PtrClassicFrameLayout;
import com.hn.library.refresh.PtrFrameLayout;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.view.edit.HnSkinTextView;
import com.reslibrarytwo.bean.FuserBean;
import com.reslibrarytwo.event.EventBusBean;
import com.yuyin.live.R;
import com.yuyin.live.biz.HnRoomBiz;
import com.yuyin.live.room.TtRoomConstans;
import com.yuyin.live.room.model.HnRoomMicSeatWaitModel;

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
 * 类描述：用户上麦队列  当前排名
 * 创建人：刘勇
 * 创建时间：2017/2/22 16:22
 * 修改人：刘勇
 * 修改时间：2017/2/22 16:34
 * 修改备注：
 * Version:  1.0.0
 */

public class HnRoomMicRankAdminDialog extends AppCompatDialogFragment implements BaseRequestStateListener {
    @BindView(R.id.mTvRankNum)
    TextView mTvRankNum;
    @BindView(R.id.mTvQuitOrClear)
    TextView mTvQuitOrClear;
    @BindView(R.id.mRecycler)
    RecyclerView mRecycler;
    @BindView(R.id.ptr_refresh)
    PtrClassicFrameLayout mRefresh;
    @BindView(R.id.loading)
    HnLoadingLayout mLoadLayout;

    private BaseActivity mActivity;
    private static HnRoomMicRankAdminDialog dialog;

    private String mRoomId, mTip;
    private HnRoomBiz mRoomBiz;
    private int mPage = 1;
    private int mWaitNum = 0;

    private HnOnDialogDismissBean mBean;
    private List<HnRoomMicSeatWaitModel.DBean.UserListBean> mData = new ArrayList<>();
    private CommRecyclerAdapter mAdapter;
    private Unbinder mUnbinder;

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        if (mUnbinder != null) mUnbinder.unbind();
    }

    public static HnRoomMicRankAdminDialog newInstance(String roomId, String tip) {
        dialog = new HnRoomMicRankAdminDialog();
        Bundle bundle = new Bundle();
        bundle.putString("roomId", roomId);
        bundle.putString("tip", tip);
        dialog.setArguments(bundle);
        return dialog;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        mActivity = (BaseActivity) getActivity();
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }
    }

    @Override
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        mRoomId = getArguments().getString("roomId");
        mTip = getArguments().getString("tip");
        mRoomBiz = new HnRoomBiz(mActivity);
        mRoomBiz.setListener(this);
        View view = View.inflate(mActivity, R.layout.dialog_room_mic_rank_admin, null);
        mUnbinder = ButterKnife.bind(this, view);


        mTvRankNum.setText(HnUiUtils.getString(R.string.now_room_admin_mic_rank_num_colon) + "0");

        initAdapter();
        initListener();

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

    @OnClick(R.id.mTvQuitOrClear)
    public void onViewClicked() {
        if (mData.size() == 0) {
            dialogDismiss();
            return;
        }
        mTvQuitOrClear.setEnabled(false);
        mRoomBiz.setRoomClearMicWaitList(mRoomId, TtRoomConstans.ROOM_WAIT_BOSS.equals(mTip) ? TtRoomConstans.ROOM_WAIT_NORMAL : "all");
    }

    private void initAdapter() {
        mRecycler.setLayoutManager(new HnLinearLayoutManager(getActivity(), LinearLayoutManager.VERTICAL, false));
        mAdapter = new CommRecyclerAdapter() {
            @Override
            protected void onBindView(BaseViewHolder holder, int position) {
                if (position >= mData.size()) return;
                holder.setTextViewText(R.id.mTvNum, position + 1 + "");
                HnSkinTextView mTvName = holder.getView(R.id.mTvName);
                mTvName.setText( HnColorfulNicknameUtil.buildNickname(mData.get(position).getUser_nickname(), mData.get(position).getUser_colorful_nickname()));
                FrescoExtKt.setControllerDefUrl(holder.getView(R.id.mIvImg), mData.get(position).getUser_avatar());
                holder.getView(R.id.mTvGoMic).setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        if (position >= mData.size()) return;
                        if (TtRoomConstans.ROOM_CATE_RADIO.equals(mTip)) {
                            if ("gold_guard".equals(mData.get(position).getTeam_select())) {
                                mRoomBiz.setRoomInviteUserMic(mRoomId, mData.get(position).getUser_id(), 1, position);
                            } else if ("silver_guard".equals(mData.get(position).getTeam_select())) {
                                mRoomBiz.setRoomInviteUserMic(mRoomId, mData.get(position).getUser_id(), 2, position);
                            } else {
                                mRoomBiz.setRoomInviteUserMic(mRoomId, mData.get(position).getUser_id(), 3, position);
                            }
                        } else {
                            mRoomBiz.setRoomInviteUserMic(mRoomId, mData.get(position).getUser_id(), -1, position);
                        }

                    }
                });
                // 'red(红队)', 'blue(蓝队)', 'rand(随机)', 'gold_guard(黄金守护)', 'silver_guard(白银守护)', 'bronze_guard(青铜守护)'
                if (TtRoomConstans.ROOM_CATE_TEAMBATTLES.equals(mTip)) {
                    holder.getView(R.id.mTvGoMic).setSelected(false);
                    if ("red".equals(mData.get(position).getTeam_select())) {
                        holder.getView(R.id.mTvGoMic).setBackgroundResource(R.drawable.shape_gradient_team_red);
                    } else if ("blue".equals(mData.get(position).getTeam_select())) {
                        holder.getView(R.id.mTvGoMic).setBackgroundResource(R.drawable.shape_gradient_team_blue);
                    } else {
                        holder.getView(R.id.mTvGoMic).setBackgroundResource(R.drawable.shape_gradient_team_other);
                    }

                } else if (TtRoomConstans.ROOM_CATE_RADIO.equals(mTip)) {
                    holder.getView(R.id.mTvGoMic).setSelected(true);
                    if ("gold_guard".equals(mData.get(position).getTeam_select())) {
                        mTvName.setRightDrawable(R.drawable.icon_radio_gurad_min_lv_3);
                    } else if ("silver_guard".equals(mData.get(position).getTeam_select())) {
                        mTvName.setRightDrawable(R.drawable.icon_radio_gurad_min_lv_2);
                    } else {
                        mTvName.setRightDrawable(R.drawable.icon_radio_gurad_min_lv_1);
                    }

                } else {
                    holder.getView(R.id.mTvGoMic).setSelected(true);
                }
            }

            @Override
            protected int getLayoutID(int position) {
                return R.layout.adapter_room_user_mic_rank;
            }

            @Override
            public int getItemCount() {
                return mData.size();
            }
        };
        mRecycler.setAdapter(mAdapter);

    }

    private void initListener() {
        mRefresh.setMode(PtrFrameLayout.Mode.REFRESH);
        mActivity.setLoadViewState(HnLoadingLayout.Loading, mLoadLayout);
        mLoadLayout.setOnReloadListener(new HnLoadingLayout.OnReloadListener() {
            @Override
            public void onReload(View v) {
                mPage = 1;
                getData();
            }
        });

    }

    private void getData() {
        if (mRoomBiz != null) mRoomBiz.getRoomMicWaitList(mRoomId, mPage);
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


    @Override
    public void requesting() {

    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (mActivity == null || mRoomBiz == null) return;
        if (mTvQuitOrClear != null) mTvQuitOrClear.setEnabled(true);
        if (mRoomBiz.RoomMicSeatWaitList.equals(type)) {
            refreshFinish();
            HnRoomMicSeatWaitModel model = (HnRoomMicSeatWaitModel) obj;
            if (model == null || model.getD() == null || model.getD().getUser_list() == null) {
                showEmptyView();
            } else {
                if (mPage == 1) mData.clear();
                mData.addAll(model.getD().getUser_list());
                mAdapter.notifyDataSetChanged();
                showEmptyView();
            }
            mWaitNum = model.getD().getNew_wait_count().getOrdinary();

            if (mTvRankNum != null) {
                mTvRankNum.setText(HnUiUtils.getString(R.string.now_room_admin_mic_rank_num_colon) + mWaitNum);
            }
            if(mData.size()==0){
              if(mTvQuitOrClear!=null)  mTvQuitOrClear.setVisibility(View.GONE);
            }else {
                if(mTvQuitOrClear!=null)  mTvQuitOrClear.setVisibility(View.VISIBLE);
            }
        } else if (mRoomBiz.RoomHostInviteUserMic.equals(type)) {
            mWaitNum = mWaitNum - 1;

            int pos = Integer.parseInt(obj.toString());
            if (pos >= mData.size()) {
                dialogDismiss();
                return;
            }
            mData.remove(pos);
            if (mAdapter != null) mAdapter.notifyDataSetChanged();
            dialogDismiss();

        } else if (mRoomBiz.RoomClearMicSeatWait.equals(type)) {
            mData.clear();
            mWaitNum = 0;
            if(mTvQuitOrClear!=null)  mTvQuitOrClear.setVisibility(View.GONE);
            if (mAdapter != null) mAdapter.notifyDataSetChanged();
            HnToastUtils.showToastShort("已清空");
            dialogDismiss();
        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (mActivity == null || mRoomBiz == null) return;
        if (mTvQuitOrClear != null) mTvQuitOrClear.setEnabled(true);
        if (mRoomBiz.RoomMicSeatWaitList.equals(type)) {
            if (mTvQuitOrClear != null) mTvQuitOrClear.setVisibility(View.GONE);
            refreshFinish();
            showEmptyView();
        } else {
            mActivity.setTipDialog(msg, HnTipDialog.Builder.ICON_TYPE_FAIL);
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

    protected void refreshFinish() {
        if (mRefresh != null) mRefresh.refreshComplete();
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
        EventBus.getDefault().unregister(this);
        if(mWaitNum<0)mWaitNum=0;
        if (mBean == null) mBean = new HnOnDialogDismissBean();
        mBean.setWaitCount(mWaitNum + "");
        mBean.setMyWaitFlg("N");
        if (mDisMissListener != null)
            mDisMissListener.onDismiss(mBean);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public synchronized void micSeatNumChange(EventBusBean bean) {
        if (HnConstants.RoomImMsg.Add_RoomWaitMicSeat_Num.equals(bean.getType())) {
            seatNumChange(true, (FuserBean) bean.getObj());
        } else if (HnConstants.RoomImMsg.Leave_RoomWaitMicSeat_Num.equals(bean.getType())) {
            if (1 == bean.getPos()) {
                mData.clear();
                if (mAdapter != null) mAdapter.notifyDataSetChanged();
                showEmptyView();
                mWaitNum = 0;
                dialogDismiss();
                return;
            }
            seatNumChange(false, (FuserBean) bean.getObj());
        }
    }

    private synchronized void seatNumChange(boolean isAdd, FuserBean bean) {
        if (bean == null || TextUtils.isEmpty(bean.getUser_id())) return;
        int pos = -1;
        for (int i = 0; i < mData.size(); i++) {
            if (bean.getUser_id().equals(mData.get(i).getUser_id())) {
                pos = i;
                break;
            }
        }
        if (isAdd) {
            mWaitNum++;
            if (pos == -1)
                mData.add(new HnRoomMicSeatWaitModel.DBean.UserListBean(bean.getUser_id(), bean.getUser_avatar(), bean.getUser_nickname()));
        } else {
            if (pos > -1)
                mData.remove(pos);
        }
        if (mTvRankNum != null) {
            if (mWaitNum < 0) mWaitNum = 0;
            mTvRankNum.setText(HnUiUtils.getString(R.string.now_room_admin_mic_rank_num_colon) + mWaitNum);
        }
        if (mAdapter != null) mAdapter.notifyDataSetChanged();
        showEmptyView();
    }

    private HnOnDialogDismissListener mDisMissListener;

    public HnRoomMicRankAdminDialog setOnItemClickListener(HnOnDialogDismissListener listener) {
        this.mDisMissListener = listener;
        return this;
    }
}
