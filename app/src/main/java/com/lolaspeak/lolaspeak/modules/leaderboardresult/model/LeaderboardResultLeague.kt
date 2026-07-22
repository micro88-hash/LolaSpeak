package com.lolaspeak.lolaspeak.modules.leaderboardresult.model

import android.os.Parcel
import android.os.Parcelable
import com.lolaspeak.lolaspeak.networking.model.leaderboard.LeaderboardLeague

data class LeaderboardResultLeague(
    val name: String,
    val image: String
) : Parcelable {

    constructor(parcel: Parcel) : this(
        parcel.readString() ?: "",
        parcel.readString() ?: ""
    )

    constructor(model: LeaderboardLeague) : this(
        model.name,
        model.image ?: ""
    )

    override fun writeToParcel(parcel: Parcel, flags: Int) {
        parcel.writeString(name)
        parcel.writeString(image)
    }

    override fun describeContents(): Int = 0

    companion object CREATOR : Parcelable.Creator<LeaderboardResultLeague> {
        override fun createFromParcel(parcel: Parcel): LeaderboardResultLeague {
            return LeaderboardResultLeague(parcel)
        }

        override fun newArray(size: Int): Array<LeaderboardResultLeague?> {
            return arrayOfNulls(size)
        }
    }
}
