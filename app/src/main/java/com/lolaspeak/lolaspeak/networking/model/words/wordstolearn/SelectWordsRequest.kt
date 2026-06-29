package com.lolaspeak.lolaspeak.networking.model.words.wordstolearn;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SelectWordsRequest.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0006HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/words/wordstolearn/SelectWordsRequest;", "", "words", "", "Lcom/lolaspeak/lolaspeak/networking/model/words/wordstolearn/WordSelectionAnswer;", "prepareBatch", "", "<init>", "(Ljava/util/List;Z)V", "getWords", "()Ljava/util/List;", "getPrepareBatch", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class SelectWordsRequest {

    @SerializedName("prepare_batch")
    private final boolean prepareBatch;
    private final List<WordSelectionAnswer> words;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SelectWordsRequest copy$default(SelectWordsRequest selectWordsRequest, List list, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            list = selectWordsRequest.words;
        }
        if ((i & 2) != 0) {
            z = selectWordsRequest.prepareBatch;
        }
        return selectWordsRequest.copy(list, z);
    }

    public final List<WordSelectionAnswer> component1() {
        return this.words;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getPrepareBatch() {
        return this.prepareBatch;
    }

    public final SelectWordsRequest copy(List<WordSelectionAnswer> words, boolean prepareBatch) {
        Intrinsics.checkNotNullParameter(words, "words");
        return new SelectWordsRequest(words, prepareBatch);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SelectWordsRequest)) {
            return false;
        }
        SelectWordsRequest selectWordsRequest = (SelectWordsRequest) other;
        return Intrinsics.areEqual(this.words, selectWordsRequest.words) && this.prepareBatch == selectWordsRequest.prepareBatch;
    }

    public int hashCode() {
        return (this.words.hashCode() * 31) + Boolean.hashCode(this.prepareBatch);
    }

    public String toString() {
        return "SelectWordsRequest(words=" + this.words + ", prepareBatch=" + this.prepareBatch + ")";
    }

    public SelectWordsRequest(List<WordSelectionAnswer> words, boolean z) {
        Intrinsics.checkNotNullParameter(words, "words");
        this.words = words;
        this.prepareBatch = z;
    }

    public final List<WordSelectionAnswer> getWords() {
        return this.words;
    }

    public final boolean getPrepareBatch() {
        return this.prepareBatch;
    }
}
