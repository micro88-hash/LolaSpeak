package com.lolaspeak.lolaspeak.services.remoteconfig.model;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import kotlin.Metadata;

/* compiled from: StudyBuddyConfig.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\u0005¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\nHÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003JO\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\u0005HÆ\u0001J\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020\nHÖ\u0001J\t\u0010$\u001a\u00020%HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011¨\u0006&"}, d2 = {"Lcom/lolaspeak/lolaspeak/services/remoteconfig/model/StudyBuddyConfig;", "", "similaritySensitivity", "", "startTimeWord", "", "startTimePhrase", "endTimeWord", "endTimePhrase", "phonemesPerSecond", "", "additionalTime", "<init>", "(FJJJJIJ)V", "getSimilaritySensitivity", "()F", "getStartTimeWord", "()J", "getStartTimePhrase", "getEndTimeWord", "getEndTimePhrase", "getPhonemesPerSecond", "()I", "getAdditionalTime", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "toString", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class StudyBuddyConfig {
    private final long additionalTime;
    private final long endTimePhrase;
    private final long endTimeWord;
    private final int phonemesPerSecond;
    private final float similaritySensitivity;
    private final long startTimePhrase;
    private final long startTimeWord;

    public static /* synthetic */ StudyBuddyConfig copy$default(StudyBuddyConfig studyBuddyConfig, float f, long j, long j2, long j3, long j4, int i, long j5, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            f = studyBuddyConfig.similaritySensitivity;
        }
        if ((i2 & 2) != 0) {
            j = studyBuddyConfig.startTimeWord;
        }
        if ((i2 & 4) != 0) {
            j2 = studyBuddyConfig.startTimePhrase;
        }
        if ((i2 & 8) != 0) {
            j3 = studyBuddyConfig.endTimeWord;
        }
        if ((i2 & 16) != 0) {
            j4 = studyBuddyConfig.endTimePhrase;
        }
        if ((i2 & 32) != 0) {
            i = studyBuddyConfig.phonemesPerSecond;
        }
        if ((i2 & 64) != 0) {
            j5 = studyBuddyConfig.additionalTime;
        }
        int i3 = i;
        long j6 = j4;
        long j7 = j3;
        long j8 = j2;
        return studyBuddyConfig.copy(f, j, j8, j7, j6, i3, j5);
    }

    /* renamed from: component1, reason: from getter */
    public final float getSimilaritySensitivity() {
        return this.similaritySensitivity;
    }

    /* renamed from: component2, reason: from getter */
    public final long getStartTimeWord() {
        return this.startTimeWord;
    }

    /* renamed from: component3, reason: from getter */
    public final long getStartTimePhrase() {
        return this.startTimePhrase;
    }

    /* renamed from: component4, reason: from getter */
    public final long getEndTimeWord() {
        return this.endTimeWord;
    }

    /* renamed from: component5, reason: from getter */
    public final long getEndTimePhrase() {
        return this.endTimePhrase;
    }

    /* renamed from: component6, reason: from getter */
    public final int getPhonemesPerSecond() {
        return this.phonemesPerSecond;
    }

    /* renamed from: component7, reason: from getter */
    public final long getAdditionalTime() {
        return this.additionalTime;
    }

    public final StudyBuddyConfig copy(float similaritySensitivity, long startTimeWord, long startTimePhrase, long endTimeWord, long endTimePhrase, int phonemesPerSecond, long additionalTime) {
        return new StudyBuddyConfig(similaritySensitivity, startTimeWord, startTimePhrase, endTimeWord, endTimePhrase, phonemesPerSecond, additionalTime);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StudyBuddyConfig)) {
            return false;
        }
        StudyBuddyConfig studyBuddyConfig = (StudyBuddyConfig) other;
        return Float.compare(this.similaritySensitivity, studyBuddyConfig.similaritySensitivity) == 0 && this.startTimeWord == studyBuddyConfig.startTimeWord && this.startTimePhrase == studyBuddyConfig.startTimePhrase && this.endTimeWord == studyBuddyConfig.endTimeWord && this.endTimePhrase == studyBuddyConfig.endTimePhrase && this.phonemesPerSecond == studyBuddyConfig.phonemesPerSecond && this.additionalTime == studyBuddyConfig.additionalTime;
    }

    public int hashCode() {
        return (((((((((((Float.hashCode(this.similaritySensitivity) * 31) + Long.hashCode(this.startTimeWord)) * 31) + Long.hashCode(this.startTimePhrase)) * 31) + Long.hashCode(this.endTimeWord)) * 31) + Long.hashCode(this.endTimePhrase)) * 31) + Integer.hashCode(this.phonemesPerSecond)) * 31) + Long.hashCode(this.additionalTime);
    }

    public String toString() {
        return "StudyBuddyConfig(similaritySensitivity=" + this.similaritySensitivity + ", startTimeWord=" + this.startTimeWord + ", startTimePhrase=" + this.startTimePhrase + ", endTimeWord=" + this.endTimeWord + ", endTimePhrase=" + this.endTimePhrase + ", phonemesPerSecond=" + this.phonemesPerSecond + ", additionalTime=" + this.additionalTime + ")";
    }

    public StudyBuddyConfig(float f, long j, long j2, long j3, long j4, int i, long j5) {
        this.similaritySensitivity = f;
        this.startTimeWord = j;
        this.startTimePhrase = j2;
        this.endTimeWord = j3;
        this.endTimePhrase = j4;
        this.phonemesPerSecond = i;
        this.additionalTime = j5;
    }

    public final float getSimilaritySensitivity() {
        return this.similaritySensitivity;
    }

    public final long getStartTimeWord() {
        return this.startTimeWord;
    }

    public final long getStartTimePhrase() {
        return this.startTimePhrase;
    }

    public final long getEndTimeWord() {
        return this.endTimeWord;
    }

    public final long getEndTimePhrase() {
        return this.endTimePhrase;
    }

    public final int getPhonemesPerSecond() {
        return this.phonemesPerSecond;
    }

    public final long getAdditionalTime() {
        return this.additionalTime;
    }
}
