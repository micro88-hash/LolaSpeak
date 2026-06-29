package com.lolaspeak.lolaspeak.networking.model.watchpacks;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.SerializedName;
import com.lolaspeak.lolaspeak.networking.model.youtubevideo.YoutubeVideo;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WatchPacksData.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0018\b\u0086\b\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0007\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0007\u0012\u0006\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\u000f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\n0\u0007HÆ\u0003J\u000f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\f0\u0007HÆ\u0003J\t\u0010 \u001a\u00020\u000eHÆ\u0003JW\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u00072\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u00072\b\b\u0002\u0010\r\u001a\u00020\u000eHÆ\u0001J\u0013\u0010\"\u001a\u00020\u00052\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020\u000eHÖ\u0001J\t\u0010%\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u001c\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u001c\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u0016\u0010\r\u001a\u00020\u000e8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a¨\u0006&"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/watchpacks/WatchPacksData;", "", "inboxStatus", "", "hasRecentActivity", "", "watchPacks", "", "Lcom/lolaspeak/lolaspeak/networking/model/watchpacks/WatchPackData;", "recommendedVideos", "Lcom/lolaspeak/lolaspeak/networking/model/watchpacks/RecommendedWatchVideo;", "youtubeVideos", "Lcom/lolaspeak/lolaspeak/networking/model/youtubevideo/YoutubeVideo;", "youtubeVideosCount", "", "<init>", "(Ljava/lang/String;ZLjava/util/List;Ljava/util/List;Ljava/util/List;I)V", "getInboxStatus", "()Ljava/lang/String;", "getHasRecentActivity", "()Z", "getWatchPacks", "()Ljava/util/List;", "getRecommendedVideos", "getYoutubeVideos", "getYoutubeVideosCount", "()I", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class WatchPacksData {

    @SerializedName("has_recent_activity")
    private final boolean hasRecentActivity;

    @SerializedName("inbox_status")
    private final String inboxStatus;

    @SerializedName("recommend_videos")
    private final List<RecommendedWatchVideo> recommendedVideos;

    @SerializedName("watch_packs")
    private final List<WatchPackData> watchPacks;

    @SerializedName("youtube_videos")
    private final List<YoutubeVideo> youtubeVideos;

    @SerializedName("youtube_videos_count")
    private final int youtubeVideosCount;

    public static /* synthetic */ WatchPacksData copy$default(WatchPacksData watchPacksData, String str, boolean z, List list, List list2, List list3, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = watchPacksData.inboxStatus;
        }
        if ((i2 & 2) != 0) {
            z = watchPacksData.hasRecentActivity;
        }
        if ((i2 & 4) != 0) {
            list = watchPacksData.watchPacks;
        }
        if ((i2 & 8) != 0) {
            list2 = watchPacksData.recommendedVideos;
        }
        if ((i2 & 16) != 0) {
            list3 = watchPacksData.youtubeVideos;
        }
        if ((i2 & 32) != 0) {
            i = watchPacksData.youtubeVideosCount;
        }
        List list4 = list3;
        int i3 = i;
        return watchPacksData.copy(str, z, list, list2, list4, i3);
    }

    /* renamed from: component1, reason: from getter */
    public final String getInboxStatus() {
        return this.inboxStatus;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getHasRecentActivity() {
        return this.hasRecentActivity;
    }

    public final List<WatchPackData> component3() {
        return this.watchPacks;
    }

    public final List<RecommendedWatchVideo> component4() {
        return this.recommendedVideos;
    }

    public final List<YoutubeVideo> component5() {
        return this.youtubeVideos;
    }

    /* renamed from: component6, reason: from getter */
    public final int getYoutubeVideosCount() {
        return this.youtubeVideosCount;
    }

    public final WatchPacksData copy(String inboxStatus, boolean hasRecentActivity, List<WatchPackData> watchPacks, List<RecommendedWatchVideo> recommendedVideos, List<YoutubeVideo> youtubeVideos, int youtubeVideosCount) {
        Intrinsics.checkNotNullParameter(inboxStatus, "inboxStatus");
        Intrinsics.checkNotNullParameter(watchPacks, "watchPacks");
        Intrinsics.checkNotNullParameter(recommendedVideos, "recommendedVideos");
        Intrinsics.checkNotNullParameter(youtubeVideos, "youtubeVideos");
        return new WatchPacksData(inboxStatus, hasRecentActivity, watchPacks, recommendedVideos, youtubeVideos, youtubeVideosCount);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WatchPacksData)) {
            return false;
        }
        WatchPacksData watchPacksData = (WatchPacksData) other;
        return Intrinsics.areEqual(this.inboxStatus, watchPacksData.inboxStatus) && this.hasRecentActivity == watchPacksData.hasRecentActivity && Intrinsics.areEqual(this.watchPacks, watchPacksData.watchPacks) && Intrinsics.areEqual(this.recommendedVideos, watchPacksData.recommendedVideos) && Intrinsics.areEqual(this.youtubeVideos, watchPacksData.youtubeVideos) && this.youtubeVideosCount == watchPacksData.youtubeVideosCount;
    }

    public int hashCode() {
        return (((((((((this.inboxStatus.hashCode() * 31) + Boolean.hashCode(this.hasRecentActivity)) * 31) + this.watchPacks.hashCode()) * 31) + this.recommendedVideos.hashCode()) * 31) + this.youtubeVideos.hashCode()) * 31) + Integer.hashCode(this.youtubeVideosCount);
    }

    public String toString() {
        return "WatchPacksData(inboxStatus=" + this.inboxStatus + ", hasRecentActivity=" + this.hasRecentActivity + ", watchPacks=" + this.watchPacks + ", recommendedVideos=" + this.recommendedVideos + ", youtubeVideos=" + this.youtubeVideos + ", youtubeVideosCount=" + this.youtubeVideosCount + ")";
    }

    public WatchPacksData(String inboxStatus, boolean z, List<WatchPackData> watchPacks, List<RecommendedWatchVideo> recommendedVideos, List<YoutubeVideo> youtubeVideos, int i) {
        Intrinsics.checkNotNullParameter(inboxStatus, "inboxStatus");
        Intrinsics.checkNotNullParameter(watchPacks, "watchPacks");
        Intrinsics.checkNotNullParameter(recommendedVideos, "recommendedVideos");
        Intrinsics.checkNotNullParameter(youtubeVideos, "youtubeVideos");
        this.inboxStatus = inboxStatus;
        this.hasRecentActivity = z;
        this.watchPacks = watchPacks;
        this.recommendedVideos = recommendedVideos;
        this.youtubeVideos = youtubeVideos;
        this.youtubeVideosCount = i;
    }

    public final String getInboxStatus() {
        return this.inboxStatus;
    }

    public final boolean getHasRecentActivity() {
        return this.hasRecentActivity;
    }

    public final List<WatchPackData> getWatchPacks() {
        return this.watchPacks;
    }

    public final List<RecommendedWatchVideo> getRecommendedVideos() {
        return this.recommendedVideos;
    }

    public final List<YoutubeVideo> getYoutubeVideos() {
        return this.youtubeVideos;
    }

    public final int getYoutubeVideosCount() {
        return this.youtubeVideosCount;
    }
}
