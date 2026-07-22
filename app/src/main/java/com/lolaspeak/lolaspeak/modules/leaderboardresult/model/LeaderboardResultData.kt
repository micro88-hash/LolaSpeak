package com.lolaspeak.lolaspeak.modules.leaderboardresult.model

import android.os.Parcel
import android.os.Parcelable
import com.lolaspeak.lolaspeak.modules.leaderboard.model.LeaderboardZone
import com.lolaspeak.lolaspeak.networking.model.leaderboard.LeaderboardResultData as NetworkLeaderboardResultData

data class LeaderboardResultData(
    val newLeague: LeaderboardResultLeague,
    val upperLeague: LeaderboardResultLeague?,
    val lowerLeague: LeaderboardResultLeague?,
    val user: LeaderboardResultUser,
    val position: Int,
    val zone: LeaderboardZone
) : Parcelable {

    constructor(parcel: Parcel) : this(
        newLeague = requireNotNull(
            parcel.readParcelable(LeaderboardResultLeague::class.java.classLoader)
        ),
        upperLeague = parcel.readParcelable(LeaderboardResultLeague::class.java.classLoader),
        lowerLeague = parcel.readParcelable(LeaderboardResultLeague::class.java.classLoader),
        user = requireNotNull(
            parcel.readParcelable(LeaderboardResultUser::class.java.classLoader)
        ),
        position = parcel.readInt(),
        zone = LeaderboardZone.valueOf(parcel.readString() ?: "")
    )

    constructor(model: NetworkLeaderboardResultData) : this(
        newLeague = LeaderboardResultLeague(model.newLeague),
        upperLeague = model.upperLeague?.let { LeaderboardResultLeague(it) },
        lowerLeague = model.lowerLeague?.let { LeaderboardResultLeague(it) },
        user = LeaderboardResultUser(model.user),
        position = model.position,
        zone = LeaderboardZone.parse(model.zone)
    )

    override fun writeToParcel(parcel: Parcel, flags: Int) {
        parcel.writeParcelable(newLeague, flags)
        parcel.writeParcelable(upperLeague, flags)
        parcel.writeParcelable(lowerLeague, flags)
        parcel.writeParcelable(user, flags)
        parcel.writeInt(position)
        parcel.writeString(zone.toString())
    }

    override fun describeContents(): Int = 0

    companion object CREATOR : Parcelable.Creator<LeaderboardResultData> {
        override fun createFromParcel(parcel: Parcel): LeaderboardResultData {
            return LeaderboardResultData(parcel)
        }

        override fun newArray(size: Int): Array<LeaderboardResultData?> {
            return arrayOfNulls(size)
        }
    }
}
