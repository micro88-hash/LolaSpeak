package com.lolaspeak.lolaspeak.services.analytics.internal_v2.model;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OnboardingFinishedProperties.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b \b\u0086\b\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u0006¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0010\u0010!\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0016J\t\u0010\"\u001a\u00020\u0006HÆ\u0003J\t\u0010#\u001a\u00020\bHÆ\u0003J\t\u0010$\u001a\u00020\fHÆ\u0003J\t\u0010%\u001a\u00020\u0006HÆ\u0003Jb\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u0006HÆ\u0001¢\u0006\u0002\u0010'J\u0013\u0010(\u001a\u00020\f2\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010*\u001a\u00020\bHÖ\u0001J\t\u0010+\u001a\u00020\u0006HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0015\u0010\u0016R\u0016\u0010\t\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014R\u0016\u0010\n\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0016\u0010\u000b\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\r\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0014¨\u0006,"}, d2 = {"Lcom/lolaspeak/lolaspeak/services/analytics/internal_v2/model/OnboardingFinishedProperties;", "", "totalTimeSeconds", "", "engagementRate", "age", "", "how", "", "userLevel", "preferredPracticeTimeMinutes", "notificationEnabled", "", "language", "<init>", "(FFLjava/lang/String;Ljava/lang/Integer;Ljava/lang/String;IZLjava/lang/String;)V", "getTotalTimeSeconds", "()F", "getEngagementRate", "getAge", "()Ljava/lang/String;", "getHow", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getUserLevel", "getPreferredPracticeTimeMinutes", "()I", "getNotificationEnabled", "()Z", "getLanguage", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(FFLjava/lang/String;Ljava/lang/Integer;Ljava/lang/String;IZLjava/lang/String;)Lcom/lolaspeak/lolaspeak/services/analytics/internal_v2/model/OnboardingFinishedProperties;", "equals", "other", "hashCode", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class OnboardingFinishedProperties {
    private final String age;

    @SerializedName("engagement_rate")
    private final float engagementRate;
    private final Integer how;
    private final String language;

    @SerializedName("notification_enabled")
    private final boolean notificationEnabled;

    @SerializedName("preferred_practice_time_minutes")
    private final int preferredPracticeTimeMinutes;

    @SerializedName("total_time_seconds")
    private final float totalTimeSeconds;

    @SerializedName("user_level")
    private final String userLevel;

    public static /* synthetic */ OnboardingFinishedProperties copy$default(OnboardingFinishedProperties onboardingFinishedProperties, float f, float f2, String str, Integer num, String str2, int i, boolean z, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            f = onboardingFinishedProperties.totalTimeSeconds;
        }
        if ((i2 & 2) != 0) {
            f2 = onboardingFinishedProperties.engagementRate;
        }
        if ((i2 & 4) != 0) {
            str = onboardingFinishedProperties.age;
        }
        if ((i2 & 8) != 0) {
            num = onboardingFinishedProperties.how;
        }
        if ((i2 & 16) != 0) {
            str2 = onboardingFinishedProperties.userLevel;
        }
        if ((i2 & 32) != 0) {
            i = onboardingFinishedProperties.preferredPracticeTimeMinutes;
        }
        if ((i2 & 64) != 0) {
            z = onboardingFinishedProperties.notificationEnabled;
        }
        if ((i2 & 128) != 0) {
            str3 = onboardingFinishedProperties.language;
        }
        boolean z2 = z;
        String str4 = str3;
        String str5 = str2;
        int i3 = i;
        return onboardingFinishedProperties.copy(f, f2, str, num, str5, i3, z2, str4);
    }

    /* renamed from: component1, reason: from getter */
    public final float getTotalTimeSeconds() {
        return this.totalTimeSeconds;
    }

    /* renamed from: component2, reason: from getter */
    public final float getEngagementRate() {
        return this.engagementRate;
    }

    /* renamed from: component3, reason: from getter */
    public final String getAge() {
        return this.age;
    }

    /* renamed from: component4, reason: from getter */
    public final Integer getHow() {
        return this.how;
    }

    /* renamed from: component5, reason: from getter */
    public final String getUserLevel() {
        return this.userLevel;
    }

    /* renamed from: component6, reason: from getter */
    public final int getPreferredPracticeTimeMinutes() {
        return this.preferredPracticeTimeMinutes;
    }

    /* renamed from: component7, reason: from getter */
    public final boolean getNotificationEnabled() {
        return this.notificationEnabled;
    }

    /* renamed from: component8, reason: from getter */
    public final String getLanguage() {
        return this.language;
    }

    public final OnboardingFinishedProperties copy(float totalTimeSeconds, float engagementRate, String age, Integer how, String userLevel, int preferredPracticeTimeMinutes, boolean notificationEnabled, String language) {
        Intrinsics.checkNotNullParameter(userLevel, "userLevel");
        Intrinsics.checkNotNullParameter(language, "language");
        return new OnboardingFinishedProperties(totalTimeSeconds, engagementRate, age, how, userLevel, preferredPracticeTimeMinutes, notificationEnabled, language);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OnboardingFinishedProperties)) {
            return false;
        }
        OnboardingFinishedProperties onboardingFinishedProperties = (OnboardingFinishedProperties) other;
        return Float.compare(this.totalTimeSeconds, onboardingFinishedProperties.totalTimeSeconds) == 0 && Float.compare(this.engagementRate, onboardingFinishedProperties.engagementRate) == 0 && Intrinsics.areEqual(this.age, onboardingFinishedProperties.age) && Intrinsics.areEqual(this.how, onboardingFinishedProperties.how) && Intrinsics.areEqual(this.userLevel, onboardingFinishedProperties.userLevel) && this.preferredPracticeTimeMinutes == onboardingFinishedProperties.preferredPracticeTimeMinutes && this.notificationEnabled == onboardingFinishedProperties.notificationEnabled && Intrinsics.areEqual(this.language, onboardingFinishedProperties.language);
    }

    public int hashCode() {
        int hashCode = ((Float.hashCode(this.totalTimeSeconds) * 31) + Float.hashCode(this.engagementRate)) * 31;
        String str = this.age;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.how;
        return ((((((((hashCode2 + (num != null ? num.hashCode() : 0)) * 31) + this.userLevel.hashCode()) * 31) + Integer.hashCode(this.preferredPracticeTimeMinutes)) * 31) + Boolean.hashCode(this.notificationEnabled)) * 31) + this.language.hashCode();
    }

    public String toString() {
        return "OnboardingFinishedProperties(totalTimeSeconds=" + this.totalTimeSeconds + ", engagementRate=" + this.engagementRate + ", age=" + this.age + ", how=" + this.how + ", userLevel=" + this.userLevel + ", preferredPracticeTimeMinutes=" + this.preferredPracticeTimeMinutes + ", notificationEnabled=" + this.notificationEnabled + ", language=" + this.language + ")";
    }

    public OnboardingFinishedProperties(float f, float f2, String str, Integer num, String userLevel, int i, boolean z, String language) {
        Intrinsics.checkNotNullParameter(userLevel, "userLevel");
        Intrinsics.checkNotNullParameter(language, "language");
        this.totalTimeSeconds = f;
        this.engagementRate = f2;
        this.age = str;
        this.how = num;
        this.userLevel = userLevel;
        this.preferredPracticeTimeMinutes = i;
        this.notificationEnabled = z;
        this.language = language;
    }

    public final float getTotalTimeSeconds() {
        return this.totalTimeSeconds;
    }

    public final float getEngagementRate() {
        return this.engagementRate;
    }

    public final String getAge() {
        return this.age;
    }

    public final Integer getHow() {
        return this.how;
    }

    public final String getUserLevel() {
        return this.userLevel;
    }

    public final int getPreferredPracticeTimeMinutes() {
        return this.preferredPracticeTimeMinutes;
    }

    public final boolean getNotificationEnabled() {
        return this.notificationEnabled;
    }

    public final String getLanguage() {
        return this.language;
    }
}
