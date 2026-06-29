package com.lolaspeak.lolaspeak.networking.model.words.practice;

import androidx.media3.common.MimeTypes;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WordsPracticeItemOption.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003J5\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u001a"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/words/practice/WordsPracticeItemOption;", "", "id", "", "word", "", "translation", "audio", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()I", "getWord", "()Ljava/lang/String;", "getTranslation", "getAudio", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class WordsPracticeItemOption {
    private final String audio;
    private final int id;
    private final String translation;
    private final String word;

    public static /* synthetic */ WordsPracticeItemOption copy$default(WordsPracticeItemOption wordsPracticeItemOption, int i, String str, String str2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = wordsPracticeItemOption.id;
        }
        if ((i2 & 2) != 0) {
            str = wordsPracticeItemOption.word;
        }
        if ((i2 & 4) != 0) {
            str2 = wordsPracticeItemOption.translation;
        }
        if ((i2 & 8) != 0) {
            str3 = wordsPracticeItemOption.audio;
        }
        return wordsPracticeItemOption.copy(i, str, str2, str3);
    }

    /* renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* renamed from: component2, reason: from getter */
    public final String getWord() {
        return this.word;
    }

    /* renamed from: component3, reason: from getter */
    public final String getTranslation() {
        return this.translation;
    }

    /* renamed from: component4, reason: from getter */
    public final String getAudio() {
        return this.audio;
    }

    public final WordsPracticeItemOption copy(int id, String word, String translation, String audio) {
        Intrinsics.checkNotNullParameter(word, "word");
        return new WordsPracticeItemOption(id, word, translation, audio);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WordsPracticeItemOption)) {
            return false;
        }
        WordsPracticeItemOption wordsPracticeItemOption = (WordsPracticeItemOption) other;
        return this.id == wordsPracticeItemOption.id && Intrinsics.areEqual(this.word, wordsPracticeItemOption.word) && Intrinsics.areEqual(this.translation, wordsPracticeItemOption.translation) && Intrinsics.areEqual(this.audio, wordsPracticeItemOption.audio);
    }

    public int hashCode() {
        int hashCode = ((Integer.hashCode(this.id) * 31) + this.word.hashCode()) * 31;
        String str = this.translation;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.audio;
        return hashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "WordsPracticeItemOption(id=" + this.id + ", word=" + this.word + ", translation=" + this.translation + ", audio=" + this.audio + ")";
    }

    public WordsPracticeItemOption(int i, String word, String str, String str2) {
        Intrinsics.checkNotNullParameter(word, "word");
        this.id = i;
        this.word = word;
        this.translation = str;
        this.audio = str2;
    }

    public final int getId() {
        return this.id;
    }

    public final String getWord() {
        return this.word;
    }

    public final String getTranslation() {
        return this.translation;
    }

    public final String getAudio() {
        return this.audio;
    }
}
