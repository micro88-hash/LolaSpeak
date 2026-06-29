package com.lolaspeak.lolaspeak.networking.model.firstlaunch;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PracticeGoalRequest.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/firstlaunch/PracticeGoalRequest;", "", "practiceGoal", "", "<init>", "(Ljava/lang/String;)V", "getPracticeGoal", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class PracticeGoalRequest {

    @SerializedName("practice_goal")
    private final String practiceGoal;

    public static /* synthetic */ PracticeGoalRequest copy$default(PracticeGoalRequest practiceGoalRequest, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = practiceGoalRequest.practiceGoal;
        }
        return practiceGoalRequest.copy(str);
    }

    /* renamed from: component1, reason: from getter */
    public final String getPracticeGoal() {
        return this.practiceGoal;
    }

    public final PracticeGoalRequest copy(String practiceGoal) {
        Intrinsics.checkNotNullParameter(practiceGoal, "practiceGoal");
        return new PracticeGoalRequest(practiceGoal);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof PracticeGoalRequest) && Intrinsics.areEqual(this.practiceGoal, ((PracticeGoalRequest) other).practiceGoal);
    }

    public int hashCode() {
        return this.practiceGoal.hashCode();
    }

    public String toString() {
        return "PracticeGoalRequest(practiceGoal=" + this.practiceGoal + ")";
    }

    public PracticeGoalRequest(String practiceGoal) {
        Intrinsics.checkNotNullParameter(practiceGoal, "practiceGoal");
        this.practiceGoal = practiceGoal;
    }

    public final String getPracticeGoal() {
        return this.practiceGoal;
    }
}
