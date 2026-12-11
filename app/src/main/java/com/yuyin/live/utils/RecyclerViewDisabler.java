package com.yuyin.live.utils;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.view.MotionEvent;
import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.yuyin.live.R;

public class RecyclerViewDisabler implements RecyclerView.OnItemTouchListener {

    private int location[] = new int[2];

    @Override
    public boolean onInterceptTouchEvent(RecyclerView rv, MotionEvent e) {
        if (rv  != null && rv.getLayoutManager() != null){
            LinearLayoutManager layoutManager = (LinearLayoutManager) rv.getLayoutManager();
            BaseQuickAdapter adapter = (BaseQuickAdapter) rv.getAdapter();
            if (adapter != null){
                if (adapter.getItemCount() > 0){
                    int firstCompletelyVisibleItemPosition = layoutManager.findFirstCompletelyVisibleItemPosition();
                    if (firstCompletelyVisibleItemPosition >= 0){
                        View tvTopicNext = adapter.getViewByPosition(firstCompletelyVisibleItemPosition,R.id.tvTopicNext);
                        if (tvTopicNext != null){
                            //判断触摸点是否在区域内
                            tvTopicNext.getLocationOnScreen(location);
//                            HnLogUtils.e("RecyclerViewDisabler","\n" +
//                                    "location:" + location[0] + "," + location[1] +"\n"
//                                    + "e.getRawX()：" + e.getRawX() + "，e.getRawY()：" + e.getRawY() + "\n"
////                                            + "tvTopicNext：(" + tvTopicNext.getX() + "," + tvTopicNext.getY() + ")，"
////                                            + "getWidth:" + tvTopicNext.getWidth() + "，getHeight:" + tvTopicNext.getHeight() + "\n"
//                                    + "location[0] + tvTopicNext.getWidth()：" + (location[0] + tvTopicNext.getWidth()) + "\n"
//                                    + "location[1] + tvTopicNext.getHeight()：" + (location[1] + tvTopicNext.getHeight()));
                            if (e.getRawX() >= location[0]
                                    && e.getRawX() <= location[0] + tvTopicNext.getWidth()
                                    && e.getRawY() >= location[1]
                                    && e.getRawY() <= location[1] + tvTopicNext.getHeight()
                            ){
//                                HnLogUtils.e("RecyclerViewDisabler","return false - --------------------------------");
                                return false;
                            }
                        }

                        View tvCloseTopic = adapter.getViewByPosition(firstCompletelyVisibleItemPosition,R.id.tvCloseTopic);
                        if (tvCloseTopic != null){
                            //判断触摸点是否在区域内
                            tvCloseTopic.getLocationOnScreen(location);
                            if (e.getRawX() >= location[0]
                                    && e.getRawX() <= location[0] + tvCloseTopic.getWidth()
                                    && e.getRawY() >= location[1]
                                    && e.getRawY() <= location[1] + tvCloseTopic.getHeight()
                            ){
                                return false;
                            }
                        }

                    }
                }
            }
        }
//        HnLogUtils.e("RecyclerViewDisabler","return true - --------------------------------");
        return true;
    }

    @Override
    public void onTouchEvent(RecyclerView rv, MotionEvent e) {

    }

    @Override
    public void onRequestDisallowInterceptTouchEvent(boolean b) {

    }

}
