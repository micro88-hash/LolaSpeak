package com.lolaspeak.lolaspeak.database.entity.assetjson

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * A JSON document the app used to ship as an asset file (schema v14): Lottie animations
 * ("playbutton.json", "Amplitude.json" ...) and the onboarding course data. Read through JsonAssets.
 */
@Entity(tableName = "asset_json")
data class AssetJsonRow(
    /** The former asset file name, e.g. "playbutton.json". */
    @PrimaryKey val name: String,
    val data: String,
)
