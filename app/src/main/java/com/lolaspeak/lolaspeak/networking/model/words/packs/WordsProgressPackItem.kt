package com.lolaspeak.lolaspeak.networking.model.words.packs;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.SerializedName;
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyWordsProgressRequest;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WordsProgressPackItem.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u001e\b\u0086\b\u0018\u00002\u00020\u0001BY\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\tHÆ\u0003J\t\u0010#\u001a\u00020\u0005HÆ\u0003J\t\u0010$\u001a\u00020\u0005HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0011\u0010&\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000eHÆ\u0003Jm\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000eHÆ\u0001J\u0013\u0010(\u001a\u00020\t2\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010*\u001a\u00020\u0003HÖ\u0001J\t\u0010+\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0016\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0014R\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0014R\u0018\u0010\f\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0014R\u0019\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d¨\u0006,"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/words/packs/WordsProgressPackItem;", "", "id", "", "word", "", "trainTotal", "mistakeTotal", "completed", "", "translation", "transcription", "voiceOver", "description", "", "<init>", "(ILjava/lang/String;IIZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getId", "()I", "getWord", "()Ljava/lang/String;", "getTrainTotal", "getMistakeTotal", "getCompleted", "()Z", "getTranslation", "getTranscription", "getVoiceOver", "getDescription", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class WordsProgressPackItem {
    private final boolean completed;
    private final List<String> description;
    private final int id;

    @SerializedName("mistake_total")
    private final int mistakeTotal;

    @SerializedName("train_total")
    private final int trainTotal;
    private final String transcription;
    private final String translation;

    @SerializedName("voice_over")
    private final String voiceOver;
    private final String word;

    public static /* synthetic */ WordsProgressPackItem copy$default(WordsProgressPackItem wordsProgressPackItem, int i, String str, int i2, int i3, boolean z, String str2, String str3, String str4, List list, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = wordsProgressPackItem.id;
        }
        if ((i4 & 2) != 0) {
            str = wordsProgressPackItem.word;
        }
        if ((i4 & 4) != 0) {
            i2 = wordsProgressPackItem.trainTotal;
        }
        if ((i4 & 8) != 0) {
            i3 = wordsProgressPackItem.mistakeTotal;
        }
        if ((i4 & 16) != 0) {
            z = wordsProgressPackItem.completed;
        }
        if ((i4 & 32) != 0) {
            str2 = wordsProgressPackItem.translation;
        }
        if ((i4 & 64) != 0) {
            str3 = wordsProgressPackItem.transcription;
        }
        if ((i4 & 128) != 0) {
            str4 = wordsProgressPackItem.voiceOver;
        }
        if ((i4 & 256) != 0) {
            list = wordsProgressPackItem.description;
        }
        String str5 = str4;
        List list2 = list;
        String str6 = str2;
        String str7 = str3;
        boolean z2 = z;
        int i5 = i2;
        return wordsProgressPackItem.copy(i, str, i5, i3, z2, str6, str7, str5, list2);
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
    public final int getTrainTotal() {
        return this.trainTotal;
    }

    /* renamed from: component4, reason: from getter */
    public final int getMistakeTotal() {
        return this.mistakeTotal;
    }

    /* renamed from: component5, reason: from getter */
    public final boolean getCompleted() {
        return this.completed;
    }

    /* renamed from: component6, reason: from getter */
    public final String getTranslation() {
        return this.translation;
    }

    /* renamed from: component7, reason: from getter */
    public final String getTranscription() {
        return this.transcription;
    }

    /* renamed from: component8, reason: from getter */
    public final String getVoiceOver() {
        return this.voiceOver;
    }

    public final List<String> component9() {
        return this.description;
    }

    public final WordsProgressPackItem copy(int id, String word, int trainTotal, int mistakeTotal, boolean completed, String translation, String transcription, String voiceOver, List<String> description) {
        Intrinsics.checkNotNullParameter(word, "word");
        Intrinsics.checkNotNullParameter(translation, "translation");
        Intrinsics.checkNotNullParameter(transcription, "transcription");
        return new WordsProgressPackItem(id, word, trainTotal, mistakeTotal, completed, translation, transcription, voiceOver, description);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WordsProgressPackItem)) {
            return false;
        }
        WordsProgressPackItem wordsProgressPackItem = (WordsProgressPackItem) other;
        return this.id == wordsProgressPackItem.id && Intrinsics.areEqual(this.word, wordsProgressPackItem.word) && this.trainTotal == wordsProgressPackItem.trainTotal && this.mistakeTotal == wordsProgressPackItem.mistakeTotal && this.completed == wordsProgressPackItem.completed && Intrinsics.areEqual(this.translation, wordsProgressPackItem.translation) && Intrinsics.areEqual(this.transcription, wordsProgressPackItem.transcription) && Intrinsics.areEqual(this.voiceOver, wordsProgressPackItem.voiceOver) && Intrinsics.areEqual(this.description, wordsProgressPackItem.description);
    }

    public int hashCode() {
        int hashCode = ((((((((((((Integer.hashCode(this.id) * 31) + this.word.hashCode()) * 31) + Integer.hashCode(this.trainTotal)) * 31) + Integer.hashCode(this.mistakeTotal)) * 31) + Boolean.hashCode(this.completed)) * 31) + this.translation.hashCode()) * 31) + this.transcription.hashCode()) * 31;
        String str = this.voiceOver;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        List<String> list = this.description;
        return hashCode2 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "WordsProgressPackItem(id=" + this.id + ", word=" + this.word + ", trainTotal=" + this.trainTotal + ", mistakeTotal=" + this.mistakeTotal + ", completed=" + this.completed + ", translation=" + this.translation + ", transcription=" + this.transcription + ", voiceOver=" + this.voiceOver + ", description=" + this.description + ")";
    }

    public WordsProgressPackItem(int i, String word, int i2, int i3, boolean z, String translation, String transcription, String str, List<String> list) {
        Intrinsics.checkNotNullParameter(word, "word");
        Intrinsics.checkNotNullParameter(translation, "translation");
        Intrinsics.checkNotNullParameter(transcription, "transcription");
        this.id = i;
        this.word = word;
        this.trainTotal = i2;
        this.mistakeTotal = i3;
        this.completed = z;
        this.translation = translation;
        this.transcription = transcription;
        this.voiceOver = str;
        this.description = list;
    }

    public final int getId() {
        return this.id;
    }

    public final String getWord() {
        return this.word;
    }

    public final int getTrainTotal() {
        return this.trainTotal;
    }

    public final int getMistakeTotal() {
        return this.mistakeTotal;
    }

    public final boolean getCompleted() {
        return this.completed;
    }

    public final String getTranslation() {
        return this.translation;
    }

    public final String getTranscription() {
        return this.transcription;
    }

    public final String getVoiceOver() {
        return this.voiceOver;
    }

    public final List<String> getDescription() {
        return this.description;
    }
}
