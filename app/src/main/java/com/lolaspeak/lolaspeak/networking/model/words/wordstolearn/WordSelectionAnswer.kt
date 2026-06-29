package com.lolaspeak.lolaspeak.networking.model.words.wordstolearn;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.facebook.login.LoginLogger;
import kotlin.Metadata;

/* compiled from: WordSelectionAnswer.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/words/wordstolearn/WordSelectionAnswer;", "", "word", "", "skipped", "", "<init>", "(IZ)V", "getWord", "()I", "getSkipped", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "toString", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class WordSelectionAnswer {
    private final boolean skipped;
    private final int word;

    public static /* synthetic */ WordSelectionAnswer copy$default(WordSelectionAnswer wordSelectionAnswer, int i, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = wordSelectionAnswer.word;
        }
        if ((i2 & 2) != 0) {
            z = wordSelectionAnswer.skipped;
        }
        return wordSelectionAnswer.copy(i, z);
    }

    /* renamed from: component1, reason: from getter */
    public final int getWord() {
        return this.word;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getSkipped() {
        return this.skipped;
    }

    public final WordSelectionAnswer copy(int word, boolean skipped) {
        return new WordSelectionAnswer(word, skipped);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WordSelectionAnswer)) {
            return false;
        }
        WordSelectionAnswer wordSelectionAnswer = (WordSelectionAnswer) other;
        return this.word == wordSelectionAnswer.word && this.skipped == wordSelectionAnswer.skipped;
    }

    public int hashCode() {
        return (Integer.hashCode(this.word) * 31) + Boolean.hashCode(this.skipped);
    }

    public String toString() {
        return "WordSelectionAnswer(word=" + this.word + ", skipped=" + this.skipped + ")";
    }

    public WordSelectionAnswer(int i, boolean z) {
        this.word = i;
        this.skipped = z;
    }

    public final int getWord() {
        return this.word;
    }

    public final boolean getSkipped() {
        return this.skipped;
    }
}
