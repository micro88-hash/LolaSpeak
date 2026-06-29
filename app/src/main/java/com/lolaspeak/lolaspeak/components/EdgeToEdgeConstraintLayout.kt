package com.lolaspeak.lolaspeak.components;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.lolaspeak.lolaspeak.R;
import io.sentry.Session;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EdgeToEdgeConstraintLayout.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\u000b\u001a\u00020\fH\u0002J\u000e\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u0007R\u000e\u0010\n\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/lolaspeak/lolaspeak/components/EdgeToEdgeConstraintLayout;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "insetsMode", "setupInsets", "", "setInsetsMode", "mode", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class EdgeToEdgeConstraintLayout extends ConstraintLayout {
    private static final int INSETS_FLAG_ALL = 15;
    private static final int INSETS_FLAG_BOTTOM = 4;
    private static final int INSETS_FLAG_LEFT = 8;
    private static final int INSETS_FLAG_RIGHT = 2;
    private static final int INSETS_FLAG_TOP = 1;
    private int insetsMode;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EdgeToEdgeConstraintLayout(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EdgeToEdgeConstraintLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EdgeToEdgeConstraintLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.insetsMode = 15;
        if (attributeSet != null) {
            int[] EdgeToEdgeConstraintLayout = R.styleable.EdgeToEdgeConstraintLayout;
            Intrinsics.checkNotNullExpressionValue(EdgeToEdgeConstraintLayout, "EdgeToEdgeConstraintLayout");
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, EdgeToEdgeConstraintLayout, i, 0);
            this.insetsMode = obtainStyledAttributes.getInt(R.styleable.EdgeToEdgeConstraintLayout_insetsMode, 15);
            obtainStyledAttributes.recycle();
        }
        setupInsets();
    }

    public /* synthetic */ EdgeToEdgeConstraintLayout(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    private final void setupInsets() {
        ViewCompat.setOnApplyWindowInsetsListener(this, new OnApplyWindowInsetsListener() { // from class: com.lolaspeak.lolaspeak.components.EdgeToEdgeConstraintLayout$$ExternalSyntheticLambda0
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                WindowInsetsCompat windowInsetsCompat2;
                windowInsetsCompat2 = EdgeToEdgeConstraintLayout.setupInsets$lambda$0(EdgeToEdgeConstraintLayout.this, view, windowInsetsCompat);
                return windowInsetsCompat2;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WindowInsetsCompat setupInsets$lambda$0(EdgeToEdgeConstraintLayout edgeToEdgeConstraintLayout, View view, WindowInsetsCompat insets) {
        int paddingLeft;
        int paddingTop;
        int paddingRight;
        int paddingBottom;
        Intrinsics.checkNotNullParameter(view, "<unused var>");
        Intrinsics.checkNotNullParameter(insets, "insets");
        Insets insets2 = insets.getInsets(WindowInsetsCompat.Type.systemBars() | WindowInsetsCompat.Type.displayCutout());
        Intrinsics.checkNotNullExpressionValue(insets2, "getInsets(...)");
        if ((edgeToEdgeConstraintLayout.insetsMode & 8) != 0) {
            paddingLeft = insets2.left;
        } else {
            paddingLeft = edgeToEdgeConstraintLayout.getPaddingLeft();
        }
        if ((edgeToEdgeConstraintLayout.insetsMode & 1) != 0) {
            paddingTop = insets2.top;
        } else {
            paddingTop = edgeToEdgeConstraintLayout.getPaddingTop();
        }
        if ((edgeToEdgeConstraintLayout.insetsMode & 2) != 0) {
            paddingRight = insets2.right;
        } else {
            paddingRight = edgeToEdgeConstraintLayout.getPaddingRight();
        }
        if ((edgeToEdgeConstraintLayout.insetsMode & 4) != 0) {
            paddingBottom = insets2.bottom;
        } else {
            paddingBottom = edgeToEdgeConstraintLayout.getPaddingBottom();
        }
        edgeToEdgeConstraintLayout.setPadding(paddingLeft, paddingTop, paddingRight, paddingBottom);
        return insets;
    }

    public final void setInsetsMode(int mode) {
        this.insetsMode = mode;
        setupInsets();
    }
}
