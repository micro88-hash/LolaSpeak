package com.lolaspeak.lolaspeak.modules.freespeaking.model;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyWordsProgressRequest;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FreeSpeakingSelectedTopicItem.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b#\b\u0086\b\u0018\u00002\u00020\u0001Bg\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0010\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012B#\b\u0016\u0012\u0006\u0010\u0013\u001a\u00020\u0014\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016\u0012\u0006\u0010\u0017\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0018J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0005HÆ\u0003J\t\u0010*\u001a\u00020\u0005HÆ\u0003J\t\u0010+\u001a\u00020\u0005HÆ\u0003J\t\u0010,\u001a\u00020\u0005HÆ\u0003J\t\u0010-\u001a\u00020\u0005HÆ\u0003J\t\u0010.\u001a\u00020\u0005HÆ\u0003J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\t\u00100\u001a\u00020\u0003HÆ\u0003J\t\u00101\u001a\u00020\u000eHÆ\u0003J\t\u00102\u001a\u00020\u000eHÆ\u0003J\t\u00103\u001a\u00020\u000eHÆ\u0003J\u0081\u0001\u00104\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u000eHÆ\u0001J\u0013\u00105\u001a\u00020\u000e2\b\u00106\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00107\u001a\u00020\u0003HÖ\u0001J\t\u00108\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001cR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001cR\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001cR\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001cR\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001cR\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001aR\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001aR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0011\u0010\u000f\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b&\u0010%R\u0011\u0010\u0010\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b'\u0010%¨\u00069"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/freespeaking/model/FreeSpeakingSelectedTopicItem;", "", "id", "", "image", "", "smallImage", "categoryImage", "categorySmallImage", "description", "categoryName", "goalsCount", "goalsPassed", "started", "", "completed", "available", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIZZZ)V", "model", "Lcom/lolaspeak/lolaspeak/networking/model/speak/FreeSpeakingTopicItem;", "category", "Lcom/lolaspeak/lolaspeak/networking/model/speak/FreeSpeakingCategory;", "freeSpeakingAvailable", "(Lcom/lolaspeak/lolaspeak/networking/model/speak/FreeSpeakingTopicItem;Lcom/lolaspeak/lolaspeak/networking/model/speak/FreeSpeakingCategory;Z)V", "getId", "()I", "getImage", "()Ljava/lang/String;", "getSmallImage", "getCategoryImage", "getCategorySmallImage", "getDescription", "getCategoryName", "getGoalsCount", "getGoalsPassed", "getStarted", "()Z", "getCompleted", "getAvailable", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "equals", "other", "hashCode", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class FreeSpeakingSelectedTopicItem {
    private final boolean available;
    private final String categoryImage;
    private final String categoryName;
    private final String categorySmallImage;
    private final boolean completed;
    private final String description;
    private final int goalsCount;
    private final int goalsPassed;
    private final int id;
    private final String image;
    private final String smallImage;
    private final boolean started;

    public static /* synthetic */ FreeSpeakingSelectedTopicItem copy$default(FreeSpeakingSelectedTopicItem freeSpeakingSelectedTopicItem, int i, String str, String str2, String str3, String str4, String str5, String str6, int i2, int i3, boolean z, boolean z2, boolean z3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = freeSpeakingSelectedTopicItem.id;
        }
        if ((i4 & 2) != 0) {
            str = freeSpeakingSelectedTopicItem.image;
        }
        if ((i4 & 4) != 0) {
            str2 = freeSpeakingSelectedTopicItem.smallImage;
        }
        if ((i4 & 8) != 0) {
            str3 = freeSpeakingSelectedTopicItem.categoryImage;
        }
        if ((i4 & 16) != 0) {
            str4 = freeSpeakingSelectedTopicItem.categorySmallImage;
        }
        if ((i4 & 32) != 0) {
            str5 = freeSpeakingSelectedTopicItem.description;
        }
        if ((i4 & 64) != 0) {
            str6 = freeSpeakingSelectedTopicItem.categoryName;
        }
        if ((i4 & 128) != 0) {
            i2 = freeSpeakingSelectedTopicItem.goalsCount;
        }
        if ((i4 & 256) != 0) {
            i3 = freeSpeakingSelectedTopicItem.goalsPassed;
        }
        if ((i4 & 512) != 0) {
            z = freeSpeakingSelectedTopicItem.started;
        }
        if ((i4 & 1024) != 0) {
            z2 = freeSpeakingSelectedTopicItem.completed;
        }
        if ((i4 & 2048) != 0) {
            z3 = freeSpeakingSelectedTopicItem.available;
        }
        boolean z4 = z2;
        boolean z5 = z3;
        int i5 = i3;
        boolean z6 = z;
        String str7 = str6;
        int i6 = i2;
        String str8 = str4;
        String str9 = str5;
        return freeSpeakingSelectedTopicItem.copy(i, str, str2, str3, str8, str9, str7, i6, i5, z6, z4, z5);
    }

    /* renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* renamed from: component10, reason: from getter */
    public final boolean getStarted() {
        return this.started;
    }

    /* renamed from: component11, reason: from getter */
    public final boolean getCompleted() {
        return this.completed;
    }

    /* renamed from: component12, reason: from getter */
    public final boolean getAvailable() {
        return this.available;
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
    public final String getCategoryImage() {
        return this.categoryImage;
    }

    /* renamed from: component5, reason: from getter */
    public final String getCategorySmallImage() {
        return this.categorySmallImage;
    }

    /* renamed from: component6, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* renamed from: component7, reason: from getter */
    public final String getCategoryName() {
        return this.categoryName;
    }

    /* renamed from: component8, reason: from getter */
    public final int getGoalsCount() {
        return this.goalsCount;
    }

    /* renamed from: component9, reason: from getter */
    public final int getGoalsPassed() {
        return this.goalsPassed;
    }

    public final FreeSpeakingSelectedTopicItem copy(int id, String image, String smallImage, String categoryImage, String categorySmallImage, String description, String categoryName, int goalsCount, int goalsPassed, boolean started, boolean completed, boolean available) {
        Intrinsics.checkNotNullParameter(image, "image");
        Intrinsics.checkNotNullParameter(smallImage, "smallImage");
        Intrinsics.checkNotNullParameter(categoryImage, "categoryImage");
        Intrinsics.checkNotNullParameter(categorySmallImage, "categorySmallImage");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(categoryName, "categoryName");
        return new FreeSpeakingSelectedTopicItem(id, image, smallImage, categoryImage, categorySmallImage, description, categoryName, goalsCount, goalsPassed, started, completed, available);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FreeSpeakingSelectedTopicItem)) {
            return false;
        }
        FreeSpeakingSelectedTopicItem freeSpeakingSelectedTopicItem = (FreeSpeakingSelectedTopicItem) other;
        return this.id == freeSpeakingSelectedTopicItem.id && Intrinsics.areEqual(this.image, freeSpeakingSelectedTopicItem.image) && Intrinsics.areEqual(this.smallImage, freeSpeakingSelectedTopicItem.smallImage) && Intrinsics.areEqual(this.categoryImage, freeSpeakingSelectedTopicItem.categoryImage) && Intrinsics.areEqual(this.categorySmallImage, freeSpeakingSelectedTopicItem.categorySmallImage) && Intrinsics.areEqual(this.description, freeSpeakingSelectedTopicItem.description) && Intrinsics.areEqual(this.categoryName, freeSpeakingSelectedTopicItem.categoryName) && this.goalsCount == freeSpeakingSelectedTopicItem.goalsCount && this.goalsPassed == freeSpeakingSelectedTopicItem.goalsPassed && this.started == freeSpeakingSelectedTopicItem.started && this.completed == freeSpeakingSelectedTopicItem.completed && this.available == freeSpeakingSelectedTopicItem.available;
    }

    public int hashCode() {
        return (((((((((((((((((((((Integer.hashCode(this.id) * 31) + this.image.hashCode()) * 31) + this.smallImage.hashCode()) * 31) + this.categoryImage.hashCode()) * 31) + this.categorySmallImage.hashCode()) * 31) + this.description.hashCode()) * 31) + this.categoryName.hashCode()) * 31) + Integer.hashCode(this.goalsCount)) * 31) + Integer.hashCode(this.goalsPassed)) * 31) + Boolean.hashCode(this.started)) * 31) + Boolean.hashCode(this.completed)) * 31) + Boolean.hashCode(this.available);
    }

    public String toString() {
        return "FreeSpeakingSelectedTopicItem(id=" + this.id + ", image=" + this.image + ", smallImage=" + this.smallImage + ", categoryImage=" + this.categoryImage + ", categorySmallImage=" + this.categorySmallImage + ", description=" + this.description + ", categoryName=" + this.categoryName + ", goalsCount=" + this.goalsCount + ", goalsPassed=" + this.goalsPassed + ", started=" + this.started + ", completed=" + this.completed + ", available=" + this.available + ")";
    }

    public FreeSpeakingSelectedTopicItem(int i, String image, String smallImage, String categoryImage, String categorySmallImage, String description, String categoryName, int i2, int i3, boolean z, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(image, "image");
        Intrinsics.checkNotNullParameter(smallImage, "smallImage");
        Intrinsics.checkNotNullParameter(categoryImage, "categoryImage");
        Intrinsics.checkNotNullParameter(categorySmallImage, "categorySmallImage");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(categoryName, "categoryName");
        this.id = i;
        this.image = image;
        this.smallImage = smallImage;
        this.categoryImage = categoryImage;
        this.categorySmallImage = categorySmallImage;
        this.description = description;
        this.categoryName = categoryName;
        this.goalsCount = i2;
        this.goalsPassed = i3;
        this.started = z;
        this.completed = z2;
        this.available = z3;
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

    public final String getCategoryImage() {
        return this.categoryImage;
    }

    public final String getCategorySmallImage() {
        return this.categorySmallImage;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getCategoryName() {
        return this.categoryName;
    }

    public final int getGoalsCount() {
        return this.goalsCount;
    }

    public final int getGoalsPassed() {
        return this.goalsPassed;
    }

    public final boolean getStarted() {
        return this.started;
    }

    public final boolean getCompleted() {
        return this.completed;
    }

    public final boolean getAvailable() {
        return this.available;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public FreeSpeakingSelectedTopicItem(com.lolaspeak.lolaspeak.networking.model.speak.FreeSpeakingTopicItem r15, com.lolaspeak.lolaspeak.networking.model.speak.FreeSpeakingCategory r16, boolean r17) {
        /*
            r14 = this;
            java.lang.String r0 = "model"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r15, r0)
            int r2 = r15.getId()
            java.lang.String r0 = r15.getImage()
            java.lang.String r1 = ""
            if (r0 != 0) goto L13
            r3 = r1
            goto L14
        L13:
            r3 = r0
        L14:
            java.lang.String r0 = r15.getSmallImage()
            if (r0 != 0) goto L1c
            r4 = r1
            goto L1d
        L1c:
            r4 = r0
        L1d:
            if (r16 == 0) goto L28
            java.lang.String r0 = r16.getImage()
            if (r0 != 0) goto L26
            goto L28
        L26:
            r5 = r0
            goto L29
        L28:
            r5 = r1
        L29:
            if (r16 == 0) goto L34
            java.lang.String r0 = r16.getSmallImage()
            if (r0 != 0) goto L32
            goto L34
        L32:
            r6 = r0
            goto L35
        L34:
            r6 = r1
        L35:
            java.lang.String r0 = r15.getDescription()
            if (r0 != 0) goto L3d
            r7 = r1
            goto L3e
        L3d:
            r7 = r0
        L3e:
            if (r16 == 0) goto L49
            java.lang.String r0 = r16.getName()
            if (r0 != 0) goto L47
            goto L49
        L47:
            r8 = r0
            goto L4a
        L49:
            r8 = r1
        L4a:
            int r9 = r15.getGoalsCount()
            com.lolaspeak.lolaspeak.networking.model.speak.FreeSpeakingItemProgress r0 = r15.getProgress()
            r1 = 0
            if (r0 == 0) goto L5b
            int r0 = r0.getGoalsPassed()
            r10 = r0
            goto L5c
        L5b:
            r10 = r1
        L5c:
            com.lolaspeak.lolaspeak.networking.model.speak.FreeSpeakingItemProgress r0 = r15.getProgress()
            if (r0 == 0) goto L65
            r0 = 1
            r11 = r0
            goto L66
        L65:
            r11 = r1
        L66:
            com.lolaspeak.lolaspeak.networking.model.speak.FreeSpeakingItemProgress r15 = r15.getProgress()
            if (r15 == 0) goto L70
            boolean r1 = r15.getCompleted()
        L70:
            r13 = r17
            r12 = r1
            r1 = r14
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.freespeaking.model.FreeSpeakingSelectedTopicItem.<init>(com.lolaspeak.lolaspeak.networking.model.speak.FreeSpeakingTopicItem, com.lolaspeak.lolaspeak.networking.model.speak.FreeSpeakingCategory, boolean):void");
    }
}
