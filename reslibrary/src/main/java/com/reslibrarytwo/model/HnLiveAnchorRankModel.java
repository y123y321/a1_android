package com.reslibrarytwo.model;

import com.reslibrarytwo.bean.HnColorfulNicknameBean;

import android.text.TextUtils;

import java.util.ArrayList;
import java.util.List;

public class HnLiveAnchorRankModel extends BaseResponseModel {


    /**
     * d : {"list":[{"rank_index":"1","room_id":0,"user_id":"446","user_number":"66762672","user_nickname":"446","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/static/sex2.png","user_gender":"female","total_score":"1326252"},{"rank_index":"2","room_id":0,"user_id":"753","user_number":"66761548","user_nickname":"吐鲁番的老相","user_avatar":"https://thirdwx.qlogo.cn/mmopen/vi_32/micXy8gmrcvhxxh1PAuL4M5sicPNqKn7ib9aKleNdaiaBUBbBZQbicKTJQ9hrPLjTKPFrU7E4rw3PeOZoicJfA2KgenA/132","user_gender":"female","total_score":"897553"},{"rank_index":"3","room_id":0,"user_id":"413","user_number":"66760784","user_nickname":"413","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/20210602/1622602368711511.jpg","user_gender":"male","total_score":"699913"},{"rank_index":"4","room_id":0,"user_id":"819","user_number":"66760491","user_nickname":"汕尾的小左","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/20210527/1622097718142827.png","user_gender":"female","total_score":"528682"},{"rank_index":"5","room_id":0,"user_id":"429","user_number":"66666666","user_nickname":"别偷我头像","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/29/61356888c8.gif","user_gender":"male","total_score":"453806"},{"rank_index":"6","room_id":0,"user_id":"729","user_number":"66756304","user_nickname":"大理的阿范","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/05/17/1621223395608.png","user_gender":"female","total_score":"247644"},{"rank_index":"7","room_id":0,"user_id":"740","user_number":"66764918","user_nickname":"测试服霸","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/static/sex1.png","user_gender":"male","total_score":"234721"},{"rank_index":"8","room_id":0,"user_id":"772","user_number":"66758840","user_nickname":"济源的老韶","user_avatar":"https://thirdwx.qlogo.cn/mmopen/vi_32/DYAIOgq83erv46DSkSc4EtE1u5YB2fkibjOa5xhamyVODahCLDVQyVzMQHwkEYNqtlwfUiaZf2d82IMlDjicSibO8Q/132","user_gender":"male","total_score":"132472"},{"rank_index":"9","room_id":0,"user_id":"837","user_number":"66764954","user_nickname":"你好","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/20210527/1622097673132548.png","user_gender":"male","total_score":"85928"},{"rank_index":"10","room_id":0,"user_id":"403","user_number":"66753021","user_nickname":"403","user_avatar":"http://thirdwx.qlogo.cn/mmopen/vi_32/dbaxbv1dxDwibnXjxseGvcVc18ychkHAZ3RQwrcicVwENjMxuAKA01icw4jiaGWoAbiajFTQibII5CFKB08j5QBXFtqQ/132","user_gender":"male","total_score":"83599"},{"rank_index":"11","room_id":0,"user_id":"401","user_number":"66754370","user_nickname":"四零一","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/28/1619602875152.png","user_gender":"female","total_score":"36300"},{"rank_index":"12","room_id":0,"user_id":"884","user_number":"66750371","user_nickname":"孝感的阿乜","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/06/17/5d11efcb10.gif","user_gender":"female","total_score":"11250"},{"rank_index":"13","room_id":0,"user_id":"743","user_number":"66753988","user_nickname":"永州的老聂巴拉巴","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/06/01/1622513800122.png","user_gender":"female","total_score":"6300"},{"rank_index":"14","room_id":0,"user_id":"816","user_number":"66756295","user_nickname":"我是安卓哦","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/20210527/1622097718142827.png","user_gender":"female","total_score":"1001"},{"rank_index":"15","room_id":null,"user_id":"26","user_number":"66733024","user_nickname":"26","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/01/15/1610678225252.png","user_gender":"male","total_score":"720"},{"rank_index":"16","room_id":0,"user_id":"244","user_number":"66752257","user_nickname":"244","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2020/05/09/c6514d6bf5.jpg","user_gender":"female","total_score":"620"},{"rank_index":"17","room_id":0,"user_id":"437","user_number":"66754612","user_nickname":"437","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2020/11/16/1605519706295.png","user_gender":"male","total_score":"600"},{"rank_index":"18","room_id":0,"user_id":"520","user_number":"66755064","user_nickname":"哈尔滨的老伊","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/static/sex2.png","user_gender":"female","total_score":"500"},{"rank_index":"19","room_id":0,"user_id":"165","user_number":"66763807","user_nickname":"165","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/05/31/63b1c3acba.jpg","user_gender":"male","total_score":"400"},{"rank_index":"20","room_id":0,"user_id":"357","user_number":"66757659","user_nickname":"阿拉丁","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/29/1619677221212.png","user_gender":"male","total_score":"300"},{"rank_index":"21","room_id":0,"user_id":"866","user_number":"66762596","user_nickname":"新余的老辛","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/20210527/1622097718142827.png","user_gender":"female","total_score":"200"},{"rank_index":"22","room_id":0,"user_id":"930","user_number":"66754038","user_nickname":"乌兰察布的老纪","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/20210527/1622097718142827.png","user_gender":"female","total_score":"200"},{"rank_index":"23","room_id":0,"user_id":"898","user_number":"66759157","user_nickname":"塔城的小阎","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/06/25/10393ab817.gif","user_gender":"female","total_score":"100"}],"user":{"rank_index":"未上榜","room_id":0,"user_id":"432","user_number":"66766971","user_nickname":"432","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/23/1619149741205.png","user_gender":"female","total_score":0},"end_timestamp":1624982400,"reward":{"rank_1":[{"ornament_id":"2","ornament_name":"光影","ornament_config_id":"2","ornament_activity_img":"https://tiantong-1259630769.image.myqcloud.com/image/20191104/1572835508204514.png","ornament_static_img":"https://tiantong-1259630769.image.myqcloud.com/image/20191104/1572835508204514.png","ornament_source":"https://tiantong-1259630769.image.myqcloud.com/file/20191101/1572603727496808.png","ornament_effective_day":"7","ornament_sale_coin":"299","ornament_sale_number":"0","ornament_category":"avatar_frame","ornament_create_time":"1571828420","ornament_update_time":"1608017665","ornament_sort":"21","ornament_sale_flg":"Y","ornament_9patch":"","ornament_extra":"{\"left_top\":\"\",\"right_top\":\"\",\"left_bottom\":\"\",\"right_bottom\":\"\",\"left_bottom_2\":\"\",\"right_bottom_2\":\"\"}","ornament_buy_category":"activity","ornament_sale_score":"0","ornament_examine_market_id":"0"},{"ornament_id":"112","ornament_name":"才艺之星","ornament_config_id":"0","ornament_activity_img":"https://tiantong-1259630769.image.myqcloud.com/image/20210317/1615975486310747.png","ornament_static_img":"https://tiantong-1259630769.image.myqcloud.com/image/20210317/1615975480483879.png","ornament_source":"https://tiantong-1259630769.image.myqcloud.com/file/20200408/1586335506590951.svga","ornament_effective_day":"-1","ornament_sale_coin":"1","ornament_sale_number":"0","ornament_category":"mount","ornament_create_time":"1586335537","ornament_update_time":"1615975487","ornament_sort":"3","ornament_sale_flg":"Y","ornament_9patch":"","ornament_extra":"{\"left_top\":\"\",\"right_top\":\"\",\"left_bottom\":\"\",\"right_bottom\":\"\",\"left_bottom_2\":\"\",\"right_bottom_2\":\"\"}","ornament_buy_category":"coin","ornament_sale_score":"0","ornament_examine_market_id":"0"},{"ornament_id":"182","ornament_name":"测试光圈2","ornament_config_id":"0","ornament_activity_img":"","ornament_static_img":"https://tiantong-1259630769.image.myqcloud.com/image/20200519/1589861847605367.jpg","ornament_source":"https://tiantong-1259630769.image.myqcloud.com/file/20200519/1589856286297962.svga","ornament_effective_day":"-1","ornament_sale_coin":"1","ornament_sale_number":"0","ornament_category":"sound_wave","ornament_create_time":"1589856291","ornament_update_time":"1589861850","ornament_sort":"180","ornament_sale_flg":"Y","ornament_9patch":"","ornament_extra":"{\"left_top\":\"\",\"right_top\":\"\",\"left_bottom\":\"\",\"right_bottom\":\"\",\"left_bottom_2\":\"\",\"right_bottom_2\":\"\"}","ornament_buy_category":"coin","ornament_sale_score":"0","ornament_examine_market_id":"0"}],"rank_2":[{"ornament_id":"2","ornament_name":"光影","ornament_config_id":"2","ornament_activity_img":"https://tiantong-1259630769.image.myqcloud.com/image/20191104/1572835508204514.png","ornament_static_img":"https://tiantong-1259630769.image.myqcloud.com/image/20191104/1572835508204514.png","ornament_source":"https://tiantong-1259630769.image.myqcloud.com/file/20191101/1572603727496808.png","ornament_effective_day":"7","ornament_sale_coin":"299","ornament_sale_number":"0","ornament_category":"avatar_frame","ornament_create_time":"1571828420","ornament_update_time":"1608017665","ornament_sort":"21","ornament_sale_flg":"Y","ornament_9patch":"","ornament_extra":"{\"left_top\":\"\",\"right_top\":\"\",\"left_bottom\":\"\",\"right_bottom\":\"\",\"left_bottom_2\":\"\",\"right_bottom_2\":\"\"}","ornament_buy_category":"activity","ornament_sale_score":"0","ornament_examine_market_id":"0"},{"ornament_id":"112","ornament_name":"才艺之星","ornament_config_id":"0","ornament_activity_img":"https://tiantong-1259630769.image.myqcloud.com/image/20210317/1615975486310747.png","ornament_static_img":"https://tiantong-1259630769.image.myqcloud.com/image/20210317/1615975480483879.png","ornament_source":"https://tiantong-1259630769.image.myqcloud.com/file/20200408/1586335506590951.svga","ornament_effective_day":"-1","ornament_sale_coin":"1","ornament_sale_number":"0","ornament_category":"mount","ornament_create_time":"1586335537","ornament_update_time":"1615975487","ornament_sort":"3","ornament_sale_flg":"Y","ornament_9patch":"","ornament_extra":"{\"left_top\":\"\",\"right_top\":\"\",\"left_bottom\":\"\",\"right_bottom\":\"\",\"left_bottom_2\":\"\",\"right_bottom_2\":\"\"}","ornament_buy_category":"coin","ornament_sale_score":"0","ornament_examine_market_id":"0"},{"ornament_id":"182","ornament_name":"测试光圈2","ornament_config_id":"0","ornament_activity_img":"","ornament_static_img":"https://tiantong-1259630769.image.myqcloud.com/image/20200519/1589861847605367.jpg","ornament_source":"https://tiantong-1259630769.image.myqcloud.com/file/20200519/1589856286297962.svga","ornament_effective_day":"-1","ornament_sale_coin":"1","ornament_sale_number":"0","ornament_category":"sound_wave","ornament_create_time":"1589856291","ornament_update_time":"1589861850","ornament_sort":"180","ornament_sale_flg":"Y","ornament_9patch":"","ornament_extra":"{\"left_top\":\"\",\"right_top\":\"\",\"left_bottom\":\"\",\"right_bottom\":\"\",\"left_bottom_2\":\"\",\"right_bottom_2\":\"\"}","ornament_buy_category":"coin","ornament_sale_score":"0","ornament_examine_market_id":"0"}],"rank_3":[{"ornament_id":"2","ornament_name":"光影","ornament_config_id":"2","ornament_activity_img":"https://tiantong-1259630769.image.myqcloud.com/image/20191104/1572835508204514.png","ornament_static_img":"https://tiantong-1259630769.image.myqcloud.com/image/20191104/1572835508204514.png","ornament_source":"https://tiantong-1259630769.image.myqcloud.com/file/20191101/1572603727496808.png","ornament_effective_day":"7","ornament_sale_coin":"299","ornament_sale_number":"0","ornament_category":"avatar_frame","ornament_create_time":"1571828420","ornament_update_time":"1608017665","ornament_sort":"21","ornament_sale_flg":"Y","ornament_9patch":"","ornament_extra":"{\"left_top\":\"\",\"right_top\":\"\",\"left_bottom\":\"\",\"right_bottom\":\"\",\"left_bottom_2\":\"\",\"right_bottom_2\":\"\"}","ornament_buy_category":"activity","ornament_sale_score":"0","ornament_examine_market_id":"0"},{"ornament_id":"112","ornament_name":"才艺之星","ornament_config_id":"0","ornament_activity_img":"https://tiantong-1259630769.image.myqcloud.com/image/20210317/1615975486310747.png","ornament_static_img":"https://tiantong-1259630769.image.myqcloud.com/image/20210317/1615975480483879.png","ornament_source":"https://tiantong-1259630769.image.myqcloud.com/file/20200408/1586335506590951.svga","ornament_effective_day":"-1","ornament_sale_coin":"1","ornament_sale_number":"0","ornament_category":"mount","ornament_create_time":"1586335537","ornament_update_time":"1615975487","ornament_sort":"3","ornament_sale_flg":"Y","ornament_9patch":"","ornament_extra":"{\"left_top\":\"\",\"right_top\":\"\",\"left_bottom\":\"\",\"right_bottom\":\"\",\"left_bottom_2\":\"\",\"right_bottom_2\":\"\"}","ornament_buy_category":"coin","ornament_sale_score":"0","ornament_examine_market_id":"0"},{"ornament_id":"182","ornament_name":"测试光圈2","ornament_config_id":"0","ornament_activity_img":"","ornament_static_img":"https://tiantong-1259630769.image.myqcloud.com/image/20200519/1589861847605367.jpg","ornament_source":"https://tiantong-1259630769.image.myqcloud.com/file/20200519/1589856286297962.svga","ornament_effective_day":"-1","ornament_sale_coin":"1","ornament_sale_number":"0","ornament_category":"sound_wave","ornament_create_time":"1589856291","ornament_update_time":"1589861850","ornament_sort":"180","ornament_sale_flg":"Y","ornament_9patch":"","ornament_extra":"{\"left_top\":\"\",\"right_top\":\"\",\"left_bottom\":\"\",\"right_bottom\":\"\",\"left_bottom_2\":\"\",\"right_bottom_2\":\"\"}","ornament_buy_category":"coin","ornament_sale_score":"0","ornament_examine_market_id":"0"}]}}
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
         * list : [{"rank_index":"1","room_id":0,"user_id":"446","user_number":"66762672","user_nickname":"446","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/static/sex2.png","user_gender":"female","total_score":"1326252"},{"rank_index":"2","room_id":0,"user_id":"753","user_number":"66761548","user_nickname":"吐鲁番的老相","user_avatar":"https://thirdwx.qlogo.cn/mmopen/vi_32/micXy8gmrcvhxxh1PAuL4M5sicPNqKn7ib9aKleNdaiaBUBbBZQbicKTJQ9hrPLjTKPFrU7E4rw3PeOZoicJfA2KgenA/132","user_gender":"female","total_score":"897553"},{"rank_index":"3","room_id":0,"user_id":"413","user_number":"66760784","user_nickname":"413","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/20210602/1622602368711511.jpg","user_gender":"male","total_score":"699913"},{"rank_index":"4","room_id":0,"user_id":"819","user_number":"66760491","user_nickname":"汕尾的小左","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/20210527/1622097718142827.png","user_gender":"female","total_score":"528682"},{"rank_index":"5","room_id":0,"user_id":"429","user_number":"66666666","user_nickname":"别偷我头像","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/29/61356888c8.gif","user_gender":"male","total_score":"453806"},{"rank_index":"6","room_id":0,"user_id":"729","user_number":"66756304","user_nickname":"大理的阿范","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/05/17/1621223395608.png","user_gender":"female","total_score":"247644"},{"rank_index":"7","room_id":0,"user_id":"740","user_number":"66764918","user_nickname":"测试服霸","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/static/sex1.png","user_gender":"male","total_score":"234721"},{"rank_index":"8","room_id":0,"user_id":"772","user_number":"66758840","user_nickname":"济源的老韶","user_avatar":"https://thirdwx.qlogo.cn/mmopen/vi_32/DYAIOgq83erv46DSkSc4EtE1u5YB2fkibjOa5xhamyVODahCLDVQyVzMQHwkEYNqtlwfUiaZf2d82IMlDjicSibO8Q/132","user_gender":"male","total_score":"132472"},{"rank_index":"9","room_id":0,"user_id":"837","user_number":"66764954","user_nickname":"你好","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/20210527/1622097673132548.png","user_gender":"male","total_score":"85928"},{"rank_index":"10","room_id":0,"user_id":"403","user_number":"66753021","user_nickname":"403","user_avatar":"http://thirdwx.qlogo.cn/mmopen/vi_32/dbaxbv1dxDwibnXjxseGvcVc18ychkHAZ3RQwrcicVwENjMxuAKA01icw4jiaGWoAbiajFTQibII5CFKB08j5QBXFtqQ/132","user_gender":"male","total_score":"83599"},{"rank_index":"11","room_id":0,"user_id":"401","user_number":"66754370","user_nickname":"四零一","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/28/1619602875152.png","user_gender":"female","total_score":"36300"},{"rank_index":"12","room_id":0,"user_id":"884","user_number":"66750371","user_nickname":"孝感的阿乜","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/06/17/5d11efcb10.gif","user_gender":"female","total_score":"11250"},{"rank_index":"13","room_id":0,"user_id":"743","user_number":"66753988","user_nickname":"永州的老聂巴拉巴","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/06/01/1622513800122.png","user_gender":"female","total_score":"6300"},{"rank_index":"14","room_id":0,"user_id":"816","user_number":"66756295","user_nickname":"我是安卓哦","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/20210527/1622097718142827.png","user_gender":"female","total_score":"1001"},{"rank_index":"15","room_id":null,"user_id":"26","user_number":"66733024","user_nickname":"26","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/01/15/1610678225252.png","user_gender":"male","total_score":"720"},{"rank_index":"16","room_id":0,"user_id":"244","user_number":"66752257","user_nickname":"244","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2020/05/09/c6514d6bf5.jpg","user_gender":"female","total_score":"620"},{"rank_index":"17","room_id":0,"user_id":"437","user_number":"66754612","user_nickname":"437","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2020/11/16/1605519706295.png","user_gender":"male","total_score":"600"},{"rank_index":"18","room_id":0,"user_id":"520","user_number":"66755064","user_nickname":"哈尔滨的老伊","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/static/sex2.png","user_gender":"female","total_score":"500"},{"rank_index":"19","room_id":0,"user_id":"165","user_number":"66763807","user_nickname":"165","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/05/31/63b1c3acba.jpg","user_gender":"male","total_score":"400"},{"rank_index":"20","room_id":0,"user_id":"357","user_number":"66757659","user_nickname":"阿拉丁","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/29/1619677221212.png","user_gender":"male","total_score":"300"},{"rank_index":"21","room_id":0,"user_id":"866","user_number":"66762596","user_nickname":"新余的老辛","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/20210527/1622097718142827.png","user_gender":"female","total_score":"200"},{"rank_index":"22","room_id":0,"user_id":"930","user_number":"66754038","user_nickname":"乌兰察布的老纪","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/20210527/1622097718142827.png","user_gender":"female","total_score":"200"},{"rank_index":"23","room_id":0,"user_id":"898","user_number":"66759157","user_nickname":"塔城的小阎","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/06/25/10393ab817.gif","user_gender":"female","total_score":"100"}]
         * user : {"rank_index":"未上榜","room_id":0,"user_id":"432","user_number":"66766971","user_nickname":"432","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/23/1619149741205.png","user_gender":"female","total_score":0}
         * end_timestamp : 1624982400
         * reward : {"rank_1":[{"ornament_id":"2","ornament_name":"光影","ornament_config_id":"2","ornament_activity_img":"https://tiantong-1259630769.image.myqcloud.com/image/20191104/1572835508204514.png","ornament_static_img":"https://tiantong-1259630769.image.myqcloud.com/image/20191104/1572835508204514.png","ornament_source":"https://tiantong-1259630769.image.myqcloud.com/file/20191101/1572603727496808.png","ornament_effective_day":"7","ornament_sale_coin":"299","ornament_sale_number":"0","ornament_category":"avatar_frame","ornament_create_time":"1571828420","ornament_update_time":"1608017665","ornament_sort":"21","ornament_sale_flg":"Y","ornament_9patch":"","ornament_extra":"{\"left_top\":\"\",\"right_top\":\"\",\"left_bottom\":\"\",\"right_bottom\":\"\",\"left_bottom_2\":\"\",\"right_bottom_2\":\"\"}","ornament_buy_category":"activity","ornament_sale_score":"0","ornament_examine_market_id":"0"},{"ornament_id":"112","ornament_name":"才艺之星","ornament_config_id":"0","ornament_activity_img":"https://tiantong-1259630769.image.myqcloud.com/image/20210317/1615975486310747.png","ornament_static_img":"https://tiantong-1259630769.image.myqcloud.com/image/20210317/1615975480483879.png","ornament_source":"https://tiantong-1259630769.image.myqcloud.com/file/20200408/1586335506590951.svga","ornament_effective_day":"-1","ornament_sale_coin":"1","ornament_sale_number":"0","ornament_category":"mount","ornament_create_time":"1586335537","ornament_update_time":"1615975487","ornament_sort":"3","ornament_sale_flg":"Y","ornament_9patch":"","ornament_extra":"{\"left_top\":\"\",\"right_top\":\"\",\"left_bottom\":\"\",\"right_bottom\":\"\",\"left_bottom_2\":\"\",\"right_bottom_2\":\"\"}","ornament_buy_category":"coin","ornament_sale_score":"0","ornament_examine_market_id":"0"},{"ornament_id":"182","ornament_name":"测试光圈2","ornament_config_id":"0","ornament_activity_img":"","ornament_static_img":"https://tiantong-1259630769.image.myqcloud.com/image/20200519/1589861847605367.jpg","ornament_source":"https://tiantong-1259630769.image.myqcloud.com/file/20200519/1589856286297962.svga","ornament_effective_day":"-1","ornament_sale_coin":"1","ornament_sale_number":"0","ornament_category":"sound_wave","ornament_create_time":"1589856291","ornament_update_time":"1589861850","ornament_sort":"180","ornament_sale_flg":"Y","ornament_9patch":"","ornament_extra":"{\"left_top\":\"\",\"right_top\":\"\",\"left_bottom\":\"\",\"right_bottom\":\"\",\"left_bottom_2\":\"\",\"right_bottom_2\":\"\"}","ornament_buy_category":"coin","ornament_sale_score":"0","ornament_examine_market_id":"0"}],"rank_2":[{"ornament_id":"2","ornament_name":"光影","ornament_config_id":"2","ornament_activity_img":"https://tiantong-1259630769.image.myqcloud.com/image/20191104/1572835508204514.png","ornament_static_img":"https://tiantong-1259630769.image.myqcloud.com/image/20191104/1572835508204514.png","ornament_source":"https://tiantong-1259630769.image.myqcloud.com/file/20191101/1572603727496808.png","ornament_effective_day":"7","ornament_sale_coin":"299","ornament_sale_number":"0","ornament_category":"avatar_frame","ornament_create_time":"1571828420","ornament_update_time":"1608017665","ornament_sort":"21","ornament_sale_flg":"Y","ornament_9patch":"","ornament_extra":"{\"left_top\":\"\",\"right_top\":\"\",\"left_bottom\":\"\",\"right_bottom\":\"\",\"left_bottom_2\":\"\",\"right_bottom_2\":\"\"}","ornament_buy_category":"activity","ornament_sale_score":"0","ornament_examine_market_id":"0"},{"ornament_id":"112","ornament_name":"才艺之星","ornament_config_id":"0","ornament_activity_img":"https://tiantong-1259630769.image.myqcloud.com/image/20210317/1615975486310747.png","ornament_static_img":"https://tiantong-1259630769.image.myqcloud.com/image/20210317/1615975480483879.png","ornament_source":"https://tiantong-1259630769.image.myqcloud.com/file/20200408/1586335506590951.svga","ornament_effective_day":"-1","ornament_sale_coin":"1","ornament_sale_number":"0","ornament_category":"mount","ornament_create_time":"1586335537","ornament_update_time":"1615975487","ornament_sort":"3","ornament_sale_flg":"Y","ornament_9patch":"","ornament_extra":"{\"left_top\":\"\",\"right_top\":\"\",\"left_bottom\":\"\",\"right_bottom\":\"\",\"left_bottom_2\":\"\",\"right_bottom_2\":\"\"}","ornament_buy_category":"coin","ornament_sale_score":"0","ornament_examine_market_id":"0"},{"ornament_id":"182","ornament_name":"测试光圈2","ornament_config_id":"0","ornament_activity_img":"","ornament_static_img":"https://tiantong-1259630769.image.myqcloud.com/image/20200519/1589861847605367.jpg","ornament_source":"https://tiantong-1259630769.image.myqcloud.com/file/20200519/1589856286297962.svga","ornament_effective_day":"-1","ornament_sale_coin":"1","ornament_sale_number":"0","ornament_category":"sound_wave","ornament_create_time":"1589856291","ornament_update_time":"1589861850","ornament_sort":"180","ornament_sale_flg":"Y","ornament_9patch":"","ornament_extra":"{\"left_top\":\"\",\"right_top\":\"\",\"left_bottom\":\"\",\"right_bottom\":\"\",\"left_bottom_2\":\"\",\"right_bottom_2\":\"\"}","ornament_buy_category":"coin","ornament_sale_score":"0","ornament_examine_market_id":"0"}],"rank_3":[{"ornament_id":"2","ornament_name":"光影","ornament_config_id":"2","ornament_activity_img":"https://tiantong-1259630769.image.myqcloud.com/image/20191104/1572835508204514.png","ornament_static_img":"https://tiantong-1259630769.image.myqcloud.com/image/20191104/1572835508204514.png","ornament_source":"https://tiantong-1259630769.image.myqcloud.com/file/20191101/1572603727496808.png","ornament_effective_day":"7","ornament_sale_coin":"299","ornament_sale_number":"0","ornament_category":"avatar_frame","ornament_create_time":"1571828420","ornament_update_time":"1608017665","ornament_sort":"21","ornament_sale_flg":"Y","ornament_9patch":"","ornament_extra":"{\"left_top\":\"\",\"right_top\":\"\",\"left_bottom\":\"\",\"right_bottom\":\"\",\"left_bottom_2\":\"\",\"right_bottom_2\":\"\"}","ornament_buy_category":"activity","ornament_sale_score":"0","ornament_examine_market_id":"0"},{"ornament_id":"112","ornament_name":"才艺之星","ornament_config_id":"0","ornament_activity_img":"https://tiantong-1259630769.image.myqcloud.com/image/20210317/1615975486310747.png","ornament_static_img":"https://tiantong-1259630769.image.myqcloud.com/image/20210317/1615975480483879.png","ornament_source":"https://tiantong-1259630769.image.myqcloud.com/file/20200408/1586335506590951.svga","ornament_effective_day":"-1","ornament_sale_coin":"1","ornament_sale_number":"0","ornament_category":"mount","ornament_create_time":"1586335537","ornament_update_time":"1615975487","ornament_sort":"3","ornament_sale_flg":"Y","ornament_9patch":"","ornament_extra":"{\"left_top\":\"\",\"right_top\":\"\",\"left_bottom\":\"\",\"right_bottom\":\"\",\"left_bottom_2\":\"\",\"right_bottom_2\":\"\"}","ornament_buy_category":"coin","ornament_sale_score":"0","ornament_examine_market_id":"0"},{"ornament_id":"182","ornament_name":"测试光圈2","ornament_config_id":"0","ornament_activity_img":"","ornament_static_img":"https://tiantong-1259630769.image.myqcloud.com/image/20200519/1589861847605367.jpg","ornament_source":"https://tiantong-1259630769.image.myqcloud.com/file/20200519/1589856286297962.svga","ornament_effective_day":"-1","ornament_sale_coin":"1","ornament_sale_number":"0","ornament_category":"sound_wave","ornament_create_time":"1589856291","ornament_update_time":"1589861850","ornament_sort":"180","ornament_sale_flg":"Y","ornament_9patch":"","ornament_extra":"{\"left_top\":\"\",\"right_top\":\"\",\"left_bottom\":\"\",\"right_bottom\":\"\",\"left_bottom_2\":\"\",\"right_bottom_2\":\"\"}","ornament_buy_category":"coin","ornament_sale_score":"0","ornament_examine_market_id":"0"}]}
         */

        private UserBean user;
        private int end_timestamp;
        private List<ListBean> list;
        private String rule_url;

        public String getRule_url() {
            return rule_url;
        }

        public void setRule_url(String rule_url) {
            this.rule_url = rule_url;
        }

        public UserBean getUser() {
            return user;
        }

        public void setUser(UserBean user) {
            this.user = user;
        }

        public int getEnd_timestamp() {
            return end_timestamp;
        }

        public void setEnd_timestamp(int end_timestamp) {
            this.end_timestamp = end_timestamp;
        }

        public List<ListBean> getList() {
            if (list == null){
                list = new ArrayList<>();
            }
            return list;
        }

        public void setList(List<ListBean> list) {
            this.list = list;
        }

        public static class UserBean {
            /**
             * rank_index : 未上榜
             * room_id : 0
             * user_id : 432
             * user_number : 66766971
             * user_nickname : 432
             * user_avatar : https://tiantong-1259630769.image.myqcloud.com/image/2021/04/23/1619149741205.png
             * user_gender : female
             * total_score : 0
             */

            private String rank_index;
            private int room_id;
            private String user_id;
            private String user_number;
            private String user_nickname;
            private HnColorfulNicknameBean user_colorful_nickname;
            private String user_avatar;
            private String user_gender;
            private int total_score;

            public String getRank_index() {
                return rank_index;
            }

            public void setRank_index(String rank_index) {
                this.rank_index = rank_index;
            }

            public int getRoom_id() {
                return room_id;
            }

            public void setRoom_id(int room_id) {
                this.room_id = room_id;
            }

            public String getUser_id() {
                return user_id;
            }

            public void setUser_id(String user_id) {
                this.user_id = user_id;
            }

            public String getUser_number() {
                return user_number;
            }

            public void setUser_number(String user_number) {
                this.user_number = user_number;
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

            public String getUser_gender() {
                return user_gender;
            }

            public void setUser_gender(String user_gender) {
                this.user_gender = user_gender;
            }

            public int getTotal_score() {
                return total_score;
            }

            public void setTotal_score(int total_score) {
                this.total_score = total_score;
            }
        }

        public static class ListBean {
            /**
             * rank_index : 1
             * room_id : 0
             * user_id : 446
             * user_number : 66762672
             * user_nickname : 446
             * user_avatar : https://tiantong-1259630769.image.myqcloud.com/static/sex2.png
             * user_gender : female
             * total_score : 1326252
             */

            private String rank_index;
            private String room_id;
            private String user_id;
            private String user_number;
            private String user_nickname;
            private HnColorfulNicknameBean user_colorful_nickname;
            private String user_avatar;
            private String user_gender;
            private String total_score;

            public String getRank_index() {
                return rank_index;
            }

            public void setRank_index(String rank_index) {
                this.rank_index = rank_index;
            }

            public String getRoom_id() {
                return room_id;
            }

            public void setRoom_id(String room_id) {
                this.room_id = room_id;
            }

            public String getUser_id() {
                return user_id;
            }

            public void setUser_id(String user_id) {
                this.user_id = user_id;
            }

            public String getUser_number() {
                return user_number;
            }

            public void setUser_number(String user_number) {
                this.user_number = user_number;
            }

            public String getUser_nickname() {
                if (TextUtils.isEmpty(user_nickname)){
                    return "";
                }
                if (user_nickname.length() > 8){
                    user_nickname = user_nickname.substring(0,8) + "...";
                }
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

            public String getUser_gender() {
                return user_gender;
            }

            public void setUser_gender(String user_gender) {
                this.user_gender = user_gender;
            }

            public String getTotal_score() {
                return total_score;
            }

            public void setTotal_score(String total_score) {
                this.total_score = total_score;
            }
        }
    }
}
