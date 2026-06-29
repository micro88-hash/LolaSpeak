package com.lolaspeak.lolaspeak.networking.model.words.main;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WordsCategory.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0018\b\u0086\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\t\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\tHÆ\u0003J\u000f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0003JK\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\t2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0001J\u0013\u0010 \u001a\u00020\t2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020\u0003HÖ\u0001J\t\u0010#\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0016\u0010\b\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006$"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/words/main/WordsCategory;", "", "id", "", "title", "", "position", "translation", "availableForFree", "", "packs", "", "Lcom/lolaspeak/lolaspeak/networking/model/words/main/WordsBuildInPack;", "<init>", "(ILjava/lang/String;ILjava/lang/String;ZLjava/util/List;)V", "getId", "()I", "getTitle", "()Ljava/lang/String;", "getPosition", "getTranslation", "getAvailableForFree", "()Z", "getPacks", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class WordsCategory {

    @SerializedName("available_for_free")
    private final boolean availableForFree;
    private final int id;
    private final List<WordsBuildInPack> packs;
    private final int position;
    private final String title;
    private final String translation;

    public static /* synthetic */ WordsCategory copy$default(WordsCategory wordsCategory, int i, String str, int i2, String str2, boolean z, List list, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = wordsCategory.id;
        }
        if ((i3 & 2) != 0) {
            str = wordsCategory.title;
        }
        if ((i3 & 4) != 0) {
            i2 = wordsCategory.position;
        }
        if ((i3 & 8) != 0) {
            str2 = wordsCategory.translation;
        }
        if ((i3 & 16) != 0) {
            z = wordsCategory.availableForFree;
        }
        if ((i3 & 32) != 0) {
            list = wordsCategory.packs;
        }
        boolean z2 = z;
        List list2 = list;
        return wordsCategory.copy(i, str, i2, str2, z2, list2);
    }

    /* renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* renamed from: component3, reason: from getter */
    public final int getPosition() {
        return this.position;
    }

    /* renamed from: component4, reason: from getter */
    public final String getTranslation() {
        return this.translation;
    }

    /* renamed from: component5, reason: from getter */
    public final boolean getAvailableForFree() {
        return this.availableForFree;
    }

    public final List<WordsBuildInPack> component6() {
        return this.packs;
    }

    public final WordsCategory copy(int id, String title, int position, String translation, boolean availableForFree, List<WordsBuildInPack> packs) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(translation, "translation");
        Intrinsics.checkNotNullParameter(packs, "packs");
        return new WordsCategory(id, title, position, translation, availableForFree, packs);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WordsCategory)) {
            return false;
        }
        WordsCategory wordsCategory = (WordsCategory) other;
        return this.id == wordsCategory.id && Intrinsics.areEqual(this.title, wordsCategory.title) && this.position == wordsCategory.position && Intrinsics.areEqual(this.translation, wordsCategory.translation) && this.availableForFree == wordsCategory.availableForFree && Intrinsics.areEqual(this.packs, wordsCategory.packs);
    }

    public int hashCode() {
        return (((((((((Integer.hashCode(this.id) * 31) + this.title.hashCode()) * 31) + Integer.hashCode(this.position)) * 31) + this.translation.hashCode()) * 31) + Boolean.hashCode(this.availableForFree)) * 31) + this.packs.hashCode();
    }

    public String toString() {
        return "WordsCategory(id=" + this.id + ", title=" + this.title + ", position=" + this.position + ", translation=" + this.translation + ", availableForFree=" + this.availableForFree + ", packs=" + this.packs + ")";
    }

    public WordsCategory(int i, String title, int i2, String translation, boolean z, List<WordsBuildInPack> packs) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(translation, "translation");
        Intrinsics.checkNotNullParameter(packs, "packs");
        this.id = i;
        this.title = title;
        this.position = i2;
        this.translation = translation;
        this.availableForFree = z;
        this.packs = packs;
    }

    public final int getId() {
        return this.id;
    }

    public final String getTitle() {
        return this.title;
    }

    public final int getPosition() {
        return this.position;
    }

    public final String getTranslation() {
        return this.translation;
    }

    public final boolean getAvailableForFree() {
        return this.availableForFree;
    }

    public final List<WordsBuildInPack> getPacks() {
        return this.packs;
    }
}
