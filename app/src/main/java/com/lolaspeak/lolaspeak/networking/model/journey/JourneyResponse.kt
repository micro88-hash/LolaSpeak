package com.lolaspeak.lolaspeak.networking.model.journey;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: JourneyResponse.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u001d\b\u0086\b\u0018\u00002\u00020\u0001BE\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\b\u0012\u0006\u0010\f\u001a\u00020\b\u0012\u0006\u0010\r\u001a\u00020\n¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001d\u001a\u00020\bHÆ\u0003J\t\u0010\u001e\u001a\u00020\nHÆ\u0003J\t\u0010\u001f\u001a\u00020\bHÆ\u0003J\t\u0010 \u001a\u00020\bHÆ\u0003J\t\u0010!\u001a\u00020\nHÆ\u0003JU\u0010\"\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\b2\b\b\u0002\u0010\f\u001a\u00020\b2\b\b\u0002\u0010\r\u001a\u00020\nHÆ\u0001J\u0013\u0010#\u001a\u00020\b2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020\nHÖ\u0001J\t\u0010&\u001a\u00020\u0006HÖ\u0001R\u001c\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0016\u0010\t\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0016\u0010\u000b\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\u0016\u0010\f\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0015R\u0016\u0010\r\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0017¨\u0006'"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/journey/JourneyResponse;", "", "journeySections", "", "Lcom/lolaspeak/lolaspeak/networking/model/journey/JourneySection;", "inboxStatus", "", "hasRecentActivity", "", "streaksCount", "", "streakActivated", "congratulationNeeded", "unitsPassedCount", "<init>", "(Ljava/util/List;Ljava/lang/String;ZIZZI)V", "getJourneySections", "()Ljava/util/List;", "getInboxStatus", "()Ljava/lang/String;", "getHasRecentActivity", "()Z", "getStreaksCount", "()I", "getStreakActivated", "getCongratulationNeeded", "getUnitsPassedCount", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class JourneyResponse {

    @SerializedName("congratulation_needed")
    private final boolean congratulationNeeded;

    @SerializedName("has_recent_activity")
    private final boolean hasRecentActivity;

    @SerializedName("inbox_status")
    private final String inboxStatus;

    @SerializedName("journey_sections")
    private final List<JourneySection> journeySections;

    @SerializedName("today_streak_activated")
    private final boolean streakActivated;

    @SerializedName("streaks_count")
    private final int streaksCount;

    @SerializedName("units_passed_count")
    private final int unitsPassedCount;

    public static /* synthetic */ JourneyResponse copy$default(JourneyResponse journeyResponse, List list, String str, boolean z, int i, boolean z2, boolean z3, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            list = journeyResponse.journeySections;
        }
        if ((i3 & 2) != 0) {
            str = journeyResponse.inboxStatus;
        }
        if ((i3 & 4) != 0) {
            z = journeyResponse.hasRecentActivity;
        }
        if ((i3 & 8) != 0) {
            i = journeyResponse.streaksCount;
        }
        if ((i3 & 16) != 0) {
            z2 = journeyResponse.streakActivated;
        }
        if ((i3 & 32) != 0) {
            z3 = journeyResponse.congratulationNeeded;
        }
        if ((i3 & 64) != 0) {
            i2 = journeyResponse.unitsPassedCount;
        }
        boolean z4 = z3;
        int i4 = i2;
        boolean z5 = z2;
        boolean z6 = z;
        return journeyResponse.copy(list, str, z6, i, z5, z4, i4);
    }

    public final List<JourneySection> component1() {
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

    public final JourneyResponse copy(List<JourneySection> journeySections, String inboxStatus, boolean hasRecentActivity, int streaksCount, boolean streakActivated, boolean congratulationNeeded, int unitsPassedCount) {
        Intrinsics.checkNotNullParameter(journeySections, "journeySections");
        Intrinsics.checkNotNullParameter(inboxStatus, "inboxStatus");
        return new JourneyResponse(journeySections, inboxStatus, hasRecentActivity, streaksCount, streakActivated, congratulationNeeded, unitsPassedCount);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof JourneyResponse)) {
            return false;
        }
        JourneyResponse journeyResponse = (JourneyResponse) other;
        return Intrinsics.areEqual(this.journeySections, journeyResponse.journeySections) && Intrinsics.areEqual(this.inboxStatus, journeyResponse.inboxStatus) && this.hasRecentActivity == journeyResponse.hasRecentActivity && this.streaksCount == journeyResponse.streaksCount && this.streakActivated == journeyResponse.streakActivated && this.congratulationNeeded == journeyResponse.congratulationNeeded && this.unitsPassedCount == journeyResponse.unitsPassedCount;
    }

    public int hashCode() {
        return (((((((((((this.journeySections.hashCode() * 31) + this.inboxStatus.hashCode()) * 31) + Boolean.hashCode(this.hasRecentActivity)) * 31) + Integer.hashCode(this.streaksCount)) * 31) + Boolean.hashCode(this.streakActivated)) * 31) + Boolean.hashCode(this.congratulationNeeded)) * 31) + Integer.hashCode(this.unitsPassedCount);
    }

    public String toString() {
        return "JourneyResponse(journeySections=" + this.journeySections + ", inboxStatus=" + this.inboxStatus + ", hasRecentActivity=" + this.hasRecentActivity + ", streaksCount=" + this.streaksCount + ", streakActivated=" + this.streakActivated + ", congratulationNeeded=" + this.congratulationNeeded + ", unitsPassedCount=" + this.unitsPassedCount + ")";
    }

    public JourneyResponse(List<JourneySection> journeySections, String inboxStatus, boolean z, int i, boolean z2, boolean z3, int i2) {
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

    public final List<JourneySection> getJourneySections() {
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
