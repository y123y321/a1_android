package com.reslibrarytwo.model;

import java.util.List;

public class HnGuildRightsModel extends BaseResponseModel {

    /**
     * d : {"list":[{"organization_level_name":"不朽之光","organization_level_value":"1","organization_level_img":"https://tiantong-1259630769.image.myqcloud.com/image/20220118/1642503902376838.png","organization_level_icon":"https://tiantong-1259630769.image.myqcloud.com/file/20220118/1642502353669721.png","organization_level_flow":"1000","rule":[{"organization_level_rule_name":"不朽之光 公会专属标志","organization_level_rule_level_value":"1","organization_level_rule_icon":"https://tiantong-1259630769.image.myqcloud.com/image/20220118/1642503479270430.png","organization_level_rule_desc":"1"},{"organization_level_rule_name":"房间靓号","organization_level_rule_level_value":"1","organization_level_rule_icon":"https://tiantong-1259630769.image.myqcloud.com/image/20220118/1642503521291887.png","organization_level_rule_desc":"1"},{"organization_level_rule_name":"公会成员靓号 名额*4","organization_level_rule_level_value":"1","organization_level_rule_icon":"https://tiantong-1259630769.image.myqcloud.com/image/20220118/1642503546358739.png","organization_level_rule_desc":"1"},{"organization_level_rule_name":"专属运营 7*24小时指导","organization_level_rule_level_value":"1","organization_level_rule_icon":"https://tiantong-1259630769.image.myqcloud.com/image/20220118/1642503580243809.png","organization_level_rule_desc":"1"},{"organization_level_rule_name":"房间热度曝光 首页推荐位","organization_level_rule_level_value":"1","organization_level_rule_icon":"https://tiantong-1259630769.image.myqcloud.com/image/20220118/1642503596631145.png","organization_level_rule_desc":"1"},{"organization_level_rule_name":"公会成员曝光 新用户引流","organization_level_rule_level_value":"1","organization_level_rule_icon":"https://tiantong-1259630769.image.myqcloud.com/image/20220118/1642503611336599.png","organization_level_rule_desc":"1"}]},{"organization_level_name":"荣耀之冠","organization_level_value":"2","organization_level_img":"https://tiantong-1259630769.image.myqcloud.com/image/20220118/1642503936464221.png","organization_level_icon":"https://tiantong-1259630769.image.myqcloud.com/file/20220118/1642502347979693.png","organization_level_flow":"2000","rule":[{"organization_level_rule_name":"不朽之光 公会专属标志","organization_level_rule_level_value":"1","organization_level_rule_icon":"https://tiantong-1259630769.image.myqcloud.com/image/20220118/1642503479270430.png","organization_level_rule_desc":"1"},{"organization_level_rule_name":"房间靓号","organization_level_rule_level_value":"1","organization_level_rule_icon":"https://tiantong-1259630769.image.myqcloud.com/image/20220118/1642503521291887.png","organization_level_rule_desc":"1"},{"organization_level_rule_name":"公会成员靓号 名额*4","organization_level_rule_level_value":"1","organization_level_rule_icon":"https://tiantong-1259630769.image.myqcloud.com/image/20220118/1642503546358739.png","organization_level_rule_desc":"1"},{"organization_level_rule_name":"专属运营 7*24小时指导","organization_level_rule_level_value":"1","organization_level_rule_icon":"https://tiantong-1259630769.image.myqcloud.com/image/20220118/1642503580243809.png","organization_level_rule_desc":"1"},{"organization_level_rule_name":"房间热度曝光 首页推荐位","organization_level_rule_level_value":"1","organization_level_rule_icon":"https://tiantong-1259630769.image.myqcloud.com/image/20220118/1642503596631145.png","organization_level_rule_desc":"1"},{"organization_level_rule_name":"公会成员曝光 新用户引流","organization_level_rule_level_value":"1","organization_level_rule_icon":"https://tiantong-1259630769.image.myqcloud.com/image/20220118/1642503611336599.png","organization_level_rule_desc":"1"}]},{"organization_level_name":"星钻","organization_level_value":"3","organization_level_img":"https://tiantong-1259630769.image.myqcloud.com/image/20220118/1642503951404745.png","organization_level_icon":"https://tiantong-1259630769.image.myqcloud.com/file/20220118/1642502341833271.png","organization_level_flow":"3000","rule":[{"organization_level_rule_name":"不朽之光 公会专属标志","organization_level_rule_level_value":"1","organization_level_rule_icon":"https://tiantong-1259630769.image.myqcloud.com/image/20220118/1642503479270430.png","organization_level_rule_desc":"1"},{"organization_level_rule_name":"房间靓号","organization_level_rule_level_value":"1","organization_level_rule_icon":"https://tiantong-1259630769.image.myqcloud.com/image/20220118/1642503521291887.png","organization_level_rule_desc":"1"},{"organization_level_rule_name":"公会成员靓号 名额*4","organization_level_rule_level_value":"1","organization_level_rule_icon":"https://tiantong-1259630769.image.myqcloud.com/image/20220118/1642503546358739.png","organization_level_rule_desc":"1"},{"organization_level_rule_name":"专属运营 7*24小时指导","organization_level_rule_level_value":"1","organization_level_rule_icon":"https://tiantong-1259630769.image.myqcloud.com/image/20220118/1642503580243809.png","organization_level_rule_desc":"1"},{"organization_level_rule_name":"房间热度曝光 首页推荐位","organization_level_rule_level_value":"1","organization_level_rule_icon":"https://tiantong-1259630769.image.myqcloud.com/image/20220118/1642503596631145.png","organization_level_rule_desc":"1"},{"organization_level_rule_name":"公会成员曝光 新用户引流","organization_level_rule_level_value":"1","organization_level_rule_icon":"https://tiantong-1259630769.image.myqcloud.com/image/20220118/1642503611336599.png","organization_level_rule_desc":"1"}]},{"organization_level_name":"精英","organization_level_value":"4","organization_level_img":"https://tiantong-1259630769.image.myqcloud.com/image/20220118/1642503968234009.png","organization_level_icon":"https://tiantong-1259630769.image.myqcloud.com/file/20220118/1642502334458526.png","organization_level_flow":"4000","rule":[{"organization_level_rule_name":"不朽之光 公会专属标志","organization_level_rule_level_value":"1","organization_level_rule_icon":"https://tiantong-1259630769.image.myqcloud.com/image/20220118/1642503479270430.png","organization_level_rule_desc":"1"},{"organization_level_rule_name":"房间靓号","organization_level_rule_level_value":"1","organization_level_rule_icon":"https://tiantong-1259630769.image.myqcloud.com/image/20220118/1642503521291887.png","organization_level_rule_desc":"1"},{"organization_level_rule_name":"公会成员靓号 名额*4","organization_level_rule_level_value":"1","organization_level_rule_icon":"https://tiantong-1259630769.image.myqcloud.com/image/20220118/1642503546358739.png","organization_level_rule_desc":"1"},{"organization_level_rule_name":"专属运营 7*24小时指导","organization_level_rule_level_value":"1","organization_level_rule_icon":"https://tiantong-1259630769.image.myqcloud.com/image/20220118/1642503580243809.png","organization_level_rule_desc":"1"},{"organization_level_rule_name":"房间热度曝光 首页推荐位","organization_level_rule_level_value":"1","organization_level_rule_icon":"https://tiantong-1259630769.image.myqcloud.com/image/20220118/1642503596631145.png","organization_level_rule_desc":"1"},{"organization_level_rule_name":"公会成员曝光 新用户引流","organization_level_rule_level_value":"1","organization_level_rule_icon":"https://tiantong-1259630769.image.myqcloud.com/image/20220118/1642503611336599.png","organization_level_rule_desc":"1"}]},{"organization_level_name":"黄金","organization_level_value":"5","organization_level_img":"https://tiantong-1259630769.image.myqcloud.com/image/20220118/1642504010568977.png","organization_level_icon":"https://tiantong-1259630769.image.myqcloud.com/file/20220118/1642502325723336.png","organization_level_flow":"5000","rule":[{"organization_level_rule_name":"不朽之光 公会专属标志","organization_level_rule_level_value":"1","organization_level_rule_icon":"https://tiantong-1259630769.image.myqcloud.com/image/20220118/1642503479270430.png","organization_level_rule_desc":"1"},{"organization_level_rule_name":"房间靓号","organization_level_rule_level_value":"1","organization_level_rule_icon":"https://tiantong-1259630769.image.myqcloud.com/image/20220118/1642503521291887.png","organization_level_rule_desc":"1"},{"organization_level_rule_name":"公会成员靓号 名额*4","organization_level_rule_level_value":"1","organization_level_rule_icon":"https://tiantong-1259630769.image.myqcloud.com/image/20220118/1642503546358739.png","organization_level_rule_desc":"1"},{"organization_level_rule_name":"专属运营 7*24小时指导","organization_level_rule_level_value":"1","organization_level_rule_icon":"https://tiantong-1259630769.image.myqcloud.com/image/20220118/1642503580243809.png","organization_level_rule_desc":"1"},{"organization_level_rule_name":"房间热度曝光 首页推荐位","organization_level_rule_level_value":"1","organization_level_rule_icon":"https://tiantong-1259630769.image.myqcloud.com/image/20220118/1642503596631145.png","organization_level_rule_desc":"1"},{"organization_level_rule_name":"公会成员曝光 新用户引流","organization_level_rule_level_value":"1","organization_level_rule_icon":"https://tiantong-1259630769.image.myqcloud.com/image/20220118/1642503611336599.png","organization_level_rule_desc":"1"}]}]}
     */

    private DBean d;

    public DBean getD() {
        return d;
    }

    public void setD(DBean d) {
        this.d = d;
    }

    public static class DBean {
        private List<ListBean> list;

        public List<ListBean> getList() {
            return list;
        }

        public void setList(List<ListBean> list) {
            this.list = list;
        }

        public static class ListBean {
            /**
             * organization_level_name : 不朽之光
             * organization_level_value : 1
             * organization_level_img : https://tiantong-1259630769.image.myqcloud.com/image/20220118/1642503902376838.png
             * organization_level_icon : https://tiantong-1259630769.image.myqcloud.com/file/20220118/1642502353669721.png
             * organization_level_flow : 1000
             * rule : [{"organization_level_rule_name":"不朽之光 公会专属标志","organization_level_rule_level_value":"1","organization_level_rule_icon":"https://tiantong-1259630769.image.myqcloud.com/image/20220118/1642503479270430.png","organization_level_rule_desc":"1"},{"organization_level_rule_name":"房间靓号","organization_level_rule_level_value":"1","organization_level_rule_icon":"https://tiantong-1259630769.image.myqcloud.com/image/20220118/1642503521291887.png","organization_level_rule_desc":"1"},{"organization_level_rule_name":"公会成员靓号 名额*4","organization_level_rule_level_value":"1","organization_level_rule_icon":"https://tiantong-1259630769.image.myqcloud.com/image/20220118/1642503546358739.png","organization_level_rule_desc":"1"},{"organization_level_rule_name":"专属运营 7*24小时指导","organization_level_rule_level_value":"1","organization_level_rule_icon":"https://tiantong-1259630769.image.myqcloud.com/image/20220118/1642503580243809.png","organization_level_rule_desc":"1"},{"organization_level_rule_name":"房间热度曝光 首页推荐位","organization_level_rule_level_value":"1","organization_level_rule_icon":"https://tiantong-1259630769.image.myqcloud.com/image/20220118/1642503596631145.png","organization_level_rule_desc":"1"},{"organization_level_rule_name":"公会成员曝光 新用户引流","organization_level_rule_level_value":"1","organization_level_rule_icon":"https://tiantong-1259630769.image.myqcloud.com/image/20220118/1642503611336599.png","organization_level_rule_desc":"1"}]
             */

            private String organization_level_name;
            private String organization_level_value;
            private String organization_level_img;
            private String organization_level_icon;
            private String organization_level_flow;
            private List<RuleBean> rule;

            public String getOrganization_level_name() {
                return organization_level_name;
            }

            public void setOrganization_level_name(String organization_level_name) {
                this.organization_level_name = organization_level_name;
            }

            public String getOrganization_level_value() {
                return organization_level_value;
            }

            public void setOrganization_level_value(String organization_level_value) {
                this.organization_level_value = organization_level_value;
            }

            public String getOrganization_level_img() {
                return organization_level_img;
            }

            public void setOrganization_level_img(String organization_level_img) {
                this.organization_level_img = organization_level_img;
            }

            public String getOrganization_level_icon() {
                return organization_level_icon;
            }

            public void setOrganization_level_icon(String organization_level_icon) {
                this.organization_level_icon = organization_level_icon;
            }

            public String getOrganization_level_flow() {
                return organization_level_flow;
            }

            public void setOrganization_level_flow(String organization_level_flow) {
                this.organization_level_flow = organization_level_flow;
            }

            public List<RuleBean> getRule() {
                return rule;
            }

            public void setRule(List<RuleBean> rule) {
                this.rule = rule;
            }

            public static class RuleBean {
                /**
                 * organization_level_rule_name : 不朽之光 公会专属标志
                 * organization_level_rule_level_value : 1
                 * organization_level_rule_icon : https://tiantong-1259630769.image.myqcloud.com/image/20220118/1642503479270430.png
                 * organization_level_rule_desc : 1
                 */

                private String organization_level_rule_name;
                private String organization_level_rule_level_value;
                private String organization_level_rule_icon;
                private String organization_level_rule_desc;

                public String getOrganization_level_rule_name() {
                    return organization_level_rule_name;
                }

                public void setOrganization_level_rule_name(String organization_level_rule_name) {
                    this.organization_level_rule_name = organization_level_rule_name;
                }

                public String getOrganization_level_rule_level_value() {
                    return organization_level_rule_level_value;
                }

                public void setOrganization_level_rule_level_value(String organization_level_rule_level_value) {
                    this.organization_level_rule_level_value = organization_level_rule_level_value;
                }

                public String getOrganization_level_rule_icon() {
                    return organization_level_rule_icon;
                }

                public void setOrganization_level_rule_icon(String organization_level_rule_icon) {
                    this.organization_level_rule_icon = organization_level_rule_icon;
                }

                public String getOrganization_level_rule_desc() {
                    return organization_level_rule_desc;
                }

                public void setOrganization_level_rule_desc(String organization_level_rule_desc) {
                    this.organization_level_rule_desc = organization_level_rule_desc;
                }
            }
        }
    }
}
