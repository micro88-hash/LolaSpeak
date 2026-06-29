package com.lolaspeak.lolaspeak.networking.model.words.practice;

import androidx.media3.common.MimeTypes;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WordsPracticeItemData.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\bHÆ\u0003J_\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020\u0003HÖ\u0001J\t\u0010%\u001a\u00020\bHÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0013\u0010\n\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0013\u0010\f\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014¨\u0006&"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/words/practice/WordsPracticeItemData;", "", "correctId", "", "options", "", "Lcom/lolaspeak/lolaspeak/networking/model/words/practice/WordsPracticeItemOption;", "sentence", "", "translation", "audio", "word", "task", "<init>", "(ILjava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCorrectId", "()I", "getOptions", "()Ljava/util/List;", "getSentence", "()Ljava/lang/String;", "getTranslation", "getAudio", "getWord", "getTask", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class WordsPracticeItemData {
    private final String audio;

    @SerializedName("correct_id")
    private final int correctId;
    private final List<WordsPracticeItemOption> options;
    private final String sentence;
    private final String task;
    private final String translation;
    private final String word;

    public static /* synthetic */ WordsPracticeItemData copy$default(WordsPracticeItemData wordsPracticeItemData, int i, List list, String str, String str2, String str3, String str4, String str5, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = wordsPracticeItemData.correctId;
        }
        if ((i2 & 2) != 0) {
            list = wordsPracticeItemData.options;
        }
        if ((i2 & 4) != 0) {
            str = wordsPracticeItemData.sentence;
        }
        if ((i2 & 8) != 0) {
            str2 = wordsPracticeItemData.translation;
        }
        if ((i2 & 16) != 0) {
            str3 = wordsPracticeItemData.audio;
        }
        if ((i2 & 32) != 0) {
            str4 = wordsPracticeItemData.word;
        }
        if ((i2 & 64) != 0) {
            str5 = wordsPracticeItemData.task;
        }
        String str6 = str4;
        String str7 = str5;
        String str8 = str3;
        String str9 = str;
        return wordsPracticeItemData.copy(i, list, str9, str2, str8, str6, str7);
    }

    /* renamed from: component1, reason: from getter */
    public final int getCorrectId() {
        return this.correctId;
    }

    public final List<WordsPracticeItemOption> component2() {
        return this.options;
    }

    /* renamed from: component3, reason: from getter */
    public final String getSentence() {
        return this.sentence;
    }

    /* renamed from: component4, reason: from getter */
    public final String getTranslation() {
        return this.translation;
    }

    /* renamed from: component5, reason: from getter */
    public final String getAudio() {
        return this.audio;
    }

    /* renamed from: component6, reason: from getter */
    public final String getWord() {
        return this.word;
    }

    /* renamed from: component7, reason: from getter */
    public final String getTask() {
        return this.task;
    }

    public final WordsPracticeItemData copy(int correctId, List<WordsPracticeItemOption> options, String sentence, String translation, String audio, String word, String task) {
        Intrinsics.checkNotNullParameter(options, "options");
        return new WordsPracticeItemData(correctId, options, sentence, translation, audio, word, task);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WordsPracticeItemData)) {
            return false;
        }
        WordsPracticeItemData wordsPracticeItemData = (WordsPracticeItemData) other;
        return this.correctId == wordsPracticeItemData.correctId && Intrinsics.areEqual(this.options, wordsPracticeItemData.options) && Intrinsics.areEqual(this.sentence, wordsPracticeItemData.sentence) && Intrinsics.areEqual(this.translation, wordsPracticeItemData.translation) && Intrinsics.areEqual(this.audio, wordsPracticeItemData.audio) && Intrinsics.areEqual(this.word, wordsPracticeItemData.word) && Intrinsics.areEqual(this.task, wordsPracticeItemData.task);
    }

    public int hashCode() {
        int hashCode = ((Integer.hashCode(this.correctId) * 31) + this.options.hashCode()) * 31;
        String str = this.sentence;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.translation;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.audio;
        int hashCode4 = (hashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.word;
        int hashCode5 = (hashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.task;
        return hashCode5 + (str5 != null ? str5.hashCode() : 0);
    }

    public String toString() {
        return "WordsPracticeItemData(correctId=" + this.correctId + ", options=" + this.options + ", sentence=" + this.sentence + ", translation=" + this.translation + ", audio=" + this.audio + ", word=" + this.word + ", task=" + this.task + ")";
    }

    public WordsPracticeItemData(int i, List<WordsPracticeItemOption> options, String str, String str2, String str3, String str4, String str5) {
        Intrinsics.checkNotNullParameter(options, "options");
        this.correctId = i;
        this.options = options;
        this.sentence = str;
        this.translation = str2;
        this.audio = str3;
        this.word = str4;
        this.task = str5;
    }

    public final int getCorrectId() {
        return this.correctId;
    }

    public final List<WordsPracticeItemOption> getOptions() {
        return this.options;
    }

    public final String getSentence() {
        return this.sentence;
    }

    public final String getTranslation() {
        return this.translation;
    }

    public final String getAudio() {
        return this.audio;
    }

    public final String getWord() {
        return this.word;
    }

    public final String getTask() {
        return this.task;
    }
}
