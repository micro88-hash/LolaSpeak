package com.lolaspeak.lolaspeak.networking.model.watchpacks;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.SerializedName;
import io.sentry.protocol.Mechanism;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WatchPackData.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u001e\b\u0086\b\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\bHÆ\u0003J\u000f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0005HÆ\u0003Ja\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010%\u001a\u00020\b2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020\u0003HÖ\u0001J\t\u0010(\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0016\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0016R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0016\u0010\f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0012R\u0016\u0010\r\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0012R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0014¨\u0006)"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/watchpacks/WatchPackData;", "", "id", "", "title", "", "coverShape", "isWholeCollection", "", "items", "", "Lcom/lolaspeak/lolaspeak/networking/model/watchpacks/WatchVideoPreview;", "completedCount", "totalCount", "meta", "<init>", "(ILjava/lang/String;Ljava/lang/String;ZLjava/util/List;IILjava/lang/String;)V", "getId", "()I", "getTitle", "()Ljava/lang/String;", "getCoverShape", "()Z", "getItems", "()Ljava/util/List;", "getCompletedCount", "getTotalCount", "getMeta", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class WatchPackData {

    @SerializedName("completed_count")
    private final int completedCount;

    @SerializedName("cover_shape")
    private final String coverShape;
    private final int id;

    @SerializedName("is_whole_collection")
    private final boolean isWholeCollection;
    private final List<WatchVideoPreview> items;
    private final String meta;
    private final String title;

    @SerializedName("total_count")
    private final int totalCount;

    public static /* synthetic */ WatchPackData copy$default(WatchPackData watchPackData, int i, String str, String str2, boolean z, List list, int i2, int i3, String str3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = watchPackData.id;
        }
        if ((i4 & 2) != 0) {
            str = watchPackData.title;
        }
        if ((i4 & 4) != 0) {
            str2 = watchPackData.coverShape;
        }
        if ((i4 & 8) != 0) {
            z = watchPackData.isWholeCollection;
        }
        if ((i4 & 16) != 0) {
            list = watchPackData.items;
        }
        if ((i4 & 32) != 0) {
            i2 = watchPackData.completedCount;
        }
        if ((i4 & 64) != 0) {
            i3 = watchPackData.totalCount;
        }
        if ((i4 & 128) != 0) {
            str3 = watchPackData.meta;
        }
        int i5 = i3;
        String str4 = str3;
        List list2 = list;
        int i6 = i2;
        return watchPackData.copy(i, str, str2, z, list2, i6, i5, str4);
    }

    /* renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* renamed from: component3, reason: from getter */
    public final String getCoverShape() {
        return this.coverShape;
    }

    /* renamed from: component4, reason: from getter */
    public final boolean getIsWholeCollection() {
        return this.isWholeCollection;
    }

    public final List<WatchVideoPreview> component5() {
        return this.items;
    }

    /* renamed from: component6, reason: from getter */
    public final int getCompletedCount() {
        return this.completedCount;
    }

    /* renamed from: component7, reason: from getter */
    public final int getTotalCount() {
        return this.totalCount;
    }

    /* renamed from: component8, reason: from getter */
    public final String getMeta() {
        return this.meta;
    }

    public final WatchPackData copy(int id, String title, String coverShape, boolean isWholeCollection, List<WatchVideoPreview> items, int completedCount, int totalCount, String meta) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(coverShape, "coverShape");
        Intrinsics.checkNotNullParameter(items, "items");
        return new WatchPackData(id, title, coverShape, isWholeCollection, items, completedCount, totalCount, meta);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WatchPackData)) {
            return false;
        }
        WatchPackData watchPackData = (WatchPackData) other;
        return this.id == watchPackData.id && Intrinsics.areEqual(this.title, watchPackData.title) && Intrinsics.areEqual(this.coverShape, watchPackData.coverShape) && this.isWholeCollection == watchPackData.isWholeCollection && Intrinsics.areEqual(this.items, watchPackData.items) && this.completedCount == watchPackData.completedCount && this.totalCount == watchPackData.totalCount && Intrinsics.areEqual(this.meta, watchPackData.meta);
    }

    public int hashCode() {
        int hashCode = ((((((((((((Integer.hashCode(this.id) * 31) + this.title.hashCode()) * 31) + this.coverShape.hashCode()) * 31) + Boolean.hashCode(this.isWholeCollection)) * 31) + this.items.hashCode()) * 31) + Integer.hashCode(this.completedCount)) * 31) + Integer.hashCode(this.totalCount)) * 31;
        String str = this.meta;
        return hashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "WatchPackData(id=" + this.id + ", title=" + this.title + ", coverShape=" + this.coverShape + ", isWholeCollection=" + this.isWholeCollection + ", items=" + this.items + ", completedCount=" + this.completedCount + ", totalCount=" + this.totalCount + ", meta=" + this.meta + ")";
    }

    public WatchPackData(int i, String title, String coverShape, boolean z, List<WatchVideoPreview> items, int i2, int i3, String str) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(coverShape, "coverShape");
        Intrinsics.checkNotNullParameter(items, "items");
        this.id = i;
        this.title = title;
        this.coverShape = coverShape;
        this.isWholeCollection = z;
        this.items = items;
        this.completedCount = i2;
        this.totalCount = i3;
        this.meta = str;
    }

    public final int getId() {
        return this.id;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getCoverShape() {
        return this.coverShape;
    }

    public final boolean isWholeCollection() {
        return this.isWholeCollection;
    }

    public final List<WatchVideoPreview> getItems() {
        return this.items;
    }

    public final int getCompletedCount() {
        return this.completedCount;
    }

    public final int getTotalCount() {
        return this.totalCount;
    }

    public final String getMeta() {
        return this.meta;
    }
}
