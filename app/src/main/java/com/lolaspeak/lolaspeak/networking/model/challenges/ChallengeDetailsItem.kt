package com.lolaspeak.lolaspeak.networking.model.challenges;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ChallengeDetailsItem.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u001f\b\u0086\b\u0018\u00002\u00020\u0001BM\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0006HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0006HÆ\u0003J\t\u0010$\u001a\u00020\nHÆ\u0003J\t\u0010%\u001a\u00020\fHÆ\u0003J\u0010\u0010&\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0002\u0010\u001dJd\u0010'\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000eHÆ\u0001¢\u0006\u0002\u0010(J\u0013\u0010)\u001a\u00020\f2\b\u0010*\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010+\u001a\u00020\u0006HÖ\u0001J\t\u0010,\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0011\u0010\b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\r\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b\u001c\u0010\u001d¨\u0006-"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/challenges/ChallengeDetailsItem;", "", "cover", "", "description", "id", "", "title", "position", "progress", "", "available", "", "availableAt", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;IFZLjava/lang/Long;)V", "getCover", "()Ljava/lang/String;", "getDescription", "getId", "()I", "getTitle", "getPosition", "getProgress", "()F", "getAvailable", "()Z", "getAvailableAt", "()Ljava/lang/Long;", "Ljava/lang/Long;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;IFZLjava/lang/Long;)Lcom/lolaspeak/lolaspeak/networking/model/challenges/ChallengeDetailsItem;", "equals", "other", "hashCode", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class ChallengeDetailsItem {
    private final boolean available;

    @SerializedName("available_at")
    private final Long availableAt;
    private final String cover;
    private final String description;
    private final int id;
    private final int position;
    private final float progress;
    private final String title;

    public static /* synthetic */ ChallengeDetailsItem copy$default(ChallengeDetailsItem challengeDetailsItem, String str, String str2, int i, String str3, int i2, float f, boolean z, Long l, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = challengeDetailsItem.cover;
        }
        if ((i3 & 2) != 0) {
            str2 = challengeDetailsItem.description;
        }
        if ((i3 & 4) != 0) {
            i = challengeDetailsItem.id;
        }
        if ((i3 & 8) != 0) {
            str3 = challengeDetailsItem.title;
        }
        if ((i3 & 16) != 0) {
            i2 = challengeDetailsItem.position;
        }
        if ((i3 & 32) != 0) {
            f = challengeDetailsItem.progress;
        }
        if ((i3 & 64) != 0) {
            z = challengeDetailsItem.available;
        }
        if ((i3 & 128) != 0) {
            l = challengeDetailsItem.availableAt;
        }
        boolean z2 = z;
        Long l2 = l;
        int i4 = i2;
        float f2 = f;
        return challengeDetailsItem.copy(str, str2, i, str3, i4, f2, z2, l2);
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
    public final String getTitle() {
        return this.title;
    }

    /* renamed from: component5, reason: from getter */
    public final int getPosition() {
        return this.position;
    }

    /* renamed from: component6, reason: from getter */
    public final float getProgress() {
        return this.progress;
    }

    /* renamed from: component7, reason: from getter */
    public final boolean getAvailable() {
        return this.available;
    }

    /* renamed from: component8, reason: from getter */
    public final Long getAvailableAt() {
        return this.availableAt;
    }

    public final ChallengeDetailsItem copy(String cover, String description, int id, String title, int position, float progress, boolean available, Long availableAt) {
        Intrinsics.checkNotNullParameter(title, "title");
        return new ChallengeDetailsItem(cover, description, id, title, position, progress, available, availableAt);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChallengeDetailsItem)) {
            return false;
        }
        ChallengeDetailsItem challengeDetailsItem = (ChallengeDetailsItem) other;
        return Intrinsics.areEqual(this.cover, challengeDetailsItem.cover) && Intrinsics.areEqual(this.description, challengeDetailsItem.description) && this.id == challengeDetailsItem.id && Intrinsics.areEqual(this.title, challengeDetailsItem.title) && this.position == challengeDetailsItem.position && Float.compare(this.progress, challengeDetailsItem.progress) == 0 && this.available == challengeDetailsItem.available && Intrinsics.areEqual(this.availableAt, challengeDetailsItem.availableAt);
    }

    public int hashCode() {
        String str = this.cover;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.description;
        int hashCode2 = (((((((((((hashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + Integer.hashCode(this.id)) * 31) + this.title.hashCode()) * 31) + Integer.hashCode(this.position)) * 31) + Float.hashCode(this.progress)) * 31) + Boolean.hashCode(this.available)) * 31;
        Long l = this.availableAt;
        return hashCode2 + (l != null ? l.hashCode() : 0);
    }

    public String toString() {
        return "ChallengeDetailsItem(cover=" + this.cover + ", description=" + this.description + ", id=" + this.id + ", title=" + this.title + ", position=" + this.position + ", progress=" + this.progress + ", available=" + this.available + ", availableAt=" + this.availableAt + ")";
    }

    public ChallengeDetailsItem(String str, String str2, int i, String title, int i2, float f, boolean z, Long l) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.cover = str;
        this.description = str2;
        this.id = i;
        this.title = title;
        this.position = i2;
        this.progress = f;
        this.available = z;
        this.availableAt = l;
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

    public final String getTitle() {
        return this.title;
    }

    public final int getPosition() {
        return this.position;
    }

    public final float getProgress() {
        return this.progress;
    }

    public final boolean getAvailable() {
        return this.available;
    }

    public final Long getAvailableAt() {
        return this.availableAt;
    }
}
