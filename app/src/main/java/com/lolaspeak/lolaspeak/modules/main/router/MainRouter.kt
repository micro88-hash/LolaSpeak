package com.lolaspeak.lolaspeak.modules.main.router;

import android.content.Intent;
import android.content.pm.PackageManager;
import com.lolaspeak.lolaspeak.modules.firstlaunch.activity.FirstLaunchActivity;
import com.lolaspeak.lolaspeak.modules.getstarted.activity.GetStartedActivity;
import com.lolaspeak.lolaspeak.modules.giftpurchase.activity.GiftPurchaseActivity;
import com.lolaspeak.lolaspeak.modules.languages.activity.LanguagesActivity;
import com.lolaspeak.lolaspeak.modules.languages.model.LanguagesScreenType;
import com.lolaspeak.lolaspeak.modules.main.activity.MainActivity;
import com.lolaspeak.lolaspeak.modules.main.components.GiftForYouModal;
import com.lolaspeak.lolaspeak.modules.onboarding.activity.OnboardingActivity;
import com.lolaspeak.lolaspeak.modules.paywall.activity.PaywallActivity;
import com.lolaspeak.lolaspeak.modules.profile.activity.ProfileActivity;
import com.lolaspeak.lolaspeak.modules.winbackoffer.activity.WinbackOfferActivity;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MainRouter.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\t\u001a\u00020\bH\u0016J\b\u0010\n\u001a\u00020\bH\u0016J\b\u0010\u000b\u001a\u00020\bH\u0016J\u0010\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u0018\u0010\u000f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0010\u0010\u0012\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\b\u0010\u0013\u001a\u00020\bH\u0016J\b\u0010\u0014\u001a\u00020\bH\u0016J\b\u0010\u0015\u001a\u00020\bH\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/main/router/MainRouter;", "Lcom/lolaspeak/lolaspeak/modules/main/router/MainRouterInput;", "activity", "Ljava/lang/ref/WeakReference;", "Lcom/lolaspeak/lolaspeak/modules/main/activity/MainActivity;", "<init>", "(Ljava/lang/ref/WeakReference;)V", "openLanguageActivity", "", "openGetStartedActivity", "openOnboardingActivity", "openFirstLaunchActivity", "openPaywall", "source", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/Source;", "openWinbackOffer", "isFirstOffer", "", "openGiftForYouModal", "openProfileStreak", "restartMainActivity", "openGiftPurchaseScreen", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class MainRouter implements MainRouterInput {
    private final WeakReference<MainActivity> activity;

    public MainRouter(WeakReference<MainActivity> activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
    }

    @Override // com.lolaspeak.lolaspeak.modules.main.router.MainRouterInput
    public void openLanguageActivity() {
        MainActivity mainActivity = this.activity.get();
        if (mainActivity != null) {
            mainActivity.finishAffinity();
            Intent intent = new Intent(mainActivity, (Class<?>) LanguagesActivity.class);
            intent.putExtra(LanguagesActivity.SCREEN_TYPE_EXTRA, LanguagesScreenType.FIRST_LAUNCH);
            mainActivity.startActivity(intent);
            mainActivity.overridePendingTransition(0, 0);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.main.router.MainRouterInput
    public void openGetStartedActivity() {
        MainActivity mainActivity = this.activity.get();
        if (mainActivity != null) {
            mainActivity.finishAffinity();
            mainActivity.startActivity(new Intent(mainActivity, (Class<?>) GetStartedActivity.class));
            mainActivity.overridePendingTransition(0, 0);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.main.router.MainRouterInput
    public void openOnboardingActivity() {
        MainActivity mainActivity = this.activity.get();
        if (mainActivity != null) {
            mainActivity.startActivity(new Intent(mainActivity, (Class<?>) OnboardingActivity.class));
            mainActivity.overridePendingTransition(0, 0);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.main.router.MainRouterInput
    public void openFirstLaunchActivity() {
        MainActivity mainActivity = this.activity.get();
        if (mainActivity != null) {
            mainActivity.startActivity(new Intent(mainActivity, (Class<?>) FirstLaunchActivity.class));
            mainActivity.overridePendingTransition(0, 0);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.main.router.MainRouterInput
    public void openPaywall(Source source) {
        Intrinsics.checkNotNullParameter(source, "source");
        MainActivity mainActivity = this.activity.get();
        if (mainActivity != null) {
            Intent intent = new Intent(mainActivity, (Class<?>) PaywallActivity.class);
            intent.putExtra("ACTIVITY_SOURCE_EXTRA", source);
            mainActivity.startActivity(intent);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.main.router.MainRouterInput
    public void openWinbackOffer(Source source, boolean isFirstOffer) {
        Intrinsics.checkNotNullParameter(source, "source");
        MainActivity mainActivity = this.activity.get();
        if (mainActivity != null) {
            Intent intent = new Intent(mainActivity, (Class<?>) WinbackOfferActivity.class);
            intent.putExtra("ACTIVITY_SOURCE_EXTRA", source);
            intent.putExtra(WinbackOfferActivity.IS_FIRST_OFFER_EXTRA, isFirstOffer);
            mainActivity.startActivity(intent);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.main.router.MainRouterInput
    public void openGiftForYouModal(Source source) {
        Intrinsics.checkNotNullParameter(source, "source");
        MainActivity mainActivity = this.activity.get();
        if (mainActivity != null) {
            GiftForYouModal.INSTANCE.newInstance(source).show(mainActivity.getSupportFragmentManager(), GiftForYouModal.TAG);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.main.router.MainRouterInput
    public void openProfileStreak() {
        MainActivity mainActivity = this.activity.get();
        if (mainActivity != null) {
            Intent intent = new Intent(mainActivity, (Class<?>) ProfileActivity.class);
            intent.putExtra(ProfileActivity.SCROLL_TO_STREAK_EXTRA, true);
            mainActivity.startActivity(intent);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.main.router.MainRouterInput
    public void restartMainActivity() {
        MainActivity mainActivity = this.activity.get();
        if (mainActivity != null) {
            mainActivity.finishAffinity();
            try {
                PackageManager packageManager = mainActivity.getPackageManager();
                Intent launchIntentForPackage = packageManager != null ? packageManager.getLaunchIntentForPackage(mainActivity.getPackageName()) : null;
                if (launchIntentForPackage != null) {
                    mainActivity.startActivity(launchIntentForPackage);
                }
            } catch (Exception unused) {
            }
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.main.router.MainRouterInput
    public void openGiftPurchaseScreen() {
        Intent intent = new Intent(this.activity.get(), (Class<?>) GiftPurchaseActivity.class);
        intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.GIFT_BADGE);
        MainActivity mainActivity = this.activity.get();
        if (mainActivity != null) {
            mainActivity.startActivity(intent);
        }
    }
}
