package com.lolaspeak.lolaspeak.services.grammardetails.model;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GrammarDetailsItem.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0016B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/lolaspeak/lolaspeak/services/grammardetails/model/GrammarDetailsItem;", "", "explanations", "", "corrections", "", "Lcom/lolaspeak/lolaspeak/services/grammardetails/model/GrammarDetailsItem$Correction;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getExplanations", "()Ljava/lang/String;", "getCorrections", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "Correction", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class GrammarDetailsItem {
    private final List<Correction> corrections;
    private final String explanations;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GrammarDetailsItem copy$default(GrammarDetailsItem grammarDetailsItem, String str, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = grammarDetailsItem.explanations;
        }
        if ((i & 2) != 0) {
            list = grammarDetailsItem.corrections;
        }
        return grammarDetailsItem.copy(str, list);
    }

    /* renamed from: component1, reason: from getter */
    public final String getExplanations() {
        return this.explanations;
    }

    public final List<Correction> component2() {
        return this.corrections;
    }

    public final GrammarDetailsItem copy(String explanations, List<Correction> corrections) {
        Intrinsics.checkNotNullParameter(explanations, "explanations");
        Intrinsics.checkNotNullParameter(corrections, "corrections");
        return new GrammarDetailsItem(explanations, corrections);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GrammarDetailsItem)) {
            return false;
        }
        GrammarDetailsItem grammarDetailsItem = (GrammarDetailsItem) other;
        return Intrinsics.areEqual(this.explanations, grammarDetailsItem.explanations) && Intrinsics.areEqual(this.corrections, grammarDetailsItem.corrections);
    }

    public int hashCode() {
        return (this.explanations.hashCode() * 31) + this.corrections.hashCode();
    }

    public String toString() {
        return "GrammarDetailsItem(explanations=" + this.explanations + ", corrections=" + this.corrections + ")";
    }

    public GrammarDetailsItem(String explanations, List<Correction> corrections) {
        Intrinsics.checkNotNullParameter(explanations, "explanations");
        Intrinsics.checkNotNullParameter(corrections, "corrections");
        this.explanations = explanations;
        this.corrections = corrections;
    }

    public final String getExplanations() {
        return this.explanations;
    }

    public final List<Correction> getCorrections() {
        return this.corrections;
    }

    /* compiled from: GrammarDetailsItem.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/lolaspeak/lolaspeak/services/grammardetails/model/GrammarDetailsItem$Correction;", "", "correct", "", "wrong", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getCorrect", "()Ljava/lang/String;", "getWrong", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Correction {
        private final String correct;
        private final String wrong;

        public static /* synthetic */ Correction copy$default(Correction correction, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = correction.correct;
            }
            if ((i & 2) != 0) {
                str2 = correction.wrong;
            }
            return correction.copy(str, str2);
        }

        /* renamed from: component1, reason: from getter */
        public final String getCorrect() {
            return this.correct;
        }

        /* renamed from: component2, reason: from getter */
        public final String getWrong() {
            return this.wrong;
        }

        public final Correction copy(String correct, String wrong) {
            Intrinsics.checkNotNullParameter(correct, "correct");
            Intrinsics.checkNotNullParameter(wrong, "wrong");
            return new Correction(correct, wrong);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Correction)) {
                return false;
            }
            Correction correction = (Correction) other;
            return Intrinsics.areEqual(this.correct, correction.correct) && Intrinsics.areEqual(this.wrong, correction.wrong);
        }

        public int hashCode() {
            return (this.correct.hashCode() * 31) + this.wrong.hashCode();
        }

        public String toString() {
            return "Correction(correct=" + this.correct + ", wrong=" + this.wrong + ")";
        }

        public Correction(String correct, String wrong) {
            Intrinsics.checkNotNullParameter(correct, "correct");
            Intrinsics.checkNotNullParameter(wrong, "wrong");
            this.correct = correct;
            this.wrong = wrong;
        }


    }
}
