package com.lolaspeak.lolaspeak.networking.model.speak;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FreeSpeakingTopicItem.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b!\b\u0086\b\u0018\u00002\u00020\u0001B[\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0019J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\fHÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u000eHÆ\u0003Jt\u0010)\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000eHÆ\u0001¢\u0006\u0002\u0010*J\u0013\u0010+\u001a\u00020\f2\b\u0010,\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010-\u001a\u00020\u0003HÖ\u0001J\t\u0010.\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u001a\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u0018\u0010\u0019R\u0016\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0012R\u0016\u0010\u000b\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001f¨\u0006/"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/speak/FreeSpeakingTopicItem;", "", "id", "", "image", "", "smallImage", "smallestImage", "description", "maxUsersPhraseCount", "goalsCount", "showFirst", "", "progress", "Lcom/lolaspeak/lolaspeak/networking/model/speak/FreeSpeakingItemProgress;", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;IZLcom/lolaspeak/lolaspeak/networking/model/speak/FreeSpeakingItemProgress;)V", "getId", "()I", "getImage", "()Ljava/lang/String;", "getSmallImage", "getSmallestImage", "getDescription", "getMaxUsersPhraseCount", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getGoalsCount", "getShowFirst", "()Z", "getProgress", "()Lcom/lolaspeak/lolaspeak/networking/model/speak/FreeSpeakingItemProgress;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;IZLcom/lolaspeak/lolaspeak/networking/model/speak/FreeSpeakingItemProgress;)Lcom/lolaspeak/lolaspeak/networking/model/speak/FreeSpeakingTopicItem;", "equals", "other", "hashCode", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class FreeSpeakingTopicItem {
    private final String description;

    @SerializedName("goals_count")
    private final int goalsCount;
    private final int id;
    private final String image;

    @SerializedName("max_users_phrase_count")
    private final Integer maxUsersPhraseCount;
    private final FreeSpeakingItemProgress progress;

    @SerializedName("show_first")
    private final boolean showFirst;

    @SerializedName("small_image")
    private final String smallImage;

    @SerializedName("smallest_image")
    private final String smallestImage;

    public static /* synthetic */ FreeSpeakingTopicItem copy$default(FreeSpeakingTopicItem freeSpeakingTopicItem, int i, String str, String str2, String str3, String str4, Integer num, int i2, boolean z, FreeSpeakingItemProgress freeSpeakingItemProgress, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = freeSpeakingTopicItem.id;
        }
        if ((i3 & 2) != 0) {
            str = freeSpeakingTopicItem.image;
        }
        if ((i3 & 4) != 0) {
            str2 = freeSpeakingTopicItem.smallImage;
        }
        if ((i3 & 8) != 0) {
            str3 = freeSpeakingTopicItem.smallestImage;
        }
        if ((i3 & 16) != 0) {
            str4 = freeSpeakingTopicItem.description;
        }
        if ((i3 & 32) != 0) {
            num = freeSpeakingTopicItem.maxUsersPhraseCount;
        }
        if ((i3 & 64) != 0) {
            i2 = freeSpeakingTopicItem.goalsCount;
        }
        if ((i3 & 128) != 0) {
            z = freeSpeakingTopicItem.showFirst;
        }
        if ((i3 & 256) != 0) {
            freeSpeakingItemProgress = freeSpeakingTopicItem.progress;
        }
        boolean z2 = z;
        FreeSpeakingItemProgress freeSpeakingItemProgress2 = freeSpeakingItemProgress;
        Integer num2 = num;
        int i4 = i2;
        String str5 = str4;
        String str6 = str2;
        return freeSpeakingTopicItem.copy(i, str, str6, str3, str5, num2, i4, z2, freeSpeakingItemProgress2);
    }

    /* renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* renamed from: component2, reason: from getter */
    public final String getImage() {
        return this.image;
    }

    /* renamed from: component3, reason: from getter */
    public final String getSmallImage() {
        return this.smallImage;
    }

    /* renamed from: component4, reason: from getter */
    public final String getSmallestImage() {
        return this.smallestImage;
    }

    /* renamed from: component5, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* renamed from: component6, reason: from getter */
    public final Integer getMaxUsersPhraseCount() {
        return this.maxUsersPhraseCount;
    }

    /* renamed from: component7, reason: from getter */
    public final int getGoalsCount() {
        return this.goalsCount;
    }

    /* renamed from: component8, reason: from getter */
    public final boolean getShowFirst() {
        return this.showFirst;
    }

    /* renamed from: component9, reason: from getter */
    public final FreeSpeakingItemProgress getProgress() {
        return this.progress;
    }

    public final FreeSpeakingTopicItem copy(int id, String image, String smallImage, String smallestImage, String description, Integer maxUsersPhraseCount, int goalsCount, boolean showFirst, FreeSpeakingItemProgress progress) {
        return new FreeSpeakingTopicItem(id, image, smallImage, smallestImage, description, maxUsersPhraseCount, goalsCount, showFirst, progress);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FreeSpeakingTopicItem)) {
            return false;
        }
        FreeSpeakingTopicItem freeSpeakingTopicItem = (FreeSpeakingTopicItem) other;
        return this.id == freeSpeakingTopicItem.id && Intrinsics.areEqual(this.image, freeSpeakingTopicItem.image) && Intrinsics.areEqual(this.smallImage, freeSpeakingTopicItem.smallImage) && Intrinsics.areEqual(this.smallestImage, freeSpeakingTopicItem.smallestImage) && Intrinsics.areEqual(this.description, freeSpeakingTopicItem.description) && Intrinsics.areEqual(this.maxUsersPhraseCount, freeSpeakingTopicItem.maxUsersPhraseCount) && this.goalsCount == freeSpeakingTopicItem.goalsCount && this.showFirst == freeSpeakingTopicItem.showFirst && Intrinsics.areEqual(this.progress, freeSpeakingTopicItem.progress);
    }

    public int hashCode() {
        int hashCode = Integer.hashCode(this.id) * 31;
        String str = this.image;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.smallImage;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.smallestImage;
        int hashCode4 = (hashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.description;
        int hashCode5 = (hashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num = this.maxUsersPhraseCount;
        int hashCode6 = (((((hashCode5 + (num == null ? 0 : num.hashCode())) * 31) + Integer.hashCode(this.goalsCount)) * 31) + Boolean.hashCode(this.showFirst)) * 31;
        FreeSpeakingItemProgress freeSpeakingItemProgress = this.progress;
        return hashCode6 + (freeSpeakingItemProgress != null ? freeSpeakingItemProgress.hashCode() : 0);
    }

    public String toString() {
        return "FreeSpeakingTopicItem(id=" + this.id + ", image=" + this.image + ", smallImage=" + this.smallImage + ", smallestImage=" + this.smallestImage + ", description=" + this.description + ", maxUsersPhraseCount=" + this.maxUsersPhraseCount + ", goalsCount=" + this.goalsCount + ", showFirst=" + this.showFirst + ", progress=" + this.progress + ")";
    }

    public FreeSpeakingTopicItem(int i, String str, String str2, String str3, String str4, Integer num, int i2, boolean z, FreeSpeakingItemProgress freeSpeakingItemProgress) {
        this.id = i;
        this.image = str;
        this.smallImage = str2;
        this.smallestImage = str3;
        this.description = str4;
        this.maxUsersPhraseCount = num;
        this.goalsCount = i2;
        this.showFirst = z;
        this.progress = freeSpeakingItemProgress;
    }

    public final int getId() {
        return this.id;
    }

    public final String getImage() {
        return this.image;
    }

    public final String getSmallImage() {
        return this.smallImage;
    }

    public final String getSmallestImage() {
        return this.smallestImage;
    }

    public final String getDescription() {
        return this.description;
    }

    public final Integer getMaxUsersPhraseCount() {
        return this.maxUsersPhraseCount;
    }

    public final int getGoalsCount() {
        return this.goalsCount;
    }

    public final boolean getShowFirst() {
        return this.showFirst;
    }

    public final FreeSpeakingItemProgress getProgress() {
        return this.progress;
    }
}
