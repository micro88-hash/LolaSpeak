package com.lolaspeak.lolaspeak.networking.model.chatpractice;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.SerializedName;
import com.lolaspeak.lolaspeak.networking.model.pronunciation.PronunciationResult;
import com.lolaspeak.lolaspeak.services.grammar.model.GrammarResult;
import com.lolaspeak.lolaspeak.compat.MixpanelDbKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ChatPhraseProgress.kt */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b/\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BÙ\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r\u0012\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0007\u0012\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\r\u0012\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\r\u0012\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\r\u0012\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\r\u0012\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\r\u0012\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\r¢\u0006\u0004\b\u001c\u0010\u001dJ\t\u00105\u001a\u00020\u0003HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u00107\u001a\u00020\u0007HÆ\u0003J\t\u00108\u001a\u00020\u0005HÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010;\u001a\u00020\u0005HÆ\u0003J\u0011\u0010<\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rHÆ\u0003J\u0011\u0010=\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\rHÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010?\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010-J\u0011\u0010@\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\rHÆ\u0003J\u0011\u0010A\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\rHÆ\u0003J\u0011\u0010B\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\rHÆ\u0003J\u0011\u0010C\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\rHÆ\u0003J\u0011\u0010D\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\rHÆ\u0003J\u0011\u0010E\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\rHÆ\u0003J\u0082\u0002\u0010F\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00052\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r2\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00072\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\r2\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\r2\u0010\b\u0002\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\r2\u0010\b\u0002\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\r2\u0010\b\u0002\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\r2\u0010\b\u0002\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\rHÆ\u0001¢\u0006\u0002\u0010GJ\u0013\u0010H\u001a\u00020I2\b\u0010J\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010K\u001a\u00020\u0003HÖ\u0001J\t\u0010L\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0016\u0010\b\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010!R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010!R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b&\u0010!R\u0016\u0010\u000b\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010!R\u001e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u001e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b*\u0010)R\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b+\u0010!R\u001a\u0010\u0011\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010.\u001a\u0004\b,\u0010-R\u001e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b/\u0010)R\u001e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b0\u0010)R\u001e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b1\u0010)R\u001e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b2\u0010)R\u001e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b3\u0010)R\u001e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b4\u0010)¨\u0006M"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/chatpractice/ChatPhraseProgress;", "", "phraseId", "", "recognizedText", "", "quality", "", "audioSource", "videoSource", "preview", "createdAt", "pronunciationResult", "", "Lcom/lolaspeak/lolaspeak/networking/model/pronunciation/PronunciationResult;", "phonemesProbabilities", "guidedSpeakingCorrectedText", "guidedSpeakingSimilarity", "guidedSpeakingInserts", "Lcom/lolaspeak/lolaspeak/services/grammar/model/GrammarResult$Insert;", "guidedSpeakingDeletions", "Lcom/lolaspeak/lolaspeak/services/grammar/model/GrammarResult$Deletion;", "guidedSpeakingReplaces", "Lcom/lolaspeak/lolaspeak/services/grammar/model/GrammarResult$Replace;", "guidedSpeakingEquals", "Lcom/lolaspeak/lolaspeak/services/grammar/model/GrammarResult$Equal;", "guidedSpeakingRecognizedSentenceList", "guidedSpeakingImprovedSentenceList", "<init>", "(ILjava/lang/String;FLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/Float;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getPhraseId", "()I", "getRecognizedText", "()Ljava/lang/String;", "getQuality", "()F", "getAudioSource", "getVideoSource", "getPreview", "getCreatedAt", "getPronunciationResult", "()Ljava/util/List;", "getPhonemesProbabilities", "getGuidedSpeakingCorrectedText", "getGuidedSpeakingSimilarity", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getGuidedSpeakingInserts", "getGuidedSpeakingDeletions", "getGuidedSpeakingReplaces", "getGuidedSpeakingEquals", "getGuidedSpeakingRecognizedSentenceList", "getGuidedSpeakingImprovedSentenceList", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "copy", "(ILjava/lang/String;FLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/Float;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)Lcom/lolaspeak/lolaspeak/networking/model/chatpractice/ChatPhraseProgress;", "equals", "", "other", "hashCode", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class ChatPhraseProgress {

    @SerializedName("audio_source")
    private final String audioSource;

    @SerializedName(MixpanelDbKeys.KEY_CREATED_AT)
    private final String createdAt;

    @SerializedName("guided_speaking_corrected_text")
    private final String guidedSpeakingCorrectedText;

    @SerializedName("guided_speaking_deletions")
    private final List<GrammarResult.Deletion> guidedSpeakingDeletions;

    @SerializedName("guided_speaking_equals")
    private final List<GrammarResult.Equal> guidedSpeakingEquals;

    @SerializedName("guided_speaking_improved_sentence_list")
    private final List<String> guidedSpeakingImprovedSentenceList;

    @SerializedName("guided_speaking_inserts")
    private final List<GrammarResult.Insert> guidedSpeakingInserts;

    @SerializedName("guided_speaking_recognized_sentence_list")
    private final List<String> guidedSpeakingRecognizedSentenceList;

    @SerializedName("guided_speaking_replaces")
    private final List<GrammarResult.Replace> guidedSpeakingReplaces;

    @SerializedName("guided_speaking_similarity")
    private final Float guidedSpeakingSimilarity;

    @SerializedName("phonemes_probabilities")
    private final List<Float> phonemesProbabilities;

    @SerializedName("phrase_id")
    private final int phraseId;
    private final String preview;

    @SerializedName("pronunciation_result")
    private final List<PronunciationResult> pronunciationResult;
    private final float quality;

    @SerializedName("recognized_text")
    private final String recognizedText;

    @SerializedName("video_source")
    private final String videoSource;

    public static /* synthetic */ ChatPhraseProgress copy$default(ChatPhraseProgress chatPhraseProgress, int i, String str, float f, String str2, String str3, String str4, String str5, List list, List list2, String str6, Float f2, List list3, List list4, List list5, List list6, List list7, List list8, int i2, Object obj) {
        List list9;
        List list10;
        int i3;
        ChatPhraseProgress chatPhraseProgress2;
        List list11;
        String str7;
        float f3;
        String str8;
        String str9;
        String str10;
        String str11;
        List list12;
        List list13;
        String str12;
        Float f4;
        List list14;
        List list15;
        List list16;
        int i4 = (i2 & 1) != 0 ? chatPhraseProgress.phraseId : i;
        String str13 = (i2 & 2) != 0 ? chatPhraseProgress.recognizedText : str;
        float f5 = (i2 & 4) != 0 ? chatPhraseProgress.quality : f;
        String str14 = (i2 & 8) != 0 ? chatPhraseProgress.audioSource : str2;
        String str15 = (i2 & 16) != 0 ? chatPhraseProgress.videoSource : str3;
        String str16 = (i2 & 32) != 0 ? chatPhraseProgress.preview : str4;
        String str17 = (i2 & 64) != 0 ? chatPhraseProgress.createdAt : str5;
        List list17 = (i2 & 128) != 0 ? chatPhraseProgress.pronunciationResult : list;
        List list18 = (i2 & 256) != 0 ? chatPhraseProgress.phonemesProbabilities : list2;
        String str18 = (i2 & 512) != 0 ? chatPhraseProgress.guidedSpeakingCorrectedText : str6;
        Float f6 = (i2 & 1024) != 0 ? chatPhraseProgress.guidedSpeakingSimilarity : f2;
        List list19 = (i2 & 2048) != 0 ? chatPhraseProgress.guidedSpeakingInserts : list3;
        List list20 = (i2 & 4096) != 0 ? chatPhraseProgress.guidedSpeakingDeletions : list4;
        List list21 = (i2 & 8192) != 0 ? chatPhraseProgress.guidedSpeakingReplaces : list5;
        int i5 = i4;
        List list22 = (i2 & 16384) != 0 ? chatPhraseProgress.guidedSpeakingEquals : list6;
        List list23 = (i2 & 32768) != 0 ? chatPhraseProgress.guidedSpeakingRecognizedSentenceList : list7;
        if ((i2 & 65536) != 0) {
            list10 = list23;
            list9 = chatPhraseProgress.guidedSpeakingImprovedSentenceList;
            list11 = list22;
            str7 = str13;
            f3 = f5;
            str8 = str14;
            str9 = str15;
            str10 = str16;
            str11 = str17;
            list12 = list17;
            list13 = list18;
            str12 = str18;
            f4 = f6;
            list14 = list19;
            list15 = list20;
            list16 = list21;
            i3 = i5;
            chatPhraseProgress2 = chatPhraseProgress;
        } else {
            list9 = list8;
            list10 = list23;
            i3 = i5;
            chatPhraseProgress2 = chatPhraseProgress;
            list11 = list22;
            str7 = str13;
            f3 = f5;
            str8 = str14;
            str9 = str15;
            str10 = str16;
            str11 = str17;
            list12 = list17;
            list13 = list18;
            str12 = str18;
            f4 = f6;
            list14 = list19;
            list15 = list20;
            list16 = list21;
        }
        return chatPhraseProgress2.copy(i3, str7, f3, str8, str9, str10, str11, list12, list13, str12, f4, list14, list15, list16, list11, list10, list9);
    }

    /* renamed from: component1, reason: from getter */
    public final int getPhraseId() {
        return this.phraseId;
    }

    /* renamed from: component10, reason: from getter */
    public final String getGuidedSpeakingCorrectedText() {
        return this.guidedSpeakingCorrectedText;
    }

    /* renamed from: component11, reason: from getter */
    public final Float getGuidedSpeakingSimilarity() {
        return this.guidedSpeakingSimilarity;
    }

    public final List<GrammarResult.Insert> component12() {
        return this.guidedSpeakingInserts;
    }

    public final List<GrammarResult.Deletion> component13() {
        return this.guidedSpeakingDeletions;
    }

    public final List<GrammarResult.Replace> component14() {
        return this.guidedSpeakingReplaces;
    }

    public final List<GrammarResult.Equal> component15() {
        return this.guidedSpeakingEquals;
    }

    public final List<String> component16() {
        return this.guidedSpeakingRecognizedSentenceList;
    }

    public final List<String> component17() {
        return this.guidedSpeakingImprovedSentenceList;
    }

    /* renamed from: component2, reason: from getter */
    public final String getRecognizedText() {
        return this.recognizedText;
    }

    /* renamed from: component3, reason: from getter */
    public final float getQuality() {
        return this.quality;
    }

    /* renamed from: component4, reason: from getter */
    public final String getAudioSource() {
        return this.audioSource;
    }

    /* renamed from: component5, reason: from getter */
    public final String getVideoSource() {
        return this.videoSource;
    }

    /* renamed from: component6, reason: from getter */
    public final String getPreview() {
        return this.preview;
    }

    /* renamed from: component7, reason: from getter */
    public final String getCreatedAt() {
        return this.createdAt;
    }

    public final List<PronunciationResult> component8() {
        return this.pronunciationResult;
    }

    public final List<Float> component9() {
        return this.phonemesProbabilities;
    }

    public final ChatPhraseProgress copy(int phraseId, String recognizedText, float quality, String audioSource, String videoSource, String preview, String createdAt, List<PronunciationResult> pronunciationResult, List<Float> phonemesProbabilities, String guidedSpeakingCorrectedText, Float guidedSpeakingSimilarity, List<GrammarResult.Insert> guidedSpeakingInserts, List<GrammarResult.Deletion> guidedSpeakingDeletions, List<GrammarResult.Replace> guidedSpeakingReplaces, List<GrammarResult.Equal> guidedSpeakingEquals, List<String> guidedSpeakingRecognizedSentenceList, List<String> guidedSpeakingImprovedSentenceList) {
        Intrinsics.checkNotNullParameter(audioSource, "audioSource");
        Intrinsics.checkNotNullParameter(createdAt, "createdAt");
        return new ChatPhraseProgress(phraseId, recognizedText, quality, audioSource, videoSource, preview, createdAt, pronunciationResult, phonemesProbabilities, guidedSpeakingCorrectedText, guidedSpeakingSimilarity, guidedSpeakingInserts, guidedSpeakingDeletions, guidedSpeakingReplaces, guidedSpeakingEquals, guidedSpeakingRecognizedSentenceList, guidedSpeakingImprovedSentenceList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChatPhraseProgress)) {
            return false;
        }
        ChatPhraseProgress chatPhraseProgress = (ChatPhraseProgress) other;
        return this.phraseId == chatPhraseProgress.phraseId && Intrinsics.areEqual(this.recognizedText, chatPhraseProgress.recognizedText) && Float.compare(this.quality, chatPhraseProgress.quality) == 0 && Intrinsics.areEqual(this.audioSource, chatPhraseProgress.audioSource) && Intrinsics.areEqual(this.videoSource, chatPhraseProgress.videoSource) && Intrinsics.areEqual(this.preview, chatPhraseProgress.preview) && Intrinsics.areEqual(this.createdAt, chatPhraseProgress.createdAt) && Intrinsics.areEqual(this.pronunciationResult, chatPhraseProgress.pronunciationResult) && Intrinsics.areEqual(this.phonemesProbabilities, chatPhraseProgress.phonemesProbabilities) && Intrinsics.areEqual(this.guidedSpeakingCorrectedText, chatPhraseProgress.guidedSpeakingCorrectedText) && Intrinsics.areEqual((Object) this.guidedSpeakingSimilarity, (Object) chatPhraseProgress.guidedSpeakingSimilarity) && Intrinsics.areEqual(this.guidedSpeakingInserts, chatPhraseProgress.guidedSpeakingInserts) && Intrinsics.areEqual(this.guidedSpeakingDeletions, chatPhraseProgress.guidedSpeakingDeletions) && Intrinsics.areEqual(this.guidedSpeakingReplaces, chatPhraseProgress.guidedSpeakingReplaces) && Intrinsics.areEqual(this.guidedSpeakingEquals, chatPhraseProgress.guidedSpeakingEquals) && Intrinsics.areEqual(this.guidedSpeakingRecognizedSentenceList, chatPhraseProgress.guidedSpeakingRecognizedSentenceList) && Intrinsics.areEqual(this.guidedSpeakingImprovedSentenceList, chatPhraseProgress.guidedSpeakingImprovedSentenceList);
    }

    public int hashCode() {
        int hashCode = Integer.hashCode(this.phraseId) * 31;
        String str = this.recognizedText;
        int hashCode2 = (((((hashCode + (str == null ? 0 : str.hashCode())) * 31) + Float.hashCode(this.quality)) * 31) + this.audioSource.hashCode()) * 31;
        String str2 = this.videoSource;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.preview;
        int hashCode4 = (((hashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.createdAt.hashCode()) * 31;
        List<PronunciationResult> list = this.pronunciationResult;
        int hashCode5 = (hashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        List<Float> list2 = this.phonemesProbabilities;
        int hashCode6 = (hashCode5 + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str4 = this.guidedSpeakingCorrectedText;
        int hashCode7 = (hashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Float f = this.guidedSpeakingSimilarity;
        int hashCode8 = (hashCode7 + (f == null ? 0 : f.hashCode())) * 31;
        List<GrammarResult.Insert> list3 = this.guidedSpeakingInserts;
        int hashCode9 = (hashCode8 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<GrammarResult.Deletion> list4 = this.guidedSpeakingDeletions;
        int hashCode10 = (hashCode9 + (list4 == null ? 0 : list4.hashCode())) * 31;
        List<GrammarResult.Replace> list5 = this.guidedSpeakingReplaces;
        int hashCode11 = (hashCode10 + (list5 == null ? 0 : list5.hashCode())) * 31;
        List<GrammarResult.Equal> list6 = this.guidedSpeakingEquals;
        int hashCode12 = (hashCode11 + (list6 == null ? 0 : list6.hashCode())) * 31;
        List<String> list7 = this.guidedSpeakingRecognizedSentenceList;
        int hashCode13 = (hashCode12 + (list7 == null ? 0 : list7.hashCode())) * 31;
        List<String> list8 = this.guidedSpeakingImprovedSentenceList;
        return hashCode13 + (list8 != null ? list8.hashCode() : 0);
    }

    public String toString() {
        return "ChatPhraseProgress(phraseId=" + this.phraseId + ", recognizedText=" + this.recognizedText + ", quality=" + this.quality + ", audioSource=" + this.audioSource + ", videoSource=" + this.videoSource + ", preview=" + this.preview + ", createdAt=" + this.createdAt + ", pronunciationResult=" + this.pronunciationResult + ", phonemesProbabilities=" + this.phonemesProbabilities + ", guidedSpeakingCorrectedText=" + this.guidedSpeakingCorrectedText + ", guidedSpeakingSimilarity=" + this.guidedSpeakingSimilarity + ", guidedSpeakingInserts=" + this.guidedSpeakingInserts + ", guidedSpeakingDeletions=" + this.guidedSpeakingDeletions + ", guidedSpeakingReplaces=" + this.guidedSpeakingReplaces + ", guidedSpeakingEquals=" + this.guidedSpeakingEquals + ", guidedSpeakingRecognizedSentenceList=" + this.guidedSpeakingRecognizedSentenceList + ", guidedSpeakingImprovedSentenceList=" + this.guidedSpeakingImprovedSentenceList + ")";
    }

    public ChatPhraseProgress(int i, String str, float f, String audioSource, String str2, String str3, String createdAt, List<PronunciationResult> list, List<Float> list2, String str4, Float f2, List<GrammarResult.Insert> list3, List<GrammarResult.Deletion> list4, List<GrammarResult.Replace> list5, List<GrammarResult.Equal> list6, List<String> list7, List<String> list8) {
        Intrinsics.checkNotNullParameter(audioSource, "audioSource");
        Intrinsics.checkNotNullParameter(createdAt, "createdAt");
        this.phraseId = i;
        this.recognizedText = str;
        this.quality = f;
        this.audioSource = audioSource;
        this.videoSource = str2;
        this.preview = str3;
        this.createdAt = createdAt;
        this.pronunciationResult = list;
        this.phonemesProbabilities = list2;
        this.guidedSpeakingCorrectedText = str4;
        this.guidedSpeakingSimilarity = f2;
        this.guidedSpeakingInserts = list3;
        this.guidedSpeakingDeletions = list4;
        this.guidedSpeakingReplaces = list5;
        this.guidedSpeakingEquals = list6;
        this.guidedSpeakingRecognizedSentenceList = list7;
        this.guidedSpeakingImprovedSentenceList = list8;
    }

    public final int getPhraseId() {
        return this.phraseId;
    }

    public final String getRecognizedText() {
        return this.recognizedText;
    }

    public final float getQuality() {
        return this.quality;
    }

    public final String getAudioSource() {
        return this.audioSource;
    }

    public final String getVideoSource() {
        return this.videoSource;
    }

    public final String getPreview() {
        return this.preview;
    }

    public final String getCreatedAt() {
        return this.createdAt;
    }

    public final List<PronunciationResult> getPronunciationResult() {
        return this.pronunciationResult;
    }

    public final List<Float> getPhonemesProbabilities() {
        return this.phonemesProbabilities;
    }

    public final String getGuidedSpeakingCorrectedText() {
        return this.guidedSpeakingCorrectedText;
    }

    public final Float getGuidedSpeakingSimilarity() {
        return this.guidedSpeakingSimilarity;
    }

    public final List<GrammarResult.Insert> getGuidedSpeakingInserts() {
        return this.guidedSpeakingInserts;
    }

    public final List<GrammarResult.Deletion> getGuidedSpeakingDeletions() {
        return this.guidedSpeakingDeletions;
    }

    public final List<GrammarResult.Replace> getGuidedSpeakingReplaces() {
        return this.guidedSpeakingReplaces;
    }

    public final List<GrammarResult.Equal> getGuidedSpeakingEquals() {
        return this.guidedSpeakingEquals;
    }

    public final List<String> getGuidedSpeakingRecognizedSentenceList() {
        return this.guidedSpeakingRecognizedSentenceList;
    }

    public final List<String> getGuidedSpeakingImprovedSentenceList() {
        return this.guidedSpeakingImprovedSentenceList;
    }
}
