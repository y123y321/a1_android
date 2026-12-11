package com.yanzhenjie.permission.task; /**
 * created by jiang, 12/3/15
 * Copyright (c) 2015, jyuesong@gmail.com All Rights Reserved.
 * *                #                                                   #
 * #                       _oo0oo_                     #
 * #                      o8888888o                    #
 * #                      88" . "88                    #
 * #                      (| -_- |)                    #
 * #                      0\  =  /0                    #
 * #                    ___/`---'\___                  #
 * #                  .' \\|     |# '.                 #
 * #                 / \\|||  :  |||# \                #
 * #                / _||||| -:- |||||- \              #
 * #               |   | \\\  -  #/ |   |              #
 * #               | \_|  ''\---/''  |_/ |             #
 * #               \  .-\__  '-'  ___/-. /             #
 * #             ___'. .'  /--.--\  `. .'___           #
 * #          ."" '<  `.___\_<|>_/___.' >' "".         #
 * #         | | :  `- \`.;`\ _ /`;.`/ - ` : | |       #
 * #         \  \ `_.   \_ __\ /__ _/   .-` /  /       #
 * #     =====`-.____`.___ \_____/___.-`___.-'=====    #
 * #                       `=---='                     #
 * #     ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~   #
 * #                                                   #
 * #               佛祖保佑         永无BUG              #
 * #                                                   #
 */


import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;


/**
 * 项目中使用的recyclerview版本是23.2.+的，所以它的item的根布局请使用wrap_content
 */
public abstract class PermissionRecyclerAdapter extends RecyclerView.Adapter<PermissionViewHolder> {



    @Override
    public PermissionViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        return new PermissionViewHolder(LayoutInflater.from(parent.getContext()).inflate(viewType, parent, false));
    }

    @Override
    public void onBindViewHolder(final PermissionViewHolder holder, final int position) {

        onBindView(holder, holder.getAdapterPosition());

    }

//    @Override
//    public void onBindViewHolder(@NonNull PermissionViewHolder holder, int position, @NonNull List<Object> payloads) {
//        if (payloads.isEmpty()){
//            onBindViewHolder(holder,position);
//        }else {
//            onBindView(holder, position, payloads);
//        }
//    }

    protected abstract void onBindView(PermissionViewHolder holder, int position);

    protected void onBindView(PermissionViewHolder holder, int position, @NonNull List<Object> payloads){

    }

    /**
     * 这里通过使用layoutID作为item的viewtype
     *
     * @param position 位置
     * @return type
     */
    @Override
    public int getItemViewType(int position) {
        itemID = getLayoutID(position);
        return itemID;
    }

    private int itemID;

    protected abstract int getLayoutID(int position);



    /**
     * add-c-6 设置item占布局的比例
     *
     * @param recyclerView
     */
//    @Override
//    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
//        super.onAttachedToRecyclerView(recyclerView);
//        RecyclerView.GalleryLayoutManager manager = recyclerView.getLayoutManager();
//        if (manager instanceof GridLayoutManager) {
//            final GridLayoutManager gridManager = ((GridLayoutManager) manager);
//            gridManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() {
//                @Override
//                public int getSpanSize(int position) {
//                    ico_return getItemViewType(position) == itemID ? 2 : 1;
//                }
//            });
//        }
//    }


}
