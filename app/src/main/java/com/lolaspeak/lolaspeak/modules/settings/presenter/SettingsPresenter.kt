package com.lolaspeak.lolaspeak.modules.settings.presenter

import android.app.Activity
import android.content.res.Resources
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.EnglishLevel
import com.lolaspeak.lolaspeak.modules.languages.model.LanguagesScreenType
import com.lolaspeak.lolaspeak.modules.settings.activity.SettingsActivityInput
import com.lolaspeak.lolaspeak.modules.settings.model.SettingsItem
import com.lolaspeak.lolaspeak.modules.settings.model.SettingsMenuType
import com.lolaspeak.lolaspeak.services.localstorage.model.DailyNotificationTime
import java.lang.ref.WeakReference
import java.util.ArrayList
class SettingsPresenter : SettingsPresenterInput {
    private var k: ,
    fun SettingsPresenter(activity: WeakReference<SettingsActivityInput>): public {
        activity = activity
    }
    fun presentRecordingSwitch(enabled: Boolean): Unit {
        val settingsActivityInput: SettingsActivityInput = activity.get()
        if (settingsActivityInput != null) {
        settingsActivityInput.displayRecordingSwitch(enabled)
    }
    fun presentButtonLoader(loading: Boolean): Unit {
        val settingsActivityInput: SettingsActivityInput = activity.get()
        if (settingsActivityInput != null) {
        settingsActivityInput.displayButtonLoader(loading)
    }
    fun presentSuccessEmailSent(email: String): Unit {
        val settingsActivityInput: SettingsActivityInput = activity.get()
        if (settingsActivityInput != null) {
        settingsActivityInput.displaySuccessEmailSent(email)
    }
    fun presentAuthorizedUser(userEmail: String): Unit {
        val settingsActivityInput: SettingsActivityInput = activity.get()
        if (settingsActivityInput != null) {
        settingsActivityInput.displayAuthorizedUser(userEmail)
    }
    fun presentLoaderState(showLoader: Boolean): Unit {
        val settingsActivityInput: SettingsActivityInput = activity.get()
        if (settingsActivityInput != null) {
        settingsActivityInput.displayLoaderState(showLoader)
    }
    fun presentMainActivity(fromLogout: Boolean): Unit {
        val settingsActivityInput: SettingsActivityInput = activity.get()
        if (settingsActivityInput != null) {
        settingsActivityInput.displayMainActivity(fromLogout)
    }
    fun presentEnglishLevelActivity(currentEnglishLevel: EnglishLevel): Unit {
        val settingsActivityInput: SettingsActivityInput = activity.get()
        if (settingsActivityInput != null) {
        settingsActivityInput.displayEnglishLevelActivity(currentEnglishLevel)
    }
    fun presentLanguagesScreen(screenType: LanguagesScreenType): Unit {
        val settingsActivityInput: SettingsActivityInput = activity.get()
        if (settingsActivityInput != null) {
        settingsActivityInput.displayLanguagesScreen(screenType)
    }
    fun presentChangeLanguageScreen(): Unit {
        val settingsActivityInput: SettingsActivityInput = activity.get()
        if (settingsActivityInput != null) {
        settingsActivityInput.displayChangeLanguageScreen()
    }
    fun presentJourneySettingsActivity(): Unit {
        val settingsActivityInput: SettingsActivityInput = activity.get()
        if (settingsActivityInput != null) {
        settingsActivityInput.displayJourneySettingsActivity()
    }
    fun presentMenu(menuType: SettingsMenuType, isAuthorized: Boolean, email: String, notificationIsEnabled: Boolean, dailyNotificationTime: DailyNotificationTime, versionName: String, versionCode: Int, userID: String, isSubscribed: Boolean, hasGiftPurchases: Boolean, newJourneyFlow: Boolean, hasFamilyPlan: Boolean): Unit {
        Resources resources
        val obj: Any = activity.get()
        val activity: Activity = obj instanceof Activity ? (Activity) obj : null
        if (activity == null || (resources = activity.getResources()) == null) {
        return
        val arrayList: ArrayList = ArrayList()
        arrayList.add(SettingsItem.Authorization(isAuthorized, email))
        if (menuType == SettingsMenuType.LOLA_SPEAK && hasFamilyPlan) {
        if (isSubscribed) {
        val string: String = resources.getString(R.string.settings_family_members_entrance_button)
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)")
        arrayList.add(SettingsItem.Button(string, SettingsItem.ButtonAction.FAMILY_PLAN, true))
        } else {
        val string2: String = resources.getString(R.string.settings_family_members_main_header)
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)")
        arrayList.add(SettingsItem.ToggleButton(string2, SettingsItem.ToggleButtonAction.FAMILY_PLAN, false))
        arrayList.add(SettingsItem.PushNotification(notificationIsEnabled, dailyNotificationTime))
        if (menuType == SettingsMenuType.LOLA_SPEAK) {
        if (isSubscribed) {
        val string3: String = resources.getString(R.string.screen_settings_give_a_gift)
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)")
        arrayList.add(SettingsItem.Button(string3, SettingsItem.ButtonAction.GIVE_A_GIFT, true))
        } else {
        val string4: String = resources.getString(R.string.screen_settings_gift_activation)
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)")
        arrayList.add(SettingsItem.Button(string4, SettingsItem.ButtonAction.GIFT_ACTIVATION, false, 4, null))
        if (hasGiftPurchases) {
        val string5: String = resources.getString(R.string.screen_settings_purchased_gifts)
        Intrinsics.checkNotNullExpressionValue(string5, "getString(...)")
        arrayList.add(SettingsItem.Button(string5, SettingsItem.ButtonAction.PURCHASED_GIFTS, false, 4, null))
        val string6: String = resources.getString(R.string.screen_settings_change_difficulty)
        Intrinsics.checkNotNullExpressionValue(string6, "getString(...)")
        arrayList.add(SettingsItem.Button(string6, SettingsItem.ButtonAction.DIFFICULTY, false, 4, null))
        val string7: String = resources.getString(R.string.screen_settings_change_language_title)
        Intrinsics.checkNotNullExpressionValue(string7, "getString(...)")
        arrayList.add(SettingsItem.Button(string7, SettingsItem.ButtonAction.LANGUAGE, false, 4, null))
        if (menuType == SettingsMenuType.LOLA_SPEAK) {
        if (newJourneyFlow) {
        val string8: String = resources.getString(R.string.screen_settings_journey_settings)
        Intrinsics.checkNotNullExpressionValue(string8, "getString(...)")
        arrayList.add(SettingsItem.Button(string8, SettingsItem.ButtonAction.JOURNEY_SETTINGS, false, 4, null))
        val string9: String = resources.getString(R.string.screen_settings_add_widget)
        Intrinsics.checkNotNullExpressionValue(string9, "getString(...)")
        arrayList.add(SettingsItem.Button(string9, SettingsItem.ButtonAction.WIDGET, false, 4, null))
        val string10: String = resources.getString(R.string.screen_faq_title)
        Intrinsics.checkNotNullExpressionValue(string10, "getString(...)")
        arrayList.add(SettingsItem.Button(string10, SettingsItem.ButtonAction.FAQ, false, 4, null))
        val string11: String = resources.getString(R.string.screen_practice_my_records_settings_help)
        Intrinsics.checkNotNullExpressionValue(string11, "getString(...)")
        arrayList.add(SettingsItem.Button(string11, SettingsItem.ButtonAction.ISSUE, false, 4, null))
        val string12: String = resources.getString(R.string.screen_practice_my_records_settings_invite)
        Intrinsics.checkNotNullExpressionValue(string12, "getString(...)")
        arrayList.add(SettingsItem.Button(string12, SettingsItem.ButtonAction.INVITE, false, 4, null))
        val string13: String = resources.getString(R.string.screen_settings_leave_review)
        Intrinsics.checkNotNullExpressionValue(string13, "getString(...)")
        arrayList.add(SettingsItem.Button(string13, SettingsItem.ButtonAction.LEAVE_REVIEW, false, 4, null))
        val string14: String = resources.getString(R.string.screen_settings_terms)
        Intrinsics.checkNotNullExpressionValue(string14, "getString(...)")
        arrayList.add(SettingsItem.Button(string14, SettingsItem.ButtonAction.TERMS, false, 4, null))
        if (menuType == SettingsMenuType.LOLA_SPEAK) {
        if (isSubscribed) {
        val string15: String = resources.getString(R.string.screen_settings_cancel_subscription)
        Intrinsics.checkNotNullExpressionValue(string15, "getString(...)")
        arrayList.add(SettingsItem.Button(string15, SettingsItem.ButtonAction.CANCEL_SUBSCRIPTION, false, 4, null))
        if (isAuthorized) {
        val string16: String = resources.getString(R.string.screen_setting_delete_account)
        Intrinsics.checkNotNullExpressionValue(string16, "getString(...)")
        arrayList.add(SettingsItem.Button(string16, SettingsItem.ButtonAction.DELETE_ACCOUNT, false, 4, null))
        arrayList.add(SettingsItem.Version(versionCode, versionName, userID))
        val settingsActivityInput: SettingsActivityInput = activity.get()
        if (settingsActivityInput != null) {
        settingsActivityInput.displayMenu(arrayList)
    }
    fun requestNotification(): Unit {
        val settingsActivityInput: SettingsActivityInput = activity.get()
        if (settingsActivityInput != null) {
        settingsActivityInput.requestNotification()
    }
    fun disableNotification(): Unit {
        val settingsActivityInput: SettingsActivityInput = activity.get()
        if (settingsActivityInput != null) {
        settingsActivityInput.disableNotification()
    }
    fun presentSharePopup(): Unit {
        val settingsActivityInput: SettingsActivityInput = activity.get()
        if (settingsActivityInput != null) {
        settingsActivityInput.displaySharePopup()
    }
    fun close(): Unit {
        val settingsActivityInput: SettingsActivityInput = activity.get()
        if (settingsActivityInput != null) {
        settingsActivityInput.close()
    }
    fun presentIssueReportModal(): Unit {
        val settingsActivityInput: SettingsActivityInput = activity.get()
        if (settingsActivityInput != null) {
        settingsActivityInput.displayIssueReportModal()
    }
    fun presentCancelSubscription(): Unit {
        val settingsActivityInput: SettingsActivityInput = activity.get()
        if (settingsActivityInput != null) {
        settingsActivityInput.displayCancelSubscription()
    }
    fun presentFaqList(): Unit {
        val settingsActivityInput: SettingsActivityInput = activity.get()
        if (settingsActivityInput != null) {
        settingsActivityInput.displayFaqList()
    }
    fun presentDailyWordsWidgetModal(): Unit {
        val settingsActivityInput: SettingsActivityInput = activity.get()
        if (settingsActivityInput != null) {
        settingsActivityInput.displayDailyWordsWidgetModal()
    }
    fun presentGiftPurchaseScreen(): Unit {
        val settingsActivityInput: SettingsActivityInput = activity.get()
        if (settingsActivityInput != null) {
        settingsActivityInput.displayGiftPurchaseScreen()
    }
    fun presentGiftPurchaseList(): Unit {
        val settingsActivityInput: SettingsActivityInput = activity.get()
        if (settingsActivityInput != null) {
        settingsActivityInput.displayGiftPurchaseList()
    }
    fun presentGiftActivationScreen(): Unit {
        val settingsActivityInput: SettingsActivityInput = activity.get()
        if (settingsActivityInput != null) {
        settingsActivityInput.displayGiftActivationScreen()
    }
    fun presentFamilyPlanListScreen(): Unit {
        val settingsActivityInput: SettingsActivityInput = activity.get()
        if (settingsActivityInput != null) {
        settingsActivityInput.displayFamilyPlanListScreen()
    }
    fun presentPaywall(): Unit {
        val settingsActivityInput: SettingsActivityInput = activity.get()
        if (settingsActivityInput != null) {
        settingsActivityInput.displayPaywall()
    }
    fun presentWinbackOffer(): Unit {
        val settingsActivityInput: SettingsActivityInput = activity.get()
        if (settingsActivityInput != null) {
        settingsActivityInput.displayWinbackOffer()
    }
}
