package com.lolaspeak.lolaspeak.networking.model.studybuddy;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import kotlin.Metadata;

/* compiled from: StudyBuddyIsAvailableResponse.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/studybuddy/StudyBuddyIsAvailableResponse;", "", "available", "", "<init>", "(Z)V", "getAvailable", "()Z", "component1", "copy", "equals", "other", "hashCode", "", "toString", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class StudyBuddyIsAvailableResponse {
    private final boolean available;

    public static /* synthetic */ StudyBuddyIsAvailableResponse copy$default(StudyBuddyIsAvailableResponse studyBuddyIsAvailableResponse, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = studyBuddyIsAvailableResponse.available;
        }
        return studyBuddyIsAvailableResponse.copy(z);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getAvailable() {
        return this.available;
    }

    public final StudyBuddyIsAvailableResponse copy(boolean available) {
        return new StudyBuddyIsAvailableResponse(available);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof StudyBuddyIsAvailableResponse) && this.available == ((StudyBuddyIsAvailableResponse) other).available;
    }

    public int hashCode() {
        return Boolean.hashCode(this.available);
    }

    public String toString() {
        return "StudyBuddyIsAvailableResponse(available=" + this.available + ")";
    }

    public StudyBuddyIsAvailableResponse(boolean z) {
        this.available = z;
    }

    public final boolean getAvailable() {
        return this.available;
    }
}
