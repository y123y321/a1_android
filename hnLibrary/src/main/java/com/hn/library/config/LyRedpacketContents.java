package com.hn.library.config;

public class LyRedpacketContents {
//"expires(过期),over(抢完),normal(正常),return(退回)"
    public static final String Open_Can="openCan";//可以领取
    public static final String Open_Have="normal";//已领取
    public static final String Open_NotCan="notHaveAuth";//不可领取
    public static final String Open_Expires="expires";//已过期
    public static final String Open_Sack="over";//已抢光
    public static final String Open_Return="return";//退回
    public static final String Open_RepeatGet="repeatGet";//重复领取


    public static final String Redpacket_Type_All="all";
    public static final String Redpacket_Type_Seat="seat";
    public static final String Redpacket_Type_Room="room";



    public static final int Redpacket_All_Time=180;
}
