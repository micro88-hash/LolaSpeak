package com.lolaspeak.lolaspeak.modules.languagetest.model;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.FirstLaunchListItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: VocabularyTestPage.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/languagetest/model/VocabularyTestPage;", "", "level", "Lcom/lolaspeak/lolaspeak/modules/languagetest/model/VocabularyTestWordsLevel;", "items", "", "Lcom/lolaspeak/lolaspeak/modules/firstlaunch/model/FirstLaunchListItem;", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/languagetest/model/VocabularyTestWordsLevel;Ljava/util/List;)V", "getLevel", "()Lcom/lolaspeak/lolaspeak/modules/languagetest/model/VocabularyTestWordsLevel;", "getItems", "()Ljava/util/List;", "setItems", "(Ljava/util/List;)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class VocabularyTestPage {
    private List<FirstLaunchListItem> items;
    private final VocabularyTestWordsLevel level;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ VocabularyTestPage copy$default(VocabularyTestPage vocabularyTestPage, VocabularyTestWordsLevel vocabularyTestWordsLevel, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            vocabularyTestWordsLevel = vocabularyTestPage.level;
        }
        if ((i & 2) != 0) {
            list = vocabularyTestPage.items;
        }
        return vocabularyTestPage.copy(vocabularyTestWordsLevel, list);
    }

    /* renamed from: component1, reason: from getter */
    public final VocabularyTestWordsLevel getLevel() {
        return this.level;
    }

    public final List<FirstLaunchListItem> component2() {
        return this.items;
    }

    public final VocabularyTestPage copy(VocabularyTestWordsLevel level, List<FirstLaunchListItem> items) {
        Intrinsics.checkNotNullParameter(level, "level");
        Intrinsics.checkNotNullParameter(items, "items");
        return new VocabularyTestPage(level, items);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VocabularyTestPage)) {
            return false;
        }
        VocabularyTestPage vocabularyTestPage = (VocabularyTestPage) other;
        return this.level == vocabularyTestPage.level && Intrinsics.areEqual(this.items, vocabularyTestPage.items);
    }

    public int hashCode() {
        return (this.level.hashCode() * 31) + this.items.hashCode();
    }

    public String toString() {
        return "VocabularyTestPage(level=" + this.level + ", items=" + this.items + ")";
    }

    public VocabularyTestPage(VocabularyTestWordsLevel level, List<FirstLaunchListItem> items) {
        Intrinsics.checkNotNullParameter(level, "level");
        Intrinsics.checkNotNullParameter(items, "items");
        this.level = level;
        this.items = items;
    }

    public final VocabularyTestWordsLevel getLevel() {
        return this.level;
    }

    public final List<FirstLaunchListItem> getItems() {
        return this.items;
    }

    public final void setItems(List<FirstLaunchListItem> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.items = list;
    }
}
