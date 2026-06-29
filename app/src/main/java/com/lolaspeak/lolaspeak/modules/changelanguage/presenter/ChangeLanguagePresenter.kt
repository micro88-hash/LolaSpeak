package com.lolaspeak.lolaspeak.modules.changelanguage.presenter;

import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.lolaspeak.lolaspeak.modules.changelanguage.activity.ChangeLanguageActivityInput;
import com.lolaspeak.lolaspeak.modules.languages.model.LanguagesScreenType;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ChangeLanguagePresenter.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0018\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016J\u0018\u0010\u0010\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/changelanguage/presenter/ChangeLanguagePresenter;", "Lcom/lolaspeak/lolaspeak/modules/changelanguage/presenter/ChangeLanguagePresenterInput;", "activity", "Ljava/lang/ref/WeakReference;", "Lcom/lolaspeak/lolaspeak/modules/changelanguage/activity/ChangeLanguageActivityInput;", "<init>", "(Ljava/lang/ref/WeakReference;)V", "close", "", "presentLanguagesScreen", "screenType", "Lcom/lolaspeak/lolaspeak/modules/languages/model/LanguagesScreenType;", "presentInterfaceLanguage", "languageCode", "", "languageName", "presentNativeLanguage", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class ChangeLanguagePresenter implements ChangeLanguagePresenterInput {
    private final WeakReference<ChangeLanguageActivityInput> activity;

    public ChangeLanguagePresenter(WeakReference<ChangeLanguageActivityInput> activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
    }

    @Override // com.lolaspeak.lolaspeak.modules.changelanguage.presenter.ChangeLanguagePresenterInput
    public void close() {
        ChangeLanguageActivityInput changeLanguageActivityInput = this.activity.get();
        if (changeLanguageActivityInput != null) {
            changeLanguageActivityInput.close();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.changelanguage.presenter.ChangeLanguagePresenterInput
    public void presentLanguagesScreen(LanguagesScreenType screenType) {
        Intrinsics.checkNotNullParameter(screenType, "screenType");
        ChangeLanguageActivityInput changeLanguageActivityInput = this.activity.get();
        if (changeLanguageActivityInput != null) {
            changeLanguageActivityInput.displayLanguagesScreen(screenType);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.changelanguage.presenter.ChangeLanguagePresenterInput
    public void presentInterfaceLanguage(String languageCode, String languageName) {
        Intrinsics.checkNotNullParameter(languageCode, "languageCode");
        Intrinsics.checkNotNullParameter(languageName, "languageName");
        ChangeLanguageActivityInput changeLanguageActivityInput = this.activity.get();
        if (changeLanguageActivityInput != null) {
            changeLanguageActivityInput.displayInterfaceLanguage(languageCode, languageName);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.changelanguage.presenter.ChangeLanguagePresenterInput
    public void presentNativeLanguage(String languageCode, String languageName) {
        Intrinsics.checkNotNullParameter(languageCode, "languageCode");
        Intrinsics.checkNotNullParameter(languageName, "languageName");
        ChangeLanguageActivityInput changeLanguageActivityInput = this.activity.get();
        if (changeLanguageActivityInput != null) {
            changeLanguageActivityInput.displayNativeLanguage(languageCode, languageName);
        }
    }
}
