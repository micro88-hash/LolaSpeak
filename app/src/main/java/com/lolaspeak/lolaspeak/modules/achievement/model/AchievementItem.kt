package com.lolaspeak.lolaspeak.modules.achievement.model

import android.os.Parcel
import android.os.Parcelable
import com.lolaspeak.lolaspeak.networking.model.achievements.AchievementsProgressDataItem
import kotlin.math.min

data class AchievementItem(
    val kind: AchievementKind = AchievementKind.LOSCAR_AWARDS,
    val state: AchievementState = AchievementState.LOCKED,
    var image: String = "",
    var bigImage: String = "",
    var shareImage: String = "",
    var currentAmount: Int = 0,
    var completedAmount: Int = 0,
    var inProgressAmount: Int = 0,
    val totalAmount: Int = 0,
    val level: Int = 0,
    val courseId: Int = -1,
    var isSeeMoreItem: Boolean = false
) : Parcelable {

    constructor(model: AchievementsProgressDataItem) : this(
        kind = AchievementKind.fromDbName(model.type),
        image = model.image ?: "",
        bigImage = model.image ?: "",
        shareImage = model.shareImage ?: "",
        currentAmount = model.progress,
        totalAmount = model.amount,
        level = model.level
    )

    constructor(parcel: Parcel) : this(
        kind = AchievementKind.valueOf(parcel.readString() ?: ""),
        state = AchievementState.valueOf(parcel.readString() ?: ""),
        image = parcel.readString() ?: "",
        bigImage = parcel.readString() ?: "",
        shareImage = parcel.readString() ?: "",
        currentAmount = parcel.readInt(),
        completedAmount = parcel.readInt(),
        inProgressAmount = parcel.readInt(),
        totalAmount = parcel.readInt(),
        level = parcel.readInt(),
        courseId = parcel.readInt(),
        isSeeMoreItem = parcel.readByte() != 0.toByte()
    )

    val progress: Float
        get() = currentAmount.toFloat() / totalAmount

    val completedFraction: Float
        get() = min(completedAmount.toFloat() / totalAmount, 1.0f)

    val inProgressFraction: Float
        get() = min(inProgressAmount.toFloat() / totalAmount, 1.0f)

    override fun writeToParcel(parcel: Parcel, flags: Int) {
        parcel.writeString(kind.toString())
        parcel.writeString(state.toString())
        parcel.writeString(image)
        parcel.writeString(bigImage)
        parcel.writeString(shareImage)
        parcel.writeInt(currentAmount)
        parcel.writeInt(completedAmount)
        parcel.writeInt(inProgressAmount)
        parcel.writeInt(totalAmount)
        parcel.writeInt(level)
        parcel.writeInt(courseId)
        parcel.writeByte(if (isSeeMoreItem) 1 else 0)
    }

    override fun describeContents(): Int = 0

    companion object CREATOR : Parcelable.Creator<AchievementItem> {
        override fun createFromParcel(parcel: Parcel): AchievementItem {
            return AchievementItem(parcel)
        }

        override fun newArray(size: Int): Array<AchievementItem?> {
            return arrayOfNulls(size)
        }
    }
}
