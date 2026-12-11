package com.reslibrarytwo.model;

import java.util.ArrayList;
import java.util.List;

/**
 * 直播房收益月份列表
 */
public class HnLiveRoomIncomeRvModel {
    private int year;
    private int month;
    private String month_total_dot;
    private List<HnLiveRoomIncomeModel.DBean.MonthListBean> month_list;

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public int getMonth() {
        return month;
    }

    public void setMonth(int month) {
        this.month = month;
    }

    public String getMonth_total_dot() {
        return month_total_dot;
    }

    public void setMonth_total_dot(String month_total_dot) {
        this.month_total_dot = month_total_dot;
    }

    public List<HnLiveRoomIncomeModel.DBean.MonthListBean> getMonth_list() {
        if (month_list == null){
            month_list = new ArrayList<>();
        }
        return month_list;
    }

    public void setMonth_list(List<HnLiveRoomIncomeModel.DBean.MonthListBean> month_list) {
        this.month_list = month_list;
    }
}
