package com.lolaspeak.lolaspeak.modules.paywall.components

import android.content.Context
import android.util.AttributeSet
import android.view.LayoutInflater
import android.widget.ImageView
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.credentials.exceptions.publickeycredential.DomExceptionUtils
import com.google.firebase.analytics.FirebaseAnalytics
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.PaywallOptionsModalItemBinding
import com.lolaspeak.lolaspeak.modules.paywall.model.OfferDuration
import io.sentry.Session
import java.time.temporal.ChronoUnit
class PaywallOptionsModalItem : ConstraintLayout {
    private var xi: ,
    private val offerTickSelected: ImageView
    fun PaywallOptionsModalItem(context: Context): public {
        this(context, null, 0, 6, null)
    }
    fun PaywallOptionsModalItem(context: Context, attributeSet: AttributeSet): public {
        this(context, attributeSet, 0, 4, null)
    }
    fun PaywallOptionsModalItem(context: Context, attributeSet: AttributeSet, i: Int): public {
        super(context, attributeSet, i)
        val inflate: PaywallOptionsModalItemBinding = PaywallOptionsModalItemBinding.inflate(LayoutInflater.from(context), this)
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        binding = inflate
        val offerTickSelected: ImageView = inflate.offerTickSelected
        Intrinsics.checkNotNullExpressionValue(offerTickSelected, "offerTickSelected")
        offerTickSelected = offerTickSelected
    }
    fun getOfferTickSelected(): ImageView {
        return offerTickSelected
    }
    fun setDuration(offerDuration: OfferDuration): Unit {
        Integer valueOf
        val i: Int = WhenMappings.$EnumSwitchMapping$0[offerDuration.getUnit().ordinal()]
        if (i == 1) {
        valueOf = Integer.valueOf(R.plurals.common_plural_weeks)
        } else if (i == 2) {
        valueOf = Integer.valueOf(R.plurals.common_plural_months)
        } else {
        valueOf = i != 3 ? null : Integer.valueOf(R.plurals.common_plural_years)
        if (valueOf != null) {
        binding.durationLabel.setText(getResources().getQuantityString(valueOf.intValue(), offerDuration.getDuration(), Integer.valueOf(offerDuration.getDuration())))
    }
    fun setPrice(price: String, visible: Boolean): Unit {
        binding.priceLabel.setVisibility(visible ? 0 : 8)
        binding.priceLabel.setText(price)
    }
    fun setBasePrice(price: String, visible: Boolean): Unit {
        binding.basePriceLabel.setVisibility(visible ? 0 : 8)
        binding.basePriceLabel.setText(price)
    }
    fun setPricePerMonth(price: String): Unit {
        val quantityString: String = getResources().getQuantityString(R.plurals.common_plural_months_without_digits, 1)
        Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)")
        binding.pricePerMonthLabel.setText(price + DomExceptionUtils.SEPARATOR + quantityString)
    }
    fun setPricePerWeek(price: String): Unit {
        val quantityString: String = getResources().getQuantityString(R.plurals.common_plural_weeks_without_digits, 1)
        Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)")
        binding.pricePerMonthLabel.setText(price + DomExceptionUtils.SEPARATOR + quantityString)
    }
}
