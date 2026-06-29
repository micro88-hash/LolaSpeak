package com.lolaspeak.lolaspeak.modules.paywall.components;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.credentials.exceptions.publickeycredential.DomExceptionUtils;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.databinding.PaywallTrialOptionsComponentItemBinding;
import io.sentry.Session;
import java.time.temporal.ChronoUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PaywallTrialOptionsComponentItem.kt */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u0010J\u000e\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0013J\u000e\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0013J\u000e\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u0017J\u000e\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u0017R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/paywall/components/PaywallTrialOptionsComponentItem;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/lolaspeak/lolaspeak/databinding/PaywallTrialOptionsComponentItemBinding;", "setDuration", "", "duration", "unit", "Ljava/time/temporal/ChronoUnit;", "setPricePerMonth", "price", "", "setPricePerWeek", "select", "animate", "", "deselect", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class PaywallTrialOptionsComponentItem extends ConstraintLayout {
    private final PaywallTrialOptionsComponentItemBinding binding;

    /* compiled from: PaywallTrialOptionsComponentItem.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ChronoUnit.values().length];
            try {
                iArr[ChronoUnit.WEEKS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ChronoUnit.MONTHS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ChronoUnit.YEARS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PaywallTrialOptionsComponentItem(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PaywallTrialOptionsComponentItem(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaywallTrialOptionsComponentItem(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        PaywallTrialOptionsComponentItemBinding inflate = PaywallTrialOptionsComponentItemBinding.inflate(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
    }

    public /* synthetic */ PaywallTrialOptionsComponentItem(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public final void setDuration(int duration, ChronoUnit unit) {
        String quantityString;
        Intrinsics.checkNotNullParameter(unit, "unit");
        int i = WhenMappings.$EnumSwitchMapping$0[unit.ordinal()];
        if (i == 1) {
            quantityString = getResources().getQuantityString(R.plurals.common_plural_weeks, duration, Integer.valueOf(duration));
        } else if (i == 2) {
            quantityString = getResources().getQuantityString(R.plurals.common_plural_months, duration, Integer.valueOf(duration));
        } else if (i == 3) {
            quantityString = getResources().getQuantityString(R.plurals.common_plural_years, duration, Integer.valueOf(duration));
        } else {
            quantityString = "";
        }
        Intrinsics.checkNotNull(quantityString);
        this.binding.durationLabel.setText(quantityString);
    }

    public final void setPricePerMonth(String price) {
        Intrinsics.checkNotNullParameter(price, "price");
        String quantityString = getResources().getQuantityString(R.plurals.common_plural_months_without_digits, 1);
        Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)");
        this.binding.pricePerMonthLabel.setText(price + DomExceptionUtils.SEPARATOR + quantityString);
    }

    public final void setPricePerWeek(String price) {
        Intrinsics.checkNotNullParameter(price, "price");
        String quantityString = getResources().getQuantityString(R.plurals.common_plural_weeks_without_digits, 1);
        Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)");
        this.binding.pricePerMonthLabel.setText(price + DomExceptionUtils.SEPARATOR + quantityString);
    }

    public final void select(boolean animate) {
        PaywallTrialOptionsComponentItemBinding paywallTrialOptionsComponentItemBinding = this.binding;
        if (animate) {
            paywallTrialOptionsComponentItemBinding.offerTickSelected.animate().alpha(1.0f).setDuration(300L).withLayer().start();
        } else {
            paywallTrialOptionsComponentItemBinding.offerTickSelected.setAlpha(1.0f);
        }
    }

    public final void deselect(boolean animate) {
        PaywallTrialOptionsComponentItemBinding paywallTrialOptionsComponentItemBinding = this.binding;
        if (animate) {
            paywallTrialOptionsComponentItemBinding.offerTickSelected.animate().alpha(0.0f).setDuration(300L).withLayer().start();
        } else {
            paywallTrialOptionsComponentItemBinding.offerTickSelected.setAlpha(0.0f);
        }
    }
}
