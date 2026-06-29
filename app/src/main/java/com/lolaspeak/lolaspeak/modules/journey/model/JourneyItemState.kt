package com.lolaspeak.lolaspeak.modules.journey.model

import kotlin.enums.EnumEntries
import kotlin.enums.EnumEntriesKt
enum class JourneyItemState {
    COMPLETED(ITEM_STATE_COMPLETED, 0),
    COMPLETED_LOCKED(ITEM_STATE_COMPLETED_LOCKED, 1),
    CURRENT(ITEM_STATE_CURRENT, 2),
    LOCKED(ITEM_STATE_LOCKED, 3),
    FUTURE(ITEM_STATE_FUTURE, 4),
    UNDEFINED("UNDEFINED", 5)

}
