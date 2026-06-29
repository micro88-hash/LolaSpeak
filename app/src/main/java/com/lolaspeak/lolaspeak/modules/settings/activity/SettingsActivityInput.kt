package com.lolaspeak.lolaspeak.modules.settings.activity;

import com.lolaspeak.lolaspeak.modules.firstlaunch.model.EnglishLevel;
import com.lolaspeak.lolaspeak.modules.languages.model.LanguagesScreenType;
import com.lolaspeak.lolaspeak.modules.settings.model.SettingsItem;
import java.util.List;
import kotlin.Metadata;

/* compiled from: SettingsActivityInput.kt */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000f\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0005H&J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\nH&J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\nH&J\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u0005H&J\u0010\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0005H&J\u0010\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0013H&J\u0010\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u0016H&J\b\u0010\u0017\u001a\u00020\u0003H&J\b\u0010\u0018\u001a\u00020\u0003H&J\u0016\u0010\u0019\u001a\u00020\u00032\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bH&J\b\u0010\u001d\u001a\u00020\u0003H&J\b\u0010\u001e\u001a\u00020\u0003H&J\b\u0010\u001f\u001a\u00020\u0003H&J\b\u0010 \u001a\u00020\u0003H&J\b\u0010!\u001a\u00020\u0003H&J\b\u0010\"\u001a\u00020\u0003H&J\b\u0010#\u001a\u00020\u0003H&J\b\u0010$\u001a\u00020\u0003H&J\b\u0010%\u001a\u00020\u0003H&J\b\u0010&\u001a\u00020\u0003H&J\b\u0010'\u001a\u00020\u0003H&J\b\u0010(\u001a\u00020\u0003H&J\b\u0010)\u001a\u00020\u0003H&J\b\u0010*\u001a\u00020\u0003H&¨\u0006+À\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/settings/activity/SettingsActivityInput;", "", "displayRecordingSwitch", "", "enabled", "", "displayButtonLoader", "loading", "displaySuccessEmailSent", "email", "", "displayAuthorizedUser", "userEmail", "displayLoaderState", "showLoader", "displayMainActivity", "fromLogout", "displayEnglishLevelActivity", "currentEnglishLevel", "Lcom/lolaspeak/lolaspeak/modules/firstlaunch/model/EnglishLevel;", "displayLanguagesScreen", "screenType", "Lcom/lolaspeak/lolaspeak/modules/languages/model/LanguagesScreenType;", "displayChangeLanguageScreen", "displayJourneySettingsActivity", "displayMenu", "data", "", "Lcom/lolaspeak/lolaspeak/modules/settings/model/SettingsItem;", "requestNotification", "disableNotification", "displaySharePopup", "close", "displayIssueReportModal", "displayCancelSubscription", "displayFaqList", "displayDailyWordsWidgetModal", "displayGiftPurchaseScreen", "displayGiftPurchaseList", "displayGiftActivationScreen", "displayFamilyPlanListScreen", "displayPaywall", "displayWinbackOffer", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface SettingsActivityInput {
    void close();

    void disableNotification();

    void displayAuthorizedUser(String userEmail);

    void displayButtonLoader(boolean loading);

    void displayCancelSubscription();

    void displayChangeLanguageScreen();

    void displayDailyWordsWidgetModal();

    void displayEnglishLevelActivity(EnglishLevel currentEnglishLevel);

    void displayFamilyPlanListScreen();

    void displayFaqList();

    void displayGiftActivationScreen();

    void displayGiftPurchaseList();

    void displayGiftPurchaseScreen();

    void displayIssueReportModal();

    void displayJourneySettingsActivity();

    void displayLanguagesScreen(LanguagesScreenType screenType);

    void displayLoaderState(boolean showLoader);

    void displayMainActivity(boolean fromLogout);

    void displayMenu(List<? extends SettingsItem> data);

    void displayPaywall();

    void displayRecordingSwitch(boolean enabled);

    void displaySharePopup();

    void displaySuccessEmailSent(String email);

    void displayWinbackOffer();

    void requestNotification();
}
