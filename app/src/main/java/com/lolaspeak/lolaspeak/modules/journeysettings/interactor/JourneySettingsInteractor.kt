package com.lolaspeak.lolaspeak.modules.journeysettings.interactor;

import com.lolaspeak.lolaspeak.modules.journey.model.JourneyItemType;
import com.lolaspeak.lolaspeak.modules.journeysettings.model.JourneySettingsItem;
import com.lolaspeak.lolaspeak.modules.journeysettings.networking.JourneySettingsNetworkingInput;
import com.lolaspeak.lolaspeak.modules.journeysettings.presenter.JourneySettingsPresenterInput;
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;

/* compiled from: JourneySettingsInteractor.kt */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B/\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\b\u0010\u001a\u001a\u00020\u001bH\u0016J\u0010\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001eH\u0016J\b\u0010\u001f\u001a\u00020\u001bH\u0016J\u0018\u0010 \u001a\u00020\u001b2\u0006\u0010!\u001a\u00020\u00172\u0006\u0010\"\u001a\u00020\u001eH\u0016J\b\u0010#\u001a\u00020\u001bH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\u00128BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0012\u0010$\u001a\u00020%X\u0096\u0005¢\u0006\u0006\u001a\u0004\b&\u0010'¨\u0006("}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/journeysettings/interactor/JourneySettingsInteractor;", "Lcom/lolaspeak/lolaspeak/modules/journeysettings/interactor/JourneySettingsInteractorInput;", "Lkotlinx/coroutines/CoroutineScope;", "presenter", "Lcom/lolaspeak/lolaspeak/modules/journeysettings/presenter/JourneySettingsPresenterInput;", "networking", "Lcom/lolaspeak/lolaspeak/modules/journeysettings/networking/JourneySettingsNetworkingInput;", "mixpanelAnalytics", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/MixpanelAnalyticsInput;", "internalAnalyticsV2", "Lcom/lolaspeak/lolaspeak/services/analytics/internal_v2/InternalAnalyticsV2;", "source", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/Source;", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/journeysettings/presenter/JourneySettingsPresenterInput;Lcom/lolaspeak/lolaspeak/modules/journeysettings/networking/JourneySettingsNetworkingInput;Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/MixpanelAnalyticsInput;Lcom/lolaspeak/lolaspeak/services/analytics/internal_v2/InternalAnalyticsV2;Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/Source;)V", "minAvailableItemTypes", "", "allItemTypes", "", "Lcom/lolaspeak/lolaspeak/modules/journey/model/JourneyItemType;", "disabledItemTypes", "", "journeySettingsItems", "Lcom/lolaspeak/lolaspeak/modules/journeysettings/model/JourneySettingsItem;", "getJourneySettingsItems", "()Ljava/util/List;", "initialize", "", "close", "withAnalyticsEvent", "", "saveJourneyItemTypes", "onItemChanged", "item", "disabled", "onMinAvailableItemTypesAlertClosed", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class JourneySettingsInteractor implements JourneySettingsInteractorInput, CoroutineScope {
    private final /* synthetic */ CoroutineScope $$delegate_0;
    private List<? extends JourneyItemType> allItemTypes;
    private List<JourneyItemType> disabledItemTypes;
    private final InternalAnalyticsV2 internalAnalyticsV2;
    private int minAvailableItemTypes;
    private final MixpanelAnalyticsInput mixpanelAnalytics;
    private final JourneySettingsNetworkingInput networking;
    private final JourneySettingsPresenterInput presenter;
    private final Source source;

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.$$delegate_0.getCoroutineContext();
    }

    public JourneySettingsInteractor(JourneySettingsPresenterInput presenter, JourneySettingsNetworkingInput networking, MixpanelAnalyticsInput mixpanelAnalytics, InternalAnalyticsV2 internalAnalyticsV2, Source source) {
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        Intrinsics.checkNotNullParameter(networking, "networking");
        Intrinsics.checkNotNullParameter(mixpanelAnalytics, "mixpanelAnalytics");
        Intrinsics.checkNotNullParameter(internalAnalyticsV2, "internalAnalyticsV2");
        Intrinsics.checkNotNullParameter(source, "source");
        this.$$delegate_0 = CoroutineScopeKt.MainScope();
        this.presenter = presenter;
        this.networking = networking;
        this.mixpanelAnalytics = mixpanelAnalytics;
        this.internalAnalyticsV2 = internalAnalyticsV2;
        this.source = source;
        this.allItemTypes = CollectionsKt.emptyList();
        this.disabledItemTypes = new ArrayList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<JourneySettingsItem> getJourneySettingsItems() {
        List<? extends JourneyItemType> list = this.allItemTypes;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (JourneyItemType journeyItemType : list) {
            arrayList.add(new JourneySettingsItem(journeyItemType, this.disabledItemTypes.contains(journeyItemType)));
        }
        return arrayList;
    }

    @Override // com.lolaspeak.lolaspeak.modules.journeysettings.interactor.JourneySettingsInteractorInput
    public void initialize() {
        BuildersKt.launch(this, Dispatchers.getIO(), null, new JourneySettingsInteractor$initialize$1(this, null), 2, null);
    }

    @Override // com.lolaspeak.lolaspeak.modules.journeysettings.interactor.JourneySettingsInteractorInput
    public void close(boolean withAnalyticsEvent) {
        if (withAnalyticsEvent) {
            this.mixpanelAnalytics.JOURNEY_SETTINGS_CLOSE_FULL_SCREEN();
        }
        this.presenter.close();
    }

    @Override // com.lolaspeak.lolaspeak.modules.journeysettings.interactor.JourneySettingsInteractorInput
    public void saveJourneyItemTypes() {
        BuildersKt.launch(this, Dispatchers.getIO(), null, new JourneySettingsInteractor$saveJourneyItemTypes$1(this, null), 2, null);
    }

    @Override // com.lolaspeak.lolaspeak.modules.journeysettings.interactor.JourneySettingsInteractorInput
    public void onItemChanged(JourneySettingsItem item, boolean disabled) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (disabled) {
            if (!this.disabledItemTypes.contains(item.getItemType())) {
                this.disabledItemTypes.add(item.getItemType());
            }
        } else {
            this.disabledItemTypes.remove(item.getItemType());
        }
        this.presenter.presentJourneySettingsItemList(getJourneySettingsItems());
        int size = this.allItemTypes.size() - this.disabledItemTypes.size();
        int i = this.minAvailableItemTypes;
        if (size < i) {
            this.presenter.presentMinAvailableItemTypesAlert(i);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.journeysettings.interactor.JourneySettingsInteractorInput
    public void onMinAvailableItemTypesAlertClosed() {
        CollectionsKt.removeLastOrNull(this.disabledItemTypes);
        this.presenter.presentJourneySettingsItemList(getJourneySettingsItems());
    }
}
