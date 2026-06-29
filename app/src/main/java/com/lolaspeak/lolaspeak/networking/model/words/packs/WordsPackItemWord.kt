package com.lolaspeak.lolaspeak.networking.model.words.packs;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WordsPackItemWord.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\nHÆ\u0003JO\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\nHÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020\u0003HÖ\u0001J\t\u0010!\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0019\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006\""}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/words/packs/WordsPackItemWord;", "", "id", "", "transcription", "", "translation", "text", "voiceOver", "description", "", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getId", "()I", "getTranscription", "()Ljava/lang/String;", "getTranslation", "getText", "getVoiceOver", "getDescription", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class WordsPackItemWord {
    private final List<String> description;
    private final int id;
    private final String text;
    private final String transcription;
    private final String translation;

    @SerializedName("voice_over")
    private final String voiceOver;

    public static /* synthetic */ WordsPackItemWord copy$default(WordsPackItemWord wordsPackItemWord, int i, String str, String str2, String str3, String str4, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = wordsPackItemWord.id;
        }
        if ((i2 & 2) != 0) {
            str = wordsPackItemWord.transcription;
        }
        if ((i2 & 4) != 0) {
            str2 = wordsPackItemWord.translation;
        }
        if ((i2 & 8) != 0) {
            str3 = wordsPackItemWord.text;
        }
        if ((i2 & 16) != 0) {
            str4 = wordsPackItemWord.voiceOver;
        }
        if ((i2 & 32) != 0) {
            list = wordsPackItemWord.description;
        }
        String str5 = str4;
        List list2 = list;
        return wordsPackItemWord.copy(i, str, str2, str3, str5, list2);
    }

    /* renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* renamed from: component2, reason: from getter */
    public final String getTranscription() {
        return this.transcription;
    }

    /* renamed from: component3, reason: from getter */
    public final String getTranslation() {
        return this.translation;
    }

    /* renamed from: component4, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* renamed from: component5, reason: from getter */
    public final String getVoiceOver() {
        return this.voiceOver;
    }

    public final List<String> component6() {
        return this.description;
    }

    public final WordsPackItemWord copy(int id, String transcription, String translation, String text, String voiceOver, List<String> description) {
        Intrinsics.checkNotNullParameter(transcription, "transcription");
        Intrinsics.checkNotNullParameter(translation, "translation");
        Intrinsics.checkNotNullParameter(text, "text");
        return new WordsPackItemWord(id, transcription, translation, text, voiceOver, description);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WordsPackItemWord)) {
            return false;
        }
        WordsPackItemWord wordsPackItemWord = (WordsPackItemWord) other;
        return this.id == wordsPackItemWord.id && Intrinsics.areEqual(this.transcription, wordsPackItemWord.transcription) && Intrinsics.areEqual(this.translation, wordsPackItemWord.translation) && Intrinsics.areEqual(this.text, wordsPackItemWord.text) && Intrinsics.areEqual(this.voiceOver, wordsPackItemWord.voiceOver) && Intrinsics.areEqual(this.description, wordsPackItemWord.description);
    }

    public int hashCode() {
        int hashCode = ((((((Integer.hashCode(this.id) * 31) + this.transcription.hashCode()) * 31) + this.translation.hashCode()) * 31) + this.text.hashCode()) * 31;
        String str = this.voiceOver;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        List<String> list = this.description;
        return hashCode2 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "WordsPackItemWord(id=" + this.id + ", transcription=" + this.transcription + ", translation=" + this.translation + ", text=" + this.text + ", voiceOver=" + this.voiceOver + ", description=" + this.description + ")";
    }

    public WordsPackItemWord(int i, String transcription, String translation, String text, String str, List<String> list) {
        Intrinsics.checkNotNullParameter(transcription, "transcription");
        Intrinsics.checkNotNullParameter(translation, "translation");
        Intrinsics.checkNotNullParameter(text, "text");
        this.id = i;
        this.transcription = transcription;
        this.translation = translation;
        this.text = text;
        this.voiceOver = str;
        this.description = list;
    }

    public final int getId() {
        return this.id;
    }

    public final String getTranscription() {
        return this.transcription;
    }

    public final String getTranslation() {
        return this.translation;
    }

    public final String getText() {
        return this.text;
    }

    public final String getVoiceOver() {
        return this.voiceOver;
    }

    public final List<String> getDescription() {
        return this.description;
    }
}
