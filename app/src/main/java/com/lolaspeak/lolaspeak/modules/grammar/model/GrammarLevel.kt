package com.lolaspeak.lolaspeak.modules.grammar.model;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GrammarLevel.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tB\u0011\b\u0016\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\b\u0010\fJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0007HÆ\u0003J'\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001b\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001c"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/grammar/model/GrammarLevel;", "", "id", "", "name", "", "progress", "", "<init>", "(ILjava/lang/String;F)V", "model", "Lcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarLevel;", "(Lcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarLevel;)V", "getId", "()I", "getName", "()Ljava/lang/String;", "getProgress", "()F", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class GrammarLevel {
    private final int id;
    private final String name;
    private final float progress;

    public static /* synthetic */ GrammarLevel copy$default(GrammarLevel grammarLevel, int i, String str, float f, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = grammarLevel.id;
        }
        if ((i2 & 2) != 0) {
            str = grammarLevel.name;
        }
        if ((i2 & 4) != 0) {
            f = grammarLevel.progress;
        }
        return grammarLevel.copy(i, str, f);
    }

    /* renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* renamed from: component3, reason: from getter */
    public final float getProgress() {
        return this.progress;
    }

    public final GrammarLevel copy(int id, String name, float progress) {
        Intrinsics.checkNotNullParameter(name, "name");
        return new GrammarLevel(id, name, progress);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GrammarLevel)) {
            return false;
        }
        GrammarLevel grammarLevel = (GrammarLevel) other;
        return this.id == grammarLevel.id && Intrinsics.areEqual(this.name, grammarLevel.name) && Float.compare(this.progress, grammarLevel.progress) == 0;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.id) * 31) + this.name.hashCode()) * 31) + Float.hashCode(this.progress);
    }

    public String toString() {
        return "GrammarLevel(id=" + this.id + ", name=" + this.name + ", progress=" + this.progress + ")";
    }

    public GrammarLevel(int i, String name, float f) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.id = i;
        this.name = name;
        this.progress = f;
    }

    public final int getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final float getProgress() {
        return this.progress;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GrammarLevel(com.lolaspeak.lolaspeak.networking.model.grammar.GrammarLevel model) {
        this(model.getId(), model.getName(), model.getTotal() != 0 ? model.getCompleted() / model.getTotal() : 0.0f);
        Intrinsics.checkNotNullParameter(model, "model");
    }
}
