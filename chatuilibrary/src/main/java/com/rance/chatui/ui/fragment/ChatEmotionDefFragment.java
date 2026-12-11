package com.rance.chatui.ui.fragment;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.GridView;

import com.hn.library.base.HnViewPagerBaseFragment;
import com.rance.chatui.R;
import com.rance.chatui.adapter.EmotionGridViewAdapter;
import com.rance.chatui.adapter.LotsGridViewAdapter;
import com.rance.chatui.util.ChatUiUtils;
import com.rance.chatui.util.EmotionUtils;
import com.rance.chatui.util.GlobalOnItemClickManagerUtils;

import java.util.ArrayList;
import java.util.List;

/**
 * 作者：Rance on 2016/12/13 16:01
 * 邮箱：rance935@163.com
 */
public class ChatEmotionDefFragment extends HnViewPagerBaseFragment {
    private GridView mRecycler;

    public static ChatEmotionDefFragment newInstance(boolean showLots) {
        ChatEmotionDefFragment fragment = new ChatEmotionDefFragment();
        Bundle bundle = new Bundle();
        bundle.putBoolean("showLots", showLots);
        fragment.setArguments(bundle);
        return fragment;
    }

    @Override
    public int getContentViewId() {
        return R.layout.fragment_chat_emotion_def;
    }

    @Override
    public void initView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {

    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        mRecycler = view.findViewById(R.id.mRecycler);

    }

    @Override
    public void fetchData() {
        initEmotion();
    }


    /**
     * 初始化表情面板
     * 思路：获取表情的总数，按每行存放7个表情，动态计算出每个表情所占的宽度大小（包含间距），
     * 而每个表情的高与宽应该是相等的，这里我们约定只存放3行
     * 每个面板最多存放7*3=21个表情，再减去一个删除键，即每个面板包含20个表情
     * 根据表情总数，循环创建多个容量为20的List，存放表情，对于大小不满20进行特殊
     * 处理即可。
     */
    private void initEmotion() {
        // 获取屏幕宽度
        WindowManager windowManager = (WindowManager) getContext().getSystemService(Context.WINDOW_SERVICE);
        DisplayMetrics dm = new DisplayMetrics();// 创建了一张白纸
        windowManager.getDefaultDisplay().getMetrics(dm);// 给白纸设置宽高
        int screenWidth = dm.widthPixels;
        // item的间距
        int spacing = ChatUiUtils.dp2px(getActivity(), 10);

        Bundle arguments = getArguments();
        if (arguments != null && arguments.getBoolean("showLots")) {
            int itemWidth = (screenWidth - spacing * 6) / 5;
            createEmotionGridView(spacing, itemWidth);
            return;
        }
        // 动态计算item的宽度和高度
        int itemWidth = (screenWidth - spacing * 9) / 8;
        List<String> emotionNames = new ArrayList<>();
        // 遍历所有的表情的key
        for (String emojiName : EmotionUtils.EMOTION_STATIC_MAP.keySet()) {
            emotionNames.add(emojiName);
        }
        createEmotionGridView(emotionNames, spacing, itemWidth);

    }

    /**
     * 创建显示表情的GridView
     */
    private void createEmotionGridView(List<String> emotionNames, int padding, int itemWidth) {
        // 创建GridView
        //设置点击背景透明
        mRecycler.setSelector(android.R.color.transparent);
        //设置7列
        mRecycler.setNumColumns(8);
        mRecycler.setPadding(padding, 0, padding, 0);
        mRecycler.setHorizontalSpacing(padding);
//        mRecycler.setVerticalSpacing(padding);
        // 给GridView设置表情图片
        EmotionGridViewAdapter adapter = new EmotionGridViewAdapter(getActivity(), emotionNames, itemWidth);
        mRecycler.setAdapter(adapter);
        //设置全局点击事件
        mRecycler.setOnItemClickListener(GlobalOnItemClickManagerUtils.getInstance(getActivity()).getOnItemClickListener());
    }


    private void createEmotionGridView(int padding, int itemWidth) {
        // 创建GridView
        //设置点击背景透明
        mRecycler.setSelector(android.R.color.transparent);
        //设置7列
        mRecycler.setNumColumns(5);
        mRecycler.setPadding(padding, 0, padding, 0);
        mRecycler.setHorizontalSpacing(padding);
//        mRecycler.setVerticalSpacing(padding);
        // 给GridView设置表情图片
        LotsGridViewAdapter adapter = new LotsGridViewAdapter(itemWidth);
        mRecycler.setAdapter(adapter);
        //设置全局点击事件
        mRecycler.setOnItemClickListener(GlobalOnItemClickManagerUtils.getInstance(getActivity()).getOnItemClickListener());
    }
}
