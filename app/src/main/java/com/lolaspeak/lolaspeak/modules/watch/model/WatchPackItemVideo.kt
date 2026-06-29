package com.lolaspeak.lolaspeak.modules.watch.model;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WatchPackItemVideo.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b$\b\u0086\b\u0018\u00002\u00020\u0001Ba\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0006\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\f\u0012\b\b\u0002\u0010\u000f\u001a\u00020\f\u0012\u0006\u0010\u0010\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0006HÆ\u0003J\t\u0010(\u001a\u00020\u0006HÆ\u0003J\t\u0010)\u001a\u00020\tHÆ\u0003J\t\u0010*\u001a\u00020\u0006HÆ\u0003J\t\u0010+\u001a\u00020\fHÆ\u0003J\t\u0010,\u001a\u00020\fHÆ\u0003J\t\u0010-\u001a\u00020\fHÆ\u0003J\t\u0010.\u001a\u00020\fHÆ\u0003J\t\u0010/\u001a\u00020\u0011HÆ\u0003Jw\u00100\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\f2\b\b\u0002\u0010\u0010\u001a\u00020\u0011HÆ\u0001J\u0013\u00101\u001a\u00020\f2\b\u00102\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00103\u001a\u00020\u0003HÖ\u0001J\t\u00104\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\n\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0018R\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001a\u0010\r\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u001d\"\u0004\b \u0010\u001fR\u001a\u0010\u000e\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u001d\"\u0004\b!\u0010\u001fR\u001a\u0010\u000f\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u001d\"\u0004\b\"\u0010\u001fR\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$¨\u00065"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/watch/model/WatchPackItemVideo;", "", "tipId", "", "packId", "name", "", "coverImage", "coverShape", "Lcom/lolaspeak/lolaspeak/modules/watch/model/WatchPackItemCoverShape;", "duration", "isCompleted", "", "isViewed", "isAvailable", "isSeeMoreItem", "type", "Lcom/lolaspeak/lolaspeak/modules/watch/model/WatchPackItemType;", "<init>", "(IILjava/lang/String;Ljava/lang/String;Lcom/lolaspeak/lolaspeak/modules/watch/model/WatchPackItemCoverShape;Ljava/lang/String;ZZZZLcom/lolaspeak/lolaspeak/modules/watch/model/WatchPackItemType;)V", "getTipId", "()I", "getPackId", "getName", "()Ljava/lang/String;", "getCoverImage", "getCoverShape", "()Lcom/lolaspeak/lolaspeak/modules/watch/model/WatchPackItemCoverShape;", "getDuration", "()Z", "setCompleted", "(Z)V", "setViewed", "setAvailable", "setSeeMoreItem", "getType", "()Lcom/lolaspeak/lolaspeak/modules/watch/model/WatchPackItemType;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", "other", "hashCode", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class WatchPackItemVideo {
    private final String coverImage;
    private final WatchPackItemCoverShape coverShape;
    private final String duration;
    private boolean isAvailable;
    private boolean isCompleted;
    private boolean isSeeMoreItem;
    private boolean isViewed;
    private final String name;
    private final int packId;
    private final int tipId;
    private final WatchPackItemType type;

    public static /* synthetic */ WatchPackItemVideo copy$default(WatchPackItemVideo watchPackItemVideo, int i, int i2, String str, String str2, WatchPackItemCoverShape watchPackItemCoverShape, String str3, boolean z, boolean z2, boolean z3, boolean z4, WatchPackItemType watchPackItemType, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = watchPackItemVideo.tipId;
        }
        if ((i3 & 2) != 0) {
            i2 = watchPackItemVideo.packId;
        }
        if ((i3 & 4) != 0) {
            str = watchPackItemVideo.name;
        }
        if ((i3 & 8) != 0) {
            str2 = watchPackItemVideo.coverImage;
        }
        if ((i3 & 16) != 0) {
            watchPackItemCoverShape = watchPackItemVideo.coverShape;
        }
        if ((i3 & 32) != 0) {
            str3 = watchPackItemVideo.duration;
        }
        if ((i3 & 64) != 0) {
            z = watchPackItemVideo.isCompleted;
        }
        if ((i3 & 128) != 0) {
            z2 = watchPackItemVideo.isViewed;
        }
        if ((i3 & 256) != 0) {
            z3 = watchPackItemVideo.isAvailable;
        }
        if ((i3 & 512) != 0) {
            z4 = watchPackItemVideo.isSeeMoreItem;
        }
        if ((i3 & 1024) != 0) {
            watchPackItemType = watchPackItemVideo.type;
        }
        boolean z5 = z4;
        WatchPackItemType watchPackItemType2 = watchPackItemType;
        boolean z6 = z2;
        boolean z7 = z3;
        String str4 = str3;
        boolean z8 = z;
        WatchPackItemCoverShape watchPackItemCoverShape2 = watchPackItemCoverShape;
        String str5 = str;
        return watchPackItemVideo.copy(i, i2, str5, str2, watchPackItemCoverShape2, str4, z8, z6, z7, z5, watchPackItemType2);
    }

    /* renamed from: component1, reason: from getter */
    public final int getTipId() {
        return this.tipId;
    }

    /* renamed from: component10, reason: from getter */
    public final boolean getIsSeeMoreItem() {
        return this.isSeeMoreItem;
    }

    /* renamed from: component11, reason: from getter */
    public final WatchPackItemType getType() {
        return this.type;
    }

    /* renamed from: component2, reason: from getter */
    public final int getPackId() {
        return this.packId;
    }

    /* renamed from: component3, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* renamed from: component4, reason: from getter */
    public final String getCoverImage() {
        return this.coverImage;
    }

    /* renamed from: component5, reason: from getter */
    public final WatchPackItemCoverShape getCoverShape() {
        return this.coverShape;
    }

    /* renamed from: component6, reason: from getter */
    public final String getDuration() {
        return this.duration;
    }

    /* renamed from: component7, reason: from getter */
    public final boolean getIsCompleted() {
        return this.isCompleted;
    }

    /* renamed from: component8, reason: from getter */
    public final boolean getIsViewed() {
        return this.isViewed;
    }

    /* renamed from: component9, reason: from getter */
    public final boolean getIsAvailable() {
        return this.isAvailable;
    }

    public final WatchPackItemVideo copy(int tipId, int packId, String name, String coverImage, WatchPackItemCoverShape coverShape, String duration, boolean isCompleted, boolean isViewed, boolean isAvailable, boolean isSeeMoreItem, WatchPackItemType type) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(coverImage, "coverImage");
        Intrinsics.checkNotNullParameter(coverShape, "coverShape");
        Intrinsics.checkNotNullParameter(duration, "duration");
        Intrinsics.checkNotNullParameter(type, "type");
        return new WatchPackItemVideo(tipId, packId, name, coverImage, coverShape, duration, isCompleted, isViewed, isAvailable, isSeeMoreItem, type);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WatchPackItemVideo)) {
            return false;
        }
        WatchPackItemVideo watchPackItemVideo = (WatchPackItemVideo) other;
        return this.tipId == watchPackItemVideo.tipId && this.packId == watchPackItemVideo.packId && Intrinsics.areEqual(this.name, watchPackItemVideo.name) && Intrinsics.areEqual(this.coverImage, watchPackItemVideo.coverImage) && this.coverShape == watchPackItemVideo.coverShape && Intrinsics.areEqual(this.duration, watchPackItemVideo.duration) && this.isCompleted == watchPackItemVideo.isCompleted && this.isViewed == watchPackItemVideo.isViewed && this.isAvailable == watchPackItemVideo.isAvailable && this.isSeeMoreItem == watchPackItemVideo.isSeeMoreItem && this.type == watchPackItemVideo.type;
    }

    public int hashCode() {
        return (((((((((((((((((((Integer.hashCode(this.tipId) * 31) + Integer.hashCode(this.packId)) * 31) + this.name.hashCode()) * 31) + this.coverImage.hashCode()) * 31) + this.coverShape.hashCode()) * 31) + this.duration.hashCode()) * 31) + Boolean.hashCode(this.isCompleted)) * 31) + Boolean.hashCode(this.isViewed)) * 31) + Boolean.hashCode(this.isAvailable)) * 31) + Boolean.hashCode(this.isSeeMoreItem)) * 31) + this.type.hashCode();
    }

    public String toString() {
        return "WatchPackItemVideo(tipId=" + this.tipId + ", packId=" + this.packId + ", name=" + this.name + ", coverImage=" + this.coverImage + ", coverShape=" + this.coverShape + ", duration=" + this.duration + ", isCompleted=" + this.isCompleted + ", isViewed=" + this.isViewed + ", isAvailable=" + this.isAvailable + ", isSeeMoreItem=" + this.isSeeMoreItem + ", type=" + this.type + ")";
    }

    public WatchPackItemVideo(int i, int i2, String name, String coverImage, WatchPackItemCoverShape coverShape, String duration, boolean z, boolean z2, boolean z3, boolean z4, WatchPackItemType type) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(coverImage, "coverImage");
        Intrinsics.checkNotNullParameter(coverShape, "coverShape");
        Intrinsics.checkNotNullParameter(duration, "duration");
        Intrinsics.checkNotNullParameter(type, "type");
        this.tipId = i;
        this.packId = i2;
        this.name = name;
        this.coverImage = coverImage;
        this.coverShape = coverShape;
        this.duration = duration;
        this.isCompleted = z;
        this.isViewed = z2;
        this.isAvailable = z3;
        this.isSeeMoreItem = z4;
        this.type = type;
    }

    public /* synthetic */ WatchPackItemVideo(int i, int i2, String str, String str2, WatchPackItemCoverShape watchPackItemCoverShape, String str3, boolean z, boolean z2, boolean z3, boolean z4, WatchPackItemType watchPackItemType, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, i2, str, str2, watchPackItemCoverShape, str3, z, z2, z3, (i3 & 512) != 0 ? false : z4, watchPackItemType);
    }

    public final int getTipId() {
        return this.tipId;
    }

    public final int getPackId() {
        return this.packId;
    }

    public final String getName() {
        return this.name;
    }

    public final String getCoverImage() {
        return this.coverImage;
    }

    public final WatchPackItemCoverShape getCoverShape() {
        return this.coverShape;
    }

    public final String getDuration() {
        return this.duration;
    }

    public final boolean isCompleted() {
        return this.isCompleted;
    }

    public final void setCompleted(boolean z) {
        this.isCompleted = z;
    }

    public final boolean isViewed() {
        return this.isViewed;
    }

    public final void setViewed(boolean z) {
        this.isViewed = z;
    }

    public final boolean isAvailable() {
        return this.isAvailable;
    }

    public final void setAvailable(boolean z) {
        this.isAvailable = z;
    }

    public final boolean isSeeMoreItem() {
        return this.isSeeMoreItem;
    }

    public final void setSeeMoreItem(boolean z) {
        this.isSeeMoreItem = z;
    }

    public final WatchPackItemType getType() {
        return this.type;
    }
}
