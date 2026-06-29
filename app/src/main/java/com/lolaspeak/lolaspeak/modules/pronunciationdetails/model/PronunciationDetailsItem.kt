package com.lolaspeak.lolaspeak.modules.pronunciationdetails.model;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PronunciationDetailsItem.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b+\b\u0086\b\u0018\u00002\u00020\u0001Bc\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\t\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\u000f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J\t\u0010-\u001a\u00020\tHÆ\u0003J\t\u0010.\u001a\u00020\tHÆ\u0003J\t\u0010/\u001a\u00020\tHÆ\u0003J\t\u00100\u001a\u00020\tHÆ\u0003J\t\u00101\u001a\u00020\u000eHÆ\u0003J\u0010\u00102\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010&Jp\u00103\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\t2\b\b\u0002\u0010\r\u001a\u00020\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0002\u00104J\u0013\u00105\u001a\u00020\u000e2\b\u00106\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00107\u001a\u00020\tHÖ\u0001J\t\u00108\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001a\u0010\n\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0018\"\u0004\b\u001c\u0010\u001aR\u001a\u0010\u000b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0018\"\u0004\b\u001e\u0010\u001aR\u001a\u0010\f\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0018\"\u0004\b \u0010\u001aR\u001a\u0010\r\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001e\u0010\u000f\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u0010\n\u0002\u0010)\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(¨\u00069"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/pronunciationdetails/model/PronunciationDetailsItem;", "", "word", "", "transcription", "transcriptionElements", "", "Lcom/lolaspeak/lolaspeak/modules/pronunciationdetails/model/TranscriptionElementItem;", "transcriptionStartIndex", "", "transcriptionEndIndex", "wordStartIndex", "wordEndIndex", "availableInFavorites", "", "wordId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;IIIIZLjava/lang/Integer;)V", "getWord", "()Ljava/lang/String;", "getTranscription", "getTranscriptionElements", "()Ljava/util/List;", "getTranscriptionStartIndex", "()I", "setTranscriptionStartIndex", "(I)V", "getTranscriptionEndIndex", "setTranscriptionEndIndex", "getWordStartIndex", "setWordStartIndex", "getWordEndIndex", "setWordEndIndex", "getAvailableInFavorites", "()Z", "setAvailableInFavorites", "(Z)V", "getWordId", "()Ljava/lang/Integer;", "setWordId", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;IIIIZLjava/lang/Integer;)Lcom/lolaspeak/lolaspeak/modules/pronunciationdetails/model/PronunciationDetailsItem;", "equals", "other", "hashCode", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class PronunciationDetailsItem {
    private boolean availableInFavorites;
    private final String transcription;
    private final List<TranscriptionElementItem> transcriptionElements;
    private int transcriptionEndIndex;
    private int transcriptionStartIndex;
    private final String word;
    private int wordEndIndex;
    private Integer wordId;
    private int wordStartIndex;

    public static /* synthetic */ PronunciationDetailsItem copy$default(PronunciationDetailsItem pronunciationDetailsItem, String str, String str2, List list, int i, int i2, int i3, int i4, boolean z, Integer num, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            str = pronunciationDetailsItem.word;
        }
        if ((i5 & 2) != 0) {
            str2 = pronunciationDetailsItem.transcription;
        }
        if ((i5 & 4) != 0) {
            list = pronunciationDetailsItem.transcriptionElements;
        }
        if ((i5 & 8) != 0) {
            i = pronunciationDetailsItem.transcriptionStartIndex;
        }
        if ((i5 & 16) != 0) {
            i2 = pronunciationDetailsItem.transcriptionEndIndex;
        }
        if ((i5 & 32) != 0) {
            i3 = pronunciationDetailsItem.wordStartIndex;
        }
        if ((i5 & 64) != 0) {
            i4 = pronunciationDetailsItem.wordEndIndex;
        }
        if ((i5 & 128) != 0) {
            z = pronunciationDetailsItem.availableInFavorites;
        }
        if ((i5 & 256) != 0) {
            num = pronunciationDetailsItem.wordId;
        }
        boolean z2 = z;
        Integer num2 = num;
        int i6 = i3;
        int i7 = i4;
        int i8 = i2;
        List list2 = list;
        return pronunciationDetailsItem.copy(str, str2, list2, i, i8, i6, i7, z2, num2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getWord() {
        return this.word;
    }

    /* renamed from: component2, reason: from getter */
    public final String getTranscription() {
        return this.transcription;
    }

    public final List<TranscriptionElementItem> component3() {
        return this.transcriptionElements;
    }

    /* renamed from: component4, reason: from getter */
    public final int getTranscriptionStartIndex() {
        return this.transcriptionStartIndex;
    }

    /* renamed from: component5, reason: from getter */
    public final int getTranscriptionEndIndex() {
        return this.transcriptionEndIndex;
    }

    /* renamed from: component6, reason: from getter */
    public final int getWordStartIndex() {
        return this.wordStartIndex;
    }

    /* renamed from: component7, reason: from getter */
    public final int getWordEndIndex() {
        return this.wordEndIndex;
    }

    /* renamed from: component8, reason: from getter */
    public final boolean getAvailableInFavorites() {
        return this.availableInFavorites;
    }

    /* renamed from: component9, reason: from getter */
    public final Integer getWordId() {
        return this.wordId;
    }

    public final PronunciationDetailsItem copy(String word, String transcription, List<TranscriptionElementItem> transcriptionElements, int transcriptionStartIndex, int transcriptionEndIndex, int wordStartIndex, int wordEndIndex, boolean availableInFavorites, Integer wordId) {
        Intrinsics.checkNotNullParameter(word, "word");
        Intrinsics.checkNotNullParameter(transcription, "transcription");
        Intrinsics.checkNotNullParameter(transcriptionElements, "transcriptionElements");
        return new PronunciationDetailsItem(word, transcription, transcriptionElements, transcriptionStartIndex, transcriptionEndIndex, wordStartIndex, wordEndIndex, availableInFavorites, wordId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PronunciationDetailsItem)) {
            return false;
        }
        PronunciationDetailsItem pronunciationDetailsItem = (PronunciationDetailsItem) other;
        return Intrinsics.areEqual(this.word, pronunciationDetailsItem.word) && Intrinsics.areEqual(this.transcription, pronunciationDetailsItem.transcription) && Intrinsics.areEqual(this.transcriptionElements, pronunciationDetailsItem.transcriptionElements) && this.transcriptionStartIndex == pronunciationDetailsItem.transcriptionStartIndex && this.transcriptionEndIndex == pronunciationDetailsItem.transcriptionEndIndex && this.wordStartIndex == pronunciationDetailsItem.wordStartIndex && this.wordEndIndex == pronunciationDetailsItem.wordEndIndex && this.availableInFavorites == pronunciationDetailsItem.availableInFavorites && Intrinsics.areEqual(this.wordId, pronunciationDetailsItem.wordId);
    }

    public int hashCode() {
        int hashCode = ((((((((((((((this.word.hashCode() * 31) + this.transcription.hashCode()) * 31) + this.transcriptionElements.hashCode()) * 31) + Integer.hashCode(this.transcriptionStartIndex)) * 31) + Integer.hashCode(this.transcriptionEndIndex)) * 31) + Integer.hashCode(this.wordStartIndex)) * 31) + Integer.hashCode(this.wordEndIndex)) * 31) + Boolean.hashCode(this.availableInFavorites)) * 31;
        Integer num = this.wordId;
        return hashCode + (num == null ? 0 : num.hashCode());
    }

    public String toString() {
        return "PronunciationDetailsItem(word=" + this.word + ", transcription=" + this.transcription + ", transcriptionElements=" + this.transcriptionElements + ", transcriptionStartIndex=" + this.transcriptionStartIndex + ", transcriptionEndIndex=" + this.transcriptionEndIndex + ", wordStartIndex=" + this.wordStartIndex + ", wordEndIndex=" + this.wordEndIndex + ", availableInFavorites=" + this.availableInFavorites + ", wordId=" + this.wordId + ")";
    }

    public PronunciationDetailsItem(String word, String transcription, List<TranscriptionElementItem> transcriptionElements, int i, int i2, int i3, int i4, boolean z, Integer num) {
        Intrinsics.checkNotNullParameter(word, "word");
        Intrinsics.checkNotNullParameter(transcription, "transcription");
        Intrinsics.checkNotNullParameter(transcriptionElements, "transcriptionElements");
        this.word = word;
        this.transcription = transcription;
        this.transcriptionElements = transcriptionElements;
        this.transcriptionStartIndex = i;
        this.transcriptionEndIndex = i2;
        this.wordStartIndex = i3;
        this.wordEndIndex = i4;
        this.availableInFavorites = z;
        this.wordId = num;
    }

    public /* synthetic */ PronunciationDetailsItem(String str, String str2, List list, int i, int i2, int i3, int i4, boolean z, Integer num, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, list, (i5 & 8) != 0 ? 0 : i, (i5 & 16) != 0 ? 0 : i2, (i5 & 32) != 0 ? 0 : i3, (i5 & 64) != 0 ? 0 : i4, (i5 & 128) != 0 ? true : z, (i5 & 256) != 0 ? null : num);
    }

    public final String getWord() {
        return this.word;
    }

    public final String getTranscription() {
        return this.transcription;
    }

    public final List<TranscriptionElementItem> getTranscriptionElements() {
        return this.transcriptionElements;
    }

    public final int getTranscriptionStartIndex() {
        return this.transcriptionStartIndex;
    }

    public final void setTranscriptionStartIndex(int i) {
        this.transcriptionStartIndex = i;
    }

    public final int getTranscriptionEndIndex() {
        return this.transcriptionEndIndex;
    }

    public final void setTranscriptionEndIndex(int i) {
        this.transcriptionEndIndex = i;
    }

    public final int getWordStartIndex() {
        return this.wordStartIndex;
    }

    public final void setWordStartIndex(int i) {
        this.wordStartIndex = i;
    }

    public final int getWordEndIndex() {
        return this.wordEndIndex;
    }

    public final void setWordEndIndex(int i) {
        this.wordEndIndex = i;
    }

    public final boolean getAvailableInFavorites() {
        return this.availableInFavorites;
    }

    public final void setAvailableInFavorites(boolean z) {
        this.availableInFavorites = z;
    }

    public final Integer getWordId() {
        return this.wordId;
    }

    public final void setWordId(Integer num) {
        this.wordId = num;
    }
}
