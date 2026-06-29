package com.lolaspeak.lolaspeak.networking.model.journey_v4;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.SerializedName;
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyWordsProgressRequest;
import kotlin.Metadata;

/* compiled from: JourneySectionsItemProgress.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0006HÆ\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/journey_v4/JourneySectionsItemProgress;", "", "total", "", "completed", "isCompleted", "", "<init>", "(IIZ)V", "getTotal", "()I", "getCompleted", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "toString", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class JourneySectionsItemProgress {
    private final int completed;

    @SerializedName("is_completed")
    private final boolean isCompleted;
    private final int total;

    public static /* synthetic */ JourneySectionsItemProgress copy$default(JourneySectionsItemProgress journeySectionsItemProgress, int i, int i2, boolean z, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = journeySectionsItemProgress.total;
        }
        if ((i3 & 2) != 0) {
            i2 = journeySectionsItemProgress.completed;
        }
        if ((i3 & 4) != 0) {
            z = journeySectionsItemProgress.isCompleted;
        }
        return journeySectionsItemProgress.copy(i, i2, z);
    }

    /* renamed from: component1, reason: from getter */
    public final int getTotal() {
        return this.total;
    }

    /* renamed from: component2, reason: from getter */
    public final int getCompleted() {
        return this.completed;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getIsCompleted() {
        return this.isCompleted;
    }

    public final JourneySectionsItemProgress copy(int total, int completed, boolean isCompleted) {
        return new JourneySectionsItemProgress(total, completed, isCompleted);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof JourneySectionsItemProgress)) {
            return false;
        }
        JourneySectionsItemProgress journeySectionsItemProgress = (JourneySectionsItemProgress) other;
        return this.total == journeySectionsItemProgress.total && this.completed == journeySectionsItemProgress.completed && this.isCompleted == journeySectionsItemProgress.isCompleted;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.total) * 31) + Integer.hashCode(this.completed)) * 31) + Boolean.hashCode(this.isCompleted);
    }

    public String toString() {
        return "JourneySectionsItemProgress(total=" + this.total + ", completed=" + this.completed + ", isCompleted=" + this.isCompleted + ")";
    }

    public JourneySectionsItemProgress(int i, int i2, boolean z) {
        this.total = i;
        this.completed = i2;
        this.isCompleted = z;
    }

    public final int getTotal() {
        return this.total;
    }

    public final int getCompleted() {
        return this.completed;
    }

    public final boolean isCompleted() {
        return this.isCompleted;
    }
}
