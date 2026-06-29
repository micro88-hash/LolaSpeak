package com.lolaspeak.lolaspeak.networking.model.words.practice;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GrammarTopicResultRequest.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\fJ.\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0012J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u001a\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\f¨\u0006\u0019"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/words/practice/GrammarTopicResultRequest;", "", "exerciseItem", "", "trainTotal", "mistakeTotal", "<init>", "(IILjava/lang/Integer;)V", "getExerciseItem", "()I", "getTrainTotal", "getMistakeTotal", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "copy", "(IILjava/lang/Integer;)Lcom/lolaspeak/lolaspeak/networking/model/words/practice/GrammarTopicResultRequest;", "equals", "", "other", "hashCode", "toString", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class GrammarTopicResultRequest {

    @SerializedName("exercise_item")
    private final int exerciseItem;

    @SerializedName("mistake_total")
    private final Integer mistakeTotal;

    @SerializedName("train_total")
    private final int trainTotal;

    public static /* synthetic */ GrammarTopicResultRequest copy$default(GrammarTopicResultRequest grammarTopicResultRequest, int i, int i2, Integer num, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = grammarTopicResultRequest.exerciseItem;
        }
        if ((i3 & 2) != 0) {
            i2 = grammarTopicResultRequest.trainTotal;
        }
        if ((i3 & 4) != 0) {
            num = grammarTopicResultRequest.mistakeTotal;
        }
        return grammarTopicResultRequest.copy(i, i2, num);
    }

    /* renamed from: component1, reason: from getter */
    public final int getExerciseItem() {
        return this.exerciseItem;
    }

    /* renamed from: component2, reason: from getter */
    public final int getTrainTotal() {
        return this.trainTotal;
    }

    /* renamed from: component3, reason: from getter */
    public final Integer getMistakeTotal() {
        return this.mistakeTotal;
    }

    public final GrammarTopicResultRequest copy(int exerciseItem, int trainTotal, Integer mistakeTotal) {
        return new GrammarTopicResultRequest(exerciseItem, trainTotal, mistakeTotal);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GrammarTopicResultRequest)) {
            return false;
        }
        GrammarTopicResultRequest grammarTopicResultRequest = (GrammarTopicResultRequest) other;
        return this.exerciseItem == grammarTopicResultRequest.exerciseItem && this.trainTotal == grammarTopicResultRequest.trainTotal && Intrinsics.areEqual(this.mistakeTotal, grammarTopicResultRequest.mistakeTotal);
    }

    public int hashCode() {
        int hashCode = ((Integer.hashCode(this.exerciseItem) * 31) + Integer.hashCode(this.trainTotal)) * 31;
        Integer num = this.mistakeTotal;
        return hashCode + (num == null ? 0 : num.hashCode());
    }

    public String toString() {
        return "GrammarTopicResultRequest(exerciseItem=" + this.exerciseItem + ", trainTotal=" + this.trainTotal + ", mistakeTotal=" + this.mistakeTotal + ")";
    }

    public GrammarTopicResultRequest(int i, int i2, Integer num) {
        this.exerciseItem = i;
        this.trainTotal = i2;
        this.mistakeTotal = num;
    }

    public final int getExerciseItem() {
        return this.exerciseItem;
    }

    public final int getTrainTotal() {
        return this.trainTotal;
    }

    public final Integer getMistakeTotal() {
        return this.mistakeTotal;
    }
}
