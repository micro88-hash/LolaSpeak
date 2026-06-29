package com.lolaspeak.lolaspeak.networking.model.languages;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;

/* compiled from: LanguageRequest.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/languages/LanguageRequest;", "", "language", "", "setOnboardingFinished", "", "<init>", "(IZ)V", "getLanguage", "()I", "getSetOnboardingFinished", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "toString", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class LanguageRequest {
    private final int language;

    @SerializedName("set_onboarding_finished")
    private final boolean setOnboardingFinished;

    public static /* synthetic */ LanguageRequest copy$default(LanguageRequest languageRequest, int i, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = languageRequest.language;
        }
        if ((i2 & 2) != 0) {
            z = languageRequest.setOnboardingFinished;
        }
        return languageRequest.copy(i, z);
    }

    /* renamed from: component1, reason: from getter */
    public final int getLanguage() {
        return this.language;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getSetOnboardingFinished() {
        return this.setOnboardingFinished;
    }

    public final LanguageRequest copy(int language, boolean setOnboardingFinished) {
        return new LanguageRequest(language, setOnboardingFinished);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LanguageRequest)) {
            return false;
        }
        LanguageRequest languageRequest = (LanguageRequest) other;
        return this.language == languageRequest.language && this.setOnboardingFinished == languageRequest.setOnboardingFinished;
    }

    public int hashCode() {
        return (Integer.hashCode(this.language) * 31) + Boolean.hashCode(this.setOnboardingFinished);
    }

    public String toString() {
        return "LanguageRequest(language=" + this.language + ", setOnboardingFinished=" + this.setOnboardingFinished + ")";
    }

    public LanguageRequest(int i, boolean z) {
        this.language = i;
        this.setOnboardingFinished = z;
    }

    public final int getLanguage() {
        return this.language;
    }

    public final boolean getSetOnboardingFinished() {
        return this.setOnboardingFinished;
    }
}
