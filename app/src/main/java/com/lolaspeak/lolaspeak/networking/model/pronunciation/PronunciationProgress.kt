package com.lolaspeak.lolaspeak.networking.model.pronunciation;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PronunciationProgress.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007\u0012\u0006\u0010\n\u001a\u00020\u0005¢\u0006\u0004\b\u000b\u0010\fR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0016\u0010\n\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010¨\u0006\u0015"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/pronunciation/PronunciationProgress;", "", "pronunciationQuality", "", "audioFile", "", "results", "", "Lcom/lolaspeak/lolaspeak/networking/model/pronunciation/PronunciationResult;", "phonemesProbabilities", "englishLevel", "<init>", "(FLjava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;)V", "getPronunciationQuality", "()F", "getAudioFile", "()Ljava/lang/String;", "getResults", "()Ljava/util/List;", "getPhonemesProbabilities", "getEnglishLevel", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class PronunciationProgress {

    @SerializedName("audio_file")
    private final String audioFile;

    @SerializedName("english_level")
    private final String englishLevel;

    @SerializedName("phonemes_probabilities")
    private final List<Float> phonemesProbabilities;

    @SerializedName("pronunciation_quality")
    private final float pronunciationQuality;
    private final List<PronunciationResult> results;

    public PronunciationProgress(float f, String str, List<PronunciationResult> results, List<Float> phonemesProbabilities, String englishLevel) {
        Intrinsics.checkNotNullParameter(results, "results");
        Intrinsics.checkNotNullParameter(phonemesProbabilities, "phonemesProbabilities");
        Intrinsics.checkNotNullParameter(englishLevel, "englishLevel");
        this.pronunciationQuality = f;
        this.audioFile = str;
        this.results = results;
        this.phonemesProbabilities = phonemesProbabilities;
        this.englishLevel = englishLevel;
    }

    public final float getPronunciationQuality() {
        return this.pronunciationQuality;
    }

    public final String getAudioFile() {
        return this.audioFile;
    }

    public final List<PronunciationResult> getResults() {
        return this.results;
    }

    public final List<Float> getPhonemesProbabilities() {
        return this.phonemesProbabilities;
    }

    public final String getEnglishLevel() {
        return this.englishLevel;
    }
}
