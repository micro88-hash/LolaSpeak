package com.lolaspeak.lolaspeak.modules.paywall.router;

import android.content.Intent;
import android.net.Uri;
import com.lolaspeak.lolaspeak.BuildConfig;
import com.lolaspeak.lolaspeak.modules.languages.activity.LanguagesActivity;
import com.lolaspeak.lolaspeak.modules.languages.model.LanguagesScreenType;
import com.lolaspeak.lolaspeak.modules.paywall.activity.PaywallActivity;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PaywallRouter.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\t\u001a\u00020\bH\u0016J\b\u0010\n\u001a\u00020\bH\u0016J\b\u0010\u000b\u001a\u00020\bH\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/paywall/router/PaywallRouter;", "Lcom/lolaspeak/lolaspeak/modules/paywall/router/PaywallRouterInput;", "activity", "Ljava/lang/ref/WeakReference;", "Lcom/lolaspeak/lolaspeak/modules/paywall/activity/PaywallActivity;", "<init>", "(Ljava/lang/ref/WeakReference;)V", "closeActivity", "", "openTermsAndConditions", "openPrivacyPolicy", "openLanguagesActivity", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class PaywallRouter implements PaywallRouterInput {
    private final WeakReference<PaywallActivity> activity;

    public PaywallRouter(WeakReference<PaywallActivity> activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
    }

    @Override // com.lolaspeak.lolaspeak.modules.paywall.router.PaywallRouterInput
    public void closeActivity() {
        PaywallActivity paywallActivity = this.activity.get();
        if (paywallActivity != null) {
            paywallActivity.finish();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.paywall.router.PaywallRouterInput
    public void openTermsAndConditions() {
        PaywallActivity paywallActivity = this.activity.get();
        if (paywallActivity != null) {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(BuildConfig.TERMS_LINK));
            if (intent.resolveActivity(paywallActivity.getPackageManager()) != null) {
                paywallActivity.startActivity(intent);
            }
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.paywall.router.PaywallRouterInput
    public void openPrivacyPolicy() {
        PaywallActivity paywallActivity = this.activity.get();
        if (paywallActivity != null) {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("https://lolaspeak.com/privacy"));
            if (intent.resolveActivity(paywallActivity.getPackageManager()) != null) {
                paywallActivity.startActivity(intent);
            }
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.paywall.router.PaywallRouterInput
    public void openLanguagesActivity() {
        PaywallActivity paywallActivity = this.activity.get();
        if (paywallActivity != null) {
            Intent intent = new Intent(paywallActivity, (Class<?>) LanguagesActivity.class);
            intent.putExtra(LanguagesActivity.SCREEN_TYPE_EXTRA, LanguagesScreenType.FIRST_LAUNCH);
            paywallActivity.startActivity(intent);
        }
    }
}
