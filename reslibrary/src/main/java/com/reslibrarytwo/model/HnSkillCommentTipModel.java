package com.reslibrarytwo.model;

import java.util.List;

public class HnSkillCommentTipModel extends BaseResponseModel {


    /**
     * d : {"title":[{"name":"技术大佬"},{"name":"全服最强"},{"name":"车稳"}]}
     * r : 17.884016036987ms
     */

    private DBean d;

    public DBean getD() {
        return d;
    }

    public void setD(DBean d) {
        this.d = d;
    }


    public static class DBean {
        private List<TitleBean> title;

        public List<TitleBean> getTitle() {
            return title;
        }

        public void setTitle(List<TitleBean> title) {
            this.title = title;
        }

        public static class TitleBean {
            public TitleBean(String name, boolean check) {
                this.name = name;
                this.check = check;
            }

            /**
             * name : 技术大佬
             */

            private String name;
            private boolean check=false;

            public boolean isCheck() {
                return check;
            }

            public void setCheck(boolean check) {
                this.check = check;
            }

            public String getName() {
                return name;
            }

            public void setName(String name) {
                this.name = name;
            }
        }
    }
}
