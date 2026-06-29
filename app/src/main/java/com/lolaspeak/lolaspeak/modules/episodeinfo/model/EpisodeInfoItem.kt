package com.lolaspeak.lolaspeak.modules.episodeinfo.model

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.facebook.share.internal.ShareConstants
import com.lolaspeak.lolaspeak.R
import io.sentry.profilemeasurements.ProfileMeasurement
import kotlin.NoWhenBranchMatchedException
import kotlin.enums.EnumEntries
import kotlin.enums.EnumEntriesKt
data class EpisodeInfoItem(
    val percent: Integer,
    val tipsCount: Integer,
    val tipsWithProgress: Integer,
    val type: ButtonType
)
