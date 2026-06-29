package com.lolaspeak.lolaspeak.modules.settings.router;

import android.content.Intent;
import android.content.pm.PackageManager;
import androidx.activity.result.ActivityResultLauncher;
import com.lolaspeak.lolaspeak.components.DailyWordsWidgetModal;
import com.lolaspeak.lolaspeak.modules.cancelsubscription.activity.CancelSubscriptionActivity;
import com.lolaspeak.lolaspeak.modules.changelanguage.activity.ChangeLanguageActivity;
import com.lolaspeak.lolaspeak.modules.englishlevel.activity.EnglishLevelActivity;
import com.lolaspeak.lolaspeak.modules.familyplanlist.activity.FamilyPlanListActivity;
import com.lolaspeak.lolaspeak.modules.faqlist.activity.FaqListActivity;
import com.lolaspeak.lolaspeak.modules.feedback.fragment.FeedbackFragment;
import com.lolaspeak.lolaspeak.modules.feedback.model.FeedbackDialogKind;
import com.lolaspeak.lolaspeak.modules.feedback.model.IssueReportSource;
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.EnglishLevel;
import com.lolaspeak.lolaspeak.modules.giftactivation.activity.GiftActivationActivity;
import com.lolaspeak.lolaspeak.modules.giftpurchase.activity.GiftPurchaseActivity;
import com.lolaspeak.lolaspeak.modules.giftpurchaselist.activity.GiftPurchaseListActivity;
import com.lolaspeak.lolaspeak.modules.journeysettings.activity.JourneySettingsActivity;
import com.lolaspeak.lolaspeak.modules.languages.activity.LanguagesActivity;
import com.lolaspeak.lolaspeak.modules.languages.model.LanguagesScreenType;
import com.lolaspeak.lolaspeak.modules.main.activity.MainActivity;
import com.lolaspeak.lolaspeak.modules.paywall.activity.PaywallActivity;
import com.lolaspeak.lolaspeak.modules.settings.activity.SettingsActivity;
import com.lolaspeak.lolaspeak.modules.winbackoffer.activity.WinbackOfferActivity;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SettingsRouter.kt */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\t\u001a\u00020\bH\u0016J\u0016\u0010\n\u001a\u00020\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0016J\b\u0010\u000e\u001a\u00020\bH\u0016J\b\u0010\u000f\u001a\u00020\bH\u0016J\u0016\u0010\u0010\u001a\u00020\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0016J\b\u0010\u0011\u001a\u00020\bH\u0016J\b\u0010\u0012\u001a\u00020\bH\u0016J\b\u0010\u0013\u001a\u00020\bH\u0016J\u0016\u0010\u0014\u001a\u00020\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0016J\u0016\u0010\u0015\u001a\u00020\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0016J\u001e\u0010\u0016\u001a\u00020\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\u0010\u0010\u0019\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u001bH\u0016J\b\u0010\u001c\u001a\u00020\bH\u0016J\u0016\u0010\u001d\u001a\u00020\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0016J\b\u0010\u001e\u001a\u00020\bH\u0016J\u0010\u0010\u001f\u001a\u00020\b2\u0006\u0010 \u001a\u00020!H\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/settings/router/SettingsRouter;", "Lcom/lolaspeak/lolaspeak/modules/settings/router/SettingsRouterInput;", "activity", "Ljava/lang/ref/WeakReference;", "Lcom/lolaspeak/lolaspeak/modules/settings/activity/SettingsActivity;", "<init>", "(Ljava/lang/ref/WeakReference;)V", "close", "", "openIssueReportModal", "openSettings", "launcher", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "openFaqList", "openDailyWordsWidgetModal", "openGiftPurchaseScreen", "openGiftPurchaseList", "openGiftActivationScreen", "openFamilyPlanListScreen", "openPaywall", "openWinbackOffer", "openEnglishLevelActivity", "currentEnglishLevel", "Lcom/lolaspeak/lolaspeak/modules/firstlaunch/model/EnglishLevel;", "openLanguagesScreen", "screenType", "Lcom/lolaspeak/lolaspeak/modules/languages/model/LanguagesScreenType;", "openChangeLanguageScreen", "openJourneySettingsActivity", "openCancelSubscriptionActivity", "openMainActivity", "fromLogout", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class SettingsRouter implements SettingsRouterInput {
    private final WeakReference<SettingsActivity> activity;

    public SettingsRouter(WeakReference<SettingsActivity> activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
    }

    @Override // com.lolaspeak.lolaspeak.modules.settings.router.SettingsRouterInput
    public void close() {
        SettingsActivity settingsActivity = this.activity.get();
        if (settingsActivity != null) {
            settingsActivity.finish();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.settings.router.SettingsRouterInput
    public void openIssueReportModal() {
        SettingsActivity settingsActivity = this.activity.get();
        if (settingsActivity != null) {
            FeedbackFragment.Companion.newInstance$default(FeedbackFragment.INSTANCE, FeedbackDialogKind.REPORT, null, null, null, IssueReportSource.SETTINGS, null, null, null, null, null, null, null, 4078, null).show(settingsActivity.getSupportFragmentManager(), FeedbackFragment.TAG);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.settings.router.SettingsRouterInput
    public void openSettings(ActivityResultLauncher<Intent> launcher) {
        Intrinsics.checkNotNullParameter(launcher, "launcher");
        SettingsActivity settingsActivity = this.activity.get();
        if (settingsActivity != null) {
            Intent putExtra = new Intent("android.settings.APP_NOTIFICATION_SETTINGS").putExtra("android.provider.extra.APP_PACKAGE", settingsActivity.getPackageName());
            Intrinsics.checkNotNullExpressionValue(putExtra, "putExtra(...)");
            launcher.launch(putExtra);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.settings.router.SettingsRouterInput
    public void openFaqList() {
        Intent intent = new Intent(this.activity.get(), (Class<?>) FaqListActivity.class);
        SettingsActivity settingsActivity = this.activity.get();
        if (settingsActivity != null) {
            settingsActivity.startActivity(intent);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.settings.router.SettingsRouterInput
    public void openDailyWordsWidgetModal() {
        SettingsActivity settingsActivity = this.activity.get();
        if (settingsActivity != null) {
            DailyWordsWidgetModal.INSTANCE.newInstance(true).show(settingsActivity.getSupportFragmentManager(), DailyWordsWidgetModal.TAG);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.settings.router.SettingsRouterInput
    public void openGiftPurchaseScreen(ActivityResultLauncher<Intent> launcher) {
        Intrinsics.checkNotNullParameter(launcher, "launcher");
        Intent intent = new Intent(this.activity.get(), (Class<?>) GiftPurchaseActivity.class);
        intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.SETTINGS);
        launcher.launch(intent);
    }

    @Override // com.lolaspeak.lolaspeak.modules.settings.router.SettingsRouterInput
    public void openGiftPurchaseList() {
        Intent intent = new Intent(this.activity.get(), (Class<?>) GiftPurchaseListActivity.class);
        SettingsActivity settingsActivity = this.activity.get();
        if (settingsActivity != null) {
            settingsActivity.startActivity(intent);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.settings.router.SettingsRouterInput
    public void openGiftActivationScreen() {
        Intent intent = new Intent(this.activity.get(), (Class<?>) GiftActivationActivity.class);
        SettingsActivity settingsActivity = this.activity.get();
        if (settingsActivity != null) {
            settingsActivity.startActivity(intent);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.settings.router.SettingsRouterInput
    public void openFamilyPlanListScreen() {
        Intent intent = new Intent(this.activity.get(), (Class<?>) FamilyPlanListActivity.class);
        SettingsActivity settingsActivity = this.activity.get();
        if (settingsActivity != null) {
            settingsActivity.startActivity(intent);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.settings.router.SettingsRouterInput
    public void openPaywall(ActivityResultLauncher<Intent> launcher) {
        Intrinsics.checkNotNullParameter(launcher, "launcher");
        SettingsActivity settingsActivity = this.activity.get();
        if (settingsActivity != null) {
            Intent intent = new Intent(settingsActivity, (Class<?>) PaywallActivity.class);
            intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.SETTINGS);
            launcher.launch(intent);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.settings.router.SettingsRouterInput
    public void openWinbackOffer(ActivityResultLauncher<Intent> launcher) {
        Intrinsics.checkNotNullParameter(launcher, "launcher");
        SettingsActivity settingsActivity = this.activity.get();
        if (settingsActivity != null) {
            Intent intent = new Intent(settingsActivity, (Class<?>) WinbackOfferActivity.class);
            intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.SETTINGS);
            intent.putExtra(WinbackOfferActivity.IS_FIRST_OFFER_EXTRA, false);
            launcher.launch(intent);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.settings.router.SettingsRouterInput
    public void openEnglishLevelActivity(ActivityResultLauncher<Intent> launcher, EnglishLevel currentEnglishLevel) {
        Intrinsics.checkNotNullParameter(launcher, "launcher");
        Intrinsics.checkNotNullParameter(currentEnglishLevel, "currentEnglishLevel");
        SettingsActivity settingsActivity = this.activity.get();
        if (settingsActivity != null) {
            Intent intent = new Intent(settingsActivity, (Class<?>) EnglishLevelActivity.class);
            intent.putExtra(EnglishLevelActivity.CURRENT_ENGLISH_LEVEL_EXTRA, currentEnglishLevel);
            launcher.launch(intent);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.settings.router.SettingsRouterInput
    public void openLanguagesScreen(LanguagesScreenType screenType) {
        Intrinsics.checkNotNullParameter(screenType, "screenType");
        Intent intent = new Intent(this.activity.get(), (Class<?>) LanguagesActivity.class);
        intent.putExtra(LanguagesActivity.SCREEN_TYPE_EXTRA, screenType);
        SettingsActivity settingsActivity = this.activity.get();
        if (settingsActivity != null) {
            settingsActivity.startActivity(intent);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.settings.router.SettingsRouterInput
    public void openChangeLanguageScreen() {
        Intent intent = new Intent(this.activity.get(), (Class<?>) ChangeLanguageActivity.class);
        SettingsActivity settingsActivity = this.activity.get();
        if (settingsActivity != null) {
            settingsActivity.startActivity(intent);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.settings.router.SettingsRouterInput
    public void openJourneySettingsActivity(ActivityResultLauncher<Intent> launcher) {
        Intrinsics.checkNotNullParameter(launcher, "launcher");
        SettingsActivity settingsActivity = this.activity.get();
        if (settingsActivity != null) {
            Intent intent = new Intent(settingsActivity, (Class<?>) JourneySettingsActivity.class);
            intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.SETTINGS);
            launcher.launch(intent);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.settings.router.SettingsRouterInput
    public void openCancelSubscriptionActivity() {
        Intent intent = new Intent(this.activity.get(), (Class<?>) CancelSubscriptionActivity.class);
        SettingsActivity settingsActivity = this.activity.get();
        if (settingsActivity != null) {
            settingsActivity.startActivity(intent);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.settings.router.SettingsRouterInput
    public void openMainActivity(boolean fromLogout) {
        SettingsActivity settingsActivity = this.activity.get();
        if (settingsActivity != null) {
            settingsActivity.finishAffinity();
            try {
                PackageManager packageManager = settingsActivity.getPackageManager();
                Intent launchIntentForPackage = packageManager != null ? packageManager.getLaunchIntentForPackage(settingsActivity.getPackageName()) : null;
                if (launchIntentForPackage != null) {
                    launchIntentForPackage.putExtra(MainActivity.OPENED_FROM_LOGOUT_EXTRA, fromLogout);
                    settingsActivity.startActivity(launchIntentForPackage);
                }
            } catch (Exception unused) {
            }
        }
    }
}
