package com.lolaspeak.lolaspeak.modules.grammardetails.model;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GrammarDetailsItem.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0004\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/grammardetails/model/GrammarDetailsItem;", "", "item", "Lcom/lolaspeak/lolaspeak/services/grammardetails/model/GrammarDetailsItem;", "isExpanded", "", "<init>", "(Lcom/lolaspeak/lolaspeak/services/grammardetails/model/GrammarDetailsItem;Z)V", "getItem", "()Lcom/lolaspeak/lolaspeak/services/grammardetails/model/GrammarDetailsItem;", "()Z", "setExpanded", "(Z)V", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class GrammarDetailsItem {
    private boolean isExpanded;
    private final com.lolaspeak.lolaspeak.services.grammardetails.model.GrammarDetailsItem item;

    public static /* synthetic */ GrammarDetailsItem copy$default(GrammarDetailsItem grammarDetailsItem, com.lolaspeak.lolaspeak.services.grammardetails.model.GrammarDetailsItem grammarDetailsItem2, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            grammarDetailsItem2 = grammarDetailsItem.item;
        }
        if ((i & 2) != 0) {
            z = grammarDetailsItem.isExpanded;
        }
        return grammarDetailsItem.copy(grammarDetailsItem2, z);
    }

    /* renamed from: component1, reason: from getter */
    public final com.lolaspeak.lolaspeak.services.grammardetails.model.GrammarDetailsItem getItem() {
        return this.item;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getIsExpanded() {
        return this.isExpanded;
    }

    public final GrammarDetailsItem copy(com.lolaspeak.lolaspeak.services.grammardetails.model.GrammarDetailsItem item, boolean isExpanded) {
        Intrinsics.checkNotNullParameter(item, "item");
        return new GrammarDetailsItem(item, isExpanded);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GrammarDetailsItem)) {
            return false;
        }
        GrammarDetailsItem grammarDetailsItem = (GrammarDetailsItem) other;
        return Intrinsics.areEqual(this.item, grammarDetailsItem.item) && this.isExpanded == grammarDetailsItem.isExpanded;
    }

    public int hashCode() {
        return (this.item.hashCode() * 31) + Boolean.hashCode(this.isExpanded);
    }

    public String toString() {
        return "GrammarDetailsItem(item=" + this.item + ", isExpanded=" + this.isExpanded + ")";
    }

    public GrammarDetailsItem(com.lolaspeak.lolaspeak.services.grammardetails.model.GrammarDetailsItem item, boolean z) {
        Intrinsics.checkNotNullParameter(item, "item");
        this.item = item;
        this.isExpanded = z;
    }

    public /* synthetic */ GrammarDetailsItem(com.lolaspeak.lolaspeak.services.grammardetails.model.GrammarDetailsItem grammarDetailsItem, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(grammarDetailsItem, (i & 2) != 0 ? false : z);
    }

    public final com.lolaspeak.lolaspeak.services.grammardetails.model.GrammarDetailsItem getItem() {
        return this.item;
    }

    public final boolean isExpanded() {
        return this.isExpanded;
    }

    public final void setExpanded(boolean z) {
        this.isExpanded = z;
    }
}
