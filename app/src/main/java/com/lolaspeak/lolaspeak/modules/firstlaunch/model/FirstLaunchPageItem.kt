package com.lolaspeak.lolaspeak.modules.firstlaunch.model;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FirstLaunchPageItem.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0018\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\bHÆ\u0003J\t\u0010\u001e\u001a\u00020\bHÆ\u0003J\t\u0010\u001f\u001a\u00020\u000bHÆ\u0003JA\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0013\u0010!\u001a\u00020\b2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020$HÖ\u0001J\t\u0010%\u001a\u00020\u000bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006&"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/firstlaunch/model/FirstLaunchPageItem;", "", "type", "Lcom/lolaspeak/lolaspeak/modules/firstlaunch/model/FirstLaunchPageType;", "items", "", "Lcom/lolaspeak/lolaspeak/modules/firstlaunch/model/FirstLaunchListItem;", "itemsMatchParentWidth", "", "multiselect", "textValue", "", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/firstlaunch/model/FirstLaunchPageType;Ljava/util/List;ZZLjava/lang/String;)V", "getType", "()Lcom/lolaspeak/lolaspeak/modules/firstlaunch/model/FirstLaunchPageType;", "getItems", "()Ljava/util/List;", "setItems", "(Ljava/util/List;)V", "getItemsMatchParentWidth", "()Z", "getMultiselect", "getTextValue", "()Ljava/lang/String;", "setTextValue", "(Ljava/lang/String;)V", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class FirstLaunchPageItem {
    private List<FirstLaunchListItem> items;
    private final boolean itemsMatchParentWidth;
    private final boolean multiselect;
    private String textValue;
    private final FirstLaunchPageType type;

    public static /* synthetic */ FirstLaunchPageItem copy$default(FirstLaunchPageItem firstLaunchPageItem, FirstLaunchPageType firstLaunchPageType, List list, boolean z, boolean z2, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            firstLaunchPageType = firstLaunchPageItem.type;
        }
        if ((i & 2) != 0) {
            list = firstLaunchPageItem.items;
        }
        if ((i & 4) != 0) {
            z = firstLaunchPageItem.itemsMatchParentWidth;
        }
        if ((i & 8) != 0) {
            z2 = firstLaunchPageItem.multiselect;
        }
        if ((i & 16) != 0) {
            str = firstLaunchPageItem.textValue;
        }
        String str2 = str;
        boolean z3 = z;
        return firstLaunchPageItem.copy(firstLaunchPageType, list, z3, z2, str2);
    }

    /* renamed from: component1, reason: from getter */
    public final FirstLaunchPageType getType() {
        return this.type;
    }

    public final List<FirstLaunchListItem> component2() {
        return this.items;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getItemsMatchParentWidth() {
        return this.itemsMatchParentWidth;
    }

    /* renamed from: component4, reason: from getter */
    public final boolean getMultiselect() {
        return this.multiselect;
    }

    /* renamed from: component5, reason: from getter */
    public final String getTextValue() {
        return this.textValue;
    }

    public final FirstLaunchPageItem copy(FirstLaunchPageType type, List<FirstLaunchListItem> items, boolean itemsMatchParentWidth, boolean multiselect, String textValue) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(textValue, "textValue");
        return new FirstLaunchPageItem(type, items, itemsMatchParentWidth, multiselect, textValue);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FirstLaunchPageItem)) {
            return false;
        }
        FirstLaunchPageItem firstLaunchPageItem = (FirstLaunchPageItem) other;
        return this.type == firstLaunchPageItem.type && Intrinsics.areEqual(this.items, firstLaunchPageItem.items) && this.itemsMatchParentWidth == firstLaunchPageItem.itemsMatchParentWidth && this.multiselect == firstLaunchPageItem.multiselect && Intrinsics.areEqual(this.textValue, firstLaunchPageItem.textValue);
    }

    public int hashCode() {
        return (((((((this.type.hashCode() * 31) + this.items.hashCode()) * 31) + Boolean.hashCode(this.itemsMatchParentWidth)) * 31) + Boolean.hashCode(this.multiselect)) * 31) + this.textValue.hashCode();
    }

    public String toString() {
        return "FirstLaunchPageItem(type=" + this.type + ", items=" + this.items + ", itemsMatchParentWidth=" + this.itemsMatchParentWidth + ", multiselect=" + this.multiselect + ", textValue=" + this.textValue + ")";
    }

    public FirstLaunchPageItem(FirstLaunchPageType type, List<FirstLaunchListItem> items, boolean z, boolean z2, String textValue) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(textValue, "textValue");
        this.type = type;
        this.items = items;
        this.itemsMatchParentWidth = z;
        this.multiselect = z2;
        this.textValue = textValue;
    }

    public final FirstLaunchPageType getType() {
        return this.type;
    }

    public final List<FirstLaunchListItem> getItems() {
        return this.items;
    }

    public final void setItems(List<FirstLaunchListItem> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.items = list;
    }

    public final boolean getItemsMatchParentWidth() {
        return this.itemsMatchParentWidth;
    }

    public final boolean getMultiselect() {
        return this.multiselect;
    }

    public /* synthetic */ FirstLaunchPageItem(FirstLaunchPageType firstLaunchPageType, List list, boolean z, boolean z2, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(firstLaunchPageType, list, z, z2, (i & 16) != 0 ? "" : str);
    }

    public final String getTextValue() {
        return this.textValue;
    }

    public final void setTextValue(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.textValue = str;
    }
}
