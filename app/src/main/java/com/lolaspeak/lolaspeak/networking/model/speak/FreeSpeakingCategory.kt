package com.lolaspeak.lolaspeak.networking.model.speak;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FreeSpeakingCategory.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\rHÆ\u0003J[\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\rHÆ\u0001J\u0013\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020\u0003HÖ\u0001J\t\u0010'\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a¨\u0006("}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/speak/FreeSpeakingCategory;", "", "id", "", "name", "", "position", "image", "smallImage", "topics", "", "Lcom/lolaspeak/lolaspeak/networking/model/speak/FreeSpeakingTopicItem;", "progress", "Lcom/lolaspeak/lolaspeak/networking/model/speak/FreeSpeakingCategoryProgress;", "<init>", "(ILjava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/lolaspeak/lolaspeak/networking/model/speak/FreeSpeakingCategoryProgress;)V", "getId", "()I", "getName", "()Ljava/lang/String;", "getPosition", "getImage", "getSmallImage", "getTopics", "()Ljava/util/List;", "getProgress", "()Lcom/lolaspeak/lolaspeak/networking/model/speak/FreeSpeakingCategoryProgress;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class FreeSpeakingCategory {
    private final int id;
    private final String image;
    private final String name;
    private final int position;
    private final FreeSpeakingCategoryProgress progress;

    @SerializedName("small_image")
    private final String smallImage;
    private final List<FreeSpeakingTopicItem> topics;

    public static /* synthetic */ FreeSpeakingCategory copy$default(FreeSpeakingCategory freeSpeakingCategory, int i, String str, int i2, String str2, String str3, List list, FreeSpeakingCategoryProgress freeSpeakingCategoryProgress, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = freeSpeakingCategory.id;
        }
        if ((i3 & 2) != 0) {
            str = freeSpeakingCategory.name;
        }
        if ((i3 & 4) != 0) {
            i2 = freeSpeakingCategory.position;
        }
        if ((i3 & 8) != 0) {
            str2 = freeSpeakingCategory.image;
        }
        if ((i3 & 16) != 0) {
            str3 = freeSpeakingCategory.smallImage;
        }
        if ((i3 & 32) != 0) {
            list = freeSpeakingCategory.topics;
        }
        if ((i3 & 64) != 0) {
            freeSpeakingCategoryProgress = freeSpeakingCategory.progress;
        }
        List list2 = list;
        FreeSpeakingCategoryProgress freeSpeakingCategoryProgress2 = freeSpeakingCategoryProgress;
        String str4 = str3;
        int i4 = i2;
        return freeSpeakingCategory.copy(i, str, i4, str2, str4, list2, freeSpeakingCategoryProgress2);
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
    public final int getPosition() {
        return this.position;
    }

    /* renamed from: component4, reason: from getter */
    public final String getImage() {
        return this.image;
    }

    /* renamed from: component5, reason: from getter */
    public final String getSmallImage() {
        return this.smallImage;
    }

    public final List<FreeSpeakingTopicItem> component6() {
        return this.topics;
    }

    /* renamed from: component7, reason: from getter */
    public final FreeSpeakingCategoryProgress getProgress() {
        return this.progress;
    }

    public final FreeSpeakingCategory copy(int id, String name, int position, String image, String smallImage, List<FreeSpeakingTopicItem> topics, FreeSpeakingCategoryProgress progress) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(topics, "topics");
        return new FreeSpeakingCategory(id, name, position, image, smallImage, topics, progress);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FreeSpeakingCategory)) {
            return false;
        }
        FreeSpeakingCategory freeSpeakingCategory = (FreeSpeakingCategory) other;
        return this.id == freeSpeakingCategory.id && Intrinsics.areEqual(this.name, freeSpeakingCategory.name) && this.position == freeSpeakingCategory.position && Intrinsics.areEqual(this.image, freeSpeakingCategory.image) && Intrinsics.areEqual(this.smallImage, freeSpeakingCategory.smallImage) && Intrinsics.areEqual(this.topics, freeSpeakingCategory.topics) && Intrinsics.areEqual(this.progress, freeSpeakingCategory.progress);
    }

    public int hashCode() {
        int hashCode = ((((Integer.hashCode(this.id) * 31) + this.name.hashCode()) * 31) + Integer.hashCode(this.position)) * 31;
        String str = this.image;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.smallImage;
        int hashCode3 = (((hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.topics.hashCode()) * 31;
        FreeSpeakingCategoryProgress freeSpeakingCategoryProgress = this.progress;
        return hashCode3 + (freeSpeakingCategoryProgress != null ? freeSpeakingCategoryProgress.hashCode() : 0);
    }

    public String toString() {
        return "FreeSpeakingCategory(id=" + this.id + ", name=" + this.name + ", position=" + this.position + ", image=" + this.image + ", smallImage=" + this.smallImage + ", topics=" + this.topics + ", progress=" + this.progress + ")";
    }

    public FreeSpeakingCategory(int i, String name, int i2, String str, String str2, List<FreeSpeakingTopicItem> topics, FreeSpeakingCategoryProgress freeSpeakingCategoryProgress) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(topics, "topics");
        this.id = i;
        this.name = name;
        this.position = i2;
        this.image = str;
        this.smallImage = str2;
        this.topics = topics;
        this.progress = freeSpeakingCategoryProgress;
    }

    public final int getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final int getPosition() {
        return this.position;
    }

    public final String getImage() {
        return this.image;
    }

    public final String getSmallImage() {
        return this.smallImage;
    }

    public final List<FreeSpeakingTopicItem> getTopics() {
        return this.topics;
    }

    public final FreeSpeakingCategoryProgress getProgress() {
        return this.progress;
    }
}
