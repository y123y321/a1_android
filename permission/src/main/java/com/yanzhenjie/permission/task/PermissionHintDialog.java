package com.yanzhenjie.permission.task;

import android.app.Dialog;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Build;
import android.util.Log;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.yanzhenjie.permission.R;
import com.yanzhenjie.permission.runtime.Permission;

import java.util.ArrayList;
import java.util.List;

public class PermissionHintDialog extends Dialog {

    private Context context;
    private RecyclerView mRecycler;
    private PermissionRecyclerAdapter mAdapter;
    private List<String> mData = new ArrayList<>();

    public static PermissionHintDialog newInstance(Context context) {
        PermissionHintDialog dialog = new PermissionHintDialog(context);
        return dialog;
    }


    public PermissionHintDialog(Context context) {
        super(context, R.style.Permission_HintDialog);
        this.context = context;
        init();
    }


    public void showDialog() {
        if (!isShow()) {
            try {
                Context context = ((ContextWrapper) getContext()).getBaseContext();
                if (context != null) {
                    show();
                }
            } catch (Exception e) {
            }
        }
    }


    public boolean isShow() {
        if (isShowing()) {
            return true;
        }
        return false;
    }

    private void init() {
        LayoutInflater inflater = LayoutInflater.from(context);
        View view = inflater.inflate(R.layout.dialog_permission_hint, null);
        setContentView(view);
        mRecycler = view.findViewById(R.id.mRecycler);
        mRecycler.setLayoutManager(new LinearLayoutManager(context, LinearLayoutManager.VERTICAL, false));
        mAdapter = new PermissionRecyclerAdapter() {
            @Override
            protected void onBindView(PermissionViewHolder holder, int position) {
                if (position >= mData.size()) return;

                switch (mData.get(position)) {
                    case Permission.READ_CALENDAR:
                    case Permission.WRITE_CALENDAR: {
                        holder.setTextViewText(R.id.mTvTitle, context.getString(R.string.permission_name_calendar_title));
                        holder.setTextViewText(R.id.mTvContent, context.getString(R.string.permission_name_calendar_content));
                        break;
                    }

                    case Permission.CAMERA: {
                        holder.setTextViewText(R.id.mTvTitle, context.getString(R.string.permission_name_camera_title));
                        holder.setTextViewText(R.id.mTvContent, context.getString(R.string.permission_name_camera_content));
                        break;
                    }
                    case Permission.GET_ACCOUNTS:
                    case Permission.READ_CONTACTS:
                    case Permission.WRITE_CONTACTS: {
                        holder.setTextViewText(R.id.mTvTitle, context.getString(R.string.permission_name_contacts_title));
                        holder.setTextViewText(R.id.mTvContent, context.getString(R.string.permission_name_contacts_content));
                        break;
                    }
                    case Permission.ACCESS_FINE_LOCATION:
                    case Permission.ACCESS_COARSE_LOCATION: {
                        holder.setTextViewText(R.id.mTvTitle, context.getString(R.string.permission_name_location_title));
                        holder.setTextViewText(R.id.mTvContent, context.getString(R.string.permission_name_location_content));
                        break;
                    }
                    case Permission.RECORD_AUDIO: {
                        holder.setTextViewText(R.id.mTvTitle, context.getString(R.string.permission_name_microphone_title));
                        holder.setTextViewText(R.id.mTvContent, context.getString(R.string.permission_name_microphone_content));

                        break;
                    }
                    case Permission.READ_PHONE_STATE:
                    case Permission.CALL_PHONE:
                    case Permission.ADD_VOICEMAIL:
                    case Permission.USE_SIP:
                    case Permission.READ_PHONE_NUMBERS:
                    case Permission.ANSWER_PHONE_CALLS: {
                        holder.setTextViewText(R.id.mTvTitle, context.getString(R.string.permission_name_phone_title));
                        holder.setTextViewText(R.id.mTvContent, context.getString(R.string.permission_name_phone_content));
                        break;
                    }
                    case Permission.READ_CALL_LOG:
                    case Permission.WRITE_CALL_LOG:
                    case Permission.PROCESS_OUTGOING_CALLS: {
                        int messageId = Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q ?
                                R.string.permission_name_call_log_title : R.string.permission_name_phone_title;
                        int contentId = Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q ?
                                R.string.permission_name_call_log_content : R.string.permission_name_phone_content;
                        holder.setTextViewText(R.id.mTvTitle, context.getString(messageId));
                        holder.setTextViewText(R.id.mTvContent, context.getString(contentId));
                        break;
                    }
                    case Permission.BODY_SENSORS: {
                        holder.setTextViewText(R.id.mTvTitle, context.getString(R.string.permission_name_sensors_title));
                        holder.setTextViewText(R.id.mTvContent, context.getString(R.string.permission_name_sensors_content));
                        break;
                    }
                    case Permission.ACTIVITY_RECOGNITION: {
                        holder.setTextViewText(R.id.mTvTitle, context.getString(R.string.permission_name_activity_recognition_title));
                        holder.setTextViewText(R.id.mTvContent, context.getString(R.string.permission_name_activity_recognition_content));
                        break;
                    }
                    case Permission.SEND_SMS:
                    case Permission.RECEIVE_SMS:
                    case Permission.READ_SMS:
                    case Permission.RECEIVE_WAP_PUSH:
                    case Permission.RECEIVE_MMS: {
                        holder.setTextViewText(R.id.mTvTitle, context.getString(R.string.permission_name_sms_title));
                        holder.setTextViewText(R.id.mTvContent, context.getString(R.string.permission_name_sms_content));

                        break;
                    }
                    case Permission.READ_EXTERNAL_STORAGE:
                    case Permission.WRITE_EXTERNAL_STORAGE: {
                        holder.setTextViewText(R.id.mTvTitle, context.getString(R.string.permission_name_storage_title));
                        holder.setTextViewText(R.id.mTvContent, context.getString(R.string.permission_name_storage_content));
                        break;
                    }
                }
            }

            @Override
            protected int getLayoutID(int position) {
                return R.layout.permission_adapter_hint;
            }

            @Override
            public int getItemCount() {
                return mData.size();
            }
        };
        mRecycler.setHasFixedSize(true);
        mRecycler.setAdapter(mAdapter);

        if (!mData.isEmpty()) {
            mAdapter.notifyDataSetChanged();
        }
        Log.e("Permissions", "getRationalePermissions1010---" + mData.isEmpty());
        Window dialogWindow = this.getWindow();
        WindowManager.LayoutParams lp = dialogWindow.getAttributes();
        dialogWindow.setGravity(Gravity.TOP);
        lp.width = getScreenWidth(context); // 宽度
//        lp.height = TxDimenUtil.dp2px(context,  170); // 高度
        dialogWindow.setAttributes(lp);
    }

    /**
     * 返回屏幕宽度(像素)
     */
    public static int getScreenWidth(Context context) {
        return context.getResources().getDisplayMetrics().widthPixels;
    }


    //设置内容
    public PermissionHintDialog setContent(List<String> data) {
        mData.clear();
        mData.addAll(data);
        if (mAdapter != null) {
            mAdapter.notifyDataSetChanged();
        }
        return this;
    }
}
