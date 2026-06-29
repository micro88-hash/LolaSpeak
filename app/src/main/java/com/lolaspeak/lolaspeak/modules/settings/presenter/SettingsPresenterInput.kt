package com.lolaspeak.lolaspeak.modules.settings.presenter;

import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.EnglishLevel;
import com.lolaspeak.lolaspeak.modules.languages.model.LanguagesScreenType;
import com.lolaspeak.lolaspeak.modules.settings.model.SettingsMenuType;
import com.lolaspeak.lolaspeak.services.localstorage.model.DailyNotificationTime;
import kotlin.Metadata;

/* compiled from: SettingsPresenterInput.kt */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0014\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0005H&J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\nH&J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\nH&J\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u0005H&J\u0010\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0005H&J\u0010\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0013H&J\u0010\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u0016H&J\b\u0010\u0017\u001a\u00020\u0003H&J\b\u0010\u0018\u001a\u00020\u0003H&Jj\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\n2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\n2\u0006\u0010$\u001a\u00020\u00052\u0006\u0010%\u001a\u00020\u00052\u0006\u0010&\u001a\u00020\u00052\u0006\u0010'\u001a\u00020\u0005H&J\b\u0010(\u001a\u00020\u0003H&J\b\u0010)\u001a\u00020\u0003H&J\b\u0010*\u001a\u00020\u0003H&J\b\u0010+\u001a\u00020\u0003H&J\b\u0010,\u001a\u00020\u0003H&J\b\u0010-\u001a\u00020\u0003H&J\b\u0010.\u001a\u00020\u0003H&J\b\u0010/\u001a\u00020\u0003H&J\b\u00100\u001a\u00020\u0003H&J\b\u00101\u001a\u00020\u0003H&J\b\u00102\u001a\u00020\u0003H&J\b\u00103\u001a\u00020\u0003H&J\b\u00104\u001a\u00020\u0003H&J\b\u00105\u001a\u00020\u0003H&¨\u00066À\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/settings/presenter/SettingsPresenterInput;", "", "presentRecordingSwitch", "", "enabled", "", "presentButtonLoader", "loading", "presentSuccessEmailSent", "email", "", "presentAuthorizedUser", "userEmail", "presentLoaderState", "showLoader", "presentMainActivity", "fromLogout", "presentEnglishLevelActivity", "currentEnglishLevel", "Lcom/lolaspeak/lolaspeak/modules/firstlaunch/model/EnglishLevel;", "presentLanguagesScreen", "screenType", "Lcom/lolaspeak/lolaspeak/modules/languages/model/LanguagesScreenType;", "presentChangeLanguageScreen", "presentJourneySettingsActivity", "presentMenu", "menuType", "Lcom/lolaspeak/lolaspeak/modules/settings/model/SettingsMenuType;", "isAuthorized", "notificationIsEnabled", "dailyNotificationTime", "Lcom/lolaspeak/lolaspeak/services/localstorage/model/DailyNotificationTime;", "versionName", "versionCode", "", "user_id", "isSubscribed", "hasGiftPurchases", "newJourneyFlow", "hasFamilyPlan", "requestNotification", "disableNotification", "presentSharePopup", "close", "presentIssueReportModal", "presentCancelSubscription", "presentFaqList", "presentDailyWordsWidgetModal", "presentGiftPurchaseScreen", "presentGiftPurchaseList", "presentGiftActivationScreen", "presentFamilyPlanListScreen", "presentPaywall", "presentWinbackOffer", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface SettingsPresenterInput {
    void close();

    void disableNotification();

    void presentAuthorizedUser(String userEmail);

    void presentButtonLoader(boolean loading);

    void presentCancelSubscription();

    void presentChangeLanguageScreen();

    void presentDailyWordsWidgetModal();

    void presentEnglishLevelActivity(EnglishLevel currentEnglishLevel);

    void presentFamilyPlanListScreen();

    void presentFaqList();

    void presentGiftActivationScreen();

    void presentGiftPurchaseList();

    void presentGiftPurchaseScreen();

    void presentIssueReportModal();

    void presentJourneySettingsActivity();

    void presentLanguagesScreen(LanguagesScreenType screenType);

    void presentLoaderState(boolean showLoader);

    void presentMainActivity(boolean fromLogout);

    void presentMenu(SettingsMenuType menuType, boolean isAuthorized, String email, boolean notificationIsEnabled, DailyNotificationTime dailyNotificationTime, String versionName, int versionCode, String userID, boolean isSubscribed, boolean hasGiftPurchases, boolean newJourneyFlow, boolean hasFamilyPlan);

    void presentPaywall();

    void presentRecordingSwitch(boolean enabled);

    void presentSharePopup();

    void presentSuccessEmailSent(String email);

    void presentWinbackOffer();

    void requestNotification();
}
