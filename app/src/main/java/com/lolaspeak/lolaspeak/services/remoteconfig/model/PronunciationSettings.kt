package com.lolaspeak.lolaspeak.services.remoteconfig.model;

import androidx.media3.exoplayer.ExoPlayer;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: PronunciationSettings.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u001b"}, d2 = {"Lcom/lolaspeak/lolaspeak/services/remoteconfig/model/PronunciationSettings;", "", "endOfSpeechTimeout", "", "phonemesPerSecond", "", "sensitivity", "beginnerSensitivity", "<init>", "(JIII)V", "getEndOfSpeechTimeout", "()J", "getPhonemesPerSecond", "()I", "getSensitivity", "getBeginnerSensitivity", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class PronunciationSettings {
    private final int beginnerSensitivity;
    private final long endOfSpeechTimeout;
    private final int phonemesPerSecond;
    private final int sensitivity;

    public PronunciationSettings() {
        this(0L, 0, 0, 0, 15, null);
    }

    public static /* synthetic */ PronunciationSettings copy$default(PronunciationSettings pronunciationSettings, long j, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            j = pronunciationSettings.endOfSpeechTimeout;
        }
        long j2 = j;
        if ((i4 & 2) != 0) {
            i = pronunciationSettings.phonemesPerSecond;
        }
        int i5 = i;
        if ((i4 & 4) != 0) {
            i2 = pronunciationSettings.sensitivity;
        }
        int i6 = i2;
        if ((i4 & 8) != 0) {
            i3 = pronunciationSettings.beginnerSensitivity;
        }
        return pronunciationSettings.copy(j2, i5, i6, i3);
    }

    /* renamed from: component1, reason: from getter */
    public final long getEndOfSpeechTimeout() {
        return this.endOfSpeechTimeout;
    }

    /* renamed from: component2, reason: from getter */
    public final int getPhonemesPerSecond() {
        return this.phonemesPerSecond;
    }

    /* renamed from: component3, reason: from getter */
    public final int getSensitivity() {
        return this.sensitivity;
    }

    /* renamed from: component4, reason: from getter */
    public final int getBeginnerSensitivity() {
        return this.beginnerSensitivity;
    }

    public final PronunciationSettings copy(long endOfSpeechTimeout, int phonemesPerSecond, int sensitivity, int beginnerSensitivity) {
        return new PronunciationSettings(endOfSpeechTimeout, phonemesPerSecond, sensitivity, beginnerSensitivity);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PronunciationSettings)) {
            return false;
        }
        PronunciationSettings pronunciationSettings = (PronunciationSettings) other;
        return this.endOfSpeechTimeout == pronunciationSettings.endOfSpeechTimeout && this.phonemesPerSecond == pronunciationSettings.phonemesPerSecond && this.sensitivity == pronunciationSettings.sensitivity && this.beginnerSensitivity == pronunciationSettings.beginnerSensitivity;
    }

    public int hashCode() {
        return (((((Long.hashCode(this.endOfSpeechTimeout) * 31) + Integer.hashCode(this.phonemesPerSecond)) * 31) + Integer.hashCode(this.sensitivity)) * 31) + Integer.hashCode(this.beginnerSensitivity);
    }

    public String toString() {
        return "PronunciationSettings(endOfSpeechTimeout=" + this.endOfSpeechTimeout + ", phonemesPerSecond=" + this.phonemesPerSecond + ", sensitivity=" + this.sensitivity + ", beginnerSensitivity=" + this.beginnerSensitivity + ")";
    }

    public PronunciationSettings(long j, int i, int i2, int i3) {
        this.endOfSpeechTimeout = j;
        this.phonemesPerSecond = i;
        this.sensitivity = i2;
        this.beginnerSensitivity = i3;
    }

    public /* synthetic */ PronunciationSettings(long j, int i, int i2, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS : j, (i4 & 2) != 0 ? 7 : i, (i4 & 4) != 0 ? 80 : i2, (i4 & 8) != 0 ? 50 : i3);
    }

    public final long getEndOfSpeechTimeout() {
        return this.endOfSpeechTimeout;
    }

    public final int getPhonemesPerSecond() {
        return this.phonemesPerSecond;
    }

    public final int getSensitivity() {
        return this.sensitivity;
    }

    public final int getBeginnerSensitivity() {
        return this.beginnerSensitivity;
    }
}
