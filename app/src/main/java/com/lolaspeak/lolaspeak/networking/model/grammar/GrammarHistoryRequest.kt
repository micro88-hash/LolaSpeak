package com.lolaspeak.lolaspeak.networking.model.grammar;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GrammarHistoryRequest.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarHistoryRequest;", "", "grammarProgram", "", "itemId", "itemType", "Lcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarExerciseType;", "<init>", "(IILcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarExerciseType;)V", "getGrammarProgram", "()I", "getItemId", "getItemType", "()Lcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarExerciseType;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class GrammarHistoryRequest {

    @SerializedName("grammar_program")
    private final int grammarProgram;

    @SerializedName(FirebaseAnalytics.Param.ITEM_ID)
    private final int itemId;

    @SerializedName("item_type")
    private final GrammarExerciseType itemType;

    public static /* synthetic */ GrammarHistoryRequest copy$default(GrammarHistoryRequest grammarHistoryRequest, int i, int i2, GrammarExerciseType grammarExerciseType, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = grammarHistoryRequest.grammarProgram;
        }
        if ((i3 & 2) != 0) {
            i2 = grammarHistoryRequest.itemId;
        }
        if ((i3 & 4) != 0) {
            grammarExerciseType = grammarHistoryRequest.itemType;
        }
        return grammarHistoryRequest.copy(i, i2, grammarExerciseType);
    }

    /* renamed from: component1, reason: from getter */
    public final int getGrammarProgram() {
        return this.grammarProgram;
    }

    /* renamed from: component2, reason: from getter */
    public final int getItemId() {
        return this.itemId;
    }

    /* renamed from: component3, reason: from getter */
    public final GrammarExerciseType getItemType() {
        return this.itemType;
    }

    public final GrammarHistoryRequest copy(int grammarProgram, int itemId, GrammarExerciseType itemType) {
        Intrinsics.checkNotNullParameter(itemType, "itemType");
        return new GrammarHistoryRequest(grammarProgram, itemId, itemType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GrammarHistoryRequest)) {
            return false;
        }
        GrammarHistoryRequest grammarHistoryRequest = (GrammarHistoryRequest) other;
        return this.grammarProgram == grammarHistoryRequest.grammarProgram && this.itemId == grammarHistoryRequest.itemId && this.itemType == grammarHistoryRequest.itemType;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.grammarProgram) * 31) + Integer.hashCode(this.itemId)) * 31) + this.itemType.hashCode();
    }

    public String toString() {
        return "GrammarHistoryRequest(grammarProgram=" + this.grammarProgram + ", itemId=" + this.itemId + ", itemType=" + this.itemType + ")";
    }

    public GrammarHistoryRequest(int i, int i2, GrammarExerciseType itemType) {
        Intrinsics.checkNotNullParameter(itemType, "itemType");
        this.grammarProgram = i;
        this.itemId = i2;
        this.itemType = itemType;
    }

    public final int getGrammarProgram() {
        return this.grammarProgram;
    }

    public final int getItemId() {
        return this.itemId;
    }

    public final GrammarExerciseType getItemType() {
        return this.itemType;
    }
}
