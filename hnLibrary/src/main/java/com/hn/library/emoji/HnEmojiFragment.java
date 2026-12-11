package com.hn.library.emoji;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.GridView;
import android.widget.ImageView;


import com.hn.library.R;

import org.greenrobot.eventbus.EventBus;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;


/**
 * 类描述：表情
 */

public class HnEmojiFragment extends Fragment implements View.OnClickListener {

    public static HnEmojiFragment Instance() {
        HnEmojiFragment instance = new HnEmojiFragment();
        Bundle bundle = new Bundle();
        instance.setArguments(bundle);
        return instance;
    }

    GridView mGridView;

    ArrayList<Emoji> emojiList;
    ArrayList<Emoji> recentlyEmojiList;
    private int columns = 7;

    private OnEmojiClickListener listener;
    private RecentEmojiManager recentManager;

    public void setListener(OnEmojiClickListener listener) {
        this.listener = listener;
    }

    @Override
    public void onAttach(Activity activity) {

        if (activity instanceof OnEmojiClickListener) {
            this.listener = (OnEmojiClickListener) activity;
        }
        recentManager = RecentEmojiManager.make(activity);
        super.onAttach(activity);
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        emojiList = HnEmojiUtil.getEmojiList();
        try {
            if (recentManager.getCollection(RecentEmojiManager.PREFERENCE_NAME) != null) {
                recentlyEmojiList = (ArrayList<Emoji>) recentManager.getCollection(RecentEmojiManager.PREFERENCE_NAME);
            } else {
                recentlyEmojiList = new ArrayList<>();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        super.onCreate(savedInstanceState);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.live_fragment_face, container, false);
        mGridView = view.findViewById(R.id.face_recycler);
        initViews();
        return view;
    }

    private void initViews() {
        /**
         * 注：因为每一页末尾都有一个删除图标，所以每一页的实际表情columns *　rows　－　1; 空出最后一个位置给删除图标
         * */
        if (recentlyEmojiList == null) recentlyEmojiList = new ArrayList<>();
        recentlyEmojiList.clear();
        recentlyEmojiList.addAll(emojiList);

        Emoji deleteEmoji = new Emoji();
        deleteEmoji.setImageUri(R.drawable.emotion_del_normal);
        recentlyEmojiList.add(deleteEmoji);
        FaceGVAdapter mGvAdapter = new FaceGVAdapter(recentlyEmojiList, getActivity());
        mGridView.setAdapter(mGvAdapter);
        mGridView.setNumColumns(columns);
        // 单击表情执行的操作
        mGridView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {

                if (position == recentlyEmojiList.size() - 1) {
                    EventBus.getDefault().post(new EmojiDeleteEvent());
                    return;
                }
                EventBus.getDefault().post(new EmojiClickEvent(recentlyEmojiList.get(position)));
//                insertToRecentList(emojiList.get(position));
            }
        });

    }


    @Override
    public void onClick(View v) {
    }


    /*private void insertToRecentList(Emoji emoji) {
        if (emoji != null) {
            if (recentlyEmojiList.contains(emoji)) {
                //如果已经有该表情，就把该表情放到第一个位置
                int index = recentlyEmojiList.indexOf(emoji);
                Emoji emoji0 = recentlyEmojiList.get(0);
                recentlyEmojiList.set(index, emoji0);
                recentlyEmojiList.set(0, emoji);
                return;
            }
            if (recentlyEmojiList.size() == (emojiList.size() - 1)) {
                //去掉最后一个
                recentlyEmojiList.remove(emojiList.size() - 2);
            }
            recentlyEmojiList.add(0, emoji);
        }
    }*/


    @Override
    public void onDestroyView() {
        super.onDestroyView();
        try {
            recentManager.putCollection(RecentEmojiManager.PREFERENCE_NAME, recentlyEmojiList);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }


    class FaceGVAdapter extends BaseAdapter {
        private List<Emoji> list;
        private Context mContext;

        public FaceGVAdapter(List<Emoji> list, Context mContext) {
            super();
            this.list = list;
            this.mContext = mContext;
        }


        @Override
        public int getCount() {
            return list.size();
        }

        @Override
        public Object getItem(int position) {
            return list.get(position);
        }

        @Override
        public long getItemId(int position) {
            return position;
        }

        @Override
        public View getView(final int position, View convertView, ViewGroup parent) {
            ViewHolder holder;
            if (convertView == null) {
                holder = new ViewHolder();
                convertView = LayoutInflater.from(mContext).inflate(R.layout.live_item_face, null);
                holder.iv = (ImageView) convertView.findViewById(R.id.face_image);
                convertView.setTag(holder);
            } else {
                holder = (ViewHolder) convertView.getTag();
            }
            if (list.get(position) != null) {
                holder.iv.setImageBitmap(HnEmojiUtil.decodeSampledBitmapFromResource(getActivity().getResources(), list.get(position).getImageUri(),
                        HnEmojiUtil.dip2px(getActivity(), 28), HnEmojiUtil.dip2px(getActivity(), 28)));
            }
            return convertView;
        }

        class ViewHolder {
            ImageView iv;
        }
    }


    public interface OnEmojiClickListener {
        void onEmojiDelete();

        void onEmojiClick(Emoji emoji);
    }
}
