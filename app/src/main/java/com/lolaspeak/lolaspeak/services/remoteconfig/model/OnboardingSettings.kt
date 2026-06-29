package com.lolaspeak.lolaspeak.services.remoteconfig.model;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OnboardingSettings.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\tHÆ\u0003JE\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\tHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006 "}, d2 = {"Lcom/lolaspeak/lolaspeak/services/remoteconfig/model/OnboardingSettings;", "", "onboardingEpisodeID", "", "reviewEpisodeID", "permissionsWizardID", "prepareReviewWizardID", "startPracticeWizardID", "timeToSeek", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "getOnboardingEpisodeID", "()Ljava/lang/String;", "getReviewEpisodeID", "getPermissionsWizardID", "getPrepareReviewWizardID", "getStartPracticeWizardID", "getTimeToSeek", "()I", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class OnboardingSettings {
    private final String onboardingEpisodeID;
    private final String permissionsWizardID;
    private final String prepareReviewWizardID;
    private final String reviewEpisodeID;
    private final String startPracticeWizardID;
    private final int timeToSeek;

    public OnboardingSettings() {
        this(null, null, null, null, null, 0, 63, null);
    }

    public static /* synthetic */ OnboardingSettings copy$default(OnboardingSettings onboardingSettings, String str, String str2, String str3, String str4, String str5, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = onboardingSettings.onboardingEpisodeID;
        }
        if ((i2 & 2) != 0) {
            str2 = onboardingSettings.reviewEpisodeID;
        }
        if ((i2 & 4) != 0) {
            str3 = onboardingSettings.permissionsWizardID;
        }
        if ((i2 & 8) != 0) {
            str4 = onboardingSettings.prepareReviewWizardID;
        }
        if ((i2 & 16) != 0) {
            str5 = onboardingSettings.startPracticeWizardID;
        }
        if ((i2 & 32) != 0) {
            i = onboardingSettings.timeToSeek;
        }
        String str6 = str5;
        int i3 = i;
        return onboardingSettings.copy(str, str2, str3, str4, str6, i3);
    }

    /* renamed from: component1, reason: from getter */
    public final String getOnboardingEpisodeID() {
        return this.onboardingEpisodeID;
    }

    /* renamed from: component2, reason: from getter */
    public final String getReviewEpisodeID() {
        return this.reviewEpisodeID;
    }

    /* renamed from: component3, reason: from getter */
    public final String getPermissionsWizardID() {
        return this.permissionsWizardID;
    }

    /* renamed from: component4, reason: from getter */
    public final String getPrepareReviewWizardID() {
        return this.prepareReviewWizardID;
    }

    /* renamed from: component5, reason: from getter */
    public final String getStartPracticeWizardID() {
        return this.startPracticeWizardID;
    }

    /* renamed from: component6, reason: from getter */
    public final int getTimeToSeek() {
        return this.timeToSeek;
    }

    public final OnboardingSettings copy(String onboardingEpisodeID, String reviewEpisodeID, String permissionsWizardID, String prepareReviewWizardID, String startPracticeWizardID, int timeToSeek) {
        Intrinsics.checkNotNullParameter(onboardingEpisodeID, "onboardingEpisodeID");
        Intrinsics.checkNotNullParameter(reviewEpisodeID, "reviewEpisodeID");
        Intrinsics.checkNotNullParameter(permissionsWizardID, "permissionsWizardID");
        Intrinsics.checkNotNullParameter(prepareReviewWizardID, "prepareReviewWizardID");
        Intrinsics.checkNotNullParameter(startPracticeWizardID, "startPracticeWizardID");
        return new OnboardingSettings(onboardingEpisodeID, reviewEpisodeID, permissionsWizardID, prepareReviewWizardID, startPracticeWizardID, timeToSeek);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OnboardingSettings)) {
            return false;
        }
        OnboardingSettings onboardingSettings = (OnboardingSettings) other;
        return Intrinsics.areEqual(this.onboardingEpisodeID, onboardingSettings.onboardingEpisodeID) && Intrinsics.areEqual(this.reviewEpisodeID, onboardingSettings.reviewEpisodeID) && Intrinsics.areEqual(this.permissionsWizardID, onboardingSettings.permissionsWizardID) && Intrinsics.areEqual(this.prepareReviewWizardID, onboardingSettings.prepareReviewWizardID) && Intrinsics.areEqual(this.startPracticeWizardID, onboardingSettings.startPracticeWizardID) && this.timeToSeek == onboardingSettings.timeToSeek;
    }

    public int hashCode() {
        return (((((((((this.onboardingEpisodeID.hashCode() * 31) + this.reviewEpisodeID.hashCode()) * 31) + this.permissionsWizardID.hashCode()) * 31) + this.prepareReviewWizardID.hashCode()) * 31) + this.startPracticeWizardID.hashCode()) * 31) + Integer.hashCode(this.timeToSeek);
    }

    public String toString() {
        return "OnboardingSettings(onboardingEpisodeID=" + this.onboardingEpisodeID + ", reviewEpisodeID=" + this.reviewEpisodeID + ", permissionsWizardID=" + this.permissionsWizardID + ", prepareReviewWizardID=" + this.prepareReviewWizardID + ", startPracticeWizardID=" + this.startPracticeWizardID + ", timeToSeek=" + this.timeToSeek + ")";
    }

    public OnboardingSettings(String onboardingEpisodeID, String reviewEpisodeID, String permissionsWizardID, String prepareReviewWizardID, String startPracticeWizardID, int i) {
        Intrinsics.checkNotNullParameter(onboardingEpisodeID, "onboardingEpisodeID");
        Intrinsics.checkNotNullParameter(reviewEpisodeID, "reviewEpisodeID");
        Intrinsics.checkNotNullParameter(permissionsWizardID, "permissionsWizardID");
        Intrinsics.checkNotNullParameter(prepareReviewWizardID, "prepareReviewWizardID");
        Intrinsics.checkNotNullParameter(startPracticeWizardID, "startPracticeWizardID");
        this.onboardingEpisodeID = onboardingEpisodeID;
        this.reviewEpisodeID = reviewEpisodeID;
        this.permissionsWizardID = permissionsWizardID;
        this.prepareReviewWizardID = prepareReviewWizardID;
        this.startPracticeWizardID = startPracticeWizardID;
        this.timeToSeek = i;
    }

    public /* synthetic */ OnboardingSettings(String str, String str2, String str3, String str4, String str5, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? "" : str4, (i2 & 16) != 0 ? "" : str5, (i2 & 32) != 0 ? 0 : i);
    }

    public final String getOnboardingEpisodeID() {
        return this.onboardingEpisodeID;
    }

    public final String getReviewEpisodeID() {
        return this.reviewEpisodeID;
    }

    public final String getPermissionsWizardID() {
        return this.permissionsWizardID;
    }

    public final String getPrepareReviewWizardID() {
        return this.prepareReviewWizardID;
    }

    public final String getStartPracticeWizardID() {
        return this.startPracticeWizardID;
    }

    public final int getTimeToSeek() {
        return this.timeToSeek;
    }
}
