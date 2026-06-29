package com.lolaspeak.lolaspeak.networking.model.speak.aicontent;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AiContentGenerateRequest.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J2\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0013J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0005HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/speak/aicontent/AiContentGenerateRequest;", "", "id", "", "topic", "", "phrase", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getTopic", "()Ljava/lang/String;", "getPhrase", "component1", "component2", "component3", "copy", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)Lcom/lolaspeak/lolaspeak/networking/model/speak/aicontent/AiContentGenerateRequest;", "equals", "", "other", "hashCode", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class AiContentGenerateRequest {
    private final Integer id;
    private final String phrase;
    private final String topic;

    public AiContentGenerateRequest() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ AiContentGenerateRequest copy$default(AiContentGenerateRequest aiContentGenerateRequest, Integer num, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            num = aiContentGenerateRequest.id;
        }
        if ((i & 2) != 0) {
            str = aiContentGenerateRequest.topic;
        }
        if ((i & 4) != 0) {
            str2 = aiContentGenerateRequest.phrase;
        }
        return aiContentGenerateRequest.copy(num, str, str2);
    }

    /* renamed from: component1, reason: from getter */
    public final Integer getId() {
        return this.id;
    }

    /* renamed from: component2, reason: from getter */
    public final String getTopic() {
        return this.topic;
    }

    /* renamed from: component3, reason: from getter */
    public final String getPhrase() {
        return this.phrase;
    }

    public final AiContentGenerateRequest copy(Integer id, String topic, String phrase) {
        return new AiContentGenerateRequest(id, topic, phrase);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AiContentGenerateRequest)) {
            return false;
        }
        AiContentGenerateRequest aiContentGenerateRequest = (AiContentGenerateRequest) other;
        return Intrinsics.areEqual(this.id, aiContentGenerateRequest.id) && Intrinsics.areEqual(this.topic, aiContentGenerateRequest.topic) && Intrinsics.areEqual(this.phrase, aiContentGenerateRequest.phrase);
    }

    public int hashCode() {
        Integer num = this.id;
        int hashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.topic;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.phrase;
        return hashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "AiContentGenerateRequest(id=" + this.id + ", topic=" + this.topic + ", phrase=" + this.phrase + ")";
    }

    public AiContentGenerateRequest(Integer num, String str, String str2) {
        this.id = num;
        this.topic = str;
        this.phrase = str2;
    }

    public /* synthetic */ AiContentGenerateRequest(Integer num, String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : num, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : str2);
    }

    public final Integer getId() {
        return this.id;
    }

    public final String getTopic() {
        return this.topic;
    }

    public final String getPhrase() {
        return this.phrase;
    }
}
