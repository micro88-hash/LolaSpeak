package com.lolaspeak.lolaspeak.modules.chatpractice.model;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.lolaspeak.lolaspeak.services.grammar.model.GrammarResult;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FreeSpeakingChatProgressRequestParams.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\nHÆ\u0003J\t\u0010 \u001a\u00020\fHÆ\u0003JQ\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000b\u001a\u00020\fHÆ\u0001J\u0013\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020\u0003HÖ\u0001J\t\u0010&\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006'"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/chatpractice/model/FreeSpeakingChatProgressRequestParams;", "", "chatId", "", "audioPath", "", "videoPath", "previewPath", "recognizedString", "grammarResult", "Lcom/lolaspeak/lolaspeak/services/grammar/model/GrammarResult;", "quality", "", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/lolaspeak/lolaspeak/services/grammar/model/GrammarResult;F)V", "getChatId", "()I", "getAudioPath", "()Ljava/lang/String;", "getVideoPath", "getPreviewPath", "getRecognizedString", "getGrammarResult", "()Lcom/lolaspeak/lolaspeak/services/grammar/model/GrammarResult;", "getQuality", "()F", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class FreeSpeakingChatProgressRequestParams {
    private final String audioPath;
    private final int chatId;
    private final GrammarResult grammarResult;
    private final String previewPath;
    private final float quality;
    private final String recognizedString;
    private final String videoPath;

    public static /* synthetic */ FreeSpeakingChatProgressRequestParams copy$default(FreeSpeakingChatProgressRequestParams freeSpeakingChatProgressRequestParams, int i, String str, String str2, String str3, String str4, GrammarResult grammarResult, float f, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = freeSpeakingChatProgressRequestParams.chatId;
        }
        if ((i2 & 2) != 0) {
            str = freeSpeakingChatProgressRequestParams.audioPath;
        }
        if ((i2 & 4) != 0) {
            str2 = freeSpeakingChatProgressRequestParams.videoPath;
        }
        if ((i2 & 8) != 0) {
            str3 = freeSpeakingChatProgressRequestParams.previewPath;
        }
        if ((i2 & 16) != 0) {
            str4 = freeSpeakingChatProgressRequestParams.recognizedString;
        }
        if ((i2 & 32) != 0) {
            grammarResult = freeSpeakingChatProgressRequestParams.grammarResult;
        }
        if ((i2 & 64) != 0) {
            f = freeSpeakingChatProgressRequestParams.quality;
        }
        GrammarResult grammarResult2 = grammarResult;
        float f2 = f;
        String str5 = str4;
        String str6 = str2;
        return freeSpeakingChatProgressRequestParams.copy(i, str, str6, str3, str5, grammarResult2, f2);
    }

    /* renamed from: component1, reason: from getter */
    public final int getChatId() {
        return this.chatId;
    }

    /* renamed from: component2, reason: from getter */
    public final String getAudioPath() {
        return this.audioPath;
    }

    /* renamed from: component3, reason: from getter */
    public final String getVideoPath() {
        return this.videoPath;
    }

    /* renamed from: component4, reason: from getter */
    public final String getPreviewPath() {
        return this.previewPath;
    }

    /* renamed from: component5, reason: from getter */
    public final String getRecognizedString() {
        return this.recognizedString;
    }

    /* renamed from: component6, reason: from getter */
    public final GrammarResult getGrammarResult() {
        return this.grammarResult;
    }

    /* renamed from: component7, reason: from getter */
    public final float getQuality() {
        return this.quality;
    }

    public final FreeSpeakingChatProgressRequestParams copy(int chatId, String audioPath, String videoPath, String previewPath, String recognizedString, GrammarResult grammarResult, float quality) {
        Intrinsics.checkNotNullParameter(audioPath, "audioPath");
        Intrinsics.checkNotNullParameter(videoPath, "videoPath");
        Intrinsics.checkNotNullParameter(previewPath, "previewPath");
        Intrinsics.checkNotNullParameter(recognizedString, "recognizedString");
        return new FreeSpeakingChatProgressRequestParams(chatId, audioPath, videoPath, previewPath, recognizedString, grammarResult, quality);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FreeSpeakingChatProgressRequestParams)) {
            return false;
        }
        FreeSpeakingChatProgressRequestParams freeSpeakingChatProgressRequestParams = (FreeSpeakingChatProgressRequestParams) other;
        return this.chatId == freeSpeakingChatProgressRequestParams.chatId && Intrinsics.areEqual(this.audioPath, freeSpeakingChatProgressRequestParams.audioPath) && Intrinsics.areEqual(this.videoPath, freeSpeakingChatProgressRequestParams.videoPath) && Intrinsics.areEqual(this.previewPath, freeSpeakingChatProgressRequestParams.previewPath) && Intrinsics.areEqual(this.recognizedString, freeSpeakingChatProgressRequestParams.recognizedString) && Intrinsics.areEqual(this.grammarResult, freeSpeakingChatProgressRequestParams.grammarResult) && Float.compare(this.quality, freeSpeakingChatProgressRequestParams.quality) == 0;
    }

    public int hashCode() {
        int hashCode = ((((((((Integer.hashCode(this.chatId) * 31) + this.audioPath.hashCode()) * 31) + this.videoPath.hashCode()) * 31) + this.previewPath.hashCode()) * 31) + this.recognizedString.hashCode()) * 31;
        GrammarResult grammarResult = this.grammarResult;
        return ((hashCode + (grammarResult == null ? 0 : grammarResult.hashCode())) * 31) + Float.hashCode(this.quality);
    }

    public String toString() {
        return "FreeSpeakingChatProgressRequestParams(chatId=" + this.chatId + ", audioPath=" + this.audioPath + ", videoPath=" + this.videoPath + ", previewPath=" + this.previewPath + ", recognizedString=" + this.recognizedString + ", grammarResult=" + this.grammarResult + ", quality=" + this.quality + ")";
    }

    public FreeSpeakingChatProgressRequestParams(int i, String audioPath, String videoPath, String previewPath, String recognizedString, GrammarResult grammarResult, float f) {
        Intrinsics.checkNotNullParameter(audioPath, "audioPath");
        Intrinsics.checkNotNullParameter(videoPath, "videoPath");
        Intrinsics.checkNotNullParameter(previewPath, "previewPath");
        Intrinsics.checkNotNullParameter(recognizedString, "recognizedString");
        this.chatId = i;
        this.audioPath = audioPath;
        this.videoPath = videoPath;
        this.previewPath = previewPath;
        this.recognizedString = recognizedString;
        this.grammarResult = grammarResult;
        this.quality = f;
    }

    public final int getChatId() {
        return this.chatId;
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

    public final String getRecognizedString() {
        return this.recognizedString;
    }

    public final GrammarResult getGrammarResult() {
        return this.grammarResult;
    }

    public final float getQuality() {
        return this.quality;
    }
}
