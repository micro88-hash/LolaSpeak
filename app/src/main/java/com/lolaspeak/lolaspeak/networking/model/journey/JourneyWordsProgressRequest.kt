package com.lolaspeak.lolaspeak.networking.model.journey;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: JourneyWordsProgressRequest.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003J/\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/journey/JourneyWordsProgressRequest;", "", "type", "", "action", "words", "", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getType", "()Ljava/lang/String;", "getAction", "getWords", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class JourneyWordsProgressRequest {
    public static final String ACTION_COMPLETED = "completed";
    public static final String ACTION_STARTED = "started";
    public static final String TYPE_WORDS = "WORDS";
    public static final String TYPE_WORDS_IN_PROGRESS = "WORDS_IN_PROGRESS";
    private final String action;
    private final String type;
    private final List<Integer> words;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ JourneyWordsProgressRequest copy$default(JourneyWordsProgressRequest journeyWordsProgressRequest, String str, String str2, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = journeyWordsProgressRequest.type;
        }
        if ((i & 2) != 0) {
            str2 = journeyWordsProgressRequest.action;
        }
        if ((i & 4) != 0) {
            list = journeyWordsProgressRequest.words;
        }
        return journeyWordsProgressRequest.copy(str, str2, list);
    }

    /* renamed from: component1, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* renamed from: component2, reason: from getter */
    public final String getAction() {
        return this.action;
    }

    public final List<Integer> component3() {
        return this.words;
    }

    public final JourneyWordsProgressRequest copy(String type, String action, List<Integer> words) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(action, "action");
        return new JourneyWordsProgressRequest(type, action, words);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof JourneyWordsProgressRequest)) {
            return false;
        }
        JourneyWordsProgressRequest journeyWordsProgressRequest = (JourneyWordsProgressRequest) other;
        return Intrinsics.areEqual(this.type, journeyWordsProgressRequest.type) && Intrinsics.areEqual(this.action, journeyWordsProgressRequest.action) && Intrinsics.areEqual(this.words, journeyWordsProgressRequest.words);
    }

    public int hashCode() {
        int hashCode = ((this.type.hashCode() * 31) + this.action.hashCode()) * 31;
        List<Integer> list = this.words;
        return hashCode + (list == null ? 0 : list.hashCode());
    }

    public String toString() {
        return "JourneyWordsProgressRequest(type=" + this.type + ", action=" + this.action + ", words=" + this.words + ")";
    }

    public JourneyWordsProgressRequest(String type, String action, List<Integer> list) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(action, "action");
        this.type = type;
        this.action = action;
        this.words = list;
    }

    public final String getType() {
        return this.type;
    }

    public final String getAction() {
        return this.action;
    }

    public final List<Integer> getWords() {
        return this.words;
    }
}
