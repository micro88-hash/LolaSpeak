package com.lolaspeak.lolaspeak.networking.model.grammar;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyWordsProgressRequest;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GrammarTopic.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0018\b\u0086\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001d\u001a\u00020\tHÆ\u0003J\u000f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0003JK\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0001J\u0013\u0010 \u001a\u00020\t2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020\u0003HÖ\u0001J\t\u0010#\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006$"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarTopic;", "", "id", "", "completed", "total", "name", "", "locked", "", "items", "", "Lcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarExercise;", "<init>", "(IIILjava/lang/String;ZLjava/util/List;)V", "getId", "()I", "getCompleted", "getTotal", "getName", "()Ljava/lang/String;", "getLocked", "()Z", "getItems", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class GrammarTopic {
    private final int completed;
    private final int id;
    private final List<GrammarExercise> items;
    private final boolean locked;
    private final String name;
    private final int total;

    public static /* synthetic */ GrammarTopic copy$default(GrammarTopic grammarTopic, int i, int i2, int i3, String str, boolean z, List list, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = grammarTopic.id;
        }
        if ((i4 & 2) != 0) {
            i2 = grammarTopic.completed;
        }
        if ((i4 & 4) != 0) {
            i3 = grammarTopic.total;
        }
        if ((i4 & 8) != 0) {
            str = grammarTopic.name;
        }
        if ((i4 & 16) != 0) {
            z = grammarTopic.locked;
        }
        if ((i4 & 32) != 0) {
            list = grammarTopic.items;
        }
        boolean z2 = z;
        List list2 = list;
        return grammarTopic.copy(i, i2, i3, str, z2, list2);
    }

    /* renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* renamed from: component2, reason: from getter */
    public final int getCompleted() {
        return this.completed;
    }

    /* renamed from: component3, reason: from getter */
    public final int getTotal() {
        return this.total;
    }

    /* renamed from: component4, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* renamed from: component5, reason: from getter */
    public final boolean getLocked() {
        return this.locked;
    }

    public final List<GrammarExercise> component6() {
        return this.items;
    }

    public final GrammarTopic copy(int id, int completed, int total, String name, boolean locked, List<GrammarExercise> items) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(items, "items");
        return new GrammarTopic(id, completed, total, name, locked, items);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GrammarTopic)) {
            return false;
        }
        GrammarTopic grammarTopic = (GrammarTopic) other;
        return this.id == grammarTopic.id && this.completed == grammarTopic.completed && this.total == grammarTopic.total && Intrinsics.areEqual(this.name, grammarTopic.name) && this.locked == grammarTopic.locked && Intrinsics.areEqual(this.items, grammarTopic.items);
    }

    public int hashCode() {
        return (((((((((Integer.hashCode(this.id) * 31) + Integer.hashCode(this.completed)) * 31) + Integer.hashCode(this.total)) * 31) + this.name.hashCode()) * 31) + Boolean.hashCode(this.locked)) * 31) + this.items.hashCode();
    }

    public String toString() {
        return "GrammarTopic(id=" + this.id + ", completed=" + this.completed + ", total=" + this.total + ", name=" + this.name + ", locked=" + this.locked + ", items=" + this.items + ")";
    }

    public GrammarTopic(int i, int i2, int i3, String name, boolean z, List<GrammarExercise> items) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(items, "items");
        this.id = i;
        this.completed = i2;
        this.total = i3;
        this.name = name;
        this.locked = z;
        this.items = items;
    }

    public final int getId() {
        return this.id;
    }

    public final int getCompleted() {
        return this.completed;
    }

    public final int getTotal() {
        return this.total;
    }

    public final String getName() {
        return this.name;
    }

    public final boolean getLocked() {
        return this.locked;
    }

    public final List<GrammarExercise> getItems() {
        return this.items;
    }
}
