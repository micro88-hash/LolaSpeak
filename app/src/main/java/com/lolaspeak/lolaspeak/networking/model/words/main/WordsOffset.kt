package com.lolaspeak.lolaspeak.networking.model.words.main;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WordsOffset.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\b\u0016\u0018\u00002\u00020\u0001Ba\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\t\u001a\u00020\n\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\f\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\n¢\u0006\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u001a\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u0017\u0010\u0018R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0015R\u0016\u0010\t\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u001bR\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\f¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0016\u0010\r\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0013R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0013R\u0016\u0010\u000f\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u001bR\u0011\u0010 \u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b!\u0010\u0015¨\u0006\""}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/words/main/WordsOffset;", "", "id", "", "title", "", "lowerOffset", "upperOffset", "englishLevel", "isCurrent", "", "words", "", "wordsCount", "learned", "isCompleted", "<init>", "(ILjava/lang/String;ILjava/lang/Integer;Ljava/lang/String;ZLjava/util/List;IIZ)V", "getId", "()I", "getTitle", "()Ljava/lang/String;", "getLowerOffset", "getUpperOffset", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getEnglishLevel", "()Z", "getWords", "()Ljava/util/List;", "getWordsCount", "getLearned", "analyticsDifficulty", "getAnalyticsDifficulty", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class WordsOffset {

    @SerializedName("english_level")
    private final String englishLevel;
    private final int id;

    @SerializedName("is_completed")
    private final boolean isCompleted;

    @SerializedName("is_current")
    private final boolean isCurrent;
    private final int learned;

    @SerializedName("lower_offset")
    private final int lowerOffset;
    private final String title;

    @SerializedName("upper_offset")
    private final Integer upperOffset;
    private final List<String> words;

    @SerializedName("words_count")
    private final int wordsCount;

    public WordsOffset(int i, String title, int i2, Integer num, String str, boolean z, List<String> words, int i3, int i4, boolean z2) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(words, "words");
        this.id = i;
        this.title = title;
        this.lowerOffset = i2;
        this.upperOffset = num;
        this.englishLevel = str;
        this.isCurrent = z;
        this.words = words;
        this.wordsCount = i3;
        this.learned = i4;
        this.isCompleted = z2;
    }

    public final int getId() {
        return this.id;
    }

    public final String getTitle() {
        return this.title;
    }

    public final int getLowerOffset() {
        return this.lowerOffset;
    }

    public final Integer getUpperOffset() {
        return this.upperOffset;
    }

    public final String getEnglishLevel() {
        return this.englishLevel;
    }

    /* renamed from: isCurrent, reason: from getter */
    public final boolean getIsCurrent() {
        return this.isCurrent;
    }

    public final List<String> getWords() {
        return this.words;
    }

    public final int getWordsCount() {
        return this.wordsCount;
    }

    public final int getLearned() {
        return this.learned;
    }

    /* renamed from: isCompleted, reason: from getter */
    public final boolean getIsCompleted() {
        return this.isCompleted;
    }

    public final String getAnalyticsDifficulty() {
        int i = this.lowerOffset;
        Integer num = this.upperOffset;
        return i + " - " + (num != null ? num.intValue() : 0);
    }
}
