package com.lolaspeak.lolaspeak.modules.chatpractice.model;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.lolaspeak.lolaspeak.networking.model.pronunciation.PronunciationResult;
import com.lolaspeak.lolaspeak.services.grammar.model.GrammarResult;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RegularChatProgressRequestParams.kt */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b$\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B{\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\u0006\u0010\f\u001a\u00020\u0005\u0012\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e\u0012\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0005HÆ\u0003J\t\u0010+\u001a\u00020\u0005HÆ\u0003J\t\u0010,\u001a\u00020\bHÆ\u0003J\t\u0010-\u001a\u00020\u0005HÆ\u0003J\t\u0010.\u001a\u00020\u0005HÆ\u0003J\t\u0010/\u001a\u00020\u0005HÆ\u0003J\t\u00100\u001a\u00020\u0005HÆ\u0003J\u0011\u00101\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eHÆ\u0003J\u0011\u00102\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u000eHÆ\u0003J\u0010\u00103\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010%J\u000b\u00104\u001a\u0004\u0018\u00010\u0013HÆ\u0003J\u009a\u0001\u00105\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u00052\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e2\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u000e2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÆ\u0001¢\u0006\u0002\u00106J\u0013\u00107\u001a\u0002082\b\u00109\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010:\u001a\u00020\u0003HÖ\u0001J\t\u0010;\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0019R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0019R\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0019R\u0011\u0010\f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0019R\u0019\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0019\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\"R\u0015\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010&\u001a\u0004\b$\u0010%R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(¨\u0006<"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/chatpractice/model/RegularChatProgressRequestParams;", "", "phraseId", "", "chatDifficulty", "", "recognizedString", "quality", "", "audioPath", "videoPath", "previewPath", "intonationImagePath", "pronunciationResult", "", "Lcom/lolaspeak/lolaspeak/networking/model/pronunciation/PronunciationResult;", "phonemesProbabilities", "challengeId", "grammarResult", "Lcom/lolaspeak/lolaspeak/services/grammar/model/GrammarResult;", "<init>", "(ILjava/lang/String;Ljava/lang/String;FLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Integer;Lcom/lolaspeak/lolaspeak/services/grammar/model/GrammarResult;)V", "getPhraseId", "()I", "getChatDifficulty", "()Ljava/lang/String;", "getRecognizedString", "getQuality", "()F", "getAudioPath", "getVideoPath", "getPreviewPath", "getIntonationImagePath", "getPronunciationResult", "()Ljava/util/List;", "getPhonemesProbabilities", "getChallengeId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getGrammarResult", "()Lcom/lolaspeak/lolaspeak/services/grammar/model/GrammarResult;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "(ILjava/lang/String;Ljava/lang/String;FLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Integer;Lcom/lolaspeak/lolaspeak/services/grammar/model/GrammarResult;)Lcom/lolaspeak/lolaspeak/modules/chatpractice/model/RegularChatProgressRequestParams;", "equals", "", "other", "hashCode", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class RegularChatProgressRequestParams {
    private final String audioPath;
    private final Integer challengeId;
    private final String chatDifficulty;
    private final GrammarResult grammarResult;
    private final String intonationImagePath;
    private final List<Float> phonemesProbabilities;
    private final int phraseId;
    private final String previewPath;
    private final List<PronunciationResult> pronunciationResult;
    private final float quality;
    private final String recognizedString;
    private final String videoPath;

    public static /* synthetic */ RegularChatProgressRequestParams copy$default(RegularChatProgressRequestParams regularChatProgressRequestParams, int i, String str, String str2, float f, String str3, String str4, String str5, String str6, List list, List list2, Integer num, GrammarResult grammarResult, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = regularChatProgressRequestParams.phraseId;
        }
        if ((i2 & 2) != 0) {
            str = regularChatProgressRequestParams.chatDifficulty;
        }
        if ((i2 & 4) != 0) {
            str2 = regularChatProgressRequestParams.recognizedString;
        }
        if ((i2 & 8) != 0) {
            f = regularChatProgressRequestParams.quality;
        }
        if ((i2 & 16) != 0) {
            str3 = regularChatProgressRequestParams.audioPath;
        }
        if ((i2 & 32) != 0) {
            str4 = regularChatProgressRequestParams.videoPath;
        }
        if ((i2 & 64) != 0) {
            str5 = regularChatProgressRequestParams.previewPath;
        }
        if ((i2 & 128) != 0) {
            str6 = regularChatProgressRequestParams.intonationImagePath;
        }
        if ((i2 & 256) != 0) {
            list = regularChatProgressRequestParams.pronunciationResult;
        }
        if ((i2 & 512) != 0) {
            list2 = regularChatProgressRequestParams.phonemesProbabilities;
        }
        if ((i2 & 1024) != 0) {
            num = regularChatProgressRequestParams.challengeId;
        }
        if ((i2 & 2048) != 0) {
            grammarResult = regularChatProgressRequestParams.grammarResult;
        }
        Integer num2 = num;
        GrammarResult grammarResult2 = grammarResult;
        List list3 = list;
        List list4 = list2;
        String str7 = str5;
        String str8 = str6;
        String str9 = str3;
        String str10 = str4;
        return regularChatProgressRequestParams.copy(i, str, str2, f, str9, str10, str7, str8, list3, list4, num2, grammarResult2);
    }

    /* renamed from: component1, reason: from getter */
    public final int getPhraseId() {
        return this.phraseId;
    }

    public final List<Float> component10() {
        return this.phonemesProbabilities;
    }

    /* renamed from: component11, reason: from getter */
    public final Integer getChallengeId() {
        return this.challengeId;
    }

    /* renamed from: component12, reason: from getter */
    public final GrammarResult getGrammarResult() {
        return this.grammarResult;
    }

    /* renamed from: component2, reason: from getter */
    public final String getChatDifficulty() {
        return this.chatDifficulty;
    }

    /* renamed from: component3, reason: from getter */
    public final String getRecognizedString() {
        return this.recognizedString;
    }

    /* renamed from: component4, reason: from getter */
    public final float getQuality() {
        return this.quality;
    }

    /* renamed from: component5, reason: from getter */
    public final String getAudioPath() {
        return this.audioPath;
    }

    /* renamed from: component6, reason: from getter */
    public final String getVideoPath() {
        return this.videoPath;
    }

    /* renamed from: component7, reason: from getter */
    public final String getPreviewPath() {
        return this.previewPath;
    }

    /* renamed from: component8, reason: from getter */
    public final String getIntonationImagePath() {
        return this.intonationImagePath;
    }

    public final List<PronunciationResult> component9() {
        return this.pronunciationResult;
    }

    public final RegularChatProgressRequestParams copy(int phraseId, String chatDifficulty, String recognizedString, float quality, String audioPath, String videoPath, String previewPath, String intonationImagePath, List<PronunciationResult> pronunciationResult, List<Float> phonemesProbabilities, Integer challengeId, GrammarResult grammarResult) {
        Intrinsics.checkNotNullParameter(chatDifficulty, "chatDifficulty");
        Intrinsics.checkNotNullParameter(recognizedString, "recognizedString");
        Intrinsics.checkNotNullParameter(audioPath, "audioPath");
        Intrinsics.checkNotNullParameter(videoPath, "videoPath");
        Intrinsics.checkNotNullParameter(previewPath, "previewPath");
        Intrinsics.checkNotNullParameter(intonationImagePath, "intonationImagePath");
        return new RegularChatProgressRequestParams(phraseId, chatDifficulty, recognizedString, quality, audioPath, videoPath, previewPath, intonationImagePath, pronunciationResult, phonemesProbabilities, challengeId, grammarResult);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RegularChatProgressRequestParams)) {
            return false;
        }
        RegularChatProgressRequestParams regularChatProgressRequestParams = (RegularChatProgressRequestParams) other;
        return this.phraseId == regularChatProgressRequestParams.phraseId && Intrinsics.areEqual(this.chatDifficulty, regularChatProgressRequestParams.chatDifficulty) && Intrinsics.areEqual(this.recognizedString, regularChatProgressRequestParams.recognizedString) && Float.compare(this.quality, regularChatProgressRequestParams.quality) == 0 && Intrinsics.areEqual(this.audioPath, regularChatProgressRequestParams.audioPath) && Intrinsics.areEqual(this.videoPath, regularChatProgressRequestParams.videoPath) && Intrinsics.areEqual(this.previewPath, regularChatProgressRequestParams.previewPath) && Intrinsics.areEqual(this.intonationImagePath, regularChatProgressRequestParams.intonationImagePath) && Intrinsics.areEqual(this.pronunciationResult, regularChatProgressRequestParams.pronunciationResult) && Intrinsics.areEqual(this.phonemesProbabilities, regularChatProgressRequestParams.phonemesProbabilities) && Intrinsics.areEqual(this.challengeId, regularChatProgressRequestParams.challengeId) && Intrinsics.areEqual(this.grammarResult, regularChatProgressRequestParams.grammarResult);
    }

    public int hashCode() {
        int hashCode = ((((((((((((((Integer.hashCode(this.phraseId) * 31) + this.chatDifficulty.hashCode()) * 31) + this.recognizedString.hashCode()) * 31) + Float.hashCode(this.quality)) * 31) + this.audioPath.hashCode()) * 31) + this.videoPath.hashCode()) * 31) + this.previewPath.hashCode()) * 31) + this.intonationImagePath.hashCode()) * 31;
        List<PronunciationResult> list = this.pronunciationResult;
        int hashCode2 = (hashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<Float> list2 = this.phonemesProbabilities;
        int hashCode3 = (hashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        Integer num = this.challengeId;
        int hashCode4 = (hashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        GrammarResult grammarResult = this.grammarResult;
        return hashCode4 + (grammarResult != null ? grammarResult.hashCode() : 0);
    }

    public String toString() {
        return "RegularChatProgressRequestParams(phraseId=" + this.phraseId + ", chatDifficulty=" + this.chatDifficulty + ", recognizedString=" + this.recognizedString + ", quality=" + this.quality + ", audioPath=" + this.audioPath + ", videoPath=" + this.videoPath + ", previewPath=" + this.previewPath + ", intonationImagePath=" + this.intonationImagePath + ", pronunciationResult=" + this.pronunciationResult + ", phonemesProbabilities=" + this.phonemesProbabilities + ", challengeId=" + this.challengeId + ", grammarResult=" + this.grammarResult + ")";
    }

    public RegularChatProgressRequestParams(int i, String chatDifficulty, String recognizedString, float f, String audioPath, String videoPath, String previewPath, String intonationImagePath, List<PronunciationResult> list, List<Float> list2, Integer num, GrammarResult grammarResult) {
        Intrinsics.checkNotNullParameter(chatDifficulty, "chatDifficulty");
        Intrinsics.checkNotNullParameter(recognizedString, "recognizedString");
        Intrinsics.checkNotNullParameter(audioPath, "audioPath");
        Intrinsics.checkNotNullParameter(videoPath, "videoPath");
        Intrinsics.checkNotNullParameter(previewPath, "previewPath");
        Intrinsics.checkNotNullParameter(intonationImagePath, "intonationImagePath");
        this.phraseId = i;
        this.chatDifficulty = chatDifficulty;
        this.recognizedString = recognizedString;
        this.quality = f;
        this.audioPath = audioPath;
        this.videoPath = videoPath;
        this.previewPath = previewPath;
        this.intonationImagePath = intonationImagePath;
        this.pronunciationResult = list;
        this.phonemesProbabilities = list2;
        this.challengeId = num;
        this.grammarResult = grammarResult;
    }

    public final int getPhraseId() {
        return this.phraseId;
    }

    public final String getChatDifficulty() {
        return this.chatDifficulty;
    }

    public final String getRecognizedString() {
        return this.recognizedString;
    }

    public final float getQuality() {
        return this.quality;
    }

    public final String getAudioPath() {
        return this.audioPath;
    }

    public final String getVideoPath() {
        return this.videoPath;
    }

    public final String getPreviewPath() {
        return this.previewPath;
    }

    public final String getIntonationImagePath() {
        return this.intonationImagePath;
    }

    public final List<PronunciationResult> getPronunciationResult() {
        return this.pronunciationResult;
    }

    public final List<Float> getPhonemesProbabilities() {
        return this.phonemesProbabilities;
    }

    public final Integer getChallengeId() {
        return this.challengeId;
    }

    public final GrammarResult getGrammarResult() {
        return this.grammarResult;
    }
}
