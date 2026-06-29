package com.lolaspeak.lolaspeak.networking.model.favorites;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SentenceToWordsRequest.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\fJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J0\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0013J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/favorites/SentenceToWordsRequest;", "", "sentence", "", "phraseId", "", "englishLevel", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)V", "getSentence", "()Ljava/lang/String;", "getPhraseId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getEnglishLevel", "component1", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)Lcom/lolaspeak/lolaspeak/networking/model/favorites/SentenceToWordsRequest;", "equals", "", "other", "hashCode", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class SentenceToWordsRequest {

    @SerializedName("english_level")
    private final String englishLevel;

    @SerializedName("phrase_id")
    private final Integer phraseId;
    private final String sentence;

    public static /* synthetic */ SentenceToWordsRequest copy$default(SentenceToWordsRequest sentenceToWordsRequest, String str, Integer num, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = sentenceToWordsRequest.sentence;
        }
        if ((i & 2) != 0) {
            num = sentenceToWordsRequest.phraseId;
        }
        if ((i & 4) != 0) {
            str2 = sentenceToWordsRequest.englishLevel;
        }
        return sentenceToWordsRequest.copy(str, num, str2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getSentence() {
        return this.sentence;
    }

    /* renamed from: component2, reason: from getter */
    public final Integer getPhraseId() {
        return this.phraseId;
    }

    /* renamed from: component3, reason: from getter */
    public final String getEnglishLevel() {
        return this.englishLevel;
    }

    public final SentenceToWordsRequest copy(String sentence, Integer phraseId, String englishLevel) {
        Intrinsics.checkNotNullParameter(sentence, "sentence");
        return new SentenceToWordsRequest(sentence, phraseId, englishLevel);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SentenceToWordsRequest)) {
            return false;
        }
        SentenceToWordsRequest sentenceToWordsRequest = (SentenceToWordsRequest) other;
        return Intrinsics.areEqual(this.sentence, sentenceToWordsRequest.sentence) && Intrinsics.areEqual(this.phraseId, sentenceToWordsRequest.phraseId) && Intrinsics.areEqual(this.englishLevel, sentenceToWordsRequest.englishLevel);
    }

    public int hashCode() {
        int hashCode = this.sentence.hashCode() * 31;
        Integer num = this.phraseId;
        int hashCode2 = (hashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.englishLevel;
        return hashCode2 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "SentenceToWordsRequest(sentence=" + this.sentence + ", phraseId=" + this.phraseId + ", englishLevel=" + this.englishLevel + ")";
    }

    public SentenceToWordsRequest(String sentence, Integer num, String str) {
        Intrinsics.checkNotNullParameter(sentence, "sentence");
        this.sentence = sentence;
        this.phraseId = num;
        this.englishLevel = str;
    }

    public final String getSentence() {
        return this.sentence;
    }

    public final Integer getPhraseId() {
        return this.phraseId;
    }

    public final String getEnglishLevel() {
        return this.englishLevel;
    }
}
