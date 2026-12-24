package com.lolaspeak.lolaspeak.modules.journey.model

enum class JourneyItemState {
    COMPLETED,
    COMPLETED_LOCKED,
    CURRENT,
    LOCKED,
    FUTURE,
    UNDEFINED;

    companion object {
        private const val ITEM_STATE_COMPLETED = "COMPLETED"
        private const val ITEM_STATE_COMPLETED_LOCKED = "COMPLETED_LOCKED"
        private const val ITEM_STATE_CURRENT = "CURRENT"
        private const val ITEM_STATE_LOCKED = "LOCKED"
        private const val ITEM_STATE_FUTURE = "FUTURE"

        fun parse(itemState: String): JourneyItemState = when (itemState) {
            // the app is used as a subscribed one: no item is locked behind the paywall
            ITEM_STATE_COMPLETED -> COMPLETED
            ITEM_STATE_COMPLETED_LOCKED -> COMPLETED
            ITEM_STATE_CURRENT -> CURRENT
            ITEM_STATE_LOCKED -> CURRENT
            // the items after the current one open one after the other: each is passed once to open the next
            ITEM_STATE_FUTURE -> FUTURE
            else -> UNDEFINED
        }
    }
}
