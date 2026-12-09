package com.lolaspeak.lolaspeak.modules.settings.model

import com.lolaspeak.lolaspeak.services.localstorage.model.DailyNotificationTime

sealed class SettingsItem {
    abstract val type: ItemType

    enum class ItemType {
        AUTHORIZATION,
        BUTTON,
        NOTIFICATION,
        VERSION,
        TOGGLE_BUTTON;

        val intValue: Int
            get() = when (this) {
                AUTHORIZATION -> 0
                BUTTON -> 1
                NOTIFICATION -> 2
                VERSION -> 3
                TOGGLE_BUTTON -> 4
            }
    }

    enum class ButtonAction {
        WIDGET,
        FAMILY_PLAN,
        GIVE_A_GIFT,
        PURCHASED_GIFTS,
        GIFT_ACTIVATION,
        DIFFICULTY,
        LANGUAGE,
        TERMS,
        FAQ,
        JOURNEY_SETTINGS,
        ISSUE,
        INVITE,
        LEAVE_REVIEW,
        CANCEL_SUBSCRIPTION,
        DELETE_ACCOUNT
    }

    enum class ToggleButtonAction {
        FAMILY_PLAN
    }

    data class Version(
        val versionCode: Int,
        val versionName: String,
        val userID: String
    ) : SettingsItem() {
        override val type: ItemType = ItemType.VERSION
    }

    data class Authorization(
        val isAuthorized: Boolean,
        val email: String?
    ) : SettingsItem() {
        override val type: ItemType = ItemType.AUTHORIZATION
    }

    data class Button(
        val title: String,
        val action: ButtonAction,
        val gradient: Boolean = false
    ) : SettingsItem() {
        override val type: ItemType = ItemType.BUTTON
    }

    data class ToggleButton(
        val title: String,
        val action: ToggleButtonAction,
        val isChecked: Boolean
    ) : SettingsItem() {
        override val type: ItemType = ItemType.TOGGLE_BUTTON
    }

    data class PushNotification(
        val isEnabled: Boolean,
        val time: DailyNotificationTime
    ) : SettingsItem() {
        override val type: ItemType = ItemType.NOTIFICATION
    }
}
