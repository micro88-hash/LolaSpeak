package com.lolaspeak.lolaspeak.networking.model.speak.aicontent;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyWordsProgressRequest;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GeneratedAiContentItem.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0015\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\bHÆ\u0003J\u0011\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\nHÆ\u0003JC\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\nHÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u00052\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001f\u001a\u00020 HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0019\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006!"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/speak/aicontent/GeneratedAiContentItem;", "", "id", "", "started", "", "completed", "progress", "Lcom/lolaspeak/lolaspeak/networking/model/speak/aicontent/GeneratedAiContentItemProgress;", "ids", "", "<init>", "(IZZLcom/lolaspeak/lolaspeak/networking/model/speak/aicontent/GeneratedAiContentItemProgress;Ljava/util/List;)V", "getId", "()I", "getStarted", "()Z", "getCompleted", "getProgress", "()Lcom/lolaspeak/lolaspeak/networking/model/speak/aicontent/GeneratedAiContentItemProgress;", "getIds", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "toString", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class GeneratedAiContentItem {
    private final boolean completed;
    private final int id;
    private final List<Integer> ids;
    private final GeneratedAiContentItemProgress progress;
    private final boolean started;

    public static /* synthetic */ GeneratedAiContentItem copy$default(GeneratedAiContentItem generatedAiContentItem, int i, boolean z, boolean z2, GeneratedAiContentItemProgress generatedAiContentItemProgress, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = generatedAiContentItem.id;
        }
        if ((i2 & 2) != 0) {
            z = generatedAiContentItem.started;
        }
        if ((i2 & 4) != 0) {
            z2 = generatedAiContentItem.completed;
        }
        if ((i2 & 8) != 0) {
            generatedAiContentItemProgress = generatedAiContentItem.progress;
        }
        if ((i2 & 16) != 0) {
            list = generatedAiContentItem.ids;
        }
        List list2 = list;
        boolean z3 = z2;
        return generatedAiContentItem.copy(i, z, z3, generatedAiContentItemProgress, list2);
    }

    /* renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getStarted() {
        return this.started;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getCompleted() {
        return this.completed;
    }

    /* renamed from: component4, reason: from getter */
    public final GeneratedAiContentItemProgress getProgress() {
        return this.progress;
    }

    public final List<Integer> component5() {
        return this.ids;
    }

    public final GeneratedAiContentItem copy(int id, boolean started, boolean completed, GeneratedAiContentItemProgress progress, List<Integer> ids) {
        Intrinsics.checkNotNullParameter(progress, "progress");
        return new GeneratedAiContentItem(id, started, completed, progress, ids);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GeneratedAiContentItem)) {
            return false;
        }
        GeneratedAiContentItem generatedAiContentItem = (GeneratedAiContentItem) other;
        return this.id == generatedAiContentItem.id && this.started == generatedAiContentItem.started && this.completed == generatedAiContentItem.completed && Intrinsics.areEqual(this.progress, generatedAiContentItem.progress) && Intrinsics.areEqual(this.ids, generatedAiContentItem.ids);
    }

    public int hashCode() {
        int hashCode = ((((((Integer.hashCode(this.id) * 31) + Boolean.hashCode(this.started)) * 31) + Boolean.hashCode(this.completed)) * 31) + this.progress.hashCode()) * 31;
        List<Integer> list = this.ids;
        return hashCode + (list == null ? 0 : list.hashCode());
    }

    public String toString() {
        return "GeneratedAiContentItem(id=" + this.id + ", started=" + this.started + ", completed=" + this.completed + ", progress=" + this.progress + ", ids=" + this.ids + ")";
    }

    public GeneratedAiContentItem(int i, boolean z, boolean z2, GeneratedAiContentItemProgress progress, List<Integer> list) {
        Intrinsics.checkNotNullParameter(progress, "progress");
        this.id = i;
        this.started = z;
        this.completed = z2;
        this.progress = progress;
        this.ids = list;
    }

    public final int getId() {
        return this.id;
    }

    public final boolean getStarted() {
        return this.started;
    }

    public final boolean getCompleted() {
        return this.completed;
    }

    public final GeneratedAiContentItemProgress getProgress() {
        return this.progress;
    }

    public final List<Integer> getIds() {
        return this.ids;
    }
}
