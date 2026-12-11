package com.yuyin.live.live.dialog;

import android.app.Dialog;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentManager;
import androidx.appcompat.app.AppCompatDialogFragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.view.Gravity;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.hn.library.base.BaseActivity;
import com.hn.library.recycler.HnSpacesItemDecoration;
import com.hn.library.utils.HnDimenUtil;
import com.hn.library.utils.HnUtils;

import com.yuyin.live.R;
import com.yuyin.live.live.adapter.LiveRoomCommondAdapter;
import com.yuyin.live.live.bean.HnEndLiveCommondModel;
import com.yuyin.live.room.activity.HnRoomEnterActivity;


/**
 * 结束直播推荐给用户的直播间
 */

public class LiveRoomEndLiveCommondDialog extends AppCompatDialogFragment{

    private BaseActivity mActivity;
    private static LiveRoomEndLiveCommondDialog dialog;

    private LiveRoomCommondAdapter mAdapter;
    private RecyclerView mRecycler;

    private HnEndLiveCommondModel.Dataean mListBean;


    public static LiveRoomEndLiveCommondDialog newInstance(HnEndLiveCommondModel.Dataean mListBean) {
        dialog = new LiveRoomEndLiveCommondDialog();
        Bundle bundle = new Bundle();
        bundle.putParcelable("mListBean", mListBean);
        dialog.setArguments(bundle);
        return dialog;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        mActivity = (BaseActivity) getActivity();
    }

    @Override
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        mListBean =getArguments().getParcelable("mListBean");

        View view = View.inflate(mActivity, R.layout.dialog_live_room_end_live_commond, null);
        mRecycler = view.findViewById(R.id.mRecycler);

        ImageView ivClose = view.findViewById(R.id.ivClose);
        ivClose.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dismissAllowingStateLoss();
            }
        });
        initRv();
        return initDialog(view);
    }


    private void initRv() {
//        mRecycler.setBackgroundColor(ContextCompat.getColor(mActivity, R.color.main_color));
        mRecycler.setHasFixedSize(true);
        mRecycler.addItemDecoration(new HnSpacesItemDecoration(HnDimenUtil.dp2px(mActivity, 3), HnDimenUtil.dp2px(mActivity, 2), false));
        mRecycler.setLayoutManager(new GridLayoutManager(mActivity, 2));
        mAdapter = new LiveRoomCommondAdapter(mListBean.getRecommend_room_list());
        mAdapter.setOnItemClickListener(new OnItemClickListener() {
            @Override
            public void onItemClick(@NonNull BaseQuickAdapter<?, ?> adapter, @NonNull View view, int position) {
                HnRoomEnterActivity.luncher(mActivity, mListBean.getRecommend_room_list().get(position).getRoom_id(), false, "",mListBean.getRecommend_room_list().get(position).getUser_id());
            }
        });
        mRecycler.setAdapter(mAdapter);
    }

    private Dialog initDialog(View view){
        Dialog dialog = new Dialog(mActivity, R.style.PXBottomDialog);
        dialog.setContentView(view);
        Window window = dialog.getWindow();
        window.setGravity(Gravity.CENTER);
        WindowManager.LayoutParams params = window.getAttributes();
        params.width = (int) ((mActivity.getWindowManager().getDefaultDisplay().getWidth()) - HnUtils.dp2px(mActivity.getResources(),50));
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

}