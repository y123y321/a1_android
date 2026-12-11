package com.yuyin.live.ui.chat.dialog;

import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;

import com.hn.library.utils.HnDimenUtil;
import com.hn.library.utils.HnSystemUtils;
import com.hn.library.utils.HnUiUtils;
import com.yuyin.live.R;
import com.yuyin.live.ui.chat.adapter.HnMostRichRuleAdapter;
import com.yuyin.live.ui.chat.model.HnMostRichModel;

import java.util.ArrayList;
import java.util.List;

public class HnMostRichQuestionPop extends PopupWindow {

    private Context mContext;

    private HnMostRichRuleAdapter mAdapter;
    private List<HnMostRichModel.DBean.RuleBean> mList = new ArrayList<>();

    public HnMostRichQuestionPop(Context context) {
        super(context);
        mContext = context;
        View view = View.inflate(context, R.layout.pop_rich_question, null);
        RecyclerView rvRule = view.findViewById(R.id.rvRule);
        initRv(rvRule);
        setContentView(view);
        setWidth(HnSystemUtils.getScreenW(mContext) / 2);
        setHeight(ViewGroup.LayoutParams.WRAP_CONTENT);
        setFocusable(true);
        setOutsideTouchable(true);
        setBackgroundDrawable(new BitmapDrawable());
    }

    private void initRv(RecyclerView rvRule) {
        if (mAdapter == null){
            mAdapter = new HnMostRichRuleAdapter(mList);
        }
        if (rvRule != null){
            rvRule.setLayoutManager(new LinearLayoutManager(rvRule.getContext()));
            rvRule.setAdapter(mAdapter);
        }
    }

    public void showUp(View v) {
        showAsDropDown(v, (HnSystemUtils.getScreenW(mContext) / 2) - 16, HnDimenUtil.dp2px(HnUiUtils.getContext(), 8));
    }

    public void setText(List<HnMostRichModel.DBean.RuleBean> list){
        if (mAdapter != null){
            mList.clear();
            mList.addAll(list);
            mAdapter.notifyDataSetChanged();
        }
    }
}
