package com.lolaspeak.lolaspeak.modules.universalfeedback.model;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import io.sentry.clientreport.DiscardedEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: UserComplaintReasonItem.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0004\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/universalfeedback/model/UserComplaintReasonItem;", "", "reason", "Lcom/lolaspeak/lolaspeak/modules/universalfeedback/model/UserComplaintReason;", "isSelected", "", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/universalfeedback/model/UserComplaintReason;Z)V", "getReason", "()Lcom/lolaspeak/lolaspeak/modules/universalfeedback/model/UserComplaintReason;", "()Z", "setSelected", "(Z)V", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class UserComplaintReasonItem {
    private boolean isSelected;
    private final UserComplaintReason reason;

    public static /* synthetic */ UserComplaintReasonItem copy$default(UserComplaintReasonItem userComplaintReasonItem, UserComplaintReason userComplaintReason, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            userComplaintReason = userComplaintReasonItem.reason;
        }
        if ((i & 2) != 0) {
            z = userComplaintReasonItem.isSelected;
        }
        return userComplaintReasonItem.copy(userComplaintReason, z);
    }

    /* renamed from: component1, reason: from getter */
    public final UserComplaintReason getReason() {
        return this.reason;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getIsSelected() {
        return this.isSelected;
    }

    public final UserComplaintReasonItem copy(UserComplaintReason reason, boolean isSelected) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        return new UserComplaintReasonItem(reason, isSelected);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserComplaintReasonItem)) {
            return false;
        }
        UserComplaintReasonItem userComplaintReasonItem = (UserComplaintReasonItem) other;
        return this.reason == userComplaintReasonItem.reason && this.isSelected == userComplaintReasonItem.isSelected;
    }

    public int hashCode() {
        return (this.reason.hashCode() * 31) + Boolean.hashCode(this.isSelected);
    }

    public String toString() {
        return "UserComplaintReasonItem(reason=" + this.reason + ", isSelected=" + this.isSelected + ")";
    }

    public UserComplaintReasonItem(UserComplaintReason reason, boolean z) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.reason = reason;
        this.isSelected = z;
    }

    public final UserComplaintReason getReason() {
        return this.reason;
    }

    public final boolean isSelected() {
        return this.isSelected;
    }

    public final void setSelected(boolean z) {
        this.isSelected = z;
    }
}
