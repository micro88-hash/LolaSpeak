package com.lolaspeak.lolaspeak.services.grammar.model;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.common.net.HttpHeaders;
import com.google.gson.annotations.SerializedName;
import com.lolaspeak.lolaspeak.extensions.StringExtKt;
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex;
import io.sentry.SentryEnvelopeItemHeader;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GrammarResult.kt */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001:\u0006=>?@ABB\u007f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0007\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0007\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0007\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u0014\u0010)\u001a\b\u0012\u0004\u0012\u00020*0\u00072\u0006\u0010+\u001a\u00020\u0005J\f\u0010,\u001a\b\u0012\u0004\u0012\u00020*0\u0007J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\t\u0010.\u001a\u00020\u0005HÆ\u0003J\u000f\u0010/\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\u000f\u00100\u001a\b\u0012\u0004\u0012\u00020\n0\u0007HÆ\u0003J\u000f\u00101\u001a\b\u0012\u0004\u0012\u00020\f0\u0007HÆ\u0003J\u000f\u00102\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0007HÆ\u0003J\u000f\u00103\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007HÆ\u0003J\u000f\u00104\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0012HÆ\u0003J\u0010\u00106\u001a\u0004\u0018\u00010\u0014HÆ\u0003¢\u0006\u0002\u0010%J\u009a\u0001\u00107\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u00072\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u00072\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00072\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00072\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00072\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÆ\u0001¢\u0006\u0002\u00108J\u0013\u0010\r\u001a\u00020\u00142\b\u00109\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010:\u001a\u00020;HÖ\u0001J\t\u0010<\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001cR\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001cR\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001cR\u001c\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001cR\u001c\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001cR\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u001a\u0010\u0013\u001a\u0004\u0018\u00010\u00148\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010&\u001a\u0004\b$\u0010%R\u0011\u0010'\u001a\u00020\u00148F¢\u0006\u0006\u001a\u0004\b'\u0010(¨\u0006C"}, d2 = {"Lcom/lolaspeak/lolaspeak/services/grammar/model/GrammarResult;", "", "similarity", "", "correctedSentence", "", "inserts", "", "Lcom/lolaspeak/lolaspeak/services/grammar/model/GrammarResult$Insert;", "deletions", "Lcom/lolaspeak/lolaspeak/services/grammar/model/GrammarResult$Deletion;", "replaces", "Lcom/lolaspeak/lolaspeak/services/grammar/model/GrammarResult$Replace;", "equals", "Lcom/lolaspeak/lolaspeak/services/grammar/model/GrammarResult$Equal;", "recognizedSentenceList", "improvedSentenceList", "nativeness", "Lcom/lolaspeak/lolaspeak/services/grammar/model/GrammarResult$Nativeness;", "goalCompleted", "", "<init>", "(FLjava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/lolaspeak/lolaspeak/services/grammar/model/GrammarResult$Nativeness;Ljava/lang/Boolean;)V", "getSimilarity", "()F", "getCorrectedSentence", "()Ljava/lang/String;", "getInserts", "()Ljava/util/List;", "getDeletions", "getReplaces", "getEquals", "getRecognizedSentenceList", "getImprovedSentenceList", "getNativeness", "()Lcom/lolaspeak/lolaspeak/services/grammar/model/GrammarResult$Nativeness;", "getGoalCompleted", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "isCorrectGrammar", "()Z", "getMistakeIndices", "Lcom/lolaspeak/lolaspeak/networking/model/practice/WordIndex;", "recognizedSentence", "getImprovedIndices", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "(FLjava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/lolaspeak/lolaspeak/services/grammar/model/GrammarResult$Nativeness;Ljava/lang/Boolean;)Lcom/lolaspeak/lolaspeak/services/grammar/model/GrammarResult;", "other", "hashCode", "", "toString", "Insert", "Deletion", "Replace", "Equal", HttpHeaders.RANGE, "Nativeness", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class GrammarResult {

    @SerializedName("corrected_sentence")
    private final String correctedSentence;
    private final List<Deletion> deletions;
    private final List<Equal> equals;

    @SerializedName("goal_completed")
    private final Boolean goalCompleted;

    @SerializedName("improved_sentence_list")
    private final List<String> improvedSentenceList;
    private final List<Insert> inserts;
    private final Nativeness nativeness;

    @SerializedName("recognized_sentence_list")
    private final List<String> recognizedSentenceList;
    private final List<Replace> replaces;
    private final float similarity;

    public static /* synthetic */ GrammarResult copy$default(GrammarResult grammarResult, float f, String str, List list, List list2, List list3, List list4, List list5, List list6, Nativeness nativeness, Boolean bool, int i, Object obj) {
        if ((i & 1) != 0) {
            f = grammarResult.similarity;
        }
        if ((i & 2) != 0) {
            str = grammarResult.correctedSentence;
        }
        if ((i & 4) != 0) {
            list = grammarResult.inserts;
        }
        if ((i & 8) != 0) {
            list2 = grammarResult.deletions;
        }
        if ((i & 16) != 0) {
            list3 = grammarResult.replaces;
        }
        if ((i & 32) != 0) {
            list4 = grammarResult.equals;
        }
        if ((i & 64) != 0) {
            list5 = grammarResult.recognizedSentenceList;
        }
        if ((i & 128) != 0) {
            list6 = grammarResult.improvedSentenceList;
        }
        if ((i & 256) != 0) {
            nativeness = grammarResult.nativeness;
        }
        if ((i & 512) != 0) {
            bool = grammarResult.goalCompleted;
        }
        Nativeness nativeness2 = nativeness;
        Boolean bool2 = bool;
        List list7 = list5;
        List list8 = list6;
        List list9 = list3;
        List list10 = list4;
        return grammarResult.copy(f, str, list, list2, list9, list10, list7, list8, nativeness2, bool2);
    }

    /* renamed from: component1, reason: from getter */
    public final float getSimilarity() {
        return this.similarity;
    }

    /* renamed from: component10, reason: from getter */
    public final Boolean getGoalCompleted() {
        return this.goalCompleted;
    }

    /* renamed from: component2, reason: from getter */
    public final String getCorrectedSentence() {
        return this.correctedSentence;
    }

    public final List<Insert> component3() {
        return this.inserts;
    }

    public final List<Deletion> component4() {
        return this.deletions;
    }

    public final List<Replace> component5() {
        return this.replaces;
    }

    public final List<Equal> component6() {
        return this.equals;
    }

    public final List<String> component7() {
        return this.recognizedSentenceList;
    }

    public final List<String> component8() {
        return this.improvedSentenceList;
    }

    /* renamed from: component9, reason: from getter */
    public final Nativeness getNativeness() {
        return this.nativeness;
    }

    public final GrammarResult copy(float similarity, String correctedSentence, List<Insert> inserts, List<Deletion> deletions, List<Replace> replaces, List<Equal> equals, List<String> recognizedSentenceList, List<String> improvedSentenceList, Nativeness nativeness, Boolean goalCompleted) {
        Intrinsics.checkNotNullParameter(correctedSentence, "correctedSentence");
        Intrinsics.checkNotNullParameter(inserts, "inserts");
        Intrinsics.checkNotNullParameter(deletions, "deletions");
        Intrinsics.checkNotNullParameter(replaces, "replaces");
        Intrinsics.checkNotNullParameter(equals, "equals");
        Intrinsics.checkNotNullParameter(recognizedSentenceList, "recognizedSentenceList");
        Intrinsics.checkNotNullParameter(improvedSentenceList, "improvedSentenceList");
        return new GrammarResult(similarity, correctedSentence, inserts, deletions, replaces, equals, recognizedSentenceList, improvedSentenceList, nativeness, goalCompleted);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GrammarResult)) {
            return false;
        }
        GrammarResult grammarResult = (GrammarResult) other;
        return Float.compare(this.similarity, grammarResult.similarity) == 0 && Intrinsics.areEqual(this.correctedSentence, grammarResult.correctedSentence) && Intrinsics.areEqual(this.inserts, grammarResult.inserts) && Intrinsics.areEqual(this.deletions, grammarResult.deletions) && Intrinsics.areEqual(this.replaces, grammarResult.replaces) && Intrinsics.areEqual(this.equals, grammarResult.equals) && Intrinsics.areEqual(this.recognizedSentenceList, grammarResult.recognizedSentenceList) && Intrinsics.areEqual(this.improvedSentenceList, grammarResult.improvedSentenceList) && Intrinsics.areEqual(this.nativeness, grammarResult.nativeness) && Intrinsics.areEqual(this.goalCompleted, grammarResult.goalCompleted);
    }

    public int hashCode() {
        int hashCode = ((((((((((((((Float.hashCode(this.similarity) * 31) + this.correctedSentence.hashCode()) * 31) + this.inserts.hashCode()) * 31) + this.deletions.hashCode()) * 31) + this.replaces.hashCode()) * 31) + this.equals.hashCode()) * 31) + this.recognizedSentenceList.hashCode()) * 31) + this.improvedSentenceList.hashCode()) * 31;
        Nativeness nativeness = this.nativeness;
        int hashCode2 = (hashCode + (nativeness == null ? 0 : nativeness.hashCode())) * 31;
        Boolean bool = this.goalCompleted;
        return hashCode2 + (bool != null ? bool.hashCode() : 0);
    }

    public String toString() {
        return "GrammarResult(similarity=" + this.similarity + ", correctedSentence=" + this.correctedSentence + ", inserts=" + this.inserts + ", deletions=" + this.deletions + ", replaces=" + this.replaces + ", equals=" + this.equals + ", recognizedSentenceList=" + this.recognizedSentenceList + ", improvedSentenceList=" + this.improvedSentenceList + ", nativeness=" + this.nativeness + ", goalCompleted=" + this.goalCompleted + ")";
    }

    public GrammarResult(float f, String correctedSentence, List<Insert> inserts, List<Deletion> deletions, List<Replace> replaces, List<Equal> equals, List<String> recognizedSentenceList, List<String> improvedSentenceList, Nativeness nativeness, Boolean bool) {
        Intrinsics.checkNotNullParameter(correctedSentence, "correctedSentence");
        Intrinsics.checkNotNullParameter(inserts, "inserts");
        Intrinsics.checkNotNullParameter(deletions, "deletions");
        Intrinsics.checkNotNullParameter(replaces, "replaces");
        Intrinsics.checkNotNullParameter(equals, "equals");
        Intrinsics.checkNotNullParameter(recognizedSentenceList, "recognizedSentenceList");
        Intrinsics.checkNotNullParameter(improvedSentenceList, "improvedSentenceList");
        this.similarity = f;
        this.correctedSentence = correctedSentence;
        this.inserts = inserts;
        this.deletions = deletions;
        this.replaces = replaces;
        this.equals = equals;
        this.recognizedSentenceList = recognizedSentenceList;
        this.improvedSentenceList = improvedSentenceList;
        this.nativeness = nativeness;
        this.goalCompleted = bool;
    }

    public final float getSimilarity() {
        return this.similarity;
    }

    public final String getCorrectedSentence() {
        return this.correctedSentence;
    }

    public final List<Insert> getInserts() {
        return this.inserts;
    }

    public final List<Deletion> getDeletions() {
        return this.deletions;
    }

    public final List<Replace> getReplaces() {
        return this.replaces;
    }

    public final List<Equal> getEquals() {
        return this.equals;
    }

    public final List<String> getRecognizedSentenceList() {
        return this.recognizedSentenceList;
    }

    public final List<String> getImprovedSentenceList() {
        return this.improvedSentenceList;
    }

    public final Nativeness getNativeness() {
        return this.nativeness;
    }

    public final Boolean getGoalCompleted() {
        return this.goalCompleted;
    }

    /* compiled from: GrammarResult.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/lolaspeak/lolaspeak/services/grammar/model/GrammarResult$Insert;", "", "recognizedInsertPosition", "", "improved", "Lcom/lolaspeak/lolaspeak/services/grammar/model/GrammarResult$Range;", "<init>", "(ILcom/lolaspeak/lolaspeak/services/grammar/model/GrammarResult$Range;)V", "getRecognizedInsertPosition", "()I", "getImproved", "()Lcom/lolaspeak/lolaspeak/services/grammar/model/GrammarResult$Range;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Insert {
        private final Range improved;

        @SerializedName("recognized_insert_position")
        private final int recognizedInsertPosition;

        public static /* synthetic */ Insert copy$default(Insert insert, int i, Range range, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = insert.recognizedInsertPosition;
            }
            if ((i2 & 2) != 0) {
                range = insert.improved;
            }
            return insert.copy(i, range);
        }

        /* renamed from: component1, reason: from getter */
        public final int getRecognizedInsertPosition() {
            return this.recognizedInsertPosition;
        }

        /* renamed from: component2, reason: from getter */
        public final Range getImproved() {
            return this.improved;
        }

        public final Insert copy(int recognizedInsertPosition, Range improved) {
            Intrinsics.checkNotNullParameter(improved, "improved");
            return new Insert(recognizedInsertPosition, improved);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Insert)) {
                return false;
            }
            Insert insert = (Insert) other;
            return this.recognizedInsertPosition == insert.recognizedInsertPosition && Intrinsics.areEqual(this.improved, insert.improved);
        }

        public int hashCode() {
            return (Integer.hashCode(this.recognizedInsertPosition) * 31) + this.improved.hashCode();
        }

        public String toString() {
            return "Insert(recognizedInsertPosition=" + this.recognizedInsertPosition + ", improved=" + this.improved + ")";
        }

        public Insert(int i, Range improved) {
            Intrinsics.checkNotNullParameter(improved, "improved");
            this.recognizedInsertPosition = i;
            this.improved = improved;
        }


    }

    /* compiled from: GrammarResult.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/lolaspeak/lolaspeak/services/grammar/model/GrammarResult$Deletion;", "", "recognized", "Lcom/lolaspeak/lolaspeak/services/grammar/model/GrammarResult$Range;", "<init>", "(Lcom/lolaspeak/lolaspeak/services/grammar/model/GrammarResult$Range;)V", "getRecognized", "()Lcom/lolaspeak/lolaspeak/services/grammar/model/GrammarResult$Range;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Deletion {
        private final Range recognized;

        public static /* synthetic */ Deletion copy$default(Deletion deletion, Range range, int i, Object obj) {
            if ((i & 1) != 0) {
                range = deletion.recognized;
            }
            return deletion.copy(range);
        }

        /* renamed from: component1, reason: from getter */
        public final Range getRecognized() {
            return this.recognized;
        }

        public final Deletion copy(Range recognized) {
            Intrinsics.checkNotNullParameter(recognized, "recognized");
            return new Deletion(recognized);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Deletion) && Intrinsics.areEqual(this.recognized, ((Deletion) other).recognized);
        }

        public int hashCode() {
            return this.recognized.hashCode();
        }

        public String toString() {
            return "Deletion(recognized=" + this.recognized + ")";
        }

        public Deletion(Range recognized) {
            Intrinsics.checkNotNullParameter(recognized, "recognized");
            this.recognized = recognized;
        }

    }

    /* compiled from: GrammarResult.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/lolaspeak/lolaspeak/services/grammar/model/GrammarResult$Replace;", "", "recognized", "Lcom/lolaspeak/lolaspeak/services/grammar/model/GrammarResult$Range;", "improved", "<init>", "(Lcom/lolaspeak/lolaspeak/services/grammar/model/GrammarResult$Range;Lcom/lolaspeak/lolaspeak/services/grammar/model/GrammarResult$Range;)V", "getRecognized", "()Lcom/lolaspeak/lolaspeak/services/grammar/model/GrammarResult$Range;", "getImproved", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Replace {
        private final Range improved;
        private final Range recognized;

        public static /* synthetic */ Replace copy$default(Replace replace, Range range, Range range2, int i, Object obj) {
            if ((i & 1) != 0) {
                range = replace.recognized;
            }
            if ((i & 2) != 0) {
                range2 = replace.improved;
            }
            return replace.copy(range, range2);
        }

        /* renamed from: component1, reason: from getter */

        /* renamed from: component2, reason: from getter */

        public final Replace copy(Range recognized, Range improved) {
            Intrinsics.checkNotNullParameter(recognized, "recognized");
            Intrinsics.checkNotNullParameter(improved, "improved");
            return new Replace(recognized, improved);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Replace)) {
                return false;
            }
            Replace replace = (Replace) other;
            return Intrinsics.areEqual(this.recognized, replace.recognized) && Intrinsics.areEqual(this.improved, replace.improved);
        }

        public int hashCode() {
            return (this.recognized.hashCode() * 31) + this.improved.hashCode();
        }

        public String toString() {
            return "Replace(recognized=" + this.recognized + ", improved=" + this.improved + ")";
        }

        public Replace(Range recognized, Range improved) {
            Intrinsics.checkNotNullParameter(recognized, "recognized");
            Intrinsics.checkNotNullParameter(improved, "improved");
            this.recognized = recognized;
            this.improved = improved;
        }


    }

    /* compiled from: GrammarResult.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/lolaspeak/lolaspeak/services/grammar/model/GrammarResult$Equal;", "", "recognized", "Lcom/lolaspeak/lolaspeak/services/grammar/model/GrammarResult$Range;", "improved", "<init>", "(Lcom/lolaspeak/lolaspeak/services/grammar/model/GrammarResult$Range;Lcom/lolaspeak/lolaspeak/services/grammar/model/GrammarResult$Range;)V", "getRecognized", "()Lcom/lolaspeak/lolaspeak/services/grammar/model/GrammarResult$Range;", "getImproved", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Equal {
        private final Range improved;
        private final Range recognized;

        public static /* synthetic */ Equal copy$default(Equal equal, Range range, Range range2, int i, Object obj) {
            if ((i & 1) != 0) {
                range = equal.recognized;
            }
            if ((i & 2) != 0) {
                range2 = equal.improved;
            }
            return equal.copy(range, range2);
        }

        /* renamed from: component1, reason: from getter */

        /* renamed from: component2, reason: from getter */

        public final Equal copy(Range recognized, Range improved) {
            Intrinsics.checkNotNullParameter(recognized, "recognized");
            Intrinsics.checkNotNullParameter(improved, "improved");
            return new Equal(recognized, improved);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Equal)) {
                return false;
            }
            Equal equal = (Equal) other;
            return Intrinsics.areEqual(this.recognized, equal.recognized) && Intrinsics.areEqual(this.improved, equal.improved);
        }

        public int hashCode() {
            return (this.recognized.hashCode() * 31) + this.improved.hashCode();
        }

        public String toString() {
            return "Equal(recognized=" + this.recognized + ", improved=" + this.improved + ")";
        }

        public Equal(Range recognized, Range improved) {
            Intrinsics.checkNotNullParameter(recognized, "recognized");
            Intrinsics.checkNotNullParameter(improved, "improved");
            this.recognized = recognized;
            this.improved = improved;
        }


    }

    /* compiled from: GrammarResult.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/lolaspeak/lolaspeak/services/grammar/model/GrammarResult$Range;", "", "start", "", "end", "length", "<init>", "(III)V", "getStart", "()I", "getEnd", "getLength", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Range {
        private final int end;
        private final int length;
        private final int start;

        public static /* synthetic */ Range copy$default(Range range, int i, int i2, int i3, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                i = range.start;
            }
            if ((i4 & 2) != 0) {
                i2 = range.end;
            }
            if ((i4 & 4) != 0) {
                i3 = range.length;
            }
            return range.copy(i, i2, i3);
        }

        /* renamed from: component1, reason: from getter */
        public final int getStart() {
            return this.start;
        }

        /* renamed from: component2, reason: from getter */
        public final int getEnd() {
            return this.end;
        }

        /* renamed from: component3, reason: from getter */
        public final int getLength() {
            return this.length;
        }

        public final Range copy(int start, int end, int length) {
            return new Range(start, end, length);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Range)) {
                return false;
            }
            Range range = (Range) other;
            return this.start == range.start && this.end == range.end && this.length == range.length;
        }

        public int hashCode() {
            return (((Integer.hashCode(this.start) * 31) + Integer.hashCode(this.end)) * 31) + Integer.hashCode(this.length);
        }

        public String toString() {
            return "Range(start=" + this.start + ", end=" + this.end + ", length=" + this.length + ")";
        }

        public Range(int i, int i2, int i3) {
            this.start = i;
            this.end = i2;
            this.length = i3;
        }



    }

    /* compiled from: GrammarResult.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J7\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00052\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u0011\u0010\u0010\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\r¨\u0006\u001b"}, d2 = {"Lcom/lolaspeak/lolaspeak/services/grammar/model/GrammarResult$Nativeness;", "", "level", "", "native", "", "nativePhrase", "userPhrase", "<init>", "(Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;)V", "getLevel", "()Ljava/lang/String;", "getNative", "()Z", "getNativePhrase", "getUserPhrase", "isCorrect", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Nativeness {
        private final String level;
        @SerializedName("native")
        private final boolean isNative;

        @SerializedName("native_phrase")
        private final String nativePhrase;

        @SerializedName("user_phrase")
        private final String userPhrase;

        public static /* synthetic */ Nativeness copy$default(Nativeness nativeness, String str, boolean z, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = nativeness.level;
            }
            if ((i & 2) != 0) {
                z = nativeness.isNative;
            }
            if ((i & 4) != 0) {
                str2 = nativeness.nativePhrase;
            }
            if ((i & 8) != 0) {
                str3 = nativeness.userPhrase;
            }
            return nativeness.copy(str, z, str2, str3);
        }

        /* renamed from: component1, reason: from getter */
        public final String getLevel() {
            return this.level;
        }

        /* renamed from: component2, reason: from getter */
        public final boolean getNative() {
            return this.isNative;
        }

        /* renamed from: component3, reason: from getter */
        public final String getNativePhrase() {
            return this.nativePhrase;
        }

        /* renamed from: component4, reason: from getter */
        public final String getUserPhrase() {
            return this.userPhrase;
        }

        public final Nativeness copy(String level, boolean r2, String nativePhrase, String userPhrase) {
            return new Nativeness(level, r2, nativePhrase, userPhrase);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Nativeness)) {
                return false;
            }
            Nativeness nativeness = (Nativeness) other;
            return Intrinsics.areEqual(this.level, nativeness.level) && this.isNative == nativeness.isNative && Intrinsics.areEqual(this.nativePhrase, nativeness.nativePhrase) && Intrinsics.areEqual(this.userPhrase, nativeness.userPhrase);
        }

        public int hashCode() {
            String str = this.level;
            int hashCode = (((str == null ? 0 : str.hashCode()) * 31) + Boolean.hashCode(this.isNative)) * 31;
            String str2 = this.nativePhrase;
            int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.userPhrase;
            return hashCode2 + (str3 != null ? str3.hashCode() : 0);
        }

        public String toString() {
            return "Nativeness(level=" + this.level + ", native=" + this.isNative + ", nativePhrase=" + this.nativePhrase + ", userPhrase=" + this.userPhrase + ")";
        }

        public Nativeness(String str, boolean z, String str2, String str3) {
            this.level = str;
            this.isNative = z;
            this.nativePhrase = str2;
            this.userPhrase = str3;
        }





        public final boolean isCorrect() {
            String str;
            return this.isNative || (str = this.nativePhrase) == null || str.length() == 0;
        }
    }

    public final boolean isCorrectGrammar() {
        return this.inserts.isEmpty() && this.deletions.isEmpty() && this.replaces.isEmpty();
    }

    public final List<WordIndex> getMistakeIndices(String recognizedSentence) {
        Intrinsics.checkNotNullParameter(recognizedSentence, "recognizedSentence");
        ArrayList arrayList = new ArrayList();
        List<WordIndex> wordIndices = StringExtKt.getWordIndices(recognizedSentence);
        List<Deletion> list = this.deletions;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList2.add(((Deletion) it.next()).getRecognized());
        }
        ArrayList arrayList3 = arrayList2;
        List<Replace> list2 = this.replaces;
        ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it2 = list2.iterator();
        while (it2.hasNext()) {
            arrayList4.add(((Replace) it2.next()).getRecognized());
        }
        for (Range range : CollectionsKt.plus((Collection) arrayList3, (Iterable) arrayList4)) {
            int end = range.getEnd();
            for (int start = range.getStart(); start < end; start++) {
                if (start >= 0 && start < wordIndices.size()) {
                    arrayList.add(wordIndices.get(start));
                }
            }
        }
        return arrayList;
    }

    public final List<WordIndex> getImprovedIndices() {
        ArrayList arrayList = new ArrayList();
        List<WordIndex> wordIndices = StringExtKt.getWordIndices(this.correctedSentence);
        List<Insert> list = this.inserts;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList2.add(((Insert) it.next()).getImproved());
        }
        ArrayList arrayList3 = arrayList2;
        List<Replace> list2 = this.replaces;
        ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it2 = list2.iterator();
        while (it2.hasNext()) {
            arrayList4.add(((Replace) it2.next()).getImproved());
        }
        for (Range range : CollectionsKt.plus((Collection) arrayList3, (Iterable) arrayList4)) {
            int end = range.getEnd();
            for (int start = range.getStart(); start < end; start++) {
                if (start >= 0 && start < wordIndices.size()) {
                    arrayList.add(wordIndices.get(start));
                }
            }
        }
        return arrayList;
    }
}
