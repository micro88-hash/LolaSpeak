package com.lolaspeak.lolaspeak.modules.familyplanlist.model;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.lolaspeak.lolaspeak.networking.model.familyplan.FamilyPlanAccountState;
import kotlin.Metadata;

/* compiled from: FamilyPlanAccountIcon.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/familyplanlist/model/FamilyPlanAccountIcon;", "", "state", "Lcom/lolaspeak/lolaspeak/networking/model/familyplan/FamilyPlanAccountState;", "<init>", "(Lcom/lolaspeak/lolaspeak/networking/model/familyplan/FamilyPlanAccountState;)V", "getState", "()Lcom/lolaspeak/lolaspeak/networking/model/familyplan/FamilyPlanAccountState;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class FamilyPlanAccountIcon {
    private final FamilyPlanAccountState state;

    public static /* synthetic */ FamilyPlanAccountIcon copy$default(FamilyPlanAccountIcon familyPlanAccountIcon, FamilyPlanAccountState familyPlanAccountState, int i, Object obj) {
        if ((i & 1) != 0) {
            familyPlanAccountState = familyPlanAccountIcon.state;
        }
        return familyPlanAccountIcon.copy(familyPlanAccountState);
    }

    /* renamed from: component1, reason: from getter */
    public final FamilyPlanAccountState getState() {
        return this.state;
    }

    public final FamilyPlanAccountIcon copy(FamilyPlanAccountState state) {
        return new FamilyPlanAccountIcon(state);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof FamilyPlanAccountIcon) && this.state == ((FamilyPlanAccountIcon) other).state;
    }

    public int hashCode() {
        FamilyPlanAccountState familyPlanAccountState = this.state;
        if (familyPlanAccountState == null) {
            return 0;
        }
        return familyPlanAccountState.hashCode();
    }

    public String toString() {
        return "FamilyPlanAccountIcon(state=" + this.state + ")";
    }

    public FamilyPlanAccountIcon(FamilyPlanAccountState familyPlanAccountState) {
        this.state = familyPlanAccountState;
    }

    public final FamilyPlanAccountState getState() {
        return this.state;
    }
}
