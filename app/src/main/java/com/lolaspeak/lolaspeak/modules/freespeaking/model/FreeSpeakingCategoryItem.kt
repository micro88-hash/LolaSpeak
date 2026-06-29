package com.lolaspeak.lolaspeak.modules.freespeaking.model;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FreeSpeakingCategoryItem.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0016\b\u0086\b\u0018\u0000 #2\u00020\u0001:\u0001#B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fB\u0011\b\u0016\u0012\u0006\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u000b\u0010\u000fJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\nHÆ\u0003JE\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010\u001f\u001a\u00020\n2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\u0003HÖ\u0001J\t\u0010\"\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0017¨\u0006$"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/freespeaking/model/FreeSpeakingCategoryItem;", "", "id", "", "name", "", "image", "totalTopics", "completedTopics", "isMyTopicsItem", "", "<init>", "(ILjava/lang/String;Ljava/lang/String;IIZ)V", "model", "Lcom/lolaspeak/lolaspeak/networking/model/speak/FreeSpeakingCategory;", "(Lcom/lolaspeak/lolaspeak/networking/model/speak/FreeSpeakingCategory;)V", "getId", "()I", "getName", "()Ljava/lang/String;", "getImage", "getTotalTopics", "getCompletedTopics", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "toString", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class FreeSpeakingCategoryItem {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final int completedTopics;
    private final int id;
    private final String image;
    private final boolean isMyTopicsItem;
    private final String name;
    private final int totalTopics;

    public static /* synthetic */ FreeSpeakingCategoryItem copy$default(FreeSpeakingCategoryItem freeSpeakingCategoryItem, int i, String str, String str2, int i2, int i3, boolean z, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = freeSpeakingCategoryItem.id;
        }
        if ((i4 & 2) != 0) {
            str = freeSpeakingCategoryItem.name;
        }
        if ((i4 & 4) != 0) {
            str2 = freeSpeakingCategoryItem.image;
        }
        if ((i4 & 8) != 0) {
            i2 = freeSpeakingCategoryItem.totalTopics;
        }
        if ((i4 & 16) != 0) {
            i3 = freeSpeakingCategoryItem.completedTopics;
        }
        if ((i4 & 32) != 0) {
            z = freeSpeakingCategoryItem.isMyTopicsItem;
        }
        int i5 = i3;
        boolean z2 = z;
        return freeSpeakingCategoryItem.copy(i, str, str2, i2, i5, z2);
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
    public final boolean getIsMyTopicsItem() {
        return this.isMyTopicsItem;
    }

    public final FreeSpeakingCategoryItem copy(int id, String name, String image, int totalTopics, int completedTopics, boolean isMyTopicsItem) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(image, "image");
        return new FreeSpeakingCategoryItem(id, name, image, totalTopics, completedTopics, isMyTopicsItem);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FreeSpeakingCategoryItem)) {
            return false;
        }
        FreeSpeakingCategoryItem freeSpeakingCategoryItem = (FreeSpeakingCategoryItem) other;
        return this.id == freeSpeakingCategoryItem.id && Intrinsics.areEqual(this.name, freeSpeakingCategoryItem.name) && Intrinsics.areEqual(this.image, freeSpeakingCategoryItem.image) && this.totalTopics == freeSpeakingCategoryItem.totalTopics && this.completedTopics == freeSpeakingCategoryItem.completedTopics && this.isMyTopicsItem == freeSpeakingCategoryItem.isMyTopicsItem;
    }

    public int hashCode() {
        return (((((((((Integer.hashCode(this.id) * 31) + this.name.hashCode()) * 31) + this.image.hashCode()) * 31) + Integer.hashCode(this.totalTopics)) * 31) + Integer.hashCode(this.completedTopics)) * 31) + Boolean.hashCode(this.isMyTopicsItem);
    }

    public String toString() {
        return "FreeSpeakingCategoryItem(id=" + this.id + ", name=" + this.name + ", image=" + this.image + ", totalTopics=" + this.totalTopics + ", completedTopics=" + this.completedTopics + ", isMyTopicsItem=" + this.isMyTopicsItem + ")";
    }

    public FreeSpeakingCategoryItem(int i, String name, String image, int i2, int i3, boolean z) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(image, "image");
        this.id = i;
        this.name = name;
        this.image = image;
        this.totalTopics = i2;
        this.completedTopics = i3;
        this.isMyTopicsItem = z;
    }

    public final int getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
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

    public final boolean isMyTopicsItem() {
        return this.isMyTopicsItem;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public FreeSpeakingCategoryItem(com.lolaspeak.lolaspeak.networking.model.speak.FreeSpeakingCategory r9) {
        /*
            r8 = this;
            java.lang.String r0 = "model"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            int r2 = r9.getId()
            java.lang.String r3 = r9.getName()
            java.lang.String r0 = r9.getImage()
            if (r0 != 0) goto L15
            java.lang.String r0 = ""
        L15:
            r4 = r0
            com.lolaspeak.lolaspeak.networking.model.speak.FreeSpeakingCategoryProgress r0 = r9.getProgress()
            r1 = 0
            if (r0 == 0) goto L23
            int r0 = r0.getTotal()
            r5 = r0
            goto L24
        L23:
            r5 = r1
        L24:
            com.lolaspeak.lolaspeak.networking.model.speak.FreeSpeakingCategoryProgress r9 = r9.getProgress()
            if (r9 == 0) goto L2e
            int r1 = r9.getCompleted()
        L2e:
            r6 = r1
            r7 = 0
            r1 = r8
            r1.<init>(r2, r3, r4, r5, r6, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.freespeaking.model.FreeSpeakingCategoryItem.<init>(com.lolaspeak.lolaspeak.networking.model.speak.FreeSpeakingCategory):void");
    }

    /* compiled from: FreeSpeakingCategoryItem.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/freespeaking/model/FreeSpeakingCategoryItem$Companion;", "", "<init>", "()V", "createMyTopicsItem", "Lcom/lolaspeak/lolaspeak/modules/freespeaking/model/FreeSpeakingCategoryItem;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final FreeSpeakingCategoryItem createMyTopicsItem() {
            return new FreeSpeakingCategoryItem(0, "", "", 0, 0, true);
        }
    }
}
