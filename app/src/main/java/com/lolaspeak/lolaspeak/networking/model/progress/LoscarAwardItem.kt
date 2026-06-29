package com.lolaspeak.lolaspeak.networking.model.progress;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LoscarAwardItem.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J3\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0016\u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u001a"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/progress/LoscarAwardItem;", "", "titleImage", "", "episodesCount", "", "completedEpisodesCount", "courseId", "<init>", "(Ljava/lang/String;III)V", "getTitleImage", "()Ljava/lang/String;", "getEpisodesCount", "()I", "getCompletedEpisodesCount", "getCourseId", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class LoscarAwardItem {

    @SerializedName("completed_episodes_count")
    private final int completedEpisodesCount;

    @SerializedName("course_id")
    private final int courseId;

    @SerializedName("episodes_count")
    private final int episodesCount;

    @SerializedName("title_image")
    private final String titleImage;

    public static /* synthetic */ LoscarAwardItem copy$default(LoscarAwardItem loscarAwardItem, String str, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            str = loscarAwardItem.titleImage;
        }
        if ((i4 & 2) != 0) {
            i = loscarAwardItem.episodesCount;
        }
        if ((i4 & 4) != 0) {
            i2 = loscarAwardItem.completedEpisodesCount;
        }
        if ((i4 & 8) != 0) {
            i3 = loscarAwardItem.courseId;
        }
        return loscarAwardItem.copy(str, i, i2, i3);
    }

    /* renamed from: component1, reason: from getter */
    public final String getTitleImage() {
        return this.titleImage;
    }

    /* renamed from: component2, reason: from getter */
    public final int getEpisodesCount() {
        return this.episodesCount;
    }

    /* renamed from: component3, reason: from getter */
    public final int getCompletedEpisodesCount() {
        return this.completedEpisodesCount;
    }

    /* renamed from: component4, reason: from getter */
    public final int getCourseId() {
        return this.courseId;
    }

    public final LoscarAwardItem copy(String titleImage, int episodesCount, int completedEpisodesCount, int courseId) {
        return new LoscarAwardItem(titleImage, episodesCount, completedEpisodesCount, courseId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LoscarAwardItem)) {
            return false;
        }
        LoscarAwardItem loscarAwardItem = (LoscarAwardItem) other;
        return Intrinsics.areEqual(this.titleImage, loscarAwardItem.titleImage) && this.episodesCount == loscarAwardItem.episodesCount && this.completedEpisodesCount == loscarAwardItem.completedEpisodesCount && this.courseId == loscarAwardItem.courseId;
    }

    public int hashCode() {
        String str = this.titleImage;
        return ((((((str == null ? 0 : str.hashCode()) * 31) + Integer.hashCode(this.episodesCount)) * 31) + Integer.hashCode(this.completedEpisodesCount)) * 31) + Integer.hashCode(this.courseId);
    }

    public String toString() {
        return "LoscarAwardItem(titleImage=" + this.titleImage + ", episodesCount=" + this.episodesCount + ", completedEpisodesCount=" + this.completedEpisodesCount + ", courseId=" + this.courseId + ")";
    }

    public LoscarAwardItem(String str, int i, int i2, int i3) {
        this.titleImage = str;
        this.episodesCount = i;
        this.completedEpisodesCount = i2;
        this.courseId = i3;
    }

    public final String getTitleImage() {
        return this.titleImage;
    }

    public final int getEpisodesCount() {
        return this.episodesCount;
    }

    public final int getCompletedEpisodesCount() {
        return this.completedEpisodesCount;
    }

    public final int getCourseId() {
        return this.courseId;
    }
}
