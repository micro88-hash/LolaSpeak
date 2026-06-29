package com.lolaspeak.lolaspeak.modules.custompractice.model;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SearchPromptItem.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0007HÆ\u0003J)\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00052\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0018"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/custompractice/model/SearchPromptItem;", "", "promptText", "", "isContentItem", "", "contentDisplayData", "Lcom/lolaspeak/lolaspeak/modules/custompractice/model/AiContentDisplayData;", "<init>", "(Ljava/lang/String;ZLcom/lolaspeak/lolaspeak/modules/custompractice/model/AiContentDisplayData;)V", "getPromptText", "()Ljava/lang/String;", "()Z", "getContentDisplayData", "()Lcom/lolaspeak/lolaspeak/modules/custompractice/model/AiContentDisplayData;", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class SearchPromptItem {
    private final AiContentDisplayData contentDisplayData;
    private final boolean isContentItem;
    private final String promptText;

    public static /* synthetic */ SearchPromptItem copy$default(SearchPromptItem searchPromptItem, String str, boolean z, AiContentDisplayData aiContentDisplayData, int i, Object obj) {
        if ((i & 1) != 0) {
            str = searchPromptItem.promptText;
        }
        if ((i & 2) != 0) {
            z = searchPromptItem.isContentItem;
        }
        if ((i & 4) != 0) {
            aiContentDisplayData = searchPromptItem.contentDisplayData;
        }
        return searchPromptItem.copy(str, z, aiContentDisplayData);
    }

    /* renamed from: component1, reason: from getter */
    public final String getPromptText() {
        return this.promptText;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getIsContentItem() {
        return this.isContentItem;
    }

    /* renamed from: component3, reason: from getter */
    public final AiContentDisplayData getContentDisplayData() {
        return this.contentDisplayData;
    }

    public final SearchPromptItem copy(String promptText, boolean isContentItem, AiContentDisplayData contentDisplayData) {
        Intrinsics.checkNotNullParameter(promptText, "promptText");
        return new SearchPromptItem(promptText, isContentItem, contentDisplayData);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SearchPromptItem)) {
            return false;
        }
        SearchPromptItem searchPromptItem = (SearchPromptItem) other;
        return Intrinsics.areEqual(this.promptText, searchPromptItem.promptText) && this.isContentItem == searchPromptItem.isContentItem && Intrinsics.areEqual(this.contentDisplayData, searchPromptItem.contentDisplayData);
    }

    public int hashCode() {
        int hashCode = ((this.promptText.hashCode() * 31) + Boolean.hashCode(this.isContentItem)) * 31;
        AiContentDisplayData aiContentDisplayData = this.contentDisplayData;
        return hashCode + (aiContentDisplayData == null ? 0 : aiContentDisplayData.hashCode());
    }

    public String toString() {
        return "SearchPromptItem(promptText=" + this.promptText + ", isContentItem=" + this.isContentItem + ", contentDisplayData=" + this.contentDisplayData + ")";
    }

    public SearchPromptItem(String promptText, boolean z, AiContentDisplayData aiContentDisplayData) {
        Intrinsics.checkNotNullParameter(promptText, "promptText");
        this.promptText = promptText;
        this.isContentItem = z;
        this.contentDisplayData = aiContentDisplayData;
    }

    public final String getPromptText() {
        return this.promptText;
    }

    public final boolean isContentItem() {
        return this.isContentItem;
    }

    public final AiContentDisplayData getContentDisplayData() {
        return this.contentDisplayData;
    }
}
