package com.lolaspeak.lolaspeak.modules.pronunciation.model;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.lolaspeak.lolaspeak.networking.model.pronunciation.PronunciationPhrase;
import com.lolaspeak.lolaspeak.services.pronunciation.model.ProcessedPronunciationResult;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PronunciationPhraseItem.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/pronunciation/model/PronunciationPhraseItem;", "", "model", "Lcom/lolaspeak/lolaspeak/networking/model/pronunciation/PronunciationPhrase;", "processedResult", "Lcom/lolaspeak/lolaspeak/services/pronunciation/model/ProcessedPronunciationResult;", "<init>", "(Lcom/lolaspeak/lolaspeak/networking/model/pronunciation/PronunciationPhrase;Lcom/lolaspeak/lolaspeak/services/pronunciation/model/ProcessedPronunciationResult;)V", "getModel", "()Lcom/lolaspeak/lolaspeak/networking/model/pronunciation/PronunciationPhrase;", "getProcessedResult", "()Lcom/lolaspeak/lolaspeak/services/pronunciation/model/ProcessedPronunciationResult;", "setProcessedResult", "(Lcom/lolaspeak/lolaspeak/services/pronunciation/model/ProcessedPronunciationResult;)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class PronunciationPhraseItem {
    private final PronunciationPhrase model;
    private ProcessedPronunciationResult processedResult;

    public static /* synthetic */ PronunciationPhraseItem copy$default(PronunciationPhraseItem pronunciationPhraseItem, PronunciationPhrase pronunciationPhrase, ProcessedPronunciationResult processedPronunciationResult, int i, Object obj) {
        if ((i & 1) != 0) {
            pronunciationPhrase = pronunciationPhraseItem.model;
        }
        if ((i & 2) != 0) {
            processedPronunciationResult = pronunciationPhraseItem.processedResult;
        }
        return pronunciationPhraseItem.copy(pronunciationPhrase, processedPronunciationResult);
    }

    /* renamed from: component1, reason: from getter */
    public final PronunciationPhrase getModel() {
        return this.model;
    }

    /* renamed from: component2, reason: from getter */
    public final ProcessedPronunciationResult getProcessedResult() {
        return this.processedResult;
    }

    public final PronunciationPhraseItem copy(PronunciationPhrase model, ProcessedPronunciationResult processedResult) {
        Intrinsics.checkNotNullParameter(model, "model");
        return new PronunciationPhraseItem(model, processedResult);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PronunciationPhraseItem)) {
            return false;
        }
        PronunciationPhraseItem pronunciationPhraseItem = (PronunciationPhraseItem) other;
        return Intrinsics.areEqual(this.model, pronunciationPhraseItem.model) && Intrinsics.areEqual(this.processedResult, pronunciationPhraseItem.processedResult);
    }

    public int hashCode() {
        int hashCode = this.model.hashCode() * 31;
        ProcessedPronunciationResult processedPronunciationResult = this.processedResult;
        return hashCode + (processedPronunciationResult == null ? 0 : processedPronunciationResult.hashCode());
    }

    public String toString() {
        return "PronunciationPhraseItem(model=" + this.model + ", processedResult=" + this.processedResult + ")";
    }

    public PronunciationPhraseItem(PronunciationPhrase model, ProcessedPronunciationResult processedPronunciationResult) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.model = model;
        this.processedResult = processedPronunciationResult;
    }

    public /* synthetic */ PronunciationPhraseItem(PronunciationPhrase pronunciationPhrase, ProcessedPronunciationResult processedPronunciationResult, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(pronunciationPhrase, (i & 2) != 0 ? null : processedPronunciationResult);
    }

    public final PronunciationPhrase getModel() {
        return this.model;
    }

    public final ProcessedPronunciationResult getProcessedResult() {
        return this.processedResult;
    }

    public final void setProcessedResult(ProcessedPronunciationResult processedPronunciationResult) {
        this.processedResult = processedPronunciationResult;
    }
}
