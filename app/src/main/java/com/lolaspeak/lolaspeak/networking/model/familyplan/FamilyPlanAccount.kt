package com.lolaspeak.lolaspeak.networking.model.familyplan;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FamilyPlanAccount.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/familyplan/FamilyPlanAccount;", "", "id", "", "email", "", "state", "Lcom/lolaspeak/lolaspeak/networking/model/familyplan/FamilyPlanAccountState;", "<init>", "(ILjava/lang/String;Lcom/lolaspeak/lolaspeak/networking/model/familyplan/FamilyPlanAccountState;)V", "getId", "()I", "getEmail", "()Ljava/lang/String;", "getState", "()Lcom/lolaspeak/lolaspeak/networking/model/familyplan/FamilyPlanAccountState;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class FamilyPlanAccount {
    private final String email;
    private final int id;
    private final FamilyPlanAccountState state;

    public static /* synthetic */ FamilyPlanAccount copy$default(FamilyPlanAccount familyPlanAccount, int i, String str, FamilyPlanAccountState familyPlanAccountState, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = familyPlanAccount.id;
        }
        if ((i2 & 2) != 0) {
            str = familyPlanAccount.email;
        }
        if ((i2 & 4) != 0) {
            familyPlanAccountState = familyPlanAccount.state;
        }
        return familyPlanAccount.copy(i, str, familyPlanAccountState);
    }

    /* renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* renamed from: component2, reason: from getter */
    public final String getEmail() {
        return this.email;
    }

    /* renamed from: component3, reason: from getter */
    public final FamilyPlanAccountState getState() {
        return this.state;
    }

    public final FamilyPlanAccount copy(int id, String email, FamilyPlanAccountState state) {
        Intrinsics.checkNotNullParameter(email, "email");
        Intrinsics.checkNotNullParameter(state, "state");
        return new FamilyPlanAccount(id, email, state);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FamilyPlanAccount)) {
            return false;
        }
        FamilyPlanAccount familyPlanAccount = (FamilyPlanAccount) other;
        return this.id == familyPlanAccount.id && Intrinsics.areEqual(this.email, familyPlanAccount.email) && this.state == familyPlanAccount.state;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.id) * 31) + this.email.hashCode()) * 31) + this.state.hashCode();
    }

    public String toString() {
        return "FamilyPlanAccount(id=" + this.id + ", email=" + this.email + ", state=" + this.state + ")";
    }

    public FamilyPlanAccount(int i, String email, FamilyPlanAccountState state) {
        Intrinsics.checkNotNullParameter(email, "email");
        Intrinsics.checkNotNullParameter(state, "state");
        this.id = i;
        this.email = email;
        this.state = state;
    }

    public final int getId() {
        return this.id;
    }

    public final String getEmail() {
        return this.email;
    }

    public final FamilyPlanAccountState getState() {
        return this.state;
    }
}
