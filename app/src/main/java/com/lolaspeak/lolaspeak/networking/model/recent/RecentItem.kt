package com.lolaspeak.lolaspeak.networking.model.recent;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RecentItem.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0019\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\bHÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u000bHÆ\u0003JO\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0013\u0010 \u001a\u00020\u000b2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020\bHÖ\u0001J\t\u0010#\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0016\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0016\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006$"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/recent/RecentItem;", "", "kindOfRecent", "", "cover", "title", "secondaryTitle", "itemId", "", "dateTime", "available", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Z)V", "getKindOfRecent", "()Ljava/lang/String;", "getCover", "getTitle", "getSecondaryTitle", "getItemId", "()I", "getDateTime", "getAvailable", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class RecentItem {
    private final boolean available;
    private final String cover;

    @SerializedName("date_time")
    private final String dateTime;

    @SerializedName(FirebaseAnalytics.Param.ITEM_ID)
    private final int itemId;

    @SerializedName("kind_of_recent")
    private final String kindOfRecent;

    @SerializedName("secondary_title")
    private final String secondaryTitle;
    private final String title;

    public static /* synthetic */ RecentItem copy$default(RecentItem recentItem, String str, String str2, String str3, String str4, int i, String str5, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = recentItem.kindOfRecent;
        }
        if ((i2 & 2) != 0) {
            str2 = recentItem.cover;
        }
        if ((i2 & 4) != 0) {
            str3 = recentItem.title;
        }
        if ((i2 & 8) != 0) {
            str4 = recentItem.secondaryTitle;
        }
        if ((i2 & 16) != 0) {
            i = recentItem.itemId;
        }
        if ((i2 & 32) != 0) {
            str5 = recentItem.dateTime;
        }
        if ((i2 & 64) != 0) {
            z = recentItem.available;
        }
        String str6 = str5;
        boolean z2 = z;
        int i3 = i;
        String str7 = str3;
        return recentItem.copy(str, str2, str7, str4, i3, str6, z2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getKindOfRecent() {
        return this.kindOfRecent;
    }

    /* renamed from: component2, reason: from getter */
    public final String getCover() {
        return this.cover;
    }

    /* renamed from: component3, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* renamed from: component4, reason: from getter */
    public final String getSecondaryTitle() {
        return this.secondaryTitle;
    }

    /* renamed from: component5, reason: from getter */
    public final int getItemId() {
        return this.itemId;
    }

    /* renamed from: component6, reason: from getter */
    public final String getDateTime() {
        return this.dateTime;
    }

    /* renamed from: component7, reason: from getter */
    public final boolean getAvailable() {
        return this.available;
    }

    public final RecentItem copy(String kindOfRecent, String cover, String title, String secondaryTitle, int itemId, String dateTime, boolean available) {
        Intrinsics.checkNotNullParameter(kindOfRecent, "kindOfRecent");
        Intrinsics.checkNotNullParameter(cover, "cover");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(secondaryTitle, "secondaryTitle");
        Intrinsics.checkNotNullParameter(dateTime, "dateTime");
        return new RecentItem(kindOfRecent, cover, title, secondaryTitle, itemId, dateTime, available);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecentItem)) {
            return false;
        }
        RecentItem recentItem = (RecentItem) other;
        return Intrinsics.areEqual(this.kindOfRecent, recentItem.kindOfRecent) && Intrinsics.areEqual(this.cover, recentItem.cover) && Intrinsics.areEqual(this.title, recentItem.title) && Intrinsics.areEqual(this.secondaryTitle, recentItem.secondaryTitle) && this.itemId == recentItem.itemId && Intrinsics.areEqual(this.dateTime, recentItem.dateTime) && this.available == recentItem.available;
    }

    public int hashCode() {
        return (((((((((((this.kindOfRecent.hashCode() * 31) + this.cover.hashCode()) * 31) + this.title.hashCode()) * 31) + this.secondaryTitle.hashCode()) * 31) + Integer.hashCode(this.itemId)) * 31) + this.dateTime.hashCode()) * 31) + Boolean.hashCode(this.available);
    }

    public String toString() {
        return "RecentItem(kindOfRecent=" + this.kindOfRecent + ", cover=" + this.cover + ", title=" + this.title + ", secondaryTitle=" + this.secondaryTitle + ", itemId=" + this.itemId + ", dateTime=" + this.dateTime + ", available=" + this.available + ")";
    }

    public RecentItem(String kindOfRecent, String cover, String title, String secondaryTitle, int i, String dateTime, boolean z) {
        Intrinsics.checkNotNullParameter(kindOfRecent, "kindOfRecent");
        Intrinsics.checkNotNullParameter(cover, "cover");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(secondaryTitle, "secondaryTitle");
        Intrinsics.checkNotNullParameter(dateTime, "dateTime");
        this.kindOfRecent = kindOfRecent;
        this.cover = cover;
        this.title = title;
        this.secondaryTitle = secondaryTitle;
        this.itemId = i;
        this.dateTime = dateTime;
        this.available = z;
    }

    public final String getKindOfRecent() {
        return this.kindOfRecent;
    }

    public final String getCover() {
        return this.cover;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getSecondaryTitle() {
        return this.secondaryTitle;
    }

    public final int getItemId() {
        return this.itemId;
    }

    public final String getDateTime() {
        return this.dateTime;
    }

    public final boolean getAvailable() {
        return this.available;
    }
}
