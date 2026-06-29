package com.lolaspeak.lolaspeak.networking.model.speak;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyWordsProgressRequest;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FreeSpeakingProgramSection.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u001c\b\u0086\b\u0018\u00002\u00020\u0001BQ\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010!\u001a\u00020\tHÆ\u0003J\t\u0010\"\u001a\u00020\tHÆ\u0003J\t\u0010#\u001a\u00020\tHÆ\u0003J\u000f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u000e0\rHÆ\u0003Jc\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rHÆ\u0001J\u0013\u0010&\u001a\u00020\t2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010(\u001a\u00020\u0003HÖ\u0001J\t\u0010)\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0011\u0010\u000b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0018R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001c¨\u0006*"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/speak/FreeSpeakingProgramSection;", "", "id", "", "name", "", "image", "smallImage", "completed", "", "locked", "available", "items", "", "Lcom/lolaspeak/lolaspeak/networking/model/speak/FreeSpeakingProgramItem;", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZLjava/util/List;)V", "getId", "()I", "getName", "()Ljava/lang/String;", "getImage", "getSmallImage", "getCompleted", "()Z", "getLocked", "getAvailable", "getItems", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class FreeSpeakingProgramSection {
    private final boolean available;
    private final boolean completed;
    private final int id;
    private final String image;
    private final List<FreeSpeakingProgramItem> items;
    private final boolean locked;
    private final String name;
    private final String smallImage;

    public static /* synthetic */ FreeSpeakingProgramSection copy$default(FreeSpeakingProgramSection freeSpeakingProgramSection, int i, String str, String str2, String str3, boolean z, boolean z2, boolean z3, List list, int i2, Object obj) {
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
            str3 = freeSpeakingProgramSection.smallImage;
        }
        if ((i2 & 16) != 0) {
            z = freeSpeakingProgramSection.completed;
        }
        if ((i2 & 32) != 0) {
            z2 = freeSpeakingProgramSection.locked;
        }
        if ((i2 & 64) != 0) {
            z3 = freeSpeakingProgramSection.available;
        }
        if ((i2 & 128) != 0) {
            list = freeSpeakingProgramSection.items;
        }
        boolean z4 = z3;
        List list2 = list;
        boolean z5 = z;
        boolean z6 = z2;
        return freeSpeakingProgramSection.copy(i, str, str2, str3, z5, z6, z4, list2);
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
    public final String getSmallImage() {
        return this.smallImage;
    }

    /* renamed from: component5, reason: from getter */
    public final boolean getCompleted() {
        return this.completed;
    }

    /* renamed from: component6, reason: from getter */
    public final boolean getLocked() {
        return this.locked;
    }

    /* renamed from: component7, reason: from getter */
    public final boolean getAvailable() {
        return this.available;
    }

    public final List<FreeSpeakingProgramItem> component8() {
        return this.items;
    }

    public final FreeSpeakingProgramSection copy(int id, String name, String image, String smallImage, boolean completed, boolean locked, boolean available, List<FreeSpeakingProgramItem> items) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(items, "items");
        return new FreeSpeakingProgramSection(id, name, image, smallImage, completed, locked, available, items);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FreeSpeakingProgramSection)) {
            return false;
        }
        FreeSpeakingProgramSection freeSpeakingProgramSection = (FreeSpeakingProgramSection) other;
        return this.id == freeSpeakingProgramSection.id && Intrinsics.areEqual(this.name, freeSpeakingProgramSection.name) && Intrinsics.areEqual(this.image, freeSpeakingProgramSection.image) && Intrinsics.areEqual(this.smallImage, freeSpeakingProgramSection.smallImage) && this.completed == freeSpeakingProgramSection.completed && this.locked == freeSpeakingProgramSection.locked && this.available == freeSpeakingProgramSection.available && Intrinsics.areEqual(this.items, freeSpeakingProgramSection.items);
    }

    public int hashCode() {
        int hashCode = ((Integer.hashCode(this.id) * 31) + this.name.hashCode()) * 31;
        String str = this.image;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.smallImage;
        return ((((((((hashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + Boolean.hashCode(this.completed)) * 31) + Boolean.hashCode(this.locked)) * 31) + Boolean.hashCode(this.available)) * 31) + this.items.hashCode();
    }

    public String toString() {
        return "FreeSpeakingProgramSection(id=" + this.id + ", name=" + this.name + ", image=" + this.image + ", smallImage=" + this.smallImage + ", completed=" + this.completed + ", locked=" + this.locked + ", available=" + this.available + ", items=" + this.items + ")";
    }

    public FreeSpeakingProgramSection(int i, String name, String str, String str2, boolean z, boolean z2, boolean z3, List<FreeSpeakingProgramItem> items) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(items, "items");
        this.id = i;
        this.name = name;
        this.image = str;
        this.smallImage = str2;
        this.completed = z;
        this.locked = z2;
        this.available = z3;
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

    public final String getSmallImage() {
        return this.smallImage;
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

    public final List<FreeSpeakingProgramItem> getItems() {
        return this.items;
    }
}
