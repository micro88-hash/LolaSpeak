package com.lolaspeak.lolaspeak.modules.paywall.components;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.credentials.exceptions.publickeycredential.DomExceptionUtils;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.databinding.PaywallOptionsModalItemBinding;
import com.lolaspeak.lolaspeak.modules.paywall.model.OfferDuration;
import io.sentry.Session;
import java.time.temporal.ChronoUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PaywallOptionsModalItem.kt */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013J\u001a\u0010\u0014\u001a\u00020\u00112\b\b\u0002\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u0018J\u001a\u0010\u0019\u001a\u00020\u00112\b\b\u0002\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u0018J\u000e\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0016J\u000e\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0016R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/paywall/components/PaywallOptionsModalItem;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/lolaspeak/lolaspeak/databinding/PaywallOptionsModalItemBinding;", "offerTickSelected", "Landroid/widget/ImageView;", "getOfferTickSelected", "()Landroid/widget/ImageView;", "setDuration", "", "offerDuration", "Lcom/lolaspeak/lolaspeak/modules/paywall/model/OfferDuration;", "setPrice", "price", "", "visible", "", "setBasePrice", "setPricePerMonth", "setPricePerWeek", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class PaywallOptionsModalItem extends ConstraintLayout {
    private final PaywallOptionsModalItemBinding binding;
    private final ImageView offerTickSelected;

    /* compiled from: PaywallOptionsModalItem.kt */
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
    public PaywallOptionsModalItem(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PaywallOptionsModalItem(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaywallOptionsModalItem(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        PaywallOptionsModalItemBinding inflate = PaywallOptionsModalItemBinding.inflate(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        ImageView offerTickSelected = inflate.offerTickSelected;
        Intrinsics.checkNotNullExpressionValue(offerTickSelected, "offerTickSelected");
        this.offerTickSelected = offerTickSelected;
    }

    public /* synthetic */ PaywallOptionsModalItem(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public final ImageView getOfferTickSelected() {
        return this.offerTickSelected;
    }

    public final void setDuration(OfferDuration offerDuration) {
        Integer valueOf;
        Intrinsics.checkNotNullParameter(offerDuration, "offerDuration");
        int i = WhenMappings.$EnumSwitchMapping$0[offerDuration.getUnit().ordinal()];
        if (i == 1) {
            valueOf = Integer.valueOf(R.plurals.common_plural_weeks);
        } else if (i == 2) {
            valueOf = Integer.valueOf(R.plurals.common_plural_months);
        } else {
            valueOf = i != 3 ? null : Integer.valueOf(R.plurals.common_plural_years);
        }
        if (valueOf != null) {
            this.binding.durationLabel.setText(getResources().getQuantityString(valueOf.intValue(), offerDuration.getDuration(), Integer.valueOf(offerDuration.getDuration())));
        }
    }

    public static /* synthetic */ void setPrice$default(PaywallOptionsModalItem paywallOptionsModalItem, String str, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "";
        }
        if ((i & 2) != 0) {
            z = true;
        }
        paywallOptionsModalItem.setPrice(str, z);
    }

    public final void setPrice(String price, boolean visible) {
        Intrinsics.checkNotNullParameter(price, "price");
        this.binding.priceLabel.setVisibility(visible ? 0 : 8);
        this.binding.priceLabel.setText(price);
    }

    public static /* synthetic */ void setBasePrice$default(PaywallOptionsModalItem paywallOptionsModalItem, String str, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "";
        }
        if ((i & 2) != 0) {
            z = true;
        }
        paywallOptionsModalItem.setBasePrice(str, z);
    }

    public final void setBasePrice(String price, boolean visible) {
        Intrinsics.checkNotNullParameter(price, "price");
        this.binding.basePriceLabel.setVisibility(visible ? 0 : 8);
        this.binding.basePriceLabel.setText(price);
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
}
