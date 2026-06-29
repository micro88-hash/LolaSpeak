package com.lolaspeak.lolaspeak.modules.settings.interactor;

import com.lolaspeak.lolaspeak.modules.firstlaunch.model.EnglishLevel;
import com.lolaspeak.lolaspeak.services.localstorage.model.DailyNotificationTime;
import kotlin.Metadata;

/* compiled from: SettingsInteractorInput.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0013\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0018\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH&J\b\u0010\n\u001a\u00020\u0003H&J\b\u0010\u000b\u001a\u00020\u0003H&J\u0010\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000eH&J\b\u0010\u000f\u001a\u00020\u0003H&J\b\u0010\u0010\u001a\u00020\u0003H&J\u0010\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0005H&J\u0010\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0015H&J\u0010\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u0005H&J\b\u0010\u0018\u001a\u00020\u0003H&J\b\u0010\u0019\u001a\u00020\u0003H&J\b\u0010\u001a\u001a\u00020\u0003H&J\b\u0010\u001b\u001a\u00020\u0003H&J\b\u0010\u001c\u001a\u00020\u0003H&J\b\u0010\u001d\u001a\u00020\u0003H&J\b\u0010\u001e\u001a\u00020\u0003H&J\u0010\u0010\u001f\u001a\u00020\u00032\u0006\u0010 \u001a\u00020\u0005H&J\b\u0010!\u001a\u00020\u0003H&J\b\u0010\"\u001a\u00020\u0003H&J\b\u0010#\u001a\u00020\u0003H&J\b\u0010$\u001a\u00020\u0003H&J\b\u0010%\u001a\u00020\u0003H&J\b\u0010&\u001a\u00020\u0003H&J\b\u0010'\u001a\u00020\u0003H&¨\u0006(À\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/settings/interactor/SettingsInteractorInput;", "", "initialize", "", "notificationsPermissionGranted", "", "requestAuthorization", "email", "", "packageName", "requestEnglishLevelActivity", "requestJourneySettingsActivity", "setSelectedEnglishLevel", "selectedEnglishLevel", "Lcom/lolaspeak/lolaspeak/modules/firstlaunch/model/EnglishLevel;", "requestChangeLanguageDialog", "requestLogout", "requestNotificationStateChanged", "isEnabled", "requestNotificationTimeChanged", "time", "Lcom/lolaspeak/lolaspeak/services/localstorage/model/DailyNotificationTime;", "notificationPermissionCompleted", "granted", "requestSharePopup", "close", "requestIssueReportModal", "deleteAccount", "cancelSubscription", "requestFaqList", "requestDailyWordsWidgetModal", "trackDailyWordsWidgetModalResult", "result", "requestGiftPurchaseScreen", "requestGiftPurchaseList", "requestGiftActivationScreen", "updateGiftPurchases", "requestFamilyPlanListScreen", "requestFamilyPlanPaywall", "updateSubscriptionData", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface SettingsInteractorInput {
    void cancelSubscription();

    void close();

    void deleteAccount();

    void initialize(boolean notificationsPermissionGranted);

    void notificationPermissionCompleted(boolean granted);

    void requestAuthorization(String email, String packageName);

    void requestChangeLanguageDialog();

    void requestDailyWordsWidgetModal();

    void requestEnglishLevelActivity();

    void requestFamilyPlanListScreen();

    void requestFamilyPlanPaywall();

    void requestFaqList();

    void requestGiftActivationScreen();

    void requestGiftPurchaseList();

    void requestGiftPurchaseScreen();

    void requestIssueReportModal();

    void requestJourneySettingsActivity();

    void requestLogout();

    void requestNotificationStateChanged(boolean isEnabled);

    void requestNotificationTimeChanged(DailyNotificationTime time);

    void requestSharePopup();

    void setSelectedEnglishLevel(EnglishLevel selectedEnglishLevel);

    void trackDailyWordsWidgetModalResult(boolean result);

    void updateGiftPurchases();

    void updateSubscriptionData();
}
