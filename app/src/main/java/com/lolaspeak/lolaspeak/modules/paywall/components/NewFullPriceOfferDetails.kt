package com.lolaspeak.lolaspeak.modules.paywall.components;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.databinding.PaywallNewFullPriceOfferDetailsBinding;
import com.lolaspeak.lolaspeak.extensions.DateExtKt;
import com.lolaspeak.lolaspeak.modules.paywall.model.OfferDuration;
import io.sentry.Session;
import java.util.Date;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: NewFullPriceOfferDetails.kt */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ6\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u000fR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/paywall/components/NewFullPriceOfferDetails;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/lolaspeak/lolaspeak/databinding/PaywallNewFullPriceOfferDetailsBinding;", "setData", "", "shortOfferPriceStr", "", "longOfferPriceStr", "zeroPriceStr", "shortOfferTrialPeriod", "offerDuration", "Lcom/lolaspeak/lolaspeak/modules/paywall/model/OfferDuration;", "language", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class NewFullPriceOfferDetails extends ConstraintLayout {
    private final PaywallNewFullPriceOfferDetailsBinding binding;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NewFullPriceOfferDetails(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NewFullPriceOfferDetails(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewFullPriceOfferDetails(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        PaywallNewFullPriceOfferDetailsBinding inflate = PaywallNewFullPriceOfferDetailsBinding.inflate(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
    }

    public /* synthetic */ NewFullPriceOfferDetails(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public final void setData(String shortOfferPriceStr, String longOfferPriceStr, String zeroPriceStr, int shortOfferTrialPeriod, OfferDuration offerDuration, String language) {
        Intrinsics.checkNotNullParameter(shortOfferPriceStr, "shortOfferPriceStr");
        Intrinsics.checkNotNullParameter(longOfferPriceStr, "longOfferPriceStr");
        Intrinsics.checkNotNullParameter(zeroPriceStr, "zeroPriceStr");
        Intrinsics.checkNotNullParameter(offerDuration, "offerDuration");
        Intrinsics.checkNotNullParameter(language, "language");
        PaywallNewFullPriceOfferDetailsBinding paywallNewFullPriceOfferDetailsBinding = this.binding;
        if (offerDuration == OfferDuration.WEEKLY) {
            paywallNewFullPriceOfferDetailsBinding.dueOnDateText.setText(getContext().getString(R.string.screen_paywall_due_date, DateExtKt.toLocalizedFullDateString(DateExtKt.plusDays(new Date(), shortOfferTrialPeriod), new Locale(language))));
            paywallNewFullPriceOfferDetailsBinding.priceThenText.setText(shortOfferPriceStr);
            paywallNewFullPriceOfferDetailsBinding.priceThenText.setTextColor(getContext().getColor(R.color.text_label01));
            String quantityString = getResources().getQuantityString(R.plurals.common_plural_days, shortOfferTrialPeriod, Integer.valueOf(shortOfferTrialPeriod));
            Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)");
            String string = getResources().getString(R.string.paywall_some_days_free, quantityString);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            paywallNewFullPriceOfferDetailsBinding.daysFreeText.setText(string);
            TextView daysFreeText = paywallNewFullPriceOfferDetailsBinding.daysFreeText;
            Intrinsics.checkNotNullExpressionValue(daysFreeText, "daysFreeText");
            daysFreeText.setVisibility(0);
            paywallNewFullPriceOfferDetailsBinding.priceTodayText.setText(zeroPriceStr);
            return;
        }
        if (offerDuration == OfferDuration.ANNUAL) {
            paywallNewFullPriceOfferDetailsBinding.dueOnDateText.setText(R.string.screen_paywall_no_payment);
            paywallNewFullPriceOfferDetailsBinding.priceThenText.setText(R.string.screen_paywall_best_deal);
            paywallNewFullPriceOfferDetailsBinding.priceThenText.setTextColor(getContext().getColor(R.color.interface_int01));
            TextView daysFreeText2 = paywallNewFullPriceOfferDetailsBinding.daysFreeText;
            Intrinsics.checkNotNullExpressionValue(daysFreeText2, "daysFreeText");
            daysFreeText2.setVisibility(8);
            paywallNewFullPriceOfferDetailsBinding.priceTodayText.setText(longOfferPriceStr);
        }
    }
}
