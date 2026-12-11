package com.yuyin.live.room.dialog.mic;

import android.app.Dialog;
import android.os.Bundle;
import androidx.fragment.app.FragmentManager;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import androidx.appcompat.app.AppCompatDialogFragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;

import com.hn.library.base.BaseActivity;
import com.hn.library.config.HnUrl;
import com.hn.library.config.NetConstant;
import com.hn.library.okgocallback.JsonCallback;
import com.hn.library.view.indicator.CirclePageIndicator;
import com.lzy.okgo.OkGo;
import com.orhanobut.hawk.Hawk;
import com.reslibrarytwo.bean.HnEmojiDownBean;
import com.reslibrarytwo.event.HnEmojiEvent;
import com.reslibrarytwo.model.HnRoomMicEmjioModel;
import com.videolibrary.manager.HnEmojiDownManager;
import com.yuyin.live.R;
import com.yuyin.live.room.adapter.HnMicEmojiAdapter;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.Unbinder;


/**
 * 类描述：麦上表情包
 * 创建人：刘勇
 * 创建时间：2017/2/22 16:22
 * 修改人：刘勇
 * 修改时间：2017/2/22 16:34
 * 修改备注：
 * Version:  1.0.0
 */

public class HnRoomMicEmojiDialog extends AppCompatDialogFragment {

    @BindView(R.id.mViewPager)
    ViewPager mViewPager;
    @BindView(R.id.mIndicator)
    CirclePageIndicator mIndicator;
    private BaseActivity mActivity;
    private static HnRoomMicEmojiDialog dialog;
    private String mRoomId;
    private boolean mGetServerData = false;
    private Unbinder mUnbinder;

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        if (mUnbinder != null) mUnbinder.unbind();
    }

    public static HnRoomMicEmojiDialog newInstance(String roomId) {
        dialog = new HnRoomMicEmojiDialog();
        Bundle bundle = new Bundle();
        bundle.putString("roomId", roomId);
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
        View view = View.inflate(mActivity, R.layout.dialog_room_mic_emoji, null);
        mUnbinder = ButterKnife.bind(this, view);

        HnRoomMicEmjioModel.DBean bean = Hawk.get(HnEmojiDownBean.EMOJI_LIST_DATA);
        if (bean == null || bean.getList() == null || bean.getList().size() < 1) {
            mGetServerData = true;
            getData();
        } else {
            mGetServerData = false;
            setViewPagetAdapter(bean.getList());
            getData();
        }

        Dialog dialog = new Dialog(mActivity, R.style.PXBottomTraDialog);
        dialog.setContentView(view);
        Window window = dialog.getWindow();
        window.setGravity(Gravity.BOTTOM);
        WindowManager.LayoutParams params = window.getAttributes();
        params.width = (mActivity.getWindowManager().getDefaultDisplay().getWidth());
//        params.height = (int) (mActivity.getWindowManager().getDefaultDisplay().getWidth() * 0.8);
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

    private void getData() {
        OkGo.<HnRoomMicEmjioModel>post(NetConstant.setHttpUrl(HnUrl.LIVE_ROOM_SEATEMOTICON))
                .execute(new JsonCallback<HnRoomMicEmjioModel>() {
                    @Override
                    public void onRequestSuccess(HnRoomMicEmjioModel model, String response) {
                        if (getActivity() == null) return;
                        Hawk.put(HnEmojiDownBean.EMOJI_LIST_DATA, model.getD());
                        if (mGetServerData)
                            setViewPagetAdapter(model.getD().getList());
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (getActivity() == null) return;
                        dismissAllowingStateLoss();
                    }
                });

    }

    private List<List<HnRoomMicEmjioModel.DBean.ListBean>> mPageLists = new ArrayList<>();
    private ViewPagerAdapter mPagerAdapter;

    /**
     * 设置viewpager适配器
     *
     * @param list
     */
    public void setViewPagetAdapter(List<HnRoomMicEmjioModel.DBean.ListBean> list) {
        if (isHidden() || !isAdded()) return;
        mPageLists.clear();
        setPaging(list);

        mPagerAdapter = new ViewPagerAdapter();
        mViewPager.setAdapter(mPagerAdapter);

        mIndicator.setViewPager(mViewPager);
        mIndicator.notifyDataSetChanged();
    }

    /**
     * 分页数据，每页8个
     */
    public void setPaging(List<HnRoomMicEmjioModel.DBean.ListBean> mData) {
        if (mData == null || mData.size() <= 0) {
            return;
        }
        int pageNum = mData.size() / 8;
        int remainder = mData.size() % 8;
        if (remainder != 0) {
            pageNum = pageNum + 1;
        }
        for (int i = 0; i < pageNum; i++) {
            mPageLists.add(i, new ArrayList<>());
            mPageLists.get(i).addAll(mData.subList(i * 8, Math.min(i * 8 + 8, mData.size())));
        }
        if (mPageLists.size() == 0) {
            mPageLists.add(new ArrayList<>());
        }
    }

    class ViewPagerAdapter extends PagerAdapter {

        private WeakReference<ViewGroup> c;

        @Override
        public Object instantiateItem(ViewGroup container, int position) {
            c = new WeakReference<ViewGroup>(container);
            RecyclerView gridView = (RecyclerView) LayoutInflater.from(container.getContext()).inflate(R.layout.fragment_gift_list, null);
            gridView.setLayoutManager(new GridLayoutManager(mActivity, 4));
            gridView.setHasFixedSize(true);
            gridView.setAdapter(new HnMicEmojiAdapter(mRoomId, mPageLists.get(position)));
            container.addView(gridView);
            return gridView;
        }

        @Override
        public void destroyItem(ViewGroup container, int position, Object object) {
            container.removeView((View) object);
        }

        @Override
        public int getCount() {
            if (mPageLists != null) {
                return mPageLists.size();
            }
            return 0;
        }

        @Override
        public boolean isViewFromObject(View view, Object object) {
            return view == object;
        }


    }

    public interface OnClickItemListener {
        void itemClick();
    }

    private OnClickItemListener mListener;

    public HnRoomMicEmojiDialog setOnClickItemListener(OnClickItemListener listener) {
        this.mListener = listener;
        return dialog;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void disMissDiaolg(HnEmojiEvent event) {
        dismissAllowingStateLoss();
        HnEmojiDownManager.getInstance().isNeedDownloadEmoji(event);

    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        EventBus.getDefault().unregister(this);
    }
}

