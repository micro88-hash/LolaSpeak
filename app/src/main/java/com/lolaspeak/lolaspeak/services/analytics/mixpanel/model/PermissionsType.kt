package com.lolaspeak.lolaspeak.services.analytics.mixpanel.model

import com.facebook.share.internal.ShareConstants
import kotlin.enums.EnumEntries
import kotlin.enums.EnumEntriesKt
enum class PermissionsType {
    MICROPHONE("MICROPHONE", 0),
    CAMERA("CAMERA", 1),
    MEDIA(ShareConstants.MEDIA, 2),
    NOTIFICATIONS("NOTIFICATIONS", 3)

}
