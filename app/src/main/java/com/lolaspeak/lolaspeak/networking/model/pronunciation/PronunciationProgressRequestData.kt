package com.lolaspeak.lolaspeak.networking.model.pronunciation;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PronunciationProgressRequestData.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b.\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001By\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\u0007\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r\u0012\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\r\u0012\u0006\u0010\u0010\u001a\u00020\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\t\u00100\u001a\u00020\u0003HÆ\u0003J\t\u00101\u001a\u00020\u0005HÆ\u0003J\t\u00102\u001a\u00020\u0007HÆ\u0003J\t\u00103\u001a\u00020\u0007HÆ\u0003J\t\u00104\u001a\u00020\u0007HÆ\u0003J\t\u00105\u001a\u00020\u0007HÆ\u0003J\u0010\u00106\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010&J\u0011\u00107\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rHÆ\u0003J\u0011\u00108\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\rHÆ\u0003J\t\u00109\u001a\u00020\u0003HÆ\u0003J\u0084\u0001\u0010:\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r2\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\r2\b\b\u0002\u0010\u0010\u001a\u00020\u0003HÆ\u0001¢\u0006\u0002\u0010;J\u0013\u0010<\u001a\u00020=2\b\u0010>\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010?\u001a\u00020\u0005HÖ\u0001J\t\u0010@\u001a\u00020\u0003HÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001e\u0010\u0006\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001e\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u001c\"\u0004\b \u0010\u001eR\u001e\u0010\t\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u001c\"\u0004\b\"\u0010\u001eR\u001e\u0010\n\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u001c\"\u0004\b$\u0010\u001eR\u001a\u0010\u000b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010'\u001a\u0004\b%\u0010&R\"\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R&\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\r8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010)\"\u0004\b-\u0010+R\u001e\u0010\u0010\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010\u0014\"\u0004\b/\u0010\u0016¨\u0006A"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/pronunciation/PronunciationProgressRequestData;", "", "audioFile", "", "phraseID", "", "quality", "", "fluencyQuality", "intonationQuality", "charsPerSecond", "journeyUnitId", "results", "", "Lcom/lolaspeak/lolaspeak/networking/model/pronunciation/PronunciationResult;", "phonemesProbabilities", "englishLevel", "<init>", "(Ljava/lang/String;IFFFFLjava/lang/Integer;Ljava/util/List;Ljava/util/List;Ljava/lang/String;)V", "getAudioFile", "()Ljava/lang/String;", "setAudioFile", "(Ljava/lang/String;)V", "getPhraseID", "()I", "setPhraseID", "(I)V", "getQuality", "()F", "setQuality", "(F)V", "getFluencyQuality", "setFluencyQuality", "getIntonationQuality", "setIntonationQuality", "getCharsPerSecond", "setCharsPerSecond", "getJourneyUnitId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getResults", "()Ljava/util/List;", "setResults", "(Ljava/util/List;)V", "getPhonemesProbabilities", "setPhonemesProbabilities", "getEnglishLevel", "setEnglishLevel", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "(Ljava/lang/String;IFFFFLjava/lang/Integer;Ljava/util/List;Ljava/util/List;Ljava/lang/String;)Lcom/lolaspeak/lolaspeak/networking/model/pronunciation/PronunciationProgressRequestData;", "equals", "", "other", "hashCode", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class PronunciationProgressRequestData {

    @SerializedName("audio_file")
    private String audioFile;

    @SerializedName("chars_per_second")
    private float charsPerSecond;

    @SerializedName("english_level")
    private String englishLevel;

    @SerializedName("fluency_quality")
    private float fluencyQuality;

    @SerializedName("intonation_quality")
    private float intonationQuality;

    @SerializedName("journey_unit")
    private final Integer journeyUnitId;

    @SerializedName("phonemes_probabilities")
    private List<Float> phonemesProbabilities;

    @SerializedName("phrase")
    private int phraseID;

    @SerializedName("pronunciation_quality")
    private float quality;
    private List<PronunciationResult> results;

    public static /* synthetic */ PronunciationProgressRequestData copy$default(PronunciationProgressRequestData pronunciationProgressRequestData, String str, int i, float f, float f2, float f3, float f4, Integer num, List list, List list2, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = pronunciationProgressRequestData.audioFile;
        }
        if ((i2 & 2) != 0) {
            i = pronunciationProgressRequestData.phraseID;
        }
        if ((i2 & 4) != 0) {
            f = pronunciationProgressRequestData.quality;
        }
        if ((i2 & 8) != 0) {
            f2 = pronunciationProgressRequestData.fluencyQuality;
        }
        if ((i2 & 16) != 0) {
            f3 = pronunciationProgressRequestData.intonationQuality;
        }
        if ((i2 & 32) != 0) {
            f4 = pronunciationProgressRequestData.charsPerSecond;
        }
        if ((i2 & 64) != 0) {
            num = pronunciationProgressRequestData.journeyUnitId;
        }
        if ((i2 & 128) != 0) {
            list = pronunciationProgressRequestData.results;
        }
        if ((i2 & 256) != 0) {
            list2 = pronunciationProgressRequestData.phonemesProbabilities;
        }
        if ((i2 & 512) != 0) {
            str2 = pronunciationProgressRequestData.englishLevel;
        }
        List list3 = list2;
        String str3 = str2;
        Integer num2 = num;
        List list4 = list;
        float f5 = f3;
        float f6 = f4;
        return pronunciationProgressRequestData.copy(str, i, f, f2, f5, f6, num2, list4, list3, str3);
    }

    /* renamed from: component1, reason: from getter */
    public final String getAudioFile() {
        return this.audioFile;
    }

    /* renamed from: component10, reason: from getter */
    public final String getEnglishLevel() {
        return this.englishLevel;
    }

    /* renamed from: component2, reason: from getter */
    public final int getPhraseID() {
        return this.phraseID;
    }

    /* renamed from: component3, reason: from getter */
    public final float getQuality() {
        return this.quality;
    }

    /* renamed from: component4, reason: from getter */
    public final float getFluencyQuality() {
        return this.fluencyQuality;
    }

    /* renamed from: component5, reason: from getter */
    public final float getIntonationQuality() {
        return this.intonationQuality;
    }

    /* renamed from: component6, reason: from getter */
    public final float getCharsPerSecond() {
        return this.charsPerSecond;
    }

    /* renamed from: component7, reason: from getter */
    public final Integer getJourneyUnitId() {
        return this.journeyUnitId;
    }

    public final List<PronunciationResult> component8() {
        return this.results;
    }

    public final List<Float> component9() {
        return this.phonemesProbabilities;
    }

    public final PronunciationProgressRequestData copy(String audioFile, int phraseID, float quality, float fluencyQuality, float intonationQuality, float charsPerSecond, Integer journeyUnitId, List<PronunciationResult> results, List<Float> phonemesProbabilities, String englishLevel) {
        Intrinsics.checkNotNullParameter(audioFile, "audioFile");
        Intrinsics.checkNotNullParameter(englishLevel, "englishLevel");
        return new PronunciationProgressRequestData(audioFile, phraseID, quality, fluencyQuality, intonationQuality, charsPerSecond, journeyUnitId, results, phonemesProbabilities, englishLevel);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PronunciationProgressRequestData)) {
            return false;
        }
        PronunciationProgressRequestData pronunciationProgressRequestData = (PronunciationProgressRequestData) other;
        return Intrinsics.areEqual(this.audioFile, pronunciationProgressRequestData.audioFile) && this.phraseID == pronunciationProgressRequestData.phraseID && Float.compare(this.quality, pronunciationProgressRequestData.quality) == 0 && Float.compare(this.fluencyQuality, pronunciationProgressRequestData.fluencyQuality) == 0 && Float.compare(this.intonationQuality, pronunciationProgressRequestData.intonationQuality) == 0 && Float.compare(this.charsPerSecond, pronunciationProgressRequestData.charsPerSecond) == 0 && Intrinsics.areEqual(this.journeyUnitId, pronunciationProgressRequestData.journeyUnitId) && Intrinsics.areEqual(this.results, pronunciationProgressRequestData.results) && Intrinsics.areEqual(this.phonemesProbabilities, pronunciationProgressRequestData.phonemesProbabilities) && Intrinsics.areEqual(this.englishLevel, pronunciationProgressRequestData.englishLevel);
    }

    public int hashCode() {
        int hashCode = ((((((((((this.audioFile.hashCode() * 31) + Integer.hashCode(this.phraseID)) * 31) + Float.hashCode(this.quality)) * 31) + Float.hashCode(this.fluencyQuality)) * 31) + Float.hashCode(this.intonationQuality)) * 31) + Float.hashCode(this.charsPerSecond)) * 31;
        Integer num = this.journeyUnitId;
        int hashCode2 = (hashCode + (num == null ? 0 : num.hashCode())) * 31;
        List<PronunciationResult> list = this.results;
        int hashCode3 = (hashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        List<Float> list2 = this.phonemesProbabilities;
        return ((hashCode3 + (list2 != null ? list2.hashCode() : 0)) * 31) + this.englishLevel.hashCode();
    }

    public String toString() {
        return "PronunciationProgressRequestData(audioFile=" + this.audioFile + ", phraseID=" + this.phraseID + ", quality=" + this.quality + ", fluencyQuality=" + this.fluencyQuality + ", intonationQuality=" + this.intonationQuality + ", charsPerSecond=" + this.charsPerSecond + ", journeyUnitId=" + this.journeyUnitId + ", results=" + this.results + ", phonemesProbabilities=" + this.phonemesProbabilities + ", englishLevel=" + this.englishLevel + ")";
    }

    public PronunciationProgressRequestData(String audioFile, int i, float f, float f2, float f3, float f4, Integer num, List<PronunciationResult> list, List<Float> list2, String englishLevel) {
        Intrinsics.checkNotNullParameter(audioFile, "audioFile");
        Intrinsics.checkNotNullParameter(englishLevel, "englishLevel");
        this.audioFile = audioFile;
        this.phraseID = i;
        this.quality = f;
        this.fluencyQuality = f2;
        this.intonationQuality = f3;
        this.charsPerSecond = f4;
        this.journeyUnitId = num;
        this.results = list;
        this.phonemesProbabilities = list2;
        this.englishLevel = englishLevel;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public /* synthetic */ PronunciationProgressRequestData(java.lang.String r2, int r3, float r4, float r5, float r6, float r7, java.lang.Integer r8, java.util.List r9, java.util.List r10, java.lang.String r11, int r12, kotlin.jvm.internal.DefaultConstructorMarker r13) {
        /*
            r1 = this;
            r13 = r12 & 1
            if (r13 == 0) goto L6
            java.lang.String r2 = ""
        L6:
            r13 = r12 & 2
            if (r13 == 0) goto Lb
            r3 = -1
        Lb:
            r13 = r12 & 4
            r0 = 0
            if (r13 == 0) goto L11
            r4 = r0
        L11:
            r13 = r12 & 8
            if (r13 == 0) goto L16
            r5 = r0
        L16:
            r13 = r12 & 16
            if (r13 == 0) goto L1b
            r6 = r0
        L1b:
            r13 = r12 & 32
            if (r13 == 0) goto L20
            r7 = r0
        L20:
            r13 = r12 & 128(0x80, float:1.8E-43)
            r0 = 0
            if (r13 == 0) goto L26
            r9 = r0
        L26:
            r12 = r12 & 256(0x100, float:3.59E-43)
            if (r12 == 0) goto L34
            r12 = r0
            r10 = r8
            r13 = r11
            r8 = r6
            r11 = r9
            r6 = r4
            r9 = r7
            r4 = r2
            r7 = r5
            goto L3d
        L34:
            r12 = r10
            r13 = r11
            r10 = r8
            r11 = r9
            r8 = r6
            r9 = r7
            r6 = r4
            r7 = r5
            r4 = r2
        L3d:
            r5 = r3
            r3 = r1
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.networking.model.pronunciation.PronunciationProgressRequestData.<init>(java.lang.String, int, float, float, float, float, java.lang.Integer, java.util.List, java.util.List, java.lang.String, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }

    public final String getAudioFile() {
        return this.audioFile;
    }

    public final void setAudioFile(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.audioFile = str;
    }

    public final int getPhraseID() {
        return this.phraseID;
    }

    public final void setPhraseID(int i) {
        this.phraseID = i;
    }

    public final float getQuality() {
        return this.quality;
    }

    public final void setQuality(float f) {
        this.quality = f;
    }

    public final float getFluencyQuality() {
        return this.fluencyQuality;
    }

    public final void setFluencyQuality(float f) {
        this.fluencyQuality = f;
    }

    public final float getIntonationQuality() {
        return this.intonationQuality;
    }

    public final void setIntonationQuality(float f) {
        this.intonationQuality = f;
    }

    public final float getCharsPerSecond() {
        return this.charsPerSecond;
    }

    public final void setCharsPerSecond(float f) {
        this.charsPerSecond = f;
    }

    public final Integer getJourneyUnitId() {
        return this.journeyUnitId;
    }

    public final List<PronunciationResult> getResults() {
        return this.results;
    }

    public final void setResults(List<PronunciationResult> list) {
        this.results = list;
    }

    public final List<Float> getPhonemesProbabilities() {
        return this.phonemesProbabilities;
    }

    public final void setPhonemesProbabilities(List<Float> list) {
        this.phonemesProbabilities = list;
    }

    public final String getEnglishLevel() {
        return this.englishLevel;
    }

    public final void setEnglishLevel(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.englishLevel = str;
    }
}
