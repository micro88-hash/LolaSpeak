package com.lolaspeak.lolaspeak.networking.model.watchpacks;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RecommendedWatchVideo.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001d\b\u0086\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\f\u001a\u00020\t¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010 \u001a\u00020\tHÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\t\u0010\"\u001a\u00020\tHÆ\u0003JU\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\f\u001a\u00020\tHÆ\u0001J\u0013\u0010$\u001a\u00020\t2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020\u0003HÖ\u0001J\t\u0010'\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R \u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0012\"\u0004\b\u0014\u0010\u0015R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\f\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0018¨\u0006("}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/watchpacks/RecommendedWatchVideo;", "", "id", "", "name", "", "coverVideo", "coverImage", "viewed", "", "pack", "Lcom/lolaspeak/lolaspeak/networking/model/watchpacks/RecommendedWatchPack;", "available", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLcom/lolaspeak/lolaspeak/networking/model/watchpacks/RecommendedWatchPack;Z)V", "getId", "()I", "getName", "()Ljava/lang/String;", "getCoverVideo", "setCoverVideo", "(Ljava/lang/String;)V", "getCoverImage", "getViewed", "()Z", "getPack", "()Lcom/lolaspeak/lolaspeak/networking/model/watchpacks/RecommendedWatchPack;", "getAvailable", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class RecommendedWatchVideo {
    private final boolean available;

    @SerializedName("recommend_cover_image")
    private final String coverImage;

    @SerializedName("cover_video")
    private String coverVideo;
    private final int id;
    private final String name;
    private final RecommendedWatchPack pack;
    private final boolean viewed;

    public static /* synthetic */ RecommendedWatchVideo copy$default(RecommendedWatchVideo recommendedWatchVideo, int i, String str, String str2, String str3, boolean z, RecommendedWatchPack recommendedWatchPack, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = recommendedWatchVideo.id;
        }
        if ((i2 & 2) != 0) {
            str = recommendedWatchVideo.name;
        }
        if ((i2 & 4) != 0) {
            str2 = recommendedWatchVideo.coverVideo;
        }
        if ((i2 & 8) != 0) {
            str3 = recommendedWatchVideo.coverImage;
        }
        if ((i2 & 16) != 0) {
            z = recommendedWatchVideo.viewed;
        }
        if ((i2 & 32) != 0) {
            recommendedWatchPack = recommendedWatchVideo.pack;
        }
        if ((i2 & 64) != 0) {
            z2 = recommendedWatchVideo.available;
        }
        RecommendedWatchPack recommendedWatchPack2 = recommendedWatchPack;
        boolean z3 = z2;
        boolean z4 = z;
        String str4 = str2;
        return recommendedWatchVideo.copy(i, str, str4, str3, z4, recommendedWatchPack2, z3);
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
    public final String getCoverVideo() {
        return this.coverVideo;
    }

    /* renamed from: component4, reason: from getter */
    public final String getCoverImage() {
        return this.coverImage;
    }

    /* renamed from: component5, reason: from getter */
    public final boolean getViewed() {
        return this.viewed;
    }

    /* renamed from: component6, reason: from getter */
    public final RecommendedWatchPack getPack() {
        return this.pack;
    }

    /* renamed from: component7, reason: from getter */
    public final boolean getAvailable() {
        return this.available;
    }

    public final RecommendedWatchVideo copy(int id, String name, String coverVideo, String coverImage, boolean viewed, RecommendedWatchPack pack, boolean available) {
        Intrinsics.checkNotNullParameter(name, "name");
        return new RecommendedWatchVideo(id, name, coverVideo, coverImage, viewed, pack, available);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecommendedWatchVideo)) {
            return false;
        }
        RecommendedWatchVideo recommendedWatchVideo = (RecommendedWatchVideo) other;
        return this.id == recommendedWatchVideo.id && Intrinsics.areEqual(this.name, recommendedWatchVideo.name) && Intrinsics.areEqual(this.coverVideo, recommendedWatchVideo.coverVideo) && Intrinsics.areEqual(this.coverImage, recommendedWatchVideo.coverImage) && this.viewed == recommendedWatchVideo.viewed && Intrinsics.areEqual(this.pack, recommendedWatchVideo.pack) && this.available == recommendedWatchVideo.available;
    }

    public int hashCode() {
        int hashCode = ((Integer.hashCode(this.id) * 31) + this.name.hashCode()) * 31;
        String str = this.coverVideo;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.coverImage;
        int hashCode3 = (((hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + Boolean.hashCode(this.viewed)) * 31;
        RecommendedWatchPack recommendedWatchPack = this.pack;
        return ((hashCode3 + (recommendedWatchPack != null ? recommendedWatchPack.hashCode() : 0)) * 31) + Boolean.hashCode(this.available);
    }

    public String toString() {
        return "RecommendedWatchVideo(id=" + this.id + ", name=" + this.name + ", coverVideo=" + this.coverVideo + ", coverImage=" + this.coverImage + ", viewed=" + this.viewed + ", pack=" + this.pack + ", available=" + this.available + ")";
    }

    public RecommendedWatchVideo(int i, String name, String str, String str2, boolean z, RecommendedWatchPack recommendedWatchPack, boolean z2) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.id = i;
        this.name = name;
        this.coverVideo = str;
        this.coverImage = str2;
        this.viewed = z;
        this.pack = recommendedWatchPack;
        this.available = z2;
    }

    public final int getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final String getCoverVideo() {
        return this.coverVideo;
    }

    public final void setCoverVideo(String str) {
        this.coverVideo = str;
    }

    public final String getCoverImage() {
        return this.coverImage;
    }

    public final boolean getViewed() {
        return this.viewed;
    }

    public final RecommendedWatchPack getPack() {
        return this.pack;
    }

    public final boolean getAvailable() {
        return this.available;
    }
}
