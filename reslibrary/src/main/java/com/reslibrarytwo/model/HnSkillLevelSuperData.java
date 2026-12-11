package com.reslibrarytwo.model;

import android.os.Parcel;
import android.os.Parcelable;

import java.util.ArrayList;
import java.util.List;

public class HnSkillLevelSuperData extends BaseResponseModel {


    /**
     * d : {"list":[{"icon":"https://tiantong-1259630769.image.myqcloud.com/image/20210406/1617715731219585.png","title":"等级标识","value":""},{"icon":"https://tiantong-1259630769.image.myqcloud.com/image/20210406/1617715762569724.png","title":"基础分成","value":"75"},{"icon":"https://tiantong-1259630769.image.myqcloud.com/image/20210406/1617715777660590.png","title":"续单分成","value":"80"},{"icon":"https://tiantong-1259630769.image.myqcloud.com/image/20210406/1617715794507279.png","title":"首页曝光","value":""},{"icon":"https://tiantong-1259630769.image.myqcloud.com/image/20210406/1617715809324823.png","title":"任务奖励","value":""}],"upgrade_exp":770,"upgrade_task_list":[{"name":"服务质量分","desc":["每完成一个订单可增加10分"],"my_score":"30","level_score":"800"},{"name":"业绩能力分","desc":["每完成一个订单可增加10分"],"my_score":"0","level_score":"0"},{"name":"留客能力分","desc":["每完成一个订单可增加10分"],"my_score":"0","level_score":"0"},{"name":"平台活跃分","desc":["每完成一个订单可增加10分"],"my_score":"0","level_score":"0"}],"rule":[{"title":"","text":""}]}
     */

    private DBean d;

    public DBean getD() {
        return d;
    }

    public void setD(DBean d) {
        this.d = d;
    }

    public static class DBean {
        /**
         * list : [{"icon":"https://tiantong-1259630769.image.myqcloud.com/image/20210406/1617715731219585.png","title":"等级标识","value":""},{"icon":"https://tiantong-1259630769.image.myqcloud.com/image/20210406/1617715762569724.png","title":"基础分成","value":"75"},{"icon":"https://tiantong-1259630769.image.myqcloud.com/image/20210406/1617715777660590.png","title":"续单分成","value":"80"},{"icon":"https://tiantong-1259630769.image.myqcloud.com/image/20210406/1617715794507279.png","title":"首页曝光","value":""},{"icon":"https://tiantong-1259630769.image.myqcloud.com/image/20210406/1617715809324823.png","title":"任务奖励","value":""}]
         * upgrade_exp : 770
         * upgrade_task_list : [{"name":"服务质量分","desc":["每完成一个订单可增加10分"],"my_score":"30","level_score":"800"},{"name":"业绩能力分","desc":["每完成一个订单可增加10分"],"my_score":"0","level_score":"0"},{"name":"留客能力分","desc":["每完成一个订单可增加10分"],"my_score":"0","level_score":"0"},{"name":"平台活跃分","desc":["每完成一个订单可增加10分"],"my_score":"0","level_score":"0"}]
         * rule : [{"title":"","text":""}]
         */

        private int upgrade_exp;
        private List<ListBean> list;
        private List<UpgradeTaskListBean> upgrade_task_list;
        private List<RuleBean> rule;

        public int getUpgrade_exp() {
            return upgrade_exp;
        }

        public void setUpgrade_exp(int upgrade_exp) {
            this.upgrade_exp = upgrade_exp;
        }

        public List<ListBean> getList() {
            return list;
        }

        public void setList(List<ListBean> list) {
            this.list = list;
        }

        public List<UpgradeTaskListBean> getUpgrade_task_list() {
            return upgrade_task_list;
        }

        public void setUpgrade_task_list(List<UpgradeTaskListBean> upgrade_task_list) {
            this.upgrade_task_list = upgrade_task_list;
        }

        public List<RuleBean> getRule() {
            return rule;
        }

        public void setRule(List<RuleBean> rule) {
            this.rule = rule;
        }

        public static class ListBean {
            /**
             * icon : https://tiantong-1259630769.image.myqcloud.com/image/20210406/1617715731219585.png
             * title : 等级标识
             * value :
             */

            private String icon;
            private String title;
            private String value;

            public String getIcon() {
                return icon;
            }

            public void setIcon(String icon) {
                this.icon = icon;
            }

            public String getTitle() {
                return title;
            }

            public void setTitle(String title) {
                this.title = title;
            }

            public String getValue() {
                return value;
            }

            public void setValue(String value) {
                this.value = value;
            }
        }

        public static class UpgradeTaskListBean implements Parcelable {
            /**
             * name : 服务质量分
             * desc : ["每完成一个订单可增加10分"]
             * my_score : 30
             * level_score : 800
             */

            private String name;
            private String my_score;
            private String level_score;
            private String desc;

            protected UpgradeTaskListBean(Parcel in) {
                name = in.readString();
                my_score = in.readString();
                level_score = in.readString();
                desc = in.readString();
            }

            @Override
            public void writeToParcel(Parcel dest, int flags) {
                dest.writeString(name);
                dest.writeString(my_score);
                dest.writeString(level_score);
                dest.writeString(desc);
            }

            @Override
            public int describeContents() {
                return 0;
            }

            public static final Creator<UpgradeTaskListBean> CREATOR = new Creator<UpgradeTaskListBean>() {
                @Override
                public UpgradeTaskListBean createFromParcel(Parcel in) {
                    return new UpgradeTaskListBean(in);
                }

                @Override
                public UpgradeTaskListBean[] newArray(int size) {
                    return new UpgradeTaskListBean[size];
                }
            };

            public String getName() {
                return name;
            }

            public void setName(String name) {
                this.name = name;
            }

            public String getMy_score() {
                return my_score;
            }

            public void setMy_score(String my_score) {
                this.my_score = my_score;
            }

            public String getLevel_score() {
                return level_score;
            }

            public void setLevel_score(String level_score) {
                this.level_score = level_score;
            }

            public String getDesc() {
                return desc;
            }

            public void setDesc(String desc) {
                this.desc = desc;
            }
        }

        public static class RuleBean implements Parcelable {
            /**
             * title :
             * text :
             */

            private String title;
            private String text;

            public RuleBean() {
            }

            protected RuleBean(Parcel in) {
                title = in.readString();
                text = in.readString();
            }

            public static final Creator<RuleBean> CREATOR = new Creator<RuleBean>() {
                @Override
                public RuleBean createFromParcel(Parcel in) {
                    return new RuleBean(in);
                }

                @Override
                public RuleBean[] newArray(int size) {
                    return new RuleBean[size];
                }
            };

            public String getTitle() {
                return title;
            }

            public void setTitle(String title) {
                this.title = title;
            }

            public String getText() {
                return text;
            }

            public void setText(String text) {
                this.text = text;
            }

            @Override
            public int describeContents() {
                return 0;
            }

            @Override
            public void writeToParcel(Parcel dest, int flags) {
                dest.writeString(title);
                dest.writeString(text);
            }
        }
    }
}
