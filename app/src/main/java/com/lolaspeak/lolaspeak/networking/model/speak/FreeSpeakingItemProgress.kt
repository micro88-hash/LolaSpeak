package com.lolaspeak.lolaspeak.networking.model.speak;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.SerializedName;
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyWordsProgressRequest;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FreeSpeakingItemProgress.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001a\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\tHÆ\u0003J\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0016JD\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u001eJ\u0013\u0010\u001f\u001a\u00020\u00072\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\u0003HÖ\u0001J\t\u0010\"\u001a\u00020\tHÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0018\u0010\b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\n\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0015\u0010\u0016¨\u0006#"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/speak/FreeSpeakingItemProgress;", "", "goalsPassed", "", "quality", "", "completed", "", "averageLevel", "", "nativeness", "<init>", "(IFZLjava/lang/String;Ljava/lang/Float;)V", "getGoalsPassed", "()I", "getQuality", "()F", "getCompleted", "()Z", "getAverageLevel", "()Ljava/lang/String;", "getNativeness", "()Ljava/lang/Float;", "Ljava/lang/Float;", "component1", "component2", "component3", "component4", "component5", "copy", "(IFZLjava/lang/String;Ljava/lang/Float;)Lcom/lolaspeak/lolaspeak/networking/model/speak/FreeSpeakingItemProgress;", "equals", "other", "hashCode", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class FreeSpeakingItemProgress {

    @SerializedName("avg_cefr")
    private final String averageLevel;
    private final boolean completed;

    @SerializedName("goals_passed")
    private final int goalsPassed;

    @SerializedName("nativeness_percent")
    private final Float nativeness;

    @SerializedName("quality_avg")
    private final float quality;

    public static /* synthetic */ FreeSpeakingItemProgress copy$default(FreeSpeakingItemProgress freeSpeakingItemProgress, int i, float f, boolean z, String str, Float f2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = freeSpeakingItemProgress.goalsPassed;
        }
        if ((i2 & 2) != 0) {
            f = freeSpeakingItemProgress.quality;
        }
        if ((i2 & 4) != 0) {
            z = freeSpeakingItemProgress.completed;
        }
        if ((i2 & 8) != 0) {
            str = freeSpeakingItemProgress.averageLevel;
        }
        if ((i2 & 16) != 0) {
            f2 = freeSpeakingItemProgress.nativeness;
        }
        Float f3 = f2;
        boolean z2 = z;
        return freeSpeakingItemProgress.copy(i, f, z2, str, f3);
    }

    /* renamed from: component1, reason: from getter */
    public final int getGoalsPassed() {
        return this.goalsPassed;
    }

    /* renamed from: component2, reason: from getter */
    public final float getQuality() {
        return this.quality;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getCompleted() {
        return this.completed;
    }

    /* renamed from: component4, reason: from getter */
    public final String getAverageLevel() {
        return this.averageLevel;
    }

    /* renamed from: component5, reason: from getter */
    public final Float getNativeness() {
        return this.nativeness;
    }

    public final FreeSpeakingItemProgress copy(int goalsPassed, float quality, boolean completed, String averageLevel, Float nativeness) {
        return new FreeSpeakingItemProgress(goalsPassed, quality, completed, averageLevel, nativeness);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FreeSpeakingItemProgress)) {
            return false;
        }
        FreeSpeakingItemProgress freeSpeakingItemProgress = (FreeSpeakingItemProgress) other;
        return this.goalsPassed == freeSpeakingItemProgress.goalsPassed && Float.compare(this.quality, freeSpeakingItemProgress.quality) == 0 && this.completed == freeSpeakingItemProgress.completed && Intrinsics.areEqual(this.averageLevel, freeSpeakingItemProgress.averageLevel) && Intrinsics.areEqual((Object) this.nativeness, (Object) freeSpeakingItemProgress.nativeness);
    }

    public int hashCode() {
        int hashCode = ((((Integer.hashCode(this.goalsPassed) * 31) + Float.hashCode(this.quality)) * 31) + Boolean.hashCode(this.completed)) * 31;
        String str = this.averageLevel;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        Float f = this.nativeness;
        return hashCode2 + (f != null ? f.hashCode() : 0);
    }

    public String toString() {
        return "FreeSpeakingItemProgress(goalsPassed=" + this.goalsPassed + ", quality=" + this.quality + ", completed=" + this.completed + ", averageLevel=" + this.averageLevel + ", nativeness=" + this.nativeness + ")";
    }

    public FreeSpeakingItemProgress(int i, float f, boolean z, String str, Float f2) {
        this.goalsPassed = i;
        this.quality = f;
        this.completed = z;
        this.averageLevel = str;
        this.nativeness = f2;
    }

    public final int getGoalsPassed() {
        return this.goalsPassed;
    }

    public final float getQuality() {
        return this.quality;
    }

    public final boolean getCompleted() {
        return this.completed;
    }

    public final String getAverageLevel() {
        return this.averageLevel;
    }

    public final Float getNativeness() {
        return this.nativeness;
    }
}
