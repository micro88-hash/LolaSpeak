package com.lolaspeak.lolaspeak.networking.model.challenges;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ChallengeListItem.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u001a\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001d\u001a\u00020\nHÆ\u0003J\t\u0010\u001e\u001a\u00020\nHÆ\u0003JS\u0010\u001f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\nHÆ\u0001J\u0013\u0010 \u001a\u00020\n2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020\u0006HÖ\u0001J\t\u0010#\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0011\u0010\b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u000b\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016¨\u0006$"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/challenges/ChallengeListItem;", "", "cover", "", "description", "id", "", "name", "position", "started", "", "available", "<init>", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;IZZ)V", "getCover", "()Ljava/lang/String;", "getDescription", "getId", "()I", "getName", "getPosition", "getStarted", "()Z", "getAvailable", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class ChallengeListItem {
    private final boolean available;
    private final String cover;
    private final String description;
    private final int id;
    private final String name;
    private final int position;
    private final boolean started;

    public static /* synthetic */ ChallengeListItem copy$default(ChallengeListItem challengeListItem, String str, String str2, int i, String str3, int i2, boolean z, boolean z2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = challengeListItem.cover;
        }
        if ((i3 & 2) != 0) {
            str2 = challengeListItem.description;
        }
        if ((i3 & 4) != 0) {
            i = challengeListItem.id;
        }
        if ((i3 & 8) != 0) {
            str3 = challengeListItem.name;
        }
        if ((i3 & 16) != 0) {
            i2 = challengeListItem.position;
        }
        if ((i3 & 32) != 0) {
            z = challengeListItem.started;
        }
        if ((i3 & 64) != 0) {
            z2 = challengeListItem.available;
        }
        boolean z3 = z;
        boolean z4 = z2;
        int i4 = i2;
        int i5 = i;
        return challengeListItem.copy(str, str2, i5, str3, i4, z3, z4);
    }

    /* renamed from: component1, reason: from getter */
    public final String getCover() {
        return this.cover;
    }

    /* renamed from: component2, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* renamed from: component3, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* renamed from: component4, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* renamed from: component5, reason: from getter */
    public final int getPosition() {
        return this.position;
    }

    /* renamed from: component6, reason: from getter */
    public final boolean getStarted() {
        return this.started;
    }

    /* renamed from: component7, reason: from getter */
    public final boolean getAvailable() {
        return this.available;
    }

    public final ChallengeListItem copy(String cover, String description, int id, String name, int position, boolean started, boolean available) {
        Intrinsics.checkNotNullParameter(name, "name");
        return new ChallengeListItem(cover, description, id, name, position, started, available);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChallengeListItem)) {
            return false;
        }
        ChallengeListItem challengeListItem = (ChallengeListItem) other;
        return Intrinsics.areEqual(this.cover, challengeListItem.cover) && Intrinsics.areEqual(this.description, challengeListItem.description) && this.id == challengeListItem.id && Intrinsics.areEqual(this.name, challengeListItem.name) && this.position == challengeListItem.position && this.started == challengeListItem.started && this.available == challengeListItem.available;
    }

    public int hashCode() {
        String str = this.cover;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.description;
        return ((((((((((hashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + Integer.hashCode(this.id)) * 31) + this.name.hashCode()) * 31) + Integer.hashCode(this.position)) * 31) + Boolean.hashCode(this.started)) * 31) + Boolean.hashCode(this.available);
    }

    public String toString() {
        return "ChallengeListItem(cover=" + this.cover + ", description=" + this.description + ", id=" + this.id + ", name=" + this.name + ", position=" + this.position + ", started=" + this.started + ", available=" + this.available + ")";
    }

    public ChallengeListItem(String str, String str2, int i, String name, int i2, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.cover = str;
        this.description = str2;
        this.id = i;
        this.name = name;
        this.position = i2;
        this.started = z;
        this.available = z2;
    }

    public final String getCover() {
        return this.cover;
    }

    public final String getDescription() {
        return this.description;
    }

    public final int getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final int getPosition() {
        return this.position;
    }

    public final boolean getStarted() {
        return this.started;
    }

    public final boolean getAvailable() {
        return this.available;
    }
}
