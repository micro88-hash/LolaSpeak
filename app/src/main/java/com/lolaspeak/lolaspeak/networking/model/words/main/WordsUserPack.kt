package com.lolaspeak.lolaspeak.networking.model.words.main;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WordsUserPack.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\bHÆ\u0003J5\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001b\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001c"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/words/main/WordsUserPack;", "", "id", "", "title", "", "emoji", "progress", "Lcom/lolaspeak/lolaspeak/networking/model/words/main/WordsPackProgress;", "<init>", "(ILjava/lang/String;Ljava/lang/String;Lcom/lolaspeak/lolaspeak/networking/model/words/main/WordsPackProgress;)V", "getId", "()I", "getTitle", "()Ljava/lang/String;", "getEmoji", "getProgress", "()Lcom/lolaspeak/lolaspeak/networking/model/words/main/WordsPackProgress;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class WordsUserPack {
    private final String emoji;
    private final int id;
    private final WordsPackProgress progress;
    private final String title;

    public static /* synthetic */ WordsUserPack copy$default(WordsUserPack wordsUserPack, int i, String str, String str2, WordsPackProgress wordsPackProgress, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = wordsUserPack.id;
        }
        if ((i2 & 2) != 0) {
            str = wordsUserPack.title;
        }
        if ((i2 & 4) != 0) {
            str2 = wordsUserPack.emoji;
        }
        if ((i2 & 8) != 0) {
            wordsPackProgress = wordsUserPack.progress;
        }
        return wordsUserPack.copy(i, str, str2, wordsPackProgress);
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
    public final String getEmoji() {
        return this.emoji;
    }

    /* renamed from: component4, reason: from getter */
    public final WordsPackProgress getProgress() {
        return this.progress;
    }

    public final WordsUserPack copy(int id, String title, String emoji, WordsPackProgress progress) {
        Intrinsics.checkNotNullParameter(title, "title");
        return new WordsUserPack(id, title, emoji, progress);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WordsUserPack)) {
            return false;
        }
        WordsUserPack wordsUserPack = (WordsUserPack) other;
        return this.id == wordsUserPack.id && Intrinsics.areEqual(this.title, wordsUserPack.title) && Intrinsics.areEqual(this.emoji, wordsUserPack.emoji) && Intrinsics.areEqual(this.progress, wordsUserPack.progress);
    }

    public int hashCode() {
        int hashCode = ((Integer.hashCode(this.id) * 31) + this.title.hashCode()) * 31;
        String str = this.emoji;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        WordsPackProgress wordsPackProgress = this.progress;
        return hashCode2 + (wordsPackProgress != null ? wordsPackProgress.hashCode() : 0);
    }

    public String toString() {
        return "WordsUserPack(id=" + this.id + ", title=" + this.title + ", emoji=" + this.emoji + ", progress=" + this.progress + ")";
    }

    public WordsUserPack(int i, String title, String str, WordsPackProgress wordsPackProgress) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.id = i;
        this.title = title;
        this.emoji = str;
        this.progress = wordsPackProgress;
    }

    public final int getId() {
        return this.id;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getEmoji() {
        return this.emoji;
    }

    public final WordsPackProgress getProgress() {
        return this.progress;
    }
}
