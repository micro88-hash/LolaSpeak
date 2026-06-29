package com.lolaspeak.lolaspeak.networking.model.speak;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.SerializedName;
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyWordsProgressRequest;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PhrasePack.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b!\b\u0086\b\u0018\u00002\u00020\u0001Ba\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00030\tHÆ\u0003J\t\u0010%\u001a\u00020\u0005HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u000eHÆ\u0003J\t\u0010)\u001a\u00020\u000eHÆ\u0003Jw\u0010*\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t2\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u000eHÆ\u0001J\u0013\u0010+\u001a\u00020\u000e2\b\u0010,\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010-\u001a\u00020\u0003HÖ\u0001J\t\u0010.\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0015R\u0016\u0010\u000b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0013R\u0016\u0010\f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0013R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u000f\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001e¨\u0006/"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/speak/PhrasePack;", "", "id", "", "title", "", "description", "cover", "categories", "", "level", "phrasesCount", "completedPhrasesCount", "available", "", "completed", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;IIZZ)V", "getId", "()I", "getTitle", "()Ljava/lang/String;", "getDescription", "getCover", "getCategories", "()Ljava/util/List;", "getLevel", "getPhrasesCount", "getCompletedPhrasesCount", "getAvailable", "()Z", "getCompleted", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "other", "hashCode", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class PhrasePack {
    private final boolean available;
    private final List<Integer> categories;
    private final boolean completed;

    @SerializedName("completed_phrases_count")
    private final int completedPhrasesCount;
    private final String cover;
    private final String description;
    private final int id;
    private final String level;

    @SerializedName("phrases_count")
    private final int phrasesCount;
    private final String title;

    public static /* synthetic */ PhrasePack copy$default(PhrasePack phrasePack, int i, String str, String str2, String str3, List list, String str4, int i2, int i3, boolean z, boolean z2, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = phrasePack.id;
        }
        if ((i4 & 2) != 0) {
            str = phrasePack.title;
        }
        if ((i4 & 4) != 0) {
            str2 = phrasePack.description;
        }
        if ((i4 & 8) != 0) {
            str3 = phrasePack.cover;
        }
        if ((i4 & 16) != 0) {
            list = phrasePack.categories;
        }
        if ((i4 & 32) != 0) {
            str4 = phrasePack.level;
        }
        if ((i4 & 64) != 0) {
            i2 = phrasePack.phrasesCount;
        }
        if ((i4 & 128) != 0) {
            i3 = phrasePack.completedPhrasesCount;
        }
        if ((i4 & 256) != 0) {
            z = phrasePack.available;
        }
        if ((i4 & 512) != 0) {
            z2 = phrasePack.completed;
        }
        boolean z3 = z;
        boolean z4 = z2;
        int i5 = i2;
        int i6 = i3;
        List list2 = list;
        String str5 = str4;
        return phrasePack.copy(i, str, str2, str3, list2, str5, i5, i6, z3, z4);
    }

    /* renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* renamed from: component10, reason: from getter */
    public final boolean getCompleted() {
        return this.completed;
    }

    /* renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* renamed from: component3, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* renamed from: component4, reason: from getter */
    public final String getCover() {
        return this.cover;
    }

    public final List<Integer> component5() {
        return this.categories;
    }

    /* renamed from: component6, reason: from getter */
    public final String getLevel() {
        return this.level;
    }

    /* renamed from: component7, reason: from getter */
    public final int getPhrasesCount() {
        return this.phrasesCount;
    }

    /* renamed from: component8, reason: from getter */
    public final int getCompletedPhrasesCount() {
        return this.completedPhrasesCount;
    }

    /* renamed from: component9, reason: from getter */
    public final boolean getAvailable() {
        return this.available;
    }

    public final PhrasePack copy(int id, String title, String description, String cover, List<Integer> categories, String level, int phrasesCount, int completedPhrasesCount, boolean available, boolean completed) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(categories, "categories");
        Intrinsics.checkNotNullParameter(level, "level");
        return new PhrasePack(id, title, description, cover, categories, level, phrasesCount, completedPhrasesCount, available, completed);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PhrasePack)) {
            return false;
        }
        PhrasePack phrasePack = (PhrasePack) other;
        return this.id == phrasePack.id && Intrinsics.areEqual(this.title, phrasePack.title) && Intrinsics.areEqual(this.description, phrasePack.description) && Intrinsics.areEqual(this.cover, phrasePack.cover) && Intrinsics.areEqual(this.categories, phrasePack.categories) && Intrinsics.areEqual(this.level, phrasePack.level) && this.phrasesCount == phrasePack.phrasesCount && this.completedPhrasesCount == phrasePack.completedPhrasesCount && this.available == phrasePack.available && this.completed == phrasePack.completed;
    }

    public int hashCode() {
        int hashCode = ((Integer.hashCode(this.id) * 31) + this.title.hashCode()) * 31;
        String str = this.description;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.cover;
        return ((((((((((((hashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.categories.hashCode()) * 31) + this.level.hashCode()) * 31) + Integer.hashCode(this.phrasesCount)) * 31) + Integer.hashCode(this.completedPhrasesCount)) * 31) + Boolean.hashCode(this.available)) * 31) + Boolean.hashCode(this.completed);
    }

    public String toString() {
        return "PhrasePack(id=" + this.id + ", title=" + this.title + ", description=" + this.description + ", cover=" + this.cover + ", categories=" + this.categories + ", level=" + this.level + ", phrasesCount=" + this.phrasesCount + ", completedPhrasesCount=" + this.completedPhrasesCount + ", available=" + this.available + ", completed=" + this.completed + ")";
    }

    public PhrasePack(int i, String title, String str, String str2, List<Integer> categories, String level, int i2, int i3, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(categories, "categories");
        Intrinsics.checkNotNullParameter(level, "level");
        this.id = i;
        this.title = title;
        this.description = str;
        this.cover = str2;
        this.categories = categories;
        this.level = level;
        this.phrasesCount = i2;
        this.completedPhrasesCount = i3;
        this.available = z;
        this.completed = z2;
    }

    public final int getId() {
        return this.id;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getCover() {
        return this.cover;
    }

    public final List<Integer> getCategories() {
        return this.categories;
    }

    public final String getLevel() {
        return this.level;
    }

    public final int getPhrasesCount() {
        return this.phrasesCount;
    }

    public final int getCompletedPhrasesCount() {
        return this.completedPhrasesCount;
    }

    public final boolean getAvailable() {
        return this.available;
    }

    public final boolean getCompleted() {
        return this.completed;
    }
}
