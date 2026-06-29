package com.lolaspeak.lolaspeak.services.analytics.internal_v2.model;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WordsStartProperties.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u000fJ.\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0007HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/lolaspeak/lolaspeak/services/analytics/internal_v2/model/WordsStartProperties;", "", "source", "Lcom/lolaspeak/lolaspeak/services/analytics/internal_v2/model/WordsStartSource;", "practiceSessionId", "", "topicId", "", "<init>", "(Lcom/lolaspeak/lolaspeak/services/analytics/internal_v2/model/WordsStartSource;Ljava/lang/String;Ljava/lang/Integer;)V", "getSource", "()Lcom/lolaspeak/lolaspeak/services/analytics/internal_v2/model/WordsStartSource;", "getPracticeSessionId", "()Ljava/lang/String;", "getTopicId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "copy", "(Lcom/lolaspeak/lolaspeak/services/analytics/internal_v2/model/WordsStartSource;Ljava/lang/String;Ljava/lang/Integer;)Lcom/lolaspeak/lolaspeak/services/analytics/internal_v2/model/WordsStartProperties;", "equals", "", "other", "hashCode", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class WordsStartProperties {

    @SerializedName("practice_session_id")
    private final String practiceSessionId;
    private final WordsStartSource source;

    @SerializedName("topic_id")
    private final Integer topicId;

    public static /* synthetic */ WordsStartProperties copy$default(WordsStartProperties wordsStartProperties, WordsStartSource wordsStartSource, String str, Integer num, int i, Object obj) {
        if ((i & 1) != 0) {
            wordsStartSource = wordsStartProperties.source;
        }
        if ((i & 2) != 0) {
            str = wordsStartProperties.practiceSessionId;
        }
        if ((i & 4) != 0) {
            num = wordsStartProperties.topicId;
        }
        return wordsStartProperties.copy(wordsStartSource, str, num);
    }

    /* renamed from: component1, reason: from getter */
    public final WordsStartSource getSource() {
        return this.source;
    }

    /* renamed from: component2, reason: from getter */
    public final String getPracticeSessionId() {
        return this.practiceSessionId;
    }

    /* renamed from: component3, reason: from getter */
    public final Integer getTopicId() {
        return this.topicId;
    }

    public final WordsStartProperties copy(WordsStartSource source, String practiceSessionId, Integer topicId) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(practiceSessionId, "practiceSessionId");
        return new WordsStartProperties(source, practiceSessionId, topicId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WordsStartProperties)) {
            return false;
        }
        WordsStartProperties wordsStartProperties = (WordsStartProperties) other;
        return this.source == wordsStartProperties.source && Intrinsics.areEqual(this.practiceSessionId, wordsStartProperties.practiceSessionId) && Intrinsics.areEqual(this.topicId, wordsStartProperties.topicId);
    }

    public int hashCode() {
        int hashCode = ((this.source.hashCode() * 31) + this.practiceSessionId.hashCode()) * 31;
        Integer num = this.topicId;
        return hashCode + (num == null ? 0 : num.hashCode());
    }

    public String toString() {
        return "WordsStartProperties(source=" + this.source + ", practiceSessionId=" + this.practiceSessionId + ", topicId=" + this.topicId + ")";
    }

    public WordsStartProperties(WordsStartSource source, String practiceSessionId, Integer num) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(practiceSessionId, "practiceSessionId");
        this.source = source;
        this.practiceSessionId = practiceSessionId;
        this.topicId = num;
    }

    public final WordsStartSource getSource() {
        return this.source;
    }

    public final String getPracticeSessionId() {
        return this.practiceSessionId;
    }

    public final Integer getTopicId() {
        return this.topicId;
    }
}
