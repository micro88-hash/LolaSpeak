package com.lolaspeak.lolaspeak.modules.changelanguage.router;

import android.content.Intent;
import com.lolaspeak.lolaspeak.modules.changelanguage.activity.ChangeLanguageActivity;
import com.lolaspeak.lolaspeak.modules.languages.activity.LanguagesActivity;
import com.lolaspeak.lolaspeak.modules.languages.model.LanguagesScreenType;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ChangeLanguageRouter.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000bH\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/changelanguage/router/ChangeLanguageRouter;", "Lcom/lolaspeak/lolaspeak/modules/changelanguage/router/ChangeLanguageRouterInput;", "activity", "Ljava/lang/ref/WeakReference;", "Lcom/lolaspeak/lolaspeak/modules/changelanguage/activity/ChangeLanguageActivity;", "<init>", "(Ljava/lang/ref/WeakReference;)V", "close", "", "openLanguagesScreen", "screenType", "Lcom/lolaspeak/lolaspeak/modules/languages/model/LanguagesScreenType;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class ChangeLanguageRouter implements ChangeLanguageRouterInput {
    private final WeakReference<ChangeLanguageActivity> activity;

    public ChangeLanguageRouter(WeakReference<ChangeLanguageActivity> activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
    }

    @Override // com.lolaspeak.lolaspeak.modules.changelanguage.router.ChangeLanguageRouterInput
    public void close() {
        ChangeLanguageActivity changeLanguageActivity = this.activity.get();
        if (changeLanguageActivity != null) {
            changeLanguageActivity.finish();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.changelanguage.router.ChangeLanguageRouterInput
    public void openLanguagesScreen(LanguagesScreenType screenType) {
        Intrinsics.checkNotNullParameter(screenType, "screenType");
        Intent intent = new Intent(this.activity.get(), (Class<?>) LanguagesActivity.class);
        intent.putExtra(LanguagesActivity.SCREEN_TYPE_EXTRA, screenType);
        ChangeLanguageActivity changeLanguageActivity = this.activity.get();
        if (changeLanguageActivity != null) {
            changeLanguageActivity.startActivity(intent);
        }
    }
}
