package com.lolaspeak.lolaspeak.modules.changelanguage.interactor;

import com.lolaspeak.lolaspeak.modules.changelanguage.presenter.ChangeLanguagePresenterInput;
import com.lolaspeak.lolaspeak.modules.languages.model.LanguagesScreenType;
import com.lolaspeak.lolaspeak.modules.languages.networking.LanguagesNetworkingInput;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput;
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;

/* compiled from: ChangeLanguageInteractor.kt */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B'\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\b\u0010\r\u001a\u00020\u000eH\u0016J\u0010\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\b\u0010\u0012\u001a\u00020\u000eH\u0016J\b\u0010\u0013\u001a\u00020\u000eH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0014\u001a\u00020\u0015X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/changelanguage/interactor/ChangeLanguageInteractor;", "Lcom/lolaspeak/lolaspeak/modules/changelanguage/interactor/ChangeLanguageInteractorInput;", "Lkotlinx/coroutines/CoroutineScope;", "presenter", "Lcom/lolaspeak/lolaspeak/modules/changelanguage/presenter/ChangeLanguagePresenterInput;", "languagesNetworking", "Lcom/lolaspeak/lolaspeak/modules/languages/networking/LanguagesNetworkingInput;", "mixpanelAnalytics", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/MixpanelAnalyticsInput;", "localStorage", "Lcom/lolaspeak/lolaspeak/services/localstorage/LocalStorageInput;", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/changelanguage/presenter/ChangeLanguagePresenterInput;Lcom/lolaspeak/lolaspeak/modules/languages/networking/LanguagesNetworkingInput;Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/MixpanelAnalyticsInput;Lcom/lolaspeak/lolaspeak/services/localstorage/LocalStorageInput;)V", "initialize", "", "requestLanguagesScreen", "screenType", "Lcom/lolaspeak/lolaspeak/modules/languages/model/LanguagesScreenType;", "deleteNativeLanguage", "close", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class ChangeLanguageInteractor implements ChangeLanguageInteractorInput, CoroutineScope {
    private final /* synthetic */ CoroutineScope $$delegate_0;
    private final LanguagesNetworkingInput languagesNetworking;
    private final LocalStorageInput localStorage;
    private final MixpanelAnalyticsInput mixpanelAnalytics;
    private final ChangeLanguagePresenterInput presenter;

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.$$delegate_0.getCoroutineContext();
    }

    public ChangeLanguageInteractor(ChangeLanguagePresenterInput presenter, LanguagesNetworkingInput languagesNetworking, MixpanelAnalyticsInput mixpanelAnalytics, LocalStorageInput localStorage) {
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        Intrinsics.checkNotNullParameter(languagesNetworking, "languagesNetworking");
        Intrinsics.checkNotNullParameter(mixpanelAnalytics, "mixpanelAnalytics");
        Intrinsics.checkNotNullParameter(localStorage, "localStorage");
        this.$$delegate_0 = CoroutineScopeKt.MainScope();
        this.presenter = presenter;
        this.languagesNetworking = languagesNetworking;
        this.mixpanelAnalytics = mixpanelAnalytics;
        this.localStorage = localStorage;
    }

    @Override // com.lolaspeak.lolaspeak.modules.changelanguage.interactor.ChangeLanguageInteractorInput
    public void initialize() {
        ChangeLanguagePresenterInput changeLanguagePresenterInput = this.presenter;
        String currentLanguage = this.localStorage.getCurrentLanguage();
        Intrinsics.checkNotNullExpressionValue(currentLanguage, "getCurrentLanguage(...)");
        String currentLanguageName = this.localStorage.getCurrentLanguageName();
        Intrinsics.checkNotNullExpressionValue(currentLanguageName, "getCurrentLanguageName(...)");
        changeLanguagePresenterInput.presentInterfaceLanguage(currentLanguage, currentLanguageName);
        ChangeLanguagePresenterInput changeLanguagePresenterInput2 = this.presenter;
        String secondLanguage = this.localStorage.getSecondLanguage();
        Intrinsics.checkNotNullExpressionValue(secondLanguage, "getSecondLanguage(...)");
        String secondLanguageName = this.localStorage.getSecondLanguageName();
        Intrinsics.checkNotNullExpressionValue(secondLanguageName, "getSecondLanguageName(...)");
        changeLanguagePresenterInput2.presentNativeLanguage(secondLanguage, secondLanguageName);
    }

    @Override // com.lolaspeak.lolaspeak.modules.changelanguage.interactor.ChangeLanguageInteractorInput
    public void requestLanguagesScreen(LanguagesScreenType screenType) {
        Intrinsics.checkNotNullParameter(screenType, "screenType");
        this.presenter.presentLanguagesScreen(screenType);
    }

    @Override // com.lolaspeak.lolaspeak.modules.changelanguage.interactor.ChangeLanguageInteractorInput
    public void deleteNativeLanguage() {
        BuildersKt.launch(this, Dispatchers.getIO(), null, new ChangeLanguageInteractor$deleteNativeLanguage$1(this, null), 2, null);
    }

    @Override // com.lolaspeak.lolaspeak.modules.changelanguage.interactor.ChangeLanguageInteractorInput
    public void close() {
        this.presenter.close();
    }
}
