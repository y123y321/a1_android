package com.yuyin.live.room.fragment.micseat

import android.content.Context
import android.graphics.Color
import android.os.CountDownTimer
import android.util.AttributeSet
import android.view.Gravity
import android.view.View
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.core.content.ContextCompat
import com.coorchice.library.SuperTextView
import com.hn.library.config.HnConstants
import com.hn.library.control.HnUserControl
import com.hn.library.fresco.FrescoImageView
import com.hn.library.fresco.setControllerNull
import com.hn.library.fresco.setControllerDefRes
import com.hn.library.fresco.setControllerRoomHead
import com.hn.library.utils.HnPrefUtils
import com.hn.library.utils.HnColorfulNicknameUtil
import com.hn.library.utils.HnUtils
import com.hn.library.view.HnHeadWearContainerView
import com.opensource.svgaplayer.SVGAImageView
import com.yuyin.live.R
import com.yuyin.live.room.adapter.seat.HnRoomMicSeatNormalAdapter
import com.yuyin.live.room.entity.HnMicSeatVacancy
import com.yuyin.live.utils.CommonUtil
import pl.droidsonroids.gif.GifImageView

class SeatView @JvmOverloads constructor(
    context: Context, attrs: AttributeSet? = null
) : LinearLayout(context, attrs) {
    private val mRlHead: View
    private val mSVGASpeak: SVGAImageView
    private val mTvHeart: TextView
    private val mTvMicNum: SuperTextView
    private val mTvMicName: TextView
    private val mIvHead: FrescoImageView;
    private val mTvTimeCount: TextView
    private val mIvHeadWear: HnHeadWearContainerView
    private val mIvMicEmoji: GifImageView
    private val mIvMagical: FrescoImageView
    private val mIvCloseMic: ImageView
    private val bidingValue: TextView
    private val totalValue: TextView
    private val mLlName: View
    private val bidingIcon: View

    private var mCountDownTimer: CountDownTimer? = null

    init {
        orientation = VERTICAL
        gravity = Gravity.CENTER_HORIZONTAL
        inflate(context, R.layout.adapter_room_mic_seat_biding, this)
        mRlHead = findViewById(R.id.mRlHead)
        mSVGASpeak = findViewById(R.id.mSVGASpeak)
        mTvHeart = findViewById(R.id.mTvHeart)
        mTvMicNum = findViewById(R.id.mTvMicNum)
        mTvMicName = findViewById(R.id.mTvMicName)
        mIvHead = findViewById(R.id.mIvHead)
        mTvTimeCount = findViewById(R.id.mTvTimeCount)
        mIvHeadWear = findViewById(R.id.mIvHeadWear)
        mIvMicEmoji = findViewById(R.id.mIvMicEmoji)
        mIvMagical = findViewById(R.id.mIvMagical)
        mIvCloseMic = findViewById(R.id.mIvCloseMic)
        bidingValue = findViewById(R.id.bidingValue)
        totalValue = findViewById(R.id.totalValue)
        mLlName = findViewById(R.id.mLlName)
        bidingIcon = findViewById(R.id.bidingIcon)
    }

    /**
     * @param position 麦序，0开始（+1后显示）
     * @param showHeart 房间开关是否显示亲密值
     * @param heartValue 拍卖值，不为空就显示
     */
    fun setData(
        data: HnMicSeatVacancy,
        position: Int,
        showHeart: Boolean,
        heartValue: String?,
        adapter: HnRoomMicSeatNormalAdapter
    ) {
        data.initAnimator(context, mSVGASpeak)
        if (showHeart) {
            mTvHeart.visibility = View.VISIBLE
            mTvHeart.text = HnUtils.setRoomMicHeart(data.seat?.room_seat_heart_value)
        } else {
            mTvHeart.visibility = View.GONE
        }
        if (heartValue.isNullOrEmpty()) {
            bidingValue.visibility = View.GONE
        } else {
            bidingValue.text = heartValue
            bidingValue.visibility = View.VISIBLE
        }

        mTvMicNum.text = "${position + 1}"
        mIvMicEmoji.tag = position
        mIvMagical.setTag(R.id.tag_room_magical, position)

        val id = data.seat?.user_id
        if (id.isNullOrEmpty() || id == "0") {
            if (data.seat?.room_seat_open_flg == "Y") {
                mIvHead.setControllerDefRes(R.drawable.icon_room_mic_user_biding)
            } else {
                mIvHead.setControllerDefRes(R.drawable.icon_room_no_open_mic)
            }
            data.seat?.let {
                it.emojiEmojiIds?.clear()
                it.magicalUrls?.clear()
            }

            mTvMicNum.visibility = View.VISIBLE
            mTvMicNum.setSolid(Color.rgb(0x57, 0x29, 0x00))
            mTvMicName.text = "虚位以待"
            mTvMicName.setTextColor(Color.rgb(0x57, 0x29, 0x00))
            mSVGASpeak.visibility = View.GONE
            mSVGASpeak.stopAnimation(true)
            mSVGASpeak.clearAnimation()

            mIvCloseMic.visibility = View.GONE
            mIvMicEmoji.visibility = View.GONE
            mIvMagical.visibility = View.GONE
            mIvHeadWear.visibility = View.GONE

            mSVGASpeak.clear()
            mIvHeadWear.unbind()
        } else {
            mIvHead.setControllerRoomHead(data.seat?.user_avatar)

            mTvMicNum.visibility = View.VISIBLE
            if (data.seat?.user_gender == HnConstants.BOY) {
                mTvMicNum.setSolid(ContextCompat.getColor(context, R.color.room_boy_color))
            } else {
                mTvMicNum.setSolid(ContextCompat.getColor(context, R.color.room_girl_color))
            }

            mTvMicName.setTextColor(Color.rgb(0x57, 0x29, 0x00))
            mTvMicName.text = HnColorfulNicknameUtil.buildNickname(
                data.seat?.user_nickname,
                data.userColorfulNickname
            )
            if (data.seat?.user_frame_source?.isNotEmpty() == true || data.seat?.user_avatar_frame_svga?.isNotEmpty() == true) {
                mIvHeadWear.visibility = View.VISIBLE
                mIvHeadWear.loadUrl(
                    data.seat?.user_frame_source,
                    CommonUtil.getCompleteUserAvatarFrameSvga(data.seat?.user_avatar_frame_svga)
                )
            } else {
                mIvHeadWear.visibility = View.GONE
                mIvHeadWear.unbind()
            }

            mSVGASpeak.visibility = View.GONE
            adapter.setSvgaSpeakHalo(mSVGASpeak, data.seat?.user_sound_wave_source, true)
            if (data.seatState == "Y") {
                val micOpen =
                    HnPrefUtils.getBoolean(HnConstants.Setting.ROOM_SAVE_NOW_MIC_OPEN, false)
                if (!micOpen && HnUserControl.getInstance().isMe(data.seat?.user_id)) {
                    mIvCloseMic.visibility = View.VISIBLE
                } else {
                    mIvCloseMic.visibility = View.GONE
                }
            } else {
                mIvCloseMic.visibility = View.GONE
            }

            if (data.seat?.emojiEmojiIds.isNullOrEmpty() || mIvMicEmoji.visibility == View.VISIBLE) {
                mIvMicEmoji.visibility = View.GONE
            } else {
                adapter.loadMicSeatEmoji(mIvMicEmoji, position)
            }

            if (data.seat?.magicalUrls.isNullOrEmpty() || mIvMagical.visibility == View.VISIBLE) {
                mIvMagical.visibility = View.GONE
            } else {
                adapter.showMagicalGif(mIvMagical, position)
            }
        }

        if (position == 6) {
            //拍卖位
            bidingIcon.visibility = View.VISIBLE
            mTvMicName.setTextColor(Color.WHITE)
            mTvMicNum.visibility = View.GONE
            mLlName.setBackgroundResource(0)
        } else {
            bidingIcon.visibility = View.GONE
            mLlName.setBackgroundResource(R.drawable.room_biding_seat_name_bg)
        }

        mCountDownTimer?.cancel()
        mCountDownTimer = null
        val duration = data.seat?.room_seat_count_down_duration
        if (duration != null && duration > 0) {
            mTvTimeCount.visibility = View.VISIBLE
            mCountDownTimer = object : CountDownTimer(duration * 1000L, 1000) {
                override fun onTick(millisUntilFinished: Long) {
                    val d = data.seat?.room_seat_count_down_duration
                    if (d != null && d > 0) {
                        val s = (millisUntilFinished / 1000).toInt()
                        data.seat?.room_seat_count_down_duration = s
                        mTvTimeCount.text = "${s}s"
                    } else {
                        adapter.cancelTimer(mTvTimeCount.hashCode())
                        data.seat.room_seat_count_down_duration = 0
                        mTvTimeCount.visibility = View.GONE
                    }
                }

                override fun onFinish() {
                    data.seat.room_seat_count_down_duration = 0
                    mTvTimeCount.visibility = View.GONE
                }
            }.start()

            adapter.mCountDownMap.put(mTvTimeCount.hashCode(), mCountDownTimer)
        } else {
            data.seat.room_seat_count_down_duration = 0
            mTvTimeCount.visibility = View.GONE
        }
    }

    fun setTotal(total: String?) {
        if (total.isNullOrEmpty()) {
            totalValue.visibility = View.GONE
        } else {
            totalValue.text = total
            totalValue.visibility = View.VISIBLE
        }
    }

    fun setHeadClickListener(listener: OnClickListener) {
        mRlHead.setOnClickListener(listener)
    }

    fun getHeadLocation(): IntArray {
        val location = IntArray(2)
        mIvHead.getLocationOnScreen(location)
        return location
    }

    fun getHeadView() = mRlHead
}
