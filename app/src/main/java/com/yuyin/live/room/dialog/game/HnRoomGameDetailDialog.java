package com.yuyin.live.room.dialog.game;

import android.app.Dialog;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentManager;
import androidx.appcompat.app.AppCompatDialogFragment;

import android.text.TextUtils;
import android.text.method.ScrollingMovementMethod;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;

import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.utils.HnToastUtils;
import com.reslibrarytwo.event.HnRoomGameEventBusModel;
import com.yuyin.live.R;
import com.yuyin.live.biz.HnRoomGameBiz;
import com.hn.library.ext.ExtKt;
import com.yuyin.live.room.model.HnRoomGameMethodModel;

import org.greenrobot.eventbus.EventBus;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/**
 * 玩法列表
 **/
public class HnRoomGameDetailDialog extends AppCompatDialogFragment implements BaseRequestStateListener {

    private BaseActivity mActivity;
    private static HnRoomGameDetailDialog dialog;
    private HnRoomGameMethodModel.DBean.ListBean listBean;

    private HnRoomGameBiz mGameBiz;
    private String mRoomId;
    private boolean isHost;

    public static HnRoomGameDetailDialog newInstance(String mRoomId, HnRoomGameMethodModel.DBean.ListBean listBean, boolean isHost) {
        dialog = new HnRoomGameDetailDialog();
        Bundle bundle = new Bundle();
        bundle.putString("roomId", mRoomId);
        bundle.putParcelable("listBean", listBean);
        bundle.putBoolean("isHost", isHost);
        dialog.setArguments(bundle);
        return dialog;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        mActivity = (BaseActivity) getActivity();

    }


    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        if (getArguments() != null){
            listBean = getArguments().getParcelable("listBean");
            mRoomId = getArguments().getString("roomId");
            isHost = getArguments().getBoolean("isHost");
        }
        mGameBiz = new HnRoomGameBiz();
        View view = View.inflate(mActivity, R.layout.dialog_room_game_detail, null);
//        view.findViewById(R.id.tvIWantPlayIt).setVisibility(isHost ? View.GONE : View.VISIBLE);
        view.findViewById(R.id.ivBack).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dismissAllowingStateLoss();
            }
        });
        ExtKt.onClick(view.findViewById(R.id.tvIWantPlayIt), 1000, new Function1<View, Unit>() {
            @Override
            public Unit invoke(View view) {
                mGameBiz.gameIWantToPlay(mRoomId, listBean.getRoom_game_id(), new BaseRequestStateListener() {
                    @Override
                    public void requesting() { }
                    @Override
                    public void requestSuccess(String type, String response, Object obj) {
                        if (mActivity == null || mActivity.isFinishing() || !isAdded()) return;
                        if (!TextUtils.isEmpty(response)){
                            HnToastUtils.showCenterToast(response);
                        }
                        dismissAllowingStateLoss();
                        EventBus.getDefault().post(new HnRoomGameEventBusModel(HnRoomGameEventBusModel.TYPE_GAME_LIST_DISMISS_DIALOG));
                    }

                    @Override
                    public void requestFail(String type, int code, String msg) {
                        if (mActivity == null || mActivity.isFinishing() || !isAdded()) return;
                        HnToastUtils.showCenterToast(msg);
                        dismissAllowingStateLoss();
                        EventBus.getDefault().post(new HnRoomGameEventBusModel(HnRoomGameEventBusModel.TYPE_GAME_LIST_DISMISS_DIALOG));
                    }
                });
                return null;
            }
        });
        TextView tvContent = view.findViewById(R.id.tvContent);
        tvContent.setMovementMethod(ScrollingMovementMethod.getInstance());
        if (listBean != null){
            tvContent.setText(listBean.getRoom_game_detail());
            ((TextView)view.findViewById(R.id.tVtitle)).setText(listBean.getRoom_game_name());
        }
        return view;
    }


    @Override
    public void onResume() {
        super.onResume();
        if (getDialog() != null){
            if (getDialog().getWindow() != null){
                getDialog().getWindow().setLayout(
                        mActivity.getWindowManager().getDefaultDisplay().getWidth(),
                        (int) (mActivity.getWindowManager().getDefaultDisplay().getHeight() * 0.6)
                );
            }
        }
    }

    @Override
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        return initDialog();
    }

    private Dialog initDialog() {
        Dialog dialog = new Dialog(mActivity, R.style.PXBottomDialog);
        if (getView() != null){
            dialog.setContentView(getView());
        }
        Window window = dialog.getWindow();
        window.setGravity(Gravity.BOTTOM);
        WindowManager.LayoutParams params = window.getAttributes();
        params.width = (mActivity.getWindowManager().getDefaultDisplay().getWidth());
        params.height = (int) ((mActivity.getWindowManager().getDefaultDisplay().getHeight()) * 0.5);
        window.setAttributes(params);
        return dialog;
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

    }

    @Override
    public void requestFail(String type, int code, String msg) {

    }
}