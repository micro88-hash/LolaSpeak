package com.lolaspeak.lolaspeak.modules.appiconselector.interactor;

import com.lolaspeak.lolaspeak.modules.appiconselector.model.AppIcon;
import com.lolaspeak.lolaspeak.modules.appiconselector.model.AppIconItem;
import com.lolaspeak.lolaspeak.modules.appiconselector.model.AppIconSelectorHelper;
import com.lolaspeak.lolaspeak.modules.appiconselector.presenter.AppIconSelectorPresenterInput;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput;
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AppIconSelectorInteractor.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\b\u0010\r\u001a\u00020\u000eH\u0016J\u000e\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0002J\b\u0010\u0012\u001a\u00020\u000eH\u0016J\u0010\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u0007H\u0016J\b\u0010\u0015\u001a\u00020\u000eH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/appiconselector/interactor/AppIconSelectorInteractor;", "Lcom/lolaspeak/lolaspeak/modules/appiconselector/interactor/AppIconSelectorInteractorInput;", "presenter", "Lcom/lolaspeak/lolaspeak/modules/appiconselector/presenter/AppIconSelectorPresenterInput;", "localStorage", "Lcom/lolaspeak/lolaspeak/services/localstorage/LocalStorageInput;", "lastAvailableIconNumber", "", "mixpanelAnalytics", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/MixpanelAnalyticsInput;", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/appiconselector/presenter/AppIconSelectorPresenterInput;Lcom/lolaspeak/lolaspeak/services/localstorage/LocalStorageInput;ILcom/lolaspeak/lolaspeak/services/analytics/mixpanel/MixpanelAnalyticsInput;)V", "selectedIconId", "initialize", "", "getAppIconItems", "", "Lcom/lolaspeak/lolaspeak/modules/appiconselector/model/AppIconItem;", "applySelectedIcon", "setSelectedIconId", "iconId", "close", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class AppIconSelectorInteractor implements AppIconSelectorInteractorInput {
    private final int lastAvailableIconNumber;
    private final LocalStorageInput localStorage;
    private final MixpanelAnalyticsInput mixpanelAnalytics;
    private final AppIconSelectorPresenterInput presenter;
    private int selectedIconId;

    public AppIconSelectorInteractor(AppIconSelectorPresenterInput presenter, LocalStorageInput localStorage, int i, MixpanelAnalyticsInput mixpanelAnalytics) {
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        Intrinsics.checkNotNullParameter(localStorage, "localStorage");
        Intrinsics.checkNotNullParameter(mixpanelAnalytics, "mixpanelAnalytics");
        this.presenter = presenter;
        this.localStorage = localStorage;
        this.lastAvailableIconNumber = i;
        this.mixpanelAnalytics = mixpanelAnalytics;
        this.selectedIconId = localStorage.getCurrentIconId();
    }

    @Override // com.lolaspeak.lolaspeak.modules.appiconselector.interactor.AppIconSelectorInteractorInput
    public void initialize() {
        if (this.lastAvailableIconNumber == -1) {
            close();
        } else {
            this.presenter.presentIcons(getAppIconItems());
        }
    }

    private final List<AppIconItem> getAppIconItems() {
        List<AppIcon> availableIcons = AppIconSelectorHelper.INSTANCE.getAvailableIcons(this.lastAvailableIconNumber);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(availableIcons, 10));
        for (AppIcon appIcon : availableIcons) {
            arrayList.add(new AppIconItem(appIcon, appIcon.getId() == this.selectedIconId));
        }
        return arrayList;
    }

    @Override // com.lolaspeak.lolaspeak.modules.appiconselector.interactor.AppIconSelectorInteractorInput
    public void applySelectedIcon() {
        if (this.selectedIconId != this.localStorage.getCurrentIconId()) {
            this.localStorage.setCurrentIconId(this.selectedIconId);
            this.mixpanelAnalytics.SETTINGS_CHANGED_ICON(this.selectedIconId);
            this.presenter.presentIconChange(this.selectedIconId);
            return;
        }
        close();
    }

    @Override // com.lolaspeak.lolaspeak.modules.appiconselector.interactor.AppIconSelectorInteractorInput
    public void setSelectedIconId(int iconId) {
        this.selectedIconId = iconId;
        this.presenter.presentIcons(getAppIconItems());
    }

    @Override // com.lolaspeak.lolaspeak.modules.appiconselector.interactor.AppIconSelectorInteractorInput
    public void close() {
        this.presenter.close();
    }
}
