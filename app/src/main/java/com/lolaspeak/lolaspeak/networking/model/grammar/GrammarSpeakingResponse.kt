package com.lolaspeak.lolaspeak.networking.model.grammar;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GrammarSpeakingResponse.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b(\b\u0086\b\u0018\u00002\u00020\u0001By\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u0007\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0005HÆ\u0003J\u000f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007HÆ\u0003J\t\u0010,\u001a\u00020\tHÆ\u0003J\t\u0010-\u001a\u00020\tHÆ\u0003J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\u0010\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010 J\t\u00100\u001a\u00020\u0003HÆ\u0003J\t\u00101\u001a\u00020\u0003HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u000f\u00103\u001a\b\u0012\u0004\u0012\u00020\u00100\u0007HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0013HÆ\u0003J\u0098\u0001\u00105\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u00072\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÆ\u0001¢\u0006\u0002\u00106J\u0013\u00107\u001a\u00020\u00052\b\u00108\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00109\u001a\u00020\u0003HÖ\u0001J\t\u0010:\u001a\u00020\tHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u001c\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u001aR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001cR\u0016\u0010\u000b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0017R\u001a\u0010\f\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010!\u001a\u0004\b\u001f\u0010 R\u0016\u0010\r\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0017R\u0016\u0010\u000e\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0017R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u0007¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001aR\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(¨\u0006;"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarSpeakingResponse;", "", "id", "", "started", "", "isUserPhraseMap", "", "title", "", "topic", "cefrLevel", "theoryId", "totalPhrases", "totalPhrasesCount", "next", "Lcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarSpeakingPhrase;", "phrases", "nextPractice", "Lcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarNextPractice;", "<init>", "(IZLjava/util/List;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Integer;IILcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarSpeakingPhrase;Ljava/util/List;Lcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarNextPractice;)V", "getId", "()I", "getStarted", "()Z", "()Ljava/util/List;", "getTitle", "()Ljava/lang/String;", "getTopic", "getCefrLevel", "getTheoryId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getTotalPhrases", "getTotalPhrasesCount", "getNext", "()Lcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarSpeakingPhrase;", "getPhrases", "getNextPractice", "()Lcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarNextPractice;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "(IZLjava/util/List;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Integer;IILcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarSpeakingPhrase;Ljava/util/List;Lcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarNextPractice;)Lcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarSpeakingResponse;", "equals", "other", "hashCode", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class GrammarSpeakingResponse {

    @SerializedName("cefr_level")
    private final int cefrLevel;
    private final int id;

    @SerializedName("is_user_phrase_map")
    private final List<Boolean> isUserPhraseMap;
    private final GrammarSpeakingPhrase next;

    @SerializedName("next_practice")
    private final GrammarNextPractice nextPractice;
    private final List<GrammarSpeakingPhrase> phrases;
    private final boolean started;

    @SerializedName("theory_id")
    private final Integer theoryId;
    private final String title;
    private final String topic;

    @SerializedName("total_phrases")
    private final int totalPhrases;

    @SerializedName("total_phrases_count")
    private final int totalPhrasesCount;

    public static /* synthetic */ GrammarSpeakingResponse copy$default(GrammarSpeakingResponse grammarSpeakingResponse, int i, boolean z, List list, String str, String str2, int i2, Integer num, int i3, int i4, GrammarSpeakingPhrase grammarSpeakingPhrase, List list2, GrammarNextPractice grammarNextPractice, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i = grammarSpeakingResponse.id;
        }
        if ((i5 & 2) != 0) {
            z = grammarSpeakingResponse.started;
        }
        if ((i5 & 4) != 0) {
            list = grammarSpeakingResponse.isUserPhraseMap;
        }
        if ((i5 & 8) != 0) {
            str = grammarSpeakingResponse.title;
        }
        if ((i5 & 16) != 0) {
            str2 = grammarSpeakingResponse.topic;
        }
        if ((i5 & 32) != 0) {
            i2 = grammarSpeakingResponse.cefrLevel;
        }
        if ((i5 & 64) != 0) {
            num = grammarSpeakingResponse.theoryId;
        }
        if ((i5 & 128) != 0) {
            i3 = grammarSpeakingResponse.totalPhrases;
        }
        if ((i5 & 256) != 0) {
            i4 = grammarSpeakingResponse.totalPhrasesCount;
        }
        if ((i5 & 512) != 0) {
            grammarSpeakingPhrase = grammarSpeakingResponse.next;
        }
        if ((i5 & 1024) != 0) {
            list2 = grammarSpeakingResponse.phrases;
        }
        if ((i5 & 2048) != 0) {
            grammarNextPractice = grammarSpeakingResponse.nextPractice;
        }
        List list3 = list2;
        GrammarNextPractice grammarNextPractice2 = grammarNextPractice;
        int i6 = i4;
        GrammarSpeakingPhrase grammarSpeakingPhrase2 = grammarSpeakingPhrase;
        Integer num2 = num;
        int i7 = i3;
        String str3 = str2;
        int i8 = i2;
        return grammarSpeakingResponse.copy(i, z, list, str, str3, i8, num2, i7, i6, grammarSpeakingPhrase2, list3, grammarNextPractice2);
    }

    /* renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* renamed from: component10, reason: from getter */
    public final GrammarSpeakingPhrase getNext() {
        return this.next;
    }

    public final List<GrammarSpeakingPhrase> component11() {
        return this.phrases;
    }

    /* renamed from: component12, reason: from getter */
    public final GrammarNextPractice getNextPractice() {
        return this.nextPractice;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getStarted() {
        return this.started;
    }

    public final List<Boolean> component3() {
        return this.isUserPhraseMap;
    }

    /* renamed from: component4, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* renamed from: component5, reason: from getter */
    public final String getTopic() {
        return this.topic;
    }

    /* renamed from: component6, reason: from getter */
    public final int getCefrLevel() {
        return this.cefrLevel;
    }

    /* renamed from: component7, reason: from getter */
    public final Integer getTheoryId() {
        return this.theoryId;
    }

    /* renamed from: component8, reason: from getter */
    public final int getTotalPhrases() {
        return this.totalPhrases;
    }

    /* renamed from: component9, reason: from getter */
    public final int getTotalPhrasesCount() {
        return this.totalPhrasesCount;
    }

    public final GrammarSpeakingResponse copy(int id, boolean started, List<Boolean> isUserPhraseMap, String title, String topic, int cefrLevel, Integer theoryId, int totalPhrases, int totalPhrasesCount, GrammarSpeakingPhrase next, List<GrammarSpeakingPhrase> phrases, GrammarNextPractice nextPractice) {
        Intrinsics.checkNotNullParameter(isUserPhraseMap, "isUserPhraseMap");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(topic, "topic");
        Intrinsics.checkNotNullParameter(phrases, "phrases");
        return new GrammarSpeakingResponse(id, started, isUserPhraseMap, title, topic, cefrLevel, theoryId, totalPhrases, totalPhrasesCount, next, phrases, nextPractice);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GrammarSpeakingResponse)) {
            return false;
        }
        GrammarSpeakingResponse grammarSpeakingResponse = (GrammarSpeakingResponse) other;
        return this.id == grammarSpeakingResponse.id && this.started == grammarSpeakingResponse.started && Intrinsics.areEqual(this.isUserPhraseMap, grammarSpeakingResponse.isUserPhraseMap) && Intrinsics.areEqual(this.title, grammarSpeakingResponse.title) && Intrinsics.areEqual(this.topic, grammarSpeakingResponse.topic) && this.cefrLevel == grammarSpeakingResponse.cefrLevel && Intrinsics.areEqual(this.theoryId, grammarSpeakingResponse.theoryId) && this.totalPhrases == grammarSpeakingResponse.totalPhrases && this.totalPhrasesCount == grammarSpeakingResponse.totalPhrasesCount && Intrinsics.areEqual(this.next, grammarSpeakingResponse.next) && Intrinsics.areEqual(this.phrases, grammarSpeakingResponse.phrases) && Intrinsics.areEqual(this.nextPractice, grammarSpeakingResponse.nextPractice);
    }

    public int hashCode() {
        int hashCode = ((((((((((Integer.hashCode(this.id) * 31) + Boolean.hashCode(this.started)) * 31) + this.isUserPhraseMap.hashCode()) * 31) + this.title.hashCode()) * 31) + this.topic.hashCode()) * 31) + Integer.hashCode(this.cefrLevel)) * 31;
        Integer num = this.theoryId;
        int hashCode2 = (((((hashCode + (num == null ? 0 : num.hashCode())) * 31) + Integer.hashCode(this.totalPhrases)) * 31) + Integer.hashCode(this.totalPhrasesCount)) * 31;
        GrammarSpeakingPhrase grammarSpeakingPhrase = this.next;
        int hashCode3 = (((hashCode2 + (grammarSpeakingPhrase == null ? 0 : grammarSpeakingPhrase.hashCode())) * 31) + this.phrases.hashCode()) * 31;
        GrammarNextPractice grammarNextPractice = this.nextPractice;
        return hashCode3 + (grammarNextPractice != null ? grammarNextPractice.hashCode() : 0);
    }

    public String toString() {
        return "GrammarSpeakingResponse(id=" + this.id + ", started=" + this.started + ", isUserPhraseMap=" + this.isUserPhraseMap + ", title=" + this.title + ", topic=" + this.topic + ", cefrLevel=" + this.cefrLevel + ", theoryId=" + this.theoryId + ", totalPhrases=" + this.totalPhrases + ", totalPhrasesCount=" + this.totalPhrasesCount + ", next=" + this.next + ", phrases=" + this.phrases + ", nextPractice=" + this.nextPractice + ")";
    }

    public GrammarSpeakingResponse(int i, boolean z, List<Boolean> isUserPhraseMap, String title, String topic, int i2, Integer num, int i3, int i4, GrammarSpeakingPhrase grammarSpeakingPhrase, List<GrammarSpeakingPhrase> phrases, GrammarNextPractice grammarNextPractice) {
        Intrinsics.checkNotNullParameter(isUserPhraseMap, "isUserPhraseMap");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(topic, "topic");
        Intrinsics.checkNotNullParameter(phrases, "phrases");
        this.id = i;
        this.started = z;
        this.isUserPhraseMap = isUserPhraseMap;
        this.title = title;
        this.topic = topic;
        this.cefrLevel = i2;
        this.theoryId = num;
        this.totalPhrases = i3;
        this.totalPhrasesCount = i4;
        this.next = grammarSpeakingPhrase;
        this.phrases = phrases;
        this.nextPractice = grammarNextPractice;
    }

    public final int getId() {
        return this.id;
    }

    public final boolean getStarted() {
        return this.started;
    }

    public final List<Boolean> isUserPhraseMap() {
        return this.isUserPhraseMap;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getTopic() {
        return this.topic;
    }

    public final int getCefrLevel() {
        return this.cefrLevel;
    }

    public final Integer getTheoryId() {
        return this.theoryId;
    }

    public final int getTotalPhrases() {
        return this.totalPhrases;
    }

    public final int getTotalPhrasesCount() {
        return this.totalPhrasesCount;
    }

    public final GrammarSpeakingPhrase getNext() {
        return this.next;
    }

    public final List<GrammarSpeakingPhrase> getPhrases() {
        return this.phrases;
    }

    public final GrammarNextPractice getNextPractice() {
        return this.nextPractice;
    }
}
