package com.lolaspeak.lolaspeak.modules.paywall.components

import android.content.Context
import android.util.AttributeSet
import android.view.LayoutInflater
import android.widget.TextView
import androidx.constraintlayout.widget.ConstraintLayout
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.PaywallNewFullPriceOfferDetailsBinding
import com.lolaspeak.lolaspeak.extensions.DateExtKt
import com.lolaspeak.lolaspeak.modules.paywall.model.OfferDuration
import io.sentry.Session
import java.util.Date
import java.util.Locale
class NewFullPriceOfferDetails : ConstraintLayout {
    private var xi: ,
    fun NewFullPriceOfferDetails(context: Context): public {
        this(context, null, 0, 6, null)
    }
    fun NewFullPriceOfferDetails(context: Context, attributeSet: AttributeSet): public {
        this(context, attributeSet, 0, 4, null)
    }
    fun NewFullPriceOfferDetails(context: Context, attributeSet: AttributeSet, i: Int): public {
        super(context, attributeSet, i)
        val inflate: PaywallNewFullPriceOfferDetailsBinding = PaywallNewFullPriceOfferDetailsBinding.inflate(LayoutInflater.from(context), this)
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        binding = inflate
    }
    fun setData(shortOfferPriceStr: String, longOfferPriceStr: String, zeroPriceStr: String, shortOfferTrialPeriod: Int, offerDuration: OfferDuration, language: String): Unit {
        val paywallNewFullPriceOfferDetailsBinding: PaywallNewFullPriceOfferDetailsBinding = binding
        if (offerDuration == OfferDuration.WEEKLY) {
        paywallNewFullPriceOfferDetailsBinding.dueOnDateText.setText(getContext().getString(R.string.screen_paywall_due_date, DateExtKt.toLocalizedFullDateString(DateExtKt.plusDays(Date(), shortOfferTrialPeriod), Locale(language))))
        paywallNewFullPriceOfferDetailsBinding.priceThenText.setText(shortOfferPriceStr)
        paywallNewFullPriceOfferDetailsBinding.priceThenText.setTextColor(getContext().getColor(R.color.text_label01))
        val quantityString: String = getResources().getQuantityString(R.plurals.common_plural_days, shortOfferTrialPeriod, Integer.valueOf(shortOfferTrialPeriod))
        Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)")
        val string: String = getResources().getString(R.string.paywall_some_days_free, quantityString)
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)")
        paywallNewFullPriceOfferDetailsBinding.daysFreeText.setText(string)
        val daysFreeText: TextView = paywallNewFullPriceOfferDetailsBinding.daysFreeText
        Intrinsics.checkNotNullExpressionValue(daysFreeText, "daysFreeText")
        daysFreeText.setVisibility(0)
        paywallNewFullPriceOfferDetailsBinding.priceTodayText.setText(zeroPriceStr)
        return
        if (offerDuration == OfferDuration.ANNUAL) {
        paywallNewFullPriceOfferDetailsBinding.dueOnDateText.setText(R.string.screen_paywall_no_payment)
        paywallNewFullPriceOfferDetailsBinding.priceThenText.setText(R.string.screen_paywall_best_deal)
        paywallNewFullPriceOfferDetailsBinding.priceThenText.setTextColor(getContext().getColor(R.color.interface_int01))
        val daysFreeText2: TextView = paywallNewFullPriceOfferDetailsBinding.daysFreeText
        Intrinsics.checkNotNullExpressionValue(daysFreeText2, "daysFreeText")
        daysFreeText2.setVisibility(8)
        paywallNewFullPriceOfferDetailsBinding.priceTodayText.setText(longOfferPriceStr)
    }
}
