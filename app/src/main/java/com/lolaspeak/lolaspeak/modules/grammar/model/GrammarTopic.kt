package com.lolaspeak.lolaspeak.modules.grammar.model;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarExercise;
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyWordsProgressRequest;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GrammarTopic.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0019\b\u0086\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u000e\u0010\u000fB!\b\u0016\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010\u0013J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0007HÆ\u0003J\t\u0010\"\u001a\u00020\tHÆ\u0003J\t\u0010#\u001a\u00020\tHÆ\u0003J\u000f\u0010$\u001a\b\u0012\u0004\u0012\u00020\r0\fHÆ\u0003JU\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fHÆ\u0001J\u0013\u0010&\u001a\u00020\t2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010(\u001a\u00020\u0003HÖ\u0001J\t\u0010)\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u001bR\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d¨\u0006*"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/grammar/model/GrammarTopic;", "", "id", "", "completed", "total", "name", "", "available", "", "isExpanded", "exercises", "", "Lcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarExercise;", "<init>", "(IIILjava/lang/String;ZZLjava/util/List;)V", "model", "Lcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarTopic;", "isSubscribed", "(Lcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarTopic;ZZ)V", "getId", "()I", "getCompleted", "getTotal", "getName", "()Ljava/lang/String;", "getAvailable", "()Z", "getExercises", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class GrammarTopic {
    private final boolean available;
    private final int completed;
    private final List<GrammarExercise> exercises;
    private final int id;
    private final boolean isExpanded;
    private final String name;
    private final int total;

    public static /* synthetic */ GrammarTopic copy$default(GrammarTopic grammarTopic, int i, int i2, int i3, String str, boolean z, boolean z2, List list, int i4, Object obj) {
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
            z = grammarTopic.available;
        }
        if ((i4 & 32) != 0) {
            z2 = grammarTopic.isExpanded;
        }
        if ((i4 & 64) != 0) {
            list = grammarTopic.exercises;
        }
        boolean z3 = z2;
        List list2 = list;
        boolean z4 = z;
        int i5 = i3;
        return grammarTopic.copy(i, i2, i5, str, z4, z3, list2);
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
    public final boolean getAvailable() {
        return this.available;
    }

    /* renamed from: component6, reason: from getter */
    public final boolean getIsExpanded() {
        return this.isExpanded;
    }

    public final List<GrammarExercise> component7() {
        return this.exercises;
    }

    public final GrammarTopic copy(int id, int completed, int total, String name, boolean available, boolean isExpanded, List<GrammarExercise> exercises) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(exercises, "exercises");
        return new GrammarTopic(id, completed, total, name, available, isExpanded, exercises);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GrammarTopic)) {
            return false;
        }
        GrammarTopic grammarTopic = (GrammarTopic) other;
        return this.id == grammarTopic.id && this.completed == grammarTopic.completed && this.total == grammarTopic.total && Intrinsics.areEqual(this.name, grammarTopic.name) && this.available == grammarTopic.available && this.isExpanded == grammarTopic.isExpanded && Intrinsics.areEqual(this.exercises, grammarTopic.exercises);
    }

    public int hashCode() {
        return (((((((((((Integer.hashCode(this.id) * 31) + Integer.hashCode(this.completed)) * 31) + Integer.hashCode(this.total)) * 31) + this.name.hashCode()) * 31) + Boolean.hashCode(this.available)) * 31) + Boolean.hashCode(this.isExpanded)) * 31) + this.exercises.hashCode();
    }

    public String toString() {
        return "GrammarTopic(id=" + this.id + ", completed=" + this.completed + ", total=" + this.total + ", name=" + this.name + ", available=" + this.available + ", isExpanded=" + this.isExpanded + ", exercises=" + this.exercises + ")";
    }

    public GrammarTopic(int i, int i2, int i3, String name, boolean z, boolean z2, List<GrammarExercise> exercises) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(exercises, "exercises");
        this.id = i;
        this.completed = i2;
        this.total = i3;
        this.name = name;
        this.available = z;
        this.isExpanded = z2;
        this.exercises = exercises;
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

    public final boolean getAvailable() {
        return this.available;
    }

    public final boolean isExpanded() {
        return this.isExpanded;
    }

    public final List<GrammarExercise> getExercises() {
        return this.exercises;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GrammarTopic(com.lolaspeak.lolaspeak.networking.model.grammar.GrammarTopic model, boolean z, boolean z2) {
        this(model.getId(), model.getCompleted(), model.getTotal(), model.getName(), !model.getLocked() || z, z2, model.getItems());
        Intrinsics.checkNotNullParameter(model, "model");
    }
}
