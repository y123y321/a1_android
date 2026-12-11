package com.yuyin.live.ui.gift.biganim.scrawl
import android.os.Parcel
import android.os.Parcelable
import com.reslibrarytwo.event.HnGiftEvent

data class GraffitiPosition(
        val x: Float,
        val y: Float,
        val gift: HnGiftEvent?,
//        var bitmap: Bitmap?,
        var count: Int


) : Parcelable {
    constructor(source: Parcel) : this(
            source.readFloat(),
            source.readFloat(),
            source.readParcelable<HnGiftEvent>(HnGiftEvent::class.java.classLoader),
//            source.readParcelable<Bitmap>(Bitmap::class.java.classLoader),
            source.readInt()
    )

    override fun describeContents() = 0

    override fun writeToParcel(dest: Parcel, flags: Int) = with(dest) {
        writeFloat(x)
        writeFloat(y)
        writeParcelable(gift, 0)
//        writeParcelable(bitmap, 0)
        writeInt(count)
    }

    companion object {
        @JvmField
        val CREATOR: Parcelable.Creator<GraffitiPosition> = object : Parcelable.Creator<GraffitiPosition> {
            override fun createFromParcel(source: Parcel): GraffitiPosition = GraffitiPosition(source)
            override fun newArray(size: Int): Array<GraffitiPosition?> = arrayOfNulls(size)
        }
    }
}