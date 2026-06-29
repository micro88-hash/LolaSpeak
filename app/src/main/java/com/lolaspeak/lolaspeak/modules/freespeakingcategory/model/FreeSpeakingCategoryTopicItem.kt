package com.lolaspeak.lolaspeak.modules.freespeakingcategory.model;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FreeSpeakingCategoryTopicItem.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fB\u0019\b\u0016\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\u000fB\u0019\b\u0016\u0012\u0006\u0010\r\u001a\u00020\u0010\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\u0011J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\nHÆ\u0003JE\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010\"\u001a\u00020\n2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020\u0003HÖ\u0001J\t\u0010%\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0013R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a¨\u0006&"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/freespeakingcategory/model/FreeSpeakingCategoryTopicItem;", "", "id", "", "description", "", "image", "totalTopics", "completedTopics", "available", "", "<init>", "(ILjava/lang/String;Ljava/lang/String;IIZ)V", "model", "Lcom/lolaspeak/lolaspeak/networking/model/speak/FreeSpeakingTopicItem;", "(Lcom/lolaspeak/lolaspeak/networking/model/speak/FreeSpeakingTopicItem;Z)V", "Lcom/lolaspeak/lolaspeak/networking/model/speak/aicontent/GeneratedAiChatItem;", "(Lcom/lolaspeak/lolaspeak/networking/model/speak/aicontent/GeneratedAiChatItem;Z)V", "getId", "()I", "getDescription", "()Ljava/lang/String;", "getImage", "getTotalTopics", "getCompletedTopics", "getAvailable", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class FreeSpeakingCategoryTopicItem {
    private final boolean available;
    private final int completedTopics;
    private final String description;
    private final int id;
    private final String image;
    private final int totalTopics;

    public static /* synthetic */ FreeSpeakingCategoryTopicItem copy$default(FreeSpeakingCategoryTopicItem freeSpeakingCategoryTopicItem, int i, String str, String str2, int i2, int i3, boolean z, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = freeSpeakingCategoryTopicItem.id;
        }
        if ((i4 & 2) != 0) {
            str = freeSpeakingCategoryTopicItem.description;
        }
        if ((i4 & 4) != 0) {
            str2 = freeSpeakingCategoryTopicItem.image;
        }
        if ((i4 & 8) != 0) {
            i2 = freeSpeakingCategoryTopicItem.totalTopics;
        }
        if ((i4 & 16) != 0) {
            i3 = freeSpeakingCategoryTopicItem.completedTopics;
        }
        if ((i4 & 32) != 0) {
            z = freeSpeakingCategoryTopicItem.available;
        }
        int i5 = i3;
        boolean z2 = z;
        return freeSpeakingCategoryTopicItem.copy(i, str, str2, i2, i5, z2);
    }

    /* renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* renamed from: component2, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* renamed from: component3, reason: from getter */
    public final String getImage() {
        return this.image;
    }

    /* renamed from: component4, reason: from getter */
    public final int getTotalTopics() {
        return this.totalTopics;
    }

    /* renamed from: component5, reason: from getter */
    public final int getCompletedTopics() {
        return this.completedTopics;
    }

    /* renamed from: component6, reason: from getter */
    public final boolean getAvailable() {
        return this.available;
    }

    public final FreeSpeakingCategoryTopicItem copy(int id, String description, String image, int totalTopics, int completedTopics, boolean available) {
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(image, "image");
        return new FreeSpeakingCategoryTopicItem(id, description, image, totalTopics, completedTopics, available);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FreeSpeakingCategoryTopicItem)) {
            return false;
        }
        FreeSpeakingCategoryTopicItem freeSpeakingCategoryTopicItem = (FreeSpeakingCategoryTopicItem) other;
        return this.id == freeSpeakingCategoryTopicItem.id && Intrinsics.areEqual(this.description, freeSpeakingCategoryTopicItem.description) && Intrinsics.areEqual(this.image, freeSpeakingCategoryTopicItem.image) && this.totalTopics == freeSpeakingCategoryTopicItem.totalTopics && this.completedTopics == freeSpeakingCategoryTopicItem.completedTopics && this.available == freeSpeakingCategoryTopicItem.available;
    }

    public int hashCode() {
        return (((((((((Integer.hashCode(this.id) * 31) + this.description.hashCode()) * 31) + this.image.hashCode()) * 31) + Integer.hashCode(this.totalTopics)) * 31) + Integer.hashCode(this.completedTopics)) * 31) + Boolean.hashCode(this.available);
    }

    public String toString() {
        return "FreeSpeakingCategoryTopicItem(id=" + this.id + ", description=" + this.description + ", image=" + this.image + ", totalTopics=" + this.totalTopics + ", completedTopics=" + this.completedTopics + ", available=" + this.available + ")";
    }

    public FreeSpeakingCategoryTopicItem(int i, String description, String image, int i2, int i3, boolean z) {
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(image, "image");
        this.id = i;
        this.description = description;
        this.image = image;
        this.totalTopics = i2;
        this.completedTopics = i3;
        this.available = z;
    }

    public final int getId() {
        return this.id;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getImage() {
        return this.image;
    }

    public final int getTotalTopics() {
        return this.totalTopics;
    }

    public final int getCompletedTopics() {
        return this.completedTopics;
    }

    public final boolean getAvailable() {
        return this.available;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public FreeSpeakingCategoryTopicItem(com.lolaspeak.lolaspeak.networking.model.speak.FreeSpeakingTopicItem r9, boolean r10) {
        /*
            r8 = this;
            java.lang.String r0 = "model"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            int r2 = r9.getId()
            java.lang.String r0 = r9.getDescription()
            java.lang.String r1 = ""
            if (r0 != 0) goto L13
            r3 = r1
            goto L14
        L13:
            r3 = r0
        L14:
            java.lang.String r0 = r9.getSmallImage()
            if (r0 != 0) goto L1c
            r4 = r1
            goto L1d
        L1c:
            r4 = r0
        L1d:
            int r5 = r9.getGoalsCount()
            com.lolaspeak.lolaspeak.networking.model.speak.FreeSpeakingItemProgress r9 = r9.getProgress()
            if (r9 == 0) goto L2c
            int r9 = r9.getGoalsPassed()
            goto L2d
        L2c:
            r9 = 0
        L2d:
            r1 = r8
            r6 = r9
            r7 = r10
            r1.<init>(r2, r3, r4, r5, r6, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.freespeakingcategory.model.FreeSpeakingCategoryTopicItem.<init>(com.lolaspeak.lolaspeak.networking.model.speak.FreeSpeakingTopicItem, boolean):void");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public FreeSpeakingCategoryTopicItem(com.lolaspeak.lolaspeak.networking.model.speak.aicontent.GeneratedAiChatItem r9, boolean r10) {
        /*
            r8 = this;
            java.lang.String r0 = "model"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            int r2 = r9.getId()
            java.lang.String r3 = r9.getDescription()
            java.lang.String r0 = r9.getSmallImage()
            if (r0 != 0) goto L15
            java.lang.String r0 = ""
        L15:
            r4 = r0
            int r5 = r9.getGoalsCount()
            com.lolaspeak.lolaspeak.networking.model.speak.FreeSpeakingItemProgress r9 = r9.getProgress()
            if (r9 == 0) goto L25
            int r9 = r9.getGoalsPassed()
            goto L26
        L25:
            r9 = 0
        L26:
            r1 = r8
            r6 = r9
            r7 = r10
            r1.<init>(r2, r3, r4, r5, r6, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.freespeakingcategory.model.FreeSpeakingCategoryTopicItem.<init>(com.lolaspeak.lolaspeak.networking.model.speak.aicontent.GeneratedAiChatItem, boolean):void");
    }
}
