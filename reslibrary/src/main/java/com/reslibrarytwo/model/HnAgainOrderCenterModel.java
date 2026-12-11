package com.reslibrarytwo.model;

/**
 * 新版派单中心
 */
public class HnAgainOrderCenterModel extends BaseResponseModel {

    private HnSkillOrderCenterModel.DBean.ListBean data;

    public HnSkillOrderCenterModel.DBean.ListBean getData() {
        return data;
    }

    public void setData(HnSkillOrderCenterModel.DBean.ListBean data) {
        this.data = data;
    }
}
