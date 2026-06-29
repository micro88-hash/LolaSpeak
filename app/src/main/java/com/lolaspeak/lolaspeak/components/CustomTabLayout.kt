package com.lolaspeak.lolaspeak.components;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.lolaspeak.lolaspeak.R;
import io.sentry.Session;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CustomTabLayout.kt */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0011\u0018\u00002\u00020\u0001:\u0001<B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\u001f\u001a\u00020\u0018H\u0014J\u0010\u0010 \u001a\u00020\u00182\b\b\u0001\u0010!\u001a\u00020\u0007J\u0010\u0010\"\u001a\u00020\u00182\b\b\u0001\u0010!\u001a\u00020\u0007J\u000e\u0010#\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0010J\u0014\u0010$\u001a\u00020\u00182\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00100&J>\u0010'\u001a\u00020\u001826\u0010(\u001a2\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0017\u0012\u0004\u0012\u00020\u00180\u0013J>\u0010)\u001a\u00020\u001826\u0010(\u001a2\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0017\u0012\u0004\u0012\u00020\u00180\u0013J\"\u0010*\u001a\u00020\u00182\u0006\u0010\u0016\u001a\u00020\u00072\b\b\u0002\u0010+\u001a\u00020,2\b\b\u0002\u0010-\u001a\u00020,J\u0006\u0010.\u001a\u00020\u0007J0\u0010/\u001a\u00020\u00182\u0006\u00100\u001a\u00020,2\u0006\u00101\u001a\u00020\u00072\u0006\u00102\u001a\u00020\u00072\u0006\u00103\u001a\u00020\u00072\u0006\u00104\u001a\u00020\u0007H\u0014J\u0018\u00105\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u0007H\u0002J\b\u00106\u001a\u00020\u0018H\u0002J\u0018\u00107\u001a\u00020\u00182\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u00108\u001a\u00020,H\u0002J\u0018\u00109\u001a\u00020\u00182\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010+\u001a\u00020,H\u0002J\b\u0010:\u001a\u00020\u0018H\u0002J\b\u0010;\u001a\u00020\u0018H\u0002R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R@\u0010\u0012\u001a4\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0017\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R@\u0010\u0019\u001a4\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0017\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u001a\u001a\u00020\u00078\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u001b\u001a\u00020\u00078\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006="}, d2 = {"Lcom/lolaspeak/lolaspeak/components/CustomTabLayout;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "tabViews", "", "Landroid/view/View;", "getTabViews", "()Ljava/util/List;", "tabs", "Lcom/lolaspeak/lolaspeak/components/CustomTabLayout$TabItem;", "selectedTab", "onTabSelectedListener", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "position", "tab", "", "onSelectedTabClickListener", "tabItemLayoutRes", "tabIndicatorLayoutRes", "indicatorView", "tabContainer", "Landroid/widget/LinearLayout;", "onFinishInflate", "setTabItemLayout", "layoutRes", "setTabIndicatorLayout", "addTab", "addTabs", "tabList", "", "setOnTabSelectedListener", "listener", "setOnSelectedTabClickListener", "selectTab", "animate", "", "withListener", "getCurrentTab", "onLayout", "changed", "left", "top", "right", "bottom", "addTabView", "setupIndicator", "updateTabSelection", "isSelected", "moveIndicator", "refreshTabs", "refreshIndicator", "TabItem", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class CustomTabLayout extends FrameLayout {
    private View indicatorView;
    private Function2<? super Integer, ? super TabItem, Unit> onSelectedTabClickListener;
    private Function2<? super Integer, ? super TabItem, Unit> onTabSelectedListener;
    private int selectedTab;
    private final LinearLayout tabContainer;
    private int tabIndicatorLayoutRes;
    private int tabItemLayoutRes;
    private final List<View> tabViews;
    private final List<TabItem> tabs;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CustomTabLayout(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CustomTabLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomTabLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.tabViews = new ArrayList();
        this.tabs = new ArrayList();
        this.tabItemLayoutRes = R.layout.ai_tab_layout_item;
        this.tabIndicatorLayoutRes = R.layout.ai_tab_layout_indicator;
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
        this.tabContainer = linearLayout;
        addView(linearLayout);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.CustomTabLayout);
        Intrinsics.checkNotNullExpressionValue(obtainStyledAttributes, "obtainStyledAttributes(...)");
        try {
            this.tabItemLayoutRes = obtainStyledAttributes.getResourceId(R.styleable.CustomTabLayout_tabItemLayout, R.layout.ai_tab_layout_item);
            this.tabIndicatorLayoutRes = obtainStyledAttributes.getResourceId(R.styleable.CustomTabLayout_tabIndicatorLayout, R.layout.ai_tab_layout_indicator);
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    public /* synthetic */ CustomTabLayout(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* compiled from: CustomTabLayout.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BE\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0003\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0001\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÆ\u0003J\t\u0010\u001b\u001a\u00020\tHÆ\u0003J\t\u0010\u001c\u001a\u00020\tHÆ\u0003JG\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00052\b\b\u0003\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00012\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\tHÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\u0005HÖ\u0001J\t\u0010\"\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015¨\u0006#"}, d2 = {"Lcom/lolaspeak/lolaspeak/components/CustomTabLayout$TabItem;", "", "title", "", "iconNormal", "", "iconSelected", "tag", "alphaNormal", "", "alphaSelected", "<init>", "(Ljava/lang/String;IILjava/lang/Object;FF)V", "getTitle", "()Ljava/lang/String;", "getIconNormal", "()I", "getIconSelected", "getTag", "()Ljava/lang/Object;", "getAlphaNormal", "()F", "getAlphaSelected", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class TabItem {
        private final float alphaNormal;
        private final float alphaSelected;
        private final int iconNormal;
        private final int iconSelected;
        private final Object tag;
        private final String title;

        public TabItem() {
            this(null, 0, 0, null, 0.0f, 0.0f, 63, null);
        }

        public static /* synthetic */ TabItem copy$default(TabItem tabItem, String str, int i, int i2, Object obj, float f, float f2, int i3, Object obj2) {
            if ((i3 & 1) != 0) {
                str = tabItem.title;
            }
            if ((i3 & 2) != 0) {
                i = tabItem.iconNormal;
            }
            if ((i3 & 4) != 0) {
                i2 = tabItem.iconSelected;
            }
            if ((i3 & 8) != 0) {
                obj = tabItem.tag;
            }
            if ((i3 & 16) != 0) {
                f = tabItem.alphaNormal;
            }
            if ((i3 & 32) != 0) {
                f2 = tabItem.alphaSelected;
            }
            float f3 = f;
            float f4 = f2;
            return tabItem.copy(str, i, i2, obj, f3, f4);
        }

        /* renamed from: component1, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* renamed from: component2, reason: from getter */
        public final int getIconNormal() {
            return this.iconNormal;
        }

        /* renamed from: component3, reason: from getter */
        public final int getIconSelected() {
            return this.iconSelected;
        }

        /* renamed from: component4, reason: from getter */
        public final Object getTag() {
            return this.tag;
        }

        /* renamed from: component5, reason: from getter */
        public final float getAlphaNormal() {
            return this.alphaNormal;
        }

        /* renamed from: component6, reason: from getter */
        public final float getAlphaSelected() {
            return this.alphaSelected;
        }

        public final TabItem copy(String title, int iconNormal, int iconSelected, Object tag, float alphaNormal, float alphaSelected) {
            Intrinsics.checkNotNullParameter(title, "title");
            return new TabItem(title, iconNormal, iconSelected, tag, alphaNormal, alphaSelected);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TabItem)) {
                return false;
            }
            TabItem tabItem = (TabItem) other;
            return Intrinsics.areEqual(this.title, tabItem.title) && this.iconNormal == tabItem.iconNormal && this.iconSelected == tabItem.iconSelected && Intrinsics.areEqual(this.tag, tabItem.tag) && Float.compare(this.alphaNormal, tabItem.alphaNormal) == 0 && Float.compare(this.alphaSelected, tabItem.alphaSelected) == 0;
        }

        public int hashCode() {
            int hashCode = ((((this.title.hashCode() * 31) + Integer.hashCode(this.iconNormal)) * 31) + Integer.hashCode(this.iconSelected)) * 31;
            Object obj = this.tag;
            return ((((hashCode + (obj == null ? 0 : obj.hashCode())) * 31) + Float.hashCode(this.alphaNormal)) * 31) + Float.hashCode(this.alphaSelected);
        }

        public String toString() {
            return "TabItem(title=" + this.title + ", iconNormal=" + this.iconNormal + ", iconSelected=" + this.iconSelected + ", tag=" + this.tag + ", alphaNormal=" + this.alphaNormal + ", alphaSelected=" + this.alphaSelected + ")";
        }

        public TabItem(String title, int i, int i2, Object obj, float f, float f2) {
            Intrinsics.checkNotNullParameter(title, "title");
            this.title = title;
            this.iconNormal = i;
            this.iconSelected = i2;
            this.tag = obj;
            this.alphaNormal = f;
            this.alphaSelected = f2;
        }

        /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
            java.lang.NullPointerException
            */
        public /* synthetic */ TabItem(java.lang.String r2, int r3, int r4, java.lang.Object r5, float r6, float r7, int r8, kotlin.jvm.internal.DefaultConstructorMarker r9) {
            /*
                r1 = this;
                r9 = r8 & 1
                if (r9 == 0) goto L6
                java.lang.String r2 = ""
            L6:
                r9 = r8 & 2
                r0 = 0
                if (r9 == 0) goto Lc
                r3 = r0
            Lc:
                r9 = r8 & 4
                if (r9 == 0) goto L11
                r4 = r0
            L11:
                r9 = r8 & 8
                if (r9 == 0) goto L16
                r5 = 0
            L16:
                r9 = r8 & 16
                r0 = 1065353216(0x3f800000, float:1.0)
                if (r9 == 0) goto L1d
                r6 = r0
            L1d:
                r8 = r8 & 32
                if (r8 == 0) goto L29
                r9 = r0
                r7 = r5
                r8 = r6
                r5 = r3
                r6 = r4
                r3 = r1
                r4 = r2
                goto L30
            L29:
                r9 = r7
                r8 = r6
                r6 = r4
                r7 = r5
                r4 = r2
                r5 = r3
                r3 = r1
            L30:
                r3.<init>(r4, r5, r6, r7, r8, r9)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.components.CustomTabLayout.TabItem.<init>(java.lang.String, int, int, java.lang.Object, float, float, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
        }






    }

    public final List<View> getTabViews() {
        return this.tabViews;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        ArrayList arrayList = new ArrayList();
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof CustomTabItem) {
                arrayList.add(childAt);
            }
        }
        ArrayList arrayList2 = arrayList;
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            removeView((CustomTabItem) it.next());
        }
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            addTab(((CustomTabItem) it2.next()).toTabItemData());
        }
    }

    public final void setTabItemLayout(int layoutRes) {
        this.tabItemLayoutRes = layoutRes;
        refreshTabs();
    }

    public final void setTabIndicatorLayout(int layoutRes) {
        this.tabIndicatorLayoutRes = layoutRes;
        refreshIndicator();
    }

    public final void addTab(TabItem tab) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        this.tabs.add(tab);
        addTabView(tab, this.tabs.size() - 1);
    }

    public final void addTabs(List<TabItem> tabList) {
        Intrinsics.checkNotNullParameter(tabList, "tabList");
        Iterator<T> it = tabList.iterator();
        while (it.hasNext()) {
            addTab((TabItem) it.next());
        }
    }

    public final void setOnTabSelectedListener(Function2<? super Integer, ? super TabItem, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onTabSelectedListener = listener;
    }

    public final void setOnSelectedTabClickListener(Function2<? super Integer, ? super TabItem, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onSelectedTabClickListener = listener;
    }

    public static /* synthetic */ void selectTab$default(CustomTabLayout customTabLayout, int i, boolean z, boolean z2, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = true;
        }
        if ((i2 & 4) != 0) {
            z2 = true;
        }
        customTabLayout.selectTab(i, z, z2);
    }

    public final void selectTab(int position, boolean animate, boolean withListener) {
        int i;
        Function2<? super Integer, ? super TabItem, Unit> function2;
        if (position < 0 || position >= this.tabs.size() || position == (i = this.selectedTab)) {
            return;
        }
        updateTabSelection(i, false);
        this.selectedTab = position;
        updateTabSelection(position, true);
        moveIndicator(position, animate);
        if (!withListener || (function2 = this.onTabSelectedListener) == null) {
            return;
        }
        function2.invoke(Integer.valueOf(position), this.tabs.get(position));
    }

    /* renamed from: getCurrentTab, reason: from getter */
    public final int getSelectedTab() {
        return this.selectedTab;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean changed, int left, int top, int right, int bottom) {
        super.onLayout(changed, left, top, right, bottom);
        if (!changed || this.tabs.isEmpty() || this.tabViews.isEmpty()) {
            return;
        }
        setupIndicator();
    }

    private final void addTabView(TabItem tab, final int position) {
        View inflate = LayoutInflater.from(getContext()).inflate(this.tabItemLayoutRes, (ViewGroup) this.tabContainer, false);
        TextView textView = (TextView) inflate.findViewById(R.id.tabTitle);
        if (textView != null) {
            textView.setText(tab.getTitle());
        }
        ImageView imageView = (ImageView) inflate.findViewById(R.id.tabIcon);
        if (imageView != null) {
            if (tab.getIconNormal() != 0) {
                imageView.setImageResource(tab.getIconNormal());
                imageView.setVisibility(0);
            } else {
                imageView.setVisibility(8);
            }
        }
        Intrinsics.checkNotNull(inflate);
        ViewGroup.LayoutParams layoutParams = inflate.getLayoutParams();
        if (layoutParams != null) {
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
            layoutParams2.weight = 1.0f;
            inflate.setLayoutParams(layoutParams2);
            inflate.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.components.CustomTabLayout$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    CustomTabLayout.addTabView$lambda$2(position, this, view);
                }
            });
            this.tabViews.add(inflate);
            this.tabContainer.addView(inflate);
            updateTabSelection(position, position == this.selectedTab);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addTabView$lambda$2(int i, CustomTabLayout customTabLayout, View view) {
        if (i == customTabLayout.selectedTab) {
            Function2<? super Integer, ? super TabItem, Unit> function2 = customTabLayout.onSelectedTabClickListener;
            if (function2 != null) {
                function2.invoke(Integer.valueOf(i), customTabLayout.tabs.get(i));
                return;
            }
            return;
        }
        selectTab$default(customTabLayout, i, false, false, 6, null);
    }

    private final void setupIndicator() {
        View view;
        if (this.indicatorView == null && !this.tabs.isEmpty() && !this.tabViews.isEmpty()) {
            View inflate = LayoutInflater.from(getContext()).inflate(this.tabIndicatorLayoutRes, (ViewGroup) this, false);
            this.indicatorView = inflate;
            if (inflate != null) {
                inflate.setVisibility(4);
                addView(inflate, 0);
            }
        }
        final View view2 = this.indicatorView;
        if (view2 == null || this.tabViews.isEmpty() || this.tabViews.get(0).getWidth() <= 0 || (view = (View) CollectionsKt.getOrNull(this.tabViews, this.selectedTab)) == null || view.getWidth() <= 0 || view.getHeight() <= 0) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = view.getWidth();
            layoutParams.height = view.getHeight();
            view2.setLayoutParams(layoutParams);
            view2.animate().x(this.tabContainer.getX() + view.getX()).y(this.tabContainer.getY() + view.getY()).setDuration(0L).withEndAction(new Runnable() { // from class: com.lolaspeak.lolaspeak.components.CustomTabLayout$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    view2.setVisibility(0);
                }
            }).start();
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
    }

    private final void updateTabSelection(int position, boolean isSelected) {
        if (position < 0 || position >= this.tabViews.size()) {
            return;
        }
        View view = this.tabViews.get(position);
        TabItem tabItem = this.tabs.get(position);
        view.setSelected(isSelected);
        view.setAlpha(isSelected ? tabItem.getAlphaSelected() : tabItem.getAlphaNormal());
        ImageView imageView = (ImageView) view.findViewById(R.id.tabIcon);
        if (imageView != null) {
            if (isSelected && tabItem.getIconSelected() != 0) {
                imageView.setImageResource(tabItem.getIconSelected());
                imageView.setVisibility(0);
            } else if (tabItem.getIconNormal() != 0) {
                imageView.setImageResource(tabItem.getIconNormal());
                imageView.setVisibility(0);
            } else {
                imageView.setVisibility(8);
            }
            imageView.setSelected(isSelected);
        }
        TextView textView = (TextView) view.findViewById(R.id.tabTitle);
        if (textView != null) {
            textView.setSelected(isSelected);
        }
    }

    private final void moveIndicator(int position, boolean animate) {
        View view = this.indicatorView;
        if (view == null || position < 0 || position >= this.tabViews.size()) {
            return;
        }
        View view2 = this.tabViews.get(position);
        if (view2.getWidth() <= 0 || view2.getHeight() <= 0) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = view2.getWidth();
            layoutParams.height = view2.getHeight();
            view.setLayoutParams(layoutParams);
            float x = this.tabContainer.getX() + view2.getX();
            float y = this.tabContainer.getY() + view2.getY();
            if (animate) {
                view.animate().x(x).y(y).setDuration(200L).start();
                return;
            } else {
                view.setX(x);
                view.setY(y);
                return;
            }
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
    }

    private final void refreshTabs() {
        this.tabViews.clear();
        this.tabContainer.removeAllViews();
        int i = 0;
        for (Object obj : this.tabs) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            addTabView((TabItem) obj, i);
            i = i2;
        }
    }

    private final void refreshIndicator() {
        View view = this.indicatorView;
        if (view != null) {
            removeView(view);
        }
        this.indicatorView = null;
        if (this.tabs.isEmpty()) {
            return;
        }
        setupIndicator();
    }
}
