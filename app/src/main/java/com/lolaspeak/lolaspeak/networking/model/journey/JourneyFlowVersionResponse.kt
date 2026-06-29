package com.lolaspeak.lolaspeak.networking.model.journey;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: JourneyFlowVersionResponse.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/journey/JourneyFlowVersionResponse;", "", "useBothFlows", "", "currentFlow", "", "<init>", "(ZLjava/lang/String;)V", "getUseBothFlows", "()Z", "getCurrentFlow", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class JourneyFlowVersionResponse {

    @SerializedName("current_flow")
    private final String currentFlow;

    @SerializedName("use_both_flow")
    private final boolean useBothFlows;

    public static /* synthetic */ JourneyFlowVersionResponse copy$default(JourneyFlowVersionResponse journeyFlowVersionResponse, boolean z, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            z = journeyFlowVersionResponse.useBothFlows;
        }
        if ((i & 2) != 0) {
            str = journeyFlowVersionResponse.currentFlow;
        }
        return journeyFlowVersionResponse.copy(z, str);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getUseBothFlows() {
        return this.useBothFlows;
    }

    /* renamed from: component2, reason: from getter */
    public final String getCurrentFlow() {
        return this.currentFlow;
    }

    public final JourneyFlowVersionResponse copy(boolean useBothFlows, String currentFlow) {
        return new JourneyFlowVersionResponse(useBothFlows, currentFlow);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof JourneyFlowVersionResponse)) {
            return false;
        }
        JourneyFlowVersionResponse journeyFlowVersionResponse = (JourneyFlowVersionResponse) other;
        return this.useBothFlows == journeyFlowVersionResponse.useBothFlows && Intrinsics.areEqual(this.currentFlow, journeyFlowVersionResponse.currentFlow);
    }

    public int hashCode() {
        int hashCode = Boolean.hashCode(this.useBothFlows) * 31;
        String str = this.currentFlow;
        return hashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "JourneyFlowVersionResponse(useBothFlows=" + this.useBothFlows + ", currentFlow=" + this.currentFlow + ")";
    }

    public JourneyFlowVersionResponse(boolean z, String str) {
        this.useBothFlows = z;
        this.currentFlow = str;
    }

    public final boolean getUseBothFlows() {
        return this.useBothFlows;
    }

    public final String getCurrentFlow() {
        return this.currentFlow;
    }
}
