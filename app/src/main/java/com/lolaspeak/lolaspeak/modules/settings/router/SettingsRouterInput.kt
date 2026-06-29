package com.lolaspeak.lolaspeak.modules.settings.router;

import android.content.Intent;
import androidx.activity.result.ActivityResultLauncher;
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.EnglishLevel;
import com.lolaspeak.lolaspeak.modules.languages.model.LanguagesScreenType;
import kotlin.Metadata;

/* compiled from: SettingsRouterInput.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\f\bf\u0018\u00002\u00020\u0001J\u001e\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\bH&J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH&J\b\u0010\f\u001a\u00020\u0003H&J\u0016\u0010\r\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H&J\b\u0010\u000e\u001a\u00020\u0003H&J\u0010\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0011H&J\b\u0010\u0012\u001a\u00020\u0003H&J\b\u0010\u0013\u001a\u00020\u0003H&J\u0016\u0010\u0014\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H&J\b\u0010\u0015\u001a\u00020\u0003H&J\b\u0010\u0016\u001a\u00020\u0003H&J\u0016\u0010\u0017\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H&J\b\u0010\u0018\u001a\u00020\u0003H&J\b\u0010\u0019\u001a\u00020\u0003H&J\b\u0010\u001a\u001a\u00020\u0003H&J\u0016\u0010\u001b\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H&J\u0016\u0010\u001c\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H&¨\u0006\u001dÀ\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/settings/router/SettingsRouterInput;", "", "openEnglishLevelActivity", "", "launcher", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "currentEnglishLevel", "Lcom/lolaspeak/lolaspeak/modules/firstlaunch/model/EnglishLevel;", "openLanguagesScreen", "screenType", "Lcom/lolaspeak/lolaspeak/modules/languages/model/LanguagesScreenType;", "openChangeLanguageScreen", "openJourneySettingsActivity", "openCancelSubscriptionActivity", "openMainActivity", "fromLogout", "", "close", "openIssueReportModal", "openSettings", "openFaqList", "openDailyWordsWidgetModal", "openGiftPurchaseScreen", "openGiftPurchaseList", "openGiftActivationScreen", "openFamilyPlanListScreen", "openPaywall", "openWinbackOffer", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface SettingsRouterInput {
    void close();

    void openCancelSubscriptionActivity();

    void openChangeLanguageScreen();

    void openDailyWordsWidgetModal();

    void openEnglishLevelActivity(ActivityResultLauncher<Intent> launcher, EnglishLevel currentEnglishLevel);

    void openFamilyPlanListScreen();

    void openFaqList();

    void openGiftActivationScreen();

    void openGiftPurchaseList();

    void openGiftPurchaseScreen(ActivityResultLauncher<Intent> launcher);

    void openIssueReportModal();

    void openJourneySettingsActivity(ActivityResultLauncher<Intent> launcher);

    void openLanguagesScreen(LanguagesScreenType screenType);

    void openMainActivity(boolean fromLogout);

    void openPaywall(ActivityResultLauncher<Intent> launcher);

    void openSettings(ActivityResultLauncher<Intent> launcher);

    void openWinbackOffer(ActivityResultLauncher<Intent> launcher);
}
