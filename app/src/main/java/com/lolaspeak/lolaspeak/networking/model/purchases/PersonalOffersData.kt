package com.lolaspeak.lolaspeak.networking.model.purchases;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PersonalOffersData.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003J<\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0017J\u0013\u0010\u0018\u001a\u00020\u00032\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0018\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\r¨\u0006\u001d"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/purchases/PersonalOffersData;", "", "isSubscribed", "", "state", "", "expirationAt", "", "subscriptionSource", "<init>", "(ZLjava/lang/String;Ljava/lang/Long;Ljava/lang/String;)V", "()Z", "getState", "()Ljava/lang/String;", "getExpirationAt", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getSubscriptionSource", "component1", "component2", "component3", "component4", "copy", "(ZLjava/lang/String;Ljava/lang/Long;Ljava/lang/String;)Lcom/lolaspeak/lolaspeak/networking/model/purchases/PersonalOffersData;", "equals", "other", "hashCode", "", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class PersonalOffersData {

    @SerializedName("expiration_at")
    private final Long expirationAt;

    @SerializedName("is_subscribed")
    private final boolean isSubscribed;
    private final String state;

    @SerializedName("subscription_source")
    private final String subscriptionSource;

    public static /* synthetic */ PersonalOffersData copy$default(PersonalOffersData personalOffersData, boolean z, String str, Long l, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            z = personalOffersData.isSubscribed;
        }
        if ((i & 2) != 0) {
            str = personalOffersData.state;
        }
        if ((i & 4) != 0) {
            l = personalOffersData.expirationAt;
        }
        if ((i & 8) != 0) {
            str2 = personalOffersData.subscriptionSource;
        }
        return personalOffersData.copy(z, str, l, str2);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getIsSubscribed() {
        return this.isSubscribed;
    }

    /* renamed from: component2, reason: from getter */
    public final String getState() {
        return this.state;
    }

    /* renamed from: component3, reason: from getter */
    public final Long getExpirationAt() {
        return this.expirationAt;
    }

    /* renamed from: component4, reason: from getter */
    public final String getSubscriptionSource() {
        return this.subscriptionSource;
    }

    public final PersonalOffersData copy(boolean isSubscribed, String state, Long expirationAt, String subscriptionSource) {
        return new PersonalOffersData(isSubscribed, state, expirationAt, subscriptionSource);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PersonalOffersData)) {
            return false;
        }
        PersonalOffersData personalOffersData = (PersonalOffersData) other;
        return this.isSubscribed == personalOffersData.isSubscribed && Intrinsics.areEqual(this.state, personalOffersData.state) && Intrinsics.areEqual(this.expirationAt, personalOffersData.expirationAt) && Intrinsics.areEqual(this.subscriptionSource, personalOffersData.subscriptionSource);
    }

    public int hashCode() {
        int hashCode = Boolean.hashCode(this.isSubscribed) * 31;
        String str = this.state;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        Long l = this.expirationAt;
        int hashCode3 = (hashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        String str2 = this.subscriptionSource;
        return hashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "PersonalOffersData(isSubscribed=" + this.isSubscribed + ", state=" + this.state + ", expirationAt=" + this.expirationAt + ", subscriptionSource=" + this.subscriptionSource + ")";
    }

    public PersonalOffersData(boolean z, String str, Long l, String str2) {
        this.isSubscribed = z;
        this.state = str;
        this.expirationAt = l;
        this.subscriptionSource = str2;
    }

    public final boolean isSubscribed() {
        return this.isSubscribed;
    }

    public final String getState() {
        return this.state;
    }

    public final Long getExpirationAt() {
        return this.expirationAt;
    }

    public final String getSubscriptionSource() {
        return this.subscriptionSource;
    }
}
