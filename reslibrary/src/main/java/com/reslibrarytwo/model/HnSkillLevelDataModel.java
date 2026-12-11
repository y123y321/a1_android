package com.reslibrarytwo.model;

import java.util.ArrayList;
import java.util.List;

public class HnSkillLevelDataModel {

    private int level;
    private List<HnSkillLevelSuperData.DBean.ListBean> list = new ArrayList<>();
    private List<HnSkillLevelSuperData.DBean.UpgradeTaskListBean> upgrade_task_list;
    private List<HnSkillLevelSuperData.DBean.RuleBean> rule;

    public HnSkillLevelDataModel() {
    }

    public HnSkillLevelDataModel(
            int level,
            List<HnSkillLevelSuperData.DBean.ListBean> list,
            List<HnSkillLevelSuperData.DBean.UpgradeTaskListBean> upgrade_task_list,
            List<HnSkillLevelSuperData.DBean.RuleBean> rule) {
        this.level = level;
        this.list = list;
        this.upgrade_task_list = upgrade_task_list;
        this.rule = rule;
    }

    public List<HnSkillLevelSuperData.DBean.RuleBean> getRule() {
        return rule;
    }

    public void setRule(List<HnSkillLevelSuperData.DBean.RuleBean> rule) {
        this.rule = rule;
    }

    public int getLevel() {
        return level;
    }

    public void setLevel(int level) {
        this.level = level;
    }

    public List<HnSkillLevelSuperData.DBean.ListBean> getList() {
        return list;
    }

    public void setList(List<HnSkillLevelSuperData.DBean.ListBean> list) {
        this.list = list;
    }

    public List<HnSkillLevelSuperData.DBean.UpgradeTaskListBean> getUpgrade_task_list() {
        return upgrade_task_list;
    }

    public void setUpgrade_task_list(List<HnSkillLevelSuperData.DBean.UpgradeTaskListBean> upgrade_task_list) {
        this.upgrade_task_list = upgrade_task_list;
    }

    public void addListData(HnSkillLevelSuperData.DBean.ListBean bean){
        list.add(bean);
    }
}
