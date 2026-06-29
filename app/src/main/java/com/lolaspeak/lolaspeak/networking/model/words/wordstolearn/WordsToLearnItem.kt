package com.lolaspeak.lolaspeak.networking.model.words.wordstolearn;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WordsToLearnItem.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\u0011\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\tHÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0003JO\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020\u0003HÖ\u0001J\t\u0010!\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0019\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0018\u0010\n\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010¨\u0006\""}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/words/wordstolearn/WordsToLearnItem;", "", "id", "", "word", "", "transcription", "translation", "description", "", "voiceOver", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "getId", "()I", "getWord", "()Ljava/lang/String;", "getTranscription", "getTranslation", "getDescription", "()Ljava/util/List;", "getVoiceOver", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class WordsToLearnItem {
    private final List<String> description;
    private final int id;
    private final String transcription;
    private final String translation;

    @SerializedName("voice_over")
    private final String voiceOver;
    private final String word;

    public static /* synthetic */ WordsToLearnItem copy$default(WordsToLearnItem wordsToLearnItem, int i, String str, String str2, String str3, List list, String str4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = wordsToLearnItem.id;
        }
        if ((i2 & 2) != 0) {
            str = wordsToLearnItem.word;
        }
        if ((i2 & 4) != 0) {
            str2 = wordsToLearnItem.transcription;
        }
        if ((i2 & 8) != 0) {
            str3 = wordsToLearnItem.translation;
        }
        if ((i2 & 16) != 0) {
            list = wordsToLearnItem.description;
        }
        if ((i2 & 32) != 0) {
            str4 = wordsToLearnItem.voiceOver;
        }
        List list2 = list;
        String str5 = str4;
        return wordsToLearnItem.copy(i, str, str2, str3, list2, str5);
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
    public final String getTranscription() {
        return this.transcription;
    }

    /* renamed from: component4, reason: from getter */
    public final String getTranslation() {
        return this.translation;
    }

    public final List<String> component5() {
        return this.description;
    }

    /* renamed from: component6, reason: from getter */
    public final String getVoiceOver() {
        return this.voiceOver;
    }

    public final WordsToLearnItem copy(int id, String word, String transcription, String translation, List<String> description, String voiceOver) {
        Intrinsics.checkNotNullParameter(word, "word");
        Intrinsics.checkNotNullParameter(transcription, "transcription");
        Intrinsics.checkNotNullParameter(translation, "translation");
        return new WordsToLearnItem(id, word, transcription, translation, description, voiceOver);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WordsToLearnItem)) {
            return false;
        }
        WordsToLearnItem wordsToLearnItem = (WordsToLearnItem) other;
        return this.id == wordsToLearnItem.id && Intrinsics.areEqual(this.word, wordsToLearnItem.word) && Intrinsics.areEqual(this.transcription, wordsToLearnItem.transcription) && Intrinsics.areEqual(this.translation, wordsToLearnItem.translation) && Intrinsics.areEqual(this.description, wordsToLearnItem.description) && Intrinsics.areEqual(this.voiceOver, wordsToLearnItem.voiceOver);
    }

    public int hashCode() {
        int hashCode = ((((((Integer.hashCode(this.id) * 31) + this.word.hashCode()) * 31) + this.transcription.hashCode()) * 31) + this.translation.hashCode()) * 31;
        List<String> list = this.description;
        int hashCode2 = (hashCode + (list == null ? 0 : list.hashCode())) * 31;
        String str = this.voiceOver;
        return hashCode2 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "WordsToLearnItem(id=" + this.id + ", word=" + this.word + ", transcription=" + this.transcription + ", translation=" + this.translation + ", description=" + this.description + ", voiceOver=" + this.voiceOver + ")";
    }

    public WordsToLearnItem(int i, String word, String transcription, String translation, List<String> list, String str) {
        Intrinsics.checkNotNullParameter(word, "word");
        Intrinsics.checkNotNullParameter(transcription, "transcription");
        Intrinsics.checkNotNullParameter(translation, "translation");
        this.id = i;
        this.word = word;
        this.transcription = transcription;
        this.translation = translation;
        this.description = list;
        this.voiceOver = str;
    }

    public final int getId() {
        return this.id;
    }

    public final String getWord() {
        return this.word;
    }

    public final String getTranscription() {
        return this.transcription;
    }

    public final String getTranslation() {
        return this.translation;
    }

    public final List<String> getDescription() {
        return this.description;
    }

    public final String getVoiceOver() {
        return this.voiceOver;
    }
}
