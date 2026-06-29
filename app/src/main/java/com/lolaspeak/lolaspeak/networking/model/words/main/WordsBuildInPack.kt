package com.lolaspeak.lolaspeak.networking.model.words.main;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WordsBuildInPack.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001f\b\u0086\b\u0018\u00002\u00020\u0001BS\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0005HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u000bHÆ\u0003J\t\u0010%\u001a\u00020\rHÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0005HÆ\u0003Jg\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010(\u001a\u00020\r2\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010*\u001a\u00020\u0003HÖ\u0001J\t\u0010+\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0016\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0012R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0016\u0010\f\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0014¨\u0006,"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/words/main/WordsBuildInPack;", "", "id", "", "title", "", "cover", "position", "translation", "wordsCount", "progress", "Lcom/lolaspeak/lolaspeak/networking/model/words/main/WordsPackProgress;", "availableForFree", "", "englishLevel", "<init>", "(ILjava/lang/String;Ljava/lang/String;ILjava/lang/String;ILcom/lolaspeak/lolaspeak/networking/model/words/main/WordsPackProgress;ZLjava/lang/String;)V", "getId", "()I", "getTitle", "()Ljava/lang/String;", "getCover", "getPosition", "getTranslation", "getWordsCount", "getProgress", "()Lcom/lolaspeak/lolaspeak/networking/model/words/main/WordsPackProgress;", "getAvailableForFree", "()Z", "getEnglishLevel", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class WordsBuildInPack {

    @SerializedName("available_for_free")
    private final boolean availableForFree;
    private final String cover;

    @SerializedName("english_level")
    private final String englishLevel;
    private final int id;
    private final int position;
    private final WordsPackProgress progress;
    private final String title;
    private final String translation;

    @SerializedName("words_count")
    private final int wordsCount;

    public static /* synthetic */ WordsBuildInPack copy$default(WordsBuildInPack wordsBuildInPack, int i, String str, String str2, int i2, String str3, int i3, WordsPackProgress wordsPackProgress, boolean z, String str4, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = wordsBuildInPack.id;
        }
        if ((i4 & 2) != 0) {
            str = wordsBuildInPack.title;
        }
        if ((i4 & 4) != 0) {
            str2 = wordsBuildInPack.cover;
        }
        if ((i4 & 8) != 0) {
            i2 = wordsBuildInPack.position;
        }
        if ((i4 & 16) != 0) {
            str3 = wordsBuildInPack.translation;
        }
        if ((i4 & 32) != 0) {
            i3 = wordsBuildInPack.wordsCount;
        }
        if ((i4 & 64) != 0) {
            wordsPackProgress = wordsBuildInPack.progress;
        }
        if ((i4 & 128) != 0) {
            z = wordsBuildInPack.availableForFree;
        }
        if ((i4 & 256) != 0) {
            str4 = wordsBuildInPack.englishLevel;
        }
        boolean z2 = z;
        String str5 = str4;
        int i5 = i3;
        WordsPackProgress wordsPackProgress2 = wordsPackProgress;
        String str6 = str3;
        String str7 = str2;
        return wordsBuildInPack.copy(i, str, str7, i2, str6, i5, wordsPackProgress2, z2, str5);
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
    public final String getCover() {
        return this.cover;
    }

    /* renamed from: component4, reason: from getter */
    public final int getPosition() {
        return this.position;
    }

    /* renamed from: component5, reason: from getter */
    public final String getTranslation() {
        return this.translation;
    }

    /* renamed from: component6, reason: from getter */
    public final int getWordsCount() {
        return this.wordsCount;
    }

    /* renamed from: component7, reason: from getter */
    public final WordsPackProgress getProgress() {
        return this.progress;
    }

    /* renamed from: component8, reason: from getter */
    public final boolean getAvailableForFree() {
        return this.availableForFree;
    }

    /* renamed from: component9, reason: from getter */
    public final String getEnglishLevel() {
        return this.englishLevel;
    }

    public final WordsBuildInPack copy(int id, String title, String cover, int position, String translation, int wordsCount, WordsPackProgress progress, boolean availableForFree, String englishLevel) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(translation, "translation");
        Intrinsics.checkNotNullParameter(progress, "progress");
        return new WordsBuildInPack(id, title, cover, position, translation, wordsCount, progress, availableForFree, englishLevel);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WordsBuildInPack)) {
            return false;
        }
        WordsBuildInPack wordsBuildInPack = (WordsBuildInPack) other;
        return this.id == wordsBuildInPack.id && Intrinsics.areEqual(this.title, wordsBuildInPack.title) && Intrinsics.areEqual(this.cover, wordsBuildInPack.cover) && this.position == wordsBuildInPack.position && Intrinsics.areEqual(this.translation, wordsBuildInPack.translation) && this.wordsCount == wordsBuildInPack.wordsCount && Intrinsics.areEqual(this.progress, wordsBuildInPack.progress) && this.availableForFree == wordsBuildInPack.availableForFree && Intrinsics.areEqual(this.englishLevel, wordsBuildInPack.englishLevel);
    }

    public int hashCode() {
        int hashCode = ((Integer.hashCode(this.id) * 31) + this.title.hashCode()) * 31;
        String str = this.cover;
        int hashCode2 = (((((((((((hashCode + (str == null ? 0 : str.hashCode())) * 31) + Integer.hashCode(this.position)) * 31) + this.translation.hashCode()) * 31) + Integer.hashCode(this.wordsCount)) * 31) + this.progress.hashCode()) * 31) + Boolean.hashCode(this.availableForFree)) * 31;
        String str2 = this.englishLevel;
        return hashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "WordsBuildInPack(id=" + this.id + ", title=" + this.title + ", cover=" + this.cover + ", position=" + this.position + ", translation=" + this.translation + ", wordsCount=" + this.wordsCount + ", progress=" + this.progress + ", availableForFree=" + this.availableForFree + ", englishLevel=" + this.englishLevel + ")";
    }

    public WordsBuildInPack(int i, String title, String str, int i2, String translation, int i3, WordsPackProgress progress, boolean z, String str2) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(translation, "translation");
        Intrinsics.checkNotNullParameter(progress, "progress");
        this.id = i;
        this.title = title;
        this.cover = str;
        this.position = i2;
        this.translation = translation;
        this.wordsCount = i3;
        this.progress = progress;
        this.availableForFree = z;
        this.englishLevel = str2;
    }

    public final int getId() {
        return this.id;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getCover() {
        return this.cover;
    }

    public final int getPosition() {
        return this.position;
    }

    public final String getTranslation() {
        return this.translation;
    }

    public final int getWordsCount() {
        return this.wordsCount;
    }

    public final WordsPackProgress getProgress() {
        return this.progress;
    }

    public final boolean getAvailableForFree() {
        return this.availableForFree;
    }

    public final String getEnglishLevel() {
        return this.englishLevel;
    }
}
