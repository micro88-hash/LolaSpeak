package com.lolaspeak.lolaspeak.modules.paywall.components;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.lolaspeak.lolaspeak.databinding.PaywallTrialOptionsComponentBinding;
import com.lolaspeak.lolaspeak.extensions.ViewExtKt;
import com.lolaspeak.lolaspeak.modules.paywall.model.OfferDuration;
import io.sentry.Session;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PaywallTrialOptionsComponent.kt */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0014J\u001a\u0010\u0015\u001a\u00020\u000f2\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\rJ\u0016\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u000eJ\u001e\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0018\u001a\u00020\u000eJ\u000e\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u000eJ\u0010\u0010\u001f\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u000eH\u0002J\u0010\u0010 \u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u000eH\u0002R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/paywall/components/PaywallTrialOptionsComponent;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/lolaspeak/lolaspeak/databinding/PaywallTrialOptionsComponentBinding;", "onOptionClickListener", "Lkotlin/Function1;", "Lcom/lolaspeak/lolaspeak/modules/paywall/model/OfferDuration;", "", "selectedOption", "longOfferDuration", "showBestOfferLabel", "visible", "", "onOptionClick", "listener", "setOffersDurations", "shortOfferDuration", "setPricePerMonthOrWeek", "longOfferPricePerMonthOrWeek", "", "shortOfferPricePerMonthOrWeek", "selectOfferDuration", "offerDuration", "displayShortOffer", "displayLongOffer", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class PaywallTrialOptionsComponent extends ConstraintLayout {
    private final PaywallTrialOptionsComponentBinding binding;
    private OfferDuration longOfferDuration;
    private Function1<? super OfferDuration, Unit> onOptionClickListener;
    private OfferDuration selectedOption;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PaywallTrialOptionsComponent(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PaywallTrialOptionsComponent(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaywallTrialOptionsComponent(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        PaywallTrialOptionsComponentBinding inflate = PaywallTrialOptionsComponentBinding.inflate(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        this.selectedOption = OfferDuration.ANNUAL;
        this.longOfferDuration = OfferDuration.ANNUAL;
        showBestOfferLabel(false);
        inflate.shortOfferBgSelected.setAlpha(0.0f);
        inflate.shortOfferBorderSelected.setAlpha(0.0f);
        inflate.longOfferBgDeselected.setAlpha(0.0f);
        inflate.longOfferBorderDeselected.setAlpha(0.0f);
        inflate.longOfferDetailsContainer.select(false);
        inflate.shortOfferDetailsContainer.deselect(false);
    }

    public /* synthetic */ PaywallTrialOptionsComponent(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public final void showBestOfferLabel(boolean visible) {
        TextView bestOfferLabel = this.binding.bestOfferLabel;
        Intrinsics.checkNotNullExpressionValue(bestOfferLabel, "bestOfferLabel");
        bestOfferLabel.setVisibility(visible ? 0 : 8);
    }

    public final void onOptionClick(Function1<? super OfferDuration, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onOptionClickListener = listener;
    }

    public final void setOffersDurations(final OfferDuration longOfferDuration, final OfferDuration shortOfferDuration) {
        Intrinsics.checkNotNullParameter(longOfferDuration, "longOfferDuration");
        Intrinsics.checkNotNullParameter(shortOfferDuration, "shortOfferDuration");
        this.longOfferDuration = longOfferDuration;
        this.selectedOption = longOfferDuration;
        PaywallTrialOptionsComponentBinding paywallTrialOptionsComponentBinding = this.binding;
        paywallTrialOptionsComponentBinding.longOfferButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.paywall.components.PaywallTrialOptionsComponent$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PaywallTrialOptionsComponent.setOffersDurations$lambda$0$0(PaywallTrialOptionsComponent.this, longOfferDuration, view);
            }
        });
        paywallTrialOptionsComponentBinding.shortOfferButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.paywall.components.PaywallTrialOptionsComponent$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PaywallTrialOptionsComponent.setOffersDurations$lambda$0$1(PaywallTrialOptionsComponent.this, shortOfferDuration, view);
            }
        });
        paywallTrialOptionsComponentBinding.longOfferDetailsContainer.setDuration(longOfferDuration.getDuration(), longOfferDuration.getUnit());
        paywallTrialOptionsComponentBinding.shortOfferDetailsContainer.setDuration(shortOfferDuration.getDuration(), shortOfferDuration.getUnit());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setOffersDurations$lambda$0$0(PaywallTrialOptionsComponent paywallTrialOptionsComponent, OfferDuration offerDuration, View view) {
        Intrinsics.checkNotNull(view);
        ViewExtKt.performHapticFeedback(view);
        paywallTrialOptionsComponent.displayLongOffer(offerDuration);
        Function1<? super OfferDuration, Unit> function1 = paywallTrialOptionsComponent.onOptionClickListener;
        if (function1 != null) {
            function1.invoke(offerDuration);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setOffersDurations$lambda$0$1(PaywallTrialOptionsComponent paywallTrialOptionsComponent, OfferDuration offerDuration, View view) {
        Intrinsics.checkNotNull(view);
        ViewExtKt.performHapticFeedback(view);
        paywallTrialOptionsComponent.displayShortOffer(offerDuration);
        Function1<? super OfferDuration, Unit> function1 = paywallTrialOptionsComponent.onOptionClickListener;
        if (function1 != null) {
            function1.invoke(offerDuration);
        }
    }

    public final void setPricePerMonthOrWeek(String longOfferPricePerMonthOrWeek, String shortOfferPricePerMonthOrWeek, OfferDuration shortOfferDuration) {
        Intrinsics.checkNotNullParameter(longOfferPricePerMonthOrWeek, "longOfferPricePerMonthOrWeek");
        Intrinsics.checkNotNullParameter(shortOfferPricePerMonthOrWeek, "shortOfferPricePerMonthOrWeek");
        Intrinsics.checkNotNullParameter(shortOfferDuration, "shortOfferDuration");
        if (shortOfferDuration == OfferDuration.WEEKLY) {
            this.binding.longOfferDetailsContainer.setPricePerWeek(longOfferPricePerMonthOrWeek);
            this.binding.shortOfferDetailsContainer.setPricePerWeek(shortOfferPricePerMonthOrWeek);
        } else {
            this.binding.longOfferDetailsContainer.setPricePerMonth(longOfferPricePerMonthOrWeek);
            this.binding.shortOfferDetailsContainer.setPricePerMonth(shortOfferPricePerMonthOrWeek);
        }
    }

    public final void selectOfferDuration(OfferDuration offerDuration) {
        Intrinsics.checkNotNullParameter(offerDuration, "offerDuration");
        this.selectedOption = offerDuration;
        boolean z = offerDuration == this.longOfferDuration;
        PaywallTrialOptionsComponentBinding paywallTrialOptionsComponentBinding = this.binding;
        PaywallTrialOptionsComponentItem paywallTrialOptionsComponentItem = paywallTrialOptionsComponentBinding.longOfferDetailsContainer;
        if (z) {
            paywallTrialOptionsComponentItem.select(false);
        } else {
            paywallTrialOptionsComponentItem.deselect(false);
        }
        PaywallTrialOptionsComponentItem paywallTrialOptionsComponentItem2 = paywallTrialOptionsComponentBinding.shortOfferDetailsContainer;
        if (z) {
            paywallTrialOptionsComponentItem2.deselect(false);
        } else {
            paywallTrialOptionsComponentItem2.select(false);
        }
        paywallTrialOptionsComponentBinding.longOfferBgSelected.setAlpha(z ? 1.0f : 0.0f);
        paywallTrialOptionsComponentBinding.shortOfferBgSelected.setAlpha(z ? 0.0f : 1.0f);
        paywallTrialOptionsComponentBinding.longOfferBgDeselected.setAlpha(z ? 0.0f : 1.0f);
        paywallTrialOptionsComponentBinding.shortOfferBgDeselected.setAlpha(z ? 1.0f : 0.0f);
        paywallTrialOptionsComponentBinding.longOfferBorderSelected.setAlpha(z ? 1.0f : 0.0f);
        paywallTrialOptionsComponentBinding.shortOfferBorderSelected.setAlpha(z ? 0.0f : 1.0f);
        paywallTrialOptionsComponentBinding.longOfferBorderDeselected.setAlpha(z ? 0.0f : 1.0f);
        paywallTrialOptionsComponentBinding.shortOfferBorderDeselected.setAlpha(z ? 1.0f : 0.0f);
    }

    private final void displayShortOffer(OfferDuration offerDuration) {
        if (this.selectedOption != offerDuration) {
            this.selectedOption = offerDuration;
            PaywallTrialOptionsComponentBinding paywallTrialOptionsComponentBinding = this.binding;
            paywallTrialOptionsComponentBinding.shortOfferDetailsContainer.select(true);
            paywallTrialOptionsComponentBinding.longOfferDetailsContainer.deselect(true);
            paywallTrialOptionsComponentBinding.shortOfferBgSelected.animate().alpha(1.0f).setDuration(300L).withLayer().start();
            paywallTrialOptionsComponentBinding.longOfferBgSelected.animate().alpha(0.0f).setDuration(300L).withLayer().start();
            paywallTrialOptionsComponentBinding.shortOfferBgDeselected.animate().alpha(0.0f).setDuration(300L).withLayer().start();
            paywallTrialOptionsComponentBinding.longOfferBgDeselected.animate().alpha(1.0f).setDuration(300L).withLayer().start();
            paywallTrialOptionsComponentBinding.shortOfferBorderSelected.animate().alpha(1.0f).setDuration(300L).withLayer().start();
            paywallTrialOptionsComponentBinding.longOfferBorderSelected.animate().alpha(0.0f).setDuration(300L).withLayer().start();
            paywallTrialOptionsComponentBinding.shortOfferBorderDeselected.animate().alpha(0.0f).setDuration(300L).withLayer().start();
            paywallTrialOptionsComponentBinding.longOfferBorderDeselected.animate().alpha(1.0f).setDuration(300L).withLayer().start();
        }
    }

    private final void displayLongOffer(OfferDuration offerDuration) {
        if (this.selectedOption != offerDuration) {
            this.selectedOption = offerDuration;
            PaywallTrialOptionsComponentBinding paywallTrialOptionsComponentBinding = this.binding;
            paywallTrialOptionsComponentBinding.longOfferDetailsContainer.select(true);
            paywallTrialOptionsComponentBinding.shortOfferDetailsContainer.deselect(true);
            paywallTrialOptionsComponentBinding.longOfferBgSelected.animate().alpha(1.0f).setDuration(300L).withLayer().start();
            paywallTrialOptionsComponentBinding.shortOfferBgSelected.animate().alpha(0.0f).setDuration(300L).withLayer().start();
            paywallTrialOptionsComponentBinding.longOfferBgDeselected.animate().alpha(0.0f).setDuration(300L).withLayer().start();
            paywallTrialOptionsComponentBinding.shortOfferBgDeselected.animate().alpha(1.0f).setDuration(300L).withLayer().start();
            paywallTrialOptionsComponentBinding.longOfferBorderSelected.animate().alpha(1.0f).setDuration(300L).withLayer().start();
            paywallTrialOptionsComponentBinding.shortOfferBorderSelected.animate().alpha(0.0f).setDuration(300L).withLayer().start();
            paywallTrialOptionsComponentBinding.longOfferBorderDeselected.animate().alpha(0.0f).setDuration(300L).withLayer().start();
            paywallTrialOptionsComponentBinding.shortOfferBorderDeselected.animate().alpha(1.0f).setDuration(300L).withLayer().start();
        }
    }
}
