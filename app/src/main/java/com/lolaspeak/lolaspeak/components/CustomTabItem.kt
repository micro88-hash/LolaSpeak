package com.lolaspeak.lolaspeak.components;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.CustomTabLayout;
import io.sentry.Session;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CustomTabItem.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0006\u0010\u001c\u001a\u00020\u001dR\"\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u000b@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR \u0010\u000f\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00078\u0006@BX\u0087\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R \u0010\u0012\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00078\u0006@BX\u0087\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\"\u0010\u0014\u001a\u0004\u0018\u00010\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u000b@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000eR\u001e\u0010\u0017\u001a\u00020\u00162\u0006\u0010\n\u001a\u00020\u0016@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u001e\u0010\u001a\u001a\u00020\u00162\u0006\u0010\n\u001a\u00020\u0016@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0019¨\u0006\u001e"}, d2 = {"Lcom/lolaspeak/lolaspeak/components/CustomTabItem;", "Landroid/view/View;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "value", "", "tabTitle", "getTabTitle", "()Ljava/lang/String;", "tabIconNormal", "getTabIconNormal", "()I", "tabIconSelected", "getTabIconSelected", "tabTag", "getTabTag", "", "tabAlphaNormal", "getTabAlphaNormal", "()F", "tabAlphaSelected", "getTabAlphaSelected", "toTabItemData", "Lcom/lolaspeak/lolaspeak/components/CustomTabLayout$TabItem;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class CustomTabItem extends View {
    private float tabAlphaNormal;
    private float tabAlphaSelected;
    private int tabIconNormal;
    private int tabIconSelected;
    private String tabTag;
    private String tabTitle;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CustomTabItem(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CustomTabItem(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomTabItem(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.tabAlphaNormal = 1.0f;
        this.tabAlphaSelected = 1.0f;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.CustomTabItem);
        Intrinsics.checkNotNullExpressionValue(obtainStyledAttributes, "obtainStyledAttributes(...)");
        try {
            this.tabTitle = obtainStyledAttributes.getString(R.styleable.CustomTabItem_tabText);
            this.tabIconNormal = obtainStyledAttributes.getResourceId(R.styleable.CustomTabItem_tabIconNormal, 0);
            this.tabIconSelected = obtainStyledAttributes.getResourceId(R.styleable.CustomTabItem_tabIconSelected, 0);
            this.tabTag = obtainStyledAttributes.getString(R.styleable.CustomTabItem_tabTag);
            this.tabAlphaNormal = obtainStyledAttributes.getFloat(R.styleable.CustomTabItem_tabAlphaNormal, 1.0f);
            this.tabAlphaSelected = obtainStyledAttributes.getFloat(R.styleable.CustomTabItem_tabAlphaSelected, 1.0f);
            obtainStyledAttributes.recycle();
            setVisibility(8);
        } catch (Throwable th) {
            obtainStyledAttributes.recycle();
            throw th;
        }
    }

    public /* synthetic */ CustomTabItem(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public final String getTabTitle() {
        return this.tabTitle;
    }

    public final int getTabIconNormal() {
        return this.tabIconNormal;
    }

    public final int getTabIconSelected() {
        return this.tabIconSelected;
    }

    public final String getTabTag() {
        return this.tabTag;
    }

    public final float getTabAlphaNormal() {
        return this.tabAlphaNormal;
    }

    public final float getTabAlphaSelected() {
        return this.tabAlphaSelected;
    }

    public final CustomTabLayout.TabItem toTabItemData() {
        String str = this.tabTitle;
        if (str == null) {
            str = "";
        }
        return new CustomTabLayout.TabItem(str, this.tabIconNormal, this.tabIconSelected, this.tabTag, this.tabAlphaNormal, this.tabAlphaSelected);
    }
}
