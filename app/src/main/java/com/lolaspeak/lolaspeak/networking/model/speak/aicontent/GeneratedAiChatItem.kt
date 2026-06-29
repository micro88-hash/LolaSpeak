package com.lolaspeak.lolaspeak.networking.model.speak.aicontent;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.SerializedName;
import com.lolaspeak.lolaspeak.networking.model.speak.FreeSpeakingItemProgress;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GeneratedAiChatItem.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b%\b\u0086\b\u0018\u00002\u00020\u0001Bi\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010'\u001a\u00020\u0005HÆ\u0003J\u0010\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001bJ\t\u0010)\u001a\u00020\u000bHÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u000bHÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\u0086\u0001\u0010.\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u0003HÆ\u0001¢\u0006\u0002\u0010/J\u0013\u00100\u001a\u00020\u000b2\b\u00101\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00102\u001a\u00020\u0003HÖ\u0001J\t\u00103\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0016R\u001a\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b\u001a\u0010\u001bR\u0016\u0010\n\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u001dR\u0016\u0010\f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0014R\u0016\u0010\r\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001dR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0016\u0010\u0010\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0014¨\u00064"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/speak/aicontent/GeneratedAiChatItem;", "", "id", "", "image", "", "smallImage", "smallestImage", "description", "maxUsersPhraseCount", "isAiTask", "", "goalsCount", "showFirst", "progress", "Lcom/lolaspeak/lolaspeak/networking/model/speak/FreeSpeakingItemProgress;", "tasksCount", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;ZIZLcom/lolaspeak/lolaspeak/networking/model/speak/FreeSpeakingItemProgress;I)V", "getId", "()I", "getImage", "()Ljava/lang/String;", "getSmallImage", "getSmallestImage", "getDescription", "getMaxUsersPhraseCount", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "()Z", "getGoalsCount", "getShowFirst", "getProgress", "()Lcom/lolaspeak/lolaspeak/networking/model/speak/FreeSpeakingItemProgress;", "getTasksCount", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;ZIZLcom/lolaspeak/lolaspeak/networking/model/speak/FreeSpeakingItemProgress;I)Lcom/lolaspeak/lolaspeak/networking/model/speak/aicontent/GeneratedAiChatItem;", "equals", "other", "hashCode", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class GeneratedAiChatItem {
    private final String description;

    @SerializedName("goals_count")
    private final int goalsCount;
    private final int id;
    private final String image;

    @SerializedName("is_ai_task")
    private final boolean isAiTask;

    @SerializedName("max_users_phrase_count")
    private final Integer maxUsersPhraseCount;
    private final FreeSpeakingItemProgress progress;

    @SerializedName("show_first")
    private final boolean showFirst;

    @SerializedName("small_image")
    private final String smallImage;

    @SerializedName("smallest_image")
    private final String smallestImage;

    @SerializedName("tasks_count")
    private final int tasksCount;

    public static /* synthetic */ GeneratedAiChatItem copy$default(GeneratedAiChatItem generatedAiChatItem, int i, String str, String str2, String str3, String str4, Integer num, boolean z, int i2, boolean z2, FreeSpeakingItemProgress freeSpeakingItemProgress, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = generatedAiChatItem.id;
        }
        if ((i4 & 2) != 0) {
            str = generatedAiChatItem.image;
        }
        if ((i4 & 4) != 0) {
            str2 = generatedAiChatItem.smallImage;
        }
        if ((i4 & 8) != 0) {
            str3 = generatedAiChatItem.smallestImage;
        }
        if ((i4 & 16) != 0) {
            str4 = generatedAiChatItem.description;
        }
        if ((i4 & 32) != 0) {
            num = generatedAiChatItem.maxUsersPhraseCount;
        }
        if ((i4 & 64) != 0) {
            z = generatedAiChatItem.isAiTask;
        }
        if ((i4 & 128) != 0) {
            i2 = generatedAiChatItem.goalsCount;
        }
        if ((i4 & 256) != 0) {
            z2 = generatedAiChatItem.showFirst;
        }
        if ((i4 & 512) != 0) {
            freeSpeakingItemProgress = generatedAiChatItem.progress;
        }
        if ((i4 & 1024) != 0) {
            i3 = generatedAiChatItem.tasksCount;
        }
        FreeSpeakingItemProgress freeSpeakingItemProgress2 = freeSpeakingItemProgress;
        int i5 = i3;
        int i6 = i2;
        boolean z3 = z2;
        Integer num2 = num;
        boolean z4 = z;
        String str5 = str4;
        String str6 = str2;
        return generatedAiChatItem.copy(i, str, str6, str3, str5, num2, z4, i6, z3, freeSpeakingItemProgress2, i5);
    }

    /* renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* renamed from: component10, reason: from getter */
    public final FreeSpeakingItemProgress getProgress() {
        return this.progress;
    }

    /* renamed from: component11, reason: from getter */
    public final int getTasksCount() {
        return this.tasksCount;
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
    public final boolean getIsAiTask() {
        return this.isAiTask;
    }

    /* renamed from: component8, reason: from getter */
    public final int getGoalsCount() {
        return this.goalsCount;
    }

    /* renamed from: component9, reason: from getter */
    public final boolean getShowFirst() {
        return this.showFirst;
    }

    public final GeneratedAiChatItem copy(int id, String image, String smallImage, String smallestImage, String description, Integer maxUsersPhraseCount, boolean isAiTask, int goalsCount, boolean showFirst, FreeSpeakingItemProgress progress, int tasksCount) {
        Intrinsics.checkNotNullParameter(description, "description");
        return new GeneratedAiChatItem(id, image, smallImage, smallestImage, description, maxUsersPhraseCount, isAiTask, goalsCount, showFirst, progress, tasksCount);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GeneratedAiChatItem)) {
            return false;
        }
        GeneratedAiChatItem generatedAiChatItem = (GeneratedAiChatItem) other;
        return this.id == generatedAiChatItem.id && Intrinsics.areEqual(this.image, generatedAiChatItem.image) && Intrinsics.areEqual(this.smallImage, generatedAiChatItem.smallImage) && Intrinsics.areEqual(this.smallestImage, generatedAiChatItem.smallestImage) && Intrinsics.areEqual(this.description, generatedAiChatItem.description) && Intrinsics.areEqual(this.maxUsersPhraseCount, generatedAiChatItem.maxUsersPhraseCount) && this.isAiTask == generatedAiChatItem.isAiTask && this.goalsCount == generatedAiChatItem.goalsCount && this.showFirst == generatedAiChatItem.showFirst && Intrinsics.areEqual(this.progress, generatedAiChatItem.progress) && this.tasksCount == generatedAiChatItem.tasksCount;
    }

    public int hashCode() {
        int hashCode = Integer.hashCode(this.id) * 31;
        String str = this.image;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.smallImage;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.smallestImage;
        int hashCode4 = (((hashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.description.hashCode()) * 31;
        Integer num = this.maxUsersPhraseCount;
        int hashCode5 = (((((((hashCode4 + (num == null ? 0 : num.hashCode())) * 31) + Boolean.hashCode(this.isAiTask)) * 31) + Integer.hashCode(this.goalsCount)) * 31) + Boolean.hashCode(this.showFirst)) * 31;
        FreeSpeakingItemProgress freeSpeakingItemProgress = this.progress;
        return ((hashCode5 + (freeSpeakingItemProgress != null ? freeSpeakingItemProgress.hashCode() : 0)) * 31) + Integer.hashCode(this.tasksCount);
    }

    public String toString() {
        return "GeneratedAiChatItem(id=" + this.id + ", image=" + this.image + ", smallImage=" + this.smallImage + ", smallestImage=" + this.smallestImage + ", description=" + this.description + ", maxUsersPhraseCount=" + this.maxUsersPhraseCount + ", isAiTask=" + this.isAiTask + ", goalsCount=" + this.goalsCount + ", showFirst=" + this.showFirst + ", progress=" + this.progress + ", tasksCount=" + this.tasksCount + ")";
    }

    public GeneratedAiChatItem(int i, String str, String str2, String str3, String description, Integer num, boolean z, int i2, boolean z2, FreeSpeakingItemProgress freeSpeakingItemProgress, int i3) {
        Intrinsics.checkNotNullParameter(description, "description");
        this.id = i;
        this.image = str;
        this.smallImage = str2;
        this.smallestImage = str3;
        this.description = description;
        this.maxUsersPhraseCount = num;
        this.isAiTask = z;
        this.goalsCount = i2;
        this.showFirst = z2;
        this.progress = freeSpeakingItemProgress;
        this.tasksCount = i3;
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

    public final boolean isAiTask() {
        return this.isAiTask;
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

    public final int getTasksCount() {
        return this.tasksCount;
    }
}
