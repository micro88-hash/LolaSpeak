package com.lolaspeak.lolaspeak.networking.model.chatpractice;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FreeSpeakingTranslateRequest.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/chatpractice/FreeSpeakingTranslateRequest;", "", "originText", "", "<init>", "(Ljava/lang/String;)V", "getOriginText", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class FreeSpeakingTranslateRequest {

    @SerializedName("origin_text")
    private final String originText;

    public static /* synthetic */ FreeSpeakingTranslateRequest copy$default(FreeSpeakingTranslateRequest freeSpeakingTranslateRequest, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = freeSpeakingTranslateRequest.originText;
        }
        return freeSpeakingTranslateRequest.copy(str);
    }

    /* renamed from: component1, reason: from getter */
    public final String getOriginText() {
        return this.originText;
    }

    public final FreeSpeakingTranslateRequest copy(String originText) {
        Intrinsics.checkNotNullParameter(originText, "originText");
        return new FreeSpeakingTranslateRequest(originText);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof FreeSpeakingTranslateRequest) && Intrinsics.areEqual(this.originText, ((FreeSpeakingTranslateRequest) other).originText);
    }

    public int hashCode() {
        return this.originText.hashCode();
    }

    public String toString() {
        return "FreeSpeakingTranslateRequest(originText=" + this.originText + ")";
    }

    public FreeSpeakingTranslateRequest(String originText) {
        Intrinsics.checkNotNullParameter(originText, "originText");
        this.originText = originText;
    }

    public final String getOriginText() {
        return this.originText;
    }
}
