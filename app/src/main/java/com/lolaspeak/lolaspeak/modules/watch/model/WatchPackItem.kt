package com.lolaspeak.lolaspeak.modules.watch.model;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.lolaspeak.lolaspeak.networking.model.youtubevideo.YoutubeVideo;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WatchPackItem.kt */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b#\b\u0086\b\u0018\u0000 42\u00020\u0001:\u00014BY\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0013\u0010\u0014B\u0019\b\u0016\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0003¢\u0006\u0004\b\u0013\u0010\u0016J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0005HÆ\u0003J\t\u0010(\u001a\u00020\u0007HÆ\u0003J\t\u0010)\u001a\u00020\tHÆ\u0003J\u000f\u0010*\u001a\b\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0010HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0012HÆ\u0003Jk\u0010/\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÆ\u0001J\u0013\u00100\u001a\u00020\t2\b\u00101\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00102\u001a\u00020\u0003HÖ\u0001J\t\u00103\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u001dR\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0018R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0018R\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%¨\u00065"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/watch/model/WatchPackItem;", "", "id", "", "name", "", "coverShape", "Lcom/lolaspeak/lolaspeak/modules/watch/model/WatchPackItemCoverShape;", "isWholeCollection", "", "videos", "", "Lcom/lolaspeak/lolaspeak/modules/watch/model/WatchPackItemVideo;", "completedCount", "totalCount", "type", "Lcom/lolaspeak/lolaspeak/modules/watch/model/WatchPackItemType;", "youtubeVideo", "Lcom/lolaspeak/lolaspeak/networking/model/youtubevideo/YoutubeVideo;", "<init>", "(ILjava/lang/String;Lcom/lolaspeak/lolaspeak/modules/watch/model/WatchPackItemCoverShape;ZLjava/util/List;IILcom/lolaspeak/lolaspeak/modules/watch/model/WatchPackItemType;Lcom/lolaspeak/lolaspeak/networking/model/youtubevideo/YoutubeVideo;)V", "youtubeVideosCount", "(Lcom/lolaspeak/lolaspeak/networking/model/youtubevideo/YoutubeVideo;I)V", "getId", "()I", "getName", "()Ljava/lang/String;", "getCoverShape", "()Lcom/lolaspeak/lolaspeak/modules/watch/model/WatchPackItemCoverShape;", "()Z", "getVideos", "()Ljava/util/List;", "getCompletedCount", "getTotalCount", "getType", "()Lcom/lolaspeak/lolaspeak/modules/watch/model/WatchPackItemType;", "getYoutubeVideo", "()Lcom/lolaspeak/lolaspeak/networking/model/youtubevideo/YoutubeVideo;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "toString", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class WatchPackItem {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String ITEM_COVER_SHAPE_SQUARED = "SQUARED";
    private static final String ITEM_TYPE_GIFTS = "GIFTS";
    private final int completedCount;
    private final WatchPackItemCoverShape coverShape;
    private final int id;
    private final boolean isWholeCollection;
    private final String name;
    private final int totalCount;
    private final WatchPackItemType type;
    private final List<WatchPackItemVideo> videos;
    private final YoutubeVideo youtubeVideo;

    public static /* synthetic */ WatchPackItem copy$default(WatchPackItem watchPackItem, int i, String str, WatchPackItemCoverShape watchPackItemCoverShape, boolean z, List list, int i2, int i3, WatchPackItemType watchPackItemType, YoutubeVideo youtubeVideo, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = watchPackItem.id;
        }
        if ((i4 & 2) != 0) {
            str = watchPackItem.name;
        }
        if ((i4 & 4) != 0) {
            watchPackItemCoverShape = watchPackItem.coverShape;
        }
        if ((i4 & 8) != 0) {
            z = watchPackItem.isWholeCollection;
        }
        if ((i4 & 16) != 0) {
            list = watchPackItem.videos;
        }
        if ((i4 & 32) != 0) {
            i2 = watchPackItem.completedCount;
        }
        if ((i4 & 64) != 0) {
            i3 = watchPackItem.totalCount;
        }
        if ((i4 & 128) != 0) {
            watchPackItemType = watchPackItem.type;
        }
        if ((i4 & 256) != 0) {
            youtubeVideo = watchPackItem.youtubeVideo;
        }
        WatchPackItemType watchPackItemType2 = watchPackItemType;
        YoutubeVideo youtubeVideo2 = youtubeVideo;
        int i5 = i2;
        int i6 = i3;
        List list2 = list;
        WatchPackItemCoverShape watchPackItemCoverShape2 = watchPackItemCoverShape;
        return watchPackItem.copy(i, str, watchPackItemCoverShape2, z, list2, i5, i6, watchPackItemType2, youtubeVideo2);
    }

    /* renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* renamed from: component3, reason: from getter */
    public final WatchPackItemCoverShape getCoverShape() {
        return this.coverShape;
    }

    /* renamed from: component4, reason: from getter */
    public final boolean getIsWholeCollection() {
        return this.isWholeCollection;
    }

    public final List<WatchPackItemVideo> component5() {
        return this.videos;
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
    public final WatchPackItemType getType() {
        return this.type;
    }

    /* renamed from: component9, reason: from getter */
    public final YoutubeVideo getYoutubeVideo() {
        return this.youtubeVideo;
    }

    public final WatchPackItem copy(int id, String name, WatchPackItemCoverShape coverShape, boolean isWholeCollection, List<WatchPackItemVideo> videos, int completedCount, int totalCount, WatchPackItemType type, YoutubeVideo youtubeVideo) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(coverShape, "coverShape");
        Intrinsics.checkNotNullParameter(videos, "videos");
        Intrinsics.checkNotNullParameter(type, "type");
        return new WatchPackItem(id, name, coverShape, isWholeCollection, videos, completedCount, totalCount, type, youtubeVideo);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WatchPackItem)) {
            return false;
        }
        WatchPackItem watchPackItem = (WatchPackItem) other;
        return this.id == watchPackItem.id && Intrinsics.areEqual(this.name, watchPackItem.name) && this.coverShape == watchPackItem.coverShape && this.isWholeCollection == watchPackItem.isWholeCollection && Intrinsics.areEqual(this.videos, watchPackItem.videos) && this.completedCount == watchPackItem.completedCount && this.totalCount == watchPackItem.totalCount && this.type == watchPackItem.type && Intrinsics.areEqual(this.youtubeVideo, watchPackItem.youtubeVideo);
    }

    public int hashCode() {
        int hashCode = ((((((((((((((Integer.hashCode(this.id) * 31) + this.name.hashCode()) * 31) + this.coverShape.hashCode()) * 31) + Boolean.hashCode(this.isWholeCollection)) * 31) + this.videos.hashCode()) * 31) + Integer.hashCode(this.completedCount)) * 31) + Integer.hashCode(this.totalCount)) * 31) + this.type.hashCode()) * 31;
        YoutubeVideo youtubeVideo = this.youtubeVideo;
        return hashCode + (youtubeVideo == null ? 0 : youtubeVideo.hashCode());
    }

    public String toString() {
        return "WatchPackItem(id=" + this.id + ", name=" + this.name + ", coverShape=" + this.coverShape + ", isWholeCollection=" + this.isWholeCollection + ", videos=" + this.videos + ", completedCount=" + this.completedCount + ", totalCount=" + this.totalCount + ", type=" + this.type + ", youtubeVideo=" + this.youtubeVideo + ")";
    }

    public WatchPackItem(int i, String name, WatchPackItemCoverShape coverShape, boolean z, List<WatchPackItemVideo> videos, int i2, int i3, WatchPackItemType type, YoutubeVideo youtubeVideo) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(coverShape, "coverShape");
        Intrinsics.checkNotNullParameter(videos, "videos");
        Intrinsics.checkNotNullParameter(type, "type");
        this.id = i;
        this.name = name;
        this.coverShape = coverShape;
        this.isWholeCollection = z;
        this.videos = videos;
        this.completedCount = i2;
        this.totalCount = i3;
        this.type = type;
        this.youtubeVideo = youtubeVideo;
    }

    public /* synthetic */ WatchPackItem(int i, String str, WatchPackItemCoverShape watchPackItemCoverShape, boolean z, List list, int i2, int i3, WatchPackItemType watchPackItemType, YoutubeVideo youtubeVideo, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, str, watchPackItemCoverShape, z, list, i2, i3, watchPackItemType, (i4 & 256) != 0 ? null : youtubeVideo);
    }

    public final int getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final WatchPackItemCoverShape getCoverShape() {
        return this.coverShape;
    }

    public final boolean isWholeCollection() {
        return this.isWholeCollection;
    }

    public final List<WatchPackItemVideo> getVideos() {
        return this.videos;
    }

    public final int getCompletedCount() {
        return this.completedCount;
    }

    public final int getTotalCount() {
        return this.totalCount;
    }

    public final WatchPackItemType getType() {
        return this.type;
    }

    public final YoutubeVideo getYoutubeVideo() {
        return this.youtubeVideo;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WatchPackItem(YoutubeVideo youtubeVideo, int i) {
        this(0, "", WatchPackItemCoverShape.ROUND, true, CollectionsKt.emptyList(), 0, i, WatchPackItemType.YOUTUBE, youtubeVideo);
        Intrinsics.checkNotNullParameter(youtubeVideo, "youtubeVideo");
    }

    /* compiled from: WatchPackItem.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0005J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/watch/model/WatchPackItem$Companion;", "", "<init>", "()V", "ITEM_TYPE_GIFTS", "", "ITEM_COVER_SHAPE_SQUARED", "parseItemType", "Lcom/lolaspeak/lolaspeak/modules/watch/model/WatchPackItemType;", "itemType", "parseItemCoverShape", "Lcom/lolaspeak/lolaspeak/modules/watch/model/WatchPackItemCoverShape;", "itemCoverShape", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final WatchPackItemType parseItemType(String itemType) {
            Intrinsics.checkNotNullParameter(itemType, "itemType");
            return Intrinsics.areEqual(itemType, WatchPackItem.ITEM_TYPE_GIFTS) ? WatchPackItemType.GIFTS : WatchPackItemType.NORMAL;
        }

        public final WatchPackItemCoverShape parseItemCoverShape(String itemCoverShape) {
            Intrinsics.checkNotNullParameter(itemCoverShape, "itemCoverShape");
            return Intrinsics.areEqual(itemCoverShape, WatchPackItem.ITEM_COVER_SHAPE_SQUARED) ? WatchPackItemCoverShape.SQUARE : WatchPackItemCoverShape.ROUND;
        }
    }
}
