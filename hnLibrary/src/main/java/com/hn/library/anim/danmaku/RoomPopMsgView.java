package com.hn.library.anim.danmaku;

import android.content.Context;
import android.util.AttributeSet;


import com.hn.library.R;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

/**
 * 弹幕消息
 *
 * @author Administrator
 * @date 2016-5-20 下午5:21:09
 */
public class RoomPopMsgView extends RoomLooperMainView<HnDanmakuSocketBean> {
    public RoomPopMsgView(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    public RoomPopMsgView(Context context) {
        super(context);
    }

    private static final long DURATION_LOOPER = 1500;

    private LivePopMsgView view_pop_msg0;
//    private LivePopMsgView view_pop_msg1;
//    private LivePopMsgView view_pop_msg2;

    private List<LivePopMsgView> listView;


    @Override
    protected int onCreateContentView() {
        return R.layout.live_view_room_pop_msg;
    }

    @Override
    protected void onBaseInit() {
        super.onBaseInit();
        view_pop_msg0 = find(R.id.view_pop_msg0);
//        view_pop_msg1 = find(R.id.view_pop_msg1);
//        view_pop_msg2 = find(R.id.view_pop_msg2);

        listView = new ArrayList<>();

        listView.add(view_pop_msg0);
//        listView.add(view_pop_msg1);
//        listView.add(view_pop_msg2);
    }


    public void addMsgPopMsg(HnDanmakuSocketBean msg) {
        offerModel(msg);
    }

    @Override
    protected long getLooperPeriod() {
        return DURATION_LOOPER;
    }

    @Override
    protected void onLooperWork(final LinkedList<HnDanmakuSocketBean> queue) {

        for (LivePopMsgView item : listView) {
            if (item.canPlay() || getContext() != null) {
                item.playMsg(queue.poll(), listView.indexOf(item));
            }
        }
    }

    public void start() {
        startLooper(getLooperPeriod());
    }

    public void addMsgOnPause(HnDanmakuSocketBean msg) {
        addModel(msg);
    }

    public void stop() {
        stopLooper();
    }

    /**
     * 清除弹幕的所有显示视图以及数据
     */
    public void clearAll() {
        stopLooper();
        if (getQueue() != null) getQueue().clear();
        if (listView != null) listView.clear();

    }

}
