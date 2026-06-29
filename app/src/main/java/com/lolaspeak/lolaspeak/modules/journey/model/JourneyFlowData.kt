package com.lolaspeak.lolaspeak.modules.journey.model;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyFlowVersionResponse;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: JourneyFlowData.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/journey/model/JourneyFlowData;", "", "useBothFlows", "", "currentFlow", "Lcom/lolaspeak/lolaspeak/modules/journey/model/JourneyFlowType;", "<init>", "(ZLcom/lolaspeak/lolaspeak/modules/journey/model/JourneyFlowType;)V", "getUseBothFlows", "()Z", "getCurrentFlow", "()Lcom/lolaspeak/lolaspeak/modules/journey/model/JourneyFlowType;", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class JourneyFlowData {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final JourneyFlowType currentFlow;
    private final boolean useBothFlows;

    public static /* synthetic */ JourneyFlowData copy$default(JourneyFlowData journeyFlowData, boolean z, JourneyFlowType journeyFlowType, int i, Object obj) {
        if ((i & 1) != 0) {
            z = journeyFlowData.useBothFlows;
        }
        if ((i & 2) != 0) {
            journeyFlowType = journeyFlowData.currentFlow;
        }
        return journeyFlowData.copy(z, journeyFlowType);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getUseBothFlows() {
        return this.useBothFlows;
    }

    /* renamed from: component2, reason: from getter */
    public final JourneyFlowType getCurrentFlow() {
        return this.currentFlow;
    }

    public final JourneyFlowData copy(boolean useBothFlows, JourneyFlowType currentFlow) {
        Intrinsics.checkNotNullParameter(currentFlow, "currentFlow");
        return new JourneyFlowData(useBothFlows, currentFlow);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof JourneyFlowData)) {
            return false;
        }
        JourneyFlowData journeyFlowData = (JourneyFlowData) other;
        return this.useBothFlows == journeyFlowData.useBothFlows && this.currentFlow == journeyFlowData.currentFlow;
    }

    public int hashCode() {
        return (Boolean.hashCode(this.useBothFlows) * 31) + this.currentFlow.hashCode();
    }

    public String toString() {
        return "JourneyFlowData(useBothFlows=" + this.useBothFlows + ", currentFlow=" + this.currentFlow + ")";
    }

    public JourneyFlowData(boolean z, JourneyFlowType currentFlow) {
        Intrinsics.checkNotNullParameter(currentFlow, "currentFlow");
        this.useBothFlows = z;
        this.currentFlow = currentFlow;
    }

    public final boolean getUseBothFlows() {
        return this.useBothFlows;
    }

    public final JourneyFlowType getCurrentFlow() {
        return this.currentFlow;
    }

    /* compiled from: JourneyFlowData.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/journey/model/JourneyFlowData$Companion;", "", "<init>", "()V", "parse", "Lcom/lolaspeak/lolaspeak/modules/journey/model/JourneyFlowData;", "model", "Lcom/lolaspeak/lolaspeak/networking/model/journey/JourneyFlowVersionResponse;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final JourneyFlowData parse(JourneyFlowVersionResponse model) {
            JourneyFlowType journeyFlowType;
            Intrinsics.checkNotNullParameter(model, "model");
            boolean useBothFlows = model.getUseBothFlows();
            String currentFlow = model.getCurrentFlow();
            if (Intrinsics.areEqual(currentFlow, "v2")) {
                journeyFlowType = JourneyFlowType.V2;
            } else {
                journeyFlowType = Intrinsics.areEqual(currentFlow, "v3") ? JourneyFlowType.V3 : JourneyFlowType.UNDEFINED;
            }
            return new JourneyFlowData(useBothFlows, journeyFlowType);
        }
    }
}
