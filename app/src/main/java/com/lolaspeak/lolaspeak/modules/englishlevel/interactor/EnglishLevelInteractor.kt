package com.lolaspeak.lolaspeak.modules.englishlevel.interactor;

import com.lolaspeak.lolaspeak.modules.englishlevel.model.EnglishLevelDetails;
import com.lolaspeak.lolaspeak.modules.englishlevel.model.EnglishLevelItem;
import com.lolaspeak.lolaspeak.modules.englishlevel.networking.EnglishLevelNetworkingInput;
import com.lolaspeak.lolaspeak.modules.englishlevel.presenter.EnglishLevelPresenterInput;
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.EnglishLevel;
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2Input;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;

/* compiled from: EnglishLevelInteractor.kt */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B1\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eJ\b\u0010\u0010\u001a\u00020\u0011H\u0016J\b\u0010\u0012\u001a\u00020\u0011H\u0002J\b\u0010\u0013\u001a\u00020\u0011H\u0016J\u0010\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\fH\u0016J\b\u0010\u0015\u001a\u00020\u0011H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0016\u001a\u00020\u0017X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/englishlevel/interactor/EnglishLevelInteractor;", "Lcom/lolaspeak/lolaspeak/modules/englishlevel/interactor/EnglishLevelInteractorInput;", "Lkotlinx/coroutines/CoroutineScope;", "presenter", "Lcom/lolaspeak/lolaspeak/modules/englishlevel/presenter/EnglishLevelPresenterInput;", "networking", "Lcom/lolaspeak/lolaspeak/modules/englishlevel/networking/EnglishLevelNetworkingInput;", "mixpanelAnalytics", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/MixpanelAnalyticsInput;", "internalAnalyticsV2", "Lcom/lolaspeak/lolaspeak/services/analytics/internal_v2/InternalAnalyticsV2Input;", "currentEnglishLevel", "Lcom/lolaspeak/lolaspeak/modules/firstlaunch/model/EnglishLevel;", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/englishlevel/presenter/EnglishLevelPresenterInput;Lcom/lolaspeak/lolaspeak/modules/englishlevel/networking/EnglishLevelNetworkingInput;Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/MixpanelAnalyticsInput;Lcom/lolaspeak/lolaspeak/services/analytics/internal_v2/InternalAnalyticsV2Input;Lcom/lolaspeak/lolaspeak/modules/firstlaunch/model/EnglishLevel;)V", "selectedEnglishLevel", "initialize", "", "showEnglishLevelList", "requestToClose", "selectEnglishLevel", "applySelectedEnglishLevel", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class EnglishLevelInteractor implements EnglishLevelInteractorInput, CoroutineScope {
    private final /* synthetic */ CoroutineScope $$delegate_0;
    private EnglishLevel currentEnglishLevel;
    private final InternalAnalyticsV2Input internalAnalyticsV2;
    private final MixpanelAnalyticsInput mixpanelAnalytics;
    private final EnglishLevelNetworkingInput networking;
    private final EnglishLevelPresenterInput presenter;
    private EnglishLevel selectedEnglishLevel;

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.$$delegate_0.getCoroutineContext();
    }

    public EnglishLevelInteractor(EnglishLevelPresenterInput presenter, EnglishLevelNetworkingInput networking, MixpanelAnalyticsInput mixpanelAnalytics, InternalAnalyticsV2Input internalAnalyticsV2, EnglishLevel englishLevel) {
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        Intrinsics.checkNotNullParameter(networking, "networking");
        Intrinsics.checkNotNullParameter(mixpanelAnalytics, "mixpanelAnalytics");
        Intrinsics.checkNotNullParameter(internalAnalyticsV2, "internalAnalyticsV2");
        this.$$delegate_0 = CoroutineScopeKt.MainScope();
        this.presenter = presenter;
        this.networking = networking;
        this.mixpanelAnalytics = mixpanelAnalytics;
        this.internalAnalyticsV2 = internalAnalyticsV2;
        this.currentEnglishLevel = englishLevel;
        this.selectedEnglishLevel = englishLevel;
    }

    @Override // com.lolaspeak.lolaspeak.modules.englishlevel.interactor.EnglishLevelInteractorInput
    public void initialize() {
        showEnglishLevelList();
        if (this.currentEnglishLevel == null) {
            BuildersKt.launch(this, Dispatchers.getIO(), null, new EnglishLevelInteractor$initialize$1(this, null), 2, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showEnglishLevelList() {
        EnumEntries<EnglishLevel> entries = EnglishLevel.getEntries();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(entries, 10));
        for (EnglishLevel englishLevel : entries) {
            arrayList.add(new EnglishLevelItem(englishLevel, englishLevel == this.selectedEnglishLevel));
        }
        this.presenter.presentEnglishLevelItems(arrayList);
    }

    @Override // com.lolaspeak.lolaspeak.modules.englishlevel.interactor.EnglishLevelInteractorInput
    public void requestToClose() {
        this.presenter.close();
    }

    @Override // com.lolaspeak.lolaspeak.modules.englishlevel.interactor.EnglishLevelInteractorInput
    public void selectEnglishLevel(EnglishLevel selectedEnglishLevel) {
        Intrinsics.checkNotNullParameter(selectedEnglishLevel, "selectedEnglishLevel");
        this.selectedEnglishLevel = selectedEnglishLevel;
        showEnglishLevelList();
    }

    @Override // com.lolaspeak.lolaspeak.modules.englishlevel.interactor.EnglishLevelInteractorInput
    public void applySelectedEnglishLevel() {
        EnglishLevel englishLevel;
        EnglishLevel englishLevel2 = this.selectedEnglishLevel;
        if (englishLevel2 != null && (englishLevel = this.currentEnglishLevel) != null && englishLevel2 != englishLevel) {
            EnglishLevelPresenterInput englishLevelPresenterInput = this.presenter;
            Intrinsics.checkNotNull(englishLevel2);
            englishLevelPresenterInput.presentActivityResult(englishLevel2);
            EnglishLevelPresenterInput englishLevelPresenterInput2 = this.presenter;
            EnglishLevel englishLevel3 = this.currentEnglishLevel;
            Intrinsics.checkNotNull(englishLevel3);
            EnglishLevel englishLevel4 = this.selectedEnglishLevel;
            Intrinsics.checkNotNull(englishLevel4);
            englishLevelPresenterInput2.presentDetailsScreen(new EnglishLevelDetails(englishLevel3, englishLevel4));
            BuildersKt.launch(this, Dispatchers.getIO(), null, new EnglishLevelInteractor$applySelectedEnglishLevel$1(this, null), 2, null);
            this.mixpanelAnalytics.SETTINGS_LEVEL_SELECTED(String.valueOf(this.selectedEnglishLevel));
            return;
        }
        requestToClose();
    }
}
