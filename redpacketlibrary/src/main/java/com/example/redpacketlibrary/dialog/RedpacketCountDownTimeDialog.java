package com.example.redpacketlibrary.dialog;

import android.app.Dialog;
import android.graphics.Color;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatDialogFragment;
import androidx.fragment.app.FragmentManager;

import com.example.redpacketlibrary.R;
import com.example.redpacketlibrary.adapter.CountDownTimeAdapter;
import com.example.redpacketlibrary.bean.CountDownTimeModel;
import com.hn.library.base.BaseActivity;
import com.hn.library.base.adapter.CommRecyclerAdapter;
import com.wx.wheelview.widget.WheelView;
import java.util.ArrayList;
import java.util.List;

public class RedpacketCountDownTimeDialog extends AppCompatDialogFragment implements View.OnClickListener{

    TextView mTvCancel;
    TextView mTvSure;
    OnSelectItemListener onSelectItemListener;
    WheelView mWheel;
    CountDownTimeAdapter wheelAdapter;
    CountDownTimeModel selectedModel;

    public RedpacketCountDownTimeDialog setOnSelectItemListener(OnSelectItemListener onSelectItemListener) {
        this.onSelectItemListener = onSelectItemListener;
        return this;
    }

    public RedpacketCountDownTimeDialog setSelectedModel(CountDownTimeModel model) {
        this.selectedModel = model;
        return this;
    }

    private CommRecyclerAdapter mAdapter;
    private BaseActivity mActivity;
    private static RedpacketCountDownTimeDialog dialog;

    public static List<CountDownTimeModel> mDataList = new ArrayList<CountDownTimeModel>(){{
        add(new CountDownTimeModel("5分钟",5));
        add(new CountDownTimeModel("4分钟",4));
        add(new CountDownTimeModel("3分钟",3));
        add(new CountDownTimeModel("2分钟",2));
        add(new CountDownTimeModel("1分钟",1));
        add(new CountDownTimeModel("不限",0));
    }};

    @Override
    public void onDestroyView() {
        super.onDestroyView();
    }

    public static RedpacketCountDownTimeDialog newInstance() {
        dialog = new RedpacketCountDownTimeDialog();
        return dialog;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        mActivity = (BaseActivity) getActivity();
    }

    @Override
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        View view = View.inflate(mActivity, R.layout.dialog_redpacket_countdown_time, null);
        mWheel = view.findViewById(R.id.mWheel);
        mTvCancel = view.findViewById(R.id.mTvCancel);
        mTvCancel.setOnClickListener(this);
        mTvSure = view.findViewById(R.id.mTvSure);
        mTvSure.setOnClickListener(this);

        wheelAdapter = new CountDownTimeAdapter(mActivity);
        mWheel.setSkin(WheelView.Skin.None); // common皮肤
        // 设置数据集合

        if(selectedModel == null){
            mWheel.setSelection(mDataList.size()-1);
        }else{
           int index =  mDataList.indexOf(selectedModel);
           if(index<0){
               mWheel.setSelection(mDataList.size()-1);
           }else{
               mWheel.setSelection(index);
           }
        }
        mWheel.setWheelData(mDataList);
        mWheel.setWheelAdapter(wheelAdapter);
        mWheel.setWheelSize(5);
        WheelView.WheelViewStyle style = new WheelView.WheelViewStyle();
        style.backgroundColor= Color.parseColor("#FF161823");
        style.textColor =Color.parseColor("#F5F5F5");
        style.selectedTextColor = Color.parseColor("#F5F5F5");
        style.textSize = 13;
        style.selectedTextSize = 14;
        mWheel.setStyle(style);
        mWheel.setOnWheelItemSelectedListener(new WheelView.OnWheelItemSelectedListener() {
            @Override
            public void onItemSelected(int position, Object o) {
                //记录选中item的position
                wheelAdapter.setSelectItem(position);
            }
        });
        mWheel.setOnWheelItemClickListener(new WheelView.OnWheelItemClickListener() {

            @Override
            public void onItemClick(int position, Object o) {
                //记录选中item的position
                wheelAdapter.setSelectItem(position);

            }
        });

        return initDialog(view);
    }

    private Dialog initDialog(View view) {
        Dialog dialog = new Dialog(mActivity, R.style.PXBottomNewDialog);
        dialog.setContentView(view);
        Window window = dialog.getWindow();
        window.setGravity(Gravity.BOTTOM);
        WindowManager.LayoutParams params = window.getAttributes();
        params.width = (mActivity.getWindowManager().getDefaultDisplay().getWidth());
        window.setAttributes(params);
        return dialog;
    }

//    private void initAdapter() {
//        mAdapter = new CommRecyclerAdapter() {
//            @Override
//            protected void onBindView(BaseViewHolder holder, int position) {
//                if ((position >= mDataList.size())) return;
//                HnSkinTextView timeItem = holder.getView(R.id.mTvTimeItem);
//                timeItem.setText(mDataList.get(position).getDisplayTime());
//            }
//
//            @Override
//            protected int getLayoutID(int position) {
//                return R.layout.adapter_countdown_time_item;
//            }
//
//            @Override
//            public int getItemCount() {
//                return mDataList.size();
//            }
//        };
//        mAdapter.setOnItemClickListener(new OnItemClickListener() {
//            @Override
//            public void onItemClick(int position) {
//                if ((position >= mDataList.size()))
//                    return;
//
//            }
//        });
//        mRecyclerView.setAdapter(mAdapter);
//    }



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
    public void onClick(View v) {
        int id = v.getId();
        if (id == R.id.mTvCancel) {
            dismiss();
        } else if (id == R.id.mTvSure) {
            if(onSelectItemListener != null){
                onSelectItemListener.onSelectItem(wheelAdapter.getSelectItem());
            }
            dismiss();
        }
    }

    public interface OnSelectItemListener {
        void onSelectItem(CountDownTimeModel model);
    }

}
