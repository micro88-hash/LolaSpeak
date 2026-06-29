package com.lolaspeak.lolaspeak.modules.journeysettings.model;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.lolaspeak.lolaspeak.modules.journey.model.JourneyItemType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: JourneySettingsItem.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/journeysettings/model/JourneySettingsItem;", "", "itemType", "Lcom/lolaspeak/lolaspeak/modules/journey/model/JourneyItemType;", "disabled", "", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/journey/model/JourneyItemType;Z)V", "getItemType", "()Lcom/lolaspeak/lolaspeak/modules/journey/model/JourneyItemType;", "getDisabled", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class JourneySettingsItem {
    private final boolean disabled;
    private final JourneyItemType itemType;

    public static /* synthetic */ JourneySettingsItem copy$default(JourneySettingsItem journeySettingsItem, JourneyItemType journeyItemType, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            journeyItemType = journeySettingsItem.itemType;
        }
        if ((i & 2) != 0) {
            z = journeySettingsItem.disabled;
        }
        return journeySettingsItem.copy(journeyItemType, z);
    }

    /* renamed from: component1, reason: from getter */
    public final JourneyItemType getItemType() {
        return this.itemType;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getDisabled() {
        return this.disabled;
    }

    public final JourneySettingsItem copy(JourneyItemType itemType, boolean disabled) {
        Intrinsics.checkNotNullParameter(itemType, "itemType");
        return new JourneySettingsItem(itemType, disabled);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof JourneySettingsItem)) {
            return false;
        }
        JourneySettingsItem journeySettingsItem = (JourneySettingsItem) other;
        return this.itemType == journeySettingsItem.itemType && this.disabled == journeySettingsItem.disabled;
    }

    public int hashCode() {
        return (this.itemType.hashCode() * 31) + Boolean.hashCode(this.disabled);
    }

    public String toString() {
        return "JourneySettingsItem(itemType=" + this.itemType + ", disabled=" + this.disabled + ")";
    }

    public JourneySettingsItem(JourneyItemType itemType, boolean z) {
        Intrinsics.checkNotNullParameter(itemType, "itemType");
        this.itemType = itemType;
        this.disabled = z;
    }

    public final boolean getDisabled() {
        return this.disabled;
    }

    public final JourneyItemType getItemType() {
        return this.itemType;
    }
}
