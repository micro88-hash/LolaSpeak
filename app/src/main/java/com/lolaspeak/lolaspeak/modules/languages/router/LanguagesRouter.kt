package com.lolaspeak.lolaspeak.modules.languages.router;

import android.content.Intent;
import android.content.pm.PackageManager;
import com.lolaspeak.lolaspeak.modules.languages.activity.LanguagesActivity;
import com.lolaspeak.lolaspeak.modules.main.activity.MainActivity;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LanguagesRouter.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u000b\u001a\u00020\bH\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/languages/router/LanguagesRouter;", "Lcom/lolaspeak/lolaspeak/modules/languages/router/LanguagesRouterInput;", "activity", "Ljava/lang/ref/WeakReference;", "Lcom/lolaspeak/lolaspeak/modules/languages/activity/LanguagesActivity;", "<init>", "(Ljava/lang/ref/WeakReference;)V", "openMainActivity", "", "isFirstStart", "", "close", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class LanguagesRouter implements LanguagesRouterInput {
    private final WeakReference<LanguagesActivity> activity;

    public LanguagesRouter(WeakReference<LanguagesActivity> activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
    }

    @Override // com.lolaspeak.lolaspeak.modules.languages.router.LanguagesRouterInput
    public void openMainActivity(boolean isFirstStart) {
        LanguagesActivity languagesActivity = this.activity.get();
        if (languagesActivity != null) {
            if (!isFirstStart) {
                languagesActivity.finishAffinity();
            }
            try {
                PackageManager packageManager = languagesActivity.getPackageManager();
                Intent launchIntentForPackage = packageManager != null ? packageManager.getLaunchIntentForPackage(languagesActivity.getPackageName()) : null;
                if (launchIntentForPackage != null) {
                    launchIntentForPackage.putExtra(MainActivity.OPENED_FROM_ONBOARDING_LANGUAGES_EXTRA, isFirstStart);
                    languagesActivity.startActivity(launchIntentForPackage);
                }
            } catch (Exception unused) {
            }
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.languages.router.LanguagesRouterInput
    public void close() {
        LanguagesActivity languagesActivity = this.activity.get();
        if (languagesActivity != null) {
            languagesActivity.finish();
        }
    }
}
