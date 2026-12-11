package com.yuyin.live.room.dialog.radio;

import android.app.Activity;
import android.app.Dialog;
import android.os.Bundle;
import androidx.fragment.app.FragmentManager;
import androidx.appcompat.app.AppCompatDialogFragment;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;

import com.hn.library.config.HnUrl;
import com.hn.library.config.NetConstant;
import com.hn.library.okgocallback.HnHashMap;
import com.hn.library.okgocallback.JsonCallback;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.lzy.okgo.OkGo;
import com.reslibrarytwo.model.HnRoomRadioGuradMessageModel;
import com.yuyin.live.R;

import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import butterknife.Unbinder;


/**
 * 类描述：电台守护上位选择
 * 创建人：刘勇
 * 创建时间：2017/2/22 16:22
 * 修改人：刘勇
 * 修改时间：2017/2/22 16:34
 * 修改备注：
 * Version:  1.0.0
 */

public class HnRoomRadioGuardMicDialog extends AppCompatDialogFragment {


    @BindView(R.id.mTvGuradLv3)
    TextView mTvGuradLv3;
    @BindView(R.id.mTvGuradLv2)
    TextView mTvGuradLv2;
    @BindView(R.id.mTvGuradLv1)
    TextView mTvGuradLv1;
    @BindView(R.id.mTvCancel)
    TextView mTvCancel;
    private Activity mActivity;
    private static HnRoomRadioGuardMicDialog dialog;
    private String mRoomId, mHostUserId, mUserId = "-1";
    private boolean mIsInvite = false;

    private HnRoomRadioGuradMessageModel.DBean mBean;
    private Unbinder mUnbinder;
    @Override
    public void onDestroyView() {
        super.onDestroyView();
        if(mUnbinder!=null)mUnbinder.unbind();
    }
    public static HnRoomRadioGuardMicDialog newInstance(String roomId, String hostUserId, String userId, boolean isInvite) {
        dialog = new HnRoomRadioGuardMicDialog();
        Bundle bundle = new Bundle();
        bundle.putString("roomId", roomId);
        bundle.putString("hostUserId", hostUserId);
        bundle.putString("userId", userId);
        bundle.putBoolean("isInvite", isInvite);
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
        mRoomId = getArguments().getString("roomId");
        mHostUserId = getArguments().getString("hostUserId");
        mIsInvite = getArguments().getBoolean("isInvite", false);
        mUserId = getArguments().getString("userId", "-1");

        View view = View.inflate(mActivity, R.layout.dialog_room_radio_guard_mic, null);
       mUnbinder= ButterKnife.bind(this, view);

        if (mIsInvite) {
            mTvCancel.setVisibility(View.GONE);
        } else {
            mTvCancel.setVisibility(View.VISIBLE);
        }

        getMyGuradMessage(true, 0);
        Dialog dialog = new Dialog(mActivity, R.style.PXBottomDialog);
        dialog.setContentView(view);
        dialog.setCanceledOnTouchOutside(true);
        Window window = dialog.getWindow();

        window.setGravity(Gravity.BOTTOM);
        WindowManager.LayoutParams params = window.getAttributes();
        params.width = (mActivity.getWindowManager().getDefaultDisplay().getWidth());
        window.setAttributes(params);
        return dialog;
    }


    @Override
    public void show(FragmentManager manager, String tag) {
        try {
            //在每个add事务前增加一个remove事务，防止连续的add
            manager.beginTransaction().remove(this).commitAllowingStateLoss();
            super.show(manager, "roomRadioGuradMic");
        } catch (Exception e) {
            //同一实例使用不同的tag会异常,这里捕获一下
            e.printStackTrace();
        }

    }


    @OnClick({R.id.mTvGuradLv3, R.id.mTvGuradLv2, R.id.mTvGuradLv1, R.id.mTvCancel})
    public void onViewClicked(View view) {
        switch (view.getId()) {
            case R.id.mTvGuradLv3:
                if (mBean == null) {
                    getMyGuradMessage(false, 3);
                } else {
                    setGuradLv3();
                }

                break;
            case R.id.mTvGuradLv2:
                if (mBean == null) {
                    getMyGuradMessage(false, 2);
                } else {
                    setGuradLv2();
                }
                break;
            case R.id.mTvGuradLv1:
                if (mBean == null) {
                    getMyGuradMessage(false, 1);
                } else {
                    setGuradLv1();
                }
                break;
            case R.id.mTvCancel:
                if (mListener != null) {
                    mListener.onClick(-1, "N");
                }
                break;
        }
        dismissAllowingStateLoss();
    }

    /**
     * 黄金
     */
    private void setGuradLv3() {
        if (mListener != null) {
            mListener.onClick(3, mBean.getGold_flg());
        }
    }

    /**
     * 白银
     */
    private void setGuradLv2() {
        if (mListener != null) {
            mListener.onClick(2, mBean.getSilver_flg());
        }
    }

    /**
     * 青铜
     */
    private void setGuradLv1() {
        if (mListener != null) {
            mListener.onClick(1, mBean.getBronze_flg());
        }
    }

    private void getMyGuradMessage(boolean isFirst, int lv) {
        HnHashMap map = new HnHashMap();
        map.put("room_id", mRoomId);
        map.put("guard_user_id", mHostUserId);
        if (!TextUtils.isEmpty(mUserId) && !"-1".equals(mUserId)) {
            map.put("show_user_id", mUserId);
        }
        OkGo.<HnRoomRadioGuradMessageModel>post(NetConstant.setHttpUrl(HnUrl.ROOM_RADIO_MYGUARD))
                .params(map)
                .isMultipart(true)
                .execute(new JsonCallback<HnRoomRadioGuradMessageModel>() {
                    @Override
                    public void onRequestSuccess(HnRoomRadioGuradMessageModel model, String response) {
                        if (getActivity() == null || model.getD() == null) return;
                        mBean = model.getD();
                        setMessage();
                        if (!isFirst) {
                            if (1 == lv) {
                                setGuradLv1();
                            } else if (2 == lv) {
                                setGuradLv2();
                            } else if (3 == lv) {
                                setGuradLv3();
                            }
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (getActivity() == null) return;
                        HnToastUtils.showToastShort(msg);
                    }
                });
    }

    private void setMessage() {
        if (mTvGuradLv1 == null || mTvGuradLv2 == null) return;
        if (mBean == null) return;
        if ("N".equals(mBean.getBronze_flg())) {
            mTvGuradLv1.setText(R.string.not_open);
            mTvGuradLv1.setSelected(false);
        } else {
            mTvGuradLv1.setText(HnUiUtils.getString(R.string.surplus) + mBean.getBronze_show());
            mTvGuradLv1.setSelected(true);
        }

        if ("N".equals(mBean.getSilver_flg())) {
            mTvGuradLv2.setText(R.string.not_open);
            mTvGuradLv2.setSelected(false);
        } else {
            mTvGuradLv2.setText(HnUiUtils.getString(R.string.surplus) + mBean.getSilver_show());
            mTvGuradLv2.setSelected(true);
        }

        if ("N".equals(mBean.getGold_flg())) {
            mTvGuradLv3.setText(R.string.not_open);
            mTvGuradLv3.setSelected(false);
        } else {
            mTvGuradLv3.setText(HnUiUtils.getString(R.string.surplus) + mBean.getGold_show());
            mTvGuradLv3.setSelected(true);
        }
    }


    public interface OnRadioGuardMicClickListener {
        void onClick(int lv, String flg);
    }

    private OnRadioGuardMicClickListener mListener;

    public HnRoomRadioGuardMicDialog setOnRadioGuardMicClickListener(OnRadioGuardMicClickListener listener) {
        this.mListener = listener;
        return dialog;
    }
}
