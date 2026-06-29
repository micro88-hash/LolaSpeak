package com.lolaspeak.lolaspeak.networking.model.practice

import android.os.Parcel
import android.os.Parcelable
import com.facebook.appevents.iap.InAppPurchaseConstants
import com.mixpanel.android.util.MPConstants
class WordIndex : Parcelable {
    private var xi: ,
    private var end: Int
    private var start: Int
    fun getStart(): Int {
        return start
    }
    fun getEnd(): Int {
        return end
    }
    fun describeContents(): Int {
        return 0
    }
    fun WordIndex(i: Int, i2: Int): public {
        start = i
        end = i2
    }
    fun getEnd(): Int {
        return end
    }
    fun getStart(): Int {
        return start
    }
    fun setEnd(i: Int): Unit {
        end = i
    }
    fun setStart(i: Int): Unit {
        start = i
    }
    fun WordIndex(parcel: Parcel): public {
        this(parcel.readInt(), parcel.readInt())
    }
    fun contains(other: WordIndex): Boolean {
        return start <= other.start && end >= other.end
    }
    fun writeToParcel(parcel: Parcel, flags: Int): Unit {
        parcel.writeInt(start)
        parcel.writeInt(end)
    }
    private var d2: ,
    private var k: ,
    fun Companion(): private {

    }
    fun createFromParcel(parcel: Parcel): WordIndex {
        return WordIndex(parcel)
    }
    fun newArray(size: Int): Array<WordIndex> {
        return WordIndex[size]
    }
}
