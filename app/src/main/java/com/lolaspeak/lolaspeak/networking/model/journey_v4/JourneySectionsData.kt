package com.lolaspeak.lolaspeak.networking.model.journey_v4;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.SerializedName;
import com.lolaspeak.lolaspeak.networking.model.journey.JourneySection;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: JourneySectionsData.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J)\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/journey_v4/JourneySectionsData;", "", "currentSection", "Lcom/lolaspeak/lolaspeak/networking/model/journey/JourneySection;", "nextSection", "Lcom/lolaspeak/lolaspeak/networking/model/journey_v4/JourneyNextSection;", "itemTypesDisablingAllowed", "", "<init>", "(Lcom/lolaspeak/lolaspeak/networking/model/journey/JourneySection;Lcom/lolaspeak/lolaspeak/networking/model/journey_v4/JourneyNextSection;Z)V", "getCurrentSection", "()Lcom/lolaspeak/lolaspeak/networking/model/journey/JourneySection;", "getNextSection", "()Lcom/lolaspeak/lolaspeak/networking/model/journey_v4/JourneyNextSection;", "getItemTypesDisablingAllowed", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class JourneySectionsData {

    @SerializedName("current_section")
    private final JourneySection currentSection;

    @SerializedName("disable_items_allowed")
    private final boolean itemTypesDisablingAllowed;

    @SerializedName("next_section")
    private final JourneyNextSection nextSection;

    public static /* synthetic */ JourneySectionsData copy$default(JourneySectionsData journeySectionsData, JourneySection journeySection, JourneyNextSection journeyNextSection, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            journeySection = journeySectionsData.currentSection;
        }
        if ((i & 2) != 0) {
            journeyNextSection = journeySectionsData.nextSection;
        }
        if ((i & 4) != 0) {
            z = journeySectionsData.itemTypesDisablingAllowed;
        }
        return journeySectionsData.copy(journeySection, journeyNextSection, z);
    }

    /* renamed from: component1, reason: from getter */
    public final JourneySection getCurrentSection() {
        return this.currentSection;
    }

    /* renamed from: component2, reason: from getter */
    public final JourneyNextSection getNextSection() {
        return this.nextSection;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getItemTypesDisablingAllowed() {
        return this.itemTypesDisablingAllowed;
    }

    public final JourneySectionsData copy(JourneySection currentSection, JourneyNextSection nextSection, boolean itemTypesDisablingAllowed) {
        Intrinsics.checkNotNullParameter(currentSection, "currentSection");
        return new JourneySectionsData(currentSection, nextSection, itemTypesDisablingAllowed);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof JourneySectionsData)) {
            return false;
        }
        JourneySectionsData journeySectionsData = (JourneySectionsData) other;
        return Intrinsics.areEqual(this.currentSection, journeySectionsData.currentSection) && Intrinsics.areEqual(this.nextSection, journeySectionsData.nextSection) && this.itemTypesDisablingAllowed == journeySectionsData.itemTypesDisablingAllowed;
    }

    public int hashCode() {
        int hashCode = this.currentSection.hashCode() * 31;
        JourneyNextSection journeyNextSection = this.nextSection;
        return ((hashCode + (journeyNextSection == null ? 0 : journeyNextSection.hashCode())) * 31) + Boolean.hashCode(this.itemTypesDisablingAllowed);
    }

    public String toString() {
        return "JourneySectionsData(currentSection=" + this.currentSection + ", nextSection=" + this.nextSection + ", itemTypesDisablingAllowed=" + this.itemTypesDisablingAllowed + ")";
    }

    public JourneySectionsData(JourneySection currentSection, JourneyNextSection journeyNextSection, boolean z) {
        Intrinsics.checkNotNullParameter(currentSection, "currentSection");
        this.currentSection = currentSection;
        this.nextSection = journeyNextSection;
        this.itemTypesDisablingAllowed = z;
    }

    public final JourneySection getCurrentSection() {
        return this.currentSection;
    }

    public final JourneyNextSection getNextSection() {
        return this.nextSection;
    }

    public final boolean getItemTypesDisablingAllowed() {
        return this.itemTypesDisablingAllowed;
    }
}
