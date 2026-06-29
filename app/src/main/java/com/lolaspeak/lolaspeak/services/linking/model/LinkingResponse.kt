package com.lolaspeak.lolaspeak.services.linking.model;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.firebase.messaging.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LinkingResponse.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/lolaspeak/lolaspeak/services/linking/model/LinkingResponse;", "", "label", "", "result", "", "<init>", "(Ljava/lang/String;Z)V", "getLabel", "()Ljava/lang/String;", "getResult", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class LinkingResponse {
    private final String label;
    private final boolean result;

    public static /* synthetic */ LinkingResponse copy$default(LinkingResponse linkingResponse, String str, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = linkingResponse.label;
        }
        if ((i & 2) != 0) {
            z = linkingResponse.result;
        }
        return linkingResponse.copy(str, z);
    }

    /* renamed from: component1, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getResult() {
        return this.result;
    }

    public final LinkingResponse copy(String label, boolean result) {
        Intrinsics.checkNotNullParameter(label, "label");
        return new LinkingResponse(label, result);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LinkingResponse)) {
            return false;
        }
        LinkingResponse linkingResponse = (LinkingResponse) other;
        return Intrinsics.areEqual(this.label, linkingResponse.label) && this.result == linkingResponse.result;
    }

    public int hashCode() {
        return (this.label.hashCode() * 31) + Boolean.hashCode(this.result);
    }

    public String toString() {
        return "LinkingResponse(label=" + this.label + ", result=" + this.result + ")";
    }

    public LinkingResponse(String label, boolean z) {
        Intrinsics.checkNotNullParameter(label, "label");
        this.label = label;
        this.result = z;
    }

    public final String getLabel() {
        return this.label;
    }

    public final boolean getResult() {
        return this.result;
    }
}
