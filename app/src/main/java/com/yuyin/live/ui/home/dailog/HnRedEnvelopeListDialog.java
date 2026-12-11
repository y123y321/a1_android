package com.yuyin.live.ui.home.dailog;

import static com.hn.library.utils.HnUtils.checkConnectionOk;

import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.Color;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.util.Log;
import android.view.Gravity;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.core.content.ContextCompat;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.hn.library.HnBaseApplication;
import com.hn.library.base.BaseActivity;
import com.hn.library.base.adapter.BaseViewHolder;
import com.hn.library.base.adapter.CommRecyclerAdapter;
import com.hn.library.config.HnUrl;
import com.hn.library.config.NetConstant;
import com.hn.library.control.HnUserControl;
import com.hn.library.ext.ExtKt;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.okgocallback.JsonCallback;
import com.hn.library.progressbar.progress.MagicProgressBar;
import com.hn.library.recycler.HnLinearLayoutManager;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.view.edit.HnSkinTextView;
import com.hn.library.writelog.HnWriteLogSDCard;
import com.lzy.okgo.OkGo;
import com.reslibrarytwo.model.HnSkillMyTaskModel;
import com.yuyin.live.R;
import com.yuyin.live.floatingview.FloatingView;
import com.yuyin.live.floatingview.RedEnvelopeFloatingView;
import com.yuyin.live.room.activity.HnRoomEnterActivity;
import com.yuyin.live.room.model.HnRedEnvelopeListModel;
import com.yuyin.live.room.model.HnRoomGameMethodModel;
import com.yuyin.live.room.model.TtRoomMessageInfoModel;
import com.yuyin.live.ui.skill.activity.HnSkillManitoExclusiveMyActivity;
import com.yuyin.live.ui.web.HnWebActivity;

import org.greenrobot.eventbus.EventBus;

import java.util.ArrayList;
import java.util.List;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/**
 * 发红包房间弹窗
 */
public class HnRedEnvelopeListDialog extends DialogFragment implements View.OnClickListener {

    private BaseActivity mActivity;
    private CommRecyclerAdapter mRedEnvelopeRoomAdapter;
    private static List<HnRedEnvelopeListModel.DBean.ListBean> redEnvelopeList = new ArrayList<>();
    private RecyclerView mRecycler;
    private LinearLayout mloadingView;
    private static HnRedEnvelopeListDialog dialog;

    public static HnRedEnvelopeListDialog getInstance( List<HnRedEnvelopeListModel.DBean.ListBean> list) {
        if(dialog == null){
            dialog = new HnRedEnvelopeListDialog();
        }
        redEnvelopeList = list;
        return dialog;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        mActivity = (BaseActivity) getActivity();
    }

    @Override
    public Dialog onCreateDialog(Bundle savedInstanceState) {

        View view = View.inflate(mActivity, R.layout.dialog_red_envelope_list, null);
        Dialog dialog = new Dialog(mActivity, R.style.PXRightDialog);
        dialog.setContentView(view);
        dialog.setCanceledOnTouchOutside(true);
        Window alertWindow = dialog.getWindow();
        alertWindow.setGravity(Gravity.BOTTOM);
        //初始化组件
        initView(view);
        WindowManager.LayoutParams params = alertWindow.getAttributes();
        params.width = mActivity.getWindowManager().getDefaultDisplay().getWidth();
        alertWindow.setAttributes(params);
        return dialog;
    }

    public void setData(List<HnRedEnvelopeListModel.DBean.ListBean> data){
        this.redEnvelopeList.clear();
        this.redEnvelopeList.addAll(data);
        if( this.mRedEnvelopeRoomAdapter != null){
            this.mRedEnvelopeRoomAdapter.notifyDataSetChanged();
        }
    }

    private void initRv(){
        this.mRedEnvelopeRoomAdapter = new CommRecyclerAdapter() {
            @Override
            protected void onBindView(BaseViewHolder holder, int position) {
                if (position >= redEnvelopeList.size()) return;
                HnRedEnvelopeListModel.DBean.ListBean bean = redEnvelopeList.get(position);
                if (bean == null) return;
                FrescoExtKt.setControllerDefUrl(holder.getView(R.id.mIvImg), bean.getRoom_cover());
                holder.getView(R.id.mTvGet).setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        if (!checkConnectionOk(HnBaseApplication.getContext())) {
                            HnToastUtils.showCenterToast("请检查网络");
                            return;
                        }
                        HnRoomEnterActivity.luncher(getActivity(), bean.getRoom_id(), false, "0", "");
                        dismissAllowingStateLoss();
                    }
                });
                HnSkinTextView tvName =  holder.getView(R.id.mTvName);
                tvName.setText(bean.getRoom_name());
                TextView  tvCount = holder.getView(R.id.mTvCount);
                tvCount.setText(bean.getRed_number());
                ///UI需求变更
//                String des = bean.getRed_des();
//                SpannableStringBuilder ssb = new SpannableStringBuilder(des);
//                ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(Color.parseColor("#FFEB4929"));
//                ssb.setSpan(foregroundColorSpan, 0, bean.getRed_number().length(), Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
                TextView  tvDes = holder.getView(R.id.mTvDes);
                tvDes.setText(bean.getRed_des());
            }

            @Override
            protected int getLayoutID(int position) {
                return R.layout.adapter_home_red_envelope_item;
            }

            @Override
            public int getItemCount() {
                return redEnvelopeList.size();
            }
        };
        mRecycler.setLayoutManager(new HnLinearLayoutManager(mActivity, LinearLayoutManager.VERTICAL, false));
        mRecycler.setHasFixedSize(true);
        mRecycler.setAdapter(mRedEnvelopeRoomAdapter);
    }
    private void initView(View view) {
        mRecycler = view.findViewById(R.id.mRecycler);
        mloadingView = view.findViewById(R.id.loading_view);
        view.findViewById(R.id.mIvRefresh).setOnClickListener(this);
        initRv();
    }

    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.mIvRefresh:
                getRedEnvelopeList();
                break;
            case R.id.mLl:
                dismiss();
                break;
        }
    }

    @Override
    public void onDismiss(DialogInterface dialog) {
        super.onDismiss(dialog);
        if (listener != null)
            listener.onDismiss();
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

    private OnDismissListener listener;

    public HnRedEnvelopeListDialog setOnDismissListener(OnDismissListener listener) {
        this.listener = listener;
        return this;
    }

    public interface OnDismissListener {
        void onDismiss();
    }

    private void getRedEnvelopeList() {
        mloadingView.setVisibility(View.VISIBLE);
        OkGo.getInstance().cancelTag(RedEnvelopeFloatingView.class.getSimpleName());
        OkGo.<HnRedEnvelopeListModel>post(NetConstant.setHttpUrl(HnUrl.LIVE_RED_ENVELOPE_DELIVERY))
                .tag(RedEnvelopeFloatingView.class.getSimpleName())
                .execute(new JsonCallback<HnRedEnvelopeListModel>() {
                    @Override
                    public void onRequestSuccess(HnRedEnvelopeListModel model, String response) {
                        if(model != null){
                            if(model.getD().getList() != null && !model.getD().getList().isEmpty()){
                                EventBus.getDefault().post(model.getD());
                                setData(model.getD().getList());
                            }
                        }
                        mloadingView.setVisibility(View.GONE);
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        HnToastUtils.showBottomToast(msg);
                        mloadingView.setVisibility(View.GONE);
                    }
                });
    }



}

