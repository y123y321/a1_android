package com.yuyin.live.room.game

import android.os.Bundle
import android.view.Gravity
import android.view.View
import android.widget.TextView
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.hn.library.dialog.TxBaseDialogBuilder
import com.hn.library.dialog.TxBaseDialogFragment
import com.yuyin.live.R
import com.yuyin.live.room.game.alchemical.adapter.HnRoomGameEnterAdapter
import com.yuyin.live.room.game.alchemical.model.HnRoomGameEnterModel

/**
 * @Author: weijun
 * @Date: 2021/8/9 17:15
 * @Description:
 */
class HnRoomGameEnterDialog() : TxBaseDialogFragment() {

    private val eggOpen by lazy { arguments?.getBoolean(PARAM_IS_EGG_OPEN, true) ?: true }
    private val turntableOpen by lazy {
        arguments?.getBoolean(PARAM_IS_TURNTABLE_OPEN, true) ?: true
    }
    private val miningOpen by lazy { arguments?.getBoolean(PARAM_IS_MINING_OPEN, true) ?: true }
    private val forestUrl by lazy { arguments?.getBoolean(PARAM_FOREST_URL,turntableOpen)?:true }
    private val mijingOpen by lazy { arguments?.getBoolean(PARAM_IS_MIJING_OPEN, true) ?: true }
    private val spaceTravelOpen by lazy { arguments?.getBoolean(PARAM_IS_SPACE_TRAVEL_OPEN,true)?:true }
    private val mRoomId by lazy { arguments?.getString(PARAM_ROOM_ID, "") ?: "" }
    private val lassoGameOpen by lazy { arguments?.getBoolean(PARAM_LASSO_GAME_OPEN, true) ?: true }

    private val mAdapter by lazy {
        HnRoomGameEnterAdapter().apply {
            setOnItemClickListener { adapter, view, position ->
                takeIf { position >= 0 && position < adapter.data.size }?.apply {
                    (adapter.data[position] as HnRoomGameEnterModel?)?.apply model@{
                        dismissAllowingStateLoss()
                        when (this@model.pos) {
                            0 -> mCallBack?.callBack(EVENT_NUGGET, "", "") //迷金之旅
                            1 -> mCallBack?.callBack(EVENT_EGG, "", "")//金蛋
                            2 -> mCallBack?.callBack(EVENT_TURNABLE, "", "") //转盘
                            3 -> mCallBack?.callBack(EVENT_ALCHEMICAL, "", "")//炼金实验室
                            4 -> mCallBack?.callBack(EVENT_LASSO_GAME, "", "")//捕牛
                            5 -> mCallBack?.callBack(EVENT_MIJING, "", "")//秘境航海
                            6 -> mCallBack?.callBack(EVENT_SPACE_TRAVEL, "", "")//星空环游
                            7 -> mCallBack?.callBack(EVENT_FOREST, "", "")//森林茶会
                        }
                    }
                }
            }
            addData(ArrayList<HnRoomGameEnterModel>().apply {
                if (miningOpen) {
                    add(HnRoomGameEnterModel(0, "许愿瓶", R.drawable.icon_nugget_type))
                }
                if (eggOpen) {
                    add(HnRoomGameEnterModel(1, "金蛋", R.drawable.icon_room_enter_2))
                }
                if (turntableOpen) {
                    add(HnRoomGameEnterModel(2, "幸运转盘", R.drawable.icon_room_enter_3))
                }
//                add(HnRoomGameEnterModel(3,"炼金实验室",R.drawable.icon_room_enter_4))
                if (lassoGameOpen) {
                    add(HnRoomGameEnterModel(4, "荒漠捕牛", R.drawable.icon_lasso_game))
                }
                if (mijingOpen) {
                    add(HnRoomGameEnterModel(5, "秘境航海", R.drawable.icon_room_enter_6))
                }
                if (spaceTravelOpen){
                    add(HnRoomGameEnterModel(6, "星空环游", R.drawable.icon_room_enter_7))
                }
                if (forestUrl ) {
                    add(HnRoomGameEnterModel(7, "森林茶会", R.drawable.icon_room_enter_5))
                }

            })
        }
    }

    override fun getContentView(): Int {
        return R.layout.dialog_room_game_enter
    }

    override fun getDialogBuilder(): TxBaseDialogBuilder {
        return TxBaseDialogBuilder().setStyleId(R.style.PXBottomDialog).setGravity(Gravity.BOTTOM).setHeight(PARAMS_WrapContent).setWidth(PARAMS_MatchParent)
    }

    override fun initView(view: View?) {
        view?.apply {
            if (!eggOpen && !turntableOpen && !miningOpen && !forestUrl) {
                findViewById<TextView>(R.id.mTvEmpty).visibility = View.VISIBLE
                findViewById<RecyclerView>(R.id.rvGameList).visibility = View.GONE
            } else {
                findViewById<TextView>(R.id.mTvEmpty).visibility = View.GONE
                findViewById<RecyclerView>(R.id.rvGameList).visibility = View.VISIBLE
            }
            findViewById<RecyclerView>(R.id.rvGameList).apply {
                layoutManager = GridLayoutManager(activity, 4)
                adapter = mAdapter
            }

        }
    }

    override fun initData() {

    }

    companion object {

        //点击事件类型
        const val EVENT_EGG = "EVENT_EGG"
        const val EVENT_ALCHEMICAL = "EVENT_ALCHEMICAL"
        const val EVENT_NUGGET = "EVENT_NUGGET"
        const val EVENT_TURNABLE = "EVENT_TURNABLE"
        const val EVENT_FOREST = "EVENT_FOREST"
        const val EVENT_MIJING = "EVENT_MIJING"
        const val EVENT_LASSO_GAME = "EVENT_LASSO_GAME"
        const val EVENT_SPACE_TRAVEL = "EVENT_SPACE_TRAVEL"


        //传参
        const val PARAM_ROOM_ID = "PARAM_ROOM_ID"
        const val PARAM_IS_EGG_OPEN = "PARAM_IS_EGG_OPEN"//金蛋是否开启
        const val PARAM_IS_TURNTABLE_OPEN = "PARAM_IS_TURNTABLE_OPEN"//
        const val PARAM_IS_MINING_OPEN = "PARAM_IS_MINING_OPEN"//
        const val PARAM_LASSO_GAME_OPEN = "PARAM_LASSO_GAME_OPEN"
        const val PARAM_IS_SPACE_TRAVEL_OPEN = "PARAM_IS_SPACE_TRAVEL_OPEN"

        /**
         * 森林茶会地址，null表示不开启
         */
        const val PARAM_FOREST_URL = "PARAM_FOREST_URL"

        const val PARAM_IS_MIJING_OPEN = "PARAM_IS_MIJING_OPEN"

        fun getInstance(roomId: String, egg_open: Boolean, turntable_open: Boolean, mining_open: Boolean, forestUrl: Boolean, mijingOpen: Boolean, spaceTravel: Boolean,lasso_game_switch_open: Boolean): HnRoomGameEnterDialog = HnRoomGameEnterDialog().apply {
            arguments = Bundle().apply {
                putString(PARAM_ROOM_ID, roomId)
                putBoolean(PARAM_IS_EGG_OPEN, egg_open)
                putBoolean(PARAM_IS_TURNTABLE_OPEN, turntable_open)
                putBoolean(PARAM_IS_MINING_OPEN, mining_open)
                putBoolean(PARAM_FOREST_URL, forestUrl)
                putBoolean(PARAM_IS_MIJING_OPEN, mijingOpen)
                putBoolean(PARAM_IS_SPACE_TRAVEL_OPEN, spaceTravel)
                putBoolean(PARAM_LASSO_GAME_OPEN, lasso_game_switch_open)

            }
        }
    }


}