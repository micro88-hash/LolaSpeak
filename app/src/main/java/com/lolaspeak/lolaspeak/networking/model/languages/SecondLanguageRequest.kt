package com.lolaspeak.lolaspeak.networking.model.languages;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;

/* compiled from: SecondLanguageRequest.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u0003HÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/languages/SecondLanguageRequest;", "", "secondLanguage", "", "<init>", "(I)V", "getSecondLanguage", "()I", "component1", "copy", "equals", "", "other", "hashCode", "toString", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class SecondLanguageRequest {

    @SerializedName("second_language")
    private final int secondLanguage;

    public static /* synthetic */ SecondLanguageRequest copy$default(SecondLanguageRequest secondLanguageRequest, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = secondLanguageRequest.secondLanguage;
        }
        return secondLanguageRequest.copy(i);
    }

    /* renamed from: component1, reason: from getter */
    public final int getSecondLanguage() {
        return this.secondLanguage;
    }

    public final SecondLanguageRequest copy(int secondLanguage) {
        return new SecondLanguageRequest(secondLanguage);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof SecondLanguageRequest) && this.secondLanguage == ((SecondLanguageRequest) other).secondLanguage;
    }

    public int hashCode() {
        return Integer.hashCode(this.secondLanguage);
    }

    public String toString() {
        return "SecondLanguageRequest(secondLanguage=" + this.secondLanguage + ")";
    }

    public SecondLanguageRequest(int i) {
        this.secondLanguage = i;
    }

    public final int getSecondLanguage() {
        return this.secondLanguage;
    }
}
