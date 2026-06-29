package com.lolaspeak.lolaspeak.modules.languages.interactor;

import com.lolaspeak.lolaspeak.modules.firstlaunch.model.FirstLaunchListItem;
import com.lolaspeak.lolaspeak.modules.languages.model.LanguagesScreenType;
import com.lolaspeak.lolaspeak.modules.languages.networking.LanguagesNetworkingInput;
import com.lolaspeak.lolaspeak.modules.languages.presenter.LanguagesPresenterInput;
import com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalyticsInput;
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2Input;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput;
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;

/* compiled from: LanguagesInteractor.kt */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002BG\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\u0016\u0010\u001b\u001a\u00020\u001c2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eH\u0016J\u0016\u0010 \u001a\u00020\u001c2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eH\u0002J\u0010\u0010!\u001a\u00020\u001c2\u0006\u0010\"\u001a\u00020\u0017H\u0016J\b\u0010#\u001a\u00020\u001cH\u0016J\b\u0010$\u001a\u00020\u001cH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010%\u001a\u00020&X\u0096\u0005¢\u0006\u0006\u001a\u0004\b'\u0010(¨\u0006)"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/languages/interactor/LanguagesInteractor;", "Lcom/lolaspeak/lolaspeak/modules/languages/interactor/LanguagesInteractorInput;", "Lkotlinx/coroutines/CoroutineScope;", "presenter", "Lcom/lolaspeak/lolaspeak/modules/languages/presenter/LanguagesPresenterInput;", "languagesNetworking", "Lcom/lolaspeak/lolaspeak/modules/languages/networking/LanguagesNetworkingInput;", "internalAnalytics", "Lcom/lolaspeak/lolaspeak/services/analytics/internal/InternalAnalyticsInput;", "internalAnalyticsV2", "Lcom/lolaspeak/lolaspeak/services/analytics/internal_v2/InternalAnalyticsV2Input;", "mixpanelAnalytics", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/MixpanelAnalyticsInput;", "localStorage", "Lcom/lolaspeak/lolaspeak/services/localstorage/LocalStorageInput;", "screenType", "Lcom/lolaspeak/lolaspeak/modules/languages/model/LanguagesScreenType;", "showSkip", "", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/languages/presenter/LanguagesPresenterInput;Lcom/lolaspeak/lolaspeak/modules/languages/networking/LanguagesNetworkingInput;Lcom/lolaspeak/lolaspeak/services/analytics/internal/InternalAnalyticsInput;Lcom/lolaspeak/lolaspeak/services/analytics/internal_v2/InternalAnalyticsV2Input;Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/MixpanelAnalyticsInput;Lcom/lolaspeak/lolaspeak/services/localstorage/LocalStorageInput;Lcom/lolaspeak/lolaspeak/modules/languages/model/LanguagesScreenType;Z)V", "languageList", "", "Lcom/lolaspeak/lolaspeak/modules/firstlaunch/model/FirstLaunchListItem;", "currentLanguageItem", "savingInProgress", "Ljava/util/concurrent/atomic/AtomicBoolean;", "initialize", "", "userLanguages", "", "", "prepareInitialData", "chooseLanguage", "item", "requestApply", "requestClose", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class LanguagesInteractor implements LanguagesInteractorInput, CoroutineScope {
    private final /* synthetic */ CoroutineScope $$delegate_0;
    private FirstLaunchListItem currentLanguageItem;
    private final InternalAnalyticsInput internalAnalytics;
    private final InternalAnalyticsV2Input internalAnalyticsV2;
    private List<FirstLaunchListItem> languageList;
    private final LanguagesNetworkingInput languagesNetworking;
    private final LocalStorageInput localStorage;
    private final MixpanelAnalyticsInput mixpanelAnalytics;
    private final LanguagesPresenterInput presenter;
    private final AtomicBoolean savingInProgress;
    private final LanguagesScreenType screenType;
    private final boolean showSkip;

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.$$delegate_0.getCoroutineContext();
    }

    public LanguagesInteractor(LanguagesPresenterInput presenter, LanguagesNetworkingInput languagesNetworking, InternalAnalyticsInput internalAnalytics, InternalAnalyticsV2Input internalAnalyticsV2, MixpanelAnalyticsInput mixpanelAnalytics, LocalStorageInput localStorage, LanguagesScreenType screenType, boolean z) {
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        Intrinsics.checkNotNullParameter(languagesNetworking, "languagesNetworking");
        Intrinsics.checkNotNullParameter(internalAnalytics, "internalAnalytics");
        Intrinsics.checkNotNullParameter(internalAnalyticsV2, "internalAnalyticsV2");
        Intrinsics.checkNotNullParameter(mixpanelAnalytics, "mixpanelAnalytics");
        Intrinsics.checkNotNullParameter(localStorage, "localStorage");
        Intrinsics.checkNotNullParameter(screenType, "screenType");
        this.$$delegate_0 = CoroutineScopeKt.MainScope();
        this.presenter = presenter;
        this.languagesNetworking = languagesNetworking;
        this.internalAnalytics = internalAnalytics;
        this.internalAnalyticsV2 = internalAnalyticsV2;
        this.mixpanelAnalytics = mixpanelAnalytics;
        this.localStorage = localStorage;
        this.screenType = screenType;
        this.showSkip = z;
        this.languageList = new ArrayList();
        this.savingInProgress = new AtomicBoolean(false);
    }

    @Override // com.lolaspeak.lolaspeak.modules.languages.interactor.LanguagesInteractorInput
    public void initialize(List<String> userLanguages) {
        Intrinsics.checkNotNullParameter(userLanguages, "userLanguages");
        prepareInitialData(userLanguages);
    }

    private final void prepareInitialData(List<String> userLanguages) {
        this.presenter.presentSkipButtonState(this.showSkip);
        this.presenter.presentHeadersAndList(this.screenType);
        BuildersKt.launch(this, Dispatchers.getIO(), null, new LanguagesInteractor$prepareInitialData$1(this, userLanguages, null), 2, null);
    }

    @Override // com.lolaspeak.lolaspeak.modules.languages.interactor.LanguagesInteractorInput
    public void chooseLanguage(FirstLaunchListItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        this.currentLanguageItem = item;
        List<FirstLaunchListItem> list = this.languageList;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (FirstLaunchListItem firstLaunchListItem : list) {
            arrayList.add(FirstLaunchListItem.copy$default(firstLaunchListItem, 0, null, null, 0, Intrinsics.areEqual(firstLaunchListItem.getValue(), item.getValue()), null, 0, false, false, false, 1007, null));
        }
        this.languageList = CollectionsKt.toMutableList((Collection) arrayList);
        this.presenter.presentContinueButtonEnabledState(this.currentLanguageItem != null);
        this.presenter.presentLanguages(this.languageList);
    }

    @Override // com.lolaspeak.lolaspeak.modules.languages.interactor.LanguagesInteractorInput
    public void requestApply() {
        FirstLaunchListItem firstLaunchListItem;
        if (this.savingInProgress.get() || (firstLaunchListItem = this.currentLanguageItem) == null) {
            return;
        }
        boolean z = this.screenType == LanguagesScreenType.FIRST_LAUNCH;
        LanguagesInteractor languagesInteractor = this;
        BuildersKt.launch(languagesInteractor, Dispatchers.getIO(), null, new LanguagesInteractor$requestApply$1(z, this, firstLaunchListItem, null), 2, null);
        BuildersKt.launch(languagesInteractor, Dispatchers.getIO(), null, new LanguagesInteractor$requestApply$2(this, firstLaunchListItem, z, null), 2, null);
    }

    @Override // com.lolaspeak.lolaspeak.modules.languages.interactor.LanguagesInteractorInput
    public void requestClose() {
        this.presenter.close();
    }
}
