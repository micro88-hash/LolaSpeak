package com.lolaspeak.lolaspeak.networking.model.youtubevideo;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: YoutubeVideo.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J)\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/youtubevideo/YoutubeVideo;", "", "position", "", "videoId", "", "image", "<init>", "(ILjava/lang/String;Ljava/lang/String;)V", "getPosition", "()I", "getVideoId", "()Ljava/lang/String;", "getImage", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class YoutubeVideo {
    private final String image;
    private final int position;

    @SerializedName("video_id")
    private final String videoId;

    public static /* synthetic */ YoutubeVideo copy$default(YoutubeVideo youtubeVideo, int i, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = youtubeVideo.position;
        }
        if ((i2 & 2) != 0) {
            str = youtubeVideo.videoId;
        }
        if ((i2 & 4) != 0) {
            str2 = youtubeVideo.image;
        }
        return youtubeVideo.copy(i, str, str2);
    }

    /* renamed from: component1, reason: from getter */
    public final int getPosition() {
        return this.position;
    }

    /* renamed from: component2, reason: from getter */
    public final String getVideoId() {
        return this.videoId;
    }

    /* renamed from: component3, reason: from getter */
    public final String getImage() {
        return this.image;
    }

    public final YoutubeVideo copy(int position, String videoId, String image) {
        Intrinsics.checkNotNullParameter(videoId, "videoId");
        return new YoutubeVideo(position, videoId, image);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof YoutubeVideo)) {
            return false;
        }
        YoutubeVideo youtubeVideo = (YoutubeVideo) other;
        return this.position == youtubeVideo.position && Intrinsics.areEqual(this.videoId, youtubeVideo.videoId) && Intrinsics.areEqual(this.image, youtubeVideo.image);
    }

    public int hashCode() {
        int hashCode = ((Integer.hashCode(this.position) * 31) + this.videoId.hashCode()) * 31;
        String str = this.image;
        return hashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "YoutubeVideo(position=" + this.position + ", videoId=" + this.videoId + ", image=" + this.image + ")";
    }

    public YoutubeVideo(int i, String videoId, String str) {
        Intrinsics.checkNotNullParameter(videoId, "videoId");
        this.position = i;
        this.videoId = videoId;
        this.image = str;
    }

    public final int getPosition() {
        return this.position;
    }

    public final String getVideoId() {
        return this.videoId;
    }

    public final String getImage() {
        return this.image;
    }
}
