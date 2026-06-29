package com.lolaspeak.lolaspeak.services.analytics.internal_v2.model;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.lolaspeak.lolaspeak.modules.studybuddy.model.StudyBuddyWordResult;
import com.lolaspeak.lolaspeak.networking.model.studybuddy.StudyBuddyWord;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StudyBuddyNewWordsTestProperties.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\b0\u0005HÆ\u0003J3\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00032\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/lolaspeak/lolaspeak/services/analytics/internal_v2/model/StudyBuddyNewWordsTestProperties;", "", "advancedFiltering", "", "words", "", "Lcom/lolaspeak/lolaspeak/networking/model/studybuddy/StudyBuddyWord;", "results", "Lcom/lolaspeak/lolaspeak/modules/studybuddy/model/StudyBuddyWordResult;", "<init>", "(ZLjava/util/List;Ljava/util/List;)V", "getAdvancedFiltering", "()Z", "getWords", "()Ljava/util/List;", "getResults", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class StudyBuddyNewWordsTestProperties {
    private final boolean advancedFiltering;
    private final List<StudyBuddyWordResult> results;
    private final List<StudyBuddyWord> words;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ StudyBuddyNewWordsTestProperties copy$default(StudyBuddyNewWordsTestProperties studyBuddyNewWordsTestProperties, boolean z, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            z = studyBuddyNewWordsTestProperties.advancedFiltering;
        }
        if ((i & 2) != 0) {
            list = studyBuddyNewWordsTestProperties.words;
        }
        if ((i & 4) != 0) {
            list2 = studyBuddyNewWordsTestProperties.results;
        }
        return studyBuddyNewWordsTestProperties.copy(z, list, list2);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getAdvancedFiltering() {
        return this.advancedFiltering;
    }

    public final List<StudyBuddyWord> component2() {
        return this.words;
    }

    public final List<StudyBuddyWordResult> component3() {
        return this.results;
    }

    public final StudyBuddyNewWordsTestProperties copy(boolean advancedFiltering, List<StudyBuddyWord> words, List<StudyBuddyWordResult> results) {
        Intrinsics.checkNotNullParameter(words, "words");
        Intrinsics.checkNotNullParameter(results, "results");
        return new StudyBuddyNewWordsTestProperties(advancedFiltering, words, results);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StudyBuddyNewWordsTestProperties)) {
            return false;
        }
        StudyBuddyNewWordsTestProperties studyBuddyNewWordsTestProperties = (StudyBuddyNewWordsTestProperties) other;
        return this.advancedFiltering == studyBuddyNewWordsTestProperties.advancedFiltering && Intrinsics.areEqual(this.words, studyBuddyNewWordsTestProperties.words) && Intrinsics.areEqual(this.results, studyBuddyNewWordsTestProperties.results);
    }

    public int hashCode() {
        return (((Boolean.hashCode(this.advancedFiltering) * 31) + this.words.hashCode()) * 31) + this.results.hashCode();
    }

    public String toString() {
        return "StudyBuddyNewWordsTestProperties(advancedFiltering=" + this.advancedFiltering + ", words=" + this.words + ", results=" + this.results + ")";
    }

    public StudyBuddyNewWordsTestProperties(boolean z, List<StudyBuddyWord> words, List<StudyBuddyWordResult> results) {
        Intrinsics.checkNotNullParameter(words, "words");
        Intrinsics.checkNotNullParameter(results, "results");
        this.advancedFiltering = z;
        this.words = words;
        this.results = results;
    }

    public final boolean getAdvancedFiltering() {
        return this.advancedFiltering;
    }

    public final List<StudyBuddyWord> getWords() {
        return this.words;
    }

    public final List<StudyBuddyWordResult> getResults() {
        return this.results;
    }
}
