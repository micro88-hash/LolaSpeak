package com.lolaspeak.lolaspeak.components;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.LifecycleOwner;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.extensions.ViewExtKt;
import com.lolaspeak.lolaspeak.helpers.UIHelper;
import com.skydoves.balloon.ArrowOrientation;
import com.skydoves.balloon.ArrowOrientationRules;
import com.skydoves.balloon.ArrowPositionRules;
import com.skydoves.balloon.Balloon;
import com.skydoves.balloon.BalloonAlign;
import com.skydoves.balloon.BalloonAnimation;
import com.skydoves.balloon.overlay.BalloonOverlayOval;
import com.skydoves.balloon.overlay.BalloonOverlayRoundRect;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ModalTextTooltip.kt */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\r\u0018\u0000 ,2\u00020\u0001:\u0003*+,BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013BK\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\b\b\u0001\u0010\u0014\u001a\u00020\u000b¢\u0006\u0004\b\u0012\u0010\u0015J\u0014\u0010!\u001a\u00020\u00002\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00070\u0019J)\u0010#\u001a\u00020\u00002!\u0010$\u001a\u001d\u0012\u0013\u0012\u00110\u001c¢\u0006\f\b\u001d\u0012\b\b\u001e\u0012\u0004\b\b(\u001f\u0012\u0004\u0012\u00020 0\u001bJ\u0006\u0010%\u001a\u00020 J\u000e\u0010&\u001a\u00020\u00002\u0006\u0010'\u001a\u00020\u0000J\u000e\u0010(\u001a\u00020 H\u0086@¢\u0006\u0002\u0010)R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00070\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R+\u0010\u001a\u001a\u001f\u0012\u0013\u0012\u00110\u001c¢\u0006\f\b\u001d\u0012\b\b\u001e\u0012\u0004\b\b(\u001f\u0012\u0004\u0012\u00020 \u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006-"}, d2 = {"Lcom/lolaspeak/lolaspeak/components/ModalTextTooltip;", "", "context", "Landroid/content/Context;", "lifecycleOwner", "Landroidx/lifecycle/LifecycleOwner;", "anchor", "Landroid/view/View;", "align", "Lcom/skydoves/balloon/BalloonAlign;", "width", "", "anchorHighlightShape", "Lcom/lolaspeak/lolaspeak/components/ModalTextTooltip$HighlightShape;", "anchorActionType", "Lcom/lolaspeak/lolaspeak/components/ModalTextTooltip$AnchorActionType;", "text", "", "<init>", "(Landroid/content/Context;Landroidx/lifecycle/LifecycleOwner;Landroid/view/View;Lcom/skydoves/balloon/BalloonAlign;ILcom/lolaspeak/lolaspeak/components/ModalTextTooltip$HighlightShape;Lcom/lolaspeak/lolaspeak/components/ModalTextTooltip$AnchorActionType;Ljava/lang/String;)V", "textResId", "(Landroid/content/Context;Landroidx/lifecycle/LifecycleOwner;Landroid/view/View;Lcom/skydoves/balloon/BalloonAlign;ILcom/lolaspeak/lolaspeak/components/ModalTextTooltip$HighlightShape;Lcom/lolaspeak/lolaspeak/components/ModalTextTooltip$AnchorActionType;I)V", "tooltipView", "Lcom/skydoves/balloon/Balloon;", "clickableViews", "", "onDismissListener", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "anchorTouched", "", "setClickableViews", "views", "setOnDismissListener", "listener", "show", "relayShow", "anotherTooltip", "await", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "HighlightShape", "AnchorActionType", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class ModalTextTooltip {
    public static final int MATCH_PARENT = -1;
    public static final int WRAP_CONTENT = -2;
    private final BalloonAlign align;
    private final View anchor;
    private final AnchorActionType anchorActionType;
    private List<? extends View> clickableViews;
    private Function1<? super Boolean, Unit> onDismissListener;
    private final Balloon tooltipView;

    /* compiled from: ModalTextTooltip.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;

        static {
            int[] iArr = new int[HighlightShape.values().length];
            try {
                iArr[HighlightShape.OVAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[HighlightShape.ROUND_RECT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[BalloonAlign.values().length];
            try {
                iArr2[BalloonAlign.TOP.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[BalloonAlign.BOTTOM.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[BalloonAlign.START.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[BalloonAlign.END.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[AnchorActionType.values().length];
            try {
                iArr3[AnchorActionType.CLICK.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr3[AnchorActionType.TOUCH.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            $EnumSwitchMapping$2 = iArr3;
        }
    }

    public ModalTextTooltip(Context context, LifecycleOwner lifecycleOwner, View anchor, BalloonAlign align, int i, HighlightShape anchorHighlightShape, AnchorActionType anchorActionType, String text) {
        BalloonOverlayOval balloonOverlayOval;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(anchor, "anchor");
        Intrinsics.checkNotNullParameter(align, "align");
        Intrinsics.checkNotNullParameter(anchorHighlightShape, "anchorHighlightShape");
        Intrinsics.checkNotNullParameter(anchorActionType, "anchorActionType");
        Intrinsics.checkNotNullParameter(text, "text");
        this.anchor = anchor;
        this.align = align;
        this.anchorActionType = anchorActionType;
        this.clickableViews = CollectionsKt.emptyList();
        float dip2px = UIHelper.dip2px(context, 16.0f);
        int i2 = WhenMappings.$EnumSwitchMapping$0[anchorHighlightShape.ordinal()];
        if (i2 == 1) {
            balloonOverlayOval = BalloonOverlayOval.INSTANCE;
        } else {
            if (i2 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            balloonOverlayOval = new BalloonOverlayRoundRect(dip2px, dip2px);
        }
        Balloon.Builder lifecycleOwner2 = new Balloon.Builder(context).setHeight(Integer.MIN_VALUE).setLayout(R.layout.modal_text_tooltip).setArrowSize(Integer.MIN_VALUE).setArrowDrawableResource(R.drawable.tooltip_arrow_white).setArrowPosition(0.5f).setMargin(8).setCornerRadius(16.0f).setBackgroundColorResource(R.color.bg_ui01).setBalloonAnimation(BalloonAnimation.FADE).setIsVisibleOverlay(true).setOverlayColorResource(R.color.m_black_80).setOverlayShape(balloonOverlayOval).setOverlayPadding(8.0f).setDismissWhenOverlayClicked(false).setDismissWhenTouchOutside(false).setDismissWhenLifecycleOnPause(false).setLifecycleOwner(lifecycleOwner);
        if (i == -2) {
            lifecycleOwner2.setWidth(Integer.MIN_VALUE);
        } else if (i == -1) {
            lifecycleOwner2.setWidthRatio(1.0f);
        } else {
            lifecycleOwner2.setWidth(i);
        }
        int i3 = WhenMappings.$EnumSwitchMapping$1[align.ordinal()];
        if (i3 == 1 || i3 == 2) {
            lifecycleOwner2.setArrowOrientationRules(ArrowOrientationRules.ALIGN_ANCHOR);
            lifecycleOwner2.setArrowPositionRules(ArrowPositionRules.ALIGN_ANCHOR);
        } else if (i3 == 3) {
            lifecycleOwner2.setArrowOrientationRules(ArrowOrientationRules.ALIGN_FIXED);
            lifecycleOwner2.setArrowOrientation(ArrowOrientation.END);
            lifecycleOwner2.setArrowPositionRules(ArrowPositionRules.ALIGN_BALLOON);
        } else {
            if (i3 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            lifecycleOwner2.setArrowOrientationRules(ArrowOrientationRules.ALIGN_FIXED);
            lifecycleOwner2.setArrowOrientation(ArrowOrientation.START);
            lifecycleOwner2.setArrowPositionRules(ArrowPositionRules.ALIGN_BALLOON);
        }
        Balloon build = lifecycleOwner2.build();
        this.tooltipView = build;
        ((TextView) build.getContentView().findViewById(R.id.tooltipTextView)).setText(text);
        build.setOnBalloonOverlayTouchListener(new Function2() { // from class: com.lolaspeak.lolaspeak.components.ModalTextTooltip$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                boolean _init_$lambda$0;
                _init_$lambda$0 = ModalTextTooltip._init_$lambda$0(ModalTextTooltip.this, (View) obj, (MotionEvent) obj2);
                return Boolean.valueOf(_init_$lambda$0);
            }
        });
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public ModalTextTooltip(android.content.Context r2, androidx.lifecycle.LifecycleOwner r3, android.view.View r4, com.skydoves.balloon.BalloonAlign r5, int r6, com.lolaspeak.lolaspeak.components.ModalTextTooltip.HighlightShape r7, com.lolaspeak.lolaspeak.components.ModalTextTooltip.AnchorActionType r8, int r9) {
        /*
            r1 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.lang.String r0 = "lifecycleOwner"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.lang.String r0 = "anchor"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r0 = "align"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "anchorHighlightShape"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "anchorActionType"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r9 = r2.getString(r9)
            java.lang.String r0 = "getString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r9, r0)
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.components.ModalTextTooltip.<init>(android.content.Context, androidx.lifecycle.LifecycleOwner, android.view.View, com.skydoves.balloon.BalloonAlign, int, com.lolaspeak.lolaspeak.components.ModalTextTooltip$HighlightShape, com.lolaspeak.lolaspeak.components.ModalTextTooltip$AnchorActionType, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean _init_$lambda$0(ModalTextTooltip modalTextTooltip, View view, MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(view, "<unused var>");
        Intrinsics.checkNotNullParameter(motionEvent, "motionEvent");
        int i = WhenMappings.$EnumSwitchMapping$2[modalTextTooltip.anchorActionType.ordinal()];
        boolean z = false;
        if (i == 1) {
            if (modalTextTooltip.clickableViews.isEmpty()) {
                if (ViewExtKt.isTouchEventInsideView(modalTextTooltip.anchor, motionEvent)) {
                    modalTextTooltip.anchor.callOnClick();
                    z = true;
                }
            } else {
                for (View view2 : modalTextTooltip.clickableViews) {
                    if (ViewExtKt.isTouchEventInsideView(view2, motionEvent)) {
                        view2.callOnClick();
                        z = true;
                    }
                }
            }
            modalTextTooltip.tooltipView.dismiss();
            Function1<? super Boolean, Unit> function1 = modalTextTooltip.onDismissListener;
            if (function1 != null) {
                function1.invoke(Boolean.valueOf(z));
            }
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            if (motionEvent.getAction() == 0) {
                modalTextTooltip.tooltipView.getOverlayWindow().getContentView().setAlpha(0.0f);
                modalTextTooltip.tooltipView.getBodyWindow().getContentView().setAlpha(0.0f);
                if (ViewExtKt.isTouchEventInsideView(modalTextTooltip.anchor, motionEvent)) {
                    modalTextTooltip.anchor.dispatchTouchEvent(motionEvent);
                    z = true;
                }
            }
            if (motionEvent.getAction() == 1) {
                modalTextTooltip.anchor.dispatchTouchEvent(motionEvent);
                modalTextTooltip.tooltipView.dismiss();
                Function1<? super Boolean, Unit> function12 = modalTextTooltip.onDismissListener;
                if (function12 != null) {
                    function12.invoke(Boolean.valueOf(z));
                }
            }
        }
        return true;
    }

    public final ModalTextTooltip setClickableViews(List<? extends View> views) {
        Intrinsics.checkNotNullParameter(views, "views");
        this.clickableViews = views;
        return this;
    }

    public final ModalTextTooltip setOnDismissListener(Function1<? super Boolean, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onDismissListener = listener;
        return this;
    }

    public final void show() {
        Balloon.showAlign$default(this.tooltipView, this.align, this.anchor, null, 0, 0, 28, null);
    }

    public final ModalTextTooltip relayShow(ModalTextTooltip anotherTooltip) {
        Intrinsics.checkNotNullParameter(anotherTooltip, "anotherTooltip");
        Balloon.relayShowAlign$default(this.tooltipView, anotherTooltip.align, anotherTooltip.tooltipView, anotherTooltip.anchor, 0, 0, 24, null);
        return anotherTooltip;
    }

    public final Object await(Continuation<? super Unit> continuation) {
        Object awaitAlign$default = Balloon.awaitAlign$default(this.tooltipView, this.align, this.anchor, null, 0, 0, continuation, 28, null);
        return awaitAlign$default == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? awaitAlign$default : Unit.INSTANCE;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: ModalTextTooltip.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/lolaspeak/lolaspeak/components/ModalTextTooltip$HighlightShape;", "", "<init>", "(Ljava/lang/String;I)V", "OVAL", "ROUND_RECT", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class HighlightShape {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ HighlightShape[] $VALUES;
        public static final HighlightShape OVAL = new HighlightShape("OVAL", 0);
        public static final HighlightShape ROUND_RECT = new HighlightShape("ROUND_RECT", 1);

        private static final /* synthetic */ HighlightShape[] $values() {
            return new HighlightShape[]{OVAL, ROUND_RECT};
        }

        public static EnumEntries<HighlightShape> getEntries() {
            return $ENTRIES;
        }

        public static HighlightShape valueOf(String str) {
            return (HighlightShape) Enum.valueOf(HighlightShape.class, str);
        }

        public static HighlightShape[] values() {
            return (HighlightShape[]) $VALUES.clone();
        }

        private HighlightShape(String str, int i) {
        }

        static {
            HighlightShape[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: ModalTextTooltip.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/lolaspeak/lolaspeak/components/ModalTextTooltip$AnchorActionType;", "", "<init>", "(Ljava/lang/String;I)V", "CLICK", "TOUCH", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class AnchorActionType {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ AnchorActionType[] $VALUES;
        public static final AnchorActionType CLICK = new AnchorActionType("CLICK", 0);
        public static final AnchorActionType TOUCH = new AnchorActionType("TOUCH", 1);

        private static final /* synthetic */ AnchorActionType[] $values() {
            return new AnchorActionType[]{CLICK, TOUCH};
        }

        public static EnumEntries<AnchorActionType> getEntries() {
            return $ENTRIES;
        }

        public static AnchorActionType valueOf(String str) {
            return (AnchorActionType) Enum.valueOf(AnchorActionType.class, str);
        }

        public static AnchorActionType[] values() {
            return (AnchorActionType[]) $VALUES.clone();
        }

        private AnchorActionType(String str, int i) {
        }

        static {
            AnchorActionType[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }
}
