package com.hn.library.livedatabus

/**
 * @Author: weijun
 * @Date: 2021/6/17 10:36
 * @Description:
 */
interface BusConstant {
    object Setting{
        const val SKILL_EAR_CONFIG_ERROR_FINISH_PAGE = "SKILL_EAR_CONFIG_ERROR_FINISH_PAGE"
        const val ROOM_BROADCAST_FINISH = "ROOM_BROADCAST_FINISH"//房间内全服广播结束时间前没有被顶掉，消失
        const val LIVE_ANCHOR_RANK_BG_HEIGHT = "LIVE_ANCHOR_RANK_BG_HEIGHT"//个播榜单背景图高度

        const val UPDATE_VOICE_SIGN = "UPDATE_VOICE_SIGN"//更新声音签名
        const val GUILD_EXIT = "GUILD_EXIT"//更新声音签名
        const val GUILD_REFRESH = "GUILD_REFRESH"//更新声音签名
        const val SKILL_CHECK = "SKILL_CHECK"//更新声音签名

        const val Treasure_Switch_Gift = "treasure_switch_gift"//更新声音签名
        const val Treasure_Switch_Mall = "treasure_switch_mall"//更新声音签名
        const val PRIVATE_SEND_REDPACKET= "private_send_redpacket"//更新声音签名
    }
}