package com.lolaspeak.lolaspeak.modules.recent.model;

import androidx.media3.exoplayer.analytics.AnalyticsListener;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RecentActivityItem.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b(\b\u0086\b\u0018\u00002\u00020\u0001Bq\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\r¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0005HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\bHÆ\u0003J\t\u0010,\u001a\u00020\u0005HÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010/\u001a\u00020\rHÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\t\u00101\u001a\u00020\rHÆ\u0003Js\u00102\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\rHÆ\u0001J\u0013\u00103\u001a\u00020\r2\b\u00104\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00105\u001a\u00020\u0003HÖ\u0001J\t\u00106\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0014\"\u0004\b\u001a\u0010\u001bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u001a\u0010\t\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0016\"\u0004\b\u001f\u0010\u0018R\u001a\u0010\n\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0014\"\u0004\b!\u0010\u001bR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0016\"\u0004\b#\u0010\u0018R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010$R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0011\u0010\u0010\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b'\u0010$¨\u00067"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/recent/model/RecentActivityItem;", "", "id", "", "name", "", "nameResId", "kind", "Lcom/lolaspeak/lolaspeak/modules/recent/model/RecentActivityKind;", "header", "headerResId", "imageUrl", "isDateItem", "", "dateGroup", "Lcom/lolaspeak/lolaspeak/modules/recent/model/RecentPeriodKind;", "available", "<init>", "(ILjava/lang/String;ILcom/lolaspeak/lolaspeak/modules/recent/model/RecentActivityKind;Ljava/lang/String;ILjava/lang/String;ZLcom/lolaspeak/lolaspeak/modules/recent/model/RecentPeriodKind;Z)V", "getId", "()I", "getName", "()Ljava/lang/String;", "setName", "(Ljava/lang/String;)V", "getNameResId", "setNameResId", "(I)V", "getKind", "()Lcom/lolaspeak/lolaspeak/modules/recent/model/RecentActivityKind;", "getHeader", "setHeader", "getHeaderResId", "setHeaderResId", "getImageUrl", "setImageUrl", "()Z", "getDateGroup", "()Lcom/lolaspeak/lolaspeak/modules/recent/model/RecentPeriodKind;", "getAvailable", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "other", "hashCode", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class RecentActivityItem {
    private final boolean available;
    private final RecentPeriodKind dateGroup;
    private String header;
    private int headerResId;
    private final int id;
    private String imageUrl;
    private final boolean isDateItem;
    private final RecentActivityKind kind;
    private String name;
    private int nameResId;

    public RecentActivityItem() {
        this(0, null, 0, null, null, 0, null, false, null, false, AnalyticsListener.EVENT_DRM_KEYS_LOADED, null);
    }

    public static /* synthetic */ RecentActivityItem copy$default(RecentActivityItem recentActivityItem, int i, String str, int i2, RecentActivityKind recentActivityKind, String str2, int i3, String str3, boolean z, RecentPeriodKind recentPeriodKind, boolean z2, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = recentActivityItem.id;
        }
        if ((i4 & 2) != 0) {
            str = recentActivityItem.name;
        }
        if ((i4 & 4) != 0) {
            i2 = recentActivityItem.nameResId;
        }
        if ((i4 & 8) != 0) {
            recentActivityKind = recentActivityItem.kind;
        }
        if ((i4 & 16) != 0) {
            str2 = recentActivityItem.header;
        }
        if ((i4 & 32) != 0) {
            i3 = recentActivityItem.headerResId;
        }
        if ((i4 & 64) != 0) {
            str3 = recentActivityItem.imageUrl;
        }
        if ((i4 & 128) != 0) {
            z = recentActivityItem.isDateItem;
        }
        if ((i4 & 256) != 0) {
            recentPeriodKind = recentActivityItem.dateGroup;
        }
        if ((i4 & 512) != 0) {
            z2 = recentActivityItem.available;
        }
        RecentPeriodKind recentPeriodKind2 = recentPeriodKind;
        boolean z3 = z2;
        String str4 = str3;
        boolean z4 = z;
        String str5 = str2;
        int i5 = i3;
        return recentActivityItem.copy(i, str, i2, recentActivityKind, str5, i5, str4, z4, recentPeriodKind2, z3);
    }

    /* renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* renamed from: component10, reason: from getter */
    public final boolean getAvailable() {
        return this.available;
    }

    /* renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* renamed from: component3, reason: from getter */
    public final int getNameResId() {
        return this.nameResId;
    }

    /* renamed from: component4, reason: from getter */
    public final RecentActivityKind getKind() {
        return this.kind;
    }

    /* renamed from: component5, reason: from getter */
    public final String getHeader() {
        return this.header;
    }

    /* renamed from: component6, reason: from getter */
    public final int getHeaderResId() {
        return this.headerResId;
    }

    /* renamed from: component7, reason: from getter */
    public final String getImageUrl() {
        return this.imageUrl;
    }

    /* renamed from: component8, reason: from getter */
    public final boolean getIsDateItem() {
        return this.isDateItem;
    }

    /* renamed from: component9, reason: from getter */
    public final RecentPeriodKind getDateGroup() {
        return this.dateGroup;
    }

    public final RecentActivityItem copy(int id, String name, int nameResId, RecentActivityKind kind, String header, int headerResId, String imageUrl, boolean isDateItem, RecentPeriodKind dateGroup, boolean available) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(header, "header");
        return new RecentActivityItem(id, name, nameResId, kind, header, headerResId, imageUrl, isDateItem, dateGroup, available);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecentActivityItem)) {
            return false;
        }
        RecentActivityItem recentActivityItem = (RecentActivityItem) other;
        return this.id == recentActivityItem.id && Intrinsics.areEqual(this.name, recentActivityItem.name) && this.nameResId == recentActivityItem.nameResId && this.kind == recentActivityItem.kind && Intrinsics.areEqual(this.header, recentActivityItem.header) && this.headerResId == recentActivityItem.headerResId && Intrinsics.areEqual(this.imageUrl, recentActivityItem.imageUrl) && this.isDateItem == recentActivityItem.isDateItem && this.dateGroup == recentActivityItem.dateGroup && this.available == recentActivityItem.available;
    }

    public int hashCode() {
        int hashCode = ((((Integer.hashCode(this.id) * 31) + this.name.hashCode()) * 31) + Integer.hashCode(this.nameResId)) * 31;
        RecentActivityKind recentActivityKind = this.kind;
        int hashCode2 = (((((hashCode + (recentActivityKind == null ? 0 : recentActivityKind.hashCode())) * 31) + this.header.hashCode()) * 31) + Integer.hashCode(this.headerResId)) * 31;
        String str = this.imageUrl;
        int hashCode3 = (((hashCode2 + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.isDateItem)) * 31;
        RecentPeriodKind recentPeriodKind = this.dateGroup;
        return ((hashCode3 + (recentPeriodKind != null ? recentPeriodKind.hashCode() : 0)) * 31) + Boolean.hashCode(this.available);
    }

    public String toString() {
        return "RecentActivityItem(id=" + this.id + ", name=" + this.name + ", nameResId=" + this.nameResId + ", kind=" + this.kind + ", header=" + this.header + ", headerResId=" + this.headerResId + ", imageUrl=" + this.imageUrl + ", isDateItem=" + this.isDateItem + ", dateGroup=" + this.dateGroup + ", available=" + this.available + ")";
    }

    public RecentActivityItem(int i, String name, int i2, RecentActivityKind recentActivityKind, String header, int i3, String str, boolean z, RecentPeriodKind recentPeriodKind, boolean z2) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(header, "header");
        this.id = i;
        this.name = name;
        this.nameResId = i2;
        this.kind = recentActivityKind;
        this.header = header;
        this.headerResId = i3;
        this.imageUrl = str;
        this.isDateItem = z;
        this.dateGroup = recentPeriodKind;
        this.available = z2;
    }

    public /* synthetic */ RecentActivityItem(int i, String str, int i2, RecentActivityKind recentActivityKind, String str2, int i3, String str3, boolean z, RecentPeriodKind recentPeriodKind, boolean z2, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? 0 : i, (i4 & 2) != 0 ? "" : str, (i4 & 4) != 0 ? 0 : i2, (i4 & 8) != 0 ? null : recentActivityKind, (i4 & 16) != 0 ? "" : str2, (i4 & 32) != 0 ? 0 : i3, (i4 & 64) != 0 ? "" : str3, (i4 & 128) != 0 ? false : z, (i4 & 256) != 0 ? null : recentPeriodKind, (i4 & 512) != 0 ? false : z2);
    }

    public final int getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final void setName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.name = str;
    }

    public final int getNameResId() {
        return this.nameResId;
    }

    public final void setNameResId(int i) {
        this.nameResId = i;
    }

    public final RecentActivityKind getKind() {
        return this.kind;
    }

    public final String getHeader() {
        return this.header;
    }

    public final void setHeader(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.header = str;
    }

    public final int getHeaderResId() {
        return this.headerResId;
    }

    public final void setHeaderResId(int i) {
        this.headerResId = i;
    }

    public final String getImageUrl() {
        return this.imageUrl;
    }

    public final void setImageUrl(String str) {
        this.imageUrl = str;
    }

    public final boolean isDateItem() {
        return this.isDateItem;
    }

    public final RecentPeriodKind getDateGroup() {
        return this.dateGroup;
    }

    public final boolean getAvailable() {
        return this.available;
    }
}
