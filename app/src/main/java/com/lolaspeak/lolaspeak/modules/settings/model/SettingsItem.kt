package com.lolaspeak.lolaspeak.modules.settings.model

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants
import com.google.common.net.HttpHeaders
import com.lolaspeak.lolaspeak.services.localstorage.model.DailyNotificationTime
import kotlin.NoWhenBranchMatchedException
import kotlin.enums.EnumEntries
import kotlin.enums.EnumEntriesKt
data class SettingsItem(
    val type: ItemType,
    val userID: String,
    val versionCode: Int,
    val versionName: String,
    val email: String,
    val isAuthorized: Boolean,
    val type: ItemType,
    val action: ButtonAction,
    val gradient: Boolean,
    val title: String,
    val type: ItemType,
    val action: ToggleButtonAction,
    val isChecked: Boolean,
    val title: String,
    val type: ItemType,
    val isEnabled: Boolean,
    val time: DailyNotificationTime,
    val type: ItemType
)
