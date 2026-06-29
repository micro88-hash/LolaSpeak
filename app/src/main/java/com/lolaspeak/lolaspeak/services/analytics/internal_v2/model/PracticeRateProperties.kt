package com.lolaspeak.lolaspeak.services.analytics.internal_v2.model;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PracticeRateProperties.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\bHÆ\u0003J<\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010\u0018J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001d\u001a\u00020\bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\u0010\u0010\u000eR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001e"}, d2 = {"Lcom/lolaspeak/lolaspeak/services/analytics/internal_v2/model/PracticeRateProperties;", "", "source", "Lcom/lolaspeak/lolaspeak/services/analytics/internal_v2/model/PracticeRateSource;", "rate", "", "journeyItemId", "journeyPracticeType", "", "<init>", "(Lcom/lolaspeak/lolaspeak/services/analytics/internal_v2/model/PracticeRateSource;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;)V", "getSource", "()Lcom/lolaspeak/lolaspeak/services/analytics/internal_v2/model/PracticeRateSource;", "getRate", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getJourneyItemId", "getJourneyPracticeType", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "copy", "(Lcom/lolaspeak/lolaspeak/services/analytics/internal_v2/model/PracticeRateSource;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;)Lcom/lolaspeak/lolaspeak/services/analytics/internal_v2/model/PracticeRateProperties;", "equals", "", "other", "hashCode", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class PracticeRateProperties {

    @SerializedName("journey_item_id")
    private final Integer journeyItemId;

    @SerializedName("journey_practice_type")
    private final String journeyPracticeType;
    private final Integer rate;
    private final PracticeRateSource source;

    public static /* synthetic */ PracticeRateProperties copy$default(PracticeRateProperties practiceRateProperties, PracticeRateSource practiceRateSource, Integer num, Integer num2, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            practiceRateSource = practiceRateProperties.source;
        }
        if ((i & 2) != 0) {
            num = practiceRateProperties.rate;
        }
        if ((i & 4) != 0) {
            num2 = practiceRateProperties.journeyItemId;
        }
        if ((i & 8) != 0) {
            str = practiceRateProperties.journeyPracticeType;
        }
        return practiceRateProperties.copy(practiceRateSource, num, num2, str);
    }

    /* renamed from: component1, reason: from getter */
    public final PracticeRateSource getSource() {
        return this.source;
    }

    /* renamed from: component2, reason: from getter */
    public final Integer getRate() {
        return this.rate;
    }

    /* renamed from: component3, reason: from getter */
    public final Integer getJourneyItemId() {
        return this.journeyItemId;
    }

    /* renamed from: component4, reason: from getter */
    public final String getJourneyPracticeType() {
        return this.journeyPracticeType;
    }

    public final PracticeRateProperties copy(PracticeRateSource source, Integer rate, Integer journeyItemId, String journeyPracticeType) {
        Intrinsics.checkNotNullParameter(source, "source");
        return new PracticeRateProperties(source, rate, journeyItemId, journeyPracticeType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PracticeRateProperties)) {
            return false;
        }
        PracticeRateProperties practiceRateProperties = (PracticeRateProperties) other;
        return this.source == practiceRateProperties.source && Intrinsics.areEqual(this.rate, practiceRateProperties.rate) && Intrinsics.areEqual(this.journeyItemId, practiceRateProperties.journeyItemId) && Intrinsics.areEqual(this.journeyPracticeType, practiceRateProperties.journeyPracticeType);
    }

    public int hashCode() {
        int hashCode = this.source.hashCode() * 31;
        Integer num = this.rate;
        int hashCode2 = (hashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.journeyItemId;
        int hashCode3 = (hashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.journeyPracticeType;
        return hashCode3 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "PracticeRateProperties(source=" + this.source + ", rate=" + this.rate + ", journeyItemId=" + this.journeyItemId + ", journeyPracticeType=" + this.journeyPracticeType + ")";
    }

    public PracticeRateProperties(PracticeRateSource source, Integer num, Integer num2, String str) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.source = source;
        this.rate = num;
        this.journeyItemId = num2;
        this.journeyPracticeType = str;
    }

    public final PracticeRateSource getSource() {
        return this.source;
    }

    public final Integer getRate() {
        return this.rate;
    }

    public final Integer getJourneyItemId() {
        return this.journeyItemId;
    }

    public final String getJourneyPracticeType() {
        return this.journeyPracticeType;
    }
}
