package com.lolaspeak.lolaspeak.networking.model.main;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.SerializedName;
import com.lolaspeak.lolaspeak.networking.model.languages.UsersLanguage;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: HealthCheckResponse.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\tHÆ\u0003J9\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00032\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\tHÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0018\u0010\b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001c"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/main/HealthCheckResponse;", "", "isLanguageSet", "", "languages", "", "Lcom/lolaspeak/lolaspeak/networking/model/languages/UsersLanguage;", "onboardingFinished", "subscriptionSource", "", "<init>", "(ZLjava/util/List;ZLjava/lang/String;)V", "()Z", "getLanguages", "()Ljava/util/List;", "getOnboardingFinished", "getSubscriptionSource", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class HealthCheckResponse {

    @SerializedName("is_language_set")
    private final boolean isLanguageSet;
    private final List<UsersLanguage> languages;

    @SerializedName("onboarding_finished")
    private final boolean onboardingFinished;

    @SerializedName("subscription_source")
    private final String subscriptionSource;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ HealthCheckResponse copy$default(HealthCheckResponse healthCheckResponse, boolean z, List list, boolean z2, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            z = healthCheckResponse.isLanguageSet;
        }
        if ((i & 2) != 0) {
            list = healthCheckResponse.languages;
        }
        if ((i & 4) != 0) {
            z2 = healthCheckResponse.onboardingFinished;
        }
        if ((i & 8) != 0) {
            str = healthCheckResponse.subscriptionSource;
        }
        return healthCheckResponse.copy(z, list, z2, str);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getIsLanguageSet() {
        return this.isLanguageSet;
    }

    public final List<UsersLanguage> component2() {
        return this.languages;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getOnboardingFinished() {
        return this.onboardingFinished;
    }

    /* renamed from: component4, reason: from getter */
    public final String getSubscriptionSource() {
        return this.subscriptionSource;
    }

    public final HealthCheckResponse copy(boolean isLanguageSet, List<UsersLanguage> languages, boolean onboardingFinished, String subscriptionSource) {
        Intrinsics.checkNotNullParameter(languages, "languages");
        return new HealthCheckResponse(isLanguageSet, languages, onboardingFinished, subscriptionSource);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HealthCheckResponse)) {
            return false;
        }
        HealthCheckResponse healthCheckResponse = (HealthCheckResponse) other;
        return this.isLanguageSet == healthCheckResponse.isLanguageSet && Intrinsics.areEqual(this.languages, healthCheckResponse.languages) && this.onboardingFinished == healthCheckResponse.onboardingFinished && Intrinsics.areEqual(this.subscriptionSource, healthCheckResponse.subscriptionSource);
    }

    public int hashCode() {
        int hashCode = ((((Boolean.hashCode(this.isLanguageSet) * 31) + this.languages.hashCode()) * 31) + Boolean.hashCode(this.onboardingFinished)) * 31;
        String str = this.subscriptionSource;
        return hashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "HealthCheckResponse(isLanguageSet=" + this.isLanguageSet + ", languages=" + this.languages + ", onboardingFinished=" + this.onboardingFinished + ", subscriptionSource=" + this.subscriptionSource + ")";
    }

    public HealthCheckResponse(boolean z, List<UsersLanguage> languages, boolean z2, String str) {
        Intrinsics.checkNotNullParameter(languages, "languages");
        this.isLanguageSet = z;
        this.languages = languages;
        this.onboardingFinished = z2;
        this.subscriptionSource = str;
    }

    public final boolean isLanguageSet() {
        return this.isLanguageSet;
    }

    public final List<UsersLanguage> getLanguages() {
        return this.languages;
    }

    public final boolean getOnboardingFinished() {
        return this.onboardingFinished;
    }

    public final String getSubscriptionSource() {
        return this.subscriptionSource;
    }
}
