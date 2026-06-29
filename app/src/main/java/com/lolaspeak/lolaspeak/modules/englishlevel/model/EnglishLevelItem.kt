package com.lolaspeak.lolaspeak.modules.englishlevel.model;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.EnglishLevel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EnglishLevelItem.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/englishlevel/model/EnglishLevelItem;", "", "englishLevel", "Lcom/lolaspeak/lolaspeak/modules/firstlaunch/model/EnglishLevel;", "selected", "", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/firstlaunch/model/EnglishLevel;Z)V", "getEnglishLevel", "()Lcom/lolaspeak/lolaspeak/modules/firstlaunch/model/EnglishLevel;", "getSelected", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class EnglishLevelItem {
    private final EnglishLevel englishLevel;
    private final boolean selected;

    public static /* synthetic */ EnglishLevelItem copy$default(EnglishLevelItem englishLevelItem, EnglishLevel englishLevel, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            englishLevel = englishLevelItem.englishLevel;
        }
        if ((i & 2) != 0) {
            z = englishLevelItem.selected;
        }
        return englishLevelItem.copy(englishLevel, z);
    }

    /* renamed from: component1, reason: from getter */
    public final EnglishLevel getEnglishLevel() {
        return this.englishLevel;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getSelected() {
        return this.selected;
    }

    public final EnglishLevelItem copy(EnglishLevel englishLevel, boolean selected) {
        Intrinsics.checkNotNullParameter(englishLevel, "englishLevel");
        return new EnglishLevelItem(englishLevel, selected);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EnglishLevelItem)) {
            return false;
        }
        EnglishLevelItem englishLevelItem = (EnglishLevelItem) other;
        return this.englishLevel == englishLevelItem.englishLevel && this.selected == englishLevelItem.selected;
    }

    public int hashCode() {
        return (this.englishLevel.hashCode() * 31) + Boolean.hashCode(this.selected);
    }

    public String toString() {
        return "EnglishLevelItem(englishLevel=" + this.englishLevel + ", selected=" + this.selected + ")";
    }

    public EnglishLevelItem(EnglishLevel englishLevel, boolean z) {
        Intrinsics.checkNotNullParameter(englishLevel, "englishLevel");
        this.englishLevel = englishLevel;
        this.selected = z;
    }

    public final EnglishLevel getEnglishLevel() {
        return this.englishLevel;
    }

    public final boolean getSelected() {
        return this.selected;
    }
}
