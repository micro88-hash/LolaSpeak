package com.lolaspeak.lolaspeak.networking.model.familyplan;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FamilyPlanDataResponse.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003J7\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00032\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001d"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/familyplan/FamilyPlanDataResponse;", "", "available", "", "usedAmount", "", "totalAmount", "accounts", "", "Lcom/lolaspeak/lolaspeak/networking/model/familyplan/FamilyPlanAccount;", "<init>", "(ZIILjava/util/List;)V", "getAvailable", "()Z", "getUsedAmount", "()I", "getTotalAmount", "getAccounts", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "toString", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class FamilyPlanDataResponse {
    private final List<FamilyPlanAccount> accounts;
    private final boolean available;
    private final int totalAmount;
    private final int usedAmount;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FamilyPlanDataResponse copy$default(FamilyPlanDataResponse familyPlanDataResponse, boolean z, int i, int i2, List list, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            z = familyPlanDataResponse.available;
        }
        if ((i3 & 2) != 0) {
            i = familyPlanDataResponse.usedAmount;
        }
        if ((i3 & 4) != 0) {
            i2 = familyPlanDataResponse.totalAmount;
        }
        if ((i3 & 8) != 0) {
            list = familyPlanDataResponse.accounts;
        }
        return familyPlanDataResponse.copy(z, i, i2, list);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getAvailable() {
        return this.available;
    }

    /* renamed from: component2, reason: from getter */
    public final int getUsedAmount() {
        return this.usedAmount;
    }

    /* renamed from: component3, reason: from getter */
    public final int getTotalAmount() {
        return this.totalAmount;
    }

    public final List<FamilyPlanAccount> component4() {
        return this.accounts;
    }

    public final FamilyPlanDataResponse copy(boolean available, int usedAmount, int totalAmount, List<FamilyPlanAccount> accounts) {
        Intrinsics.checkNotNullParameter(accounts, "accounts");
        return new FamilyPlanDataResponse(available, usedAmount, totalAmount, accounts);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FamilyPlanDataResponse)) {
            return false;
        }
        FamilyPlanDataResponse familyPlanDataResponse = (FamilyPlanDataResponse) other;
        return this.available == familyPlanDataResponse.available && this.usedAmount == familyPlanDataResponse.usedAmount && this.totalAmount == familyPlanDataResponse.totalAmount && Intrinsics.areEqual(this.accounts, familyPlanDataResponse.accounts);
    }

    public int hashCode() {
        return (((((Boolean.hashCode(this.available) * 31) + Integer.hashCode(this.usedAmount)) * 31) + Integer.hashCode(this.totalAmount)) * 31) + this.accounts.hashCode();
    }

    public String toString() {
        return "FamilyPlanDataResponse(available=" + this.available + ", usedAmount=" + this.usedAmount + ", totalAmount=" + this.totalAmount + ", accounts=" + this.accounts + ")";
    }

    public FamilyPlanDataResponse(boolean z, int i, int i2, List<FamilyPlanAccount> accounts) {
        Intrinsics.checkNotNullParameter(accounts, "accounts");
        this.available = z;
        this.usedAmount = i;
        this.totalAmount = i2;
        this.accounts = accounts;
    }

    public final boolean getAvailable() {
        return this.available;
    }

    public final int getUsedAmount() {
        return this.usedAmount;
    }

    public final int getTotalAmount() {
        return this.totalAmount;
    }

    public final List<FamilyPlanAccount> getAccounts() {
        return this.accounts;
    }
}
