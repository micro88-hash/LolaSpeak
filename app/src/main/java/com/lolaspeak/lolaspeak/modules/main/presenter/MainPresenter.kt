package com.lolaspeak.lolaspeak.modules.main.presenter;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.lolaspeak.lolaspeak.modules.main.activity.MainActivityInput;
import com.lolaspeak.lolaspeak.modules.main.model.TabItemState;
import com.lolaspeak.lolaspeak.modules.paywall.model.PaywallType;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MainPresenter.kt */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\f\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\u0010\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\rH\u0016J\b\u0010\u000e\u001a\u00020\bH\u0016J\b\u0010\u000f\u001a\u00020\bH\u0016J\b\u0010\u0010\u001a\u00020\bH\u0016J\b\u0010\u0011\u001a\u00020\bH\u0016J\b\u0010\u0012\u001a\u00020\bH\u0016J\b\u0010\u0013\u001a\u00020\bH\u0016J\u0010\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\u0018\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J\b\u0010\u001a\u001a\u00020\bH\u0016J\b\u0010\u001b\u001a\u00020\bH\u0016J\b\u0010\u001c\u001a\u00020\bH\u0016J\b\u0010\u001d\u001a\u00020\bH\u0016J\u0018\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\r2\u0006\u0010 \u001a\u00020\u0019H\u0016J\u0010\u0010!\u001a\u00020\b2\u0006\u0010\"\u001a\u00020\rH\u0016J\b\u0010#\u001a\u00020\bH\u0016J(\u0010$\u001a\u00020\b2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\u00192\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+H\u0016J\b\u0010,\u001a\u00020\bH\u0016J\u0018\u0010-\u001a\u00020\b2\u0006\u0010.\u001a\u00020\r2\u0006\u0010/\u001a\u00020\rH\u0016J\u0010\u00100\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\b\u00101\u001a\u00020\bH\u0016J\b\u00102\u001a\u00020\bH\u0016J\b\u00103\u001a\u00020\bH\u0016J\b\u00104\u001a\u00020\bH\u0016J\u0010\u00105\u001a\u00020\b2\u0006\u00106\u001a\u00020\rH\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00067"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/main/presenter/MainPresenter;", "Lcom/lolaspeak/lolaspeak/modules/main/presenter/MainPresenterInput;", "activity", "Ljava/lang/ref/WeakReference;", "Lcom/lolaspeak/lolaspeak/modules/main/activity/MainActivityInput;", "<init>", "(Ljava/lang/ref/WeakReference;)V", "presentNavigationState", "", "state", "Lcom/lolaspeak/lolaspeak/modules/main/model/TabItemState;", "presentAuthorizedWithLink", "email", "", "presentLanguageActivity", "presentGetStartedActivity", "presentOnboardingActivity", "presentFirstLaunchActivity", "showLoader", "hideLoader", "presentPaywall", "source", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/Source;", "presentWinbackOffer", "isFirstOffer", "", "presentMinimalVersionAlert", "presentNewestVersionAlert", "presentUpdate", "presentTabs", "presentLoaderTitle", "title", "showProgress", "presentLoaderMessage", "message", "hidePaywallBadge", "showPaywallBadge", "currentPaywallType", "Lcom/lolaspeak/lolaspeak/modules/paywall/model/PaywallType;", "trialAvailable", "expirationMillis", "", "discount", "", "hideGiftBadge", "showGiftBadge", "image", "text", "presentGiftForYouModal", "presentProfileStreak", "presentMainActivityRestart", "presentWordsToLearn", "presentDailyWidgetUpdate", "presentSuccessScreen", "successVideoUrl", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class MainPresenter implements MainPresenterInput {
    private final WeakReference<MainActivityInput> activity;

    public MainPresenter(WeakReference<MainActivityInput> activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
    }

    @Override // com.lolaspeak.lolaspeak.modules.main.presenter.MainPresenterInput
    public void presentNavigationState(TabItemState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        MainActivityInput mainActivityInput = this.activity.get();
        if (mainActivityInput != null) {
            mainActivityInput.displayNavigationState(state);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.main.presenter.MainPresenterInput
    public void presentAuthorizedWithLink(String email) {
        Intrinsics.checkNotNullParameter(email, "email");
        MainActivityInput mainActivityInput = this.activity.get();
        if (mainActivityInput != null) {
            mainActivityInput.displayAuthorizedWithLink(email);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.main.presenter.MainPresenterInput
    public void presentLanguageActivity() {
        MainActivityInput mainActivityInput = this.activity.get();
        if (mainActivityInput != null) {
            mainActivityInput.displayLanguageActivity();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.main.presenter.MainPresenterInput
    public void presentGetStartedActivity() {
        MainActivityInput mainActivityInput = this.activity.get();
        if (mainActivityInput != null) {
            mainActivityInput.displayGetStartedActivity();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.main.presenter.MainPresenterInput
    public void presentOnboardingActivity() {
        MainActivityInput mainActivityInput = this.activity.get();
        if (mainActivityInput != null) {
            mainActivityInput.displayOnboardingActivity();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.main.presenter.MainPresenterInput
    public void presentFirstLaunchActivity() {
        MainActivityInput mainActivityInput = this.activity.get();
        if (mainActivityInput != null) {
            mainActivityInput.displayFirstLaunchActivity();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.main.presenter.MainPresenterInput
    public void showLoader() {
        MainActivityInput mainActivityInput = this.activity.get();
        if (mainActivityInput != null) {
            mainActivityInput.showLoader();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.main.presenter.MainPresenterInput
    public void hideLoader() {
        MainActivityInput mainActivityInput = this.activity.get();
        if (mainActivityInput != null) {
            mainActivityInput.hideLoader();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.main.presenter.MainPresenterInput
    public void presentPaywall(Source source) {
        Intrinsics.checkNotNullParameter(source, "source");
        MainActivityInput mainActivityInput = this.activity.get();
        if (mainActivityInput != null) {
            mainActivityInput.displayPaywall(source);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.main.presenter.MainPresenterInput
    public void presentWinbackOffer(Source source, boolean isFirstOffer) {
        Intrinsics.checkNotNullParameter(source, "source");
        MainActivityInput mainActivityInput = this.activity.get();
        if (mainActivityInput != null) {
            mainActivityInput.displayWinbackOffer(source, isFirstOffer);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.main.presenter.MainPresenterInput
    public void presentMinimalVersionAlert() {
        MainActivityInput mainActivityInput = this.activity.get();
        if (mainActivityInput != null) {
            mainActivityInput.showMinimalVersionAlert();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.main.presenter.MainPresenterInput
    public void presentNewestVersionAlert() {
        MainActivityInput mainActivityInput = this.activity.get();
        if (mainActivityInput != null) {
            mainActivityInput.showNewestVersionAlert();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.main.presenter.MainPresenterInput
    public void presentUpdate() {
        MainActivityInput mainActivityInput = this.activity.get();
        if (mainActivityInput != null) {
            mainActivityInput.openGooglePlayUpdatePage();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.main.presenter.MainPresenterInput
    public void presentTabs() {
        MainActivityInput mainActivityInput = this.activity.get();
        if (mainActivityInput != null) {
            mainActivityInput.displayTabs();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.main.presenter.MainPresenterInput
    public void presentLoaderTitle(String title, boolean showProgress) {
        Intrinsics.checkNotNullParameter(title, "title");
        MainActivityInput mainActivityInput = this.activity.get();
        if (mainActivityInput != null) {
            mainActivityInput.displayLoaderTitle(title, showProgress);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.main.presenter.MainPresenterInput
    public void presentLoaderMessage(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        MainActivityInput mainActivityInput = this.activity.get();
        if (mainActivityInput != null) {
            mainActivityInput.displayLoaderMessage(message);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.main.presenter.MainPresenterInput
    public void hidePaywallBadge() {
        MainActivityInput mainActivityInput = this.activity.get();
        if (mainActivityInput != null) {
            mainActivityInput.hidePaywallBadge();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.main.presenter.MainPresenterInput
    public void showPaywallBadge(PaywallType currentPaywallType, boolean trialAvailable, long expirationMillis, int discount) {
        Intrinsics.checkNotNullParameter(currentPaywallType, "currentPaywallType");
        MainActivityInput mainActivityInput = this.activity.get();
        if (mainActivityInput != null) {
            mainActivityInput.showPaywallBadge(currentPaywallType, trialAvailable, expirationMillis, discount);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.main.presenter.MainPresenterInput
    public void hideGiftBadge() {
        MainActivityInput mainActivityInput = this.activity.get();
        if (mainActivityInput != null) {
            mainActivityInput.hideGiftBadge();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.main.presenter.MainPresenterInput
    public void showGiftBadge(String image, String text) {
        Intrinsics.checkNotNullParameter(image, "image");
        Intrinsics.checkNotNullParameter(text, "text");
        MainActivityInput mainActivityInput = this.activity.get();
        if (mainActivityInput != null) {
            mainActivityInput.showGiftBadge(image, text);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.main.presenter.MainPresenterInput
    public void presentGiftForYouModal(Source source) {
        Intrinsics.checkNotNullParameter(source, "source");
        MainActivityInput mainActivityInput = this.activity.get();
        if (mainActivityInput != null) {
            mainActivityInput.displayGiftForYouModal(source);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.main.presenter.MainPresenterInput
    public void presentProfileStreak() {
        MainActivityInput mainActivityInput = this.activity.get();
        if (mainActivityInput != null) {
            mainActivityInput.displayProfileStreak();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.main.presenter.MainPresenterInput
    public void presentMainActivityRestart() {
        MainActivityInput mainActivityInput = this.activity.get();
        if (mainActivityInput != null) {
            mainActivityInput.displayMainActivityRestart();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.main.presenter.MainPresenterInput
    public void presentWordsToLearn() {
        MainActivityInput mainActivityInput = this.activity.get();
        if (mainActivityInput != null) {
            mainActivityInput.displayWordsToLearn();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.main.presenter.MainPresenterInput
    public void presentDailyWidgetUpdate() {
        MainActivityInput mainActivityInput = this.activity.get();
        if (mainActivityInput != null) {
            mainActivityInput.displayDailyWidgetUpdate();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.main.presenter.MainPresenterInput
    public void presentSuccessScreen(String successVideoUrl) {
        Intrinsics.checkNotNullParameter(successVideoUrl, "successVideoUrl");
        MainActivityInput mainActivityInput = this.activity.get();
        if (mainActivityInput != null) {
            mainActivityInput.displaySuccessScreen(successVideoUrl);
        }
    }
}
