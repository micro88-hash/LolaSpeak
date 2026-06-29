package com.lolaspeak.lolaspeak.networking.model.words.wordstolearn;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: VocabularyTestDataResponse.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J9\u0010\u0010\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\n¨\u0006\u0018"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/words/wordstolearn/VocabularyTestDataResponse;", "", "beginner", "", "Lcom/lolaspeak/lolaspeak/networking/model/words/wordstolearn/VocabularyTestWord;", "intermediate", "advanced", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getBeginner", "()Ljava/util/List;", "getIntermediate", "getAdvanced", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class VocabularyTestDataResponse {
    private final List<VocabularyTestWord> advanced;
    private final List<VocabularyTestWord> beginner;
    private final List<VocabularyTestWord> intermediate;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ VocabularyTestDataResponse copy$default(VocabularyTestDataResponse vocabularyTestDataResponse, List list, List list2, List list3, int i, Object obj) {
        if ((i & 1) != 0) {
            list = vocabularyTestDataResponse.beginner;
        }
        if ((i & 2) != 0) {
            list2 = vocabularyTestDataResponse.intermediate;
        }
        if ((i & 4) != 0) {
            list3 = vocabularyTestDataResponse.advanced;
        }
        return vocabularyTestDataResponse.copy(list, list2, list3);
    }

    public final List<VocabularyTestWord> component1() {
        return this.beginner;
    }

    public final List<VocabularyTestWord> component2() {
        return this.intermediate;
    }

    public final List<VocabularyTestWord> component3() {
        return this.advanced;
    }

    public final VocabularyTestDataResponse copy(List<VocabularyTestWord> beginner, List<VocabularyTestWord> intermediate, List<VocabularyTestWord> advanced) {
        Intrinsics.checkNotNullParameter(beginner, "beginner");
        Intrinsics.checkNotNullParameter(intermediate, "intermediate");
        Intrinsics.checkNotNullParameter(advanced, "advanced");
        return new VocabularyTestDataResponse(beginner, intermediate, advanced);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VocabularyTestDataResponse)) {
            return false;
        }
        VocabularyTestDataResponse vocabularyTestDataResponse = (VocabularyTestDataResponse) other;
        return Intrinsics.areEqual(this.beginner, vocabularyTestDataResponse.beginner) && Intrinsics.areEqual(this.intermediate, vocabularyTestDataResponse.intermediate) && Intrinsics.areEqual(this.advanced, vocabularyTestDataResponse.advanced);
    }

    public int hashCode() {
        return (((this.beginner.hashCode() * 31) + this.intermediate.hashCode()) * 31) + this.advanced.hashCode();
    }

    public String toString() {
        return "VocabularyTestDataResponse(beginner=" + this.beginner + ", intermediate=" + this.intermediate + ", advanced=" + this.advanced + ")";
    }

    public VocabularyTestDataResponse(List<VocabularyTestWord> beginner, List<VocabularyTestWord> intermediate, List<VocabularyTestWord> advanced) {
        Intrinsics.checkNotNullParameter(beginner, "beginner");
        Intrinsics.checkNotNullParameter(intermediate, "intermediate");
        Intrinsics.checkNotNullParameter(advanced, "advanced");
        this.beginner = beginner;
        this.intermediate = intermediate;
        this.advanced = advanced;
    }

    public final List<VocabularyTestWord> getBeginner() {
        return this.beginner;
    }

    public final List<VocabularyTestWord> getIntermediate() {
        return this.intermediate;
    }

    public final List<VocabularyTestWord> getAdvanced() {
        return this.advanced;
    }
}
