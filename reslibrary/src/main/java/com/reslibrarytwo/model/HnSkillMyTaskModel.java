package com.reslibrarytwo.model;

import java.util.ArrayList;
import java.util.List;

public class HnSkillMyTaskModel extends BaseResponseModel {

    /**
     * d : {"list":[{"id":"1","technician_task_name":"完成10个订单","technician_task_status":"0","technician_task_complete_number":"0","technician_task_reward":"+0.01元+1经验值","technician_task_number":"10"},{"id":"2","technician_task_name":"完成3个续单","technician_task_status":"0","technician_task_complete_number":"0","technician_task_reward":"+101元+10经验值","technician_task_number":"3"},{"id":"3","technician_task_name":"获得3个好评","technician_task_status":"0","technician_task_complete_number":"0","technician_task_reward":"+50.5元+50经验值","technician_task_number":"3"},{"id":"4","technician_task_name":"回复3个停留主页用户","technician_task_status":"0","technician_task_complete_number":"0","technician_task_reward":"+20经验值","technician_task_number":"3"}]}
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
            if (list == null){
                list = new ArrayList<>();
            }
            return list;
        }

        public void setList(List<ListBean> list) {
            this.list = list;
        }

        public static class ListBean {
            /**
             * id : 1
             * technician_task_name : 完成10个订单
             * technician_task_status : 0
             * technician_task_complete_number : 0
             * technician_task_reward : +0.01元+1经验值
             * technician_task_number : 10
             */

            private String id;
            private String technician_task_name;
            private String technician_task_status;
            private String technician_task_complete_number;
            private String technician_task_reward;
            private String technician_task_number;

            public ListBean(String id, String technician_task_name, String technician_task_status, String technician_task_complete_number, String technician_task_reward, String technician_task_number) {
                this.id = id;
                this.technician_task_name = technician_task_name;
                this.technician_task_status = technician_task_status;
                this.technician_task_complete_number = technician_task_complete_number;
                this.technician_task_reward = technician_task_reward;
                this.technician_task_number = technician_task_number;
            }

            public String getId() {
                return id;
            }

            public void setId(String id) {
                this.id = id;
            }

            public String getTechnician_task_name() {
                return technician_task_name;
            }

            public void setTechnician_task_name(String technician_task_name) {
                this.technician_task_name = technician_task_name;
            }

            public String getTechnician_task_status() {
                return technician_task_status;
            }

            public void setTechnician_task_status(String technician_task_status) {
                this.technician_task_status = technician_task_status;
            }

            public String getTechnician_task_complete_number() {
                return technician_task_complete_number;
            }

            public void setTechnician_task_complete_number(String technician_task_complete_number) {
                this.technician_task_complete_number = technician_task_complete_number;
            }

            public String getTechnician_task_reward() {
                return technician_task_reward;
            }

            public void setTechnician_task_reward(String technician_task_reward) {
                this.technician_task_reward = technician_task_reward;
            }

            public String getTechnician_task_number() {
                return technician_task_number;
            }

            public void setTechnician_task_number(String technician_task_number) {
                this.technician_task_number = technician_task_number;
            }
        }
    }
}
