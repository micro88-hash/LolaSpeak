package com.lolaspeak.lolaspeak.modules.appiconselector.model;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AppIconItem.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/appiconselector/model/AppIconItem;", "", "appIcon", "Lcom/lolaspeak/lolaspeak/modules/appiconselector/model/AppIcon;", "isSelected", "", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/appiconselector/model/AppIcon;Z)V", "getAppIcon", "()Lcom/lolaspeak/lolaspeak/modules/appiconselector/model/AppIcon;", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class AppIconItem {
    private final AppIcon appIcon;
    private final boolean isSelected;

    public static /* synthetic */ AppIconItem copy$default(AppIconItem appIconItem, AppIcon appIcon, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            appIcon = appIconItem.appIcon;
        }
        if ((i & 2) != 0) {
            z = appIconItem.isSelected;
        }
        return appIconItem.copy(appIcon, z);
    }

    /* renamed from: component1, reason: from getter */
    public final AppIcon getAppIcon() {
        return this.appIcon;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getIsSelected() {
        return this.isSelected;
    }

    public final AppIconItem copy(AppIcon appIcon, boolean isSelected) {
        Intrinsics.checkNotNullParameter(appIcon, "appIcon");
        return new AppIconItem(appIcon, isSelected);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AppIconItem)) {
            return false;
        }
        AppIconItem appIconItem = (AppIconItem) other;
        return Intrinsics.areEqual(this.appIcon, appIconItem.appIcon) && this.isSelected == appIconItem.isSelected;
    }

    public int hashCode() {
        return (this.appIcon.hashCode() * 31) + Boolean.hashCode(this.isSelected);
    }

    public String toString() {
        return "AppIconItem(appIcon=" + this.appIcon + ", isSelected=" + this.isSelected + ")";
    }

    public AppIconItem(AppIcon appIcon, boolean z) {
        Intrinsics.checkNotNullParameter(appIcon, "appIcon");
        this.appIcon = appIcon;
        this.isSelected = z;
    }

    public final AppIcon getAppIcon() {
        return this.appIcon;
    }

    public final boolean isSelected() {
        return this.isSelected;
    }
}
