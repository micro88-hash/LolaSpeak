package com.lolaspeak.lolaspeak.modules.settings.presenter

import android.app.Activity
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.EnglishLevel
import com.lolaspeak.lolaspeak.modules.languages.model.LanguagesScreenType
import com.lolaspeak.lolaspeak.modules.settings.activity.SettingsActivityInput
import com.lolaspeak.lolaspeak.modules.settings.model.SettingsItem
import com.lolaspeak.lolaspeak.modules.settings.model.SettingsMenuType
import com.lolaspeak.lolaspeak.services.localstorage.model.DailyNotificationTime
import java.lang.ref.WeakReference

class SettingsPresenter(
    private val activity: WeakReference<SettingsActivityInput>
) : SettingsPresenterInput {

    override fun presentRecordingSwitch(enabled: Boolean) {
        activity.get()?.displayRecordingSwitch(enabled)
    }

    override fun presentButtonLoader(loading: Boolean) {
        activity.get()?.displayButtonLoader(loading)
    }

    override fun presentSuccessEmailSent(email: String) {
        activity.get()?.displaySuccessEmailSent(email)
    }

    override fun presentAuthorizedUser(userEmail: String) {
        activity.get()?.displayAuthorizedUser(userEmail)
    }

    override fun presentLoaderState(showLoader: Boolean) {
        activity.get()?.displayLoaderState(showLoader)
    }

    override fun presentMainActivity(fromLogout: Boolean) {
        activity.get()?.displayMainActivity(fromLogout)
    }

    override fun presentEnglishLevelActivity(currentEnglishLevel: EnglishLevel) {
        activity.get()?.displayEnglishLevelActivity(currentEnglishLevel)
    }

    override fun presentLanguagesScreen(screenType: LanguagesScreenType) {
        activity.get()?.displayLanguagesScreen(screenType)
    }

    override fun presentChangeLanguageScreen() {
        activity.get()?.displayChangeLanguageScreen()
    }

    override fun presentJourneySettingsActivity() {
        activity.get()?.displayJourneySettingsActivity()
    }

    override fun presentMenu(
        menuType: SettingsMenuType,
        isAuthorized: Boolean,
        email: String?,
        notificationIsEnabled: Boolean,
        dailyNotificationTime: DailyNotificationTime,
        versionName: String,
        versionCode: Int,
        userID: String,
        isSubscribed: Boolean,
        hasGiftPurchases: Boolean,
        newJourneyFlow: Boolean,
        hasFamilyPlan: Boolean
    ) {
        val hostActivity = activity.get() as? Activity ?: return
        val resources = hostActivity.resources ?: return

        val items = ArrayList<SettingsItem>()
        items.add(SettingsItem.Authorization(isAuthorized, email))

        if (menuType == SettingsMenuType.LOLA_SPEAK && hasFamilyPlan) {
            if (isSubscribed) {
                items.add(
                    SettingsItem.Button(
                        resources.getString(R.string.settings_family_members_entrance_button),
                        SettingsItem.ButtonAction.FAMILY_PLAN,
                        true
                    )
                )
            } else {
                items.add(
                    SettingsItem.ToggleButton(
                        resources.getString(R.string.settings_family_members_main_header),
                        SettingsItem.ToggleButtonAction.FAMILY_PLAN,
                        false
                    )
                )
            }
        }

        items.add(SettingsItem.PushNotification(notificationIsEnabled, dailyNotificationTime))

        if (menuType == SettingsMenuType.LOLA_SPEAK) {
            if (isSubscribed) {
                items.add(
                    SettingsItem.Button(
                        resources.getString(R.string.screen_settings_give_a_gift),
                        SettingsItem.ButtonAction.GIVE_A_GIFT,
                        true
                    )
                )
            } else {
                items.add(
                    SettingsItem.Button(
                        resources.getString(R.string.screen_settings_gift_activation),
                        SettingsItem.ButtonAction.GIFT_ACTIVATION
                    )
                )
            }

            if (hasGiftPurchases) {
                items.add(
                    SettingsItem.Button(
                        resources.getString(R.string.screen_settings_purchased_gifts),
                        SettingsItem.ButtonAction.PURCHASED_GIFTS
                    )
                )
            }

            items.add(
                SettingsItem.Button(
                    resources.getString(R.string.screen_settings_change_difficulty),
                    SettingsItem.ButtonAction.DIFFICULTY
                )
            )
        }

        items.add(
            SettingsItem.Button(
                resources.getString(R.string.screen_settings_change_language_title),
                SettingsItem.ButtonAction.LANGUAGE
            )
        )

        if (menuType == SettingsMenuType.LOLA_SPEAK) {
            if (newJourneyFlow) {
                items.add(
                    SettingsItem.Button(
                        resources.getString(R.string.screen_settings_journey_settings),
                        SettingsItem.ButtonAction.JOURNEY_SETTINGS
                    )
                )
            }

            items.add(
                SettingsItem.Button(
                    resources.getString(R.string.screen_settings_add_widget),
                    SettingsItem.ButtonAction.WIDGET
                )
            )

            items.add(
                SettingsItem.Button(
                    resources.getString(R.string.screen_faq_title),
                    SettingsItem.ButtonAction.FAQ
                )
            )
        }

        items.add(
            SettingsItem.Button(
                resources.getString(R.string.screen_practice_my_records_settings_help),
                SettingsItem.ButtonAction.ISSUE
            )
        )

        items.add(
            SettingsItem.Button(
                resources.getString(R.string.screen_practice_my_records_settings_invite),
                SettingsItem.ButtonAction.INVITE
            )
        )

        items.add(
            SettingsItem.Button(
                resources.getString(R.string.screen_settings_leave_review),
                SettingsItem.ButtonAction.LEAVE_REVIEW
            )
        )

        items.add(
            SettingsItem.Button(
                resources.getString(R.string.screen_settings_terms),
                SettingsItem.ButtonAction.TERMS
            )
        )

        if (menuType == SettingsMenuType.LOLA_SPEAK) {
            if (isSubscribed) {
                items.add(
                    SettingsItem.Button(
                        resources.getString(R.string.screen_settings_cancel_subscription),
                        SettingsItem.ButtonAction.CANCEL_SUBSCRIPTION
                    )
                )
            }

            if (isAuthorized) {
                items.add(
                    SettingsItem.Button(
                        resources.getString(R.string.screen_setting_delete_account),
                        SettingsItem.ButtonAction.DELETE_ACCOUNT
                    )
                )
            }
        }

        items.add(SettingsItem.Version(versionCode, versionName, userID))
        activity.get()?.displayMenu(items)
    }

    override fun requestNotification() {
        activity.get()?.requestNotification()
    }

    override fun disableNotification() {
        activity.get()?.disableNotification()
    }

    override fun presentSharePopup() {
        activity.get()?.displaySharePopup()
    }

    override fun close() {
        activity.get()?.close()
    }

    override fun presentIssueReportModal() {
        activity.get()?.displayIssueReportModal()
    }

    override fun presentCancelSubscription() {
        activity.get()?.displayCancelSubscription()
    }

    override fun presentFaqList() {
        activity.get()?.displayFaqList()
    }

    override fun presentDailyWordsWidgetModal() {
        activity.get()?.displayDailyWordsWidgetModal()
    }

    override fun presentGiftPurchaseScreen() {
        activity.get()?.displayGiftPurchaseScreen()
    }

    override fun presentGiftPurchaseList() {
        activity.get()?.displayGiftPurchaseList()
    }

    override fun presentGiftActivationScreen() {
        activity.get()?.displayGiftActivationScreen()
    }

    override fun presentFamilyPlanListScreen() {
        activity.get()?.displayFamilyPlanListScreen()
    }

    override fun presentPaywall() {
        activity.get()?.displayPaywall()
    }

    override fun presentWinbackOffer() {
        activity.get()?.displayWinbackOffer()
    }
}
