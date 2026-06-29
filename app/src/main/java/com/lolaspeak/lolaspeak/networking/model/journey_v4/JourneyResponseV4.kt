package com.lolaspeak.lolaspeak.networking.model.journey_v4;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: JourneyResponseV4.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u001d\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\u0007\u0012\u0006\u0010\f\u001a\u00020\t¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001d\u001a\u00020\tHÆ\u0003J\t\u0010\u001e\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0007HÆ\u0003J\t\u0010 \u001a\u00020\tHÆ\u0003JO\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\tHÆ\u0001J\u0013\u0010\"\u001a\u00020\u00072\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020\tHÖ\u0001J\t\u0010%\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0016\u0010\b\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0016\u0010\n\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0016\u0010\u000b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014R\u0016\u0010\f\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0016¨\u0006&"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/journey_v4/JourneyResponseV4;", "", "journeySections", "Lcom/lolaspeak/lolaspeak/networking/model/journey_v4/JourneySectionsData;", "inboxStatus", "", "hasRecentActivity", "", "streaksCount", "", "streakActivated", "congratulationNeeded", "unitsPassedCount", "<init>", "(Lcom/lolaspeak/lolaspeak/networking/model/journey_v4/JourneySectionsData;Ljava/lang/String;ZIZZI)V", "getJourneySections", "()Lcom/lolaspeak/lolaspeak/networking/model/journey_v4/JourneySectionsData;", "getInboxStatus", "()Ljava/lang/String;", "getHasRecentActivity", "()Z", "getStreaksCount", "()I", "getStreakActivated", "getCongratulationNeeded", "getUnitsPassedCount", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class JourneyResponseV4 {

    @SerializedName("congratulation_needed")
    private final boolean congratulationNeeded;

    @SerializedName("has_recent_activity")
    private final boolean hasRecentActivity;

    @SerializedName("inbox_status")
    private final String inboxStatus;

    @SerializedName("journey_sections")
    private final JourneySectionsData journeySections;

    @SerializedName("today_streak_activated")
    private final boolean streakActivated;

    @SerializedName("streaks_count")
    private final int streaksCount;

    @SerializedName("units_passed_count")
    private final int unitsPassedCount;

    public static /* synthetic */ JourneyResponseV4 copy$default(JourneyResponseV4 journeyResponseV4, JourneySectionsData journeySectionsData, String str, boolean z, int i, boolean z2, boolean z3, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            journeySectionsData = journeyResponseV4.journeySections;
        }
        if ((i3 & 2) != 0) {
            str = journeyResponseV4.inboxStatus;
        }
        if ((i3 & 4) != 0) {
            z = journeyResponseV4.hasRecentActivity;
        }
        if ((i3 & 8) != 0) {
            i = journeyResponseV4.streaksCount;
        }
        if ((i3 & 16) != 0) {
            z2 = journeyResponseV4.streakActivated;
        }
        if ((i3 & 32) != 0) {
            z3 = journeyResponseV4.congratulationNeeded;
        }
        if ((i3 & 64) != 0) {
            i2 = journeyResponseV4.unitsPassedCount;
        }
        boolean z4 = z3;
        int i4 = i2;
        boolean z5 = z2;
        boolean z6 = z;
        return journeyResponseV4.copy(journeySectionsData, str, z6, i, z5, z4, i4);
    }

    /* renamed from: component1, reason: from getter */
    public final JourneySectionsData getJourneySections() {
        return this.journeySections;
    }

    /* renamed from: component2, reason: from getter */
    public final String getInboxStatus() {
        return this.inboxStatus;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getHasRecentActivity() {
        return this.hasRecentActivity;
    }

    /* renamed from: component4, reason: from getter */
    public final int getStreaksCount() {
        return this.streaksCount;
    }

    /* renamed from: component5, reason: from getter */
    public final boolean getStreakActivated() {
        return this.streakActivated;
    }

    /* renamed from: component6, reason: from getter */
    public final boolean getCongratulationNeeded() {
        return this.congratulationNeeded;
    }

    /* renamed from: component7, reason: from getter */
    public final int getUnitsPassedCount() {
        return this.unitsPassedCount;
    }

    public final JourneyResponseV4 copy(JourneySectionsData journeySections, String inboxStatus, boolean hasRecentActivity, int streaksCount, boolean streakActivated, boolean congratulationNeeded, int unitsPassedCount) {
        Intrinsics.checkNotNullParameter(journeySections, "journeySections");
        Intrinsics.checkNotNullParameter(inboxStatus, "inboxStatus");
        return new JourneyResponseV4(journeySections, inboxStatus, hasRecentActivity, streaksCount, streakActivated, congratulationNeeded, unitsPassedCount);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof JourneyResponseV4)) {
            return false;
        }
        JourneyResponseV4 journeyResponseV4 = (JourneyResponseV4) other;
        return Intrinsics.areEqual(this.journeySections, journeyResponseV4.journeySections) && Intrinsics.areEqual(this.inboxStatus, journeyResponseV4.inboxStatus) && this.hasRecentActivity == journeyResponseV4.hasRecentActivity && this.streaksCount == journeyResponseV4.streaksCount && this.streakActivated == journeyResponseV4.streakActivated && this.congratulationNeeded == journeyResponseV4.congratulationNeeded && this.unitsPassedCount == journeyResponseV4.unitsPassedCount;
    }

    public int hashCode() {
        return (((((((((((this.journeySections.hashCode() * 31) + this.inboxStatus.hashCode()) * 31) + Boolean.hashCode(this.hasRecentActivity)) * 31) + Integer.hashCode(this.streaksCount)) * 31) + Boolean.hashCode(this.streakActivated)) * 31) + Boolean.hashCode(this.congratulationNeeded)) * 31) + Integer.hashCode(this.unitsPassedCount);
    }

    public String toString() {
        return "JourneyResponseV4(journeySections=" + this.journeySections + ", inboxStatus=" + this.inboxStatus + ", hasRecentActivity=" + this.hasRecentActivity + ", streaksCount=" + this.streaksCount + ", streakActivated=" + this.streakActivated + ", congratulationNeeded=" + this.congratulationNeeded + ", unitsPassedCount=" + this.unitsPassedCount + ")";
    }

    public JourneyResponseV4(JourneySectionsData journeySections, String inboxStatus, boolean z, int i, boolean z2, boolean z3, int i2) {
        Intrinsics.checkNotNullParameter(journeySections, "journeySections");
        Intrinsics.checkNotNullParameter(inboxStatus, "inboxStatus");
        this.journeySections = journeySections;
        this.inboxStatus = inboxStatus;
        this.hasRecentActivity = z;
        this.streaksCount = i;
        this.streakActivated = z2;
        this.congratulationNeeded = z3;
        this.unitsPassedCount = i2;
    }

    public final JourneySectionsData getJourneySections() {
        return this.journeySections;
    }

    public final String getInboxStatus() {
        return this.inboxStatus;
    }

    public final boolean getHasRecentActivity() {
        return this.hasRecentActivity;
    }

    public final int getStreaksCount() {
        return this.streaksCount;
    }

    public final boolean getStreakActivated() {
        return this.streakActivated;
    }

    public final boolean getCongratulationNeeded() {
        return this.congratulationNeeded;
    }

    public final int getUnitsPassedCount() {
        return this.unitsPassedCount;
    }
}
