package com.lolaspeak.lolaspeak.networking.model.favorites;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SentenceToWordsResponseItem.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u001e\b\u0086\b\u0018\u00002\u00020\u0001:\u0001+BW\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0007\u0012\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\t\u0010 \u001a\u00020\u0007HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0011\u0010%\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u000eHÆ\u0003Ji\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00072\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u000eHÆ\u0001J\u0013\u0010'\u001a\u00020\u00052\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010)\u001a\u00020\u0003HÖ\u0001J\t\u0010*\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0016R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0016R\u0018\u0010\f\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0016R\u0019\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d¨\u0006,"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/favorites/SentenceToWordsResponseItem;", "", "id", "", "favorites", "", "word", "", "lemma", "Lcom/lolaspeak/lolaspeak/networking/model/favorites/SentenceToWordsResponseItem$Lemma;", "transcription", "translation", "voiceOver", "description", "", "<init>", "(IZLjava/lang/String;Lcom/lolaspeak/lolaspeak/networking/model/favorites/SentenceToWordsResponseItem$Lemma;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getId", "()I", "getFavorites", "()Z", "getWord", "()Ljava/lang/String;", "getLemma", "()Lcom/lolaspeak/lolaspeak/networking/model/favorites/SentenceToWordsResponseItem$Lemma;", "getTranscription", "getTranslation", "getVoiceOver", "getDescription", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "toString", "Lemma", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class SentenceToWordsResponseItem {
    private final List<String> description;
    private final boolean favorites;
    private final int id;
    private final Lemma lemma;
    private final String transcription;
    private final String translation;

    @SerializedName("voice_over")
    private final String voiceOver;
    private final String word;

    public static /* synthetic */ SentenceToWordsResponseItem copy$default(SentenceToWordsResponseItem sentenceToWordsResponseItem, int i, boolean z, String str, Lemma lemma, String str2, String str3, String str4, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = sentenceToWordsResponseItem.id;
        }
        if ((i2 & 2) != 0) {
            z = sentenceToWordsResponseItem.favorites;
        }
        if ((i2 & 4) != 0) {
            str = sentenceToWordsResponseItem.word;
        }
        if ((i2 & 8) != 0) {
            lemma = sentenceToWordsResponseItem.lemma;
        }
        if ((i2 & 16) != 0) {
            str2 = sentenceToWordsResponseItem.transcription;
        }
        if ((i2 & 32) != 0) {
            str3 = sentenceToWordsResponseItem.translation;
        }
        if ((i2 & 64) != 0) {
            str4 = sentenceToWordsResponseItem.voiceOver;
        }
        if ((i2 & 128) != 0) {
            list = sentenceToWordsResponseItem.description;
        }
        String str5 = str4;
        List list2 = list;
        String str6 = str2;
        String str7 = str3;
        return sentenceToWordsResponseItem.copy(i, z, str, lemma, str6, str7, str5, list2);
    }

    /* renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getFavorites() {
        return this.favorites;
    }

    /* renamed from: component3, reason: from getter */
    public final String getWord() {
        return this.word;
    }

    /* renamed from: component4, reason: from getter */
    public final Lemma getLemma() {
        return this.lemma;
    }

    /* renamed from: component5, reason: from getter */
    public final String getTranscription() {
        return this.transcription;
    }

    /* renamed from: component6, reason: from getter */
    public final String getTranslation() {
        return this.translation;
    }

    /* renamed from: component7, reason: from getter */
    public final String getVoiceOver() {
        return this.voiceOver;
    }

    public final List<String> component8() {
        return this.description;
    }

    public final SentenceToWordsResponseItem copy(int id, boolean favorites, String word, Lemma lemma, String transcription, String translation, String voiceOver, List<String> description) {
        Intrinsics.checkNotNullParameter(word, "word");
        return new SentenceToWordsResponseItem(id, favorites, word, lemma, transcription, translation, voiceOver, description);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SentenceToWordsResponseItem)) {
            return false;
        }
        SentenceToWordsResponseItem sentenceToWordsResponseItem = (SentenceToWordsResponseItem) other;
        return this.id == sentenceToWordsResponseItem.id && this.favorites == sentenceToWordsResponseItem.favorites && Intrinsics.areEqual(this.word, sentenceToWordsResponseItem.word) && Intrinsics.areEqual(this.lemma, sentenceToWordsResponseItem.lemma) && Intrinsics.areEqual(this.transcription, sentenceToWordsResponseItem.transcription) && Intrinsics.areEqual(this.translation, sentenceToWordsResponseItem.translation) && Intrinsics.areEqual(this.voiceOver, sentenceToWordsResponseItem.voiceOver) && Intrinsics.areEqual(this.description, sentenceToWordsResponseItem.description);
    }

    public int hashCode() {
        int hashCode = ((((Integer.hashCode(this.id) * 31) + Boolean.hashCode(this.favorites)) * 31) + this.word.hashCode()) * 31;
        Lemma lemma = this.lemma;
        int hashCode2 = (hashCode + (lemma == null ? 0 : lemma.hashCode())) * 31;
        String str = this.transcription;
        int hashCode3 = (hashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.translation;
        int hashCode4 = (hashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.voiceOver;
        int hashCode5 = (hashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<String> list = this.description;
        return hashCode5 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "SentenceToWordsResponseItem(id=" + this.id + ", favorites=" + this.favorites + ", word=" + this.word + ", lemma=" + this.lemma + ", transcription=" + this.transcription + ", translation=" + this.translation + ", voiceOver=" + this.voiceOver + ", description=" + this.description + ")";
    }

    public SentenceToWordsResponseItem(int i, boolean z, String word, Lemma lemma, String str, String str2, String str3, List<String> list) {
        Intrinsics.checkNotNullParameter(word, "word");
        this.id = i;
        this.favorites = z;
        this.word = word;
        this.lemma = lemma;
        this.transcription = str;
        this.translation = str2;
        this.voiceOver = str3;
        this.description = list;
    }

    public final int getId() {
        return this.id;
    }

    public final boolean getFavorites() {
        return this.favorites;
    }

    public final String getWord() {
        return this.word;
    }

    public final Lemma getLemma() {
        return this.lemma;
    }

    public final String getTranscription() {
        return this.transcription;
    }

    public final String getTranslation() {
        return this.translation;
    }

    public final String getVoiceOver() {
        return this.voiceOver;
    }

    public final List<String> getDescription() {
        return this.description;
    }

    /* compiled from: SentenceToWordsResponseItem.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\rJ0\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u0013J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0006HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/favorites/SentenceToWordsResponseItem$Lemma;", "", "ruby_base", "", "type", "id", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "getBase", "()Ljava/lang/String;", "getType", "getId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)Lcom/lolaspeak/lolaspeak/networking/model/favorites/SentenceToWordsResponseItem$Lemma;", "equals", "", "other", "hashCode", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Lemma {
        private final String base;
        private final Integer id;
        private final String type;

        public static /* synthetic */ Lemma copy$default(Lemma lemma, String str, String str2, Integer num, int i, Object obj) {
            if ((i & 1) != 0) {
                str = lemma.base;
            }
            if ((i & 2) != 0) {
                str2 = lemma.type;
            }
            if ((i & 4) != 0) {
                num = lemma.id;
            }
            return lemma.copy(str, str2, num);
        }

        /* renamed from: component1, reason: from getter */
        public final String getBase() {
            return this.base;
        }

        /* renamed from: component2, reason: from getter */
        public final String getType() {
            return this.type;
        }

        /* renamed from: component3, reason: from getter */
        public final Integer getId() {
            return this.id;
        }

        public final Lemma copy(String base, String type, Integer id) {
            Intrinsics.checkNotNullParameter(base, "base");
            return new Lemma(base, type, id);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Lemma)) {
                return false;
            }
            Lemma lemma = (Lemma) other;
            return Intrinsics.areEqual(this.base, lemma.base) && Intrinsics.areEqual(this.type, lemma.type) && Intrinsics.areEqual(this.id, lemma.id);
        }

        public int hashCode() {
            int hashCode = this.base.hashCode() * 31;
            String str = this.type;
            int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
            Integer num = this.id;
            return hashCode2 + (num != null ? num.hashCode() : 0);
        }

        public String toString() {
            return "Lemma(base=" + this.base + ", type=" + this.type + ", id=" + this.id + ")";
        }

        public Lemma(String base, String str, Integer num) {
            Intrinsics.checkNotNullParameter(base, "base");
            this.base = base;
            this.type = str;
            this.id = num;
        }



    }
}
