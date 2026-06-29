package com.lolaspeak.lolaspeak.networking.model.pronunciation;

import androidx.media3.common.MimeTypes;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PronunciationPhrase.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010 \u001a\u00020\u0005HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\fHÆ\u0003Ja\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\n\u001a\u00020\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fHÆ\u0001J\u0013\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020\u0003HÖ\u0001J\t\u0010'\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006("}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/pronunciation/PronunciationPhrase;", "", "id", "", "text", "", "coverImage", "coverVideo", "transcription", "audio", "translation", "progress", "Lcom/lolaspeak/lolaspeak/networking/model/pronunciation/PronunciationProgress;", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/lolaspeak/lolaspeak/networking/model/pronunciation/PronunciationProgress;)V", "getId", "()I", "getText", "()Ljava/lang/String;", "getCoverImage", "getCoverVideo", "getTranscription", "getAudio", "getTranslation", "getProgress", "()Lcom/lolaspeak/lolaspeak/networking/model/pronunciation/PronunciationProgress;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class PronunciationPhrase {
    private final String audio;

    @SerializedName("cover_image")
    private final String coverImage;

    @SerializedName("cover_video")
    private final String coverVideo;
    private final int id;
    private final PronunciationProgress progress;
    private final String text;
    private final String transcription;
    private final String translation;

    public static /* synthetic */ PronunciationPhrase copy$default(PronunciationPhrase pronunciationPhrase, int i, String str, String str2, String str3, String str4, String str5, String str6, PronunciationProgress pronunciationProgress, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = pronunciationPhrase.id;
        }
        if ((i2 & 2) != 0) {
            str = pronunciationPhrase.text;
        }
        if ((i2 & 4) != 0) {
            str2 = pronunciationPhrase.coverImage;
        }
        if ((i2 & 8) != 0) {
            str3 = pronunciationPhrase.coverVideo;
        }
        if ((i2 & 16) != 0) {
            str4 = pronunciationPhrase.transcription;
        }
        if ((i2 & 32) != 0) {
            str5 = pronunciationPhrase.audio;
        }
        if ((i2 & 64) != 0) {
            str6 = pronunciationPhrase.translation;
        }
        if ((i2 & 128) != 0) {
            pronunciationProgress = pronunciationPhrase.progress;
        }
        String str7 = str6;
        PronunciationProgress pronunciationProgress2 = pronunciationProgress;
        String str8 = str4;
        String str9 = str5;
        return pronunciationPhrase.copy(i, str, str2, str3, str8, str9, str7, pronunciationProgress2);
    }

    /* renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* renamed from: component2, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* renamed from: component3, reason: from getter */
    public final String getCoverImage() {
        return this.coverImage;
    }

    /* renamed from: component4, reason: from getter */
    public final String getCoverVideo() {
        return this.coverVideo;
    }

    /* renamed from: component5, reason: from getter */
    public final String getTranscription() {
        return this.transcription;
    }

    /* renamed from: component6, reason: from getter */
    public final String getAudio() {
        return this.audio;
    }

    /* renamed from: component7, reason: from getter */
    public final String getTranslation() {
        return this.translation;
    }

    /* renamed from: component8, reason: from getter */
    public final PronunciationProgress getProgress() {
        return this.progress;
    }

    public final PronunciationPhrase copy(int id, String text, String coverImage, String coverVideo, String transcription, String audio, String translation, PronunciationProgress progress) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(transcription, "transcription");
        Intrinsics.checkNotNullParameter(translation, "translation");
        return new PronunciationPhrase(id, text, coverImage, coverVideo, transcription, audio, translation, progress);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PronunciationPhrase)) {
            return false;
        }
        PronunciationPhrase pronunciationPhrase = (PronunciationPhrase) other;
        return this.id == pronunciationPhrase.id && Intrinsics.areEqual(this.text, pronunciationPhrase.text) && Intrinsics.areEqual(this.coverImage, pronunciationPhrase.coverImage) && Intrinsics.areEqual(this.coverVideo, pronunciationPhrase.coverVideo) && Intrinsics.areEqual(this.transcription, pronunciationPhrase.transcription) && Intrinsics.areEqual(this.audio, pronunciationPhrase.audio) && Intrinsics.areEqual(this.translation, pronunciationPhrase.translation) && Intrinsics.areEqual(this.progress, pronunciationPhrase.progress);
    }

    public int hashCode() {
        int hashCode = ((Integer.hashCode(this.id) * 31) + this.text.hashCode()) * 31;
        String str = this.coverImage;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.coverVideo;
        int hashCode3 = (((hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.transcription.hashCode()) * 31;
        String str3 = this.audio;
        int hashCode4 = (((hashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.translation.hashCode()) * 31;
        PronunciationProgress pronunciationProgress = this.progress;
        return hashCode4 + (pronunciationProgress != null ? pronunciationProgress.hashCode() : 0);
    }

    public String toString() {
        return "PronunciationPhrase(id=" + this.id + ", text=" + this.text + ", coverImage=" + this.coverImage + ", coverVideo=" + this.coverVideo + ", transcription=" + this.transcription + ", audio=" + this.audio + ", translation=" + this.translation + ", progress=" + this.progress + ")";
    }

    public PronunciationPhrase(int i, String text, String str, String str2, String transcription, String str3, String translation, PronunciationProgress pronunciationProgress) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(transcription, "transcription");
        Intrinsics.checkNotNullParameter(translation, "translation");
        this.id = i;
        this.text = text;
        this.coverImage = str;
        this.coverVideo = str2;
        this.transcription = transcription;
        this.audio = str3;
        this.translation = translation;
        this.progress = pronunciationProgress;
    }

    public final int getId() {
        return this.id;
    }

    public final String getText() {
        return this.text;
    }

    public final String getCoverImage() {
        return this.coverImage;
    }

    public final String getCoverVideo() {
        return this.coverVideo;
    }

    public final String getTranscription() {
        return this.transcription;
    }

    public final String getAudio() {
        return this.audio;
    }

    public final String getTranslation() {
        return this.translation;
    }

    public final PronunciationProgress getProgress() {
        return this.progress;
    }
}
