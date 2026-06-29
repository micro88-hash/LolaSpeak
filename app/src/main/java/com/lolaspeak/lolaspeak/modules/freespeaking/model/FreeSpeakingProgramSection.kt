package com.lolaspeak.lolaspeak.modules.freespeaking.model;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyWordsProgressRequest;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FreeSpeakingProgramSection.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001b\b\u0086\b\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\b\u000f\u0010\u0010B'\b\u0016\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\u0006\u0010\u000b\u001a\u00020\b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\b\u000f\u0010\u0013J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\t\u0010\"\u001a\u00020\u0005HÆ\u0003J\t\u0010#\u001a\u00020\bHÆ\u0003J\t\u0010$\u001a\u00020\bHÆ\u0003J\t\u0010%\u001a\u00020\bHÆ\u0003J\t\u0010&\u001a\u00020\bHÆ\u0003J\u000f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u000e0\rHÆ\u0003J_\u0010(\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\b2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rHÆ\u0001J\u0013\u0010)\u001a\u00020\b2\b\u0010*\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010+\u001a\u00020\u0003HÖ\u0001J\t\u0010,\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001aR\u0011\u0010\n\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001aR\u0011\u0010\u000b\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001aR\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001f¨\u0006-"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/freespeaking/model/FreeSpeakingProgramSection;", "", "id", "", "name", "", "image", "completed", "", "locked", "available", "expanded", "items", "", "Lcom/lolaspeak/lolaspeak/modules/freespeaking/model/FreeSpeakingProgramItem;", "<init>", "(ILjava/lang/String;Ljava/lang/String;ZZZZLjava/util/List;)V", "model", "Lcom/lolaspeak/lolaspeak/networking/model/speak/FreeSpeakingProgramSection;", "(Lcom/lolaspeak/lolaspeak/networking/model/speak/FreeSpeakingProgramSection;ZLjava/util/List;)V", "getId", "()I", "getName", "()Ljava/lang/String;", "getImage", "getCompleted", "()Z", "getLocked", "getAvailable", "getExpanded", "getItems", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class FreeSpeakingProgramSection {
    private final boolean available;
    private final boolean completed;
    private final boolean expanded;
    private final int id;
    private final String image;
    private final List<FreeSpeakingProgramItem> items;
    private final boolean locked;
    private final String name;

    public static /* synthetic */ FreeSpeakingProgramSection copy$default(FreeSpeakingProgramSection freeSpeakingProgramSection, int i, String str, String str2, boolean z, boolean z2, boolean z3, boolean z4, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = freeSpeakingProgramSection.id;
        }
        if ((i2 & 2) != 0) {
            str = freeSpeakingProgramSection.name;
        }
        if ((i2 & 4) != 0) {
            str2 = freeSpeakingProgramSection.image;
        }
        if ((i2 & 8) != 0) {
            z = freeSpeakingProgramSection.completed;
        }
        if ((i2 & 16) != 0) {
            z2 = freeSpeakingProgramSection.locked;
        }
        if ((i2 & 32) != 0) {
            z3 = freeSpeakingProgramSection.available;
        }
        if ((i2 & 64) != 0) {
            z4 = freeSpeakingProgramSection.expanded;
        }
        if ((i2 & 128) != 0) {
            list = freeSpeakingProgramSection.items;
        }
        boolean z5 = z4;
        List list2 = list;
        boolean z6 = z2;
        boolean z7 = z3;
        return freeSpeakingProgramSection.copy(i, str, str2, z, z6, z7, z5, list2);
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
    public final boolean getCompleted() {
        return this.completed;
    }

    /* renamed from: component5, reason: from getter */
    public final boolean getLocked() {
        return this.locked;
    }

    /* renamed from: component6, reason: from getter */
    public final boolean getAvailable() {
        return this.available;
    }

    /* renamed from: component7, reason: from getter */
    public final boolean getExpanded() {
        return this.expanded;
    }

    public final List<FreeSpeakingProgramItem> component8() {
        return this.items;
    }

    public final FreeSpeakingProgramSection copy(int id, String name, String image, boolean completed, boolean locked, boolean available, boolean expanded, List<FreeSpeakingProgramItem> items) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(image, "image");
        Intrinsics.checkNotNullParameter(items, "items");
        return new FreeSpeakingProgramSection(id, name, image, completed, locked, available, expanded, items);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FreeSpeakingProgramSection)) {
            return false;
        }
        FreeSpeakingProgramSection freeSpeakingProgramSection = (FreeSpeakingProgramSection) other;
        return this.id == freeSpeakingProgramSection.id && Intrinsics.areEqual(this.name, freeSpeakingProgramSection.name) && Intrinsics.areEqual(this.image, freeSpeakingProgramSection.image) && this.completed == freeSpeakingProgramSection.completed && this.locked == freeSpeakingProgramSection.locked && this.available == freeSpeakingProgramSection.available && this.expanded == freeSpeakingProgramSection.expanded && Intrinsics.areEqual(this.items, freeSpeakingProgramSection.items);
    }

    public int hashCode() {
        return (((((((((((((Integer.hashCode(this.id) * 31) + this.name.hashCode()) * 31) + this.image.hashCode()) * 31) + Boolean.hashCode(this.completed)) * 31) + Boolean.hashCode(this.locked)) * 31) + Boolean.hashCode(this.available)) * 31) + Boolean.hashCode(this.expanded)) * 31) + this.items.hashCode();
    }

    public String toString() {
        return "FreeSpeakingProgramSection(id=" + this.id + ", name=" + this.name + ", image=" + this.image + ", completed=" + this.completed + ", locked=" + this.locked + ", available=" + this.available + ", expanded=" + this.expanded + ", items=" + this.items + ")";
    }

    public FreeSpeakingProgramSection(int i, String name, String image, boolean z, boolean z2, boolean z3, boolean z4, List<FreeSpeakingProgramItem> items) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(image, "image");
        Intrinsics.checkNotNullParameter(items, "items");
        this.id = i;
        this.name = name;
        this.image = image;
        this.completed = z;
        this.locked = z2;
        this.available = z3;
        this.expanded = z4;
        this.items = items;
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

    public final boolean getCompleted() {
        return this.completed;
    }

    public final boolean getLocked() {
        return this.locked;
    }

    public final boolean getAvailable() {
        return this.available;
    }

    public final boolean getExpanded() {
        return this.expanded;
    }

    public final List<FreeSpeakingProgramItem> getItems() {
        return this.items;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public FreeSpeakingProgramSection(com.lolaspeak.lolaspeak.networking.model.speak.FreeSpeakingProgramSection r11, boolean r12, java.util.List<com.lolaspeak.lolaspeak.modules.freespeaking.model.FreeSpeakingProgramItem> r13) {
        /*
            r10 = this;
            java.lang.String r0 = "model"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            java.lang.String r0 = "items"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            int r2 = r11.getId()
            java.lang.String r3 = r11.getName()
            java.lang.String r0 = r11.getSmallImage()
            if (r0 != 0) goto L1a
            java.lang.String r0 = ""
        L1a:
            r4 = r0
            boolean r5 = r11.getCompleted()
            boolean r6 = r11.getLocked()
            boolean r7 = r11.getAvailable()
            r1 = r10
            r8 = r12
            r9 = r13
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.freespeaking.model.FreeSpeakingProgramSection.<init>(com.lolaspeak.lolaspeak.networking.model.speak.FreeSpeakingProgramSection, boolean, java.util.List):void");
    }
}
