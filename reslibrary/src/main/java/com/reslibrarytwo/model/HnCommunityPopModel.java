package com.reslibrarytwo.model;

/**
 */

public class HnCommunityPopModel {
    public static final String CommunityListAndDetail = "CommunityListAndDetail";//所有人能看见的动态列表  和看别人的动态列表
    public static final String CommunityCollect = "CommunityCollect";//自己的收藏列表
    public static final String CommunityZan = "CommunityZan";//自己的赞列表
    public static final String CommunityComment = "CommunityComment";//自己的评论列表
    public static final String CommunityMine = "CommunityMine";//自己的动态列表


    public static final int REPORT = 1;//举报
    public static final int DELETE = 2;//删除
    public static final int COLLECT = 3;//收藏
    public static final int FOLLOW = 4;//关注
    public static final int SELECTTION = 5;//推荐
    public static final int SELECTTION_CANCEL = 6;//取消推荐
    public static final int MASTER_DELETE = 7;//超管删除

    private String name;
    private int imageRes;
    private int type;
    private String isAdd;

    public HnCommunityPopModel(String name, int imageRes, int type) {
        this.name = name;
        this.imageRes = imageRes;
        this.type = type;
    }
    public HnCommunityPopModel(String name, int imageRes, int type,String isAdd ) {
        this.name = name;
        this.imageRes = imageRes;
        this.type = type;
        this.isAdd=isAdd;
    }

    public String getIsAdd() {
        return isAdd;
    }

    public void setIsAdd(String isAdd) {
        this.isAdd = isAdd;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getImageRes() {
        return imageRes;
    }

    public void setImageRes(int imageRes) {
        this.imageRes = imageRes;
    }

    public int getType() {
        return type;
    }

    public void setType(int type) {
        this.type = type;
    }
}
