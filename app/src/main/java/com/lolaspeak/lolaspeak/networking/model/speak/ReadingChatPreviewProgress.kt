package com.lolaspeak.lolaspeak.networking.model.speak;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.SerializedName;
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyWordsProgressRequest;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ReadingChatPreviewProgress.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J1\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00052\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\r¨\u0006\u001b"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/speak/ReadingChatPreviewProgress;", "", "englishLevel", "", "isGuidedSpeaking", "", "quality", "", "completed", "<init>", "(Ljava/lang/String;ZFZ)V", "getEnglishLevel", "()Ljava/lang/String;", "()Z", "getQuality", "()F", "getCompleted", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class ReadingChatPreviewProgress {
    private final boolean completed;

    @SerializedName("english_level")
    private final String englishLevel;

    @SerializedName("is_guided_speaking")
    private final boolean isGuidedSpeaking;
    private final float quality;

    public static /* synthetic */ ReadingChatPreviewProgress copy$default(ReadingChatPreviewProgress readingChatPreviewProgress, String str, boolean z, float f, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = readingChatPreviewProgress.englishLevel;
        }
        if ((i & 2) != 0) {
            z = readingChatPreviewProgress.isGuidedSpeaking;
        }
        if ((i & 4) != 0) {
            f = readingChatPreviewProgress.quality;
        }
        if ((i & 8) != 0) {
            z2 = readingChatPreviewProgress.completed;
        }
        return readingChatPreviewProgress.copy(str, z, f, z2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getEnglishLevel() {
        return this.englishLevel;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getIsGuidedSpeaking() {
        return this.isGuidedSpeaking;
    }

    /* renamed from: component3, reason: from getter */
    public final float getQuality() {
        return this.quality;
    }

    /* renamed from: component4, reason: from getter */
    public final boolean getCompleted() {
        return this.completed;
    }

    public final ReadingChatPreviewProgress copy(String englishLevel, boolean isGuidedSpeaking, float quality, boolean completed) {
        Intrinsics.checkNotNullParameter(englishLevel, "englishLevel");
        return new ReadingChatPreviewProgress(englishLevel, isGuidedSpeaking, quality, completed);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReadingChatPreviewProgress)) {
            return false;
        }
        ReadingChatPreviewProgress readingChatPreviewProgress = (ReadingChatPreviewProgress) other;
        return Intrinsics.areEqual(this.englishLevel, readingChatPreviewProgress.englishLevel) && this.isGuidedSpeaking == readingChatPreviewProgress.isGuidedSpeaking && Float.compare(this.quality, readingChatPreviewProgress.quality) == 0 && this.completed == readingChatPreviewProgress.completed;
    }

    public int hashCode() {
        return (((((this.englishLevel.hashCode() * 31) + Boolean.hashCode(this.isGuidedSpeaking)) * 31) + Float.hashCode(this.quality)) * 31) + Boolean.hashCode(this.completed);
    }

    public String toString() {
        return "ReadingChatPreviewProgress(englishLevel=" + this.englishLevel + ", isGuidedSpeaking=" + this.isGuidedSpeaking + ", quality=" + this.quality + ", completed=" + this.completed + ")";
    }

    public ReadingChatPreviewProgress(String englishLevel, boolean z, float f, boolean z2) {
        Intrinsics.checkNotNullParameter(englishLevel, "englishLevel");
        this.englishLevel = englishLevel;
        this.isGuidedSpeaking = z;
        this.quality = f;
        this.completed = z2;
    }

    public final String getEnglishLevel() {
        return this.englishLevel;
    }

    public final boolean isGuidedSpeaking() {
        return this.isGuidedSpeaking;
    }

    public final float getQuality() {
        return this.quality;
    }

    public final boolean getCompleted() {
        return this.completed;
    }
}
