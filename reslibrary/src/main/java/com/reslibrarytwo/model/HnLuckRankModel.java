package com.reslibrarytwo.model;

import com.reslibrarytwo.bean.HnColorfulNicknameBean;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * 幸运榜接口返回数据。
 * 幸运榜接口返回数据，列表位于 d.rows。
 */
public class HnLuckRankModel extends BaseResponseModel {
    private DBean d;

    public DBean getD() {
        return d;
    }

    public void setD(DBean d) {
        this.d = d;
    }

    public static class DBean {
        private List<ListBean> list;
        private List<ListBean> rows;
        private List<ListBean> items;
        private List<ListBean> ranking_list;
        private List<ListBean> rank_list;
        private int page;
        private int pagesize;
        private int pagetotal;
        private int total;
        private int prev;
        private int next;

        public List<ListBean> getList() {
            return list;
        }

        public void setList(List<ListBean> list) {
            this.list = list;
        }

        public List<ListBean> getRows() {
            return rows;
        }

        public void setRows(List<ListBean> rows) {
            this.rows = rows;
        }

        public List<ListBean> getItemsList() {
            return items;
        }

        public void setItems(List<ListBean> items) {
            this.items = items;
        }

        public List<ListBean> getRanking_list() {
            return ranking_list;
        }

        public void setRanking_list(List<ListBean> ranking_list) {
            this.ranking_list = ranking_list;
        }

        public List<ListBean> getRank_list() {
            return rank_list;
        }

        public void setRank_list(List<ListBean> rank_list) {
            this.rank_list = rank_list;
        }

        public int getPage() {
            return page;
        }

        public void setPage(int page) {
            this.page = page;
        }

        public int getPagesize() {
            return pagesize;
        }

        public void setPagesize(int pagesize) {
            this.pagesize = pagesize;
        }

        public int getPagetotal() {
            return pagetotal;
        }

        public void setPagetotal(int pagetotal) {
            this.pagetotal = pagetotal;
        }

        public int getTotal() {
            return total;
        }

        public void setTotal(int total) {
            this.total = total;
        }

        public int getPrev() {
            return prev;
        }

        public void setPrev(int prev) {
            this.prev = prev;
        }

        public int getNext() {
            return next;
        }

        public void setNext(int next) {
            this.next = next;
        }

        public List<ListBean> getItems() {
            if (list != null && !list.isEmpty()) {
                return list;
            }
            if (rows != null && !rows.isEmpty()) {
                return rows;
            }
            if (items != null && !items.isEmpty()) {
                return items;
            }
            if (ranking_list != null && !ranking_list.isEmpty()) {
                return ranking_list;
            }
            if (rank_list != null && !rank_list.isEmpty()) {
                return rank_list;
            }
            return new ArrayList<>();
        }

        public static class ListBean {
            /** 用户持有的装扮实例 ID，兼容榜单平铺返回结构。 */
            private String user_ornament_id;
            private String rank;
            private String gift_log_get_user_id;
            private String user_id;
            private String nickname;
            private String user_nickname;
            private HnColorfulNicknameBean user_colorful_nickname;
            private String user_avatar;
            private String gift_name;
            private String gift_logo;
            private String gift_log_gift_name;
            private String gift_log_gift_logo;
            private String gift_coin;
            private String gift_number;
            private String reward_coin;
            private String gift_log_gift_coin;
            private String gift_log_gift_number;
            private String gift_log_gift_total_coin;
            private String time;
            private String create_time;
            private String create_time_text;
            private String gift_log_create_time;
            private String gift_log_create_time_text;
            private String reward_time;
            private String reward_time_text;
            private String name;
            private String avatar;
            private String created_time;
            private String created_at;
            private UserBean user;
            private UserBean get_user;
            private Object reward;

            public String getRank() {
                return rank;
            }

            public String getUser_ornament_id() {
                return user_ornament_id;
            }

            public void setUser_ornament_id(String user_ornament_id) {
                this.user_ornament_id = user_ornament_id;
            }

            public void setRank(String rank) {
                this.rank = rank;
            }

            public String getUser_id() {
                return user_id;
            }

            public void setUser_id(String user_id) {
                this.user_id = user_id;
            }

            public String getGift_log_get_user_id() {
                return gift_log_get_user_id;
            }

            public void setGift_log_get_user_id(String gift_log_get_user_id) {
                this.gift_log_get_user_id = gift_log_get_user_id;
            }

            public String getNickname() {
                return nickname;
            }

            public void setNickname(String nickname) {
                this.nickname = nickname;
            }

            public String getUser_nickname() {
                return user_nickname;
            }

            public void setUser_nickname(String user_nickname) {
                this.user_nickname = user_nickname;
            }

            public HnColorfulNicknameBean getUser_colorful_nickname() {
                return user_colorful_nickname;
            }

            public void setUser_colorful_nickname(HnColorfulNicknameBean user_colorful_nickname) {
                this.user_colorful_nickname = user_colorful_nickname;
            }

            public String getUser_avatar() {
                return user_avatar;
            }

            public void setUser_avatar(String user_avatar) {
                this.user_avatar = user_avatar;
            }

            public String getGift_name() {
                return gift_name;
            }

            public void setGift_name(String gift_name) {
                this.gift_name = gift_name;
            }

            public String getGift_logo() {
                return gift_logo;
            }

            public void setGift_logo(String gift_logo) {
                this.gift_logo = gift_logo;
            }

            public String getGift_log_gift_name() {
                return gift_log_gift_name;
            }

            public void setGift_log_gift_name(String gift_log_gift_name) {
                this.gift_log_gift_name = gift_log_gift_name;
            }

            public String getGift_log_gift_logo() {
                return gift_log_gift_logo;
            }

            public void setGift_log_gift_logo(String gift_log_gift_logo) {
                this.gift_log_gift_logo = gift_log_gift_logo;
            }

            public String getGift_coin() {
                return gift_coin;
            }

            public void setGift_coin(String gift_coin) {
                this.gift_coin = gift_coin;
            }

            public String getGift_number() {
                return gift_number;
            }

            public void setGift_number(String gift_number) {
                this.gift_number = gift_number;
            }

            public String getReward_coin() {
                return reward_coin;
            }

            public void setReward_coin(String reward_coin) {
                this.reward_coin = reward_coin;
            }

            public String getGift_log_gift_coin() {
                return gift_log_gift_coin;
            }

            public void setGift_log_gift_coin(String gift_log_gift_coin) {
                this.gift_log_gift_coin = gift_log_gift_coin;
            }

            public String getGift_log_gift_number() {
                return gift_log_gift_number;
            }

            public void setGift_log_gift_number(String gift_log_gift_number) {
                this.gift_log_gift_number = gift_log_gift_number;
            }

            public String getGift_log_gift_total_coin() {
                return gift_log_gift_total_coin;
            }

            public void setGift_log_gift_total_coin(String gift_log_gift_total_coin) {
                this.gift_log_gift_total_coin = gift_log_gift_total_coin;
            }

            public String getCreate_time() {
                return create_time;
            }

            public void setCreate_time(String create_time) {
                this.create_time = create_time;
            }

            public String getCreate_time_text() {
                return create_time_text;
            }

            public void setCreate_time_text(String create_time_text) {
                this.create_time_text = create_time_text;
            }

            public String getGift_log_create_time() {
                return gift_log_create_time;
            }

            public void setGift_log_create_time(String gift_log_create_time) {
                this.gift_log_create_time = gift_log_create_time;
            }

            public String getGift_log_create_time_text() {
                return gift_log_create_time_text;
            }

            public void setGift_log_create_time_text(String gift_log_create_time_text) {
                this.gift_log_create_time_text = gift_log_create_time_text;
            }

            public String getTime() {
                return time;
            }

            public void setTime(String time) {
                this.time = time;
            }

            public String getReward_time() {
                return reward_time;
            }

            public void setReward_time(String reward_time) {
                this.reward_time = reward_time;
            }

            public String getReward_time_text() {
                return reward_time_text;
            }

            public void setReward_time_text(String reward_time_text) {
                this.reward_time_text = reward_time_text;
            }

            public String getName() {
                return name;
            }

            public void setName(String name) {
                this.name = name;
            }

            public String getAvatar() {
                return avatar;
            }

            public void setAvatar(String avatar) {
                this.avatar = avatar;
            }

            public String getCreated_time() {
                return created_time;
            }

            public void setCreated_time(String created_time) {
                this.created_time = created_time;
            }

            public String getCreated_at() {
                return created_at;
            }

            public void setCreated_at(String created_at) {
                this.created_at = created_at;
            }

            public UserBean getUser() {
                return user;
            }

            public void setUser(UserBean user) {
                this.user = user;
            }

            public UserBean getGet_user() {
                return get_user;
            }

            public void setGet_user(UserBean get_user) {
                this.get_user = get_user;
            }

            public Object getReward() {
                return reward;
            }

            public void setReward(Object reward) {
                this.reward = reward;
            }

            public String getDisplayUserId() {
                if (get_user != null && !isEmpty(get_user.getUser_id())) {
                    return get_user.getUser_id();
                }
                if (user != null && !isEmpty(user.getUser_id())) {
                    return user.getUser_id();
                }
                if (!isEmpty(gift_log_get_user_id)) {
                    return gift_log_get_user_id;
                }
                return user_id;
            }

            public String getDisplayNickname() {
                if (get_user != null) {
                    String value = first(get_user.getNickname(), get_user.getUser_nickname(), get_user.getName());
                    if (!isEmpty(value)) {
                        return value;
                    }
                }
                if (user != null) {
                    String value = first(user.getNickname(), user.getUser_nickname(), user.getName());
                    if (!isEmpty(value)) {
                        return value;
                    }
                }
                return first(nickname, user_nickname, name);
            }

            public HnColorfulNicknameBean getDisplayColorfulNickname() {
                if (get_user != null && get_user.getUser_colorful_nickname() != null) {
                    return get_user.getUser_colorful_nickname();
                }
                if (user != null && user.getUser_colorful_nickname() != null) {
                    return user.getUser_colorful_nickname();
                }
                return user_colorful_nickname;
            }

            public String getDisplayAvatar() {
                if (get_user != null) {
                    String value = first(get_user.getUser_avatar(), get_user.getAvatar());
                    if (!isEmpty(value)) {
                        return value;
                    }
                }
                if (user != null) {
                    String value = first(user.getUser_avatar(), user.getAvatar());
                    if (!isEmpty(value)) {
                        return value;
                    }
                }
                return first(user_avatar, avatar);
            }

            public String getRewardName() {
                String value = first(gift_name, gift_log_gift_name);
                if (!isEmpty(value)) {
                    return value;
                }
                if (reward instanceof String) {
                    return (String) reward;
                }
                return getRewardString("gift_name", "giftName", "name", "reward_name", "title");
            }

            public String getRewardLogo() {
                String value = first(gift_logo, gift_log_gift_logo);
                return isEmpty(value) ? getRewardString("gift_logo", "giftLogo", "logo", "icon") : value;
            }

            public String getDisplayTime() {
                return first(reward_time_text, create_time_text, gift_log_create_time_text,
                        time, reward_time, create_time, gift_log_create_time, created_time, created_at);
            }

            private String getRewardString(String... keys) {
                Map<?, ?> object = getRewardObject();
                if (object == null) {
                    return "";
                }
                for (String key : keys) {
                    Object value = object.get(key);
                    if (value != null) {
                        String text = String.valueOf(value);
                        if (!isEmpty(text)) {
                            return text;
                        }
                    }
                }
                return "";
            }

            private Map<?, ?> getRewardObject() {
                if (reward == null) {
                    return null;
                }
                if (reward instanceof Map) {
                    return (Map<?, ?>) reward;
                }
                if (reward instanceof List) {
                    List<?> array = (List<?>) reward;
                    if (!array.isEmpty() && array.get(0) instanceof Map) {
                        return (Map<?, ?>) array.get(0);
                    }
                }
                return null;
            }

            private static String first(String... values) {
                for (String value : values) {
                    if (!isEmpty(value)) {
                        return value;
                    }
                }
                return "";
            }

            private static boolean isEmpty(String value) {
                return value == null || value.trim().isEmpty();
            }

            public static class UserBean {
                private String user_id;
                private String user_ornament_id;
                private String nickname;
                private String user_nickname;
                private HnColorfulNicknameBean user_colorful_nickname;
                private String name;
                private String user_avatar;
                private String avatar;

                public String getUser_id() {
                    return user_id;
                }

                public String getUser_ornament_id() {
                    return user_ornament_id;
                }

                public void setUser_ornament_id(String user_ornament_id) {
                    this.user_ornament_id = user_ornament_id;
                }

                public void setUser_id(String user_id) {
                    this.user_id = user_id;
                }

                public String getNickname() {
                    return nickname;
                }

                public void setNickname(String nickname) {
                    this.nickname = nickname;
                }

                public String getUser_nickname() {
                    return user_nickname;
                }

                public void setUser_nickname(String user_nickname) {
                    this.user_nickname = user_nickname;
                }

                public HnColorfulNicknameBean getUser_colorful_nickname() {
                    return user_colorful_nickname;
                }

                public void setUser_colorful_nickname(HnColorfulNicknameBean user_colorful_nickname) {
                    this.user_colorful_nickname = user_colorful_nickname;
                }

                public String getName() {
                    return name;
                }

                public void setName(String name) {
                    this.name = name;
                }

                public String getUser_avatar() {
                    return user_avatar;
                }

                public void setUser_avatar(String user_avatar) {
                    this.user_avatar = user_avatar;
                }

                public String getAvatar() {
                    return avatar;
                }

                public void setAvatar(String avatar) {
                    this.avatar = avatar;
                }
            }
        }
    }
}
