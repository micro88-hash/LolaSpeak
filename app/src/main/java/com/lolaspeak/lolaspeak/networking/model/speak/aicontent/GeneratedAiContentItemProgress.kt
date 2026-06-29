package com.lolaspeak.lolaspeak.networking.model.speak.aicontent;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyWordsProgressRequest;
import kotlin.Metadata;

/* compiled from: GeneratedAiContentItemProgress.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/speak/aicontent/GeneratedAiContentItemProgress;", "", "total", "", "completed", "<init>", "(II)V", "getTotal", "()I", "getCompleted", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class GeneratedAiContentItemProgress {
    private final int completed;
    private final int total;

    public static /* synthetic */ GeneratedAiContentItemProgress copy$default(GeneratedAiContentItemProgress generatedAiContentItemProgress, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = generatedAiContentItemProgress.total;
        }
        if ((i3 & 2) != 0) {
            i2 = generatedAiContentItemProgress.completed;
        }
        return generatedAiContentItemProgress.copy(i, i2);
    }

    /* renamed from: component1, reason: from getter */
    public final int getTotal() {
        return this.total;
    }

    /* renamed from: component2, reason: from getter */
    public final int getCompleted() {
        return this.completed;
    }

    public final GeneratedAiContentItemProgress copy(int total, int completed) {
        return new GeneratedAiContentItemProgress(total, completed);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GeneratedAiContentItemProgress)) {
            return false;
        }
        GeneratedAiContentItemProgress generatedAiContentItemProgress = (GeneratedAiContentItemProgress) other;
        return this.total == generatedAiContentItemProgress.total && this.completed == generatedAiContentItemProgress.completed;
    }

    public int hashCode() {
        return (Integer.hashCode(this.total) * 31) + Integer.hashCode(this.completed);
    }

    public String toString() {
        return "GeneratedAiContentItemProgress(total=" + this.total + ", completed=" + this.completed + ")";
    }

    public GeneratedAiContentItemProgress(int i, int i2) {
        this.total = i;
        this.completed = i2;
    }

    public final int getTotal() {
        return this.total;
    }

    public final int getCompleted() {
        return this.completed;
    }
}
