package com.lolaspeak.lolaspeak.modules.leaderboardresult.model

import android.os.Parcel
import android.os.Parcelable
import com.lolaspeak.lolaspeak.networking.model.leaderboard.LeaderboardResultUser as NetworkLeaderboardResultUser

data class LeaderboardResultUser(
    val avatar: String,
    val username: String
) : Parcelable {

    constructor(parcel: Parcel) : this(
        parcel.readString() ?: "",
        parcel.readString() ?: ""
    )

    constructor(model: NetworkLeaderboardResultUser) : this(
        model.avatar ?: "",
        model.username ?: ""
    )

    override fun writeToParcel(parcel: Parcel, flags: Int) {
        parcel.writeString(avatar)
        parcel.writeString(username)
    }

    override fun describeContents(): Int = 0

    companion object CREATOR : Parcelable.Creator<LeaderboardResultUser> {
        override fun createFromParcel(parcel: Parcel): LeaderboardResultUser {
            return LeaderboardResultUser(parcel)
        }

        override fun newArray(size: Int): Array<LeaderboardResultUser?> {
            return arrayOfNulls(size)
        }
    }
}
