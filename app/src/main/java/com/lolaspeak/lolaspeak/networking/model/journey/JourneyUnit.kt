package com.lolaspeak.lolaspeak.networking.model.journey;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: JourneyUnit.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003J9\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u00072\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001d\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u001e"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/journey/JourneyUnit;", "", "id", "", "name", "", "completed", "", "items", "", "Lcom/lolaspeak/lolaspeak/networking/model/journey/JourneyUnitItem;", "<init>", "(ILjava/lang/String;ZLjava/util/List;)V", "getId", "()I", "getName", "()Ljava/lang/String;", "getCompleted", "()Z", "getItems", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class JourneyUnit {
    private final boolean completed;
    private final int id;
    private final List<JourneyUnitItem> items;
    private final String name;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ JourneyUnit copy$default(JourneyUnit journeyUnit, int i, String str, boolean z, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = journeyUnit.id;
        }
        if ((i2 & 2) != 0) {
            str = journeyUnit.name;
        }
        if ((i2 & 4) != 0) {
            z = journeyUnit.completed;
        }
        if ((i2 & 8) != 0) {
            list = journeyUnit.items;
        }
        return journeyUnit.copy(i, str, z, list);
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
    public final boolean getCompleted() {
        return this.completed;
    }

    public final List<JourneyUnitItem> component4() {
        return this.items;
    }

    public final JourneyUnit copy(int id, String name, boolean completed, List<JourneyUnitItem> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        return new JourneyUnit(id, name, completed, items);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof JourneyUnit)) {
            return false;
        }
        JourneyUnit journeyUnit = (JourneyUnit) other;
        return this.id == journeyUnit.id && Intrinsics.areEqual(this.name, journeyUnit.name) && this.completed == journeyUnit.completed && Intrinsics.areEqual(this.items, journeyUnit.items);
    }

    public int hashCode() {
        int hashCode = Integer.hashCode(this.id) * 31;
        String str = this.name;
        return ((((hashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.completed)) * 31) + this.items.hashCode();
    }

    public String toString() {
        return "JourneyUnit(id=" + this.id + ", name=" + this.name + ", completed=" + this.completed + ", items=" + this.items + ")";
    }

    public JourneyUnit(int i, String str, boolean z, List<JourneyUnitItem> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        this.id = i;
        this.name = str;
        this.completed = z;
        this.items = items;
    }

    public final int getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final boolean getCompleted() {
        return this.completed;
    }

    public final List<JourneyUnitItem> getItems() {
        return this.items;
    }
}
